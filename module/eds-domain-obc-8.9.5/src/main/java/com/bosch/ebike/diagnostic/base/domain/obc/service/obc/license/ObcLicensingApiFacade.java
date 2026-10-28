package com.bosch.ebike.diagnostic.base.domain.obc.service.obc.license;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Kms.Methods.ComputeOwnerId;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.ExternalSystemUrl;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.api.PartnerConfiguration;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.base.ApiConfiguration;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.base.HttpServiceLegacy;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.communication.obc.partner.apiPackage.IbdAccountLicenseControllerApi;
import com.bosch.ebike.diagnostic.communication.obc.partner.apiPackage.InstallationAssociateLicenseControllerApi;
import com.bosch.ebike.diagnostic.communication.obc.partner.apiPackage.InstallationCertificateControllerApi;
import com.bosch.ebike.diagnostic.communication.obc.partner.invokerPackage.infrastructure.ClientException;
import com.bosch.ebike.diagnostic.communication.obc.partner.invokerPackage.infrastructure.Response;
import com.bosch.ebike.diagnostic.communication.obc.partner.invokerPackage.infrastructure.ServerException;
import com.bosch.ebike.diagnostic.communication.obc.partner.modelPackage.GetOrRenewCertificateRequestBody;
import com.bosch.ebike.diagnostic.communication.obc.partner.modelPackage.GetOrRenewCertificateRequestBodyData;
import com.bosch.ebike.diagnostic.communication.obc.partner.modelPackage.GetOrRenewCertificateRequestBodyDataAttributes;
import com.bosch.ebike.diagnostic.communication.obc.partner.modelPackage.GetOrRenewCertificateResponse;
import com.bosch.ebike.diagnostic.communication.obc.partner.modelPackage.GetOrRenewCertificateResponseDataAttributes;
import com.bosch.ebike.diagnostic.communication.obc.partner.modelPackage.GetOrRenewCertificateResponseDataAttributesCertificateAuthorityChain;
import com.bosch.ebike.diagnostic.communication.obc.partner.modelPackage.InlineObject;
import com.bosch.ebike.diagnostic.communication.obc.partner.modelPackage.JsonApiDocumentIbdAccountLicenseOverviewDto;
import com.bosch.ebike.diagnostic.communication.obc.partner.modelPackage.V1BdpInstallationSystemIdentifierAssociateLicenseData;
import com.bosch.ebike.diagnostic.communication.obc.partner.modelPackage.V1BdpInstallationSystemIdentifierAssociateLicenseDataAttributes;
import com.bosch.obc.bes.commons.cvc.CsrGeneratorKt;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;
import kotlin.Pair;
import org.bouncycastle.crypto.params.Ed25519PrivateKeyParameters;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
public class ObcLicensingApiFacade extends HttpServiceLegacy {
   private static final Logger LOGGER = LoggerFactory.getLogger(ObcLicensingApiFacade.class);
   public static final String CERTIFICATE_REQUEST = "certificate-request";
   @Inject
   protected PartnerConfiguration config;
   private InstallationCertificateControllerApi certificateControllerApi;
   private InstallationAssociateLicenseControllerApi associateLicenseControllerApi;
   private IbdAccountLicenseControllerApi accountLicenseControllerApi;
   private final ObcLicensingApiFacade.CsrProvider csrProvider;

   @Inject
   public ObcLicensingApiFacade(Bus bus, ObcLicensingApiFacade.CsrProvider csrProvider) {
      super(IbdLicense.INSTANCE, List.of(), ExternalSystemUrl.OBC_CORE_BASEPATH);
      this.bus = bus;
      this.csrProvider = csrProvider;
   }

   @Override
   public void doInit() {
      super.doInit();
   }

   public ObcLicensingApiFacade.UpdateLicenseResult updateLicense(String fingerprint) {
      this.forceRefreshOfToken();
      GetOrRenewCertificateRequestBody requestBody = this.createGetOrRenewRequestBody(fingerprint);

      try {
         LOGGER.info("Updating license, body: {}", requestBody);
         GetOrRenewCertificateResponse response = this.certificateControllerApi.getOrRenewCertificate1(this.getUserAgent(), requestBody);
         GetOrRenewCertificateResponseDataAttributes responseAttributes = response.getData().getAttributes();
         String certAsString = responseAttributes.getCertificate();
         List<String> chain = responseAttributes.getCertificateAuthorityChain()
            .stream()
            .map(GetOrRenewCertificateResponseDataAttributesCertificateAuthorityChain::getCertificate)
            .collect(Collectors.toList());
         String systemAlias = responseAttributes.getDeviceName();
         return new ObcLicensingApiFacade.UpdateLicenseSuccess(certAsString, chain, systemAlias);
      } catch (ServerException e) {
         int statusCode = e.getStatusCode();
         Response response = e.getResponse();
         return this.transformRequestErrorToResult(e, statusCode, response);
      } catch (ClientException e) {
         int statusCode = e.getStatusCode();
         Response response = e.getResponse();
         return this.transformRequestErrorToResult(e, statusCode, response);
      }
   }

   @NotNull
   private ObcLicensingApiFacade.UpdateLicenseResult transformRequestErrorToResult(RuntimeException e, int statusCode, Response response) {
      if (statusCode == 402) {
         LOGGER.warn("No license available (code {})", statusCode, e);
         return new ObcLicensingApiFacade.UpdateLicenseNoLicenseAvailable();
      } else {
         LOGGER.error("Error getting license (code {}), body: {}", statusCode, response);
         return new ObcLicensingApiFacade.LicenseServerError(statusCode);
      }
   }

   public ObcLicensingApiFacade.UpdateAliasResult updateSystemAlias(String systemAlias, String fingerprint) {
      this.forceRefreshOfToken();
      InlineObject requestBody = this.createAssociateLicenseRequestBody(systemAlias);

      try {
         this.associateLicenseControllerApi.bdpAssociateLicense1(fingerprint, this.getUserAgent(), requestBody);
         LOGGER.info("Successfully updated the system alias to '{}'", systemAlias);
         return new ObcLicensingApiFacade.UpdateAliasSuccess();
      } catch (ServerException e) {
         int statusCode = e.getStatusCode();
         Response response = e.getResponse();
         return this.transformUpdateAliasRequestErrorToResult(statusCode, response);
      } catch (ClientException e) {
         int statusCode = e.getStatusCode();
         Response response = e.getResponse();
         return this.transformUpdateAliasRequestErrorToResult(statusCode, response);
      }
   }

   @NotNull
   private ObcLicensingApiFacade.UpdateAliasResult transformUpdateAliasRequestErrorToResult(int statusCode, Response response) {
      LOGGER.error("Error updating system alias (code {}), body: {}", statusCode, response);
      return statusCode == 409 ? new ObcLicensingApiFacade.UpdateAliasConflict() : new ObcLicensingApiFacade.UpdateAliasError();
   }

   public ObcLicensingApiFacade.GetSystemAliasesResult getDefinedSystemAliases() {
      try {
         JsonApiDocumentIbdAccountLicenseOverviewDto response = this.accountLicenseControllerApi.getIbdAccountLicenseList1(this.getUserAgent());
         HashMap<String, String> aliasMap = new HashMap<>();
         response.getData()
            .getAttributes()
            .getLicenseBindings()
            .forEach(licenseDto -> aliasMap.put(licenseDto.getDeviceFingerprint(), licenseDto.getDeviceName()));
         return new ObcLicensingApiFacade.GetSystemAliasesSuccess(aliasMap);
      } catch (ServerException e) {
         LOGGER.error("Error getting defined system aliases (code {})", e.getStatusCode());
         return new ObcLicensingApiFacade.GetSystemAliasesError();
      } catch (ClientException e) {
         LOGGER.error("Error getting defined system aliases (code {})", e.getStatusCode());
         return new ObcLicensingApiFacade.GetSystemAliasesError();
      }
   }

   @NotNull
   private GetOrRenewCertificateRequestBody createGetOrRenewRequestBody(String fingerprint) {
      String id = "123";
      String csr = this.createCsr(fingerprint);
      GetOrRenewCertificateRequestBodyDataAttributes attributes = new GetOrRenewCertificateRequestBodyDataAttributes(csr, fingerprint);
      GetOrRenewCertificateRequestBodyData requestBodyData = new GetOrRenewCertificateRequestBodyData(id, "certificate-request", attributes);
      return new GetOrRenewCertificateRequestBody(requestBodyData);
   }

   @NotNull
   private InlineObject createAssociateLicenseRequestBody(String systemAlias) {
      V1BdpInstallationSystemIdentifierAssociateLicenseDataAttributes attributes = new V1BdpInstallationSystemIdentifierAssociateLicenseDataAttributes(
         systemAlias
      );
      V1BdpInstallationSystemIdentifierAssociateLicenseData data = new V1BdpInstallationSystemIdentifierAssociateLicenseData(
         "123", "associate-license", attributes
      );
      return new InlineObject(data);
   }

   protected String createCsr(String deviceFingerprint) {
      String ownerId = this.bus.rpcSync(ComputeOwnerId.INSTANCE, new Pair<>(RoleType.IBD, deviceFingerprint)).observeLeft(EitherUtils.log(LOGGER)).orElse("");
      return this.csrProvider.createCsr(ownerId);
   }

   @Override
   public void setBasePath(String basePath) {
      this.accountLicenseControllerApi = this.config.getIbdAccountLicenseControllerApi(basePath);
      this.associateLicenseControllerApi = this.config.getInstallationAssociateLicenseControllerApi(basePath);
      this.certificateControllerApi = this.config.getInstallationCertificateControllerApi(basePath);
   }

   @Override
   protected List<? extends ApiConfiguration> getConfigurations() {
      return List.of(this.config);
   }

   public static class CsrProvider {
      public String createCsr(String ownerId) {
         Pair<String, Ed25519PrivateKeyParameters> csrAndPrivateKey = CsrGeneratorKt.generateCsr(ownerId);
         return csrAndPrivateKey.getFirst();
      }
   }

   public static class GetSystemAliasesError implements ObcLicensingApiFacade.GetSystemAliasesResult {
   }

   public interface GetSystemAliasesResult {
   }

   public static class GetSystemAliasesSuccess implements ObcLicensingApiFacade.GetSystemAliasesResult {
      private final Map<String, String> aliasMap = new HashMap<>();

      public GetSystemAliasesSuccess(Map<String, String> aliasMap) {
         this.aliasMap.putAll(aliasMap);
      }

      public Collection<String> getFingerprints() {
         return this.aliasMap.keySet();
      }

      public boolean containsFingerprint(String fingerprint) {
         return this.aliasMap.containsKey(fingerprint);
      }

      public String getAlias(String fingerprint) {
         return this.aliasMap.getOrDefault(fingerprint, null);
      }
   }

   public static class LicenseServerError implements ObcLicensingApiFacade.UpdateLicenseResult {
      private final int errorCode;

      public LicenseServerError(int errorCode) {
         this.errorCode = errorCode;
      }

      public int getErrorCode() {
         return this.errorCode;
      }
   }

   public static class UpdateAliasConflict implements ObcLicensingApiFacade.UpdateAliasResult {
   }

   public static class UpdateAliasError implements ObcLicensingApiFacade.UpdateAliasResult {
   }

   public interface UpdateAliasResult {
   }

   public static class UpdateAliasSuccess implements ObcLicensingApiFacade.UpdateAliasResult {
   }

   public static class UpdateLicenseNoLicenseAvailable implements ObcLicensingApiFacade.UpdateLicenseResult {
   }

   public interface UpdateLicenseResult {
   }

   public static class UpdateLicenseSuccess implements ObcLicensingApiFacade.UpdateLicenseResult {
      private final String licenseCertificate;
      private final List<String> certChain;
      private final String systemAlias;

      public UpdateLicenseSuccess(String licenseCertificate, List<String> certChain, String systemAlias) {
         this.licenseCertificate = Objects.requireNonNullElse(licenseCertificate, "");
         this.certChain = Objects.requireNonNullElse(certChain, List.of());
         this.systemAlias = systemAlias != null && !systemAlias.isEmpty() ? systemAlias : null;
      }

      public String getLicenseCertificate() {
         return this.licenseCertificate;
      }

      public List<String> getLicenseCertificateChain() {
         return this.certChain;
      }

      public String getSystemAlias() {
         return this.systemAlias;
      }
   }
}
