package com.bosch.ebike.diagnostic.bdp.ui.common.control.problem.common;

import java.util.function.Consumer;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Diagnosable;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.BikeComponentIssue;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.Issue;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.IssueMetaData;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewComponent;
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewComponentId;
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewComponentIdBes2;
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewComponentIdBes3;
import com.bosch.ebike.diagnostic.feature.permissions.api.PermissionsService;
import com.bosch.ebike.diagnostic.feature.permissions.api.data.Permission;
import com.bosch.ebike.diagnostic.service.bes2.Bes2BikeInformationService;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2Component;
import com.google.inject.Inject;
import java.util.List;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 ,2\u00020\u0001:\u0001,B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ,\u0010\u001f\u001a\u00020 2\u0014\u0010\u0015\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00180\u00170!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020#J\u0006\u0010%\u001a\u00020&J\u000e\u0010'\u001a\u00020 2\u0006\u0010(\u001a\u00020)J\b\u0010*\u001a\u00020 H\u0016J\b\u0010+\u001a\u00020 H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0011\u0010\r\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001f\u0010\u0015\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00180\u00170\u0016\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u001b\u001a\u00020\u001c\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006-",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/control/problem/common/ProblemModel;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/view/BdModel;",
         "permissionsService",
         "Lcom/bosch/ebike/diagnostic/feature/permissions/api/PermissionsService;",
         "bes2BikeInformationService",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BikeInformationService;",
         "mixin",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/UiParticipantMixin;",
         "(Lcom/bosch/ebike/diagnostic/feature/permissions/api/PermissionsService;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BikeInformationService;Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/UiParticipantMixin;)V",
         "bes2Component",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2Component;",
         "bes3Component",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
         "deleteIssuesButtonVisibilityBinding",
         "Ljavafx/beans/binding/BooleanBinding;",
         "getDeleteIssuesButtonVisibilityBinding",
         "()Ljavafx/beans/binding/BooleanBinding;",
         "hideDeleteIssuesProperty",
         "Ljavafx/beans/property/SimpleBooleanProperty;",
         "getHideDeleteIssuesProperty",
         "()Ljavafx/beans/property/SimpleBooleanProperty;",
         "issues",
         "Ljavafx/collections/ObservableList;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/common/Issue;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/common/IssueMetaData;",
         "getIssues",
         "()Ljavafx/collections/ObservableList;",
         "mayDeleteIssuesProperty",
         "Ljavafx/beans/property/BooleanProperty;",
         "getMayDeleteIssuesProperty",
         "()Ljavafx/beans/property/BooleanProperty;",
         "deleteIssues",
         "",
         "",
         "onSuccess",
         "Ljava/lang/Runnable;",
         "onError",
         "isBes2Issue",
         "",
         "setComponent",
         "overviewComponent",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewComponent;",
         "startSubscriptions",
         "stopSubscriptions",
         "Companion",
         "eds-bdp-ui"
   }
)
public final class ProblemModel extends BdModel {
   @NotNull
   public static final ProblemModel.Companion Companion = new ProblemModel.Companion(null);
   @NotNull
   private final PermissionsService permissionsService;
   @NotNull
   private final Bes2BikeInformationService bes2BikeInformationService;
   @NotNull
   private final UiParticipantMixin mixin;
   @NotNull
   private final BooleanProperty mayDeleteIssuesProperty;
   @NotNull
   private final SimpleBooleanProperty hideDeleteIssuesProperty;
   @NotNull
   private final BooleanBinding deleteIssuesButtonVisibilityBinding;
   @NotNull
   private final ObservableList<Issue<? extends IssueMetaData>> issues;
   @Nullable
   private Component bes3Component;
   @Nullable
   private Bes2Component bes2Component;
   private static final Logger LOGGER = LoggerFactory.getLogger(ProblemModel.class);

   @Inject
   public ProblemModel(
      @NotNull PermissionsService permissionsService, @NotNull Bes2BikeInformationService bes2BikeInformationService, @NotNull UiParticipantMixin mixin
   ) {
      super();
      Intrinsics.checkNotNullParameter(permissionsService, "permissionsService");
      Intrinsics.checkNotNullParameter(bes2BikeInformationService, "bes2BikeInformationService");
      Intrinsics.checkNotNullParameter(mixin, "mixin");
      this.permissionsService = permissionsService;
      this.bes2BikeInformationService = bes2BikeInformationService;
      this.mixin = mixin;
      this.mayDeleteIssuesProperty = new SimpleBooleanProperty(false);
      this.hideDeleteIssuesProperty = new SimpleBooleanProperty(false);
      BooleanBinding var10001 = this.mayDeleteIssuesProperty.and(this.hideDeleteIssuesProperty.not());
      Intrinsics.checkNotNullExpressionValue(var10001, "mayDeleteIssuesProperty.\u2026leteIssuesProperty.not())");
      this.deleteIssuesButtonVisibilityBinding = var10001;
      ObservableList var4 = FXCollections.observableArrayList();
      Intrinsics.checkNotNullExpressionValue(var4, "observableArrayList()");
      this.issues = var4;
   }

   @NotNull
   public final BooleanProperty getMayDeleteIssuesProperty() {
      return this.mayDeleteIssuesProperty;
   }

   @NotNull
   public final SimpleBooleanProperty getHideDeleteIssuesProperty() {
      return this.hideDeleteIssuesProperty;
   }

   @NotNull
   public final BooleanBinding getDeleteIssuesButtonVisibilityBinding() {
      return this.deleteIssuesButtonVisibilityBinding;
   }

   @NotNull
   public final ObservableList<Issue<? extends IssueMetaData>> getIssues() {
      return this.issues;
   }

   @Override
   public void startSubscriptions() {
      super.startSubscriptions();
      FlowKt.launchIn(
         FlowKt.onEach(this.permissionsService.hasPermission(Permission.SERVICE_DELETE_ISSUES), new ProblemModel.startSubscriptions$1(this, null)),
         CoroutineScopeKt.plus(this.getScope(), this.getJavaFx())
      );
      if (this.bes3Component != null) {
         Component it = this.bes3Component;
         int $i$a$$let$ProblemModel$startSubscriptions$2 = 0;
         UiParticipantMixin var10000 = this.mixin;
         Component var10001 = this.bes3Component;
         Intrinsics.checkNotNull(this.bes3Component);
         var10000.subscribeToDataPointAndReadFromUi(var10001.getDataPoints().getIssues(), (Consumer<List<BikeComponentIssue>>)issues -> startSubscriptions$lambda$1$lambda$0(this, issues));
      }

      if (this.bes2Component != null) {
         Bes2Component it = this.bes2Component;
         int $i$a$$let$ProblemModel$startSubscriptions$3 = 0;
         Bes2BikeInformationService var5 = this.bes2BikeInformationService;
         Bes2Component var6 = this.bes2Component;
         Intrinsics.checkNotNull(this.bes2Component);
         FlowKt.launchIn(
            FlowKt.onEach(var5.getInformationService(var6).getIssues(), new ProblemModel.startSubscriptions$3$1(this, null)),
            CoroutineScopeKt.plus(this.getScope(), this.getJavaFx())
         );
      }
   }

   @Override
   public void stopSubscriptions() {
      super.stopSubscriptions();
      if (this.bes3Component != null) {
         Component it = this.bes3Component;
         int $i$a$$let$ProblemModel$stopSubscriptions$1 = 0;
         UiParticipantMixin var10000 = this.mixin;
         Component var10001 = this.bes3Component;
         Intrinsics.checkNotNull(this.bes3Component);
         var10000.unsubscribeAllFromDataPoint(var10001.getDataPoints().getIssues());
      }
   }

   public final void setComponent(@NotNull DiagnosticOverviewComponent overviewComponent) {
      Intrinsics.checkNotNullParameter(overviewComponent, "overviewComponent");
      this.issues.setAll(overviewComponent.getIssues());
      if (overviewComponent.getIdObj() instanceof DiagnosticOverviewComponentIdBes3) {
         DiagnosticOverviewComponentId var10000 = overviewComponent.getIdObj();
         Intrinsics.checkNotNull(
            var10000, "null cannot be cast to non-null type com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewComponentIdBes3"
         );
         if (((DiagnosticOverviewComponentIdBes3)var10000).getBase() instanceof Component) {
            this.bes2Component = null;
            DiagnosticOverviewComponentId var2 = overviewComponent.getIdObj();
            Intrinsics.checkNotNull(
               var2, "null cannot be cast to non-null type com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewComponentIdBes3"
            );
            Diagnosable var3 = ((DiagnosticOverviewComponentIdBes3)var2).getBase();
            Intrinsics.checkNotNull(
               var3, "null cannot be cast to non-null type com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component"
            );
            this.bes3Component = (Component)var3;
            return;
         }
      }

      if (overviewComponent.getIdObj() instanceof DiagnosticOverviewComponentIdBes2) {
         DiagnosticOverviewComponentId var10001 = overviewComponent.getIdObj();
         Intrinsics.checkNotNull(
            var10001, "null cannot be cast to non-null type com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewComponentIdBes2"
         );
         this.bes2Component = ((DiagnosticOverviewComponentIdBes2)var10001).getBase();
         this.bes3Component = null;
      }
   }

   public final void deleteIssues(@NotNull List<? extends Issue<? extends IssueMetaData>> issues, @NotNull Runnable onSuccess, @NotNull Runnable onError) {
      Intrinsics.checkNotNullParameter(issues, "issues");
      Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
      Intrinsics.checkNotNullParameter(onError, "onError");
      List allowedIssueIds = issues.stream().filter(ProblemModel::deleteIssues$lambda$4).map(ProblemModel::deleteIssues$lambda$5).toList();
      LOGGER.info("Delete issues: will delete the following allowed issue ids: {}", allowedIssueIds);
      if (this.bes3Component != null) {
         Bus var5 = this.mixin.getBus();
         Component var6 = this.bes3Component;
         Intrinsics.checkNotNull(this.bes3Component);
         var5.rpcSync(var6.getMethods().getDeleteIssues(), new Triple<>(allowedIssueIds, onSuccess, onError));
      } else if (this.bes2Component != null) {
         Bes2BikeInformationService var10000 = this.bes2BikeInformationService;
         Bes2Component var10001 = this.bes2Component;
         Intrinsics.checkNotNull(this.bes2Component);
         var10000.getInformationService(var10001).clearErrorMemory().handle(it -> deleteIssues$lambda$6(onError, it), it -> deleteIssues$lambda$7(onSuccess, it));
      } else {
         onError.run();
      }
   }

   public final boolean isBes2Issue() {
      return this.bes2Component != null;
   }

   private static final void startSubscriptions$lambda$1$lambda$0(ProblemModel this$0, List it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      this$0.issues.setAll(it);
   }

   private static final boolean deleteIssues$lambda$4(Issue it) {
      return it.isAllowedToDelete();
   }

   private static final String deleteIssues$lambda$5(Issue it) {
      return it.getIssueId();
   }

   private static final void deleteIssues$lambda$6(Runnable $onError, ErrorResult it) {
      Intrinsics.checkNotNullParameter($onError, "$onError");
      $onError.run();
   }

   private static final void deleteIssues$lambda$7(Runnable $onSuccess, Unit it) {
      Intrinsics.checkNotNullParameter($onSuccess, "$onSuccess");
      $onSuccess.run();
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/common/control/problem/common/ProblemModel$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "eds-bdp-ui"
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
      f = "ProblemModel.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.common.control.problem.common.ProblemModel$startSubscriptions$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class startSubscriptions$1 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
      int label;
      boolean Z$0;
      final ProblemModel this$0;

      startSubscriptions$1(ProblemModel $receiver, Continuation $completion) {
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
               boolean it = this.Z$0;
               this.this$0.getMayDeleteIssuesProperty().setValue(Boxing.boxBoolean(it));
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         ProblemModel.startSubscriptions$1 var3 = new ProblemModel.startSubscriptions$1(this.this$0, $completion);
         var3.Z$0 = (Boolean)value;
         return (Continuation<Unit>)(Object)var3;
      }

      @Nullable
      public final Object invoke(boolean p1, @Nullable Continuation<? super Unit> p2) {
         return ((ProblemModel.startSubscriptions$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @Nullable
      @Override
      public final Object invoke(Boolean p1, @Nullable Continuation<? super Unit> p2) {
         return this.invoke(p1.booleanValue(), p2);
      }
   }

   @DebugMetadata(
      f = "ProblemModel.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.common.control.problem.common.ProblemModel$startSubscriptions$3$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "", "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/common/BikeComponentIssue;"}
   )
   static final class startSubscriptions$3$1 extends SuspendLambda implements Function2<List<BikeComponentIssue>, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final ProblemModel this$0;

      startSubscriptions$3$1(ProblemModel $receiver, Continuation $completion) {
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
               List it = (List)this.L$0;
               this.this$0.getIssues().setAll(it);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         ProblemModel.startSubscriptions$3$1 var3 = new ProblemModel.startSubscriptions$3$1(this.this$0, $completion);
         var3.L$0 = value;
         return (Continuation<Unit>)(Object)var3;
      }

      @Nullable
      public final Object invoke(@Nullable List<BikeComponentIssue> p1, @Nullable Continuation<? super Unit> p2) {
         return ((ProblemModel.startSubscriptions$3$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }
}
