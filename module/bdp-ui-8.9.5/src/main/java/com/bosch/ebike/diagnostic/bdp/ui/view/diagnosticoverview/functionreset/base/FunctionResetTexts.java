package com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.functionreset.base;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "FunctionResetTexts")
public interface FunctionResetTexts extends TextProperties {
   StringBinding txtTransferFailed();

   StringBinding btnCloseWindow();

   StringBinding btnTransferToBike();

   StringBinding txtTransferSuccessful();

   StringBinding txtDoNotDisconnectBike();

   StringBinding btnAbort();

   StringBinding txtResetLockService();

   StringBinding txtResetManipulation();

   StringBinding txtResetManipulationConfirmation();

   StringBinding txtResetLockServiceConfirmation();

   StringBinding txtResetManipulationConfirmDataTransfer();

   StringBinding txtLockServiceFile();

   StringBinding txtDetailsUserInstructionsOne();

   StringBinding txtDetailsUserInstructionsTwo();

   StringBinding txtDetailsUserInstructionsThree();

   StringBinding txtResetLockInfo();

   StringBinding txtDetailsUserInstructionsHeading();

   StringBinding txtConnectEbike();

   StringBinding txtRestartEbike();

   StringBinding txtBikeNotLocked();

   StringBinding txtTransferFailedBikeLock();
}
