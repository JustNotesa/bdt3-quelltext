package com.bosch.ebike.diagnostic.communication.bike3.messagebus.api;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.messagebus.CallableDataPoint;
import com.bosch.ebike.messagebus.DataPoint;
import com.bosch.ebike.messagebus.ReadableDataPoint;
import com.bosch.ebike.messagebus.WritableDataPoint;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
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
   d1 = "\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0003 !\"B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0003R\u0018\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\tX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R+\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\r8F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R=\u0010\u0018\u001a*\b\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00028\u00000\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0019X\u00a6\u0004\u00f8\u0001\u0000\u00a2\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f\u0082\u0001\u0003#$%\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006&",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/RequestSuspend;",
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
         "Lkotlin/Function2;",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "Lkotlin/coroutines/Continuation;",
         "",
         "getWhenDone",
         "()Lkotlin/jvm/functions/Function2;",
         "ReadRequest",
         "RpcRequest",
         "WriteRequest",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/RequestSuspend$ReadRequest;",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/RequestSuspend$RpcRequest;",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/RequestSuspend$WriteRequest;",
         "eds-communication-bike3"
   }
)
public abstract sealed class RequestSuspend<T> permits RequestSuspend.ReadRequest, RequestSuspend.RpcRequest, RequestSuspend.WriteRequest {
   static final KProperty<Object>[] $$delegatedProperties;
   private int retryCount;
   @NotNull
   private final ReadWriteProperty sequence$delegate = Delegates.INSTANCE.notNull();

   private RequestSuspend() {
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
   public abstract Function2<Either<ErrorResult, T>, Continuation<? super Unit>, Object> getWhenDone();

   @NotNull
   public abstract DataPoint<T> getDp();

   public abstract boolean getInForeground();

   public RequestSuspend(DefaultConstructorMarker $constructor_marker) {
      this();
   }

   static {
      KProperty[] delegatedProperties = new KProperty[]{Reflection.mutableProperty1(new MutablePropertyReference1Impl(RequestSuspend.class, "sequence", "getSequence()I", 0))};
      $$delegatedProperties = delegatedProperties;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002BN\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006\u0012.\u0010\u0007\u001a*\b\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u00010\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\r0\b\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u000eJ\t\u0010\u0016\u001a\u00020\u0004H\u00c6\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006H\u00c6\u0003J9\u0010\u0018\u001a*\b\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u00010\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\r0\bH\u00c6\u0003\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0014Jc\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u000620\b\u0002\u0010\u0007\u001a*\b\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u00010\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\r0\bH\u00c6\u0001\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u00042\b\u0010\u001c\u001a\u0004\u0018\u00010\rH\u00d6\u0003J\t\u0010\u001d\u001a\u00020\u001eH\u00d6\u0001J\b\u0010\u001f\u001a\u00020 H\u0016R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012RA\u0010\u0007\u001a*\b\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u00010\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\r0\bX\u0096\u0004\u00f8\u0001\u0000\u00a2\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006!",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/RequestSuspend$ReadRequest;",
            "T",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/RequestSuspend;",
            "inForeground",
            "",
            "dp",
            "Lcom/bosch/ebike/messagebus/ReadableDataPoint;",
            "whenDone",
            "Lkotlin/Function2;",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "Lkotlin/coroutines/Continuation;",
            "",
            "",
            "(ZLcom/bosch/ebike/messagebus/ReadableDataPoint;Lkotlin/jvm/functions/Function2;)V",
            "getDp",
            "()Lcom/bosch/ebike/messagebus/ReadableDataPoint;",
            "getInForeground",
            "()Z",
            "getWhenDone",
            "()Lkotlin/jvm/functions/Function2;",
            "Lkotlin/jvm/functions/Function2;",
            "component1",
            "component2",
            "component3",
            "copy",
            "(ZLcom/bosch/ebike/messagebus/ReadableDataPoint;Lkotlin/jvm/functions/Function2;)Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/RequestSuspend$ReadRequest;",
            "equals",
            "other",
            "hashCode",
            "",
            "toString",
            "",
            "eds-communication-bike3"
      }
   )
   public static final class ReadRequest<T> extends RequestSuspend<T> {
      private final boolean inForeground;
      @NotNull
      private final ReadableDataPoint<T> dp;
      @NotNull
      private final Function2<Either<ErrorResult, T>, Continuation<? super Unit>, Object> whenDone;

      public ReadRequest(
         boolean inForeground,
         @NotNull ReadableDataPoint<T> dp,
         @NotNull Function2<? super Either<ErrorResult, T>, ? super Continuation<? super Unit>, ? extends Object> whenDone
      ) {
         super(null);
         Intrinsics.checkNotNullParameter(dp, "dp");
         Intrinsics.checkNotNullParameter(whenDone, "whenDone");
         this.inForeground = inForeground;
         this.dp = dp;
         this.whenDone = (Function2<Either<ErrorResult, T>, Continuation<? super Unit>, Object>)(Object)whenDone;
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
      public Function2<Either<ErrorResult, T>, Continuation<? super Unit>, Object> getWhenDone() {
         return this.whenDone;
      }

      @NotNull
      @Override
      public String toString() {
         return "ReadRequest(inForeground=" + this.getInForeground() + ", dp=" + this.getDp() + ")";
      }

      public final boolean component1() {
         return this.getInForeground();
      }

      @NotNull
      public final ReadableDataPoint<T> component2() {
         return this.getDp();
      }

      @NotNull
      public final Function2<Either<ErrorResult, T>, Continuation<? super Unit>, Object> component3() {
         return this.getWhenDone();
      }

      @NotNull
      public final RequestSuspend.ReadRequest<T> copy(
         boolean inForeground,
         @NotNull ReadableDataPoint<T> dp,
         @NotNull Function2<? super Either<ErrorResult, T>, ? super Continuation<? super Unit>, ? extends Object> whenDone
      ) {
         Intrinsics.checkNotNullParameter(dp, "dp");
         Intrinsics.checkNotNullParameter(whenDone, "whenDone");
         return new RequestSuspend.ReadRequest<>(inForeground, dp, whenDone);
      }

      public static RequestSuspend.ReadRequest copy$default(
         RequestSuspend.ReadRequest this$0, boolean inForeground, ReadableDataPoint dp, Function2 whenDone, int mask, Object marker
      ) {
         if ((mask & 1) != 0) {
            inForeground = this$0.getInForeground();
         }

         if ((mask & 2) != 0) {
            dp = this$0.getDp();
         }

         if ((mask & 4) != 0) {
            whenDone = this$0.getWhenDone();
         }

         return this$0.copy(inForeground, dp, whenDone);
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
         } else if (!(other instanceof RequestSuspend.ReadRequest readRequest)) {
            return false;
         } else if (this.getInForeground() != readRequest.getInForeground()) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.getDp(), readRequest.getDp()) ? false : Intrinsics.areEqual(this.getWhenDone(), readRequest.getWhenDone());
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000D\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0001\u0010\u0001*\u0004\b\u0002\u0010\u00022\b\u0012\u0004\u0012\u0002H\u00020\u0003B\\\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0007\u0012\u0006\u0010\b\u001a\u00028\u0001\u0012.\u0010\t\u001a*\b\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00028\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\n\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0010J\t\u0010\u001b\u001a\u00020\u0005H\u00c6\u0003J\u0015\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0007H\u00c6\u0003J\u000e\u0010\u001d\u001a\u00028\u0001H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0012J9\u0010\u001e\u001a*\b\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00028\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\nH\u00c6\u0003\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0019Jy\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00072\b\b\u0002\u0010\b\u001a\u00028\u000120\b\u0002\u0010\t\u001a*\b\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00028\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\nH\u00c6\u0001\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010 J\u0013\u0010!\u001a\u00020\u00052\b\u0010\"\u001a\u0004\u0018\u00010\u000fH\u00d6\u0003J\t\u0010#\u001a\u00020$H\u00d6\u0001J\b\u0010%\u001a\u00020&H\u0016R\u0013\u0010\b\u001a\u00028\u0001\u00a2\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0007X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017RA\u0010\t\u001a*\b\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00028\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\nX\u0096\u0004\u00f8\u0001\u0000\u00a2\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006'",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/RequestSuspend$RpcRequest;",
            "A",
            "T",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/RequestSuspend;",
            "inForeground",
            "",
            "dp",
            "Lcom/bosch/ebike/messagebus/CallableDataPoint;",
            "arg",
            "whenDone",
            "Lkotlin/Function2;",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "Lkotlin/coroutines/Continuation;",
            "",
            "",
            "(ZLcom/bosch/ebike/messagebus/CallableDataPoint;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V",
            "getArg",
            "()Ljava/lang/Object;",
            "Ljava/lang/Object;",
            "getDp",
            "()Lcom/bosch/ebike/messagebus/CallableDataPoint;",
            "getInForeground",
            "()Z",
            "getWhenDone",
            "()Lkotlin/jvm/functions/Function2;",
            "Lkotlin/jvm/functions/Function2;",
            "component1",
            "component2",
            "component3",
            "component4",
            "copy",
            "(ZLcom/bosch/ebike/messagebus/CallableDataPoint;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/RequestSuspend$RpcRequest;",
            "equals",
            "other",
            "hashCode",
            "",
            "toString",
            "",
            "eds-communication-bike3"
      }
   )
   public static final class RpcRequest<A, T> extends RequestSuspend<T> {
      private final boolean inForeground;
      @NotNull
      private final CallableDataPoint<A, T> dp;
      private final A arg;
      @NotNull
      private final Function2<Either<ErrorResult, T>, Continuation<? super Unit>, Object> whenDone;

      public RpcRequest(
         boolean inForeground,
         @NotNull CallableDataPoint<A, T> dp,
         A arg,
         @NotNull Function2<? super Either<ErrorResult, T>, ? super Continuation<? super Unit>, ? extends Object> whenDone
      ) {
         super(null);
         Intrinsics.checkNotNullParameter(dp, "dp");
         Intrinsics.checkNotNullParameter(whenDone, "whenDone");
         this.inForeground = inForeground;
         this.dp = dp;
         this.arg = (A)arg;
         this.whenDone = (Function2<Either<ErrorResult, T>, Continuation<? super Unit>, Object>)(Object)whenDone;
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
      public Function2<Either<ErrorResult, T>, Continuation<? super Unit>, Object> getWhenDone() {
         return this.whenDone;
      }

      @NotNull
      @Override
      public String toString() {
         return "RpcRequest(inForeground=" + this.getInForeground() + ", dp=" + this.getDp() + ", arg=" + this.arg + ")";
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
      public final Function2<Either<ErrorResult, T>, Continuation<? super Unit>, Object> component4() {
         return this.getWhenDone();
      }

      @NotNull
      public final RequestSuspend.RpcRequest<A, T> copy(
         boolean inForeground,
         @NotNull CallableDataPoint<A, T> dp,
         A arg,
         @NotNull Function2<? super Either<ErrorResult, T>, ? super Continuation<? super Unit>, ? extends Object> whenDone
      ) {
         Intrinsics.checkNotNullParameter(dp, "dp");
         Intrinsics.checkNotNullParameter(whenDone, "whenDone");
         return new RequestSuspend.RpcRequest<>(inForeground, dp, (A)arg, whenDone);
      }

      public static RequestSuspend.RpcRequest copy$default(
         RequestSuspend.RpcRequest this$0, boolean inForeground, CallableDataPoint dp, Object arg, Function2 whenDone, int mask, Object marker
      ) {
         if ((mask & 1) != 0) {
            inForeground = this$0.getInForeground();
         }

         if ((mask & 2) != 0) {
            dp = this$0.getDp();
         }

         if ((mask & 4) != 0) {
            arg = this$0.arg;
         }

         if ((mask & 8) != 0) {
            whenDone = this$0.getWhenDone();
         }

         return this$0.copy(inForeground, dp, arg, whenDone);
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
         } else if (!(other instanceof RequestSuspend.RpcRequest rpcRequest)) {
            return false;
         } else if (this.getInForeground() != rpcRequest.getInForeground()) {
            return false;
         } else if (!Intrinsics.areEqual(this.getDp(), rpcRequest.getDp())) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.arg, rpcRequest.arg) ? false : Intrinsics.areEqual(this.getWhenDone(), rpcRequest.getWhenDone());
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002BV\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00028\u0001\u0012.\u0010\b\u001a*\b\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00028\u00010\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\t\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u000fJ\t\u0010\u001a\u001a\u00020\u0004H\u00c6\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006H\u00c6\u0003J\u000e\u0010\u001c\u001a\u00028\u0001H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0015J9\u0010\u001d\u001a*\b\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00028\u00010\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\tH\u00c6\u0003\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0018Jm\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00028\u000120\b\u0002\u0010\b\u001a*\b\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00028\u00010\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\tH\u00c6\u0001\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020\u00042\b\u0010!\u001a\u0004\u0018\u00010\u000eH\u00d6\u0003J\t\u0010\"\u001a\u00020#H\u00d6\u0001J\b\u0010$\u001a\u00020%H\u0016R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0007\u001a\u00028\u0001\u00a2\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015RA\u0010\b\u001a*\b\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00028\u00010\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\tX\u0096\u0004\u00f8\u0001\u0000\u00a2\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006&",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/RequestSuspend$WriteRequest;",
            "T",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/RequestSuspend;",
            "inForeground",
            "",
            "dp",
            "Lcom/bosch/ebike/messagebus/WritableDataPoint;",
            "value",
            "whenDone",
            "Lkotlin/Function2;",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "Lkotlin/coroutines/Continuation;",
            "",
            "",
            "(ZLcom/bosch/ebike/messagebus/WritableDataPoint;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V",
            "getDp",
            "()Lcom/bosch/ebike/messagebus/WritableDataPoint;",
            "getInForeground",
            "()Z",
            "getValue",
            "()Ljava/lang/Object;",
            "Ljava/lang/Object;",
            "getWhenDone",
            "()Lkotlin/jvm/functions/Function2;",
            "Lkotlin/jvm/functions/Function2;",
            "component1",
            "component2",
            "component3",
            "component4",
            "copy",
            "(ZLcom/bosch/ebike/messagebus/WritableDataPoint;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/RequestSuspend$WriteRequest;",
            "equals",
            "other",
            "hashCode",
            "",
            "toString",
            "",
            "eds-communication-bike3"
      }
   )
   public static final class WriteRequest<T> extends RequestSuspend<T> {
      private final boolean inForeground;
      @NotNull
      private final WritableDataPoint<T> dp;
      private final T value;
      @NotNull
      private final Function2<Either<ErrorResult, T>, Continuation<? super Unit>, Object> whenDone;

      public WriteRequest(
         boolean inForeground,
         @NotNull WritableDataPoint<T> dp,
         T value,
         @NotNull Function2<? super Either<ErrorResult, T>, ? super Continuation<? super Unit>, ? extends Object> whenDone
      ) {
         super(null);
         Intrinsics.checkNotNullParameter(dp, "dp");
         Intrinsics.checkNotNullParameter(whenDone, "whenDone");
         this.inForeground = inForeground;
         this.dp = dp;
         this.value = (T)value;
         this.whenDone = (Function2<Either<ErrorResult, T>, Continuation<? super Unit>, Object>)(Object)whenDone;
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
      public Function2<Either<ErrorResult, T>, Continuation<? super Unit>, Object> getWhenDone() {
         return this.whenDone;
      }

      @NotNull
      @Override
      public String toString() {
         return "WriteRequest(inForeground=" + this.getInForeground() + ", dp=" + this.getDp() + ", value=" + this.value + ")";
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
      public final Function2<Either<ErrorResult, T>, Continuation<? super Unit>, Object> component4() {
         return this.getWhenDone();
      }

      @NotNull
      public final RequestSuspend.WriteRequest<T> copy(
         boolean inForeground,
         @NotNull WritableDataPoint<T> dp,
         T value,
         @NotNull Function2<? super Either<ErrorResult, T>, ? super Continuation<? super Unit>, ? extends Object> whenDone
      ) {
         Intrinsics.checkNotNullParameter(dp, "dp");
         Intrinsics.checkNotNullParameter(whenDone, "whenDone");
         return new RequestSuspend.WriteRequest<>(inForeground, dp, (T)value, whenDone);
      }

      public static RequestSuspend.WriteRequest copy$default(
         RequestSuspend.WriteRequest this$0, boolean inForeground, WritableDataPoint dp, Object value, Function2 whenDone, int mask, Object marker
      ) {
         if ((mask & 1) != 0) {
            inForeground = this$0.getInForeground();
         }

         if ((mask & 2) != 0) {
            dp = this$0.getDp();
         }

         if ((mask & 4) != 0) {
            value = this$0.value;
         }

         if ((mask & 8) != 0) {
            whenDone = this$0.getWhenDone();
         }

         return this$0.copy(inForeground, dp, value, whenDone);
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
         } else if (!(other instanceof RequestSuspend.WriteRequest writeRequest)) {
            return false;
         } else if (this.getInForeground() != writeRequest.getInForeground()) {
            return false;
         } else if (!Intrinsics.areEqual(this.getDp(), writeRequest.getDp())) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.value, writeRequest.value) ? false : Intrinsics.areEqual(this.getWhenDone(), writeRequest.getWhenDone());
         }
      }
   }
}
