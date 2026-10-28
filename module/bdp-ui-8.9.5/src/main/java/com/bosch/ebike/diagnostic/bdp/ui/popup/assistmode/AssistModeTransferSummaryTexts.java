package com.bosch.ebike.diagnostic.bdp.ui.popup.assistmode;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

public interface AssistModeTransferSummaryTexts {
   @Bundle(tag = "diagnostic", prefix = "AssistModeTransfer")
   interface AssistModeTransferTexts extends TextProperties {
      StringBinding hintBikeShutdown();
   }

   @Bundle(tag = "shared", prefix = "SharedProperties")
   interface SharedTexts extends TextProperties {
      StringBinding cancel();
   }

   @Bundle(tag = "diagnostic", prefix = "SupportModeTable")
   interface TableTexts extends TextProperties {
      StringBinding action();

      StringBinding displayName();

      StringBinding description();

      StringBinding install();

      StringBinding deinstall();
   }

   @Bundle(tag = "diagnostic", prefix = "BikeTransferView")
   interface TransferTexts extends TextProperties {
      StringBinding transferToBike();
   }
}
