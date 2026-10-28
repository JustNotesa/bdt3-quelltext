package com.bosch.ebike.diagnostic.base.ui.control.radiobutton;

import com.bosch.ebike.diagnostic.base.ui.control.BdHBox;
import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.base.BdStackPane;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlBase;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlDeactivation;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlInfo;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlLabel;
import com.bosch.ebike.diagnostic.base.ui.control.base.behavior.ControlBaseBehavior;
import com.bosch.ebike.diagnostic.base.ui.control.base.behavior.ControlBehavior;
import com.bosch.ebike.diagnostic.base.ui.control.base.behavior.ControlDeactivationBehavior;
import com.bosch.ebike.diagnostic.base.ui.control.base.behavior.ControlInfoBehavior;
import com.bosch.ebike.diagnostic.base.ui.control.base.behavior.ControlLabelBehavior;
import com.bosch.ebike.diagnostic.base.ui.control.base.behavior.ControlTooltipBehavior;
import com.bosch.ebike.diagnostic.base.ui.property.sizeproperties.ComputedSizeProperties;
import com.bosch.ebike.diagnostic.base.ui.property.sizeproperties.HasComputedSizePropertiesImpl;
import com.bosch.ebike.diagnostic.base.ui.style.BdBackgroundType;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.css.PseudoClass;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.StackPane;

public class BdRadioButton extends BdStackPane implements BdRadioButtonBase, HasComputedSizePropertiesImpl {
   private static final PseudoClass PSEUDO_CLASS_SELECTED = PseudoClass.getPseudoClass("selected");
   private static final String CONTROL_STYLE_CLASS_NAME = "bd-radiobutton";
   private static final String RADIO_BUTTON_STYLE_CLASS_NAME = "bd-radiobutton-button";
   private static final String LABEL_STYLE_CLASS_NAME = "bd-radiobutton-label";
   private static final String LABEL_FONT_SIZE = "bd-font-size--16";
   private final StackPane disableNode = new StackPane();
   private final RadioButton radioButton = new RadioButton();
   private final BdLabel bdLabel = new BdLabel();
   private final ControlBaseBehavior baseData = new ControlBaseBehavior(this);
   private final ControlInfoBehavior infoData = new ControlInfoBehavior(this);
   private final ControlLabelBehavior labelData = new ControlLabelBehavior(this);
   private final ControlTooltipBehavior tooltipData = new ControlTooltipBehavior(this);
   private final ControlDeactivationBehavior deactivationData = new ControlDeactivationBehavior(this, this.disableNode);
   private final ComputedSizeProperties computedSizeProperties = new ComputedSizeProperties(
      this,
      x$0 -> this.computeMinWidth(x$0),
      x$0 -> this.computeMinHeight(x$0),
      x$0 -> this.computePrefWidth(x$0),
      x$0 -> this.computePrefHeight(x$0),
      x$0 -> this.computeMaxWidth(x$0),
      x$0 -> this.computeMaxHeight(x$0)
   );

   public BdRadioButton() {
      this.initControl();
   }

   public BdRadioButton(String text) {
      this();
      this.setLabelText(text);
   }

   private void initControl() {
      this.createLayout();
      this.setControlBehaviour();
   }

   private void createLayout() {
      this.radioButton.getStyleClass().addAll("bd-radiobutton-button");
      this.radioButton.setId("radioButton");
      this.bdLabel.setMaxLines(2);
      this.bdLabel.setPreferNoEllipsis(true);
      this.bdLabel.getStyleClass().addAll("bd-radiobutton-label", "bd-font-size--16");
      BdHBox hbox = new BdHBox(this.radioButton, this.bdLabel);
      hbox.getStyleClass().add("labelBox");
      this.disableNode.getChildren().add(hbox);
      this.getStyleClass().addAll("bd-radiobutton");
      this.getChildren().addAll(this.disableNode);
   }

   private void setControlBehaviour() {
      this.bdLabel.textProperty().bind(ControlBehavior.createLabelTextBinding(this));
      this.bdLabel.visibleProperty().bind(ControlBehavior.createLabelVisibilityBinding(this));
      this.bdLabel.managedProperty().bind(this.bdLabel.visibleProperty());
      ControlBehavior.installSingleStateTooltipBehavior(this, this.tooltipData);
      this.radioButton
         .selectedProperty()
         .addListener((observable, oldValue, newValue) -> this.bdLabel.pseudoClassStateChanged(PSEUDO_CLASS_SELECTED, newValue));
      this.bdLabel.setOnMouseClicked(e -> this.fire());
   }

   @Override
   public ControlBase getBaseImpl() {
      return this.baseData;
   }

   @Override
   public ControlInfo getInfoImpl() {
      return this.infoData;
   }

   @Override
   public ControlLabel getLabelImpl() {
      return this.labelData;
   }

   public ControlTooltipBehavior getTooltipImpl() {
      return this.tooltipData;
   }

   @Override
   public ControlDeactivation getDeactivationImpl() {
      return this.deactivationData;
   }

   public BooleanProperty selectedProperty() {
      return this.radioButton.selectedProperty();
   }

   public final void setSelected(boolean value) {
      this.radioButton.setSelected(value);
   }

   public final boolean isSelected() {
      return this.radioButton.isSelected();
   }

   public ObjectProperty<ToggleGroup> toggleGroupProperty() {
      return this.radioButton.toggleGroupProperty();
   }

   public final void setToggleGroup(ToggleGroup value) {
      this.radioButton.setToggleGroup(value);
   }

   public final ToggleGroup getToggleGroup() {
      return this.radioButton.getToggleGroup();
   }

   public final void setOnAction(EventHandler<ActionEvent> value) {
      this.radioButton.setOnAction(value);
   }

   public void fire() {
      this.radioButton.fire();
   }

   @Override
   public ComputedSizeProperties getComputedSizeProperties() {
      return this.computedSizeProperties;
   }

   @Override
   public void setBackgroundType(BdBackgroundType backgroundType) {
      this.backgroundTypeProperty().set(backgroundType);
   }

   @Override
   public BdBackgroundType getBackgroundType() {
      return this.backgroundTypeProperty().get();
   }
}
