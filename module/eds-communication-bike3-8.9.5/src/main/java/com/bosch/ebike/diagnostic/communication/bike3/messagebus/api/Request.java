package com.bosch.ebike.diagnostic.communication.bike3.messagebus.api;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.messagebus.CallableDataPoint;
import com.bosch.ebike.messagebus.DataPoint;
import com.bosch.ebike.messagebus.ReadableDataPoint;
import com.bosch.ebike.messagebus.WritableDataPoint;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0003!\"#B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0003J\u000e\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000 H&R\u0018\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\tX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R+\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\r8F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R*\u0010\u0018\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00028\u00000\u001a\u0012\u0004\u0012\u00020\u001c0\u0019X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e\u0082\u0001\u0003$%&\u00a8\u0006'",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/Request;",
         "T",
         "",
         "()V",
         "dp",
         "Lcom/bosch/ebike/messagebus/DataPoint;",
         "getDp",
         "()Lcom/bosch/ebike/messagebus/DataPoint;",
         "inForeground",
         "",
         "getInForeground",
         "()Z",
         "retryCount",
         "",
         "getRetryCount",
         "()I",
         "setRetryCount",
         "(I)V",
         "<set-?>",
         "sequence",
         "getSequence",
         "setSequence",
         "sequence$delegate",
         "Lkotlin/properties/ReadWriteProperty;",
         "whenDone",
         "Lkotlin/Function1;",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "",
         "getWhenDone",
         "()Lkotlin/jvm/functions/Function1;",
         "toSuspend",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/RequestSuspend;",
         "ReadRequest",
         "RpcRequest",
         "WriteRequest",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/Request$ReadRequest;",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/Request$RpcRequest;",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/Request$WriteRequest;",
         "eds-communication-bike3"
   }
)
public abstract sealed class Request<T> permits Request.ReadRequest, Request.RpcRequest, Request.WriteRequest {
   static final KProperty<Object>[] $$delegatedProperties;
   private int retryCount;
   @NotNull
   private final ReadWriteProperty sequence$delegate = Delegates.INSTANCE.notNull();

   private Request() {
   }

   public final int getRetryCount() {
      return this.retryCount;
   }

   public final void setRetryCount(int $set$$$) {
      this.retryCount = $set$$$;
   }

   public final int getSequence() {
      return ((Number)this.sequence$delegate.getValue(this, $$delegatedProperties[0])).intValue();
   }

   public final void setSequence(int $set$$$) {
      this.sequence$delegate.setValue(this, $$delegatedProperties[0], $set$$$);
   }

   @NotNull
   public abstract Function1<Either<ErrorResult, T>, Unit> getWhenDone();

   @NotNull
   public abstract DataPoint<T> getDp();

   public abstract boolean getInForeground();

   @NotNull
   public abstract RequestSuspend<T> toSuspend();

   public Request(DefaultConstructorMarker $constructor_marker) {
      this();
   }

   static {
      KProperty[] properties = new KProperty[]{Reflection.mutableProperty1(new MutablePropertyReference1Impl(Request.class, "sequence", "getSequence()I", 0))};
      $$delegatedProperties = properties;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B;\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006\u0012\u001e\u0010\u0007\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u00010\t\u0012\u0004\u0012\u00020\u000b0\b\u00a2\u0006\u0002\u0010\fJ\t\u0010\u0013\u001a\u00020\u0004H\u00c6\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006H\u00c6\u0003J!\u0010\u0015\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u00010\t\u0012\u0004\u0012\u00020\u000b0\bH\u00c6\u0003JK\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u00062 \b\u0002\u0010\u0007\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u00010\t\u0012\u0004\u0012\u00020\u000b0\bH\u00c6\u0001J\u0013\u0010\u0017\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u00d6\u0003J\t\u0010\u001a\u001a\u00020\u001bH\u00d6\u0001J\t\u0010\u001c\u001a\u00020\u001dH\u00d6\u0001J\u000e\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00010\u001fH\u0016R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R,\u0010\u0007\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u00010\t\u0012\u0004\u0012\u00020\u000b0\bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012\u00a8\u0006 ",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/Request$ReadRequest;",
            "T",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/Request;",
            "inForeground",
            "",
            "dp",
            "Lcom/bosch/ebike/messagebus/ReadableDataPoint;",
            "whenDone",
            "Lkotlin/Function1;",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "",
            "(ZLcom/bosch/ebike/messagebus/ReadableDataPoint;Lkotlin/jvm/functions/Function1;)V",
            "getDp",
            "()Lcom/bosch/ebike/messagebus/ReadableDataPoint;",
            "getInForeground",
            "()Z",
            "getWhenDone",
            "()Lkotlin/jvm/functions/Function1;",
            "component1",
            "component2",
            "component3",
            "copy",
            "equals",
            "other",
            "",
            "hashCode",
            "",
            "toString",
            "",
            "toSuspend",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/RequestSuspend;",
            "eds-communication-bike3"
      }
   )
   public static final class ReadRequest<T> extends Request<T> {
      private final boolean inForeground;
      @NotNull
      private final ReadableDataPoint<T> dp;
      @NotNull
      private final Function1<Either<ErrorResult, T>, Unit> whenDone;

      public ReadRequest(boolean inForeground, @NotNull ReadableDataPoint<T> dp, @NotNull Function1<? super Either<ErrorResult, T>, Unit> whenDone) {
         super(null);
         Intrinsics.checkNotNullParameter(dp, "dp");
         Intrinsics.checkNotNullParameter(whenDone, "whenDone");
         this.inForeground = inForeground;
         this.dp = dp;
         this.whenDone = (Function1<Either<ErrorResult, T>, Unit>)(Object)whenDone;
      }

      @Override
      public boolean getInForeground() {
         return this.inForeground;
      }

      @NotNull
      public ReadableDataPoint<T> getDp() {
         return this.dp;
      }

      @NotNull
      @Override
      public Function1<Either<ErrorResult, T>, Unit> getWhenDone() {
         return this.whenDone;
      }

      @NotNull
      @Override
      public RequestSuspend<T> toSuspend() {
         return new RequestSuspend.ReadRequest<T>(
            this.getInForeground(),
            this.getDp(),
            (Function2<? super Either<ErrorResult, T>, ? super Continuation<? super Unit>, ? extends Object>)(new Request.ReadRequest.toSuspend$1<T>(this, null))
         );
      }

      public final boolean component1() {
         return this.getInForeground();
      }

      @NotNull
      public final ReadableDataPoint<T> component2() {
         return this.getDp();
      }

      @NotNull
      public final Function1<Either<ErrorResult, T>, Unit> component3() {
         return this.getWhenDone();
      }

      @NotNull
      public final Request.ReadRequest<T> copy(
         boolean inForeground, @NotNull ReadableDataPoint<T> dp, @NotNull Function1<? super Either<ErrorResult, T>, Unit> whenDone
      ) {
         Intrinsics.checkNotNullParameter(dp, "dp");
         Intrinsics.checkNotNullParameter(whenDone, "whenDone");
         return new Request.ReadRequest<>(inForeground, dp, whenDone);
      }

      public static Request.ReadRequest copy$default(Request.ReadRequest request, boolean inForeground, ReadableDataPoint dp, Function1 whenDone, int mask, Object marker) {
         if ((mask & 1) != 0) {
            inForeground = request.getInForeground();
         }

         if ((mask & 2) != 0) {
            dp = request.getDp();
         }

         if ((mask & 4) != 0) {
            whenDone = request.getWhenDone();
         }

         return request.copy(inForeground, dp, whenDone);
      }

      @NotNull
      @Override
      public String toString() {
         return "ReadRequest(inForeground=" + this.getInForeground() + ", dp=" + this.getDp() + ", whenDone=" + this.getWhenDone() + ")";
      }

      @Override
      public int hashCode() {
         int result = this.getInForeground() ? 1 : 0;
         result = result * 31 + this.getDp().hashCode();
         return result * 31 + this.getWhenDone().hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof Request.ReadRequest otherRequest)) {
            return false;
         } else if (this.getInForeground() != otherRequest.getInForeground()) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.getDp(), otherRequest.getDp()) ? false : Intrinsics.areEqual(this.getWhenDone(), otherRequest.getWhenDone());
         }
      }

      @DebugMetadata(
         f = "Request.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.communication.bike3.messagebus.api.Request$ReadRequest$toSuspend$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002H\u00020\u0004H\u008a@",
         d2 = {
               "<anonymous>",
               "",
               "T",
               "it",
               "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
               "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;"
         }
      )
      static final class toSuspend$1<T> extends SuspendLambda implements Function2<Either<ErrorResult, T>, Continuation<? super Unit>, Object> {
         int label;
         Object L$0;
         final Request.ReadRequest<T> this$0;

         toSuspend$1(Request.ReadRequest $receiver, Continuation $completion) {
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
                  Either it = (Either)this.L$0;
                  this.this$0.getWhenDone().invoke(it);
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            Request.ReadRequest.toSuspend$1 continuation = new Request.ReadRequest.toSuspend$1(this.this$0, $completion);
            continuation.L$0 = value;
            return continuation;
         }

         @Nullable
         public final Object invoke(@NotNull Either<ErrorResult, T> p1, @Nullable Continuation<? super Unit> p2) {
            return ((Request.ReadRequest.toSuspend$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000H\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0001\u0010\u0001*\u0004\b\u0002\u0010\u00022\b\u0012\u0004\u0012\u0002H\u00020\u0003BI\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0007\u0012\u0006\u0010\b\u001a\u00028\u0001\u0012\u001e\u0010\t\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00028\u00020\u000b\u0012\u0004\u0012\u00020\r0\n\u00a2\u0006\u0002\u0010\u000eJ\t\u0010\u0018\u001a\u00020\u0005H\u00c6\u0003J\u0015\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0007H\u00c6\u0003J\u000e\u0010\u001a\u001a\u00028\u0001H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0010J!\u0010\u001b\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00028\u00020\u000b\u0012\u0004\u0012\u00020\r0\nH\u00c6\u0003Jf\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00072\b\b\u0002\u0010\b\u001a\u00028\u00012 \b\u0002\u0010\t\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00028\u00020\u000b\u0012\u0004\u0012\u00020\r0\nH\u00c6\u0001\u00a2\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u00d6\u0003J\t\u0010!\u001a\u00020\"H\u00d6\u0001J\t\u0010#\u001a\u00020$H\u00d6\u0001J\u000e\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00020&H\u0016R\u0013\u0010\b\u001a\u00028\u0001\u00a2\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0007X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R,\u0010\t\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00028\u00020\u000b\u0012\u0004\u0012\u00020\r0\nX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017\u00a8\u0006'",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/Request$RpcRequest;",
            "A",
            "T",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/Request;",
            "inForeground",
            "",
            "dp",
            "Lcom/bosch/ebike/messagebus/CallableDataPoint;",
            "arg",
            "whenDone",
            "Lkotlin/Function1;",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "",
            "(ZLcom/bosch/ebike/messagebus/CallableDataPoint;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V",
            "getArg",
            "()Ljava/lang/Object;",
            "Ljava/lang/Object;",
            "getDp",
            "()Lcom/bosch/ebike/messagebus/CallableDataPoint;",
            "getInForeground",
            "()Z",
            "getWhenDone",
            "()Lkotlin/jvm/functions/Function1;",
            "component1",
            "component2",
            "component3",
            "component4",
            "copy",
            "(ZLcom/bosch/ebike/messagebus/CallableDataPoint;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/Request$RpcRequest;",
            "equals",
            "other",
            "",
            "hashCode",
            "",
            "toString",
            "",
            "toSuspend",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/RequestSuspend;",
            "eds-communication-bike3"
      }
   )
   public static final class RpcRequest<A, T> extends Request<T> {
      private final boolean inForeground;
      @NotNull
      private final CallableDataPoint<A, T> dp;
      private final A arg;
      @NotNull
      private final Function1<Either<ErrorResult, T>, Unit> whenDone;

      public RpcRequest(boolean inForeground, @NotNull CallableDataPoint<A, T> dp, A arg, @NotNull Function1<? super Either<ErrorResult, T>, Unit> whenDone) {
         super(null);
         Intrinsics.checkNotNullParameter(dp, "dp");
         Intrinsics.checkNotNullParameter(whenDone, "whenDone");
         this.inForeground = inForeground;
         this.dp = dp;
         this.arg = (A)arg;
         this.whenDone = (Function1<Either<ErrorResult, T>, Unit>)(Object)whenDone;
      }

      @Override
      public boolean getInForeground() {
         return this.inForeground;
      }

      @NotNull
      public CallableDataPoint<A, T> getDp() {
         return this.dp;
      }

      public final A getArg() {
         return this.arg;
      }

      @NotNull
      @Override
      public Function1<Either<ErrorResult, T>, Unit> getWhenDone() {
         return this.whenDone;
      }

      @NotNull
      @Override
      public RequestSuspend<T> toSuspend() {
         return (RequestSuspend<T>)(
            new RequestSuspend.RpcRequest<A, T>(
               this.getInForeground(),
               this.getDp(),
               this.arg,
               (Function2<? super Either<ErrorResult, T>, ? super Continuation<? super Unit>, ? extends Object>)(
                  new Request.RpcRequest.toSuspend$1<T, A>(this, null)
               )
            )
         );
      }

      public final boolean component1() {
         return this.getInForeground();
      }

      @NotNull
      public final CallableDataPoint<A, T> component2() {
         return this.getDp();
      }

      public final A component3() {
         return this.arg;
      }

      @NotNull
      public final Function1<Either<ErrorResult, T>, Unit> component4() {
         return this.getWhenDone();
      }

      @NotNull
      public final Request.RpcRequest<A, T> copy(
         boolean inForeground, @NotNull CallableDataPoint<A, T> dp, A arg, @NotNull Function1<? super Either<ErrorResult, T>, Unit> whenDone
      ) {
         Intrinsics.checkNotNullParameter(dp, "dp");
         Intrinsics.checkNotNullParameter(whenDone, "whenDone");
         return new Request.RpcRequest<>(inForeground, dp, (A)arg, whenDone);
      }

      public static Request.RpcRequest copy$default(
         Request.RpcRequest request, boolean inForeground, CallableDataPoint dp, Object arg, Function1 whenDone, int mask, Object marker
      ) {
         if ((mask & 1) != 0) {
            inForeground = request.getInForeground();
         }

         if ((mask & 2) != 0) {
            dp = request.getDp();
         }

         if ((mask & 4) != 0) {
            arg = request.arg;
         }

         if ((mask & 8) != 0) {
            whenDone = request.getWhenDone();
         }

         return request.copy(inForeground, dp, arg, whenDone);
      }

      @NotNull
      @Override
      public String toString() {
         return "RpcRequest(inForeground=" + this.getInForeground() + ", dp=" + this.getDp() + ", arg=" + this.arg + ", whenDone=" + this.getWhenDone() + ")";
      }

      @Override
      public int hashCode() {
         int result = this.getInForeground() ? 1 : 0;
         result = result * 31 + this.getDp().hashCode();
         result = result * 31 + (this.arg == null ? 0 : this.arg.hashCode());
         return result * 31 + this.getWhenDone().hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof Request.RpcRequest otherRequest)) {
            return false;
         } else if (this.getInForeground() != otherRequest.getInForeground()) {
            return false;
         } else if (!Intrinsics.areEqual(this.getDp(), otherRequest.getDp())) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.arg, otherRequest.arg) ? false : Intrinsics.areEqual(this.getWhenDone(), otherRequest.getWhenDone());
         }
      }

      @DebugMetadata(
         f = "Request.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.communication.bike3.messagebus.api.Request$RpcRequest$toSuspend$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\u0004\b\u0002\u0010\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u0002H\u00030\u0005H\u008a@",
         d2 = {
               "<anonymous>",
               "",
               "A",
               "T",
               "it",
               "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
               "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;"
         }
      )
      static final class toSuspend$1<T, A> extends SuspendLambda implements Function2<Either<ErrorResult, T>, Continuation<? super Unit>, Object> {
         int label;
         Object L$0;
         final Request.RpcRequest<A, T> this$0;

         toSuspend$1(Request.RpcRequest $receiver, Continuation $completion) {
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
                  Either it = (Either)this.L$0;
                  this.this$0.getWhenDone().invoke(it);
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            Request.RpcRequest.toSuspend$1 continuation = new Request.RpcRequest.toSuspend$1(this.this$0, $completion);
            continuation.L$0 = value;
            return continuation;
         }

         @Nullable
         public final Object invoke(@NotNull Either<ErrorResult, T> p1, @Nullable Continuation<? super Unit> p2) {
            return ((Request.RpcRequest.toSuspend$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002BC\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00028\u0001\u0012\u001e\u0010\b\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00028\u00010\n\u0012\u0004\u0012\u00020\f0\t\u00a2\u0006\u0002\u0010\rJ\t\u0010\u0017\u001a\u00020\u0004H\u00c6\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006H\u00c6\u0003J\u000e\u0010\u0019\u001a\u00028\u0001H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0013J!\u0010\u001a\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00028\u00010\n\u0012\u0004\u0012\u00020\f0\tH\u00c6\u0003JZ\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00028\u00012 \b\u0002\u0010\b\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00028\u00010\n\u0012\u0004\u0012\u00020\f0\tH\u00c6\u0001\u00a2\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u00d6\u0003J\t\u0010 \u001a\u00020!H\u00d6\u0001J\t\u0010\"\u001a\u00020#H\u00d6\u0001J\u000e\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00010%H\u0016R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0007\u001a\u00028\u0001\u00a2\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R,\u0010\b\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00028\u00010\n\u0012\u0004\u0012\u00020\f0\tX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016\u00a8\u0006&",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/Request$WriteRequest;",
            "T",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/Request;",
            "inForeground",
            "",
            "dp",
            "Lcom/bosch/ebike/messagebus/WritableDataPoint;",
            "value",
            "whenDone",
            "Lkotlin/Function1;",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "",
            "(ZLcom/bosch/ebike/messagebus/WritableDataPoint;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V",
            "getDp",
            "()Lcom/bosch/ebike/messagebus/WritableDataPoint;",
            "getInForeground",
            "()Z",
            "getValue",
            "()Ljava/lang/Object;",
            "Ljava/lang/Object;",
            "getWhenDone",
            "()Lkotlin/jvm/functions/Function1;",
            "component1",
            "component2",
            "component3",
            "component4",
            "copy",
            "(ZLcom/bosch/ebike/messagebus/WritableDataPoint;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/Request$WriteRequest;",
            "equals",
            "other",
            "",
            "hashCode",
            "",
            "toString",
            "",
            "toSuspend",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/RequestSuspend;",
            "eds-communication-bike3"
      }
   )
   public static final class WriteRequest<T> extends Request<T> {
      private final boolean inForeground;
      @NotNull
      private final WritableDataPoint<T> dp;
      private final T value;
      @NotNull
      private final Function1<Either<ErrorResult, T>, Unit> whenDone;

      public WriteRequest(boolean inForeground, @NotNull WritableDataPoint<T> dp, T value, @NotNull Function1<? super Either<ErrorResult, T>, Unit> whenDone) {
         super(null);
         Intrinsics.checkNotNullParameter(dp, "dp");
         Intrinsics.checkNotNullParameter(whenDone, "whenDone");
         this.inForeground = inForeground;
         this.dp = dp;
         this.value = (T)value;
         this.whenDone = (Function1<Either<ErrorResult, T>, Unit>)(Object)whenDone;
      }

      @Override
      public boolean getInForeground() {
         return this.inForeground;
      }

      @NotNull
      public WritableDataPoint<T> getDp() {
         return this.dp;
      }

      public final T getValue() {
         return this.value;
      }

      @NotNull
      @Override
      public Function1<Either<ErrorResult, T>, Unit> getWhenDone() {
         return this.whenDone;
      }

      @NotNull
      @Override
      public RequestSuspend<T> toSuspend() {
         return new RequestSuspend.WriteRequest<T>(
            this.getInForeground(),
            this.getDp(),
            this.value,
            (Function2<? super Either<ErrorResult, T>, ? super Continuation<? super Unit>, ? extends Object>)(
               new Request.WriteRequest.toSuspend$1<T>(this, null)
            )
         );
      }

      public final boolean component1() {
         return this.getInForeground();
      }

      @NotNull
      public final WritableDataPoint<T> component2() {
         return this.getDp();
      }

      public final T component3() {
         return this.value;
      }

      @NotNull
      public final Function1<Either<ErrorResult, T>, Unit> component4() {
         return this.getWhenDone();
      }

      @NotNull
      public final Request.WriteRequest<T> copy(
         boolean inForeground, @NotNull WritableDataPoint<T> dp, T value, @NotNull Function1<? super Either<ErrorResult, T>, Unit> whenDone
      ) {
         Intrinsics.checkNotNullParameter(dp, "dp");
         Intrinsics.checkNotNullParameter(whenDone, "whenDone");
         return new Request.WriteRequest<>(inForeground, dp, (T)value, whenDone);
      }

      public static Request.WriteRequest copy$default(
         Request.WriteRequest request, boolean inForeground, WritableDataPoint dp, Object value, Function1 whenDone, int mask, Object marker
      ) {
         if ((mask & 1) != 0) {
            inForeground = request.getInForeground();
         }

         if ((mask & 2) != 0) {
            dp = request.getDp();
         }

         if ((mask & 4) != 0) {
            value = request.value;
         }

         if ((mask & 8) != 0) {
            whenDone = request.getWhenDone();
         }

         return request.copy(inForeground, dp, value, whenDone);
      }

      @NotNull
      @Override
      public String toString() {
         return "WriteRequest(inForeground="
            + this.getInForeground()
            + ", dp="
            + this.getDp()
            + ", value="
            + this.value
            + ", whenDone="
            + this.getWhenDone()
            + ")";
      }

      @Override
      public int hashCode() {
         int result = this.getInForeground() ? 1 : 0;
         result = result * 31 + this.getDp().hashCode();
         result = result * 31 + (this.value == null ? 0 : this.value.hashCode());
         return result * 31 + this.getWhenDone().hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof Request.WriteRequest otherRequest)) {
            return false;
         } else if (this.getInForeground() != otherRequest.getInForeground()) {
            return false;
         } else if (!Intrinsics.areEqual(this.getDp(), otherRequest.getDp())) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.value, otherRequest.value) ? false : Intrinsics.areEqual(this.getWhenDone(), otherRequest.getWhenDone());
         }
      }

      @DebugMetadata(
         f = "Request.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.communication.bike3.messagebus.api.Request$WriteRequest$toSuspend$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002H\u00020\u0004H\u008a@",
         d2 = {
               "<anonymous>",
               "",
               "T",
               "it",
               "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
               "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;"
         }
      )
      static final class toSuspend$1<T> extends SuspendLambda implements Function2<Either<ErrorResult, T>, Continuation<? super Unit>, Object> {
         int label;
         Object L$0;
         final Request.WriteRequest<T> this$0;

         toSuspend$1(Request.WriteRequest $receiver, Continuation $completion) {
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
                  Either it = (Either)this.L$0;
                  this.this$0.getWhenDone().invoke(it);
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            Request.WriteRequest.toSuspend$1 continuation = new Request.WriteRequest.toSuspend$1(this.this$0, $completion);
            continuation.L$0 = value;
            return continuation;
         }

         @Nullable
         public final Object invoke(@NotNull Either<ErrorResult, T> p1, @Nullable Continuation<? super Unit> p2) {
            return ((Request.WriteRequest.toSuspend$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }
}
