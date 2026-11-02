package com.bosch.ebike.diagnostic.bdp.ui.view.statusarea.componenttile;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ComponentRuntimeState;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ComponentStateWrapper;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.CurrentRole;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.IsLoggedIn;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.ComponentIssueDetails.Severity;
import com.bosch.ebike.diagnostic.base.domain.framework.util.SpecialStateUtils;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconViewProperty;
import com.bosch.ebike.diagnostic.base.ui.style.BdColor;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.ComponentUtils;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel;
import com.bosch.ebike.diagnostic.bdp.ui.service.productname.DiagnosableProductNameProvider;
import com.bosch.ebike.diagnostic.bdp.ui.service.productname.ProductNameService;
import com.bosch.ebike.diagnostic.common.bus.legacy.BusFlowKt;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewComponent;
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewComponentId;
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewService;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import javafx.beans.property.SimpleObjectProperty;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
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
   d1 = "\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001/B)\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\b\u0010!\u001a\u00020\"H\u0016J\b\u0010#\u001a\u00020\"H\u0016J=\u0010$\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020'0%2\b\u0010(\u001a\u0004\u0018\u00010)2\b\u0010*\u001a\u0004\u0018\u00010+2\u0006\u0010,\u001a\u00020\u00132\u0006\u0010-\u001a\u00020\rH\u0000\u00a2\u0006\u0002\b.R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\fX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\r0\u0018\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u001b\u001a\u00020\u001cX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 \u00a8\u00060",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/statusarea/componenttile/NavigationTileModel;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/view/BdModel;",
         "base",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewComponentId;",
         "mixin",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/UiParticipantMixin;",
         "diagnosableProductNameProvider",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/service/productname/DiagnosableProductNameProvider;",
         "diagnosticOverviewService",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewService;",
         "(Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewComponentId;Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/UiParticipantMixin;Lcom/bosch/ebike/diagnostic/bdp/ui/service/productname/DiagnosableProductNameProvider;Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewService;)V",
         "componentFlow",
         "Lkotlinx/coroutines/flow/Flow;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewComponent;",
         "icoStatusProperty",
         "Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIconViewProperty;",
         "getIcoStatusProperty",
         "()Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIconViewProperty;",
         "isIbdAndLoggedInFlow",
         "",
         "()Lkotlinx/coroutines/flow/Flow;",
         "setIbdAndLoggedInFlow",
         "(Lkotlinx/coroutines/flow/Flow;)V",
         "latestComponentInfoProperty",
         "Ljavafx/beans/property/SimpleObjectProperty;",
         "getLatestComponentInfoProperty",
         "()Ljavafx/beans/property/SimpleObjectProperty;",
         "productNameService",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/service/productname/ProductNameService;",
         "getProductNameService",
         "()Lcom/bosch/ebike/diagnostic/bdp/ui/service/productname/ProductNameService;",
         "setProductNameService",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/service/productname/ProductNameService;)V",
         "startSubscriptions",
         "",
         "stopSubscriptions",
         "updateStateIcon",
         "Lkotlin/Pair;",
         "Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon;",
         "Lcom/bosch/ebike/diagnostic/base/ui/style/BdColor;",
         "worstComponentState",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentStateWrapper;",
         "worstIssueSeverity",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/common/ComponentIssueDetails$Severity;",
         "isIbdAndLoggedIn",
         "componentInfo",
         "updateStateIcon$bdp_ui",
         "Provider",
         "bdp-ui"
   }
)
public final class NavigationTileModel extends BdModel {
   @NotNull
   private final UiParticipantMixin mixin;
   @NotNull
   private final DiagnosableProductNameProvider diagnosableProductNameProvider;
   @NotNull
   private final DiagnosticOverviewService diagnosticOverviewService;
   @NotNull
   private final SimpleObjectProperty<DiagnosticOverviewComponent> latestComponentInfoProperty;
   @NotNull
   private final BdIconViewProperty icoStatusProperty;
   @NotNull
   private ProductNameService productNameService;
   @NotNull
   private Flow<? extends DiagnosticOverviewComponent> componentFlow;
   @NotNull
   private Flow<Boolean> isIbdAndLoggedInFlow;

   @Inject
   public NavigationTileModel(
      @Assisted @NotNull DiagnosticOverviewComponentId base,
      @NotNull UiParticipantMixin mixin,
      @NotNull DiagnosableProductNameProvider diagnosableProductNameProvider,
      @NotNull DiagnosticOverviewService diagnosticOverviewService
   ) {
      super();
      Intrinsics.checkNotNullParameter(base, "base");
      Intrinsics.checkNotNullParameter(mixin, "mixin");
      Intrinsics.checkNotNullParameter(diagnosableProductNameProvider, "diagnosableProductNameProvider");
      Intrinsics.checkNotNullParameter(diagnosticOverviewService, "diagnosticOverviewService");
      this.mixin = mixin;
      this.diagnosableProductNameProvider = diagnosableProductNameProvider;
      this.diagnosticOverviewService = diagnosticOverviewService;
      this.latestComponentInfoProperty = new SimpleObjectProperty<>();
      this.icoStatusProperty = new BdIconViewProperty();
      this.componentFlow = this.diagnosticOverviewService.getOverviewFlow(base);
      ProductNameService productNameServiceValue = this.diagnosableProductNameProvider.get((Flow<DiagnosticOverviewComponent>)(Object)this.componentFlow);
      Intrinsics.checkNotNullExpressionValue(productNameServiceValue, "diagnosableProductNameProvider.get(componentFlow)");
      this.productNameService = productNameServiceValue;
      this.isIbdAndLoggedInFlow = FlowKt.combine(
         BusFlowKt.busFlow(this.mixin.getBus(), CurrentRole.INSTANCE),
         BusFlowKt.busFlow(this.mixin.getBus(), IsLoggedIn.INSTANCE),
         new NavigationTileModel.$1(null)
      );
   }

   @NotNull
   public final SimpleObjectProperty<DiagnosticOverviewComponent> getLatestComponentInfoProperty() {
      return this.latestComponentInfoProperty;
   }

   @NotNull
   public final BdIconViewProperty getIcoStatusProperty() {
      return this.icoStatusProperty;
   }

   @NotNull
   public final ProductNameService getProductNameService() {
      return this.productNameService;
   }

   public final void setProductNameService(@NotNull ProductNameService $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.productNameService = $set$$$;
   }

   @NotNull
   public final Flow<Boolean> isIbdAndLoggedInFlow() {
      return this.isIbdAndLoggedInFlow;
   }

   public final void setIbdAndLoggedInFlow(@NotNull Flow<Boolean> $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.isIbdAndLoggedInFlow = $set$$$;
   }

   @Override
   public void startSubscriptions() {
      super.startSubscriptions();
      this.productNameService.startSubscriptions();
      FlowKt.launchIn(FlowKt.onEach(this.componentFlow, new NavigationTileModel.startSubscriptions$1(this, null)), this.getScope());
      FlowKt.launchIn(FlowKt.combine(this.isIbdAndLoggedInFlow, this.componentFlow, new NavigationTileModel.startSubscriptions$2(this, null)), this.getScope());
   }

   @Override
   public void stopSubscriptions() {
      super.stopSubscriptions();
      this.productNameService.stopSubscriptions();
   }

   @NotNull
   public final Pair<BdIcon, BdColor> updateStateIcon$bdp_ui(
      @Nullable ComponentStateWrapper worstComponentState,
      @Nullable Severity worstIssueSeverity,
      boolean isIbdAndLoggedIn,
      @NotNull DiagnosticOverviewComponent componentInfo
   ) {
      Intrinsics.checkNotNullParameter(componentInfo, "componentInfo");
      if (!componentInfo.getConnected()) {
         this.icoStatusProperty.visibleProperty().set(false);
         return TuplesKt.to(BdIcon.EMPTY, BdColor.TRANSPARENT);
      }

      this.icoStatusProperty.visibleProperty().set(true);
      if (ComponentRuntimeState.UNPROGRAMMED.isWrappedIn(worstComponentState)) {
         return TuplesKt.to(BdIcon.SETTINGS_ATTENTION, BdColor.BLACK);
      }

      if (isIbdAndLoggedIn && componentInfo.getUpdateAvailable()) {
         Severity[] criticalSeverities = new Severity[]{Severity.CRITICAL_ERROR, Severity.ERROR};
         if (!CollectionsKt.contains(SetsKt.setOf(criticalSeverities), worstIssueSeverity)) {
            return TuplesKt.to(BdIcon.COMPONENT_UPDATE_WARNING_COLOR, BdColor.WARNING);
         }
      }
      return switch (worstIssueSeverity == null ? -1 : NavigationTileModel.WhenMappings.$EnumSwitchMapping$0[worstIssueSeverity.ordinal()]) {
         case -1 -> TuplesKt.to(BdIcon.ALERT_SUCCESS_FILLED, BdColor.OK);
         default -> throw new NoWhenBranchMatchedException();
         case 1 -> TuplesKt.to(BdIcon.ALERT_ERROR_FILLED, BdColor.BLACK);
         case 2 -> TuplesKt.to(BdIcon.ALERT_ERROR_FILLED, BdColor.ERROR);
         case 3 -> TuplesKt.to(BdIcon.ALERT_WARNING_FILLED, BdColor.WARNING);
         case 4 -> TuplesKt.to(BdIcon.ALERT_INFO, BdColor.BLACK);
      };
   }

   public static final CoroutineDispatcher access$getJavaFx(NavigationTileModel $this) {
      return $this.getJavaFx();
   }

   @DebugMetadata(
      f = "NavigationTileModel.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.statusarea.componenttile.NavigationTileModel$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001H\u008a@",
      d2 = {"<anonymous>", "", "currentRole", "Lcom/bosch/ebike/diagnostic/common/common/data/RoleType;", "isLoggedIn"}
   )
   static final class $1 extends SuspendLambda implements Function3<RoleType, Boolean, Continuation<? super Boolean>, Object> {
      int label;
      Object L$0;
      Object L$1;

      $1(Continuation $completion) {
         super(3, $completion);
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               RoleType currentRole = (RoleType)this.L$0;
               Boolean isLoggedIn = (Boolean)this.L$1;
               return Boxing.boxBoolean(currentRole == RoleType.IBD && Intrinsics.areEqual(isLoggedIn, Boxing.boxBoolean(true)));
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(@Nullable RoleType p1, @Nullable Boolean p2, @Nullable Continuation<? super Boolean> p3) {
         NavigationTileModel.$1 continuation = new NavigationTileModel.$1(p3);
         continuation.L$0 = p1;
         continuation.L$1 = p2;
         return continuation.invokeSuspend(Unit.INSTANCE);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/view/statusarea/componenttile/NavigationTileModel$Provider;",
            "",
            "get",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/view/statusarea/componenttile/NavigationTileModel;",
            "base",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewComponentId;",
            "bdp-ui"
      }
   )
   public interface Provider {
      @NotNull
      NavigationTileModel get(@NotNull DiagnosticOverviewComponentId base);
   }

   @DebugMetadata(
      f = "NavigationTileModel.kt",
      l = 69,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.statusarea.componenttile.NavigationTileModel$startSubscriptions$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewComponent;"}
   )
   static final class startSubscriptions$1 extends SuspendLambda implements Function2<DiagnosticOverviewComponent, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final NavigationTileModel this$0;

      startSubscriptions$1(NavigationTileModel $receiver, Continuation $completion) {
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
               DiagnosticOverviewComponent it = (DiagnosticOverviewComponent)this.L$0;
               CoroutineContext context = NavigationTileModel.access$getJavaFx(this.this$0);
               Function2 block = new NavigationTileModel.startSubscriptions$1.$1(this.this$0, it, null);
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
         NavigationTileModel.startSubscriptions$1 continuation = new NavigationTileModel.startSubscriptions$1(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object) continuation;
      }

      @Nullable
      public final Object invoke(@NotNull DiagnosticOverviewComponent p1, @Nullable Continuation<? super Unit> p2) {
         return ((NavigationTileModel.startSubscriptions$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "NavigationTileModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.statusarea.componenttile.NavigationTileModel$startSubscriptions$1$1"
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
         final NavigationTileModel this$0;
         final DiagnosticOverviewComponent $it;

         $1(NavigationTileModel $receiver, DiagnosticOverviewComponent $it, Continuation $completion) {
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
                  this.this$0.getLatestComponentInfoProperty().set(this.$it);
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object) new NavigationTileModel.startSubscriptions$1.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((NavigationTileModel.startSubscriptions$1.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "NavigationTileModel.kt",
      l = 78,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.statusarea.componenttile.NavigationTileModel$startSubscriptions$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u008a@",
      d2 = {"<anonymous>", "", "isIbdAndLoggedIn", "", "componentInfo", "Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewComponent;"}
   )
   static final class startSubscriptions$2 extends SuspendLambda implements Function3<Boolean, DiagnosticOverviewComponent, Continuation<? super Unit>, Object> {
      int label;
      boolean Z$0;
      Object L$0;
      final NavigationTileModel this$0;

      startSubscriptions$2(NavigationTileModel $receiver, Continuation $completion) {
         super(3, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               boolean isIbdAndLoggedIn = this.Z$0;
               DiagnosticOverviewComponent componentInfo = (DiagnosticOverviewComponent)this.L$0;
               ComponentStateWrapper worstComponentState = SpecialStateUtils.getWorstComponentState(componentInfo.getRuntimeStates());
               Severity worstIssueSeverity = ComponentUtils.evaluateWorstIssueSeverity(componentInfo.getIssues());
               CoroutineContext context = NavigationTileModel.access$getJavaFx(this.this$0);
               Function2 block = new NavigationTileModel.startSubscriptions$2.$1(
                  this.this$0, worstComponentState, worstIssueSeverity, isIbdAndLoggedIn, componentInfo, null
               );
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

      @Nullable
      public final Object invoke(boolean p1, @NotNull DiagnosticOverviewComponent p2, @Nullable Continuation<? super Unit> p3) {
         NavigationTileModel.startSubscriptions$2 continuation = new NavigationTileModel.startSubscriptions$2(this.this$0, p3);
         continuation.Z$0 = p1;
         continuation.L$0 = p2;
         return continuation.invokeSuspend(Unit.INSTANCE);
      }

      // Original: Brücke Object invoke(Object,Object,Object) -> boolean; in Java eine zweite Überladung
      public final Object invoke(@Nullable Boolean p1, @NotNull DiagnosticOverviewComponent p2, @Nullable Continuation<? super Unit> p3) {
         return this.invoke(p1.booleanValue(), p2, p3);
      }

      @DebugMetadata(
         f = "NavigationTileModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.statusarea.componenttile.NavigationTileModel$startSubscriptions$2$1"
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
         final NavigationTileModel this$0;
         final ComponentStateWrapper $worstComponentState;
         final Severity $worstIssueSeverity;
         final boolean $isIbdAndLoggedIn;
         final DiagnosticOverviewComponent $componentInfo;

         $1(
            NavigationTileModel $receiver,
            ComponentStateWrapper $worstComponentState,
            Severity $worstIssueSeverity,
            boolean $isIbdAndLoggedIn,
            DiagnosticOverviewComponent $componentInfo,
            Continuation $completion
         ) {
            super(2, $completion);
            this.this$0 = $receiver;
            this.$worstComponentState = $worstComponentState;
            this.$worstIssueSeverity = $worstIssueSeverity;
            this.$isIbdAndLoggedIn = $isIbdAndLoggedIn;
            this.$componentInfo = $componentInfo;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  Pair iconAndColor = this.this$0
                     .updateStateIcon$bdp_ui(this.$worstComponentState, this.$worstIssueSeverity, this.$isIbdAndLoggedIn, this.$componentInfo);
                  BdIcon newIcon = (BdIcon)iconAndColor.component1();
                  BdColor newColor = (BdColor)iconAndColor.component2();
                  this.this$0.getIcoStatusProperty().iconProperty().set(newIcon);
                  this.this$0.getIcoStatusProperty().fillProperty().set(newColor.get());
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object) new NavigationTileModel.startSubscriptions$2.$1(
               this.this$0, this.$worstComponentState, this.$worstIssueSeverity, this.$isIbdAndLoggedIn, this.$componentInfo, $completion
            );
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((NavigationTileModel.startSubscriptions$2.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   // $FF: synthetic class
   // REKONSTRUIERT aus Bytecode: Kotlin-WhenMappings
   public static final class WhenMappings {
      private WhenMappings() {
      }

      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] enumSwitchMapping = new int[Severity.values().length];
         enumSwitchMapping[Severity.CRITICAL_ERROR.ordinal()] = 1;
         enumSwitchMapping[Severity.ERROR.ordinal()] = 2;
         enumSwitchMapping[Severity.WARNING.ordinal()] = 3;
         enumSwitchMapping[Severity.INFO.ordinal()] = 4;
         $EnumSwitchMapping$0 = enumSwitchMapping;
      }
   }
}
