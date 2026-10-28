package com.bosch.ebike.diagnostic.bdp.ui.control.componenttile2;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ComponentRuntimeState;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ComponentStateWrapper;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ComponentTestState;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.ComponentIssueDetails.Severity;
import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.BdTooltip;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.container.BdFlowPane;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.style.BdColor;
import com.bosch.ebike.diagnostic.base.ui.util.BindingUtils;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.componenttile.ComponentTileIconsVisibility;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.componenttile.SeverityIconVisibility;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.polygon.BdTilePolygon;
import com.bosch.ebike.diagnostic.bdp.ui.control.templatetiles.ComponentTileProperty;
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewComponent;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.beans.binding.StringExpression;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.ReadOnlyDoubleProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.WeakChangeListener;
import javafx.collections.ObservableList;
import javafx.css.PseudoClass;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Paint;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ComponentTile2View extends BdView<ComponentTile2ViewModel> {
   private static final Logger LOGGER = LoggerFactory.getLogger(ComponentTile2View.class);
   public static final String COMPONENT_TILE_ID_PREFIX = "componentTile";
   private static final String FILL_WHITE = "bd-fill--white";
   private static final String FILL_BLACK = "bd-fill--black";
   private static final String FILL_INACTIVE = "bd-fill--gray-80";
   private static final Paint FILL_RUNNING = BdColor.BLUE_70.get();
   private static final Paint FILL_COMPLETE = BdColor.BLUE_80.get();
   protected Map<Enum<?>, BdIcon> stateToIcon = new HashMap<>();
   private static final String STATE_ICON_SIZE = "bd-font-size--24";
   private static final String STATE_TEXT_SIZE = "bd-font-size--16";
   private static final String STATUS_ICON_SIZE_LEFT = "bd-font-size--36";
   private static final String STATUS_ICON_SIZE_RIGHT = "bd-font-size--52";
   public static final String TXT_COMPONENT_TITLE = "txtComponentTitle";
   public static final String TXT_COMPONENT_SUBTITLE = "txtComponentSubtitle";
   public static final String SPECIAL_STATES_PANE = "specialStatesPane";
   public static final String BTN_REMOVE = "btnRemove";
   public static final String BTN_ASSISTANCE = "btnAssistance";
   public static final String BTN_STATUS_UPDATE = "btnStatusUpdate";
   public static final String ICO_VALID = "icoValid";
   public static final String ICO_CRITICAL_ERROR = "icoCriticalError";
   public static final String ICO_ERROR = "icoError";
   public static final String ICO_WARNING = "icoWarning";
   public static final String ICO_INFO = "icoInfo";
   public static final String ICO_UPDATE_AVAILABLE = "icoUpdateAvailable";
   public static final String ICO_BLUETOOTH = "icoBluetooth";
   public static final String IMG_COMPONENT = "imgComponent";
   public static final String ICO_TILE = "icoTile";
   public static final String STATE_PANE = "statePane";
   public static final String ICO_STATE = "icoState";
   public static final String TXT_STATE = "txtState";
   public static final String PAN_STATE_LEFT = "panStateLeft";
   public static final String POLYGON_STATE = "statePolygon";
   public static final String COMPONENT_TILE_STYLECLASS = "comp-tile";
   public static final String SYSTEM_TILE_STYLECLASS = "system-tile";
   private final ChangeListener<ComponentStateWrapper> tileStateChangeListener = (observable, oldValue, newValue) -> this.configureColorState(newValue);
   @FXML
   private AnchorPane anchorPane;
   @FXML
   private BdLabel txtComponentTitle;
   @FXML
   private BdLabel txtComponentSubtitle;
   @FXML
   private BdButton btnRemove;
   @FXML
   private BdButton btnAssistance;
   @FXML
   private BdButton btnStatusUpdate;
   @FXML
   private VBox statusIcons;
   @FXML
   private HBox statusIconPane;
   @FXML
   private BdIconView icoValid;
   @FXML
   private BdIconView icoUnprogrammed;
   @FXML
   private BdIconView icoCriticalError;
   @FXML
   private BdIconView icoError;
   @FXML
   private BdIconView icoWarning;
   @FXML
   private BdIconView icoInfo;
   @FXML
   private BdIconView icoUpdateAvailable;
   @FXML
   private BdIconView icoBluetooth;
   @FXML
   private BdTilePolygon statePolygon;
   @FXML
   private HBox imageContainer;
   @FXML
   private ImageView imgComponent;
   @FXML
   private HBox statePane;
   @FXML
   private BdIconView icoState;
   @FXML
   private BdText txtState;
   @FXML
   private VBox vBoxTitleSubtitle;
   @FXML
   private BdFlowPane specialStatesPane;
   private final BdTooltip validIconTooltip = new BdTooltip();
   private final BdTooltip unprogrammedIconTooltip = new BdTooltip();
   private final BdTooltip criticalIconTooltip = new BdTooltip();
   private final BdTooltip errorIconTooltip = new BdTooltip();
   private final BdTooltip warningIconTooltip = new BdTooltip();
   private final BdTooltip infoIconTooltip = new BdTooltip();
   private final BdTooltip updateAvailableIconTooltip = new BdTooltip();
   private final ChangeListener<Pos> statusIconAlignmentListener = (observable, oldValue, newValue) -> this.configureStatusIconAlignment(newValue);

   @Override
   protected void doInitialize() {
      this.fillIconMap();
      this.textBinding();
      this.layoutBinding();
      this.polygonBinding();
      this.visibilityBinding();
      this.initTileProperty();
      this.installTooltips();
      this.bindProperties();
   }

   private void bindProperties() {
      this.txtComponentTitle.textProperty().bind(this.getViewModel().getTitleProperty().textProperty());
      this.txtComponentSubtitle.textProperty().bind(this.getViewModel().getSubTitleProperty().textProperty());
   }

   private void installTooltips() {
      this.validIconTooltip.install(this.icoValid);
      this.validIconTooltip.textProperty().bind(this.getViewModel().getTextProperties().tooltipStatusOkay());
      this.unprogrammedIconTooltip.install(this.icoUnprogrammed);
      this.unprogrammedIconTooltip.textProperty().bind(this.getViewModel().getTextProperties().unprogrammed());
      this.criticalIconTooltip.install(this.icoCriticalError);
      this.criticalIconTooltip.textProperty().bind(this.getViewModel().getTextProperties().tooltipStatusCriticalError());
      this.errorIconTooltip.install(this.icoError);
      this.errorIconTooltip.textProperty().bind(this.getViewModel().getTextProperties().tooltipStatusError());
      this.warningIconTooltip.install(this.icoWarning);
      this.warningIconTooltip.textProperty().bind(this.getViewModel().getTextProperties().tooltipStatusWarning());
      this.infoIconTooltip.install(this.icoInfo);
      this.infoIconTooltip.textProperty().bind(this.getViewModel().getTextProperties().tooltipStatusInformation());
      this.updateAvailableIconTooltip.install(this.icoUpdateAvailable);
      this.updateAvailableIconTooltip.textProperty().bind(this.getViewModel().getTextProperties().tooltipStatusUpdate());
   }

   private void fillIconMap() {
      this.stateToIcon.putAll(getIconMap());
   }

   public static Map<Enum<?>, BdIcon> getIconMap() {
      Map<Enum<?>, BdIcon> stateToIcon = new HashMap<>();
      stateToIcon.put(ComponentRuntimeState.STOLEN, BdIcon.USER_RUN_BAG);
      stateToIcon.put(ComponentRuntimeState.RECALLED, BdIcon.BACK_MENU);
      stateToIcon.put(ComponentRuntimeState.ID_CONFLICT, BdIcon.DENIED);
      stateToIcon.put(ComponentRuntimeState.DEACTIVATED, BdIcon.DENIED);
      stateToIcon.put(ComponentRuntimeState.UNPROGRAMMED, BdIcon.SETTINGS_ATTENTION);
      stateToIcon.put(ComponentRuntimeState.NOT_CONFIGURED, BdIcon.SETTINGS_ATTENTION);
      stateToIcon.put(ComponentRuntimeState.SAMPLE_HW, BdIcon.FLASK);
      stateToIcon.put(ComponentRuntimeState.SAMPLE_SW, BdIcon.FLASK);
      stateToIcon.put(ComponentRuntimeState.LOCKED, BdIcon.LOCK_CLOSED);
      stateToIcon.put(ComponentRuntimeState.MANIPULATED, BdIcon.ALERT_WARNING);
      stateToIcon.put(ComponentRuntimeState.MISSING, BdIcon.CONNECTION_OFF);
      stateToIcon.put(ComponentRuntimeState.NOT_ACTIVATED, BdIcon.SMARTPHONE_DISABLED_LIGHT);
      stateToIcon.put(ComponentRuntimeState.FLIGHT_MODE, BdIcon.PLANE_TOP);
      stateToIcon.put(ComponentTestState.NOT_TESTED, BdIcon.EDIT);
      stateToIcon.put(ComponentTestState.TESTS_COMPLETE, BdIcon.CHECKMARK);
      stateToIcon.put(ComponentTestState.TEST_RUNNING, BdIcon.PLAY);
      return stateToIcon;
   }

   private void initTileProperty() {
      ComponentTileProperty tile = this.getViewModel().tileProperty();
      ListenerHandle.<ComponentStateWrapper>createFor(tile.tileStates(), listChange -> {
         if (listChange != null) {
            ObservableList<? extends ComponentStateWrapper> statesx = listChange.getList();
            this.insertStatesIntoPane(statesx);
         }
      }).subscribe();
      ObservableList<ComponentStateWrapper> states = tile.tileStates();
      this.insertStatesIntoPane(states);
      tile.tileState().addListener(this.tileStateChangeListener);
      this.tileStateChangeListener.changed(null, null, tile.tileState().get());
      if (tile.componentIdProperty().get() != null) {
         StringExpression idGcRef = Bindings.concat("componentTile", tile.componentIdProperty());
         this.anchorPane.idProperty().bind(idGcRef);
      }

      DiagnosticOverviewComponent diagnosable = tile.getDiagnosable();
      this.configureConnectionState(diagnosable == null || diagnosable.getConnected());
      this.tilePropertyBinding();
   }

   private void configureConnectionState(boolean connected) {
      this.anchorPane.pseudoClassStateChanged(PseudoClass.getPseudoClass("disabled"), !connected);
   }

   private void insertStatesIntoPane(List<? extends ComponentStateWrapper> states) {
      this.specialStatesPane.getChildren().clear();
      states.forEach(state -> {
         if (!state.hasState(ComponentRuntimeState.NONE)) {
            HBox stateBox = this.createBoxForState(state);
            this.specialStatesPane.getChildren().add(stateBox);
         }
      });
      if (states.size() > 2) {
         this.setHeightOfComponentTile(280.0);
      } else if (states.size() > 1) {
         this.setHeightOfComponentTile(250.0);
      } else {
         this.setHeightOfComponentTile(220.0);
      }

      this.specialStatesPane
         .prefWidthProperty()
         .bind(
            Bindings.createDoubleBinding(
               this::calculateSpecialStatesPaneWidthBinding, this.anchorPane.widthProperty(), this.statePolygon.layoutBoundsProperty()
            )
         );
      this.specialStatesPane
         .minWidthProperty()
         .bind(
            Bindings.createDoubleBinding(
               this::calculateSpecialStatesPaneWidthBinding, this.anchorPane.widthProperty(), this.statePolygon.layoutBoundsProperty()
            )
         );
      this.specialStatesPane
         .maxWidthProperty()
         .bind(
            Bindings.createDoubleBinding(
               this::calculateSpecialStatesPaneWidthBinding, this.anchorPane.widthProperty(), this.statePolygon.layoutBoundsProperty()
            )
         );
   }

   private void setHeightOfComponentTile(double height) {
      this.anchorPane.setPrefHeight(height);
      this.anchorPane.setMinHeight(height);
      this.anchorPane.setMaxHeight(height);
   }

   private Double calculateSpecialStatesPaneWidthBinding() {
      this.setSpecialStatesHeight();
      if (this.specialStatesPane.getChildren().size() < 4) {
         return 250.0;
      } else {
         return this.specialStatesPane.getChildren().size() < 7 ? 410.0 : this.anchorPane.widthProperty().get() - this.statePolygon.prefWidth(220.0);
      }
   }

   private void setSpecialStatesHeight() {
      double height = this.specialStatesPane.getChildren().isEmpty() ? 0.0 : 92.0;
      this.specialStatesPane.setMinHeight(height);
      this.specialStatesPane.setMaxHeight(height);
      this.specialStatesPane.setPrefHeight(height);
   }

   private HBox createBoxForState(ComponentStateWrapper state) {
      BdIconView icon = new BdIconView(this.stateToIcon.getOrDefault(state.unwrapState(), BdIcon.INFO_I), "bd-fill--black", "bd-font-size--24");
      BdLabel text = new BdLabel();
      icon.idProperty().setValue("icoState");
      text.idProperty().setValue("txtState");
      text.getStyleClass().addAll("bd-font-size--16", "bd-font-weight--light", "bd-fill--black");
      text.setPreferNoEllipsis(true);
      text.alignmentProperty().set(Pos.CENTER);
      StringBinding textBinding = this.viewModel.getStateWrapper().stateToTextBinding(state);
      if (textBinding != null) {
         text.textProperty().bind(textBinding);
      }

      HBox hbox = new HBox();
      hbox.idProperty().setValue("panStateLeft");
      hbox.setSpacing(12.0);
      hbox.setPadding(new Insets(0.0, 0.0, 0.0, 16.0));
      hbox.setAlignment(Pos.CENTER_LEFT);
      hbox.prefHeightProperty().set(24.0);
      hbox.prefWidthProperty().set(200.0);
      hbox.maxWidthProperty().set(200.0);
      hbox.getChildren().addAll(icon, text);
      return hbox;
   }

   private void visibilityBinding() {
      BindingUtils.managedPropertyToVisibilityBinding(this.txtComponentSubtitle);
      BindingUtils.managedPropertyToVisibilityBinding(this.icoValid);
      BindingUtils.managedPropertyToVisibilityBinding(this.icoUnprogrammed);
      BindingUtils.managedPropertyToVisibilityBinding(this.icoCriticalError);
      BindingUtils.managedPropertyToVisibilityBinding(this.icoError);
      BindingUtils.managedPropertyToVisibilityBinding(this.icoWarning);
      BindingUtils.managedPropertyToVisibilityBinding(this.icoInfo);
      BindingUtils.managedPropertyToVisibilityBinding(this.icoUpdateAvailable);
      BindingUtils.managedPropertyToVisibilityBinding(this.icoBluetooth);
      BindingUtils.managedPropertyToVisibilityBinding(this.imageContainer);
      BindingUtils.managedPropertyToVisibilityBinding(this.imgComponent);
      BindingUtils.managedPropertyToVisibilityBinding(this.statePane);
      BindingUtils.managedPropertyToVisibilityBinding(this.statusIcons);
      this.viewModel.getStatusUpdateButtonProperty().assign(this.btnStatusUpdate);
      this.btnRemove.visibleProperty().bind(this.viewModel.removeButtonVisibility());
      this.btnRemove.managedProperty().bind(this.viewModel.removeButtonVisibility());
      this.btnAssistance.visibleProperty().bind(this.viewModel.assistanceButtonVisibility());
      this.btnAssistance.managedProperty().bind(this.viewModel.assistanceButtonVisibility());
      this.statusIcons.visibleProperty().bind(this.viewModel.statusIconsNodeVisibleProperty());
      this.txtComponentSubtitle.visibleProperty().bind(this.viewModel.componentSubtitleVisibility());
      this.imgComponent.visibleProperty().bind(this.viewModel.componentImageVisibility());
      this.imageContainer.visibleProperty().bind(this.viewModel.componentImageVisibility());
      this.statePane.visibleProperty().bind(this.viewModel.componentStateVisibility());
      this.statePolygon.visibleProperty().bind(this.viewModel.componentStateVisibility());
      EnumMap<Severity, BdIconView> severityIcons = new EnumMap<>(
         Map.of(Severity.CRITICAL_ERROR, this.icoCriticalError, Severity.ERROR, this.icoError, Severity.WARNING, this.icoWarning, Severity.INFO, this.icoInfo)
      );
      ComponentTileIconsVisibility componentTileIconsVisibility = this.viewModel.getComponentTileIconsVisibility();
      this.icoValid.visibleProperty().bind(componentTileIconsVisibility.getOkIconVisible());
      this.icoUnprogrammed.visibleProperty().bind(componentTileIconsVisibility.getUnprogrammedIconVisible());
      SeverityIconVisibility severityIconVisibility = componentTileIconsVisibility.getSeverityIconVisibility();
      Stream.of(Severity.values()).forEach(severity -> severityIcons.get(severity).visibleProperty().bind(severityIconVisibility.getIconVisibility(severity)));
      this.icoUpdateAvailable.visibleProperty().bind(this.viewModel.componentUpdateAvailableStatusIconVisibility().and(this.viewModel.isLoggedInIbdProperty()));
      this.icoBluetooth.visibleProperty().bind(this.viewModel.getBluetoothStatusIconVisibility());
   }

   private void textBinding() {
      this.txtState.textProperty().bind(this.viewModel.componentStateTextProperty());
      this.btnRemove.labelTextProperty().bind(this.viewModel.componentRemoveTextProperty());
      this.btnAssistance.labelTextProperty().bind(this.viewModel.componentAssistanceTextProperty());
   }

   private void tilePropertyBinding() {
      this.imgComponent.imageProperty().unbind();
      this.txtComponentTitle.maxWidthProperty().unbind();
      this.txtComponentSubtitle.maxWidthProperty().unbind();
      ComponentTileProperty tileProperty = this.viewModel.tileProperty();
      this.imgComponent.imageProperty().bind(tileProperty.image());
   }

   private void layoutBinding() {
      this.viewModel.statusIconAlignmentProperty().addListener(new WeakChangeListener<>(this.statusIconAlignmentListener));
      this.configureStatusIconAlignment(this.viewModel.statusIconAlignmentProperty().getValue());
   }

   // REKONSTRUIERT aus Bytecode (ComponentTile2View.configureStatusIconAlignment(javafx.geometry.Pos)):
   // Kotlin-when ueber Pos mit SwitchMap: TOP_LEFT/CENTER_LEFT/BOTTOM_LEFT/BASELINE_LEFT -> links,
   // TOP_RIGHT/CENTER_RIGHT/BOTTOM_RIGHT/BASELINE_RIGHT -> rechts, sonst (und null) nichts.
   private void configureStatusIconAlignment(Pos value) {
      if (value == null) {
         return;
      }

      switch (value) {
         case TOP_LEFT:
         case CENTER_LEFT:
         case BOTTOM_LEFT:
         case BASELINE_LEFT:
            this.statusIcons.setAlignment(Pos.CENTER_LEFT);
            this.configureStatusIconAlignment(true);
            break;
         case TOP_RIGHT:
         case CENTER_RIGHT:
         case BOTTOM_RIGHT:
         case BASELINE_RIGHT:
            this.statusIcons.setAlignment(Pos.CENTER_RIGHT);
            this.configureStatusIconAlignment(false);
            break;
         default:
            break;
      }
   }

   private void configureStatusIconAlignment(boolean left) {
      List.of(
            this.icoValid,
            this.icoUnprogrammed,
            this.icoCriticalError,
            this.icoError,
            this.icoWarning,
            this.icoInfo,
            this.icoUpdateAvailable,
            this.icoBluetooth
         )
         .forEach(icon -> {
            icon.getStyleClass().remove(this.getIcon(!left));
            icon.getStyleClass().add(this.getIcon(left));
         });
   }

   @NotNull
   private String getIcon(boolean left) {
      return left ? "bd-font-size--36" : "bd-font-size--52";
   }

   void configureColorState(ComponentStateWrapper state) {
      if (state == null) {
         this.configureColorStateForNull();
      } else if (state.hasRuntimeState()) {
         this.configureColorState(state.getComponentRuntimeState());
      } else if (state.hasTestState()) {
         this.configureColorState(state.getComponentTestState());
      }
   }

   // REKONSTRUIERT aus Bytecode (ComponentTile2View.configureColorState(ComponentRuntimeState)):
   // Kotlin-when ueber ComponentRuntimeState; null -> configureColorStateForNull(),
   // NONE -> unknownState(state.name()), sonst je Zustand Polygon-Fuellung, Icon und Style-Klassen.
   void configureColorState(ComponentRuntimeState state) {
      if (state == null) {
         this.configureColorStateForNull();
         return;
      }

      switch (state) {
         case STOLEN:
            this.statePolygon.setFill(BdColor.RED_65.get());
            this.icoState.setIcon(this.stateToIcon.get(ComponentRuntimeState.STOLEN));
            this.icoState.getStyleClass().setAll("bd-font-size--24", "bd-fill--white");
            this.txtState.getStyleClass().setAll("bd-font-size--16", "bd-fill--white");
            break;
         case RECALLED:
            this.statePolygon.setFill(BdColor.RED_65.get());
            this.icoState.setIcon(this.stateToIcon.get(ComponentRuntimeState.RECALLED));
            this.icoState.getStyleClass().setAll("bd-font-size--24", "bd-fill--white");
            this.txtState.getStyleClass().setAll("bd-font-size--16", "bd-fill--white");
            break;
         case DEACTIVATED:
            this.statePolygon.setFill(BdColor.RED_65.get());
            this.icoState.setIcon(this.stateToIcon.get(ComponentRuntimeState.DEACTIVATED));
            this.icoState.getStyleClass().setAll("bd-font-size--24", "bd-fill--white");
            this.txtState.getStyleClass().setAll("bd-font-size--16", "bd-fill--white");
            break;
         case ID_CONFLICT:
            this.statePolygon.setFill(BdColor.RED_65.get());
            this.icoState.setIcon(this.stateToIcon.get(ComponentRuntimeState.ID_CONFLICT));
            this.icoState.getStyleClass().setAll("bd-font-size--24", "bd-fill--white");
            this.txtState.getStyleClass().setAll("bd-font-size--16", "bd-fill--white");
            break;
         case UNPROGRAMMED:
            this.statePolygon.setFill(BdColor.WARNING.get());
            this.icoState.setIcon(this.stateToIcon.get(ComponentRuntimeState.UNPROGRAMMED));
            this.icoState.getStyleClass().setAll("bd-font-size--24", "bd-fill--black");
            this.txtState.getStyleClass().setAll("bd-font-size--16", "bd-fill--black");
            break;
         case NOT_CONFIGURED:
            this.statePolygon.setFill(BdColor.WARNING.get());
            this.icoState.setIcon(this.stateToIcon.get(ComponentRuntimeState.NOT_CONFIGURED));
            this.icoState.getStyleClass().setAll("bd-font-size--24", "bd-fill--black");
            this.txtState.getStyleClass().setAll("bd-font-size--16", "bd-fill--black");
            break;
         case SAMPLE_SW:
         case SAMPLE_HW:
            this.statePolygon.setFill(BdColor.WARNING.get());
            this.icoState.setIcon(this.stateToIcon.get(ComponentRuntimeState.SAMPLE_HW));
            this.icoState.getStyleClass().setAll("bd-font-size--24", "bd-fill--black");
            this.txtState.getStyleClass().setAll("bd-font-size--16", "bd-fill--black");
            break;
         case LOCKED:
            this.statePolygon.setFill(BdColor.RED_65.get());
            this.icoState.setIcon(this.stateToIcon.get(ComponentRuntimeState.LOCKED));
            this.icoState.getStyleClass().setAll("bd-font-size--24", "bd-fill--white");
            this.txtState.getStyleClass().setAll("bd-font-size--16", "bd-fill--white");
            break;
         case MANIPULATED:
            this.statePolygon.setFill(BdColor.WARNING.get());
            this.icoState.setIcon(this.stateToIcon.get(ComponentRuntimeState.MANIPULATED));
            this.icoState.getStyleClass().setAll("bd-font-size--24", "bd-fill--black");
            this.txtState.getStyleClass().setAll("bd-font-size--16", "bd-fill--black");
            break;
         case MISSING:
            this.statePolygon.setFill(BdColor.INACTIVE.get());
            this.icoState.setIcon(this.stateToIcon.get(ComponentRuntimeState.MISSING));
            this.icoState.getStyleClass().setAll("bd-font-size--24", "bd-fill--white");
            this.txtState.getStyleClass().setAll("bd-font-size--16", "bd-fill--white");
            break;
         case NOT_ACTIVATED:
            this.statePolygon.setFill(BdColor.WARNING.get());
            this.icoState.setIcon(this.stateToIcon.get(ComponentRuntimeState.NOT_ACTIVATED));
            this.icoState.getStyleClass().setAll("bd-font-size--24", "bd-fill--black");
            this.txtState.getStyleClass().setAll("bd-font-size--16", "bd-fill--black");
            break;
         case FLIGHT_MODE:
            this.statePolygon.setFill(BdColor.WARNING.get());
            this.icoState.setIcon(this.stateToIcon.get(ComponentRuntimeState.FLIGHT_MODE));
            this.icoState.getStyleClass().setAll("bd-font-size--24", "bd-fill--black");
            this.txtState.getStyleClass().setAll("bd-font-size--16", "bd-fill--black");
            break;
         case NONE:
            this.unknownState(state.name());
            break;
         default:
            break;
      }
   }

   // REKONSTRUIERT aus Bytecode (ComponentTile2View.configureColorState(ComponentTestState)):
   // Kotlin-when ueber ComponentTestState; null -> configureColorStateForNull(),
   // sonst je Testzustand Polygon-Fuellung, Icon und Style-Klassen.
   void configureColorState(ComponentTestState state) {
      if (state == null) {
         this.configureColorStateForNull();
         return;
      }

      switch (state) {
         case NOT_TESTED:
            this.statePolygon.setFill(BdColor.TRANSPARENT.get());
            this.icoState.setIcon(this.stateToIcon.get(ComponentTestState.NOT_TESTED));
            this.icoState.getStyleClass().setAll("bd-font-size--24", "bd-fill--gray-80");
            this.txtState.getStyleClass().setAll("bd-font-size--16", "bd-fill--gray-80");
            break;
         case TESTS_COMPLETE:
            this.statePolygon.setFill(FILL_COMPLETE);
            this.icoState.setIcon(this.stateToIcon.get(ComponentTestState.TESTS_COMPLETE));
            this.icoState.getStyleClass().setAll("bd-font-size--24", "bd-fill--black");
            this.txtState.getStyleClass().setAll("bd-font-size--16", "bd-fill--black");
            break;
         case TEST_RUNNING:
            this.statePolygon.setFill(FILL_RUNNING);
            this.icoState.setIcon(this.stateToIcon.get(ComponentTestState.TEST_RUNNING));
            this.icoState.getStyleClass().setAll("bd-font-size--24", "bd-fill--black");
            this.txtState.getStyleClass().setAll("bd-font-size--16", "bd-fill--black");
            break;
         default:
            break;
      }
   }

   private void configureColorStateForNull() {
      this.statePolygon.setFill(BdColor.TRANSPARENT.get());
      this.icoState.setIcon(this.stateToIcon.get(ComponentRuntimeState.NONE));
      this.icoState.getStyleClass().setAll("bd-font-size--24", "bd-fill--white");
      this.txtState.getStyleClass().setAll("bd-font-size--16", "bd-fill--black");
   }

   private void unknownState(String name) {
      String stateName = StringUtils.defaultString(name, "UNKNOWN").toUpperCase();
      LOGGER.error("Erroneous or unknown state for the component: <{}>", stateName);
   }

   private void polygonBinding() {
      this.viewModel.polygonProperty().assign(this.statePolygon);
      this.statePolygon.preventIntersectionByManageMaxWidthOf(this.txtComponentTitle);
      this.statePolygon.preventIntersectionByManageMaxWidthOf(this.txtComponentSubtitle);
   }

   public ImageView getComponentImage() {
      return this.imgComponent;
   }

   public BdButton getRemoveBtn() {
      return this.btnRemove;
   }

   public BdButton getAssistanceBtn() {
      return this.btnAssistance;
   }

   public BdLabel getComponentTitle() {
      return this.txtComponentTitle;
   }

   public HBox getStatePane() {
      return this.statePane;
   }

   public HBox getStatusIconPane() {
      return this.statusIconPane;
   }

   public BdLabel getComponentSubtitle() {
      return this.txtComponentSubtitle;
   }

   public VBox getVboxTitleSubtitle() {
      return this.vBoxTitleSubtitle;
   }

   public BooleanProperty visibleProperty() {
      return this.anchorPane.visibleProperty();
   }

   public BooleanProperty managedProperty() {
      return this.anchorPane.managedProperty();
   }

   public ReadOnlyDoubleProperty widthProperty() {
      return this.anchorPane.widthProperty();
   }

   public DoubleProperty maxWidthProperty() {
      return this.anchorPane.maxWidthProperty();
   }

   public DoubleProperty prefWidthProperty() {
      return this.anchorPane.prefWidthProperty();
   }

   public void setPrefWidth(double value) {
      this.anchorPane.setPrefWidth(value);
   }

   public void setMaxWidth(double value) {
      this.anchorPane.setMaxWidth(value);
   }

   public void setMinWidth(double value) {
      this.anchorPane.setMinWidth(value);
   }

   public void setMaxHeight(double value) {
      this.anchorPane.setMaxHeight(value);
   }

   public void setMinHeight(double value) {
      this.anchorPane.setMinHeight(value);
   }

   public void setPrefHeight(double value) {
      this.anchorPane.setPrefHeight(value);
   }

   public String getId() {
      return this.anchorPane.getId();
   }

   BdTooltip getValidIconTooltip() {
      return this.validIconTooltip;
   }

   BdTooltip getUnprogrammedIconTooltip() {
      return this.unprogrammedIconTooltip;
   }

   BdTooltip getCriticalIconTooltip() {
      return this.criticalIconTooltip;
   }

   BdTooltip getErrorIconTooltip() {
      return this.errorIconTooltip;
   }

   BdTooltip getWarningIconTooltip() {
      return this.warningIconTooltip;
   }

   BdTooltip getInfoIconTooltip() {
      return this.infoIconTooltip;
   }

   BdTooltip getUpdateAvailableIconTooltip() {
      return this.updateAvailableIconTooltip;
   }
}
