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
   d1 = "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B(\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0005H\u00c6\u0003J\u0019\u0010\u0014\u001a\u00020\u0007H\u00c6\u0003\u00f8\u0001\u0002\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u0015\u0010\rJ\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J>\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0003H\u00c6\u0001\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u00d6\u0003J\t\u0010\u001e\u001a\u00020\u001fH\u00d6\u0001J\t\u0010 \u001a\u00020!H\u00d6\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001f\u0010\u0006\u001a\u00020\u0007X\u0096\u0004\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0014\u0010\b\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b!\u00a8\u0006\"",
   d2 = {
         "Lcom/bosch/ebike/messagebus/message/UnSubscribeResponseMessage;",
         "Lcom/bosch/ebike/messagebus/message/ResponseMessage;",
         "destination",
         "Lcom/bosch/ebike/messagebus/internal/Address;",
         "statusCode",
         "Lcom/bosch/ebike/messagebus/constants/ResponseMessageStatusCode;",
         "sequenceNumber",
         "Lkotlin/UByte;",
         "source",
         "(Lcom/bosch/ebike/messagebus/internal/Address;Lcom/bosch/ebike/messagebus/constants/ResponseMessageStatusCode;BLcom/bosch/ebike/messagebus/internal/Address;Lkotlin/jvm/internal/DefaultConstructorMarker;)V",
         "getDestination",
         "()Lcom/bosch/ebike/messagebus/internal/Address;",
         "getSequenceNumber-w2LRezQ",
         "()B",
         "B",
         "getSource",
         "getStatusCode",
         "()Lcom/bosch/ebike/messagebus/constants/ResponseMessageStatusCode;",
         "component1",
         "component2",
         "component3",
         "component3-w2LRezQ",
         "component4",
         "copy",
         "copy-SpDDLgk",
         "(Lcom/bosch/ebike/messagebus/internal/Address;Lcom/bosch/ebike/messagebus/constants/ResponseMessageStatusCode;BLcom/bosch/ebike/messagebus/internal/Address;)Lcom/bosch/ebike/messagebus/message/UnSubscribeResponseMessage;",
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
public final class UnSubscribeResponseMessage implements ResponseMessage {
   @NotNull
   private final Address destination;
   @NotNull
   private final ResponseMessageStatusCode statusCode;
   private final byte sequenceNumber;
   @NotNull
   private final Address source;

   private UnSubscribeResponseMessage(Address destination, ResponseMessageStatusCode statusCode, byte sequenceNumber, Address source) {
      this.destination = destination;
      this.statusCode = statusCode;
      this.sequenceNumber = sequenceNumber;
      this.source = source;
   }

   @NotNull
   @Override
   public Address getDestination() {
      return this.destination;
   }

   @NotNull
   @Override
   public ResponseMessageStatusCode getStatusCode() {
      return this.statusCode;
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
   public final Address component1() {
      return this.getDestination();
   }

   @NotNull
   public final ResponseMessageStatusCode component2() {
      return this.getStatusCode();
   }

   public final byte component3$w2LRezQ() {
      return this.getSequenceNumber$w2LRezQ();
   }

   @NotNull
   public final Address component4() {
      return this.getSource();
   }

   @NotNull
   public final UnSubscribeResponseMessage copy$SpDDLgk(
      @NotNull Address destination, @NotNull ResponseMessageStatusCode statusCode, byte sequenceNumber, @NotNull Address source
   ) {
      Intrinsics.checkNotNullParameter(destination, "destination");
      Intrinsics.checkNotNullParameter(statusCode, "statusCode");
      Intrinsics.checkNotNullParameter(source, "source");
      return new UnSubscribeResponseMessage(destination, statusCode, sequenceNumber, source, null);
   }

   public static UnSubscribeResponseMessage copy$SpDDLgk$default(
      UnSubscribeResponseMessage $this, Address destination, ResponseMessageStatusCode statusCode, byte sequenceNumber, Address source, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         destination = $this.getDestination();
      }

      if ((mask & 2) != 0) {
         statusCode = $this.getStatusCode();
      }

      if ((mask & 4) != 0) {
         sequenceNumber = $this.getSequenceNumber$w2LRezQ();
      }

      if ((mask & 8) != 0) {
         source = $this.getSource();
      }

      return $this.copy$SpDDLgk(destination, statusCode, sequenceNumber, source);
   }

   @NotNull
   @Override
   public String toString() {
      return "UnSubscribeResponseMessage(destination="
         + this.getDestination()
         + ", statusCode="
         + this.getStatusCode()
         + ", sequenceNumber="
         + KotlinBruecke.UByte_toString$impl(this.getSequenceNumber$w2LRezQ())
         + ", source="
         + this.getSource()
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.getDestination().hashCode();
      result = result * 31 + this.getStatusCode().hashCode();
      result = result * 31 + KotlinBruecke.UByte_hashCode$impl(this.getSequenceNumber$w2LRezQ());
      return result * 31 + this.getSource().hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof UnSubscribeResponseMessage)) {
         return false;
      } else {
         UnSubscribeResponseMessage otherMessage = (UnSubscribeResponseMessage)other;
         if (!Intrinsics.areEqual(this.getDestination(), otherMessage.getDestination())) {
            return false;
         } else if (this.getStatusCode() != otherMessage.getStatusCode()) {
            return false;
         } else {
            return this.getSequenceNumber$w2LRezQ() != otherMessage.getSequenceNumber$w2LRezQ() ? false : Intrinsics.areEqual(this.getSource(), otherMessage.getSource());
         }
      }
   }

   public UnSubscribeResponseMessage(
      Address destination, ResponseMessageStatusCode statusCode, byte sequenceNumber, Address source, DefaultConstructorMarker $constructor_marker
   ) {
      this(destination, statusCode, sequenceNumber, source);
   }
}
