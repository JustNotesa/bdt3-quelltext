package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.overview;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.ProductionContainerData;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationDetails;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationEditInitialAction;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser.ConfigurationEditResult;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.overview.tileoverview.TileOverviewViewModel;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.Optional;
import java.util.function.Consumer;
import javax.annotation.Nullable;

public class ConfigurationOverviewPopup extends BdViewPopup<ConfigurationOverviewView, ConfigurationOverviewViewModel, ConfigurationEditResult> {
   private static final PopupPriority popupPriority = PopupPriority.CONFIGURATION_OVERVIEW;
   protected BdPopupProvider popupProvider;

   @Inject
   public ConfigurationOverviewPopup(
      @Assisted Consumer<ConfigurationEditResult> listener,
      @Assisted ConfigurationDetails configToEdit,
      @Assisted Optional<ProductionContainerData> accompaningContainer,
      @Assisted ConfigurationEditInitialAction initialAction,
      @Assisted @Nullable LimitedViewInfo limitedViewInfo,
      BdFluentViewLoader viewLoader,
      BdPopupProvider popupProvider
   ) {
      super(listener, popupPriority.getContext(), popupPriority.getPriority(), viewLoader);
      this.popupProvider = popupProvider;
      ConfigurationOverviewViewModel vm = this.getViewModel();
      TileOverviewViewModel tvm = vm.getTileViewModel();
      if (configToEdit.getParent() != null && accompaningContainer.isPresent()) {
         tvm.setProductionContainer(accompaningContainer.get());
      }

      tvm.setItemNumbers(configToEdit.getItemNumbers());
      tvm.setConfigurationDetails(configToEdit);
      if (limitedViewInfo != null) {
         tvm.setLimitedViewActive(limitedViewInfo);
      }

      tvm.initTileHolder();
      switch (initialAction) {
         case NEW_CONFIG:
            tvm.newConfigurationProperty().setValue(true);
            if (tvm.isLimitedViewActive()) {
               vm.onSave();
            } else {
               tvm.getWrapper().makeDirty();
            }
            break;
         case EDIT_EXISTING_CONFIG:
            tvm.newConfigurationProperty().setValue(false);
            vm.onSave();
            break;
         case EDIT_UNSAVED_CONFIG:
            tvm.newConfigurationProperty().setValue(false);
            tvm.getWrapper().makeDirty();
      }
   }

   @Override
   protected void bindActions() {
      this.getPopup().getFullScreenProperty().set(true);
      this.getViewModel().setSaveCommand(() -> this.showSafetyParameterConfirmationPopup(shouldContinue -> {
         if (Boolean.TRUE.equals(shouldContinue)) {
            if (!this.getViewModel().recheckIsNameUnique()) {
               this.showNameExistsPopup();
            } else {
               this.getViewModel().onSave();
               this.getViewModel().calculateChecksums();
               this.getPopup().getOnDone().accept(new ConfigurationEditResult.SaveConfig(this.getViewModel(), false, this));
            }
         }
      }));
      this.getViewModel().setCloseCommand(() -> this.getPopup().getOnDone().accept(new ConfigurationEditResult.Discard(this.getViewModel(), true, this)));
      this.getViewModel()
         .setDuplicateCommand(() -> this.getPopup().getOnDone().accept(new ConfigurationEditResult.DuplicateConfig(this.getViewModel(), false, this)));
      this.getViewModel().setTransferCommand(() -> this.showSafetyParameterConfirmationPopup(shouldContinue -> {
         if (Boolean.TRUE.equals(shouldContinue)) {
            boolean wasDirty = this.getViewModel().getTileViewModel().getWrapper().getModelWrapper().isDirty();
            this.getViewModel().onSave();
            this.getViewModel().calculateChecksums();
            if (wasDirty && !this.getViewModel().getTileViewModel().isLimitedViewActive()) {
               this.getViewModel().getTileViewModel().getWrapper().makeDirty();
            }

            this.getPopup().getOnDone().accept(new ConfigurationEditResult.TransferConfigToBike(this.getViewModel(), false, this));
         }
      }));
   }

   private void showSafetyParameterConfirmationPopup(Consumer<Boolean> onResult) {
      if (!this.getViewModel().shouldShowSafetyParameterConfirmationPopup()) {
         onResult.accept(true);
      } else {
         ConfigurationDetails tempModel = new ConfigurationDetails();
         this.getViewModel().getTileViewModel().getWrapper().getModelWrapper().copyValuesTo(tempModel);
         BdPopupControl<Boolean> popup = this.popupProvider.getAbsConfirmation(onResult, tempModel);
         popup.show();
      }
   }

   protected void showNameExistsPopup() {
      BdPopupControl<Void> popup = this.popupProvider.getConfigurationNameAlreadyExists();
      popup.show();
   }

   public interface Provider {
      ConfigurationOverviewPopup get(
         Consumer<ConfigurationEditResult> listener,
         ConfigurationDetails configToEdit,
         Optional<ProductionContainerData> accompaningContainer,
         ConfigurationEditInitialAction initialAction,
         @Nullable LimitedViewInfo limitedViewInfo
      );
   }
}
