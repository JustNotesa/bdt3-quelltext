package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.production.data;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.labeltext.BdLabelText;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.editabledropdown.EditableDropdown;
import javafx.fxml.FXML;

public class ProductionDataTileView extends BdView<ProductionDataTileViewModel> {
   public static final String PRODUCTION_DATA_TILE_VIEW = "productionDataTileView";
   public static final String TXT_TITLE = "txtTitle";
   public static final String TXT_BATTERY_KEY_LOCK_NUMBER_LABEL = "txtBatteryKeyLockNumberLabel";
   public static final String TXT_EBIKE_ID_LABEL = "txtEBikeIdLabel";
   public static final String TXT_OEM_NOTE_LABEL = "txtOemNoteLabel";
   @FXML
   private BdText txtTitle;
   @FXML
   private BdLabelText txtBatteryKeyLockNumberLabel;
   @FXML
   private BdLabelText txtEBikeIdLabel;
   @FXML
   private BdLabelText txtOemNoteLabel;
   @FXML
   private EditableDropdown drpArticleNumber;

   @Override
   protected void doInitialize() {
      this.bindControls();
      this.bindTexts();
   }

   private void bindControls() {
      this.viewModel.batteryKeyLockNumberLabelTextProperty().assign(this.txtBatteryKeyLockNumberLabel);
      this.viewModel.eBikeIdLabelTextProperty().assign(this.txtEBikeIdLabel);
      this.viewModel.oemNoteLabelTextProperty().assign(this.txtOemNoteLabel);
      this.drpArticleNumber.setLabelTextProperty(this.viewModel.getArticleNumberValueProperty());
      ListenerHandle.<String>createReadableFor(
            this.viewModel.getArticleNumberItems(), () -> this.drpArticleNumber.getItems().setAll(this.viewModel.getArticleNumberItems())
         )
         .readAndSubscribe();
   }

   private void bindTexts() {
      this.txtTitle.textProperty().bind(this.viewModel.textProperties().heading());
   }
}
