package com.bosch.ebike.diagnostic.bdp.ui.view.profile.partner;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.ProfileAddress.DataPoints.Profile;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.UserProfileData;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.common.bus.ParticipantMixin;
import com.google.inject.Inject;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class ServicePartnerViewModel implements BdViewModel {
   @Inject
   protected ParticipantMixin participantMixin;
   private final StringProperty servicePartnerValue = new SimpleStringProperty();
   private final ServicePartnerViewTexts textProperties;
   private final UIExecutor uIExecutor;

   @Inject
   public ServicePartnerViewModel(BdPropertiesFactory propertiesFactory, UIExecutor uIExecutor) {
      this.textProperties = propertiesFactory.createTextProperties(ServicePartnerViewTexts.class);
      this.uIExecutor = uIExecutor;
   }

   @Override
   public void init() {
      this.participantMixin.subscribeToDataPointAndRead(Profile.INSTANCE, this::onProfileUpdate);
   }

   private void onProfileUpdate(UserProfileData profileDto) {
      if (profileDto != null && profileDto.getSp() != null) {
         this.uIExecutor.execute(() -> this.servicePartnerValue.set(profileDto.getSp().getServicePartnerName()));
      } else {
         this.uIExecutor.execute(() -> this.servicePartnerValue.set(null));
      }
   }

   public StringProperty servicePartnerValueProperty() {
      return this.servicePartnerValue;
   }

   public ServicePartnerViewTexts textProperties() {
      return this.textProperties;
   }
}
