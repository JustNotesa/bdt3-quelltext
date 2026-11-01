package com.bosch.ebike.messagebus;

import com.bosch.ebike.messagebus.gateway.AppGatewayKt;
import com.bosch.ebike.messagebus.gateway.Result;
import com.bosch.ebike.messagebus.message.MessageBusException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\b\u0012\u0004\u0012\u0002H\u00020\u0003J\u001b\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u00052\u0006\u0010\u0006\u001a\u00028\u0000H\u0016\u00a2\u0006\u0002\u0010\u0007JE\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\t2\u0006\u0010\n\u001a\u00028\u00002\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0096B\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0011\u0010\u0012\u00f8\u0001\u0002\u0082\u0002\u0011\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b\u0019\n\u0004\b!0\u0001\u00a8\u0006\u0013\u00c0\u0006\u0001",
   d2 = {
         "Lcom/bosch/ebike/messagebus/CallableDataPoint;",
         "A",
         "R",
         "Lcom/bosch/ebike/messagebus/DataPoint;",
         "callFuture",
         "Ljava/util/concurrent/CompletableFuture;",
         "value",
         "(Ljava/lang/Object;)Ljava/util/concurrent/CompletableFuture;",
         "invoke",
         "Lcom/bosch/ebike/messagebus/gateway/Result;",
         "argument",
         "timeout",
         "Lkotlin/time/Duration;",
         "maxAttempts",
         "",
         "retryOnTimeout",
         "",
         "invoke-WPwdCS8",
         "(Ljava/lang/Object;JIZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "MessageBus"
   }
)
public interface CallableDataPoint<A, R> extends DataPoint<R> {
   @Nullable
   default Object invoke$WPwdCS8(A argument, long timeout, int maxAttempts, boolean retryOnTimeout, @NotNull Continuation<? super Result<R>> $completion) {
      return invoke$WPwdCS8$suspendImpl(this, (A)argument, timeout, maxAttempts, retryOnTimeout, $completion);
   }

   // Statische Methode: eigene Typvariablen (Interfaces dürfen die eigenen Typvariablen nicht
   // in statischen Methoden verwenden); Erasure bleibt (CallableDataPoint, Object, long, int, boolean, Continuation).
   static <A, R> Object invoke$WPwdCS8$suspendImpl(
      CallableDataPoint<A, R> $this, A argument, long timeout, int maxAttempts, boolean retryOnTimeout, Continuation<? super Result<R>> $completion
   ) {
      return $this.getAppGateway().sendRpcRequest$WPi__2c$MessageBus($this, argument, timeout, maxAttempts, retryOnTimeout, $completion);
   }

   static Object invoke$WPwdCS8$default(CallableDataPoint $this, Object argument, long timeout, int maxAttempts, boolean retryOnTimeout, Continuation $completion, int mask, Object marker) {
      if (marker != null) {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invoke-WPwdCS8");
      }

      if ((mask & 2) != 0) {
         timeout = AppGatewayKt.getDEFAULT_TIMEOUT();
      }

      if ((mask & 4) != 0) {
         maxAttempts = 3;
      }

      if ((mask & 8) != 0) {
         retryOnTimeout = false;
      }

      return $this.invoke$WPwdCS8(argument, timeout, maxAttempts, retryOnTimeout, $completion);
   }

   // Kotlin kennt keine geprüften Ausnahmen: die MessageBusException wird unverändert (gleicher Typ,
   // gleiche Meldung) weitergeworfen. invokeSuspend überschreibt kotlin.coroutines.jvm.internal.SuspendFunction.invokeSuspend
   // (ohne throws-Klausel), deshalb kann hier kein "throws MessageBusException" deklariert werden –
   // sneakyThrow wirft die Originalinstanz, ohne sie zu ersetzen.
   @SuppressWarnings("unchecked")
   private static <E extends Throwable> E sneakyThrow(Throwable e) throws E {
      throw (E)e;
   }

   @NotNull
   default CompletableFuture<R> callFuture(A value) throws ExecutionException {
      return KotlinBruecke.FutureKt_future$default(
         this.getAppGateway().getScope$MessageBus(), null, null, new CallableDataPoint.callFuture$1(this, value, null), 3, null
      );
   }

   @DebugMetadata(f = "DataPoint.kt", l = 178, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.bosch.ebike.messagebus.CallableDataPoint$callFuture$1")
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\b\n\u0002\b\u0003\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0001*\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "R", "A", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   final class callFuture$1<R, A> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super R>, Object> {
      int label;
      final CallableDataPoint<A, R> this$0;
      final A $value;

      callFuture$1(CallableDataPoint $receiver, Object $value, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
         this.$value = (A)$value;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         Object invokeResult;
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               CallableDataPoint dataPoint = this.this$0;
               Object argument = this.$value;
               Continuation continuation = this;
               this.label = 1;
               invokeResult = CallableDataPoint.invoke$WPwdCS8$default(dataPoint, argument, 0L, 0, false, continuation, 14, null);
               if (invokeResult == coroutineSuspended) {
                  return coroutineSuspended;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               invokeResult = $result;
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         Result result = (Result)invokeResult;
         if (result instanceof Result.Success) {
            return ((Result.Success)result).getValue();
         } else if (result instanceof Result.Failure) {
            // Ungeprüfte Ausnahme (Kotlin): MessageBusException unverändert weiterwerfen.
            throw CallableDataPoint.<RuntimeException>sneakyThrow(new MessageBusException(((Result.Failure)result).getStatusCode()));
         } else {
            throw new NoWhenBranchMatchedException();
         }
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return new CallableDataPoint.callFuture$1(this.this$0, this.$value, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super R> p2) {
         return ((CallableDataPoint.callFuture$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }
}
