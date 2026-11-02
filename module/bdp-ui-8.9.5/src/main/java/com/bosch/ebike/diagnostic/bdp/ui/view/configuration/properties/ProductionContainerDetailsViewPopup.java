package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.properties;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.ProductionContainerData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.AbsConfigData;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import javax.annotation.Nullable;

public class ProductionContainerDetailsViewPopup extends BdViewPopup<ProductionContainerDetailsView, ProductionContainerDetailsViewModel, Void> {
   private static final PopupPriority popupPriority = PopupPriority.PRODUCTION_CONTAINER_DETAILS;

   @Inject
   public ProductionContainerDetailsViewPopup(
      @Assisted ProductionContainerData productionContainerData, @Assisted @Nullable AbsConfigData absConfig, BdFluentViewLoader loader
   ) {
      super(null, popupPriority.getContext(), popupPriority.getPriority(), loader);
      this.getPopup().setPrefWidth(800.0);
      this.getViewModel().setDetails(productionContainerData, absConfig);
   }

   @Override
   protected void bindActions() {
      this.getViewModel().closeActionProperty().set(() -> this.close(null));
   }

   public interface Provider {
      ProductionContainerDetailsViewPopup get(ProductionContainerData productionContainerData, @Assisted @Nullable AbsConfigData absConfig);
   }
}
