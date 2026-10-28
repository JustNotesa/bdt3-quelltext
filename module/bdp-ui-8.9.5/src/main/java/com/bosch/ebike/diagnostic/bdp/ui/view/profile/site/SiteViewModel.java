package com.bosch.ebike.diagnostic.bdp.ui.view.profile.site;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.ProfileAddress.DataPoints.Profile;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.UserProfileData;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.property.BdLabelTextReadOnlyProperty;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.common.bus.ParticipantMixin;
import com.bosch.ebike.diagnostic.communication.obc.partner.modelPackage.IbdUserProfileDto;
import com.bosch.ebike.diagnostic.communication.obc.partner.modelPackage.IbdUserProfileShopDto;
import com.google.inject.Inject;
import java.util.function.Consumer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SiteViewModel implements BdViewModel {
   private static final Logger LOGGER = LoggerFactory.getLogger(SiteViewModel.class);
   private final BdLabelTextReadOnlyProperty street = new BdLabelTextReadOnlyProperty();
   private final BdLabelTextReadOnlyProperty postcode = new BdLabelTextReadOnlyProperty();
   private final BdLabelTextReadOnlyProperty city = new BdLabelTextReadOnlyProperty();
   private final BdLabelTextReadOnlyProperty phoneNumber = new BdLabelTextReadOnlyProperty();
   private final BdLabelTextReadOnlyProperty eMail = new BdLabelTextReadOnlyProperty();
   private final BdLabelTextReadOnlyProperty webPage = new BdLabelTextReadOnlyProperty();
   @Inject
   protected ParticipantMixin participantMixin;
   private final SiteViewTexts textProperties;
   private final UIExecutor uIExecutor;

   @Inject
   public SiteViewModel(BdPropertiesFactory propertiesFactory, UIExecutor uIExecutor) {
      this.textProperties = propertiesFactory.createTextProperties(SiteViewTexts.class);
      this.uIExecutor = uIExecutor;
   }

   @Override
   public void init() {
      this.bindStaticTexts();
      this.participantMixin.subscribeToDataPointAndRead(Profile.INSTANCE, (Consumer<UserProfileData>) profileDto -> this.uIExecutor.execute(() -> this.updateDataFields(profileDto)));
   }

   private void bindStaticTexts() {
      this.street.titleTextProperty().bind(this.textProperties.street());
      this.postcode.titleTextProperty().bind(this.textProperties.postcode());
      this.city.titleTextProperty().bind(this.textProperties.city());
      this.phoneNumber.titleTextProperty().bind(this.textProperties.phoneNumber());
      this.eMail.titleTextProperty().bind(this.textProperties.eMail());
      this.webPage.titleTextProperty().bind(this.textProperties.webPage());
   }

   private void updateDataFields(UserProfileData profileDto) {
      String streetStr = null;
      String postcodeStr = null;
      String cityStr = null;
      String phoneNumberStr = null;
      String emailStr = null;
      String webPageStr = null;
      if (profileDto != null) {
         UserProfileData attributes = profileDto;
         IbdUserProfileDto ibd = attributes.getIbd();
         if (ibd != null) {
            IbdUserProfileShopDto shopDto = ibd.getShop();
            if (shopDto != null) {
               streetStr = shopDto.getStreet();
               postcodeStr = shopDto.getPostalCode();
               cityStr = shopDto.getCity();
               phoneNumberStr = shopDto.getPhoneNumber();
               webPageStr = shopDto.getHomepage();
               emailStr = shopDto.getEmailAddress();
            } else {
               LOGGER.warn("No shop attribute assigned to the profile");
            }
         } else {
            LOGGER.warn("No IBD attribute assigned to the profile");
         }
      } else {
         LOGGER.error("Failed to access profile data");
      }

      this.street.valueTextProperty().set(streetStr);
      this.postcode.valueTextProperty().set(postcodeStr);
      this.city.valueTextProperty().set(cityStr);
      this.phoneNumber.valueTextProperty().set(phoneNumberStr);
      this.eMail.valueTextProperty().set(emailStr);
      this.webPage.valueTextProperty().set(webPageStr);
   }

   public BdLabelTextReadOnlyProperty streetProperty() {
      return this.street;
   }

   public BdLabelTextReadOnlyProperty postcodeProperty() {
      return this.postcode;
   }

   public BdLabelTextReadOnlyProperty cityProperty() {
      return this.city;
   }

   public BdLabelTextReadOnlyProperty phoneNumberProperty() {
      return this.phoneNumber;
   }

   public BdLabelTextReadOnlyProperty eMailProperty() {
      return this.eMail;
   }

   public BdLabelTextReadOnlyProperty webPageProperty() {
      return this.webPage;
   }

   public SiteViewTexts textProperties() {
      return this.textProperties;
   }
}
