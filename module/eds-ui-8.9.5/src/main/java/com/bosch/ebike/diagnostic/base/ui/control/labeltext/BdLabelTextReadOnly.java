package com.bosch.ebike.diagnostic.base.ui.control.labeltext;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.property.BdLabelTextReadOnlyProperty;
import javafx.scene.layout.VBox;
import javafx.scene.text.TextFlow;

public class BdLabelTextReadOnly extends VBox {
   private BdLabelTextReadOnlyProperty labelTextProperty = new BdLabelTextReadOnlyProperty();

   public BdLabelTextReadOnly() {
      this.initControl();
   }

   private void initControl() {
      BdText txtTitle = new BdText();
      txtTitle.textProperty().bind(this.labelTextProperty.titleTextProperty());
      txtTitle.getStyleClass().add("label-text-read-only-title");
      TextFlow txtTitleTextFlow = new TextFlow(txtTitle);
      txtTitleTextFlow.setId("txtTitle");
      BdText txtValue = new BdText();
      txtValue.textProperty().bind(this.labelTextProperty.valueTextProperty());
      txtValue.getStyleClass().add("label-text-read-only-value");
      TextFlow txtValueTextFlow = new TextFlow(txtValue);
      txtValueTextFlow.setId("txtValue");
      this.getStyleClass().add("label-text-read-only");
      this.getChildren().addAll(txtTitleTextFlow, txtValueTextFlow);
   }

   public BdLabelTextReadOnlyProperty labelTextProperty() {
      return this.labelTextProperty;
   }
}
