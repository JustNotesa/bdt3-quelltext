package com.bosch.ebike.diagnostic.bdp.ui.view.cloudservice.tile.upload;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.base.ui.control.link.BdLink;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.BdControlPropertyBinder;
import javafx.fxml.FXML;
import javafx.scene.layout.VBox;

public class ProductionDataUploadTileView extends BdView<ProductionDataUploadTileViewModel> {
   public static final String PRODUCTION_DATA_UPLOAD_TILE_VIEW = "panProductionDataUploadTile";
   public static final String TXT_TITLE = "txtTitle";
   public static final String ICO_UPLOAD_PRODUCTION_DATA = "icoUploadProductionData";
   public static final String LNK_UPLOAD_PRODUCTION_DATA = "lnkUploadProductionData";
   @FXML
   private VBox panProductionDataUploadTile;
   @FXML
   private BdLabel txtTitle;
   @FXML
   private BdIconView icoUploadProductionData;
   @FXML
   private BdLink lnkUploadProductionData;

   @Override
   protected void doInitialize() {
      this.bindTexts();
      this.bindControls();
   }

   private void bindTexts() {
      this.txtTitle.textProperty().bind(this.viewModel.textProperties().uploadProductionData());
   }

   private void bindControls() {
      BdControlPropertyBinder.bind(this.lnkUploadProductionData, this.viewModel.uploadProductionDataLinkProperty());
      this.icoUploadProductionData.setOnMouseClicked(event -> this.viewModel.onUploadProductionDataButtonCLicked());
      this.lnkUploadProductionData.setOnAction(event -> this.viewModel.onUploadProductionDataButtonCLicked());
      this.panProductionDataUploadTile.managedProperty().bind(this.viewModel.tileVisibleProperty());
      this.panProductionDataUploadTile.visibleProperty().bind(this.panProductionDataUploadTile.managedProperty());
   }
}
