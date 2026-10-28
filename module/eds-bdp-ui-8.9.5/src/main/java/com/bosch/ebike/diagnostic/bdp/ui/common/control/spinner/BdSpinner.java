package com.bosch.ebike.diagnostic.bdp.ui.common.control.spinner;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.base.BdStackPane;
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
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.style.BdBackgroundType;
import com.bosch.ebike.diagnostic.base.ui.style.font.BdFontI18n;
import javafx.application.Platform;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.css.PseudoClass;
import javafx.geometry.Pos;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import org.apache.commons.lang3.StringUtils;

public class BdSpinner<T extends Comparable<T>> extends StackPane implements BdSpinnerBase<T>, ControlTooltipImpl {
   public static final String IMG_INCREMENT = "imgIncrement";
   public static final String IMG_DECREMENT = "imgDecrement";
   public static final String TXT_LABEL = "txtLabel";
   public static final String TXT_VALUE = "txtValue";
   public static final String IMG_STATE = "imgState";
   static final PseudoClass PSEUDO_CLASS_DEACTIVATED = PseudoClass.getPseudoClass("deactivated");
   private static final String LABEL_STYLE_CLASS = "label";
   private static final String BUTTON_PANE_STYLE_CLASS = "button-pane";
   private static final String DECREMENT_BUTTON_STYLE_CLASS = "decrement-button";
   private static final String INCREMENT_BUTTON_STYLE_CLASS = "increment-button";
   private static final String STATUS_ICON_PANE_STYLE_CLASS = "status-icon-pane";
   public static final String LABEL_PANE_STYLE_CLASS = "label-pane";
   private final BdStackPane wrapper = new BdStackPane();
   private final BdText label = new BdText();
   private final Spinner<T> spinner = new Spinner<>();
   private final BdIconView incrementIcon = new BdIconView();
   private final BdIconView decrementIcon = new BdIconView();
   private final StackPane incrementStackPane = new StackPane(this.incrementIcon);
   private final StackPane decrementStackPane = new StackPane(this.decrementIcon);
   private final BooleanProperty initialIncrementDisabled = new SimpleBooleanProperty(false);
   private final BooleanProperty initialDecrementDisabled = new SimpleBooleanProperty(false);
   private final BdIconView stateIcon = new BdIconView();
   private final StackPane statusIconStackPane = new StackPane(this.stateIcon);
   private final VBox labelPaddingPane = new VBox(this.label);
   private final HBox hBoxButtonPane = new HBox(this.statusIconStackPane, this.decrementStackPane, this.incrementStackPane);
   private final ObjectProperty<T> valueProperty = new SimpleObjectProperty<>(null);
   private final BooleanProperty validValueProperty = new SimpleBooleanProperty(true);
   private final ControlBaseBehavior baseBehavior;
   private final ControlValidationBehavior validationBehavior;
   private final ControlInfoBehavior infoBehavior;
   private final ControlTooltipBehavior tooltipBehavior;
   private final ControlLabelBehavior labelBehavior;
   private final ControlInputBehavior inputBehavior;
   private final ControlDeactivationBehavior deactivationData;
   private final Runnable evaluateButtonStates = () -> {
      T value = this.valueProperty.getValue();
      BdSpinnerValueFactory<T> valueFactory = this.getSpinnerValueFactory();
      boolean minReached = value != null && valueFactory != null && valueFactory.getMin() != null && value.compareTo(valueFactory.getMin()) <= 0;
      boolean maxReached = value != null && valueFactory != null && valueFactory.getMax() != null && value.compareTo(valueFactory.getMax()) >= 0;
      boolean preventInitialIncrement = value == null && this.initialIncrementDisabled.get();
      boolean preventInitialDecrement = value == null && this.initialDecrementDisabled.get();
      this.incrementStackPane.pseudoClassStateChanged(PSEUDO_CLASS_DEACTIVATED, maxReached || preventInitialIncrement);
      this.decrementStackPane.pseudoClassStateChanged(PSEUDO_CLASS_DEACTIVATED, minReached || preventInitialDecrement);
   };

   private void spinnerBindValidProperty(SpinnerValueFactory<T> newValue) {
      if (newValue instanceof BdSpinnerValueFactory<T> factory) {
         ListenerHandle.createReadableFor(factory.validProperty(), this.validValueProperty::set)
            .readAndSubscribeUntilChangeOf(this.spinnerValueFactoryProperty());
         ListenerHandle.createReadableFor(factory.valueProperty(), this.valueProperty::set).readAndSubscribeUntilChangeOf(this.spinnerValueFactoryProperty());
         ListenerHandle.createReadableFor(this.valueProperty(), factory::setValue).subscribeUntilChangeOf(this.spinnerValueFactoryProperty());
         ListenerHandle.createReadableFor(factory.minProperty(), this.evaluateButtonStates).readAndSubscribeUntilChangeOf(this.spinnerValueFactoryProperty());
         ListenerHandle.createReadableFor(factory.maxProperty(), this.evaluateButtonStates).readAndSubscribeUntilChangeOf(this.spinnerValueFactoryProperty());
      }
   }

   public BdSpinner() {
      this.baseBehavior = new ControlBaseBehavior(this);
      this.validationBehavior = new ControlValidationBehavior(this);
      this.infoBehavior = new ControlInfoBehavior(this);
      this.tooltipBehavior = new ControlTooltipBehavior(this);
      this.labelBehavior = new ControlLabelBehavior(this);
      this.inputBehavior = new ControlInputBehavior(this);
      this.deactivationData = new ControlDeactivationBehavior(this, this.wrapper);
      this.initialize();
      this.initializeButtons();
   }

   private void initializeButtons() {
      ListenerHandle.createReadableFor(this.valueProperty, this.evaluateButtonStates).readAndSubscribe();
      ListenerHandle.createReadableFor(this.initialIncrementDisabled, this.evaluateButtonStates).subscribe();
      ListenerHandle.createReadableFor(this.initialDecrementDisabled, this.evaluateButtonStates).subscribe();
      ListenerHandle.createReadableFor(this.spinnerValueFactoryProperty(), this.evaluateButtonStates).subscribe();
      ListenerHandle.<SpinnerValueFactory<T>>createFor(this.spinnerValueFactoryProperty(), (oldValue, newValue) -> this.spinnerBindValidProperty(newValue))
         .subscribe();
   }

   private void initialize() {
      this.label.textProperty().bind(ControlBehavior.createLabelTextBinding(this));
      ControlBehavior.installSingleStateTooltipBehavior(this, this.tooltipBehavior);
      this.addStyleClasses();
      this.addListeners();
      this.addBindings();
      this.addIds();
      this.wrapper.getChildren().addAll(this.spinner, this.labelPaddingPane, this.hBoxButtonPane);
      this.getChildren().add(this.wrapper);
      this.hBoxButtonPane.setMaxWidth(Double.NEGATIVE_INFINITY);
      StackPane.setAlignment(this.hBoxButtonPane, Pos.CENTER_RIGHT);
      StackPane.setAlignment(this.labelPaddingPane, Pos.TOP_LEFT);
      StackPane.setAlignment(this.spinner, Pos.CENTER_LEFT);
      StackPane.setAlignment(this.incrementIcon, Pos.CENTER);
      StackPane.setAlignment(this.decrementIcon, Pos.CENTER);
   }

   @Override
   public ControlBase getBaseImpl() {
      return this.baseBehavior;
   }

   @Override
   public ControlValidation getValidationImpl() {
      return this.validationBehavior;
   }

   @Override
   public ControlInfo getInfoImpl() {
      return this.infoBehavior;
   }

   @Override
   public ControlTooltip getTooltipImpl() {
      return this.tooltipBehavior;
   }

   @Override
   public ControlLabel getLabelImpl() {
      return this.labelBehavior;
   }

   @Override
   public ControlInput getInputImpl() {
      return this.inputBehavior;
   }

   private void addIds() {
      this.incrementIcon.setId("imgIncrement");
      this.decrementIcon.setId("imgDecrement");
      this.label.setId("txtLabel");
      this.stateIcon.setId("imgState");
      this.spinner.getEditor().setId("txtValue");
   }

   private void addBindings() {
      this.label.layoutBoundsProperty().addListener((obs, prev, bounds) -> {
         this.labelPaddingPane.setMaxWidth(bounds.getWidth());
         this.labelPaddingPane.setMaxHeight(bounds.getHeight());
      });
      StringBinding placeHolderTextBinding = Bindings.createStringBinding(
         () -> !this.focusedProperty().get() && !StringUtils.isAllBlank(this.placeholderTextProperty().get()) ? this.placeholderTextProperty().get() : "",
         this.placeholderTextProperty(),
         this.focusedProperty()
      );
      this.spinner.promptTextProperty().bind(placeHolderTextBinding);
      BooleanBinding stateIconVisibility = Bindings.createBooleanBinding(
         () -> this.validatedProperty().get() || this.infoProperty().get(), this.validatedProperty(), this.infoProperty()
      );
      this.spinner
         .minWidthProperty()
         .bind(
            Bindings.createDoubleBinding(
               () -> {
                  double labelWidth = this.label.textProperty().get() != null && !this.label.textProperty().get().isEmpty()
                     ? this.labelPaddingPane.widthProperty().get()
                     : 0.0;
                  double hBoxWidth = this.hBoxButtonPane.widthProperty().get() + this.hBoxButtonPane.paddingProperty().get().getLeft();
                  double textWidth = new BdText(this.spinner.valueProperty().get() != null ? this.spinner.valueProperty().get().toString() : "").getWidth()
                     + 50.0;
                  double placeHolderWidth = (
                        new BdText(this.spinner.promptTextProperty().get() != null ? this.spinner.promptTextProperty().get() : "").getWidth() + 65.0
                     )
                     * (this.hasPlaceholder() && this.spinner.editorProperty().get().textProperty().get().equals("") ? 1 : 0);
                  return Math.max(labelWidth, Math.max(textWidth, placeHolderWidth)) + hBoxWidth;
               },
               this.hBoxButtonPane.widthProperty(),
               this.hBoxButtonPane.paddingProperty(),
               this.labelPaddingPane.widthProperty(),
               this.label.textProperty(),
               this.label.layoutBoundsProperty(),
               this.label.translateXProperty(),
               this.spinner.valueProperty(),
               this.spinner.promptTextProperty(),
               this.placeholderProperty()
            )
         );
      this.spinner.maxWidthProperty().bind(this.widthProperty());
      this.statusIconStackPane.visibleProperty().bind(stateIconVisibility);
      this.statusIconStackPane.managedProperty().bind(this.statusIconStackPane.visibleProperty());
   }

   private void addListeners() {
      this.createFocusedPropertyListener();
      this.spinner.focusedProperty().addListener((observable, oldValue, newValue) -> this.setFocused(newValue));
      this.statusIconStackPane.managedProperty().addListener((obs, prev, curr) -> this.layout());
      this.specificationProperty().addListener((observable, oldValue, newValue) -> this.layout());
      this.placeholderProperty().addListener((observable, oldValue, newValue) -> this.layout());
      this.label.textProperty().addListener((observable, oldValue, newValue) -> this.layout());
      Runnable doDecrement = () -> {
         if (!this.decrementStackPane.getPseudoClassStates().contains(PSEUDO_CLASS_DEACTIVATED)) {
            if (this.getValue() != null) {
               this.spinner.decrement();
            } else {
               this.valueProperty.setValue(this.getSpinnerValueFactory().getMin());
            }
         }
      };
      Runnable doIncrement = () -> {
         if (!this.incrementStackPane.getPseudoClassStates().contains(PSEUDO_CLASS_DEACTIVATED)) {
            if (this.getValue() != null) {
               this.spinner.increment();
            } else {
               this.valueProperty.setValue(this.getSpinnerValueFactory().getMax());
            }
         }
      };
      this.createStackPaneListener(doDecrement, doIncrement);
   }

   private void createFocusedPropertyListener() {
      this.focusedProperty().addListener((observable, oldValue, newValue) -> {
         if (Boolean.TRUE.equals(newValue) && this.getEditable()) {
            Platform.runLater(this.spinner.getEditor()::selectAll);
         }
      });
   }

   private void createStackPaneListener(Runnable doDecrement, Runnable doIncrement) {
      this.decrementStackPane.setOnMouseClicked(e -> doDecrement.run());
      this.incrementStackPane.setOnMouseClicked(e -> doIncrement.run());
      this.spinner.getEditor().addEventHandler(KeyEvent.KEY_PRESSED, event -> {
         if (KeyCode.DOWN.equals(event.getCode())) {
            doDecrement.run();
         }

         if (KeyCode.UP.equals(event.getCode())) {
            doIncrement.run();
         }
      });
   }

   private void addStyleClasses() {
      this.getStyleClass().add("bd-spinner");
      this.wrapper.getStyleClass().add("wrapper");
      this.spinner.getStyleClass().addAll("arrows-on-right-horizontal", BdFontI18n.getStyleClass());
      this.labelPaddingPane.getStyleClass().add("label-pane");
      this.label.getStyleClass().addAll("label", "bd-font-size--12");
      this.hBoxButtonPane.getStyleClass().add("button-pane");
      this.stateIcon.getStyleClass().addAll("stateIcon", "bd-font-size--20");
      this.decrementIcon.setIcon(BdIcon.LESS_MINIMIZE);
      this.decrementIcon.getStyleClass().add("bd-font-size--30");
      this.decrementStackPane.getStyleClass().add("decrement-button");
      this.incrementIcon.setIcon(BdIcon.PLUS);
      this.incrementIcon.getStyleClass().add("bd-font-size--30");
      this.incrementStackPane.getStyleClass().add("increment-button");
      this.statusIconStackPane.getStyleClass().add("status-icon-pane");
   }

   @Override
   public ObjectProperty<T> valueProperty() {
      return this.valueProperty;
   }

   @Override
   public T getValue() {
      return this.valueProperty().getValue();
   }

   @Override
   public void setValue(T value) {
      this.valueProperty().setValue(value);
   }

   @Override
   public ReadOnlyBooleanProperty validValueProperty() {
      return this.validValueProperty;
   }

   @Override
   public boolean hasValidValue() {
      return this.validValueProperty().get();
   }

   @Override
   public BooleanProperty editableProperty() {
      return this.spinner.editableProperty();
   }

   @Override
   public boolean getEditable() {
      return this.editableProperty().get();
   }

   @Override
   public void setEditable(boolean editable) {
      this.editableProperty().set(editable);
   }

   @Override
   public BooleanProperty initialIncrementDisabledProperty() {
      return this.initialIncrementDisabled;
   }

   @Override
   public boolean isInitialIncrementDisabled() {
      return this.initialIncrementDisabledProperty().get();
   }

   @Override
   public void setInitialIncrementDisabled(boolean disable) {
      this.initialIncrementDisabledProperty().setValue(disable);
   }

   @Override
   public BooleanProperty initialDecrementDisabledProperty() {
      return this.initialDecrementDisabled;
   }

   @Override
   public boolean isInitialDecrementDisabled() {
      return this.initialDecrementDisabledProperty().get();
   }

   @Override
   public void setInitialDecrementDisabled(boolean disable) {
      this.initialDecrementDisabledProperty().setValue(disable);
   }

   @Override
   public ObjectProperty<SpinnerValueFactory<T>> spinnerValueFactoryProperty() {
      return this.spinner.valueFactoryProperty();
   }

   @Override
   public void setSpinnerValueFactory(BdSpinnerValueFactory<T> spinnerValueFactory) {
      this.spinnerValueFactoryProperty().setValue(spinnerValueFactory);
   }

   @Override
   public BdSpinnerValueFactory<T> getSpinnerValueFactory() {
      return (BdSpinnerValueFactory<T>)this.spinnerValueFactoryProperty().get();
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
