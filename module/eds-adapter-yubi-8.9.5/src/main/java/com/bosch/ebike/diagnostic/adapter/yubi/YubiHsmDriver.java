package com.bosch.ebike.diagnostic.adapter.yubi;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.jna.NativeLoader;
import com.bosch.ebike.diagnostic.common.common.util.ByteUtils;
import com.bosch.ebike.diagnostic.domain.hsm.HsmDriver;
import com.bosch.ebike.diagnostic.domain.hsm.HsmDriverProvider;
import com.bosch.ebike.diagnostic.domain.hsm.HsmDriver.WithSession;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import com.sun.jna.Pointer;
import com.sun.jna.ptr.ByteByReference;
import com.sun.jna.ptr.IntByReference;
import com.sun.jna.ptr.PointerByReference;
import com.sun.jna.ptr.ShortByReference;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import kotlin.Unit;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class YubiHsmDriver extends HsmDriver<YubiSession> {
   private static final Logger LOGGER = LoggerFactory.getLogger(YubiHsmDriver.class);
   public static final int MESSAGE_BUFFER_SIZE = 2048;
   public static final String ALREADY_CLOSED_MSG = "Driver already closed";
   protected static final String USB_CONNECTOR_PROTOCOL = "yhusb://";
   public static final short DEFAULT_SESSION_ID = 1;
   public static final short NORMAL_SESSION_ID = 2;
   public static final short UPDATE_SESSION_ID = 3;
   public static final short SUPER_USER_SESSION_ID = 4;
   public static final String DEFAULT_SESSION_PASSWORD = "password";
   public static final String NORMAL_SESSION_PASSWORD = "8AmL6bpOtcEPeKduuQL3yIUzKIu2YhSjZoOGc8T5EoU=";
   public static final String UPDATE_SESSION_PASSWORD = "oMBH0Eq+Hs9KJCzdp3BEjV/jWys8xQO2ibeg+PKU9L0=";
   protected static final short BDP_MAIN_KEY = 103;
   static final Map<Integer, String> retcodes = Map.ofEntries(
      Map.entry(0, "Success"),
      Map.entry(-1, "Memory error"),
      Map.entry(-2, "Init error"),
      Map.entry(-3, "Connection error"),
      Map.entry(-4, "Connector not found"),
      Map.entry(-5, "Invalid parameters"),
      Map.entry(-6, "Wrong length"),
      Map.entry(-7, "Buffer too small"),
      Map.entry(-8, "Cryptogram mismatch"),
      Map.entry(-9, "YubiSession authentication failed"),
      Map.entry(-10, "MAC mismatch"),
      Map.entry(-11, "Device OK"),
      Map.entry(-12, "Invalid command"),
      Map.entry(-13, "invalid data"),
      Map.entry(-14, "Invalid session"),
      Map.entry(-15, "Authentication failed"),
      Map.entry(-16, "Device sessions full"),
      Map.entry(-17, "Device session failed"),
      Map.entry(-18, "Device storage failed"),
      Map.entry(-19, "Device wrong length"),
      Map.entry(-20, "Device insufficient permissions"),
      Map.entry(-21, "Device log full"),
      Map.entry(-22, "Device object not found"),
      Map.entry(-23, "Device invalid id"),
      Map.entry(-24, "Device invalid otp"),
      Map.entry(-25, "Device demo mode"),
      Map.entry(-26, "Device command unexecuted"),
      Map.entry(-27, "Generic error"),
      Map.entry(-28, "Device object exists"),
      Map.entry(-29, "Connector error"),
      Map.entry(-30, "Device ssh ca constraint violation")
   );
   private static final String LOGGERLINE_YH_UTIL_DELETE_OBJECT_RETURNED = "yh_util_delete_object returned {} ({})";
   protected final YubiHsmBinding binding;
   protected final PointerByReference connector = new PointerByReference();
   protected boolean isClosed = false;

   public static Either<ErrorResult, YubiHsmDriver> create(YubiHsmBinding binding, String serial) {
      int retcode = 0;
      YubiHsmDriver result = new YubiHsmDriver(binding);
      String url = "yhusb://";
      if (serial != null) {
         serial = serial.replaceFirst("0*", "");
         if (!serial.isEmpty()) {
            url = String.format("%sserial=%s", url, serial);
         }
      }

      LOGGER.info(url);
      retcode = binding.yh_init_connector(url, result.connector);
      if (retcode != 0) {
         LOGGER.error("yh_init_connector returned {} ({})", retcodes.get(retcode), retcode);
         result.close();
         return Either.left(HsmErrorCode.SERVICE_NOT_RUNNING.INSTANCE);
      } else {
         binding.yh_set_verbosity(result.connector.getValue(), Verbosity.ALL.value);
         retcode = binding.yh_connect(result.connector.getValue(), 0);
         if (retcode != 0) {
            LOGGER.error("yh_connect returned {} ({})", retcodes.get(retcode), retcode);
            result.close();
            return Either.left(HsmErrorCode.SERVICE_NOT_RUNNING.INSTANCE);
         } else {
            return Either.right(result);
         }
      }
   }

   private YubiHsmDriver(YubiHsmBinding binding) {
      this.binding = binding;
   }

   public Either<ErrorResult, Unit> resetDevice(YubiSession session) {
      int retcode = this.binding.yh_util_reset_device(session.getSession());
      if (retcode != 0) {
         LOGGER.error("yh_util_reset_device returned {}({})", retcodes.get(retcode), retcode);
         return Either.left(HsmErrorCode.DRIVER_ERROR.INSTANCE);
      } else {
         return Either.right(Unit.INSTANCE);
      }
   }

   @Override
   public boolean isClosed() {
      return this.isClosed;
   }

   @Override
   public Either<ErrorResult, String> getDeviceInfoSerial() {
      ByteByReference major = new ByteByReference();
      ByteByReference minor = new ByteByReference();
      ByteByReference patch = new ByteByReference();
      IntByReference serial = new IntByReference();
      ByteByReference logTotal = new ByteByReference();
      ByteByReference logUsed = new ByteByReference();
      int[] algorithmStructureArray = new int[255];
      SizeTByReference size = new SizeTByReference(algorithmStructureArray.length);
      int retcode = this.binding
         .yh_util_get_device_info(this.connector.getValue(), major, minor, patch, serial, logTotal, logUsed, algorithmStructureArray, size);
      if (retcode != 0) {
         LOGGER.error("yh_util_get_device_info {} ({})", retcodes.get(retcode), retcode);
         return Either.left(HsmErrorCode.OTHER.INSTANCE);
      } else {
         return Either.right(String.valueOf(serial.getValue()));
      }
   }

   public Either<ErrorResult, byte[]> signEddsa(YubiSession session, byte[] msg) {
      if (this.isClosed) {
         throw new IllegalStateException("Driver already closed");
      } else {
         byte[] out = new byte[2048];
         SizeT inLength = new SizeT(msg.length);
         SizeTByReference outLengthReference = new SizeTByReference(2048L);
         int retcode = this.binding.yh_util_sign_eddsa(session.getSession(), (short)103, msg, inLength, out, outLengthReference);
         if (retcode != 0) {
            LOGGER.error("yh_util_sign_eddsa returned {} ({})", retcodes.get(retcode), retcode);
            return Either.left(HsmErrorCode.OTHER.INSTANCE);
         } else {
            int length = outLengthReference.getValue().intValue();
            byte[] result = new byte[length];
            System.arraycopy(out, 0, result, 0, length);
            return Either.right(result);
         }
      }
   }

   public Either<ErrorResult, byte[]> getPublicKey(YubiSession session) {
      if (this.isClosed) {
         throw new IllegalStateException("Driver already closed");
      } else {
         byte[] outBuf = new byte[2048];
         SizeTByReference outBufLen = new SizeTByReference(outBuf.length);
         IntByReference algorithmRef = new IntByReference(Algorithm.YH_ALGO_EC_ED25519.value);
         int retcode = this.binding.yh_util_get_public_key(session.getSession(), (short)103, outBuf, outBufLen, algorithmRef);
         if (retcode != 0) {
            LOGGER.error("yh_util_get_public_key returned {} ({})", retcodes.get(retcode), retcode);
            return Either.left(HsmErrorCode.OTHER.INSTANCE);
         } else if (algorithmRef.getValue() != Algorithm.YH_ALGO_EC_ED25519.value) {
            LOGGER.error(
               "wrong algorithm: {}",
               ByteUtils.lazyString(
                  () -> Arrays.stream(Algorithm.values()).filter(it -> it.value == algorithmRef.getValue()).map(Enum::name).findAny().orElse("UNKNOWN")
               )
            );
            return Either.left(HsmErrorCode.OTHER.INSTANCE);
         } else {
            int length = outBufLen.getValue().intValue();
            byte[] result = new byte[length];
            System.arraycopy(outBuf, 0, result, 0, length);
            return Either.right(result);
         }
      }
   }

   public Either<ErrorResult, byte[]> getCertificateChain(YubiSession session) {
      if (this.isClosed) {
         throw new IllegalStateException("Driver already closed");
      } else {
         byte[] outBuf = new byte[2048];
         SizeTByReference outBufLen = new SizeTByReference(outBuf.length);
         int retcode = this.binding.yh_util_get_opaque(session.getSession(), (short)103, outBuf, outBufLen);
         if (retcode != 0) {
            LOGGER.error("yh_util_get_opaque returned {} ({})", retcodes.get(retcode), retcode);
            return Either.left(HsmErrorCode.NO_DONGLE.INSTANCE);
         } else {
            int length = outBufLen.getValue().intValue();
            byte[] result = new byte[length];
            System.arraycopy(outBuf, 0, result, 0, length);
            return Either.right(result);
         }
      }
   }

   public Either<ErrorResult, YubiSession> openSession(short id, String password) {
      YubiSession result = new YubiSession(this, new PointerByReference());
      int retcode = this.binding.yh_create_session_derived(this.connector.getValue(), id, password, password.length(), false, result.getSessionReference());
      if (retcode != 0) {
         LOGGER.error("yh_create_session_derived returned {} ({})", retcodes.get(retcode), retcode);
         this.closeSession(result);
         return Either.left(HsmErrorCode.NO_DONGLE.INSTANCE);
      } else {
         retcode = this.binding.yh_authenticate_session(result.getSession());
         if (retcode != 0) {
            LOGGER.error("yh_authenticate_session returned {} ({})", retcodes.get(retcode), retcode);
            this.closeSession(result);
            return Either.left(HsmErrorCode.NO_DONGLE.INSTANCE);
         } else {
            return Either.right(result);
         }
      }
   }

   @Override
   public Either<ErrorResult, YubiSession> createBaseSession() {
      return this.openSession((short)2, "8AmL6bpOtcEPeKduuQL3yIUzKIu2YhSjZoOGc8T5EoU=");
   }

   @Override
   public Either<ErrorResult, YubiSession> createUpdateSession() {
      return this.openSession((short)3, "oMBH0Eq+Hs9KJCzdp3BEjV/jWys8xQO2ibeg+PKU9L0=");
   }

   public Either<ErrorResult, YubiSession> createSuperUserSession(String password) {
      return this.openSession((short)4, password);
   }

   public Either<ErrorResult, HsmDriver<YubiSession>.WithSession> withSuperUserSession(String password) {
      return this.createSuperUserSession(password).mapRight(x$0 -> new WithSession(this, x$0));
   }

   void closeSession(YubiSession session) {
      if (!Objects.equals(session.getSession(), Pointer.NULL)) {
         int retcode = this.binding.yh_util_close_session(session.getSession());
         if (retcode != 0) {
            LOGGER.error("yh_util_close_session returned {} ({})", retcodes.get(retcode), retcode);
         }

         retcode = this.binding.yh_destroy_session(session.getSessionReference());
         if (retcode != 0) {
            LOGGER.error("yh_destroy_session returned {} ({})", retcodes.get(retcode), retcode);
         }
      }
   }

   protected static byte[] getNullTerminatedString(String s) {
      byte[] result = s.getBytes(StandardCharsets.UTF_8);
      result = Arrays.copyOf(result, result.length + 1);
      result[result.length - 1] = 0;
      return result;
   }

   protected Either<ErrorResult, Unit> deleteIfExists(YubiSession session, short objectId, ObjectType type) {
      int retcode = 0;
      YubiHsmBinding.ObjectDescriptor infoResult = new YubiHsmBinding.ObjectDescriptor();
      retcode = this.binding.yh_util_get_object_info(session.getSession(), objectId, type.value, infoResult);
      boolean tokenExists = retcode != -22;
      if (tokenExists) {
         if (retcode != 0) {
            LOGGER.error("yh_util_delete_object returned {} ({})", retcodes.get(retcode), retcode);
            return Either.left(HsmErrorCode.NO_DONGLE.INSTANCE);
         }

         retcode = this.binding.yh_util_delete_object(session.getSession(), objectId, type.value);
         if (retcode != 0) {
            LOGGER.error("yh_util_delete_object returned {} ({})", retcodes.get(retcode), retcode);
            return Either.left(HsmErrorCode.NO_DONGLE.INSTANCE);
         }
      }

      return Either.right(Unit.INSTANCE);
   }

   public Either<ErrorResult, Unit> putOrUpdateCertificateChain(YubiSession session, byte[] chain) {
      if (this.isClosed) {
         throw new IllegalStateException("Driver already closed");
      }

      ShortByReference objectId = new ShortByReference((short)103);
      return this.deleteIfExists(session, (short)103, ObjectType.YH_OPAQUE)
         .sequence(
            () -> {
               byte[] capabilities = Capability.emptyCapabilities();
               SizeT inLength = new SizeT(chain.length);
               int retcode = this.binding
                  .yh_util_import_opaque(
                     session.getSession(),
                     objectId,
                     getNullTerminatedString("cvcChain"),
                     (short)7,
                     capabilities,
                     Algorithm.YH_ALGO_OPAQUE_DATA.value,
                     chain,
                     inLength
                  );
               if (retcode != 0) {
                  LOGGER.error("yh_util_import_opaque returned {} ({})", retcodes.get(retcode), retcode);
                  return Either.left(HsmErrorCode.NO_DONGLE.INSTANCE);
               } else {
                  return Either.right(Unit.INSTANCE);
               }
            }
         );
   }

   public Either<ErrorResult, byte[]> generateMainKeyPair(YubiSession session) {
      ShortByReference objectId = new ShortByReference((short)103);
      byte[] capabilities = Capability.encodeCapabilities(Set.of(Capability.SIGN_EDDSA));
      int domains = 65535;
      int retcode = this.binding
         .yh_util_generate_ed_key(
            session.getSession(), objectId, getNullTerminatedString("mainKeyPair"), (short)domains, capabilities, Algorithm.YH_ALGO_EC_ED25519.value
         );
      if (retcode != 0) {
         LOGGER.error("yh_util_generate_ed_key returned {} ({})", retcodes.get(retcode), retcode);
         return Either.left(HsmErrorCode.NO_DONGLE.INSTANCE);
      } else {
         byte[] outBuf = new byte[2048];
         SizeTByReference outBufLen = new SizeTByReference(outBuf.length);
         IntByReference algorithm = new IntByReference(Algorithm.YH_ALGO_EC_ED25519.value);
         retcode = this.binding.yh_util_get_public_key(session.getSession(), (short)103, outBuf, outBufLen, algorithm);
         if (retcode != 0) {
            LOGGER.error("yh_util_get_public_key returned {} ({})", retcodes.get(retcode), retcode);
            return Either.left(HsmErrorCode.NO_DONGLE.INSTANCE);
         } else {
            int length = outBufLen.getValue().intValue();
            byte[] result = new byte[length];
            System.arraycopy(outBuf, 0, result, 0, length);
            return Either.right(result);
         }
      }
   }

   public Either<ErrorResult, Unit> putAuthenticationKey(
      YubiSession session, Set<Capability> capabilities, Set<Capability> delegatedCapabilities, int id, String description, int domains, String password
   ) {
      ShortByReference objectId = new ShortByReference((short)id);
      byte[] capabilitiesEncoded = Capability.encodeCapabilities(capabilities);
      byte[] delegatedCapabilitiesEncoded = Capability.encodeCapabilities(delegatedCapabilities);
      byte[] passwordBuf = password.getBytes(StandardCharsets.UTF_8);
      SizeT inLength = new SizeT(passwordBuf.length);
      int retcode = this.binding
         .yh_util_import_authentication_key_derived(
            session.getSession(),
            objectId,
            getNullTerminatedString(description),
            (short)domains,
            capabilitiesEncoded,
            delegatedCapabilitiesEncoded,
            passwordBuf,
            inLength
         );
      if (retcode != 0) {
         LOGGER.error("yh_util_import_authentication_key_derived returned {} ({})", retcodes.get(retcode), retcode);
         return Either.left(HsmErrorCode.NO_DONGLE.INSTANCE);
      } else {
         return Either.right(Unit.INSTANCE);
      }
   }

   public Either<ErrorResult, Unit> deleteAuthenticationKey(YubiSession s, short keyId) {
      int retcode = this.binding.yh_util_delete_object(s.getSession(), keyId, ObjectType.YH_AUTHENTICATION_KEY.value);
      if (retcode != 0) {
         LOGGER.error("yh_util_delete_object returned {} ({})", retcodes.get(retcode), retcode);
         return Either.left(HsmErrorCode.OTHER.INSTANCE);
      } else {
         return Either.right(Unit.INSTANCE);
      }
   }

   public Either<ErrorResult, Unit> putAsymmetricKey(YubiSession session, int id, String description, int domains, byte[] key) {
      ShortByReference objectId = new ShortByReference((short)id);
      byte[] capabilities = Capability.allCapabilities();
      int retcode = this.binding
         .yh_util_import_ed_key(
            session.getSession(), objectId, getNullTerminatedString(description), (short)domains, capabilities, Algorithm.YH_ALGO_EC_ED25519.value, key
         );
      if (retcode != 0) {
         LOGGER.error("import_asymmetric returned {} ({})", retcodes.get(retcode), retcode);
         return Either.left(HsmErrorCode.NO_DONGLE.INSTANCE);
      } else {
         return Either.right(Unit.INSTANCE);
      }
   }

   @Override
   public void close() {
      if (!this.isClosed) {
         this.isClosed = true;
         int retcode = 0;
         retcode = this.binding.yh_disconnect(this.connector.getValue());
         if (retcode != 0) {
            LOGGER.error("yh_disconnect returned {} ({})", retcodes.get(retcode), retcode);
         }

         LOGGER.trace("YubiHsmDriver closed.");
      }
   }

   @Singleton
   public static class YubiHsmDriverProvider implements HsmDriverProvider<YubiHsmDriver, YubiSession> {
      private final NativeLoader<YubiHsmBinding> nativeLoader;
      protected YubiHsmBinding binding;

      @Inject
      protected YubiHsmDriverProvider(NativeLoader<YubiHsmBinding> nativeLoader) {
         this.nativeLoader = nativeLoader;
      }

      protected Optional<YubiHsmBinding> createBinding() {
         return this.nativeLoader.getLibrary();
      }

      protected Either<ErrorResult, YubiHsmBinding> getBinding() {
         synchronized (this) {
            if (this.binding == null) {
               this.binding = this.createBinding().orElse(null);
               if (this.binding == null) {
                  return Either.left(HsmErrorCode.LIBRARY_LOAD_ERROR.INSTANCE);
               }

               int retcode = this.binding.yh_init();
               if (retcode != 0) {
                  YubiHsmDriver.LOGGER.error("yh_init returned {} ({})", YubiHsmDriver.retcodes.get(retcode), retcode);
                  this.binding = null;
                  return Either.left(HsmErrorCode.DRIVER_ERROR.INSTANCE);
               }
            }

            return Either.right(this.binding);
         }
      }

      @Override
      public Either<ErrorResult, YubiHsmDriver> get(String serial) {
         Either<ErrorResult, YubiHsmDriver> yubiHsmDriver = this.getBinding().andThen(b -> YubiHsmDriver.create(b, serial));
         if (yubiHsmDriver.isRight()) {
            YubiHsmDriver.LOGGER.trace("YubiHsmDriver created.");
         } else {
            YubiHsmDriver.LOGGER.info("Could not create YubiHsmDriver: {}", yubiHsmDriver.getLeft().getClass().getSimpleName());
         }

         return yubiHsmDriver;
      }
   }
}
