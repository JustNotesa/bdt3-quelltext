package com.bosch.ebike.diagnostic.bdp.ui.bct.view.bbpguarantee;

import com.bosch.ebike.diagnostic.bdp.services.bbpguaranteecheck.api.BctBbpGuaranteeService;
import com.bosch.ebike.diagnostic.bdp.services.bbpguaranteecheck.api.TestResultAssessment;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.bus.legacy.BusFlowKt;
import com.bosch.ebike.diagnostic.domain.bct.api.client.BctAddress.DataPoints.Status;
import com.bosch.ebike.diagnostic.domain.bct.api.communication.BctStatusInfo;
import com.bosch.ebike.diagnostic.domain.bct.api.status.BctOperationStatus;
import com.bosch.ebike.diagnostic.domain.common.bbpguaranteecheck.api.BatteryUsage;
import com.google.inject.Inject;
import java.time.LocalDate;
import java.util.EnumSet;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0010J\u0010\u0010\u001c\u001a\u00020\u001a2\b\u0010\u0007\u001a\u0004\u0018\u00010\tJ\u0010\u0010\u001d\u001a\u00020\u001a2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0012J\b\u0010\u001e\u001a\u00020\u001aH\u0016R\u0019\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0019\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000bR\u0019\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000b\u00a8\u0006 ",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/bbpguarantee/BbpGuaranteeModel;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/view/BdModel;",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "bctBbpGuaranteeService",
         "Lcom/bosch/ebike/diagnostic/bdp/services/bbpguaranteecheck/api/BctBbpGuaranteeService;",
         "(Lcom/bosch/ebike/diagnostic/common/bus/Bus;Lcom/bosch/ebike/diagnostic/bdp/services/bbpguaranteecheck/api/BctBbpGuaranteeService;)V",
         "batteryUsage",
         "Ljavafx/beans/property/ObjectProperty;",
         "Lcom/bosch/ebike/diagnostic/domain/common/bbpguaranteecheck/api/BatteryUsage;",
         "getBatteryUsage",
         "()Ljavafx/beans/property/ObjectProperty;",
         "bctStatus",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctStatusInfo;",
         "getBctStatus",
         "isInGuarantee",
         "",
         "manufacturingDate",
         "Ljava/time/LocalDate;",
         "getManufacturingDate",
         "purchaseDate",
         "getPurchaseDate",
         "testResultAssessment",
         "Lcom/bosch/ebike/diagnostic/bdp/services/bbpguaranteecheck/api/TestResultAssessment;",
         "getTestResultAssessment",
         "forceInGuaranteeToNull",
         "",
         "forced",
         "setBatteryUsage",
         "setPurchaseDate",
         "startSubscriptions",
         "Companion",
         "eds-bdp-ui-bct"
   }
)
public final class BbpGuaranteeModel extends BdModel {
   @NotNull
   public static final BbpGuaranteeModel.Companion Companion = new BbpGuaranteeModel.Companion(null);
   @NotNull
   private final Bus bus;
   @NotNull
   private final BctBbpGuaranteeService bctBbpGuaranteeService;
   @NotNull
   private final ObjectProperty<BctStatusInfo> bctStatus;
   @NotNull
   private final ObjectProperty<Boolean> isInGuarantee;
   @NotNull
   private final ObjectProperty<TestResultAssessment> testResultAssessment;
   @NotNull
   private final ObjectProperty<BatteryUsage> batteryUsage;
   @NotNull
   private final ObjectProperty<LocalDate> purchaseDate;
   @NotNull
   private final ObjectProperty<LocalDate> manufacturingDate;
   @NotNull
   private static final EnumSet<BctOperationStatus> batteryDataAvailable;

   @Inject
   public BbpGuaranteeModel(@NotNull Bus bus, @NotNull BctBbpGuaranteeService bctBbpGuaranteeService) {
      super();
      Intrinsics.checkNotNullParameter(bus, "bus");
      Intrinsics.checkNotNullParameter(bctBbpGuaranteeService, "bctBbpGuaranteeService");
      this.bus = bus;
      this.bctBbpGuaranteeService = bctBbpGuaranteeService;
      this.bctStatus = new SimpleObjectProperty<>();
      this.isInGuarantee = new SimpleObjectProperty<>();
      this.testResultAssessment = new SimpleObjectProperty<>();
      this.batteryUsage = new SimpleObjectProperty<>();
      this.purchaseDate = new SimpleObjectProperty<>();
      this.manufacturingDate = new SimpleObjectProperty<>();
   }

   @NotNull
   public final ObjectProperty<BctStatusInfo> getBctStatus() {
      return this.bctStatus;
   }

   @NotNull
   public final ObjectProperty<Boolean> isInGuarantee() {
      return this.isInGuarantee;
   }

   @NotNull
   public final ObjectProperty<TestResultAssessment> getTestResultAssessment() {
      return this.testResultAssessment;
   }

   @NotNull
   public final ObjectProperty<BatteryUsage> getBatteryUsage() {
      return this.batteryUsage;
   }

   @NotNull
   public final ObjectProperty<LocalDate> getPurchaseDate() {
      return this.purchaseDate;
   }

   @NotNull
   public final ObjectProperty<LocalDate> getManufacturingDate() {
      return this.manufacturingDate;
   }

   @Override
   public void startSubscriptions() {
      super.startSubscriptions();
      FlowKt.launchIn(FlowKt.onEach(BusFlowKt.busFlow(this.bus, Status.INSTANCE), new BbpGuaranteeModel.startSubscriptions$1(this, null)), this.getScope());
      FlowKt.launchIn(FlowKt.onEach(this.bctBbpGuaranteeService.isInGuarantee(), new BbpGuaranteeModel.startSubscriptions$2(this, null)), this.getScope());
      FlowKt.launchIn(FlowKt.onEach(this.bctBbpGuaranteeService.getBatteryUsage(), new BbpGuaranteeModel.startSubscriptions$3(this, null)), this.getScope());
      FlowKt.launchIn(FlowKt.onEach(this.bctBbpGuaranteeService.getPurchasingDate(), new BbpGuaranteeModel.startSubscriptions$4(this, null)), this.getScope());
      FlowKt.launchIn(
         FlowKt.onEach(this.bctBbpGuaranteeService.getTestResultAssessment(), new BbpGuaranteeModel.startSubscriptions$5(this, null)), this.getScope()
      );
      FlowKt.launchIn(
         FlowKt.onEach(this.bctBbpGuaranteeService.getManufacturingDate(), new BbpGuaranteeModel.startSubscriptions$6(this, null)), this.getScope()
      );
   }

   public final void forceInGuaranteeToNull(boolean forced) {
      KotlinBruecke.BuildersKt_launch$default(this.getScope(), null, null, new BbpGuaranteeModel.forceInGuaranteeToNull$1(this, forced, null), 3, null);
   }

   public final void setPurchaseDate(@Nullable LocalDate purchaseDate) {
      KotlinBruecke.BuildersKt_launch$default(this.getScope(), null, null, new BbpGuaranteeModel.setPurchaseDate$1(this, purchaseDate, null), 3, null);
   }

   public final void setBatteryUsage(@Nullable BatteryUsage batteryUsage) {
      KotlinBruecke.BuildersKt_launch$default(this.getScope(), null, null, new BbpGuaranteeModel.setBatteryUsage$1(this, batteryUsage, null), 3, null);
   }

   public static final EnumSet access$getBatteryDataAvailable$cp() {
      return batteryDataAvailable;
   }

   public static final CoroutineDispatcher access$getJavaFx(BbpGuaranteeModel $this) {
      return $this.getJavaFx();
   }

   public static final BctBbpGuaranteeService access$getBctBbpGuaranteeService$p(BbpGuaranteeModel $this) {
      return $this.bctBbpGuaranteeService;
   }

   static {
      EnumSet batteryDataAvailableValue = EnumSet.of(
         BctOperationStatus.BATTERY_DATA_QUERY_FINISHED,
         BctOperationStatus.MEASUREMENT_FINISHED,
         BctOperationStatus.MEASUREMENT_ERROR,
         BctOperationStatus.DISCHARGE_FINISHED,
         BctOperationStatus.DISCHARGE_ERROR
      );
      Intrinsics.checkNotNullExpressionValue(batteryDataAvailableValue, "of(BctOperationStatus.BA\u2026onStatus.DISCHARGE_ERROR)");
      batteryDataAvailable = batteryDataAvailableValue;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/bbpguarantee/BbpGuaranteeModel$Companion;",
            "",
            "()V",
            "batteryDataAvailable",
            "Ljava/util/EnumSet;",
            "Lcom/bosch/ebike/diagnostic/domain/bct/api/status/BctOperationStatus;",
            "getBatteryDataAvailable",
            "()Ljava/util/EnumSet;",
            "eds-bdp-ui-bct"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final EnumSet<BctOperationStatus> getBatteryDataAvailable() {
         return BbpGuaranteeModel.access$getBatteryDataAvailable$cp();
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @DebugMetadata(
      f = "BbpGuaranteeModel.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.bct.view.bbpguarantee.BbpGuaranteeModel$forceInGuaranteeToNull$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class forceInGuaranteeToNull$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      final BbpGuaranteeModel this$0;
      final boolean $forced;

      forceInGuaranteeToNull$1(BbpGuaranteeModel $receiver, boolean $forced, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
         this.$forced = $forced;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               BbpGuaranteeModel.access$getBctBbpGuaranteeService$p(this.this$0).forceInGuaranteeToNull(this.$forced);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return (Continuation<Unit>)(Object)new BbpGuaranteeModel.forceInGuaranteeToNull$1(this.this$0, this.$forced, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((BbpGuaranteeModel.forceInGuaranteeToNull$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "BbpGuaranteeModel.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.bct.view.bbpguarantee.BbpGuaranteeModel$setBatteryUsage$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class setBatteryUsage$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      final BbpGuaranteeModel this$0;
      final BatteryUsage $batteryUsage;

      setBatteryUsage$1(BbpGuaranteeModel $receiver, BatteryUsage $batteryUsage, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
         this.$batteryUsage = $batteryUsage;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               BbpGuaranteeModel.access$getBctBbpGuaranteeService$p(this.this$0).setBatteryUsage(this.$batteryUsage);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return (Continuation<Unit>)(Object)new BbpGuaranteeModel.setBatteryUsage$1(this.this$0, this.$batteryUsage, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((BbpGuaranteeModel.setBatteryUsage$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "BbpGuaranteeModel.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.bct.view.bbpguarantee.BbpGuaranteeModel$setPurchaseDate$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class setPurchaseDate$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      final BbpGuaranteeModel this$0;
      final LocalDate $purchaseDate;

      setPurchaseDate$1(BbpGuaranteeModel $receiver, LocalDate $purchaseDate, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
         this.$purchaseDate = $purchaseDate;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               BbpGuaranteeModel.access$getBctBbpGuaranteeService$p(this.this$0).setPurchasingDate(this.$purchaseDate);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return (Continuation<Unit>)(Object)new BbpGuaranteeModel.setPurchaseDate$1(this.this$0, this.$purchaseDate, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((BbpGuaranteeModel.setPurchaseDate$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "BbpGuaranteeModel.kt",
      l = 50,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.bct.view.bbpguarantee.BbpGuaranteeModel$startSubscriptions$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctStatusInfo;"}
   )
   static final class startSubscriptions$1 extends SuspendLambda implements Function2<BctStatusInfo, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final BbpGuaranteeModel this$0;

      startSubscriptions$1(BbpGuaranteeModel $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               BctStatusInfo it = (BctStatusInfo)this.L$0;
               CoroutineContext context = BbpGuaranteeModel.access$getJavaFx(this.this$0);
               Function2 block = new BbpGuaranteeModel.startSubscriptions$1.$1(this.this$0, it, null);
               Continuation continuation = this;
               this.label = 1;
               if (BuildersKt.withContext(context, block, continuation) == suspended) {
                  return suspended;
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
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         BbpGuaranteeModel.startSubscriptions$1 continuation = new BbpGuaranteeModel.startSubscriptions$1(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable BctStatusInfo p1, @Nullable Continuation<? super Unit> p2) {
         return ((BbpGuaranteeModel.startSubscriptions$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "BbpGuaranteeModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.bct.view.bbpguarantee.BbpGuaranteeModel$startSubscriptions$1$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
         d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
      )
      static final class $1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
         int label;
         final BbpGuaranteeModel this$0;
         final BctStatusInfo $it;

         $1(BbpGuaranteeModel $receiver, BctStatusInfo $it, Continuation $completion) {
            super(2, $completion);
            this.this$0 = $receiver;
            this.$it = $it;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  this.this$0.getBctStatus().set(this.$it);
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new BbpGuaranteeModel.startSubscriptions$1.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((BbpGuaranteeModel.startSubscriptions$1.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "BbpGuaranteeModel.kt",
      l = 53,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.bct.view.bbpguarantee.BbpGuaranteeModel$startSubscriptions$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class startSubscriptions$2 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final BbpGuaranteeModel this$0;

      startSubscriptions$2(BbpGuaranteeModel $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               Boolean it = (Boolean)this.L$0;
               CoroutineContext context = BbpGuaranteeModel.access$getJavaFx(this.this$0);
               Function2 block = new BbpGuaranteeModel.startSubscriptions$2.$1(this.this$0, it, null);
               Continuation continuation = this;
               this.label = 1;
               if (BuildersKt.withContext(context, block, continuation) == suspended) {
                  return suspended;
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
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         BbpGuaranteeModel.startSubscriptions$2 continuation = new BbpGuaranteeModel.startSubscriptions$2(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable Boolean p1, @Nullable Continuation<? super Unit> p2) {
         return ((BbpGuaranteeModel.startSubscriptions$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "BbpGuaranteeModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.bct.view.bbpguarantee.BbpGuaranteeModel$startSubscriptions$2$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
         d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
      )
      static final class $1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
         int label;
         final BbpGuaranteeModel this$0;
         final Boolean $it;

         $1(BbpGuaranteeModel $receiver, Boolean $it, Continuation $completion) {
            super(2, $completion);
            this.this$0 = $receiver;
            this.$it = $it;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  this.this$0.isInGuarantee().setValue(this.$it);
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new BbpGuaranteeModel.startSubscriptions$2.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((BbpGuaranteeModel.startSubscriptions$2.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "BbpGuaranteeModel.kt",
      l = 56,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.bct.view.bbpguarantee.BbpGuaranteeModel$startSubscriptions$3"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/domain/common/bbpguaranteecheck/api/BatteryUsage;"}
   )
   static final class startSubscriptions$3 extends SuspendLambda implements Function2<BatteryUsage, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final BbpGuaranteeModel this$0;

      startSubscriptions$3(BbpGuaranteeModel $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               BatteryUsage it = (BatteryUsage)this.L$0;
               CoroutineContext context = BbpGuaranteeModel.access$getJavaFx(this.this$0);
               Function2 block = new BbpGuaranteeModel.startSubscriptions$3.$1(this.this$0, it, null);
               Continuation continuation = this;
               this.label = 1;
               if (BuildersKt.withContext(context, block, continuation) == suspended) {
                  return suspended;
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
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         BbpGuaranteeModel.startSubscriptions$3 continuation = new BbpGuaranteeModel.startSubscriptions$3(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable BatteryUsage p1, @Nullable Continuation<? super Unit> p2) {
         return ((BbpGuaranteeModel.startSubscriptions$3)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "BbpGuaranteeModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.bct.view.bbpguarantee.BbpGuaranteeModel$startSubscriptions$3$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
         d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
      )
      static final class $1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
         int label;
         final BbpGuaranteeModel this$0;
         final BatteryUsage $it;

         $1(BbpGuaranteeModel $receiver, BatteryUsage $it, Continuation $completion) {
            super(2, $completion);
            this.this$0 = $receiver;
            this.$it = $it;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  this.this$0.getBatteryUsage().setValue(this.$it);
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new BbpGuaranteeModel.startSubscriptions$3.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((BbpGuaranteeModel.startSubscriptions$3.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "BbpGuaranteeModel.kt",
      l = 59,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.bct.view.bbpguarantee.BbpGuaranteeModel$startSubscriptions$4"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Ljava/time/LocalDate;"}
   )
   static final class startSubscriptions$4 extends SuspendLambda implements Function2<LocalDate, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final BbpGuaranteeModel this$0;

      startSubscriptions$4(BbpGuaranteeModel $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               LocalDate it = (LocalDate)this.L$0;
               CoroutineContext context = BbpGuaranteeModel.access$getJavaFx(this.this$0);
               Function2 block = new BbpGuaranteeModel.startSubscriptions$4.$1(this.this$0, it, null);
               Continuation continuation = this;
               this.label = 1;
               if (BuildersKt.withContext(context, block, continuation) == suspended) {
                  return suspended;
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
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         BbpGuaranteeModel.startSubscriptions$4 continuation = new BbpGuaranteeModel.startSubscriptions$4(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable LocalDate p1, @Nullable Continuation<? super Unit> p2) {
         return ((BbpGuaranteeModel.startSubscriptions$4)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "BbpGuaranteeModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.bct.view.bbpguarantee.BbpGuaranteeModel$startSubscriptions$4$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
         d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
      )
      static final class $1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
         int label;
         final BbpGuaranteeModel this$0;
         final LocalDate $it;

         $1(BbpGuaranteeModel $receiver, LocalDate $it, Continuation $completion) {
            super(2, $completion);
            this.this$0 = $receiver;
            this.$it = $it;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  this.this$0.getPurchaseDate().setValue(this.$it);
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new BbpGuaranteeModel.startSubscriptions$4.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((BbpGuaranteeModel.startSubscriptions$4.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "BbpGuaranteeModel.kt",
      l = 62,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.bct.view.bbpguarantee.BbpGuaranteeModel$startSubscriptions$5"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/bdp/services/bbpguaranteecheck/api/TestResultAssessment;"}
   )
   static final class startSubscriptions$5 extends SuspendLambda implements Function2<TestResultAssessment, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final BbpGuaranteeModel this$0;

      startSubscriptions$5(BbpGuaranteeModel $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               TestResultAssessment it = (TestResultAssessment)this.L$0;
               CoroutineContext context = BbpGuaranteeModel.access$getJavaFx(this.this$0);
               Function2 block = new BbpGuaranteeModel.startSubscriptions$5.$1(this.this$0, it, null);
               Continuation continuation = this;
               this.label = 1;
               if (BuildersKt.withContext(context, block, continuation) == suspended) {
                  return suspended;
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
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         BbpGuaranteeModel.startSubscriptions$5 continuation = new BbpGuaranteeModel.startSubscriptions$5(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@NotNull TestResultAssessment p1, @Nullable Continuation<? super Unit> p2) {
         return ((BbpGuaranteeModel.startSubscriptions$5)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "BbpGuaranteeModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.bct.view.bbpguarantee.BbpGuaranteeModel$startSubscriptions$5$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
         d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
      )
      static final class $1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
         int label;
         final BbpGuaranteeModel this$0;
         final TestResultAssessment $it;

         $1(BbpGuaranteeModel $receiver, TestResultAssessment $it, Continuation $completion) {
            super(2, $completion);
            this.this$0 = $receiver;
            this.$it = $it;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  this.this$0.getTestResultAssessment().setValue(this.$it);
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new BbpGuaranteeModel.startSubscriptions$5.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((BbpGuaranteeModel.startSubscriptions$5.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "BbpGuaranteeModel.kt",
      l = 65,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.bct.view.bbpguarantee.BbpGuaranteeModel$startSubscriptions$6"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Ljava/time/LocalDate;"}
   )
   static final class startSubscriptions$6 extends SuspendLambda implements Function2<LocalDate, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final BbpGuaranteeModel this$0;

      startSubscriptions$6(BbpGuaranteeModel $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               LocalDate it = (LocalDate)this.L$0;
               CoroutineContext context = BbpGuaranteeModel.access$getJavaFx(this.this$0);
               Function2 block = new BbpGuaranteeModel.startSubscriptions$6.$1(this.this$0, it, null);
               Continuation continuation = this;
               this.label = 1;
               if (BuildersKt.withContext(context, block, continuation) == suspended) {
                  return suspended;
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
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         BbpGuaranteeModel.startSubscriptions$6 continuation = new BbpGuaranteeModel.startSubscriptions$6(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable LocalDate p1, @Nullable Continuation<? super Unit> p2) {
         return ((BbpGuaranteeModel.startSubscriptions$6)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "BbpGuaranteeModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.bct.view.bbpguarantee.BbpGuaranteeModel$startSubscriptions$6$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
         d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
      )
      static final class $1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
         int label;
         final BbpGuaranteeModel this$0;
         final LocalDate $it;

         $1(BbpGuaranteeModel $receiver, LocalDate $it, Continuation $completion) {
            super(2, $completion);
            this.this$0 = $receiver;
            this.$it = $it;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  this.this$0.getManufacturingDate().setValue(this.$it);
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new BbpGuaranteeModel.startSubscriptions$6.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((BbpGuaranteeModel.startSubscriptions$6.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }
}
