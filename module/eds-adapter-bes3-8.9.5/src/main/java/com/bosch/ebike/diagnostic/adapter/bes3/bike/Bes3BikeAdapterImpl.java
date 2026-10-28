package com.bosch.ebike.diagnostic.adapter.bes3.bike;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.MainUseCase;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.communication.bike3.mcsp.api.McspService;
import com.bosch.ebike.diagnostic.communication.bike3.messagebus.api.MessageBusSchedulerService;
import com.bosch.ebike.diagnostic.communication.bike3.usb.api.BrcService;
import com.bosch.ebike.diagnostic.service.bes3.bike.Bes3BikeAdapter;
import com.bosch.ebike.diagnostic.service.bes3.bike.Bes3ComponentAdapter;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.BikeState;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002BW\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u00a2\u0006\u0002\u0010\u0017J\b\u0010+\u001a\u00020,H\u0014J,\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020\u001f2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u001a002\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u001a00H\u0002J\u001e\u00102\u001a\u00020,2\u0006\u0010.\u001a\u00020\u001f2\f\u00103\u001a\b\u0012\u0004\u0012\u00020504H\u0002J\u0019\u00106\u001a\u00020,2\u0006\u00107\u001a\u00020*H\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u00108J\u0018\u00109\u001a\u00020,2\u0006\u0010:\u001a\u0002052\u0006\u0010.\u001a\u00020\u001dH\u0002R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c0\u0019X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001cX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001a0!8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\"\u0010#R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010%0!8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b&\u0010#R \u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c0!8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b(\u0010#R\u000e\u0010)\u001a\u00020*X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006;",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3BikeAdapterImpl;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3BikeAdapter;",
         "brc",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/usb/api/BrcService;",
         "mcsp",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/mcsp/api/McspService;",
         "brcAdapter",
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3BrcAdapterImpl;",
         "bduAdapter",
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3BduAdapterImpl;",
         "bbp1Adapter",
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3Bbp1AdapterImpl;",
         "bbp2Adapter",
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3Bbp2AdapterImpl;",
         "bhuAdapter",
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3BhuAdapterImpl;",
         "basAdapter",
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3BasAdapterImpl;",
         "bcmAdapter",
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3BcmAdapterImpl;",
         "messageBusScheduler",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/MessageBusSchedulerService;",
         "(Lcom/bosch/ebike/diagnostic/communication/bike3/usb/api/BrcService;Lcom/bosch/ebike/diagnostic/communication/bike3/mcsp/api/McspService;Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3BrcAdapterImpl;Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3BduAdapterImpl;Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3Bbp1AdapterImpl;Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3Bbp2AdapterImpl;Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3BhuAdapterImpl;Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3BasAdapterImpl;Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3BcmAdapterImpl;Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/MessageBusSchedulerService;)V",
         "_bikeConnected",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "",
         "_connectedMessageBusComponents",
         "",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3ComponentAdapter;",
         "adapters",
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl;",
         "bikeConnected",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "getBikeConnected",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "brcUsbVersion",
         "",
         "getBrcUsbVersion",
         "connectedMessageBusAdapters",
         "getConnectedMessageBusAdapters",
         "currentUseCase",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/MainUseCase;",
         "doInit",
         "",
         "manageAdapterConnected",
         "adapter",
         "connectedInApplication",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/BikeState;",
         "connectedInBootloader",
         "manageAdapterConnectedFlow",
         "isConnected",
         "Lkotlinx/coroutines/flow/Flow;",
         "Lcom/bosch/ebike/diagnostic/common/common/data/EConnectedState;",
         "setMainUseCase",
         "useCase",
         "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/MainUseCase;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "updateConnectedAdapters",
         "connectedState",
         "eds-adapter-bes3"
   }
)
public final class Bes3BikeAdapterImpl extends AbstractService implements Bes3BikeAdapter {
   @NotNull
   private final BrcService brc;
   @NotNull
   private final McspService mcsp;
   @NotNull
   private final Bes3BrcAdapterImpl brcAdapter;
   @NotNull
   private final Bes3BduAdapterImpl bduAdapter;
   @NotNull
   private final Bes3Bbp1AdapterImpl bbp1Adapter;
   @NotNull
   private final Bes3Bbp2AdapterImpl bbp2Adapter;
   @NotNull
   private final Bes3BhuAdapterImpl bhuAdapter;
   @NotNull
   private final Bes3BasAdapterImpl basAdapter;
   @NotNull
   private final Bes3BcmAdapterImpl bcmAdapter;
   @NotNull
   private final MessageBusSchedulerService messageBusScheduler;
   @NotNull
   private final MutableStateFlow<Boolean> _bikeConnected;
   @NotNull
   private final MutableStateFlow<List<Bes3ComponentAdapter>> _connectedMessageBusComponents;
   @NotNull
   private MainUseCase currentUseCase;
   @NotNull
   private final List<Bes3ComponentAdapterImpl> adapters;

   @Inject
   public Bes3BikeAdapterImpl(
      @NotNull BrcService brc,
      @NotNull McspService mcsp,
      @NotNull Bes3BrcAdapterImpl brcAdapter,
      @NotNull Bes3BduAdapterImpl bduAdapter,
      @NotNull Bes3Bbp1AdapterImpl bbp1Adapter,
      @NotNull Bes3Bbp2AdapterImpl bbp2Adapter,
      @NotNull Bes3BhuAdapterImpl bhuAdapter,
      @NotNull Bes3BasAdapterImpl basAdapter,
      @NotNull Bes3BcmAdapterImpl bcmAdapter,
      @NotNull MessageBusSchedulerService messageBusScheduler
   ) {
      super(superArgs$(brc, mcsp, brcAdapter, bduAdapter, bbp1Adapter, bbp2Adapter, bhuAdapter, basAdapter, bcmAdapter, messageBusScheduler));
      this.brc = brc;
      this.mcsp = mcsp;
      this.brcAdapter = brcAdapter;
      this.bduAdapter = bduAdapter;
      this.bbp1Adapter = bbp1Adapter;
      this.bbp2Adapter = bbp2Adapter;
      this.bhuAdapter = bhuAdapter;
      this.basAdapter = basAdapter;
      this.bcmAdapter = bcmAdapter;
      this.messageBusScheduler = messageBusScheduler;
      this._bikeConnected = AbstractService.Companion.state(false);
      this._connectedMessageBusComponents = AbstractService.Companion.state(CollectionsKt.emptyList());
      this.currentUseCase = MainUseCase.START_CENTER;
      Bes3ComponentAdapterImpl[] var11 = new Bes3ComponentAdapterImpl[]{
         this.brcAdapter, this.bduAdapter, this.bbp1Adapter, this.bbp2Adapter, this.bhuAdapter, this.basAdapter, this.bcmAdapter
      };
      this.adapters = CollectionsKt.listOf(var11);
   }

   // Kotlin prüft die Parameter vor dem super-Aufruf; Java erlaubt davor keine Anweisungen -> Hilfsmethode (gleiche Reihenfolge)
   private static List superArgs$(
      BrcService brc, McspService mcsp, Bes3BrcAdapterImpl brcAdapter, Bes3BduAdapterImpl bduAdapter, Bes3Bbp1AdapterImpl bbp1Adapter,
      Bes3Bbp2AdapterImpl bbp2Adapter, Bes3BhuAdapterImpl bhuAdapter, Bes3BasAdapterImpl basAdapter, Bes3BcmAdapterImpl bcmAdapter,
      MessageBusSchedulerService messageBusScheduler
   ) {
      Intrinsics.checkNotNullParameter(brc, "brc");
      Intrinsics.checkNotNullParameter(mcsp, "mcsp");
      Intrinsics.checkNotNullParameter(brcAdapter, "brcAdapter");
      Intrinsics.checkNotNullParameter(bduAdapter, "bduAdapter");
      Intrinsics.checkNotNullParameter(bbp1Adapter, "bbp1Adapter");
      Intrinsics.checkNotNullParameter(bbp2Adapter, "bbp2Adapter");
      Intrinsics.checkNotNullParameter(bhuAdapter, "bhuAdapter");
      Intrinsics.checkNotNullParameter(basAdapter, "basAdapter");
      Intrinsics.checkNotNullParameter(bcmAdapter, "bcmAdapter");
      Intrinsics.checkNotNullParameter(messageBusScheduler, "messageBusScheduler");
      return CollectionsKt.listOf(new AbstractService[]{brc, brcAdapter, bduAdapter, bbp1Adapter, bbp2Adapter, bhuAdapter, basAdapter, bcmAdapter});
   }

   @NotNull
   @Override
   public StateFlow<Boolean> getBikeConnected() {
      return FlowKt.asStateFlow(this._bikeConnected);
   }

   @NotNull
   @Override
   public StateFlow<List<Bes3ComponentAdapter>> getConnectedMessageBusAdapters() {
      return FlowKt.asStateFlow(this._connectedMessageBusComponents);
   }

   @NotNull
   @Override
   public StateFlow<Integer> getBrcUsbVersion() {
      return this.mcsp.getBrcUsbVersion();
   }

   @Override
   protected void doInit() {
      this.manageAdapterConnected(
         this.bduAdapter,
         (BikeState<Boolean>)this.brcAdapter.getDriveUnitConnectedInApplication(),
         (BikeState<Boolean>)this.brcAdapter.getDriveUnitConnectedInBootloader()
      );
      this.manageAdapterConnected(
         this.bbp1Adapter,
         (BikeState<Boolean>)this.brcAdapter.getBattery1ConnectedInApplication(),
         (BikeState<Boolean>)this.brcAdapter.getBattery1ConnectedInBootloader()
      );
      this.manageAdapterConnected(
         this.bbp2Adapter,
         (BikeState<Boolean>)this.brcAdapter.getBattery2ConnectedInApplication(),
         (BikeState<Boolean>)this.brcAdapter.getBattery2ConnectedInBootloader()
      );
      this.manageAdapterConnected(
         this.bhuAdapter,
         (BikeState<Boolean>)this.brcAdapter.getHeadUnitConnectedInApplication(),
         (BikeState<Boolean>)this.brcAdapter.getHeadUnitConnectedInBootloader()
      );
      this.manageAdapterConnected(
         this.basAdapter,
         (BikeState<Boolean>)this.brcAdapter.getAntiLockBrakeSystemConnectedInApplication(),
         (BikeState<Boolean>)this.brcAdapter.getAntiLockBrakeSystemConnectedInBootloader()
      );
      this.manageAdapterConnected(
         this.bcmAdapter,
         (BikeState<Boolean>)this.brcAdapter.getConnectModuleConnectedInApplication(),
         (BikeState<Boolean>)this.brcAdapter.getConnectModuleConnectedInBootloader()
      );
      this.manageAdapterConnectedFlow(
         this.brcAdapter, FlowKt.flowCombine(this.brc.getBrcCountApplication(), this.brc.getBrcCountBootloader(), new Bes3BikeAdapterImpl.doInit$1(this, null))
      );
   }

   private final void manageAdapterConnected(
      Bes3ComponentAdapterImpl adapter, BikeState<Boolean> connectedInApplication, BikeState<Boolean> connectedInBootloader
   ) {
      this.manageAdapterConnectedFlow(
         adapter, FlowKt.flowCombine(connectedInApplication, connectedInBootloader, new Bes3BikeAdapterImpl.manageAdapterConnected$1(null))
      );
   }

   private final void manageAdapterConnectedFlow(Bes3ComponentAdapterImpl adapter, Flow<? extends EConnectedState> isConnected) {
      FlowKt.launchIn(
         FlowKt.flowOn(
            FlowKt.onEach(
               FlowKt.buffer(
                  FlowKt.onEach(FlowKt.distinctUntilChanged(isConnected), new Bes3BikeAdapterImpl.manageAdapterConnectedFlow$1(this, adapter, null)),
                  2,
                  BufferOverflow.DROP_OLDEST
               ),
               new Bes3BikeAdapterImpl.manageAdapterConnectedFlow$2(adapter, this, null)
            ),
            this.getDefault()
         ),
         this.getScope()
      );
   }

   private final void updateConnectedAdapters(EConnectedState connectedState, Bes3ComponentAdapter adapter) {
      MutableStateFlow $this$update$iv = this._connectedMessageBusComponents;
      int $i$f$update = 0;

      Object prevValue$iv;
      Object nextValue$iv;
      do {
         prevValue$iv = $this$update$iv.getValue();
         List it = (List)prevValue$iv;
         int $i$a$$update$Bes3BikeAdapterImpl$updateConnectedAdapters$1 = 0;
         nextValue$iv = connectedState.getConnected() && !it.contains(adapter)
            ? CollectionsKt.plus(it, adapter)
            : (!connectedState.getConnected() ? CollectionsKt.minus(it, adapter) : it);
      } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @Nullable
   @Override
   public Object setMainUseCase(@NotNull MainUseCase useCase, @NotNull Continuation<? super Unit> var2) {
      Bes3BikeAdapterImpl.setMainUseCase$1 $continuation;
      label33: {
         if (var2 instanceof Bes3BikeAdapterImpl.setMainUseCase$1) {
            $continuation = (Bes3BikeAdapterImpl.setMainUseCase$1)var2;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label33;
            }
         }

         $continuation = new Bes3BikeAdapterImpl.setMainUseCase$1(this, var2);
      }

      Object $result = $continuation.result;
      Object var11 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Iterator var5;
      switch ($continuation.label) {
         case 0: {
            ResultKt.throwOnFailure($result);
            this.currentUseCase = useCase;
            Iterable $this$forEach$iv = this.adapters;
            int $i$f$forEach = 0;
            var5 = $this$forEach$iv.iterator();
            break;
         }
         case 1: {
            int $i$f$forEach = 0;
            int $i$a$$forEach$Bes3BikeAdapterImpl$setMainUseCase$2 = 0;
            var5 = (Iterator)$continuation.L$1;
            useCase = (MainUseCase)$continuation.L$0;
            ResultKt.throwOnFailure($result);
            break;
         }
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      while (var5.hasNext()) {
         Object element$iv = var5.next();
         Bes3ComponentAdapterImpl it = (Bes3ComponentAdapterImpl)element$iv;
         int $i$a$$forEach$Bes3BikeAdapterImpl$setMainUseCase$2 = 0;
         $continuation.L$0 = useCase;
         $continuation.L$1 = var5;
         $continuation.label = 1;
         if (it.useCaseChanged$eds_adapter_bes3(useCase, $continuation) == var11) {
            return var11;
         }
      }

      return Unit.INSTANCE;
   }

   public static final MutableStateFlow access$get_bikeConnected$p(Bes3BikeAdapterImpl $this) {
      return $this._bikeConnected;
   }

   public static final MessageBusSchedulerService access$getMessageBusScheduler$p(Bes3BikeAdapterImpl $this) {
      return $this.messageBusScheduler;
   }

   public static final void access$updateConnectedAdapters(Bes3BikeAdapterImpl $this, EConnectedState connectedState, Bes3ComponentAdapter adapter) {
      $this.updateConnectedAdapters(connectedState, adapter);
   }

   @DebugMetadata(
      f = "Bes3BikeAdapterImpl.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.adapter.bes3.bike.Bes3BikeAdapterImpl$doInit$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "Lcom/bosch/ebike/diagnostic/common/common/data/EConnectedState;", "application", "", "bootloader"}
   )
   static final class doInit$1 extends SuspendLambda implements Function3<Object, Object, Object, Object> {
      int label;
      int I$0;
      int I$1;
      final Bes3BikeAdapterImpl this$0;

      doInit$1(Bes3BikeAdapterImpl $receiver, Continuation $completion) {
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
               int application = this.I$0;
               int bootloader = this.I$1;
               boolean connected = application + bootloader == 1;
               EConnectedState connectedState = application == 1 && bootloader == 0
                  ? EConnectedState.APPLICATION
                  : (application == 0 && bootloader == 1 ? EConnectedState.BOOTLOADER : EConnectedState.DISCONNECTED);
               Bes3BikeAdapterImpl.access$get_bikeConnected$p(this.this$0).setValue(Boxing.boxBoolean(connected));
               return connectedState;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(int p1, int p2, @Nullable Continuation<? super EConnectedState> p3) {
         Bes3BikeAdapterImpl.doInit$1 var4 = new Bes3BikeAdapterImpl.doInit$1(this.this$0, p3);
         var4.I$0 = p1;
         var4.I$1 = p2;
         return var4.invokeSuspend(Unit.INSTANCE);
      }

      // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
      public java.lang.Object invoke(java.lang.Object p1, java.lang.Object p2, java.lang.Object p3) {
         return this.invoke(((java.lang.Number)p1).intValue(), ((java.lang.Number)p2).intValue(), ((kotlin.coroutines.Continuation)p3));
      }
   }

   @DebugMetadata(
      f = "Bes3BikeAdapterImpl.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.adapter.bes3.bike.Bes3BikeAdapterImpl$manageAdapterConnected$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "Lcom/bosch/ebike/diagnostic/common/common/data/EConnectedState;", "application", "", "bootloader"}
   )
   static final class manageAdapterConnected$1 extends SuspendLambda implements Function3<Object, Object, Object, Object> {
      int label;
      boolean Z$0;
      boolean Z$1;

      manageAdapterConnected$1(Continuation $completion) {
         super(3, $completion);
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               boolean application = this.Z$0;
               boolean bootloader = this.Z$1;
               return application ? EConnectedState.APPLICATION : (bootloader ? EConnectedState.BOOTLOADER : EConnectedState.DISCONNECTED);
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(boolean p1, boolean p2, @Nullable Continuation<? super EConnectedState> p3) {
         Bes3BikeAdapterImpl.manageAdapterConnected$1 var4 = new Bes3BikeAdapterImpl.manageAdapterConnected$1(p3);
         var4.Z$0 = p1;
         var4.Z$1 = p2;
         return var4.invokeSuspend(Unit.INSTANCE);
      }

      // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
      public java.lang.Object invoke(java.lang.Object p1, java.lang.Object p2, java.lang.Object p3) {
         return this.invoke(((java.lang.Boolean)p1).booleanValue(), ((java.lang.Boolean)p2).booleanValue(), ((kotlin.coroutines.Continuation)p3));
      }
   }

   @DebugMetadata(
      f = "Bes3BikeAdapterImpl.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.adapter.bes3.bike.Bes3BikeAdapterImpl$manageAdapterConnectedFlow$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "connectedState", "Lcom/bosch/ebike/diagnostic/common/common/data/EConnectedState;"}
   )
   static final class manageAdapterConnectedFlow$1 extends SuspendLambda implements Function2<EConnectedState, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final Bes3BikeAdapterImpl this$0;
      final Bes3ComponentAdapterImpl $adapter;

      manageAdapterConnectedFlow$1(Bes3BikeAdapterImpl $receiver, Bes3ComponentAdapterImpl $adapter, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
         this.$adapter = $adapter;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               EConnectedState connectedState = (EConnectedState)this.L$0;
               Bes3BikeAdapterImpl.access$getMessageBusScheduler$p(this.this$0)
                  .notifyConnected(this.$adapter.getMessageBusSchedulerComponent$eds_adapter_bes3(), connectedState == EConnectedState.APPLICATION);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         Bes3BikeAdapterImpl.manageAdapterConnectedFlow$1 var3 = new Bes3BikeAdapterImpl.manageAdapterConnectedFlow$1(this.this$0, this.$adapter, $completion);
         var3.L$0 = value;
         return var3;
      }

      @Nullable
      public final Object invoke(@NotNull EConnectedState p1, @Nullable Continuation<? super Unit> p2) {
         return ((Bes3BikeAdapterImpl.manageAdapterConnectedFlow$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes3BikeAdapterImpl.kt",
      l = 123,
      i = 0,
      s = "L$0",
      n = "connectedState",
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.adapter.bes3.bike.Bes3BikeAdapterImpl$manageAdapterConnectedFlow$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "connectedState", "Lcom/bosch/ebike/diagnostic/common/common/data/EConnectedState;"}
   )
   static final class manageAdapterConnectedFlow$2 extends SuspendLambda implements Function2<EConnectedState, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final Bes3ComponentAdapterImpl $adapter;
      final Bes3BikeAdapterImpl this$0;

      manageAdapterConnectedFlow$2(Bes3ComponentAdapterImpl $adapter, Bes3BikeAdapterImpl $receiver, Continuation $completion) {
         super(2, $completion);
         this.$adapter = $adapter;
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         EConnectedState connectedState;
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               connectedState = (EConnectedState)this.L$0;
               Bes3ComponentAdapterImpl var10000 = this.$adapter;
               Continuation var10002 = this;
               this.L$0 = connectedState;
               this.label = 1;
               if (var10000.setConnected$eds_adapter_bes3(connectedState, var10002) == var3) {
                  return var3;
               }
               break;
            case 1:
               connectedState = (EConnectedState)this.L$0;
               ResultKt.throwOnFailure($result);
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         Bes3BikeAdapterImpl.access$updateConnectedAdapters(this.this$0, connectedState, this.$adapter);
         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         Bes3BikeAdapterImpl.manageAdapterConnectedFlow$2 var3 = new Bes3BikeAdapterImpl.manageAdapterConnectedFlow$2(this.$adapter, this.this$0, $completion);
         var3.L$0 = value;
         return var3;
      }

      @Nullable
      public final Object invoke(@NotNull EConnectedState p1, @Nullable Continuation<? super Unit> p2) {
         return ((Bes3BikeAdapterImpl.manageAdapterConnectedFlow$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes3BikeAdapterImpl.kt",
      l = 142,
      i = 0,
      s = "L$0",
      n = "useCase",
      m = "setMainUseCase",
      c = "com.bosch.ebike.diagnostic.adapter.bes3.bike.Bes3BikeAdapterImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class setMainUseCase$1 extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object result;
      final Bes3BikeAdapterImpl this$0;
      int label;

      setMainUseCase$1(Bes3BikeAdapterImpl this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return this.this$0.setMainUseCase(null, this);
      }
   }
}
