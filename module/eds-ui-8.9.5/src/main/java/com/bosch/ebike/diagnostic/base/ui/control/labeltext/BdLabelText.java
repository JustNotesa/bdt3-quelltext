package com.bosch.ebike.diagnostic.base.ui.control.labeltext;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlBase;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlDeactivation;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlInfo;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlInput;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlLabel;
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
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import javafx.application.Platform;
import javafx.beans.binding.BooleanExpression;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.ObservableMap;
import javafx.css.PseudoClass;
import javafx.event.Event;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.ContextMenuEvent;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class BdLabelText extends StackPane implements BdLabelTextBase, ControlTooltipImpl {
   public static final String LABEL_ID = "txtLabel";
   public static final String INPUT_ID = "txtInput";
   public static final String STATE_ICON_ID = "icoState";
   public static final String BUTTONS_ID = "panButtons";
   public static final String STYLE_CLASS = "bd-text-field";
   public static final String LABEL_STYLE_CLASS = "bd-text-field-label";
   public static final String INPUT_STYLE_CLASS = "bd-text-field-input";
   public static final String STATE_ICON_STYLE_CLASS = "bd-text-field-state-icon";
   public static final String BUTTON_STYLE_CLASS = "bd-text-field-button";
   public static final String BUTTON_ICON_STYLE_CLASS = "bd-text-field-button-icon";
   private static final PseudoClass HAS_ACTION = PseudoClass.getPseudoClass("hasAction");
   private ControlBaseBehavior baseData;
   private ControlInfoBehavior infoData;
   private ControlDeactivationBehavior deactivationData;
   private ControlValidationBehavior validationData;
   private ControlLabelBehavior labelData;
   private ControlInputBehavior inputData;
   private ControlTooltipBehavior tooltipData;
   private final StringProperty textProperty = new SimpleStringProperty();
   private final BooleanProperty enableObfuscationProperty = new SimpleBooleanProperty(false);
   private final ObjectProperty<ObservableList<BdLabelTextButtonProperty>> buttonProperties = new SimpleObjectProperty<>();
   private final ObjectProperty<Runnable> onEscapePressedProperty = new SimpleObjectProperty<>();
   private final ObjectProperty<Runnable> onEnterPressedProperty = new SimpleObjectProperty<>();
   private final TextField textField = new TextField();
   private final PasswordField passwordField = new PasswordField();
   private final HBox textAndStatusIcon = new HBox();
   private final HBox buttons = new HBox();
   private final HBox textAndStatusIconAndButtons = new HBox();
   private final ObservableMap<BdLabelTextButtonProperty, Node> buttonNodes = FXCollections.observableMap(Collections.synchronizedMap(new HashMap<>()));

   public static final String BUTTON_ID(String name) {
      return "panButton_" + name;
   }

   public static final String BUTTON_ICON_ID(String name) {
      return "icoButton_" + name;
   }

   public BdLabelText() {
      this.baseData = new ControlBaseBehavior(this);
      this.infoData = new ControlInfoBehavior(this);
      this.deactivationData = new ControlDeactivationBehavior(this, this.textAndStatusIconAndButtons);
      this.validationData = new ControlValidationBehavior(this);
      this.labelData = new ControlLabelBehavior(this);
      this.tooltipData = new ControlTooltipBehavior(this);
      this.inputData = new ControlInputBehavior(this);
      this.createLayout();
      this.setControlBehaviour();
   }

   @Override
   public ControlBase getBaseImpl() {
      return this.baseData;
   }

   @Override
   public ControlDeactivation getDeactivationImpl() {
      return this.deactivationData;
   }

   @Override
   public ControlValidation getValidationImpl() {
      return this.validationData;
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
   public ControlInput getInputImpl() {
      return this.inputData;
   }

   @Override
   public StringProperty textProperty() {
      return this.textProperty;
   }

   @Override
   public BooleanProperty enableObfuscationProperty() {
      return this.enableObfuscationProperty;
   }

   @Override
   public ObjectProperty<ObservableList<BdLabelTextButtonProperty>> buttonProperties() {
      return this.buttonProperties;
   }

   @Override
   public ObjectProperty<Runnable> onEscapePressedProperty() {
      return this.onEscapePressedProperty;
   }

   @Override
   public ObjectProperty<Runnable> onEnterPressedProperty() {
      return this.onEnterPressedProperty;
   }

   public TextField getTextField() {
      return this.textField;
   }

   private void createLayout() {
      this.getStyleClass().add("bd-text-field");
      this.configureTextFields();
      VBox labelAndTextVbox = new VBox(this.createLabel(), new StackPane(this.textField, this.passwordField));
      labelAndTextVbox.setAlignment(Pos.CENTER_LEFT);
      this.textAndStatusIcon.getStyleClass().add("textAndStatus");
      this.textAndStatusIcon.setAlignment(Pos.CENTER_LEFT);
      this.textAndStatusIcon.getChildren().addAll(labelAndTextVbox, this.createStatusIcon());
      HBox.setHgrow(labelAndTextVbox, Priority.ALWAYS);
      this.buttons.setId("panButtons");
      this.textAndStatusIconAndButtons.setAlignment(Pos.CENTER_LEFT);
      this.textAndStatusIconAndButtons.getChildren().addAll(this.textAndStatusIcon, this.buttons);
      HBox.setHgrow(this.textAndStatusIcon, Priority.ALWAYS);
      this.getChildren().addAll(this.textAndStatusIconAndButtons);
   }

   private BdIconView createStatusIcon() {
      BdIconView stateIcon = new BdIconView();
      stateIcon.setId("icoState");
      stateIcon.getStyleClass().add("bd-text-field-state-icon");
      stateIcon.visibleProperty().bind(this.validatedProperty().or(this.infoProperty()));
      stateIcon.managedProperty().bind(stateIcon.visibleProperty());
      return stateIcon;
   }

   private void setControlBehaviour() {
      ControlBehavior.installSingleStateTooltipBehavior(this, this.tooltipData);
      ListenerHandle.<ObservableList<BdLabelTextButtonProperty>>createFor(this.buttonProperties, (prevList, currList) -> {
         this.updateButtons();
         if (currList != null) {
            ListenerHandle.createReadableFor(currList, this::updateButtons).subscribeUntilChangeOf(this.buttonProperties);
         }
      }).subscribe();
      this.addEventHandler(KeyEvent.KEY_PRESSED, keyEvent -> {
         if (keyEvent.getCode() == KeyCode.ENTER) {
            Runnable onEnterPressed = this.onEnterPressedProperty.get();
            if (onEnterPressed != null) {
               onEnterPressed.run();
            }
         }

         if (keyEvent.getCode() == KeyCode.ESCAPE) {
            Runnable onEscapePressed = this.onEscapePressedProperty.get();
            if (onEscapePressed != null) {
               onEscapePressed.run();
            }
         }
      });
      this.setFocusTraversable(false);
      this.setOnMouseClicked(event -> {
         this.textField.requestFocus();
         this.passwordField.requestFocus();
      });
      Runnable setFocused = () -> this.setFocused(this.textField.isFocused() || this.passwordField.isFocused());
      ListenerHandle.createReadableFor(this.textField.focusedProperty(), setFocused).subscribe();
      ListenerHandle.createReadableFor(this.passwordField.focusedProperty(), setFocused).subscribe();
   }

   private void updateButtons() {
      new ArrayList<>(this.buttonNodes.keySet()).forEach(this::removeButton);
      ObservableList<BdLabelTextButtonProperty> buttonPropertyList = this.buttonProperties.get();
      if (buttonPropertyList != null) {
         List<BdLabelTextButtonProperty> showingButtons = buttonPropertyList.stream().filter(property -> property.showProperty().get()).toList();
         showingButtons.stream().filter(property -> property.actionProperty().get() == null).forEach(this::addButton);
         showingButtons.stream().filter(property -> property.actionProperty().get() != null).forEach(this::addButton);
      }
   }

   private void addButton(BdLabelTextButtonProperty buttonProperty) {
      BdIconView icoButton = new BdIconView();
      icoButton.getStyleClass().add("bd-text-field-button-icon");
      icoButton.iconProperty().bindBidirectional(buttonProperty.iconProperty());
      icoButton.visibleProperty().bind(icoButton.iconProperty().isNotNull());
      icoButton.managedProperty().bind(icoButton.visibleProperty());
      StackPane panButton = new StackPane();
      panButton.getChildren().addAll(icoButton);
      panButton.setAlignment(Pos.CENTER);
      panButton.getStyleClass().add("bd-text-field-button");
      ListenerHandle.<BdIcon>createReadableFor(buttonProperty.iconProperty(), icon -> {
         String iconName = icon != null ? icon.name() : "NULL";
         panButton.setId(BUTTON_ID(iconName));
         icoButton.setId(BUTTON_ICON_ID(iconName));
      }).readAndSubscribe();
      Runnable runAction = () -> {
         Runnable action = buttonProperty.actionProperty().get();
         if (action != null) {
            action.run();
         }
      };
      Runnable updateFocusTraversable = () -> {
         Runnable action = buttonProperty.actionProperty().get();
         boolean noFocusTraversable = buttonProperty.noTraversableFocus().get();
         panButton.setFocusTraversable(action != null && !noFocusTraversable);
      };
      ListenerHandle.createReadableFor(buttonProperty.noTraversableFocus(), updateFocusTraversable).subscribe();
      ListenerHandle.<Runnable>createReadableFor(buttonProperty.actionProperty(), action -> {
         updateFocusTraversable.run();
         panButton.pseudoClassStateChanged(HAS_ACTION, action != null);
      }).readAndSubscribe();
      panButton.addEventHandler(MouseEvent.MOUSE_CLICKED, mouseEvent -> runAction.run());
      panButton.addEventHandler(KeyEvent.KEY_PRESSED, keyEvent -> {
         if (keyEvent.getCode() == KeyCode.ENTER) {
            runAction.run();
         }
      });
      ListenerHandle.createReadableFor(buttonProperty.actionProperty(), this::updateButtons).subscribeUntilObjectRemoved(this.buttonNodes, buttonProperty);
      ListenerHandle.createReadableFor(buttonProperty.showProperty(), this::updateButtons).subscribeUntilObjectRemoved(this.buttonNodes, buttonProperty);
      this.buttons.getChildren().add(panButton);
      this.buttonNodes.put(buttonProperty, panButton);
   }

   private void removeButton(BdLabelTextButtonProperty buttonProperty) {
      Node buttonData = this.buttonNodes.remove(buttonProperty);
      if (buttonData != null) {
         this.buttons.getChildren().remove(buttonData);
      }
   }

   private void configureTextFields() {
      this.configureTextField(this.textField);
      this.textField.setId("txtInput");
      this.textField.visibleProperty().bind(this.enableObfuscationProperty.not());
      this.textField.managedProperty().bind(this.textField.visibleProperty());
      this.configureTextField(this.passwordField);
      this.passwordField.setId("txtInput");
      this.passwordField.visibleProperty().bind(this.enableObfuscationProperty);
      this.passwordField.managedProperty().bind(this.passwordField.visibleProperty());
   }

   private void configureTextField(TextField textField) {
      textField.getStyleClass().addAll("bd-text-field-input", BdFontI18n.getStyleClass());
      textField.promptTextProperty().bind(this.inputData.placeholderExpression());
      textField.addEventFilter(ContextMenuEvent.CONTEXT_MENU_REQUESTED, Event::consume);
      this.propagatePseudoClass(textField.hoverProperty(), "innerHover");
      this.propagatePseudoClass(textField.pressedProperty(), "innerPressed");
      this.propagatePseudoClass(textField.focusedProperty(), "innerFocused");
      this.textProperty.bindBidirectional(textField.textProperty());
   }

   void propagatePseudoClass(BooleanExpression property, String pseudoClassName) {
      ListenerHandle.<Boolean>createReadableFor(
            property, value -> this.pseudoClassStateChanged(PseudoClass.getPseudoClass(pseudoClassName), Boolean.TRUE.equals(value))
         )
         .subscribe();
   }

   private BdText createLabel() {
      BdText label = new BdText();
      label.setId("txtLabel");
      label.getStyleClass().add("bd-text-field-label");
      label.textProperty().bind(ControlBehavior.createLabelTextBinding(this));
      label.visibleProperty().bind(this.labelProperty());
      label.managedProperty().bind(this.labelProperty());
      return label;
   }

   @Override
   public void requestFocus() {
      if (Platform.isFxApplicationThread()) {
         this.doRequestFocus();
      } else {
         Platform.runLater(this::doRequestFocus);
      }
   }

   private void doRequestFocus() {
      this.textField.requestFocus();
      this.textField.positionCaret(0);
      this.textField.selectPositionCaret(this.textField.getText() != null ? this.textField.getText().length() : 0);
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
