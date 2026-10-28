package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls;

public enum ExternalSystemUrl {
   LOGIN,
   OBC_BASEPATH,
   BES2_OBC_BASEPATH,
   BDP_UPDATE_BUCKET_BASEPATH,
   OBC_CONTAINER_BASEPATH,
   OBC_DIGITAL_SERVICE_BOOK,
   OBC_CORE_BASEPATH,
   KMS_BASEPATH,
   HSM_BASEPAH,
   GOOGLE_ANALYTICS_URLS,
   DATA_PROTECTION("dataPrivacyNoteCustomer"),
   SERVICE_CASE_ADD_ATTACHMENT("bdpToolAttachmentUpload"),
   SERVICE_CASE_UPDATE_IBD("updateCase"),
   SERVICE_CASE_CREATE_IBD("createCase"),
   SERVICE_CASE_CREATE_EMBEDDED("createCaseEmbedded"),
   SERVICE_CASE_UPDATE_EMBEDDED("updateCaseEmbedded"),
   SERVICE_CASE_SP("bdpToolCaseUpdateIbd"),
   DEALER_PORTAL_HOME_FALLBACK,
   DEALER_PORTAL_URLS,
   DEALER_PORTAL_TICKET_OVERVIEW("listCases"),
   DEALER_PORTAL_SEARCH("search"),
   DEALER_PORTAL_PROFILE("dealerProfile"),
   DEALER_PORTAL_LICENSING("licenseManagement"),
   DEALER_PORTAL_DATA_PROTECTION_NOTICES_IBD("dataProtectionNoteIbd"),
   DEALER_PORTAL_DATA_PROTECTION_NOTICES_OEM("dataProtectionNoteOem"),
   DEALER_PORTAL_RELEASE_NOTES_IBD("releaseNotesDiagDealer"),
   PARTNER_PORTAL_BBP_GUARANTEE_CONDITIONS("bbpGuaranteeConditions"),
   FIELD_DATA;

   private final String jsonFieldName;

   ExternalSystemUrl() {
      this(null);
   }

   ExternalSystemUrl(String jsonFieldName) {
      this.jsonFieldName = jsonFieldName;
   }

   public String getJsonFieldName() {
      return this.jsonFieldName;
   }

   public boolean isUrlFromHttp() {
      return this.jsonFieldName != null;
   }
}
