package com.bosch.ebike.diagnostic.communication.obc.partner.apiPackage;

import com.bosch.ebike.diagnostic.communication.obc.partner.invokerPackage.infrastructure.ApiClient;
import com.bosch.ebike.diagnostic.communication.obc.partner.invokerPackage.infrastructure.ApiInfrastructureResponse;
import com.bosch.ebike.diagnostic.communication.obc.partner.invokerPackage.infrastructure.ClientError;
import com.bosch.ebike.diagnostic.communication.obc.partner.invokerPackage.infrastructure.ClientException;
import com.bosch.ebike.diagnostic.communication.obc.partner.invokerPackage.infrastructure.Informational;
import com.bosch.ebike.diagnostic.communication.obc.partner.invokerPackage.infrastructure.Redirection;
import com.bosch.ebike.diagnostic.communication.obc.partner.invokerPackage.infrastructure.RequestConfig;
import com.bosch.ebike.diagnostic.communication.obc.partner.invokerPackage.infrastructure.RequestMethod;
import com.bosch.ebike.diagnostic.communication.obc.partner.invokerPackage.infrastructure.ResponseExtensionsKt;
import com.bosch.ebike.diagnostic.communication.obc.partner.invokerPackage.infrastructure.Serializer;
import com.bosch.ebike.diagnostic.communication.obc.partner.invokerPackage.infrastructure.ResponseType;
import com.bosch.ebike.diagnostic.communication.obc.partner.invokerPackage.infrastructure.ServerError;
import com.bosch.ebike.diagnostic.communication.obc.partner.invokerPackage.infrastructure.ServerException;
import com.bosch.ebike.diagnostic.communication.obc.partner.invokerPackage.infrastructure.Success;
import com.bosch.ebike.diagnostic.communication.obc.partner.modelPackage.JsonApiCollectionDocumentBrandDto;
import com.squareup.moshi._MoshiKotlinExtensionsKt;
import java.io.File;
import java.nio.file.Files;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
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
   d1 = "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006J\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tJ\u000e\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\fJ\u0010\u0010\r\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000e\u001a\u00020\u0003J\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000e\u001a\u00020\u0003J\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000e\u001a\u00020\u0003J\u0016\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\f2\u0006\u0010\u000e\u001a\u00020\u0003J\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000e\u001a\u00020\u0003J\u0016\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\f2\u0006\u0010\u000e\u001a\u00020\u0003J\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\tJ\u000e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\f\u00a8\u0006\u0017",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/apiPackage/BrandControllerApi;",
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/invokerPackage/infrastructure/ApiClient;",
         "basePath",
         "",
         "(Ljava/lang/String;)V",
         "getBrands",
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/JsonApiCollectionDocumentBrandDto;",
         "getBrands1",
         "getBrands1RequestConfig",
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/invokerPackage/infrastructure/RequestConfig;",
         "",
         "getBrands1WithHttpInfo",
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/invokerPackage/infrastructure/ApiInfrastructureResponse;",
         "getBrandsForUser",
         "boschId",
         "getBrandsForUser1",
         "getBrandsForUser1RequestConfig",
         "getBrandsForUser1WithHttpInfo",
         "getBrandsForUserRequestConfig",
         "getBrandsForUserWithHttpInfo",
         "getBrandsRequestConfig",
         "getBrandsWithHttpInfo",
         "Companion",
         "bdp-obc-partner-client"
   }
)
public final class BrandControllerApi extends ApiClient {
   @NotNull
   public static final BrandControllerApi.Companion Companion = new BrandControllerApi.Companion(null);
   @NotNull
   private static final Lazy<String> defaultBasePath$delegate = LazyKt.lazy(BrandControllerApi.Companion$defaultBasePath$2.INSTANCE);

   public BrandControllerApi(@NotNull String basePath) {
      super(basePath);
      Intrinsics.checkNotNullParameter(basePath, "basePath");
   }

   public BrandControllerApi(String var1, int var2, DefaultConstructorMarker var3) {
      this(
         (String)((var2 & 1) != 0 ? Companion.getDefaultBasePath() : var1)
      );
   }

   @Nullable
   public final JsonApiCollectionDocumentBrandDto getBrands() throws UnsupportedOperationException, ClientException, ServerException {
      ApiInfrastructureResponse localVarResponse = this.getBrandsWithHttpInfo();
      switch (BrandControllerApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.partner.invokerPackage.infrastructure.Success<*>"
            );
            return (JsonApiCollectionDocumentBrandDto)((Success)localVarResponse).getData();
         case 2:
            throw new UnsupportedOperationException("Client does not support Informational responses.");
         case 3:
            throw new UnsupportedOperationException("Client does not support Redirection responses.");
         case 4:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.partner.invokerPackage.infrastructure.ClientError<*>"
            );
            ClientError localVarError = (ClientError)localVarResponse;
            ClientException var4;
            int var5 = localVarError.getStatusCode();
            String var6 = localVarError.getMessage();
            if (var6 == null) {
               var6 = "";
            }

            var4 = new ClientException("Client error : " + var5 + " " + var6, localVarError.getStatusCode(), localVarResponse);
            throw var4;
         case 5:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.partner.invokerPackage.infrastructure.ServerError<*>"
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
   public final ApiInfrastructureResponse<JsonApiCollectionDocumentBrandDto> getBrandsWithHttpInfo() throws UnsupportedOperationException, ClientException, ServerException {
      RequestConfig localVariableConfig = this.getBrandsRequestConfig();
      return this.<Unit, JsonApiCollectionDocumentBrandDto>executeRequest(
         localVariableConfig, Reflection.nullableTypeOf(Unit.class), Reflection.nullableTypeOf(JsonApiCollectionDocumentBrandDto.class), JsonApiCollectionDocumentBrandDto.class
      );
   }

   @NotNull
   public final RequestConfig<Unit> getBrandsRequestConfig() {
      Void localVariableBody = null;
      Map localVariableQuery = new LinkedHashMap();
      Map localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "application/json");
      RequestMethod var4 = RequestMethod.GET;
      return new RequestConfig<>(var4, "/brands", localVariableHeaders, localVariableQuery, localVariableBody);
   }

   @Nullable
   public final JsonApiCollectionDocumentBrandDto getBrands1() throws UnsupportedOperationException, ClientException, ServerException {
      ApiInfrastructureResponse localVarResponse = this.getBrands1WithHttpInfo();
      switch (BrandControllerApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.partner.invokerPackage.infrastructure.Success<*>"
            );
            return (JsonApiCollectionDocumentBrandDto)((Success)localVarResponse).getData();
         case 2:
            throw new UnsupportedOperationException("Client does not support Informational responses.");
         case 3:
            throw new UnsupportedOperationException("Client does not support Redirection responses.");
         case 4:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.partner.invokerPackage.infrastructure.ClientError<*>"
            );
            ClientError localVarError = (ClientError)localVarResponse;
            ClientException var4;
            int var5 = localVarError.getStatusCode();
            String var6 = localVarError.getMessage();
            if (var6 == null) {
               var6 = "";
            }

            var4 = new ClientException("Client error : " + var5 + " " + var6, localVarError.getStatusCode(), localVarResponse);
            throw var4;
         case 5:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.partner.invokerPackage.infrastructure.ServerError<*>"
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
   public final ApiInfrastructureResponse<JsonApiCollectionDocumentBrandDto> getBrands1WithHttpInfo() throws UnsupportedOperationException, ClientException, ServerException {
      RequestConfig localVariableConfig = this.getBrands1RequestConfig();
      return this.<Unit, JsonApiCollectionDocumentBrandDto>executeRequest(
         localVariableConfig, Reflection.nullableTypeOf(Unit.class), Reflection.nullableTypeOf(JsonApiCollectionDocumentBrandDto.class), JsonApiCollectionDocumentBrandDto.class
      );
   }

   @NotNull
   public final RequestConfig<Unit> getBrands1RequestConfig() {
      Void localVariableBody = null;
      Map localVariableQuery = new LinkedHashMap();
      Map localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "application/json");
      RequestMethod var4 = RequestMethod.GET;
      return new RequestConfig<>(var4, "/v1/brands", localVariableHeaders, localVariableQuery, localVariableBody);
   }

   @Nullable
   public final JsonApiCollectionDocumentBrandDto getBrandsForUser(@NotNull String boschId) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(boschId, "boschId");
      ApiInfrastructureResponse localVarResponse = this.getBrandsForUserWithHttpInfo(boschId);
      switch (BrandControllerApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.partner.invokerPackage.infrastructure.Success<*>"
            );
            return (JsonApiCollectionDocumentBrandDto)((Success)localVarResponse).getData();
         case 2:
            throw new UnsupportedOperationException("Client does not support Informational responses.");
         case 3:
            throw new UnsupportedOperationException("Client does not support Redirection responses.");
         case 4:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.partner.invokerPackage.infrastructure.ClientError<*>"
            );
            ClientError localVarError = (ClientError)localVarResponse;
            ClientException var5;
            int var6 = localVarError.getStatusCode();
            String var7 = localVarError.getMessage();
            if (var7 == null) {
               var7 = "";
            }

            var5 = new ClientException("Client error : " + var6 + " " + var7, localVarError.getStatusCode(), localVarResponse);
            throw var5;
         case 5:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.partner.invokerPackage.infrastructure.ServerError<*>"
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
   public final ApiInfrastructureResponse<JsonApiCollectionDocumentBrandDto> getBrandsForUserWithHttpInfo(@NotNull String boschId) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(boschId, "boschId");
      RequestConfig localVariableConfig = this.getBrandsForUserRequestConfig(boschId);
      return this.<Unit, JsonApiCollectionDocumentBrandDto>executeRequest(
         localVariableConfig, Reflection.nullableTypeOf(Unit.class), Reflection.nullableTypeOf(JsonApiCollectionDocumentBrandDto.class), JsonApiCollectionDocumentBrandDto.class
      );
   }

   @NotNull
   public final RequestConfig<Unit> getBrandsForUserRequestConfig(@NotNull String boschId) {
      Intrinsics.checkNotNullParameter(boschId, "boschId");
      Void localVariableBody = null;
      Map localVariableQuery = new LinkedHashMap();
      Map localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "application/json");
      RequestMethod var5 = RequestMethod.GET;
      String var6 = KotlinBruecke.StringsKt_replace$default("/brands/{boschId}", "{boschId}", String.valueOf(boschId), false, 4, null);
      return new RequestConfig<>(var5, var6, localVariableHeaders, localVariableQuery, localVariableBody);
   }

   @Nullable
   public final JsonApiCollectionDocumentBrandDto getBrandsForUser1(@NotNull String boschId) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(boschId, "boschId");
      ApiInfrastructureResponse localVarResponse = this.getBrandsForUser1WithHttpInfo(boschId);
      switch (BrandControllerApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.partner.invokerPackage.infrastructure.Success<*>"
            );
            return (JsonApiCollectionDocumentBrandDto)((Success)localVarResponse).getData();
         case 2:
            throw new UnsupportedOperationException("Client does not support Informational responses.");
         case 3:
            throw new UnsupportedOperationException("Client does not support Redirection responses.");
         case 4:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.partner.invokerPackage.infrastructure.ClientError<*>"
            );
            ClientError localVarError = (ClientError)localVarResponse;
            ClientException var5;
            int var6 = localVarError.getStatusCode();
            String var7 = localVarError.getMessage();
            if (var7 == null) {
               var7 = "";
            }

            var5 = new ClientException("Client error : " + var6 + " " + var7, localVarError.getStatusCode(), localVarResponse);
            throw var5;
         case 5:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.partner.invokerPackage.infrastructure.ServerError<*>"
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
   public final ApiInfrastructureResponse<JsonApiCollectionDocumentBrandDto> getBrandsForUser1WithHttpInfo(@NotNull String boschId) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(boschId, "boschId");
      RequestConfig localVariableConfig = this.getBrandsForUser1RequestConfig(boschId);
      return this.<Unit, JsonApiCollectionDocumentBrandDto>executeRequest(
         localVariableConfig, Reflection.nullableTypeOf(Unit.class), Reflection.nullableTypeOf(JsonApiCollectionDocumentBrandDto.class), JsonApiCollectionDocumentBrandDto.class
      );
   }

   @NotNull
   public final RequestConfig<Unit> getBrandsForUser1RequestConfig(@NotNull String boschId) {
      Intrinsics.checkNotNullParameter(boschId, "boschId");
      Void localVariableBody = null;
      Map localVariableQuery = new LinkedHashMap();
      Map localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "application/json");
      RequestMethod var5 = RequestMethod.GET;
      String var6 = KotlinBruecke.StringsKt_replace$default("/v1/brands/{boschId}", "{boschId}", String.valueOf(boschId), false, 4, null);
      return new RequestConfig<>(var5, var6, localVariableHeaders, localVariableQuery, localVariableBody);
   }

   public BrandControllerApi() {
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
            "Lcom/bosch/ebike/diagnostic/communication/obc/partner/apiPackage/BrandControllerApi$Companion;",
            "",
            "()V",
            "defaultBasePath",
            "",
            "getDefaultBasePath$annotations",
            "getDefaultBasePath",
            "()Ljava/lang/String;",
            "defaultBasePath$delegate",
            "Lkotlin/Lazy;",
            "bdp-obc-partner-client"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final String getDefaultBasePath() {
         Lazy var1 = BrandControllerApi.access$getDefaultBasePath$delegate$cp();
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
      public static final BrandControllerApi.Companion$defaultBasePath$2 INSTANCE = new BrandControllerApi.Companion$defaultBasePath$2();

      Companion$defaultBasePath$2() {
         super(0);
      }

      public final String invoke() {
         return System.getProperties()
            .getProperty("com.bosch.ebike.diagnostic.communication.obc.partner.invokerPackage.baseUrl", "https://api.stage.connected-biking.cloud/partner");
      }
   }

   // Nachbildung der synthetischen Kotlin-Klasse BrandControllerApi$WhenMappings (when ueber ResponseType).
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
