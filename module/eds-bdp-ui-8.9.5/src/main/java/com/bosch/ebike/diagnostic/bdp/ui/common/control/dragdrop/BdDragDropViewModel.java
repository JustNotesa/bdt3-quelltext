package com.bosch.ebike.diagnostic.bdp.ui.common.control.dragdrop;

import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import de.saxsys.mvvmfx.ViewModel;
import javax.inject.Inject;

public class BdDragDropViewModel implements ViewModel {
   private final BdPropertiesFactory propertiesFactory;

   @Inject
   public BdDragDropViewModel(BdPropertiesFactory propertiesFactory) {
      this.propertiesFactory = propertiesFactory;
   }

   public BdPropertiesFactory getPropertiesFactory() {
      return this.propertiesFactory;
   }
}
