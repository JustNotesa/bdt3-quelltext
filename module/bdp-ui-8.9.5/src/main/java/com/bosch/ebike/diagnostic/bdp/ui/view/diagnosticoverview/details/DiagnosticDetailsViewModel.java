package com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.details;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModuleViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.ModuleId;
import com.bosch.ebike.diagnostic.bdp.ui.view.statusarea.StatusAreaAccess;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.concurrent.TaskFactory;
import com.bosch.ebike.diagnostic.common.common.concurrent.support.ThreadDispatcher;
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewComponent;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;

public class DiagnosticDetailsViewModel extends BdModuleViewModel {
   private final StatusAreaAccess statusAreaAccess;
   private final ObjectProperty<DiagnosticOverviewComponent> selectedComponentTile = new SimpleObjectProperty<>();
   private final ObjectProperty<BdViewModel> shownViewModel = new SimpleObjectProperty<>();
   private final ThreadDispatcher<BdViewModel> viewModelChangedDispatcher;

   @Inject
   public DiagnosticDetailsViewModel(@Assisted StatusAreaAccess statusAreaAccess, Bus bus, UIExecutor uiExecutor, TaskFactory taskFactory) {
      super(bus, uiExecutor, ModuleId.DIAGNOSTIC_DETAILS);
      this.statusAreaAccess = statusAreaAccess;
      statusAreaAccess.selectedComponentProperty().bindBidirectional(this.selectedComponentTile);
      this.viewModelChangedDispatcher = new ThreadDispatcher<>(cb -> taskFactory.create(cb::run).execute(), BdViewModel::load);
      this.shownViewModel.addListener((obs, ov, nv) -> {
         if (ov != null) {
            ov.unload();
         }

         if (nv != null) {
            this.viewModelChangedDispatcher.callOnThread(nv);
         }
      });
   }

   public ObjectProperty<DiagnosticOverviewComponent> selectedComponentTile() {
      return this.selectedComponentTile;
   }

   public ObjectProperty<BdViewModel> shownViewModel() {
      return this.shownViewModel;
   }

   @Override
   public void load() {
      super.load();
      BdViewModel vm = this.shownViewModel.get();
      if (vm != null) {
         vm.load();
      }
   }

   @Override
   public void unload() {
      super.unload();
      BdViewModel vm = this.shownViewModel.get();
      if (vm != null) {
         vm.unload();
      }
   }

   public interface Provider {
      DiagnosticDetailsViewModel get(StatusAreaAccess statusAreaAccess);
   }
}
