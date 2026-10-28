package com.bosch.ebike.diagnostic.base.ui.control.bdview;

import com.bosch.ebike.diagnostic.base.ui.control.base.BdStackPane;
import de.saxsys.mvvmfx.InjectViewModel;
import de.saxsys.mvvmfx.JavaView;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public abstract class BdJavaView<T extends BdViewModel> extends BdStackPane implements JavaView<T>, BdViewBase<T> {
   private static final Logger LOGGER = LoggerFactory.getLogger(BdJavaView.class);
   @InjectViewModel
   protected T viewModel;

   public void initialize() {
      try {
         this.viewModel.init();
         this.doInitialize();
      } catch (NullPointerException e) {
         LOGGER.error("Initializing BdJavaView failed!", e);
      }
   }

   @Override
   public T getViewModel() {
      return this.viewModel;
   }

   protected abstract void doInitialize();
}
