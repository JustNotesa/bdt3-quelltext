package com.bosch.ebike.messagebus.message;

import com.bosch.ebike.messagebus.constants.MessageType;
import com.bosch.ebike.messagebus.constants.ResponseMessageStatusCode;
import com.bosch.ebike.messagebus.internal.Address;
import com.bosch.ebike.messagebus.internal.BitManipulationExtensionKt;
import com.google.protobuf.MessageLite;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.UByte;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinbruecke.KotlinBruecke;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 2,
   xi = 48,
   d1 = "\u0000F\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a!\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002\u00f8\u0001\u0000\u001a\u0019\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\b\u001a\u00020\tH\u0002\u00f8\u0001\u0000\u001a@\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\b\u001a\u00020\t2%\u0010\u000b\u001a!\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\fj\u0002`\u0012H\u0002\u00f8\u0001\u0000\u001a\u0019\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\b\u001a\u00020\tH\u0002\u00f8\u0001\u0000\u001a\u0019\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\b\u001a\u00020\tH\u0002\u00f8\u0001\u0000\u001a\u0019\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\b\u001a\u00020\tH\u0002\u00f8\u0001\u0000\u001a\u0018\u0010\u0016\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\tH\u0002\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0017\u001a<\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\t2'\b\u0002\u0010\u000b\u001a!\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\fj\u0002`\u0012\u00f8\u0001\u0000\u001a\n\u0010\u0019\u001a\u00020\u001a*\u00020\t*@\u0010\u001b\"\u001d\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\f2\u001d\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\f\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u001c",
   d2 = {
         "encodeAddress",
         "",
         "Lkotlin/UByte;",
         "address",
         "Lcom/bosch/ebike/messagebus/internal/Address;",
         "setMSB",
         "",
         "encodeDestinationAddress",
         "message",
         "Lcom/bosch/ebike/messagebus/message/Message;",
         "encodePayload",
         "payloadWrapper",
         "Lkotlin/Function1;",
         "",
         "Lkotlin/ParameterName;",
         "name",
         "value",
         "Lcom/google/protobuf/MessageLite;",
         "Lcom/bosch/ebike/messagebus/message/PayloadWrapper;",
         "encodeSourceAddress",
         "encodeStatus",
         "encodeTypeAndSequenceNumber",
         "getMessageTypeByte",
         "(Lcom/bosch/ebike/messagebus/message/Message;)B",
         "encodeMessage",
         "getMessageType",
         "Lcom/bosch/ebike/messagebus/constants/MessageType;",
         "PayloadWrapper",
         "MessageBus"
   }
)
public final class MessageEncodingKt {
   @NotNull
   public static final List<UByte> encodeMessage(@NotNull Message $this$encodeMessage, @NotNull Function1<Object, ? extends MessageLite> payloadWrapper) {
      Intrinsics.checkNotNullParameter($this$encodeMessage, "<this>");
      Intrinsics.checkNotNullParameter(payloadWrapper, "payloadWrapper");
      List encodedMessage = new ArrayList();
      if (getMessageType($this$encodeMessage) == MessageType.NOTIFY) {
         encodedMessage.addAll(encodeSourceAddress($this$encodeMessage));
         encodedMessage.addAll(encodePayload($this$encodeMessage, payloadWrapper));
      } else {
         encodedMessage.addAll(encodeSourceAddress($this$encodeMessage));
         encodedMessage.addAll(encodeDestinationAddress($this$encodeMessage));
         encodedMessage.addAll(encodeTypeAndSequenceNumber($this$encodeMessage));
         encodedMessage.addAll(encodeStatus($this$encodeMessage));
         encodedMessage.addAll(encodePayload($this$encodeMessage, payloadWrapper));
      }

      return encodedMessage;
   }

   public static List encodeMessage$default(Message $this$encodeMessage, Function1 payloadWrapper, int mask, Object marker) {
      if ((mask & 1) != 0) {
         payloadWrapper = MessageEncodingKt.encodeMessage$1.INSTANCE;
      }

      return encodeMessage($this$encodeMessage, payloadWrapper);
   }

   private static final List<UByte> encodeSourceAddress(Message message) {
      boolean isNotificationMessage = MessageType.NOTIFY == getMessageType(message);
      Address source = message.getSource();
      return encodeAddress(source, isNotificationMessage);
   }

   private static final List<UByte> encodeDestinationAddress(Message message) {
      Address destination = message instanceof Directed ? ((Directed)message).getDestination() : null;
      return destination == null
         ? new ArrayList<>()
         : encodeAddress(destination, !(message instanceof ResponseMessage) || ((ResponseMessage)message).getStatusCode() == ResponseMessageStatusCode.SUCCESS);
   }

   private static final List<UByte> encodeTypeAndSequenceNumber(Message message) {
      byte typeNibble = getMessageTypeByte(message);
      byte seqNibble = message instanceof Sequential ? ((Sequential)message).getSequenceNumber$w2LRezQ() : 0;
      UByte[] typeAndSequenceBytes = new UByte[]{KotlinBruecke.UByte_box$impl(BitManipulationExtensionKt.makeFromNibbles$YVftJsw(typeNibble, seqNibble))};
      return CollectionsKt.mutableListOf(typeAndSequenceBytes);
   }

   private static final List<UByte> encodeStatus(Message message) {
      if (message instanceof ResponseMessage && ((ResponseMessage)message).getStatusCode() != ResponseMessageStatusCode.SUCCESS) {
         UByte[] statusBytes = new UByte[]{KotlinBruecke.UByte_box$impl(((ResponseMessage)message).getStatusCode().getValue$w2LRezQ())};
         return CollectionsKt.mutableListOf(statusBytes);
      } else {
         return new ArrayList<>();
      }
   }

   private static final List<UByte> encodePayload(Message message, Function1<Object, ? extends MessageLite> payloadWrapper) {
      if (message instanceof Payloaded) {
         Object payload = ((Payloaded)message).getPayload();
         if (payload != null) {
            Object it = payload;
            if (it instanceof Unit) {
               return new ArrayList<>();
            }

            MessageLite wrapped = (MessageLite)payloadWrapper.invoke(it);
            byte[] wrappedBytes = wrapped.toByteArray();
            Intrinsics.checkNotNullExpressionValue(wrappedBytes, "wrapped.toByteArray()");
            return CollectionsKt.toList(KotlinBruecke.UByteArray_box$impl(KotlinBruecke.UByteArray_constructor$impl(wrappedBytes)));
         }
      }

      return new ArrayList<>();
   }

   private static final List<UByte> encodeAddress(Address address, boolean setMSB) {
      short encodedAddress = address.build$Mh2AYeg();
      byte addressHighByte = KotlinBruecke.UByte_constructor$impl(
         (byte)BitManipulationExtensionKt.ushr$vckuEUM(KotlinBruecke.UShort_constructor$impl((short)(encodedAddress & -256)), 8)
      );
      byte addressLowByte = KotlinBruecke.UByte_constructor$impl(
         (byte)KotlinBruecke.UShort_constructor$impl((short)(encodedAddress & KotlinBruecke.UShort_constructor$impl((short)255)))
      );
      if (setMSB) {
         addressHighByte = BitManipulationExtensionKt.setMSB$7apg3OU(addressHighByte);
      }

      UByte[] addressBytes = new UByte[]{KotlinBruecke.UByte_box$impl(addressHighByte), KotlinBruecke.UByte_box$impl(addressLowByte)};
      return CollectionsKt.mutableListOf(addressBytes);
   }

   @NotNull
   public static final MessageType getMessageType(@NotNull Message $this$getMessageType) {
      Intrinsics.checkNotNullParameter($this$getMessageType, "<this>");
      Message message = $this$getMessageType;
      MessageType messageType;
      if (message instanceof ReadMessage) {
         messageType = MessageType.READ;
      } else if (message instanceof ReadResponseMessage) {
         messageType = MessageType.READ_RESPONSE;
      } else if (message instanceof NotifyMessage) {
         messageType = MessageType.NOTIFY;
      } else if (message instanceof WriteMessage) {
         messageType = MessageType.WRITE;
      } else if (message instanceof WriteResponseMessage) {
         messageType = MessageType.WRITE_RESPONSE;
      } else if (message instanceof SubscribeMessage) {
         messageType = MessageType.SUBSCRIBE;
      } else if (message instanceof SubscribeResponseMessage) {
         messageType = MessageType.SUBSCRIBE_RESPONSE;
      } else if (message instanceof UnSubscribeMessage) {
         messageType = MessageType.UNSUBSCRIBE;
      } else if (message instanceof UnSubscribeResponseMessage) {
         messageType = MessageType.UNSUBSCRIBE_RESPONSE;
      } else if (message instanceof RpcCallMessage) {
         messageType = MessageType.RPC;
      } else {
         if (!(message instanceof RpcResponseMessage)) {
            String errorMessage = "Encoding messages of type " + $this$getMessageType.getClass() + " is not supported yet.";
            throw new NotImplementedError("An operation is not implemented: " + errorMessage);
         }

         messageType = MessageType.RPC_RESPONSE;
      }

      return messageType;
   }

   private static final byte getMessageTypeByte(Message message) {
      return getMessageType(message).getValue$w2LRezQ();
   }

   // Standardwert von payloadWrapper: TypeUtilsKt::wrap (Original-Bytecode: MessageEncodingKt$encodeMessage$1)
   static final class encodeMessage$1 extends FunctionReferenceImpl implements Function1 {
      public static final encodeMessage$1 INSTANCE = new encodeMessage$1();

      encodeMessage$1() {
         super(1, TypeUtilsKt.class, "wrap", "wrap(Ljava/lang/Object;)Lcom/google/protobuf/MessageLite;", 1);
      }

      @Override
      public final Object invoke(Object p0) {
         Intrinsics.checkNotNullParameter(p0, "p0");
         return TypeUtilsKt.wrap(p0);
      }
   }
}
