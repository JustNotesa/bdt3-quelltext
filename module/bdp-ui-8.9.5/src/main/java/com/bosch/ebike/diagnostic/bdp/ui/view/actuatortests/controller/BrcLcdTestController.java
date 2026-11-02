package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.controller;

import com.bosch.ebike.bes3.messagebus.LcdTestModeEnumType.LcdTestModeEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.google.inject.Inject;
import com.google.inject.name.Named;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\b\u0010\t\u001a\u00020\nH\u0002J\u0006\u0010\u000b\u001a\u00020\nJ\u0006\u0010\f\u001a\u00020\nJ\b\u0010\r\u001a\u00020\u000eH\u0002J\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/actuatortests/controller/BrcLcdTestController;",
         "",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "scope",
         "Lkotlinx/coroutines/CoroutineScope;",
         "(Lcom/bosch/ebike/diagnostic/common/bus/Bus;Lkotlinx/coroutines/CoroutineScope;)V",
         "job",
         "Lkotlinx/coroutines/Job;",
         "setLcdTestMode",
         "",
         "startTest",
         "stopTest",
         "switchColor",
         "Lcom/bosch/ebike/bes3/messagebus/LcdTestModeEnumType$LcdTestModeEnum;",
         "timerFlow",
         "Lkotlinx/coroutines/flow/Flow;",
         "Companion",
         "bdp-ui"
   }
)
public final class BrcLcdTestController {
   @NotNull
   public static final BrcLcdTestController.Companion Companion = new BrcLcdTestController.Companion(null);
   @NotNull
   private final Bus bus;
   @NotNull
   private final CoroutineScope scope;
   @Nullable
   private Job job;
   private static final Logger LOGGER = LoggerFactory.getLogger(BrcLcdTestController.class);
   private static final int CYCLE_TIME = 5000;

   @Inject
   public BrcLcdTestController(@NotNull Bus bus, @Named("CoroutineScope_DefaultScope") @NotNull CoroutineScope scope) {
      super();
      Intrinsics.checkNotNullParameter(bus, "bus");
      Intrinsics.checkNotNullParameter(scope, "scope");
      this.bus = bus;
      this.scope = scope;
   }

   public final void startTest() {
      this.job = FlowKt.launchIn(FlowKt.onEach(this.timerFlow(), new BrcLcdTestController.startTest$1(this, null)), this.scope);
   }

   @NotNull
   public final Flow<Unit> timerFlow() {
      return FlowKt.flow(new BrcLcdTestController.timerFlow$1(null));
   }

   public final void stopTest() {
      if (this.job != null) {
         KotlinBruecke.Job_DefaultImpls_cancel$default(this.job, null, 1, null);
      }

      this.bus
         .rpcSync(RemoteControl.INSTANCE.getDataPoints().getLcdTestMode().getSetInBackground(), LcdTestModeEnum.LCD_TEST_OFF)
         .handleLeft(EitherUtils.log(LOGGER, "Failed to write LCD test mode"));
   }

   private final LcdTestModeEnum switchColor() {
      LcdTestModeEnum testMode = this.bus.read(RemoteControl.INSTANCE.getDataPoints().getLcdTestMode());

      // Kotlin-Enum-when (WhenMappings.$EnumSwitchMapping$0): Ordinal-Mapping 1..5, sonst 'default'
      if (testMode == null) {
         return LcdTestModeEnum.LCD_TEST_OFF;
      }

      switch (testMode) {
         case LCD_TEST_OFF:
            return LcdTestModeEnum.LCD_TEST_RED;
         case LCD_TEST_RED:
            return LcdTestModeEnum.LCD_TEST_GREEN;
         case LCD_TEST_GREEN:
            return LcdTestModeEnum.LCD_TEST_BLUE;
         case LCD_TEST_BLUE:
            return LcdTestModeEnum.LCD_TEST_WHITE;
         case LCD_TEST_WHITE:
            return LcdTestModeEnum.LCD_TEST_RED;
         default:
            return LcdTestModeEnum.LCD_TEST_OFF;
      }
   }

   private final void setLcdTestMode() {
      this.bus
         .rpcSync(RemoteControl.INSTANCE.getDataPoints().getLcdTestMode().getSetInBackground(), this.switchColor())
         .handleLeft(EitherUtils.log(LOGGER, "Failed to write LCD test mode"));
   }

   public static final void access$setLcdTestMode(BrcLcdTestController $this) {
      $this.setLcdTestMode();
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/view/actuatortests/controller/BrcLcdTestController$Companion;",
            "",
            "()V",
            "CYCLE_TIME",
            "",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "bdp-ui"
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
      f = "BrcLcdTestController.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.controller.BrcLcdTestController$startTest$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@",
      d2 = {"<anonymous>", "", "it"}
   )
   static final class startTest$1 extends SuspendLambda implements Function2<Unit, Continuation<? super Unit>, Object> {
      int label;
      final BrcLcdTestController this$0;

      startTest$1(BrcLcdTestController $receiver, Continuation $completion) {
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
               BrcLcdTestController.access$setLcdTestMode(this.this$0);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return (Continuation<Unit>)(Object)new BrcLcdTestController.startTest$1(this.this$0, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull Unit p1, @Nullable Continuation<? super Unit> p2) {
         return ((BrcLcdTestController.startTest$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "BrcLcdTestController.kt",
      l = {46, 47},
      i = {0, 1},
      s = {"L$0", "L$0"},
      n = {"$this$flow", "$this$flow"},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.controller.BrcLcdTestController$timerFlow$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;"}
   )
   static final class timerFlow$1 extends SuspendLambda implements Function2<FlowCollector<? super Unit>, Continuation<? super Unit>, Object> {
      int label;
      private Object L$0;

      timerFlow$1(Continuation $completion) {
         super(2, $completion);
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         FlowCollector $this$flow;
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               $this$flow = (FlowCollector)this.L$0;
               break;
            case 1:
               $this$flow = (FlowCollector)this.L$0;
               ResultKt.throwOnFailure($result);
               Continuation continuation = this;
               this.L$0 = $this$flow;
               this.label = 2;
               if (DelayKt.delay(5000L, continuation) == coroutineSuspended) {
                  return coroutineSuspended;
               }
               break;
            case 2:
               $this$flow = (FlowCollector)this.L$0;
               ResultKt.throwOnFailure($result);
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         Continuation delayContinuation;
         do {
            Unit unitValue = Unit.INSTANCE;
            Continuation emitContinuation = this;
            this.L$0 = $this$flow;
            this.label = 1;
            if ($this$flow.emit(unitValue, emitContinuation) == coroutineSuspended) {
               return coroutineSuspended;
            }

            delayContinuation = this;
            this.L$0 = $this$flow;
            this.label = 2;
         } while (DelayKt.delay(5000L, delayContinuation) != coroutineSuspended);

         return coroutineSuspended;
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         BrcLcdTestController.timerFlow$1 continuation = new BrcLcdTestController.timerFlow$1($completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@NotNull FlowCollector<? super Unit> p1, @Nullable Continuation<? super Unit> p2) {
         return ((BrcLcdTestController.timerFlow$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }
}
