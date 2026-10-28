package com.bosch.ebike.diagnostic.common.common;

import com.google.common.base.Preconditions;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.UByte;
import kotlin.UInt;
import kotlin.UShort;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Charsets;
import kotlinbruecke.KotlinBruecke;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 2,
   xi = 48,
   d1 = "\u0000r\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0005\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0000\u001a\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b\u001a\"\u0010\f\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0007\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\r\u001a\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\t\u001a+\u0010\u0010\u001a\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00030\u00012\u0006\u0010\u0011\u001a\u00020\u0002H\u0002\u00f8\u0001\u0000\u001a\u0010\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0014H\u0007\u001a\u0018\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u000b\u001a \u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u000b\u001a\u0017\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0019H\u0007\u00f8\u0001\u0000\u001a\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u0002H\u0007\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u001b\u001a\u0017\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\u0019H\u0007\u00f8\u0001\u0000\u001a\u0017\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u001e0\u0019H\u0007\u00f8\u0001\u0000\u001a\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0002H\u0007\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u001f\u001a\u001e\u0010 \u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\u00192\b\b\u0002\u0010#\u001a\u00020\"H\u0007\u001a!\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\"0\u00192\b\b\u0002\u0010#\u001a\u00020\"H\u0007\u00f8\u0001\u0000\u001a!\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\"0\u00192\b\b\u0002\u0010#\u001a\u00020\"H\u0007\u00f8\u0001\u0000\u001a!\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00020\u00192\b\b\u0002\u0010#\u001a\u00020\"H\u0007\u00f8\u0001\u0000\u001a\u0018\u0010'\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020!2\b\b\u0002\u0010\n\u001a\u00020\u000b\u001a\u0014\u0010(\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00020\u0019H\u0007\u001a\u0019\u0010(\u001a\u0004\u0018\u00010\u00022\b\u0010\u001a\u001a\u0004\u0018\u00010!H\u0007\u00a2\u0006\u0002\u0010)\u001a\u0017\u0010*\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00040\u0019H\u0007\u00f8\u0001\u0000\u001a\u001c\u0010*\u001a\u0004\u0018\u00010\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010!H\u0007\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010+\u001a\u0010\u0010,\u001a\u00020\t2\b\u0010-\u001a\u0004\u0018\u00010.\u001a\u0017\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u0002000\u0019H\u0007\u00f8\u0001\u0000\u001a!\u0010/\u001a\u0004\u0018\u0001002\b\u0010\u001a\u001a\u0004\u0018\u00010\u0004H\u0007\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\b1\u00102\u001a\u0017\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00020\u0019H\u0007\u00f8\u0001\u0000\u001a\u0017\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020!0\u0019H\u0007\u00f8\u0001\u0000\u001a!\u00104\u001a\u0004\u0018\u00010!2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0004H\u0007\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\b5\u00106\u001a\u0017\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00020\u0019H\u0007\u00f8\u0001\u0000\u001a!\u00107\u001a\u0004\u0018\u00010\u00022\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003H\u0007\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\b8\u00109\u001a\u0017\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020;0\u0019H\u0007\u00f8\u0001\u0000\u001a!\u0010:\u001a\u0004\u0018\u00010;2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003H\u0007\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\b<\u0010=\u001a\u0017\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00020\u0019H\u0007\u00f8\u0001\u0000\u001a!\u0010>\u001a\u0004\u0018\u00010\u00022\b\u0010\u001a\u001a\u0004\u0018\u00010\u001eH\u0007\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\b?\u0010@\u001a\u0017\u0010A\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020!0\u0019H\u0007\u00f8\u0001\u0000\u001a!\u0010A\u001a\u0004\u0018\u00010!2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001eH\u0007\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\bB\u0010C\u001a\u000e\u0010D\u001a\u00020\t2\u0006\u0010E\u001a\u00020\u000f\u001a/\u0010F\u001a\u00020\u0004*\u00020\u00042\u0006\u0010G\u001a\u00020\u00042\u0006\u0010H\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\bI\u0010J\u001a\u0017\u0010K\u001a\u00020\u0004*\u00020\u0004\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\bL\u0010M\u001a\"\u0010N\u001a\u00020\u0004*\u00020\u00042\u0006\u0010O\u001a\u00020\u0002H\u0086\u0004\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\bP\u0010Q\u001a\n\u0010R\u001a\u00020S*\u00020\u000f\")\u0010\u0000\u001a\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00030\u0001X\u0082\u0004\u00f8\u0001\u0000\u00a2\u0006\u0002\n\u0000\"\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006T",
   d2 = {
         "bytesUIntLittleEndianAccumulator",
         "Lkotlin/Function3;",
         "",
         "Lkotlin/UInt;",
         "Lkotlin/UByte;",
         "validNumberOfBytesForUInt",
         "",
         "byteArrayToInt",
         "bytes",
         "",
         "byteOrder",
         "Ljava/nio/ByteOrder;",
         "byteArrayToUInt",
         "([BLjava/nio/ByteOrder;)I",
         "byteArrayToUuid",
         "Ljava/util/UUID;",
         "bytesUIntBigEndianAccumulator",
         "size",
         "hexStringToInt",
         "hex",
         "",
         "intToByteArray",
         "value",
         "payloadSize",
         "intToUInt",
         "Lkotlin/Function1;",
         "it",
         "(Ljava/lang/Integer;)Lkotlin/UInt;",
         "intToUbyte",
         "intToUshort",
         "Lkotlin/UShort;",
         "(Ljava/lang/Integer;)Lkotlin/UShort;",
         "scaleShortToDouble",
         "",
         "",
         "scalingFactor",
         "scaleUbyteToDouble",
         "scaleUshortToDouble",
         "scaleUshortToInt",
         "shortToByteArray",
         "shortToInt",
         "(Ljava/lang/Short;)Ljava/lang/Integer;",
         "shortToUByte",
         "(Ljava/lang/Short;)Lkotlin/UByte;",
         "toByteArray",
         "any",
         "",
         "ubyteToByte",
         "",
         "ubyteToByte-3swpYEE",
         "(Lkotlin/UByte;)Ljava/lang/Byte;",
         "ubyteToInt",
         "ubyteToShort",
         "ubyteToShort-3swpYEE",
         "(Lkotlin/UByte;)Ljava/lang/Short;",
         "uintToInt",
         "uintToInt-ExVfyTY",
         "(Lkotlin/UInt;)Ljava/lang/Integer;",
         "uintToLong",
         "",
         "uintToLong-ExVfyTY",
         "(Lkotlin/UInt;)Ljava/lang/Long;",
         "ushortToInt",
         "ushortToInt-ffyZV3s",
         "(Lkotlin/UShort;)Ljava/lang/Integer;",
         "ushortToShort",
         "ushortToShort-ffyZV3s",
         "(Lkotlin/UShort;)Ljava/lang/Short;",
         "uuidToByteArray",
         "uuid",
         "setBits",
         "x",
         "rightPos",
         "setBits-bW95L_I",
         "(BBBB)B",
         "setMSB",
         "setMSB-7apg3OU",
         "(B)B",
         "shl",
         "bitCount",
         "shl-0ky7B_Q",
         "(BI)B",
         "toByteBuffer",
         "Ljava/nio/ByteBuffer;",
         "eds-common"
   }
)
public final class ConversionsKt {
   @NotNull
   private static final List<Integer> validNumberOfBytesForUInt;
   @NotNull
   private static final Function3<Integer, UInt, UByte, UInt> bytesUIntLittleEndianAccumulator = ConversionsKt.bytesUIntLittleEndianAccumulator$1.INSTANCE;

   @NotNull
   public static final ByteBuffer toByteBuffer(@NotNull UUID $this$toByteBuffer) {
      Intrinsics.checkNotNullParameter($this$toByteBuffer, "<this>");
      ByteBuffer bytes = ByteBuffer.wrap(new byte[16]);
      bytes.putLong($this$toByteBuffer.getMostSignificantBits());
      bytes.putLong($this$toByteBuffer.getLeastSignificantBits());
      bytes.rewind();
      Intrinsics.checkNotNullExpressionValue(bytes, "bytes");
      return bytes;
   }

   @NotNull
   public static final byte[] uuidToByteArray(@NotNull UUID uuid) {
      Intrinsics.checkNotNullParameter(uuid, "uuid");
      ByteBuffer var1 = ByteBuffer.wrap(new byte[16]);
      ByteBuffer $this$uuidToByteArray_u24lambda_u2d0 = var1;
      int $i$a$$apply$ConversionsKt$uuidToByteArray$1 = 0;
      $this$uuidToByteArray_u24lambda_u2d0.putLong(uuid.getMostSignificantBits());
      $this$uuidToByteArray_u24lambda_u2d0.putLong(uuid.getLeastSignificantBits());
      byte[] var10000 = var1.array();
      Intrinsics.checkNotNullExpressionValue(var10000, "wrap(ByteArray(16)).appl\u2026ignificantBits)\n}.array()");
      return var10000;
   }

   @NotNull
   public static final UUID byteArrayToUuid(@NotNull byte[] bytes) {
      Intrinsics.checkNotNullParameter(bytes, "bytes");
      ByteBuffer it = ByteBuffer.wrap(bytes);
      int $i$a$$let$ConversionsKt$byteArrayToUuid$1 = 0;
      return new UUID(it.getLong(), it.getLong());
   }

   @ExperimentalUnsignedTypes
   @NotNull
   public static final Function1<UByte, Byte> ubyteToByte() {
      return ConversionsKt.ubyteToByte$1.INSTANCE;
   }

   @ExperimentalUnsignedTypes
   @Contract("null -> null; !null -> !null")
   @Nullable
   public static final Byte ubyteToByte$3swpYEE(@Nullable UByte it) {
      return it != null ? KotlinBruecke.UByte_unbox$impl(it) : null;
   }

   @ExperimentalUnsignedTypes
   @NotNull
   public static final Function1<UByte, Short> ubyteToShort() {
      return ConversionsKt.ubyteToShort$1.INSTANCE;
   }

   @ExperimentalUnsignedTypes
   @NotNull
   public static final Function1<UByte, Integer> ubyteToInt() {
      return ConversionsKt.ubyteToInt$1.INSTANCE;
   }

   @ExperimentalUnsignedTypes
   @NotNull
   public static final Function1<Integer, UByte> intToUbyte() {
      return ConversionsKt.intToUbyte$1.INSTANCE;
   }

   @ExperimentalUnsignedTypes
   @Contract("null -> null; !null -> !null")
   @Nullable
   public static final Short ubyteToShort$3swpYEE(@Nullable UByte it) {
      return it != null ? (short)(KotlinBruecke.UByte_unbox$impl(it) & 0xFF) : null;
   }

   @ExperimentalUnsignedTypes
   @NotNull
   public static final Function1<Short, UByte> shortToUByte() {
      return ConversionsKt.shortToUByte$1.INSTANCE;
   }

   @ExperimentalUnsignedTypes
   @Contract("null -> null; !null -> !null")
   @Nullable
   public static final UByte shortToUByte(@Nullable Short it) {
      return it != null ? KotlinBruecke.UByte_box$impl(KotlinBruecke.UByte_constructor$impl((byte)it.shortValue())) : null;
   }

   @ExperimentalUnsignedTypes
   @NotNull
   public static final Function1<UShort, Short> ushortToShort() {
      return ConversionsKt.ushortToShort$1.INSTANCE;
   }

   @ExperimentalUnsignedTypes
   @Contract("null -> null; !null -> !null")
   @Nullable
   public static final Short ushortToShort$ffyZV3s(@Nullable UShort it) {
      return it != null ? KotlinBruecke.UShort_unbox$impl(it) : null;
   }

   @ExperimentalUnsignedTypes
   @NotNull
   public static final Function1<UShort, Integer> ushortToInt() {
      return ConversionsKt.ushortToInt$1.INSTANCE;
   }

   @ExperimentalUnsignedTypes
   @Contract("null -> null; !null -> !null")
   @Nullable
   public static final Integer ushortToInt$ffyZV3s(@Nullable UShort it) {
      return it != null ? KotlinBruecke.UShort_unbox$impl(it) & 65535 : null;
   }

   @ExperimentalUnsignedTypes
   @NotNull
   public static final Function1<Integer, UInt> intToUInt() {
      return ConversionsKt.intToUInt$1.INSTANCE;
   }

   @ExperimentalUnsignedTypes
   @Contract("null -> null; !null -> !null")
   @Nullable
   public static final UInt intToUInt(@Nullable Integer it) {
      return it != null ? KotlinBruecke.UInt_box$impl(KotlinBruecke.UInt_constructor$impl(it)) : null;
   }

   @ExperimentalUnsignedTypes
   public static final int hexStringToInt(@NotNull String hex) {
      Intrinsics.checkNotNullParameter(hex, "hex");
      return Integer.parseInt(hex, 16);
   }

   @ExperimentalUnsignedTypes
   @NotNull
   public static final Function1<Integer, UShort> intToUshort() {
      return ConversionsKt.intToUshort$1.INSTANCE;
   }

   @ExperimentalUnsignedTypes
   @Contract("null -> null; !null -> !null")
   @Nullable
   public static final UShort intToUshort(@Nullable Integer it) {
      return it != null ? KotlinBruecke.UShort_box$impl(KotlinBruecke.UShort_constructor$impl((short)it.intValue())) : null;
   }

   @ExperimentalUnsignedTypes
   @NotNull
   public static final Function1<Short, Integer> shortToInt() {
      return ConversionsKt.shortToInt$1.INSTANCE;
   }

   @ExperimentalUnsignedTypes
   @Contract("null -> null; !null -> !null")
   @Nullable
   public static final Integer shortToInt(@Nullable Short it) {
      return it != null ? Integer.valueOf(it) : null;
   }

   @ExperimentalUnsignedTypes
   @NotNull
   public static final Function1<UInt, Long> uintToLong() {
      return ConversionsKt.uintToLong$1.INSTANCE;
   }

   @ExperimentalUnsignedTypes
   @Contract("null -> null; !null -> !null")
   @Nullable
   public static final Long uintToLong$ExVfyTY(@Nullable UInt it) {
      return it != null ? KotlinBruecke.UInt_unbox$impl(it) & 4294967295L : null;
   }

   @ExperimentalUnsignedTypes
   @NotNull
   public static final Function1<UInt, Integer> uintToInt() {
      return ConversionsKt.uintToInt$1.INSTANCE;
   }

   @ExperimentalUnsignedTypes
   @Contract("null -> null; !null -> !null")
   @Nullable
   public static final Integer uintToInt$ExVfyTY(@Nullable UInt it) {
      return it != null ? KotlinBruecke.UInt_unbox$impl(it) : null;
   }

   @NotNull
   public static final byte[] toByteArray(@Nullable Object any) {
      Object var1 = any;
      byte[] var10000;
      if (var1 == null ? true : Intrinsics.areEqual(var1, Unit.INSTANCE)) {
         var10000 = new byte[0];
      } else if (var1 instanceof String) {
         String var2 = (String)any;
         var10000 = var2.getBytes(Charsets.UTF_8);
         Intrinsics.checkNotNullExpressionValue(var10000, "this as java.lang.String).getBytes(charset)");
      } else if (var1 instanceof Integer) {
         var10000 = intToByteArray$default(((Number)any).intValue(), null, 2, null);
      } else if (var1 instanceof UInt) {
         var10000 = intToByteArray$default(KotlinBruecke.UInt_unbox$impl((UInt)any), null, 2, null);
      } else if (var1 instanceof UShort) {
         var10000 = shortToByteArray$default(KotlinBruecke.UShort_unbox$impl((UShort)any), null, 2, null);
      } else if (var1 instanceof Short) {
         var10000 = shortToByteArray$default(((Number)any).shortValue(), null, 2, null);
      } else if (var1 instanceof byte[]) {
         var10000 = (byte[])any;
      } else if (var1 instanceof UUID) {
         var10000 = uuidToByteArray((UUID)any);
      } else {
         if (!(var1 instanceof Enum)) {
            throw new UnsupportedOperationException("Can't convert to ByteArray: " + any);
         }

         int var5 = 0;
         byte[] var3 = new byte[1];

         while (var5 < 1) {
            int var4 = var5;
            var3[var4] = (byte)((Enum)any).ordinal();
            var5++;
         }

         var10000 = var3;
      }

      return var10000;
   }

   @NotNull
   public static final byte[] intToByteArray(int value, @NotNull ByteOrder byteOrder) {
      Intrinsics.checkNotNullParameter(byteOrder, "byteOrder");
      byte[] var10000 = ByteBuffer.allocate(4).order(byteOrder).putInt(value).array();
      Intrinsics.checkNotNullExpressionValue(var10000, "allocate(Int.SIZE_BYTES)\u2026er).putInt(value).array()");
      return var10000;
   }

   public static byte[] intToByteArray$default(int var0, ByteOrder var1, int var2, Object var3) {
      if ((var2 & 2) != 0) {
         ByteOrder var10000 = ByteOrder.LITTLE_ENDIAN;
         Intrinsics.checkNotNullExpressionValue(ByteOrder.LITTLE_ENDIAN, "LITTLE_ENDIAN");
         var1 = var10000;
      }

      return intToByteArray(var0, var1);
   }

   @NotNull
   public static final byte[] intToByteArray(int value, int payloadSize, @NotNull ByteOrder byteOrder) {
      Intrinsics.checkNotNullParameter(byteOrder, "byteOrder");
      byte[] byteArray = intToByteArray(value, byteOrder);
      byte[] var10000;
      if (payloadSize <= 3) {
         Pair var4 = Intrinsics.areEqual(byteOrder, ByteOrder.LITTLE_ENDIAN) ? TuplesKt.to(0, payloadSize) : TuplesKt.to(4 - payloadSize, 4);
         int fromIndex = ((Number)var4.component1()).intValue();
         int toIndex = ((Number)var4.component2()).intValue();
         byte[] var7 = byteArray;
         var10000 = ArraysKt.copyOfRange((byte[])var7, fromIndex, toIndex);
      } else {
         var10000 = byteArray;
      }

      return var10000;
   }

   public static byte[] intToByteArray$default(int var0, int var1, ByteOrder var2, int var3, Object var4) {
      if ((var3 & 4) != 0) {
         ByteOrder var10000 = ByteOrder.LITTLE_ENDIAN;
         Intrinsics.checkNotNullExpressionValue(ByteOrder.LITTLE_ENDIAN, "LITTLE_ENDIAN");
         var2 = var10000;
      }

      return intToByteArray(var0, var1, var2);
   }

   @NotNull
   public static final byte[] shortToByteArray(short value, @NotNull ByteOrder byteOrder) {
      Intrinsics.checkNotNullParameter(byteOrder, "byteOrder");
      byte[] var10000 = ByteBuffer.allocate(2).order(byteOrder).putShort(value).array();
      Intrinsics.checkNotNullExpressionValue(var10000, "allocate(Short.SIZE_BYTE\u2026).putShort(value).array()");
      return var10000;
   }

   public static byte[] shortToByteArray$default(short var0, ByteOrder var1, int var2, Object var3) {
      if ((var2 & 2) != 0) {
         ByteOrder var10000 = ByteOrder.LITTLE_ENDIAN;
         Intrinsics.checkNotNullExpressionValue(ByteOrder.LITTLE_ENDIAN, "LITTLE_ENDIAN");
         var1 = var10000;
      }

      return shortToByteArray(var0, var1);
   }

   public static final int byteArrayToInt(@NotNull byte[] bytes, @NotNull ByteOrder byteOrder) {
      Intrinsics.checkNotNullParameter(bytes, "bytes");
      Intrinsics.checkNotNullParameter(byteOrder, "byteOrder");
      int size = bytes.length;

      return switch (size) {
         case 1 -> bytes[0];
         case 2 -> ByteBuffer.wrap(bytes).order(byteOrder).getShort();
         default -> throw new IllegalArgumentException("Payload is not an Int, has " + size + " bytes.");
         case 4 -> ByteBuffer.wrap(bytes).order(byteOrder).getInt();
      };
   }

   public static int byteArrayToInt$default(byte[] var0, ByteOrder var1, int var2, Object var3) {
      if ((var2 & 2) != 0) {
         ByteOrder var10000 = ByteOrder.LITTLE_ENDIAN;
         Intrinsics.checkNotNullExpressionValue(ByteOrder.LITTLE_ENDIAN, "LITTLE_ENDIAN");
         var1 = var10000;
      }

      return byteArrayToInt(var0, var1);
   }

   private static final Function3<Integer, UInt, UByte, UInt> bytesUIntBigEndianAccumulator(int size) {
      return new ConversionsKt.bytesUIntBigEndianAccumulator$1(size);
   }

   @ExperimentalUnsignedTypes
   public static final int byteArrayToUInt(@NotNull byte[] bytes, @NotNull ByteOrder byteOrder) {
      Intrinsics.checkNotNullParameter(bytes, "bytes");
      Intrinsics.checkNotNullParameter(byteOrder, "byteOrder");
      int size = bytes.length;
      Preconditions.checkArgument(validNumberOfBytesForUInt.contains(size), "Payload is not a UInt, has " + size + " bytes.");
      byte[] var10000 = Arrays.copyOf(bytes, bytes.length);
      Intrinsics.checkNotNullExpressionValue(var10000, "copyOf(this, size)");
      byte[] var3 = KotlinBruecke.UByteArray_constructor$impl(var10000);
      UInt var4 = KotlinBruecke.UInt_box$impl(0);
      Function3 var5 = Intrinsics.areEqual(byteOrder, ByteOrder.LITTLE_ENDIAN) ? bytesUIntLittleEndianAccumulator : bytesUIntBigEndianAccumulator(size);
      int var6 = 0;
      Object var7 = var4;
      int var8 = 0;

      for (int var9 = KotlinBruecke.UByteArray_getSize$impl(var3); var8 < var9; var8++) {
         byte var10 = KotlinBruecke.UByteArray_get$w2LRezQ(var3, var8);
         var7 = var5.invoke(var6++, var7, KotlinBruecke.UByte_box$impl(var10));
      }

      return KotlinBruecke.UInt_unbox$impl((UInt)var7);
   }

   public static int byteArrayToUInt$default(byte[] var0, ByteOrder var1, int var2, Object var3) {
      if ((var2 & 2) != 0) {
         ByteOrder var10000 = ByteOrder.LITTLE_ENDIAN;
         Intrinsics.checkNotNullExpressionValue(ByteOrder.LITTLE_ENDIAN, "LITTLE_ENDIAN");
         var1 = var10000;
      }

      return byteArrayToUInt(var0, var1);
   }

   @ExperimentalUnsignedTypes
   @JvmOverloads
   @NotNull
   public static final Function1<UByte, Double> scaleUbyteToDouble(double scalingFactor) {
      return new ConversionsKt.scaleUbyteToDouble$1(scalingFactor);
   }

   public static Function1 scaleUbyteToDouble$default(double var0, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var0 = 1.0;
      }

      return scaleUbyteToDouble(var0);
   }

   @ExperimentalUnsignedTypes
   @JvmOverloads
   @NotNull
   public static final Function1<UShort, Integer> scaleUshortToInt(double scalingFactor) {
      return new ConversionsKt.scaleUshortToInt$1(scalingFactor);
   }

   public static Function1 scaleUshortToInt$default(double var0, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var0 = 1.0;
      }

      return scaleUshortToInt(var0);
   }

   @ExperimentalUnsignedTypes
   @JvmOverloads
   @NotNull
   public static final Function1<UShort, Double> scaleUshortToDouble(double scalingFactor) {
      return new ConversionsKt.scaleUshortToDouble$1(scalingFactor);
   }

   public static Function1 scaleUshortToDouble$default(double var0, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var0 = 1.0;
      }

      return scaleUshortToDouble(var0);
   }

   @ExperimentalUnsignedTypes
   @JvmOverloads
   @NotNull
   public static final Function1<Short, Double> scaleShortToDouble(double scalingFactor) {
      return new ConversionsKt.scaleShortToDouble$1(scalingFactor);
   }

   public static Function1 scaleShortToDouble$default(double var0, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var0 = 1.0;
      }

      return scaleShortToDouble(var0);
   }

   public static final byte shl$0ky7B_Q(byte $this$shl_u2d0ky7B_Q, int bitCount) {
      return KotlinBruecke.UByte_constructor$impl((byte)(($this$shl_u2d0ky7B_Q & 255) << bitCount));
   }

   public static final byte setBits$bW95L_I(byte $this$setBits_u2dbW95L_I, byte x, byte rightPos, byte value) {
      return KotlinBruecke.UByte_constructor$impl((byte)(x | shl$0ky7B_Q(value, rightPos & 255)));
   }

   public static final byte setMSB$7apg3OU(byte $this$setMSB_u2d7apg3OU) {
      return setBits$bW95L_I(
         $this$setMSB_u2d7apg3OU, $this$setMSB_u2d7apg3OU, KotlinBruecke.UByte_constructor$impl((byte)7), KotlinBruecke.UByte_constructor$impl((byte)1)
      );
   }

   @ExperimentalUnsignedTypes
   @JvmOverloads
   @NotNull
   public static final Function1<UByte, Double> scaleUbyteToDouble() {
      return scaleUbyteToDouble$default(0.0, 1, null);
   }

   @ExperimentalUnsignedTypes
   @JvmOverloads
   @NotNull
   public static final Function1<UShort, Integer> scaleUshortToInt() {
      return scaleUshortToInt$default(0.0, 1, null);
   }

   @ExperimentalUnsignedTypes
   @JvmOverloads
   @NotNull
   public static final Function1<UShort, Double> scaleUshortToDouble() {
      return scaleUshortToDouble$default(0.0, 1, null);
   }

   @ExperimentalUnsignedTypes
   @JvmOverloads
   @NotNull
   public static final Function1<Short, Double> scaleShortToDouble() {
      return scaleShortToDouble$default(0.0, 1, null);
   }

   public static final Function3 access$getBytesUIntLittleEndianAccumulator$p() {
      return bytesUIntLittleEndianAccumulator;
   }

   static {
      Integer[] var0 = new Integer[]{1, 2, 4};
      validNumberOfBytesForUInt = CollectionsKt.listOf(var0);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0006H\n\u00a2\u0006\u0004\b\u0007\u0010\b",
      d2 = {"<anonymous>", "Lkotlin/UInt;", "idx", "", "acc", "uByte", "Lkotlin/UByte;", "invoke-Cfhl1Gs", "(IIB)I"}
   )
   static final class bytesUIntBigEndianAccumulator$1 extends Lambda implements Function3 {  // Typargumente angepasst (Original generisch)
      final int $size;

      bytesUIntBigEndianAccumulator$1(int $size) {
         super(3);
         this.$size = $size;
      }

      public final int invoke$Cfhl1Gs(int idx, int acc, byte uByte) {
         return KotlinBruecke.UInt_unbox$impl(
            (UInt)ConversionsKt.access$getBytesUIntLittleEndianAccumulator$p()
               .invoke(this.$size - idx - 1, KotlinBruecke.UInt_box$impl(acc), KotlinBruecke.UByte_box$impl(uByte))
         );
      }

      // Brücke wie im Original-Bytecode (Kotlin-Lambda mit primitiven/Unsigned-Typen)
      @Override
      public Object invoke(Object p1, Object p2, Object p3) {
         return kotlinbruecke.KotlinBruecke.UInt_box$impl(this.invoke$Cfhl1Gs(((java.lang.Number)p1).intValue(), kotlinbruecke.KotlinBruecke.UInt_unbox$impl(((kotlin.UInt)p2)), kotlinbruecke.KotlinBruecke.UByte_unbox$impl(((kotlin.UByte)p3))));
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0006H\n\u00a2\u0006\u0004\b\u0007\u0010\b",
      d2 = {"<anonymous>", "Lkotlin/UInt;", "idx", "", "acc", "uByte", "Lkotlin/UByte;", "invoke-Cfhl1Gs", "(IIB)I"}
   )
   static final class bytesUIntLittleEndianAccumulator$1 extends Lambda implements Function3 {  // Typargumente angepasst (Original generisch)
      public static final ConversionsKt.bytesUIntLittleEndianAccumulator$1 INSTANCE = new ConversionsKt.bytesUIntLittleEndianAccumulator$1();

      bytesUIntLittleEndianAccumulator$1() {
         super(3);
      }

      public final int invoke$Cfhl1Gs(int idx, int acc, byte uByte) {
         return KotlinBruecke.UInt_constructor$impl(acc + UnsignedKt.doubleToUInt((uByte & 0xFF) * Math.pow(2.0, idx * 8)));
      }

      // Brücke wie im Original-Bytecode (Kotlin-Lambda mit primitiven/Unsigned-Typen)
      @Override
      public Object invoke(Object p1, Object p2, Object p3) {
         return kotlinbruecke.KotlinBruecke.UInt_box$impl(this.invoke$Cfhl1Gs(((java.lang.Number)p1).intValue(), kotlinbruecke.KotlinBruecke.UInt_unbox$impl(((kotlin.UInt)p2)), kotlinbruecke.KotlinBruecke.UByte_unbox$impl(((kotlin.UByte)p3))));
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
      d2 = {"<anonymous>", "Lkotlin/UInt;", "it", "", "invoke-OGnWXxg", "(I)I"}
   )
   static final class intToUInt$1 extends Lambda implements Function1 {  // Typargumente angepasst (Original generisch)
      public static final ConversionsKt.intToUInt$1 INSTANCE = new ConversionsKt.intToUInt$1();

      intToUInt$1() {
         super(1);
      }

      public final int invoke$OGnWXxg(int it) {
         return KotlinBruecke.UInt_constructor$impl(it);
      }

      // Brücke wie im Original-Bytecode (Kotlin-Lambda mit primitiven/Unsigned-Typen)
      @Override
      public Object invoke(Object p1) {
         return kotlinbruecke.KotlinBruecke.UInt_box$impl(this.invoke$OGnWXxg(((java.lang.Number)p1).intValue()));
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
      d2 = {"<anonymous>", "Lkotlin/UByte;", "it", "", "invoke-Wa3L5BU", "(I)B"}
   )
   static final class intToUbyte$1 extends Lambda implements Function1 {  // Typargumente angepasst (Original generisch)
      public static final ConversionsKt.intToUbyte$1 INSTANCE = new ConversionsKt.intToUbyte$1();

      intToUbyte$1() {
         super(1);
      }

      public final byte invoke$Wa3L5BU(int it) {
         return KotlinBruecke.UByte_constructor$impl((byte)it);
      }

      // Brücke wie im Original-Bytecode (Kotlin-Lambda mit primitiven/Unsigned-Typen)
      @Override
      public Object invoke(Object p1) {
         return kotlinbruecke.KotlinBruecke.UByte_box$impl(this.invoke$Wa3L5BU(((java.lang.Number)p1).intValue()));
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
      d2 = {"<anonymous>", "Lkotlin/UShort;", "it", "", "invoke-BwKQO78", "(I)S"}
   )
   static final class intToUshort$1 extends Lambda implements Function1 {  // Typargumente angepasst (Original generisch)
      public static final ConversionsKt.intToUshort$1 INSTANCE = new ConversionsKt.intToUshort$1();

      intToUshort$1() {
         super(1);
      }

      public final short invoke$BwKQO78(int it) {
         return KotlinBruecke.UShort_constructor$impl((short)it);
      }

      // Brücke wie im Original-Bytecode (Kotlin-Lambda mit primitiven/Unsigned-Typen)
      @Override
      public Object invoke(Object p1) {
         return kotlinbruecke.KotlinBruecke.UShort_box$impl(this.invoke$BwKQO78(((java.lang.Number)p1).intValue()));
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\n\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
      d2 = {"<anonymous>", "", "it", "", "invoke", "(S)Ljava/lang/Double;"}
   )
   static final class scaleShortToDouble$1 extends Lambda implements Function1 {  // Typargumente angepasst (Original generisch)
      final double $scalingFactor;

      scaleShortToDouble$1(double $scalingFactor) {
         super(1);
         this.$scalingFactor = $scalingFactor;
      }

      @NotNull
      public final Double invoke(short it) {
         return it * this.$scalingFactor;
      }

      // Brücke wie im Original-Bytecode (Kotlin-Lambda mit primitiven/Unsigned-Typen)
      @Override
      public Object invoke(Object p1) {
         return this.invoke(((java.lang.Number)p1).shortValue());
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
      d2 = {"<anonymous>", "", "it", "Lkotlin/UByte;", "invoke-7apg3OU", "(B)Ljava/lang/Double;"}
   )
   static final class scaleUbyteToDouble$1 extends Lambda implements Function1 {  // Typargumente angepasst (Original generisch)
      final double $scalingFactor;

      scaleUbyteToDouble$1(double $scalingFactor) {
         super(1);
         this.$scalingFactor = $scalingFactor;
      }

      @NotNull
      public final Double invoke$7apg3OU(byte it) {
         return (it & 0xFF) * this.$scalingFactor;
      }

      // Brücke wie im Original-Bytecode (Kotlin-Lambda mit primitiven/Unsigned-Typen)
      @Override
      public Object invoke(Object p1) {
         return this.invoke$7apg3OU(kotlinbruecke.KotlinBruecke.UByte_unbox$impl(((kotlin.UByte)p1)));
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
      d2 = {"<anonymous>", "", "it", "Lkotlin/UShort;", "invoke-xj2QHRw", "(S)Ljava/lang/Double;"}
   )
   static final class scaleUshortToDouble$1 extends Lambda implements Function1 {  // Typargumente angepasst (Original generisch)
      final double $scalingFactor;

      scaleUshortToDouble$1(double $scalingFactor) {
         super(1);
         this.$scalingFactor = $scalingFactor;
      }

      @NotNull
      public final Double invoke$xj2QHRw(short it) {
         return (it & 65535) * this.$scalingFactor;
      }

      // Brücke wie im Original-Bytecode (Kotlin-Lambda mit primitiven/Unsigned-Typen)
      @Override
      public Object invoke(Object p1) {
         return this.invoke$xj2QHRw(kotlinbruecke.KotlinBruecke.UShort_unbox$impl(((kotlin.UShort)p1)));
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
      d2 = {"<anonymous>", "", "it", "Lkotlin/UShort;", "invoke-xj2QHRw", "(S)Ljava/lang/Integer;"}
   )
   static final class scaleUshortToInt$1 extends Lambda implements Function1 {  // Typargumente angepasst (Original generisch)
      final double $scalingFactor;

      scaleUshortToInt$1(double $scalingFactor) {
         super(1);
         this.$scalingFactor = $scalingFactor;
      }

      @NotNull
      public final Integer invoke$xj2QHRw(short it) {
         return (int)((it & 65535) * this.$scalingFactor);
      }

      // Brücke wie im Original-Bytecode (Kotlin-Lambda mit primitiven/Unsigned-Typen)
      @Override
      public Object invoke(Object p1) {
         return this.invoke$xj2QHRw(kotlinbruecke.KotlinBruecke.UShort_unbox$impl(((kotlin.UShort)p1)));
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\n\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
      d2 = {"<anonymous>", "", "it", "", "invoke", "(S)Ljava/lang/Integer;"}
   )
   static final class shortToInt$1 extends Lambda implements Function1 {  // Typargumente angepasst (Original generisch)
      public static final ConversionsKt.shortToInt$1 INSTANCE = new ConversionsKt.shortToInt$1();

      shortToInt$1() {
         super(1);
      }

      @NotNull
      public final Integer invoke(short it) {
         return Integer.valueOf(it);
      }

      // Brücke wie im Original-Bytecode (Kotlin-Lambda mit primitiven/Unsigned-Typen)
      @Override
      public Object invoke(Object p1) {
         return this.invoke(((java.lang.Number)p1).shortValue());
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\n\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
      d2 = {"<anonymous>", "Lkotlin/UByte;", "it", "", "invoke-Wa3L5BU", "(S)B"}
   )
   static final class shortToUByte$1 extends Lambda implements Function1 {  // Typargumente angepasst (Original generisch)
      public static final ConversionsKt.shortToUByte$1 INSTANCE = new ConversionsKt.shortToUByte$1();

      shortToUByte$1() {
         super(1);
      }

      public final byte invoke$Wa3L5BU(short it) {
         return KotlinBruecke.UByte_constructor$impl((byte)it);
      }

      // Brücke wie im Original-Bytecode (Kotlin-Lambda mit primitiven/Unsigned-Typen)
      @Override
      public Object invoke(Object p1) {
         return kotlinbruecke.KotlinBruecke.UByte_box$impl(this.invoke$Wa3L5BU(((java.lang.Number)p1).shortValue()));
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
      d2 = {"<anonymous>", "", "it", "Lkotlin/UByte;", "invoke-7apg3OU", "(B)Ljava/lang/Byte;"}
   )
   static final class ubyteToByte$1 extends Lambda implements Function1 {  // Typargumente angepasst (Original generisch)
      public static final ConversionsKt.ubyteToByte$1 INSTANCE = new ConversionsKt.ubyteToByte$1();

      ubyteToByte$1() {
         super(1);
      }

      @NotNull
      public final Byte invoke$7apg3OU(byte it) {
         return it;
      }

      // Brücke wie im Original-Bytecode (Kotlin-Lambda mit primitiven/Unsigned-Typen)
      @Override
      public Object invoke(Object p1) {
         return this.invoke$7apg3OU(kotlinbruecke.KotlinBruecke.UByte_unbox$impl(((kotlin.UByte)p1)));
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
      d2 = {"<anonymous>", "", "it", "Lkotlin/UByte;", "invoke-7apg3OU", "(B)Ljava/lang/Integer;"}
   )
   static final class ubyteToInt$1 extends Lambda implements Function1 {  // Typargumente angepasst (Original generisch)
      public static final ConversionsKt.ubyteToInt$1 INSTANCE = new ConversionsKt.ubyteToInt$1();

      ubyteToInt$1() {
         super(1);
      }

      @NotNull
      public final Integer invoke$7apg3OU(byte it) {
         return it & 0xFF;
      }

      // Brücke wie im Original-Bytecode (Kotlin-Lambda mit primitiven/Unsigned-Typen)
      @Override
      public Object invoke(Object p1) {
         return this.invoke$7apg3OU(kotlinbruecke.KotlinBruecke.UByte_unbox$impl(((kotlin.UByte)p1)));
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
      d2 = {"<anonymous>", "", "it", "Lkotlin/UByte;", "invoke-7apg3OU", "(B)Ljava/lang/Short;"}
   )
   static final class ubyteToShort$1 extends Lambda implements Function1 {  // Typargumente angepasst (Original generisch)
      public static final ConversionsKt.ubyteToShort$1 INSTANCE = new ConversionsKt.ubyteToShort$1();

      ubyteToShort$1() {
         super(1);
      }

      @NotNull
      public final Short invoke$7apg3OU(byte it) {
         return (short)(it & 0xFF);
      }

      // Brücke wie im Original-Bytecode (Kotlin-Lambda mit primitiven/Unsigned-Typen)
      @Override
      public Object invoke(Object p1) {
         return this.invoke$7apg3OU(kotlinbruecke.KotlinBruecke.UByte_unbox$impl(((kotlin.UByte)p1)));
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
      d2 = {"<anonymous>", "", "it", "Lkotlin/UInt;", "invoke-WZ4Q5Ns", "(I)Ljava/lang/Integer;"}
   )
   static final class uintToInt$1 extends Lambda implements Function1 {  // Typargumente angepasst (Original generisch)
      public static final ConversionsKt.uintToInt$1 INSTANCE = new ConversionsKt.uintToInt$1();

      uintToInt$1() {
         super(1);
      }

      @NotNull
      public final Integer invoke$WZ4Q5Ns(int it) {
         return it;
      }

      // Brücke wie im Original-Bytecode (Kotlin-Lambda mit primitiven/Unsigned-Typen)
      @Override
      public Object invoke(Object p1) {
         return this.invoke$WZ4Q5Ns(kotlinbruecke.KotlinBruecke.UInt_unbox$impl(((kotlin.UInt)p1)));
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
      d2 = {"<anonymous>", "", "it", "Lkotlin/UInt;", "invoke-WZ4Q5Ns", "(I)Ljava/lang/Long;"}
   )
   static final class uintToLong$1 extends Lambda implements Function1 {  // Typargumente angepasst (Original generisch)
      public static final ConversionsKt.uintToLong$1 INSTANCE = new ConversionsKt.uintToLong$1();

      uintToLong$1() {
         super(1);
      }

      @NotNull
      public final Long invoke$WZ4Q5Ns(int it) {
         return it & 4294967295L;
      }

      // Brücke wie im Original-Bytecode (Kotlin-Lambda mit primitiven/Unsigned-Typen)
      @Override
      public Object invoke(Object p1) {
         return this.invoke$WZ4Q5Ns(kotlinbruecke.KotlinBruecke.UInt_unbox$impl(((kotlin.UInt)p1)));
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
      d2 = {"<anonymous>", "", "it", "Lkotlin/UShort;", "invoke-xj2QHRw", "(S)Ljava/lang/Integer;"}
   )
   static final class ushortToInt$1 extends Lambda implements Function1 {  // Typargumente angepasst (Original generisch)
      public static final ConversionsKt.ushortToInt$1 INSTANCE = new ConversionsKt.ushortToInt$1();

      ushortToInt$1() {
         super(1);
      }

      @NotNull
      public final Integer invoke$xj2QHRw(short it) {
         return it & 65535;
      }

      // Brücke wie im Original-Bytecode (Kotlin-Lambda mit primitiven/Unsigned-Typen)
      @Override
      public Object invoke(Object p1) {
         return this.invoke$xj2QHRw(kotlinbruecke.KotlinBruecke.UShort_unbox$impl(((kotlin.UShort)p1)));
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
      d2 = {"<anonymous>", "", "it", "Lkotlin/UShort;", "invoke-xj2QHRw", "(S)Ljava/lang/Short;"}
   )
   static final class ushortToShort$1 extends Lambda implements Function1 {  // Typargumente angepasst (Original generisch)
      public static final ConversionsKt.ushortToShort$1 INSTANCE = new ConversionsKt.ushortToShort$1();

      ushortToShort$1() {
         super(1);
      }

      @NotNull
      public final Short invoke$xj2QHRw(short it) {
         return it;
      }

      // Brücke wie im Original-Bytecode (Kotlin-Lambda mit primitiven/Unsigned-Typen)
      @Override
      public Object invoke(Object p1) {
         return this.invoke$xj2QHRw(kotlinbruecke.KotlinBruecke.UShort_unbox$impl(((kotlin.UShort)p1)));
      }
   }
}
