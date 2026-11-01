package com.bosch.ebike.diagnostic.communication.bike3.lbtp.impl;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Optional;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinbruecke.KotlinBruecke;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties({"serializedLength", "subSerializedLength"})
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00152\u00020\u0001:\b\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001bB\u000f\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH&J\u000e\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013R\u0011\u0010\u0005\u001a\u00020\u00068F\u00a2\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0012\u0010\t\u001a\u00020\u0006X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\n\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u0082\u0001\u0006\u001c\u001d\u001e\u001f !\u00a8\u0006\"",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage;",
         "",
         "type",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpType;",
         "(Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpType;)V",
         "serializedLength",
         "",
         "getSerializedLength",
         "()I",
         "subSerializedLength",
         "getSubSerializedLength",
         "getType",
         "()Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpType;",
         "doSerialize",
         "Ljava/nio/ByteBuffer;",
         "buffer",
         "serialize",
         "",
         "order",
         "Ljava/nio/ByteOrder;",
         "Accept",
         "Companion",
         "Completed",
         "HasResourceId",
         "Interrupt",
         "Payload",
         "Pull",
         "Push",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage$Accept;",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage$Completed;",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage$Interrupt;",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage$Payload;",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage$Pull;",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage$Push;",
         "eds-communication-bike3"
   }
)
public abstract sealed class LbtpMessage
   permits LbtpMessage.Accept,
   LbtpMessage.Completed,
   LbtpMessage.Interrupt,
   LbtpMessage.Payload,
   LbtpMessage.Pull,
   LbtpMessage.Push {
   @NotNull
   public static final LbtpMessage.Companion Companion = new LbtpMessage.Companion(null);
   @NotNull
   private final LbtpType type;

   private LbtpMessage(LbtpType type) {
      this.type = type;
   }

   @NotNull
   public final LbtpType getType() {
      return this.type;
   }

   public final int getSerializedLength() {
      return 1 + this.getSubSerializedLength();
   }

   public abstract int getSubSerializedLength();

   @NotNull
   public final byte[] serialize(@NotNull ByteOrder order) {
      Intrinsics.checkNotNullParameter(order, "order");
      ByteBuffer buf = ByteBuffer.allocate(this.getSerializedLength()).order(order);
      Intrinsics.checkNotNullExpressionValue(buf, "buf");
      this.serialize(buf);
      byte[] bytes = buf.array();
      Intrinsics.checkNotNullExpressionValue(bytes, "buf.array()");
      return bytes;
   }

   @NotNull
   public final ByteBuffer serialize(@NotNull ByteBuffer buffer) {
      Intrinsics.checkNotNullParameter(buffer, "buffer");
      buffer.put(this.type.getRepr$w2LRezQ());
      return this.doSerialize(buffer);
   }

   @NotNull
   public abstract ByteBuffer doSerialize(@NotNull ByteBuffer buffer);

   public LbtpMessage(LbtpType type, DefaultConstructorMarker $constructor_marker) {
      this(type);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0006B\u0010\u0012\u0006\u0010\u0002\u001a\u00020\u0007\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\bJ\u0019\u0010\u000e\u001a\u00020\u0007H\u00c6\u0003\u00f8\u0001\u0002\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u000f\u0010\nJ \u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0007H\u00c6\u0001\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0016J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005H\u00d6\u0003J\t\u0010\u0019\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u001a\u001a\u00020\u001bH\u00d6\u0001R\u001c\u0010\u0002\u001a\u00020\u0007\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u0003X\u0096D\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b!\u00a8\u0006\u001c",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage$Accept;",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage;",
            "offset",
            "",
            "thisIsAJavaCall",
            "",
            "(ILjava/lang/Object;)V",
            "Lkotlin/UInt;",
            "(ILkotlin/jvm/internal/DefaultConstructorMarker;)V",
            "getOffset-pVg5ArA",
            "()I",
            "I",
            "subSerializedLength",
            "getSubSerializedLength",
            "component1",
            "component1-pVg5ArA",
            "copy",
            "copy-WZ4Q5Ns",
            "(I)Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage$Accept;",
            "doSerialize",
            "Ljava/nio/ByteBuffer;",
            "buffer",
            "equals",
            "",
            "other",
            "hashCode",
            "toString",
            "",
            "eds-communication-bike3"
      }
   )
   public static final class Accept extends LbtpMessage {
      private final int offset;
      private final int subSerializedLength;

      private Accept(int offset) {
         super(LbtpType.Accept, null);
         this.offset = offset;
         this.subSerializedLength = 4;
      }

      public final int getOffset$pVg5ArA() {
         return this.offset;
      }

      public Accept(int offset, @Nullable Object thisIsAJavaCall) {
         this(KotlinBruecke.UInt_constructor$impl(offset), (DefaultConstructorMarker)null);
      }

      @Override
      public int getSubSerializedLength() {
         return this.subSerializedLength;
      }

      @NotNull
      @Override
      public ByteBuffer doSerialize(@NotNull ByteBuffer buffer) {
         Intrinsics.checkNotNullParameter(buffer, "buffer");
         buffer.putInt(this.offset);
         return buffer;
      }

      public final int component1$pVg5ArA() {
         return this.offset;
      }

      @NotNull
      public final LbtpMessage.Accept copy$WZ4Q5Ns(int offset) {
         return new LbtpMessage.Accept(offset, (DefaultConstructorMarker)null);
      }

      public static LbtpMessage.Accept copy$WZ4Q5Ns$default(LbtpMessage.Accept accept, int offset, int mask, Object marker) {
         if ((mask & 1) != 0) {
            offset = accept.offset;
         }

         return accept.copy$WZ4Q5Ns(offset);
      }

      @NotNull
      @Override
      public String toString() {
         return "Accept(offset=" + KotlinBruecke.UInt_toString$impl(this.offset) + ")";
      }

      @Override
      public int hashCode() {
         return KotlinBruecke.UInt_hashCode$impl(this.offset);
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else {
            return !(other instanceof LbtpMessage.Accept otherAccept) ? false : this.offset == otherAccept.offset;
         }
      }

      public Accept(int offset, DefaultConstructorMarker $constructor_marker) {
         this(offset);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\u0006\u0010\u0005\u001a\u00020\u0006J\f\u0010\t\u001a\u00020\n*\u00020\u0006H\u0002\u00a8\u0006\u000b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage$Companion;",
            "",
            "()V",
            "deserialize",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage;",
            "buffer",
            "Ljava/nio/ByteBuffer;",
            "deserializeOptional",
            "Ljava/util/Optional;",
            "remainingToByteArray",
            "",
            "eds-communication-bike3"
      }
   )
   public static final class Companion {
   // REKONSTRUIERT aus Bytecode (Kotlin-WhenMappings, von Vineflower ausgelassen)
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] switchMapping = new int[com.bosch.ebike.diagnostic.communication.bike3.lbtp.impl.LbtpType.values().length];
         switchMapping[com.bosch.ebike.diagnostic.communication.bike3.lbtp.impl.LbtpType.Push.ordinal()] = 1;
         switchMapping[com.bosch.ebike.diagnostic.communication.bike3.lbtp.impl.LbtpType.Pull.ordinal()] = 2;
         switchMapping[com.bosch.ebike.diagnostic.communication.bike3.lbtp.impl.LbtpType.Accept.ordinal()] = 3;
         switchMapping[com.bosch.ebike.diagnostic.communication.bike3.lbtp.impl.LbtpType.Payload.ordinal()] = 4;
         switchMapping[com.bosch.ebike.diagnostic.communication.bike3.lbtp.impl.LbtpType.Completed.ordinal()] = 5;
         switchMapping[com.bosch.ebike.diagnostic.communication.bike3.lbtp.impl.LbtpType.Interrupt.ordinal()] = 6;
         $EnumSwitchMapping$0 = switchMapping;
      }
   }

      private Companion() {
      }

      @NotNull
      public final Optional<LbtpMessage> deserializeOptional(@NotNull ByteBuffer buffer) {
         Intrinsics.checkNotNullParameter(buffer, "buffer");
         LbtpMessage message = this.deserialize(buffer);
         Optional optional;
         if (message != null) {
            LbtpMessage it = message;
            optional = Optional.of(it);
         } else {
            optional = null;
         }

         if (optional == null) {
            optional = Optional.empty();
            Intrinsics.checkNotNullExpressionValue(optional, "empty()");
         }

         return optional;
      }

      @Nullable
      public final LbtpMessage deserialize(@NotNull ByteBuffer buffer) {
         Intrinsics.checkNotNullParameter(buffer, "buffer");
         LbtpType decodedType = LbtpType.Companion.decode$7apg3OU(KotlinBruecke.UByte_constructor$impl(buffer.get()));
         // WhenMappings liegt in Companion; der einfache Name vermeidet die Mehrdeutigkeit mit dem Feld LbtpMessage.Companion
         return switch (decodedType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[decodedType.ordinal()]) {
            case -1 -> null;
            default -> throw new NoWhenBranchMatchedException();
            case 1 -> {
               byte version = KotlinBruecke.UByte_constructor$impl(buffer.get());
               short dataPointId = KotlinBruecke.UShort_constructor$impl(buffer.getShort());
               int size = KotlinBruecke.UInt_constructor$impl(buffer.getInt());
               byte resourceIdLength = KotlinBruecke.UByte_constructor$impl(buffer.get());
               LbtpMessage.Push push;
               if (Intrinsics.compare(KotlinBruecke.UByte_constructor$impl((byte)buffer.remaining()) & 255, resourceIdLength & 255) < 0) {
                  push = (LbtpMessage.Push)null;
               } else {
                  byte[] resourceIdArray = new byte[resourceIdLength & 0xFF];
                  buffer.get(resourceIdArray);
                  String resourceId = StringsKt.decodeToString(resourceIdArray);
                  push = new LbtpMessage.Push(version, dataPointId, size, resourceIdLength, resourceId, null);
               }

               yield push;
            }
            case 2 -> {
               byte version = KotlinBruecke.UByte_constructor$impl(buffer.get());
               short dataPointId = KotlinBruecke.UShort_constructor$impl(buffer.getShort());
               int offset = KotlinBruecke.UInt_constructor$impl(buffer.getInt());
               byte resourceIdLength = KotlinBruecke.UByte_constructor$impl(buffer.get());
               LbtpMessage.Pull pull;
               if (Intrinsics.compare(KotlinBruecke.UByte_constructor$impl((byte)buffer.remaining()) & 255, resourceIdLength & 255) < 0) {
                  pull = (LbtpMessage.Pull)null;
               } else {
                  byte[] resourceIdArray = new byte[resourceIdLength & 0xFF];
                  buffer.get(resourceIdArray);
                  String resourceId = StringsKt.decodeToString(resourceIdArray);
                  pull = new LbtpMessage.Pull(version, dataPointId, offset, resourceIdLength, resourceId, null);
               }

               yield pull;
            }
            case 3 -> (LbtpMessage)(new LbtpMessage.Accept(KotlinBruecke.UInt_constructor$impl(buffer.getInt()), (DefaultConstructorMarker)null));
            case 4 -> (LbtpMessage)(new LbtpMessage.Payload(this.remainingToByteArray(buffer)));
            case 5 -> (LbtpMessage)(new LbtpMessage.Completed(KotlinBruecke.UInt_constructor$impl(buffer.getInt()), (DefaultConstructorMarker)null));
            case 6 -> {
               StatusCode statusCode = StatusCode.Companion.decode$7apg3OU(KotlinBruecke.UByte_constructor$impl(buffer.get()));
               LbtpMessage.Interrupt interrupt;
               if (statusCode != null) {
                  StatusCode it = statusCode;
                  interrupt = new LbtpMessage.Interrupt(it);
               } else {
                  interrupt = null;
               }

               yield interrupt;
            }
         };
      }

      private final byte[] remainingToByteArray(ByteBuffer $this$remainingToByteArray) {
         byte[] it = new byte[$this$remainingToByteArray.remaining()];
         $this$remainingToByteArray.get(it);
         return it;
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0006B\u0010\u0012\u0006\u0010\u0002\u001a\u00020\u0007\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\bJ\u0019\u0010\u000e\u001a\u00020\u0007H\u00c6\u0003\u00f8\u0001\u0002\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u000f\u0010\nJ \u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0007H\u00c6\u0001\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0016J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005H\u00d6\u0003J\t\u0010\u0019\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u001a\u001a\u00020\u001bH\u00d6\u0001R\u001c\u0010\u0002\u001a\u00020\u0007\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u0003X\u0096D\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b!\u00a8\u0006\u001c",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage$Completed;",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage;",
            "size",
            "",
            "thisIsAJavaCall",
            "",
            "(ILjava/lang/Object;)V",
            "Lkotlin/UInt;",
            "(ILkotlin/jvm/internal/DefaultConstructorMarker;)V",
            "getSize-pVg5ArA",
            "()I",
            "I",
            "subSerializedLength",
            "getSubSerializedLength",
            "component1",
            "component1-pVg5ArA",
            "copy",
            "copy-WZ4Q5Ns",
            "(I)Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage$Completed;",
            "doSerialize",
            "Ljava/nio/ByteBuffer;",
            "buffer",
            "equals",
            "",
            "other",
            "hashCode",
            "toString",
            "",
            "eds-communication-bike3"
      }
   )
   public static final class Completed extends LbtpMessage {
      private final int size;
      private final int subSerializedLength;

      private Completed(int size) {
         super(LbtpType.Completed, null);
         this.size = size;
         this.subSerializedLength = 4;
      }

      public final int getSize$pVg5ArA() {
         return this.size;
      }

      public Completed(int size, @Nullable Object thisIsAJavaCall) {
         this(KotlinBruecke.UInt_constructor$impl(size), (DefaultConstructorMarker)null);
      }

      @Override
      public int getSubSerializedLength() {
         return this.subSerializedLength;
      }

      @NotNull
      @Override
      public ByteBuffer doSerialize(@NotNull ByteBuffer buffer) {
         Intrinsics.checkNotNullParameter(buffer, "buffer");
         buffer.putInt(this.size);
         return buffer;
      }

      public final int component1$pVg5ArA() {
         return this.size;
      }

      @NotNull
      public final LbtpMessage.Completed copy$WZ4Q5Ns(int size) {
         return new LbtpMessage.Completed(size, (DefaultConstructorMarker)null);
      }

      public static LbtpMessage.Completed copy$WZ4Q5Ns$default(LbtpMessage.Completed completed, int size, int mask, Object marker) {
         if ((mask & 1) != 0) {
            size = completed.size;
         }

         return completed.copy$WZ4Q5Ns(size);
      }

      @NotNull
      @Override
      public String toString() {
         return "Completed(size=" + KotlinBruecke.UInt_toString$impl(this.size) + ")";
      }

      @Override
      public int hashCode() {
         return KotlinBruecke.UInt_hashCode$impl(this.size);
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else {
            return !(other instanceof LbtpMessage.Completed otherCompleted) ? false : this.size == otherCompleted.size;
         }
      }

      public Completed(int size, DefaultConstructorMarker $constructor_marker) {
         this(size);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage$HasResourceId;",
            "",
            "resourceId",
            "",
            "getResourceId",
            "()Ljava/lang/String;",
            "eds-communication-bike3"
      }
   )
   public interface HasResourceId {
      @NotNull
      String getResourceId();
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\bH\u00d6\u0001J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\bX\u0096D\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0017",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage$Interrupt;",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage;",
            "statusCode",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/StatusCode;",
            "(Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/StatusCode;)V",
            "getStatusCode",
            "()Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/StatusCode;",
            "subSerializedLength",
            "",
            "getSubSerializedLength",
            "()I",
            "component1",
            "copy",
            "doSerialize",
            "Ljava/nio/ByteBuffer;",
            "buffer",
            "equals",
            "",
            "other",
            "",
            "hashCode",
            "toString",
            "",
            "eds-communication-bike3"
      }
   )
   public static final class Interrupt extends LbtpMessage {
      @NotNull
      private final StatusCode statusCode;
      private final int subSerializedLength;

      public Interrupt(@NotNull StatusCode statusCode) {
         super(LbtpType.Interrupt, null);
         Intrinsics.checkNotNullParameter(statusCode, "statusCode");
         this.statusCode = statusCode;
         this.subSerializedLength = 1;
      }

      @NotNull
      public final StatusCode getStatusCode() {
         return this.statusCode;
      }

      @Override
      public int getSubSerializedLength() {
         return this.subSerializedLength;
      }

      @NotNull
      @Override
      public ByteBuffer doSerialize(@NotNull ByteBuffer buffer) {
         Intrinsics.checkNotNullParameter(buffer, "buffer");
         buffer.put(this.statusCode.getRepr$w2LRezQ());
         return buffer;
      }

      @NotNull
      public final StatusCode component1() {
         return this.statusCode;
      }

      @NotNull
      public final LbtpMessage.Interrupt copy(@NotNull StatusCode statusCode) {
         Intrinsics.checkNotNullParameter(statusCode, "statusCode");
         return new LbtpMessage.Interrupt(statusCode);
      }

      public static LbtpMessage.Interrupt copy$default(LbtpMessage.Interrupt interrupt, StatusCode statusCode, int mask, Object marker) {
         if ((mask & 1) != 0) {
            statusCode = interrupt.statusCode;
         }

         return interrupt.copy(statusCode);
      }

      @NotNull
      @Override
      public String toString() {
         return "Interrupt(statusCode=" + this.statusCode + ")";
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
            return !(other instanceof LbtpMessage.Interrupt otherInterrupt) ? false : this.statusCode == otherInterrupt.statusCode;
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0096\u0002J\b\u0010\u0014\u001a\u00020\bH\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0017",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage$Payload;",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage;",
            "data",
            "",
            "([B)V",
            "getData",
            "()[B",
            "subSerializedLength",
            "",
            "getSubSerializedLength",
            "()I",
            "component1",
            "copy",
            "doSerialize",
            "Ljava/nio/ByteBuffer;",
            "buffer",
            "equals",
            "",
            "other",
            "",
            "hashCode",
            "toString",
            "",
            "eds-communication-bike3"
      }
   )
   public static final class Payload extends LbtpMessage {
      @NotNull
      private final byte[] data;
      private final int subSerializedLength;

      public Payload(@NotNull byte[] data) {
         super(LbtpType.Payload, null);
         Intrinsics.checkNotNullParameter(data, "data");
         this.data = data;
         this.subSerializedLength = this.data.length;
      }

      @NotNull
      public final byte[] getData() {
         return this.data;
      }

      @Override
      public int getSubSerializedLength() {
         return this.subSerializedLength;
      }

      @NotNull
      @Override
      public ByteBuffer doSerialize(@NotNull ByteBuffer buffer) {
         Intrinsics.checkNotNullParameter(buffer, "buffer");
         buffer.put(this.data);
         return buffer;
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         }

         if (!Intrinsics.areEqual(this.getClass(), other != null ? other.getClass() : null)) {
            return false;
         }

         Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.bike3.lbtp.impl.LbtpMessage.Payload");
         return !Arrays.equals(this.data, ((LbtpMessage.Payload)other).data)
            ? false
            : this.getSubSerializedLength() == ((LbtpMessage.Payload)other).getSubSerializedLength();
      }

      @Override
      public int hashCode() {
         int result = Arrays.hashCode(this.data);
         return 31 * result + this.getSubSerializedLength();
      }

      @NotNull
      @Override
      public String toString() {
         return "Payload(data="
            + KotlinBruecke.ArraysKt_joinToString$default(this.data, null, null, null, 50, null, null, 55, null)
            + ", subSerializedLength="
            + this.getSubSerializedLength()
            + ")";
      }

      @NotNull
      public final byte[] component1() {
         return this.data;
      }

      @NotNull
      public final LbtpMessage.Payload copy(@NotNull byte[] data) {
         Intrinsics.checkNotNullParameter(data, "data");
         return new LbtpMessage.Payload(data);
      }

      public static LbtpMessage.Payload copy$default(LbtpMessage.Payload payload, byte[] data, int mask, Object marker) {
         if ((mask & 1) != 0) {
            data = payload.data;
         }

         return payload.copy(data);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B0\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u000b\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\fJ\u0019\u0010\u001c\u001a\u00020\u0004H\u00c6\u0003\u00f8\u0001\u0002\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u001d\u0010\u0016J\u0019\u0010\u001e\u001a\u00020\u0006H\u00c6\u0003\u00f8\u0001\u0002\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u001f\u0010\u000eJ\u0019\u0010 \u001a\u00020\bH\u00c6\u0003\u00f8\u0001\u0002\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\b!\u0010\u0011J\u0019\u0010\"\u001a\u00020\u0004H\u00c6\u0003\u00f8\u0001\u0002\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\b#\u0010\u0016J\t\u0010$\u001a\u00020\u000bH\u00c6\u0003JH\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u000bH\u00c6\u0001\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020)H\u0016J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010.H\u00d6\u0003J\t\u0010/\u001a\u00020\u0019H\u00d6\u0001J\t\u00100\u001a\u00020\u000bH\u00d6\u0001R\u001c\u0010\u0005\u001a\u00020\u0006\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0007\u001a\u00020\b\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\t\u001a\u00020\u0004\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u0019X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u001c\u0010\u0003\u001a\u00020\u0004\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u001b\u0010\u0016\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b!\u00a8\u00061",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage$Pull;",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage;",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage$HasResourceId;",
            "version",
            "Lkotlin/UByte;",
            "dataPoint",
            "Lkotlin/UShort;",
            "offset",
            "Lkotlin/UInt;",
            "resourceIdLength",
            "resourceId",
            "",
            "(BSIBLjava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V",
            "getDataPoint-Mh2AYeg",
            "()S",
            "S",
            "getOffset-pVg5ArA",
            "()I",
            "I",
            "getResourceId",
            "()Ljava/lang/String;",
            "getResourceIdLength-w2LRezQ",
            "()B",
            "B",
            "subSerializedLength",
            "",
            "getSubSerializedLength",
            "getVersion-w2LRezQ",
            "component1",
            "component1-w2LRezQ",
            "component2",
            "component2-Mh2AYeg",
            "component3",
            "component3-pVg5ArA",
            "component4",
            "component4-w2LRezQ",
            "component5",
            "copy",
            "copy-Xl5TYN4",
            "(BSIBLjava/lang/String;)Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage$Pull;",
            "doSerialize",
            "Ljava/nio/ByteBuffer;",
            "buffer",
            "equals",
            "",
            "other",
            "",
            "hashCode",
            "toString",
            "eds-communication-bike3"
      }
   )
   public static final class Pull extends LbtpMessage implements LbtpMessage.HasResourceId {
      private final byte version;
      private final short dataPoint;
      private final int offset;
      private final byte resourceIdLength;
      @NotNull
      private final String resourceId;
      private final int subSerializedLength;

      private Pull(byte version, short dataPoint, int offset, byte resourceIdLength, String resourceId) {
         super(LbtpType.Pull, null);
         this.version = version;
         this.dataPoint = dataPoint;
         this.offset = offset;
         this.resourceIdLength = resourceIdLength;
         this.resourceId = resourceId;
         this.subSerializedLength = 8 + this.getResourceId().length();
      }

      public final byte getVersion$w2LRezQ() {
         return this.version;
      }

      public final short getDataPoint$Mh2AYeg() {
         return this.dataPoint;
      }

      public final int getOffset$pVg5ArA() {
         return this.offset;
      }

      public final byte getResourceIdLength$w2LRezQ() {
         return this.resourceIdLength;
      }

      @NotNull
      @Override
      public String getResourceId() {
         return this.resourceId;
      }

      @Override
      public int getSubSerializedLength() {
         return this.subSerializedLength;
      }

      @NotNull
      @Override
      public ByteBuffer doSerialize(@NotNull ByteBuffer buffer) {
         Intrinsics.checkNotNullParameter(buffer, "buffer");
         buffer.put(this.version);
         buffer.putShort(this.dataPoint);
         buffer.putInt(this.offset);
         buffer.put(this.resourceIdLength);
         buffer.put(StringsKt.encodeToByteArray(this.getResourceId()));
         return buffer;
      }

      public final byte component1$w2LRezQ() {
         return this.version;
      }

      public final short component2$Mh2AYeg() {
         return this.dataPoint;
      }

      public final int component3$pVg5ArA() {
         return this.offset;
      }

      public final byte component4$w2LRezQ() {
         return this.resourceIdLength;
      }

      @NotNull
      public final String component5() {
         return this.getResourceId();
      }

      @NotNull
      public final LbtpMessage.Pull copy$Xl5TYN4(byte version, short dataPoint, int offset, byte resourceIdLength, @NotNull String resourceId) {
         Intrinsics.checkNotNullParameter(resourceId, "resourceId");
         return new LbtpMessage.Pull(version, dataPoint, offset, resourceIdLength, resourceId, null);
      }

      public static LbtpMessage.Pull copy$Xl5TYN4$default(LbtpMessage.Pull pull, byte version, short dataPoint, int offset, byte resourceIdLength, String resourceId, int mask, Object marker) {
         if ((mask & 1) != 0) {
            version = pull.version;
         }

         if ((mask & 2) != 0) {
            dataPoint = pull.dataPoint;
         }

         if ((mask & 4) != 0) {
            offset = pull.offset;
         }

         if ((mask & 8) != 0) {
            resourceIdLength = pull.resourceIdLength;
         }

         if ((mask & 16) != 0) {
            resourceId = pull.getResourceId();
         }

         return pull.copy$Xl5TYN4(version, dataPoint, offset, resourceIdLength, resourceId);
      }

      @NotNull
      @Override
      public String toString() {
         return "Pull(version="
            + KotlinBruecke.UByte_toString$impl(this.version)
            + ", dataPoint="
            + KotlinBruecke.UShort_toString$impl(this.dataPoint)
            + ", offset="
            + KotlinBruecke.UInt_toString$impl(this.offset)
            + ", resourceIdLength="
            + KotlinBruecke.UByte_toString$impl(this.resourceIdLength)
            + ", resourceId="
            + this.getResourceId()
            + ")";
      }

      @Override
      public int hashCode() {
         int result = KotlinBruecke.UByte_hashCode$impl(this.version);
         result = result * 31 + KotlinBruecke.UShort_hashCode$impl(this.dataPoint);
         result = result * 31 + KotlinBruecke.UInt_hashCode$impl(this.offset);
         result = result * 31 + KotlinBruecke.UByte_hashCode$impl(this.resourceIdLength);
         return result * 31 + this.getResourceId().hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof LbtpMessage.Pull otherPull)) {
            return false;
         } else if (this.version != otherPull.version) {
            return false;
         } else if (this.dataPoint != otherPull.dataPoint) {
            return false;
         } else if (this.offset != otherPull.offset) {
            return false;
         } else {
            return this.resourceIdLength != otherPull.resourceIdLength ? false : Intrinsics.areEqual(this.getResourceId(), otherPull.getResourceId());
         }
      }

      public Pull(byte version, short dataPoint, int offset, byte resourceIdLength, String resourceId, DefaultConstructorMarker $constructor_marker) {
         this(version, dataPoint, offset, resourceIdLength, resourceId);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B0\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u000b\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\fJ\u0019\u0010\u001c\u001a\u00020\u0004H\u00c6\u0003\u00f8\u0001\u0002\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u001d\u0010\u0013J\u0019\u0010\u001e\u001a\u00020\u0006H\u00c6\u0003\u00f8\u0001\u0002\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u001f\u0010\u000eJ\u0019\u0010 \u001a\u00020\bH\u00c6\u0003\u00f8\u0001\u0002\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\b!\u0010\u0016J\u0019\u0010\"\u001a\u00020\u0004H\u00c6\u0003\u00f8\u0001\u0002\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\b#\u0010\u0013J\t\u0010$\u001a\u00020\u000bH\u00c6\u0003JH\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u000bH\u00c6\u0001\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020)H\u0016J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010.H\u00d6\u0003J\t\u0010/\u001a\u00020\u0019H\u00d6\u0001J\t\u00100\u001a\u00020\u000bH\u00d6\u0001R\u001c\u0010\u0005\u001a\u00020\u0006\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\t\u001a\u00020\u0004\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0007\u001a\u00020\b\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u0019X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u001c\u0010\u0003\u001a\u00020\u0004\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u001b\u0010\u0013\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b!\u00a8\u00061",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage$Push;",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage;",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage$HasResourceId;",
            "version",
            "Lkotlin/UByte;",
            "dataPoint",
            "Lkotlin/UShort;",
            "size",
            "Lkotlin/UInt;",
            "resourceIdLength",
            "resourceId",
            "",
            "(BSIBLjava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V",
            "getDataPoint-Mh2AYeg",
            "()S",
            "S",
            "getResourceId",
            "()Ljava/lang/String;",
            "getResourceIdLength-w2LRezQ",
            "()B",
            "B",
            "getSize-pVg5ArA",
            "()I",
            "I",
            "subSerializedLength",
            "",
            "getSubSerializedLength",
            "getVersion-w2LRezQ",
            "component1",
            "component1-w2LRezQ",
            "component2",
            "component2-Mh2AYeg",
            "component3",
            "component3-pVg5ArA",
            "component4",
            "component4-w2LRezQ",
            "component5",
            "copy",
            "copy-Xl5TYN4",
            "(BSIBLjava/lang/String;)Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage$Push;",
            "doSerialize",
            "Ljava/nio/ByteBuffer;",
            "buffer",
            "equals",
            "",
            "other",
            "",
            "hashCode",
            "toString",
            "eds-communication-bike3"
      }
   )
   public static final class Push extends LbtpMessage implements LbtpMessage.HasResourceId {
      private final byte version;
      private final short dataPoint;
      private final int size;
      private final byte resourceIdLength;
      @NotNull
      private final String resourceId;
      private final int subSerializedLength;

      private Push(byte version, short dataPoint, int size, byte resourceIdLength, String resourceId) {
         super(LbtpType.Push, null);
         this.version = version;
         this.dataPoint = dataPoint;
         this.size = size;
         this.resourceIdLength = resourceIdLength;
         this.resourceId = resourceId;
         this.subSerializedLength = 8 + this.getResourceId().length();
      }

      public final byte getVersion$w2LRezQ() {
         return this.version;
      }

      public final short getDataPoint$Mh2AYeg() {
         return this.dataPoint;
      }

      public final int getSize$pVg5ArA() {
         return this.size;
      }

      public final byte getResourceIdLength$w2LRezQ() {
         return this.resourceIdLength;
      }

      @NotNull
      @Override
      public String getResourceId() {
         return this.resourceId;
      }

      @Override
      public int getSubSerializedLength() {
         return this.subSerializedLength;
      }

      @NotNull
      @Override
      public ByteBuffer doSerialize(@NotNull ByteBuffer buffer) {
         Intrinsics.checkNotNullParameter(buffer, "buffer");
         buffer.put(this.version);
         buffer.putShort(this.dataPoint);
         buffer.putInt(this.size);
         buffer.put(this.resourceIdLength);
         buffer.put(StringsKt.encodeToByteArray(this.getResourceId()));
         return buffer;
      }

      public final byte component1$w2LRezQ() {
         return this.version;
      }

      public final short component2$Mh2AYeg() {
         return this.dataPoint;
      }

      public final int component3$pVg5ArA() {
         return this.size;
      }

      public final byte component4$w2LRezQ() {
         return this.resourceIdLength;
      }

      @NotNull
      public final String component5() {
         return this.getResourceId();
      }

      @NotNull
      public final LbtpMessage.Push copy$Xl5TYN4(byte version, short dataPoint, int size, byte resourceIdLength, @NotNull String resourceId) {
         Intrinsics.checkNotNullParameter(resourceId, "resourceId");
         return new LbtpMessage.Push(version, dataPoint, size, resourceIdLength, resourceId, null);
      }

      public static LbtpMessage.Push copy$Xl5TYN4$default(LbtpMessage.Push push, byte version, short dataPoint, int size, byte resourceIdLength, String resourceId, int mask, Object marker) {
         if ((mask & 1) != 0) {
            version = push.version;
         }

         if ((mask & 2) != 0) {
            dataPoint = push.dataPoint;
         }

         if ((mask & 4) != 0) {
            size = push.size;
         }

         if ((mask & 8) != 0) {
            resourceIdLength = push.resourceIdLength;
         }

         if ((mask & 16) != 0) {
            resourceId = push.getResourceId();
         }

         return push.copy$Xl5TYN4(version, dataPoint, size, resourceIdLength, resourceId);
      }

      @NotNull
      @Override
      public String toString() {
         return "Push(version="
            + KotlinBruecke.UByte_toString$impl(this.version)
            + ", dataPoint="
            + KotlinBruecke.UShort_toString$impl(this.dataPoint)
            + ", size="
            + KotlinBruecke.UInt_toString$impl(this.size)
            + ", resourceIdLength="
            + KotlinBruecke.UByte_toString$impl(this.resourceIdLength)
            + ", resourceId="
            + this.getResourceId()
            + ")";
      }

      @Override
      public int hashCode() {
         int result = KotlinBruecke.UByte_hashCode$impl(this.version);
         result = result * 31 + KotlinBruecke.UShort_hashCode$impl(this.dataPoint);
         result = result * 31 + KotlinBruecke.UInt_hashCode$impl(this.size);
         result = result * 31 + KotlinBruecke.UByte_hashCode$impl(this.resourceIdLength);
         return result * 31 + this.getResourceId().hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof LbtpMessage.Push otherPush)) {
            return false;
         } else if (this.version != otherPush.version) {
            return false;
         } else if (this.dataPoint != otherPush.dataPoint) {
            return false;
         } else if (this.size != otherPush.size) {
            return false;
         } else {
            return this.resourceIdLength != otherPush.resourceIdLength ? false : Intrinsics.areEqual(this.getResourceId(), otherPush.getResourceId());
         }
      }

      public Push(byte version, short dataPoint, int size, byte resourceIdLength, String resourceId, DefaultConstructorMarker $constructor_marker) {
         this(version, dataPoint, size, resourceIdLength, resourceId);
      }
   }
}
