package com.bosch.ebike.diagnostic.base.domain.obc.service.obc.profile;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.ProfileAddress;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.ProfileAddress.DataPoints.Profile;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.ProfileAddress.Methods.UpdateUserProfileFromObc;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.AvailableRoles;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.IsLoggedIn;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.ExternalSystemUrl;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.UserProfileData;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.api.PartnerConfiguration;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.base.ApiConfiguration;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.base.HttpServiceLegacy;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.communication.obc.partner.apiPackage.IbdUserProfileControllerApi;
import com.bosch.ebike.diagnostic.communication.obc.partner.apiPackage.OemUserProfileControllerApi;
import com.bosch.ebike.diagnostic.communication.obc.partner.apiPackage.SpUserProfileControllerApi;
import com.bosch.ebike.diagnostic.communication.obc.partner.invokerPackage.infrastructure.ClientException;
import com.bosch.ebike.diagnostic.communication.obc.partner.invokerPackage.infrastructure.Serializer;
import com.bosch.ebike.diagnostic.communication.obc.partner.invokerPackage.infrastructure.ServerException;
import com.bosch.ebike.diagnostic.communication.obc.partner.modelPackage.IbdUserProfileDto;
import com.bosch.ebike.diagnostic.communication.obc.partner.modelPackage.JsonApiDocumentServicePartnerDto;
import com.bosch.ebike.diagnostic.communication.obc.partner.modelPackage.OemUserProfileDto;
import com.bosch.ebike.diagnostic.communication.obc.partner.modelPackage.ServicePartnerDto;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import com.squareup.moshi.JsonDataException;
import com.squareup.moshi.Moshi;
import java.io.IOException;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
public class ProfileService extends HttpServiceLegacy {
   private static final Logger LOGGER = LoggerFactory.getLogger(ProfileService.class);
   @Inject
   protected PartnerConfiguration partnerConfig;
   protected IbdUserProfileControllerApi ibdUserProfileApi;
   protected OemUserProfileControllerApi oemUserProfileApi;
   protected SpUserProfileControllerApi spUserProfileApi;
   private Settings settings;

   @Inject
   public ProfileService(Settings settings) {
      super(ProfileAddress.INSTANCE, List.of(Profile.INSTANCE), ExternalSystemUrl.OBC_CORE_BASEPATH);
      this.settings = settings;
   }

   @Override
   protected void doInit() {
      super.doInit();
      this.updateUserProfileFromSettings();
      this.registerMethods();
      this.setupSubscriptions();
   }

   private void setupSubscriptions() {
      this.subscribeToDataPointAndRead(IsLoggedIn.INSTANCE, loggedIn -> {
         if (Boolean.TRUE.equals(loggedIn)) {
            this.bus.rpcAsync(UpdateUserProfileFromObc.INSTANCE, Unit.INSTANCE);
         } else {
            this.updateUserProfileFromSettings();
         }
      });
      this.subscribeToDataPointAndRead(AvailableRoles.INSTANCE, roleTypes -> {
         Boolean loggedIn = this.bus.read(IsLoggedIn.INSTANCE);
         if (Boolean.TRUE.equals(loggedIn)) {
            this.bus.rpcAsync(UpdateUserProfileFromObc.INSTANCE, Unit.INSTANCE);
         }
      });
   }

   private void registerMethods() {
      this.registerMethodWrapped(UpdateUserProfileFromObc.INSTANCE, this::updateUserProfileFromObc);
   }

   private void updateUserProfileFromSettings() {
      this.update(Profile.INSTANCE, this.getUserProfileFromSettings());
   }

   protected UserProfileData getUserProfileFromSettings() {
      try {
         return this.getUserProfileFromSettingsV2();
      } catch (IOException | JsonDataException e) {
         LOGGER.error("Error deserializing profile data.", e);
         return new UserProfileData();
      }
   }

   protected UserProfileData getUserProfileFromSettingsV2() throws IOException {
      Moshi objectMapper = Serializer.getMoshi();
      String ibdProfile = this.settings.get(Setting.IbdProfileCache);
      String oemProfile = this.settings.get(Setting.OemProfileCache);
      String spProfile = this.settings.get(Setting.SpProfileCache);
      UserProfileData userProfileData = new UserProfileData();
      if (StringUtils.isNotBlank(ibdProfile)) {
         userProfileData.setIbd(objectMapper.adapter(IbdUserProfileDto.class).fromJson(ibdProfile));
      }

      if (StringUtils.isNotBlank(oemProfile)) {
         userProfileData.setOem(objectMapper.adapter(OemUserProfileDto.class).fromJson(oemProfile));
      }

      if (StringUtils.isNotBlank(spProfile)) {
         userProfileData.setSp(objectMapper.adapter(ServicePartnerDto.class).fromJson(spProfile));
      }

      return userProfileData;
   }

   protected UserProfileData updateUserProfileFromObc(Unit u) {
      UserProfileData profileData = null;

      try {
         profileData = this.getObcUserProfileSyncHelper();
         if (profileData != null && profileData.hasAnyData()) {
            this.storeProfileInSettings(profileData);
         }
      } catch (JsonProcessingException e) {
         LOGGER.error("Could not serialize profile data: {}", e.getMessage());
      }

      this.update(Profile.INSTANCE, profileData);
      return profileData;
   }

   protected void storeProfileInSettings(UserProfileData data) throws JsonProcessingException {
      IbdUserProfileDto ibd = data.getIbd();
      OemUserProfileDto oemAccount = data.getOem();
      ServicePartnerDto sp = data.getSp();
      ObjectMapper objectMapper = new ObjectMapper();
      this.settings.put(Setting.IbdProfileCache, Objects.nonNull(ibd) ? objectMapper.writeValueAsString(ibd) : "");
      this.settings.put(Setting.OemProfileCache, Objects.nonNull(oemAccount) ? objectMapper.writeValueAsString(oemAccount) : "");
      this.settings.put(Setting.SpProfileCache, Objects.nonNull(sp) ? objectMapper.writeValueAsString(sp) : "");
   }

   public UserProfileData getObcUserProfileSyncHelper() {
      this.forceRefreshOfToken();
      List<? extends RoleType> availableRoles = this.bus.read(AvailableRoles.INSTANCE);
      UserProfileData userProfileData = new UserProfileData();
      if (availableRoles == null) {
         return userProfileData;
      }

      for (RoleType roleType : availableRoles) {
         if (roleType == null || RoleType.UNKNOWN.equals(roleType)) {
            LOGGER.error("User has no current role!");
            break;
         }

         if (roleType.isIbd()) {
            userProfileData.setIbd(this.getIbdProfileFromOBC());
         }

         if (roleType.isOem()) {
            userProfileData.setOem(this.getOemProfileFromOBC());
         }

         if (roleType.isSp()) {
            userProfileData.setSp(this.getSpProfileFromOBC());
         }
      }

      return userProfileData;
   }

   private ServicePartnerDto getSpProfileFromOBC() {
      try {
         JsonApiDocumentServicePartnerDto spUserResponse = this.spUserProfileApi.getSpUserProfile(this.getUserAgent());
         return spUserResponse.getData().getAttributes();
      } catch (ServerException | ClientException e) {
         LOGGER.error("Exception while getting service partner user profile from OBC!", e);
         return null;
      }
   }

   private OemUserProfileDto getOemProfileFromOBC() {
      try {
         return this.oemUserProfileApi.getOemUserProfile(this.getUserAgent()).getData().getAttributes();
      } catch (ServerException | ClientException e) {
         LOGGER.error("Exception while getting OEM profile from OBC!", e);
         return null;
      }
   }

   private IbdUserProfileDto getIbdProfileFromOBC() {
      try {
         return this.ibdUserProfileApi.getIbdUserProfile(this.getUserAgent()).getData().getAttributes();
      } catch (ServerException | ClientException e) {
         LOGGER.error("Exception while getting IBD profile from OBC!", e);
         return null;
      }
   }

   @Override
   public void setBasePath(String basePath) {
      this.ibdUserProfileApi = this.partnerConfig.getIbdUserProfileControllerApi(basePath);
      this.oemUserProfileApi = this.partnerConfig.getOemUserProfileControllerApi(basePath);
      this.spUserProfileApi = this.partnerConfig.getSpUserProfileControllerApi(basePath);
   }

   @Override
   protected List<? extends ApiConfiguration> getConfigurations() {
      return List.of(this.partnerConfig);
   }
}
