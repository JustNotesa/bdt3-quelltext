package com.bosch.ebike.diagnostic.feature.bikeupdate.data;

import kotlin.Metadata;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\t",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateComponentStatus;",
         "",
         "(Ljava/lang/String;I)V",
         "FINISHED_SUCCESSFULLY",
         "RUNNING",
         "FINISHED_ERROR",
         "COMPONENT_NOT_AVAILABLE",
         "IDLE",
         "WAITING_FOR_USER_INTERACTION",
         "bdp-feature"
   }
)
public enum BikeUpdateComponentStatus {
   FINISHED_SUCCESSFULLY,
   RUNNING,
   FINISHED_ERROR,
   COMPONENT_NOT_AVAILABLE,
   IDLE,
   WAITING_FOR_USER_INTERACTION;

   private static final BikeUpdateComponentStatus[] $VALUES = $values();

   private static final BikeUpdateComponentStatus[] $values() {
      return new BikeUpdateComponentStatus[]{FINISHED_SUCCESSFULLY, RUNNING, FINISHED_ERROR, COMPONENT_NOT_AVAILABLE, IDLE, WAITING_FOR_USER_INTERACTION};
   }
}
