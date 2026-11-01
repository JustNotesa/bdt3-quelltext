package com.bosch.ebike.diagnostic.base.domain.communication.simpleprotocol;

import kotlin.Metadata;
import kotlin.UnsignedKt;
import kotlinbruecke.KotlinBruecke;

@Metadata(
   mv = {1, 7, 1},
   k = 2,
   xi = 48,
   d1 = "\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a#\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0006\u0010\u0007\u001a\u001b\u0010\b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u0003\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\n\u0010\u000b\u0082\u0002\u000b\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b\u0019\u00a8\u0006\f",
   d2 = {
         "extractLsbs",
         "Lkotlin/UInt;",
         "uByte",
         "Lkotlin/UByte;",
         "numberOfBits",
         "",
         "extractLsbs-0ky7B_Q",
         "(BI)I",
         "isMsbSet",
         "",
         "isMsbSet-7apg3OU",
         "(B)Z",
         "eds-communication"
   }
)
public final class SimpleProtocolUtilsKt {
   public static final boolean isMsbSet$7apg3OU(byte uByte) {
      byte msbThreshold = 127;
      return UnsignedKt.uintCompare(KotlinBruecke.UInt_constructor$impl(uByte & 255), msbThreshold) > 0;
   }

   public static final int extractLsbs$0ky7B_Q(byte uByte, int numberOfBits) {
      int divisor = UnsignedKt.doubleToUInt(Math.pow(2.0, numberOfBits));
      return KotlinBruecke.UnsignedKt_uintRemainder$J1ME1BU(KotlinBruecke.UInt_constructor$impl(uByte & 0xFF), divisor);
   }
}
