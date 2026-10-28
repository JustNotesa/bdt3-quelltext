package com.bosch.ebike.diagnostic.base.ui.control.bdview;

import de.saxsys.mvvmfx.FxmlView;
import de.saxsys.mvvmfx.InjectViewModel;
import javafx.fxml.FXML;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public abstract class BdView<T extends BdViewModel> implements FxmlView<T>, BdViewBase<T> {
   private static final Logger LOGGER = LoggerFactory.getLogger(BdView.class);
   @InjectViewModel
   protected T viewModel;

   @Override
   public T getViewModel() {
      return this.viewModel;
   }

   @FXML
   protected void initialize() {
      try {
         this.viewModel.init();
         this.doInitialize();
      } catch (NullPointerException e) {
         LOGGER.error("Error initializing BdView!", e);
      }
   }

   protected abstract void doInitialize();
}
