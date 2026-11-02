package com.bosch.ebike.diagnostic.bdp.ui.view.serviceinspection;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Bike;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.MainUseCase;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.data.serviceinspection.InspectionCategory;
import com.bosch.ebike.diagnostic.data.serviceinspection.ServiceInspectionResult;
import com.bosch.ebike.diagnostic.feature.serviceinspection.ServiceInspectionService;
import com.bosch.ebike.diagnostic.feature.serviceinspection.data.BikeIdentifier;
import com.google.inject.Inject;
import java.util.List;
import javafx.beans.binding.BooleanExpression;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import kotlin.Metadata;
import kotlin.Pair;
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
import kotlin.jvm.internal.Intrinsics;
import kotlinbruecke.KotlinBruecke;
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
   d1 = "\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0006\u0010\u001e\u001a\u00020\u001fJ\b\u0010 \u001a\u0004\u0018\u00010!J\u0010\u0010\"\u001a\u00020\u001f2\b\u0010#\u001a\u0004\u0018\u00010\u000bJ\u0006\u0010$\u001a\u00020\u001fJ\b\u0010%\u001a\u00020\u001fH\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u0010\u0012\f\u0012\n \f*\u0004\u0018\u00010\u000b0\u000b0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\u0016\u001a\u00020\u0017\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u001b8F\u00a2\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006&",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/serviceinspection/ServiceInspectionModel;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/view/BdModel;",
         "serviceInspectionService",
         "Lcom/bosch/ebike/diagnostic/feature/serviceinspection/ServiceInspectionService;",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "(Lcom/bosch/ebike/diagnostic/feature/serviceinspection/ServiceInspectionService;Lcom/bosch/ebike/diagnostic/common/bus/Bus;)V",
         "_hasCompletedResults",
         "Ljavafx/beans/property/SimpleBooleanProperty;",
         "_serviceInspectionResult",
         "Ljavafx/beans/property/ReadOnlyObjectWrapper;",
         "Lcom/bosch/ebike/diagnostic/data/serviceinspection/ServiceInspectionResult;",
         "kotlin.jvm.PlatformType",
         "bikeInspectionCategories",
         "Ljavafx/beans/property/ObjectProperty;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/serviceinspection/BikeInspectionCategories;",
         "getBikeInspectionCategories",
         "()Ljavafx/beans/property/ObjectProperty;",
         "connectedComponents",
         "",
         "Lcom/bosch/ebike/diagnostic/data/serviceinspection/InspectionCategory;",
         "getConnectedComponents",
         "hasCompletedResults",
         "Ljavafx/beans/binding/BooleanExpression;",
         "getHasCompletedResults",
         "()Ljavafx/beans/binding/BooleanExpression;",
         "serviceInspectionResult",
         "Ljavafx/beans/property/ReadOnlyObjectProperty;",
         "getServiceInspectionResult",
         "()Ljavafx/beans/property/ReadOnlyObjectProperty;",
         "clearInspectionResult",
         "",
         "getOemBikeId",
         "",
         "setInspectionResult",
         "newValue",
         "setMainUseCase",
         "startSubscriptions",
         "bdp-ui"
   }
)
public final class ServiceInspectionModel extends BdModel {
   @NotNull
   private final ServiceInspectionService serviceInspectionService;
   @NotNull
   private final Bus bus;
   @NotNull
   private final ObjectProperty<List<InspectionCategory>> connectedComponents;
   @NotNull
   private final ObjectProperty<BikeInspectionCategories> bikeInspectionCategories;
   @NotNull
   private final ReadOnlyObjectWrapper<ServiceInspectionResult> _serviceInspectionResult;
   @NotNull
   private final SimpleBooleanProperty _hasCompletedResults;
   @NotNull
   private final BooleanExpression hasCompletedResults;

   @Inject
   public ServiceInspectionModel(@NotNull ServiceInspectionService serviceInspectionService, @NotNull Bus bus) {
      super();
      Intrinsics.checkNotNullParameter(serviceInspectionService, "serviceInspectionService");
      Intrinsics.checkNotNullParameter(bus, "bus");
      this.serviceInspectionService = serviceInspectionService;
      this.bus = bus;
      this.connectedComponents = new SimpleObjectProperty<>(CollectionsKt.emptyList());
      this.bikeInspectionCategories = new SimpleObjectProperty<>(null);
      this._serviceInspectionResult = new ReadOnlyObjectWrapper<>(new ServiceInspectionResult(null, null, 3, null));
      this._hasCompletedResults = new SimpleBooleanProperty(false);
      this.hasCompletedResults = this._hasCompletedResults;
   }

   @NotNull
   public final ObjectProperty<List<InspectionCategory>> getConnectedComponents() {
      return this.connectedComponents;
   }

   @NotNull
   public final ObjectProperty<BikeInspectionCategories> getBikeInspectionCategories() {
      return this.bikeInspectionCategories;
   }

   @NotNull
   public final ReadOnlyObjectProperty<ServiceInspectionResult> getServiceInspectionResult() {
      ReadOnlyObjectProperty serviceInspectionResultProperty = this._serviceInspectionResult.getReadOnlyProperty();
      Intrinsics.checkNotNullExpressionValue(serviceInspectionResultProperty, "_serviceInspectionResult.readOnlyProperty");
      return serviceInspectionResultProperty;
   }

   @NotNull
   public final BooleanExpression getHasCompletedResults() {
      return this.hasCompletedResults;
   }

   @Override
   public void startSubscriptions() {
      super.startSubscriptions();
      FlowKt.launchIn(
         FlowKt.onEach(
            FlowKt.combine(
               this.serviceInspectionService.getCurrentBikeIdentifier(),
               this.serviceInspectionService.getConnectedComponents(),
               new ServiceInspectionModel.startSubscriptions$1(null)
            ),
            new ServiceInspectionModel.startSubscriptions$2(this, null)
         ),
         this.getScope()
      );
      FlowKt.launchIn(
         FlowKt.onEach(this.serviceInspectionService.getLastInspectionResult(), new ServiceInspectionModel.startSubscriptions$3(this, null)), this.getScope()
      );
      KotlinBruecke.BuildersKt_launch$default(this.getScope(), null, null, new ServiceInspectionModel.startSubscriptions$4(this, null), 3, null);
   }

   public final void setMainUseCase() {
      KotlinBruecke.BuildersKt_launch$default(this.getScope(), this.getIo(), null, new ServiceInspectionModel.setMainUseCase$1(this, null), 2, null);
   }

   public final void setInspectionResult(@Nullable ServiceInspectionResult newValue) {
      this.serviceInspectionService.getLastInspectionResult().setValue(newValue);
   }

   public final void clearInspectionResult() {
      this.serviceInspectionService.clearLastInspectionResult();
   }

   @Nullable
   public final String getOemBikeId() {
      return this.serviceInspectionService.getOemBikeId();
   }

   public static final CoroutineDispatcher access$getJavaFx(ServiceInspectionModel $this) {
      return $this.getJavaFx();
   }

   public static final ReadOnlyObjectWrapper access$get_serviceInspectionResult$p(ServiceInspectionModel $this) {
      return $this._serviceInspectionResult;
   }

   public static final ServiceInspectionService access$getServiceInspectionService$p(ServiceInspectionModel $this) {
      return $this.serviceInspectionService;
   }

   public static final SimpleBooleanProperty access$get_hasCompletedResults$p(ServiceInspectionModel $this) {
      return $this._hasCompletedResults;
   }

   public static final Bus access$getBus$p(ServiceInspectionModel $this) {
      return $this.bus;
   }

   @DebugMetadata(
      f = "ServiceInspectionModel.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.serviceinspection.ServiceInspectionModel$setMainUseCase$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class setMainUseCase$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      final ServiceInspectionModel this$0;

      setMainUseCase$1(ServiceInspectionModel $receiver, Continuation $completion) {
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
               MainUseCase useCase = ServiceInspectionModel.access$getBus$p(this.this$0).read(Bike.INSTANCE.getDataPoints().getMainUseCase());
               if (MainUseCase.DIAGNOSIS != useCase) {
                  ServiceInspectionModel.access$getBus$p(this.this$0).write(Bike.INSTANCE.getDataPoints().getMainUseCase(), MainUseCase.DIAGNOSIS);
               }

               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         ServiceInspectionModel.setMainUseCase$1 continuation = new ServiceInspectionModel.setMainUseCase$1(this.this$0, $completion);
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((ServiceInspectionModel.setMainUseCase$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "ServiceInspectionModel.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.serviceinspection.ServiceInspectionModel$startSubscriptions$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00012\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u008a@",
      d2 = {
            "<anonymous>",
            "Lkotlin/Pair;",
            "Lcom/bosch/ebike/diagnostic/feature/serviceinspection/data/BikeIdentifier;",
            "",
            "Lcom/bosch/ebike/diagnostic/data/serviceinspection/InspectionCategory;",
            "id",
            "components"
      }
   )
   static final class startSubscriptions$1
      extends SuspendLambda
      implements Function3<BikeIdentifier, List<InspectionCategory>, Continuation<? super Pair<? extends BikeIdentifier, ? extends List<InspectionCategory>>>, Object> {
      int label;
      Object L$0;
      Object L$1;

      startSubscriptions$1(Continuation $completion) {
         super(3, $completion);
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               BikeIdentifier id = (BikeIdentifier)this.L$0;
               List components = (List)this.L$1;
               return new Pair<>(id, components);
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(
         @Nullable BikeIdentifier p1,
         @NotNull List<InspectionCategory> p2,
         @Nullable Continuation<? super Pair<? extends BikeIdentifier, ? extends List<InspectionCategory>>> p3
      ) {
         ServiceInspectionModel.startSubscriptions$1 continuation = new ServiceInspectionModel.startSubscriptions$1(p3);
         continuation.L$0 = p1;
         continuation.L$1 = p2;
         return continuation.invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "ServiceInspectionModel.kt",
      l = {56, 58},
      i = 0,
      s = "L$0",
      n = "it",
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.serviceinspection.ServiceInspectionModel$startSubscriptions$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003H\u008a@",
      d2 = {
            "<anonymous>",
            "",
            "it",
            "Lkotlin/Pair;",
            "Lcom/bosch/ebike/diagnostic/feature/serviceinspection/data/BikeIdentifier;",
            "",
            "Lcom/bosch/ebike/diagnostic/data/serviceinspection/InspectionCategory;"
      }
   )
   static final class startSubscriptions$2
      extends SuspendLambda
      implements Function2<Pair<? extends BikeIdentifier, ? extends List<? extends InspectionCategory>>, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final ServiceInspectionModel this$0;

      startSubscriptions$2(ServiceInspectionModel $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         Pair it;
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               it = (Pair)this.L$0;
               CoroutineContext context = ServiceInspectionModel.access$getJavaFx(this.this$0);
               Function2 block = new ServiceInspectionModel.startSubscriptions$2.$1(this.this$0, it, null);
               Continuation continuation = this;
               this.L$0 = it;
               this.label = 1;
               if (BuildersKt.withContext(context, block, continuation) == suspended) {
                  return suspended;
               }
               break;
            case 1:
               it = (Pair)this.L$0;
               ResultKt.throwOnFailure($result);
               break;
            case 2:
               ResultKt.throwOnFailure($result);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         if (it.getFirst() == null) {
            AbstractService.Companion.getLOGGER().error("No bike id available on changed components.");
         } else {
            CoroutineContext categoriesContext = ServiceInspectionModel.access$getJavaFx(this.this$0);
            Function2 categoriesBlock = new ServiceInspectionModel.startSubscriptions$2.$2(this.this$0, it, null);
            Continuation categoriesContinuation = this;
            this.L$0 = null;
            this.label = 2;
            if (BuildersKt.withContext(categoriesContext, categoriesBlock, categoriesContinuation) == suspended) {
               return suspended;
            }
         }

         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         ServiceInspectionModel.startSubscriptions$2 continuation = new ServiceInspectionModel.startSubscriptions$2(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@NotNull Pair<? extends BikeIdentifier, ? extends List<? extends InspectionCategory>> p1, @Nullable Continuation<? super Unit> p2) {
         return ((ServiceInspectionModel.startSubscriptions$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "ServiceInspectionModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.serviceinspection.ServiceInspectionModel$startSubscriptions$2$1"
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
         final ServiceInspectionModel this$0;
         final Pair<BikeIdentifier, List<InspectionCategory>> $it;

         $1(ServiceInspectionModel $receiver, Pair $it, Continuation $completion) {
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
                  this.this$0.getConnectedComponents().setValue(this.$it.getSecond());
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            ServiceInspectionModel.startSubscriptions$2.$1 continuation = new ServiceInspectionModel.startSubscriptions$2.$1(this.this$0, this.$it, $completion);
            return (Continuation<Unit>)(Object)continuation;
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((ServiceInspectionModel.startSubscriptions$2.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }

      @DebugMetadata(
         f = "ServiceInspectionModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.serviceinspection.ServiceInspectionModel$startSubscriptions$2$2"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
         d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
      )
      static final class $2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
         int label;
         final ServiceInspectionModel this$0;
         final Pair<BikeIdentifier, List<InspectionCategory>> $it;

         $2(ServiceInspectionModel $receiver, Pair $it, Continuation $completion) {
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
                  ObjectProperty bikeInspectionCategoriesProperty = this.this$0.getBikeInspectionCategories();
                  List components = this.$it.getSecond();
                  Object bikeIdentifier = this.$it.getFirst();
                  Intrinsics.checkNotNull(bikeIdentifier);
                  bikeInspectionCategoriesProperty.setValue(new BikeInspectionCategories(components, (BikeIdentifier)bikeIdentifier));
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            ServiceInspectionModel.startSubscriptions$2.$2 continuation = new ServiceInspectionModel.startSubscriptions$2.$2(this.this$0, this.$it, $completion);
            return (Continuation<Unit>)(Object)continuation;
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((ServiceInspectionModel.startSubscriptions$2.$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "ServiceInspectionModel.kt",
      l = 68,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.serviceinspection.ServiceInspectionModel$startSubscriptions$3"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/data/serviceinspection/ServiceInspectionResult;"}
   )
   static final class startSubscriptions$3 extends SuspendLambda implements Function2<ServiceInspectionResult, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final ServiceInspectionModel this$0;

      startSubscriptions$3(ServiceInspectionModel $receiver, Continuation $completion) {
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
               ServiceInspectionResult it = (ServiceInspectionResult)this.L$0;
               CoroutineContext context = ServiceInspectionModel.access$getJavaFx(this.this$0);
               Function2 block = new ServiceInspectionModel.startSubscriptions$3.$1(this.this$0, it, null);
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
         ServiceInspectionModel.startSubscriptions$3 continuation = new ServiceInspectionModel.startSubscriptions$3(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable ServiceInspectionResult p1, @Nullable Continuation<? super Unit> p2) {
         return ((ServiceInspectionModel.startSubscriptions$3)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "ServiceInspectionModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.serviceinspection.ServiceInspectionModel$startSubscriptions$3$1"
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
         final ServiceInspectionModel this$0;
         final ServiceInspectionResult $it;

         $1(ServiceInspectionModel $receiver, ServiceInspectionResult $it, Continuation $completion) {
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
                  ServiceInspectionModel.access$get_serviceInspectionResult$p(this.this$0).setValue(this.$it);
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            ServiceInspectionModel.startSubscriptions$3.$1 continuation = new ServiceInspectionModel.startSubscriptions$3.$1(this.this$0, this.$it, $completion);
            return (Continuation<Unit>)(Object)continuation;
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((ServiceInspectionModel.startSubscriptions$3.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "ServiceInspectionModel.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.serviceinspection.ServiceInspectionModel$startSubscriptions$4"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class startSubscriptions$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      private Object L$0;
      final ServiceInspectionModel this$0;

      startSubscriptions$4(ServiceInspectionModel $receiver, Continuation $completion) {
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
               CoroutineScope $this$launch = (CoroutineScope)this.L$0;
               Flow $this$map$iv = ServiceInspectionModel.access$getServiceInspectionService$p(this.this$0).getLastInspectionResult();
               Flow $this$unsafeTransform$iv$iv = $this$map$iv;
               Flow hasResult = new ServiceInspectionModel$startSubscriptions$4$invokeSuspend$$inlined$map$1($this$unsafeTransform$iv$iv);
               FlowKt.launchIn(FlowKt.onEach(hasResult, new ServiceInspectionModel.startSubscriptions$4.$1(this.this$0, null)), $this$launch);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         ServiceInspectionModel.startSubscriptions$4 continuation = new ServiceInspectionModel.startSubscriptions$4(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((ServiceInspectionModel.startSubscriptions$4)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "ServiceInspectionModel.kt",
         l = 76,
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.serviceinspection.ServiceInspectionModel$startSubscriptions$4$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
         d2 = {"<anonymous>", "", "it", ""}
      )
      static final class $1 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
         int label;
         boolean Z$0;
         final ServiceInspectionModel this$0;

         $1(ServiceInspectionModel $receiver, Continuation $completion) {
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
                  boolean it = this.Z$0;
                  CoroutineContext context = ServiceInspectionModel.access$getJavaFx(this.this$0);
                  Function2 block = new ServiceInspectionModel.startSubscriptions$4.$1$$1(this.this$0, it, null);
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
            ServiceInspectionModel.startSubscriptions$4.$1 continuation = new ServiceInspectionModel.startSubscriptions$4.$1(this.this$0, $completion);
            continuation.Z$0 = (Boolean)value;
            return (Continuation<Unit>)(Object)continuation;
         }

         @Nullable
         public final Object invoke(boolean p1, @Nullable Continuation<? super Unit> p2) {
            return ((ServiceInspectionModel.startSubscriptions$4.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }

         @Override
         public final Object invoke(@Nullable Boolean p1, @Nullable Continuation<? super Unit> p2) {
            return this.invoke(p1.booleanValue(), p2);
         }
      }

      @DebugMetadata(
         f = "ServiceInspectionModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.serviceinspection.ServiceInspectionModel$startSubscriptions$4$1$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
         d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
      )
      static final class $1$$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
         int label;
         final ServiceInspectionModel this$0;
         final boolean $it;

         $1$$1(ServiceInspectionModel $receiver, boolean $it, Continuation $completion) {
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
                  ServiceInspectionModel.access$get_hasCompletedResults$p(this.this$0).setValue(Boxing.boxBoolean(this.$it));
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            ServiceInspectionModel.startSubscriptions$4.$1$$1 continuation = new ServiceInspectionModel.startSubscriptions$4.$1$$1(this.this$0, this.$it, $completion);
            return (Continuation<Unit>)(Object)continuation;
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((ServiceInspectionModel.startSubscriptions$4.$1$$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }
}
