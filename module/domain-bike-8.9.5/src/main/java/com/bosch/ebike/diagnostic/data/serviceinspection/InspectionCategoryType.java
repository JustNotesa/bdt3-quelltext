package com.bosch.ebike.diagnostic.data.serviceinspection;

import kotlin.Metadata;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b\u00a8\u0006\f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/data/serviceinspection/InspectionCategoryType;",
         "",
         "(Ljava/lang/String;I)V",
         "REMOTE",
         "DRIVE_UNIT",
         "BATTERY",
         "HEAD_UNIT",
         "ABS",
         "BCM",
         "REMOTE_BLE",
         "HEAD_UNIT_BLE",
         "MISC",
         "domain-bike"
   }
)
public enum InspectionCategoryType {
   REMOTE,
   DRIVE_UNIT,
   BATTERY,
   HEAD_UNIT,
   ABS,
   BCM,
   REMOTE_BLE,
   HEAD_UNIT_BLE,
   MISC;

   private static final InspectionCategoryType[] $VALUES = $values();

   private static final InspectionCategoryType[] $values() {
      return new InspectionCategoryType[]{REMOTE, DRIVE_UNIT, BATTERY, HEAD_UNIT, ABS, BCM, REMOTE_BLE, HEAD_UNIT_BLE, MISC};
   }
}
