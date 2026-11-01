package com.bosch.ebike.diagnostic.communication.bike3.messagebus.api;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.service.IService;
import com.bosch.ebike.diagnostic.communication.bike3.messagebus.impl.MessageBusSchedulerServiceImpl;
import com.bosch.ebike.messagebus.constants.ResponseMessageStatusCode;
import com.google.inject.ImplementedBy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ImplementedBy(MessageBusSchedulerServiceImpl.class)
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001:\u0002\u0013\u0014J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH&J \u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\b0\u000e2\n\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u0011H&J \u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\b0\u000e2\n\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u0012H&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0015",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/MessageBusSchedulerService;",
         "Lcom/bosch/ebike/diagnostic/common/service/IService;",
         "openRequests",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "",
         "getOpenRequests",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "notifyConnected",
         "",
         "component",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/MessageBusSchedulerComponent;",
         "connectedInApplication",
         "",
         "receiveRequest",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "r",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/Request;",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/RequestSuspend;",
         "MessageBusError",
         "RetiredRequest",
         "eds-communication-bike3"
   }
)
public interface MessageBusSchedulerService extends IService {
   @NotNull
   StateFlow<Integer> getOpenRequests();

   @NotNull
   Either<ErrorResult, Unit> receiveRequest(@NotNull Request<?> request);

   @NotNull
   Either<ErrorResult, Unit> receiveRequest(@NotNull RequestSuspend<?> request);

   void notifyConnected(@NotNull MessageBusSchedulerComponent component, boolean connectedInApplication);

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0011",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/MessageBusSchedulerService$MessageBusError;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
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
            "eds-communication-bike3"
      }
   )
   final class MessageBusError extends ErrorResult {
      @NotNull
      private final ResponseMessageStatusCode statusCode;

      public MessageBusError(@NotNull ResponseMessageStatusCode statusCode) {
         super();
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
      public final MessageBusSchedulerService.MessageBusError copy(@NotNull ResponseMessageStatusCode statusCode) {
         Intrinsics.checkNotNullParameter(statusCode, "statusCode");
         return new MessageBusSchedulerService.MessageBusError(statusCode);
      }

      public static MessageBusSchedulerService.MessageBusError copy$default(
         MessageBusSchedulerService.MessageBusError this$0, ResponseMessageStatusCode statusCode, int mask, Object marker
      ) {
         if ((mask & 1) != 0) {
            statusCode = this$0.statusCode;
         }

         return this$0.copy(statusCode);
      }

      @NotNull
      @Override
      public String toString() {
         return "MessageBusError(statusCode=" + this.statusCode + ")";
      }

      @Override
      public int hashCode() {
         return this.statusCode.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else {
            return !(other instanceof MessageBusSchedulerService.MessageBusError messageBusError) ? false : this.statusCode == messageBusError.statusCode;
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/MessageBusSchedulerService$RetiredRequest;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "()V",
            "eds-communication-bike3"
      }
   )
   final class RetiredRequest extends ErrorResult {
      @NotNull
      public static final MessageBusSchedulerService.RetiredRequest INSTANCE = new MessageBusSchedulerService.RetiredRequest();

      private RetiredRequest() {
      }
   }
}
