package com.bosch.ebike.diagnostic.base.ui.control.textarea;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlBase;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlDeactivation;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlInfo;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlInput;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlLabel;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlTooltip;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlValidation;
import com.bosch.ebike.diagnostic.base.ui.control.base.behavior.ControlBaseBehavior;
import com.bosch.ebike.diagnostic.base.ui.control.base.behavior.ControlBehavior;
import com.bosch.ebike.diagnostic.base.ui.control.base.behavior.ControlDeactivationBehavior;
import com.bosch.ebike.diagnostic.base.ui.control.base.behavior.ControlInfoBehavior;
import com.bosch.ebike.diagnostic.base.ui.control.base.behavior.ControlInputBehavior;
import com.bosch.ebike.diagnostic.base.ui.control.base.behavior.ControlLabelBehavior;
import com.bosch.ebike.diagnostic.base.ui.control.base.behavior.ControlTooltipBehavior;
import com.bosch.ebike.diagnostic.base.ui.control.base.behavior.ControlValidationBehavior;
import com.bosch.ebike.diagnostic.base.ui.control.base.impl.ControlTooltipImpl;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.base.ui.style.BdBackgroundType;
import com.bosch.ebike.diagnostic.base.ui.style.font.BdFontI18n;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.StringProperty;
import javafx.event.Event;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextFormatter;
import javafx.scene.input.ContextMenuEvent;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BdTextArea extends StackPane implements BdTextAreaBase, ControlTooltipImpl {
   static final Logger LOGGER = LoggerFactory.getLogger(BdTextArea.class);
   private TextArea textArea;
   private final ControlBaseBehavior baseData;
   private final ControlInfoBehavior infoData;
   private final ControlValidationBehavior validationData;
   private final ControlLabelBehavior labelData;
   private final ControlInputBehavior inputData;
   private final ControlTooltipBehavior tooltipData;
   private final ControlDeactivationBehavior deactivationData;
   private final SimpleIntegerProperty maxAllowedCharacters = new SimpleIntegerProperty();

   public BdTextArea() {
      this.baseData = new ControlBaseBehavior(this);
      this.infoData = new ControlInfoBehavior(this);
      this.validationData = new ControlValidationBehavior(this);
      this.labelData = new ControlLabelBehavior(this);
      this.tooltipData = new ControlTooltipBehavior(this);
      this.inputData = new ControlInputBehavior(this);
      Parent disableNode = this.createLayout();
      this.deactivationData = new ControlDeactivationBehavior(this, disableNode);
      this.getChildren().add(disableNode);
      this.setControlBehaviour();
   }

   private Parent createLayout() {
      this.getStyleClass().addAll("bd-text-area");
      this.textArea = this.createTextArea();
      VBox labeledTextArea = new VBox(this.createLabel(), this.textArea);
      VBox.setVgrow(this.textArea, Priority.ALWAYS);
      labeledTextArea.setAlignment(Pos.CENTER_LEFT);
      BdIconView stateIcon = this.createIcon();
      HBox layout = new HBox(labeledTextArea, stateIcon);
      HBox.setHgrow(labeledTextArea, Priority.ALWAYS);
      layout.setAlignment(Pos.BOTTOM_CENTER);
      return layout;
   }

   private BdIconView createIcon() {
      BdIconView stateIcon = new BdIconView();
      stateIcon.visibleProperty().bind(stateIcon.iconProperty().isNotNull());
      stateIcon.managedProperty().bind(stateIcon.visibleProperty());
      return stateIcon;
   }

   private TextArea createTextArea() {
      TextArea fxTextArea = new TextArea() {
         private StackPane _viewport = null;

         protected StackPane getViewport() {
            if (this._viewport == null) {
               this._viewport = (StackPane)BdTextArea.this.textArea.lookup(".viewport");
            }

            return this._viewport;
         }

         @Override
         public Orientation getContentBias() {
            return Orientation.HORIZONTAL;
         }

         @Override
         protected double computeMinHeight(double forWidth) {
            StackPane viewport = this.getViewport();
            return viewport != null ? viewport.minHeight(forWidth) : super.computeMinHeight(forWidth);
         }

         @Override
         protected double computeMinWidth(double forHeight) {
            StackPane viewport = this.getViewport();
            return viewport != null ? viewport.minWidth(forHeight) : super.computeMinWidth(forHeight);
         }

         @Override
         protected double computePrefHeight(double forWidth) {
            StackPane viewport = this.getViewport();
            return viewport != null ? viewport.prefHeight(forWidth) : super.computePrefHeight(forWidth);
         }

         @Override
         protected double computePrefWidth(double forHeight) {
            StackPane viewport = this.getViewport();
            return viewport != null ? viewport.prefWidth(forHeight) : super.computePrefWidth(forHeight);
         }
      };
      fxTextArea.getStyleClass().add(BdFontI18n.getStyleClass());
      fxTextArea.setWrapText(true);
      fxTextArea.promptTextProperty().bind(this.inputData.placeholderExpression());
      fxTextArea.addEventFilter(ContextMenuEvent.CONTEXT_MENU_REQUESTED, Event::consume);
      return fxTextArea;
   }

   private BdLabel createLabel() {
      BdLabel label = new BdLabel();
      label.textProperty().bind(ControlBehavior.createLabelTextBinding(this));
      label.visibleProperty().bind(this.labelProperty());
      label.managedProperty().bind(label.visibleProperty());
      return label;
   }

   private void setControlBehaviour() {
      this.setOnMouseClicked(event -> this.requestFocus());
      this.setOnKeyPressed(this::onKeyboardEvent);
      ControlBehavior.installSingleStateTooltipBehavior(this, this.tooltipData);
      this.textArea.focusedProperty().addListener((observable, oldValue, newValue) -> this.setFocused(newValue));
   }

   private void onKeyboardEvent(KeyEvent event) {
      if (event.getCode() != KeyCode.TAB && event.getCode() != KeyCode.CONTROL && event.getCode() != KeyCode.ALT_GRAPH && !event.isAltDown()) {
         this.textArea.requestFocus();
         this.textArea.selectPositionCaret(this.textArea.getText().length());
         this.textArea.deselect();
      }
   }

   public final void setMaxAllowedCharacters(Integer maxAllowedCharacters) {
      this.maxAllowedCharacters.set(maxAllowedCharacters);
      this.textArea.setTextFormatter(new TextFormatter((java.util.function.UnaryOperator<TextFormatter.Change>) change -> change.getControlNewText().length() <= maxAllowedCharacters ? change : null));
   }

   public final Integer getMaxAllowedCharacters() {
      return this.maxAllowedCharacters.get();
   }

   @Override
   public BooleanProperty editableProperty() {
      return this.textArea.editableProperty();
   }

   @Override
   public StringProperty textProperty() {
      return this.textArea.textProperty();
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
   public ControlInput getInputImpl() {
      return this.inputData;
   }

   @Override
   public ControlLabel getLabelImpl() {
      return this.labelData;
   }

   @Override
   public ControlTooltip getTooltipImpl() {
      return this.tooltipData;
   }

   @Override
   public ControlValidation getValidationImpl() {
      return this.validationData;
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
