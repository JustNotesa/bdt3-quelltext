package com.bosch.ebike.diagnostic.bdp.communication.adapter.ibdupdate;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.ExternalSystemUrl;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.api.ObcBes2Configuration;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.base.ApiConfiguration;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.base.HttpService;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2BikeComponent;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2BikeComponentMotor;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2ComponentFirmware;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2DuApplication;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2IbdUpdateFacade;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2IbdUpdateInstallationResultStatus;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2SoftwareComponentType;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.IbdUpdateReleaseSetBes2;
import com.bosch.ebike.diagnostic.base.domain.obc.service.urls.UrlProviderService;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.Interrupted;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.communication.obc.bes2.client.apiPackage.InstallationReportControllerApi;
import com.bosch.ebike.diagnostic.communication.obc.bes2.client.apiPackage.UpdateSetControllerApi;
import com.bosch.ebike.diagnostic.communication.obc.bes2.client.modelPackage.ApplicationRestModel1;
import com.bosch.ebike.diagnostic.communication.obc.bes2.client.modelPackage.InstallationReportApiRequest;
import com.bosch.ebike.diagnostic.communication.obc.bes2.client.modelPackage.InstallationReportApiRequestFailedCommand;
import com.bosch.ebike.diagnostic.communication.obc.bes2.client.modelPackage.JsonApiResourceUpdateSetRestModel;
import com.bosch.ebike.diagnostic.communication.obc.bes2.client.modelPackage.SoftwareComponentType;
import com.bosch.ebike.diagnostic.communication.obc.bes2.client.modelPackage.SoftwareRestModel;
import com.bosch.ebike.diagnostic.communication.obc.bes2.client.modelPackage.UpdateSetBikeComponent;
import com.bosch.ebike.diagnostic.communication.obc.bes2.client.modelPackage.UpdateSetJsonApiRequest;
import com.bosch.ebike.diagnostic.communication.obc.bes2.client.modelPackage.InstallationReportApiRequest.ErrorCause;
import com.bosch.ebike.diagnostic.communication.obc.bes2.client.modelPackage.InstallationReportApiRequest.Status;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2DuProductLine;
import com.vdurmont.semver4j.Semver;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinbruecke.KotlinBruecke;
import org.apache.commons.codec.binary.Base64;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u00a8\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0002\u0010\tJ\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0019H\u0002J2\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\r0\u001b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\r2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016JX\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\"0\u001b2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001e0\r2\b\u0010$\u001a\u0004\u0018\u00010 2\u0006\u0010%\u001a\u00020&2\u000e\u0010'\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\r2\b\u0010(\u001a\u0004\u0018\u00010 2\b\u0010)\u001a\u0004\u0018\u00010 H\u0016J\u0012\u0010*\u001a\u00020\"2\b\u0010+\u001a\u0004\u0018\u00010 H\u0016J\u0010\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u001eH\u0002J\u0015\u0010/\u001a\u0002002\u0006\u0010%\u001a\u00020&H\u0000\u00a2\u0006\u0002\b1J\f\u00102\u001a\u000203*\u000204H\u0002J\f\u00105\u001a\u000206*\u00020 H\u0002J\f\u00107\u001a\u000208*\u000209H\u0002J\f\u0010:\u001a\u00020 *\u000206H\u0002J\f\u0010;\u001a\u00020 *\u00020<H\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8TX\u0094\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006=",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/communication/adapter/ibdupdate/Bes2IbdUpdateFacadeImpl;",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/base/HttpService;",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/Bes2IbdUpdateFacade;",
         "config",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/api/ObcBes2Configuration;",
         "settings",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "urlProviderService",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/urls/UrlProviderService;",
         "(Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/api/ObcBes2Configuration;Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;Lcom/bosch/ebike/diagnostic/base/domain/obc/service/urls/UrlProviderService;)V",
         "api",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/apiPackage/UpdateSetControllerApi;",
         "configurations",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/base/ApiConfiguration;",
         "getConfigurations",
         "()Ljava/util/List;",
         "reportApi",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/apiPackage/InstallationReportControllerApi;",
         "fromObcComponent",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/IbdUpdateReleaseSetBes2;",
         "data",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/JsonApiResourceUpdateSetRestModel;",
         "fromObcComponentFirmware",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/Bes2ComponentFirmware;",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/SoftwareRestModel;",
         "getReleaseSets",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "components",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/Bes2BikeComponent;",
         "applicationId",
         "",
         "reportInstallationResult",
         "",
         "bikeBeforeUpdate",
         "applicationBeforeUpdate",
         "status",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/Bes2IbdUpdateInstallationResultStatus;",
         "bikeAfterUpdate",
         "applicationAfterUpdate",
         "msg",
         "setBasePath",
         "basePath",
         "toObcComponent",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/UpdateSetBikeComponent;",
         "bes2BikeComponent",
         "toObcStatus",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/InstallationReportApiRequest$Status;",
         "toObcStatus$bdp_communication_adapter",
         "fromObcApplication",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/Bes2DuApplication;",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/ApplicationRestModel1;",
         "fromObcProductCode",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType;",
         "fromObcType",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/Bes2SoftwareComponentType;",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/SoftwareComponentType;",
         "toObcProductCode",
         "toObcString",
         "Lcom/vdurmont/semver4j/Semver;",
         "bdp-communication-adapter"
   }
)
public class Bes2IbdUpdateFacadeImpl extends HttpService implements Bes2IbdUpdateFacade {
   // REKONSTRUIERT aus Bytecode (Kotlin-WhenMappings, von Vineflower ausgelassen)
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;
      public static final int[] $EnumSwitchMapping$1;

      static {
         int[] statusMapping = new int[com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2IbdUpdateInstallationResultStatus.values().length];
         statusMapping[com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2IbdUpdateInstallationResultStatus.UNKNOWN.ordinal()] = 1;
         statusMapping[com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2IbdUpdateInstallationResultStatus.SUCCESSFUL.ordinal()] = 2;
         statusMapping[com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2IbdUpdateInstallationResultStatus.ERROR_GENERAL.ordinal()] = 3;
         statusMapping[com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2IbdUpdateInstallationResultStatus.ERROR_NETWORK.ordinal()] = 4;
         statusMapping[com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2IbdUpdateInstallationResultStatus.ERROR_PRECONDITIONS.ordinal()] = 5;
         statusMapping[com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2IbdUpdateInstallationResultStatus.BDU_FAILED.ordinal()] = 6;
         statusMapping[com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2IbdUpdateInstallationResultStatus.BUI_FAILED.ordinal()] = 7;
         statusMapping[com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2IbdUpdateInstallationResultStatus.BAS_FAILED.ordinal()] = 8;
         statusMapping[com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2IbdUpdateInstallationResultStatus.BBP1_FAILED.ordinal()] = 9;
         statusMapping[com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2IbdUpdateInstallationResultStatus.BBP2_FAILED.ordinal()] = 10;
         $EnumSwitchMapping$0 = statusMapping;
         int[] componentTypeMapping = new int[com.bosch.ebike.diagnostic.communication.obc.bes2.client.modelPackage.SoftwareComponentType.values().length];
         componentTypeMapping[com.bosch.ebike.diagnostic.communication.obc.bes2.client.modelPackage.SoftwareComponentType.fLASHDRV.ordinal()] = 1;
         componentTypeMapping[com.bosch.ebike.diagnostic.communication.obc.bes2.client.modelPackage.SoftwareComponentType.aPP.ordinal()] = 2;
         componentTypeMapping[com.bosch.ebike.diagnostic.communication.obc.bes2.client.modelPackage.SoftwareComponentType.fRONTENDAPP.ordinal()] = 3;
         componentTypeMapping[com.bosch.ebike.diagnostic.communication.obc.bes2.client.modelPackage.SoftwareComponentType.bACKENDAPP.ordinal()] = 4;
         $EnumSwitchMapping$1 = componentTypeMapping;
      }
   }

   @NotNull
   private final ObcBes2Configuration config;
   @NotNull
   private final Settings settings;
   private UpdateSetControllerApi api;
   private InstallationReportControllerApi reportApi;

   @Inject
   public Bes2IbdUpdateFacadeImpl(@NotNull ObcBes2Configuration config, @NotNull Settings settings, @NotNull UrlProviderService urlProviderService) {
      super(CollectionsKt.emptyList(), ExternalSystemUrl.BES2_OBC_BASEPATH, urlProviderService);
      Intrinsics.checkNotNullParameter(config, "config");
      Intrinsics.checkNotNullParameter(settings, "settings");
      Intrinsics.checkNotNullParameter(urlProviderService, "urlProviderService");
      this.config = config;
      this.settings = settings;
   }

   @NotNull
   @Override
   protected List<ApiConfiguration> getConfigurations() {
      return CollectionsKt.listOf(this.config);
   }

   @Override
   public void setBasePath(@Nullable String basePath) {
      this.api = this.config.getUpdateSetApi(basePath);
      this.reportApi = this.config.getInstallationResultApi(basePath);
   }

   @NotNull
   @Override
   public Either<ErrorResult, List<IbdUpdateReleaseSetBes2>> getReleaseSets(
      @NotNull List<? extends Bes2BikeComponent> components, @Nullable String applicationId
   ) {
      Intrinsics.checkNotNullParameter(components, "components");
      AbstractService this_$iv = this;

      Either result;
      try {
         if (false) throw (InterruptedException)null; // Kotlin: ungeprüfte Ausnahme, kein Bytecode
         Iterable $this$map$iv = components;
         Iterable $i$f$mapx = $this$map$iv;
         var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

         for (Object item$iv$iv : $i$f$mapx) {
            Bes2BikeComponent item$iv$ivx = (Bes2BikeComponent)item$iv$iv;
            Collection obcComponents = destination$iv$iv;
            obcComponents.add(this.toObcComponent(item$iv$ivx));
         }

         List obcComponentList = (List)destination$iv$iv;
         String applicationIdValue = applicationId;
         List obcComponentListValue = obcComponentList;
         UpdateSetJsonApiRequest request = new UpdateSetJsonApiRequest(obcComponentListValue, applicationIdValue);
         String locale = this.settings.get(Setting.Language).getLanguageTag();
         UpdateSetControllerApi updateSetApi = this.api;
         if (this.api == null) {
            Intrinsics.throwUninitializedPropertyAccessException("api");
            updateSetApi = null;
         }

         Iterable $this$map$ivx = updateSetApi.updateSetsPost(this.getUserAgent(), request, locale).getData();
         Iterable releaseSets = $this$map$ivx;
         var destination$iv$ivx = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$ivx, 10));

         for (Object item$iv$iv : releaseSets) {
            JsonApiResourceUpdateSetRestModel updateSetResource = (JsonApiResourceUpdateSetRestModel)item$iv$iv;
            Collection releaseSetDestination = destination$iv$ivx;
            releaseSetDestination.add(this.fromObcComponent(updateSetResource));
         }

         Either rightResult = Either.right((List)destination$iv$ivx);
         Intrinsics.checkNotNullExpressionValue(rightResult, "right(actual())");
         result = rightResult;
      } catch (InterruptedException e$iv$iv) {
         Thread.currentThread().interrupt();
         String msg$iv$iv = "call was interrupted";
         AbstractService.Companion.getLOGGER().warn(msg$iv$iv, e$iv$iv);
         Either interruptedResult = Either.left(new Interrupted(msg$iv$iv));
         Intrinsics.checkNotNullExpressionValue(interruptedResult, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
         result = interruptedResult;
      } catch (Throwable e$iv$iv) {
         AbstractService.Companion.getLOGGER().error("call threw {}", e$iv$iv.getClass().getSimpleName(), e$iv$iv);
         Either exceptionResult = Either.left(new ExceptionThrown(e$iv$iv));
         Intrinsics.checkNotNullExpressionValue(exceptionResult, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
         result = exceptionResult;
      }

      return result;
   }

   @NotNull
   @Override
   public Either<ErrorResult, Unit> reportInstallationResult(
      @NotNull List<? extends Bes2BikeComponent> bikeBeforeUpdate,
      @Nullable String applicationBeforeUpdate,
      @NotNull Bes2IbdUpdateInstallationResultStatus status,
      @Nullable List<? extends Bes2BikeComponent> bikeAfterUpdate,
      @Nullable String applicationAfterUpdate,
      @Nullable String msg
   ) {
      Intrinsics.checkNotNullParameter(bikeBeforeUpdate, "bikeBeforeUpdate");
      Intrinsics.checkNotNullParameter(status, "status");
      AbstractService this_$iv = this;

      Either result;
      try {
         if (false) throw (InterruptedException)null; // Kotlin: ungeprüfte Ausnahme, kein Bytecode
         Status obcStatus = this.toObcStatus$bdp_communication_adapter(status);
         Iterable $this$map$iv = bikeBeforeUpdate;
         Status obcStatusValue = obcStatus;
         Iterable $i$a$$let$Bes2IbdUpdateFacadeImpl$reportInstallationResult$1$report$2 = $this$map$iv;
         var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

         for (Object item$iv$iv : $i$a$$let$Bes2IbdUpdateFacadeImpl$reportInstallationResult$1$report$2) {
            Bes2BikeComponent $this$mapTo$iv$iv = (Bes2BikeComponent)item$iv$iv;
            Collection beforeUpdateComponents = destination$iv$iv;
            beforeUpdateComponents.add(this.toObcComponent($this$mapTo$iv$iv));
         }

         List beforeUpdateComponentList = (List)destination$iv$iv;
         obcStatus = obcStatusValue;
         String applicationBeforeUpdateValue = applicationBeforeUpdate;
         List beforeUpdateComponentListValue = beforeUpdateComponentList;
         UpdateSetJsonApiRequest beforeUpdateRequest = new UpdateSetJsonApiRequest(beforeUpdateComponentListValue, applicationBeforeUpdateValue);
         UpdateSetJsonApiRequest afterUpdateRequest;
         if (bikeAfterUpdate == null) {
            afterUpdateRequest = null;
         } else {
            UpdateSetJsonApiRequest beforeUpdateRequestValue = beforeUpdateRequest;
            obcStatusValue = obcStatusValue;
            Iterable $this$map$ivx = bikeAfterUpdate;
            int $i$f$mapx = 0;
            Iterable afterUpdateComponents = $this$map$ivx;
            var destination$iv$ivx = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$ivx, 10));

            for (Object item$iv$iv : afterUpdateComponents) {
               Bes2BikeComponent p0 = (Bes2BikeComponent)item$iv$iv;
               Collection afterUpdateComponentDestination = destination$iv$ivx;
               afterUpdateComponentDestination.add(this.toObcComponent(p0));
            }

            List afterUpdateComponentList = (List)destination$iv$ivx;
            String applicationAfterUpdateValue = applicationAfterUpdate;
            List afterUpdateComponentListValue = afterUpdateComponentList;
            UpdateSetJsonApiRequest afterUpdateRequestValue = new UpdateSetJsonApiRequest(afterUpdateComponentListValue, applicationAfterUpdateValue);
            obcStatus = obcStatusValue;
            beforeUpdateRequest = beforeUpdateRequestValue;
            afterUpdateRequest = afterUpdateRequestValue;
         }

         Object failedCommand = null;
         Object errorCause = null;
         String message = msg;
         UpdateSetJsonApiRequest afterUpdateRequestParam = afterUpdateRequest;
         UpdateSetJsonApiRequest beforeUpdateRequestParam = beforeUpdateRequest;
         Status obcStatusParam = obcStatus;
         InstallationReportApiRequest report = new InstallationReportApiRequest(
            obcStatusParam, beforeUpdateRequestParam, afterUpdateRequestParam, message, (ErrorCause)errorCause, (InstallationReportApiRequestFailedCommand)failedCommand
         );
         AbstractService.Companion.getLOGGER().info("Reporting BES2 installation result {}", report);
         InstallationReportControllerApi installationReportApi = this.reportApi;
         if (this.reportApi == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reportApi");
            installationReportApi = null;
         }

         installationReportApi.installationReportsPost(this.getUserAgent(), report);
         Either rightResult = Either.right(Unit.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(rightResult, "right(actual())");
         result = rightResult;
      } catch (InterruptedException e$iv$iv) {
         Thread.currentThread().interrupt();
         String msg$iv$iv = "call was interrupted";
         AbstractService.Companion.getLOGGER().warn(msg$iv$iv, e$iv$iv);
         Either interruptedResult = Either.left(new Interrupted(msg$iv$iv));
         Intrinsics.checkNotNullExpressionValue(interruptedResult, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
         result = interruptedResult;
      } catch (Throwable e$iv$iv) {
         AbstractService.Companion.getLOGGER().error("call threw {}", e$iv$iv.getClass().getSimpleName(), e$iv$iv);
         Either exceptionResult = Either.left(new ExceptionThrown(e$iv$iv));
         Intrinsics.checkNotNullExpressionValue(exceptionResult, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
         result = exceptionResult;
      }

      return result;
   }

   private final IbdUpdateReleaseSetBes2 fromObcComponent(JsonApiResourceUpdateSetRestModel data) {
      UUID id = data.getId();
      String name = data.getAttributes().getName();
      Semver minimumBdpVersion = new Semver(data.getAttributes().getMinimumBdpVersion());
      Iterable $this$map$iv = data.getAttributes().getSoftware();
      Semver minimumBdpVersionValue = minimumBdpVersion;
      String nameValue = name;
      UUID idValue = id;
      Iterable $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         SoftwareRestModel it = (SoftwareRestModel)item$iv$iv;
         Collection softwareDestination = destination$iv$iv;
         softwareDestination.add(this.fromObcComponentFirmware(it));
      }

      List softwareList = (List)destination$iv$iv;
      $this$map$iv = data.getAttributes().getApplications();
      softwareList = softwareList;
      minimumBdpVersionValue = minimumBdpVersionValue;
      nameValue = nameValue;
      idValue = idValue;
      $this$mapTo$iv$iv = $this$map$iv;
      destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         ApplicationRestModel1 application = (ApplicationRestModel1)item$iv$iv;
         Collection applicationsDestination = destination$iv$iv;
         applicationsDestination.add(this.fromObcApplication(application));
      }

      List applicationList = (List)destination$iv$iv;
      List applicationListFinal = applicationList;
      List softwareListFinal = softwareList;
      Semver minimumBdpVersionFinal = minimumBdpVersionValue;
      String nameFinal = nameValue;
      UUID idFinal = idValue;
      return new IbdUpdateReleaseSetBes2(idFinal, nameFinal, minimumBdpVersionFinal, softwareListFinal, applicationListFinal);
   }

   private final Bes2ComponentFirmware fromObcComponentFirmware(SoftwareRestModel data) {
      Bes2ComponentType componentType = this.fromObcProductCode(data.getProductCode());
      Semver version = new Semver(data.getVersion());
      Bes2SoftwareComponentType softwareComponentType = this.fromObcType(data.getType());
      String releaseNotes = data.getReleaseNotesI18n();
      String hexFileUrl = data.getFiles().getHexFile().getUrl();
      int propertySize = data.getFiles().getHexFile().getPropertySize();
      List fileSegmentSize = data.getFiles().getFileSegmentSize();
      String rsaFile = data.getFiles().getRsaFile();
      byte[] signature;
      if (rsaFile != null) {
         String it = rsaFile;
         List fileSegmentSizeValue = fileSegmentSize;
         int propertySizeValue = propertySize;
         String hexFileUrlValue = hexFileUrl;
         String releaseNotesValue = releaseNotes;
         Bes2SoftwareComponentType softwareComponentTypeValue = softwareComponentType;
         Semver versionValue = version;
         Bes2ComponentType componentTypeValue = componentType;
         byte[] rsaFileDecoded = Base64.decodeBase64(it);
         componentType = componentTypeValue;
         version = versionValue;
         softwareComponentType = softwareComponentTypeValue;
         releaseNotes = releaseNotesValue;
         hexFileUrl = hexFileUrlValue;
         propertySize = propertySizeValue;
         fileSegmentSize = fileSegmentSizeValue;
         signature = rsaFileDecoded;
      } else {
         signature = null;
      }

      byte[] signatureValue = signature;
      List fileSegmentSizeFinal = fileSegmentSize;
      int propertySizeFinal = propertySize;
      String hexFileUrlFinal = hexFileUrl;
      String releaseNotesFinal = releaseNotes;
      Bes2SoftwareComponentType softwareComponentTypeFinal = softwareComponentType;
      Semver versionFinal = version;
      Bes2ComponentType componentTypeFinal = componentType;
      return new Bes2ComponentFirmware(componentTypeFinal, versionFinal, softwareComponentTypeFinal, releaseNotesFinal, hexFileUrlFinal, propertySizeFinal, fileSegmentSizeFinal, signatureValue);
   }

   private final Bes2DuApplication fromObcApplication(ApplicationRestModel1 $this$fromObcApplication) {
      String id = $this$fromObcApplication.getId();
      Semver version = new Semver($this$fromObcApplication.getVersion());
      String publicDescription = $this$fromObcApplication.getPublicDescriptionI18n();
      String hexFileUrl = $this$fromObcApplication.getFiles().getHexFile().getUrl();
      int propertySize = $this$fromObcApplication.getFiles().getHexFile().getPropertySize();
      List fileSegmentSize = $this$fromObcApplication.getFiles().getFileSegmentSize();
      byte[] rsaFile = Base64.decodeBase64($this$fromObcApplication.getFiles().getRsaFile());
      Intrinsics.checkNotNullExpressionValue(rsaFile, "decodeBase64(files.rsaFile)");
      return new Bes2DuApplication(
         id,
         version,
         publicDescription,
         hexFileUrl,
         propertySize,
         fileSegmentSize,
         rsaFile,
         Bes2DuProductLine.valueOf($this$fromObcApplication.getProductLine()),
         $this$fromObcApplication.getEBikeModel()
      );
   }

   private final UpdateSetBikeComponent toObcComponent(Bes2BikeComponent bes2BikeComponent) {
      if (bes2BikeComponent.getComponentType() == Bes2ComponentType.COMP_UNSPECIFIED) {
         throw new IllegalArgumentException("component type unknown! " + bes2BikeComponent);
      } else {
         return bes2BikeComponent instanceof Bes2BikeComponentMotor
            ? new UpdateSetBikeComponent(
               this.toObcProductCode(bes2BikeComponent.getComponentType()),
               this.toObcString(bes2BikeComponent.getSoftwareVersion()),
               this.toObcString(bes2BikeComponent.getHardwareVersion()),
               ((Bes2BikeComponentMotor)bes2BikeComponent).getProductLine().toString()
            )
            : new UpdateSetBikeComponent(
               this.toObcProductCode(bes2BikeComponent.getComponentType()),
               this.toObcString(bes2BikeComponent.getSoftwareVersion()),
               this.toObcString(bes2BikeComponent.getHardwareVersion()),
               null,
               8,
               null
            );
      }
   }

   @NotNull
   public final Status toObcStatus$bdp_communication_adapter(@NotNull Bes2IbdUpdateInstallationResultStatus status) {
      Intrinsics.checkNotNullParameter(status, "status");

      return switch (Bes2IbdUpdateFacadeImpl.WhenMappings.$EnumSwitchMapping$0[status.ordinal()]) {
         case 1 -> Status.uNKNOWN;
         case 2 -> Status.sUCCESSFUL;
         case 3 -> Status.eRRORGENERAL;
         case 4 -> Status.eRRORNETWORK;
         case 5 -> Status.eRRORPRECONDITIONS;
         case 6 -> Status.bDUFAILED;
         case 7 -> Status.bUIFAILED;
         case 8 -> Status.bASFAILED;
         case 9 -> Status.bBP1FAILED;
         case 10 -> Status.bBP2FAILED;
         default -> throw new NoWhenBranchMatchedException();
      };
   }

   private final String toObcString(Semver $this$toObcString) {
      String versionString = $this$toObcString.toString();
      Intrinsics.checkNotNullExpressionValue(versionString, "this.toString()");
      return KotlinBruecke.StringsKt_replace$default(versionString, "+", ".", false, 4, null);
   }

   private final Bes2SoftwareComponentType fromObcType(SoftwareComponentType $this$fromObcType) {
      return switch (Bes2IbdUpdateFacadeImpl.WhenMappings.$EnumSwitchMapping$1[$this$fromObcType.ordinal()]) {
         case 1 -> Bes2SoftwareComponentType.FLASH_DRIVER;
         case 2 -> Bes2SoftwareComponentType.FIRMWARE;
         case 3 -> Bes2SoftwareComponentType.FRONTEND_APP;
         case 4 -> Bes2SoftwareComponentType.BACKEND_APP;
         default -> throw new NoWhenBranchMatchedException();
      };
   }

   private final String toObcProductCode(Bes2ComponentType $this$toObcProductCode) {
      return $this$toObcProductCode.name();
   }

   private final Bes2ComponentType fromObcProductCode(String $this$fromObcProductCode) {
      return Bes2ComponentType.valueOf($this$fromObcProductCode);
   }
}
