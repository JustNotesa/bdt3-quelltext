package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.ebikesupportmode;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdswitch.BdSwitch;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.checkbox.BdCheckbox;
import com.bosch.ebike.diagnostic.base.ui.control.checkbox.BdCheckboxProperty;
import com.bosch.ebike.diagnostic.base.ui.control.container.BdFlowPane;
import java.util.HashMap;
import java.util.Map;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.Node;

public class DriveUnitSupportModeTileView extends BdView<DriveUnitSupportModeTileViewModel> {
   public static final String DRIVE_UNIT_SUPPORT_MODE_VIEW = "driveUnitSupportModeTileView";
   public static final String SW_LOCK_MODE_ENABLE = "swLockModeEnable";
   public static final String TXT_TITLE = "txtTitle";
   public static final String TXT_LOCK_MODE_ENABLE = "txtLockModeEnable";
   public static final String TXT_SUPPORT_MODE_CHOICE = "txtSupportModeChoice";
   public static final String TXT_NO_CHANGE_MODE = "txtNoChangeMode";
   public static final String BD_FLOW_PANEL_CONTAINER = "bdFlowPaneContainer";
   @FXML
   public BdSwitch swLockModeEnable;
   @FXML
   private BdText txtTitle;
   @FXML
   private BdText txtLockModeEnable;
   @FXML
   private BdText txtSupportModeChoice;
   @FXML
   private BdLabel txtNoChangeMode;
   @FXML
   private BdFlowPane bdFlowPaneContainer;
   private final Map<BdCheckboxProperty, Node> supportModesMap = new HashMap<>();

   @Override
   protected void doInitialize() {
      this.bindCheckboxTextProperties();
      this.setBdFlowPaneContainer();
      this.bindSupportModes();
   }

   private void bindSupportModes() {
      this.viewModel.getLockSupportModes().assign(this.swLockModeEnable);
      this.bindSupportModes(this.viewModel.assistModes());
   }

   private void bindSupportModes(ObservableList<AssistModeCheckboxProperty> supportModesList) {
      supportModesList.addListener((ListChangeListener<AssistModeCheckboxProperty>)change -> {
         while (change.next()) {
            change.getAddedSubList().forEach(property -> {
               BdCheckbox node = new BdCheckbox();
               property.assign(node);
               this.bdFlowPaneContainer.getChildren().add(node);
               this.supportModesMap.put(property, node);
            });
            change.getRemoved().forEach(property -> {
               Node node = this.supportModesMap.get(property);
               this.bdFlowPaneContainer.getChildren().remove(node);
               this.supportModesMap.remove(property);
            });
         }
      });
   }

   private void setBdFlowPaneContainer() {
      this.bdFlowPaneContainer.setMaxColumns(3);
   }

   private void bindCheckboxTextProperties() {
      this.txtTitle.textProperty().bind(this.viewModel.textProperties().heading());
      this.txtLockModeEnable.textProperty().bind(this.viewModel.textProperties().lockMode());
      this.txtSupportModeChoice.textProperty().bind(this.viewModel.textProperties().supportModeChoice());
      this.txtNoChangeMode.textProperty().bind(this.viewModel.textProperties().noChangeModi());
   }
}
