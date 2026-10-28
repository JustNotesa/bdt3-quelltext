package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.system;

import com.bosch.ebike.bes3.messagebus.TimeFormatEnumType.TimeFormatEnum;
import com.bosch.ebike.bes3.messagebus.UnitEnumType.UnitEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.EConnectModuleReadiness;
import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.dropdown.BdDropDown;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SystemLanguage;
import javafx.fxml.FXML;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

public class SystemTileView extends BdView<SystemTileViewModel> {
   public static final String SYSTEM_TILE_VIEW = "systemTileView";
   public static final String TXT_TITLE = "txtTitle";
   public static final String DRP_LANGUAGE = "drpLanguage";
   public static final String DRP_TIME_FORMAT = "drpTimeFormat";
   public static final String DRP_UNIT_OF_MEASURE = "drpUnitOfMeasure";
   public static final String SYSTEM_TILE_VIEDRP_CONNECT_MODULE_READYNESS = "drpConnectModuleReadyness";
   public static final String PAN_MANDATORY_HINT = "panHint";
   @FXML
   private Region systemTileView;
   @FXML
   private BdText txtTitle;
   @FXML
   private BdDropDown<SystemLanguage> drpLanguage;
   @FXML
   private BdDropDown<TimeFormatEnum> drpTimeFormat;
   @FXML
   private BdDropDown<UnitEnum> drpUnitOfMeasure;
   @FXML
   private BdDropDown<EConnectModuleReadiness> drpConnectModuleReadiness;
   @FXML
   private BdDropDown<Boolean> drpRangeExtenderReadiness;
   @FXML
   private VBox panHint;
   @FXML
   private BdLabel txtMandatoryFields;

   @Override
   protected void doInitialize() {
      this.bindControls();
      this.bindTexts();
      this.adaptDropDownBehaviour();
   }

   private void bindControls() {
      this.viewModel.languageDropDownProperty().assign(this.drpLanguage);
      this.viewModel.timeFormatDropDownProperty().assign(this.drpTimeFormat);
      this.viewModel.unitOfMeasureDropDownProperty().assign(this.drpUnitOfMeasure);
      this.viewModel.connectModuleReadinessDropDownProperty().assign(this.drpConnectModuleReadiness);
      this.viewModel.rangeExtenderReadinessDropDownProperty().assign(this.drpRangeExtenderReadiness);
      this.viewModel.mandatoryFieldLabelProperty().assign(this.txtMandatoryFields);
      this.panHint.visibleProperty().bind(this.txtMandatoryFields.visibleProperty());
      this.panHint.managedProperty().bind(this.panHint.visibleProperty());
   }

   private void bindTexts() {
      this.txtTitle.textProperty().bind(this.viewModel.getTextProperties().heading());
   }

   private void adaptDropDownBehaviour() {
      this.drpLanguage.prefWidthProperty().bind(this.systemTileView.widthProperty());
      this.drpTimeFormat.prefWidthProperty().bind(this.systemTileView.widthProperty());
      this.drpUnitOfMeasure.prefWidthProperty().bind(this.systemTileView.widthProperty());
      this.drpConnectModuleReadiness.prefWidthProperty().bind(this.systemTileView.widthProperty());
      this.drpRangeExtenderReadiness.prefWidthProperty().bind(this.systemTileView.widthProperty());
   }
}
