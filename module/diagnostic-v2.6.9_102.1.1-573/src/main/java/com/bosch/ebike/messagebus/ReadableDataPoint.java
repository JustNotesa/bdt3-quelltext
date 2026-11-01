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
   d1 = "\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002J3\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0001\u00a2\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0016\u00f8\u0001\u0002\u0082\u0002\u0011\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b\u0019\n\u0004\b!0\u0001\u00a8\u0006\r\u00c0\u0006\u0001",
   d2 = {
         "Lcom/bosch/ebike/messagebus/ReadableDataPoint;",
         "T",
         "Lcom/bosch/ebike/messagebus/DataPoint;",
         "read",
         "Lcom/bosch/ebike/messagebus/gateway/Result;",
         "timeout",
         "Lkotlin/time/Duration;",
         "maxAttempts",
         "",
         "read-KLykuaI",
         "(JILkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "readFuture",
         "Ljava/util/concurrent/CompletableFuture;",
         "MessageBus"
   }
)
public interface ReadableDataPoint<T> extends DataPoint<T> {
   @Nullable
   default Object read$KLykuaI(long timeout, int maxAttempts, @NotNull Continuation<? super Result<T>> $completion) {
      return read$KLykuaI$suspendImpl(this, timeout, maxAttempts, $completion);
   }

   // Statische Methode: eigene Typvariable (Interfaces dürfen die eigene Typvariable nicht
   // in statischen Methoden verwenden); Erasure bleibt (ReadableDataPoint, long, int, Continuation).
   static <T> Object read$KLykuaI$suspendImpl(ReadableDataPoint<T> $this, long timeout, int maxAttempts, Continuation<? super Result<T>> $completion) {
      return $this.getAppGateway().sendReadRequest$dWUq8MI$MessageBus($this, timeout, maxAttempts, $completion);
   }

   static Object read$KLykuaI$default(ReadableDataPoint $this, long timeout, int maxAttempts, Continuation $completion, int mask, Object marker) {
      if (marker != null) {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: read-KLykuaI");
      }

      if ((mask & 1) != 0) {
         timeout = AppGatewayKt.getDEFAULT_TIMEOUT();
      }

      if ((mask & 2) != 0) {
         maxAttempts = 3;
      }

      return $this.read$KLykuaI(timeout, maxAttempts, $completion);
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
   default CompletableFuture<T> readFuture() throws ExecutionException {
      return KotlinBruecke.FutureKt_future$default(
         this.getAppGateway().getScope$MessageBus(), null, null, new ReadableDataPoint.readFuture$1(this, null), 3, null
      );
   }

   @DebugMetadata(f = "DataPoint.kt", l = 48, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.bosch.ebike.messagebus.ReadableDataPoint$readFuture$1")
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "T", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   final class readFuture$1<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super T>, Object> {
      int label;
      final ReadableDataPoint<T> this$0;

      readFuture$1(ReadableDataPoint $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         Object readResult;
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               ReadableDataPoint dataPoint = this.this$0;
               Continuation continuation = this;
               this.label = 1;
               readResult = ReadableDataPoint.read$KLykuaI$default(dataPoint, 0L, 0, continuation, 3, null);
               if (readResult == coroutineSuspended) {
                  return coroutineSuspended;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               readResult = $result;
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         Result result = (Result)readResult;
         if (result instanceof Result.Success) {
            return ((Result.Success)result).getValue();
         } else if (result instanceof Result.Failure) {
            // Ungeprüfte Ausnahme (Kotlin): MessageBusException unverändert weiterwerfen.
            throw ReadableDataPoint.<RuntimeException>sneakyThrow(new MessageBusException(((Result.Failure)result).getStatusCode()));
         } else {
            throw new NoWhenBranchMatchedException();
         }
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return new ReadableDataPoint.readFuture$1(this.this$0, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super T> p2) {
         return ((ReadableDataPoint.readFuture$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }
}
