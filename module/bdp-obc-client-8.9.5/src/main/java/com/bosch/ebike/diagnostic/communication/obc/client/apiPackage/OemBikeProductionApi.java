package com.bosch.ebike.diagnostic.communication.obc.client.apiPackage;

import com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.infrastructure.ApiClient;
import com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.infrastructure.ApiInfrastructureResponse;
import com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.infrastructure.ClientError;
import com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.infrastructure.ClientException;
import com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.infrastructure.Informational;
import com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.infrastructure.Redirection;
import com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.infrastructure.RequestConfig;
import com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.infrastructure.RequestMethod;
import com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.infrastructure.ResponseExtensionsKt;
import com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.infrastructure.Serializer;
import com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.infrastructure.ResponseType;
import com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.infrastructure.ServerError;
import com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.infrastructure.ServerException;
import com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.infrastructure.Success;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.BrandsOemResponse;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.ReleaseSetsOemResponse;
import com.squareup.moshi._MoshiKotlinExtensionsKt;
import java.io.File;
import java.nio.file.Files;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinbruecke.KotlinBruecke;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import okhttp3.HttpUrl.Builder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J \u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u0003J&\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u0003J(\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000e2\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u0003J\u001e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\u0003J$\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\u0003J&\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000e2\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\u0003J\b\u0010\u0015\u001a\u00020\u0016H\u0007J\u000e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0007J\u0010\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u000eH\u0007\u00a8\u0006\u001a",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/apiPackage/OemBikeProductionApi;",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/invokerPackage/infrastructure/ApiClient;",
         "basePath",
         "",
         "(Ljava/lang/String;)V",
         "oemBrandsBrandIdReleaseSetsGet",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/ReleaseSetsOemResponse;",
         "brandId",
         "userAgent",
         "acceptLanguage",
         "oemBrandsBrandIdReleaseSetsGetRequestConfig",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/invokerPackage/infrastructure/RequestConfig;",
         "",
         "oemBrandsBrandIdReleaseSetsGetWithHttpInfo",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/invokerPackage/infrastructure/ApiInfrastructureResponse;",
         "oemBrandsBrandIdReleaseSetsReleaseSetIdGet",
         "Ljava/io/File;",
         "releaseSetId",
         "Ljava/util/UUID;",
         "oemBrandsBrandIdReleaseSetsReleaseSetIdGetRequestConfig",
         "oemBrandsBrandIdReleaseSetsReleaseSetIdGetWithHttpInfo",
         "oemUserAssociatedBrandsGet",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/BrandsOemResponse;",
         "oemUserAssociatedBrandsGetRequestConfig",
         "oemUserAssociatedBrandsGetWithHttpInfo",
         "Companion",
         "bdp-obc-client"
   }
)
public final class OemBikeProductionApi extends ApiClient {
   @NotNull
   public static final OemBikeProductionApi.Companion Companion = new OemBikeProductionApi.Companion(null);
   @NotNull
   private static final Lazy<String> defaultBasePath$delegate = LazyKt.lazy(OemBikeProductionApi.Companion$defaultBasePath$2.INSTANCE);

   public OemBikeProductionApi(@NotNull String basePath) {
      super(basePath);
      Intrinsics.checkNotNullParameter(basePath, "basePath");
   }

   public OemBikeProductionApi(String var1, int var2, DefaultConstructorMarker var3) {
      this(
         (String)((var2 & 1) != 0 ? Companion.getDefaultBasePath() : var1)
      );
   }

   @NotNull
   public final ReleaseSetsOemResponse oemBrandsBrandIdReleaseSetsGet(@NotNull String brandId, @NotNull String userAgent, @Nullable String acceptLanguage) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(brandId, "brandId");
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      ApiInfrastructureResponse localVarResponse = this.oemBrandsBrandIdReleaseSetsGetWithHttpInfo(brandId, userAgent, acceptLanguage);
      switch (OemBikeProductionApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.infrastructure.Success<*>"
            );
            Object var8 = ((Success)localVarResponse).getData();
            Intrinsics.checkNotNull(
               var8, "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.ReleaseSetsOemResponse"
            );
            return (ReleaseSetsOemResponse)var8;
         case 2:
            throw new UnsupportedOperationException("Client does not support Informational responses.");
         case 3:
            throw new UnsupportedOperationException("Client does not support Redirection responses.");
         case 4:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.infrastructure.ClientError<*>"
            );
            ClientError localVarError = (ClientError)localVarResponse;
            ClientException var7;
            int var9 = localVarError.getStatusCode();
            String var10 = localVarError.getMessage();
            if (var10 == null) {
               var10 = "";
            }

            var7 = new ClientException("Client error : " + var9 + " " + var10, localVarError.getStatusCode(), localVarResponse);
            throw var7;
         case 5:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.infrastructure.ServerError<*>"
            );
            ServerError localVarServerError = (ServerError)localVarResponse;
            ServerException var10000;
            int var10002 = localVarServerError.getStatusCode();
            String var10003 = localVarServerError.getMessage();
            if (var10003 == null) {
               var10003 = "";
            }

            var10000 = new ServerException(
               "Server error : " + var10002 + " " + var10003, localVarServerError.getStatusCode(), localVarResponse
            );
            throw var10000;
         default:
            throw new NoWhenBranchMatchedException();
      }
   }

   @NotNull
   public final ApiInfrastructureResponse<ReleaseSetsOemResponse> oemBrandsBrandIdReleaseSetsGetWithHttpInfo(
      @NotNull String brandId, @NotNull String userAgent, @Nullable String acceptLanguage
   ) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(brandId, "brandId");
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      RequestConfig localVariableConfig = this.oemBrandsBrandIdReleaseSetsGetRequestConfig(brandId, userAgent, acceptLanguage);
      return this.<Unit, ReleaseSetsOemResponse>executeRequest(
         localVariableConfig, Reflection.nullableTypeOf(Unit.class), Reflection.nullableTypeOf(ReleaseSetsOemResponse.class), ReleaseSetsOemResponse.class
      );
   }

   @NotNull
   public final RequestConfig<Unit> oemBrandsBrandIdReleaseSetsGetRequestConfig(
      @NotNull String brandId, @NotNull String userAgent, @Nullable String acceptLanguage
   ) {
      Intrinsics.checkNotNullParameter(brandId, "brandId");
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Void localVariableBody = null;
      Map localVariableQuery = new LinkedHashMap();
      Map localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "*/*");
      if (acceptLanguage != null) {
         String var7 = acceptLanguage;
         String $this$oemBrandsBrandIdReleaseSetsGetRequestConfig_u24lambda_u2d0 = var7;
         int $i$a$$apply$OemBikeProductionApi$oemBrandsBrandIdReleaseSetsGetRequestConfig$1 = 0;
         localVariableHeaders.put("Accept-Language", $this$oemBrandsBrandIdReleaseSetsGetRequestConfig_u24lambda_u2d0.toString());
      }

      String var10 = userAgent;
      String $this$oemBrandsBrandIdReleaseSetsGetRequestConfig_u24lambda_u2d1 = var10;
      int $i$a$$apply$OemBikeProductionApi$oemBrandsBrandIdReleaseSetsGetRequestConfig$2 = 0;
      localVariableHeaders.put("User-Agent", $this$oemBrandsBrandIdReleaseSetsGetRequestConfig_u24lambda_u2d1.toString());
      RequestMethod var11 = RequestMethod.GET;
      $this$oemBrandsBrandIdReleaseSetsGetRequestConfig_u24lambda_u2d1 = KotlinBruecke.StringsKt_replace$default(
         "/oem/brands/{brandId}/release-sets", "{brandId}", String.valueOf(brandId), false, 4, null
      );
      return new RequestConfig<>(
         var11, $this$oemBrandsBrandIdReleaseSetsGetRequestConfig_u24lambda_u2d1, localVariableHeaders, localVariableQuery, localVariableBody
      );
   }

   @NotNull
   public final File oemBrandsBrandIdReleaseSetsReleaseSetIdGet(@NotNull String brandId, @NotNull UUID releaseSetId, @NotNull String userAgent) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(brandId, "brandId");
      Intrinsics.checkNotNullParameter(releaseSetId, "releaseSetId");
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      ApiInfrastructureResponse localVarResponse = this.oemBrandsBrandIdReleaseSetsReleaseSetIdGetWithHttpInfo(brandId, releaseSetId, userAgent);
      switch (OemBikeProductionApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.infrastructure.Success<*>"
            );
            Object var8 = ((Success)localVarResponse).getData();
            Intrinsics.checkNotNull(var8, "null cannot be cast to non-null type java.io.File");
            return (File)var8;
         case 2:
            throw new UnsupportedOperationException("Client does not support Informational responses.");
         case 3:
            throw new UnsupportedOperationException("Client does not support Redirection responses.");
         case 4:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.infrastructure.ClientError<*>"
            );
            ClientError localVarError = (ClientError)localVarResponse;
            ClientException var7;
            int var9 = localVarError.getStatusCode();
            String var10 = localVarError.getMessage();
            if (var10 == null) {
               var10 = "";
            }

            var7 = new ClientException("Client error : " + var9 + " " + var10, localVarError.getStatusCode(), localVarResponse);
            throw var7;
         case 5:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.infrastructure.ServerError<*>"
            );
            ServerError localVarServerError = (ServerError)localVarResponse;
            ServerException var10000;
            int var10002 = localVarServerError.getStatusCode();
            String var10003 = localVarServerError.getMessage();
            if (var10003 == null) {
               var10003 = "";
            }

            var10000 = new ServerException(
               "Server error : " + var10002 + " " + var10003, localVarServerError.getStatusCode(), localVarResponse
            );
            throw var10000;
         default:
            throw new NoWhenBranchMatchedException();
      }
   }

   @NotNull
   public final ApiInfrastructureResponse<File> oemBrandsBrandIdReleaseSetsReleaseSetIdGetWithHttpInfo(
      @NotNull String brandId, @NotNull UUID releaseSetId, @NotNull String userAgent
   ) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(brandId, "brandId");
      Intrinsics.checkNotNullParameter(releaseSetId, "releaseSetId");
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      RequestConfig localVariableConfig = this.oemBrandsBrandIdReleaseSetsReleaseSetIdGetRequestConfig(brandId, releaseSetId, userAgent);
      return this.<Unit, File>executeRequest(
         localVariableConfig, Reflection.nullableTypeOf(Unit.class), Reflection.nullableTypeOf(File.class), File.class
      );
   }

   @NotNull
   public final RequestConfig<Unit> oemBrandsBrandIdReleaseSetsReleaseSetIdGetRequestConfig(
      @NotNull String brandId, @NotNull UUID releaseSetId, @NotNull String userAgent
   ) {
      Intrinsics.checkNotNullParameter(brandId, "brandId");
      Intrinsics.checkNotNullParameter(releaseSetId, "releaseSetId");
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Void localVariableBody = null;
      Map localVariableQuery = new LinkedHashMap();
      Map localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "application/octet-stream");
      String var7 = userAgent;
      String $this$oemBrandsBrandIdReleaseSetsReleaseSetIdGetRequestConfig_u24lambda_u2d2 = var7;
      int $i$a$$apply$OemBikeProductionApi$oemBrandsBrandIdReleaseSetsReleaseSetIdGetRequestConfig$1 = 0;
      localVariableHeaders.put("User-Agent", $this$oemBrandsBrandIdReleaseSetsReleaseSetIdGetRequestConfig_u24lambda_u2d2.toString());
      RequestMethod var10 = RequestMethod.GET;
      $this$oemBrandsBrandIdReleaseSetsReleaseSetIdGetRequestConfig_u24lambda_u2d2 = KotlinBruecke.StringsKt_replace$default(
         KotlinBruecke.StringsKt_replace$default("/oem/brands/{brandId}/release-sets/{releaseSetId}", "{brandId}", String.valueOf(brandId), false, 4, null),
         "{releaseSetId}",
         String.valueOf(releaseSetId),
         false,
         4,
         null
      );
      return new RequestConfig<>(
         var10, $this$oemBrandsBrandIdReleaseSetsReleaseSetIdGetRequestConfig_u24lambda_u2d2, localVariableHeaders, localVariableQuery, localVariableBody
      );
   }

   /** @deprecated */
   @Deprecated(message = "This operation is deprecated.")
   @NotNull
   public final BrandsOemResponse oemUserAssociatedBrandsGet() throws UnsupportedOperationException, ClientException, ServerException {
      ApiInfrastructureResponse localVarResponse = this.oemUserAssociatedBrandsGetWithHttpInfo();
      switch (OemBikeProductionApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.infrastructure.Success<*>"
            );
            Object var5 = ((Success)localVarResponse).getData();
            Intrinsics.checkNotNull(
               var5, "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.BrandsOemResponse"
            );
            return (BrandsOemResponse)var5;
         case 2:
            throw new UnsupportedOperationException("Client does not support Informational responses.");
         case 3:
            throw new UnsupportedOperationException("Client does not support Redirection responses.");
         case 4:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.infrastructure.ClientError<*>"
            );
            ClientError localVarError = (ClientError)localVarResponse;
            ClientException var4;
            int var6 = localVarError.getStatusCode();
            String var7 = localVarError.getMessage();
            if (var7 == null) {
               var7 = "";
            }

            var4 = new ClientException("Client error : " + var6 + " " + var7, localVarError.getStatusCode(), localVarResponse);
            throw var4;
         case 5:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.infrastructure.ServerError<*>"
            );
            ServerError localVarServerError = (ServerError)localVarResponse;
            ServerException var10000;
            int var10002 = localVarServerError.getStatusCode();
            String var10003 = localVarServerError.getMessage();
            if (var10003 == null) {
               var10003 = "";
            }

            var10000 = new ServerException(
               "Server error : " + var10002 + " " + var10003, localVarServerError.getStatusCode(), localVarResponse
            );
            throw var10000;
         default:
            throw new NoWhenBranchMatchedException();
      }
   }

   /** @deprecated */
   @Deprecated(message = "This operation is deprecated.")
   @NotNull
   public final ApiInfrastructureResponse<BrandsOemResponse> oemUserAssociatedBrandsGetWithHttpInfo() throws UnsupportedOperationException, ClientException, ServerException {
      RequestConfig localVariableConfig = this.oemUserAssociatedBrandsGetRequestConfig();
      return this.<Unit, BrandsOemResponse>executeRequest(
         localVariableConfig, Reflection.nullableTypeOf(Unit.class), Reflection.nullableTypeOf(BrandsOemResponse.class), BrandsOemResponse.class
      );
   }

   /** @deprecated */
   @Deprecated(message = "This operation is deprecated.")
   @NotNull
   public final RequestConfig<Unit> oemUserAssociatedBrandsGetRequestConfig() {
      Void localVariableBody = null;
      Map localVariableQuery = new LinkedHashMap();
      Map localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "*/*");
      RequestMethod var4 = RequestMethod.GET;
      return new RequestConfig<>(var4, "/oem/user-associated-brands", localVariableHeaders, localVariableQuery, localVariableBody);
   }

   public OemBikeProductionApi() {
      this(null, 1, null);
   }

   @NotNull
   public static final String getDefaultBasePath() {
      return Companion.getDefaultBasePath();
   }

   public static final Lazy access$getDefaultBasePath$delegate$cp() {
      return defaultBasePath$delegate;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R!\u0010\u0003\u001a\u00020\u00048FX\u0087\u0084\u0002\u00a2\u0006\u0012\n\u0004\b\b\u0010\t\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\n",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/obc/client/apiPackage/OemBikeProductionApi$Companion;",
            "",
            "()V",
            "defaultBasePath",
            "",
            "getDefaultBasePath$annotations",
            "getDefaultBasePath",
            "()Ljava/lang/String;",
            "defaultBasePath$delegate",
            "Lkotlin/Lazy;",
            "bdp-obc-client"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final String getDefaultBasePath() {
         Lazy var1 = OemBikeProductionApi.access$getDefaultBasePath$delegate$cp();
         Object var10000 = var1.getValue();
         Intrinsics.checkNotNullExpressionValue(var10000, "<get-defaultBasePath>(...)");
         return (String)var10000;
      }

      /** @deprecated */
      @JvmStatic
      public static void getDefaultBasePath$annotations() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n\u00a2\u0006\u0002\b\u0003",
      d2 = {"<anonymous>", "", "kotlin.jvm.PlatformType", "invoke"}
   )
   static final class Companion$defaultBasePath$2 extends Lambda<String> implements Function0<String> {
      public static final OemBikeProductionApi.Companion$defaultBasePath$2 INSTANCE = new OemBikeProductionApi.Companion$defaultBasePath$2();

      Companion$defaultBasePath$2() {
         super(0);
      }

      public final String invoke() {
         return System.getProperties()
            .getProperty("com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.baseUrl", "https://api.connected-biking.cloud/bdp");
      }
   }

   // Nachbildung der synthetischen Kotlin-Klasse OemBikeProductionApi$WhenMappings (when ueber ResponseType).
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[ResponseType.values().length];
         var0[ResponseType.Success.ordinal()] = 1;
         var0[ResponseType.Informational.ordinal()] = 2;
         var0[ResponseType.Redirection.ordinal()] = 3;
         var0[ResponseType.ClientError.ordinal()] = 4;
         var0[ResponseType.ServerError.ordinal()] = 5;
         $EnumSwitchMapping$0 = var0;
      }

      private WhenMappings() {
      }
   }
}
