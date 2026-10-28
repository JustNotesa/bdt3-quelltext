package com.bosch.ebike.diagnostic.bdp.ui.view.configurationchange.popup;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.configurationchange.request.ConfigurationChangeRequestViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.configurationchange.success.ConfigurationChangeTransmissionSuccessViewModel;
import com.google.common.base.Strings;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ConfigurationChangeViewModel implements BdViewModel {
   private static final Logger LOGGER = LoggerFactory.getLogger(ConfigurationChangeViewModel.class);
   private ConfigurationChangeRequestViewModel requestViewModel;
   private ConfigurationChangeTransmissionSuccessViewModel successViewModel;
   private BdViewModel visibleViewModel;
   private Runnable viewOnSwitchToSuccess = () -> {};

   void setChildModels(ConfigurationChangeRequestViewModel requestViewModel, ConfigurationChangeTransmissionSuccessViewModel successViewModel) {
      this.requestViewModel = requestViewModel;
      this.successViewModel = successViewModel;
      this.visibleViewModel = requestViewModel;
      requestViewModel.setSwitchToTransmissionSuccessAction(() -> this.switchToTransmissionSuccessView(requestViewModel.getServiceCaseId()));
   }

   @Override
   public void load() {
      BdViewModel.super.load();
      this.visibleViewModel.load();
   }

   @Override
   public void unload() {
      BdViewModel.super.unload();
      this.requestViewModel.unload();
      this.successViewModel.unload();
   }

   public void setVisibleViewModel(BdViewModel visibleViewModel) {
      this.visibleViewModel.unload();
      this.visibleViewModel = visibleViewModel;
      visibleViewModel.load();
   }

   public void setViewOnError(Runnable viewOnError) {
      this.requestViewModel.setErrorAction(viewOnError);
   }

   public void setViewOnSwitchToSuccess(Runnable viewOnSwitchToSuccess) {
      this.viewOnSwitchToSuccess = viewOnSwitchToSuccess;
   }

   public void setOnCloseAction(Runnable closeAction) {
      this.requestViewModel.setCloseAction(closeAction);
      this.successViewModel.setCloseAction(closeAction);
   }

   private void switchToTransmissionSuccessView(String serviceCaseId) {
      LOGGER.info("Switch display view to 'transmission success' with service ID: '{}'", serviceCaseId);
      this.successViewModel.injectServiceCaseId(serviceCaseId);
      this.successViewModel.emailAddressesProperty().add(this.requestViewModel.eMailAddressLabelTextProperty().textProperty().get());
      String oemEmail = this.requestViewModel.eMailAddressOemLabelTextProperty().textProperty().get();
      if (!Strings.isNullOrEmpty(oemEmail)) {
         this.successViewModel.emailAddressesProperty().add(oemEmail);
      }

      this.setVisibleViewModel(this.successViewModel);
      this.viewOnSwitchToSuccess.run();
   }
}
