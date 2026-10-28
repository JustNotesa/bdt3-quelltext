package com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.IntegerProperty;

public interface PopupProvider {
   BdPopupControl<Void> getCommunication(IntegerProperty var1, StringBinding var2);

   BdPopupControl<Void> getPdfPrinterError(ErrorResult var1);
}
