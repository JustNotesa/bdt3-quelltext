package com.bosch.ebike.diagnostic.bdp.ui.view.ticketing.servicecasedialog;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.bus.legacy.BusFlowKt;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.domain.bct.api.client.BctAddress.DataPoints.BbpDetails;
import com.bosch.ebike.diagnostic.domain.bct.api.client.BctAddress.DataPoints.NumberOfBcts;
import com.bosch.ebike.diagnostic.domain.systemstate.SystemStateService;
import com.bosch.ebike.diagnostic.domain.systemstate.context.Context;
import com.google.inject.Inject;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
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
   d1 = "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0006\u0010\f\u001a\u00020\rJ\b\u0010\u000e\u001a\u00020\u000fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\tR\u0011\u0010\n\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u000b\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/ticketing/servicecasedialog/ServiceCaseDialogModel;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/view/BdModel;",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "systemStateService",
         "Lcom/bosch/ebike/diagnostic/domain/systemstate/SystemStateService;",
         "(Lcom/bosch/ebike/diagnostic/common/bus/Bus;Lcom/bosch/ebike/diagnostic/domain/systemstate/SystemStateService;)V",
         "isBbpInfoAvailable",
         "Ljavafx/beans/property/BooleanProperty;",
         "()Ljavafx/beans/property/BooleanProperty;",
         "isBctConnected",
         "isBikeConnected",
         "getIsSpContext",
         "",
         "startSubscriptions",
         "",
         "bdp-ui"
   }
)
public final class ServiceCaseDialogModel extends BdModel {
   @NotNull
   private final Bus bus;
   @NotNull
   private final SystemStateService systemStateService;
   @NotNull
   private final BooleanProperty isBctConnected;
   @NotNull
   private final BooleanProperty isBbpInfoAvailable;
   @NotNull
   private final BooleanProperty isBikeConnected;

   @Inject
   public ServiceCaseDialogModel(@NotNull Bus bus, @NotNull SystemStateService systemStateService) {
      super();
      Intrinsics.checkNotNullParameter(bus, "bus");
      Intrinsics.checkNotNullParameter(systemStateService, "systemStateService");
      this.bus = bus;
      this.systemStateService = systemStateService;
      this.isBctConnected = new SimpleBooleanProperty(false);
      this.isBbpInfoAvailable = new SimpleBooleanProperty(false);
      this.isBikeConnected = new SimpleBooleanProperty(false);
   }

   @NotNull
   public final BooleanProperty isBctConnected() {
      return this.isBctConnected;
   }

   @NotNull
   public final BooleanProperty isBbpInfoAvailable() {
      return this.isBbpInfoAvailable;
   }

   @NotNull
   public final BooleanProperty isBikeConnected() {
      return this.isBikeConnected;
   }

   @Override
   public void startSubscriptions() {
      super.startSubscriptions();
      Flow bctNumberFlow = BusFlowKt.busFlow(this.bus, NumberOfBcts.INSTANCE);
      Flow bbpInfoFlow = BusFlowKt.busFlow(this.bus, BbpDetails.INSTANCE);
      Flow brcConnectedFlow = BusFlowKt.busFlow(this.bus, RemoteControl.INSTANCE.getDataPoints().getConnectedState());
      FlowKt.launchIn(FlowKt.onEach(bctNumberFlow, new ServiceCaseDialogModel.startSubscriptions$1(this, null)), this.getScope());
      FlowKt.launchIn(FlowKt.onEach(bbpInfoFlow, new ServiceCaseDialogModel.startSubscriptions$2(this, null)), this.getScope());
      FlowKt.launchIn(FlowKt.onEach(brcConnectedFlow, new ServiceCaseDialogModel.startSubscriptions$3(this, null)), this.getScope());
   }

   public final boolean getIsSpContext() {
      return this.systemStateService.getCurrentContextNow() == Context.SP;
   }

   public static final CoroutineDispatcher access$getJavaFx(ServiceCaseDialogModel $this) {
      return $this.getJavaFx();
   }

   @DebugMetadata(
      f = "ServiceCaseDialogModel.kt",
      l = 42,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.ticketing.servicecasedialog.ServiceCaseDialogModel$startSubscriptions$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class startSubscriptions$1 extends SuspendLambda implements Function2<Integer, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final ServiceCaseDialogModel this$0;

      startSubscriptions$1(ServiceCaseDialogModel $receiver, Continuation $completion) {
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
               Integer it = (Integer)this.L$0;
               CoroutineContext context = ServiceCaseDialogModel.access$getJavaFx(this.this$0);
               Function2 block = new ServiceCaseDialogModel.startSubscriptions$1.$1(this.this$0, it, null);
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
         ServiceCaseDialogModel.startSubscriptions$1 continuation = new ServiceCaseDialogModel.startSubscriptions$1(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object) continuation;
      }

      @Nullable
      public final Object invoke(@Nullable Integer p1, @Nullable Continuation<? super Unit> p2) {
         return ((ServiceCaseDialogModel.startSubscriptions$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "ServiceCaseDialogModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.ticketing.servicecasedialog.ServiceCaseDialogModel$startSubscriptions$1$1"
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
         final ServiceCaseDialogModel this$0;
         final Integer $it;

         $1(ServiceCaseDialogModel $receiver, Integer $it, Continuation $completion) {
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
                  BooleanProperty isBctConnectedProperty = this.this$0.isBctConnected();
                  byte oneBctCount = 1;
                  isBctConnectedProperty.set(this.$it != null && this.$it == oneBctCount);
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object) new ServiceCaseDialogModel.startSubscriptions$1.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((ServiceCaseDialogModel.startSubscriptions$1.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "ServiceCaseDialogModel.kt",
      l = 44,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.ticketing.servicecasedialog.ServiceCaseDialogModel$startSubscriptions$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BbpDetails;"}
   )
   static final class startSubscriptions$2
      extends SuspendLambda
      implements Function2<com.bosch.ebike.diagnostic.domain.bct.api.data.BbpDetails, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final ServiceCaseDialogModel this$0;

      startSubscriptions$2(ServiceCaseDialogModel $receiver, Continuation $completion) {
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
               com.bosch.ebike.diagnostic.domain.bct.api.data.BbpDetails it = (com.bosch.ebike.diagnostic.domain.bct.api.data.BbpDetails)this.L$0;
               CoroutineContext context = ServiceCaseDialogModel.access$getJavaFx(this.this$0);
               Function2 block = new ServiceCaseDialogModel.startSubscriptions$2.$1(this.this$0, it, null);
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
         ServiceCaseDialogModel.startSubscriptions$2 continuation = new ServiceCaseDialogModel.startSubscriptions$2(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object) continuation;
      }

      @Nullable
      public final Object invoke(@Nullable com.bosch.ebike.diagnostic.domain.bct.api.data.BbpDetails p1, @Nullable Continuation<? super Unit> p2) {
         return ((ServiceCaseDialogModel.startSubscriptions$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "ServiceCaseDialogModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.ticketing.servicecasedialog.ServiceCaseDialogModel$startSubscriptions$2$1"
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
         final ServiceCaseDialogModel this$0;
         final com.bosch.ebike.diagnostic.domain.bct.api.data.BbpDetails $it;

         $1(ServiceCaseDialogModel $receiver, com.bosch.ebike.diagnostic.domain.bct.api.data.BbpDetails $it, Continuation $completion) {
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
                  this.this$0.isBbpInfoAvailable().set((this.$it != null ? this.$it.getPartNumber() : null) != null);
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object) new ServiceCaseDialogModel.startSubscriptions$2.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((ServiceCaseDialogModel.startSubscriptions$2.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "ServiceCaseDialogModel.kt",
      l = 48,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.ticketing.servicecasedialog.ServiceCaseDialogModel$startSubscriptions$3"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/common/common/data/EConnectedState;"}
   )
   static final class startSubscriptions$3 extends SuspendLambda implements Function2<EConnectedState, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final ServiceCaseDialogModel this$0;

      startSubscriptions$3(ServiceCaseDialogModel $receiver, Continuation $completion) {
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
               EConnectedState it = (EConnectedState)this.L$0;
               CoroutineContext context = ServiceCaseDialogModel.access$getJavaFx(this.this$0);
               Function2 block = new ServiceCaseDialogModel.startSubscriptions$3.$1(this.this$0, it, null);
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
         ServiceCaseDialogModel.startSubscriptions$3 continuation = new ServiceCaseDialogModel.startSubscriptions$3(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object) continuation;
      }

      @Nullable
      public final Object invoke(@Nullable EConnectedState p1, @Nullable Continuation<? super Unit> p2) {
         return ((ServiceCaseDialogModel.startSubscriptions$3)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "ServiceCaseDialogModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.ticketing.servicecasedialog.ServiceCaseDialogModel$startSubscriptions$3$1"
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
         final ServiceCaseDialogModel this$0;
         final EConnectedState $it;

         $1(ServiceCaseDialogModel $receiver, EConnectedState $it, Continuation $completion) {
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
                  this.this$0.isBikeConnected().setValue(this.$it != null ? Boxing.boxBoolean(this.$it.getConnected()) : null);
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object) new ServiceCaseDialogModel.startSubscriptions$3.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((ServiceCaseDialogModel.startSubscriptions$3.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }
}
