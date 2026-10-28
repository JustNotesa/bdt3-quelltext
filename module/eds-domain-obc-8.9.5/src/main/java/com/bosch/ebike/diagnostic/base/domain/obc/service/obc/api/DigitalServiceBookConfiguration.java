package com.bosch.ebike.diagnostic.base.domain.obc.service.obc.api;

import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.base.ApiConfiguration;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.apiPackage.DigitalServiceBookApi;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.ApiClient;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import okhttp3.OkHttpClient;
import okhttp3.OkHttpClient.Builder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0014J\u0010\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0004R(\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00048V@VX\u0096\u000e\u00a2\u0006\f\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000b8TX\u0094\u0004\u00a2\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000f8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011\u00a8\u0006\u0017",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/api/DigitalServiceBookConfiguration;",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/base/ApiConfiguration;",
         "()V",
         "encodedToken",
         "",
         "accessToken",
         "getAccessToken",
         "()Ljava/lang/String;",
         "setAccessToken",
         "(Ljava/lang/String;)V",
         "builder",
         "Lokhttp3/OkHttpClient$Builder;",
         "getBuilder",
         "()Lokhttp3/OkHttpClient$Builder;",
         "httpClient",
         "Lokhttp3/OkHttpClient;",
         "getHttpClient",
         "()Lokhttp3/OkHttpClient;",
         "configureTimeouts",
         "",
         "getDigitalServiceBookApi",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/apiPackage/DigitalServiceBookApi;",
         "basePath",
         "eds-domain-obc"
   }
)
public class DigitalServiceBookConfiguration extends ApiConfiguration {
   @Override
   protected void configureTimeouts() {
      this.getBuilder().connectTimeout(this.getSettings().get(Setting.TimeoutHttpDownloadSmallSeconds).longValue(), TimeUnit.SECONDS);
      this.getBuilder().readTimeout(this.getSettings().get(Setting.TimeoutHttpDownloadSmallSeconds).longValue(), TimeUnit.SECONDS);
      this.getBuilder().writeTimeout(this.getSettings().get(Setting.TimeoutHttpUploadSmallSeconds).longValue(), TimeUnit.SECONDS);
   }

   @Nullable
   @Override
   public String getAccessToken() {
      return ApiClient.Companion.getAccessToken();
   }

   @Override
   public void setAccessToken(@Nullable String encodedToken) {
      ApiClient.Companion.setAccessToken(encodedToken);
   }

   @NotNull
   @Override
   protected Builder getBuilder() {
      return ApiClient.Companion.getBuilder();
   }

   @NotNull
   @Override
   public OkHttpClient getHttpClient() {
      return ApiClient.Companion.getClient();
   }

   @NotNull
   public final DigitalServiceBookApi getDigitalServiceBookApi(@Nullable String basePath) {
      DigitalServiceBookApi var10000;
      String var10002 = basePath;
      if (basePath == null) {
         var10002 = DigitalServiceBookApi.Companion.getDefaultBasePath();
      }

      var10000 = new DigitalServiceBookApi(var10002);
      return var10000;
   }
}
