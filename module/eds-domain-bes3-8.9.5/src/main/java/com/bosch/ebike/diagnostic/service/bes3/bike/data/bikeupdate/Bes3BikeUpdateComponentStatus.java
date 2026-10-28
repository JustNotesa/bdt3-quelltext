package com.bosch.ebike.diagnostic.service.bes3.bike.data.bikeupdate;

import kotlin.Metadata;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\t",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/bikeupdate/Bes3BikeUpdateComponentStatus;",
         "",
         "(Ljava/lang/String;I)V",
         "COMPONENT_NOT_AVAILABLE",
         "UPDATE_NOT_AVAILABLE",
         "UPDATE_PENDING",
         "UPDATE_RUNNING",
         "UPDATE_FINISHED_SUCCESSFULLY",
         "UPDATE_FINISHED_ERROR",
         "eds-domain-bes3"
   }
)
public enum Bes3BikeUpdateComponentStatus {
   COMPONENT_NOT_AVAILABLE,
   UPDATE_NOT_AVAILABLE,
   UPDATE_PENDING,
   UPDATE_RUNNING,
   UPDATE_FINISHED_SUCCESSFULLY,
   UPDATE_FINISHED_ERROR;

   private static final Bes3BikeUpdateComponentStatus[] $VALUES = $values();

   private static final Bes3BikeUpdateComponentStatus[] $values() {
      return new Bes3BikeUpdateComponentStatus[]{
         COMPONENT_NOT_AVAILABLE, UPDATE_NOT_AVAILABLE, UPDATE_PENDING, UPDATE_RUNNING, UPDATE_FINISHED_SUCCESSFULLY, UPDATE_FINISHED_ERROR
      };
   }
}
