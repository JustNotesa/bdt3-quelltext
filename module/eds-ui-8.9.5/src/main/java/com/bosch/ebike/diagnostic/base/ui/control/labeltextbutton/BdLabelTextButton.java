package com.bosch.ebike.diagnostic.base.ui.control.labeltextbutton;

import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.labeltext.BdLabelText;
import com.bosch.ebike.diagnostic.base.ui.style.BdBackgroundType;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.StringProperty;
import javafx.scene.layout.HBox;

public class BdLabelTextButton extends HBox {
   private BdLabelText labelTextControl;
   private BdButton button;
   private Runnable buttonCommand = () -> {};

   public BdLabelTextButton(String labelText) {
      this.createButton();
      this.createLabelText(labelText);
      this.getChildren().addAll(this.labelTextControl, this.button);
      this.addViewLogic();
      this.initStyling();
   }

   public BdLabelTextButton() {
      this("");
   }

   private void createLabelText(String labelText) {
      this.labelTextControl = new BdLabelText();
      this.labelTextControl.labelTextProperty().set(labelText);
      this.labelTextControl.prefWidthProperty().bind(this.widthProperty().subtract(this.button.prefWidthProperty()));
   }

   private void createButton() {
      this.button = new BdButton();
      this.button.setOnAction(event -> this.buttonCommand.run());
      this.button.setIcon(BdIcon.CHECKMARK);
   }

   private void addViewLogic() {
      this.button.disableProperty().bind(this.labelTextControl.textProperty().isEmpty().or(this.labelTextControl.errorProperty()));
   }

   private void initStyling() {
      this.getStylesheets().add(this.getClass().getResource("/css/main.css").toExternalForm());
   }

   public String getText() {
      return this.labelTextControl.textProperty().get();
   }

   public StringProperty getTextfieldTextProperty() {
      return this.labelTextControl.textProperty();
   }

   public StringProperty getLabelTextProperty() {
      return this.labelTextControl.labelTextProperty();
   }

   public ObjectProperty<BdBackgroundType> getLabelTextGrayBackgroundProperty() {
      return this.labelTextControl.backgroundTypeProperty();
   }

   public void setButtonAction(Runnable buttonAction) {
      this.buttonCommand = buttonAction;
   }

   public BdLabelText getLabelTextControl() {
      return this.labelTextControl;
   }
}
