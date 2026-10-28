package com.bosch.ebike.diagnostic.base.domain.obc.service.obc.container;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.BrandInfo;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.DownloadProductionContainerParameters;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.ProductionContainerDownload;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Authentication.Methods.UpdateTokens;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.ProductionContainerDownload.Errors.EmptyResponse;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.ProductionContainerDownload.Methods.DownloadContainer;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.ProductionContainerDownload.Methods.GetBrands;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.ProductionContainerDownload.Methods.GetReleaseSets;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.CurrentRole;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.ExternalSystemUrl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.Urls;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.AccessToken;
import com.bosch.ebike.diagnostic.base.domain.framework.util.FileTools;
import com.bosch.ebike.diagnostic.base.domain.obc.service.http.HttpHelper;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.api.ObcConfiguration;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.api.PartnerConfiguration;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.base.ApiConfiguration;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.base.HttpServiceLegacy;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.base.RequestRepeater;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ErrorMessage;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.communication.obc.client.apiPackage.OemBikeProductionApi;
import com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.infrastructure.ClientException;
import com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.infrastructure.RequestConfig;
import com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.infrastructure.ServerException;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.ReleaseSetOemResponse;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.ReleaseSetsOemResponse;
import com.bosch.ebike.diagnostic.communication.obc.partner.apiPackage.OemUserProfileControllerApi;
import com.bosch.ebike.diagnostic.communication.obc.partner.apiPackage.SpUserProfileControllerApi;
import com.bosch.ebike.diagnostic.communication.obc.partner.modelPackage.JsonApiDocumentOemUserProfileDto;
import com.bosch.ebike.diagnostic.communication.obc.partner.modelPackage.JsonApiDocumentServicePartnerDto;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import java.util.stream.Collectors;
import kotlin.Unit;
import org.apache.commons.lang3.reflect.MethodUtils;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
public class ProductionContainerDownloadService extends HttpServiceLegacy {
   private static final Logger LOGGER = LoggerFactory.getLogger(ProductionContainerDownloadService.class);
   @Inject
   private HttpHelper httpHelper;
   @Inject
   protected ObcConfiguration obcConfig;
   protected OemBikeProductionApi baseApi;
   @Inject
   protected PartnerConfiguration partnerConfig;
   protected OemUserProfileControllerApi oemProfileApi;
   protected SpUserProfileControllerApi spProfileApi;
   @Inject
   private Settings settings;

   @Inject
   public ProductionContainerDownloadService() {
      super(ProductionContainerDownload.INSTANCE, List.of(), ExternalSystemUrl.OBC_BASEPATH);
   }

   protected Either<ErrorResult, Unit> downloadContainerOem(DownloadProductionContainerParameters args) {
      String brandId = args.getBrandId();
      UUID releaseSetId = args.getReleaseSetId();
      DoubleConsumer onProgress = args.getOnProgress();
      Consumer<Throwable> onFailure = args.getOnFailure();
      Consumer<File> onCompletion = args.getOnCompletion();

      try {
         this.getContainerOemAsync(brandId, releaseSetId, onProgress, onFailure, onCompletion);
         return Either.right(Unit.INSTANCE);
      } catch (ServerException | ClientException | NullPointerException e) {
         LOGGER.error("Error downloading container file for brand {} and release set {}: {}", brandId, releaseSetId, e.getMessage());
         onFailure.accept(e);
         return Either.left(new ExceptionThrown(e));
      }
   }

   @Override
   protected void doInit() {
      super.doInit();
      this.registerMethod(GetBrands.INSTANCE, this::getBrands);
      this.registerMethod(GetReleaseSets.INSTANCE, this::getReleaseSets);
      this.registerMethod(DownloadContainer.INSTANCE, this::downloadContainerOem);
      this.afterInitialization(Urls.INSTANCE, () -> {
         this.setBasePathGetParameters(ExternalSystemUrl.OBC_BASEPATH, this::setBasePath);
         this.setBasePathGetParameters(ExternalSystemUrl.OBC_CORE_BASEPATH, this::setBasePathCore);
      });
   }

   protected Either<ErrorResult, List<? extends BrandInfo>> getBrands(Unit u) {
      RoleType currentRole = this.bus.read(CurrentRole.INSTANCE);
      if (currentRole == null) {
         String msg = "currentRole not set!";
         LOGGER.error(msg);
         return Either.left(new ExceptionThrown(new NullPointerException(msg)));
      }

      if (currentRole.isOem()) {
         return this.getBrandsAsOem();
      }

      if (currentRole.isSp()) {
         return this.getBrandsAsSp();
      }

      String msg = "Can't get brands as (not OEM and not SP)! " + currentRole;
      LOGGER.error(msg);
      return Either.left(new ErrorMessage(msg));
   }

   @NotNull
   private Either<ErrorResult, List<? extends BrandInfo>> getBrandsAsOem() {
      Either<ErrorResult, JsonApiDocumentOemUserProfileDto> brandsResponseEither = RequestRepeater.Companion
         .retryTimes(
            RequestRepeater.Companion.wrapIntoEither(() -> this.oemProfileApi.getOemUserProfile(this.getUserAgent())),
            () -> this.bus.rpcSync(UpdateTokens.INSTANCE, Unit.INSTANCE),
            1
         );
      if (brandsResponseEither.isLeft()) {
         return brandsResponseEither.coerceLeft();
      } else {
         JsonApiDocumentOemUserProfileDto data = brandsResponseEither.getRight();
         if (data != null) {
            List<BrandInfo> brands = data.getData()
               .getAttributes()
               .getAffiliateGroups()
               .stream()
               .filter(Objects::nonNull)
               .flatMap(group -> group.getOems().stream().flatMap(oem -> oem.getBrands().stream()))
               .map(brandDto -> new BrandInfo(brandDto.getId(), brandDto.getName()))
               .collect(Collectors.toList());
            return Either.right(brands);
         } else {
            return Either.left(EmptyResponse.INSTANCE);
         }
      }
   }

   @NotNull
   private Either<ErrorResult, List<? extends BrandInfo>> getBrandsAsSp() {
      Either<ErrorResult, JsonApiDocumentServicePartnerDto> brandsResponseEither = RequestRepeater.Companion
         .retryTimes(
            RequestRepeater.Companion.wrapIntoEither(() -> this.spProfileApi.getSpUserProfile(this.getUserAgent())),
            () -> this.bus.rpcSync(UpdateTokens.INSTANCE, Unit.INSTANCE),
            1
         );
      if (brandsResponseEither.isLeft()) {
         return Either.left(brandsResponseEither.getLeft());
      } else {
         JsonApiDocumentServicePartnerDto data = brandsResponseEither.getRight();
         if (data != null) {
            List<BrandInfo> brands = data.getData()
               .getAttributes()
               .getAffiliatedGroups()
               .stream()
               .filter(Objects::nonNull)
               .flatMap(group -> group.getOems().stream().flatMap(oem -> oem.getBrands().stream()))
               .map(brandDto -> new BrandInfo(brandDto.getId(), brandDto.getName()))
               .collect(Collectors.toList());
            return Either.right(brands);
         } else {
            return Either.left(EmptyResponse.INSTANCE);
         }
      }
   }

   protected void getContainerOemAsync(String brandId, UUID releaseSetId, DoubleConsumer onProgress, Consumer<Throwable> onFailure, Consumer<File> onCompletion) {
      RequestConfig<Unit> oemBrandsBrandIdReleaseSetsReleaseSetIdGetRequestConfig = null;

      try {
         oemBrandsBrandIdReleaseSetsReleaseSetIdGetRequestConfig = (RequestConfig<Unit>)MethodUtils.invokeMethod(
            this.baseApi, true, "oemBrandsBrandIdReleaseSetsReleaseSetIdGetRequestConfig", brandId, releaseSetId, this.getUserAgent()
         );
      } catch (Exception e) {
         LOGGER.error("Could not induce download path", e);
         onFailure.accept(e);
         return;
      }

      String path = oemBrandsBrandIdReleaseSetsReleaseSetIdGetRequestConfig.getPath();
      URL url = null;
      File tempFile = null;

      try {
         url = new URL(this.baseApi.getBaseUrl() + path);
         tempFile = FileTools.createTempFileAndSetDeleteOnExit("container", null);
         File finalTempFile = tempFile;
         AccessToken token = this.bus.read(com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Authentication.DataPoints.AccessToken.INSTANCE);
         this.httpHelper.downloadFileAsync(url.toURI(), 0L, tempFile.toPath(), token, success -> {
            if (success) {
               onCompletion.accept(finalTempFile);
            } else {
               onFailure.accept(new Exception("Download was not successful"));
            }
         }, onProgress);
      } catch (IOException | URISyntaxException e) {
         LOGGER.error("Download was not successful", e);
         onFailure.accept(e);
      }
   }

   protected Either<ErrorResult, List<? extends ReleaseSetOemResponse>> getReleaseSets(String brandId) {
      String locale = this.settings.get(Setting.Language).getLanguageTag();
      Either<ErrorResult, ReleaseSetsOemResponse> response = RequestRepeater.Companion
         .retryTimes(
            RequestRepeater.Companion.wrapIntoEither(() -> this.baseApi.oemBrandsBrandIdReleaseSetsGet(brandId, this.getUserAgent(), locale)),
            () -> this.bus.rpcSync(UpdateTokens.INSTANCE, Unit.INSTANCE),
            1
         );
      if (response.isLeft()) {
         return Either.left(response.getLeft());
      }

      ReleaseSetsOemResponse releaseSetsResponse = response.getRight();
      List<ReleaseSetOemResponse> data = releaseSetsResponse.getData();
      return Either.right(data);
   }

   @Override
   public void setBasePath(String basePath) {
      this.baseApi = this.obcConfig.getOemBikeProductionApi(basePath);
   }

   protected void setBasePathCore(String basePath) {
      this.oemProfileApi = this.partnerConfig.getOemUserProfileControllerApi(basePath);
      this.spProfileApi = this.partnerConfig.getSpUserProfileControllerApi(basePath);
   }

   @Override
   protected List<? extends ApiConfiguration> getConfigurations() {
      return List.of(this.obcConfig, this.partnerConfig);
   }
}
