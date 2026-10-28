package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application;

import kotlin.Metadata;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007\u00a8\u0006\b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpUpdateState;",
         "",
         "(Ljava/lang/String;I)V",
         "IDLE",
         "SEARCHING_FOR_UPDATES",
         "UPDATES_DOWNLOADING",
         "UPDATE_DOWNLOAD_FINISHED",
         "UPDATE_DOWNLOAD_ERROR",
         "domain-framework"
   }
)
public enum BdpUpdateState {
   IDLE,
   SEARCHING_FOR_UPDATES,
   UPDATES_DOWNLOADING,
   UPDATE_DOWNLOAD_FINISHED,
   UPDATE_DOWNLOAD_ERROR;

   private static final BdpUpdateState[] $VALUES = $values();

   private static final BdpUpdateState[] $values() {
      return new BdpUpdateState[]{IDLE, SEARCHING_FOR_UPDATES, UPDATES_DOWNLOADING, UPDATE_DOWNLOAD_FINISHED, UPDATE_DOWNLOAD_ERROR};
   }
}
