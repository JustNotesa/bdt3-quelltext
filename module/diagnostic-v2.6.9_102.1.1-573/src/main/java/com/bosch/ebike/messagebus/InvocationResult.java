package com.bosch.ebike.messagebus;

import com.bosch.ebike.messagebus.constants.ResponseMessageStatusCode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0002\u0004\u0005B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007\u00a8\u0006\b",
   d2 = {
         "Lcom/bosch/ebike/messagebus/InvocationResult;",
         "R",
         "",
         "()V",
         "Failure",
         "Success",
         "Lcom/bosch/ebike/messagebus/InvocationResult$Failure;",
         "Lcom/bosch/ebike/messagebus/InvocationResult$Success;",
         "MessageBus"
   }
)
public abstract class InvocationResult<R> {
   private InvocationResult() {
   }

   public InvocationResult(DefaultConstructorMarker $constructor_marker) {
      this();
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\u0002\u0010\u0005J\t\u0010\b\u001a\u00020\u0004H\u00c6\u0003J\u0019\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0004H\u00c6\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u00d6\u0003J\t\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001J\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\u0012",
      d2 = {
            "Lcom/bosch/ebike/messagebus/InvocationResult$Failure;",
            "R",
            "Lcom/bosch/ebike/messagebus/InvocationResult;",
            "statusCode",
            "Lcom/bosch/ebike/messagebus/constants/ResponseMessageStatusCode;",
            "(Lcom/bosch/ebike/messagebus/constants/ResponseMessageStatusCode;)V",
            "getStatusCode",
            "()Lcom/bosch/ebike/messagebus/constants/ResponseMessageStatusCode;",
            "component1",
            "copy",
            "equals",
            "",
            "other",
            "",
            "hashCode",
            "",
            "toString",
            "",
            "MessageBus"
      }
   )
   public static final class Failure<R> extends InvocationResult<R> {
      @NotNull
      private final ResponseMessageStatusCode statusCode;

      public Failure(@NotNull ResponseMessageStatusCode statusCode) {
         super(null);
         Intrinsics.checkNotNullParameter(statusCode, "statusCode");
         this.statusCode = statusCode;
      }

      @NotNull
      public final ResponseMessageStatusCode getStatusCode() {
         return this.statusCode;
      }

      @NotNull
      public final ResponseMessageStatusCode component1() {
         return this.statusCode;
      }

      @NotNull
      public final InvocationResult.Failure<R> copy(@NotNull ResponseMessageStatusCode statusCode) {
         Intrinsics.checkNotNullParameter(statusCode, "statusCode");
         return new InvocationResult.Failure<>(statusCode);
      }

      public static InvocationResult.Failure copy$default(InvocationResult.Failure $this, ResponseMessageStatusCode statusCode, int mask, Object marker) {
         if ((mask & 1) != 0) {
            statusCode = $this.statusCode;
         }

         return $this.copy(statusCode);
      }

      @NotNull
      @Override
      public String toString() {
         return "Failure(statusCode=" + this.statusCode + ")";
      }

      @Override
      public int hashCode() {
         return this.statusCode.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         }

         if (!(other instanceof InvocationResult.Failure)) {
            return false;
         }

         InvocationResult.Failure otherMessage = (InvocationResult.Failure)other;
         return this.statusCode == otherMessage.statusCode;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00028\u0001\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\b\u001a\u00028\u0001H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0006J\u001e\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u0001H\u00c6\u0001\u00a2\u0006\u0002\u0010\nJ\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001R\u0013\u0010\u0003\u001a\u00028\u0001\u00a2\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0013",
      d2 = {
            "Lcom/bosch/ebike/messagebus/InvocationResult$Success;",
            "R",
            "Lcom/bosch/ebike/messagebus/InvocationResult;",
            "value",
            "(Ljava/lang/Object;)V",
            "getValue",
            "()Ljava/lang/Object;",
            "Ljava/lang/Object;",
            "component1",
            "copy",
            "(Ljava/lang/Object;)Lcom/bosch/ebike/messagebus/InvocationResult$Success;",
            "equals",
            "",
            "other",
            "",
            "hashCode",
            "",
            "toString",
            "",
            "MessageBus"
      }
   )
   public static final class Success<R> extends InvocationResult<R> {
      private final R value;

      public Success(R value) {
         super(null);
         this.value = (R)value;
      }

      public final R getValue() {
         return this.value;
      }

      public final R component1() {
         return this.value;
      }

      @NotNull
      public final InvocationResult.Success<R> copy(R value) {
         return new InvocationResult.Success<>((R)value);
      }

      public static InvocationResult.Success copy$default(InvocationResult.Success $this, Object value, int mask, Object marker) {
         if ((mask & 1) != 0) {
            value = $this.value;
         }

         return $this.copy(value);
      }

      @NotNull
      @Override
      public String toString() {
         return "Success(value=" + this.value + ")";
      }

      @Override
      public int hashCode() {
         return this.value == null ? 0 : this.value.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         }

         if (!(other instanceof InvocationResult.Success)) {
            return false;
         }

         InvocationResult.Success otherMessage = (InvocationResult.Success)other;
         return Intrinsics.areEqual(this.value, otherMessage.value);
      }
   }
}
