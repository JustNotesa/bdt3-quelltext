package com.bosch.ebike.diagnostic.bdp.ui.view.statusarea;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModuleModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.statusarea.componenttile.NavigationTileView;
import com.bosch.ebike.diagnostic.bdp.ui.view.statusarea.componenttile.NavigationTileViewModel;
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewService;
import com.bosch.ebike.diagnostic.service.GenerationService;
import de.saxsys.mvvmfx.ViewTuple;
import java.util.List;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\b\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0018H\u0016R\u0011\u0010\u000b\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eRe\u0010\u000f\u001aV\u0012$\u0012\"\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0013 \u0014*\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00110\u0011 \u0014**\u0012$\u0012\"\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0013 \u0014*\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00110\u0011\u0018\u00010\u00100\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001a",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/statusarea/StatusAreaModel;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/view/BdModuleModel;",
         "service",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewService;",
         "generation",
         "Lcom/bosch/ebike/diagnostic/service/GenerationService;",
         "viewLoader",
         "Lcom/bosch/ebike/diagnostic/base/ui/control/bdview/BdFluentViewLoader;",
         "navigationTileViewModelProvider",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/statusarea/componenttile/NavigationTileViewModel$Provider;",
         "(Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewService;Lcom/bosch/ebike/diagnostic/service/GenerationService;Lcom/bosch/ebike/diagnostic/base/ui/control/bdview/BdFluentViewLoader;Lcom/bosch/ebike/diagnostic/bdp/ui/view/statusarea/componenttile/NavigationTileViewModel$Provider;)V",
         "bikeConnected",
         "Ljavafx/beans/property/BooleanProperty;",
         "getBikeConnected",
         "()Ljavafx/beans/property/BooleanProperty;",
         "connectedComponentsList",
         "Ljavafx/collections/ObservableList;",
         "Lde/saxsys/mvvmfx/ViewTuple;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/statusarea/componenttile/NavigationTileView;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/statusarea/componenttile/NavigationTileViewModel;",
         "kotlin.jvm.PlatformType",
         "getConnectedComponentsList",
         "()Ljavafx/collections/ObservableList;",
         "startSubscriptions",
         "",
         "stopSubscriptions",
         "bdp-ui"
   }
)
public final class StatusAreaModel extends BdModuleModel {
   @NotNull
   private final DiagnosticOverviewService service;
   @NotNull
   private final GenerationService generation;
   @NotNull
   private final BdFluentViewLoader viewLoader;
   @NotNull
   private final NavigationTileViewModel.Provider navigationTileViewModelProvider;
   @NotNull
   private final BooleanProperty bikeConnected;
   private final ObservableList<ViewTuple<NavigationTileView, NavigationTileViewModel>> connectedComponentsList;

   @Inject
   public StatusAreaModel(
      @NotNull DiagnosticOverviewService service,
      @NotNull GenerationService generation,
      @NotNull BdFluentViewLoader viewLoader,
      @NotNull NavigationTileViewModel.Provider navigationTileViewModelProvider
   ) {
      super();
      Intrinsics.checkNotNullParameter(service, "service");
      Intrinsics.checkNotNullParameter(generation, "generation");
      Intrinsics.checkNotNullParameter(viewLoader, "viewLoader");
      Intrinsics.checkNotNullParameter(navigationTileViewModelProvider, "navigationTileViewModelProvider");
      this.service = service;
      this.generation = generation;
      this.viewLoader = viewLoader;
      this.navigationTileViewModelProvider = navigationTileViewModelProvider;
      this.bikeConnected = new SimpleBooleanProperty();
      this.connectedComponentsList = FXCollections.observableArrayList();
   }

   @NotNull
   public final BooleanProperty getBikeConnected() {
      return this.bikeConnected;
   }

   public final ObservableList<ViewTuple<NavigationTileView, NavigationTileViewModel>> getConnectedComponentsList() {
      return this.connectedComponentsList;
   }

   @Override
   public void startSubscriptions() {
      super.startSubscriptions();
      Flow $this$map$iv = this.generation.getGeneration();
      int $i$f$map = 0;
      Flow $this$unsafeTransform$iv$iv = $this$map$iv;
      int $i$f$unsafeTransform = 0;
      int $i$f$unsafeFlow = 0;
      Flow bikeConnectedFlow = FlowKt.flowOn(new StatusAreaModel$startSubscriptions$$inlined$map$1($this$unsafeTransform$iv$iv), this.getDefault());
      Flow $this$map$ivx = FlowKt.conflate(this.service.getConfiguredComponents());
      int $i$f$mapx = 0;
      Flow $this$unsafeTransform$iv$ivx = $this$map$ivx;
      $i$f$unsafeFlow = 0;
      int $i$f$unsafeFlowx = 0;
      Flow $this$map$ivxx = FlowKt.distinctUntilChanged(new StatusAreaModel$startSubscriptions$$inlined$map$2($this$unsafeTransform$iv$ivx));
      int $i$f$mapxx = 0;
      Flow $this$unsafeTransform$iv$ivxx = $this$map$ivxx;
      $i$f$unsafeFlow = 0;
      $i$f$unsafeFlowx = 0;
      $this$map$iv = FlowKt.flowOn(new StatusAreaModel$startSubscriptions$$inlined$map$3($this$unsafeTransform$iv$ivxx, this), this.getDefault());
      FlowKt.launchIn(
         FlowKt.flowCombine(bikeConnectedFlow, $this$map$iv, new StatusAreaModel.startSubscriptions$1(this, null)),
         CoroutineScopeKt.plus(this.getScope(), this.getJavaFx())
      );
   }

   @Override
   public void stopSubscriptions() {
      super.stopSubscriptions();
      this.bikeConnected.set(false);
      this.connectedComponentsList.stream().map(ViewTuple::getViewModel).forEach(BdViewModel::unload);
      this.connectedComponentsList.clear();
   }

   public static final BdFluentViewLoader access$getViewLoader$p(StatusAreaModel $this) {
      return $this.viewLoader;
   }

   public static final NavigationTileViewModel.Provider access$getNavigationTileViewModelProvider$p(StatusAreaModel $this) {
      return $this.navigationTileViewModelProvider;
   }

   @DebugMetadata(
      f = "StatusAreaModel.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.statusarea.StatusAreaModel$startSubscriptions$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u001c\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012L\u0010\u0003\u001aH\u0012D\u0012B\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\b0\b \u0007* \u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\b0\b\u0018\u00010\u00050\u00050\u0004H\u008a@",
      d2 = {
            "<anonymous>",
            "",
            "connected",
            "components",
            "",
            "Lde/saxsys/mvvmfx/ViewTuple;",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/view/statusarea/componenttile/NavigationTileView;",
            "kotlin.jvm.PlatformType",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/view/statusarea/componenttile/NavigationTileViewModel;"
      }
   )
   static final class startSubscriptions$1
      extends SuspendLambda
      implements Function3<Boolean, List<? extends ViewTuple<NavigationTileView, NavigationTileViewModel>>, Continuation<? super Boolean>, Object> {
      int label;
      boolean Z$0;
      Object L$0;
      final StatusAreaModel this$0;

      startSubscriptions$1(StatusAreaModel $receiver, Continuation $completion) {
         super(3, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               boolean connected = this.Z$0;
               List components = (List)this.L$0;
               this.this$0.getBikeConnected().setValue(Boxing.boxBoolean(connected));
               this.this$0.getConnectedComponentsList().clear();
               return Boxing.boxBoolean(this.this$0.getConnectedComponentsList().setAll(components));
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(
         boolean p1, @NotNull List<? extends ViewTuple<NavigationTileView, NavigationTileViewModel>> p2, @Nullable Continuation<? super Boolean> p3
      ) {
         StatusAreaModel.startSubscriptions$1 var4 = new StatusAreaModel.startSubscriptions$1(this.this$0, p3);
         var4.Z$0 = p1;
         var4.L$0 = p2;
         return var4.invokeSuspend(Unit.INSTANCE);
      }

      /**
       * Die Klasse implementiert {@code Function3<Boolean, …>}; Java verlangt daher genau
       * {@code invoke(Boolean, …)}. Der Original-Bytecode von Kotlin führt die eigentliche
       * Implementierung mit dem primitiven {@code boolean} und erzeugt die Boxing-Bridge
       * {@code invoke(Object, Object, Object)} selbst – diese wird hier von javac erzeugt.
       */
      @Nullable
      public final Object invoke(
         @Nullable Boolean p1, @NotNull List<? extends ViewTuple<NavigationTileView, NavigationTileViewModel>> p2, @Nullable Continuation<? super Boolean> p3
      ) {
         return this.invoke(p1.booleanValue(), p2, p3);
      }
   }
}
