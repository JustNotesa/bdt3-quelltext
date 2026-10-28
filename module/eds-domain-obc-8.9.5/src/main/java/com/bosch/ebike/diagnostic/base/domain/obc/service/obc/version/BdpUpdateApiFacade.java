package com.bosch.ebike.diagnostic.base.domain.obc.service.obc.version;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.BdpUpdateResponse;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.BdpUpdateResponseV2;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.ExternalSystemUrl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.UrlFileLookupMode;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.Urls.Methods.GetUrlObject;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.AccessToken;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.ExternalSystemUrlFromJson;
import com.bosch.ebike.diagnostic.base.domain.obc.service.http.HttpHelper;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.fasterxml.jackson.module.kotlin.KotlinModule;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Objects;
import kotlin.Pair;
import okhttp3.Response;
import org.apache.http.client.utils.URIBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
public class BdpUpdateApiFacade {
   private static final Logger LOGGER = LoggerFactory.getLogger(BdpUpdateApiFacade.class);
   public static final String FILE_NAME_INFO_JSON = "info.json";
   @Inject
   protected HttpHelper httpHelper;
   @Inject
   protected Bus bus;
   private final ObjectMapper objectMapper = new ObjectMapper().registerModules(new KotlinModule(), new JavaTimeModule());

   protected BdpUpdateApiFacade.BdpVersionInfoResult getLatestVersionInfo() {
      try {
         Response response = this.fetchVersionInfoFromBucket();
         if (this.isUnexpectedResponse(response)) {
            int code = response != null ? response.code() : 0;
            LOGGER.error("Could not download latest version info (code {}, response {})", code, response);
            return new BdpUpdateApiFacade.BdpVersionInfoErrorOnDownload() {};
         } else {
            BdpUpdateResponse versionInfo = this.parseVersionInfo(response);
            return new BdpUpdateApiFacade.BdpVersionInfoSuccess(versionInfo.getV2());
         }
      } catch (JsonProcessingException | URISyntaxException e) {
         LOGGER.error("Error parsing json of bdp update info or invalid URI: {}", e.getMessage());
         return new BdpUpdateApiFacade.BdpVersionInfoErrorParsingResponse() {};
      } catch (IOException e) {
         LOGGER.error("Could not download latest version info: {}", e.getMessage());
         return new BdpUpdateApiFacade.BdpVersionInfoErrorOnDownload() {};
      }
   }

   private BdpUpdateResponse parseVersionInfo(Response response) throws IOException {
      String json = Objects.requireNonNull(response.body()).string();
      return this.objectMapper.readValue(json, BdpUpdateResponse.class);
   }

   private Response fetchVersionInfoFromBucket() throws IOException, URISyntaxException {
      AccessToken token = this.bus.read(com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Authentication.DataPoints.AccessToken.INSTANCE);
      URI uri = this.createUriToInfoJsonInBucket();
      return this.httpHelper.performRequest(uri, "GET", token, null);
   }

   private URI createUriToInfoJsonInBucket() throws IOException, URISyntaxException {
      Either<ErrorResult, ExternalSystemUrlFromJson> bucketBasePath = this.bus
         .rpcSync(GetUrlObject.INSTANCE, new Pair<>(ExternalSystemUrl.BDP_UPDATE_BUCKET_BASEPATH, UrlFileLookupMode.USE_RESOURCES_DEFINED_IN_SETTINGS));
      if (!bucketBasePath.isLeft() && !Objects.isNull(bucketBasePath.getRight())) {
         ExternalSystemUrlFromJson basePath = bucketBasePath.getRight();
         return new URIBuilder().setScheme(basePath.getScheme()).setHost(basePath.getHost()).setPath("info.json").build();
      } else {
         LOGGER.error("Could not retrieve URL for bucket");
         throw new IOException();
      }
   }

   private boolean isUnexpectedResponse(Response response) {
      return response == null || response.body() == null || response.code() >= 400 || response.code() < 200;
   }

   public interface BdpVersionInfoErrorOnDownload extends BdpUpdateApiFacade.BdpVersionInfoResult {
   }

   public interface BdpVersionInfoErrorParsingResponse extends BdpUpdateApiFacade.BdpVersionInfoResult {
   }

   public interface BdpVersionInfoResult {
   }

   public static class BdpVersionInfoSuccess implements BdpUpdateApiFacade.BdpVersionInfoResult {
      private final BdpUpdateResponseV2 versionInfo;

      public BdpVersionInfoSuccess(BdpUpdateResponseV2 versionInfo) {
         this.versionInfo = versionInfo;
      }

      public BdpUpdateResponseV2 getVersionInfo() {
         return this.versionInfo;
      }
   }
}
