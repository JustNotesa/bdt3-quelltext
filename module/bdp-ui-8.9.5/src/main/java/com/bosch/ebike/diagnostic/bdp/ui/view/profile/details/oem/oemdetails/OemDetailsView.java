package com.bosch.ebike.diagnostic.bdp.ui.view.profile.details.oem.oemdetails;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.list.BdList;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.BdControlPropertyBinder;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.IntegerBinding;
import javafx.fxml.FXML;
import javafx.scene.layout.HBox;

public class OemDetailsView extends BdView<OemDetailsViewModel> {
   public static final String OEM_DETAILS_VIEW = "oemDetailsView";
   public static final String TXT_MANUFACTURER_NAME = "txtManufacturerName";
   public static final String LST_BRANDS = "lstBrands";
   @FXML
   BdLabel txtManufacturerName;
   @FXML
   BdList lstBrands;
   @FXML
   HBox hBox;

   @Override
   protected void doInitialize() {
      this.txtManufacturerName.textProperty().bind(this.viewModel.getManufacturerDetailsValueProperty());
      BdControlPropertyBinder.bind(this.lstBrands, this.viewModel.getBrandsProperty());
      this.hBox.minHeightProperty().bind(this.listItemsSize());
      this.lstBrands.prefHeightProperty().bind(this.listItemsSize());
   }

   private IntegerBinding listItemsSize() {
      return Bindings.size(this.lstBrands.getItems()).multiply(42).add(10);
   }
}
