package com.bosch.ebike.diagnostic.communication.bct.bes3;

import com.bosch.ebike.diagnostic.base.domain.communication.simpleprotocol.SimpleProtocolTransport;
import com.bosch.ebike.diagnostic.base.domain.communication.simpleprotocol.usb.SimpleProtocolWinUsbAdapter;
import com.bosch.ebike.diagnostic.base.domain.communication.usb.api.UsbControlService;
import com.bosch.ebike.diagnostic.base.domain.communication.usb.api.UsbDevice;
import com.bosch.ebike.diagnostic.base.domain.communication.usb.api.UsbEventData;
import com.bosch.ebike.diagnostic.base.domain.communication.usb.api.UsbDevice.DeviceType;
import com.bosch.ebike.diagnostic.base.domain.communication.usb.api.UsbEventData.UsbEventType;
import com.bosch.ebike.diagnostic.base.domain.communication.usb.impl.winusb.WinUsb;
import com.bosch.ebike.diagnostic.base.domain.communication.usb.settings.UsbSetting;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.communication.bct.bes3.connectionstate.Bes3BctConnectionState;
import com.bosch.ebike.diagnostic.communication.bct.bes3.connectionstate.Bes3BctConnectionStateListener;
import com.bosch.ebike.diagnostic.communication.bct.bes3.connectionstate.Bes3BctConnectionStateProvider;
import com.google.inject.Inject;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Stream;
import kotlin.ExperimentalStdlibApi;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00182\u00020\u00012\u00020\u0002:\u0001\u0018B\u0017\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\nH\u0016J\b\u0010\u0012\u001a\u00020\u0010H\u0014J\b\u0010\u0013\u001a\u00020\u0010H\u0016J\u0010\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0016H\u0002R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0019",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/bct/bes3/BctUsbHandler;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "Lcom/bosch/ebike/diagnostic/communication/bct/bes3/connectionstate/Bes3BctConnectionStateProvider;",
         "settings",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "usbControl",
         "Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/api/UsbControlService;",
         "(Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/api/UsbControlService;)V",
         "connectionStateListener",
         "",
         "Lcom/bosch/ebike/diagnostic/communication/bct/bes3/connectionstate/Bes3BctConnectionStateListener;",
         "simpleProtocolWinUsbAdapters",
         "",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/communication/simpleprotocol/usb/SimpleProtocolWinUsbAdapter;",
         "addBctConnectionStateListener",
         "",
         "bctConnectionStateListener",
         "doInit",
         "doShutdown",
         "handleUsbEvent",
         "usbEvent",
         "Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/api/UsbEventData;",
         "updateConnectionStateListeners",
         "Companion",
         "eds-communication-bct"
   }
)
@ExperimentalStdlibApi
public final class BctUsbHandler extends AbstractService implements Bes3BctConnectionStateProvider {
   @NotNull
   public static final BctUsbHandler.Companion Companion = new BctUsbHandler.Companion(null);
   @NotNull
   private final UsbControlService usbControl;
   @NotNull
   private final List<Bes3BctConnectionStateListener> connectionStateListener;
   @NotNull
   private final Map<String, SimpleProtocolWinUsbAdapter> simpleProtocolWinUsbAdapters;
   @NotNull
   private static final Logger LOGGER;
   private static boolean detectBrcInBootloaderAsBct;

   @Inject
   public BctUsbHandler(@NotNull Settings settings, @NotNull UsbControlService usbControl) {
      super(CollectionsKt.listOf(usbControl));
      Intrinsics.checkNotNullParameter(settings, "settings");
      Intrinsics.checkNotNullParameter(usbControl, "usbControl");
      this.usbControl = usbControl;
      detectBrcInBootloaderAsBct = settings.get(UsbSetting.detectBrcInBootloaderAsBct);
      this.connectionStateListener = new ArrayList<>();
      this.simpleProtocolWinUsbAdapters = new LinkedHashMap<>();
   }

   @Override
   public void addBctConnectionStateListener(@NotNull Bes3BctConnectionStateListener bctConnectionStateListener) {
      Intrinsics.checkNotNullParameter(bctConnectionStateListener, "bctConnectionStateListener");
      this.connectionStateListener.add(bctConnectionStateListener);
   }

   @Override
   protected void doInit() {
      FlowKt.launchIn(FlowKt.onEach(this.usbControl.getUsbEvent(), new BctUsbHandler.doInit$1(this, null)), this.getScope());
      this.usbControl.getUsbDevices(DeviceType.BCT).handle(EitherUtils.log(LOGGER), devices -> BctUsbHandler.doInit$lambda$2(this, devices));
   }

   @Override
   public void doShutdown() {
      this.connectionStateListener.clear();
      Map $this$forEach$iv = this.simpleProtocolWinUsbAdapters;
      int $i$f$forEach = 0;

      for (Object element$iv0 : $this$forEach$iv.entrySet()) {
         Entry element$iv = (Entry)element$iv0;
         Entry adapter = element$iv;
         int $i$a$$forEach$BctUsbHandler$doShutdown$1 = 0;
         ((SimpleProtocolWinUsbAdapter)adapter.getValue()).closeUsbDevice();
      }
   }

   private final void handleUsbEvent(UsbEventData usbEvent) {
      if (usbEvent.getUsbDevice().getDeviceType() == DeviceType.BCT) {
         if (usbEvent.getEventType() == UsbEventType.CONNECTED) {
            WinUsb winUsb = this.usbControl.getUsbHardwareInterface();
            String var10003 = usbEvent.getUsbDevice().getDevicePath();
            Intrinsics.checkNotNullExpressionValue(var10003, "usbEvent.usbDevice.devicePath");
            SimpleProtocolWinUsbAdapter newAdapter = new SimpleProtocolWinUsbAdapter(winUsb, var10003, detectBrcInBootloaderAsBct);
            newAdapter.openUsbDevice();
            Map var4 = this.simpleProtocolWinUsbAdapters;
            String var10000 = usbEvent.getUsbDevice().getDevicePath();
            Intrinsics.checkNotNullExpressionValue(var10000, "usbEvent.usbDevice.devicePath");
            var4.put(var10000, newAdapter);
            this.updateConnectionStateListeners(usbEvent);
         } else {
            SimpleProtocolWinUsbAdapter var5 = this.simpleProtocolWinUsbAdapters.get(usbEvent.getUsbDevice().getDevicePath());
            if (var5 != null) {
               var5.closeUsbDevice();
            }

            this.updateConnectionStateListeners(usbEvent);
            this.simpleProtocolWinUsbAdapters.remove(usbEvent.getUsbDevice().getDevicePath());
         }
      }
   }

   private final void updateConnectionStateListeners(UsbEventData usbEvent) {
      Iterable $this$forEach$iv = this.connectionStateListener;
      int $i$f$forEach = 0;

      for (Object element$iv : $this$forEach$iv) {
         Bes3BctConnectionStateListener listener = (Bes3BctConnectionStateListener)element$iv;
         int $i$a$$forEach$BctUsbHandler$updateConnectionStateListeners$1 = 0;
         boolean var10003 = usbEvent.getEventType().getValue();
         String var10004 = usbEvent.getUsbDevice().getDevicePath();
         Intrinsics.checkNotNullExpressionValue(var10004, "usbEvent.usbDevice.devicePath");
         Object var10005 = this.simpleProtocolWinUsbAdapters.get(usbEvent.getUsbDevice().getDevicePath());
         Intrinsics.checkNotNull(
            var10005, "null cannot be cast to non-null type com.bosch.ebike.diagnostic.base.domain.communication.simpleprotocol.SimpleProtocolTransport"
         );
         listener.bctConnectionStateChanged(new Bes3BctConnectionState(var10003, var10004, (SimpleProtocolTransport)var10005));
      }
   }

   private static final UsbEventData doInit$lambda$2$lambda$0(UsbDevice device) {
      Intrinsics.checkNotNullParameter(device, "device");
      return new UsbEventData(UsbEventType.CONNECTED, device);
   }

   private static final void doInit$lambda$2$lambda$1(BctUsbHandler this$0, UsbEventData e) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter(e, "e");
      this$0.handleUsbEvent(e);
   }

   private static final void doInit$lambda$2(BctUsbHandler this$0, Stream devices) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      devices.map(device -> BctUsbHandler.doInit$lambda$2$lambda$0((UsbDevice)device)).forEach(e -> BctUsbHandler.doInit$lambda$2$lambda$1(this$0, (UsbEventData)e));
   }

   // Original: public static final access$getLOGGER$cp() – in Java nicht möglich (verdeckt static final aus AbstractService)
   private static final Logger access$getLOGGER$cp$BctUsbHandler() {
      return LOGGER;
   }

   public static final boolean access$getDetectBrcInBootloaderAsBct$cp() {
      return detectBrcInBootloaderAsBct;
   }

   public static final void access$setDetectBrcInBootloaderAsBct$cp(boolean $set$$$) {
      detectBrcInBootloaderAsBct = $set$$$;
   }

   public static final void access$handleUsbEvent(BctUsbHandler $this, UsbEventData usbEvent) {
      $this.handleUsbEvent(usbEvent);
   }

   static {
      Logger var10000 = LoggerFactory.getLogger(BctUsbHandler.class);
      Intrinsics.checkNotNullExpressionValue(var10000, "getLogger(BctUsbHandler::class.java)");
      LOGGER = var10000;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f\u00a8\u0006\r",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/bct/bes3/BctUsbHandler$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "getLOGGER",
            "()Lorg/slf4j/Logger;",
            "detectBrcInBootloaderAsBct",
            "",
            "getDetectBrcInBootloaderAsBct",
            "()Z",
            "setDetectBrcInBootloaderAsBct",
            "(Z)V",
            "eds-communication-bct"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final Logger getLOGGER() {
         return BctUsbHandler.access$getLOGGER$cp$BctUsbHandler();
      }

      public final boolean getDetectBrcInBootloaderAsBct() {
         return BctUsbHandler.access$getDetectBrcInBootloaderAsBct$cp();
      }

      public final void setDetectBrcInBootloaderAsBct(boolean $set$$$) {
         BctUsbHandler.access$setDetectBrcInBootloaderAsBct$cp($set$$$);
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @DebugMetadata(
      f = "BctUsbHandler.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.communication.bct.bes3.BctUsbHandler$doInit$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/api/UsbEventData;"}
   )
   static final class doInit$1 extends SuspendLambda implements Function2<UsbEventData, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final BctUsbHandler this$0;

      doInit$1(BctUsbHandler $receiver, Continuation $completion) {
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
               UsbEventData it = (UsbEventData)this.L$0;
               BctUsbHandler.access$handleUsbEvent(this.this$0, it);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         BctUsbHandler.doInit$1 var3 = new BctUsbHandler.doInit$1(this.this$0, $completion);
         var3.L$0 = value;
         return var3;
      }

      @Nullable
      public final Object invoke(@NotNull UsbEventData p1, @Nullable Continuation<? super Unit> p2) {
         return ((BctUsbHandler.doInit$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }
}
