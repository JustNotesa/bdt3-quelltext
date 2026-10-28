package com.bosch.ebike.diagnostic.bdp.ui.bct.view.componentpanel;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCallout;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutBase.CalloutType;
import com.bosch.ebike.diagnostic.bdp.ui.bct.control.batteryinformation.BdBatteryInformation;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.BctOverviewTexts;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties.TxtProperties;
import javafx.fxml.FXML;

public class BctCapacityTestOutcomeSuccessfulView extends BdView<BctCapacityTestOutcomeSuccessfulViewModel> {
   @FXML
   private BdLabel bctCapacityTestNominalTitle;
   @FXML
   private BdLabel bctCapacityTestResultTitle;
   @FXML
   private BdLabel bctCapacityTestCalloutTitle;
   @FXML
   private BdBatteryInformation bctCapacityTestNominalWidget;
   @FXML
   private BdBatteryInformation bctCapacityTestResultWidget;
   @FXML
   private BdCallout bctCapacityTestFinishedCallout;
   @FXML
   private BdCallout bctCapacityTestFinishedValueCallout;
   @InjectTexts
   private BctOverviewTexts bctOverviewTexts;
   @InjectTexts
   private TxtProperties sharedTexts;

   @Override
   protected void doInitialize() {
      this.bctCapacityTestNominalTitle.textProperty().bind(this.sharedTexts.nominalValue());
      this.bctCapacityTestResultTitle.textProperty().bind(this.bctOverviewTexts.testResultTitle());
      this.bctCapacityTestCalloutTitle.textProperty().bind(this.sharedTexts.information());
      this.bctCapacityTestNominalWidget.isGreyProperty().set(true);
      this.bctCapacityTestNominalWidget.percentProperty().set(100);
      this.bctCapacityTestNominalWidget.capacityProperty().bind(this.viewModel.getNominalCapacityProperty());
      this.bctCapacityTestResultWidget.isGreyProperty().set(false);
      this.bctCapacityTestResultWidget.percentProperty().bind(this.viewModel.getPercentProperty());
      this.bctCapacityTestResultWidget.capacityProperty().bind(this.viewModel.getMeasuredCapacityProperty());
      this.bctCapacityTestFinishedCallout.labelTextProperty().bind(this.bctOverviewTexts.bctCapacityTestFinished());
      this.bctCapacityTestFinishedCallout.setType(CalloutType.SUCCESS);
      this.bctCapacityTestFinishedValueCallout.labelTextProperty().bind(this.viewModel.getFormattedBctCapacityTestFinishedValue());
      this.bctCapacityTestFinishedValueCallout.setType(CalloutType.INFO);
   }
}
