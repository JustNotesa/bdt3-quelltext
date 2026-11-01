package com.bosch.ebike.diagnostic.base.domain.framework.usb.control;

import com.bosch.ebike.diagnostic.base.domain.communication.usb.api.UsbControlService;
import com.bosch.ebike.diagnostic.base.domain.communication.usb.api.UsbDevice;
import com.bosch.ebike.diagnostic.base.domain.communication.usb.api.UsbEventData;
import com.bosch.ebike.diagnostic.base.domain.communication.usb.impl.winusb.WinUsb;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.usb.UsbControl;
import com.bosch.ebike.diagnostic.common.bus.legacy.LegacyParticipant;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.util.stream.Stream;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/usb/control/UsbControlParticipant;",
         "Lcom/bosch/ebike/diagnostic/common/bus/legacy/LegacyParticipant;",
         "delegate",
         "Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/api/UsbControlService;",
         "(Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/api/UsbControlService;)V",
         "doInit",
         "",
         "eds-communication"
   }
)
public class UsbControlParticipant extends LegacyParticipant {
   @NotNull
   private final UsbControlService delegate;

   @Inject
   public UsbControlParticipant(@NotNull UsbControlService delegate) {
      super(UsbControl.INSTANCE, CollectionsKt.emptyList());
      Intrinsics.checkNotNullParameter(delegate, "delegate");
      this.delegate = delegate;
   }

   @Override
   protected void doInit() {
      this.afterInitialization(this.delegate, () -> UsbControlParticipant.doInit$lambda$0(this));
   }

   private static final void doInit$lambda$0(UsbControlParticipant this$0) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      this$0.registerMethod(UsbControl.Methods.GetUsbDevices.INSTANCE, new UsbControlParticipant.doInit$1$1(this$0));
      this$0.registerMethod(UsbControl.Methods.GetUsbSerialNumbers.INSTANCE, new UsbControlParticipant.doInit$1$2(this$0));
      this$0.registerMethodWrapped(UsbControl.Methods.GetUsbHardwareInterface.INSTANCE, new UsbControlParticipant.doInit$1$3(this$0));
      FlowKt.launchIn(FlowKt.onEach(this$0.delegate.getUsbEvent(), new UsbControlParticipant.doInit$1$4(this$0, null)), this$0.getScope());
   }

   public static final UsbControlService access$getDelegate$p(UsbControlParticipant $this) {
      return $this.delegate;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00012\u0006\u0010\u0005\u001a\u00020\u0006H\n\u00a2\u0006\u0002\b\u0007",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "Ljava/util/stream/Stream;",
            "Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/api/UsbDevice;",
            "deviceType",
            "Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/api/UsbDevice$DeviceType;",
            "invoke"
      }
   )
   static final class doInit$1$1
      extends Lambda<Either<ErrorResult, Stream<UsbDevice>>>
      implements Function1<UsbDevice.DeviceType, Either<ErrorResult, Stream<UsbDevice>>> {
      final UsbControlParticipant this$0;

      doInit$1$1(UsbControlParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<ErrorResult, Stream<UsbDevice>> invoke(@NotNull UsbDevice.DeviceType deviceType) {
         Intrinsics.checkNotNullParameter(deviceType, "deviceType");
         return UsbControlParticipant.access$getDelegate$p(this.this$0).getUsbDevices(deviceType);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\n\n\u0000\u0010\u0000\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006H\n\u00a2\u0006\u0002\b\b",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "Ljava/util/stream/Stream;",
            "",
            "<name for destructuring parameter 0>",
            "Lkotlin/Pair;",
            "",
            "invoke"
      }
   )
   static final class doInit$1$2
      extends Lambda<Either<ErrorResult, Stream<String>>>
      implements Function1<Pair<? extends Short, ? extends Short>, Either<ErrorResult, Stream<String>>> {
      final UsbControlParticipant this$0;

      doInit$1$2(UsbControlParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<ErrorResult, Stream<String>> invoke(@NotNull Pair<? extends Short, ? extends Short> vidPidPair) {
         Intrinsics.checkNotNullParameter(vidPidPair, "<name for destructuring parameter 0>");
         short vid = ((Number)vidPidPair.component1()).shortValue();
         short pid = ((Number)vidPidPair.component2()).shortValue();
         return UsbControlParticipant.access$getDelegate$p(this.this$0).getUsbSerialNumbers(vid, pid);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/impl/winusb/WinUsb;",
            "it",
            "",
            "invoke",
            "(Lkotlin/Unit;)Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/impl/winusb/WinUsb;"
      }
   )
   static final class doInit$1$3 extends Lambda<WinUsb> implements Function1<Unit, WinUsb> {
      final UsbControlParticipant this$0;

      doInit$1$3(UsbControlParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final WinUsb invoke(@NotNull Unit it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return UsbControlParticipant.access$getDelegate$p(this.this$0).getUsbHardwareInterface();
      }
   }

   @DebugMetadata(
      f = "UsbControlParticipant.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.base.domain.framework.usb.control.UsbControlParticipant$doInit$1$4"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/api/UsbEventData;"}
   )
   static final class doInit$1$4 extends SuspendLambda implements Function2<UsbEventData, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final UsbControlParticipant this$0;

      doInit$1$4(UsbControlParticipant $receiver, Continuation $completion) {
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
               this.this$0.getBus().publish(UsbControl.Events.UsbEvent.INSTANCE, it);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         UsbControlParticipant.doInit$1$4 continuation = new UsbControlParticipant.doInit$1$4(this.this$0, $completion);
         continuation.L$0 = value;
         return continuation;
      }

      @Nullable
      public final Object invoke(@NotNull UsbEventData p1, @Nullable Continuation<? super Unit> p2) {
         return ((UsbControlParticipant.doInit$1$4)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }
}
