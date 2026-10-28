package com.bosch.ebike.diagnostic.adapter.bes2.communication.uds;

import ch.qos.logback.classic.Level;
import ch.qos.logback.classic.LoggerContext;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.BuiDevice;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.UdsRequest;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.UsbUds.Errors.ConditionsNotCorrect;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.UsbUds.Errors.ConnectError;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.UsbUds.Errors.NegativeResponse;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.UsbUds.Errors.ProtocolError;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.UsbUds.Errors.RequestOutOfRange;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.UsbUds.Errors.SecurityAccessDenied;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.UsbUds.Errors.ServiceNotSupported;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.UsbUds.Errors.ServiceNotSupportedInActiveSession;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.UsbUds.Errors.SubfunctionNotSupported;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.UsbUds.Errors.SubfunctionNotSupportedInActiveSession;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.UsbUds.Errors.TransmissionFailure;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.Initializable;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.google.inject.Singleton;
import java.util.HexFormat;
import javax.inject.Inject;
import kotlin.Metadata;
import com.bosch.ebike.diagnostic.adapter.bes2.communication.uds.utils.IsoTpUtils;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.sync.Mutex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.ILoggerFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\n\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\b\u0007\u0018\u0000 '2\u00020\u00012\u00020\u0002:\u0001'B\u0017\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\u001c\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0002J\u001c\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00150\u000e2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0014\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00130\u000eH\u0016J\b\u0010\u0019\u001a\u00020\u0013H\u0016J\u001c\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00130\u000e2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J%\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\u0006\u0010\u001e\u001a\u00020\u001fH\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010 J\u001c\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00130\u000e2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\u0010\u0010\"\u001a\u00020\u00132\u0006\u0010#\u001a\u00020$H\u0016J\b\u0010%\u001a\u00020\u0013H\u0016J\b\u0010&\u001a\u00020\u0013H\u0016R\u0016\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006(",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapterImpl;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapter;",
         "Lcom/bosch/ebike/diagnostic/common/common/Initializable;",
         "usbIsoTpLayer",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/communication/uds/UsbIsoTpLayer;",
         "settings",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "(Lcom/bosch/ebike/diagnostic/adapter/bes2/communication/uds/UsbIsoTpLayer;Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;)V",
         "hexFormatter",
         "Ljava/util/HexFormat;",
         "kotlin.jvm.PlatformType",
         "requestMutex",
         "Lkotlinx/coroutines/sync/Mutex;",
         "checkResponse",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "",
         "data",
         "configureLogger",
         "",
         "connectDevice",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/BuiDevice;",
         "pid",
         "",
         "disconnectDevice",
         "init",
         "selectProtocol",
         "protocolId",
         "",
         "sendRequest",
         "udsRequest",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UdsRequest;",
         "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UdsRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "sendRequestNoResponse",
         "setHidMessageInterval",
         "interval",
         "",
         "setHidMessageIntervalDefault",
         "shutdown",
         "Companion",
         "eds-adapter-bes2"
   }
)
public final class Bes2UdsAdapterImpl implements Bes2UdsAdapter, Initializable {
   @NotNull
   public static final Bes2UdsAdapterImpl.Companion Companion = new Bes2UdsAdapterImpl.Companion(null);
   @NotNull
   private final UsbIsoTpLayer usbIsoTpLayer;
   @NotNull
   private final Settings settings;
   @NotNull
   private final Mutex requestMutex;
   private final HexFormat hexFormatter;
   private static final Logger LOGGER = LoggerFactory.getLogger(Bes2UdsAdapterImpl.class);

   @Inject
   public Bes2UdsAdapterImpl(@NotNull UsbIsoTpLayer usbIsoTpLayer, @NotNull Settings settings) {
      super();
      Intrinsics.checkNotNullParameter(usbIsoTpLayer, "usbIsoTpLayer");
      Intrinsics.checkNotNullParameter(settings, "settings");
      this.usbIsoTpLayer = usbIsoTpLayer;
      this.settings = settings;
      this.requestMutex = KotlinBruecke.MutexKt_Mutex$default(false, 1, null);
      this.hexFormatter = HexFormat.of().withUpperCase();
   }

   @Override
   public void init() {
      this.usbIsoTpLayer.init();
      this.configureLogger();
   }

   private final void configureLogger() {
      if (this.settings.get(Setting.EnableBes2UdsLogging)) {
         ILoggerFactory var10000 = LoggerFactory.getILoggerFactory();
         Intrinsics.checkNotNull(var10000, "null cannot be cast to non-null type ch.qos.logback.classic.LoggerContext");
         LoggerContext loggerContext = (LoggerContext)var10000;
         ch.qos.logback.classic.Logger var3 = loggerContext.getLogger(Bes2UdsAdapterImpl.class);
         Intrinsics.checkNotNullExpressionValue(var3, "loggerContext.getLogger(\u2026sAdapterImpl::class.java)");
         ch.qos.logback.classic.Logger logger = var3;
         logger.setLevel(Level.DEBUG);
      }
   }

   @Override
   public void shutdown() {
      this.usbIsoTpLayer.shutdown();
   }

   @NotNull
   @Override
   public Either<ErrorResult, BuiDevice> connectDevice(short pid) {
      BuiDevice device = this.usbIsoTpLayer.connectDevice(pid);
      Either var10000;
      if (device == BuiDevice.NONE) {
         LOGGER.error("Connecting device with pid {} failed.", pid);
         var10000 = Either.left(new ConnectError(pid));
         Intrinsics.checkNotNullExpressionValue(var10000, "{\n      LOGGER.error(\"Co\u2026.ConnectError(pid))\n    }");
      } else {
         LOGGER.info("Successfully connected {}.", device);
         var10000 = Either.right(device);
         Intrinsics.checkNotNullExpressionValue(var10000, "{\n      LOGGER.info(\"Suc\u2026ither.right(device)\n    }");
      }

      return var10000;
   }

   @NotNull
   @Override
   public Either<ErrorResult, Unit> disconnectDevice() {
      this.usbIsoTpLayer.disconnectDevice();
      Either var10000 = Either.right(Unit.INSTANCE);
      Intrinsics.checkNotNullExpressionValue(var10000, "right(Unit)");
      return var10000;
   }

   // REKONSTRUIERT aus Bytecode (Vineflower: "Couldn't be decompiled", FinallyProcessor). Kotlin-Quelle sinngemäß:
   //   requestMutex.withLock {
   //      yield()
   //      LOGGER.debug("UDS message: 0x{} >>> 0x{}", ...)
   //      val response = if (IsoTpUtils.isHidDevice(receiver)) usbIsoTpLayer.sendRequestWithoutIsoTp(...) else usbIsoTpLayer.sendRequest(...)
   //      if (response.isNotEmpty()) { LOGGER.debug("<<<"); checkResponse(response) }
   //      else { if (data[0] == 0x3E) debug("Tester present no response") else warn("UDS transmission failed"); left(TransmissionTimeout(udsRequest)) }
   //   }
   // Exception-Table: unlock+rethrow (finally) nur ab erfolgreichem lock und ohne die Suspendierungs-Rücksprünge;
   // bei Suspendierung bleibt die Sperre gehalten (wie im Original).
   @Nullable
   @Override
   public Object sendRequest(@NotNull UdsRequest udsRequest, @NotNull Continuation<? super Either<ErrorResult, byte[]>> var2) {
      Bes2UdsAdapterImpl.sendRequest$1 $continuation;
      label20: {
         if ((Object)var2 instanceof Bes2UdsAdapterImpl.sendRequest$1) {
            $continuation = (Bes2UdsAdapterImpl.sendRequest$1)(Object)var2;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label20;
            }
         }

         $continuation = new Bes2UdsAdapterImpl.sendRequest$1(this, (Continuation)var2);
      }

      Object $result = $continuation.result;
      Object var13 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Bes2UdsAdapterImpl $this = this;
      Mutex $this$withLock_u24default$iv;
      Object owner$iv;
      // Einstiegspunkt nach dem switch: 0 = nach lock (yield folgt), 1 = nach yield, 2 = nach sendRequestWithoutIsoTp, 3 = nach sendRequest
      int step;
      switch ($continuation.label) {
         case 0: {
            ResultKt.throwOnFailure($result);
            $this$withLock_u24default$iv = $this.requestMutex;
            owner$iv = null;
            int $i$f$withLock = 0;
            $continuation.L$0 = $this;
            $continuation.L$1 = udsRequest;
            $continuation.L$2 = $this$withLock_u24default$iv;
            $continuation.label = 1;
            if ($this$withLock_u24default$iv.lock(owner$iv, $continuation) == var13) {
               return var13;
            }

            step = 0;
            break;
         }
         case 1: {
            int $i$f$withLock = 0;
            owner$iv = null;
            $this$withLock_u24default$iv = (Mutex)$continuation.L$2;
            udsRequest = (UdsRequest)$continuation.L$1;
            $this = (Bes2UdsAdapterImpl)$continuation.L$0;
            ResultKt.throwOnFailure($result);
            step = 0;
            break;
         }
         case 2:
         case 3:
         case 4: {
            int $i$f$withLock = 0;
            int $i$a$$withLock$default$Bes2UdsAdapterImpl$sendRequest$2 = 0;
            owner$iv = null;
            $this$withLock_u24default$iv = (Mutex)$continuation.L$2;
            udsRequest = (UdsRequest)$continuation.L$1;
            $this = (Bes2UdsAdapterImpl)$continuation.L$0;
            step = $continuation.label - 1;
            break;
         }
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      Either var10;
      try {
         byte[] response;
         if (step == 0) {
            int $i$a$$withLock$default$Bes2UdsAdapterImpl$sendRequest$2 = 0;
            $continuation.L$0 = $this;
            $continuation.L$1 = udsRequest;
            $continuation.L$2 = $this$withLock_u24default$iv;
            $continuation.label = 2;
            if (KotlinBruecke.YieldKt_yield_($continuation) == var13) {
               return var13;
            }
         }

         if (step == 0 || step == 1) {
            if (step == 1) {
               ResultKt.throwOnFailure($result);
            }

            LOGGER.debug("UDS message: 0x{} >>> 0x{}", Integer.toHexString(udsRequest.getReceiver()), $this.hexFormatter.formatHex(udsRequest.getData()));
            Object var10000;
            if (IsoTpUtils.isHidDevice(udsRequest.getReceiver())) {
               UsbIsoTpLayer var14 = $this.usbIsoTpLayer;
               short var15 = udsRequest.getReceiver();
               short var16 = udsRequest.getSender();
               byte[] var17 = udsRequest.getData();
               $continuation.L$0 = $this;
               $continuation.L$1 = udsRequest;
               $continuation.L$2 = $this$withLock_u24default$iv;
               $continuation.label = 3;
               var10000 = var14.sendRequestWithoutIsoTp(var15, var16, var17, (Continuation)$continuation);
               if (var10000 == var13) {
                  return var13;
               }
            } else {
               UsbIsoTpLayer var14 = $this.usbIsoTpLayer;
               short var15 = udsRequest.getReceiver();
               short var16 = udsRequest.getSender();
               byte[] var17 = udsRequest.getData();
               $continuation.L$0 = $this;
               $continuation.L$1 = udsRequest;
               $continuation.L$2 = $this$withLock_u24default$iv;
               $continuation.label = 4;
               var10000 = var14.sendRequest(var15, var16, var17, (Continuation)$continuation);
               if (var10000 == var13) {
                  return var13;
               }
            }

            response = (byte[])var10000;
         } else {
            ResultKt.throwOnFailure($result);
            response = (byte[])$result;
         }

         if (!(response.length == 0)) {
            LOGGER.debug("UDS message: 0x{} <<< 0x{}", Integer.toHexString(udsRequest.getSender()), $this.hexFormatter.formatHex(response));
            var10 = $this.checkResponse(response);
         } else {
            if (udsRequest.getData()[0] == 62) {
               LOGGER.debug("Tester present no response from 0x{}", Integer.toHexString(udsRequest.getReceiver()));
            } else {
               Object[] var9 = new Object[]{
                  Integer.toHexString(udsRequest.getReceiver()), $this.hexFormatter.formatHex(udsRequest.getData()), $this.hexFormatter.formatHex(response)
               };
               LOGGER.warn("UDS transmission failed: 0x{}, 0x{}, 0x{}.", var9);
            }

            Either var18 = Either.left(new com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.UsbUds.Errors.TransmissionTimeout(udsRequest));
            Intrinsics.checkNotNullExpressionValue(var18, "{\n        if (udsRequest\u2026eout(udsRequest))\n      }");
            var10 = var18;
         }
      } catch (Throwable var6) {
         $this$withLock_u24default$iv.unlock(owner$iv);
         throw var6;
      }

      $this$withLock_u24default$iv.unlock(owner$iv);
      return var10;
   }

   @NotNull
   @Override
   public Either<ErrorResult, Unit> sendRequestNoResponse(@NotNull UdsRequest udsRequest) {
      Intrinsics.checkNotNullParameter(udsRequest, "udsRequest");
      LOGGER.debug("UDS message: 0x{} >>> 0x{}", Integer.toHexString(udsRequest.getReceiver()), this.hexFormatter.formatHex(udsRequest.getData()));
      boolean response = this.usbIsoTpLayer.writeNonSynchronizedRequest(udsRequest.getReceiver(), udsRequest.getData());
      Either var10000;
      if (response) {
         var10000 = Either.right(Unit.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(var10000, "{\n      Either.right(Unit)\n    }");
      } else {
         var10000 = Either.left(TransmissionFailure.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(var10000, "{\n      Either.left(UsbU\u2026ransmissionFailure)\n    }");
      }

      return var10000;
   }

   @NotNull
   @Override
   public Either<ErrorResult, Unit> selectProtocol(int protocolId) {
      int selectedProtocol = this.usbIsoTpLayer.selectProtocol(protocolId);
      Either var10000;
      if (selectedProtocol >= 0) {
         LOGGER.info("Successfully selected protocol {}.", protocolId);
         var10000 = Either.right(Unit.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(var10000, "{\n      LOGGER.info(\"Suc\u2026 Either.right(Unit)\n    }");
      } else {
         LOGGER.error("Selecting protocol {} failed.", protocolId);
         var10000 = Either.left(new ProtocolError(protocolId));
         Intrinsics.checkNotNullExpressionValue(var10000, "{\n      LOGGER.error(\"Se\u2026lError(protocolId))\n    }");
      }

      return var10000;
   }

   @Override
   public void setHidMessageInterval(long interval) {
      this.usbIsoTpLayer.setHidMessageInterval(interval);
   }

   @Override
   public void setHidMessageIntervalDefault() {
      this.usbIsoTpLayer.setHidMessageIntervalDefault();
   }

   private final Either<ErrorResult, byte[]> checkResponse(byte[] data) {
      if (data[0] == 127 && data.length > 1) {
         int nr = data[data.length - 1];
         Either var3;
         switch (nr) {
            case 17:
               var3 = Either.left(ServiceNotSupported.INSTANCE);
               Intrinsics.checkNotNullExpressionValue(var3, "left(UsbUds.Errors.ServiceNotSupported)");
               break;
            case 18:
               var3 = Either.left(SubfunctionNotSupported.INSTANCE);
               Intrinsics.checkNotNullExpressionValue(var3, "left(UsbUds.Errors.SubfunctionNotSupported)");
               break;
            case 34:
               var3 = Either.left(ConditionsNotCorrect.INSTANCE);
               Intrinsics.checkNotNullExpressionValue(var3, "left(UsbUds.Errors.ConditionsNotCorrect)");
               break;
            case 49:
               var3 = Either.left(RequestOutOfRange.INSTANCE);
               Intrinsics.checkNotNullExpressionValue(var3, "left(UsbUds.Errors.RequestOutOfRange)");
               break;
            case 51:
               var3 = Either.left(SecurityAccessDenied.INSTANCE);
               Intrinsics.checkNotNullExpressionValue(var3, "left(UsbUds.Errors.SecurityAccessDenied)");
               break;
            case 126:
               var3 = Either.left(SubfunctionNotSupportedInActiveSession.INSTANCE);
               Intrinsics.checkNotNullExpressionValue(var3, "left(UsbUds.Errors.Subfu\u2026SupportedInActiveSession)");
               break;
            case 127:
               var3 = Either.left(ServiceNotSupportedInActiveSession.INSTANCE);
               Intrinsics.checkNotNullExpressionValue(var3, "left(UsbUds.Errors.Servi\u2026SupportedInActiveSession)");
               break;
            default:
               var3 = Either.left(new NegativeResponse((byte)nr));
               Intrinsics.checkNotNullExpressionValue(var3, "left(UsbUds.Errors.NegativeResponse(nr.toByte()))");
         }

         return var3;
      } else {
         Either var10000 = Either.right(data);
         Intrinsics.checkNotNullExpressionValue(var10000, "right(data)");
         return var10000;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapterImpl$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "eds-adapter-bes2"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @DebugMetadata(
      f = "Bes2UdsAdapterImpl.kt",
      l = {161, 81, 86, 88},
      i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 3, 3, 3},
      s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2"},
      n = {
            "this",
            "udsRequest",
            "$this$withLock_u24default$iv",
            "this",
            "udsRequest",
            "$this$withLock_u24default$iv",
            "this",
            "udsRequest",
            "$this$withLock_u24default$iv",
            "this",
            "udsRequest",
            "$this$withLock_u24default$iv"
      },
      m = "sendRequest",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.communication.uds.Bes2UdsAdapterImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class sendRequest$1 extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object L$2;
      Object result;
      final Bes2UdsAdapterImpl this$0;
      int label;

      sendRequest$1(Bes2UdsAdapterImpl this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return this.this$0.sendRequest(null, this);
      }
   }
}
