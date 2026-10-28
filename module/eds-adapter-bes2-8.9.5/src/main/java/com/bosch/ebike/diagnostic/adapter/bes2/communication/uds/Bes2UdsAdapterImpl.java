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

   @Nullable
   @Override
   public Object sendRequest(@NotNull UdsRequest param1, @NotNull Continuation<? super Either<ErrorResult, byte[]>> param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:365)
      //   at java.base/java.util.ArrayList.remove(ArrayList.java:552)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.removeExceptionInstructionsEx(FinallyProcessor.java:1065)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.verifyFinallyEx(FinallyProcessor.java:566)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:90)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:185)
      //
      // Bytecode:
      // 000: aload 2
      // 001: instanceof com/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapterImpl$sendRequest$1
      // 004: ifeq 027
      // 007: aload 2
      // 008: checkcast com/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapterImpl$sendRequest$1
      // 00b: astore 12
      // 00d: aload 12
      // 00f: getfield com/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapterImpl$sendRequest$1.label I
      // 012: ldc -2147483648
      // 014: iand
      // 015: ifeq 027
      // 018: aload 12
      // 01a: dup
      // 01b: getfield com/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapterImpl$sendRequest$1.label I
      // 01e: ldc -2147483648
      // 020: isub
      // 021: putfield com/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapterImpl$sendRequest$1.label I
      // 024: goto 032
      // 027: new com/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapterImpl$sendRequest$1
      // 02a: dup
      // 02b: aload 0
      // 02c: aload 2
      // 02d: invokespecial com/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapterImpl$sendRequest$1.<init> (Lcom/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapterImpl;Lkotlin/coroutines/Continuation;)V
      // 030: astore 12
      // 032: aload 12
      // 034: getfield com/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapterImpl$sendRequest$1.result Ljava/lang/Object;
      // 037: astore 11
      // 039: invokestatic kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED ()Ljava/lang/Object;
      // 03c: astore 13
      // 03e: aload 12
      // 040: getfield com/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapterImpl$sendRequest$1.label I
      // 043: tableswitch 663 0 4 33 93 176 316 422
      // 064: aload 11
      // 066: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 069: aload 0
      // 06a: getfield com/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapterImpl.requestMutex Lkotlinx/coroutines/sync/Mutex;
      // 06d: astore 3
      // 06e: aconst_null
      // 06f: astore 4
      // 071: bipush 0
      // 072: istore 5
      // 074: nop
      // 075: aload 3
      // 076: aload 4
      // 078: aload 12
      // 07a: aload 12
      // 07c: aload 0
      // 07d: putfield com/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapterImpl$sendRequest$1.L$0 Ljava/lang/Object;
      // 080: aload 12
      // 082: aload 1
      // 083: putfield com/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapterImpl$sendRequest$1.L$1 Ljava/lang/Object;
      // 086: aload 12
      // 088: aload 3
      // 089: putfield com/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapterImpl$sendRequest$1.L$2 Ljava/lang/Object;
      // 08c: aload 12
      // 08e: bipush 1
      // 08f: putfield com/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapterImpl$sendRequest$1.label I
      // 092: invokeinterface kotlinx/coroutines/sync/Mutex.lock (Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object; 3
      // 097: dup
      // 098: aload 13
      // 09a: if_acmpne 0c8
      // 09d: aload 13
      // 09f: areturn
      // 0a0: bipush 0
      // 0a1: istore 5
      // 0a3: aconst_null
      // 0a4: astore 4
      // 0a6: aload 12
      // 0a8: getfield com/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapterImpl$sendRequest$1.L$2 Ljava/lang/Object;
      // 0ab: checkcast kotlinx/coroutines/sync/Mutex
      // 0ae: astore 3
      // 0af: aload 12
      // 0b1: getfield com/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapterImpl$sendRequest$1.L$1 Ljava/lang/Object;
      // 0b4: checkcast com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UdsRequest
      // 0b7: astore 1
      // 0b8: aload 12
      // 0ba: getfield com/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapterImpl$sendRequest$1.L$0 Ljava/lang/Object;
      // 0bd: checkcast com/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapterImpl
      // 0c0: astore 0
      // 0c1: aload 11
      // 0c3: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 0c6: aload 11
      // 0c8: pop
      // 0c9: nop
      // 0ca: bipush 0
      // 0cb: istore 7
      // 0cd: aload 12
      // 0cf: aload 12
      // 0d1: aload 0
      // 0d2: putfield com/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapterImpl$sendRequest$1.L$0 Ljava/lang/Object;
      // 0d5: aload 12
      // 0d7: aload 1
      // 0d8: putfield com/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapterImpl$sendRequest$1.L$1 Ljava/lang/Object;
      // 0db: aload 12
      // 0dd: aload 3
      // 0de: putfield com/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapterImpl$sendRequest$1.L$2 Ljava/lang/Object;
      // 0e1: aload 12
      // 0e3: bipush 2
      // 0e4: putfield com/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapterImpl$sendRequest$1.label I
      // 0e7: invokestatic kotlinbruecke/KotlinBruecke.YieldKt_yield_ (Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
      // 0ea: dup
      // 0eb: aload 13
      // 0ed: if_acmpne 11f
      // 0f0: aload 13
      // 0f2: areturn
      // 0f3: bipush 0
      // 0f4: istore 5
      // 0f6: bipush 0
      // 0f7: istore 7
      // 0f9: aconst_null
      // 0fa: astore 4
      // 0fc: aload 12
      // 0fe: getfield com/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapterImpl$sendRequest$1.L$2 Ljava/lang/Object;
      // 101: checkcast kotlinx/coroutines/sync/Mutex
      // 104: astore 3
      // 105: aload 12
      // 107: getfield com/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapterImpl$sendRequest$1.L$1 Ljava/lang/Object;
      // 10a: checkcast com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UdsRequest
      // 10d: astore 1
      // 10e: aload 12
      // 110: getfield com/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapterImpl$sendRequest$1.L$0 Ljava/lang/Object;
      // 113: checkcast com/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapterImpl
      // 116: astore 0
      // 117: nop
      // 118: aload 11
      // 11a: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 11d: aload 11
      // 11f: pop
      // 120: getstatic com/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapterImpl.LOGGER Lorg/slf4j/Logger;
      // 123: ldc_w "UDS message: 0x{} >>> 0x{}"
      // 126: aload 1
      // 127: invokevirtual com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UdsRequest.getReceiver ()S
      // 12a: invokestatic java/lang/Integer.toHexString (I)Ljava/lang/String;
      // 12d: aload 0
      // 12e: getfield com/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapterImpl.hexFormatter Ljava/util/HexFormat;
      // 131: aload 1
      // 132: invokevirtual com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UdsRequest.getData ()[B
      // 135: invokevirtual java/util/HexFormat.formatHex ([B)Ljava/lang/String;
      // 138: invokeinterface org/slf4j/Logger.debug (Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V 4
      // 13d: aload 1
      // 13e: invokevirtual com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UdsRequest.getReceiver ()S
      // 141: invokestatic com/bosch/ebike/diagnostic/adapter/bes2/communication/uds/utils/IsoTpUtils.isHidDevice (S)Z
      // 144: ifeq 1b1
      // 147: aload 0
      // 148: getfield com/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapterImpl.usbIsoTpLayer Lcom/bosch/ebike/diagnostic/adapter/bes2/communication/uds/UsbIsoTpLayer;
      // 14b: aload 1
      // 14c: invokevirtual com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UdsRequest.getReceiver ()S
      // 14f: aload 1
      // 150: invokevirtual com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UdsRequest.getSender ()S
      // 153: aload 1
      // 154: invokevirtual com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UdsRequest.getData ()[B
      // 157: aload 12
      // 159: aload 12
      // 15b: aload 0
      // 15c: putfield com/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapterImpl$sendRequest$1.L$0 Ljava/lang/Object;
      // 15f: aload 12
      // 161: aload 1
      // 162: putfield com/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapterImpl$sendRequest$1.L$1 Ljava/lang/Object;
      // 165: aload 12
      // 167: aload 3
      // 168: putfield com/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapterImpl$sendRequest$1.L$2 Ljava/lang/Object;
      // 16b: aload 12
      // 16d: bipush 3
      // 16e: putfield com/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapterImpl$sendRequest$1.label I
      // 171: invokeinterface com/bosch/ebike/diagnostic/adapter/bes2/communication/uds/UsbIsoTpLayer.sendRequestWithoutIsoTp (SS[BLkotlin/coroutines/Continuation;)Ljava/lang/Object; 5
      // 176: dup
      // 177: aload 13
      // 179: if_acmpne 1ab
      // 17c: aload 13
      // 17e: areturn
      // 17f: bipush 0
      // 180: istore 5
      // 182: bipush 0
      // 183: istore 7
      // 185: aconst_null
      // 186: astore 4
      // 188: aload 12
      // 18a: getfield com/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapterImpl$sendRequest$1.L$2 Ljava/lang/Object;
      // 18d: checkcast kotlinx/coroutines/sync/Mutex
      // 190: astore 3
      // 191: aload 12
      // 193: getfield com/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapterImpl$sendRequest$1.L$1 Ljava/lang/Object;
      // 196: checkcast com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UdsRequest
      // 199: astore 1
      // 19a: aload 12
      // 19c: getfield com/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapterImpl$sendRequest$1.L$0 Ljava/lang/Object;
      // 19f: checkcast com/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapterImpl
      // 1a2: astore 0
      // 1a3: nop
      // 1a4: aload 11
      // 1a6: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 1a9: aload 11
      // 1ab: checkcast [B
      // 1ae: goto 218
      // 1b1: aload 0
      // 1b2: getfield com/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapterImpl.usbIsoTpLayer Lcom/bosch/ebike/diagnostic/adapter/bes2/communication/uds/UsbIsoTpLayer;
      // 1b5: aload 1
      // 1b6: invokevirtual com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UdsRequest.getReceiver ()S
      // 1b9: aload 1
      // 1ba: invokevirtual com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UdsRequest.getSender ()S
      // 1bd: aload 1
      // 1be: invokevirtual com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UdsRequest.getData ()[B
      // 1c1: aload 12
      // 1c3: aload 12
      // 1c5: aload 0
      // 1c6: putfield com/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapterImpl$sendRequest$1.L$0 Ljava/lang/Object;
      // 1c9: aload 12
      // 1cb: aload 1
      // 1cc: putfield com/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapterImpl$sendRequest$1.L$1 Ljava/lang/Object;
      // 1cf: aload 12
      // 1d1: aload 3
      // 1d2: putfield com/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapterImpl$sendRequest$1.L$2 Ljava/lang/Object;
      // 1d5: aload 12
      // 1d7: bipush 4
      // 1d8: putfield com/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapterImpl$sendRequest$1.label I
      // 1db: invokeinterface com/bosch/ebike/diagnostic/adapter/bes2/communication/uds/UsbIsoTpLayer.sendRequest (SS[BLkotlin/coroutines/Continuation;)Ljava/lang/Object; 5
      // 1e0: dup
      // 1e1: aload 13
      // 1e3: if_acmpne 215
      // 1e6: aload 13
      // 1e8: areturn
      // 1e9: bipush 0
      // 1ea: istore 5
      // 1ec: bipush 0
      // 1ed: istore 7
      // 1ef: aconst_null
      // 1f0: astore 4
      // 1f2: aload 12
      // 1f4: getfield com/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapterImpl$sendRequest$1.L$2 Ljava/lang/Object;
      // 1f7: checkcast kotlinx/coroutines/sync/Mutex
      // 1fa: astore 3
      // 1fb: aload 12
      // 1fd: getfield com/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapterImpl$sendRequest$1.L$1 Ljava/lang/Object;
      // 200: checkcast com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UdsRequest
      // 203: astore 1
      // 204: aload 12
      // 206: getfield com/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapterImpl$sendRequest$1.L$0 Ljava/lang/Object;
      // 209: checkcast com/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapterImpl
      // 20c: astore 0
      // 20d: nop
      // 20e: aload 11
      // 210: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 213: aload 11
      // 215: checkcast [B
      // 218: astore 8
      // 21a: aload 8
      // 21c: arraylength
      // 21d: ifne 224
      // 220: bipush 1
      // 221: goto 225
      // 224: bipush 0
      // 225: ifne 22c
      // 228: bipush 1
      // 229: goto 22d
      // 22c: bipush 0
      // 22d: ifeq 254
      // 230: getstatic com/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapterImpl.LOGGER Lorg/slf4j/Logger;
      // 233: ldc_w "UDS message: 0x{} <<< 0x{}"
      // 236: aload 1
      // 237: invokevirtual com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UdsRequest.getSender ()S
      // 23a: invokestatic java/lang/Integer.toHexString (I)Ljava/lang/String;
      // 23d: aload 0
      // 23e: getfield com/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapterImpl.hexFormatter Ljava/util/HexFormat;
      // 241: aload 8
      // 243: invokevirtual java/util/HexFormat.formatHex ([B)Ljava/lang/String;
      // 246: invokeinterface org/slf4j/Logger.debug (Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V 4
      // 24b: aload 0
      // 24c: aload 8
      // 24e: invokespecial com/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapterImpl.checkResponse ([B)Lcom/bosch/ebike/diagnostic/common/common/either/Either;
      // 251: goto 2c0
      // 254: aload 1
      // 255: invokevirtual com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UdsRequest.getData ()[B
      // 258: bipush 0
      // 259: baload
      // 25a: bipush 62
      // 25c: if_icmpne 274
      // 25f: getstatic com/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapterImpl.LOGGER Lorg/slf4j/Logger;
      // 262: ldc_w "Tester present no response from 0x{}"
      // 265: aload 1
      // 266: invokevirtual com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UdsRequest.getReceiver ()S
      // 269: invokestatic java/lang/Integer.toHexString (I)Ljava/lang/String;
      // 26c: invokeinterface org/slf4j/Logger.debug (Ljava/lang/String;Ljava/lang/Object;)V 3
      // 271: goto 2ae
      // 274: getstatic com/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapterImpl.LOGGER Lorg/slf4j/Logger;
      // 277: ldc_w "UDS transmission failed: 0x{}, 0x{}, 0x{}."
      // 27a: bipush 3
      // 27b: anewarray 4
      // 27e: astore 9
      // 280: aload 9
      // 282: bipush 0
      // 283: aload 1
      // 284: invokevirtual com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UdsRequest.getReceiver ()S
      // 287: invokestatic java/lang/Integer.toHexString (I)Ljava/lang/String;
      // 28a: aastore
      // 28b: aload 9
      // 28d: bipush 1
      // 28e: aload 0
      // 28f: getfield com/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapterImpl.hexFormatter Ljava/util/HexFormat;
      // 292: aload 1
      // 293: invokevirtual com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UdsRequest.getData ()[B
      // 296: invokevirtual java/util/HexFormat.formatHex ([B)Ljava/lang/String;
      // 299: aastore
      // 29a: aload 9
      // 29c: bipush 2
      // 29d: aload 0
      // 29e: getfield com/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapterImpl.hexFormatter Ljava/util/HexFormat;
      // 2a1: aload 8
      // 2a3: invokevirtual java/util/HexFormat.formatHex ([B)Ljava/lang/String;
      // 2a6: aastore
      // 2a7: aload 9
      // 2a9: invokeinterface org/slf4j/Logger.warn (Ljava/lang/String;[Ljava/lang/Object;)V 3
      // 2ae: new com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UsbUds$Errors$TransmissionTimeout
      // 2b1: dup
      // 2b2: aload 1
      // 2b3: invokespecial com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UsbUds$Errors$TransmissionTimeout.<init> (Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UdsRequest;)V
      // 2b6: invokestatic com/bosch/ebike/diagnostic/common/common/either/Either.left (Ljava/lang/Object;)Lcom/bosch/ebike/diagnostic/common/common/either/Either;
      // 2b9: dup
      // 2ba: ldc_w "{\n        if (udsRequest…eout(udsRequest))\n      }"
      // 2bd: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
      // 2c0: astore 10
      // 2c2: aload 3
      // 2c3: aload 4
      // 2c5: invokeinterface kotlinx/coroutines/sync/Mutex.unlock (Ljava/lang/Object;)V 2
      // 2ca: aload 10
      // 2cc: areturn
      // 2cd: astore 6
      // 2cf: aload 3
      // 2d0: aload 4
      // 2d2: invokeinterface kotlinx/coroutines/sync/Mutex.unlock (Ljava/lang/Object;)V 2
      // 2d7: aload 6
      // 2d9: athrow
      // 2da: new java/lang/IllegalStateException
      // 2dd: dup
      // 2de: ldc_w "call to 'resume' before 'invoke' with coroutine"
      // 2e1: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 2e4: athrow
      // try (83 -> 100): 325 null
      // try (123 -> 165): 325 null
      // try (188 -> 216): 325 null
      // try (239 -> 320): 325 null
      // try (325 -> 326): 325 null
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

      sendRequest$1(Bes2UdsAdapterImpl this$0, Continuation<? super Bes2UdsAdapterImpl.sendRequest$1> $completion) {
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
