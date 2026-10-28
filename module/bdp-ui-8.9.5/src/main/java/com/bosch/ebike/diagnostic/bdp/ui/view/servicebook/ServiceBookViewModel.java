package com.bosch.ebike.diagnostic.bdp.ui.view.servicebook;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.ExternalSystemUrl;
import com.bosch.ebike.diagnostic.base.domain.obc.service.urls.UrlProviderService;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookAddress.DataPoints.ConsentGrantedForCurrentBike;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookAddress.Methods.FetchEntriesForCurrentBikeFromCloud;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookAddress.Methods.GrantConsentForCurrentBike;
import com.bosch.ebike.diagnostic.bdp.ui.browser.BrowserStarter;
import com.bosch.ebike.diagnostic.bdp.ui.common.event.UserActionEventPublisher;
import com.bosch.ebike.diagnostic.bdp.ui.common.event.type.MenuItem;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModuleViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.ModuleId;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.google.inject.Inject;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ServiceBookViewModel extends BdModuleViewModel {
   private static final Logger LOGGER = LoggerFactory.getLogger(ServiceBookViewModel.class);
   final ServiceBookViewTextProperties textProperties;
   final ServiceBookViewImages imageProperties;
   final BooleanProperty isConsentGiven = new SimpleBooleanProperty(false);
   final BooleanProperty isSystemIdNull = new SimpleBooleanProperty(false);
   private BrowserStarter browserStarter;
   @Inject
   private UserActionEventPublisher eventPublisher;
   @Inject
   private UrlProviderService urlProviderService;

   public ServiceBookViewTextProperties textProperties() {
      return this.textProperties;
   }

   public ServiceBookViewImages imageProperties() {
      return this.imageProperties;
   }

   @Inject
   public ServiceBookViewModel(Bus bus, UIExecutor executor, BdPropertiesFactory propertiesFactory, BrowserStarter browserStarter) {
      super(bus, executor, ModuleId.SERVICE_BOOK);
      this.textProperties = propertiesFactory.createTextProperties(ServiceBookViewTextProperties.class);
      this.imageProperties = propertiesFactory.createImageProperties(ServiceBookViewImages.class);
      this.browserStarter = browserStarter;
   }

   @Override
   public void load() {
      super.load();
      this.getParticipant().subscribeToDataPointAndReadFromUi(RemoteControl.INSTANCE.getDataPoints().getConnectedState(), this::jumpToStartCenterIfFeasible);
      this.getParticipant().subscribeToDataPointAndReadFromUi(ConsentGrantedForCurrentBike.INSTANCE, this::onConsentWasGivenChange);
      this.getParticipant().subscribeToDataPointAndReadFromUi(RemoteControl.INSTANCE.getDataPoints().getBikeId(), id -> this.isSystemIdNull.set(id == null));
   }

   void jumpToStartCenterIfFeasible(EConnectedState connected) {
      if (!EConnectedState.isConnected(connected)) {
         this.eventPublisher.publishEvent(MenuItem.HOME);
      }
   }

   private void onConsentWasGivenChange(Boolean newValue) {
      this.isConsentGiven.set(Boolean.TRUE.equals(newValue));
   }

   public ReadOnlyBooleanProperty isConsentGivenProperty() {
      return this.isConsentGiven;
   }

   public ReadOnlyBooleanProperty isSystemIdNullProperty() {
      return this.isSystemIdNull;
   }

   public void consentGivenAction() {
      LOGGER.info("Consent for ServiceBook given via consent dialog.");
      this.getBus().rpcSync(GrantConsentForCurrentBike.INSTANCE);
   }

   public void reloadEntriesforCurrentBikeFromCloud() {
      LOGGER.info("Reloading entries for current bike from cloud.");
      this.getBus().rpcAsync(FetchEntriesForCurrentBikeFromCloud.INSTANCE);
   }

   public void openDataProtectionLink() {
      this.urlProviderService
         .getUrl(ExternalSystemUrl.DATA_PROTECTION)
         .observeLeft(EitherUtils.log(LOGGER, "Showing privacy notes failed!"))
         .handleRight(url -> {
            try {
               URI targetUri = url.toURI();
               this.browserStarter.browseTo(targetUri);
               LOGGER.info("Show HTML page '{}'", targetUri);
            } catch (IOException | URISyntaxException e) {
               LOGGER.error("Showing privacy notes failed!", e);
            }
         });
   }
}
