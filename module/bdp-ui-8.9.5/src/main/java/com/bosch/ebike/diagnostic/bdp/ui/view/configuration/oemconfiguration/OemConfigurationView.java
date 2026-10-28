package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.oemconfiguration;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.style.BdFormatter;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.KmhMphUnitSystemWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.details.BikeConfigurationDetailsView;
import com.google.inject.Inject;
import javafx.fxml.FXML;

public class OemConfigurationView extends BdView<OemConfigurationViewModel> {
   public static final String OEM_CONFIGURATION_VIEW = "oemConfigurationView";
   public static final String TXT_TITLE = "txtTitle";
   public static final String VIEW_DETAILS = "viewDetails";
   public static final String BTN_EDIT = "btnEdit";
   public static final String BTN_UPDATE = "btnUpdate";
   @FXML
   private BdText txtTitle;
   @FXML
   private BikeConfigurationDetailsView viewDetails;
   @FXML
   private BdButton btnEdit;
   @FXML
   private BdButton btnUpdate;
   @Inject
   private BdPropertiesFactory propertiesFactory;
   @Inject
   private BdFormatter formatter;
   @Inject
   private LanguageWrapper language;
   @Inject
   private KmhMphUnitSystemWrapper kmUnitSystem;

   @Override
   protected void doInitialize() {
      this.bindTexts();
      this.bindControls();
      this.btnEdit.setIcon(BdIcon.SETTINGS_EDITOR);
      this.btnUpdate.setIcon(BdIcon.REFRESH_CLOUD);
      this.viewDetails.initInPlaceOfDI(this.language, this.propertiesFactory, this.kmUnitSystem, this.formatter);
      this.viewDetails.setVariant(BikeConfigurationDetailsView.Variant.MANUFACTURER_CONFIGURATION);
      ListenerHandle.<Boolean>createReadableFor(this.viewModel.showSecondSpeedSourceProperty(), isShow -> this.viewDetails.setSecondSpeedSourceVisible(isShow))
         .readAndSubscribe();
      this.viewModel.configurationDetailsProperty().addListener((obs, prev, curr) -> this.viewDetails.setConfigurationDetails(curr));
      this.btnUpdate.setOnMouseClicked(e -> this.viewModel.reloadModel());
   }

   private void bindTexts() {
      this.txtTitle.textProperty().bind(this.viewModel.textProperties().title());
   }

   private void bindControls() {
      this.viewModel.btnEditProperty().assign(this.btnEdit);
      this.viewModel.btnUpdateProperty().assign(this.btnUpdate);
   }
}
