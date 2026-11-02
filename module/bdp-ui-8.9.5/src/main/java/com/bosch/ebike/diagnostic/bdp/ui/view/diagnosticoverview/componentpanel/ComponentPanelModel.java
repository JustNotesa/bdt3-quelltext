package com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.componentpanel;

import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel;
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewComponent;
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewService;
import com.bosch.ebike.diagnostic.feature.permissions.api.PermissionsService;
import com.bosch.ebike.diagnostic.feature.permissions.api.data.Permission;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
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
   d1 = "\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0017B#\b\u0007\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\b\u0010\u0015\u001a\u00020\u0016H\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n8F\u00a2\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/diagnosticoverview/componentpanel/ComponentPanelModel;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/view/BdModel;",
         "diagnosable",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewComponent;",
         "overviewService",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewService;",
         "permissionsService",
         "Lcom/bosch/ebike/diagnostic/feature/permissions/api/PermissionsService;",
         "(Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewComponent;Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewService;Lcom/bosch/ebike/diagnostic/feature/permissions/api/PermissionsService;)V",
         "diagnosableFlow",
         "Lkotlinx/coroutines/flow/Flow;",
         "getDiagnosableFlow",
         "()Lkotlinx/coroutines/flow/Flow;",
         "diagnosticOverviewComponent",
         "Ljavafx/beans/property/ObjectProperty;",
         "getDiagnosticOverviewComponent",
         "()Ljavafx/beans/property/ObjectProperty;",
         "mayViewIssuesProperty",
         "Ljavafx/beans/property/BooleanProperty;",
         "getMayViewIssuesProperty",
         "()Ljavafx/beans/property/BooleanProperty;",
         "startSubscriptions",
         "",
         "Provider",
         "bdp-ui"
   }
)
public final class ComponentPanelModel extends BdModel {
   @Nullable
   private final DiagnosticOverviewComponent diagnosable;
   @NotNull
   private final DiagnosticOverviewService overviewService;
   @NotNull
   private final PermissionsService permissionsService;
   @NotNull
   private final ObjectProperty<DiagnosticOverviewComponent> diagnosticOverviewComponent;
   @NotNull
   private final BooleanProperty mayViewIssuesProperty;

   @Inject
   public ComponentPanelModel(
      @Assisted @javax.annotation.Nullable @Nullable DiagnosticOverviewComponent diagnosable,
      @NotNull DiagnosticOverviewService overviewService,
      @NotNull PermissionsService permissionsService
   ) {
      super();
      Intrinsics.checkNotNullParameter(overviewService, "overviewService");
      Intrinsics.checkNotNullParameter(permissionsService, "permissionsService");
      this.diagnosable = diagnosable;
      this.overviewService = overviewService;
      this.permissionsService = permissionsService;
      this.diagnosticOverviewComponent = new SimpleObjectProperty<>(this.diagnosable);
      this.mayViewIssuesProperty = new SimpleBooleanProperty(false);
   }

   @NotNull
   public final ObjectProperty<DiagnosticOverviewComponent> getDiagnosticOverviewComponent() {
      return this.diagnosticOverviewComponent;
   }

   @NotNull
   public final BooleanProperty getMayViewIssuesProperty() {
      return this.mayViewIssuesProperty;
   }

   @Override
   public void startSubscriptions() {
      super.startSubscriptions();
      if (this.diagnosable != null) {
         Flow diagnosableFlow = this.getDiagnosableFlow();
         Intrinsics.checkNotNull(diagnosableFlow);
         FlowKt.launchIn(FlowKt.onEach(FlowKt.conflate(diagnosableFlow), new ComponentPanelModel.startSubscriptions$1(this, null)), this.getScope());
      }

      FlowKt.launchIn(
         FlowKt.onEach(this.permissionsService.hasPermission(Permission.SERVICE_ERRORS), new ComponentPanelModel.startSubscriptions$2(this, null)),
         this.getScope()
      );
   }

   @Nullable
   public final Flow<DiagnosticOverviewComponent> getDiagnosableFlow() {
      Flow overviewFlow;
      if (this.diagnosable != null) {
         DiagnosticOverviewComponent it = this.diagnosable;
         overviewFlow = this.overviewService.getOverviewFlow(it.getIdObj());
      } else {
         overviewFlow = null;
      }

      return overviewFlow;
   }

   public static final CoroutineDispatcher access$getJavaFx(ComponentPanelModel $this) {
      return $this.getJavaFx();
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/view/diagnosticoverview/componentpanel/ComponentPanelModel$Provider;",
            "",
            "get",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/view/diagnosticoverview/componentpanel/ComponentPanelModel;",
            "diagnosable",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewComponent;",
            "bdp-ui"
      }
   )
   public interface Provider {
      @NotNull
      ComponentPanelModel get(@NotNull DiagnosticOverviewComponent diagnosable);
   }

   @DebugMetadata(
      f = "ComponentPanelModel.kt",
      l = 48,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.componentpanel.ComponentPanelModel$startSubscriptions$1"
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
      final ComponentPanelModel this$0;

      startSubscriptions$1(ComponentPanelModel $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               DiagnosticOverviewComponent it = (DiagnosticOverviewComponent)this.L$0;
               CoroutineContext javaFxContext = ComponentPanelModel.access$getJavaFx(this.this$0);
               Function2 block = new ComponentPanelModel.startSubscriptions$1.$1(this.this$0, it, null);
               Continuation completion = this;
               this.label = 1;
               if (BuildersKt.withContext(javaFxContext, block, completion) == coroutineSuspended) {
                  return coroutineSuspended;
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
         ComponentPanelModel.startSubscriptions$1 continuation = new ComponentPanelModel.startSubscriptions$1(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@NotNull DiagnosticOverviewComponent p1, @Nullable Continuation<? super Unit> p2) {
         return ((ComponentPanelModel.startSubscriptions$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "ComponentPanelModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.componentpanel.ComponentPanelModel$startSubscriptions$1$1"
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
         final ComponentPanelModel this$0;
         final DiagnosticOverviewComponent $it;

         $1(ComponentPanelModel $receiver, DiagnosticOverviewComponent $it, Continuation $completion) {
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
                  this.this$0.getDiagnosticOverviewComponent().set(this.$it);
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new ComponentPanelModel.startSubscriptions$1.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((ComponentPanelModel.startSubscriptions$1.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "ComponentPanelModel.kt",
      l = 54,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.componentpanel.ComponentPanelModel$startSubscriptions$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class startSubscriptions$2 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
      int label;
      boolean Z$0;
      final ComponentPanelModel this$0;

      startSubscriptions$2(ComponentPanelModel $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               boolean it = this.Z$0;
               CoroutineContext javaFxContext = ComponentPanelModel.access$getJavaFx(this.this$0);
               Function2 block = new ComponentPanelModel.startSubscriptions$2.$1(this.this$0, it, null);
               Continuation completion = this;
               this.label = 1;
               if (BuildersKt.withContext(javaFxContext, block, completion) == coroutineSuspended) {
                  return coroutineSuspended;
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
         ComponentPanelModel.startSubscriptions$2 continuation = new ComponentPanelModel.startSubscriptions$2(this.this$0, $completion);
         continuation.Z$0 = (Boolean)value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable Boolean p1, @Nullable Continuation<? super Unit> p2) {
         return ((ComponentPanelModel.startSubscriptions$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "ComponentPanelModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.componentpanel.ComponentPanelModel$startSubscriptions$2$1"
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
         final ComponentPanelModel this$0;
         final boolean $it;

         $1(ComponentPanelModel $receiver, boolean $it, Continuation $completion) {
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
                  this.this$0.getMayViewIssuesProperty().setValue(Boxing.boxBoolean(this.$it));
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new ComponentPanelModel.startSubscriptions$2.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((ComponentPanelModel.startSubscriptions$2.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }
}
