package com.bosch.ebike.diagnostic.bdp.ui.view.cloudservice.tile.upload;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.CurrentRole;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.property.BdLinkProperty;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import com.google.inject.Inject;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ProductionDataUploadTileViewModel implements BdViewModel {
   private static final Logger LOGGER = LoggerFactory.getLogger(ProductionDataUploadTileViewModel.class);
   private final BdLinkProperty uploadProductionDataLinkProperty = new BdLinkProperty();
   private final ProductionDataUploadTileViewTexts textProperties;
   private final BdPopupProvider popupProvider;
   private final BooleanProperty tileVisibleProperty = new SimpleBooleanProperty(false);
   private final UiParticipantMixin uiParticipantMixin;

   @Inject
   public ProductionDataUploadTileViewModel(BdPropertiesFactory propertiesFactory, BdPopupProvider popupProvider, UiParticipantMixin uiParticipantMixin) {
      this.textProperties = propertiesFactory.createTextProperties(ProductionDataUploadTileViewTexts.class);
      this.popupProvider = popupProvider;
      this.uiParticipantMixin = uiParticipantMixin;
      this.bindTexts();
      this.bindVisibility();
   }

   private void bindTexts() {
      this.uploadProductionDataLinkProperty.textProperty().bind(this.textProperties.uploadProductionData());
   }

   private void bindVisibility() {
      this.uiParticipantMixin.subscribeToDataPointAndReadFromUi(CurrentRole.INSTANCE, it -> this.tileVisibleProperty.setValue(!RoleType.SP.equals(it)));
   }

   public BdLinkProperty uploadProductionDataLinkProperty() {
      return this.uploadProductionDataLinkProperty;
   }

   public ProductionDataUploadTileViewTexts textProperties() {
      return this.textProperties;
   }

   public void onUploadProductionDataButtonCLicked() {
      LOGGER.info("Show 'ProductionDataViewPopup'");
      this.popupProvider.getProductionData().show();
   }

   public BooleanProperty tileVisibleProperty() {
      return this.tileVisibleProperty;
   }
}
