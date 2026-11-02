package com.bosch.ebike.diagnostic.adapter.bes2.communication.usb;

import com.bosch.ebike.diagnostic.base.domain.communication.usb.api.UsbControlService;
import com.bosch.ebike.diagnostic.base.domain.communication.usb.api.UsbDevice;
import com.bosch.ebike.diagnostic.base.domain.communication.usb.api.UsbEventData;
import com.bosch.ebike.diagnostic.base.domain.communication.usb.api.UsbDevice.DeviceType;
import com.bosch.ebike.diagnostic.base.domain.communication.usb.api.UsbEventData.UsbEventType;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.service.bes2.Bes2BikeConnectionStateService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.util.stream.Stream;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u0000 \u00162\u00020\u00012\u00020\u0002:\u0001\u0016B\u000f\b\u0003\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\u0002\u0010\u0005J\b\u0010\u0011\u001a\u00020\u0012H\u0014J\u0010\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\f8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\f8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0010\u0010\u000eR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/communication/usb/Bes2BikeConnectionStateServiceImpl;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BikeConnectionStateService;",
         "usbControl",
         "Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/api/UsbControlService;",
         "(Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/api/UsbControlService;)V",
         "_bes2Bike",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "",
         "_bes2Pid",
         "",
         "bes2Bike",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "getBes2Bike",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "bes2Pid",
         "getBes2Pid",
         "doInit",
         "",
         "isBes2Bike",
         "usbDevice",
         "Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/api/UsbDevice;",
         "Companion",
         "eds-adapter-bes2"
   }
)
public final class Bes2BikeConnectionStateServiceImpl extends AbstractService implements Bes2BikeConnectionStateService {
   @NotNull
   public static final Bes2BikeConnectionStateServiceImpl.Companion Companion = new Bes2BikeConnectionStateServiceImpl.Companion(null);
   @NotNull
   private final UsbControlService usbControl;
   @NotNull
   private final MutableStateFlow<Short> _bes2Pid;
   @NotNull
   private final MutableStateFlow<Boolean> _bes2Bike;
   private static final Logger LOGGER = LoggerFactory.getLogger(Bes2BikeConnectionStateServiceImpl.class);

   @Inject
   private Bes2BikeConnectionStateServiceImpl(UsbControlService usbControl) {
      super(CollectionsKt.listOf(usbControl));
      this.usbControl = usbControl;
      this._bes2Pid = AbstractService.Companion.state();
      this._bes2Bike = AbstractService.Companion.state(false);
   }

   @NotNull
   @Override
   public StateFlow<Short> getBes2Pid() {
      return FlowKt.asStateFlow(this._bes2Pid);
   }

   @NotNull
   @Override
   public StateFlow<Boolean> getBes2Bike() {
      return FlowKt.asStateFlow(this._bes2Bike);
   }

   private final boolean isBes2Bike(UsbDevice usbDevice) {
      return 4236 == usbDevice.getVid()
         && usbDevice.getDeviceType() == DeviceType.HID
         && Bes2BikeConnectionStateService.Companion.getBoschBes2PidList().contains(Integer.valueOf(usbDevice.getPid()));
   }

   @Override
   protected void doInit() {
      FlowKt.launchIn(FlowKt.onEach(this.usbControl.getUsbEvent(), new Bes2BikeConnectionStateServiceImpl.doInit$1(this, null)), this.getScope());
      this.usbControl.getUsbDevices(DeviceType.HID).handle(EitherUtils.log(LOGGER), lp$0 -> Bes2BikeConnectionStateServiceImpl.doInit$lambda$3(this, (java.util.stream.Stream)lp$0));
   }

   private static final boolean doInit$lambda$3$lambda$0(Bes2BikeConnectionStateServiceImpl this$0, UsbDevice usbDevice) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullExpressionValue(usbDevice, "usbDevice");
      return this$0.isBes2Bike(usbDevice);
   }

   private static final void doInit$lambda$3$lambda$1(Bes2BikeConnectionStateServiceImpl this$0, UsbDevice usbDevice) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      this$0._bes2Pid.setValue(usbDevice.getPid());
      this$0._bes2Bike.setValue(true);
   }

   private static final void doInit$lambda$3$lambda$2(Bes2BikeConnectionStateServiceImpl this$0) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      this$0._bes2Pid.setValue(null);
      this$0._bes2Bike.setValue(false);
   }

   private static final void doInit$lambda$3(Bes2BikeConnectionStateServiceImpl this$0, Stream usbDevices) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter(usbDevices, "usbDevices");
      usbDevices.filter(lp$0 -> Bes2BikeConnectionStateServiceImpl.doInit$lambda$3$lambda$0(this$0, (com.bosch.ebike.diagnostic.base.domain.communication.usb.api.UsbDevice)lp$0))
         .findFirst()
         .ifPresentOrElse(lp$0 -> Bes2BikeConnectionStateServiceImpl.doInit$lambda$3$lambda$1(this$0, (com.bosch.ebike.diagnostic.base.domain.communication.usb.api.UsbDevice)lp$0), () -> Bes2BikeConnectionStateServiceImpl.doInit$lambda$3$lambda$2(this$0));
   }

   // Kotlin-Accessor access$getLOGGER$cp() entfernt: in Java nicht übersetzbar, weil AbstractService.access$getLOGGER$cp()
   // static final ist (Verbergen verboten). Aufrufer in dieser Klasse greifen direkt auf LOGGER zu (gleiches Objekt).

   public static final boolean access$isBes2Bike(Bes2BikeConnectionStateServiceImpl $this, UsbDevice usbDevice) {
      return $this.isBes2Bike(usbDevice);
   }

   public static final MutableStateFlow access$get_bes2Pid$p(Bes2BikeConnectionStateServiceImpl $this) {
      return $this._bes2Pid;
   }

   public static final MutableStateFlow access$get_bes2Bike$p(Bes2BikeConnectionStateServiceImpl $this) {
      return $this._bes2Bike;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/communication/usb/Bes2BikeConnectionStateServiceImpl$Companion;",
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
      f = "Bes2BikeConnectionStateServiceImpl.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.communication.usb.Bes2BikeConnectionStateServiceImpl$doInit$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "event", "Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/api/UsbEventData;"}
   )
   static final class doInit$1 extends SuspendLambda implements Function2<UsbEventData, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final Bes2BikeConnectionStateServiceImpl this$0;

      doInit$1(Bes2BikeConnectionStateServiceImpl $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               UsbEventData event = (UsbEventData)this.L$0;
               Bes2BikeConnectionStateServiceImpl.LOGGER.info("Received USB event: '{}'", event);
               boolean isConnected = event.getEventType() == UsbEventType.CONNECTED;
               Bes2BikeConnectionStateServiceImpl self = this.this$0;
               UsbDevice usbDevice = event.getUsbDevice();
               Intrinsics.checkNotNullExpressionValue(usbDevice, "event.usbDevice");
               if (Bes2BikeConnectionStateServiceImpl.access$isBes2Bike(self, usbDevice)) {
                  Bes2BikeConnectionStateServiceImpl.LOGGER.info("BES2 bike detected with connect state: '{}'", Boxing.boxBoolean(isConnected));
                  Bes2BikeConnectionStateServiceImpl.access$get_bes2Pid$p(this.this$0)
                     .setValue(isConnected ? Boxing.boxShort(event.getUsbDevice().getPid()) : null);
                  Bes2BikeConnectionStateServiceImpl.access$get_bes2Bike$p(this.this$0).setValue(Boxing.boxBoolean(isConnected));
               }

               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         Bes2BikeConnectionStateServiceImpl.doInit$1 continuation = new Bes2BikeConnectionStateServiceImpl.doInit$1(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation)continuation;
      }

      @Nullable
      public final Object invoke(@NotNull UsbEventData p1, @Nullable Continuation<? super Unit> p2) {
         return ((Bes2BikeConnectionStateServiceImpl.doInit$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }
}
