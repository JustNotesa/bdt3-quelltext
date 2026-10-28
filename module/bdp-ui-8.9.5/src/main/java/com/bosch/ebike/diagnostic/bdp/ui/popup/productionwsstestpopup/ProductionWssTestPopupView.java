package com.bosch.ebike.diagnostic.bdp.ui.popup.productionwsstestpopup;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCallout;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutBase.CalloutType;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupViewBase;
import com.google.common.base.Strings;
import java.util.function.Consumer;
import javafx.beans.property.ObjectProperty;
import javafx.beans.value.ObservableBooleanValue;
import javafx.beans.value.ObservableObjectValue;
import javafx.beans.value.ObservableStringValue;
import javafx.geometry.HPos;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.RowConstraints;
import javafx.scene.paint.Paint;

public class ProductionWssTestPopupView extends BdSimplePopupViewBase<ProductionWssTestPopupViewModel> {
   @Override
   protected void extend() {
      GridPane container = this.createGridPane();
      BdText txtFrontWheel = this.createWheelText("txtFrontWheel", this.viewModel.frontWheelText(), this.viewModel.frontWheelAvailable(), false);
      BdText txtRearWheel = this.createWheelText("txtRearWheel", this.viewModel.rearWheelText(), this.viewModel.rearWheelAvailable(), false);
      BdText txtFrontResult = this.createWheelText("txtFrontWheelResult", this.viewModel.frontResultText(), this.viewModel.frontWheelAvailable(), true);
      BdText txtRearResult = this.createWheelText("txtRearWheelResult", this.viewModel.rearResultText(), this.viewModel.rearWheelAvailable(), true);
      BdIconView imgFrontResult = this.createIcon(
         "imgFrontResult", this.viewModel.frontWheelResultIcon(), this.viewModel.frontWheelResultIconColor(), this.viewModel.frontWheelAvailable()
      );
      BdIconView imgRearResult = this.createIcon(
         "imgRearResult", this.viewModel.rearWheelResultIcon(), this.viewModel.rearWheelResultIconColor(), this.viewModel.rearWheelAvailable()
      );
      BdCallout info = this.createCallout("info", this.viewModel.infoText(), CalloutType.INFO);
      BdCallout warning = this.createCallout("warning", this.viewModel.warningText(), CalloutType.WARNING);
      container.add(txtFrontWheel, 0, 0);
      container.add(txtFrontResult, 1, 0);
      container.add(imgFrontResult, 2, 0);
      container.add(txtRearWheel, 0, 1);
      container.add(txtRearResult, 1, 1);
      container.add(imgRearResult, 2, 1);
      container.add(info, 0, 2, 3, 1);
      container.add(warning, 0, 3, 3, 1);
      this.contentRegionProperty().set(container);
   }

   private GridPane createGridPane() {
      GridPane gridPane = new GridPane();
      gridPane.setId("pnlExtendContent");
      gridPane.setHgap(10.0);
      gridPane.setVgap(10.0);
      ColumnConstraints col1 = new ColumnConstraints();
      ColumnConstraints col2 = new ColumnConstraints();
      col2.setHgrow(Priority.ALWAYS);
      col2.setHalignment(HPos.RIGHT);
      ColumnConstraints col3 = new ColumnConstraints();
      col3.setMinWidth(40.0);
      gridPane.getColumnConstraints().addAll(col1, col2, col3);
      RowConstraints row1 = new RowConstraints();
      RowConstraints row2 = new RowConstraints();
      RowConstraints row3 = new RowConstraints();
      RowConstraints row4 = new RowConstraints();
      gridPane.getRowConstraints().addAll(row1, row2, row3, row4);
      return gridPane;
   }

   private BdText createWheelText(String id, ObservableStringValue value, ObservableBooleanValue visible, boolean isBold) {
      BdText bdText = new BdText();
      bdText.textProperty().bind(value);
      bdText.setId(id);
      bdText.visibleProperty().bind(visible);
      bdText.managedProperty().bind(bdText.visibleProperty());
      bdText.getStyleClass().addAll("popup-normal-text", isBold ? "bd-font-weight--bold" : "bd-font-weight--light");
      return bdText;
   }

   private BdIconView createIcon(String id, ObservableObjectValue<BdIcon> icon, ObjectProperty<Paint> color, ObservableBooleanValue visible) {
      BdIconView bdIconView = new BdIconView();
      bdIconView.setId(id);
      bdIconView.iconProperty().bind(icon);
      bdIconView.fillProperty().bindBidirectional(color);
      bdIconView.visibleProperty().bind(visible);
      bdIconView.managedProperty().bind(bdIconView.visibleProperty());
      bdIconView.getStyleClass().addAll("popup-normal-text-icon");
      return bdIconView;
   }

   private BdCallout createCallout(String id, ObservableStringValue text, CalloutType type) {
      BdCallout bdCallout = new BdCallout();
      bdCallout.setId(id);
      bdCallout.setType(type);
      Consumer<String> calloutTextConsumer = str -> {
         boolean showCallout = !Strings.isNullOrEmpty(str);
         bdCallout.managedProperty().set(showCallout);
         bdCallout.visibleProperty().set(showCallout);
         if (showCallout) {
            bdCallout.labelTextProperty().set(str);
         } else {
            bdCallout.labelTextProperty().set("");
         }
      };
      calloutTextConsumer.accept(text.get());
      text.addListener((obs, prev, curr) -> calloutTextConsumer.accept(curr));
      return bdCallout;
   }
}
