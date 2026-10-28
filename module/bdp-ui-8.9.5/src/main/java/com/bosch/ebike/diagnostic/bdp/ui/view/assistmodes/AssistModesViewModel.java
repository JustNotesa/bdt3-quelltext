package com.bosch.ebike.diagnostic.bdp.ui.view.assistmodes;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModuleViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.ModuleId;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.concurrent.TaskFactory;
import com.bosch.ebike.diagnostic.common.common.data.BikeGeneration;
import com.bosch.ebike.diagnostic.service.GenerationService;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javax.inject.Inject;

public class AssistModesViewModel extends BdModuleViewModel {
   @Inject
   private BdPopupProvider popupProvider;
   @Inject
   private TaskFactory taskFactory;
   @Inject
   private GenerationService generationService;
   private BdViewModel assistModeDetailsViewModel;
   private ObjectProperty<BikeGeneration> bikeGenerationProperty = new SimpleObjectProperty<>();

   @Override
   public void afterShow() {
      this.assistModeDetailsViewModel.afterShow();
   }

   public void setAssistModeDetailsViewModel(BdViewModel viewModel) {
      this.assistModeDetailsViewModel = viewModel;
   }

   @Inject
   public AssistModesViewModel(Bus bus, UIExecutor uiExecutor) {
      super(bus, uiExecutor, ModuleId.ASSIST_MODES);
   }

   @Override
   public void init() {
      super.init();
      this.statusAreaManagedProperty().set(true);
      this.statusAreaVisibleProperty().set(true);
      this.getActionBarControl().setManagedAndVisible(true);
      this.getActionBarControl().setServiceIntervalManagedAndVisible(true);
   }

   @Override
   public void unload() {
      super.unload();
      if (this.assistModeDetailsViewModel != null) {
         this.assistModeDetailsViewModel.unload();
      }
   }

   @Override
   public void load() {
      super.load();
      this.bikeGenerationProperty.set(this.generationService.getGeneration().getValue());
      if (this.assistModeDetailsViewModel != null) {
         this.assistModeDetailsViewModel.load();
      }
   }

   public ObjectProperty<BikeGeneration> bikeGenerationProperty() {
      return this.bikeGenerationProperty;
   }
}
