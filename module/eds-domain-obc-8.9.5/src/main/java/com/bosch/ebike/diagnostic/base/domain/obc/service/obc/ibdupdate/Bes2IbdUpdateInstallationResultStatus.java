package com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate;

import kotlin.Metadata;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f\u00a8\u0006\r",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/Bes2IbdUpdateInstallationResultStatus;",
         "",
         "(Ljava/lang/String;I)V",
         "UNKNOWN",
         "SUCCESSFUL",
         "ERROR_GENERAL",
         "ERROR_NETWORK",
         "ERROR_PRECONDITIONS",
         "BDU_FAILED",
         "BUI_FAILED",
         "BAS_FAILED",
         "BBP1_FAILED",
         "BBP2_FAILED",
         "eds-domain-obc"
   }
)
public enum Bes2IbdUpdateInstallationResultStatus {
   UNKNOWN,
   SUCCESSFUL,
   ERROR_GENERAL,
   ERROR_NETWORK,
   ERROR_PRECONDITIONS,
   BDU_FAILED,
   BUI_FAILED,
   BAS_FAILED,
   BBP1_FAILED,
   BBP2_FAILED;

   private static final Bes2IbdUpdateInstallationResultStatus[] $VALUES = $values();

   private static final Bes2IbdUpdateInstallationResultStatus[] $values() {
      return new Bes2IbdUpdateInstallationResultStatus[]{
         UNKNOWN, SUCCESSFUL, ERROR_GENERAL, ERROR_NETWORK, ERROR_PRECONDITIONS, BDU_FAILED, BUI_FAILED, BAS_FAILED, BBP1_FAILED, BBP2_FAILED
      };
   }
}
