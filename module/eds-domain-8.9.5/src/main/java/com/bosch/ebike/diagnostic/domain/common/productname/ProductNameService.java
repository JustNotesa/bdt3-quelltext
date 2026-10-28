package com.bosch.ebike.diagnostic.domain.common.productname;

import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.common.service.IService;
import java.util.concurrent.ConcurrentMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000 \r*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\rJ\u0015\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00028\u0000H&\u00a2\u0006\u0002\u0010\u0006J\u001b\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\u0006\u0010\u0005\u001a\u00028\u0000H&\u00a2\u0006\u0002\u0010\tJ\u001b\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b2\u0006\u0010\u0005\u001a\u00028\u0000H&\u00a2\u0006\u0002\u0010\f\u00a8\u0006\u000e",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/common/productname/ProductNameService;",
         "T",
         "Lcom/bosch/ebike/diagnostic/common/service/IService;",
         "getProductNameNow",
         "Lcom/bosch/ebike/diagnostic/domain/common/productname/ProductName;",
         "comp",
         "(Ljava/lang/Object;)Lcom/bosch/ebike/diagnostic/domain/common/productname/ProductName;",
         "latestKnownProductName",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "(Ljava/lang/Object;)Lkotlinx/coroutines/flow/StateFlow;",
         "productNames",
         "Lkotlinx/coroutines/flow/Flow;",
         "(Ljava/lang/Object;)Lkotlinx/coroutines/flow/Flow;",
         "Companion",
         "eds-domain"
   }
)
public interface ProductNameService<T> extends IService {
   @NotNull
   ProductNameService.Companion Companion = ProductNameService.Companion.$$INSTANCE;

   @NotNull
   Flow<ProductName> productNames(T var1);

   @NotNull
   ProductName getProductNameNow(T var1);

   @NotNull
   StateFlow<ProductName> latestKnownProductName(T var1);

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002Je\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\"\u0004\b\u0001\u0010\u0006*\b\u0012\u0004\u0012\u0002H\u00060\u00072\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u0002H\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\t2\u0006\u0010\n\u001a\u00020\u000b2\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r2\u0006\u0010\u000f\u001a\u0002H\u00062\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u00a2\u0006\u0002\u0010\u0012\u00a8\u0006\u0013",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/domain/common/productname/ProductNameService$Companion;",
            "",
            "()V",
            "latestKnownProductNameDefaultImpl",
            "Lkotlinx/coroutines/flow/StateFlow;",
            "Lcom/bosch/ebike/diagnostic/domain/common/productname/ProductName;",
            "T",
            "Lcom/bosch/ebike/diagnostic/domain/common/productname/ProductNameService;",
            "latestKnownProductNameStorage",
            "Ljava/util/concurrent/ConcurrentMap;",
            "scope",
            "Lkotlinx/coroutines/CoroutineScope;",
            "serialNumber",
            "Lkotlinx/coroutines/flow/Flow;",
            "",
            "comp",
            "context",
            "Lkotlin/coroutines/CoroutineContext;",
            "(Lcom/bosch/ebike/diagnostic/domain/common/productname/ProductNameService;Ljava/util/concurrent/ConcurrentMap;Lkotlinx/coroutines/CoroutineScope;Lkotlinx/coroutines/flow/Flow;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)Lkotlinx/coroutines/flow/StateFlow;",
            "eds-domain"
      }
   )
   final class Companion {
      static final ProductNameService.Companion $$INSTANCE = new ProductNameService.Companion();

      private Companion() {
      }

      @NotNull
      public final <T> StateFlow<ProductName> latestKnownProductNameDefaultImpl(
         @NotNull ProductNameService<T> $this$latestKnownProductNameDefaultImpl,
         @NotNull ConcurrentMap<T, StateFlow<ProductName>> latestKnownProductNameStorage,
         @NotNull CoroutineScope scope,
         @NotNull Flow<String> serialNumber,
         T comp,
         @NotNull CoroutineContext context
      ) {
         Intrinsics.checkNotNullParameter($this$latestKnownProductNameDefaultImpl, "<this>");
         Intrinsics.checkNotNullParameter(latestKnownProductNameStorage, "latestKnownProductNameStorage");
         Intrinsics.checkNotNullParameter(scope, "scope");
         Intrinsics.checkNotNullParameter(serialNumber, "serialNumber");
         Intrinsics.checkNotNullParameter(context, "context");
         ConcurrentMap $this$getOrPut$iv = latestKnownProductNameStorage;
         int $i$f$getOrPut = 0;
         Object var10000 = $this$getOrPut$iv.get(comp);
         if (var10000 == null) {
            int $i$a$$getOrPut$ProductNameService$Companion$latestKnownProductNameDefaultImpl$1 = 0;
            MutableStateFlow result = AbstractService.Companion.state(ProductName.UnknownName.INSTANCE);
            Flow $this$flatMapLatest$iv = FlowKt.distinctUntilChanged(FlowKt.filterNotNull(serialNumber));
            int $i$f$flatMapLatest = 0;
            Flow transformedFlow = FlowKt.transformLatest(
               $this$flatMapLatest$iv,
               new ProductNameService$Companion$latestKnownProductNameDefaultImpl$lambda$2$$inlined$flatMapLatest$1(
                  null, $this$latestKnownProductNameDefaultImpl, comp
               )
            );
            KotlinBruecke.BuildersKt_launch$default(
               scope, context, null, new ProductNameService.Companion.latestKnownProductNameDefaultImpl$1$1(transformedFlow, result, null), 2, null
            );
            Object default$iv = result;
            int $i$a$$let$MapsKt__MapsJVMKt$getOrPut$1$iv = 0;
            var10000 = $this$getOrPut$iv.putIfAbsent(comp, default$iv);
            if (var10000 == null) {
               var10000 = default$iv;
            }
         }

         return (StateFlow<ProductName>)var10000;
      }

      public static StateFlow latestKnownProductNameDefaultImpl$default(
         ProductNameService.Companion var0,
         ProductNameService var1,
         ConcurrentMap var2,
         CoroutineScope var3,
         Flow var4,
         Object var5,
         CoroutineContext var6,
         int var7,
         Object var8
      ) {
         if ((var7 & 16) != 0) {
            var6 = EmptyCoroutineContext.INSTANCE;
         }

         return var0.latestKnownProductNameDefaultImpl(var1, var2, var3, var4, var5, var6);
      }

      @DebugMetadata(
         f = "ProductNameService.kt",
         l = 76,
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.domain.common.productname.ProductNameService$Companion$latestKnownProductNameDefaultImpl$1$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0002*\u00020\u0003H\u008a@",
         d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/CoroutineScope;"}
      )
      static final class latestKnownProductNameDefaultImpl$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
         int label;
         final Flow<ProductName> $transformedFlow;
         final MutableStateFlow<ProductName> $result;

         latestKnownProductNameDefaultImpl$1$1(
            Flow<? extends ProductName> $transformedFlow,
            MutableStateFlow<ProductName> $result,
            Continuation<? super ProductNameService.Companion.latestKnownProductNameDefaultImpl$1$1> $completion
         ) {
            super(2, $completion);
            this.$transformedFlow = $transformedFlow;
            this.$result = $result;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  Flow var10000 = this.$transformedFlow;
                  FlowCollector var10001 = new ProductNameService.Companion.latestKnownProductNameDefaultImpl$1$1.$1(this.$result);
                  Continuation var10002 = this;
                  this.label = 1;
                  if (var10000.collect(var10001, var10002) == var2) {
                     return var2;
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
            return new ProductNameService.Companion.latestKnownProductNameDefaultImpl$1$1(this.$transformedFlow, this.$result, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((ProductNameService.Companion.latestKnownProductNameDefaultImpl$1$1)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 3,
            xi = 48,
            d1 = "\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@\u00a2\u0006\u0004\b\u0005\u0010\u0006",
            d2 = {
                  "<anonymous>",
                  "",
                  "T",
                  "it",
                  "Lcom/bosch/ebike/diagnostic/domain/common/productname/ProductName;",
                  "emit",
                  "(Lcom/bosch/ebike/diagnostic/domain/common/productname/ProductName;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"
            }
         )
         static final class $1<T> implements FlowCollector {
            final MutableStateFlow<ProductName> $result;

            $1(MutableStateFlow<ProductName> $result) {
               this.$result = $result;
            }

            @Nullable
            public final Object emit(@NotNull ProductName it, @NotNull Continuation<? super Unit> $completion) {
               this.$result.setValue(it);
               return Unit.INSTANCE;
            }
         }
      }
   }
}
