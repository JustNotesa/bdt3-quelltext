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
   d1 = "\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002JE\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0005\u001a\u00028\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0001\u00a2\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f2\u0006\u0010\u0005\u001a\u00028\u0000H\u0016\u00a2\u0006\u0002\u0010\u0010\u00f8\u0001\u0002\u0082\u0002\u0011\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b\u0019\n\u0004\b!0\u0001\u00a8\u0006\u0011\u00c0\u0006\u0001",
   d2 = {
         "Lcom/bosch/ebike/messagebus/WritableDataPoint;",
         "T",
         "Lcom/bosch/ebike/messagebus/DataPoint;",
         "write",
         "Lcom/bosch/ebike/messagebus/gateway/Result;",
         "value",
         "timeout",
         "Lkotlin/time/Duration;",
         "maxAttempts",
         "",
         "retryOnTimeout",
         "",
         "write-WPwdCS8",
         "(Ljava/lang/Object;JIZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "writeFuture",
         "Ljava/util/concurrent/CompletableFuture;",
         "(Ljava/lang/Object;)Ljava/util/concurrent/CompletableFuture;",
         "MessageBus"
   }
)
public interface WritableDataPoint<T> extends DataPoint<T> {
   @Nullable
   default Object write$WPwdCS8(T value, long timeout, int maxAttempts, boolean retryOnTimeout, @NotNull Continuation<? super Result<T>> $completion) {
      return write$WPwdCS8$suspendImpl(this, (T)value, timeout, maxAttempts, retryOnTimeout, $completion);
   }

   // Statische Methode: eigene Typvariable (Interfaces dürfen die eigene Typvariable nicht
   // in statischen Methoden verwenden); Erasure bleibt (WritableDataPoint, Object, long, int, boolean, Continuation).
   static <T> Object write$WPwdCS8$suspendImpl(
      WritableDataPoint<T> $this, T value, long timeout, int maxAttempts, boolean retryOnTimeout, Continuation<? super Result<T>> $completion
   ) {
      return $this.getAppGateway().sendWriteRequest$WPi__2c$MessageBus($this, value, timeout, maxAttempts, retryOnTimeout, $completion);
   }

   static Object write$WPwdCS8$default(WritableDataPoint var0, Object var1, long var2, int var4, boolean var5, Continuation var6, int var7, Object var8) {
      if (var8 != null) {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: write-WPwdCS8");
      }

      if ((var7 & 2) != 0) {
         var2 = AppGatewayKt.getDEFAULT_TIMEOUT();
      }

      if ((var7 & 4) != 0) {
         var4 = 3;
      }

      if ((var7 & 8) != 0) {
         var5 = false;
      }

      return var0.write$WPwdCS8(var1, var2, var4, var5, var6);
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
   default CompletableFuture<T> writeFuture(T value) throws ExecutionException {
      return KotlinBruecke.FutureKt_future$default(
         this.getAppGateway().getScope$MessageBus(), null, null, new WritableDataPoint.writeFuture$1(this, value, null), 3, null
      );
   }

   @DebugMetadata(f = "DataPoint.kt", l = 87, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.bosch.ebike.messagebus.WritableDataPoint$writeFuture$1")
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "T", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   final class writeFuture$1<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super T>, Object> {
      int label;
      final WritableDataPoint<T> this$0;
      final T $value;

      writeFuture$1(WritableDataPoint $receiver, Object $value, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
         this.$value = (T)$value;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         Object var10000;
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               WritableDataPoint var4 = this.this$0;
               Object var10001 = this.$value;
               Continuation var10005 = this;
               this.label = 1;
               var10000 = WritableDataPoint.write$WPwdCS8$default(var4, var10001, 0L, 0, false, var10005, 14, null);
               if (var10000 == var3) {
                  return var3;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               var10000 = $result;
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         Result result = (Result)var10000;
         if (result instanceof Result.Success) {
            return ((Result.Success)result).getValue();
         } else if (result instanceof Result.Failure) {
            // Ungeprüfte Ausnahme (Kotlin): MessageBusException unverändert weiterwerfen.
            throw WritableDataPoint.<RuntimeException>sneakyThrow(new MessageBusException(((Result.Failure)result).getStatusCode()));
         } else {
            throw new NoWhenBranchMatchedException();
         }
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return new WritableDataPoint.writeFuture$1(this.this$0, this.$value, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super T> p2) {
         return ((WritableDataPoint.writeFuture$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }
}
