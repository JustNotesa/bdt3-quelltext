package com.bosch.ebike.diagnostic.service.bes2.data;

import kotlin.Metadata;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005\u00a8\u0006\u0006",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BikeLightConfiguration;",
         "",
         "(Ljava/lang/String;I)V",
         "ALWAYS_OFF",
         "USE_LIGHT_STATUS_AT_SHUTDOWN",
         "ALWAYS_ON",
         "eds-domain-bes2"
   }
)
public enum Bes2BikeLightConfiguration {
   ALWAYS_OFF,
   USE_LIGHT_STATUS_AT_SHUTDOWN,
   ALWAYS_ON;

   private static final Bes2BikeLightConfiguration[] $VALUES = $values();

   private static final Bes2BikeLightConfiguration[] $values() {
      return new Bes2BikeLightConfiguration[]{ALWAYS_OFF, USE_LIGHT_STATUS_AT_SHUTDOWN, ALWAYS_ON};
   }
}
