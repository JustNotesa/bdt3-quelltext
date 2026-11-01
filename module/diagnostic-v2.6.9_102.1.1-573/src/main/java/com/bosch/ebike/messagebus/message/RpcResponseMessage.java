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
   d1 = "\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B0\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00028\u0000\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\fJ\t\u0010\u0018\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0005H\u00c6\u0003J\u000e\u0010\u001a\u001a\u00028\u0000H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0010J\u0019\u0010\u001b\u001a\u00020\tH\u00c6\u0003\u00f8\u0001\u0002\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u001c\u0010\u0013J\t\u0010\u001d\u001a\u00020\u000bH\u00c6\u0003JN\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00028\u00002\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u00c6\u0001\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u001f\u0010 J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$H\u00d6\u0003J\t\u0010%\u001a\u00020&H\u00d6\u0001J\t\u0010'\u001a\u00020(H\u00d6\u0001R\u0014\u0010\u0006\u001a\u00020\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0007\u001a\u00028\u0000X\u0096\u0004\u00a2\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u001f\u0010\b\u001a\u00020\tX\u0096\u0004\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b!\u00a8\u0006)",
   d2 = {
         "Lcom/bosch/ebike/messagebus/message/RpcResponseMessage;",
         "T",
         "Lcom/bosch/ebike/messagebus/message/ResponseMessage;",
         "Lcom/bosch/ebike/messagebus/message/Payloaded;",
         "source",
         "Lcom/bosch/ebike/messagebus/internal/Address;",
         "destination",
         "payload",
         "sequenceNumber",
         "Lkotlin/UByte;",
         "statusCode",
         "Lcom/bosch/ebike/messagebus/constants/ResponseMessageStatusCode;",
         "(Lcom/bosch/ebike/messagebus/internal/Address;Lcom/bosch/ebike/messagebus/internal/Address;Ljava/lang/Object;BLcom/bosch/ebike/messagebus/constants/ResponseMessageStatusCode;Lkotlin/jvm/internal/DefaultConstructorMarker;)V",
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
         "(Lcom/bosch/ebike/messagebus/internal/Address;Lcom/bosch/ebike/messagebus/internal/Address;Ljava/lang/Object;BLcom/bosch/ebike/messagebus/constants/ResponseMessageStatusCode;)Lcom/bosch/ebike/messagebus/message/RpcResponseMessage;",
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
public final class RpcResponseMessage<T> implements ResponseMessage, Payloaded<T> {
   @NotNull
   private final Address source;
   @NotNull
   private final Address destination;
   private final T payload;
   private final byte sequenceNumber;
   @NotNull
   private final ResponseMessageStatusCode statusCode;

   private RpcResponseMessage(Address source, Address destination, T payload, byte sequenceNumber, ResponseMessageStatusCode statusCode) {
      this.source = source;
      this.destination = destination;
      this.payload = (T)payload;
      this.sequenceNumber = sequenceNumber;
      this.statusCode = statusCode;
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
   public ResponseMessageStatusCode getStatusCode() {
      return this.statusCode;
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
   public final ResponseMessageStatusCode component5() {
      return this.getStatusCode();
   }

   @NotNull
   public final RpcResponseMessage<T> copy$VCFxOWM(
      @NotNull Address source, @NotNull Address destination, T payload, byte sequenceNumber, @NotNull ResponseMessageStatusCode statusCode
   ) {
      Intrinsics.checkNotNullParameter(source, "source");
      Intrinsics.checkNotNullParameter(destination, "destination");
      Intrinsics.checkNotNullParameter(statusCode, "statusCode");
      return new RpcResponseMessage<>(source, destination, payload, sequenceNumber, statusCode, null);
   }

   public static RpcResponseMessage copy$VCFxOWM$default(
      RpcResponseMessage this$0, Address source, Address destination, Object payload, byte sequenceNumber, ResponseMessageStatusCode statusCode, int mask, Object marker
   ) {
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

      if ((mask & 16) != 0) {
         statusCode = this$0.getStatusCode();
      }

      return this$0.copy$VCFxOWM(source, destination, payload, sequenceNumber, statusCode);
   }

   @NotNull
   @Override
   public String toString() {
      return "RpcResponseMessage(source="
         + this.getSource()
         + ", destination="
         + this.getDestination()
         + ", payload="
         + this.getPayload()
         + ", sequenceNumber="
         + KotlinBruecke.UByte_toString$impl(this.getSequenceNumber$w2LRezQ())
         + ", statusCode="
         + this.getStatusCode()
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.getSource().hashCode();
      result = result * 31 + this.getDestination().hashCode();
      result = result * 31 + (this.getPayload() == null ? 0 : this.getPayload().hashCode());
      result = result * 31 + KotlinBruecke.UByte_hashCode$impl(this.getSequenceNumber$w2LRezQ());
      return result * 31 + this.getStatusCode().hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof RpcResponseMessage)) {
         return false;
      } else {
         RpcResponseMessage otherMessage = (RpcResponseMessage)other;
         if (!Intrinsics.areEqual(this.getSource(), otherMessage.getSource())) {
            return false;
         } else if (!Intrinsics.areEqual(this.getDestination(), otherMessage.getDestination())) {
            return false;
         } else if (!Intrinsics.areEqual(this.getPayload(), otherMessage.getPayload())) {
            return false;
         } else {
            return this.getSequenceNumber$w2LRezQ() != otherMessage.getSequenceNumber$w2LRezQ() ? false : this.getStatusCode() == otherMessage.getStatusCode();
         }
      }
   }

   public RpcResponseMessage(
      Address source,
      Address destination,
      Object payload,
      byte sequenceNumber,
      ResponseMessageStatusCode statusCode,
      DefaultConstructorMarker $constructor_marker
   ) {
      this(source, destination, (T)payload, sequenceNumber, statusCode);
   }
}
