package com.bosch.ebike.diagnostic.service.bes3.bike.data;

import kotlin.Metadata;
import kotlinbruecke.KotlinBruecke;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0012\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0004R\u001c\u0010\u0005\u001a\u00020\u0006\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b!\u00a8\u0006\u000f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Precondition;",
         "",
         "maskUInt",
         "Lkotlin/UInt;",
         "(Ljava/lang/String;II)V",
         "mask",
         "Lkotlin/UShort;",
         "getMask-Mh2AYeg",
         "()S",
         "S",
         "DRIVE_UNIT_STANDSTIL",
         "BBP1_SOC",
         "BBP2_SOC",
         "BRC_SOC",
         "CHARGER_CONNECTED",
         "eds-domain-bes3"
   }
)
public enum Precondition {
   DRIVE_UNIT_STANDSTIL(KotlinBruecke.UInt_constructor$impl(1 << 0)),
   BBP1_SOC(KotlinBruecke.UInt_constructor$impl(1 << 1)),
   BBP2_SOC(KotlinBruecke.UInt_constructor$impl(1 << 2)),
   BRC_SOC(KotlinBruecke.UInt_constructor$impl(1 << 4)),
   CHARGER_CONNECTED(KotlinBruecke.UInt_constructor$impl(1 << 5));

   private final short mask;
   private static final Precondition[] $VALUES = $values();

   Precondition(int maskUInt) {
      this.mask = KotlinBruecke.UShort_constructor$impl((short)maskUInt);
   }

   public final short getMask$Mh2AYeg() {
      return this.mask;
   }

   private static final Precondition[] $values() {
      return new Precondition[]{DRIVE_UNIT_STANDSTIL, BBP1_SOC, BBP2_SOC, BRC_SOC, CHARGER_CONNECTED};
   }
}
