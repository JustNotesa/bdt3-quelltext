package com.bosch.ebike.diagnostic.bdp.ui.view.statusarea;

import com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewComponent;
import com.google.inject.ImplementedBy;
import javafx.beans.property.ObjectPropertyBase;

@ImplementedBy(StatusAreaViewModel.class)
public interface StatusAreaAccess {
   ObjectPropertyBase<DiagnosticOverviewComponent> selectedComponentProperty();
}
