package com.bosch.ebike.diagnostic.base.domain.obc.service.obc.servicecase;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.crm.ServiceCaseServiceAddress;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.ExternalSystemUrl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.UrlFileLookupMode;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.api.ServiceCaseConfiguration;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.api.ServiceCaseSpConfiguration;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.base.ApiConfiguration;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.base.HttpServiceLegacy;
import com.bosch.ebike.diagnostic.communication.servicecase.client.apiPackage.AttachmentApi;
import com.bosch.ebike.diagnostic.communication.servicecase.client.modelPackage.AttachmentDTO;
import com.bosch.ebike.diagnostic.communication.servicecase.client.modelPackage.AttachmentResponse;
import com.bosch.ebike.diagnostic.communication.servicecase.client.modelPackage.AttachmentDTO.Category;
import com.bosch.ebike.diagnostic.communication.servicecase.client.modelPackage.AttachmentDTO.Origin;
import com.bosch.ebike.diagnostic.communication.servicecaseSP.client.apiPackage.CaseApi;
import com.bosch.ebike.diagnostic.communication.servicecaseSP.client.invokerPackage.infrastructure.ClientException;
import com.bosch.ebike.diagnostic.communication.servicecaseSP.client.invokerPackage.infrastructure.ServerException;
import com.bosch.ebike.diagnostic.communication.servicecaseSP.client.modelPackage.Case;
import com.bosch.ebike.diagnostic.communication.servicecaseSP.client.modelPackage.CaseCollectionResponse;
import com.google.inject.Inject;
import java.io.File;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0016\u0018\u0000 52\u00020\u0001:\b12345678B\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0014\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\u000e\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0014J\u001c\u0010 \u001a\u00020!2\u0006\u0010\u0015\u001a\u00020\u00162\n\u0010\"\u001a\u00060#j\u0002`$H\u0002J \u0010%\u001a\u00020&2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010'\u001a\u00020(2\u0006\u0010\"\u001a\u00020)H\u0002J\b\u0010*\u001a\u00020\u001cH\u0002J\b\u0010+\u001a\u00020\u001cH\u0002J\u0012\u0010,\u001a\u00020\u001c2\b\u0010-\u001a\u0004\u0018\u00010\u0016H\u0016J\u0010\u0010.\u001a\u00020\u001c2\b\u0010-\u001a\u0004\u0018\u00010\u0016J\u001a\u0010/\u001a\u0004\u0018\u0001002\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010'\u001a\u00020(H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.\u00a2\u0006\u0002\n\u0000R\u001e\u0010\u0007\u001a\u00020\b8\u0004@\u0004X\u0085.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\r\u001a\u00020\u000e8\u0004@\u0004X\u0085.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012\u00a8\u00069",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/servicecase/CloudServiceCaseFacade;",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/base/HttpServiceLegacy;",
         "()V",
         "attachmentApi",
         "Lcom/bosch/ebike/diagnostic/communication/servicecase/client/apiPackage/AttachmentApi;",
         "caseApi",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/apiPackage/CaseApi;",
         "config",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/api/ServiceCaseConfiguration;",
         "getConfig",
         "()Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/api/ServiceCaseConfiguration;",
         "setConfig",
         "(Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/api/ServiceCaseConfiguration;)V",
         "spConfig",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/api/ServiceCaseSpConfiguration;",
         "getSpConfig",
         "()Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/api/ServiceCaseSpConfiguration;",
         "setSpConfig",
         "(Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/api/ServiceCaseSpConfiguration;)V",
         "caseExists",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/servicecase/CloudServiceCaseFacade$CaseExistsResponse;",
         "caseId",
         "",
         "createAttachmentInBackend",
         "Lcom/bosch/ebike/diagnostic/communication/servicecase/client/modelPackage/AttachmentResponse;",
         "file",
         "Ljava/io/File;",
         "doInit",
         "",
         "getConfigurations",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/base/ApiConfiguration;",
         "handleCaseExistsError",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/servicecase/CloudServiceCaseFacade$CaseExistsResponseError;",
         "e",
         "Ljava/lang/RuntimeException;",
         "Lkotlin/RuntimeException;",
         "handleUpdateCaseSpError",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/servicecase/CloudServiceCaseFacade$UpdateCaseSpResponseError;",
         "attachmentId",
         "Ljava/util/UUID;",
         "",
         "refreshAttachmentApiBasePath",
         "refreshCaseApiBasePath",
         "setBasePath",
         "basePath",
         "setCaseApiBasePath",
         "updateCaseSp",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/servicecase/CloudServiceCaseFacade$UpdateCaseSpResponse;",
         "CaseDoesNotExist",
         "CaseExists",
         "CaseExistsResponse",
         "CaseExistsResponseError",
         "Companion",
         "UpdateCaseSpResponse",
         "UpdateCaseSpResponseError",
         "UpdateCaseSpResponseSuccess",
         "eds-domain-obc"
   }
)
public class CloudServiceCaseFacade extends HttpServiceLegacy {
   @NotNull
   public static final CloudServiceCaseFacade.Companion Companion = new CloudServiceCaseFacade.Companion(null);
   @Inject
   protected ServiceCaseConfiguration config;
   @Inject
   protected ServiceCaseSpConfiguration spConfig;
   private AttachmentApi attachmentApi;
   private CaseApi caseApi;
   @JvmField
   protected static final Logger LOGGER = LoggerFactory.getLogger(CloudServiceCaseFacade.class);
   @NotNull
   public static final String ERROR_MESSAGE_ADD_ATTACHMENT_FAILED = "Failed to create attachment on backend!";

   @Inject
   public CloudServiceCaseFacade() {
      super(ServiceCaseServiceAddress.INSTANCE, CollectionsKt.emptyList(), ExternalSystemUrl.SERVICE_CASE_ADD_ATTACHMENT);
   }

   @NotNull
   protected final ServiceCaseConfiguration getConfig() {
      if (this.config != null) {
         return this.config;
      }

      Intrinsics.throwUninitializedPropertyAccessException("config");
      return null;
   }

   protected final void setConfig(@NotNull ServiceCaseConfiguration $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.config = $set$$$;
   }

   @NotNull
   protected final ServiceCaseSpConfiguration getSpConfig() {
      if (this.spConfig != null) {
         return this.spConfig;
      }

      Intrinsics.throwUninitializedPropertyAccessException("spConfig");
      return null;
   }

   protected final void setSpConfig(@NotNull ServiceCaseSpConfiguration $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.spConfig = $set$$$;
   }

   @Override
   public void doInit() {
      super.doInit();
      this.refreshCaseApiBasePath();
   }

   @Nullable
   public CloudServiceCaseFacade.UpdateCaseSpResponse updateCaseSp(@NotNull String caseId, @NotNull UUID attachmentId) {
      Intrinsics.checkNotNullParameter(caseId, "caseId");
      Intrinsics.checkNotNullParameter(attachmentId, "attachmentId");
      this.refreshCaseApiBasePath();
      Case body = new Case(
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         CollectionsKt.listOf(attachmentId),
         null,
         -1,
         -1,
         -1,
         -1,
         -1,
         191,
         null
      );

      try {
         CaseApi var10000 = this.caseApi;
         if (this.caseApi == null) {
            Intrinsics.throwUninitializedPropertyAccessException("caseApi");
            var10000 = null;
         }

         String var10002 = this.getUserAgent();
         Intrinsics.checkNotNullExpressionValue(var10002, "userAgent");
         var10000.updateCase(caseId, var10002, body);
      } catch (ServerException e) {
         return this.handleUpdateCaseSpError(caseId, attachmentId, e);
      } catch (ClientException e) {
         return this.handleUpdateCaseSpError(caseId, attachmentId, e);
      } catch (Throwable e) {
         return this.handleUpdateCaseSpError(caseId, attachmentId, e);
      }

      return new CloudServiceCaseFacade.UpdateCaseSpResponseSuccess();
   }

   private final CloudServiceCaseFacade.UpdateCaseSpResponseError handleUpdateCaseSpError(String caseId, UUID attachmentId, Throwable e) {
      String msg = "Http error when trying to update case with id " + caseId + " for SP (attachmentId: " + attachmentId + "): " + e.getMessage();
      LOGGER.error(msg);
      return new CloudServiceCaseFacade.UpdateCaseSpResponseError();
   }

   @Nullable
   public CloudServiceCaseFacade.CaseExistsResponse caseExists(@NotNull String caseId) {
      Intrinsics.checkNotNullParameter(caseId, "caseId");
      this.refreshCaseApiBasePath();

      CloudServiceCaseFacade.CaseExistsResponse searchString;
      try {
         String searchStringx = "{\"caseNumber\":{\"$eq\":\"" + caseId + "\"}}";
         CaseApi var10000 = this.caseApi;
         if (this.caseApi == null) {
            Intrinsics.throwUninitializedPropertyAccessException("caseApi");
            var10000 = null;
         }

         String var10001 = this.getUserAgent();
         Intrinsics.checkNotNullExpressionValue(var10001, "userAgent");
         CaseCollectionResponse response = var10000.findCase(var10001, 1, null, null, searchStringx, null);
         List findings = response.getResponse();
         if (findings == null || findings.size() != 1) {
            LOGGER.error("Case with id {} not found.", caseId);
            return new CloudServiceCaseFacade.CaseDoesNotExist();
         }

         String var9 = ((Case)findings.get(0)).getId();
         Intrinsics.checkNotNull(var9);
         String salesForceId = var9;
         searchString = new CloudServiceCaseFacade.CaseExists(salesForceId);
      } catch (ServerException e) {
         searchString = this.handleCaseExistsError(caseId, e);
      } catch (ClientException e) {
         searchString = this.handleCaseExistsError(caseId, e);
      }

      return searchString;
   }

   private final CloudServiceCaseFacade.CaseExistsResponseError handleCaseExistsError(String caseId, RuntimeException e) {
      Object[] var4 = new Object[]{caseId, e.getMessage()};
      String msg = String.format("Http error when trying to check existence of case with id %s for SP : %s", var4);
      LOGGER.error(msg);
      return new CloudServiceCaseFacade.CaseExistsResponseError();
   }

   @Nullable
   public AttachmentResponse createAttachmentInBackend(@Nullable File file) {
      this.refreshAttachmentApiBasePath();
      AttachmentResponse response = null;
      if (file != null) {
         try {
            AttachmentDTO body = new AttachmentDTO(null, null, Origin.bdpTool, Category.diagnosticReport, file.getName(), 3, null);
            AttachmentApi var10000 = this.attachmentApi;
            if (this.attachmentApi == null) {
               Intrinsics.throwUninitializedPropertyAccessException("attachmentApi");
               var10000 = null;
            }

            String var10001 = this.getUserAgent();
            Intrinsics.checkNotNullExpressionValue(var10001, "userAgent");
            List responseList = var10000.addAttachment(var10001, CollectionsKt.listOf(body), true);
            if (responseList.size() == 1) {
               response = (AttachmentResponse)responseList.get(0);
            } else {
               LOGGER.error("Failed to create attachment on backend! ResponseList size was not 1: {}!", responseList);
            }
         } catch (com.bosch.ebike.diagnostic.communication.servicecase.client.invokerPackage.infrastructure.ServerException e) {
            LOGGER.error("Failed to create attachment on backend!Reason: Server error: {}", e.getMessage());
         } catch (ClientException e) {
            LOGGER.error("Failed to create attachment on backend!Reason: Client error: {}", e.getMessage());
         }
      }

      return response;
   }

   private final void refreshAttachmentApiBasePath() {
      this.setBasePathGetParameters(
         ExternalSystemUrl.SERVICE_CASE_ADD_ATTACHMENT,
         UrlFileLookupMode.USE_RESOURCES_DEFINED_IN_SETTINGS,
         x$0 -> CloudServiceCaseFacade.refreshAttachmentApiBasePath$lambda$0(this, (String)x$0)
      );
   }

   private final void refreshCaseApiBasePath() {
      this.setBasePathGetParameters(
         ExternalSystemUrl.SERVICE_CASE_SP, UrlFileLookupMode.USE_RESOURCES_DEFINED_IN_SETTINGS, x$0 -> CloudServiceCaseFacade.refreshCaseApiBasePath$lambda$1(this, (String)x$0)
      );
   }

   @Override
   public void setBasePath(@Nullable String basePath) {
      this.attachmentApi = this.getConfig().getAttachmentApi(basePath);
   }

   public final void setCaseApiBasePath(@Nullable String basePath) {
      this.caseApi = this.getSpConfig().getCaseApi(basePath);
   }

   @NotNull
   @Override
   protected List<ApiConfiguration> getConfigurations() {
      ApiConfiguration[] var1 = new ApiConfiguration[]{this.getConfig(), this.getSpConfig()};
      return CollectionsKt.listOf(var1);
   }

   private static final void refreshAttachmentApiBasePath$lambda$0(CloudServiceCaseFacade this$0, String attachmentApiBasePath) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      this$0.setBasePath(attachmentApiBasePath);
   }

   private static final void refreshCaseApiBasePath$lambda$1(CloudServiceCaseFacade this$0, String caseApiBasePath) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      this$0.setCaseApiBasePath(caseApiBasePath);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/servicecase/CloudServiceCaseFacade$CaseDoesNotExist;",
            "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/servicecase/CloudServiceCaseFacade$CaseExistsResponseError;",
            "()V",
            "eds-domain-obc"
      }
   )
   public static final class CaseDoesNotExist extends CloudServiceCaseFacade.CaseExistsResponseError {
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/servicecase/CloudServiceCaseFacade$CaseExists;",
            "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/servicecase/CloudServiceCaseFacade$CaseExistsResponse;",
            "salesforceId",
            "",
            "(Ljava/lang/String;)V",
            "getSalesforceId",
            "()Ljava/lang/String;",
            "eds-domain-obc"
      }
   )
   public static final class CaseExists implements CloudServiceCaseFacade.CaseExistsResponse {
      @NotNull
      private final String salesforceId;

      public CaseExists(@NotNull String salesforceId) {
         super();
         Intrinsics.checkNotNullParameter(salesforceId, "salesforceId");
         this.salesforceId = salesforceId;
      }

      @NotNull
      public final String getSalesforceId() {
         return this.salesforceId;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001\u00a8\u0006\u0002",
      d2 = {"Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/servicecase/CloudServiceCaseFacade$CaseExistsResponse;", "", "eds-domain-obc"}
   )
   public interface CaseExistsResponse {
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/servicecase/CloudServiceCaseFacade$CaseExistsResponseError;",
            "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/servicecase/CloudServiceCaseFacade$CaseExistsResponse;",
            "()V",
            "eds-domain-obc"
      }
   )
   public static class CaseExistsResponseError implements CloudServiceCaseFacade.CaseExistsResponse {
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u0018\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u00068\u0004X\u0085\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/servicecase/CloudServiceCaseFacade$Companion;",
            "",
            "()V",
            "ERROR_MESSAGE_ADD_ATTACHMENT_FAILED",
            "",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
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
      k = 1,
      xi = 48,
      d1 = "\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001\u00a8\u0006\u0002",
      d2 = {"Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/servicecase/CloudServiceCaseFacade$UpdateCaseSpResponse;", "", "eds-domain-obc"}
   )
   public interface UpdateCaseSpResponse {
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/servicecase/CloudServiceCaseFacade$UpdateCaseSpResponseError;",
            "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/servicecase/CloudServiceCaseFacade$UpdateCaseSpResponse;",
            "()V",
            "eds-domain-obc"
      }
   )
   public static final class UpdateCaseSpResponseError implements CloudServiceCaseFacade.UpdateCaseSpResponse {
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/servicecase/CloudServiceCaseFacade$UpdateCaseSpResponseSuccess;",
            "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/servicecase/CloudServiceCaseFacade$UpdateCaseSpResponse;",
            "()V",
            "eds-domain-obc"
      }
   )
   public static final class UpdateCaseSpResponseSuccess implements CloudServiceCaseFacade.UpdateCaseSpResponse {
   }
}
