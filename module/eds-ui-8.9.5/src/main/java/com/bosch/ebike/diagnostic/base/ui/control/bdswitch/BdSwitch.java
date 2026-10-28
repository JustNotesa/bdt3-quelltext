package com.bosch.ebike.diagnostic.base.ui.control.bdswitch;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlBase;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlDeactivation;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlInfo;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlLabel;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlTooltip;
import com.bosch.ebike.diagnostic.base.ui.control.base.behavior.ControlBaseBehavior;
import com.bosch.ebike.diagnostic.base.ui.control.base.behavior.ControlBehavior;
import com.bosch.ebike.diagnostic.base.ui.control.base.behavior.ControlDeactivationBehavior;
import com.bosch.ebike.diagnostic.base.ui.control.base.behavior.ControlInfoBehavior;
import com.bosch.ebike.diagnostic.base.ui.control.base.behavior.ControlLabelBehavior;
import com.bosch.ebike.diagnostic.base.ui.control.base.behavior.ControlTooltipBehavior;
import com.bosch.ebike.diagnostic.base.ui.control.base.impl.ControlTooltipImpl;
import com.bosch.ebike.diagnostic.base.ui.style.BdBackgroundType;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.css.PseudoClass;
import javafx.scene.control.Button;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;

public class BdSwitch extends HBox implements BdSwitchBase, ControlTooltipImpl {
   private static final String CLASS_NAME = "bd-switch";
   private static final String WRAPPER_NAME = "bd-switch-wrapper";
   private static final String HBOX_CLASS_NAME = "bd-switch-button";
   private static final String LABEL_CLASS_NAME = "bd-switch-label";
   public static final String SWITCH_CONTROL = "switchControl";
   private static final PseudoClass PSEUDO_CLASS_SELECTED = PseudoClass.getPseudoClass("selected");
   private final BdLabel label = new BdLabel();
   private final Button button = new Button();
   private final HBox hBox = new HBox();
   private final HBox wrapper = new HBox();
   private ControlBaseBehavior baseBehavior;
   private ControlLabelBehavior labelBehavior;
   private ControlInfoBehavior controlInfoBehavior;
   private ControlTooltipBehavior tooltipBehavior;
   private ControlDeactivationBehavior deactivationData;
   private final BooleanProperty selectedProperty = new SimpleBooleanProperty(false);

   public BdSwitch() {
      this.initialize();
      this.addStyling();
      this.initComponents();
      this.setMinHeight(Double.NEGATIVE_INFINITY);
      this.setMaxHeight(Double.NEGATIVE_INFINITY);
   }

   public BdSwitch(Boolean selected) {
      this();
      this.setSelected(selected);
   }

   private void initialize() {
      this.baseBehavior = new ControlBaseBehavior(this);
      this.labelBehavior = new ControlLabelBehavior(this);
      this.controlInfoBehavior = new ControlInfoBehavior(this);
      this.tooltipBehavior = new ControlTooltipBehavior(this);
      this.deactivationData = new ControlDeactivationBehavior(this, this.wrapper);
      this.label.textProperty().bind(ControlBehavior.createLabelTextBinding(this));
      this.button.setId("switchControl");
      ControlBehavior.installSingleStateTooltipBehavior(this, this.tooltipBehavior);
   }

   private void addStyling() {
      this.hBox.getStyleClass().add("bd-switch-button");
      this.wrapper.getStyleClass().add("bd-switch-wrapper");
      this.wrapper.alignmentProperty().bind(this.alignmentProperty());
      this.getStyleClass().add("bd-switch");
      this.label.getStyleClass().addAll("bd-switch-label", "bd-font-size--16");
      this.label.setPreferNoEllipsis(false);
      this.label.setMaxLines(2);
   }

   private void initComponents() {
      this.selectedProperty().addListener((observable, oldValue, newValue) -> this.toggleSwitch());
      this.label.visibleProperty().bind(this.labelProperty());
      this.label.managedProperty().bind(this.label.visibleProperty());
      this.hBox.getChildren().addAll(this.button);
      this.wrapper.getChildren().addAll(this.label, this.hBox);
      this.getChildren().addAll(this.wrapper);
      HBox.setHgrow(this.wrapper, Priority.ALWAYS);
      HBox.setHgrow(this.label, Priority.ALWAYS);
      HBox.setHgrow(this.hBox, Priority.NEVER);
      this.wrapper.setSpacing(16.0);
      this.toggleSwitch();
      this.addButtonHandlers();
   }

   private void addButtonHandlers() {
      this.hBox.setOnMouseReleased(e -> this.mouseReleased());
      this.button.setOnMouseReleased(e -> this.mouseReleased());
      this.setOnKeyPressed(event -> {
         if (event.getCode() == KeyCode.SPACE) {
            event.consume();
         }
      });
      this.setOnKeyReleased(event -> {
         if (event.getCode() == KeyCode.SPACE) {
            this.mouseReleased();
            event.consume();
         }
      });
      this.button.setFocusTraversable(false);
      this.setFocusTraversable(true);
   }

   private void mouseReleased() {
      this.setSelected(!this.selectedProperty().get());
   }

   private void toggleSwitch() {
      this.pseudoClassStateChanged(PSEUDO_CLASS_SELECTED, this.selectedProperty().get());
      if (this.selectedProperty().get()) {
         this.button.setTranslateX(12.0);
      } else {
         this.button.setTranslateX(-12.0);
         this.button.toFront();
      }
   }

   public BooleanProperty selectedProperty() {
      return this.selectedProperty;
   }

   public final void setSelected(boolean value) {
      this.selectedProperty().set(value);
   }

   public final boolean isSelected() {
      return this.selectedProperty().get();
   }

   @Override
   public ControlBase getBaseImpl() {
      return this.baseBehavior;
   }

   @Override
   public ControlLabel getLabelImpl() {
      return this.labelBehavior;
   }

   @Override
   public ControlTooltip getTooltipImpl() {
      return this.tooltipBehavior;
   }

   @Override
   public ControlInfo getInfoImpl() {
      return this.controlInfoBehavior;
   }

   @Override
   public ControlDeactivation getDeactivationImpl() {
      return this.deactivationData;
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
