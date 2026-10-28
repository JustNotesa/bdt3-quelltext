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
         int[] var0 = new int[com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2IbdUpdateInstallationResultStatus.values().length];
         var0[com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2IbdUpdateInstallationResultStatus.UNKNOWN.ordinal()] = 1;
         var0[com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2IbdUpdateInstallationResultStatus.SUCCESSFUL.ordinal()] = 2;
         var0[com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2IbdUpdateInstallationResultStatus.ERROR_GENERAL.ordinal()] = 3;
         var0[com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2IbdUpdateInstallationResultStatus.ERROR_NETWORK.ordinal()] = 4;
         var0[com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2IbdUpdateInstallationResultStatus.ERROR_PRECONDITIONS.ordinal()] = 5;
         var0[com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2IbdUpdateInstallationResultStatus.BDU_FAILED.ordinal()] = 6;
         var0[com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2IbdUpdateInstallationResultStatus.BUI_FAILED.ordinal()] = 7;
         var0[com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2IbdUpdateInstallationResultStatus.BAS_FAILED.ordinal()] = 8;
         var0[com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2IbdUpdateInstallationResultStatus.BBP1_FAILED.ordinal()] = 9;
         var0[com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2IbdUpdateInstallationResultStatus.BBP2_FAILED.ordinal()] = 10;
         $EnumSwitchMapping$0 = var0;
         int[] var1 = new int[com.bosch.ebike.diagnostic.communication.obc.bes2.client.modelPackage.SoftwareComponentType.values().length];
         var1[com.bosch.ebike.diagnostic.communication.obc.bes2.client.modelPackage.SoftwareComponentType.fLASHDRV.ordinal()] = 1;
         var1[com.bosch.ebike.diagnostic.communication.obc.bes2.client.modelPackage.SoftwareComponentType.aPP.ordinal()] = 2;
         var1[com.bosch.ebike.diagnostic.communication.obc.bes2.client.modelPackage.SoftwareComponentType.fRONTENDAPP.ordinal()] = 3;
         var1[com.bosch.ebike.diagnostic.communication.obc.bes2.client.modelPackage.SoftwareComponentType.bACKENDAPP.ordinal()] = 4;
         $EnumSwitchMapping$1 = var1;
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
      int $i$f$safeWrap = 0;
      int $i$f$safe = 0;

      Either var22;
      try {
         if (false) throw (InterruptedException)null; // Kotlin: ungeprüfte Ausnahme, kein Bytecode
         int $i$a$$safe$AbstractService$safeWrap$1$iv = 0;
         int $i$a$$safeWrap$Bes2IbdUpdateFacadeImpl$getReleaseSets$1 = 0;
         Iterable $this$map$iv = components;
         int $i$f$map = 0;
         Iterable $i$f$mapx = $this$map$iv;
         var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
         int $i$f$mapTo = 0;

         for (Object item$iv$iv : $i$f$mapx) {
            Bes2BikeComponent item$iv$ivx = (Bes2BikeComponent)item$iv$iv;
            Collection var18 = destination$iv$iv;
            int $i$a$$map$Bes2IbdUpdateFacadeImpl$getReleaseSets$1$request$1 = 0;
            var18.add(this.toObcComponent(item$iv$ivx));
         }

         List var38 = (List)destination$iv$iv;
         String var24 = applicationId;
         List var25 = var38;
         UpdateSetJsonApiRequest request = new UpdateSetJsonApiRequest(var25, var24);
         String locale = this.settings.get(Setting.Language).getLanguageTag();
         UpdateSetControllerApi var39 = this.api;
         if (this.api == null) {
            Intrinsics.throwUninitializedPropertyAccessException("api");
            var39 = null;
         }

         Iterable $this$map$ivx = var39.updateSetsPost(this.getUserAgent(), request, locale).getData();
         int $i$f$mapxx = 0;
         Iterable var31 = $this$map$ivx;
         var destination$iv$ivx = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$ivx, 10));
         int $i$f$mapTox = 0;

         for (Object item$iv$iv : var31) {
            JsonApiResourceUpdateSetRestModel var36 = (JsonApiResourceUpdateSetRestModel)item$iv$iv;
            Collection var10 = destination$iv$ivx;
            int $i$a$$map$Bes2IbdUpdateFacadeImpl$getReleaseSets$1$1 = 0;
            var10.add(this.fromObcComponent(var36));
         }

         Either var40 = Either.right((List)destination$iv$ivx);
         Intrinsics.checkNotNullExpressionValue(var40, "right(actual())");
         var22 = var40;
      } catch (InterruptedException e$iv$iv) {
         Thread.currentThread().interrupt();
         String msg$iv$iv = "call was interrupted";
         AbstractService.Companion.getLOGGER().warn(msg$iv$iv, e$iv$iv);
         Either var37 = Either.left(new Interrupted(msg$iv$iv));
         Intrinsics.checkNotNullExpressionValue(var37, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
         var22 = var37;
      } catch (Throwable e$iv$iv) {
         AbstractService.Companion.getLOGGER().error("call threw {}", e$iv$iv.getClass().getSimpleName(), e$iv$iv);
         Either var10000 = Either.left(new ExceptionThrown(e$iv$iv));
         Intrinsics.checkNotNullExpressionValue(var10000, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
         var22 = var10000;
      }

      return var22;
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
      int $i$f$safeWrap = 0;
      int $i$f$safe = 0;

      Either var33;
      try {
         if (false) throw (InterruptedException)null; // Kotlin: ungeprüfte Ausnahme, kein Bytecode
         int $i$a$$safe$AbstractService$safeWrap$1$iv = 0;
         int $i$a$$safeWrap$Bes2IbdUpdateFacadeImpl$reportInstallationResult$1 = 0;
         Status var54 = this.toObcStatus$bdp_communication_adapter(status);
         Iterable $this$map$iv = bikeBeforeUpdate;
         Status var16 = var54;
         int $i$f$map = 0;
         Iterable $i$a$$let$Bes2IbdUpdateFacadeImpl$reportInstallationResult$1$report$2 = $this$map$iv;
         var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
         int $i$f$mapTo = 0;

         for (Object item$iv$iv : $i$a$$let$Bes2IbdUpdateFacadeImpl$reportInstallationResult$1$report$2) {
            Bes2BikeComponent $this$mapTo$iv$iv = (Bes2BikeComponent)item$iv$iv;
            Collection var24 = destination$iv$iv;
            int $i$a$$map$Bes2IbdUpdateFacadeImpl$reportInstallationResult$1$report$1 = 0;
            var24.add(this.toObcComponent($this$mapTo$iv$iv));
         }

         List var10001 = (List)destination$iv$iv;
         var54 = var16;
         String var35 = applicationBeforeUpdate;
         List var36 = var10001;
         UpdateSetJsonApiRequest var59 = new UpdateSetJsonApiRequest(var36, var35);
         UpdateSetJsonApiRequest var10002;
         if (bikeAfterUpdate == null) {
            var10002 = null;
         } else {
            UpdateSetJsonApiRequest var15 = var59;
            var16 = var16;
            int $i$a$$let$Bes2IbdUpdateFacadeImpl$reportInstallationResult$1$report$2x = 0;
            Iterable $this$map$ivx = bikeAfterUpdate;
            int $i$f$mapx = 0;
            Iterable var51 = $this$map$ivx;
            var destination$iv$ivx = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$ivx, 10));
            int $i$f$mapTox = 0;

            for (Object item$iv$iv : var51) {
               Bes2BikeComponent p0 = (Bes2BikeComponent)item$iv$iv;
               Collection var30 = destination$iv$ivx;
               int $i$a$$map$Bes2IbdUpdateFacadeImpl$reportInstallationResult$1$report$2$1 = 0;
               var30.add(this.toObcComponent(p0));
            }

            List var56 = (List)destination$iv$ivx;
            String var37 = applicationAfterUpdate;
            List var38 = var56;
            UpdateSetJsonApiRequest var14 = new UpdateSetJsonApiRequest(var38, var37);
            var54 = var16;
            var59 = var15;
            var10002 = var14;
         }

         Object var39 = null;
         Object var40 = null;
         String var41 = msg;
         UpdateSetJsonApiRequest var42 = var10002;
         UpdateSetJsonApiRequest var43 = var59;
         Status var44 = var54;
         InstallationReportApiRequest report = new InstallationReportApiRequest(
            var44, var43, var42, var41, (ErrorCause)var40, (InstallationReportApiRequestFailedCommand)var39
         );
         AbstractService.Companion.getLOGGER().info("Reporting BES2 installation result {}", report);
         InstallationReportControllerApi var57 = this.reportApi;
         if (this.reportApi == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reportApi");
            var57 = null;
         }

         var57.installationReportsPost(this.getUserAgent(), report);
         Either var58 = Either.right(Unit.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(var58, "right(actual())");
         var33 = var58;
      } catch (InterruptedException e$iv$iv) {
         Thread.currentThread().interrupt();
         String msg$iv$iv = "call was interrupted";
         AbstractService.Companion.getLOGGER().warn(msg$iv$iv, e$iv$iv);
         Either var53 = Either.left(new Interrupted(msg$iv$iv));
         Intrinsics.checkNotNullExpressionValue(var53, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
         var33 = var53;
      } catch (Throwable e$iv$iv) {
         AbstractService.Companion.getLOGGER().error("call threw {}", e$iv$iv.getClass().getSimpleName(), e$iv$iv);
         Either var10000 = Either.left(new ExceptionThrown(e$iv$iv));
         Intrinsics.checkNotNullExpressionValue(var10000, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
         var33 = var10000;
      }

      return var33;
   }

   private final IbdUpdateReleaseSetBes2 fromObcComponent(JsonApiResourceUpdateSetRestModel data) {
      UUID var10000 = data.getId();
      String var10001 = data.getAttributes().getName();
      Semver var10002 = new Semver(data.getAttributes().getMinimumBdpVersion());
      Iterable $this$map$iv = data.getAttributes().getSoftware();
      Semver var13 = var10002;
      String var12 = var10001;
      UUID var11 = var10000;
      int $i$f$map = 0;
      Iterable $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
      int $i$f$mapTo = 0;

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         SoftwareRestModel it = (SoftwareRestModel)item$iv$iv;
         Collection var14 = destination$iv$iv;
         int $i$a$$map$Bes2IbdUpdateFacadeImpl$fromObcComponent$1 = 0;
         var14.add(this.fromObcComponentFirmware(it));
      }

      List var33 = (List)destination$iv$iv;
      $this$map$iv = data.getAttributes().getApplications();
      var33 = var33;
      var13 = var13;
      var12 = var12;
      var11 = var11;
      $i$f$map = 0;
      $this$mapTo$iv$iv = $this$map$iv;
      destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
      $i$f$mapTo = 0;

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         ApplicationRestModel1 var28 = (ApplicationRestModel1)item$iv$iv;
         Collection var15 = destination$iv$iv;
         int $i$a$$map$Bes2IbdUpdateFacadeImpl$fromObcComponent$2 = 0;
         var15.add(this.fromObcApplication(var28));
      }

      List var35 = (List)destination$iv$iv;
      List var16 = var35;
      List var17 = var33;
      Semver var18 = var13;
      String var19 = var12;
      UUID var20 = var11;
      return new IbdUpdateReleaseSetBes2(var20, var19, var18, var17, var16);
   }

   private final Bes2ComponentFirmware fromObcComponentFirmware(SoftwareRestModel data) {
      Bes2ComponentType var10000 = this.fromObcProductCode(data.getProductCode());
      Semver var10001 = new Semver(data.getVersion());
      Bes2SoftwareComponentType var10002 = this.fromObcType(data.getType());
      String var10003 = data.getReleaseNotesI18n();
      String var10004 = data.getFiles().getHexFile().getUrl();
      int var10005 = data.getFiles().getHexFile().getPropertySize();
      List var10006 = data.getFiles().getFileSegmentSize();
      String var10007 = data.getFiles().getRsaFile();
      byte[] var20;
      if (var10007 != null) {
         String it = var10007;
         List var10 = var10006;
         int var9 = var10005;
         String var8 = var10004;
         String var7 = var10003;
         Bes2SoftwareComponentType var6 = var10002;
         Semver var5 = var10001;
         Bes2ComponentType var4 = var10000;
         int $i$a$$let$Bes2IbdUpdateFacadeImpl$fromObcComponentFirmware$1 = 0;
         byte[] var11 = Base64.decodeBase64(it);
         var10000 = var4;
         var10001 = var5;
         var10002 = var6;
         var10003 = var7;
         var10004 = var8;
         var10005 = var9;
         var10006 = var10;
         var20 = var11;
      } else {
         var20 = null;
      }

      byte[] var12 = var20;
      List var13 = var10006;
      int var14 = var10005;
      String var15 = var10004;
      String var16 = var10003;
      Bes2SoftwareComponentType var17 = var10002;
      Semver var18 = var10001;
      Bes2ComponentType var19 = var10000;
      return new Bes2ComponentFirmware(var19, var18, var17, var16, var15, var14, var13, var12);
   }

   private final Bes2DuApplication fromObcApplication(ApplicationRestModel1 $this$fromObcApplication) {
      String var10002 = $this$fromObcApplication.getId();
      Semver var10003 = new Semver($this$fromObcApplication.getVersion());
      String var10004 = $this$fromObcApplication.getPublicDescriptionI18n();
      String var10005 = $this$fromObcApplication.getFiles().getHexFile().getUrl();
      int var10006 = $this$fromObcApplication.getFiles().getHexFile().getPropertySize();
      List var10007 = $this$fromObcApplication.getFiles().getFileSegmentSize();
      byte[] var10008 = Base64.decodeBase64($this$fromObcApplication.getFiles().getRsaFile());
      Intrinsics.checkNotNullExpressionValue(var10008, "decodeBase64(files.rsaFile)");
      return new Bes2DuApplication(
         var10002,
         var10003,
         var10004,
         var10005,
         var10006,
         var10007,
         var10008,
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
      String var10000 = $this$toObcString.toString();
      Intrinsics.checkNotNullExpressionValue(var10000, "this.toString()");
      return KotlinBruecke.StringsKt_replace$default(var10000, "+", ".", false, 4, null);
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
