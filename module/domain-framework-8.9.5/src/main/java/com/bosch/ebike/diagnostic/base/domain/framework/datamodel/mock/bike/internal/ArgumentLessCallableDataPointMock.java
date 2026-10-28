package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.mock.bike.internal;

import com.bosch.ebike.messagebus.ArgumentLessCallableDataPoint;
import com.bosch.ebike.messagebus.constants.ResponseMessageStatusCode;
import com.bosch.ebike.messagebus.gateway.AppGateway;
import com.bosch.ebike.messagebus.gateway.Result;
import com.bosch.ebike.messagebus.gateway.Result.Failure;
import com.bosch.ebike.messagebus.gateway.Result.Success;
import com.bosch.ebike.messagebus.internal.Address;
import java.time.Duration;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.future.FutureKt;
import kotlinx.coroutines.time.TimeKt;
import org.apache.commons.lang3.reflect.FieldUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0004B\u0015\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0002\u0010\tJ\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH\u0016J/\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0096B\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0018\u001a\u00020\u00032\u0012\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000f0\u001aR\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u0082\u0002\u000b\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b\u0019\u00a8\u0006\u001b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/mock/bike/internal/ArgumentLessCallableDataPointMock;",
         "R",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/mock/bike/internal/CallableDataPointMock;",
         "",
         "Lcom/bosch/ebike/messagebus/ArgumentLessCallableDataPoint;",
         "appGateway",
         "Lcom/bosch/ebike/messagebus/gateway/AppGateway;",
         "address",
         "Lcom/bosch/ebike/messagebus/internal/Address;",
         "(Lcom/bosch/ebike/messagebus/gateway/AppGateway;Lcom/bosch/ebike/messagebus/internal/Address;)V",
         "getAddress",
         "()Lcom/bosch/ebike/messagebus/internal/Address;",
         "getAppGateway",
         "()Lcom/bosch/ebike/messagebus/gateway/AppGateway;",
         "callFuture",
         "Ljava/util/concurrent/CompletableFuture;",
         "invoke",
         "Lcom/bosch/ebike/messagebus/gateway/Result;",
         "timeout",
         "Lkotlin/time/Duration;",
         "maxAttempts",
         "",
         "invoke-KLykuaI",
         "(JILkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "setFutureCallback",
         "it",
         "Lkotlin/Function0;",
         "domain-framework"
   }
)
public class ArgumentLessCallableDataPointMock<R> extends CallableDataPointMock<Unit, R> implements ArgumentLessCallableDataPoint<R> {
   @NotNull
   private final AppGateway appGateway;
   @NotNull
   private final Address address;

   public ArgumentLessCallableDataPointMock(@NotNull AppGateway appGateway, @NotNull Address address) {
      super(appGateway, address);
      Intrinsics.checkNotNullParameter(appGateway, "appGateway");
      Intrinsics.checkNotNullParameter(address, "address");
      this.appGateway = appGateway;
      this.address = address;
   }

   @NotNull
   @Override
   public AppGateway getAppGateway() {
      return this.appGateway;
   }

   @NotNull
   @Override
   public Address getAddress() {
      return this.address;
   }

   public final void setFutureCallback(@NotNull Function0<? extends CompletableFuture<R>> it) {
      Intrinsics.checkNotNullParameter(it, "it");
      this.setFutureCallback((Function1<? super Unit, ? extends CompletableFuture<R>>)(new ArgumentLessCallableDataPointMock.setFutureCallback$1<>(it)));
   }

   @NotNull
   @Override
   public CompletableFuture<R> callFuture() {
      Function1 var10000 = this.getFutureCallback();
      if (var10000 != null) {
         Function1 it = var10000;
         int $i$a$$let$ArgumentLessCallableDataPointMock$callFuture$1 = 0;
         CompletableFuture var6 = (CompletableFuture)it.invoke(Unit.INSTANCE);
         if (var6 != null) {
            return var6;
         }
      }

      CompletableFuture var1 = new CompletableFuture();
      CompletableFuture f = var1;
      int $i$a$$also$ArgumentLessCallableDataPointMock$callFuture$2 = 0;
      this.getPendingFutures().add(new ArgumentLessCallableDataPointMock.callFuture$2$1<>(f));
      return var1;
   }

   @Nullable
   @Override
   public Object invoke$KLykuaI(long timeout, int maxAttempts, @NotNull Continuation<? super Result<R>> $completion) {
      return invoke$KLykuaI$suspendImpl(this, timeout, maxAttempts, $completion);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   static Object invoke$KLykuaI$suspendImpl(ArgumentLessCallableDataPointMock $this, long timeout, int var3, Continuation var4) {
      ArgumentLessCallableDataPointMock.invoke$1 $continuation;
      label33: {
         if (var4 instanceof ArgumentLessCallableDataPointMock.invoke$1) {
            $continuation = (ArgumentLessCallableDataPointMock.invoke$1)var4;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label33;
            }
         }

         $continuation = new ArgumentLessCallableDataPointMock.invoke$1($this, var4);
      }

      Object $result = $continuation.result;
      Object var13 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object var10000;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);

            try {
               long var6 = timeout;
               int var8 = KotlinBruecke.Duration_getNanosecondsComponent$impl(var6);
               long var9 = KotlinBruecke.Duration_getInWholeSeconds$impl(var6);
               var10000 = Duration.ofSeconds(var9, var8);
               Intrinsics.checkNotNullExpressionValue(var10000, "toJavaDuration-LRDsOJo");
               Function2 var10001 = new ArgumentLessCallableDataPointMock.invoke$result$1($this, null);
               $continuation.label = 1;
               var10000 = TimeKt.withTimeout((Duration)var10000, var10001, $continuation);
            } catch (TimeoutCancellationException var16) {
               return new Failure(ResponseMessageStatusCode.TIMEOUT);
            }

            if (var10000 == var13) {
               return var13;
            }
            break;
         case 1:
            try {
               ResultKt.throwOnFailure($result);
               var10000 = $result;
               break;
            } catch (TimeoutCancellationException var15) {
               return new Failure(ResponseMessageStatusCode.TIMEOUT);
            }
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      try {
         Object result = var10000;
         return new Success<>(result);
      } catch (TimeoutCancellationException var14) {
         return new Failure(ResponseMessageStatusCode.TIMEOUT);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0018\u0010\u0003\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00050\u0004H\n\u00a2\u0006\u0002\b\u0006",
      d2 = {"<anonymous>", "", "R", "it", "Lkotlin/Function1;", "Ljava/util/concurrent/CompletableFuture;", "invoke"}
   )
   static final class callFuture$2$1<R> extends Lambda implements Function1 {
      final CompletableFuture<R> $f;

      callFuture$2$1(CompletableFuture $f) {
         super(1);
         this.$f = $f;
      }

      public final void invoke(@NotNull Function1<? super Unit, ? extends CompletableFuture<R>> it) {
         Intrinsics.checkNotNullParameter(it, "it");
         ((CompletableFuture)it.invoke(Unit.INSTANCE)).thenAccept(x$0 -> ArgumentLessCallableDataPointMock.callFuture$2$1.invoke$lambda$0(this.$f, x$0));
      }

      private static final void invoke$lambda$0(CompletableFuture $f, Object r) {
         Intrinsics.checkNotNullParameter($f, "$f");
         $f.complete(r);
      }

      // Brückenmethode wie im Kotlin-Bytecode (FunctionN roh implementiert)
      public Object invoke(Object p1) {
         this.invoke((Function1)p1);
         return Unit.INSTANCE;
      }
   }

   @DebugMetadata(
      f = "ArgumentLessCallableDataPointMock.kt",
      l = 46,
      i = {},
      s = {},
      n = {},
      m = "invoke-KLykuaI$suspendImpl",
      c = "com.bosch.ebike.diagnostic.base.domain.framework.datamodel.mock.bike.internal.ArgumentLessCallableDataPointMock"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class invoke$1<R> extends ContinuationImpl {
      Object result;
      final ArgumentLessCallableDataPointMock<R> this$0;
      int label;

      invoke$1(ArgumentLessCallableDataPointMock this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return ArgumentLessCallableDataPointMock.invoke$KLykuaI$suspendImpl(this.this$0, 0L, 0, this);
      }
   }

   @DebugMetadata(
      f = "ArgumentLessCallableDataPointMock.kt",
      l = 50,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.base.domain.framework.datamodel.mock.bike.internal.ArgumentLessCallableDataPointMock$invoke$result$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\b\n\u0002\b\u0003\n\u0002\u0018\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u0001H\u0001H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "R", "kotlin.jvm.PlatformType", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class invoke$result$1<R> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super R>, Object> {
      int label;
      final ArgumentLessCallableDataPointMock<R> this$0;

      invoke$result$1(ArgumentLessCallableDataPointMock $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object var7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         Object var10000;
         switch (this.label) {
            case 0: {
               ResultKt.throwOnFailure($result);
               // Kotlin kennt keine geprüften Ausnahmen: unverändert weiterwerfen (sneakyThrow)
               try {
                  var10000 = FieldUtils.readField(this.this$0.getAppGateway(), "scope", true);
               } catch (IllegalAccessException e) {
                  throw sneakyThrow(e);
               }
               Intrinsics.checkNotNull(var10000, "null cannot be cast to non-null type kotlinx.coroutines.CoroutineScope");
               CoroutineScope scope = (CoroutineScope)var10000;
               ArgumentLessCallableDataPointMock var4 = this.this$0;
               int $i$a$$run$ArgumentLessCallableDataPointMock$invoke$result$1$1 = 0;
               CompletableFuture future = var4.callFuture();
               var10000 = future;
               this.label = 1;
               var10000 = FutureKt.await((CompletionStage)var10000, this);
               if (var10000 == var7) {
                  return var7;
               }
               break;
            }
            case 1: {
               int $i$a$$run$ArgumentLessCallableDataPointMock$invoke$result$1$1 = 0;
               ResultKt.throwOnFailure($result);
               var10000 = $result;
               break;
            }
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return var10000;
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return new ArgumentLessCallableDataPointMock.invoke$result$1(this.this$0, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super R> p2) {
         return ((ArgumentLessCallableDataPointMock.invoke$result$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\n\u00a2\u0006\u0004\b\u0005\u0010\u0006",
      d2 = {"<anonymous>", "Ljava/util/concurrent/CompletableFuture;", "R", "it", "", "invoke", "(Lkotlin/Unit;)Ljava/util/concurrent/CompletableFuture;"}
   )
   static final class setFutureCallback$1<R> extends Lambda<CompletableFuture<R>> implements Function1<Unit, CompletableFuture<R>> {
      final Function0<CompletableFuture<R>> $it;

      setFutureCallback$1(Function0 $it) {
         super(1);
         this.$it = $it;
      }

      @NotNull
      public final CompletableFuture<R> invoke(@NotNull Unit it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return this.$it.invoke();
      }
   }

   @SuppressWarnings("unchecked")
   private static <E extends Throwable> E sneakyThrow(Throwable e) throws E {
      throw (E)e;
   }
}
