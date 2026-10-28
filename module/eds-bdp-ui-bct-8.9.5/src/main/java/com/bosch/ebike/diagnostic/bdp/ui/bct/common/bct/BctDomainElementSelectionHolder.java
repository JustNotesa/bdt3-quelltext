package com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct;

import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctDomainElement;
import com.google.inject.Singleton;
import javafx.beans.property.SimpleObjectProperty;

@Singleton
public class BctDomainElementSelectionHolder {
   public final SimpleObjectProperty<BctDomainElement> selectedBctDomainElement = new SimpleObjectProperty<>(BctDomainElement.UNKNOWN);
}
