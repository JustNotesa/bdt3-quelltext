package com.bosch.ebike.diagnostic.bdp.ui.bct.view.componentpanel;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCallout;
import com.bosch.ebike.diagnostic.base.ui.util.BindingUtils;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.BctOverviewTexts;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties.TxtProperties;
import javafx.fxml.FXML;
import javafx.scene.layout.VBox;

public class BctWinterStorageOutcomeView extends BdView<BctWinterStorageOutcomeViewModel> {
   @FXML
   private BdCallout bctWinterStorageCallout;
   @FXML
   private WinterStorageWidget winterStorageWidget;
   @FXML
   private BdLabel bctWinterStorageWidgetTitle;
   @FXML
   private BdLabel bctWinterStorageCalloutTitle;
   @FXML
   private VBox bctWinterStorageWidgetColumn;
   @InjectTexts
   private BctOverviewTexts bctOverviewTexts;
   @InjectTexts
   private TxtProperties sharedTexts;
   public static final String WINTER_STORAGE_COLUMN = "winterStorageColumn";

   @Override
   protected void doInitialize() {
      this.bctWinterStorageWidgetColumn.idProperty().set("winterStorageColumn");
      this.winterStorageWidget.currentCapacityProperty().bind(this.viewModel.getSocWidgetProperty());
      this.viewModel.getBctWinterStorageSocCalloutProperty().assign(this.bctWinterStorageCallout);
      this.bctWinterStorageWidgetTitle.textProperty().bind(this.bctOverviewTexts.batteryStateOfCharge());
      this.bctWinterStorageCalloutTitle.textProperty().bind(this.sharedTexts.information());
      this.bctWinterStorageCalloutTitle.visibleProperty().bind(this.viewModel.getIsWinterStorageWidgetVisibleProperty());
      BindingUtils.managedPropertyToVisibilityBinding(this.bctWinterStorageCalloutTitle);
      this.bctWinterStorageWidgetColumn.visibleProperty().bind(this.viewModel.getIsWinterStorageWidgetVisibleProperty());
      BindingUtils.managedPropertyToVisibilityBinding(this.bctWinterStorageWidgetColumn);
   }
}
