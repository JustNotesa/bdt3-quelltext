package com.bosch.ebike.diagnostic.bdp.ui.common.report;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.ProfileAddress.DataPoints.Profile;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.UserName;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.UserProfileData;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.PostalInformationReportData;
import com.bosch.ebike.diagnostic.common.bus.ParticipantMixin;
import com.bosch.ebike.diagnostic.communication.obc.partner.modelPackage.IbdUserProfileDto;
import com.bosch.ebike.diagnostic.communication.obc.partner.modelPackage.IbdUserProfileShopDto;
import com.google.inject.Inject;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PostalInformationReportCollector {
   private static final Logger LOGGER = LoggerFactory.getLogger(PostalInformationReportCollector.class);
   private final ParticipantMixin mixin;
   private final ReportsViewTexts reportsViewTexts;

   @Inject
   public PostalInformationReportCollector(ParticipantMixin mixin, BdPropertiesFactory bdPropertiesFactory) {
      this.mixin = mixin;
      this.reportsViewTexts = bdPropertiesFactory.createTextProperties(ReportsViewTexts.class);
   }

   public void addPostalInformation(PostalInformationReportData reportData) {
      reportData.setHeader(this.reportsViewTexts.dealerDataLabel().get());
      this.setContactInfoLabels(reportData);
      this.setDealerProfileAndAddress(reportData);
   }

   public PostalInformationReportData getPostalInformation(IbdUserProfileShopDto iBdUserProfileShopDto) {
      PostalInformationReportData postalInformationReportData = new PostalInformationReportData();
      postalInformationReportData.setHeader(this.reportsViewTexts.dealerDataLabel().get());
      this.setContactInfoLabels(postalInformationReportData);
      this.setDealerProfileAndAddress(postalInformationReportData, iBdUserProfileShopDto);
      return postalInformationReportData;
   }

   public void addCustomerData(PostalInformationReportData reportData) {
      reportData.setHeader(this.reportsViewTexts.customerDataLabel().get());
      reportData.setEmailTitle(this.reportsViewTexts.eMailAdressLabel().get());
      reportData.setPhoneNumberTitle(this.reportsViewTexts.phoneNumberLabel().get());
      reportData.setCustomerNumberTitle(this.reportsViewTexts.customerNumberLabel().get());
   }

   public void setContactInfoLabels(PostalInformationReportData reportData) {
      reportData.setEmailTitle(this.reportsViewTexts.eMailAdressLabel().get());
      reportData.setWebsiteTitle(this.reportsViewTexts.dealerWebsiteLabel().get());
      reportData.setPhoneNumberTitle(this.reportsViewTexts.phoneNumberLabel().get());
   }

   public void setHeader(PostalInformationReportData reportData, Boolean isIbd) {
      reportData.setHeader(isIbd ? this.reportsViewTexts.dealerDataLabel().get() : this.reportsViewTexts.manufacturerDataLabel().get());
   }

   public void setDealerProfileAndAddress(PostalInformationReportData reportData) {
      UserProfileData profileDto = this.mixin.getBus().read(Profile.INSTANCE);
      IbdUserProfileShopDto shopDto = readDealerData(profileDto);
      this.setDealerProfileAndAddress(reportData, shopDto);
   }

   public void setDealerProfileAndAddress(PostalInformationReportData reportData, IbdUserProfileShopDto iBdUserProfileShopDto) {
      if (iBdUserProfileShopDto != null) {
         reportData.setPhoneNumber(iBdUserProfileShopDto.getPhoneNumber());
         reportData.setStreet(iBdUserProfileShopDto.getStreet());
         reportData.setName(iBdUserProfileShopDto.getName());
         if (StringUtils.isBlank(iBdUserProfileShopDto.getPostalCode())) {
            reportData.setPostalcodeCity(iBdUserProfileShopDto.getCity());
         } else {
            reportData.setPostalcodeCity(iBdUserProfileShopDto.getPostalCode() + " " + iBdUserProfileShopDto.getCity());
         }

         reportData.setWebsite(iBdUserProfileShopDto.getHomepage());
      } else {
         LOGGER.warn("No shop attribute assigned to the profile");
      }

      String userName = this.mixin.getBus().read(UserName.INSTANCE);
      reportData.setEmail(userName);
   }

   private static IbdUserProfileShopDto readDealerData(UserProfileData profileDto) {
      if (profileDto != null) {
         IbdUserProfileDto ibd = profileDto.getIbd();
         if (ibd != null) {
            return profileDto.getIbd().getShop();
         }

         LOGGER.warn("No attributes assigned to the profile");
      } else {
         LOGGER.error("Failed to access profile data");
      }

      return null;
   }
}
