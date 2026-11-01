package com.bosch.ebike.messagebus.internal;

import kotlin.Metadata;
import kotlin.UnsignedKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinbruecke.KotlinBruecke;

@Metadata(
   mv = {1, 7, 1},
   k = 2,
   xi = 48,
   d1 = "\u0000\"\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001a\u001a\u001e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0001\u001a#\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\t\u0010\n\u001a\u001e\u0010\u000b\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u0001\u001a\u0017\u0010\u000e\u001a\u00020\u0001*\u00020\u000f\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0010\u0010\u0011\u001a\u001f\u0010\u0012\u001a\u00020\u0013*\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0001\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0015\u0010\u0016\u001a\u0017\u0010\u0017\u001a\u00020\u0013*\u00020\u000f\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0018\u0010\u0019\u001a'\u0010\u001a\u001a\u00020\u000f*\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u0013\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u001b\u0010\u001c\u001a/\u0010\u000b\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u001d\u0010\u001e\u001a\u0017\u0010\u001f\u001a\u00020\u0006*\u00020\u0006\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b \u0010!\u001a\"\u0010\"\u001a\u00020\u0006*\u00020\u00062\u0006\u0010#\u001a\u00020\u0001H\u0086\u0004\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b$\u0010%\u001a\"\u0010\"\u001a\u00020\u000f*\u00020\u000f2\u0006\u0010#\u001a\u00020\u0001H\u0086\u0004\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b&\u0010'\u001a\"\u0010(\u001a\u00020\u0006*\u00020\u00062\u0006\u0010#\u001a\u00020\u0001H\u0086\u0004\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b)\u0010%\u001a\"\u0010*\u001a\u00020\u0006*\u00020\u00062\u0006\u0010#\u001a\u00020\u0001H\u0086\u0004\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b+\u0010%\u001a\"\u0010*\u001a\u00020\u000f*\u00020\u000f2\u0006\u0010#\u001a\u00020\u0001H\u0086\u0004\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b,\u0010'\u0082\u0002\u000b\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b\u0019\u00a8\u0006-",
   d2 = {
         "getBits",
         "",
         "x",
         "pos",
         "n",
         "makeFromNibbles",
         "Lkotlin/UByte;",
         "highNibble",
         "lowNibble",
         "makeFromNibbles-YVftJsw",
         "(BB)B",
         "setBits",
         "rightPos",
         "value",
         "firstClearBit",
         "Lkotlin/UShort;",
         "firstClearBit-xj2QHRw",
         "(S)I",
         "getBit",
         "",
         "index",
         "getBit-vckuEUM",
         "(SI)Z",
         "isMSBSet",
         "isMSBSet-xj2QHRw",
         "(S)Z",
         "setBit",
         "setBit-_TFR7lA",
         "(SIZ)S",
         "setBits-bW95L_I",
         "(BBBB)B",
         "setMSB",
         "setMSB-7apg3OU",
         "(B)B",
         "shl",
         "bitCount",
         "shl-0ky7B_Q",
         "(BI)B",
         "shl-vckuEUM",
         "(SI)S",
         "shr",
         "shr-0ky7B_Q",
         "ushr",
         "ushr-0ky7B_Q",
         "ushr-vckuEUM",
         "MessageBus"
   }
)
public final class BitManipulationExtensionKt {
   public static final byte shl$0ky7B_Q(byte $this$shl_u2d0ky7B_Q, int bitCount) {
      return KotlinBruecke.UByte_constructor$impl((byte)(($this$shl_u2d0ky7B_Q & 255) << bitCount));
   }

   public static final byte shr$0ky7B_Q(byte $this$shr_u2d0ky7B_Q, int bitCount) {
      return KotlinBruecke.UByte_constructor$impl((byte)(($this$shr_u2d0ky7B_Q & 255) >> bitCount));
   }

   public static final byte ushr$0ky7B_Q(byte $this$ushr_u2d0ky7B_Q, int bitCount) {
      return KotlinBruecke.UByte_constructor$impl((byte)(($this$ushr_u2d0ky7B_Q & 255 & 0xFF) >>> bitCount));
   }

   public static final byte setBits$bW95L_I(byte $this$setBits_u2dbW95L_I, byte x, byte rightPos, byte value) {
      return KotlinBruecke.UByte_constructor$impl((byte)(x | shl$0ky7B_Q(value, rightPos & 255)));
   }

   public static final byte setMSB$7apg3OU(byte $this$setMSB_u2d7apg3OU) {
      return setBits$bW95L_I(
         $this$setMSB_u2d7apg3OU, $this$setMSB_u2d7apg3OU, KotlinBruecke.UByte_constructor$impl((byte)7), KotlinBruecke.UByte_constructor$impl((byte)1)
      );
   }

   public static final byte makeFromNibbles$YVftJsw(byte highNibble, byte lowNibble) {
      byte result = shl$0ky7B_Q(highNibble, 4);
      return KotlinBruecke.UByte_constructor$impl((byte)(result | lowNibble));
   }

   public static final short shl$vckuEUM(short $this$shl_u2dvckuEUM, int bitCount) {
      return KotlinBruecke.UShort_constructor$impl((short)(($this$shl_u2dvckuEUM & '\uffff') << bitCount));
   }

   public static final short ushr$vckuEUM(short $this$ushr_u2dvckuEUM, int bitCount) {
      return KotlinBruecke.UShort_constructor$impl((short)(($this$ushr_u2dvckuEUM & '\uffff') >>> bitCount));
   }

   public static final boolean isMSBSet$xj2QHRw(short $this$isMSBSet_u2dxj2QHRw) {
      short shiftedValue = ushr$vckuEUM($this$isMSBSet_u2dxj2QHRw, 15);
      byte zero = 0;
      return UnsignedKt.uintCompare(KotlinBruecke.UInt_constructor$impl(shiftedValue & 65535), zero) > 0;
   }

   public static final int getBits(int x, int pos, int n) {
      return x >> pos + 1 - n & ~(-1 << n);
   }

   public static final int setBits(int x, int rightPos, int value) {
      return x | value << rightPos;
   }

   public static final boolean getBit$vckuEUM(short $this$getBit_u2dvckuEUM, int index) {
      return Intrinsics.compare(
            KotlinBruecke.UShort_constructor$impl((short)($this$getBit_u2dvckuEUM & KotlinBruecke.UShort_constructor$impl((short)(1 << 16 - index - 1))))
               & 65535,
            KotlinBruecke.UShort_constructor$impl((short)0) & 65535
         )
         > 0;
   }

   public static final short setBit$_TFR7lA(short $this$setBit_u2d_TFR7lA, int index, boolean value) {
      return value
         ? KotlinBruecke.UShort_constructor$impl((short)($this$setBit_u2d_TFR7lA | KotlinBruecke.UShort_constructor$impl((short)(1 << 16 - index - 1))))
         : KotlinBruecke.UShort_constructor$impl(
            (short)(
               $this$setBit_u2d_TFR7lA
                  & KotlinBruecke.UShort_constructor$impl((short)(~setBit$_TFR7lA(KotlinBruecke.UShort_constructor$impl((short)0), index, true)))
            )
         );
   }

   public static final int firstClearBit$xj2QHRw(short $this$firstClearBit_u2dxj2QHRw) {
      for (int i = 0; i < 16; i++) {
         if (!getBit$vckuEUM($this$firstClearBit_u2dxj2QHRw, i)) {
            return i;
         }
      }

      throw new IllegalStateException("no clear bit found".toString());
   }
}
