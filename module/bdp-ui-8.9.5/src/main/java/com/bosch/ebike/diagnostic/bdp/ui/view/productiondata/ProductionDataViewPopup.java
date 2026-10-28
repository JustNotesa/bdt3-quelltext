package com.bosch.ebike.diagnostic.bdp.ui.view.productiondata;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.google.inject.Inject;
import de.saxsys.mvvmfx.utils.commands.Action;

public class ProductionDataViewPopup extends BdViewPopup<ProductionDataView, ProductionDataViewModel, Void> {
   public static final PopupPriority popupPriority = PopupPriority.PRODUCTION_DATA;

   @Inject
   public ProductionDataViewPopup(BdFluentViewLoader viewLoader) {
      super(discard -> {}, popupPriority.getContext(), popupPriority.getPriority(), viewLoader);
   }

   @Override
   protected void bindActions() {
      this.getViewModel().setExitAction(new Action() {
         @Override
         protected void action() {
            ProductionDataViewPopup.this.close(null);
         }
      });
   }

   public interface Provider {
      ProductionDataViewPopup get();
   }
}
