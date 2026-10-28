package com.bosch.ebike.diagnostic.communication.bike3.usb.api;

import com.bosch.ebike.diagnostic.base.domain.communication.usb.api.UsbControlService;
import com.bosch.ebike.diagnostic.base.domain.communication.usb.api.UsbDevice;
import com.bosch.ebike.diagnostic.base.domain.communication.usb.api.UsbEventData;
import com.bosch.ebike.diagnostic.base.domain.communication.usb.api.UsbIdentifier;
import com.bosch.ebike.diagnostic.base.domain.communication.usb.api.UsbDevice.DeviceType;
import com.bosch.ebike.diagnostic.base.domain.communication.usb.api.UsbEventData.UsbEventType;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.communication.bike3.usb.impl.BrcParticipant;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.util.Collection;
import java.util.List;
import java.util.stream.Stream;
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
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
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
   d1 = "\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\b\u0010\u001d\u001a\u00020\u001eH\u0014J\u0010\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020!H\u0002R\u001a\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00108F\u00a2\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u00108F\u00a2\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u00108F\u00a2\u0006\u0006\u001a\u0004\b\u0016\u0010\u0012R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u00108F\u00a2\u0006\u0006\u001a\u0004\b\u0018\u0010\u0012R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001a8F\u00a2\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006#",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/bike3/usb/api/BrcService;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "usbControl",
         "Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/api/UsbControlService;",
         "(Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/api/UsbControlService;)V",
         "_brcBootloaders",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "",
         "",
         "_brcCount",
         "_brcCountApplication",
         "_brcCountBootloader",
         "_usbChange",
         "Lkotlinx/coroutines/flow/MutableSharedFlow;",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/usb/api/Brc$BrcUsbEventType;",
         "brcBootloaders",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "getBrcBootloaders",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "brcCount",
         "getBrcCount",
         "brcCountApplication",
         "getBrcCountApplication",
         "brcCountBootloader",
         "getBrcCountBootloader",
         "usbChange",
         "Lkotlinx/coroutines/flow/SharedFlow;",
         "getUsbChange",
         "()Lkotlinx/coroutines/flow/SharedFlow;",
         "doInit",
         "",
         "handleUsbEvent",
         "e",
         "Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/api/UsbEventData;",
         "Companion",
         "eds-communication-bike3"
   }
)
public final class BrcService extends AbstractService {
   @NotNull
   public static final BrcService.Companion Companion = new BrcService.Companion(null);
   @NotNull
   private final UsbControlService usbControl;
   @NotNull
   private final MutableStateFlow<Integer> _brcCount;
   @NotNull
   private final MutableStateFlow<Integer> _brcCountApplication;
   @NotNull
   private final MutableStateFlow<Integer> _brcCountBootloader;
   @NotNull
   private final MutableStateFlow<List<Integer>> _brcBootloaders;
   @NotNull
   private final MutableSharedFlow<Brc.BrcUsbEventType> _usbChange;
   private static final Logger LOGGER = LoggerFactory.getLogger(BrcParticipant.class);

   @Inject
   public BrcService(@NotNull UsbControlService usbControl) {
      super(CollectionsKt.listOf(usbControl));
      Intrinsics.checkNotNullParameter(usbControl, "usbControl");
      this.usbControl = usbControl;
      this._brcCount = AbstractService.Companion.state(0);
      this._brcCountApplication = AbstractService.Companion.state(0);
      this._brcCountBootloader = AbstractService.Companion.state(0);
      this._brcBootloaders = AbstractService.Companion.state(CollectionsKt.emptyList());
      this._usbChange = AbstractService.Companion.event();
   }

   @NotNull
   public final StateFlow<Integer> getBrcCount() {
      return FlowKt.asStateFlow(this._brcCount);
   }

   @NotNull
   public final StateFlow<Integer> getBrcCountApplication() {
      return FlowKt.asStateFlow(this._brcCountApplication);
   }

   @NotNull
   public final StateFlow<Integer> getBrcCountBootloader() {
      return FlowKt.asStateFlow(this._brcCountBootloader);
   }

   @NotNull
   public final StateFlow<List<Integer>> getBrcBootloaders() {
      return FlowKt.asStateFlow(this._brcBootloaders);
   }

   @NotNull
   public final SharedFlow<Brc.BrcUsbEventType> getUsbChange() {
      return FlowKt.asSharedFlow(this._usbChange);
   }

   @Override
   protected void doInit() {
      this.usbControl.getUsbDevices(DeviceType.BRC).handle(EitherUtils.log(LOGGER), devices -> BrcService.doInit$lambda$2(this, devices));
      FlowKt.launchIn(FlowKt.onEach(this.usbControl.getUsbEvent(), new BrcService.doInit$2(this, null)), this.getScope());
   }

   private final void handleUsbEvent(UsbEventData e) {
      LOGGER.info("Received USB event: {}", e);
      if (e.getUsbDevice().getVid() == 4236 && e.getUsbDevice().getDeviceType() == DeviceType.BRC) {
         LOGGER.info("BES3 bike connection state change: '{}'", e.getEventType());
         if (e.getEventType() == UsbEventType.CONNECTED) {
            if (UsbIdentifier.getBrcApplicationPids().contains(Integer.valueOf(e.getUsbDevice().getPid()))) {
               KotlinBruecke.BuildersKt_runBlocking$default(null, new BrcService.handleUsbEvent$1(this, null), 1, null);
               MutableStateFlow $this$update$iv = this._brcCount;
               int $i$f$update = 0;

               Object prevValue$iv;
               Object nextValue$iv;
               do {
                  prevValue$iv = $this$update$iv.getValue();
                  nextValue$iv = ((Number)prevValue$iv).intValue();
                  int $i$a$$update$BrcService$handleUsbEvent$2 = 0;
                  nextValue$iv = Integer.valueOf(((Number)nextValue$iv).intValue() + 1);
               } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));

               $this$update$iv = this._brcCountApplication;
               $i$f$update = 0;

               do {
                  prevValue$iv = $this$update$iv.getValue();
                  nextValue$iv = ((Number)prevValue$iv).intValue();
                  int $i$a$$update$BrcService$handleUsbEvent$3 = 0;
                  nextValue$iv = Integer.valueOf(((Number)nextValue$iv).intValue() + 1);
               } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
            } else if (UsbIdentifier.getBrcBootloaderPids().contains(Integer.valueOf(e.getUsbDevice().getPid()))) {
               KotlinBruecke.BuildersKt_runBlocking$default(null, new BrcService.handleUsbEvent$4(this, null), 1, null);
               MutableStateFlow $this$update$iv = this._brcCount;
               int $i$f$update = 0;

               Object prevValue$iv;
               Object nextValue$iv;
               do {
                  prevValue$iv = $this$update$iv.getValue();
                  nextValue$iv = ((Number)prevValue$iv).intValue();
                  int $i$a$$update$BrcService$handleUsbEvent$5 = 0;
                  nextValue$iv = Integer.valueOf(((Number)nextValue$iv).intValue() + 1);
               } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));

               $this$update$iv = this._brcCountBootloader;
               $i$f$update = 0;

               do {
                  prevValue$iv = $this$update$iv.getValue();
                  nextValue$iv = ((Number)prevValue$iv).intValue();
                  int $i$a$$update$BrcService$handleUsbEvent$6 = 0;
                  nextValue$iv = Integer.valueOf(((Number)nextValue$iv).intValue() + 1);
               } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));

               $this$update$iv = this._brcBootloaders;
               $i$f$update = 0;

               do {
                  prevValue$iv = $this$update$iv.getValue();
                  nextValue$iv = (List)prevValue$iv;
                  int $i$a$$update$BrcService$handleUsbEvent$7 = 0;
                  nextValue$iv = CollectionsKt.plus((Collection<? extends Integer>)nextValue$iv, Integer.valueOf(e.getUsbDevice().getPid()));
               } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
            }
         } else if (UsbIdentifier.getBrcApplicationPids().contains(Integer.valueOf(e.getUsbDevice().getPid()))) {
            KotlinBruecke.BuildersKt_runBlocking$default(null, new BrcService.handleUsbEvent$8(this, null), 1, null);
            MutableStateFlow $this$update$iv = this._brcCount;
            int $i$f$update = 0;

            Object prevValue$iv;
            Object nextValue$iv;
            do {
               prevValue$iv = $this$update$iv.getValue();
               nextValue$iv = ((Number)prevValue$iv).intValue();
               int $i$a$$update$BrcService$handleUsbEvent$9 = 0;
               nextValue$iv = Integer.valueOf(((Number)nextValue$iv).intValue() - 1);
            } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));

            $this$update$iv = this._brcCountApplication;
            $i$f$update = 0;

            do {
               prevValue$iv = $this$update$iv.getValue();
               nextValue$iv = ((Number)prevValue$iv).intValue();
               int $i$a$$update$BrcService$handleUsbEvent$10 = 0;
               nextValue$iv = Integer.valueOf(((Number)nextValue$iv).intValue() - 1);
            } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
         } else if (UsbIdentifier.getBrcBootloaderPids().contains(Integer.valueOf(e.getUsbDevice().getPid()))) {
            KotlinBruecke.BuildersKt_runBlocking$default(null, new BrcService.handleUsbEvent$11(this, null), 1, null);
            MutableStateFlow $this$update$iv = this._brcCount;
            int $i$f$update = 0;

            Object prevValue$iv;
            Object nextValue$iv;
            do {
               prevValue$iv = $this$update$iv.getValue();
               nextValue$iv = ((Number)prevValue$iv).intValue();
               int $i$a$$update$BrcService$handleUsbEvent$12 = 0;
               nextValue$iv = Integer.valueOf(((Number)nextValue$iv).intValue() - 1);
            } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));

            $this$update$iv = this._brcCountBootloader;
            $i$f$update = 0;

            do {
               prevValue$iv = $this$update$iv.getValue();
               nextValue$iv = ((Number)prevValue$iv).intValue();
               int $i$a$$update$BrcService$handleUsbEvent$13 = 0;
               nextValue$iv = Integer.valueOf(((Number)nextValue$iv).intValue() - 1);
            } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));

            $this$update$iv = this._brcBootloaders;
            $i$f$update = 0;

            do {
               prevValue$iv = $this$update$iv.getValue();
               nextValue$iv = (List)prevValue$iv;
               int $i$a$$update$BrcService$handleUsbEvent$14 = 0;
               nextValue$iv = CollectionsKt.minus((Iterable<? extends Integer>)nextValue$iv, Integer.valueOf(e.getUsbDevice().getPid()));
            } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
         }

         LOGGER.info("# BRCs in Application: {}", this.getBrcCountApplication().getValue());
         LOGGER.info("# BRCs in Bootloader: {}", this.getBrcCountBootloader().getValue());
         LOGGER.info("# BRCs in Total: {}", this.getBrcCount().getValue());
      }
   }

   private static final UsbEventData doInit$lambda$2$lambda$0(UsbDevice it) {
      return new UsbEventData(UsbEventType.CONNECTED, it);
   }

   private static final void doInit$lambda$2$lambda$1(BrcService this$0, UsbEventData it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullExpressionValue(it, "it");
      this$0.handleUsbEvent(it);
   }

   private static final void doInit$lambda$2(BrcService this$0, Stream<UsbDevice> devices) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      devices.map(it -> BrcService.doInit$lambda$2$lambda$0(it)).forEach(it -> BrcService.doInit$lambda$2$lambda$1(this$0, it));
   }

   public static final void access$handleUsbEvent(BrcService $this, UsbEventData e) {
      $this.handleUsbEvent(e);
   }

   public static final MutableSharedFlow access$get_usbChange$p(BrcService $this) {
      return $this._usbChange;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/bike3/usb/api/BrcService$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "eds-communication-bike3"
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
      f = "BrcService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.communication.bike3.usb.api.BrcService$doInit$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/api/UsbEventData;"}
   )
   static final class doInit$2 extends SuspendLambda implements Function2<UsbEventData, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final BrcService this$0;

      doInit$2(BrcService $receiver, Continuation $completion) {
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
               BrcService.access$handleUsbEvent(this.this$0, it);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         BrcService.doInit$2 var3 = new BrcService.doInit$2(this.this$0, $completion);
         var3.L$0 = value;
         return var3;
      }

      @Nullable
      public final Object invoke(@NotNull UsbEventData p1, @Nullable Continuation<? super Unit> p2) {
         return ((BrcService.doInit$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "BrcService.kt",
      l = 74,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.communication.bike3.usb.api.BrcService$handleUsbEvent$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class handleUsbEvent$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      final BrcService this$0;

      handleUsbEvent$1(BrcService $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               MutableSharedFlow var10000 = BrcService.access$get_usbChange$p(this.this$0);
               Brc.BrcUsbEventType var10001 = Brc.BrcUsbEventType.APPLICATION;
               Continuation var10002 = this;
               this.label = 1;
               if (var10000.emit(var10001, var10002) == var2) {
                  return var2;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return new BrcService.handleUsbEvent$1(this.this$0, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((BrcService.handleUsbEvent$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "BrcService.kt",
      l = 95,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.communication.bike3.usb.api.BrcService$handleUsbEvent$11"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class handleUsbEvent$11 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      final BrcService this$0;

      handleUsbEvent$11(BrcService $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               MutableSharedFlow var10000 = BrcService.access$get_usbChange$p(this.this$0);
               Brc.BrcUsbEventType var10001 = Brc.BrcUsbEventType.DISCONNECTED;
               Continuation var10002 = this;
               this.label = 1;
               if (var10000.emit(var10001, var10002) == var2) {
                  return var2;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return new BrcService.handleUsbEvent$11(this.this$0, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((BrcService.handleUsbEvent$11)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "BrcService.kt",
      l = 80,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.communication.bike3.usb.api.BrcService$handleUsbEvent$4"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class handleUsbEvent$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      final BrcService this$0;

      handleUsbEvent$4(BrcService $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               MutableSharedFlow var10000 = BrcService.access$get_usbChange$p(this.this$0);
               Brc.BrcUsbEventType var10001 = Brc.BrcUsbEventType.BOOTLOADER;
               Continuation var10002 = this;
               this.label = 1;
               if (var10000.emit(var10001, var10002) == var2) {
                  return var2;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return new BrcService.handleUsbEvent$4(this.this$0, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((BrcService.handleUsbEvent$4)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "BrcService.kt",
      l = 89,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.communication.bike3.usb.api.BrcService$handleUsbEvent$8"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class handleUsbEvent$8 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      final BrcService this$0;

      handleUsbEvent$8(BrcService $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               MutableSharedFlow var10000 = BrcService.access$get_usbChange$p(this.this$0);
               Brc.BrcUsbEventType var10001 = Brc.BrcUsbEventType.DISCONNECTED;
               Continuation var10002 = this;
               this.label = 1;
               if (var10000.emit(var10001, var10002) == var2) {
                  return var2;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return new BrcService.handleUsbEvent$8(this.this$0, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((BrcService.handleUsbEvent$8)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }
}
