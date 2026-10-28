package com.bosch.ebike.diagnostic.bdp.ui.bct.view.componentpanel;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct.BctDomainElementSelectionHolder;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModuleViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.ModuleId;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.concurrent.TaskFactory;
import com.bosch.ebike.diagnostic.common.common.concurrent.support.ThreadDispatcher;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctDomainElement;
import com.google.inject.Inject;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;

public class BctDetailsViewModel extends BdModuleViewModel {
   private ObjectProperty<BdViewModel> shownViewModel = new SimpleObjectProperty<>();
   private final ThreadDispatcher<BdViewModel> viewModelChangedDispatcher;
   @Inject
   private BctDomainElementSelectionHolder bctDomainElementSelectionHolder;

   @Inject
   public BctDetailsViewModel(Bus bus, UIExecutor uiExecutor, TaskFactory taskFactory) {
      super(bus, uiExecutor, ModuleId.BCT_DETAILS);
      this.viewModelChangedDispatcher = new ThreadDispatcher<>(cb -> taskFactory.create(cb::run).execute(), BdViewModel::load);
      this.getShownViewModel().addListener((obs, ov, nv) -> {
         if (ov != null) {
            ov.unload();
         }

         if (nv != null) {
            this.viewModelChangedDispatcher.callOnThread(nv);
         }
      });
   }

   public SimpleObjectProperty<BctDomainElement> selectedComponent() {
      return this.bctDomainElementSelectionHolder.selectedBctDomainElement;
   }

   @Override
   public void load() {
      super.load();
      BdViewModel vm = this.getShownViewModel().get();
      if (vm != null) {
         vm.load();
      }
   }

   @Override
   public void unload() {
      super.unload();
      BdViewModel vm = this.getShownViewModel().get();
      if (vm != null) {
         vm.unload();
      }
   }

   public ObjectProperty<BdViewModel> getShownViewModel() {
      return this.shownViewModel;
   }
}
