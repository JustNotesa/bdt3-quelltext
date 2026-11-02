package com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.systemdetail;

import com.bosch.ebike.bes3.messagebus.RemoteControlFeaturePropertiesRelease2;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.IbdAssistMode;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.SystemGenerationBrandingService;
import com.bosch.ebike.diagnostic.common.common.data.BikeGeneration;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetail;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BrcFeaturePropertiesRelease2;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.SystemLocked;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.AssistModeChartData;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.AssistModeConfiguration;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.GeneralStatisticsData;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.RideStatisticsData;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.system.SystemDetailsService;
import com.bosch.ebike.diagnostic.service.GenerationService;
import com.google.inject.Inject;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.beans.property.ReadOnlyStringProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.image.Image;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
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
   d1 = "\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\b\u00102\u001a\u000203H\u0016R\u0016\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00178F\u00a2\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0010R\u0011\u0010\u001d\u001a\u00020\u001e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0019\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0\r\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0010R\u0019\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010%0\r\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0010R\u001d\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0(0\r\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010+\u001a\u00020,8F\u00a2\u0006\u0006\u001a\u0004\b-\u0010.R\u0019\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001000\u00178F\u00a2\u0006\u0006\u001a\u0004\b1\u0010\u0019\u00a8\u00064",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/diagnosticoverview/systemdetail/BdSystemModel;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/view/BdModel;",
         "systemDetailsService",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/system/SystemDetailsService;",
         "bikeGenerationService",
         "Lcom/bosch/ebike/diagnostic/service/GenerationService;",
         "systemGenerationBrandingService",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/diagnosticoverview/SystemGenerationBrandingService;",
         "(Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/system/SystemDetailsService;Lcom/bosch/ebike/diagnostic/service/GenerationService;Lcom/bosch/ebike/diagnostic/bdp/ui/view/diagnosticoverview/SystemGenerationBrandingService;)V",
         "_bikeGeneration",
         "Ljavafx/beans/property/SimpleObjectProperty;",
         "Lcom/bosch/ebike/diagnostic/common/common/data/BikeGeneration;",
         "assistModeConfiguration",
         "Ljavafx/beans/property/ObjectProperty;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/AssistModeConfiguration;",
         "getAssistModeConfiguration",
         "()Ljavafx/beans/property/ObjectProperty;",
         "assistModes",
         "Ljavafx/collections/ObservableList;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/data/IbdAssistMode;",
         "getAssistModes",
         "()Ljavafx/collections/ObservableList;",
         "bikeGeneration",
         "Ljavafx/beans/property/ReadOnlyObjectProperty;",
         "getBikeGeneration",
         "()Ljavafx/beans/property/ReadOnlyObjectProperty;",
         "brcFeaturePropertiesRelease2",
         "Lcom/bosch/ebike/bes3/messagebus/RemoteControlFeaturePropertiesRelease2;",
         "getBrcFeaturePropertiesRelease2",
         "brcSystemLocked",
         "Ljavafx/beans/property/BooleanProperty;",
         "getBrcSystemLocked",
         "()Ljavafx/beans/property/BooleanProperty;",
         "generalStatistics",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/GeneralStatisticsData;",
         "getGeneralStatistics",
         "rideStatistics",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/RideStatisticsData;",
         "getRideStatistics",
         "rideStatisticsChart",
         "",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/AssistModeChartData;",
         "getRideStatisticsChart",
         "systemHeadingProperty",
         "Ljavafx/beans/property/ReadOnlyStringProperty;",
         "getSystemHeadingProperty",
         "()Ljavafx/beans/property/ReadOnlyStringProperty;",
         "systemImageProperty",
         "Ljavafx/scene/image/Image;",
         "getSystemImageProperty",
         "startSubscriptions",
         "",
         "bdp-ui"
   }
)
public final class BdSystemModel extends BdModel {
   @NotNull
   private final SystemDetailsService systemDetailsService;
   @NotNull
   private final GenerationService bikeGenerationService;
   @NotNull
   private final SystemGenerationBrandingService systemGenerationBrandingService;
   @NotNull
   private final SimpleObjectProperty<BikeGeneration> _bikeGeneration;
   @NotNull
   private final ObservableList<IbdAssistMode> assistModes;
   @NotNull
   private final ObjectProperty<GeneralStatisticsData> generalStatistics;
   @NotNull
   private final ObjectProperty<RideStatisticsData> rideStatistics;
   @NotNull
   private final ObjectProperty<List<AssistModeChartData>> rideStatisticsChart;
   @NotNull
   private final ObjectProperty<AssistModeConfiguration> assistModeConfiguration;
   @NotNull
   private final ObjectProperty<RemoteControlFeaturePropertiesRelease2> brcFeaturePropertiesRelease2;
   @NotNull
   private final BooleanProperty brcSystemLocked;

   @Inject
   public BdSystemModel(
      @NotNull SystemDetailsService systemDetailsService,
      @NotNull GenerationService bikeGenerationService,
      @NotNull SystemGenerationBrandingService systemGenerationBrandingService
   ) {
      super();
      Intrinsics.checkNotNullParameter(systemDetailsService, "systemDetailsService");
      Intrinsics.checkNotNullParameter(bikeGenerationService, "bikeGenerationService");
      Intrinsics.checkNotNullParameter(systemGenerationBrandingService, "systemGenerationBrandingService");
      this.systemDetailsService = systemDetailsService;
      this.bikeGenerationService = bikeGenerationService;
      this.systemGenerationBrandingService = systemGenerationBrandingService;
      this._bikeGeneration = new SimpleObjectProperty<>();
      ObservableList assistModesRaw = FXCollections.observableArrayList();
      Intrinsics.checkNotNullExpressionValue(assistModesRaw, "observableArrayList()");
      this.assistModes = assistModesRaw;
      this.generalStatistics = new SimpleObjectProperty<>();
      this.rideStatistics = new SimpleObjectProperty<>();
      this.rideStatisticsChart = new SimpleObjectProperty<>(CollectionsKt.emptyList());
      this.assistModeConfiguration = new SimpleObjectProperty<>();
      this.brcFeaturePropertiesRelease2 = new SimpleObjectProperty<>();
      this.brcSystemLocked = new SimpleBooleanProperty(false);
   }

   @NotNull
   public final ObservableList<IbdAssistMode> getAssistModes() {
      return this.assistModes;
   }

   @NotNull
   public final ObjectProperty<GeneralStatisticsData> getGeneralStatistics() {
      return this.generalStatistics;
   }

   @NotNull
   public final ObjectProperty<RideStatisticsData> getRideStatistics() {
      return this.rideStatistics;
   }

   @NotNull
   public final ObjectProperty<List<AssistModeChartData>> getRideStatisticsChart() {
      return this.rideStatisticsChart;
   }

   @NotNull
   public final ObjectProperty<AssistModeConfiguration> getAssistModeConfiguration() {
      return this.assistModeConfiguration;
   }

   @NotNull
   public final ReadOnlyStringProperty getSystemHeadingProperty() {
      return this.systemGenerationBrandingService.getSystemHeadingProperty();
   }

   @NotNull
   public final ReadOnlyObjectProperty<Image> getSystemImageProperty() {
      return this.systemGenerationBrandingService.getSystemImageProperty();
   }

   @NotNull
   public final ReadOnlyObjectProperty<BikeGeneration> getBikeGeneration() {
      SimpleObjectProperty _bikeGenerationValue = this._bikeGeneration;
      Intrinsics.checkNotNull(
         this._bikeGeneration,
         "null cannot be cast to non-null type javafx.beans.property.ReadOnlyObjectProperty<com.bosch.ebike.diagnostic.common.common.data.BikeGeneration?>"
      );
      return _bikeGenerationValue;
   }

   @NotNull
   public final ObjectProperty<RemoteControlFeaturePropertiesRelease2> getBrcFeaturePropertiesRelease2() {
      return this.brcFeaturePropertiesRelease2;
   }

   @NotNull
   public final BooleanProperty getBrcSystemLocked() {
      return this.brcSystemLocked;
   }

   @Override
   public void startSubscriptions() {
      super.startSubscriptions();
      this.assistModes.clear();
      this.generalStatistics.setValue(null);
      this.rideStatistics.setValue(null);
      this.rideStatisticsChart.setValue(CollectionsKt.emptyList());
      this.brcFeaturePropertiesRelease2.setValue(null);
      FlowKt.launchIn(FlowKt.onEach(this.systemDetailsService.getAssistModes(), new BdSystemModel.startSubscriptions$1(this, null)), this.getScope());
      FlowKt.launchIn(
         FlowKt.onEach(FlowKt.debounce(this.systemDetailsService.getGeneralStatistics(), 50L), new BdSystemModel.startSubscriptions$2(this, null)),
         this.getScope()
      );
      FlowKt.launchIn(
         FlowKt.onEach(FlowKt.debounce(this.systemDetailsService.getRideStatistics(), 50L), new BdSystemModel.startSubscriptions$3(this, null)),
         this.getScope()
      );
      FlowKt.launchIn(
         FlowKt.onEach(FlowKt.debounce(this.systemDetailsService.getAssistModeChart(), 50L), new BdSystemModel.startSubscriptions$4(this, null)),
         this.getScope()
      );
      FlowKt.launchIn(
         FlowKt.onEach(FlowKt.debounce(this.systemDetailsService.getAssistModeConfiguration(), 50L), new BdSystemModel.startSubscriptions$5(this, null)),
         this.getScope()
      );
      FlowKt.launchIn(
         FlowKt.onEach(FlowKt.debounce(this.bikeGenerationService.getGeneration(), 50L), new BdSystemModel.startSubscriptions$6(this, null)), this.getScope()
      );
      FlowKt.launchIn(FlowKt.onEach(this.systemDetailsService.getDependencyList(), new BdSystemModel.startSubscriptions$7(this, null)), this.getScope());
      FlowKt.launchIn(FlowKt.onEach(this.systemDetailsService.getSystemDetailsFlow(), new BdSystemModel.startSubscriptions$8(this, null)), this.getScope());
   }

   public static final CoroutineDispatcher access$getJavaFx(BdSystemModel $this) {
      return $this.getJavaFx();
   }

   public static final SimpleObjectProperty access$get_bikeGeneration$p(BdSystemModel $this) {
      return $this._bikeGeneration;
   }

   @DebugMetadata(
      f = "BdSystemModel.kt",
      l = 66,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.systemdetail.BdSystemModel$startSubscriptions$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u008a@",
      d2 = {"<anonymous>", "", "newAssistModes", "", "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/data/IbdAssistMode;"}
   )
   static final class startSubscriptions$1 extends SuspendLambda implements Function2<Set<? extends IbdAssistMode>, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final BdSystemModel this$0;

      startSubscriptions$1(BdSystemModel $receiver, Continuation $completion) {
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
               Set newAssistModes = (Set)this.L$0;
               CoroutineContext context = BdSystemModel.access$getJavaFx(this.this$0);
               Function2 block = new BdSystemModel.startSubscriptions$1.$1(this.this$0, newAssistModes, null);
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
         BdSystemModel.startSubscriptions$1 continuation = new BdSystemModel.startSubscriptions$1(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@NotNull Set<? extends IbdAssistMode> p1, @Nullable Continuation<? super Unit> p2) {
         return ((BdSystemModel.startSubscriptions$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "BdSystemModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.systemdetail.BdSystemModel$startSubscriptions$1$1"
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
         final BdSystemModel this$0;
         final Set<IbdAssistMode> $newAssistModes;

         $1(BdSystemModel $receiver, Set $newAssistModes, Continuation $completion) {
            super(2, $completion);
            this.this$0 = $receiver;
            this.$newAssistModes = $newAssistModes;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  this.this$0.getAssistModes().clear();
                  CollectionsKt.addAll(this.this$0.getAssistModes(), this.$newAssistModes);
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new BdSystemModel.startSubscriptions$1.$1(this.this$0, this.$newAssistModes, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((BdSystemModel.startSubscriptions$1.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "BdSystemModel.kt",
      l = 74,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.systemdetail.BdSystemModel$startSubscriptions$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/GeneralStatisticsData;"}
   )
   static final class startSubscriptions$2 extends SuspendLambda implements Function2<GeneralStatisticsData, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final BdSystemModel this$0;

      startSubscriptions$2(BdSystemModel $receiver, Continuation $completion) {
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
               GeneralStatisticsData it = (GeneralStatisticsData)this.L$0;
               CoroutineContext context = BdSystemModel.access$getJavaFx(this.this$0);
               Function2 block = new BdSystemModel.startSubscriptions$2.$1(this.this$0, it, null);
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
         BdSystemModel.startSubscriptions$2 continuation = new BdSystemModel.startSubscriptions$2(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable GeneralStatisticsData p1, @Nullable Continuation<? super Unit> p2) {
         return ((BdSystemModel.startSubscriptions$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "BdSystemModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.systemdetail.BdSystemModel$startSubscriptions$2$1"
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
         final BdSystemModel this$0;
         final GeneralStatisticsData $it;

         $1(BdSystemModel $receiver, GeneralStatisticsData $it, Continuation $completion) {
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
                  this.this$0.getGeneralStatistics().setValue(this.$it);
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new BdSystemModel.startSubscriptions$2.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((BdSystemModel.startSubscriptions$2.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "BdSystemModel.kt",
      l = 78,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.systemdetail.BdSystemModel$startSubscriptions$3"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/RideStatisticsData;"}
   )
   static final class startSubscriptions$3 extends SuspendLambda implements Function2<RideStatisticsData, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final BdSystemModel this$0;

      startSubscriptions$3(BdSystemModel $receiver, Continuation $completion) {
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
               RideStatisticsData it = (RideStatisticsData)this.L$0;
               CoroutineContext context = BdSystemModel.access$getJavaFx(this.this$0);
               Function2 block = new BdSystemModel.startSubscriptions$3.$1(this.this$0, it, null);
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
         BdSystemModel.startSubscriptions$3 continuation = new BdSystemModel.startSubscriptions$3(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable RideStatisticsData p1, @Nullable Continuation<? super Unit> p2) {
         return ((BdSystemModel.startSubscriptions$3)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "BdSystemModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.systemdetail.BdSystemModel$startSubscriptions$3$1"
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
         final BdSystemModel this$0;
         final RideStatisticsData $it;

         $1(BdSystemModel $receiver, RideStatisticsData $it, Continuation $completion) {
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
                  this.this$0.getRideStatistics().setValue(this.$it);
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new BdSystemModel.startSubscriptions$3.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((BdSystemModel.startSubscriptions$3.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "BdSystemModel.kt",
      l = 82,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.systemdetail.BdSystemModel$startSubscriptions$4"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "", "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/AssistModeChartData;"}
   )
   static final class startSubscriptions$4 extends SuspendLambda implements Function2<List<? extends AssistModeChartData>, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final BdSystemModel this$0;

      startSubscriptions$4(BdSystemModel $receiver, Continuation $completion) {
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
               List it = (List)this.L$0;
               CoroutineContext context = BdSystemModel.access$getJavaFx(this.this$0);
               Function2 block = new BdSystemModel.startSubscriptions$4.$1(this.this$0, it, null);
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
         BdSystemModel.startSubscriptions$4 continuation = new BdSystemModel.startSubscriptions$4(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@NotNull List<? extends AssistModeChartData> p1, @Nullable Continuation<? super Unit> p2) {
         return ((BdSystemModel.startSubscriptions$4)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "BdSystemModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.systemdetail.BdSystemModel$startSubscriptions$4$1"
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
         final BdSystemModel this$0;
         final List<AssistModeChartData> $it;

         $1(BdSystemModel $receiver, List $it, Continuation $completion) {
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
                  this.this$0.getRideStatisticsChart().setValue(this.$it);
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new BdSystemModel.startSubscriptions$4.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((BdSystemModel.startSubscriptions$4.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "BdSystemModel.kt",
      l = 86,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.systemdetail.BdSystemModel$startSubscriptions$5"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/AssistModeConfiguration;"}
   )
   static final class startSubscriptions$5 extends SuspendLambda implements Function2<AssistModeConfiguration, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final BdSystemModel this$0;

      startSubscriptions$5(BdSystemModel $receiver, Continuation $completion) {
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
               AssistModeConfiguration it = (AssistModeConfiguration)this.L$0;
               CoroutineContext context = BdSystemModel.access$getJavaFx(this.this$0);
               Function2 block = new BdSystemModel.startSubscriptions$5.$1(this.this$0, it, null);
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
         BdSystemModel.startSubscriptions$5 continuation = new BdSystemModel.startSubscriptions$5(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable AssistModeConfiguration p1, @Nullable Continuation<? super Unit> p2) {
         return ((BdSystemModel.startSubscriptions$5)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "BdSystemModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.systemdetail.BdSystemModel$startSubscriptions$5$1"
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
         final BdSystemModel this$0;
         final AssistModeConfiguration $it;

         $1(BdSystemModel $receiver, AssistModeConfiguration $it, Continuation $completion) {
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
                  this.this$0.getAssistModeConfiguration().setValue(this.$it);
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new BdSystemModel.startSubscriptions$5.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((BdSystemModel.startSubscriptions$5.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "BdSystemModel.kt",
      l = 90,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.systemdetail.BdSystemModel$startSubscriptions$6"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/common/common/data/BikeGeneration;"}
   )
   static final class startSubscriptions$6 extends SuspendLambda implements Function2<BikeGeneration, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final BdSystemModel this$0;

      startSubscriptions$6(BdSystemModel $receiver, Continuation $completion) {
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
               BikeGeneration it = (BikeGeneration)this.L$0;
               CoroutineContext context = BdSystemModel.access$getJavaFx(this.this$0);
               Function2 block = new BdSystemModel.startSubscriptions$6.$1(this.this$0, it, null);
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
         BdSystemModel.startSubscriptions$6 continuation = new BdSystemModel.startSubscriptions$6(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@NotNull BikeGeneration p1, @Nullable Continuation<? super Unit> p2) {
         return ((BdSystemModel.startSubscriptions$6)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "BdSystemModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.systemdetail.BdSystemModel$startSubscriptions$6$1"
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
         final BdSystemModel this$0;
         final BikeGeneration $it;

         $1(BdSystemModel $receiver, BikeGeneration $it, Continuation $completion) {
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
                  BdSystemModel.access$get_bikeGeneration$p(this.this$0).setValue(this.$it);
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new BdSystemModel.startSubscriptions$6.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((BdSystemModel.startSubscriptions$6.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "BdSystemModel.kt",
      l = 94,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.systemdetail.BdSystemModel$startSubscriptions$7"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0010\u0010\u0002\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003H\u008a@",
      d2 = {"<anonymous>", "", "diagnosticDetail", "", "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetail;"}
   )
   static final class startSubscriptions$7 extends SuspendLambda implements Function2<List<? extends DiagnosticDetail<?>>, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final BdSystemModel this$0;

      startSubscriptions$7(BdSystemModel $receiver, Continuation $completion) {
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
               List diagnosticDetail = (List)this.L$0;
               CoroutineContext context = BdSystemModel.access$getJavaFx(this.this$0);
               Function2 block = new BdSystemModel.startSubscriptions$7.$1(this.this$0, diagnosticDetail, null);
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
         BdSystemModel.startSubscriptions$7 continuation = new BdSystemModel.startSubscriptions$7(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@NotNull List<? extends DiagnosticDetail<?>> p1, @Nullable Continuation<? super Unit> p2) {
         return ((BdSystemModel.startSubscriptions$7)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "BdSystemModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.systemdetail.BdSystemModel$startSubscriptions$7$1"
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
         final BdSystemModel this$0;
         final List<DiagnosticDetail<?>> $diagnosticDetail;

         $1(BdSystemModel $receiver, List $diagnosticDetail, Continuation $completion) {
            super(2, $completion);
            this.this$0 = $receiver;
            this.$diagnosticDetail = $diagnosticDetail;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  ObjectProperty brcFeaturePropertiesRelease2Property = this.this$0.getBrcFeaturePropertiesRelease2();
                  Iterable diagnosticDetails = this.$diagnosticDetail;
                  ObjectProperty targetProperty = brcFeaturePropertiesRelease2Property;
                  Iterable searchableDetails = diagnosticDetails;
                  Iterator iterator = searchableDetails.iterator();
                  DiagnosticDetail matchingDetail = null;

                  while (true) {
                     if (iterator.hasNext()) {
                        Object element = iterator.next();
                        DiagnosticDetail it = (DiagnosticDetail)element;
                        if (!Intrinsics.areEqual(it.getDetail(), BrcFeaturePropertiesRelease2.INSTANCE)) {
                           continue;
                        }

                        matchingDetail = (DiagnosticDetail)element;
                        break;
                     }

                     matchingDetail = null;
                     break;
                  }

                  targetProperty.set((RemoteControlFeaturePropertiesRelease2)(matchingDetail != null ? matchingDetail.getValue() : null));
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new BdSystemModel.startSubscriptions$7.$1(this.this$0, this.$diagnosticDetail, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((BdSystemModel.startSubscriptions$7.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "BdSystemModel.kt",
      l = 101,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.systemdetail.BdSystemModel$startSubscriptions$8"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0010\u0010\u0002\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003H\u008a@",
      d2 = {"<anonymous>", "", "diagnosticDetail", "", "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetail;"}
   )
   static final class startSubscriptions$8 extends SuspendLambda implements Function2<List<? extends DiagnosticDetail<?>>, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final BdSystemModel this$0;

      startSubscriptions$8(BdSystemModel $receiver, Continuation $completion) {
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
               List diagnosticDetail = (List)this.L$0;
               CoroutineContext context = BdSystemModel.access$getJavaFx(this.this$0);
               Function2 block = new BdSystemModel.startSubscriptions$8.$1(this.this$0, diagnosticDetail, null);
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
         BdSystemModel.startSubscriptions$8 continuation = new BdSystemModel.startSubscriptions$8(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@NotNull List<? extends DiagnosticDetail<?>> p1, @Nullable Continuation<? super Unit> p2) {
         return ((BdSystemModel.startSubscriptions$8)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "BdSystemModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.systemdetail.BdSystemModel$startSubscriptions$8$1"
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
         final BdSystemModel this$0;
         final List<DiagnosticDetail<?>> $diagnosticDetail;

         $1(BdSystemModel $receiver, List $diagnosticDetail, Continuation $completion) {
            super(2, $completion);
            this.this$0 = $receiver;
            this.$diagnosticDetail = $diagnosticDetail;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  BooleanProperty brcSystemLockedProperty = this.this$0.getBrcSystemLocked();
                  Iterable diagnosticDetails = this.$diagnosticDetail;
                  BooleanProperty targetProperty = brcSystemLockedProperty;
                  Iterable searchableDetails = diagnosticDetails;
                  Iterator iterator = searchableDetails.iterator();
                  DiagnosticDetail matchingDetail = null;

                  while (true) {
                     if (iterator.hasNext()) {
                        Object element = iterator.next();
                        DiagnosticDetail it = (DiagnosticDetail)element;
                        if (!Intrinsics.areEqual(it.getDetail(), SystemLocked.INSTANCE)) {
                           continue;
                        }

                        matchingDetail = (DiagnosticDetail)element;
                        break;
                     }

                     matchingDetail = null;
                     break;
                  }

                  Boolean lockedValue = (Boolean)(matchingDetail != null ? matchingDetail.getValue() : null);
                  targetProperty.set(lockedValue != null ? lockedValue : false);
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new BdSystemModel.startSubscriptions$8.$1(this.this$0, this.$diagnosticDetail, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((BdSystemModel.startSubscriptions$8.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }
}
