package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.tablebasic;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import javafx.beans.property.ObjectProperty;

public interface ActuatorTableViewModel extends BdViewModel {
   ObjectProperty<? extends ActuatorBasicTable<? extends ActuatorBasicTableRow>> tableProperty();
}
