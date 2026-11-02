package com.bosch.ebike.diagnostic.bdp.ui.view.production;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Bike;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Diagnosable;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.MainUseCase;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.bus.legacy.BusFlowKt;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import com.bosch.ebike.diagnostic.service.bes3.Bes3BusBikeInformationService;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.Bes3BikeUpdate;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.BikeFlashService;
import com.google.inject.Inject;
import java.util.List;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.value.ObservableBooleanValue;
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
   d1 = "\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001f\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0006\u0010\"\u001a\u00020#J\u0006\u0010$\u001a\u00020%J\u0006\u0010&\u001a\u00020%J\b\u0010'\u001a\u00020%H\u0016R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\r\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0011\u0010 \u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\f\u00a8\u0006(",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/production/ProductionModel;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/view/BdModel;",
         "bikeInformationService",
         "Lcom/bosch/ebike/diagnostic/service/bes3/Bes3BusBikeInformationService;",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "bikeFlashService",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashService;",
         "(Lcom/bosch/ebike/diagnostic/service/bes3/Bes3BusBikeInformationService;Lcom/bosch/ebike/diagnostic/common/bus/Bus;Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashService;)V",
         "bikeConnectedAndReadOut",
         "Ljavafx/beans/property/BooleanProperty;",
         "getBikeConnectedAndReadOut",
         "()Ljavafx/beans/property/BooleanProperty;",
         "bikeReadOutAndRemoteInApplication",
         "Ljavafx/beans/value/ObservableBooleanValue;",
         "getBikeReadOutAndRemoteInApplication",
         "()Ljavafx/beans/value/ObservableBooleanValue;",
         "connectedBikeComponents",
         "Ljavafx/beans/property/ObjectProperty;",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/Diagnosable;",
         "getConnectedBikeComponents",
         "()Ljavafx/beans/property/ObjectProperty;",
         "currentSubscribableProgress",
         "Lcom/bosch/ebike/diagnostic/common/common/util/SubscribableProgress;",
         "getCurrentSubscribableProgress",
         "lastConnectedBrcId",
         "",
         "getLastConnectedBrcId",
         "()Ljava/lang/String;",
         "setLastConnectedBrcId",
         "(Ljava/lang/String;)V",
         "remoteInApplication",
         "getRemoteInApplication",
         "isFlashInProgress",
         "",
         "setMainUseCaseToProduction",
         "",
         "startAutoCloseOnConnectNewBikeSubscription",
         "startSubscriptions",
         "bdp-ui"
   }
)
public final class ProductionModel extends BdModel {
   @NotNull
   private final Bes3BusBikeInformationService bikeInformationService;
   @NotNull
   private final Bus bus;
   @NotNull
   private final BikeFlashService bikeFlashService;
   @NotNull
   private final BooleanProperty bikeConnectedAndReadOut;
   @NotNull
   private final BooleanProperty remoteInApplication;
   @NotNull
   private final ObjectProperty<List<Diagnosable>> connectedBikeComponents;
   @NotNull
   private final ObservableBooleanValue bikeReadOutAndRemoteInApplication;
   @NotNull
   private final ObjectProperty<SubscribableProgress> currentSubscribableProgress;
   @Nullable
   private String lastConnectedBrcId;

   @Inject
   private ProductionModel(Bes3BusBikeInformationService bikeInformationService, Bus bus, BikeFlashService bikeFlashService) {
      this.bikeInformationService = bikeInformationService;
      this.bus = bus;
      this.bikeFlashService = bikeFlashService;
      this.bikeConnectedAndReadOut = new SimpleBooleanProperty();
      this.remoteInApplication = new SimpleBooleanProperty();
      this.connectedBikeComponents = new SimpleObjectProperty<>();
      BooleanBinding bikeReadOutAndRemoteInApplicationValue = this.bikeConnectedAndReadOut.and(this.remoteInApplication);
      Intrinsics.checkNotNullExpressionValue(bikeReadOutAndRemoteInApplicationValue, "bikeConnectedAndReadOut.and(remoteInApplication)");
      this.bikeReadOutAndRemoteInApplication = bikeReadOutAndRemoteInApplicationValue;
      this.currentSubscribableProgress = new SimpleObjectProperty<>();
   }

   @NotNull
   public final BooleanProperty getBikeConnectedAndReadOut() {
      return this.bikeConnectedAndReadOut;
   }

   @NotNull
   public final BooleanProperty getRemoteInApplication() {
      return this.remoteInApplication;
   }

   @NotNull
   public final ObjectProperty<List<Diagnosable>> getConnectedBikeComponents() {
      return this.connectedBikeComponents;
   }

   @NotNull
   public final ObservableBooleanValue getBikeReadOutAndRemoteInApplication() {
      return this.bikeReadOutAndRemoteInApplication;
   }

   @NotNull
   public final ObjectProperty<SubscribableProgress> getCurrentSubscribableProgress() {
      return this.currentSubscribableProgress;
   }

   @Nullable
   public final String getLastConnectedBrcId() {
      return this.lastConnectedBrcId;
   }

   public final void setLastConnectedBrcId(@Nullable String $set$$$) {
      this.lastConnectedBrcId = $set$$$;
   }

   @Override
   public void startSubscriptions() {
      super.startSubscriptions();
      this.bikeConnectedAndReadOut.setValue(false);
      this.remoteInApplication.setValue(false);
      this.connectedBikeComponents.setValue(CollectionsKt.emptyList());
      FlowKt.launchIn(
         FlowKt.onEach(FlowKt.debounce(this.bikeInformationService.getBikeConnectedAndReadOut(), 100L), new ProductionModel.startSubscriptions$1(this, null)),
         this.getScope()
      );
      FlowKt.launchIn(
         FlowKt.onEach(FlowKt.debounce(this.bikeInformationService.getConnectedComponents(), 100L), new ProductionModel.startSubscriptions$2(this, null)),
         this.getScope()
      );
      FlowKt.launchIn(
         FlowKt.onEach(
            BusFlowKt.busFlow(
               this.bus, CollectionsKt.listOf(RemoteControl.INSTANCE.getDataPoints().getConnectedState()), new ProductionModel.startSubscriptions$3(this, null)
            ),
            new ProductionModel.startSubscriptions$4(this, null)
         ),
         this.getScope()
      );
      FlowKt.launchIn(FlowKt.onEach(this.bikeFlashService.getCurrentProgress(), new ProductionModel.startSubscriptions$5(this, null)), this.getScope());
   }

   public final void startAutoCloseOnConnectNewBikeSubscription() {
      KotlinBruecke.BuildersKt_launch$default(
         this.getScope(), null, null, new ProductionModel.startAutoCloseOnConnectNewBikeSubscription$1(this, null), 3, null
      );
   }

   public final void setMainUseCaseToProduction() {
      KotlinBruecke.BuildersKt_launch$default(this.getScope(), this.getIo(), null, new ProductionModel.setMainUseCaseToProduction$1(this, null), 2, null);
   }

   public final boolean isFlashInProgress() {
      Bes3BikeUpdate currentProgress = this.bikeFlashService.getCurrentProgress().getValue();
      return (currentProgress != null ? currentProgress.getProgress() : null) != null;
   }

   public static final CoroutineDispatcher access$getJavaFx(ProductionModel $this) {
      return $this.getJavaFx();
   }

   public static final Bus access$getBus$p(ProductionModel $this) {
      return $this.bus;
   }

   public static final BikeFlashService access$getBikeFlashService$p(ProductionModel $this) {
      return $this.bikeFlashService;
   }

   @DebugMetadata(
      f = "ProductionModel.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.production.ProductionModel$setMainUseCaseToProduction$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class setMainUseCaseToProduction$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      final ProductionModel this$0;

      setMainUseCaseToProduction$1(ProductionModel $receiver, Continuation $completion) {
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
               ProductionModel.access$getBus$p(this.this$0).write(Bike.INSTANCE.getDataPoints().getMainUseCase(), MainUseCase.PRODUCTION);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         ProductionModel.setMainUseCaseToProduction$1 continuation = new ProductionModel.setMainUseCaseToProduction$1(this.this$0, $completion);
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((ProductionModel.setMainUseCaseToProduction$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "ProductionModel.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.production.ProductionModel$startAutoCloseOnConnectNewBikeSubscription$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class startAutoCloseOnConnectNewBikeSubscription$1
      extends SuspendLambda
      implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      private Object L$0;
      final ProductionModel this$0;

      startAutoCloseOnConnectNewBikeSubscription$1(ProductionModel $receiver, Continuation $completion) {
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
               FlowKt.launchIn(
                  FlowKt.onEach(
                     BusFlowKt.busFlow(
                        ProductionModel.access$getBus$p(this.this$0),
                        CollectionsKt.listOf(RemoteControl.INSTANCE.getDataPoints().getSerialNumber()),
                        new ProductionModel.startAutoCloseOnConnectNewBikeSubscription$1.$1(this.this$0, null)
                     ),
                     new ProductionModel.startAutoCloseOnConnectNewBikeSubscription$1.$2(this.this$0, null)
                  ),
                  $this$launch
               );
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         ProductionModel.startAutoCloseOnConnectNewBikeSubscription$1 continuation = new ProductionModel.startAutoCloseOnConnectNewBikeSubscription$1(
            this.this$0, $completion
         );
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((ProductionModel.startAutoCloseOnConnectNewBikeSubscription$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "ProductionModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.production.ProductionModel$startAutoCloseOnConnectNewBikeSubscription$1$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@",
         d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
      )
      static final class $1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
         int label;
         final ProductionModel this$0;

         $1(ProductionModel $receiver, Continuation $completion) {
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
                  return ProductionModel.access$getBus$p(this.this$0).read(RemoteControl.INSTANCE.getDataPoints().getSerialNumber());
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            ProductionModel.startAutoCloseOnConnectNewBikeSubscription$1.$1 continuation = new ProductionModel.startAutoCloseOnConnectNewBikeSubscription$1.$1(this.this$0, $completion);
            return (Continuation<Unit>)(Object)continuation;
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super String> p2) {
            return ((ProductionModel.startAutoCloseOnConnectNewBikeSubscription$1.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }

      @DebugMetadata(
         f = "ProductionModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.production.ProductionModel$startAutoCloseOnConnectNewBikeSubscription$1$2"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
         d2 = {"<anonymous>", "", "it", ""}
      )
      static final class $2 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
         int label;
         Object L$0;
         final ProductionModel this$0;

         $2(ProductionModel $receiver, Continuation $completion) {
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
                  String it = (String)this.L$0;
                  if (it != null) {
                     String serialNumber = it;
                     ProductionModel model = this.this$0;
                     String itx = serialNumber;
                     if (!Intrinsics.areEqual(itx, model.getLastConnectedBrcId())) {
                        boolean flashCompleted;
                        label28: {
                           Bes3BikeUpdate currentProgress = ProductionModel.access$getBikeFlashService$p(model).getCurrentProgress().getValue();
                           if (currentProgress != null) {
                              SubscribableProgress progress = currentProgress.getProgress();
                              if (progress != null) {
                                 flashCompleted = progress.isCompleted();
                                 break label28;
                              }
                           }

                           flashCompleted = false;
                        }

                        if (flashCompleted) {
                           ProductionModel.access$getBikeFlashService$p(model).clearProgress();
                        }
                     }

                     model.setLastConnectedBrcId(itx);
                  }

                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            ProductionModel.startAutoCloseOnConnectNewBikeSubscription$1.$2 continuation = new ProductionModel.startAutoCloseOnConnectNewBikeSubscription$1.$2(
               this.this$0, $completion
            );
            continuation.L$0 = value;
            return (Continuation<Unit>)(Object)continuation;
         }

         @Nullable
         public final Object invoke(@Nullable String p1, @Nullable Continuation<? super Unit> p2) {
            return ((ProductionModel.startAutoCloseOnConnectNewBikeSubscription$1.$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "ProductionModel.kt",
      l = 58,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.production.ProductionModel$startSubscriptions$1"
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
      final ProductionModel this$0;

      startSubscriptions$1(ProductionModel $receiver, Continuation $completion) {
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
               CoroutineContext context = ProductionModel.access$getJavaFx(this.this$0);
               Function2 block = new ProductionModel.startSubscriptions$1.$1(this.this$0, it, null);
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
         ProductionModel.startSubscriptions$1 continuation = new ProductionModel.startSubscriptions$1(this.this$0, $completion);
         continuation.Z$0 = (Boolean)value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(boolean p1, @Nullable Continuation<? super Unit> p2) {
         return ((ProductionModel.startSubscriptions$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @Override
      public final Object invoke(@Nullable Boolean p1, @Nullable Continuation<? super Unit> p2) {
         return this.invoke(p1.booleanValue(), p2);
      }

      @DebugMetadata(
         f = "ProductionModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.production.ProductionModel$startSubscriptions$1$1"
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
         final ProductionModel this$0;
         final boolean $it;

         $1(ProductionModel $receiver, boolean $it, Continuation $completion) {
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
                  this.this$0.getBikeConnectedAndReadOut().setValue(Boxing.boxBoolean(this.$it));
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            ProductionModel.startSubscriptions$1.$1 continuation = new ProductionModel.startSubscriptions$1.$1(this.this$0, this.$it, $completion);
            return (Continuation<Unit>)(Object)continuation;
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((ProductionModel.startSubscriptions$1.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "ProductionModel.kt",
      l = 62,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.production.ProductionModel$startSubscriptions$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "", "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/Diagnosable;"}
   )
   static final class startSubscriptions$2 extends SuspendLambda implements Function2<List<? extends Diagnosable>, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final ProductionModel this$0;

      startSubscriptions$2(ProductionModel $receiver, Continuation $completion) {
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
               CoroutineContext context = ProductionModel.access$getJavaFx(this.this$0);
               Function2 block = new ProductionModel.startSubscriptions$2.$1(this.this$0, it, null);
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
         ProductionModel.startSubscriptions$2 continuation = new ProductionModel.startSubscriptions$2(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@NotNull List<? extends Diagnosable> p1, @Nullable Continuation<? super Unit> p2) {
         return ((ProductionModel.startSubscriptions$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "ProductionModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.production.ProductionModel$startSubscriptions$2$1"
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
         final ProductionModel this$0;
         final List<Diagnosable> $it;

         $1(ProductionModel $receiver, List $it, Continuation $completion) {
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
                  this.this$0.getConnectedBikeComponents().setValue(this.$it);
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            ProductionModel.startSubscriptions$2.$1 continuation = new ProductionModel.startSubscriptions$2.$1(this.this$0, this.$it, $completion);
            return (Continuation<Unit>)(Object)continuation;
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((ProductionModel.startSubscriptions$2.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "ProductionModel.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.production.ProductionModel$startSubscriptions$3"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class startSubscriptions$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
      int label;
      final ProductionModel this$0;

      startSubscriptions$3(ProductionModel $receiver, Continuation $completion) {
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
               return Boxing.boxBoolean(
                  ProductionModel.access$getBus$p(this.this$0).read(RemoteControl.INSTANCE.getDataPoints().getConnectedState()) == EConnectedState.APPLICATION
               );
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         ProductionModel.startSubscriptions$3 continuation = new ProductionModel.startSubscriptions$3(this.this$0, $completion);
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Boolean> p2) {
         return ((ProductionModel.startSubscriptions$3)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "ProductionModel.kt",
      l = 67,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.production.ProductionModel$startSubscriptions$4"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class startSubscriptions$4 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
      int label;
      boolean Z$0;
      final ProductionModel this$0;

      startSubscriptions$4(ProductionModel $receiver, Continuation $completion) {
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
               CoroutineContext context = ProductionModel.access$getJavaFx(this.this$0);
               Function2 block = new ProductionModel.startSubscriptions$4.$1(this.this$0, it, null);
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
         ProductionModel.startSubscriptions$4 continuation = new ProductionModel.startSubscriptions$4(this.this$0, $completion);
         continuation.Z$0 = (Boolean)value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(boolean p1, @Nullable Continuation<? super Unit> p2) {
         return ((ProductionModel.startSubscriptions$4)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @Override
      public final Object invoke(@Nullable Boolean p1, @Nullable Continuation<? super Unit> p2) {
         return this.invoke(p1.booleanValue(), p2);
      }

      @DebugMetadata(
         f = "ProductionModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.production.ProductionModel$startSubscriptions$4$1"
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
         final ProductionModel this$0;
         final boolean $it;

         $1(ProductionModel $receiver, boolean $it, Continuation $completion) {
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
                  this.this$0.getRemoteInApplication().setValue(Boxing.boxBoolean(this.$it));
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            ProductionModel.startSubscriptions$4.$1 continuation = new ProductionModel.startSubscriptions$4.$1(this.this$0, this.$it, $completion);
            return (Continuation<Unit>)(Object)continuation;
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((ProductionModel.startSubscriptions$4.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "ProductionModel.kt",
      l = 70,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.production.ProductionModel$startSubscriptions$5"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/Bes3BikeUpdate;"}
   )
   static final class startSubscriptions$5 extends SuspendLambda implements Function2<Bes3BikeUpdate, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final ProductionModel this$0;

      startSubscriptions$5(ProductionModel $receiver, Continuation $completion) {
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
               Bes3BikeUpdate it = (Bes3BikeUpdate)this.L$0;
               CoroutineContext context = ProductionModel.access$getJavaFx(this.this$0);
               Function2 block = new ProductionModel.startSubscriptions$5.$1(this.this$0, it, null);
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
         ProductionModel.startSubscriptions$5 continuation = new ProductionModel.startSubscriptions$5(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable Bes3BikeUpdate p1, @Nullable Continuation<? super Unit> p2) {
         return ((ProductionModel.startSubscriptions$5)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "ProductionModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.production.ProductionModel$startSubscriptions$5$1"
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
         final ProductionModel this$0;
         final Bes3BikeUpdate $it;

         $1(ProductionModel $receiver, Bes3BikeUpdate $it, Continuation $completion) {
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
                  this.this$0.getCurrentSubscribableProgress().setValue(this.$it != null ? this.$it.getProgress() : null);
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            ProductionModel.startSubscriptions$5.$1 continuation = new ProductionModel.startSubscriptions$5.$1(this.this$0, this.$it, $completion);
            return (Continuation<Unit>)(Object)continuation;
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((ProductionModel.startSubscriptions$5.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }
}
