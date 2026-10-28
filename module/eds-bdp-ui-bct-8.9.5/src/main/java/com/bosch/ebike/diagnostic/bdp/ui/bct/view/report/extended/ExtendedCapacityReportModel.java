package com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.extended;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.BctIssue;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.bdp.services.bbpguaranteecheck.api.BctBbpGuaranteeService;
import com.bosch.ebike.diagnostic.bdp.services.bbpguaranteecheck.api.TestResultAssessment;
import com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct.BctMeasurementModel;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.base.AbstractCapacityReportModel;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.base.CapacityTestResultReportCumulatedData;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.serviceinterval.DateValidator;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.bus.legacy.BusFlowKt;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.domain.bct.api.client.BctAddress.DataPoints.BctDetails;
import com.bosch.ebike.diagnostic.domain.bct.api.client.BctAddress.Methods.LoadIssues;
import com.bosch.ebike.diagnostic.domain.bct.api.client.BctAddress.Methods.MapStatusToBctActionIssues;
import com.bosch.ebike.diagnostic.domain.bct.api.communication.BctStatusInfo;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BbpDetails;
import com.bosch.ebike.diagnostic.domain.common.bbpguaranteecheck.api.BatteryUsage;
import com.google.inject.Inject;
import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function6;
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
   d1 = "\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B7\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u00a2\u0006\u0002\u0010\u000fJ\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018J\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cJ\b\u0010\u001d\u001a\u00020\u001eH\u0016R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/extended/ExtendedCapacityReportModel;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/base/AbstractCapacityReportModel;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/extended/ExtendedCapacityReportCumulatedData;",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "languageWrapper",
         "Lcom/bosch/ebike/diagnostic/base/ui/style/LanguageWrapper;",
         "settings",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "bctMeasurementModel",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/common/bct/BctMeasurementModel;",
         "bctBbpGuaranteeService",
         "Lcom/bosch/ebike/diagnostic/bdp/services/bbpguaranteecheck/api/BctBbpGuaranteeService;",
         "dateValidator",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/view/serviceinterval/DateValidator;",
         "(Lcom/bosch/ebike/diagnostic/common/bus/Bus;Lcom/bosch/ebike/diagnostic/base/ui/style/LanguageWrapper;Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;Lcom/bosch/ebike/diagnostic/bdp/ui/bct/common/bct/BctMeasurementModel;Lcom/bosch/ebike/diagnostic/bdp/services/bbpguaranteecheck/api/BctBbpGuaranteeService;Lcom/bosch/ebike/diagnostic/bdp/ui/common/view/serviceinterval/DateValidator;)V",
         "bctBppGuaranteeFlow",
         "Lkotlinx/coroutines/flow/Flow;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/extended/GuaranteeResultReportCumulatedData;",
         "getBctBppGuaranteeFlow",
         "()Lkotlinx/coroutines/flow/Flow;",
         "setBctBppGuaranteeFlow",
         "(Lkotlinx/coroutines/flow/Flow;)V",
         "loadBctIssues",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/common/BctIssue;",
         "loadCapacityTestIssues",
         "status",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctStatusInfo;",
         "startSubscriptions",
         "",
         "eds-bdp-ui-bct"
   }
)
public final class ExtendedCapacityReportModel extends AbstractCapacityReportModel<ExtendedCapacityReportCumulatedData> {
   @NotNull
   private final BctBbpGuaranteeService bctBbpGuaranteeService;
   @NotNull
   private final DateValidator dateValidator;
   public Flow<GuaranteeResultReportCumulatedData> bctBppGuaranteeFlow;

   @Inject
   public ExtendedCapacityReportModel(
      @NotNull Bus bus,
      @NotNull LanguageWrapper languageWrapper,
      @NotNull Settings settings,
      @NotNull BctMeasurementModel bctMeasurementModel,
      @NotNull BctBbpGuaranteeService bctBbpGuaranteeService,
      @NotNull DateValidator dateValidator
   ) {
      super(bus, languageWrapper, settings, bctMeasurementModel);
      Intrinsics.checkNotNullParameter(bus, "bus");
      Intrinsics.checkNotNullParameter(languageWrapper, "languageWrapper");
      Intrinsics.checkNotNullParameter(settings, "settings");
      Intrinsics.checkNotNullParameter(bctMeasurementModel, "bctMeasurementModel");
      Intrinsics.checkNotNullParameter(bctBbpGuaranteeService, "bctBbpGuaranteeService");
      Intrinsics.checkNotNullParameter(dateValidator, "dateValidator");
      this.bctBbpGuaranteeService = bctBbpGuaranteeService;
      this.dateValidator = dateValidator;
   }

   @NotNull
   public final Flow<GuaranteeResultReportCumulatedData> getBctBppGuaranteeFlow() {
      if (this.bctBppGuaranteeFlow != null) {
         return this.bctBppGuaranteeFlow;
      }

      Intrinsics.throwUninitializedPropertyAccessException("bctBppGuaranteeFlow");
      return null;
   }

   public final void setBctBppGuaranteeFlow(@NotNull Flow<GuaranteeResultReportCumulatedData> $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.bctBppGuaranteeFlow = $set$$$;
   }

   @Override
   public void startSubscriptions() {
      super.startSubscriptions();
      Flow bctInfoFlow = BusFlowKt.busFlow(this.getBus(), BctDetails.INSTANCE);
      this.setBctBppGuaranteeFlow(
         FlowKt.combine(
            this.getBbpDetailsFlow(),
            this.bctBbpGuaranteeService.isInGuarantee(),
            this.bctBbpGuaranteeService.getTestResultAssessment(),
            this.bctBbpGuaranteeService.getBatteryUsage(),
            this.bctBbpGuaranteeService.getPurchasingDate(),
            new ExtendedCapacityReportModel.startSubscriptions$1(this, null)
         )
      );
      Flow dataChanged = FlowKt.combine(
         this.getCapacityTestResultFlow(),
         this.getBbpDetailsFlow(),
         bctInfoFlow,
         this.getBctStatusFlow(),
         this.getBctBppGuaranteeFlow(),
         new ExtendedCapacityReportModel.startSubscriptions$dataChanged$1(this, null)
      );
      FlowKt.launchIn(dataChanged, this.getScope());
      FlowKt.launchIn(
         FlowKt.onEach(
            FlowKt.debounce(FlowKt.combine(dataChanged, this.getLanguageOrUnitChanged(), new ExtendedCapacityReportModel.startSubscriptions$2(null)), 50L),
            new ExtendedCapacityReportModel.startSubscriptions$3(this, null)
         ),
         this.getScope()
      );
   }

   @NotNull
   public final List<BctIssue> loadBctIssues() {
      Object var10000 = this.getBus()
         .rpcSync(LoadIssues.INSTANCE)
         .observeLeft(EitherUtils.log(AbstractService.Companion.getLOGGER(), "Could not fetch BCT issues for BCT report"))
         .orElse(CollectionsKt.emptyList());
      Intrinsics.checkNotNullExpressionValue(var10000, "bus\n      .rpcSync(BctAd\u2026)\n      .orElse(listOf())");
      return (List<BctIssue>)var10000;
   }

   @NotNull
   public final List<BctIssue> loadCapacityTestIssues(@Nullable BctStatusInfo status) {
      List var10000;
      if (status == null) {
         var10000 = CollectionsKt.emptyList();
      } else {
         var10000 = this.getBus()
            .rpcSync(MapStatusToBctActionIssues.INSTANCE, status)
            .observeLeft(EitherUtils.log(AbstractService.Companion.getLOGGER(), "Could not fetch capacity test execution issues for BCT report"))
            .orElse(CollectionsKt.emptyList());
         Intrinsics.checkNotNullExpressionValue(var10000, "bus\n      .rpcSync(BctAd\u2026)\n      .orElse(listOf())");
         var10000 = var10000;
      }

      return var10000;
   }

   public static final DateValidator access$getDateValidator$p(ExtendedCapacityReportModel $this) {
      return $this.dateValidator;
   }

   public static final CoroutineDispatcher access$getJavaFx(ExtendedCapacityReportModel $this) {
      return $this.getJavaFx();
   }

   @DebugMetadata(
      f = "ExtendedCapacityReportModel.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.extended.ExtendedCapacityReportModel$startSubscriptions$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u008a@",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/extended/GuaranteeResultReportCumulatedData;",
            "bbpDetail",
            "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BbpDetails;",
            "isInGuarantee",
            "",
            "testResult",
            "Lcom/bosch/ebike/diagnostic/bdp/services/bbpguaranteecheck/api/TestResultAssessment;",
            "batteryUsage",
            "Lcom/bosch/ebike/diagnostic/domain/common/bbpguaranteecheck/api/BatteryUsage;",
            "purchasingDate",
            "Ljava/time/LocalDate;"
      }
   )
   static final class startSubscriptions$1
      extends SuspendLambda
      implements Function6<BbpDetails, Boolean, TestResultAssessment, BatteryUsage, LocalDate, Continuation<? super GuaranteeResultReportCumulatedData>, Object> {
      int label;
      Object L$0;
      Object L$1;
      Object L$2;
      Object L$3;
      Object L$4;
      final ExtendedCapacityReportModel this$0;

      startSubscriptions$1(ExtendedCapacityReportModel $receiver, Continuation<? super ExtendedCapacityReportModel.startSubscriptions$1> $completion) {
         super(6, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               BbpDetails bbpDetail = (BbpDetails)this.L$0;
               Boolean isInGuarantee = (Boolean)this.L$1;
               TestResultAssessment testResult = (TestResultAssessment)this.L$2;
               BatteryUsage batteryUsage = (BatteryUsage)this.L$3;
               LocalDate purchasingDate = (LocalDate)this.L$4;
               return new GuaranteeResultReportCumulatedData(
                  bbpDetail != null ? bbpDetail.getManufacturingDate() : null,
                  ExtendedCapacityReportModel.access$getDateValidator$p(this.this$0).formatLocalDate(purchasingDate),
                  batteryUsage,
                  isInGuarantee != null ? isInGuarantee : false,
                  testResult
               );
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(
         @Nullable BbpDetails p1,
         @Nullable Boolean p2,
         @NotNull TestResultAssessment p3,
         @Nullable BatteryUsage p4,
         @Nullable LocalDate p5,
         @Nullable Continuation<? super GuaranteeResultReportCumulatedData> p6
      ) {
         ExtendedCapacityReportModel.startSubscriptions$1 var7 = new ExtendedCapacityReportModel.startSubscriptions$1(this.this$0, p6);
         var7.L$0 = p1;
         var7.L$1 = p2;
         var7.L$2 = p3;
         var7.L$3 = p4;
         var7.L$4 = p5;
         return var7.invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "ExtendedCapacityReportModel.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.extended.ExtendedCapacityReportModel$startSubscriptions$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u008a@",
      d2 = {"<anonymous>", "", "<anonymous parameter 0>", "<anonymous parameter 1>"}
   )
   static final class startSubscriptions$2 extends SuspendLambda implements Function3<Unit, Unit, Continuation<? super Unit>, Object> {
      int label;

      startSubscriptions$2(Continuation<? super ExtendedCapacityReportModel.startSubscriptions$2> $completion) {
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
         return new ExtendedCapacityReportModel.startSubscriptions$2(p3).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "ExtendedCapacityReportModel.kt",
      l = 71,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.extended.ExtendedCapacityReportModel$startSubscriptions$3"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@",
      d2 = {"<anonymous>", "", "it"}
   )
   static final class startSubscriptions$3 extends SuspendLambda implements Function2<Unit, Continuation<? super Unit>, Object> {
      int label;
      final ExtendedCapacityReportModel this$0;

      startSubscriptions$3(ExtendedCapacityReportModel $receiver, Continuation<? super ExtendedCapacityReportModel.startSubscriptions$3> $completion) {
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
               CoroutineContext var10000 = ExtendedCapacityReportModel.access$getJavaFx(this.this$0);
               Function2 var10001 = new ExtendedCapacityReportModel.startSubscriptions$3.$1(this.this$0, null);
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
         return new ExtendedCapacityReportModel.startSubscriptions$3(this.this$0, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull Unit p1, @Nullable Continuation<? super Unit> p2) {
         return ((ExtendedCapacityReportModel.startSubscriptions$3)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "ExtendedCapacityReportModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.extended.ExtendedCapacityReportModel$startSubscriptions$3$1"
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
         final ExtendedCapacityReportModel this$0;

         $1(ExtendedCapacityReportModel $receiver, Continuation<? super ExtendedCapacityReportModel.startSubscriptions$3.$1> $completion) {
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
            return new ExtendedCapacityReportModel.startSubscriptions$3.$1(this.this$0, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((ExtendedCapacityReportModel.startSubscriptions$3.$1)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "ExtendedCapacityReportModel.kt",
      l = 57,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.extended.ExtendedCapacityReportModel$startSubscriptions$dataChanged$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bH\u008a@",
      d2 = {
            "<anonymous>",
            "",
            "capacityTestInfo",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/base/CapacityTestResultReportCumulatedData;",
            "bbpDetails",
            "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BbpDetails;",
            "bctDetails",
            "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctDetails;",
            "bctStatus",
            "Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctStatusInfo;",
            "bctBbpGuarantee",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/extended/GuaranteeResultReportCumulatedData;"
      }
   )
   static final class startSubscriptions$dataChanged$1
      extends SuspendLambda
      implements Function6<CapacityTestResultReportCumulatedData, BbpDetails, com.bosch.ebike.diagnostic.domain.bct.api.data.BctDetails, BctStatusInfo, GuaranteeResultReportCumulatedData, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      Object L$1;
      Object L$2;
      Object L$3;
      Object L$4;
      final ExtendedCapacityReportModel this$0;

      startSubscriptions$dataChanged$1(
         ExtendedCapacityReportModel $receiver, Continuation<? super ExtendedCapacityReportModel.startSubscriptions$dataChanged$1> $completion
      ) {
         super(6, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object var8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               CapacityTestResultReportCumulatedData capacityTestInfo = (CapacityTestResultReportCumulatedData)this.L$0;
               BbpDetails bbpDetails = (BbpDetails)this.L$1;
               com.bosch.ebike.diagnostic.domain.bct.api.data.BctDetails bctDetails = (com.bosch.ebike.diagnostic.domain.bct.api.data.BctDetails)this.L$2;
               BctStatusInfo bctStatus = (BctStatusInfo)this.L$3;
               GuaranteeResultReportCumulatedData bctBbpGuarantee = (GuaranteeResultReportCumulatedData)this.L$4;
               ExtendedCapacityReportCumulatedData extendedCapacityReportCumulatedData = new ExtendedCapacityReportCumulatedData();
               CoroutineContext var10000 = ExtendedCapacityReportModel.access$getJavaFx(this.this$0);
               Function2 var10001 = new ExtendedCapacityReportModel.startSubscriptions$dataChanged$1.$1(
                  extendedCapacityReportCumulatedData, capacityTestInfo, bbpDetails, bctDetails, this.this$0, bctStatus, bctBbpGuarantee, null
               );
               Continuation var10002 = this;
               this.L$0 = null;
               this.L$1 = null;
               this.L$2 = null;
               this.L$3 = null;
               this.label = 1;
               if (BuildersKt.withContext(var10000, var10001, var10002) == var8) {
                  return var8;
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
      public final Object invoke(
         @NotNull CapacityTestResultReportCumulatedData p1,
         @Nullable BbpDetails p2,
         @Nullable com.bosch.ebike.diagnostic.domain.bct.api.data.BctDetails p3,
         @Nullable BctStatusInfo p4,
         @NotNull GuaranteeResultReportCumulatedData p5,
         @Nullable Continuation<? super Unit> p6
      ) {
         ExtendedCapacityReportModel.startSubscriptions$dataChanged$1 var7 = new ExtendedCapacityReportModel.startSubscriptions$dataChanged$1(this.this$0, p6);
         var7.L$0 = p1;
         var7.L$1 = p2;
         var7.L$2 = p3;
         var7.L$3 = p4;
         var7.L$4 = p5;
         return var7.invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "ExtendedCapacityReportModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.extended.ExtendedCapacityReportModel$startSubscriptions$dataChanged$1$1"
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
         final ExtendedCapacityReportCumulatedData $extendedCapacityReportCumulatedData;
         final CapacityTestResultReportCumulatedData $capacityTestInfo;
         final BbpDetails $bbpDetails;
         final com.bosch.ebike.diagnostic.domain.bct.api.data.BctDetails $bctDetails;
         final ExtendedCapacityReportModel this$0;
         final BctStatusInfo $bctStatus;
         final GuaranteeResultReportCumulatedData $bctBbpGuarantee;

         $1(
            ExtendedCapacityReportCumulatedData $extendedCapacityReportCumulatedData,
            CapacityTestResultReportCumulatedData $capacityTestInfo,
            BbpDetails $bbpDetails,
            com.bosch.ebike.diagnostic.domain.bct.api.data.BctDetails $bctDetails,
            ExtendedCapacityReportModel $receiver,
            BctStatusInfo $bctStatus,
            GuaranteeResultReportCumulatedData $bctBbpGuarantee,
            Continuation<? super ExtendedCapacityReportModel.startSubscriptions$dataChanged$1.$1> $completion
         ) {
            super(2, $completion);
            this.$extendedCapacityReportCumulatedData = $extendedCapacityReportCumulatedData;
            this.$capacityTestInfo = $capacityTestInfo;
            this.$bbpDetails = $bbpDetails;
            this.$bctDetails = $bctDetails;
            this.this$0 = $receiver;
            this.$bctStatus = $bctStatus;
            this.$bctBbpGuarantee = $bctBbpGuarantee;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  this.$extendedCapacityReportCumulatedData.setCapacityTestResultReportData(this.$capacityTestInfo);
                  this.$extendedCapacityReportCumulatedData.setBbpDetails(this.$bbpDetails);
                  this.$extendedCapacityReportCumulatedData.setBctDetails(this.$bctDetails);
                  this.$extendedCapacityReportCumulatedData.setBctIssues(this.this$0.loadBctIssues());
                  this.$extendedCapacityReportCumulatedData.setCapacityTestIssues(this.this$0.loadCapacityTestIssues(this.$bctStatus));
                  this.$extendedCapacityReportCumulatedData.setGuaranteeReportCumulatedData(this.$bctBbpGuarantee);
                  this.this$0.getCapacityReportCumulatedDataProperty().setValue(this.$extendedCapacityReportCumulatedData);
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return new ExtendedCapacityReportModel.startSubscriptions$dataChanged$1.$1(
               this.$extendedCapacityReportCumulatedData,
               this.$capacityTestInfo,
               this.$bbpDetails,
               this.$bctDetails,
               this.this$0,
               this.$bctStatus,
               this.$bctBbpGuarantee,
               $completion
            );
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((ExtendedCapacityReportModel.startSubscriptions$dataChanged$1.$1)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }
}
