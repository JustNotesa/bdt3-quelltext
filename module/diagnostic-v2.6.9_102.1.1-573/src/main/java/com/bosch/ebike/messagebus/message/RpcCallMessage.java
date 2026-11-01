package com.bosch.ebike.messagebus.message;

import com.bosch.ebike.messagebus.constants.ResponseMessageStatusCode;
import com.bosch.ebike.messagebus.internal.Address;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinbruecke.KotlinBruecke;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B(\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00028\u0000\u0012\u0006\u0010\b\u001a\u00020\t\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0014\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0005H\u00c6\u0003J\u000e\u0010\u0016\u001a\u00028\u0000H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000eJ\u0019\u0010\u0017\u001a\u00020\tH\u00c6\u0003\u00f8\u0001\u0002\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u0018\u0010\u0011JD\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00028\u00002\b\b\u0002\u0010\b\u001a\u00020\tH\u00c6\u0001\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J'\u0010\u001c\u001a\b\u0012\u0004\u0012\u0002H!0 \"\u0004\b\u0001\u0010!2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\"\u001a\u0002H!\u00a2\u0006\u0002\u0010#J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'H\u00d6\u0003J\t\u0010(\u001a\u00020)H\u00d6\u0001J\t\u0010*\u001a\u00020+H\u00d6\u0001R\u0014\u0010\u0006\u001a\u00020\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0007\u001a\u00028\u0000X\u0096\u0004\u00a2\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u001f\u0010\b\u001a\u00020\tX\u0096\u0004\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\f\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b!\u00a8\u0006,",
   d2 = {
         "Lcom/bosch/ebike/messagebus/message/RpcCallMessage;",
         "T",
         "Lcom/bosch/ebike/messagebus/message/RequestMessage;",
         "Lcom/bosch/ebike/messagebus/message/Payloaded;",
         "source",
         "Lcom/bosch/ebike/messagebus/internal/Address;",
         "destination",
         "payload",
         "sequenceNumber",
         "Lkotlin/UByte;",
         "(Lcom/bosch/ebike/messagebus/internal/Address;Lcom/bosch/ebike/messagebus/internal/Address;Ljava/lang/Object;BLkotlin/jvm/internal/DefaultConstructorMarker;)V",
         "getDestination",
         "()Lcom/bosch/ebike/messagebus/internal/Address;",
         "getPayload",
         "()Ljava/lang/Object;",
         "Ljava/lang/Object;",
         "getSequenceNumber-w2LRezQ",
         "()B",
         "B",
         "getSource",
         "component1",
         "component2",
         "component3",
         "component4",
         "component4-w2LRezQ",
         "copy",
         "copy-jDvRwcg",
         "(Lcom/bosch/ebike/messagebus/internal/Address;Lcom/bosch/ebike/messagebus/internal/Address;Ljava/lang/Object;B)Lcom/bosch/ebike/messagebus/message/RpcCallMessage;",
         "createResponse",
         "Lcom/bosch/ebike/messagebus/message/ResponseMessage;",
         "statusCode",
         "Lcom/bosch/ebike/messagebus/constants/ResponseMessageStatusCode;",
         "Lcom/bosch/ebike/messagebus/message/RpcResponseMessage;",
         "R",
         "value",
         "(Lcom/bosch/ebike/messagebus/constants/ResponseMessageStatusCode;Ljava/lang/Object;)Lcom/bosch/ebike/messagebus/message/RpcResponseMessage;",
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
public final class RpcCallMessage<T> implements RequestMessage, Payloaded<T> {
   @NotNull
   private final Address source;
   @NotNull
   private final Address destination;
   private final T payload;
   private final byte sequenceNumber;

   private RpcCallMessage(Address source, Address destination, T payload, byte sequenceNumber) {
      this.source = source;
      this.destination = destination;
      this.payload = (T)payload;
      this.sequenceNumber = sequenceNumber;
   }

   @NotNull
   @Override
   public Address getSource() {
      return this.source;
   }

   @NotNull
   @Override
   public Address getDestination() {
      return this.destination;
   }

   @Override
   public T getPayload() {
      return this.payload;
   }

   @Override
   public byte getSequenceNumber$w2LRezQ() {
      return this.sequenceNumber;
   }

   @NotNull
   @Override
   public ResponseMessage createResponse(@NotNull ResponseMessageStatusCode statusCode) {
      Intrinsics.checkNotNullParameter(statusCode, "statusCode");
      if (statusCode == ResponseMessageStatusCode.SUCCESS) {
         String errorMessage = "Successful RPC response messages must specify a payload. Please use the overloaded function.";
         throw new IllegalArgumentException(errorMessage.toString());
      } else {
         return this.createResponse(statusCode, null);
      }
   }

   @NotNull
   public final <R> RpcResponseMessage<R> createResponse(@NotNull ResponseMessageStatusCode statusCode, R value) {
      Intrinsics.checkNotNullParameter(statusCode, "statusCode");
      Address responseSource = this.getDestination();
      Address responseDestination = this.getSource();
      byte responseSequenceNumber = this.getSequenceNumber$w2LRezQ();
      return new RpcResponseMessage(responseSource, responseDestination, value, responseSequenceNumber, statusCode, null);
   }

   @NotNull
   public final Address component1() {
      return this.getSource();
   }

   @NotNull
   public final Address component2() {
      return this.getDestination();
   }

   public final T component3() {
      return this.getPayload();
   }

   public final byte component4$w2LRezQ() {
      return this.getSequenceNumber$w2LRezQ();
   }

   @NotNull
   public final RpcCallMessage<T> copy$jDvRwcg(@NotNull Address source, @NotNull Address destination, T payload, byte sequenceNumber) {
      Intrinsics.checkNotNullParameter(source, "source");
      Intrinsics.checkNotNullParameter(destination, "destination");
      return new RpcCallMessage<>(source, destination, payload, sequenceNumber, null);
   }

   public static RpcCallMessage copy$jDvRwcg$default(RpcCallMessage this$0, Address source, Address destination, Object payload, byte sequenceNumber, int mask, Object marker) {
      if ((mask & 1) != 0) {
         source = this$0.getSource();
      }

      if ((mask & 2) != 0) {
         destination = this$0.getDestination();
      }

      if ((mask & 4) != 0) {
         payload = this$0.getPayload();
      }

      if ((mask & 8) != 0) {
         sequenceNumber = this$0.getSequenceNumber$w2LRezQ();
      }

      return this$0.copy$jDvRwcg(source, destination, payload, sequenceNumber);
   }

   @NotNull
   @Override
   public String toString() {
      return "RpcCallMessage(source="
         + this.getSource()
         + ", destination="
         + this.getDestination()
         + ", payload="
         + this.getPayload()
         + ", sequenceNumber="
         + KotlinBruecke.UByte_toString$impl(this.getSequenceNumber$w2LRezQ())
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.getSource().hashCode();
      result = result * 31 + this.getDestination().hashCode();
      result = result * 31 + (this.getPayload() == null ? 0 : this.getPayload().hashCode());
      return result * 31 + KotlinBruecke.UByte_hashCode$impl(this.getSequenceNumber$w2LRezQ());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof RpcCallMessage)) {
         return false;
      } else {
         RpcCallMessage otherMessage = (RpcCallMessage)other;
         if (!Intrinsics.areEqual(this.getSource(), otherMessage.getSource())) {
            return false;
         } else if (!Intrinsics.areEqual(this.getDestination(), otherMessage.getDestination())) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.getPayload(), otherMessage.getPayload()) ? false : this.getSequenceNumber$w2LRezQ() == otherMessage.getSequenceNumber$w2LRezQ();
         }
      }
   }

   public RpcCallMessage(Address source, Address destination, Object payload, byte sequenceNumber, DefaultConstructorMarker $constructor_marker) {
      this(source, destination, (T)payload, sequenceNumber);
   }
}
