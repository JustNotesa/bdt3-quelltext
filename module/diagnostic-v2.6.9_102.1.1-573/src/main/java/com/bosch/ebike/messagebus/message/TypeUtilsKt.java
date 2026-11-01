package com.bosch.ebike.messagebus.message;

import com.bosch.ebike.bes3.messagebus.BooleanMessage;
import com.bosch.ebike.bes3.messagebus.Int16Message;
import com.bosch.ebike.bes3.messagebus.Int32Message;
import com.bosch.ebike.bes3.messagebus.Int8Message;
import com.bosch.ebike.bes3.messagebus.Uint16Message;
import com.bosch.ebike.bes3.messagebus.Uint32Message;
import com.bosch.ebike.bes3.messagebus.Uint8Message;
import com.google.protobuf.Empty;
import com.google.protobuf.MessageLite;
import kotlin.Metadata;
import kotlin.UByte;
import kotlin.UInt;
import kotlin.UShort;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinbruecke.KotlinBruecke;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 2,
   xi = 48,
   d1 = "\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a\f\u0010\u0004\u001a\u00020\u0003*\u00020\u0001H\u0000\u00a8\u0006\u0005",
   d2 = {"wrap", "Lcom/google/protobuf/MessageLite;", "value", "", "unwrap", "MessageBus"}
)
public final class TypeUtilsKt {
   @NotNull
   public static final MessageLite wrap(@NotNull Object value) {
      Intrinsics.checkNotNullParameter(value, "value");
      Object valueToWrap = value;
      MessageLite wrappedMessage;
      if (valueToWrap instanceof Boolean) {
         wrappedMessage = BooleanMessage.newBuilder().setValue((Boolean)value).build();
         Intrinsics.checkNotNullExpressionValue(wrappedMessage, "newBuilder().setValue(value).build()");
         wrappedMessage = wrappedMessage;
      } else if (valueToWrap instanceof Byte) {
         wrappedMessage = Int8Message.newBuilder().setValue(((Number)value).byteValue()).build();
         Intrinsics.checkNotNullExpressionValue(wrappedMessage, "newBuilder().setValue(value.toInt()).build()");
         wrappedMessage = wrappedMessage;
      } else if (valueToWrap instanceof Integer) {
         wrappedMessage = Int32Message.newBuilder().setValue(((Number)value).intValue()).build();
         Intrinsics.checkNotNullExpressionValue(wrappedMessage, "newBuilder().setValue(value).build()");
         wrappedMessage = wrappedMessage;
      } else if (valueToWrap instanceof Short) {
         wrappedMessage = Int16Message.newBuilder().setValue(((Number)value).shortValue()).build();
         Intrinsics.checkNotNullExpressionValue(wrappedMessage, "newBuilder().setValue(value.toInt()).build()");
         wrappedMessage = wrappedMessage;
      } else if (valueToWrap instanceof UByte) {
         wrappedMessage = Uint8Message.newBuilder().setValue(KotlinBruecke.UByte_unbox$impl((UByte)value) & 255).build();
         Intrinsics.checkNotNullExpressionValue(wrappedMessage, "newBuilder().setValue(value.toInt()).build()");
         wrappedMessage = wrappedMessage;
      } else if (valueToWrap instanceof UInt) {
         wrappedMessage = Uint32Message.newBuilder().setValue(KotlinBruecke.UInt_unbox$impl((UInt)value)).build();
         Intrinsics.checkNotNullExpressionValue(wrappedMessage, "newBuilder().setValue(value.toInt()).build()");
         wrappedMessage = wrappedMessage;
      } else if (valueToWrap instanceof UShort) {
         wrappedMessage = Uint16Message.newBuilder().setValue(KotlinBruecke.UShort_unbox$impl((UShort)value) & 65535).build();
         Intrinsics.checkNotNullExpressionValue(wrappedMessage, "newBuilder().setValue(value.toInt()).build()");
         wrappedMessage = wrappedMessage;
      } else if (valueToWrap instanceof MessageLite) {
         wrappedMessage = (MessageLite)value;
      } else {
         if (!(valueToWrap instanceof Unit)) {
            throw new UnsupportedOperationException("unknown type " + value);
         }

         wrappedMessage = Empty.newBuilder().build();
         Intrinsics.checkNotNullExpressionValue(wrappedMessage, "newBuilder().build()");
         wrappedMessage = wrappedMessage;
      }

      return wrappedMessage;
   }

   @NotNull
   public static final Object unwrap(@NotNull MessageLite $this$unwrap) {
      Intrinsics.checkNotNullParameter($this$unwrap, "<this>");
      MessageLite messageToUnwrap = $this$unwrap;
      return messageToUnwrap instanceof BooleanMessage
         ? ((BooleanMessage)$this$unwrap).getValue()
         : (
            messageToUnwrap instanceof Int16Message
               ? (short)((Int16Message)$this$unwrap).getValue()
               : (
                  messageToUnwrap instanceof Int32Message
                     ? ((Int32Message)$this$unwrap).getValue()
                     : (
                        messageToUnwrap instanceof Int8Message
                           ? (byte)((Int8Message)$this$unwrap).getValue()
                           : (
                              messageToUnwrap instanceof Uint16Message
                                 ? KotlinBruecke.UShort_box$impl(KotlinBruecke.UShort_constructor$impl((short)((Uint16Message)$this$unwrap).getValue()))
                                 : (
                                    messageToUnwrap instanceof Uint32Message
                                       ? KotlinBruecke.UInt_box$impl(KotlinBruecke.UInt_constructor$impl(((Uint32Message)$this$unwrap).getValue()))
                                       : (
                                          messageToUnwrap instanceof Uint8Message
                                             ? KotlinBruecke.UByte_box$impl(KotlinBruecke.UByte_constructor$impl((byte)((Uint8Message)$this$unwrap).getValue()))
                                             : (messageToUnwrap instanceof Empty ? Unit.INSTANCE : $this$unwrap)
                                       )
                                 )
                           )
                     )
               )
         );
   }
}
