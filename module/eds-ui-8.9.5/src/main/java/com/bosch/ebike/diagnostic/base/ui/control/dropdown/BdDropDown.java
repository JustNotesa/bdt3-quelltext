package com.bosch.ebike.diagnostic.base.ui.control.dropdown;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.BdTooltip;
import com.bosch.ebike.diagnostic.base.ui.control.base.BdStackPane;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlBase;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlDeactivation;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlInfo;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlInput;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlLabel;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlTooltipWithDefault;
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
import com.bosch.ebike.diagnostic.base.ui.util.BindingUtils;
import com.google.common.base.Strings;
import java.util.Objects;
import java.util.function.Function;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.ObservableMap;
import javafx.css.PseudoClass;
import javafx.geometry.Bounds;
import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.util.Callback;
import javafx.util.StringConverter;

public class BdDropDown<T> extends BdStackPane implements BdDropDownBase<T>, ControlTooltipImpl, ControlTooltipWithDefault {
   public static final String IMG_STATE = "imgState";
   public static final String IMG_ARROW = "imgArrow";
   private final BdStackPane wrapper = new BdStackPane();
   protected final BdLabel label = new BdLabel();
   protected final BdLabel placeholder = new BdLabel();
   protected final ComboBox<T> comboBox = new ComboBox<>();
   protected final BooleanProperty wasShowingBeforeMousePressed = new SimpleBooleanProperty(false);
   protected final HBox layoutWrapper = new HBox();
   protected final BdStackPane comboBoxWrapper = new BdStackPane();
   protected final BdStackPane labelAndComboBoxProxy = new BdStackPane();
   private final ControlBaseBehavior baseData;
   private final ControlTooltipBehavior tooltipData;
   private final ControlInfoBehavior infoData;
   private final ControlLabelBehavior labelData;
   private final ControlValidationBehavior validationData;
   private final ControlInputBehavior inputData;
   private final ControlDeactivationBehavior deactivationData;
   private final BooleanProperty automaticallyAddUnknownValuesProperty = new SimpleBooleanProperty();
   private final ObjectProperty<Function<T, StringBinding>> itemTranslatorProperty = new SimpleObjectProperty<>(
      item -> Bindings.createStringBinding(() -> Objects.toString(item, null))
   );
   private final ObjectProperty<Function<T, StringBinding>> hoverItemTranslatorProperty = new SimpleObjectProperty<>(
      item -> Bindings.createStringBinding(() -> null)
   );
   private final ObservableMap<T, Double> itemMinWidths = FXCollections.observableHashMap();

   public BdDropDown() {
      this.baseData = new ControlBaseBehavior(this);
      this.infoData = new ControlInfoBehavior(this);
      this.validationData = new ControlValidationBehavior(this);
      this.labelData = new ControlLabelBehavior(this);
      this.tooltipData = new ControlTooltipBehavior(this);
      this.inputData = new ControlInputBehavior(this);
      this.deactivationData = new ControlDeactivationBehavior(this, this.wrapper);
      this.configureLabel(this.label);
      this.configureComboBox(this.comboBox);
      this.configurePlaceholder(this.placeholder);
      this.createLayout();
      this.setControlBehaviour();
   }

   private void configureLabel(BdLabel label) {
      label.getStyleClass().add("label");
      label.textProperty().bind(ControlBehavior.createLabelTextBinding(this));
      label.visibleProperty().bind(this.labelProperty());
      label.managedProperty().bind(this.labelProperty());
   }

   private void configurePlaceholder(BdLabel placeholder) {
      placeholder.getStyleClass().add("placeholder");
      placeholder.textProperty().bind(this.placeholderExpression());
      placeholder.visibleProperty().bind(this.placeholderProperty().and(this.comboBox.valueProperty().isNull()));
      placeholder.managedProperty().bind(placeholder.visibleProperty());
      placeholder.maxWidthProperty().bind(this.labelAndComboBoxProxy.widthProperty());
   }

   @Override
   public StringBinding defaultTooltip() {
      return BindingUtils.createStringBindingBinding(() -> this.translateToHoverBinding(this.valueProperty()), this.valueProperty());
   }

   private void configureComboBox(ComboBox<T> comboBox) {
      comboBox.getStyleClass().addAll("bd-combobox", BdFontI18n.getStyleClass());
      Callback<ListView<T>, ListCell<T>> cellFactory = param -> {
         ListCell<T> cell = new ListCell<T>() {
            @Override
            protected void updateItem(T item, boolean empty) {
               super.updateItem(item, empty);
               if (item != null && !empty) {
                  BdDropDown.this.setComboBoxGraphic(this);
               } else {
                  this.setGraphic(null);
                  BdDropDown.this.itemMinWidths.put(item, 0.0);
               }
            }
         };
         cell.setContentDisplay(ContentDisplay.GRAPHIC_ONLY);
         return cell;
      };
      comboBox.setCellFactory(cellFactory);
      comboBox.setButtonCell(cellFactory.call(null));
      comboBox.prefWidthProperty().bind(this.widthProperty());
   }

   private void setComboBoxGraphic(ListCell<T> cell) {
      BdLabel text = new BdLabel();
      text.textProperty().bind(this.translateToBinding(cell.itemProperty()));
      BdTooltip tooltip = new BdTooltip();
      tooltip.textProperty().addListener((o, ov, nv) -> {
         if (Strings.isNullOrEmpty(nv)) {
            if (tooltip.installedProperty().get()) {
               tooltip.uninstall(text);
            }
         } else if (!tooltip.installedProperty().get()) {
            tooltip.install(text);
         }
      });
      tooltip.textProperty().bind(this.translateToHoverBinding(cell.itemProperty()));
      text.getStyleClass().add("cellLabel");
      text.maxWidthProperty().bind(this.labelAndComboBoxProxy.widthProperty());
      ListenerHandle.<Bounds>createReadableFor(text.layoutBoundsProperty(), ignore -> this.itemMinWidths.put(cell.getItem(), text.minWidth(-1.0)))
         .subscribeUntilChangeOf(cell.graphicProperty());
      cell.setGraphic(text);
   }

   private StackPane createArrowIconPane() {
      BdIconView arrowIcon = new BdIconView();
      arrowIcon.setId("imgArrow");
      arrowIcon.getStyleClass().add("arrowIcon");
      ListenerHandle.<Boolean>createReadableFor(
            this.comboBox.showingProperty(), showing -> arrowIcon.setIcon(Boolean.TRUE.equals(showing) ? BdIcon.UP : BdIcon.DOWN)
         )
         .readAndSubscribe();
      StackPane arrowIconPane = new StackPane(arrowIcon);
      arrowIconPane.getStyleClass().add("arrowIconPane");
      return arrowIconPane;
   }

   private StackPane createStateIconPane() {
      BdIconView stateIcon = new BdIconView();
      stateIcon.setId("imgState");
      stateIcon.getStyleClass().add("stateIcon");
      stateIcon.visibleProperty().bind(this.validatedProperty().or(this.infoProperty()));
      stateIcon.managedProperty().bind(stateIcon.visibleProperty());
      StackPane stateIconPane = new StackPane(stateIcon);
      stateIconPane.getStyleClass().add("stateIconPane");
      return stateIconPane;
   }

   private void createLayout() {
      this.getStyleClass().add("bd-dropdown");
      this.wrapper.getStyleClass().add("wrapper");
      double paddingLeft = 16.0;
      double paddingLabelTop = 8.0;
      StackPane.setAlignment(this.label, Pos.TOP_LEFT);
      StackPane.setMargin(this.label, new Insets(paddingLabelTop, 0.0, 0.0, paddingLeft));
      this.wrapper.getChildren().addAll(this.label);
      this.comboBoxWrapper.getStyleClass().add("comboBoxWrapper");
      StackPane.setAlignment(this.placeholder, Pos.CENTER_LEFT);
      StackPane.setMargin(this.placeholder, new Insets(0.0, 0.0, 0.0, paddingLeft));
      this.comboBoxWrapper.getChildren().addAll(this.placeholder, this.comboBox);
      StackPane.setAlignment(this.comboBoxWrapper, Pos.BOTTOM_LEFT);
      this.wrapper.getChildren().add(this.comboBoxWrapper);
      this.layoutWrapper.getStyleClass().add("layoutWrapper");
      this.layoutWrapper.setMaxWidth(Double.NEGATIVE_INFINITY);
      this.layoutWrapper.prefWidthProperty().bind(this.widthProperty());
      this.layoutWrapper.setPadding(new Insets(0.0, 0.0, 0.0, paddingLeft));
      this.labelAndComboBoxProxy.getStyleClass().add("labelAndComboBoxProxy");
      HBox.setHgrow(this.labelAndComboBoxProxy, Priority.ALWAYS);
      Runnable updateLabelAndComboBoxProxyMinWidth = () -> {
         double labelMinWidth = this.label.minWidth(-1.0);
         double placeholderMinWidth = this.placeholder.minWidth(-1.0);
         double maxComboBoxItemWidth = this.itemMinWidths.values().stream().mapToDouble(Double::doubleValue).max().orElse(0.0);
         this.labelAndComboBoxProxy.setMinWidth(Math.max(placeholderMinWidth, Math.max(labelMinWidth, maxComboBoxItemWidth)));
      };
      ListenerHandle.createReadableFor(this.itemMinWidths, updateLabelAndComboBoxProxyMinWidth).subscribe();
      ListenerHandle.createReadableFor(this.label.widthProperty(), updateLabelAndComboBoxProxyMinWidth).subscribe();
      ListenerHandle.createReadableFor(this.placeholder.widthProperty(), updateLabelAndComboBoxProxyMinWidth).subscribe();
      this.layoutWrapper.getChildren().addAll(this.labelAndComboBoxProxy, this.createStateIconPane(), this.createArrowIconPane());
      this.wrapper.getChildren().addAll(this.layoutWrapper);
      this.getChildren().add(this.wrapper);
   }

   private void setControlBehaviour() {
      ControlBehavior.installSingleStateTooltipBehavior(this, this.tooltipData);
      this.installAutoAddUnknownFeature();
      this.installComboboxFocusListener();
      this.installComboboxEventHandler();
      this.installEventFilter();
   }

   private void installEventFilter() {
      this.addEventFilter(
         MouseEvent.ANY,
         mouseEvent -> {
            if (MouseEvent.MOUSE_PRESSED == mouseEvent.getEventType()
               && MouseButton.PRIMARY == mouseEvent.getButton()
               && !this.wasShowingBeforeMousePressed.get()) {
               this.comboBox.show();
            }

            if (MouseEvent.MOUSE_ENTERED == mouseEvent.getEventType() || MouseEvent.MOUSE_RELEASED == mouseEvent.getEventType()) {
               this.wasShowingBeforeMousePressed.set(this.comboBox.isShowing());
            }
         }
      );
   }

   private void installComboboxEventHandler() {
      this.comboBox.addEventHandler(KeyEvent.KEY_PRESSED, keyEvent -> {
         if (KeyCode.SPACE == keyEvent.getCode()) {
            if (!this.comboBox.isShowing()) {
               this.comboBox.show();
            } else {
               this.comboBox.hide();
            }
         }
      });
   }

   private void installComboboxFocusListener() {
      this.comboBox
         .focusedProperty()
         .addListener((observable, oldValue, newValue) -> this.pseudoClassStateChanged(PseudoClass.getPseudoClass("focused"), newValue));
   }

   public final ObservableList<T> getItems() {
      return this.comboBox.getItems();
   }

   private void installAutoAddUnknownFeature() {
      this.comboBox.valueProperty().addListener((observable, oldValue, newValue) -> {
         if (newValue != null && !this.comboBox.itemsProperty().get().contains(newValue) && this.automaticallyAddUnknownValuesProperty.get()) {
            this.comboBox.itemsProperty().get().add((T)newValue);
         }
      });
   }

   @Override
   public ControlBase getBaseImpl() {
      return this.baseData;
   }

   public ControlTooltipBehavior getTooltipImpl() {
      return this.tooltipData;
   }

   @Override
   public ControlInfo getInfoImpl() {
      return this.infoData;
   }

   @Override
   public ControlLabel getLabelImpl() {
      return this.labelData;
   }

   @Override
   public ControlInput getInputImpl() {
      return this.inputData;
   }

   @Override
   public ControlValidation getValidationImpl() {
      return this.validationData;
   }

   @Override
   public Orientation getContentBias() {
      return Orientation.HORIZONTAL;
   }

   @Override
   public ObjectProperty<ObservableList<T>> itemsProperty() {
      return this.comboBox.itemsProperty();
   }

   @Override
   public ObjectProperty<T> valueProperty() {
      return this.comboBox.valueProperty();
   }

   @Override
   public ObjectProperty<StringConverter<T>> converterProperty() {
      return this.comboBox.converterProperty();
   }

   @Override
   public ObjectProperty<ListCell<T>> buttonCellProperty() {
      return this.comboBox.buttonCellProperty();
   }

   @Override
   public BooleanProperty automaticallyAddUnknownValuesProperty() {
      return this.automaticallyAddUnknownValuesProperty;
   }

   @Override
   public ObjectProperty<Function<T, StringBinding>> itemTranslatorProperty() {
      return this.itemTranslatorProperty;
   }

   @Override
   public ObjectProperty<Function<T, StringBinding>> hoverItemTranslatorProperty() {
      return this.hoverItemTranslatorProperty;
   }

   @Override
   public void setItemTranslator(Function<T, StringBinding> itemTranslator) {
      this.itemTranslatorProperty.set(itemTranslator);
   }

   @Override
   public Function<T, StringBinding> getItemTranslator() {
      return this.itemTranslatorProperty.get();
   }

   @Override
   public ControlDeactivation getDeactivationImpl() {
      return this.deactivationData;
   }

   public void requestFocusOnCombobox() {
      this.comboBox.requestFocus();
   }

   public void toggleComboBox() {
      if (this.comboBox.isShowing()) {
         this.comboBox.hide();
      } else {
         this.comboBox.show();
      }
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
