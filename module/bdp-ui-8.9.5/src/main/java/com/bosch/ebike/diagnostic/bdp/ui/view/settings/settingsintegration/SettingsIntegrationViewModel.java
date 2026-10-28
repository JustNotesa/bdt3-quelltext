package com.bosch.ebike.diagnostic.bdp.ui.view.settings.settingsintegration;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.CurrentRole;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModuleViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.ModuleId;
import com.bosch.ebike.diagnostic.bdp.ui.view.settings.SettingsViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.settings.SubSettingsViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.settings.configdatabasesettings.ConfigDatabaseSettingsViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.settings.dealersettings.DealerSettingsViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.settings.productionsettings.ProductionSettingsViewModel;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import de.saxsys.mvvmfx.utils.commands.Action;
import de.saxsys.mvvmfx.utils.commands.Command;
import de.saxsys.mvvmfx.utils.commands.DelegateCommand;
import java.util.HashSet;
import java.util.Set;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javax.inject.Inject;

public class SettingsIntegrationViewModel extends BdModuleViewModel implements SettingsViewModel {
   protected final Set<SubSettingsViewModel> subSettings = new HashSet<>();
   private final BdPropertiesFactory propertiesFactory;
   private SettingsIntegrationTexts textProperties;
   private final ObjectProperty<Command> closeIconAction = new SimpleObjectProperty<>();
   private final BooleanProperty saveIsEnabledProperty = new SimpleBooleanProperty(true);
   private final SettingsIntegrationModel model;

   @Inject
   private SettingsIntegrationViewModel(Bus bus, BdPropertiesFactory propertiesFactory, UIExecutor uiExecutor, SettingsIntegrationModel model) {
      super(bus, uiExecutor, ModuleId.SETTINGS);
      this.propertiesFactory = propertiesFactory;
      this.model = model;
   }

   @Override
   public void init() {
      this.textProperties = this.propertiesFactory.createTextProperties(SettingsIntegrationTexts.class);
      ListenerHandle.<Boolean>createReadableFor(this.model.getMayUseSettings(), mayUseSettings -> {
         if (!mayUseSettings) {
            this.runCloseAction();
         }
      }).subscribe();
      ListenerHandle.<Boolean>createReadableFor(this.model.isInWorkerMode(), isInWorkerMode -> {
         if (isInWorkerMode) {
            this.runCloseAction();
         }
      }).subscribe();
   }

   @Override
   public void load() {
      super.load();
      this.model.startSubscriptions();
      this.subSettings.forEach(SettingsViewModel::load);
      this.updateVisibilityDependingOnRole();
   }

   @Override
   public void unload() {
      super.unload();
      this.subSettings.forEach(SettingsViewModel::unload);
      this.model.stopSubscriptions();
   }

   protected void updateVisibilityDependingOnRole() {
      this.getParticipant().subscribeToDataPointAndRead(CurrentRole.INSTANCE, role -> {
         this.subSettings.forEach(it -> it.setVisible(true));
         if (role == null) {
            this.updateVisibilityOnUndefinedRole();
         } else {
            switch (role) {
               case OEM_OFFLINE:
               case OEM:
               case SP:
                  this.subSettings.forEach(it -> {
                     if (it instanceof DealerSettingsViewModel) {
                        it.setVisible(false);
                     }
                  });
                  break;
               case IBD_OFFLINE:
               case IBD:
                  this.subSettings.forEach(it -> {
                     if (it instanceof ProductionSettingsViewModel || it instanceof ConfigDatabaseSettingsViewModel) {
                        it.setVisible(false);
                     }
                  });
                  break;
               case UNKNOWN:
                  this.updateVisibilityOnUndefinedRole();
            }
         }
      });
   }

   private void updateVisibilityOnUndefinedRole() {
      this.subSettings.forEach(it -> {
         if (it instanceof ProductionSettingsViewModel || it instanceof DealerSettingsViewModel || it instanceof ConfigDatabaseSettingsViewModel) {
            it.setVisible(false);
         }
      });
   }

   public StringBinding settings() {
      return this.textProperties.settings();
   }

   public StringBinding saveText() {
      return this.textProperties.save();
   }

   public StringBinding cancelText() {
      return this.textProperties.cancel();
   }

   public void setCloseIconAction(Action performAction) {
      this.closeIconAction.setValue(new DelegateCommand(() -> performAction));
   }

   public BooleanProperty saveIsEnabledProperty() {
      return this.saveIsEnabledProperty;
   }

   public ObjectProperty<Command> closeIconAction() {
      return this.closeIconAction;
   }

   public void addSubSettings(SubSettingsViewModel subSettingsViewModel) {
      subSettingsViewModel.hasInvalidValuesProperty().addListener((obs, oldVal, hasError) -> this.recomputeSaveButtonState());
      this.subSettings.add(subSettingsViewModel);
      this.recomputeSaveButtonState();
   }

   private void recomputeSaveButtonState() {
      boolean invalidSettingExists = this.subSettings.stream().anyMatch(sub -> sub.hasInvalidValuesProperty().getValue());
      this.saveIsEnabledProperty.setValue(!invalidSettingExists);
   }

   @Override
   public void onSave() {
      this.subSettings.forEach(SettingsViewModel::onSave);
   }

   @Override
   public void onCancel() {
      this.subSettings.forEach(SettingsViewModel::onCancel);
   }

   @Override
   public void onClose() {
      this.subSettings.forEach(SettingsViewModel::onClose);
   }

   public void runCloseAction() {
      if (this.closeIconAction().get() != null) {
         this.closeIconAction().get().execute();
         this.onClose();
      }
   }
}
