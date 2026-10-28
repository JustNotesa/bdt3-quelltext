package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.remotesupportmode;

import com.bosch.ebike.bes3.messagebus.StartAssistModePositionEnumType.StartAssistModePositionEnum;
import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.checkbox.BdCheckbox;
import com.bosch.ebike.diagnostic.base.ui.control.checkbox.BdCheckboxProperty;
import com.bosch.ebike.diagnostic.base.ui.control.container.BdFlowPane;
import com.bosch.ebike.diagnostic.base.ui.control.dropdown.BdDropDown;
import com.bosch.ebike.diagnostic.base.ui.style.BdBackgroundType;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.google.inject.Inject;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.layout.HBox;

public class RemoteSupportModeTileView extends BdView<RemoteSupportModeTileViewModel> {
   public static final String REMOTE_SUPPORT_MODE_TILE_VIEW = "remoteSupportModeTileView";
   public static final String TXT_TITLE = "txtTitle";
   public static final String PNL_REMOTE_SUPPORT_MODES = "pnlRemoteSupportModes";
   public static final String DRP_START_UP_ASSIST_MODE = "drpStartupAssistMode";
   public static final String START_UP_ASSIST_MODE = "startupAssistMode";
   public static final String TXT_ONE_TO_FOUR_MODE = "txtOneToFourMode";
   public static final String LANGUAGE_WRAPPER = "languageWrapper";
   @FXML
   private BdLabel txtTitle;
   @FXML
   private BdFlowPane pnlRemoteSupportModes;
   @FXML
   public BdDropDown<StartAssistModePositionEnum> drpStartupAssistMode;
   @FXML
   private HBox startupAssistMode;
   @FXML
   protected BdLabel txtOneToFourMode;
   @Inject
   private LanguageWrapper languageWrapper;
   private final Map<BdCheckboxProperty, Node> supportModesMap = Collections.synchronizedMap(new HashMap<>());

   @Override
   protected void doInitialize() {
      this.bindTexts();
      this.initContainer();
      this.bindSupportModes();
      this.bindSupportModeDropdown();
   }

   private void bindSupportModes() {
      this.bindSupportModes(this.viewModel.getAssistModes());
   }

   private void bindSupportModes(ObservableList<BdCheckboxProperty> supportModesList) {
      supportModesList.addListener((ListChangeListener<BdCheckboxProperty>)change -> {
         while (change.next()) {
            change.getAddedSubList().forEach(property -> {
               BdCheckbox node = new BdCheckbox();
               node.setBackgroundType(BdBackgroundType.SECONDARY);
               node.setMinWidth(50.0);
               property.assign(node);
               this.pnlRemoteSupportModes.getChildren().add(node);
               this.supportModesMap.put(property, node);
            });
            change.getRemoved().forEach(property -> {
               Node node = this.supportModesMap.get(property);
               this.pnlRemoteSupportModes.getChildren().remove(node);
               this.supportModesMap.remove(property);
            });
         }
      });
   }

   private void bindSupportModeDropdown() {
      this.viewModel.getStartupAssistMode().assign(this.drpStartupAssistMode);
   }

   private void bindTexts() {
      this.txtTitle.textProperty().bind(this.viewModel.textProperties().heading());
      this.viewModel.getOneToFourLabel().assign(this.txtOneToFourMode);
      this.drpStartupAssistMode.labelTextProperty().bind(this.viewModel.textProperties().startupAssistModeLabel());
   }

   private void initContainer() {
      this.pnlRemoteSupportModes.setMaxColumns(2);
   }
}
