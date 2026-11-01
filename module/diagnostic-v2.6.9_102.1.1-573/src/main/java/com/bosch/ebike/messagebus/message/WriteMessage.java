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
   d1 = "\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B(\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0006\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\nJ\u000e\u0010\u0014\u001a\u00028\u0000H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000eJ\t\u0010\u0015\u001a\u00020\u0006H\u00c6\u0003J\u0019\u0010\u0016\u001a\u00020\bH\u00c6\u0003\u00f8\u0001\u0002\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u0017\u0010\u0011J\t\u0010\u0018\u001a\u00020\u0006H\u00c6\u0003JD\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0004\u001a\u00028\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0006H\u00c6\u0001\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#H\u00d6\u0003J\t\u0010$\u001a\u00020%H\u00d6\u0001J\t\u0010&\u001a\u00020'H\u00d6\u0001R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00028\u0000X\u0096\u0004\u00a2\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u001f\u0010\u0007\u001a\u00020\bX\u0096\u0004\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\t\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\f\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b!\u00a8\u0006(",
   d2 = {
         "Lcom/bosch/ebike/messagebus/message/WriteMessage;",
         "T",
         "Lcom/bosch/ebike/messagebus/message/RequestMessage;",
         "Lcom/bosch/ebike/messagebus/message/Payloaded;",
         "payload",
         "destination",
         "Lcom/bosch/ebike/messagebus/internal/Address;",
         "sequenceNumber",
         "Lkotlin/UByte;",
         "source",
         "(Ljava/lang/Object;Lcom/bosch/ebike/messagebus/internal/Address;BLcom/bosch/ebike/messagebus/internal/Address;Lkotlin/jvm/internal/DefaultConstructorMarker;)V",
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
         "component3-w2LRezQ",
         "component4",
         "copy",
         "copy-SpDDLgk",
         "(Ljava/lang/Object;Lcom/bosch/ebike/messagebus/internal/Address;BLcom/bosch/ebike/messagebus/internal/Address;)Lcom/bosch/ebike/messagebus/message/WriteMessage;",
         "createResponse",
         "Lcom/bosch/ebike/messagebus/message/WriteResponseMessage;",
         "statusCode",
         "Lcom/bosch/ebike/messagebus/constants/ResponseMessageStatusCode;",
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
public final class WriteMessage<T> implements RequestMessage, Payloaded<T> {
   private final T payload;
   @NotNull
   private final Address destination;
   private final byte sequenceNumber;
   @NotNull
   private final Address source;

   private WriteMessage(T payload, Address destination, byte sequenceNumber, Address source) {
      this.payload = (T)payload;
      this.destination = destination;
      this.sequenceNumber = sequenceNumber;
      this.source = source;
   }

   @Override
   public T getPayload() {
      return this.payload;
   }

   @NotNull
   @Override
   public Address getDestination() {
      return this.destination;
   }

   @Override
   public byte getSequenceNumber$w2LRezQ() {
      return this.sequenceNumber;
   }

   @NotNull
   @Override
   public Address getSource() {
      return this.source;
   }

   @NotNull
   public WriteResponseMessage createResponse(@NotNull ResponseMessageStatusCode statusCode) {
      Intrinsics.checkNotNullParameter(statusCode, "statusCode");
      Address responseSource = this.getDestination();
      Address responseDestination = this.getSource();
      byte responseSequenceNumber = this.getSequenceNumber$w2LRezQ();
      return new WriteResponseMessage(responseDestination, statusCode, responseSequenceNumber, responseSource, null);
   }

   public final T component1() {
      return this.getPayload();
   }

   @NotNull
   public final Address component2() {
      return this.getDestination();
   }

   public final byte component3$w2LRezQ() {
      return this.getSequenceNumber$w2LRezQ();
   }

   @NotNull
   public final Address component4() {
      return this.getSource();
   }

   @NotNull
   public final WriteMessage<T> copy$SpDDLgk(T payload, @NotNull Address destination, byte sequenceNumber, @NotNull Address source) {
      Intrinsics.checkNotNullParameter(destination, "destination");
      Intrinsics.checkNotNullParameter(source, "source");
      return new WriteMessage<>(payload, destination, sequenceNumber, source, null);
   }

   public static WriteMessage copy$SpDDLgk$default(WriteMessage this$0, Object payload, Address destination, byte sequenceNumber, Address source, int mask, Object marker) {
      if ((mask & 1) != 0) {
         payload = this$0.getPayload();
      }

      if ((mask & 2) != 0) {
         destination = this$0.getDestination();
      }

      if ((mask & 4) != 0) {
         sequenceNumber = this$0.getSequenceNumber$w2LRezQ();
      }

      if ((mask & 8) != 0) {
         source = this$0.getSource();
      }

      return this$0.copy$SpDDLgk(payload, destination, sequenceNumber, source);
   }

   @NotNull
   @Override
   public String toString() {
      return "WriteMessage(payload="
         + this.getPayload()
         + ", destination="
         + this.getDestination()
         + ", sequenceNumber="
         + KotlinBruecke.UByte_toString$impl(this.getSequenceNumber$w2LRezQ())
         + ", source="
         + this.getSource()
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.getPayload() == null ? 0 : this.getPayload().hashCode();
      result = result * 31 + this.getDestination().hashCode();
      result = result * 31 + KotlinBruecke.UByte_hashCode$impl(this.getSequenceNumber$w2LRezQ());
      return result * 31 + this.getSource().hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof WriteMessage)) {
         return false;
      } else {
         WriteMessage otherMessage = (WriteMessage)other;
         if (!Intrinsics.areEqual(this.getPayload(), otherMessage.getPayload())) {
            return false;
         } else if (!Intrinsics.areEqual(this.getDestination(), otherMessage.getDestination())) {
            return false;
         } else {
            return this.getSequenceNumber$w2LRezQ() != otherMessage.getSequenceNumber$w2LRezQ() ? false : Intrinsics.areEqual(this.getSource(), otherMessage.getSource());
         }
      }
   }

   public WriteMessage(Object payload, Address destination, byte sequenceNumber, Address source, DefaultConstructorMarker $constructor_marker) {
      this((T)payload, destination, sequenceNumber, source);
   }
}
