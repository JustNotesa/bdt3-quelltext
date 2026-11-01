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
   d1 = "\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B0\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\fJ\u000e\u0010\u0018\u001a\u00028\u0000H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0010J\t\u0010\u0019\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\bH\u00c6\u0003J\u0019\u0010\u001b\u001a\u00020\nH\u00c6\u0003\u00f8\u0001\u0002\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u001c\u0010\u0013J\t\u0010\u001d\u001a\u00020\u0006H\u00c6\u0003JN\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0004\u001a\u00028\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u0006H\u00c6\u0001\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u001f\u0010 J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$H\u00d6\u0003J\t\u0010%\u001a\u00020&H\u00d6\u0001J\t\u0010'\u001a\u00020(H\u00d6\u0001R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0004\u001a\u00028\u0000X\u0096\u0004\u00a2\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u001f\u0010\t\u001a\u00020\nX\u0096\u0004\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u000b\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b!\u00a8\u0006)",
   d2 = {
         "Lcom/bosch/ebike/messagebus/message/ReadResponseMessage;",
         "T",
         "Lcom/bosch/ebike/messagebus/message/ResponseMessage;",
         "Lcom/bosch/ebike/messagebus/message/Payloaded;",
         "payload",
         "destination",
         "Lcom/bosch/ebike/messagebus/internal/Address;",
         "statusCode",
         "Lcom/bosch/ebike/messagebus/constants/ResponseMessageStatusCode;",
         "sequenceNumber",
         "Lkotlin/UByte;",
         "source",
         "(Ljava/lang/Object;Lcom/bosch/ebike/messagebus/internal/Address;Lcom/bosch/ebike/messagebus/constants/ResponseMessageStatusCode;BLcom/bosch/ebike/messagebus/internal/Address;Lkotlin/jvm/internal/DefaultConstructorMarker;)V",
         "getDestination",
         "()Lcom/bosch/ebike/messagebus/internal/Address;",
         "getPayload",
         "()Ljava/lang/Object;",
         "Ljava/lang/Object;",
         "getSequenceNumber-w2LRezQ",
         "()B",
         "B",
         "getSource",
         "getStatusCode",
         "()Lcom/bosch/ebike/messagebus/constants/ResponseMessageStatusCode;",
         "component1",
         "component2",
         "component3",
         "component4",
         "component4-w2LRezQ",
         "component5",
         "copy",
         "copy-VCFxOWM",
         "(Ljava/lang/Object;Lcom/bosch/ebike/messagebus/internal/Address;Lcom/bosch/ebike/messagebus/constants/ResponseMessageStatusCode;BLcom/bosch/ebike/messagebus/internal/Address;)Lcom/bosch/ebike/messagebus/message/ReadResponseMessage;",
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
public final class ReadResponseMessage<T> implements ResponseMessage, Payloaded<T> {
   private final T payload;
   @NotNull
   private final Address destination;
   @NotNull
   private final ResponseMessageStatusCode statusCode;
   private final byte sequenceNumber;
   @NotNull
   private final Address source;

   private ReadResponseMessage(T payload, Address destination, ResponseMessageStatusCode statusCode, byte sequenceNumber, Address source) {
      this.payload = (T)payload;
      this.destination = destination;
      this.statusCode = statusCode;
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

   public final T component1() {
      return this.getPayload();
   }

   @NotNull
   public final Address component2() {
      return this.getDestination();
   }

   @NotNull
   public final ResponseMessageStatusCode component3() {
      return this.getStatusCode();
   }

   public final byte component4$w2LRezQ() {
      return this.getSequenceNumber$w2LRezQ();
   }

   @NotNull
   public final Address component5() {
      return this.getSource();
   }

   @NotNull
   public final ReadResponseMessage<T> copy$VCFxOWM(
      T payload, @NotNull Address destination, @NotNull ResponseMessageStatusCode statusCode, byte sequenceNumber, @NotNull Address source
   ) {
      Intrinsics.checkNotNullParameter(destination, "destination");
      Intrinsics.checkNotNullParameter(statusCode, "statusCode");
      Intrinsics.checkNotNullParameter(source, "source");
      return new ReadResponseMessage<>(payload, destination, statusCode, sequenceNumber, source, null);
   }

   public static ReadResponseMessage copy$VCFxOWM$default(
      ReadResponseMessage this$0, Object payload, Address destination, ResponseMessageStatusCode statusCode, byte sequenceNumber, Address source, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         payload = this$0.getPayload();
      }

      if ((mask & 2) != 0) {
         destination = this$0.getDestination();
      }

      if ((mask & 4) != 0) {
         statusCode = this$0.getStatusCode();
      }

      if ((mask & 8) != 0) {
         sequenceNumber = this$0.getSequenceNumber$w2LRezQ();
      }

      if ((mask & 16) != 0) {
         source = this$0.getSource();
      }

      return this$0.copy$VCFxOWM(payload, destination, statusCode, sequenceNumber, source);
   }

   @NotNull
   @Override
   public String toString() {
      return "ReadResponseMessage(payload="
         + this.getPayload()
         + ", destination="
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
      int result = this.getPayload() == null ? 0 : this.getPayload().hashCode();
      result = result * 31 + this.getDestination().hashCode();
      result = result * 31 + this.getStatusCode().hashCode();
      result = result * 31 + KotlinBruecke.UByte_hashCode$impl(this.getSequenceNumber$w2LRezQ());
      return result * 31 + this.getSource().hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ReadResponseMessage)) {
         return false;
      } else {
         ReadResponseMessage otherMessage = (ReadResponseMessage)other;
         if (!Intrinsics.areEqual(this.getPayload(), otherMessage.getPayload())) {
            return false;
         } else if (!Intrinsics.areEqual(this.getDestination(), otherMessage.getDestination())) {
            return false;
         } else if (this.getStatusCode() != otherMessage.getStatusCode()) {
            return false;
         } else {
            return this.getSequenceNumber$w2LRezQ() != otherMessage.getSequenceNumber$w2LRezQ() ? false : Intrinsics.areEqual(this.getSource(), otherMessage.getSource());
         }
      }
   }

   public ReadResponseMessage(
      Object payload,
      Address destination,
      ResponseMessageStatusCode statusCode,
      byte sequenceNumber,
      Address source,
      DefaultConstructorMarker $constructor_marker
   ) {
      this((T)payload, destination, statusCode, sequenceNumber, source);
   }
}
