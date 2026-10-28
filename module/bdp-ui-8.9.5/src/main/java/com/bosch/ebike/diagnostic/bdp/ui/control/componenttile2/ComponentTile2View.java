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
      // 06: getstatic com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View$1.$SwitchMap$javafx$geometry$Pos [I
      // 09: aload 2
      // 0a: invokevirtual javafx/geometry/Pos.ordinal ()I
      // 0d: iaload
      // 0e: goto 12
      // 11: bipush -1
      // 12: tableswitch 93 -1 8 90 93 54 54 54 54 72 72 72 72
      // 48: aload 0
      // 49: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.statusIcons Ljavafx/scene/layout/VBox;
      // 4c: getstatic javafx/geometry/Pos.CENTER_LEFT Ljavafx/geometry/Pos;
      // 4f: invokevirtual javafx/scene/layout/VBox.setAlignment (Ljavafx/geometry/Pos;)V
      // 52: aload 0
      // 53: bipush 1
      // 54: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.configureStatusIconAlignment (Z)V
      // 57: goto 6f
      // 5a: aload 0
      // 5b: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.statusIcons Ljavafx/scene/layout/VBox;
      // 5e: getstatic javafx/geometry/Pos.CENTER_RIGHT Ljavafx/geometry/Pos;
      // 61: invokevirtual javafx/scene/layout/VBox.setAlignment (Ljavafx/geometry/Pos;)V
      // 64: aload 0
      // 65: bipush 0
      // 66: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.configureStatusIconAlignment (Z)V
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

   void configureColorState(ComponentStateWrapper state) {
      if (state == null) {
         this.configureColorStateForNull();
      } else if (state.hasRuntimeState()) {
         this.configureColorState(state.getComponentRuntimeState());
      } else if (state.hasTestState()) {
         this.configureColorState(state.getComponentTestState());
      }
   }

   void configureColorState(ComponentRuntimeState state) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: invalid constant type: Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentRuntimeState; with value 13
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
      // 006: getstatic com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View$1.$SwitchMap$com$bosch$ebike$diagnostic$base$domain$framework$bus$addresses$bike$components$ComponentRuntimeState [I
      // 009: aload 2
      // 00a: invokevirtual com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentRuntimeState.ordinal ()I
      // 00d: iaload
      // 00e: goto 012
      // 011: bipush -1
      // 012: tableswitch 1197 -1 14 1193 1197 78 170 262 354 446 538 630 630 722 814 906 998 1090 1182
      // 060: aload 0
      // 061: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.statePolygon Lcom/bosch/ebike/diagnostic/bdp/ui/common/control/polygon/BdTilePolygon;
      // 064: getstatic com/bosch/ebike/diagnostic/base/ui/style/BdColor.RED_65 Lcom/bosch/ebike/diagnostic/base/ui/style/BdColor;
      // 067: invokevirtual com/bosch/ebike/diagnostic/base/ui/style/BdColor.get ()Ljavafx/scene/paint/Paint;
      // 06a: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/common/control/polygon/BdTilePolygon.setFill (Ljavafx/scene/paint/Paint;)V
      // 06d: aload 0
      // 06e: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.icoState Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView;
      // 071: aload 0
      // 072: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.stateToIcon Ljava/util/Map;
      // 075: getstatic com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentRuntimeState.STOLEN Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentRuntimeState;
      // 078: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 07d: checkcast com/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon
      // 080: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView.setIcon (Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon;)V
      // 083: aload 0
      // 084: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.icoState Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView;
      // 087: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView.getStyleClass ()Ljavafx/collections/ObservableList;
      // 08a: bipush 2
      // 08b: anewarray 687
      // 08e: dup
      // 08f: bipush 0
      // 090: ldc "bd-font-size--24"
      // 092: aastore
      // 093: dup
      // 094: bipush 1
      // 095: ldc "bd-fill--white"
      // 097: aastore
      // 098: invokeinterface javafx/collections/ObservableList.setAll ([Ljava/lang/Object;)Z 2
      // 09d: pop
      // 09e: aload 0
      // 09f: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.txtState Lcom/bosch/ebike/diagnostic/base/ui/control/BdText;
      // 0a2: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/BdText.getStyleClass ()Ljavafx/collections/ObservableList;
      // 0a5: bipush 2
      // 0a6: anewarray 687
      // 0a9: dup
      // 0aa: bipush 0
      // 0ab: ldc "bd-font-size--16"
      // 0ad: aastore
      // 0ae: dup
      // 0af: bipush 1
      // 0b0: ldc "bd-fill--white"
      // 0b2: aastore
      // 0b3: invokeinterface javafx/collections/ObservableList.setAll ([Ljava/lang/Object;)Z 2
      // 0b8: pop
      // 0b9: goto 4bf
      // 0bc: aload 0
      // 0bd: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.statePolygon Lcom/bosch/ebike/diagnostic/bdp/ui/common/control/polygon/BdTilePolygon;
      // 0c0: getstatic com/bosch/ebike/diagnostic/base/ui/style/BdColor.RED_65 Lcom/bosch/ebike/diagnostic/base/ui/style/BdColor;
      // 0c3: invokevirtual com/bosch/ebike/diagnostic/base/ui/style/BdColor.get ()Ljavafx/scene/paint/Paint;
      // 0c6: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/common/control/polygon/BdTilePolygon.setFill (Ljavafx/scene/paint/Paint;)V
      // 0c9: aload 0
      // 0ca: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.icoState Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView;
      // 0cd: aload 0
      // 0ce: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.stateToIcon Ljava/util/Map;
      // 0d1: getstatic com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentRuntimeState.RECALLED Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentRuntimeState;
      // 0d4: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 0d9: checkcast com/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon
      // 0dc: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView.setIcon (Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon;)V
      // 0df: aload 0
      // 0e0: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.icoState Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView;
      // 0e3: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView.getStyleClass ()Ljavafx/collections/ObservableList;
      // 0e6: bipush 2
      // 0e7: anewarray 687
      // 0ea: dup
      // 0eb: bipush 0
      // 0ec: ldc "bd-font-size--24"
      // 0ee: aastore
      // 0ef: dup
      // 0f0: bipush 1
      // 0f1: ldc "bd-fill--white"
      // 0f3: aastore
      // 0f4: invokeinterface javafx/collections/ObservableList.setAll ([Ljava/lang/Object;)Z 2
      // 0f9: pop
      // 0fa: aload 0
      // 0fb: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.txtState Lcom/bosch/ebike/diagnostic/base/ui/control/BdText;
      // 0fe: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/BdText.getStyleClass ()Ljavafx/collections/ObservableList;
      // 101: bipush 2
      // 102: anewarray 687
      // 105: dup
      // 106: bipush 0
      // 107: ldc "bd-font-size--16"
      // 109: aastore
      // 10a: dup
      // 10b: bipush 1
      // 10c: ldc "bd-fill--white"
      // 10e: aastore
      // 10f: invokeinterface javafx/collections/ObservableList.setAll ([Ljava/lang/Object;)Z 2
      // 114: pop
      // 115: goto 4bf
      // 118: aload 0
      // 119: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.statePolygon Lcom/bosch/ebike/diagnostic/bdp/ui/common/control/polygon/BdTilePolygon;
      // 11c: getstatic com/bosch/ebike/diagnostic/base/ui/style/BdColor.RED_65 Lcom/bosch/ebike/diagnostic/base/ui/style/BdColor;
      // 11f: invokevirtual com/bosch/ebike/diagnostic/base/ui/style/BdColor.get ()Ljavafx/scene/paint/Paint;
      // 122: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/common/control/polygon/BdTilePolygon.setFill (Ljavafx/scene/paint/Paint;)V
      // 125: aload 0
      // 126: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.icoState Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView;
      // 129: aload 0
      // 12a: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.stateToIcon Ljava/util/Map;
      // 12d: getstatic com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentRuntimeState.DEACTIVATED Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentRuntimeState;
      // 130: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 135: checkcast com/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon
      // 138: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView.setIcon (Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon;)V
      // 13b: aload 0
      // 13c: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.icoState Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView;
      // 13f: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView.getStyleClass ()Ljavafx/collections/ObservableList;
      // 142: bipush 2
      // 143: anewarray 687
      // 146: dup
      // 147: bipush 0
      // 148: ldc "bd-font-size--24"
      // 14a: aastore
      // 14b: dup
      // 14c: bipush 1
      // 14d: ldc "bd-fill--white"
      // 14f: aastore
      // 150: invokeinterface javafx/collections/ObservableList.setAll ([Ljava/lang/Object;)Z 2
      // 155: pop
      // 156: aload 0
      // 157: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.txtState Lcom/bosch/ebike/diagnostic/base/ui/control/BdText;
      // 15a: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/BdText.getStyleClass ()Ljavafx/collections/ObservableList;
      // 15d: bipush 2
      // 15e: anewarray 687
      // 161: dup
      // 162: bipush 0
      // 163: ldc "bd-font-size--16"
      // 165: aastore
      // 166: dup
      // 167: bipush 1
      // 168: ldc "bd-fill--white"
      // 16a: aastore
      // 16b: invokeinterface javafx/collections/ObservableList.setAll ([Ljava/lang/Object;)Z 2
      // 170: pop
      // 171: goto 4bf
      // 174: aload 0
      // 175: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.statePolygon Lcom/bosch/ebike/diagnostic/bdp/ui/common/control/polygon/BdTilePolygon;
      // 178: getstatic com/bosch/ebike/diagnostic/base/ui/style/BdColor.RED_65 Lcom/bosch/ebike/diagnostic/base/ui/style/BdColor;
      // 17b: invokevirtual com/bosch/ebike/diagnostic/base/ui/style/BdColor.get ()Ljavafx/scene/paint/Paint;
      // 17e: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/common/control/polygon/BdTilePolygon.setFill (Ljavafx/scene/paint/Paint;)V
      // 181: aload 0
      // 182: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.icoState Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView;
      // 185: aload 0
      // 186: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.stateToIcon Ljava/util/Map;
      // 189: getstatic com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentRuntimeState.ID_CONFLICT Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentRuntimeState;
      // 18c: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 191: checkcast com/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon
      // 194: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView.setIcon (Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon;)V
      // 197: aload 0
      // 198: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.icoState Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView;
      // 19b: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView.getStyleClass ()Ljavafx/collections/ObservableList;
      // 19e: bipush 2
      // 19f: anewarray 687
      // 1a2: dup
      // 1a3: bipush 0
      // 1a4: ldc "bd-font-size--24"
      // 1a6: aastore
      // 1a7: dup
      // 1a8: bipush 1
      // 1a9: ldc "bd-fill--white"
      // 1ab: aastore
      // 1ac: invokeinterface javafx/collections/ObservableList.setAll ([Ljava/lang/Object;)Z 2
      // 1b1: pop
      // 1b2: aload 0
      // 1b3: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.txtState Lcom/bosch/ebike/diagnostic/base/ui/control/BdText;
      // 1b6: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/BdText.getStyleClass ()Ljavafx/collections/ObservableList;
      // 1b9: bipush 2
      // 1ba: anewarray 687
      // 1bd: dup
      // 1be: bipush 0
      // 1bf: ldc "bd-font-size--16"
      // 1c1: aastore
      // 1c2: dup
      // 1c3: bipush 1
      // 1c4: ldc "bd-fill--white"
      // 1c6: aastore
      // 1c7: invokeinterface javafx/collections/ObservableList.setAll ([Ljava/lang/Object;)Z 2
      // 1cc: pop
      // 1cd: goto 4bf
      // 1d0: aload 0
      // 1d1: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.statePolygon Lcom/bosch/ebike/diagnostic/bdp/ui/common/control/polygon/BdTilePolygon;
      // 1d4: getstatic com/bosch/ebike/diagnostic/base/ui/style/BdColor.WARNING Lcom/bosch/ebike/diagnostic/base/ui/style/BdColor;
      // 1d7: invokevirtual com/bosch/ebike/diagnostic/base/ui/style/BdColor.get ()Ljavafx/scene/paint/Paint;
      // 1da: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/common/control/polygon/BdTilePolygon.setFill (Ljavafx/scene/paint/Paint;)V
      // 1dd: aload 0
      // 1de: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.icoState Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView;
      // 1e1: aload 0
      // 1e2: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.stateToIcon Ljava/util/Map;
      // 1e5: getstatic com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentRuntimeState.UNPROGRAMMED Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentRuntimeState;
      // 1e8: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 1ed: checkcast com/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon
      // 1f0: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView.setIcon (Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon;)V
      // 1f3: aload 0
      // 1f4: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.icoState Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView;
      // 1f7: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView.getStyleClass ()Ljavafx/collections/ObservableList;
      // 1fa: bipush 2
      // 1fb: anewarray 687
      // 1fe: dup
      // 1ff: bipush 0
      // 200: ldc "bd-font-size--24"
      // 202: aastore
      // 203: dup
      // 204: bipush 1
      // 205: ldc "bd-fill--black"
      // 207: aastore
      // 208: invokeinterface javafx/collections/ObservableList.setAll ([Ljava/lang/Object;)Z 2
      // 20d: pop
      // 20e: aload 0
      // 20f: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.txtState Lcom/bosch/ebike/diagnostic/base/ui/control/BdText;
      // 212: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/BdText.getStyleClass ()Ljavafx/collections/ObservableList;
      // 215: bipush 2
      // 216: anewarray 687
      // 219: dup
      // 21a: bipush 0
      // 21b: ldc "bd-font-size--16"
      // 21d: aastore
      // 21e: dup
      // 21f: bipush 1
      // 220: ldc "bd-fill--black"
      // 222: aastore
      // 223: invokeinterface javafx/collections/ObservableList.setAll ([Ljava/lang/Object;)Z 2
      // 228: pop
      // 229: goto 4bf
      // 22c: aload 0
      // 22d: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.statePolygon Lcom/bosch/ebike/diagnostic/bdp/ui/common/control/polygon/BdTilePolygon;
      // 230: getstatic com/bosch/ebike/diagnostic/base/ui/style/BdColor.WARNING Lcom/bosch/ebike/diagnostic/base/ui/style/BdColor;
      // 233: invokevirtual com/bosch/ebike/diagnostic/base/ui/style/BdColor.get ()Ljavafx/scene/paint/Paint;
      // 236: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/common/control/polygon/BdTilePolygon.setFill (Ljavafx/scene/paint/Paint;)V
      // 239: aload 0
      // 23a: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.icoState Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView;
      // 23d: aload 0
      // 23e: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.stateToIcon Ljava/util/Map;
      // 241: getstatic com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentRuntimeState.NOT_CONFIGURED Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentRuntimeState;
      // 244: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 249: checkcast com/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon
      // 24c: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView.setIcon (Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon;)V
      // 24f: aload 0
      // 250: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.icoState Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView;
      // 253: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView.getStyleClass ()Ljavafx/collections/ObservableList;
      // 256: bipush 2
      // 257: anewarray 687
      // 25a: dup
      // 25b: bipush 0
      // 25c: ldc "bd-font-size--24"
      // 25e: aastore
      // 25f: dup
      // 260: bipush 1
      // 261: ldc "bd-fill--black"
      // 263: aastore
      // 264: invokeinterface javafx/collections/ObservableList.setAll ([Ljava/lang/Object;)Z 2
      // 269: pop
      // 26a: aload 0
      // 26b: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.txtState Lcom/bosch/ebike/diagnostic/base/ui/control/BdText;
      // 26e: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/BdText.getStyleClass ()Ljavafx/collections/ObservableList;
      // 271: bipush 2
      // 272: anewarray 687
      // 275: dup
      // 276: bipush 0
      // 277: ldc "bd-font-size--16"
      // 279: aastore
      // 27a: dup
      // 27b: bipush 1
      // 27c: ldc "bd-fill--black"
      // 27e: aastore
      // 27f: invokeinterface javafx/collections/ObservableList.setAll ([Ljava/lang/Object;)Z 2
      // 284: pop
      // 285: goto 4bf
      // 288: aload 0
      // 289: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.statePolygon Lcom/bosch/ebike/diagnostic/bdp/ui/common/control/polygon/BdTilePolygon;
      // 28c: getstatic com/bosch/ebike/diagnostic/base/ui/style/BdColor.WARNING Lcom/bosch/ebike/diagnostic/base/ui/style/BdColor;
      // 28f: invokevirtual com/bosch/ebike/diagnostic/base/ui/style/BdColor.get ()Ljavafx/scene/paint/Paint;
      // 292: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/common/control/polygon/BdTilePolygon.setFill (Ljavafx/scene/paint/Paint;)V
      // 295: aload 0
      // 296: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.icoState Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView;
      // 299: aload 0
      // 29a: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.stateToIcon Ljava/util/Map;
      // 29d: getstatic com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentRuntimeState.SAMPLE_HW Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentRuntimeState;
      // 2a0: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 2a5: checkcast com/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon
      // 2a8: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView.setIcon (Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon;)V
      // 2ab: aload 0
      // 2ac: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.icoState Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView;
      // 2af: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView.getStyleClass ()Ljavafx/collections/ObservableList;
      // 2b2: bipush 2
      // 2b3: anewarray 687
      // 2b6: dup
      // 2b7: bipush 0
      // 2b8: ldc "bd-font-size--24"
      // 2ba: aastore
      // 2bb: dup
      // 2bc: bipush 1
      // 2bd: ldc "bd-fill--black"
      // 2bf: aastore
      // 2c0: invokeinterface javafx/collections/ObservableList.setAll ([Ljava/lang/Object;)Z 2
      // 2c5: pop
      // 2c6: aload 0
      // 2c7: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.txtState Lcom/bosch/ebike/diagnostic/base/ui/control/BdText;
      // 2ca: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/BdText.getStyleClass ()Ljavafx/collections/ObservableList;
      // 2cd: bipush 2
      // 2ce: anewarray 687
      // 2d1: dup
      // 2d2: bipush 0
      // 2d3: ldc "bd-font-size--16"
      // 2d5: aastore
      // 2d6: dup
      // 2d7: bipush 1
      // 2d8: ldc "bd-fill--black"
      // 2da: aastore
      // 2db: invokeinterface javafx/collections/ObservableList.setAll ([Ljava/lang/Object;)Z 2
      // 2e0: pop
      // 2e1: goto 4bf
      // 2e4: aload 0
      // 2e5: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.statePolygon Lcom/bosch/ebike/diagnostic/bdp/ui/common/control/polygon/BdTilePolygon;
      // 2e8: getstatic com/bosch/ebike/diagnostic/base/ui/style/BdColor.RED_65 Lcom/bosch/ebike/diagnostic/base/ui/style/BdColor;
      // 2eb: invokevirtual com/bosch/ebike/diagnostic/base/ui/style/BdColor.get ()Ljavafx/scene/paint/Paint;
      // 2ee: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/common/control/polygon/BdTilePolygon.setFill (Ljavafx/scene/paint/Paint;)V
      // 2f1: aload 0
      // 2f2: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.icoState Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView;
      // 2f5: aload 0
      // 2f6: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.stateToIcon Ljava/util/Map;
      // 2f9: getstatic com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentRuntimeState.LOCKED Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentRuntimeState;
      // 2fc: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 301: checkcast com/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon
      // 304: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView.setIcon (Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon;)V
      // 307: aload 0
      // 308: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.icoState Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView;
      // 30b: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView.getStyleClass ()Ljavafx/collections/ObservableList;
      // 30e: bipush 2
      // 30f: anewarray 687
      // 312: dup
      // 313: bipush 0
      // 314: ldc "bd-font-size--24"
      // 316: aastore
      // 317: dup
      // 318: bipush 1
      // 319: ldc "bd-fill--white"
      // 31b: aastore
      // 31c: invokeinterface javafx/collections/ObservableList.setAll ([Ljava/lang/Object;)Z 2
      // 321: pop
      // 322: aload 0
      // 323: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.txtState Lcom/bosch/ebike/diagnostic/base/ui/control/BdText;
      // 326: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/BdText.getStyleClass ()Ljavafx/collections/ObservableList;
      // 329: bipush 2
      // 32a: anewarray 687
      // 32d: dup
      // 32e: bipush 0
      // 32f: ldc "bd-font-size--16"
      // 331: aastore
      // 332: dup
      // 333: bipush 1
      // 334: ldc "bd-fill--white"
      // 336: aastore
      // 337: invokeinterface javafx/collections/ObservableList.setAll ([Ljava/lang/Object;)Z 2
      // 33c: pop
      // 33d: goto 4bf
      // 340: aload 0
      // 341: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.statePolygon Lcom/bosch/ebike/diagnostic/bdp/ui/common/control/polygon/BdTilePolygon;
      // 344: getstatic com/bosch/ebike/diagnostic/base/ui/style/BdColor.WARNING Lcom/bosch/ebike/diagnostic/base/ui/style/BdColor;
      // 347: invokevirtual com/bosch/ebike/diagnostic/base/ui/style/BdColor.get ()Ljavafx/scene/paint/Paint;
      // 34a: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/common/control/polygon/BdTilePolygon.setFill (Ljavafx/scene/paint/Paint;)V
      // 34d: aload 0
      // 34e: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.icoState Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView;
      // 351: aload 0
      // 352: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.stateToIcon Ljava/util/Map;
      // 355: getstatic com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentRuntimeState.MANIPULATED Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentRuntimeState;
      // 358: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 35d: checkcast com/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon
      // 360: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView.setIcon (Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon;)V
      // 363: aload 0
      // 364: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.icoState Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView;
      // 367: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView.getStyleClass ()Ljavafx/collections/ObservableList;
      // 36a: bipush 2
      // 36b: anewarray 687
      // 36e: dup
      // 36f: bipush 0
      // 370: ldc "bd-font-size--24"
      // 372: aastore
      // 373: dup
      // 374: bipush 1
      // 375: ldc "bd-fill--black"
      // 377: aastore
      // 378: invokeinterface javafx/collections/ObservableList.setAll ([Ljava/lang/Object;)Z 2
      // 37d: pop
      // 37e: aload 0
      // 37f: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.txtState Lcom/bosch/ebike/diagnostic/base/ui/control/BdText;
      // 382: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/BdText.getStyleClass ()Ljavafx/collections/ObservableList;
      // 385: bipush 2
      // 386: anewarray 687
      // 389: dup
      // 38a: bipush 0
      // 38b: ldc "bd-font-size--16"
      // 38d: aastore
      // 38e: dup
      // 38f: bipush 1
      // 390: ldc "bd-fill--black"
      // 392: aastore
      // 393: invokeinterface javafx/collections/ObservableList.setAll ([Ljava/lang/Object;)Z 2
      // 398: pop
      // 399: goto 4bf
      // 39c: aload 0
      // 39d: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.statePolygon Lcom/bosch/ebike/diagnostic/bdp/ui/common/control/polygon/BdTilePolygon;
      // 3a0: getstatic com/bosch/ebike/diagnostic/base/ui/style/BdColor.INACTIVE Lcom/bosch/ebike/diagnostic/base/ui/style/BdColor;
      // 3a3: invokevirtual com/bosch/ebike/diagnostic/base/ui/style/BdColor.get ()Ljavafx/scene/paint/Paint;
      // 3a6: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/common/control/polygon/BdTilePolygon.setFill (Ljavafx/scene/paint/Paint;)V
      // 3a9: aload 0
      // 3aa: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.icoState Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView;
      // 3ad: aload 0
      // 3ae: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.stateToIcon Ljava/util/Map;
      // 3b1: getstatic com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentRuntimeState.MISSING Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentRuntimeState;
      // 3b4: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 3b9: checkcast com/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon
      // 3bc: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView.setIcon (Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon;)V
      // 3bf: aload 0
      // 3c0: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.icoState Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView;
      // 3c3: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView.getStyleClass ()Ljavafx/collections/ObservableList;
      // 3c6: bipush 2
      // 3c7: anewarray 687
      // 3ca: dup
      // 3cb: bipush 0
      // 3cc: ldc "bd-font-size--24"
      // 3ce: aastore
      // 3cf: dup
      // 3d0: bipush 1
      // 3d1: ldc "bd-fill--white"
      // 3d3: aastore
      // 3d4: invokeinterface javafx/collections/ObservableList.setAll ([Ljava/lang/Object;)Z 2
      // 3d9: pop
      // 3da: aload 0
      // 3db: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.txtState Lcom/bosch/ebike/diagnostic/base/ui/control/BdText;
      // 3de: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/BdText.getStyleClass ()Ljavafx/collections/ObservableList;
      // 3e1: bipush 2
      // 3e2: anewarray 687
      // 3e5: dup
      // 3e6: bipush 0
      // 3e7: ldc "bd-font-size--16"
      // 3e9: aastore
      // 3ea: dup
      // 3eb: bipush 1
      // 3ec: ldc "bd-fill--white"
      // 3ee: aastore
      // 3ef: invokeinterface javafx/collections/ObservableList.setAll ([Ljava/lang/Object;)Z 2
      // 3f4: pop
      // 3f5: goto 4bf
      // 3f8: aload 0
      // 3f9: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.statePolygon Lcom/bosch/ebike/diagnostic/bdp/ui/common/control/polygon/BdTilePolygon;
      // 3fc: getstatic com/bosch/ebike/diagnostic/base/ui/style/BdColor.WARNING Lcom/bosch/ebike/diagnostic/base/ui/style/BdColor;
      // 3ff: invokevirtual com/bosch/ebike/diagnostic/base/ui/style/BdColor.get ()Ljavafx/scene/paint/Paint;
      // 402: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/common/control/polygon/BdTilePolygon.setFill (Ljavafx/scene/paint/Paint;)V
      // 405: aload 0
      // 406: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.icoState Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView;
      // 409: aload 0
      // 40a: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.stateToIcon Ljava/util/Map;
      // 40d: getstatic com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentRuntimeState.NOT_ACTIVATED Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentRuntimeState;
      // 410: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 415: checkcast com/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon
      // 418: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView.setIcon (Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon;)V
      // 41b: aload 0
      // 41c: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.icoState Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView;
      // 41f: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView.getStyleClass ()Ljavafx/collections/ObservableList;
      // 422: bipush 2
      // 423: anewarray 687
      // 426: dup
      // 427: bipush 0
      // 428: ldc "bd-font-size--24"
      // 42a: aastore
      // 42b: dup
      // 42c: bipush 1
      // 42d: ldc "bd-fill--black"
      // 42f: aastore
      // 430: invokeinterface javafx/collections/ObservableList.setAll ([Ljava/lang/Object;)Z 2
      // 435: pop
      // 436: aload 0
      // 437: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.txtState Lcom/bosch/ebike/diagnostic/base/ui/control/BdText;
      // 43a: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/BdText.getStyleClass ()Ljavafx/collections/ObservableList;
      // 43d: bipush 2
      // 43e: anewarray 687
      // 441: dup
      // 442: bipush 0
      // 443: ldc "bd-font-size--16"
      // 445: aastore
      // 446: dup
      // 447: bipush 1
      // 448: ldc "bd-fill--black"
      // 44a: aastore
      // 44b: invokeinterface javafx/collections/ObservableList.setAll ([Ljava/lang/Object;)Z 2
      // 450: pop
      // 451: goto 4bf
      // 454: aload 0
      // 455: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.statePolygon Lcom/bosch/ebike/diagnostic/bdp/ui/common/control/polygon/BdTilePolygon;
      // 458: getstatic com/bosch/ebike/diagnostic/base/ui/style/BdColor.WARNING Lcom/bosch/ebike/diagnostic/base/ui/style/BdColor;
      // 45b: invokevirtual com/bosch/ebike/diagnostic/base/ui/style/BdColor.get ()Ljavafx/scene/paint/Paint;
      // 45e: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/common/control/polygon/BdTilePolygon.setFill (Ljavafx/scene/paint/Paint;)V
      // 461: aload 0
      // 462: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.icoState Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView;
      // 465: aload 0
      // 466: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.stateToIcon Ljava/util/Map;
      // 469: getstatic com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentRuntimeState.FLIGHT_MODE Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentRuntimeState;
      // 46c: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 471: checkcast com/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon
      // 474: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView.setIcon (Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon;)V
      // 477: aload 0
      // 478: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.icoState Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView;
      // 47b: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView.getStyleClass ()Ljavafx/collections/ObservableList;
      // 47e: bipush 2
      // 47f: anewarray 687
      // 482: dup
      // 483: bipush 0
      // 484: ldc "bd-font-size--24"
      // 486: aastore
      // 487: dup
      // 488: bipush 1
      // 489: ldc "bd-fill--black"
      // 48b: aastore
      // 48c: invokeinterface javafx/collections/ObservableList.setAll ([Ljava/lang/Object;)Z 2
      // 491: pop
      // 492: aload 0
      // 493: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.txtState Lcom/bosch/ebike/diagnostic/base/ui/control/BdText;
      // 496: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/BdText.getStyleClass ()Ljavafx/collections/ObservableList;
      // 499: bipush 2
      // 49a: anewarray 687
      // 49d: dup
      // 49e: bipush 0
      // 49f: ldc "bd-font-size--16"
      // 4a1: aastore
      // 4a2: dup
      // 4a3: bipush 1
      // 4a4: ldc "bd-fill--black"
      // 4a6: aastore
      // 4a7: invokeinterface javafx/collections/ObservableList.setAll ([Ljava/lang/Object;)Z 2
      // 4ac: pop
      // 4ad: goto 4bf
      // 4b0: aload 0
      // 4b1: aload 1
      // 4b2: invokevirtual com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentRuntimeState.name ()Ljava/lang/String;
      // 4b5: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.unknownState (Ljava/lang/String;)V
      // 4b8: goto 4bf
      // 4bb: aload 0
      // 4bc: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.configureColorStateForNull ()V
      // 4bf: return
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
      // 006: getstatic com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View$1.$SwitchMap$com$bosch$ebike$diagnostic$base$domain$framework$bus$addresses$bike$components$ComponentTestState [I
      // 009: aload 2
      // 00a: invokevirtual com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentTestState.ordinal ()I
      // 00d: iaload
      // 00e: goto 012
      // 011: bipush -1
      // 012: tableswitch 308 -1 3 304 308 34 126 215
      // 034: aload 0
      // 035: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.statePolygon Lcom/bosch/ebike/diagnostic/bdp/ui/common/control/polygon/BdTilePolygon;
      // 038: getstatic com/bosch/ebike/diagnostic/base/ui/style/BdColor.TRANSPARENT Lcom/bosch/ebike/diagnostic/base/ui/style/BdColor;
      // 03b: invokevirtual com/bosch/ebike/diagnostic/base/ui/style/BdColor.get ()Ljavafx/scene/paint/Paint;
      // 03e: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/common/control/polygon/BdTilePolygon.setFill (Ljavafx/scene/paint/Paint;)V
      // 041: aload 0
      // 042: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.icoState Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView;
      // 045: aload 0
      // 046: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.stateToIcon Ljava/util/Map;
      // 049: getstatic com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentTestState.NOT_TESTED Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentTestState;
      // 04c: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 051: checkcast com/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon
      // 054: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView.setIcon (Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon;)V
      // 057: aload 0
      // 058: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.icoState Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView;
      // 05b: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView.getStyleClass ()Ljavafx/collections/ObservableList;
      // 05e: bipush 2
      // 05f: anewarray 687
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
      // 073: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.txtState Lcom/bosch/ebike/diagnostic/base/ui/control/BdText;
      // 076: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/BdText.getStyleClass ()Ljavafx/collections/ObservableList;
      // 079: bipush 2
      // 07a: anewarray 687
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
      // 08d: goto 146
      // 090: aload 0
      // 091: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.statePolygon Lcom/bosch/ebike/diagnostic/bdp/ui/common/control/polygon/BdTilePolygon;
      // 094: getstatic com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.FILL_COMPLETE Ljavafx/scene/paint/Paint;
      // 097: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/common/control/polygon/BdTilePolygon.setFill (Ljavafx/scene/paint/Paint;)V
      // 09a: aload 0
      // 09b: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.icoState Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView;
      // 09e: aload 0
      // 09f: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.stateToIcon Ljava/util/Map;
      // 0a2: getstatic com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentTestState.TESTS_COMPLETE Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentTestState;
      // 0a5: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 0aa: checkcast com/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon
      // 0ad: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView.setIcon (Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon;)V
      // 0b0: aload 0
      // 0b1: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.icoState Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView;
      // 0b4: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView.getStyleClass ()Ljavafx/collections/ObservableList;
      // 0b7: bipush 2
      // 0b8: anewarray 687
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
      // 0cc: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.txtState Lcom/bosch/ebike/diagnostic/base/ui/control/BdText;
      // 0cf: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/BdText.getStyleClass ()Ljavafx/collections/ObservableList;
      // 0d2: bipush 2
      // 0d3: anewarray 687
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
      // 0e6: goto 146
      // 0e9: aload 0
      // 0ea: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.statePolygon Lcom/bosch/ebike/diagnostic/bdp/ui/common/control/polygon/BdTilePolygon;
      // 0ed: getstatic com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.FILL_RUNNING Ljavafx/scene/paint/Paint;
      // 0f0: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/common/control/polygon/BdTilePolygon.setFill (Ljavafx/scene/paint/Paint;)V
      // 0f3: aload 0
      // 0f4: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.icoState Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView;
      // 0f7: aload 0
      // 0f8: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.stateToIcon Ljava/util/Map;
      // 0fb: getstatic com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentTestState.TEST_RUNNING Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentTestState;
      // 0fe: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 103: checkcast com/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon
      // 106: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView.setIcon (Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon;)V
      // 109: aload 0
      // 10a: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.icoState Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView;
      // 10d: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView.getStyleClass ()Ljavafx/collections/ObservableList;
      // 110: bipush 2
      // 111: anewarray 687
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
      // 125: getfield com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.txtState Lcom/bosch/ebike/diagnostic/base/ui/control/BdText;
      // 128: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/BdText.getStyleClass ()Ljavafx/collections/ObservableList;
      // 12b: bipush 2
      // 12c: anewarray 687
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
      // 13f: goto 146
      // 142: aload 0
      // 143: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/control/componenttile2/ComponentTile2View.configureColorStateForNull ()V
      // 146: return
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
