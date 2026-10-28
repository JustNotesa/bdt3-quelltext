package com.bosch.ebike.diagnostic.bdp.ui.control.componenttile;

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
import com.bosch.ebike.diagnostic.bdp.ui.control.templatetiles.ATileProperty;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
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

public class ComponentTileView extends BdView<ComponentTileViewModel> {
   private static final Logger LOGGER = LoggerFactory.getLogger(ComponentTileView.class);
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
   private final ChangeListener<ComponentStateWrapper> tileStateChangeListener = (observable, oldValue, newValue) -> this.configureColorState(newValue);
   private final ChangeListener<EConnectedState> connectedStateChangeListener = (observable, oldValue, newValue) -> this.configureConnectionState(newValue);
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
      ATileProperty tile = this.getViewModel().tileProperty();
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
      tile.componentConnectedProperty().addListener(this.connectedStateChangeListener);
      this.connectedStateChangeListener.changed(null, null, tile.componentConnectedProperty().get());
      this.tilePropertyBinding();
   }

   private void configureConnectionState(EConnectedState connectedState) {
      this.anchorPane.pseudoClassStateChanged(PseudoClass.getPseudoClass("disabled"), connectedState == EConnectedState.DISCONNECTED);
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
      ATileProperty tileProperty = this.viewModel.tileProperty();
      this.imgComponent.imageProperty().bind(tileProperty.image());
   }

   private void layoutBinding() {
      this.viewModel.statusIconAlignmentProperty().addListener(new WeakChangeListener<>(this.statusIconAlignmentListener));
      this.configureStatusIconAlignment(this.viewModel.statusIconAlignmentProperty().getValue());
   }

   private void configureStatusIconAlignment(Pos value) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: invalid constant type: Ljavafx/geometry/Pos; with value 1
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ConstExprent.toJava(ConstExprent.java:364)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:169)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:860)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SequenceStatement.toJava(SequenceStatement.java:107)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.RootStatement.toJava(RootStatement.java:36)
      //   at org.jetbrains.java.decompiler.main.ClassWriter.writeMethod(ClassWriter.java:1351)
      //
      // Bytecode:
      // 00: aload 1
      // 01: astore 2
      // 02: aload 2
      // 03: ifnull 11
      // 06: getstatic com/bosch/ebike/diagnostic/bdp/ui/control/componenttile/ComponentTileView$1.$SwitchMap$javafx$geometry$Pos [I
      // 09: aload 2
      // 0a: invokevirtual javafx/geometry/Pos.ordinal ()I
      // 0d: iaload
      // 0e: goto 12
      // 11: bipush -1
      // 12: tableswitch 93 -1 8 90 93 54 54 54 54 72 72 72 72
      // 48: aload 0
      // 49: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile/ComponentTileView.statusIcons Ljavafx/scene/layout/VBox;
      // 4c: getstatic javafx/geometry/Pos.CENTER_LEFT Ljavafx/geometry/Pos;
      // 4f: invokevirtual javafx/scene/layout/VBox.setAlignment (Ljavafx/geometry/Pos;)V
      // 52: aload 0
      // 53: bipush 1
      // 54: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/control/componenttile/ComponentTileView.configureStatusIconAlignment (Z)V
      // 57: goto 6f
      // 5a: aload 0
      // 5b: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile/ComponentTileView.statusIcons Ljavafx/scene/layout/VBox;
      // 5e: getstatic javafx/geometry/Pos.CENTER_RIGHT Ljavafx/geometry/Pos;
      // 61: invokevirtual javafx/scene/layout/VBox.setAlignment (Ljavafx/geometry/Pos;)V
      // 64: aload 0
      // 65: bipush 0
      // 66: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/control/componenttile/ComponentTileView.configureStatusIconAlignment (Z)V
      // 69: goto 6f
      // 6c: goto 6f
      // 6f: return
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

   private void configureColorState(ComponentStateWrapper state) {
      if (state == null) {
         this.statePolygon.setFill(BdColor.TRANSPARENT.get());
         this.icoState.setIcon(this.stateToIcon.get(ComponentRuntimeState.NONE));
         this.icoState.getStyleClass().setAll("bd-font-size--24", "bd-fill--white");
         this.txtState.getStyleClass().setAll("bd-font-size--16", "bd-fill--black");
      } else if (state.hasRuntimeState()) {
         this.configureColorState(state.getComponentRuntimeState());
      } else if (state.hasTestState()) {
         this.configureColorState(state.getComponentTestState());
      }
   }

   private void configureColorState(ComponentRuntimeState state) {
      switch (state) {
         case STOLEN:
            this.statePolygon.setFill(BdColor.ERROR.get());
            this.icoState.setIcon(this.stateToIcon.get(ComponentRuntimeState.STOLEN));
            this.icoState.getStyleClass().setAll("bd-font-size--24", "bd-fill--white");
            this.txtState.getStyleClass().setAll("bd-font-size--16", "bd-fill--white");
            break;
         case RECALLED:
            this.statePolygon.setFill(BdColor.ERROR.get());
            this.icoState.setIcon(this.stateToIcon.get(ComponentRuntimeState.RECALLED));
            this.icoState.getStyleClass().setAll("bd-font-size--24", "bd-fill--white");
            this.txtState.getStyleClass().setAll("bd-font-size--16", "bd-fill--white");
            break;
         case DEACTIVATED:
            this.statePolygon.setFill(BdColor.ERROR.get());
            this.icoState.setIcon(this.stateToIcon.get(ComponentRuntimeState.DEACTIVATED));
            this.icoState.getStyleClass().setAll("bd-font-size--24", "bd-fill--white");
            this.txtState.getStyleClass().setAll("bd-font-size--16", "bd-fill--white");
            break;
         case ID_CONFLICT:
            this.statePolygon.setFill(BdColor.ERROR.get());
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
            this.statePolygon.setFill(BdColor.ERROR.get());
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
         default:
            this.unknownState(state.name());
      }
   }

   void configureColorState(ComponentTestState state) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: invalid constant type: Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentTestState; with value 1
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ConstExprent.toJava(ConstExprent.java:364)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:169)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:860)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SequenceStatement.toJava(SequenceStatement.java:107)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.RootStatement.toJava(RootStatement.java:36)
      //   at org.jetbrains.java.decompiler.main.ClassWriter.writeMethod(ClassWriter.java:1351)
      //
      // Bytecode:
      // 000: aload 1
      // 001: astore 2
      // 002: aload 2
      // 003: ifnull 011
      // 006: getstatic com/bosch/ebike/diagnostic/bdp/ui/control/componenttile/ComponentTileView$1.$SwitchMap$com$bosch$ebike$diagnostic$base$domain$framework$bus$addresses$bike$components$ComponentTestState [I
      // 009: aload 2
      // 00a: invokevirtual com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentTestState.ordinal ()I
      // 00d: iaload
      // 00e: goto 012
      // 011: bipush -1
      // 012: tableswitch 393 -1 3 304 393 34 126 215
      // 034: aload 0
      // 035: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile/ComponentTileView.statePolygon Lcom/bosch/ebike/diagnostic/bdp/ui/common/control/polygon/BdTilePolygon;
      // 038: getstatic com/bosch/ebike/diagnostic/base/ui/style/BdColor.TRANSPARENT Lcom/bosch/ebike/diagnostic/base/ui/style/BdColor;
      // 03b: invokevirtual com/bosch/ebike/diagnostic/base/ui/style/BdColor.get ()Ljavafx/scene/paint/Paint;
      // 03e: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/common/control/polygon/BdTilePolygon.setFill (Ljavafx/scene/paint/Paint;)V
      // 041: aload 0
      // 042: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile/ComponentTileView.icoState Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView;
      // 045: aload 0
      // 046: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile/ComponentTileView.stateToIcon Ljava/util/Map;
      // 049: getstatic com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentTestState.NOT_TESTED Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentTestState;
      // 04c: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 051: checkcast com/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon
      // 054: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView.setIcon (Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon;)V
      // 057: aload 0
      // 058: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile/ComponentTileView.icoState Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView;
      // 05b: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView.getStyleClass ()Ljavafx/collections/ObservableList;
      // 05e: bipush 2
      // 05f: anewarray 674
      // 062: dup
      // 063: bipush 0
      // 064: ldc "bd-font-size--24"
      // 066: aastore
      // 067: dup
      // 068: bipush 1
      // 069: ldc "bd-fill--gray-80"
      // 06b: aastore
      // 06c: invokeinterface javafx/collections/ObservableList.setAll ([Ljava/lang/Object;)Z 2
      // 071: pop
      // 072: aload 0
      // 073: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile/ComponentTileView.txtState Lcom/bosch/ebike/diagnostic/base/ui/control/BdText;
      // 076: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/BdText.getStyleClass ()Ljavafx/collections/ObservableList;
      // 079: bipush 2
      // 07a: anewarray 674
      // 07d: dup
      // 07e: bipush 0
      // 07f: ldc "bd-font-size--16"
      // 081: aastore
      // 082: dup
      // 083: bipush 1
      // 084: ldc "bd-fill--gray-80"
      // 086: aastore
      // 087: invokeinterface javafx/collections/ObservableList.setAll ([Ljava/lang/Object;)Z 2
      // 08c: pop
      // 08d: goto 19b
      // 090: aload 0
      // 091: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile/ComponentTileView.statePolygon Lcom/bosch/ebike/diagnostic/bdp/ui/common/control/polygon/BdTilePolygon;
      // 094: getstatic com/bosch/ebike/diagnostic/bdp/ui/control/componenttile/ComponentTileView.FILL_COMPLETE Ljavafx/scene/paint/Paint;
      // 097: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/common/control/polygon/BdTilePolygon.setFill (Ljavafx/scene/paint/Paint;)V
      // 09a: aload 0
      // 09b: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile/ComponentTileView.icoState Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView;
      // 09e: aload 0
      // 09f: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile/ComponentTileView.stateToIcon Ljava/util/Map;
      // 0a2: getstatic com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentTestState.TESTS_COMPLETE Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentTestState;
      // 0a5: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 0aa: checkcast com/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon
      // 0ad: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView.setIcon (Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon;)V
      // 0b0: aload 0
      // 0b1: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile/ComponentTileView.icoState Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView;
      // 0b4: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView.getStyleClass ()Ljavafx/collections/ObservableList;
      // 0b7: bipush 2
      // 0b8: anewarray 674
      // 0bb: dup
      // 0bc: bipush 0
      // 0bd: ldc "bd-font-size--24"
      // 0bf: aastore
      // 0c0: dup
      // 0c1: bipush 1
      // 0c2: ldc "bd-fill--black"
      // 0c4: aastore
      // 0c5: invokeinterface javafx/collections/ObservableList.setAll ([Ljava/lang/Object;)Z 2
      // 0ca: pop
      // 0cb: aload 0
      // 0cc: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile/ComponentTileView.txtState Lcom/bosch/ebike/diagnostic/base/ui/control/BdText;
      // 0cf: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/BdText.getStyleClass ()Ljavafx/collections/ObservableList;
      // 0d2: bipush 2
      // 0d3: anewarray 674
      // 0d6: dup
      // 0d7: bipush 0
      // 0d8: ldc "bd-font-size--16"
      // 0da: aastore
      // 0db: dup
      // 0dc: bipush 1
      // 0dd: ldc "bd-fill--black"
      // 0df: aastore
      // 0e0: invokeinterface javafx/collections/ObservableList.setAll ([Ljava/lang/Object;)Z 2
      // 0e5: pop
      // 0e6: goto 19b
      // 0e9: aload 0
      // 0ea: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile/ComponentTileView.statePolygon Lcom/bosch/ebike/diagnostic/bdp/ui/common/control/polygon/BdTilePolygon;
      // 0ed: getstatic com/bosch/ebike/diagnostic/bdp/ui/control/componenttile/ComponentTileView.FILL_RUNNING Ljavafx/scene/paint/Paint;
      // 0f0: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/common/control/polygon/BdTilePolygon.setFill (Ljavafx/scene/paint/Paint;)V
      // 0f3: aload 0
      // 0f4: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile/ComponentTileView.icoState Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView;
      // 0f7: aload 0
      // 0f8: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile/ComponentTileView.stateToIcon Ljava/util/Map;
      // 0fb: getstatic com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentTestState.TEST_RUNNING Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentTestState;
      // 0fe: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 103: checkcast com/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon
      // 106: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView.setIcon (Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon;)V
      // 109: aload 0
      // 10a: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile/ComponentTileView.icoState Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView;
      // 10d: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView.getStyleClass ()Ljavafx/collections/ObservableList;
      // 110: bipush 2
      // 111: anewarray 674
      // 114: dup
      // 115: bipush 0
      // 116: ldc "bd-font-size--24"
      // 118: aastore
      // 119: dup
      // 11a: bipush 1
      // 11b: ldc "bd-fill--black"
      // 11d: aastore
      // 11e: invokeinterface javafx/collections/ObservableList.setAll ([Ljava/lang/Object;)Z 2
      // 123: pop
      // 124: aload 0
      // 125: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile/ComponentTileView.txtState Lcom/bosch/ebike/diagnostic/base/ui/control/BdText;
      // 128: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/BdText.getStyleClass ()Ljavafx/collections/ObservableList;
      // 12b: bipush 2
      // 12c: anewarray 674
      // 12f: dup
      // 130: bipush 0
      // 131: ldc "bd-font-size--16"
      // 133: aastore
      // 134: dup
      // 135: bipush 1
      // 136: ldc "bd-fill--black"
      // 138: aastore
      // 139: invokeinterface javafx/collections/ObservableList.setAll ([Ljava/lang/Object;)Z 2
      // 13e: pop
      // 13f: goto 19b
      // 142: aload 0
      // 143: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile/ComponentTileView.statePolygon Lcom/bosch/ebike/diagnostic/bdp/ui/common/control/polygon/BdTilePolygon;
      // 146: getstatic com/bosch/ebike/diagnostic/base/ui/style/BdColor.TRANSPARENT Lcom/bosch/ebike/diagnostic/base/ui/style/BdColor;
      // 149: invokevirtual com/bosch/ebike/diagnostic/base/ui/style/BdColor.get ()Ljavafx/scene/paint/Paint;
      // 14c: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/common/control/polygon/BdTilePolygon.setFill (Ljavafx/scene/paint/Paint;)V
      // 14f: aload 0
      // 150: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile/ComponentTileView.icoState Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView;
      // 153: aload 0
      // 154: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile/ComponentTileView.stateToIcon Ljava/util/Map;
      // 157: getstatic com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentRuntimeState.NONE Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentRuntimeState;
      // 15a: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 15f: checkcast com/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon
      // 162: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView.setIcon (Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon;)V
      // 165: aload 0
      // 166: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile/ComponentTileView.icoState Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView;
      // 169: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView.getStyleClass ()Ljavafx/collections/ObservableList;
      // 16c: bipush 2
      // 16d: anewarray 674
      // 170: dup
      // 171: bipush 0
      // 172: ldc "bd-font-size--24"
      // 174: aastore
      // 175: dup
      // 176: bipush 1
      // 177: ldc "bd-fill--white"
      // 179: aastore
      // 17a: invokeinterface javafx/collections/ObservableList.setAll ([Ljava/lang/Object;)Z 2
      // 17f: pop
      // 180: aload 0
      // 181: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile/ComponentTileView.txtState Lcom/bosch/ebike/diagnostic/base/ui/control/BdText;
      // 184: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/BdText.getStyleClass ()Ljavafx/collections/ObservableList;
      // 187: bipush 2
      // 188: anewarray 674
      // 18b: dup
      // 18c: bipush 0
      // 18d: ldc "bd-font-size--16"
      // 18f: aastore
      // 190: dup
      // 191: bipush 1
      // 192: ldc "bd-fill--black"
      // 194: aastore
      // 195: invokeinterface javafx/collections/ObservableList.setAll ([Ljava/lang/Object;)Z 2
      // 19a: pop
      // 19b: return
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
