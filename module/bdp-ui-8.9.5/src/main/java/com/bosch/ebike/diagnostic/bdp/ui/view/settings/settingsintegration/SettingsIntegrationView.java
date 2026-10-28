package com.bosch.ebike.diagnostic.bdp.ui.view.settings.settingsintegration;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlLayout.Frequency;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonBase.ButtonType;
import com.bosch.ebike.diagnostic.base.ui.control.container.BdScrollPane;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.style.BdBackgroundType;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.actionbar.ActionBarControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.actionbar.ActionBarView;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModuleView;
import com.bosch.ebike.diagnostic.bdp.ui.view.settings.basesettings.BaseSettingsView;
import com.bosch.ebike.diagnostic.bdp.ui.view.settings.basesettings.BaseSettingsViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.settings.configdatabasesettings.ConfigDatabaseSettingsView;
import com.bosch.ebike.diagnostic.bdp.ui.view.settings.configdatabasesettings.ConfigDatabaseSettingsViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.settings.dealersettings.DealerSettingsView;
import com.bosch.ebike.diagnostic.bdp.ui.view.settings.dealersettings.DealerSettingsViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.settings.productionsettings.ProductionSettingsView;
import com.bosch.ebike.diagnostic.bdp.ui.view.settings.productionsettings.ProductionSettingsViewModel;
import com.google.inject.Inject;
import de.saxsys.mvvmfx.FluentViewLoader;
import de.saxsys.mvvmfx.ViewTuple;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.fxml.FXML;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class SettingsIntegrationView extends BdModuleView<SettingsIntegrationViewModel> {
   public static final String SETTINGS_INTEGRATION_PANE = "settingsIntegrationPane";
   public static final String SETTINGS_SCROLL_PANE = "settingsScrollPane";
   public static final String LST_ALL_SETTINGS = "lstAllSettings";
   public static final String SETTINGS = "txtSettings";
   public static final String BTN_SAVE = "btnSave";
   public static final String BTN_CANCEL = "btnCancel";
   public static final String BTN_CLOSE = "btnClose";
   @FXML
   VBox buttonPaneVBox;
   @FXML
   HBox settingsIntegrationPane;
   @FXML
   BdScrollPane settingsScrollPane;
   @FXML
   VBox lstAllSettings;
   @FXML
   BdText txtSettings;
   BdButton btnSave;
   BdButton btnCancel;
   BdButton btnClose;
   StringProperty settingsSaveButtonDeactivationText = new SimpleStringProperty();
   @Inject
   private BdFluentViewLoader bdFxmlViewLoader;

   @Override
   protected void doInitialize() {
      this.initializeBaseSettingsPanel();
      this.initializeDealerSettingsPanel();
      this.initializeProductionSettingsPanel();
      this.initializeConfigDatabaseSettingsPanel();
      this.initializeButtons();
      this.initializeActionBar();
      this.txtSettings.textProperty().bind(this.viewModel.settings());
      this.viewModel.onCancel();
      this.settingsIntegrationPane.sceneProperty().addListener((sp, os, ns) -> {
         if (ns != null) {
            ns.windowProperty().addListener((wp, ov, nv) -> {
               if (nv != null) {
                  nv.setOnShowing(e -> this.viewModel.onCancel());
               }
            });
         }
      });
      this.viewModel.getOnLoadActions().add(() -> this.settingsScrollPane.setVvalue(0.0));
      this.settingsScrollPane.addPostLayoutAction(() -> this.settingsScrollPane.setVvalue(0.0), Frequency.ONCE);
   }

   protected void initializeButtons() {
      this.btnSave = new BdButton();
      this.btnSave.setId("btnSave");
      this.btnSave.labelTextProperty().bind(this.viewModel.saveText());
      this.btnSave.typeProperty().set(ButtonType.TERTIARY);
      this.btnSave.disableProperty().bind(this.viewModel.saveIsEnabledProperty().not());
      this.btnSave.deactivationTextProperty().bind(this.settingsSaveButtonDeactivationText);
      this.btnSave.setIcon(BdIcon.SAVE);
      this.btnSave.setOnAction(e -> {
         this.viewModel.onSave();
         this.viewModel.runCloseAction();
      });
      this.btnCancel = new BdButton();
      this.btnCancel.setId("btnCancel");
      this.btnCancel.labelTextProperty().bind(this.viewModel.cancelText());
      this.btnCancel.typeProperty().set(ButtonType.TERTIARY);
      this.btnCancel.setIcon(BdIcon.ABORT_FRAME);
      this.btnCancel.setOnAction(e -> {
         this.viewModel.onCancel();
         this.viewModel.runCloseAction();
      });
      this.btnClose = new BdButton();
      this.btnClose.setId("btnClose");
      this.btnClose.typeProperty().set(ButtonType.TERTIARY);
      this.btnClose.backgroundTypeProperty().set(BdBackgroundType.SECONDARY);
      this.btnClose.iconProperty().set(BdIcon.CLOSE);
      this.btnClose.setOnMouseClicked(e -> {
         this.viewModel.cancelText();
         this.viewModel.runCloseAction();
      });
   }

   private void initializeActionBar() {
      ViewTuple<ActionBarView, ActionBarControl> actionBarViewTuple = this.bdFxmlViewLoader.load(ActionBarView.class, this.viewModel.getActionBarControl());
      actionBarViewTuple.getViewModel().addAllCollapsibleChildren(this.btnSave, this.btnCancel);
      actionBarViewTuple.getViewModel().setServiceIntervalManagedAndVisible(false);
      this.buttonPaneVBox.getChildren().addAll(this.btnClose, actionBarViewTuple.getView());
   }

   void initializeBaseSettingsPanel() {
      ViewTuple<BaseSettingsView, BaseSettingsViewModel> subSettings = FluentViewLoader.<BaseSettingsView, BaseSettingsViewModel>fxmlView(
            BaseSettingsView.class
         )
         .load();
      this.lstAllSettings.getChildren().add(subSettings.getView());
      this.viewModel.addSubSettings(subSettings.getViewModel());
   }

   void initializeDealerSettingsPanel() {
      ViewTuple<DealerSettingsView, DealerSettingsViewModel> subSettings = FluentViewLoader.<DealerSettingsView, DealerSettingsViewModel>fxmlView(
            DealerSettingsView.class
         )
         .load();
      this.lstAllSettings.getChildren().add(subSettings.getView());
      this.viewModel.addSubSettings(subSettings.getViewModel());
      this.settingsSaveButtonDeactivationText.bind(subSettings.getViewModel().settingsSaveButtonDeactivationText());
   }

   void initializeProductionSettingsPanel() {
      ViewTuple<ProductionSettingsView, ProductionSettingsViewModel> subSettings = FluentViewLoader.<ProductionSettingsView, ProductionSettingsViewModel>fxmlView(
            ProductionSettingsView.class
         )
         .load();
      this.lstAllSettings.getChildren().add(subSettings.getView());
      this.viewModel.addSubSettings(subSettings.getViewModel());
   }

   private void initializeConfigDatabaseSettingsPanel() {
      ViewTuple<ConfigDatabaseSettingsView, ConfigDatabaseSettingsViewModel> subSettings = FluentViewLoader.<ConfigDatabaseSettingsView, ConfigDatabaseSettingsViewModel>fxmlView(
            ConfigDatabaseSettingsView.class
         )
         .load();
      this.lstAllSettings.getChildren().add(subSettings.getView());
      this.viewModel.addSubSettings(subSettings.getViewModel());
   }
}
