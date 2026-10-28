package com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.customer;

import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct.BctMeasurementModel;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.base.AbstractCapacityReportModel;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.base.CapacityTestResultReportCumulatedData;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BbpDetails;
import com.google.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u00a2\u0006\u0002\u0010\u000bJ\b\u0010\f\u001a\u00020\rH\u0016\u00a8\u0006\u000e",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/customer/CustomerCapacityReportModel;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/base/AbstractCapacityReportModel;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/customer/CustomerCapacityReportCumulatedData;",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "languageWrapper",
         "Lcom/bosch/ebike/diagnostic/base/ui/style/LanguageWrapper;",
         "settings",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "bctMeasurementModel",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/common/bct/BctMeasurementModel;",
         "(Lcom/bosch/ebike/diagnostic/common/bus/Bus;Lcom/bosch/ebike/diagnostic/base/ui/style/LanguageWrapper;Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;Lcom/bosch/ebike/diagnostic/bdp/ui/bct/common/bct/BctMeasurementModel;)V",
         "startSubscriptions",
         "",
         "eds-bdp-ui-bct"
   }
)
public final class CustomerCapacityReportModel extends AbstractCapacityReportModel<CustomerCapacityReportCumulatedData> {
   @Inject
   public CustomerCapacityReportModel(
      @NotNull Bus bus, @NotNull LanguageWrapper languageWrapper, @NotNull Settings settings, @NotNull BctMeasurementModel bctMeasurementModel
   ) {
      super(bus, languageWrapper, settings, bctMeasurementModel);
      Intrinsics.checkNotNullParameter(bus, "bus");
      Intrinsics.checkNotNullParameter(languageWrapper, "languageWrapper");
      Intrinsics.checkNotNullParameter(settings, "settings");
      Intrinsics.checkNotNullParameter(bctMeasurementModel, "bctMeasurementModel");
   }

   @Override
   public void startSubscriptions() {
      super.startSubscriptions();
      Flow dataChanged = FlowKt.combine(
         this.getCapacityTestResultFlow(), this.getBbpDetailsFlow(), new CustomerCapacityReportModel.startSubscriptions$dataChanged$1(this, null)
      );
      FlowKt.launchIn(dataChanged, this.getScope());
      FlowKt.launchIn(
         FlowKt.onEach(
            FlowKt.debounce(FlowKt.combine(dataChanged, this.getLanguageOrUnitChanged(), new CustomerCapacityReportModel.startSubscriptions$1(null)), 50L),
            new CustomerCapacityReportModel.startSubscriptions$2(this, null)
         ),
         this.getScope()
      );
   }

   public static final CoroutineDispatcher access$getJavaFx(CustomerCapacityReportModel $this) {
      return $this.getJavaFx();
   }

   @DebugMetadata(
      f = "CustomerCapacityReportModel.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.customer.CustomerCapacityReportModel$startSubscriptions$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u008a@",
      d2 = {"<anonymous>", "", "<anonymous parameter 0>", "<anonymous parameter 1>"}
   )
   static final class startSubscriptions$1 extends SuspendLambda implements Function3<Unit, Unit, Continuation<? super Unit>, Object> {
      int label;

      startSubscriptions$1(Continuation<? super CustomerCapacityReportModel.startSubscriptions$1> $completion) {
         super(3, $completion);
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(@NotNull Unit p1, @NotNull Unit p2, @Nullable Continuation<? super Unit> p3) {
         return new CustomerCapacityReportModel.startSubscriptions$1(p3).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "CustomerCapacityReportModel.kt",
      l = 45,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.customer.CustomerCapacityReportModel$startSubscriptions$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@",
      d2 = {"<anonymous>", "", "it"}
   )
   static final class startSubscriptions$2 extends SuspendLambda implements Function2<Unit, Continuation<? super Unit>, Object> {
      int label;
      final CustomerCapacityReportModel this$0;

      startSubscriptions$2(CustomerCapacityReportModel $receiver, Continuation<? super CustomerCapacityReportModel.startSubscriptions$2> $completion) {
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
               CoroutineContext var10000 = CustomerCapacityReportModel.access$getJavaFx(this.this$0);
               Function2 var10001 = new CustomerCapacityReportModel.startSubscriptions$2.$1(this.this$0, null);
               Continuation var10002 = this;
               this.label = 1;
               if (BuildersKt.withContext(var10000, var10001, var10002) == var2) {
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
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return new CustomerCapacityReportModel.startSubscriptions$2(this.this$0, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull Unit p1, @Nullable Continuation<? super Unit> p2) {
         return ((CustomerCapacityReportModel.startSubscriptions$2)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "CustomerCapacityReportModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.customer.CustomerCapacityReportModel$startSubscriptions$2$1"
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
         final CustomerCapacityReportModel this$0;

         $1(CustomerCapacityReportModel $receiver, Continuation<? super CustomerCapacityReportModel.startSubscriptions$2.$1> $completion) {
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
                  this.this$0.getRecreateReportChangeProperty().setValue(Boxing.boxBoolean(!this.this$0.getRecreateReportChangeProperty().getValue()));
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return new CustomerCapacityReportModel.startSubscriptions$2.$1(this.this$0, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((CustomerCapacityReportModel.startSubscriptions$2.$1)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "CustomerCapacityReportModel.kt",
      l = 36,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.customer.CustomerCapacityReportModel$startSubscriptions$dataChanged$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u008a@",
      d2 = {
            "<anonymous>",
            "",
            "capacityTestInfo",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/base/CapacityTestResultReportCumulatedData;",
            "bbpDetails",
            "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BbpDetails;"
      }
   )
   static final class startSubscriptions$dataChanged$1
      extends SuspendLambda
      implements Function3<CapacityTestResultReportCumulatedData, BbpDetails, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      Object L$1;
      final CustomerCapacityReportModel this$0;

      startSubscriptions$dataChanged$1(
         CustomerCapacityReportModel $receiver, Continuation<? super CustomerCapacityReportModel.startSubscriptions$dataChanged$1> $completion
      ) {
         super(3, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               CapacityTestResultReportCumulatedData capacityTestInfo = (CapacityTestResultReportCumulatedData)this.L$0;
               BbpDetails bbpDetails = (BbpDetails)this.L$1;
               CustomerCapacityReportCumulatedData customerCapacityReportCumulatedData = new CustomerCapacityReportCumulatedData();
               CoroutineContext var10000 = CustomerCapacityReportModel.access$getJavaFx(this.this$0);
               Function2 var10001 = new CustomerCapacityReportModel.startSubscriptions$dataChanged$1.$1(
                  customerCapacityReportCumulatedData, capacityTestInfo, bbpDetails, this.this$0, null
               );
               Continuation var10002 = this;
               this.L$0 = null;
               this.label = 1;
               if (BuildersKt.withContext(var10000, var10001, var10002) == var5) {
                  return var5;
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

      @Nullable
      public final Object invoke(@NotNull CapacityTestResultReportCumulatedData p1, @Nullable BbpDetails p2, @Nullable Continuation<? super Unit> p3) {
         CustomerCapacityReportModel.startSubscriptions$dataChanged$1 var4 = new CustomerCapacityReportModel.startSubscriptions$dataChanged$1(this.this$0, p3);
         var4.L$0 = p1;
         var4.L$1 = p2;
         return var4.invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "CustomerCapacityReportModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.customer.CustomerCapacityReportModel$startSubscriptions$dataChanged$1$1"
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
         final CustomerCapacityReportCumulatedData $customerCapacityReportCumulatedData;
         final CapacityTestResultReportCumulatedData $capacityTestInfo;
         final BbpDetails $bbpDetails;
         final CustomerCapacityReportModel this$0;

         $1(
            CustomerCapacityReportCumulatedData $customerCapacityReportCumulatedData,
            CapacityTestResultReportCumulatedData $capacityTestInfo,
            BbpDetails $bbpDetails,
            CustomerCapacityReportModel $receiver,
            Continuation<? super CustomerCapacityReportModel.startSubscriptions$dataChanged$1.$1> $completion
         ) {
            super(2, $completion);
            this.$customerCapacityReportCumulatedData = $customerCapacityReportCumulatedData;
            this.$capacityTestInfo = $capacityTestInfo;
            this.$bbpDetails = $bbpDetails;
            this.this$0 = $receiver;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  this.$customerCapacityReportCumulatedData.setCapacityTestResultReportData(this.$capacityTestInfo);
                  this.$customerCapacityReportCumulatedData.setBbpDetails(this.$bbpDetails);
                  this.this$0.getCapacityReportCumulatedDataProperty().setValue(this.$customerCapacityReportCumulatedData);
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return new CustomerCapacityReportModel.startSubscriptions$dataChanged$1.$1(
               this.$customerCapacityReportCumulatedData, this.$capacityTestInfo, this.$bbpDetails, this.this$0, $completion
            );
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((CustomerCapacityReportModel.startSubscriptions$dataChanged$1.$1)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }
}
