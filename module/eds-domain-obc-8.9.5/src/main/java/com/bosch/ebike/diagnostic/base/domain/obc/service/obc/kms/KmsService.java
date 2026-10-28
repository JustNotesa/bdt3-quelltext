package com.bosch.ebike.diagnostic.base.domain.obc.service.obc.kms;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Bes2ChallengeArgs;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IssueCertificateParameters;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Kms;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.RenewCertificateParameters;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Kms.Methods.Bes2ChallengeL0;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Kms.Methods.Bes2ChallengeL1;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Kms.Methods.Bes2ChallengeL2;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Kms.Methods.ComputeOwnerId;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Kms.Methods.IssueCertificate;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Kms.Methods.RenewCertificate;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Kms.Methods.UpdateUrls;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.System.Errors.ApiException;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.CurrentRole;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.ExternalSystemUrl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.UrlFileLookupMode;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.Urls;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.api.KmsConfiguration;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.api.ObcConfiguration;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.base.ApiConfiguration;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.base.HttpServiceLegacy;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ErrorMessage;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.communication.obc.client.apiPackage.KmsFacadeApi;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.CertificateChainResponse;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.RenewCertificateRequestBody;
import com.bosch.ebike.diagnostic.communication.obc.kms.apiPackage.InternalApi;
import com.bosch.ebike.diagnostic.communication.obc.kms.apiPackage.PublicApi;
import com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage.infrastructure.ClientException;
import com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage.infrastructure.ServerException;
import com.bosch.ebike.diagnostic.communication.obc.kms.modelPackage.Bes2Challenge;
import com.bosch.ebike.diagnostic.communication.obc.kms.modelPackage.Bes2ChallengeOemHsmProof;
import com.bosch.ebike.diagnostic.communication.obc.kms.modelPackage.Bes2DeviceType;
import com.bosch.ebike.diagnostic.communication.obc.kms.modelPackage.Bes2Response;
import com.bosch.ebike.diagnostic.communication.obc.kms.modelPackage.InlineObject;
import com.bosch.ebike.diagnostic.communication.obc.kms.modelPackage.IssueCertificateResponse;
import com.bosch.ebike.diagnostic.communication.obc.kms.modelPackage.Bes2Challenge.DiagnosisAccessLevel;
import com.bosch.ebike.diagnostic.communication.obc.kms.modelPackage.InlineObject.TypeOfCertificate;
import com.bosch.obc.bes.commons.cvc.CsrGeneratorKt;
import com.bosch.obc.bes.commons.cvc.CvcEncoder;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.apache.commons.codec.binary.Base64;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u00a2\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 B2\u00020\u0001:\u0001BB\u0017\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\"\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u00122\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018J@\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u001a0\u00122\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001a2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140 J$\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u001a0\u00122\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001e\u001a\u00020\u001aJ\b\u0010\"\u001a\u00020#H\u0014J\u000e\u0010$\u001a\b\u0012\u0004\u0012\u00020&0%H\u0014J#\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u001cH\u0002\u0082\u0002\u000e\n\f\b\u0000\u0012\u0002\u0018\u0001\u001a\u0004\b\u0003\u0010\u0001J\u001a\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020+0\u00122\u0006\u0010,\u001a\u00020-J \u0010.\u001a\u00020+2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\u001a2\u0006\u00102\u001a\u00020(H\u0002J \u00103\u001a\u0002042\u0006\u00105\u001a\u00020\u001a2\u0006\u00106\u001a\u00020\u001a2\u0006\u00101\u001a\u00020\u001aH\u0002J\u001a\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u0002040\u00122\u0006\u0010,\u001a\u000208J\u0010\u00109\u001a\u0004\u0018\u0001002\u0006\u0010:\u001a\u00020\u001cJ\u000e\u0010;\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020\u001cJ\u0012\u0010<\u001a\u00020#2\b\u0010=\u001a\u0004\u0018\u00010\u001aH\u0016J\u0012\u0010>\u001a\u00020#2\b\u0010=\u001a\u0004\u0018\u00010\u001aH\u0002J\u000e\u0010?\u001a\u00020#2\u0006\u0010@\u001a\u00020AR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.\u00a2\u0006\u0002\n\u0000\u00a8\u0006C",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/kms/KmsService;",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/base/HttpServiceLegacy;",
         "config",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/api/ObcConfiguration;",
         "kmsConfig",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/api/KmsConfiguration;",
         "(Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/api/ObcConfiguration;Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/api/KmsConfiguration;)V",
         "getConfig",
         "()Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/api/ObcConfiguration;",
         "externalKmsApi",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/apiPackage/KmsFacadeApi;",
         "internalKmsApi",
         "Lcom/bosch/ebike/diagnostic/communication/obc/kms/apiPackage/InternalApi;",
         "getKmsConfig",
         "()Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/api/KmsConfiguration;",
         "publicKmsApi",
         "Lcom/bosch/ebike/diagnostic/communication/obc/kms/apiPackage/PublicApi;",
         "bes2Challenge",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "",
         "level",
         "Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/Bes2Challenge$DiagnosisAccessLevel;",
         "args",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Bes2ChallengeArgs;",
         "createCsr",
         "",
         "roleType",
         "Lcom/bosch/ebike/diagnostic/common/common/data/RoleType;",
         "publicKey",
         "serialNumberHsm",
         "calculateSignature",
         "Lkotlin/Function1;",
         "createOwnerId",
         "doInit",
         "",
         "getConfigurations",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/base/ApiConfiguration;",
         "isInvalidRole",
         "",
         "currentRole",
         "issueCertificate",
         "Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/IssueCertificateResponse;",
         "parameters",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IssueCertificateParameters;",
         "performIssueCertificateRequest",
         "typeOfCertificate",
         "Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/InlineObject$TypeOfCertificate;",
         "signingRequestBase64Encoded",
         "isTestCertificate",
         "performRenewCertificateRequest",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/CertificateChainResponse;",
         "existingCertificate",
         "proofSignature",
         "renewCertificate",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/RenewCertificateParameters;",
         "roleToCertificateType",
         "role",
         "roleToPrefix",
         "setBasePath",
         "basePath",
         "setBasePathExternal",
         "updateUrls",
         "urlFileLookupMode",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/urls/UrlFileLookupMode;",
         "Companion",
         "eds-domain-obc"
   }
)
public final class KmsService extends HttpServiceLegacy {
   @NotNull
   public static final KmsService.Companion Companion = new KmsService.Companion(null);
   @NotNull
   private final ObcConfiguration config;
   @NotNull
   private final KmsConfiguration kmsConfig;
   private InternalApi internalKmsApi;
   private PublicApi publicKmsApi;
   private KmsFacadeApi externalKmsApi;
   private static final Logger LOGGER = LoggerFactory.getLogger(KmsService.class);
   @NotNull
   private static final CvcEncoder encoder = new CvcEncoder();
   @NotNull
   private static final String kmsErrorMessage = "Error accessing KMS: (status code {}): {}";

   @Inject
   private KmsService(ObcConfiguration config, KmsConfiguration kmsConfig) {
      super(Kms.INSTANCE, CollectionsKt.emptyList(), ExternalSystemUrl.KMS_BASEPATH);
      this.config = config;
      this.kmsConfig = kmsConfig;
   }

   @NotNull
   public final ObcConfiguration getConfig() {
      return this.config;
   }

   @NotNull
   public final KmsConfiguration getKmsConfig() {
      return this.kmsConfig;
   }

   @Override
   protected void doInit() {
      super.doInit();
      this.registerMethod(IssueCertificate.INSTANCE, new KmsService.doInit$1(this));
      this.registerMethod(RenewCertificate.INSTANCE, new KmsService.doInit$2(this));
      this.registerMethodWrapped(UpdateUrls.INSTANCE, new KmsService.doInit$3(this));
      this.registerMethod(ComputeOwnerId.INSTANCE, new KmsService.doInit$4(this));
      this.registerMethod(Bes2ChallengeL0.INSTANCE, new KmsService.doInit$5(this));
      this.registerMethod(Bes2ChallengeL1.INSTANCE, new KmsService.doInit$6(this));
      this.registerMethod(Bes2ChallengeL2.INSTANCE, new KmsService.doInit$7(this));
      this.afterInitialization(Urls.INSTANCE, () -> KmsService.doInit$lambda$0(this));
   }

   @NotNull
   public final Either<ErrorResult, byte[]> bes2Challenge(@NotNull DiagnosisAccessLevel level, @NotNull Bes2ChallengeArgs args) {
      Intrinsics.checkNotNullParameter(level, "level");
      Intrinsics.checkNotNullParameter(args, "args");
      Bes2ChallengeOemHsmProof var10000;
      if (args.getSignature() != null && args.getCertificateChain() != null) {
         String var10002 = args.getSignature();
         Intrinsics.checkNotNull(var10002);
         List var10003 = args.getCertificateChain();
         Intrinsics.checkNotNull(var10003);
         var10000 = new Bes2ChallengeOemHsmProof(var10002, var10003);
      } else {
         var10000 = (Bes2ChallengeOemHsmProof)null;
      }

      Bes2ChallengeOemHsmProof oemHsmProofOrNull = var10000;

      Bes2DeviceType obcDevice = switch (KmsService.WhenMappings.$EnumSwitchMapping$0[args.getDevice().ordinal()]) {
         case 1 -> Bes2DeviceType.bui330;
         case 2 -> Bes2DeviceType.bui350;
         case 3 -> Bes2DeviceType.bdu;
         case 4 -> Bes2DeviceType.bbp;
         case 5 -> Bes2DeviceType.bas;
         default -> throw new NoWhenBranchMatchedException();
      };

      Either var5;
      try {
         PublicApi var13 = this.publicKmsApi;
         if (this.publicKmsApi == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publicKmsApi");
            var13 = null;
         }

         String var14 = Base64.encodeBase64String(args.getSeed());
         Intrinsics.checkNotNullExpressionValue(var14, "encodeBase64String(args.seed)");
         Bes2Response result = var13.challengeResponsePost(new Bes2Challenge(var14, obcDevice, level, oemHsmProofOrNull));
         var5 = Either.right(Base64.decodeBase64(result.getResponse()));
         Intrinsics.checkNotNullExpressionValue(var5, "{\n      val result = pub\u20264(result.response))\n    }");
         var5 = var5;
      } catch (ServerException e) {
         LOGGER.error("Error accessing KMS: (status code {}): {}", e.getStatusCode(), e.getMessage());
         Either var12 = Either.left(new ApiException(e.getMessage()));
         Intrinsics.checkNotNullExpressionValue(var12, "{\n      LOGGER.error(kms\u2026ception(e.message))\n    }");
         var5 = var12;
      } catch (ClientException e) {
         LOGGER.error("Error accessing KMS: (status code {}): {}", e.getStatusCode(), e.getMessage());
         Either var11 = Either.left(new ApiException(e.getMessage()));
         Intrinsics.checkNotNullExpressionValue(var11, "{\n      LOGGER.error(kms\u2026ception(e.message))\n    }");
         var5 = var11;
      }

      return var5;
   }

   public final void updateUrls(@NotNull UrlFileLookupMode urlFileLookupMode) {
      Intrinsics.checkNotNullParameter(urlFileLookupMode, "urlFileLookupMode");
      this.setBasePathGetParameters(ExternalSystemUrl.KMS_BASEPATH, urlFileLookupMode, x$0 -> KmsService.updateUrls$lambda$1(this, (String)x$0));
      this.setBasePathGetParameters(ExternalSystemUrl.OBC_BASEPATH, urlFileLookupMode, x$0 -> KmsService.updateUrls$lambda$2(this, (String)x$0));
   }

   @NotNull
   public final Either<ErrorResult, String> createCsr(
      @Nullable RoleType roleType, @NotNull byte[] publicKey, @NotNull String serialNumberHsm, @NotNull Function1<byte[], byte[]> calculateSignature
   ) {
      Intrinsics.checkNotNullParameter(publicKey, "publicKey");
      Intrinsics.checkNotNullParameter(serialNumberHsm, "serialNumberHsm");
      Intrinsics.checkNotNullParameter(calculateSignature, "calculateSignature");
      Either ownerId = this.createOwnerId(roleType, serialNumberHsm);
      LOGGER.info("OwnerId: {}", ownerId);
      Either var10000 = ownerId.mapRight(x$0 -> KmsService.createCsr$lambda$3(publicKey, calculateSignature, (String)x$0));
      Intrinsics.checkNotNullExpressionValue(var10000, "ownerId.mapRight {\n     \u2026calculateSignature)\n    }");
      return var10000;
   }

   @NotNull
   public final Either<ErrorResult, String> createOwnerId(@Nullable RoleType roleType, @NotNull String serialNumberHsm) {
      Intrinsics.checkNotNullParameter(serialNumberHsm, "serialNumberHsm");
      if (this.isInvalidRole(roleType)) {
         LOGGER.error("Invalid role for operation {}", roleType);
         Either var3 = Either.left(new ErrorMessage("Invalid role for operation " + roleType));
         Intrinsics.checkNotNullExpressionValue(var3, "left(ErrorResult.ErrorMe\u2026or operation $roleType\"))");
         return var3;
      } else {
         Either var10000 = Either.right(this.roleToPrefix(roleType) + serialNumberHsm);
         Intrinsics.checkNotNullExpressionValue(var10000, "right(roleToPrefix(roleType) + serialNumberHsm)");
         return var10000;
      }
   }

   private final boolean isInvalidRole(RoleType currentRole) {
      if (currentRole != null) {
         RoleType[] var2 = new RoleType[]{RoleType.OEM, RoleType.OEM_WORKER, RoleType.IBD, RoleType.SP};
         if (SetsKt.setOf(var2).contains(currentRole)) {
            return false;
         }
      }

      return true;
   }

   @NotNull
   public final String roleToPrefix(@NotNull RoleType currentRole) {
      Intrinsics.checkNotNullParameter(currentRole, "currentRole");
      String var10000 = currentRole.name().substring(0, 1);
      Intrinsics.checkNotNullExpressionValue(var10000, "this as java.lang.String\u2026ing(startIndex, endIndex)");
      return var10000;
   }

   private final CertificateChainResponse performRenewCertificateRequest(String existingCertificate, String proofSignature, String signingRequestBase64Encoded) {
      LOGGER.debug("Requesting renewal of certificate");
      RenewCertificateRequestBody body = new RenewCertificateRequestBody(signingRequestBase64Encoded, proofSignature, existingCertificate);
      KmsFacadeApi var10000 = this.externalKmsApi;
      if (this.externalKmsApi == null) {
         Intrinsics.throwUninitializedPropertyAccessException("externalKmsApi");
         var10000 = null;
      }

      String var10001 = this.getUserAgent();
      Intrinsics.checkNotNullExpressionValue(var10001, "userAgent");
      CertificateChainResponse response = var10000.renewCertificatePost(var10001, body);
      LOGGER.debug("Requesting renewal of certificate succeeded");
      return response;
   }

   @NotNull
   public final Either<ErrorResult, CertificateChainResponse> renewCertificate(@NotNull RenewCertificateParameters parameters) {
      Intrinsics.checkNotNullParameter(parameters, "parameters");
      RoleType currentRole = this.getBus().read(CurrentRole.INSTANCE);
      Either var10000 = this.createCsr(currentRole, parameters.getPublicKeyFromHsm(), parameters.getSerialNumberHsm(), parameters.getCalculateSignature())
         .andThen(x$0 -> KmsService.renewCertificate$lambda$5(parameters, this, (String)x$0));
      Intrinsics.checkNotNullExpressionValue(var10000, "createCsr(currentRole, p\u2026tatusCode))\n      }\n    }");
      return var10000;
   }

   @NotNull
   public final Either<ErrorResult, IssueCertificateResponse> issueCertificate(@NotNull IssueCertificateParameters parameters) {
      Intrinsics.checkNotNullParameter(parameters, "parameters");
      TypeOfCertificate var10000 = this.roleToCertificateType(parameters.getTargetRole());
      if (var10000 == null) {
         Either var4 = Either.left(new ErrorMessage("role is invalid: " + parameters.getTargetRole()));
         Intrinsics.checkNotNullExpressionValue(var4, "left(\n      ErrorResult.\u2026parameters.targetRole}\"))");
         return var4;
      } else {
         TypeOfCertificate typeOfCertificate = var10000;
         Either var3 = this.createCsr(
               parameters.getTargetRole(), parameters.getPublicKeyFromHsm(), parameters.getSerialNumberHsm(), parameters.getCalculateSignature()
            )
            .andThen(x$0 -> KmsService.issueCertificate$lambda$6(parameters, this, typeOfCertificate, (String)x$0));
         Intrinsics.checkNotNullExpressionValue(var3, "createCsr(parameters.tar\u2026e.message))\n      }\n    }");
         return var3;
      }
   }

   @Nullable
   public final TypeOfCertificate roleToCertificateType(@NotNull RoleType role) {
      Intrinsics.checkNotNullParameter(role, "role");
      if (this.isInvalidRole(role)) {
         LOGGER.error("Invalid role '{}' for issueCertificate.", role);
         return null;
      } else {
         RoleType modifiedRole = role.isOem() ? RoleType.OEM : role;
         String var10000 = modifiedRole.name().toLowerCase(Locale.ROOT);
         Intrinsics.checkNotNullExpressionValue(var10000, "this as java.lang.String).toLowerCase(Locale.ROOT)");
         return TypeOfCertificate.valueOf(var10000);
      }
   }

   private final IssueCertificateResponse performIssueCertificateRequest(
      TypeOfCertificate typeOfCertificate, String signingRequestBase64Encoded, boolean isTestCertificate
   ) {
      LOGGER.debug("Requesting new certificate of type {}", typeOfCertificate);
      InlineObject body = new InlineObject(signingRequestBase64Encoded, typeOfCertificate, null, Intrinsics.areEqual(Boolean.TRUE, isTestCertificate));
      InternalApi var10000 = this.internalKmsApi;
      if (this.internalKmsApi == null) {
         Intrinsics.throwUninitializedPropertyAccessException("internalKmsApi");
         var10000 = null;
      }

      return var10000.issueCertificatePost(body);
   }

   @NotNull
   @Override
   protected List<ApiConfiguration> getConfigurations() {
      ApiConfiguration[] var1 = new ApiConfiguration[]{this.config, this.kmsConfig};
      return CollectionsKt.listOf(var1);
   }

   @Override
   public void setBasePath(@Nullable String basePath) {
      this.internalKmsApi = this.kmsConfig.getInternalApi(basePath);
      this.publicKmsApi = this.kmsConfig.getPublicApi(basePath);
   }

   private final void setBasePathExternal(String basePath) {
      this.externalKmsApi = this.config.getKmsFacadeApi(basePath);
   }

   private static final void doInit$lambda$0(KmsService this$0) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      this$0.updateUrls(UrlFileLookupMode.USE_RESOURCES_DEFINED_IN_SETTINGS);
   }

   private static final void updateUrls$lambda$1(KmsService this$0, String basePath) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      this$0.setBasePath(basePath);
   }

   private static final void updateUrls$lambda$2(KmsService this$0, String basePath) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      this$0.setBasePathExternal(basePath);
   }

   private static final String createCsr$lambda$3(byte[] $publicKey, Function1 $calculateSignature, String it) {
      Intrinsics.checkNotNullParameter($publicKey, "$publicKey");
      Intrinsics.checkNotNullParameter($calculateSignature, "$calculateSignature");
      Intrinsics.checkNotNullExpressionValue(it, "it");
      return CsrGeneratorKt.generateCsr(it, $publicKey, $calculateSignature);
   }

   private static final Either renewCertificate$lambda$5(RenewCertificateParameters $parameters, KmsService this$0, String signingRequestBase64Encoded) {
      Intrinsics.checkNotNullParameter($parameters, "$parameters");
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullExpressionValue(signingRequestBase64Encoded, "signingRequestBase64Encoded");
      String proofSignature = CsrGeneratorKt.signCsr(signingRequestBase64Encoded, $parameters.getCalculateSignature());

      Either existingCertificateBase64;
      try {
         String existingCertificateBase64x = Base64.encodeBase64String(encoder.encode($parameters.getExistingCertificate()));
         Intrinsics.checkNotNullExpressionValue(existingCertificateBase64x, "existingCertificateBase64");
         CertificateChainResponse response = this$0.performRenewCertificateRequest(existingCertificateBase64x, proofSignature, signingRequestBase64Encoded);
         LOGGER.info("KMS renewal of certificate: success");
         existingCertificateBase64 = Either.right(response);
      } catch (com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.infrastructure.ServerException e) {
         LOGGER.error("Error accessing KMS: (status code {}): {}", e.getStatusCode(), e.getMessage());
         int statusCode = e.getStatusCode();
         existingCertificateBase64 = Either.left(
            new com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Kms.Errors.ApiException(e.getMessage(), statusCode)
         );
      } catch (com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.infrastructure.ClientException e) {
         LOGGER.error("Error accessing KMS: (status code {}): {}", e.getStatusCode(), e.getMessage());
         int statusCode = e.getStatusCode();
         existingCertificateBase64 = Either.left(
            new com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Kms.Errors.ApiException(e.getMessage(), statusCode)
         );
      }

      return existingCertificateBase64;
   }

   private static final Either issueCertificate$lambda$6(
      IssueCertificateParameters $parameters, KmsService this$0, TypeOfCertificate $typeOfCertificate, String csr
   ) {
      Intrinsics.checkNotNullParameter($parameters, "$parameters");
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($typeOfCertificate, "$typeOfCertificate");
      boolean isTestCertificate = $parameters.isTestCertificate();

      Either response;
      try {
         Intrinsics.checkNotNullExpressionValue(csr, "csr");
         IssueCertificateResponse responsex = this$0.performIssueCertificateRequest($typeOfCertificate, csr, isTestCertificate);
         response = Either.right(responsex);
      } catch (ServerException e) {
         LOGGER.error("Error accessing KMS: (status code {}): {}", e.getStatusCode(), e.getMessage());
         response = Either.left(new ApiException(e.getMessage()));
      } catch (ClientException e) {
         LOGGER.error("Error accessing KMS: (status code {}): {}", e.getStatusCode(), e.getMessage());
         response = Either.left(new ApiException(e.getMessage()));
      }

      return response;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/kms/KmsService$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "encoder",
            "Lcom/bosch/obc/bes/commons/cvc/CvcEncoder;",
            "kmsErrorMessage",
            "",
            "eds-domain-obc"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\n\u00a2\u0006\u0002\b\u0006",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/IssueCertificateResponse;",
            "parameters",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IssueCertificateParameters;",
            "invoke"
      }
   )
   static final class doInit$1
      extends Lambda<Either<ErrorResult, IssueCertificateResponse>>
      implements Function1<IssueCertificateParameters, Either<ErrorResult, IssueCertificateResponse>> {
      final KmsService this$0;

      doInit$1(KmsService $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<ErrorResult, IssueCertificateResponse> invoke(@NotNull IssueCertificateParameters parameters) {
         Intrinsics.checkNotNullParameter(parameters, "parameters");
         return this.this$0.issueCertificate(parameters);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\n\u00a2\u0006\u0002\b\u0006",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/CertificateChainResponse;",
            "parameters",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/RenewCertificateParameters;",
            "invoke"
      }
   )
   static final class doInit$2
      extends Lambda<Either<ErrorResult, CertificateChainResponse>>
      implements Function1<RenewCertificateParameters, Either<ErrorResult, CertificateChainResponse>> {
      final KmsService this$0;

      doInit$2(KmsService $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<ErrorResult, CertificateChainResponse> invoke(@NotNull RenewCertificateParameters parameters) {
         Intrinsics.checkNotNullParameter(parameters, "parameters");
         return this.this$0.renewCertificate(parameters);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {"<anonymous>", "", "urlFileLookupMode", "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/urls/UrlFileLookupMode;", "invoke"}
   )
   static final class doInit$3 extends Lambda implements Function1 {
      final KmsService this$0;

      doInit$3(KmsService $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      public final void invoke(@NotNull UrlFileLookupMode urlFileLookupMode) {
         Intrinsics.checkNotNullParameter(urlFileLookupMode, "urlFileLookupMode");
         this.this$0.updateUrls(urlFileLookupMode);
      }

      // Brückenmethode wie im Kotlin-Bytecode (FunctionN roh implementiert)
      public Object invoke(Object p1) {
         this.invoke((UrlFileLookupMode)p1);
         return Unit.INSTANCE;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005H\n\u00a2\u0006\u0002\b\u0007",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "",
            "<name for destructuring parameter 0>",
            "Lkotlin/Pair;",
            "Lcom/bosch/ebike/diagnostic/common/common/data/RoleType;",
            "invoke"
      }
   )
   static final class doInit$4
      extends Lambda<Either<ErrorResult, String>>
      implements Function1<Pair<? extends RoleType, ? extends String>, Either<ErrorResult, String>> {
      final KmsService this$0;

      doInit$4(KmsService $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<ErrorResult, String> invoke(@NotNull Pair<? extends RoleType, ? extends String> var1) {
         Intrinsics.checkNotNullParameter(var1, "<name for destructuring parameter 0>");
         RoleType role = (RoleType)var1.component1();
         String serialNumberHsm = (String)var1.component2();
         return this.this$0.createOwnerId(role, serialNumberHsm);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\n\u00a2\u0006\u0002\b\u0006",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "",
            "it",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Bes2ChallengeArgs;",
            "invoke"
      }
   )
   static final class doInit$5 extends Lambda<Either<ErrorResult, byte[]>> implements Function1<Bes2ChallengeArgs, Either<ErrorResult, byte[]>> {
      final KmsService this$0;

      doInit$5(KmsService $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<ErrorResult, byte[]> invoke(@NotNull Bes2ChallengeArgs it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return this.this$0.bes2Challenge(DiagnosisAccessLevel.l0, it);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\n\u00a2\u0006\u0002\b\u0006",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "",
            "it",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Bes2ChallengeArgs;",
            "invoke"
      }
   )
   static final class doInit$6 extends Lambda<Either<ErrorResult, byte[]>> implements Function1<Bes2ChallengeArgs, Either<ErrorResult, byte[]>> {
      final KmsService this$0;

      doInit$6(KmsService $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<ErrorResult, byte[]> invoke(@NotNull Bes2ChallengeArgs it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return this.this$0.bes2Challenge(DiagnosisAccessLevel.l1, it);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\n\u00a2\u0006\u0002\b\u0006",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "",
            "it",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Bes2ChallengeArgs;",
            "invoke"
      }
   )
   static final class doInit$7 extends Lambda<Either<ErrorResult, byte[]>> implements Function1<Bes2ChallengeArgs, Either<ErrorResult, byte[]>> {
      final KmsService this$0;

      doInit$7(KmsService $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<ErrorResult, byte[]> invoke(@NotNull Bes2ChallengeArgs it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return this.this$0.bes2Challenge(DiagnosisAccessLevel.l2, it);
      }
   }

   // $FF: synthetic class
   // REKONSTRUIERT aus Bytecode: Kotlin-WhenMappings
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Bes2Device.values().length];
         var0[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Bes2Device.BUI330.ordinal()] = 1;
         var0[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Bes2Device.BUI350.ordinal()] = 2;
         var0[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Bes2Device.BDU.ordinal()] = 3;
         var0[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Bes2Device.BBP.ordinal()] = 4;
         var0[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Bes2Device.BAS.ordinal()] = 5;
         $EnumSwitchMapping$0 = var0;
      }
   }
}
