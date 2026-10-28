package com.bosch.ebike.diagnostic.adapter.bes3.bike;

import com.bosch.ebike.diagnostic.adapter.bes3.bike.bikestate.BikeStateImpl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.MainUseCase;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.BikeState;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.BikeState.DefaultImpls;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import com.google.inject.name.Named;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0017B/\b\u0003\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u001c\b\u0001\u0010\u0004\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00070\u00060\u0005\u00a2\u0006\u0002\u0010\bJ\b\u0010\u000b\u001a\u00020\fH\u0002J\u0019\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0010J\u0019\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0014J\u0011\u0010\u0015\u001a\u00020\fH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0016R\"\u0010\u0004\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00070\u00060\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0018",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/DataPointCacheManagerImpl;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/DataPointCacheManager;",
         "scope",
         "Lkotlinx/coroutines/CoroutineScope;",
         "getAllDataPoints",
         "Lkotlin/Function0;",
         "",
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/bikestate/BikeStateImpl;",
         "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function0;)V",
         "state",
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/DataPointCacheManagerImpl$State;",
         "clearAllDataPoints",
         "",
         "connectedEvent",
         "newConnected",
         "",
         "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "mainUseCaseEvent",
         "newUseCase",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/MainUseCase;",
         "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/MainUseCase;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "triggerDataPointCaching",
         "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "State",
         "eds-adapter-bes3"
   }
)
public final class DataPointCacheManagerImpl implements DataPointCacheManager {
   @NotNull
   private final CoroutineScope scope;
   @NotNull
   private final Function0<List<BikeStateImpl<?, ?>>> getAllDataPoints;
   @NotNull
   private DataPointCacheManagerImpl.State state;

   @Inject
   private DataPointCacheManagerImpl(
      @Named("CoroutineScope_DefaultScope") CoroutineScope scope, @Assisted Function0<? extends List<? extends BikeStateImpl<?, ?>>> getAllDataPoints
   ) {
      this.scope = scope;
      this.getAllDataPoints = getAllDataPoints;
      this.state = DataPointCacheManagerImpl.State.Companion.getInitial();
   }

   @Nullable
   @Override
   public Object connectedEvent(boolean newConnected, @NotNull Continuation<? super Unit> $completion) {
      boolean oldConnected = this.state.getConnectedState();
      this.state.setConnectedState(newConnected);
      boolean resetCache = newConnected && !oldConnected;
      if (resetCache) {
         this.state = new DataPointCacheManagerImpl.State(CollectionsKt.toSet(this.getAllDataPoints.invoke()), newConnected, this.state.getCurrentUseCase());
      }

      if (newConnected) {
         Object var10000 = this.triggerDataPointCaching($completion);
         return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
      } else {
         this.clearAllDataPoints();
         return Unit.INSTANCE;
      }
   }

   @Nullable
   @Override
   public Object mainUseCaseEvent(@NotNull MainUseCase newUseCase, @NotNull Continuation<? super Unit> $completion) {
      MainUseCase oldUseCase = this.state.getCurrentUseCase();
      this.state.setCurrentUseCase(newUseCase);
      if (oldUseCase != newUseCase && this.state.getConnectedState()) {
         Object var10000 = this.triggerDataPointCaching($completion);
         return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
      } else {
         return Unit.INSTANCE;
      }
   }

   private final void clearAllDataPoints() {
      Iterable $this$forEach$iv = this.getAllDataPoints.invoke();
      int $i$f$forEach = 0;

      for (Object element$iv : $this$forEach$iv) {
         BikeStateImpl it = (BikeStateImpl)element$iv;
         int $i$a$$forEach$DataPointCacheManagerImpl$clearAllDataPoints$1 = 0;
         it.reset();
      }
   }

   private final Object triggerDataPointCaching(Continuation<? super Unit> var1) {
      DataPointCacheManagerImpl.triggerDataPointCaching$1 $continuation;
      label50: {
         if (var1 instanceof DataPointCacheManagerImpl.triggerDataPointCaching$1) {
            $continuation = (DataPointCacheManagerImpl.triggerDataPointCaching$1)var1;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label50;
            }
         }

         $continuation = new DataPointCacheManagerImpl.triggerDataPointCaching$1(this, var1);
      }

      Object $result = $continuation.result;
      Object var16 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object var10000;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            Iterable $this$filter$iv = this.state.getUncachedDataPoints();
            int $i$f$filter = 0;
            Iterable $i$f$map = $this$filter$iv;
            var destination$iv$iv = new ArrayList();
            int $i$f$filterTo = 0;

            for (Object element$iv$iv : $i$f$map) {
               BikeStateImpl it = (BikeStateImpl)element$iv$iv;
               int $i$a$$filter$DataPointCacheManagerImpl$triggerDataPointCaching$shouldCache$1 = 0;
               if (it.getUseCases().isEmpty() || it.getUseCases().contains(this.state.getCurrentUseCase())) {
                  destination$iv$iv.add(element$iv$iv);
               }
            }

            List shouldCache = (List)destination$iv$iv;
            Iterable $this$map$iv = shouldCache;
            int $i$f$mapx = 0;
            Iterable var21 = $this$map$iv;
            var destination$iv$ivx = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            int $i$f$mapTo = 0;

            for (Object item$iv$iv : var21) {
               BikeStateImpl var26 = (BikeStateImpl)item$iv$iv;
               Collection var13 = destination$iv$ivx;
               int $i$a$$map$DataPointCacheManagerImpl$triggerDataPointCaching$jobs$1 = 0;
               var13.add(
                  KotlinBruecke.BuildersKt_async$default(
                     this.scope, $continuation.getContext(), null, new DataPointCacheManagerImpl.triggerDataPointCaching$jobs$1$1(var26, null), 2, null
                  )
               );
            }

            $this$filter$iv = (List)destination$iv$ivx;
            var10000 = (Collection)$this$filter$iv;
            $continuation.L$0 = this;
            $continuation.label = 1;
            var10000 = (Collection)AwaitKt.awaitAll(var10000, $continuation);
            if (var10000 == var16) {
               return var16;
            }
            break;
         case 1:

            ResultKt.throwOnFailure($result);
            var10000 = (Collection)$result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      List cachedDataPoints = CollectionsKt.filterNotNull(var10000);
      this.state.setUncachedDataPoints(SetsKt.minus(this.state.getUncachedDataPoints(), CollectionsKt.toSet(cachedDataPoints)));
      return Unit.INSTANCE;
   }

   public static final Object access$triggerDataPointCaching(DataPointCacheManagerImpl $this, Continuation $completion) {
      return $this.triggerDataPointCaching($completion);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0002\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B+\u0012\u0014\u0010\u0002\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0002\u0010\tR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R(\u0010\u0002\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00040\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015\u00a8\u0006\u0017",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/DataPointCacheManagerImpl$State;",
            "",
            "uncachedDataPoints",
            "",
            "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/bikestate/BikeStateImpl;",
            "connectedState",
            "",
            "currentUseCase",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/MainUseCase;",
            "(Ljava/util/Set;ZLcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/MainUseCase;)V",
            "getConnectedState",
            "()Z",
            "setConnectedState",
            "(Z)V",
            "getCurrentUseCase",
            "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/MainUseCase;",
            "setCurrentUseCase",
            "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/MainUseCase;)V",
            "getUncachedDataPoints",
            "()Ljava/util/Set;",
            "setUncachedDataPoints",
            "(Ljava/util/Set;)V",
            "Companion",
            "eds-adapter-bes3"
      }
   )
   private static final class State {
      @NotNull
      public static final DataPointCacheManagerImpl.State.Companion Companion = new DataPointCacheManagerImpl.State.Companion(null);
      @NotNull
      private Set<? extends BikeStateImpl<?, ?>> uncachedDataPoints;
      private boolean connectedState;
      @NotNull
      private MainUseCase currentUseCase;

      public State(@NotNull Set<? extends BikeStateImpl<?, ?>> uncachedDataPoints, boolean connectedState, @NotNull MainUseCase currentUseCase) {
         super();
         Intrinsics.checkNotNullParameter(uncachedDataPoints, "uncachedDataPoints");
         Intrinsics.checkNotNullParameter(currentUseCase, "currentUseCase");
         this.uncachedDataPoints = uncachedDataPoints;
         this.connectedState = connectedState;
         this.currentUseCase = currentUseCase;
      }

      @NotNull
      public final Set<BikeStateImpl<?, ?>> getUncachedDataPoints() {
         return (Set<BikeStateImpl<?, ?>>)this.uncachedDataPoints;
      }

      public final void setUncachedDataPoints(@NotNull Set<? extends BikeStateImpl<?, ?>> $set$$$) {
         Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
         this.uncachedDataPoints = $set$$$;
      }

      public final boolean getConnectedState() {
         return this.connectedState;
      }

      public final void setConnectedState(boolean $set$$$) {
         this.connectedState = $set$$$;
      }

      @NotNull
      public final MainUseCase getCurrentUseCase() {
         return this.currentUseCase;
      }

      public final void setCurrentUseCase(@NotNull MainUseCase $set$$$) {
         Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
         this.currentUseCase = $set$$$;
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/DataPointCacheManagerImpl$State$Companion;",
               "",
               "()V",
               "getInitial",
               "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/DataPointCacheManagerImpl$State;",
               "eds-adapter-bes3"
         }
      )
      public static final class Companion {
         private Companion() {
         }

         @NotNull
         public final DataPointCacheManagerImpl.State getInitial() {
            return new DataPointCacheManagerImpl.State(SetsKt.emptySet(), false, MainUseCase.START_CENTER);
         }

         public Companion(DefaultConstructorMarker $constructor_marker) {
            this();
         }
      }
   }

   @DebugMetadata(
      f = "DataPointCacheManagerImpl.kt",
      l = 74,
      i = 0,
      s = "L$0",
      n = "this",
      m = "triggerDataPointCaching",
      c = "com.bosch.ebike.diagnostic.adapter.bes3.bike.DataPointCacheManagerImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class triggerDataPointCaching$1 extends ContinuationImpl {
      Object L$0;
      Object result;
      final DataPointCacheManagerImpl this$0;
      int label;

      triggerDataPointCaching$1(DataPointCacheManagerImpl this$0, Continuation<? super DataPointCacheManagerImpl.triggerDataPointCaching$1> $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return DataPointCacheManagerImpl.access$triggerDataPointCaching(this.this$0, this);
      }
   }

   @DebugMetadata(
      f = "DataPointCacheManagerImpl.kt",
      l = 72,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.adapter.bes3.bike.DataPointCacheManagerImpl$triggerDataPointCaching$jobs$1$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u001a\u0012\u0002\b\u0003\u0012\u0002\b\u0003 \u0002*\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u00010\u0001*\u00020\u0003H\u008a@",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/bikestate/BikeStateImpl;",
            "kotlin.jvm.PlatformType",
            "Lkotlinx/coroutines/CoroutineScope;"
      }
   )
   static final class triggerDataPointCaching$jobs$1$1
      extends SuspendLambda
      implements Function2<CoroutineScope, Continuation<? super BikeStateImpl<?, ?>>, Object> {
      int label;
      final BikeStateImpl<?, ?> $dp;

      triggerDataPointCaching$jobs$1$1(BikeStateImpl<?, ?> $dp, Continuation<? super DataPointCacheManagerImpl.triggerDataPointCaching$jobs$1$1> $completion) {
         super(2, $completion);
         this.$dp = $dp;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         Object var10000;
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               BikeState var3 = this.$dp;
               Continuation var10002 = this;
               this.label = 1;
               var10000 = DefaultImpls.forceUpdate$default(var3, false, var10002, 1, null);
               if (var10000 == var2) {
                  return var2;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               var10000 = $result;
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return ((Either)var10000).mapRight(DataPointCacheManagerImpl.triggerDataPointCaching$jobs$1$1::invokeSuspend$lambda$0).orElse(null);
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return new DataPointCacheManagerImpl.triggerDataPointCaching$jobs$1$1(this.$dp, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super BikeStateImpl<?, ?>> p2) {
         return ((DataPointCacheManagerImpl.triggerDataPointCaching$jobs$1$1)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      private static final BikeStateImpl invokeSuspend$lambda$0(BikeStateImpl $dp, Object it) {
         return $dp;
      }
   }
}
