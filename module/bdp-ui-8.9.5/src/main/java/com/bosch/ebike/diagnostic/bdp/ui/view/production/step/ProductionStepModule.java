package com.bosch.ebike.diagnostic.bdp.ui.view.production.step;

import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.abs.AbsStepViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.articlenumber.ArticleNumberStepViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.batterylocknumber.BatteryLockStepViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.bikeid.BikeIdStepViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.blepairing.BleStepViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.configuration.ConfigurationStepViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.notes.NotesStepViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.transfer.TransferStepViewModel;
import com.bosch.ebike.diagnostic.common.common.inject.FactoryModule;

public class ProductionStepModule extends FactoryModule {
   @Override
   protected void configure() {
      super.configure();
      this.installFactory(ConfigurationStepViewModel.class, ConfigurationStepViewModel.Factory.class);
      this.installFactory(ArticleNumberStepViewModel.class, ArticleNumberStepViewModel.Factory.class);
      this.installFactory(BikeIdStepViewModel.class, BikeIdStepViewModel.Factory.class);
      this.installFactory(BatteryLockStepViewModel.class, BatteryLockStepViewModel.Factory.class);
      this.installFactory(NotesStepViewModel.class, NotesStepViewModel.Factory.class);
      this.installFactory(BleStepViewModel.class, BleStepViewModel.Factory.class);
      this.installFactory(AbsStepViewModel.class, AbsStepViewModel.Factory.class);
      this.installFactory(TransferStepViewModel.class, TransferStepViewModel.Factory.class);
   }
}
