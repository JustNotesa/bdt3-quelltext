package com.bosch.ebike.diagnostic.bdp.domain.service.servicecase;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.crm.ServiceCaseServiceAddress;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.crm.ServiceCaseServiceAddress.CaseParameters;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.crm.ServiceCaseServiceAddress.UpdateCaseSpParameters;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.crm.ServiceCaseServiceAddress.Errors.HttpError;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.crm.ServiceCaseServiceAddress.Errors.InvalidCaseId;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.crm.ServiceCaseServiceAddress.Methods.CaseExists;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.crm.ServiceCaseServiceAddress.Methods.CreateCase;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.crm.ServiceCaseServiceAddress.Methods.UpdateCase;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.crm.ServiceCaseServiceAddress.Methods.UpdateCaseServicePartner;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.CurrentRole;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.ExternalSystemUrl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.UrlFileLookupMode;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.Urls.Methods.GetUrlObject;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.ExternalSystemUrlFromJson;
import com.bosch.ebike.diagnostic.base.domain.obc.service.http.HttpHelper;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.servicecase.CloudServiceCaseFacade;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.servicecase.CloudServiceCaseFacade.CaseExistsResponse;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.servicecase.CloudServiceCaseFacade.CaseExistsResponseError;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.servicecase.CloudServiceCaseFacade.UpdateCaseSpResponse;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.servicecase.CloudServiceCaseFacade.UpdateCaseSpResponseError;
import com.bosch.ebike.diagnostic.common.bus.AbstractParticipant;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ErrorMessage;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.Forbidden;
import com.bosch.ebike.diagnostic.common.common.concurrent.function.ThrowingConsumer;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.language.BdLanguage;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import com.bosch.ebike.diagnostic.communication.servicecase.client.modelPackage.Attachment;
import com.bosch.ebike.diagnostic.communication.servicecase.client.modelPackage.AttachmentResponse;
import com.bosch.ebike.diagnostic.feature.permissions.api.PermissionsService;
import com.bosch.ebike.diagnostic.feature.permissions.api.data.Permission;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Files;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.function.Supplier;
import java.util.stream.Stream;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.http.client.utils.URIBuilder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u00b2\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u0000 ?2\u00020\u0001:\u0002?@B/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\u0018\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J$\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190\u0018H\u0002J\u001a\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00190\u001b2\u0006\u0010\u001d\u001a\u00020\u0019J(\u0010\u001e\u001a\u001c\u0012\u0004\u0012\u00020\u001c\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020 \u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u001f0\u001b2\u0006\u0010\u0017\u001a\u00020!J\u0012\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%H\u0002J\b\u0010&\u001a\u00020#H\u0014J\u001a\u0010'\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010(\u001a\u00020)H\u0002J\u001a\u0010*\u001a\u00020)2\b\u0010+\u001a\u0004\u0018\u00010,2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u0016H\u0004J\b\u00100\u001a\u00020#H\u0002J(\u00101\u001a\u001c\u0012\u0004\u0012\u00020\u001c\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020 \u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u001f0\u001b2\u0006\u0010\u0017\u001a\u00020!J(\u00102\u001a\u001c\u0012\u0004\u0012\u00020\u001c\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020 \u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u001f0\u001b2\u0006\u0010\u0017\u001a\u000203Jx\u00104\u001a$\u0012\u0004\u0012\u00020\u001c\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00020 \u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0006\u0012\u0004\u0018\u000106050\u001b2\u0006\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u00192\u0014\u00108\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u000209\u0018\u00010\u00182\u0014\u0010:\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u000209\u0018\u00010\u00182\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u000e0<H\u0016J\u0018\u0010=\u001a\u00020 2\u0006\u0010>\u001a\u00020\u00192\u0006\u0010$\u001a\u00020%H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006A",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicecase/ServiceCaseService;",
         "Lcom/bosch/ebike/diagnostic/common/bus/AbstractParticipant;",
         "settings",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "cloudFacade",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/servicecase/CloudServiceCaseFacade;",
         "attachmentGenerator",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicecase/ServiceCaseAttachmentGenerator;",
         "httpHelper",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/http/HttpHelper;",
         "permissionsService",
         "Lcom/bosch/ebike/diagnostic/feature/permissions/api/PermissionsService;",
         "(Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/servicecase/CloudServiceCaseFacade;Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicecase/ServiceCaseAttachmentGenerator;Lcom/bosch/ebike/diagnostic/base/domain/obc/service/http/HttpHelper;Lcom/bosch/ebike/diagnostic/feature/permissions/api/PermissionsService;)V",
         "buildBrowseToUri",
         "Ljava/net/URI;",
         "attachment",
         "Lcom/bosch/ebike/diagnostic/communication/servicecase/client/modelPackage/Attachment;",
         "useCase",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicecase/ServiceCaseService$UseCase;",
         "buildServiceCaseUrl",
         "Ljava/net/URL;",
         "externalSystemUrl",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/urls/ExternalSystemUrl;",
         "parameters",
         "",
         "",
         "caseExists",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "id",
         "createCase",
         "Lkotlin/Pair;",
         "Lcom/bosch/ebike/diagnostic/common/common/util/SubscribableProgress;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/crm/ServiceCaseServiceAddress$CaseParameters;",
         "deleteParentDirectoryOf",
         "",
         "zipFile",
         "Ljava/io/File;",
         "doInit",
         "getExternalSystemUrl",
         "useEmbeddedBrowser",
         "",
         "isValidRoleForUseCase",
         "currentRole",
         "Lcom/bosch/ebike/diagnostic/common/common/data/RoleType;",
         "loadUrlOrThrow",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/ExternalSystemUrlFromJson;",
         "systemUrl",
         "registerMethods",
         "updateCase",
         "updateCaseServicePartner",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/crm/ServiceCaseServiceAddress$UpdateCaseSpParameters;",
         "uploadAttachmentAndOpenBrowser",
         "Lkotlin/Triple;",
         "Ljava/util/UUID;",
         "dealerReportJson",
         "bctBbpData",
         "",
         "metaData",
         "browseTo",
         "Lcom/bosch/ebike/diagnostic/common/common/concurrent/function/ThrowingConsumer;",
         "uploadFile",
         "uploadUrl",
         "Companion",
         "UseCase",
         "bdp-domain"
   }
)
public class ServiceCaseService extends AbstractParticipant {
   // REKONSTRUIERT aus Bytecode (Kotlin-WhenMappings, von Vineflower ausgelassen)
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] mapping = new int[com.bosch.ebike.diagnostic.bdp.domain.service.servicecase.ServiceCaseService.UseCase.values().length];
         mapping[com.bosch.ebike.diagnostic.bdp.domain.service.servicecase.ServiceCaseService.UseCase.IBD_CREATE.ordinal()] = 1;
         mapping[com.bosch.ebike.diagnostic.bdp.domain.service.servicecase.ServiceCaseService.UseCase.IBD_UPDATE.ordinal()] = 2;
         mapping[com.bosch.ebike.diagnostic.bdp.domain.service.servicecase.ServiceCaseService.UseCase.SP_UPDATE.ordinal()] = 3;
         $EnumSwitchMapping$0 = mapping;
      }
   }

   @NotNull
   public static final ServiceCaseService.Companion Companion = new ServiceCaseService.Companion(null);
   @NotNull
   private final Settings settings;
   @NotNull
   private final CloudServiceCaseFacade cloudFacade;
   @NotNull
   private final ServiceCaseAttachmentGenerator attachmentGenerator;
   @NotNull
   private final HttpHelper httpHelper;
   @NotNull
   private final PermissionsService permissionsService;
   @JvmField
   protected static final Logger LOGGER = LoggerFactory.getLogger(ServiceCaseService.class);
   @NotNull
   public static final String ERROR_MESSAGE_CREATE_ATTACHMENT_ZIP_FAILED = "Failed to create zip file to attach!";
   @NotNull
   public static final String ERROR_MESSAGE_ADD_ATTACHMENT_FAILED = "Failed to create attachment on backend!";
   @NotNull
   public static final String ERROR_MESSAGE_REDIRECTED_URL_INVALID = "Redirected URL is invalid!";
   @NotNull
   protected static final String QUERY_PARAMETER_TRANSACTION_ID = "transactionId";
   @NotNull
   protected static final String QUERY_PARAMETER_LANGUAGE = "lang";
   @NotNull
   private static final BdLanguage DEFAULT_LANGUAGE = BdLanguage.ENGLISH;
   @NotNull
   public static final String ERROR_MESSAGE_ROLE_NOT_SP = "This function is reserved for service partners.";

   @Inject
   public ServiceCaseService(
      @NotNull Settings settings,
      @NotNull CloudServiceCaseFacade cloudFacade,
      @NotNull ServiceCaseAttachmentGenerator attachmentGenerator,
      @NotNull HttpHelper httpHelper,
      @NotNull PermissionsService permissionsService
   ) {
      super(ServiceCaseServiceAddress.INSTANCE, CollectionsKt.emptyList());
      Intrinsics.checkNotNullParameter(settings, "settings");
      Intrinsics.checkNotNullParameter(cloudFacade, "cloudFacade");
      Intrinsics.checkNotNullParameter(attachmentGenerator, "attachmentGenerator");
      Intrinsics.checkNotNullParameter(httpHelper, "httpHelper");
      Intrinsics.checkNotNullParameter(permissionsService, "permissionsService");
      this.settings = settings;
      this.cloudFacade = cloudFacade;
      this.attachmentGenerator = attachmentGenerator;
      this.httpHelper = httpHelper;
      this.permissionsService = permissionsService;
   }

   @Override
   protected void doInit() {
      this.cloudFacade.doInit();
      this.registerMethods();
   }

   private final void registerMethods() {
      this.registerMethod(UpdateCase.INSTANCE, new ServiceCaseService.registerMethods$1(this));
      this.registerMethod(CreateCase.INSTANCE, new ServiceCaseService.registerMethods$2(this));
      this.registerMethod(UpdateCaseServicePartner.INSTANCE, new ServiceCaseService.registerMethods$3(this));
      this.registerMethod(CaseExists.INSTANCE, new ServiceCaseService.registerMethods$4(this));
   }

   @NotNull
   public final Either<ErrorResult, Pair<SubscribableProgress, URI>> createCase(@NotNull CaseParameters parameters) {
      Intrinsics.checkNotNullParameter(parameters, "parameters");
      LOGGER.debug("Create service case requested");
      Either result;
      if (!this.permissionsService.hasPermissionNow(Permission.SERVICE_SERVICE_CASE_CREATE)) {
         result = Either.left(new Forbidden("Current user does not have the permission to create service cases."));
         Intrinsics.checkNotNullExpressionValue(result, "{\n      Either.left(Erro\u2026e service cases.\"))\n    }");
      } else {
         result = this.uploadAttachmentAndOpenBrowser(
               ServiceCaseService.UseCase.IBD_CREATE,
               parameters.getDealerReportJson(),
               parameters.getBctBbpData(),
               parameters.getMetaData(),
               parameters.getBrowseTo()
            )
            .mapRight(ServiceCaseService::createCase$lambda$0);
         Intrinsics.checkNotNullExpressionValue(result, "{\n      uploadAttachment\u2026st, second)\n      }\n    }");
      }

      return result;
   }

   @NotNull
   public final Either<ErrorResult, Pair<SubscribableProgress, URI>> updateCase(@NotNull CaseParameters parameters) {
      Intrinsics.checkNotNullParameter(parameters, "parameters");
      LOGGER.debug("Update service case requested");
      Either result;
      if (!this.permissionsService.hasPermissionNow(Permission.SERVICE_SERVICE_CASE_UPDATE)) {
         result = Either.left(new Forbidden("Current user does not have the permission to update service cases."));
         Intrinsics.checkNotNullExpressionValue(result, "{\n      Either.left(Erro\u2026e service cases.\"))\n    }");
      } else {
         result = this.uploadAttachmentAndOpenBrowser(
               ServiceCaseService.UseCase.IBD_UPDATE,
               parameters.getDealerReportJson(),
               parameters.getBctBbpData(),
               parameters.getMetaData(),
               parameters.getBrowseTo()
            )
            .mapRight(ServiceCaseService::updateCase$lambda$1);
         Intrinsics.checkNotNullExpressionValue(result, "{\n      uploadAttachment\u2026st, second)\n      }\n    }");
      }

      return result;
   }

   @NotNull
   public final Either<ErrorResult, String> caseExists(@NotNull String id) {
      Intrinsics.checkNotNullParameter(id, "id");
      LOGGER.debug("Checking whether case with id {} exists", id);
      RoleType currentRole = this.getBus().read(CurrentRole.INSTANCE);
      if (RoleType.SP != currentRole) {
         LOGGER.error("This function is reserved for service partners.");
         Either forbiddenResult = Either.left(new Forbidden("This function is reserved for service partners."));
         Intrinsics.checkNotNullExpressionValue(forbiddenResult, "left(ErrorResult.Forbidd\u2026ROR_MESSAGE_ROLE_NOT_SP))");
         return forbiddenResult;
      }

      if (!ServiceCaseIdValidationUtils.isValidCaseId(id)) {
         String msg = "Given case id " + id + " is invalid";
         Either invalidCaseIdResult = Either.left(new InvalidCaseId(msg));
         Intrinsics.checkNotNullExpressionValue(invalidCaseIdResult, "left(ServiceCaseServiceA\u2026rrors.InvalidCaseId(msg))");
         return invalidCaseIdResult;
      }

      CaseExistsResponse result = this.cloudFacade.caseExists(id);
      if (result instanceof CaseExistsResponseError) {
         String msg = "Error checking existence of case with id " + id;
         LOGGER.error(msg);
         Either httpErrorResult = Either.left(new HttpError(msg));
         Intrinsics.checkNotNullExpressionValue(httpErrorResult, "left(ServiceCaseServiceA\u2026ss.Errors.HttpError(msg))");
         return httpErrorResult;
      }

      com.bosch.ebike.diagnostic.base.domain.obc.service.obc.servicecase.CloudServiceCaseFacade.CaseExists caseExists = (com.bosch.ebike.diagnostic.base.domain.obc.service.obc.servicecase.CloudServiceCaseFacade.CaseExists)result;
      if ((com.bosch.ebike.diagnostic.base.domain.obc.service.obc.servicecase.CloudServiceCaseFacade.CaseExists)result != null) {
         String rawSalesForceId = caseExists.getSalesforceId();
         if (rawSalesForceId != null) {
            String salesForceId = rawSalesForceId;
            LOGGER.info("Successfully found service case with id {} (internal id {})", id, salesForceId);
            Either rightResult = Either.right(salesForceId);
            Intrinsics.checkNotNullExpressionValue(rightResult, "right(salesForceId)");
            return rightResult;
         }
      }

      Either nullCaseIdResult = Either.left(new InvalidCaseId("Case id is null"));
      Intrinsics.checkNotNullExpressionValue(nullCaseIdResult, "left(\n      ServiceCaseS\u2026aseId(\"Case id is null\"))");
      return nullCaseIdResult;
   }

   @NotNull
   public final Either<ErrorResult, Pair<SubscribableProgress, URI>> updateCaseServicePartner(@NotNull UpdateCaseSpParameters parameters) {
      Intrinsics.checkNotNullParameter(parameters, "parameters");
      String id = parameters.getId();
      String dealerReportJson = parameters.getDealerReportJson();
      ThrowingConsumer browseTo = parameters.getBrowseTo();
      Map bctBbpDetailsData = parameters.getBctBbpData();
      Map metaData = parameters.getMetaData();
      RoleType currentRole = this.getBus().read(CurrentRole.INSTANCE);
      if (RoleType.SP != currentRole) {
         LOGGER.error("This function is reserved for service partners.");
         Either forbiddenResult = Either.left(new Forbidden("This function is reserved for service partners."));
         Intrinsics.checkNotNullExpressionValue(forbiddenResult, "left(ErrorResult.Forbidd\u2026ROR_MESSAGE_ROLE_NOT_SP))");
         return forbiddenResult;
      } else if (!ServiceCaseIdValidationUtils.isValidSalesForceId(id)) {
         String format = "Given internal id %s is invalid";
         Object[] args = new Object[]{id};
         args = args;
         String formattedMsg = String.format(format, Arrays.copyOf(args, args.length));
         Intrinsics.checkNotNullExpressionValue(formattedMsg, "format(format, *args)");
         String msg = formattedMsg;
         LOGGER.error(msg);
         Either invalidCaseIdResult = Either.left(new InvalidCaseId(msg));
         Intrinsics.checkNotNullExpressionValue(invalidCaseIdResult, "left(ServiceCaseServiceA\u2026rrors.InvalidCaseId(msg))");
         return invalidCaseIdResult;
      } else {
         Either attachmentResult = this.uploadAttachmentAndOpenBrowser(
            ServiceCaseService.UseCase.SP_UPDATE, dealerReportJson, bctBbpDetailsData, metaData, browseTo
         );
         if (attachmentResult.isLeft()) {
            LOGGER.error("Error creating attachment {}", attachmentResult.getLeft());
            Either coercedLeft = attachmentResult.coerceLeft();
            Intrinsics.checkNotNullExpressionValue(coercedLeft, "attachmentResult.coerceLeft()");
            return coercedLeft;
         } else {
            Triple attachmentTriple = (Triple)attachmentResult.getRight();
            SubscribableProgress uploadProgress = (SubscribableProgress)attachmentTriple.component1();
            UUID attachmentId = (UUID)attachmentTriple.component3();
            if (attachmentId == null) {
               Either nullAttachmentIdResult = Either.left(new ErrorMessage("Attachment ID is null"));
               Intrinsics.checkNotNullExpressionValue(nullAttachmentIdResult, "left(ErrorResult.ErrorMe\u2026\"Attachment ID is null\"))");
               return nullAttachmentIdResult;
            } else {
               SubscribableProgress updateCaseProgress = new SubscribableProgress();
               Supplier[] overallProgress = new Supplier[]{
                  () -> ServiceCaseService.updateCaseServicePartner$lambda$2(uploadProgress), () -> ServiceCaseService.updateCaseServicePartner$lambda$3(updateCaseProgress)
               };
               List progresses = CollectionsKt.listOf(overallProgress);
               SubscribableProgress overallProgressx = SubscribableProgress.chain(progresses);
               uploadProgress.subscribeAndReadCompleted(x$0 -> ServiceCaseService.updateCaseServicePartner$lambda$4(updateCaseProgress, this, id, attachmentId, x$0));
               uploadProgress.subscribeAndReadAborted(x$0 -> ServiceCaseService.updateCaseServicePartner$lambda$5(updateCaseProgress, (ErrorResult)x$0));
               LOGGER.info("Successfully updated service case with id {}", id);
               Pair pair = new Pair<>(overallProgressx, (URI)null);
               Either rightResult = Either.right(pair);
               Intrinsics.checkNotNullExpressionValue(rightResult, "right(pair)");
               return rightResult;
            }
         }
      }
   }

   @NotNull
   public Either<ErrorResult, Triple<SubscribableProgress, URI, UUID>> uploadAttachmentAndOpenBrowser(
      @NotNull ServiceCaseService.UseCase useCase,
      @Nullable String dealerReportJson,
      @Nullable Map<String, ? extends Object> bctBbpData,
      @Nullable Map<String, ? extends Object> metaData,
      @NotNull ThrowingConsumer<URI> browseTo
   ) {
      Intrinsics.checkNotNullParameter(useCase, "useCase");
      Intrinsics.checkNotNullParameter(browseTo, "browseTo");
      RoleType currentRole = this.getBus().read(CurrentRole.INSTANCE);
      if (!this.isValidRoleForUseCase(currentRole, useCase)) {
         String format = "Attempted to create/update ticket with role %s";
         Object[] args = new Object[]{currentRole};
         args = args;
         String formattedMsg = String.format(format, Arrays.copyOf(args, args.length));
         Intrinsics.checkNotNullExpressionValue(formattedMsg, "format(format, *args)");
         String msg = formattedMsg;
         LOGGER.error(msg);
         Either forbiddenResult = Either.left(new Forbidden(msg));
         Intrinsics.checkNotNullExpressionValue(forbiddenResult, "left(ErrorResult.Forbidden(msg))");
         return forbiddenResult;
      }

      File zipFile = this.attachmentGenerator.createBikeDataAndLogsZip(dealerReportJson, (Map)bctBbpData, (Map)metaData);
      if (zipFile == null) {
         LOGGER.error("Zip file was null");
         Either zipFailedResult = Either.left(new ErrorMessage("Failed to create zip file to attach!"));
         Intrinsics.checkNotNullExpressionValue(zipFailedResult, "left(ErrorResult.ErrorMe\u2026E_ATTACHMENT_ZIP_FAILED))");
         return zipFailedResult;
      }

      AttachmentResponse response = this.cloudFacade.createAttachmentInBackend(zipFile);
      Attachment attachment = response != null ? response.getResponse() : null;
      if (attachment == null) {
         LOGGER.error("Response was null");
         this.deleteParentDirectoryOf(zipFile);
         Either attachmentFailedResult = Either.left(new ErrorMessage("Failed to create attachment on backend!"));
         Intrinsics.checkNotNullExpressionValue(attachmentFailedResult, "left(ErrorResult.ErrorMe\u2026E_ADD_ATTACHMENT_FAILED))");
         return attachmentFailedResult;
      }

      URI uploadUrl;
      try {
         uploadUrl = this.buildBrowseToUri(attachment, useCase);
      } catch (URISyntaxException e) {
         LOGGER.error("Redirection URL is invalid: {}", e.getMessage());
         this.deleteParentDirectoryOf(zipFile);
         Either invalidUrlResult = Either.left(new ErrorMessage("Redirected URL is invalid!"));
         Intrinsics.checkNotNullExpressionValue(invalidUrlResult, "left(ErrorResult.ErrorMe\u2026_REDIRECTED_URL_INVALID))");
         return invalidUrlResult;
      } catch (NullPointerException e) {
         LOGGER.error("Redirection URL is invalid: {}", e.getMessage());
         this.deleteParentDirectoryOf(zipFile);
         Either invalidUrlResult = Either.left(new ErrorMessage("Redirected URL is invalid!"));
         Intrinsics.checkNotNullExpressionValue(invalidUrlResult, "left(ErrorResult.ErrorMe\u2026_REDIRECTED_URL_INVALID))");
         return invalidUrlResult;
      }

      URI browseToCreateCaseUri = uploadUrl;
      String rawUploadUrl = attachment.getUploadUrl();
      if (rawUploadUrl == null) {
         Either nullUploadUrlResult = Either.left(new ErrorMessage("upload URL is null"));
         Intrinsics.checkNotNullExpressionValue(nullUploadUrlResult, "left(ErrorResult.ErrorMe\u2026ge(\"upload URL is null\"))");
         return nullUploadUrlResult;
      } else {
         String uploadUrlx = rawUploadUrl;
         SubscribableProgress subscribableProgress = this.uploadFile(uploadUrlx, zipFile);
         subscribableProgress.subscribeAndReadCompleted(x$0 -> ServiceCaseService.uploadAttachmentAndOpenBrowser$lambda$7(this, zipFile, browseToCreateCaseUri, browseTo, x$0));
         subscribableProgress.subscribeAndReadAborted(x$0 -> ServiceCaseService.uploadAttachmentAndOpenBrowser$lambda$8(this, zipFile, (ErrorResult)x$0));
         UUID attachmentId = response.getAttachmentId();
         Triple result = new Triple<>(subscribableProgress, browseToCreateCaseUri, attachmentId);
         Either rightResult = Either.right(result);
         Intrinsics.checkNotNullExpressionValue(rightResult, "right(result)");
         return rightResult;
      }
   }

   public static Either uploadAttachmentAndOpenBrowser$default(
      ServiceCaseService service, ServiceCaseService.UseCase useCase, String dealerReportJson, Map bctBbpData, Map metaData, ThrowingConsumer browseTo, int mask, Object marker
   ) {
      if (marker != null) {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: uploadAttachmentAndOpenBrowser");
      }

      if ((mask & 2) != 0) {
         dealerReportJson = null;
      }

      return service.uploadAttachmentAndOpenBrowser(useCase, dealerReportJson, bctBbpData, metaData, browseTo);
   }

   private final boolean isValidRoleForUseCase(RoleType currentRole, ServiceCaseService.UseCase useCase) {
      return useCase == ServiceCaseService.UseCase.SP_UPDATE ? currentRole == RoleType.SP : currentRole == RoleType.IBD;
   }

   private final void deleteParentDirectoryOf(File zipFile) {
      if (!this.settings.get(Setting.ServiceCaseKeepTemporaryFiles) && zipFile != null && zipFile.exists() && !zipFile.isDirectory()) {
         File tempDir = zipFile.getParentFile();
         if (tempDir != null) {
            File[] filesInTempDir = Objects.requireNonNullElse(tempDir.listFiles(), new File[0]);
            Stream.of(Arrays.copyOf(filesInTempDir, filesInTempDir.length)).forEach(ServiceCaseService::deleteParentDirectoryOf$lambda$9);

            try {
               Files.delete(tempDir.toPath());
            } catch (IOException e) {
               LOGGER.error("Failed to delete service case temporary directory {}: {}", zipFile.getParentFile(), e.getMessage());
            }
         }
      }
   }

   @NotNull
   public SubscribableProgress uploadFile(@NotNull String uploadUrl, @NotNull File zipFile) {
      Intrinsics.checkNotNullParameter(uploadUrl, "uploadUrl");
      Intrinsics.checkNotNullParameter(zipFile, "zipFile");
      SubscribableProgress uploadProgress = this.httpHelper.uploadFileAsync(uploadUrl, zipFile, "application/zip");
      Intrinsics.checkNotNullExpressionValue(uploadProgress, "httpHelper.uploadFileAsy\u2026pFile, \"application/zip\")");
      return uploadProgress;
   }

   @Nullable
   public final URI buildBrowseToUri(@NotNull Attachment attachment, @NotNull ServiceCaseService.UseCase useCase) throws URISyntaxException {
      Intrinsics.checkNotNullParameter(attachment, "attachment");
      Intrinsics.checkNotNullParameter(useCase, "useCase");
      boolean useEmbeddedBrowser = this.settings.get(Setting.EnableEmbeddedBrowser);
      ExternalSystemUrl externalSystemUrlValue = this.getExternalSystemUrl(useCase, useEmbeddedBrowser);
      if (externalSystemUrlValue == null) {
         return null;
      }

      ExternalSystemUrl externalSystemUrl = externalSystemUrlValue;
      Pair[] uriString = new Pair[1];
      Pair transactionIdPair;
      String transactionId = attachment.getTransactionId();
      if (transactionId == null) {
         transactionId = "";
      }

      transactionIdPair = new Pair("transactionId", transactionId);
      uriString[0] = transactionIdPair;
      Map params = MapsKt.mutableMapOf(uriString);
      if (useEmbeddedBrowser) {
         Map mutableParams = params;
         String langParameter = "lang";
         BdLanguage language = this.settings.get(Setting.Language);
         if (language == null) {
            language = DEFAULT_LANGUAGE;
         }

         String languageTag = language.getLanguageTag();
         Intrinsics.checkNotNullExpressionValue(languageTag, "settings[Setting.Languag\u2026ULT_LANGUAGE).languageTag");
         String languageTagValue = languageTag;
         mutableParams.put(langParameter, languageTagValue);
      }

      String urlString;
      try {
         urlString = this.buildServiceCaseUrl(externalSystemUrl, params).toString();
      } catch (MalformedURLException e) {
         // Kotlin kennt keine gepr\u00fcften Ausnahmen: buildBrowseToUri deklariert (wie im Bytecode) nur
         // URISyntaxException - MalformedURLException wird unver\u00e4ndert weitergereicht (sneakyThrow).
         throw ServiceCaseService.<RuntimeException>uri$sneakyThrow(e);
      }

      Intrinsics.checkNotNullExpressionValue(urlString, "buildServiceCaseUrl(exte\u2026emUrl, params).toString()");
      String uriStringx = urlString;
      return uri$init(uriStringx);
   }

   private final ExternalSystemUrl getExternalSystemUrl(ServiceCaseService.UseCase useCase, boolean useEmbeddedBrowser) {
      ExternalSystemUrl externalSystemUrl;
      if (useEmbeddedBrowser) {
         switch (ServiceCaseService.WhenMappings.$EnumSwitchMapping$0[useCase.ordinal()]) {
            case 1:
               externalSystemUrl = ExternalSystemUrl.SERVICE_CASE_CREATE_EMBEDDED;
               break;
            case 2:
               externalSystemUrl = ExternalSystemUrl.SERVICE_CASE_UPDATE_EMBEDDED;
               break;
            case 3:
               externalSystemUrl = null;
               break;
            default:
               throw new NoWhenBranchMatchedException();
         }
      } else {
         switch (ServiceCaseService.WhenMappings.$EnumSwitchMapping$0[useCase.ordinal()]) {
            case 1:
               externalSystemUrl = ExternalSystemUrl.SERVICE_CASE_CREATE_IBD;
               break;
            case 2:
               externalSystemUrl = ExternalSystemUrl.SERVICE_CASE_UPDATE_IBD;
               break;
            case 3:
               externalSystemUrl = null;
               break;
            default:
               throw new NoWhenBranchMatchedException();
         }
      }

      return externalSystemUrl;
   }

   private final URL buildServiceCaseUrl(ExternalSystemUrl externalSystemUrl, Map<String, String> parameters) throws MalformedURLException, URISyntaxException {
      URIBuilder builder = new URIBuilder();
      ExternalSystemUrlFromJson urlObject = this.loadUrlOrThrow(externalSystemUrl);
      builder.setScheme(urlObject.getScheme());
      builder.setHost(urlObject.getHost());
      builder.setPath(urlObject.getPath());
      Map<String, String> $this$forEach$iv = parameters;

      for (Entry<String, String> element$iv : $this$forEach$iv.entrySet()) {
         Entry entry = element$iv;
         String key = (String)entry.getKey();
         String value = (String)entry.getValue();
         builder.addParameter(key, value);
      }

      URL url = builder.build().toURL();
      Intrinsics.checkNotNullExpressionValue(url, "builder.build().toURL()");
      return url;
   }

   @NotNull
   protected final ExternalSystemUrlFromJson loadUrlOrThrow(@NotNull ExternalSystemUrl systemUrl) throws URISyntaxException {
      Intrinsics.checkNotNullParameter(systemUrl, "systemUrl");
      Either urlObjectEither = this.getBus().rpcSync(GetUrlObject.INSTANCE, new Pair<>(systemUrl, UrlFileLookupMode.USE_RESOURCES_DEFINED_IN_SETTINGS));
      if (urlObjectEither.isLeft()) {
         throw new URISyntaxException("<URL missing>", "Error loading URL to " + systemUrl);
      }

      Object urlObject = urlObjectEither.getRight();
      Intrinsics.checkNotNullExpressionValue(urlObject, "urlObjectEither.right");
      return (ExternalSystemUrlFromJson)urlObject;
   }

   private static final Pair createCase$lambda$0(Triple<SubscribableProgress, URI, UUID> triple) {
      SubscribableProgress first = triple.component1();
      URI second = triple.component2();
      return new Pair<>(first, second);
   }

   private static final Pair updateCase$lambda$1(Triple<SubscribableProgress, URI, UUID> triple) {
      SubscribableProgress first = triple.component1();
      URI second = triple.component2();
      return new Pair<>(first, second);
   }

   private static final SubscribableProgress updateCaseServicePartner$lambda$2(SubscribableProgress $uploadProgress) {
      Intrinsics.checkNotNullParameter($uploadProgress, "$uploadProgress");
      return $uploadProgress;
   }

   private static final SubscribableProgress updateCaseServicePartner$lambda$3(SubscribableProgress $updateCaseProgress) {
      Intrinsics.checkNotNullParameter($updateCaseProgress, "$updateCaseProgress");
      return $updateCaseProgress;
   }

   private static final void updateCaseServicePartner$lambda$4(
      SubscribableProgress $updateCaseProgress, ServiceCaseService this$0, String $id, UUID $attachmentId, boolean isCompleted
   ) {
      Intrinsics.checkNotNullParameter($updateCaseProgress, "$updateCaseProgress");
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($id, "$id");
      if (Intrinsics.areEqual(Boolean.TRUE, isCompleted) && !$updateCaseProgress.isAborted()) {
         UpdateCaseSpResponse result = this$0.cloudFacade.updateCaseSp($id, $attachmentId);
         if (result instanceof UpdateCaseSpResponseError) {
            String msg = "Error updating service case " + $id;
            LOGGER.error(msg);
            $updateCaseProgress.setAbortedReason(new HttpError(msg));
         } else {
            LOGGER.info("Successfully updated case with id {}", $id);
            $updateCaseProgress.setProgress(1.0);
            $updateCaseProgress.setCompleted(true);
         }
      }
   }

   private static final void updateCaseServicePartner$lambda$5(SubscribableProgress $updateCaseProgress, ErrorResult aborted) {
      Intrinsics.checkNotNullParameter($updateCaseProgress, "$updateCaseProgress");
      if (aborted != null) {
         $updateCaseProgress.setAbortedReason(new ErrorMessage("Upload was aborted"));
      }
   }

   private static final void uploadAttachmentAndOpenBrowser$lambda$7(
      ServiceCaseService this$0, File $zipFile, URI $browseToCreateCaseUri, ThrowingConsumer $browseTo, boolean completed
   ) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($browseTo, "$browseTo");

      try {
         if (Intrinsics.areEqual(Boolean.TRUE, completed)) {
            this$0.deleteParentDirectoryOf($zipFile);
            if ($browseToCreateCaseUri != null) {
               URI it = $browseToCreateCaseUri;
               $browseTo.accept(it);
            }
         }
      } catch (Exception e) {
         LOGGER.warn("Failed to open browser", e);
      }
   }

   private static final void uploadAttachmentAndOpenBrowser$lambda$8(ServiceCaseService this$0, File $zipFile, ErrorResult errorResult) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      if (errorResult != null) {
         this$0.deleteParentDirectoryOf($zipFile);
      }
   }

   private static final void deleteParentDirectoryOf$lambda$9(File file) {
      Intrinsics.checkNotNullParameter(file, "file");

      try {
         Files.delete(file.toPath());
      } catch (IOException e) {
         LOGGER.error("Failed to delete service case temporary file {}: {}", file, e.getMessage());
      }
   }

   public static final BdLanguage access$getDEFAULT_LANGUAGE$cp() {
      return DEFAULT_LANGUAGE;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0086T\u00a2\u0006\u0002\n\u0000R\u0018\u0010\f\u001a\n \u000e*\u0004\u0018\u00010\r0\r8\u0004X\u0085\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\bX\u0084T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\bX\u0084T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicecase/ServiceCaseService$Companion;",
            "",
            "()V",
            "DEFAULT_LANGUAGE",
            "Lcom/bosch/ebike/diagnostic/common/common/language/BdLanguage;",
            "getDEFAULT_LANGUAGE",
            "()Lcom/bosch/ebike/diagnostic/common/common/language/BdLanguage;",
            "ERROR_MESSAGE_ADD_ATTACHMENT_FAILED",
            "",
            "ERROR_MESSAGE_CREATE_ATTACHMENT_ZIP_FAILED",
            "ERROR_MESSAGE_REDIRECTED_URL_INVALID",
            "ERROR_MESSAGE_ROLE_NOT_SP",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "QUERY_PARAMETER_LANGUAGE",
            "QUERY_PARAMETER_TRANSACTION_ID",
            "bdp-domain"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      protected final BdLanguage getDEFAULT_LANGUAGE() {
         return ServiceCaseService.access$getDEFAULT_LANGUAGE$cp();
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicecase/ServiceCaseService$UseCase;",
            "",
            "(Ljava/lang/String;I)V",
            "IBD_CREATE",
            "IBD_UPDATE",
            "SP_UPDATE",
            "bdp-domain"
      }
   )
   public enum UseCase {
      IBD_CREATE,
      IBD_UPDATE,
      SP_UPDATE;

      private static final ServiceCaseService.UseCase[] $VALUES = $values();

      private static final ServiceCaseService.UseCase[] $values() {
         return new ServiceCaseService.UseCase[]{IBD_CREATE, IBD_UPDATE, SP_UPDATE};
      }
   }

   // Kotlin kennt keine geprüften Ausnahmen: new URI(...) wirft URISyntaxException unverändert weiter (sneakyThrow)
   private static java.net.URI uri$init(String uri) {
      try {
         return new java.net.URI(uri);
      } catch (java.net.URISyntaxException e) {
         throw uri$sneakyThrow(e);
      }
   }

   @SuppressWarnings("unchecked")
   private static <E extends Throwable> E uri$sneakyThrow(Throwable e) throws E {
      throw (E)e;
   }

   // REKONSTRUIERT aus Bytecode: synthetische Kotlin-Funktionsreferenz ServiceCaseService::updateCase (fehlte im Decompilat)
   static final class registerMethods$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1 {
      registerMethods$1(Object p0) {
         super(1, p0, com.bosch.ebike.diagnostic.bdp.domain.service.servicecase.ServiceCaseService.class, "updateCase", "updateCase(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/crm/ServiceCaseServiceAddress$CaseParameters;)Lcom/bosch/ebike/diagnostic/common/common/either/Either;", 0);
      }

      public final com.bosch.ebike.diagnostic.common.common.either.Either invoke(com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.crm.ServiceCaseServiceAddress.CaseParameters p0) {
         kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "p0");
         return ((com.bosch.ebike.diagnostic.bdp.domain.service.servicecase.ServiceCaseService)this.receiver).updateCase(p0);
      }

      // Brückenmethode wie im Kotlin-Bytecode
      public Object invoke(Object p1) {
         return this.invoke((com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.crm.ServiceCaseServiceAddress.CaseParameters)p1);
      }
   }

   // REKONSTRUIERT aus Bytecode: synthetische Kotlin-Funktionsreferenz ServiceCaseService::createCase (fehlte im Decompilat)
   static final class registerMethods$2 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1 {
      registerMethods$2(Object p0) {
         super(1, p0, com.bosch.ebike.diagnostic.bdp.domain.service.servicecase.ServiceCaseService.class, "createCase", "createCase(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/crm/ServiceCaseServiceAddress$CaseParameters;)Lcom/bosch/ebike/diagnostic/common/common/either/Either;", 0);
      }

      public final com.bosch.ebike.diagnostic.common.common.either.Either invoke(com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.crm.ServiceCaseServiceAddress.CaseParameters p0) {
         kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "p0");
         return ((com.bosch.ebike.diagnostic.bdp.domain.service.servicecase.ServiceCaseService)this.receiver).createCase(p0);
      }

      // Brückenmethode wie im Kotlin-Bytecode
      public Object invoke(Object p1) {
         return this.invoke((com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.crm.ServiceCaseServiceAddress.CaseParameters)p1);
      }
   }

   // REKONSTRUIERT aus Bytecode: synthetische Kotlin-Funktionsreferenz ServiceCaseService::updateCaseServicePartner (fehlte im Decompilat)
   static final class registerMethods$3 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1 {
      registerMethods$3(Object p0) {
         super(1, p0, com.bosch.ebike.diagnostic.bdp.domain.service.servicecase.ServiceCaseService.class, "updateCaseServicePartner", "updateCaseServicePartner(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/crm/ServiceCaseServiceAddress$UpdateCaseSpParameters;)Lcom/bosch/ebike/diagnostic/common/common/either/Either;", 0);
      }

      public final com.bosch.ebike.diagnostic.common.common.either.Either invoke(com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.crm.ServiceCaseServiceAddress.UpdateCaseSpParameters p0) {
         kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "p0");
         return ((com.bosch.ebike.diagnostic.bdp.domain.service.servicecase.ServiceCaseService)this.receiver).updateCaseServicePartner(p0);
      }

      // Brückenmethode wie im Kotlin-Bytecode
      public Object invoke(Object p1) {
         return this.invoke((com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.crm.ServiceCaseServiceAddress.UpdateCaseSpParameters)p1);
      }
   }

   // REKONSTRUIERT aus Bytecode: synthetische Kotlin-Funktionsreferenz ServiceCaseService::caseExists (fehlte im Decompilat)
   static final class registerMethods$4 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1 {
      registerMethods$4(Object p0) {
         super(1, p0, com.bosch.ebike.diagnostic.bdp.domain.service.servicecase.ServiceCaseService.class, "caseExists", "caseExists(Ljava/lang/String;)Lcom/bosch/ebike/diagnostic/common/common/either/Either;", 0);
      }

      public final com.bosch.ebike.diagnostic.common.common.either.Either invoke(String p0) {
         kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "p0");
         return ((com.bosch.ebike.diagnostic.bdp.domain.service.servicecase.ServiceCaseService)this.receiver).caseExists(p0);
      }

      // Brückenmethode wie im Kotlin-Bytecode
      public Object invoke(Object p1) {
         return this.invoke((String)p1);
      }
   }
}
