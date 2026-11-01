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
   d1 = "\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B \u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0007J\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\u0019\u0010\u000f\u001a\u00020\u0005H\u00c6\u0003\u00f8\u0001\u0002\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u0010\u0010\u000bJ\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J4\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003H\u00c6\u0001\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J'\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u001a0\u0019\"\u0004\b\u0000\u0010\u001a2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u0002H\u001a\u00a2\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u00d6\u0003J\t\u0010!\u001a\u00020\"H\u00d6\u0001J\t\u0010#\u001a\u00020$H\u00d6\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001f\u0010\u0004\u001a\u00020\u0005X\u0096\u0004\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0006\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\t\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b!\u00a8\u0006%",
   d2 = {
         "Lcom/bosch/ebike/messagebus/message/ReadMessage;",
         "Lcom/bosch/ebike/messagebus/message/RequestMessage;",
         "destination",
         "Lcom/bosch/ebike/messagebus/internal/Address;",
         "sequenceNumber",
         "Lkotlin/UByte;",
         "source",
         "(Lcom/bosch/ebike/messagebus/internal/Address;BLcom/bosch/ebike/messagebus/internal/Address;Lkotlin/jvm/internal/DefaultConstructorMarker;)V",
         "getDestination",
         "()Lcom/bosch/ebike/messagebus/internal/Address;",
         "getSequenceNumber-w2LRezQ",
         "()B",
         "B",
         "getSource",
         "component1",
         "component2",
         "component2-w2LRezQ",
         "component3",
         "copy",
         "copy-Zo7BePA",
         "(Lcom/bosch/ebike/messagebus/internal/Address;BLcom/bosch/ebike/messagebus/internal/Address;)Lcom/bosch/ebike/messagebus/message/ReadMessage;",
         "createResponse",
         "Lcom/bosch/ebike/messagebus/message/ResponseMessage;",
         "statusCode",
         "Lcom/bosch/ebike/messagebus/constants/ResponseMessageStatusCode;",
         "Lcom/bosch/ebike/messagebus/message/ReadResponseMessage;",
         "T",
         "value",
         "(Lcom/bosch/ebike/messagebus/constants/ResponseMessageStatusCode;Ljava/lang/Object;)Lcom/bosch/ebike/messagebus/message/ReadResponseMessage;",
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
public final class ReadMessage implements RequestMessage {
   @NotNull
   private final Address destination;
   private final byte sequenceNumber;
   @NotNull
   private final Address source;

   private ReadMessage(Address destination, byte sequenceNumber, Address source) {
      this.destination = destination;
      this.sequenceNumber = sequenceNumber;
      this.source = source;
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
   @Override
   public ResponseMessage createResponse(@NotNull ResponseMessageStatusCode statusCode) {
      Intrinsics.checkNotNullParameter(statusCode, "statusCode");
      if (statusCode == ResponseMessageStatusCode.SUCCESS) {
         String errorMessage = "Successful read response messages must specify a payload. Please use the overloaded function.";
         throw new IllegalArgumentException(errorMessage.toString());
      } else {
         return this.createResponse(statusCode, null);
      }
   }

   @NotNull
   public final <T> ReadResponseMessage<T> createResponse(@NotNull ResponseMessageStatusCode statusCode, T value) {
      Intrinsics.checkNotNullParameter(statusCode, "statusCode");
      Address destination = this.getDestination();
      Address source = this.getSource();
      byte sequenceNumber = this.getSequenceNumber$w2LRezQ();
      return new ReadResponseMessage<>(value, source, statusCode, sequenceNumber, destination, null);
   }

   @NotNull
   public final Address component1() {
      return this.getDestination();
   }

   public final byte component2$w2LRezQ() {
      return this.getSequenceNumber$w2LRezQ();
   }

   @NotNull
   public final Address component3() {
      return this.getSource();
   }

   @NotNull
   public final ReadMessage copy$Zo7BePA(@NotNull Address destination, byte sequenceNumber, @NotNull Address source) {
      Intrinsics.checkNotNullParameter(destination, "destination");
      Intrinsics.checkNotNullParameter(source, "source");
      return new ReadMessage(destination, sequenceNumber, source, null);
   }

   public static ReadMessage copy$Zo7BePA$default(ReadMessage $this, Address destination, byte sequenceNumber, Address source, int mask, Object marker) {
      if ((mask & 1) != 0) {
         destination = $this.getDestination();
      }

      if ((mask & 2) != 0) {
         sequenceNumber = $this.getSequenceNumber$w2LRezQ();
      }

      if ((mask & 4) != 0) {
         source = $this.getSource();
      }

      return $this.copy$Zo7BePA(destination, sequenceNumber, source);
   }

   @NotNull
   @Override
   public String toString() {
      return "ReadMessage(destination="
         + this.getDestination()
         + ", sequenceNumber="
         + KotlinBruecke.UByte_toString$impl(this.getSequenceNumber$w2LRezQ())
         + ", source="
         + this.getSource()
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.getDestination().hashCode();
      result = result * 31 + KotlinBruecke.UByte_hashCode$impl(this.getSequenceNumber$w2LRezQ());
      return result * 31 + this.getSource().hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ReadMessage)) {
         return false;
      } else {
         ReadMessage otherMessage = (ReadMessage)other;
         if (!Intrinsics.areEqual(this.getDestination(), otherMessage.getDestination())) {
            return false;
         } else {
            return this.getSequenceNumber$w2LRezQ() != otherMessage.getSequenceNumber$w2LRezQ() ? false : Intrinsics.areEqual(this.getSource(), otherMessage.getSource());
         }
      }
   }

   public ReadMessage(Address destination, byte sequenceNumber, Address source, DefaultConstructorMarker $constructor_marker) {
      this(destination, sequenceNumber, source);
   }
}
