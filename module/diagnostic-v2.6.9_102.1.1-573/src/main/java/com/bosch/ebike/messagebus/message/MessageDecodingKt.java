package com.bosch.ebike.messagebus.message;

import com.bosch.ebike.messagebus.constants.MessageType;
import com.bosch.ebike.messagebus.constants.ResponseMessageStatusCode;
import com.bosch.ebike.messagebus.internal.Address;
import com.bosch.ebike.messagebus.internal.BitManipulationExtensionKt;
import com.google.protobuf.MessageLite;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.UByte;
import kotlin.collections.CollectionsKt;
import kotlin.collections.UCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinbruecke.KotlinBruecke;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 2,
   xi = 48,
   d1 = "\u0000l\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u001d\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\b\n\u0010\u000b\u001a\u001d\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0002\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u000f\u0010\u0010\u001a\u001d\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\rH\u0002\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u0013\u0010\u0014\u001a\u001e\u0010\u0015\u001a\u00020\t2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\u0017H\u0002\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0018\u001a\u001e\u0010\u0019\u001a\u00020\t2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\u0017H\u0002\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0018\u001a\u001e\u0010\u001a\u001a\u00020\r2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\u0017H\u0002\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u001b\u001a\u001d\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\rH\u0002\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u001f\u0010 \u001a\u0019\u0010\u001c\u001a\u00020\u001d2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\u0017H\u0002\u00f8\u0001\u0000\u001a%\u0010!\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\r2\u0006\u0010#\u001a\u00020\rH\u0002\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\b$\u0010%\u001a\u0010\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)H\u0002\u001aI\u0010*\u001a\u00020+*\b\u0012\u0004\u0012\u00020\r0\u00172\u001e\u0010,\u001a\u001a\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020)0-2\u0014\b\u0002\u00100\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020'01\u00f8\u0001\u0000\u001a\u0015\u00102\u001a\u000203*\b\u0012\u0004\u0012\u00020\r0\u0017H\u0000\u00f8\u0001\u0000\"\u0013\u0010\u0000\u001a\u00020\u0001X\u0082T\u00f8\u0001\u0000\u00a2\u0006\u0004\n\u0002\u0010\u0002\"\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b\u00a1\u001e0\u0001\u00a8\u00064",
   d2 = {
         "ADDRESS_MASK_BIT",
         "Lkotlin/UInt;",
         "I",
         "SEQUENCE_MASK_BIT",
         "",
         "TYPE_MASK_BIT",
         "decodeAddress",
         "Lcom/bosch/ebike/messagebus/internal/Address;",
         "rawFullAddress",
         "Lkotlin/UShort;",
         "decodeAddress-xj2QHRw",
         "(S)Lcom/bosch/ebike/messagebus/internal/Address;",
         "decodeSequenceNumber",
         "Lkotlin/UByte;",
         "byte",
         "decodeSequenceNumber-7apg3OU",
         "(B)B",
         "decodeType",
         "Lcom/bosch/ebike/messagebus/constants/MessageType;",
         "decodeType-7apg3OU",
         "(B)Lcom/bosch/ebike/messagebus/constants/MessageType;",
         "getRawDestinationAddress",
         "rawData",
         "",
         "(Ljava/util/List;)S",
         "getRawSourceAddress",
         "getRawTypeAndSequence",
         "(Ljava/util/List;)B",
         "getStatusCode",
         "Lcom/bosch/ebike/messagebus/constants/ResponseMessageStatusCode;",
         "rawStatusCode",
         "getStatusCode-7apg3OU",
         "(B)Lcom/bosch/ebike/messagebus/constants/ResponseMessageStatusCode;",
         "makeRawFullAddress",
         "highAddress",
         "lowAddress",
         "makeRawFullAddress-YVftJsw",
         "(BB)S",
         "unWrap",
         "",
         "messageLite",
         "Lcom/google/protobuf/MessageLite;",
         "decodeToMessage",
         "Lcom/bosch/ebike/messagebus/message/Message;",
         "decodePayload",
         "Lkotlin/Function3;",
         "",
         "",
         "unwrapPayload",
         "Lkotlin/Function1;",
         "decodeToString",
         "",
         "MessageBus"
   }
)
public final class MessageDecodingKt {
   // REKONSTRUIERT aus Bytecode (Kotlin-WhenMappings, von Vineflower ausgelassen)
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] mapping = new int[com.bosch.ebike.messagebus.constants.MessageType.values().length];
         mapping[com.bosch.ebike.messagebus.constants.MessageType.READ.ordinal()] = 1;
         mapping[com.bosch.ebike.messagebus.constants.MessageType.READ_RESPONSE.ordinal()] = 2;
         mapping[com.bosch.ebike.messagebus.constants.MessageType.WRITE.ordinal()] = 3;
         mapping[com.bosch.ebike.messagebus.constants.MessageType.WRITE_RESPONSE.ordinal()] = 4;
         mapping[com.bosch.ebike.messagebus.constants.MessageType.SUBSCRIBE.ordinal()] = 5;
         mapping[com.bosch.ebike.messagebus.constants.MessageType.SUBSCRIBE_RESPONSE.ordinal()] = 6;
         mapping[com.bosch.ebike.messagebus.constants.MessageType.UNSUBSCRIBE.ordinal()] = 7;
         mapping[com.bosch.ebike.messagebus.constants.MessageType.UNSUBSCRIBE_RESPONSE.ordinal()] = 8;
         mapping[com.bosch.ebike.messagebus.constants.MessageType.RPC.ordinal()] = 9;
         mapping[com.bosch.ebike.messagebus.constants.MessageType.RPC_RESPONSE.ordinal()] = 10;
         $EnumSwitchMapping$0 = mapping;
      }
   }

   private static final int ADDRESS_MASK_BIT = 32767;
   private static final int SEQUENCE_MASK_BIT = 15;
   private static final int TYPE_MASK_BIT = 240;

   private static final Object unWrap(MessageLite messageLite) {
      return TypeUtilsKt.unwrap(messageLite);
   }

   @NotNull
   public static final Message decodeToMessage(
      @NotNull List<UByte> $this$decodeToMessage,
      @NotNull Function3<? super Address, ? super Boolean, byte[], ? extends MessageLite> decodePayload,
      @NotNull Function1<? super MessageLite, ? extends Object> unwrapPayload
   ) {
      Intrinsics.checkNotNullParameter($this$decodeToMessage, "<this>");
      Intrinsics.checkNotNullParameter(decodePayload, "decodePayload");
      Intrinsics.checkNotNullParameter(unwrapPayload, "unwrapPayload");
      List rawData = $this$decodeToMessage;
      short rawSource = getRawSourceAddress($this$decodeToMessage);
      Address source = decodeAddress$xj2QHRw(rawSource);
      if (BitManipulationExtensionKt.isMSBSet$xj2QHRw(rawSource)) {
         byte[] notifyPayloadDataRaw;
         if ($this$decodeToMessage.size() > 2) {
            byte[] notifyPayloadBytes = UCollectionsKt.toUByteArray(CollectionsKt.drop(rawData, 2));
            notifyPayloadDataRaw = Arrays.copyOf(notifyPayloadBytes, notifyPayloadBytes.length);
            Intrinsics.checkNotNullExpressionValue(notifyPayloadDataRaw, "copyOf(this, size)");
         } else {
            notifyPayloadDataRaw = new byte[0];
         }

         byte[] payloadData = notifyPayloadDataRaw;
         Object payload = unwrapPayload.invoke(decodePayload.invoke(source, true, payloadData));
         return new NotifyMessage<>(payload, source);
      } else {
         short rawDestination = getRawDestinationAddress($this$decodeToMessage);
         byte rawTypeAndSequence = getRawTypeAndSequence($this$decodeToMessage);
         MessageType type = decodeType$7apg3OU(rawTypeAndSequence);
         Address destination = decodeAddress$xj2QHRw(rawDestination);
         byte sequenceNumber = decodeSequenceNumber$7apg3OU(rawTypeAndSequence);
         ResponseMessageStatusCode statusCode = ResponseMessageStatusCode.SUCCESS;
         Object payload = null;
         boolean isMSBSet = BitManipulationExtensionKt.isMSBSet$xj2QHRw(rawDestination);
         if (MessageTypeExtensionsKt.isResponse(type)) {
            statusCode = isMSBSet ? ResponseMessageStatusCode.SUCCESS : getStatusCode(rawData);
         }

         if (MessageTypeExtensionsKt.hasPayload(type)) {
            int payloadDataOffset = 5;
            if (MessageTypeExtensionsKt.isResponse(type) && !isMSBSet) {
               payloadDataOffset++;
            }

            byte[] payloadDataRaw;
            if ($this$decodeToMessage.size() > payloadDataOffset) {
               byte[] payloadBytes = UCollectionsKt.toUByteArray(CollectionsKt.drop(rawData, payloadDataOffset));
               payloadDataRaw = Arrays.copyOf(payloadBytes, payloadBytes.length);
               Intrinsics.checkNotNullExpressionValue(payloadDataRaw, "copyOf(this, size)");
            } else {
               payloadDataRaw = new byte[0];
            }

            byte[] payloadData = payloadDataRaw;
            payload = unwrapPayload.invoke(
               decodePayload.invoke(MessageTypeExtensionsKt.isResponse(type) ? source : destination, MessageTypeExtensionsKt.isResponse(type), payloadData)
            );
         }

         Message decodedMessage;
         switch (MessageDecodingKt.WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
            case 1:
               decodedMessage = new ReadMessage(destination, sequenceNumber, source, null);
               break;
            case 2:
               decodedMessage = new ReadResponseMessage(payload, destination, statusCode, sequenceNumber, source, null);
               break;
            case 3:
               decodedMessage = new WriteMessage(payload, destination, sequenceNumber, source, null);
               break;
            case 4:
               decodedMessage = new WriteResponseMessage(destination, statusCode, sequenceNumber, source, null);
               break;
            case 5:
               decodedMessage = new SubscribeMessage(destination, sequenceNumber, source, null);
               break;
            case 6:
               decodedMessage = new SubscribeResponseMessage(destination, statusCode, sequenceNumber, source, null);
               break;
            case 7:
               decodedMessage = new UnSubscribeMessage(destination, sequenceNumber, source, null);
               break;
            case 8:
               decodedMessage = new UnSubscribeResponseMessage(destination, statusCode, sequenceNumber, source, null);
               break;
            case 9:
               decodedMessage = new RpcCallMessage(source, destination, payload, sequenceNumber, null);
               break;
            case 10:
               decodedMessage = new RpcResponseMessage(source, destination, payload, sequenceNumber, statusCode, null);
               break;
            default:
               String unsupportedTypeMessage = "Decoding of message type " + type + " is not supported yet.";
               throw new NotImplementedError("An operation is not implemented: " + unsupportedTypeMessage);
         }

         return decodedMessage;
      }
   }

   public static Message decodeToMessage$default(List rawData, Function3 decodePayload, Function1 unwrapPayload, int mask, Object marker) {
      if ((mask & 2) != 0) {
         unwrapPayload = MessageDecodingKt.decodeToMessage$1.INSTANCE;
      }

      return decodeToMessage(rawData, decodePayload, unwrapPayload);
   }

   private static final short getRawSourceAddress(List<UByte> rawData) {
      byte highAddress = KotlinBruecke.UByte_unbox$impl((UByte)rawData.get(0));
      byte lowAddress = KotlinBruecke.UByte_unbox$impl((UByte)rawData.get(1));
      return makeRawFullAddress$YVftJsw(highAddress, lowAddress);
   }

   private static final short getRawDestinationAddress(List<UByte> rawData) {
      byte highAddress = KotlinBruecke.UByte_unbox$impl((UByte)rawData.get(2));
      byte lowAddress = KotlinBruecke.UByte_unbox$impl((UByte)rawData.get(3));
      return makeRawFullAddress$YVftJsw(highAddress, lowAddress);
   }

   private static final byte getRawTypeAndSequence(List<UByte> rawData) {
      return KotlinBruecke.UByte_unbox$impl((UByte)rawData.get(4));
   }

   private static final short makeRawFullAddress$YVftJsw(byte highAddress, byte lowAddress) {
      return KotlinBruecke.UShort_constructor$impl(
         (short)(
            BitManipulationExtensionKt.shl$vckuEUM(KotlinBruecke.UShort_constructor$impl((short)(highAddress & 0xFF)), 8)
               | KotlinBruecke.UShort_constructor$impl((short)(lowAddress & 0xFF))
         )
      );
   }

   private static final Address decodeAddress$xj2QHRw(short rawFullAddress) {
      short rawAddress = KotlinBruecke.UShort_constructor$impl((short)(rawFullAddress & KotlinBruecke.UShort_constructor$impl((short)32767)));
      return Address.Companion.fromRawAddress$xj2QHRw(rawAddress);
   }

   private static final byte decodeSequenceNumber$7apg3OU(byte byte_) {
      return KotlinBruecke.UByte_constructor$impl((byte)(byte_ & KotlinBruecke.UByte_constructor$impl((byte)15)));
   }

   private static final MessageType decodeType$7apg3OU(byte byte_) {
      byte rawType = BitManipulationExtensionKt.shr$0ky7B_Q(
         KotlinBruecke.UByte_constructor$impl((byte)(byte_ & KotlinBruecke.UByte_constructor$impl((byte)240))), 4
      );
      return MessageType.Companion.fromValue$7apg3OU(rawType);
   }

   private static final ResponseMessageStatusCode getStatusCode(List<UByte> rawData) {
      return getStatusCode$7apg3OU(KotlinBruecke.UByte_unbox$impl((UByte)rawData.get(5)));
   }

   private static final ResponseMessageStatusCode getStatusCode$7apg3OU(byte rawStatusCode) {
      return ResponseMessageStatusCode.Companion.fromValue$7apg3OU(rawStatusCode);
   }

   @NotNull
   public static final String decodeToString(@NotNull List<UByte> $this$decodeToString) {
      Intrinsics.checkNotNullParameter($this$decodeToString, "<this>");
      byte[] bAry = new byte[$this$decodeToString.size()];
      Iterable $this$forEachIndexed$iv = $this$decodeToString;
      int index$iv = 0;

      for (Object item$iv : $this$forEachIndexed$iv) {
         int currentIndex = index$iv++;
         if (currentIndex < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         byte uByte = KotlinBruecke.UByte_unbox$impl((UByte)item$iv);
         int index = currentIndex;
         bAry[index] = uByte;
      }

      return new String(bAry, Charsets.UTF_8);
   }

   public static final Object access$unWrap(MessageLite messageLite) {
      return unWrap(messageLite);
   }

   // Standardwert von unwrapPayload: ::unWrap (Original-Bytecode: MessageDecodingKt$decodeToMessage$1)
   static final class decodeToMessage$1 extends FunctionReferenceImpl implements Function1 {
      public static final decodeToMessage$1 INSTANCE = new decodeToMessage$1();

      decodeToMessage$1() {
         super(1, MessageDecodingKt.class, "unWrap", "unWrap(Lcom/google/protobuf/MessageLite;)Ljava/lang/Object;", 1);
      }

      @Override
      public final Object invoke(Object p0) {
         Intrinsics.checkNotNullParameter(p0, "p0");
         return MessageDecodingKt.access$unWrap((MessageLite)p0);
      }
   }
}
