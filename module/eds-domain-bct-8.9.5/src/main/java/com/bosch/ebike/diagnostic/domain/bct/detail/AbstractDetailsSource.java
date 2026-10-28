package com.bosch.ebike.diagnostic.domain.bct.detail;

import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.bus.legacy.BusFlowKt;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.domain.bct.api.client.BctAddress;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctHardwareDetails;
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetails;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b&\u0018\u0000*\u0010\b\u0000\u0010\u0001*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00022\u00020\u0003B\u000f\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0014J\u000e\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\nH$J\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fJ\u0014\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\r0\u000fH$R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/bct/detail/AbstractDetailsSource;",
         "D",
         "Lcom/bosch/ebike/diagnostic/feature/common/detail/HardwareDetails;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "(Lcom/bosch/ebike/diagnostic/common/bus/Bus;)V",
         "doInit",
         "",
         "getDetailsDataPoint",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/client/BctAddress$DataPoints;",
         "getDetailsFlow",
         "Lkotlinx/coroutines/flow/Flow;",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctHardwareDetails;",
         "getDetailsMapper",
         "Lkotlin/Function1;",
         "eds-domain-bct"
   }
)
public abstract class AbstractDetailsSource<D extends HardwareDetails<?, ?>> extends AbstractService {
   @NotNull
   private final Bus bus;

   @Inject
   public AbstractDetailsSource(@NotNull Bus bus) {
      super(CollectionsKt.emptyList());
      Intrinsics.checkNotNullParameter(bus, "bus");
      this.bus = bus;
   }

   @NotNull
   public final Flow<BctHardwareDetails> getDetailsFlow() {
      Flow $this$map$iv = FlowKt.filterNotNull(
         BusFlowKt.busFlow(
            this.bus,
            CollectionsKt.listOf(this.getDetailsDataPoint()),
            (Function2<? super CoroutineScope, ? super Continuation<? super D>, ? extends Object>)(new AbstractDetailsSource.getDetailsFlow$1<D>(this, null))
         )
      );
      Function1 var2 = this.getDetailsMapper();
      int $i$f$map = 0;
      Flow $this$unsafeTransform$iv$iv = $this$map$iv;
      int $i$f$unsafeTransform = 0;
      int $i$f$unsafeFlow = 0;
      return new AbstractDetailsSource$getDetailsFlow$$inlined$map$1($this$unsafeTransform$iv$iv, var2);
   }

   @NotNull
   protected abstract BctAddress.DataPoints<D> getDetailsDataPoint();

   // Original: protected abstract Function1<D, BctHardwareDetails> getDetailsMapper() – in Java roh, sonst
   // kann BctDetailsSource den konkreten Mapper-Typ (anderer JVM-Descriptor) nicht als Override liefern.
   @NotNull
   protected abstract Function1 getDetailsMapper();

   @Override
   protected void doInit() {
   }

   public static final Bus access$getBus$p(AbstractDetailsSource $this) {
      return $this.bus;
   }

   @DebugMetadata(
      f = "AbstractDetailsSource.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.domain.bct.detail.AbstractDetailsSource$getDetailsFlow$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\u0010\b\u0000\u0010\u0001*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0002*\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "D", "Lcom/bosch/ebike/diagnostic/feature/common/detail/HardwareDetails;", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class getDetailsFlow$1<D extends HardwareDetails<?, ?>>
      extends SuspendLambda
      implements Function2<CoroutineScope, Continuation<? super D>, Object> {
      int label;
      final AbstractDetailsSource<D> this$0;

      getDetailsFlow$1(AbstractDetailsSource $receiver, Continuation $completion) {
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
               return AbstractDetailsSource.access$getBus$p(this.this$0).read(this.this$0.getDetailsDataPoint());
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return new AbstractDetailsSource.getDetailsFlow$1(this.this$0, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super D> p2) {
         return ((AbstractDetailsSource.getDetailsFlow$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }
}
