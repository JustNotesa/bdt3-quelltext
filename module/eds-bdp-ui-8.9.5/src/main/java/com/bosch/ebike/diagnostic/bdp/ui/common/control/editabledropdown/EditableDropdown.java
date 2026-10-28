package com.bosch.ebike.diagnostic.bdp.ui.common.control.editabledropdown;

import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonBase.ButtonType;
import com.bosch.ebike.diagnostic.base.ui.control.dropdown.BdDropDown;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.labeltext.BdLabelText;
import com.bosch.ebike.diagnostic.base.ui.control.labeltext.BdLabelTextProperty;
import javafx.collections.ObservableList;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import org.apache.commons.lang3.StringUtils;

public class EditableDropdown extends StackPane {
   private final BdLabelText labelTextControl = new BdLabelText();
   private final BdDropDown<String> bdDropDown = new BdDropDown<>();
   private final BdButton button = new BdButton();
   private final HBox panWrapper = new HBox();

   public EditableDropdown() {
      this.initHBox();
      this.initButton();
      this.initLabelText();
      this.initBdDropDown();
      this.panWrapper.getChildren().addAll(this.labelTextControl, this.button);
      this.getChildren().addAll(this.bdDropDown, this.panWrapper);
      this.initStyling();
   }

   private void initHBox() {
      this.panWrapper.setFillHeight(false);
      this.panWrapper.maxHeightProperty().bind(this.labelTextControl.heightProperty());
      this.panWrapper.prefHeightProperty().bind(this.labelTextControl.heightProperty());
      this.panWrapper.minHeightProperty().bind(this.labelTextControl.heightProperty());
   }

   private void initButton() {
      this.button.setOnAction(event -> {
         this.bdDropDown.valueProperty().set(null);
         this.bdDropDown.toggleComboBox();
      });
      this.button.setIcon(BdIcon.DOWN);
      this.button.typeProperty().set(ButtonType.PRIMARY);
   }

   private void initLabelText() {
      this.labelTextControl.prefWidthProperty().bind(this.widthProperty().subtract(this.button.prefWidthProperty()));
   }

   private void initBdDropDown() {
      this.bdDropDown.maxHeightProperty().bind(this.panWrapper.heightProperty());
      this.bdDropDown.maxWidthProperty().bind(this.panWrapper.widthProperty());
      this.bdDropDown.prefHeightProperty().bind(this.panWrapper.heightProperty());
      this.bdDropDown.prefWidthProperty().bind(this.panWrapper.widthProperty());
      this.bdDropDown.minHeightProperty().bind(this.panWrapper.heightProperty());
      this.bdDropDown.minWidthProperty().bind(this.panWrapper.widthProperty());
      this.bdDropDown.backgroundTypeProperty().bind(this.labelTextControl.backgroundTypeProperty());
      this.bdDropDown.valueProperty().addListener((observable, oldValue, newValue) -> {
         if (StringUtils.isNotEmpty(newValue)) {
            this.labelTextControl.textProperty().set(newValue);
         }
      });
   }

   private void initStyling() {
      this.getStylesheets().add(this.getClass().getResource("/css/main.css").toExternalForm());
   }

   public ObservableList<String> getItems() {
      return this.bdDropDown.getItems();
   }

   public void setLabelTextProperty(BdLabelTextProperty labelTextProperty) {
      labelTextProperty.assign(this.labelTextControl);
   }
}
