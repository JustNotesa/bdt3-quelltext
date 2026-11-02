package com.bosch.ebike.diagnostic.adapter.bes3.bike;

import com.bosch.ebike.bes3.messagebus.UdsIdentificationData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.messagebus.Battery1MessageBusWrapper;
import com.bosch.ebike.diagnostic.communication.bike3.messagebus.api.MessageBusSchedulerComponent;
import com.bosch.ebike.diagnostic.communication.bike3.messagebus.api.MessageBusSchedulerService;
import com.bosch.ebike.diagnostic.service.bes3.bike.Bes3Bbp3Adapter;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.BikeState;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.Bes3Component.BatteryThree;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import com.google.inject.name.Named;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B1\b\u0003\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0001\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u00a2\u0006\u0002\u0010\rJ\b\u0010\u001b\u001a\u00020\u001cH\u0014R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\u00020\u000fX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u0013X\u0090\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00178TX\u0094\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a\u00a8\u0006\u001d",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3Bbp3AdapterImpl;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3BaseBbpAdapterImpl;",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3Bbp3Adapter;",
         "messageBusWrapper",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/messagebus/Battery1MessageBusWrapper;",
         "messageBusScheduler",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/MessageBusSchedulerService;",
         "singleThreadedDispatcher",
         "Lkotlinx/coroutines/CoroutineDispatcher;",
         "dataPointCacheManagerFactory",
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/DataPointCacheManager$Factory;",
         "brcAdapter",
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3BrcAdapterImpl;",
         "(Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/messagebus/Battery1MessageBusWrapper;Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/MessageBusSchedulerService;Lkotlinx/coroutines/CoroutineDispatcher;Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/DataPointCacheManager$Factory;Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3BrcAdapterImpl;)V",
         "componentId",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Bes3Component$BatteryThree;",
         "getComponentId",
         "()Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Bes3Component$BatteryThree;",
         "messageBusSchedulerComponent",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/MessageBusSchedulerComponent;",
         "getMessageBusSchedulerComponent$eds_adapter_bes3",
         "()Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/MessageBusSchedulerComponent;",
         "udsIdentificationData",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/BikeState;",
         "Lcom/bosch/ebike/bes3/messagebus/UdsIdentificationData;",
         "getUdsIdentificationData",
         "()Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/BikeState;",
         "doInit",
         "",
         "eds-adapter-bes3"
   }
)
public final class Bes3Bbp3AdapterImpl extends Bes3BaseBbpAdapterImpl implements Bes3Bbp3Adapter {
   @NotNull
   private final Bes3BrcAdapterImpl brcAdapter;
   @NotNull
   private final BatteryThree componentId;
   @NotNull
   private final MessageBusSchedulerComponent messageBusSchedulerComponent;

   @Inject
   private Bes3Bbp3AdapterImpl(
      Battery1MessageBusWrapper messageBusWrapper,
      MessageBusSchedulerService messageBusScheduler,
      @Named("Dispatcher_SingleThreaded") CoroutineDispatcher singleThreadedDispatcher,
      DataPointCacheManager.Factory dataPointCacheManagerFactory,
      Bes3BrcAdapterImpl brcAdapter
   ) {
      super(messageBusWrapper, messageBusScheduler, singleThreadedDispatcher, dataPointCacheManagerFactory, brcAdapter);
      this.brcAdapter = brcAdapter;
      this.componentId = BatteryThree.INSTANCE;
      this.messageBusSchedulerComponent = MessageBusSchedulerComponent.Mocked;
   }

   @NotNull
   public BatteryThree getComponentId() {
      return this.componentId;
   }

   @NotNull
   @Override
   public MessageBusSchedulerComponent getMessageBusSchedulerComponent$eds_adapter_bes3() {
      return this.messageBusSchedulerComponent;
   }

   @NotNull
   @Override
   protected BikeState<UdsIdentificationData> getUdsIdentificationData() {
      return (BikeState<UdsIdentificationData>)this.brcAdapter.getBattery2UdsIdentificationData();
   }

   @Override
   protected void doInit() {
      FlowKt.launchIn(FlowKt.onEach(this.brcAdapter.getMaximumBatteriesAvailableAtSomePoint(), new Bes3Bbp3AdapterImpl.doInit$1(this, null)), this.getScope());
   }

   @DebugMetadata(
      f = "Bes3Bbp3AdapterImpl.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.adapter.bes3.bike.Bes3Bbp3AdapterImpl$doInit$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class doInit$1 extends SuspendLambda implements Function2<Object, Object, Object> {
      int label;
      int I$0;
      final Bes3Bbp3AdapterImpl this$0;

      doInit$1(Bes3Bbp3AdapterImpl $receiver, Continuation $completion) {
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
               int it = this.I$0;
               this.this$0.get_availableAtSomePoint().setValue(Boxing.boxBoolean(it > 2));
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         Bes3Bbp3AdapterImpl.doInit$1 continuation = new Bes3Bbp3AdapterImpl.doInit$1(this.this$0, $completion);
         continuation.I$0 = ((Number)value).intValue();
         return continuation;
      }

      @Nullable
      public final Object invoke(int p1, @Nullable Continuation<? super Unit> p2) {
         return ((Bes3Bbp3AdapterImpl.doInit$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
      public java.lang.Object invoke(java.lang.Object p1, java.lang.Object p2) {
         return this.invoke(((java.lang.Number)p1).intValue(), ((kotlin.coroutines.Continuation)p2));
      }
   }
}
