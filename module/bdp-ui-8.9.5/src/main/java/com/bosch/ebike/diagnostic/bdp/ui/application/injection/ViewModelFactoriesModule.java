package com.bosch.ebike.diagnostic.bdp.ui.application.injection;

import com.bosch.ebike.diagnostic.bdp.ui.bct.view.componentpanel.BctCapacityTestOutcomeViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.componentpanel.BctComponentPanelViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.componentpanel.BctComponentTileModel;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.componentpanel.BctComponentTileViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.componentpanel.BctComponentTileViewModel.Provider;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.details.BctComponentDetailsModel;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.details.BctComponentDetailsViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.control.componenttile.ComponentTileViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.control.templatetiles.ComponentTileProperty;
import com.bosch.ebike.diagnostic.bdp.ui.control.templatetiles.TestTileProperty;
import com.bosch.ebike.diagnostic.bdp.ui.view.componenttest.model.ActuatorTestModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.componentpanel.ComponentPanelModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.componentpanel.ComponentPanelViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.details.ComponentDetailsModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.details.ComponentDetailsViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.details.DiagnosticDetailsViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.statusarea.componenttile.NavigationTileModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.statusarea.componenttile.NavigationTileViewModel;
import com.bosch.ebike.diagnostic.common.common.inject.FactoryModule;

public class ViewModelFactoriesModule extends FactoryModule {
   @Override
   protected void configure() {
      super.configure();
      this.installFactory(DiagnosticDetailsViewModel.class, DiagnosticDetailsViewModel.Provider.class);
      this.installFactory(ComponentDetailsViewModel.class, ComponentDetailsViewModel.Provider.class);
      this.installFactory(ComponentDetailsModel.class, ComponentDetailsModel.Provider.class);
      this.installFactory(ComponentPanelViewModel.class, ComponentPanelViewModel.Provider.class);
      this.installFactory(ComponentPanelModel.class, ComponentPanelModel.Provider.class);
      this.installFactory(NavigationTileViewModel.class, NavigationTileViewModel.Provider.class);
      this.installFactory(NavigationTileModel.class, NavigationTileModel.Provider.class);
      this.installFactory(ComponentTileViewModel.class, ComponentTileViewModel.Provider.class);
      this.installFactory(ComponentTileProperty.class, ComponentTileProperty.Provider.class);
      this.installFactory(TestTileProperty.class, TestTileProperty.Provider.class);
      this.installFactory(ActuatorTestModel.class, ActuatorTestModel.Provider.class);
      this.installFactory(BctComponentTileViewModel.class, Provider.class);
      this.installFactory(BctComponentDetailsViewModel.class, com.bosch.ebike.diagnostic.bdp.ui.bct.view.details.BctComponentDetailsViewModel.Provider.class);
      this.installFactory(BctComponentDetailsModel.class, com.bosch.ebike.diagnostic.bdp.ui.bct.view.details.BctComponentDetailsModel.Provider.class);
      this.installFactory(BctComponentPanelViewModel.class, com.bosch.ebike.diagnostic.bdp.ui.bct.view.componentpanel.BctComponentPanelViewModel.Provider.class);
      this.installFactory(BctComponentTileModel.class, com.bosch.ebike.diagnostic.bdp.ui.bct.view.componentpanel.BctComponentTileModel.Provider.class);
      this.installFactory(
         BctCapacityTestOutcomeViewModel.class, com.bosch.ebike.diagnostic.bdp.ui.bct.view.componentpanel.BctCapacityTestOutcomeViewModel.Provider.class
      );
   }
}
