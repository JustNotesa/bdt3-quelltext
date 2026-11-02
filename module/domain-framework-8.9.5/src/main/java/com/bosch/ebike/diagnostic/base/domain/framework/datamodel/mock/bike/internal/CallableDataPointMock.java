package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.mock.bike.internal;

import com.bosch.ebike.messagebus.CallableDataPoint;
import com.bosch.ebike.messagebus.constants.ResponseMessageStatusCode;
import com.bosch.ebike.messagebus.gateway.AppGateway;
import com.bosch.ebike.messagebus.gateway.Result;
import com.bosch.ebike.messagebus.gateway.Result.Failure;
import com.bosch.ebike.messagebus.gateway.Result.Success;
import com.bosch.ebike.messagebus.internal.Address;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.BuildersKt;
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
   d1 = "\u0000V\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0003B\u0015\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u001b\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00010\u000f2\u0006\u0010\r\u001a\u00028\u0000H\u0016\u00a2\u0006\u0002\u0010\u001bJ\"\u0010\u001c\u001a\u00020\u00172\u0018\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000f0\u000eH\u0002J?\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00010\u001f2\u0006\u0010 \u001a\u00028\u00002\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0096B\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0001\u00a2\u0006\u0004\b'\u0010(J\b\u0010)\u001a\u00020*H\u0016R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fRL\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000f\u0018\u00010\u000e2\u001a\u0010\r\u001a\u0016\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000f\u0018\u00010\u000e@FX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R5\u0010\u0015\u001a&\u0012\"\u0012 \u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000f0\u000e\u0012\u0004\u0012\u00020\u00170\u000e0\u0016\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019\u0082\u0002\u000b\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b\u0019\u00a8\u0006+",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/mock/bike/internal/CallableDataPointMock;",
         "A",
         "R",
         "Lcom/bosch/ebike/messagebus/CallableDataPoint;",
         "appGateway",
         "Lcom/bosch/ebike/messagebus/gateway/AppGateway;",
         "address",
         "Lcom/bosch/ebike/messagebus/internal/Address;",
         "(Lcom/bosch/ebike/messagebus/gateway/AppGateway;Lcom/bosch/ebike/messagebus/internal/Address;)V",
         "getAddress",
         "()Lcom/bosch/ebike/messagebus/internal/Address;",
         "getAppGateway",
         "()Lcom/bosch/ebike/messagebus/gateway/AppGateway;",
         "value",
         "Lkotlin/Function1;",
         "Ljava/util/concurrent/CompletableFuture;",
         "futureCallback",
         "getFutureCallback",
         "()Lkotlin/jvm/functions/Function1;",
         "setFutureCallback",
         "(Lkotlin/jvm/functions/Function1;)V",
         "pendingFutures",
         "",
         "",
         "getPendingFutures",
         "()Ljava/util/List;",
         "callFuture",
         "(Ljava/lang/Object;)Ljava/util/concurrent/CompletableFuture;",
         "completePendingFutures",
         "cb",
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
         "toString",
         "",
         "domain-framework"
   }
)
public class CallableDataPointMock<A, R> implements CallableDataPoint<A, R> {
   @NotNull
   private final AppGateway appGateway;
   @NotNull
   private final Address address;
   @NotNull
   private final List<Function1<Function1<? super A, ? extends CompletableFuture<R>>, Unit>> pendingFutures;
   @Nullable
   private Function1<? super A, ? extends CompletableFuture<R>> futureCallback;

   public CallableDataPointMock(@NotNull AppGateway appGateway, @NotNull Address address) {
      super();
      Intrinsics.checkNotNullParameter(appGateway, "appGateway");
      Intrinsics.checkNotNullParameter(address, "address");
      this.appGateway = appGateway;
      this.address = address;
      this.pendingFutures = new ArrayList<>();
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

   @NotNull
   public final List<Function1<Function1<? super A, ? extends CompletableFuture<R>>, Unit>> getPendingFutures() {
      return this.pendingFutures;
   }

   @Nullable
   public final Function1<A, CompletableFuture<R>> getFutureCallback() {
      return (Function1<A, CompletableFuture<R>>)this.futureCallback;
   }

   public final void setFutureCallback(@Nullable Function1<? super A, ? extends CompletableFuture<R>> value) {
      this.futureCallback = value;
      if (value != null) {
         this.completePendingFutures(value);
      }
   }

   private final void completePendingFutures(Function1<? super A, ? extends CompletableFuture<R>> cb) {
      Iterable $this$forEach$iv = this.pendingFutures;

      for (Object element$iv : $this$forEach$iv) {
         Function1 it = (Function1)element$iv;
         it.invoke(cb);
      }

      this.pendingFutures.clear();
   }

   @NotNull
   @Override
   public CompletableFuture<R> callFuture(A value) {
      if (this.futureCallback != null) {
         Function1 it = this.futureCallback;
         CompletableFuture callbackFuture = (CompletableFuture)it.invoke(value);
         if (callbackFuture != null) {
            return callbackFuture;
         }
      }

      CompletableFuture pendingFuture = new CompletableFuture();
      CompletableFuture f = pendingFuture;
      this.pendingFutures.add(new CallableDataPointMock.callFuture$2$1<>(value, f));
      return pendingFuture;
   }

   @Nullable
   @Override
   public Object invoke$WPwdCS8(A argument, long timeout, int maxAttempts, boolean retryOnTimeout, @NotNull Continuation<? super Result<R>> $completion) {
      return invoke$WPwdCS8$suspendImpl(this, argument, timeout, maxAttempts, retryOnTimeout, $completion);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   static Object invoke$WPwdCS8$suspendImpl(CallableDataPointMock $this, Object argument, long timeout, int maxAttempts, boolean retryOnTimeout, Continuation $completion) {
      CallableDataPointMock.invoke$1 $continuation;
      label33: {
         if ($completion instanceof CallableDataPointMock.invoke$1) {
            $continuation = (CallableDataPointMock.invoke$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label33;
            }
         }

         $continuation = new CallableDataPointMock.invoke$1($this, $completion);
      }

      Object $result = $continuation.result;
      Object suspendedResult = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object value;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);

            try {
               // Kotlin kennt keine geprüften Ausnahmen: unverändert weiterwerfen (sneakyThrow)
               try {
                  value = FieldUtils.readField($this.getAppGateway(), "scope", true);
               } catch (IllegalAccessException e) {
                  throw sneakyThrow(e);
               }
               Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlinx.coroutines.CoroutineScope");
               CoroutineScope scope = (CoroutineScope)value;
               value = scope.getCoroutineContext();
               Function2 block = new CallableDataPointMock.invoke$result$1(timeout, $this, argument, null);
               $continuation.label = 1;
               value = BuildersKt.withContext((CoroutineContext)value, block, $continuation);
            } catch (TimeoutCancellationException timeoutException) {
               return new Failure(ResponseMessageStatusCode.TIMEOUT);
            }

            if (value == suspendedResult) {
               return suspendedResult;
            }
            break;
         case 1:
            try {
               ResultKt.throwOnFailure($result);
               value = $result;
               break;
            } catch (TimeoutCancellationException timeoutException) {
               return new Failure(ResponseMessageStatusCode.TIMEOUT);
            }
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      try {
         Object result = value;
         return new Success<>(result);
      } catch (TimeoutCancellationException timeoutException) {
         return new Failure(ResponseMessageStatusCode.TIMEOUT);
      }
   }

   @NotNull
   @Override
   public String toString() {
      int addressAsInt = this.getAddress().build$Mh2AYeg() & '\uffff';
      return "CallableDataPointMock(address=0x" + Integer.toHexString(addressAsInt) + "/" + addressAsInt + ")";
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u00060\u0005H\n\u00a2\u0006\u0002\b\u0007",
      d2 = {"<anonymous>", "", "A", "R", "it", "Lkotlin/Function1;", "Ljava/util/concurrent/CompletableFuture;", "invoke"}
   )
   static final class callFuture$2$1<A, R> extends Lambda implements Function1 {
      final A $value;
      final CompletableFuture<R> $f;

      callFuture$2$1(Object $value, CompletableFuture $f) {
         super(1);
         this.$value = (A)$value;
         this.$f = $f;
      }

      public final void invoke(@NotNull Function1<? super A, ? extends CompletableFuture<R>> it) {
         Intrinsics.checkNotNullParameter(it, "it");
         ((CompletableFuture)it.invoke(this.$value)).thenAccept(x$0 -> CallableDataPointMock.callFuture$2$1.invoke$lambda$0(this.$f, x$0));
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
      f = "CallableDataPointMock.kt",
      l = 59,
      i = {},
      s = {},
      n = {},
      m = "invoke-WPwdCS8$suspendImpl",
      c = "com.bosch.ebike.diagnostic.base.domain.framework.datamodel.mock.bike.internal.CallableDataPointMock"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class invoke$1<A, R> extends ContinuationImpl {
      Object result;
      final CallableDataPointMock<A, R> this$0;
      int label;

      invoke$1(CallableDataPointMock this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return CallableDataPointMock.invoke$WPwdCS8$suspendImpl(this.this$0, null, 0L, 0, false, this);
      }
   }

   @DebugMetadata(
      f = "CallableDataPointMock.kt",
      l = 60,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.base.domain.framework.datamodel.mock.bike.internal.CallableDataPointMock$invoke$result$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\b\n\u0002\b\u0004\n\u0002\u0018\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u0001H\u0001H\u0001\"\u0004\b\u0000\u0010\u0003\"\u0004\b\u0001\u0010\u0001*\u00020\u0004H\u008a@",
      d2 = {"<anonymous>", "R", "kotlin.jvm.PlatformType", "A", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class invoke$result$1<R, A> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super R>, Object> {
      int label;
      final long $timeout;
      final CallableDataPointMock<A, R> this$0;
      final A $argument;

      invoke$result$1(long $timeout, CallableDataPointMock $receiver, Object $argument, Continuation $completion) {
         super(2, $completion);
         this.$timeout = $timeout;
         this.this$0 = $receiver;
         this.$argument = (A)$argument;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspendedResult = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         Object value;
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               long timeoutMillis = this.$timeout;
               int nanoseconds = KotlinBruecke.Duration_getNanosecondsComponent$impl(timeoutMillis);
               long wholeSeconds = KotlinBruecke.Duration_getInWholeSeconds$impl(timeoutMillis);
               value = Duration.ofSeconds(wholeSeconds, nanoseconds);
               Intrinsics.checkNotNullExpressionValue(value, "toJavaDuration-LRDsOJo");
               Function2 block = new CallableDataPointMock.invoke$result$1.$1(this.this$0, this.$argument, null);
               Continuation continuation = this;
               this.label = 1;
               value = TimeKt.withTimeout((Duration)value, block, continuation);
               if (value == suspendedResult) {
                  return suspendedResult;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               value = $result;
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return value;
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return new CallableDataPointMock.invoke$result$1(this.$timeout, this.this$0, this.$argument, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super R> p2) {
         return ((CallableDataPointMock.invoke$result$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "CallableDataPointMock.kt",
         l = 62,
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.base.domain.framework.datamodel.mock.bike.internal.CallableDataPointMock$invoke$result$1$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\b\n\u0002\b\u0004\n\u0002\u0018\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u0001H\u0001H\u0001\"\u0004\b\u0000\u0010\u0003\"\u0004\b\u0001\u0010\u0001*\u00020\u0004H\u008a@",
         d2 = {"<anonymous>", "R", "kotlin.jvm.PlatformType", "A", "Lkotlinx/coroutines/CoroutineScope;"}
      )
      static final class $1<R, A> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super R>, Object> {
         int label;
         final CallableDataPointMock<A, R> this$0;
         final A $argument;

         $1(CallableDataPointMock $receiver, Object $argument, Continuation $completion) {
            super(2, $completion);
            this.this$0 = $receiver;
            this.$argument = (A)$argument;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            Object suspendedResult = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            Object value;
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  CompletableFuture future = this.this$0.callFuture(this.$argument);
                  value = future;
                  Continuation continuation = this;
                  this.label = 1;
                  value = FutureKt.await((CompletionStage)value, continuation);
                  if (value == suspendedResult) {
                     return suspendedResult;
                  }
                  break;
               case 1:
                  ResultKt.throwOnFailure($result);
                  value = $result;
                  break;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            return value;
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return new CallableDataPointMock.invoke$result$1.$1(this.this$0, this.$argument, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super R> p2) {
            return ((CallableDataPointMock.invoke$result$1.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @SuppressWarnings("unchecked")
   private static <E extends Throwable> E sneakyThrow(Throwable e) throws E {
      throw (E)e;
   }
}
