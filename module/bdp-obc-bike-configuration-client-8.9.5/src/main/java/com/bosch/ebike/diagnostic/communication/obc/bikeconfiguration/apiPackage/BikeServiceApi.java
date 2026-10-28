package com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.apiPackage;

import com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.invokerPackage.infrastructure.ApiClient;
import com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.invokerPackage.infrastructure.ApiInfrastructureResponse;
import com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.invokerPackage.infrastructure.ClientError;
import com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.invokerPackage.infrastructure.ClientException;
import com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.invokerPackage.infrastructure.Informational;
import com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.invokerPackage.infrastructure.Redirection;
import com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.invokerPackage.infrastructure.RequestConfig;
import com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.invokerPackage.infrastructure.RequestMethod;
import com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.invokerPackage.infrastructure.ResponseExtensionsKt;
import com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.invokerPackage.infrastructure.Serializer;
import com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.invokerPackage.infrastructure.ServerError;
import com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.invokerPackage.infrastructure.ServerException;
import com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.invokerPackage.infrastructure.Success;
import com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.modelPackage.DeactivateComponentContainerRequest;
import com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.modelPackage.GenericContainerResponse;
import com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.modelPackage.ResetTuningDetectionContainerRequest;
import com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.modelPackage.UpdateBikeIdContainerRequestBody;
import com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.modelPackage.UpdateBikeIdResponseContainers;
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

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tJ\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tJ\u001e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\r2\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010J\u001c\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b2\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010J\u001e\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\r2\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0016J\u001c\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u000b2\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0016J\u001e\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\r2\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0016\u00a8\u0006\u001a",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/bikeconfiguration/apiPackage/BikeServiceApi;",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bikeconfiguration/invokerPackage/infrastructure/ApiClient;",
         "basePath",
         "",
         "(Ljava/lang/String;)V",
         "deactivateComponentPost",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bikeconfiguration/modelPackage/GenericContainerResponse;",
         "userAgent",
         "body",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bikeconfiguration/modelPackage/DeactivateComponentContainerRequest;",
         "deactivateComponentPostRequestConfig",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bikeconfiguration/invokerPackage/infrastructure/RequestConfig;",
         "deactivateComponentPostWithHttpInfo",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bikeconfiguration/invokerPackage/infrastructure/ApiInfrastructureResponse;",
         "resetTuningDetectionPost",
         "resetTuningDetectionContainerRequest",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bikeconfiguration/modelPackage/ResetTuningDetectionContainerRequest;",
         "resetTuningDetectionPostRequestConfig",
         "resetTuningDetectionPostWithHttpInfo",
         "updateBikeIdPost",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bikeconfiguration/modelPackage/UpdateBikeIdResponseContainers;",
         "updateBikeIdContainerRequestBody",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bikeconfiguration/modelPackage/UpdateBikeIdContainerRequestBody;",
         "updateBikeIdPostRequestConfig",
         "updateBikeIdPostWithHttpInfo",
         "Companion",
         "bdp-obc-bike-configuration-client"
   }
)
public final class BikeServiceApi extends ApiClient {
   @NotNull
   public static final BikeServiceApi.Companion Companion = new BikeServiceApi.Companion(null);
   @NotNull
   private static final Lazy<String> defaultBasePath$delegate = LazyKt.lazy(BikeServiceApi.Companion$defaultBasePath$2.INSTANCE);

   public BikeServiceApi(@NotNull String basePath) {
      super(basePath);
      Intrinsics.checkNotNullParameter(basePath, "basePath");
   }

   public BikeServiceApi(String var1, int var2, DefaultConstructorMarker var3) {
      if ((var2 & 1) != 0) {
         var1 = Companion.getDefaultBasePath();
      }

      this(var1);
   }

   @NotNull
   public final GenericContainerResponse deactivateComponentPost(@NotNull String userAgent, @NotNull DeactivateComponentContainerRequest body) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Intrinsics.checkNotNullParameter(body, "body");
      ApiInfrastructureResponse localVarResponse = this.deactivateComponentPostWithHttpInfo(userAgent, body);
      switch (BikeServiceApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.invokerPackage.infrastructure.Success<*>"
            );
            Object var7 = ((Success)localVarResponse).getData();
            Intrinsics.checkNotNull(
               var7,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.modelPackage.GenericContainerResponse"
            );
            return (GenericContainerResponse)var7;
         case 2:
            throw new UnsupportedOperationException("Client does not support Informational responses.");
         case 3:
            throw new UnsupportedOperationException("Client does not support Redirection responses.");
         case 4:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.invokerPackage.infrastructure.ClientError<*>"
            );
            ClientError localVarError = (ClientError)localVarResponse;
            ClientException var6;
            int var8 = localVarError.getStatusCode();
            String var9 = localVarError.getMessage();
            if (var9 == null) {
               var9 = "";
            }

            var6 = new ClientException("Client error : " + var8 + " " + var9, localVarError.getStatusCode(), localVarResponse);
            throw var6;
         case 5:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.invokerPackage.infrastructure.ServerError<*>"
            );
            ServerError localVarError = (ServerError)localVarResponse;
            ServerException var10000;
            int var10002 = localVarError.getStatusCode();
            String var10003 = localVarError.getMessage();
            if (var10003 == null) {
               var10003 = "";
            }

            var10000 = new ServerException(
               "Server error : " + var10002 + " " + var10003, localVarError.getStatusCode(), localVarResponse
            );
            throw var10000;
         default:
            throw new NoWhenBranchMatchedException();
      }
   }

   @NotNull
   public final ApiInfrastructureResponse<GenericContainerResponse> deactivateComponentPostWithHttpInfo(
      @NotNull String userAgent, @NotNull DeactivateComponentContainerRequest body
   ) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Intrinsics.checkNotNullParameter(body, "body");
      RequestConfig localVariableConfig = this.deactivateComponentPostRequestConfig(userAgent, body);
      ApiClient this_$iv = this;
      int $i$f$request = 0;
      HttpUrl var10000 = HttpUrl.Companion.parse(this_$iv.getBaseUrl());
      if (var10000 == null) {
         throw new IllegalStateException("baseUrl is invalid.");
      }

      HttpUrl httpUrl$iv = var10000;
      ApiClient.access$updateAuthParams(this_$iv, localVariableConfig);
      Builder var170 = httpUrl$iv.newBuilder();
      String var10001 = localVariableConfig.getPath();
      char[] headers$iv = new char[]{'/'};
      Builder var30 = var170.addPathSegments(StringsKt.trimStart(var10001, headers$iv));
      Builder $this$request_u24lambda_u2d10$iv = var30;
      int $i$a$$apply$ApiClient$request$url$1$iv = 0;
      Map $this$forEach$iv$iv = localVariableConfig.getQuery();
      int $i$f$forEach = 0;

      for (Entry element$iv$iv : $this$forEach$iv$iv.entrySet()) {
         Entry query$iv = element$iv$iv;
         int $i$a$$forEach$ApiClient$request$url$1$1$iv = 0;
         Iterable $this$forEach$iv$ivx = (Iterable)query$iv.getValue();
         int $i$f$forEachx = 0;

         for (Object element$iv$ivx : $this$forEach$iv$ivx) {
            String queryValue$iv = (String)element$iv$ivx;
            int $i$a$$forEach$ApiClient$request$url$1$1$1$iv = 0;
            $this$request_u24lambda_u2d10$iv.addQueryParameter((String)query$iv.getKey(), queryValue$iv);
         }
      }

      HttpUrl url$iv = var30.build();
      CharSequence var31 = localVariableConfig.getHeaders().get("Content-Type");
      if (var31 == null || var31.length() == 0) {
         localVariableConfig.getHeaders().put("Content-Type", "application/json");
      }

      CharSequence var32 = localVariableConfig.getHeaders().get("Accept");
      if (var32 == null || var32.length() == 0) {
         localVariableConfig.getHeaders().put("Accept", "application/json");
      }

      Map headers$ivx = localVariableConfig.getHeaders();
      String var171 = (String)headers$ivx.get("Content-Type");
      if (var171 == null) {
         var171 = "";
      }

      if (Intrinsics.areEqual(var171, "")) {
         throw new IllegalStateException("Missing Content-Type header. This is required.");
      }

      String var172 = (String)headers$ivx.get("Accept");
      if (var172 == null) {
         var172 = "";
      }

      if (Intrinsics.areEqual(var172, "")) {
         throw new IllegalStateException("Missing Accept header. This is required.");
      }

      Object var173;
      Intrinsics.checkNotNull(var173, "null cannot be cast to non-null type kotlin.String");
      String var35 = KotlinBruecke.StringsKt_substringBefore$default(var173, ";", null, 2, null);
      Intrinsics.checkNotNullExpressionValue(var173, "getDefault()");
      Intrinsics.checkNotNullExpressionValue(var173, "this as java.lang.String).toLowerCase(locale)");
      String contentType$iv = (String)var173;

      headers$ivx.get("Content-Type");
      var35.toLowerCase(Locale.getDefault());
      okhttp3.Request.Builder var37 = switch (ApiClient.WhenMappings.$EnumSwitchMapping$0[localVariableConfig.getMethod().ordinal()]) {
         case 1 -> {
            okhttp3.Request.Builder var192 = new okhttp3.Request.Builder().url(url$iv);
            ApiClient var44 = this_$iv;
            Object var49 = localVariableConfig.getBody();
            okhttp3.Request.Builder var123 = var192;
            int $i$f$requestBody = 0;
            RequestBody var193;
            if (var49 instanceof File) {
               var193 = RequestBody.Companion.create((File)var49, MediaType.Companion.parse(contentType$iv));
            } else if (Intrinsics.areEqual(contentType$iv, "multipart/form-data")) {
               okhttp3.MultipartBody.Builder var66 = new okhttp3.MultipartBody.Builder().setType(MultipartBody.FORM);
               okhttp3.MultipartBody.Builder $this$requestBody_u24lambda_u2d1$iv$iv = var66;
               int $i$a$$apply$ApiClient$requestBody$1$iv$iv = 0;
               Intrinsics.checkNotNull(var49, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var49;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var130 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$1$1$iv$iv = 0;
                  String key$iv$iv = (String)var130.getKey();
                  Object value$iv$iv = var130.getValue();
                  if (value$iv$iv instanceof File) {
                     Headers.Companion var195 = Headers.Companion;
                     String[] var160 = new String[]{
                        "Content-Disposition", "form-data; name=\"" + key$iv$iv + "\"; filename=\"" + ((File)value$iv$iv).getName() + "\""
                     };
                     Headers partHeaders$iv$iv = var195.of(var160);
                     MediaType fileMediaType$iv$iv = MediaType.Companion.parse(ApiClient.access$guessContentTypeFromFile(var44, (File)value$iv$iv));
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(partHeaders$iv$iv, RequestBody.Companion.create((File)value$iv$iv, fileMediaType$iv$iv));
                  } else {
                     Headers.Companion var196 = Headers.Companion;
                     String[] var162 = new String[]{"Content-Disposition", "form-data; name=\"" + key$iv$iv + "\""};
                     Headers partHeaders$iv$iv = var196.of(var162);
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(
                        partHeaders$iv$iv, RequestBody.Companion.create(ApiClient.access$parameterToString(var44, value$iv$iv), null)
                     );
                  }
               }

               var193 = var66.build();
            } else if (!Intrinsics.areEqual(contentType$iv, "application/x-www-form-urlencoded")) {
               if (!Intrinsics.areEqual(contentType$iv, "application/json")
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api+json", false, 2, null)
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api.v2+json", false, 2, null)) {
                  if (Intrinsics.areEqual(contentType$iv, "application/xml")) {
                     throw new UnsupportedOperationException("xml not currently supported.");
                  }

                  throw new UnsupportedOperationException("requestBody currently only supports JSON body and File body.");
               }

               RequestBody.Companion var194 = RequestBody.Companion;
               var10001 = _MoshiKotlinExtensionsKt.<Object>adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(DeactivateComponentContainerRequest.class))
                  .toJson(var49);
               Intrinsics.checkNotNullExpressionValue(var10001, "moshi.adapter<T>(kotlin.\u2026eOf<T>()).toJson(content)");
               var193 = var194.create(var10001, MediaType.Companion.parse(contentType$iv));
            } else {
               okhttp3.FormBody.Builder var65 = new okhttp3.FormBody.Builder();
               okhttp3.FormBody.Builder $this$requestBody_u24lambda_u2d3$iv$iv = var65;
               int $i$a$$apply$ApiClient$requestBody$2$iv$iv = 0;
               Intrinsics.checkNotNull(var49, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var49;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var129 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$2$1$iv$iv = 0;
                  String key$iv$iv = (String)var129.getKey();
                  Object value$iv$iv = var129.getValue();
                  $this$requestBody_u24lambda_u2d3$iv$iv.add(key$iv$iv, ApiClient.access$parameterToString(var44, value$iv$iv));
               }

               var193 = var65.build();
            }

            yield var123.delete(var193);
         }
         case 2 -> new okhttp3.Request.Builder().url(url$iv);
         case 3 -> new okhttp3.Request.Builder().url(url$iv).head();
         case 4 -> {
            okhttp3.Request.Builder var187 = new okhttp3.Request.Builder().url(url$iv);
            ApiClient var43 = this_$iv;
            Object var48 = localVariableConfig.getBody();
            okhttp3.Request.Builder var122 = var187;
            int $i$f$requestBody = 0;
            RequestBody var188;
            if (var48 instanceof File) {
               var188 = RequestBody.Companion.create((File)var48, MediaType.Companion.parse(contentType$iv));
            } else if (Intrinsics.areEqual(contentType$iv, "multipart/form-data")) {
               okhttp3.MultipartBody.Builder var64 = new okhttp3.MultipartBody.Builder().setType(MultipartBody.FORM);
               okhttp3.MultipartBody.Builder $this$requestBody_u24lambda_u2d1$iv$iv = var64;
               int $i$a$$apply$ApiClient$requestBody$1$iv$iv = 0;
               Intrinsics.checkNotNull(var48, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var48;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var128 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$1$1$iv$iv = 0;
                  String key$iv$iv = (String)var128.getKey();
                  Object value$iv$iv = var128.getValue();
                  if (value$iv$iv instanceof File) {
                     Headers.Companion var190 = Headers.Companion;
                     String[] var157 = new String[]{
                        "Content-Disposition", "form-data; name=\"" + key$iv$iv + "\"; filename=\"" + ((File)value$iv$iv).getName() + "\""
                     };
                     Headers partHeaders$iv$iv = var190.of(var157);
                     MediaType fileMediaType$iv$iv = MediaType.Companion.parse(ApiClient.access$guessContentTypeFromFile(var43, (File)value$iv$iv));
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(partHeaders$iv$iv, RequestBody.Companion.create((File)value$iv$iv, fileMediaType$iv$iv));
                  } else {
                     Headers.Companion var191 = Headers.Companion;
                     String[] var159 = new String[]{"Content-Disposition", "form-data; name=\"" + key$iv$iv + "\""};
                     Headers partHeaders$iv$iv = var191.of(var159);
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(
                        partHeaders$iv$iv, RequestBody.Companion.create(ApiClient.access$parameterToString(var43, value$iv$iv), null)
                     );
                  }
               }

               var188 = var64.build();
            } else if (!Intrinsics.areEqual(contentType$iv, "application/x-www-form-urlencoded")) {
               if (!Intrinsics.areEqual(contentType$iv, "application/json")
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api+json", false, 2, null)
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api.v2+json", false, 2, null)) {
                  if (Intrinsics.areEqual(contentType$iv, "application/xml")) {
                     throw new UnsupportedOperationException("xml not currently supported.");
                  }

                  throw new UnsupportedOperationException("requestBody currently only supports JSON body and File body.");
               }

               RequestBody.Companion var189 = RequestBody.Companion;
               var10001 = _MoshiKotlinExtensionsKt.<Object>adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(DeactivateComponentContainerRequest.class))
                  .toJson(var48);
               Intrinsics.checkNotNullExpressionValue(var10001, "moshi.adapter<T>(kotlin.\u2026eOf<T>()).toJson(content)");
               var188 = var189.create(var10001, MediaType.Companion.parse(contentType$iv));
            } else {
               okhttp3.FormBody.Builder var63 = new okhttp3.FormBody.Builder();
               okhttp3.FormBody.Builder $this$requestBody_u24lambda_u2d3$iv$iv = var63;
               int $i$a$$apply$ApiClient$requestBody$2$iv$iv = 0;
               Intrinsics.checkNotNull(var48, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var48;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var127 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$2$1$iv$iv = 0;
                  String key$iv$iv = (String)var127.getKey();
                  Object value$iv$iv = var127.getValue();
                  $this$requestBody_u24lambda_u2d3$iv$iv.add(key$iv$iv, ApiClient.access$parameterToString(var43, value$iv$iv));
               }

               var188 = var63.build();
            }

            yield var122.patch(var188);
         }
         case 5 -> {
            okhttp3.Request.Builder var182 = new okhttp3.Request.Builder().url(url$iv);
            ApiClient var42 = this_$iv;
            Object var47 = localVariableConfig.getBody();
            okhttp3.Request.Builder var121 = var182;
            int $i$f$requestBody = 0;
            RequestBody var183;
            if (var47 instanceof File) {
               var183 = RequestBody.Companion.create((File)var47, MediaType.Companion.parse(contentType$iv));
            } else if (Intrinsics.areEqual(contentType$iv, "multipart/form-data")) {
               okhttp3.MultipartBody.Builder var62 = new okhttp3.MultipartBody.Builder().setType(MultipartBody.FORM);
               okhttp3.MultipartBody.Builder $this$requestBody_u24lambda_u2d1$iv$iv = var62;
               int $i$a$$apply$ApiClient$requestBody$1$iv$iv = 0;
               Intrinsics.checkNotNull(var47, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var47;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var126 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$1$1$iv$iv = 0;
                  String key$iv$iv = (String)var126.getKey();
                  Object value$iv$iv = var126.getValue();
                  if (value$iv$iv instanceof File) {
                     Headers.Companion var185 = Headers.Companion;
                     String[] var154 = new String[]{
                        "Content-Disposition", "form-data; name=\"" + key$iv$iv + "\"; filename=\"" + ((File)value$iv$iv).getName() + "\""
                     };
                     Headers partHeaders$iv$iv = var185.of(var154);
                     MediaType fileMediaType$iv$iv = MediaType.Companion.parse(ApiClient.access$guessContentTypeFromFile(var42, (File)value$iv$iv));
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(partHeaders$iv$iv, RequestBody.Companion.create((File)value$iv$iv, fileMediaType$iv$iv));
                  } else {
                     Headers.Companion var186 = Headers.Companion;
                     String[] var156 = new String[]{"Content-Disposition", "form-data; name=\"" + key$iv$iv + "\""};
                     Headers partHeaders$iv$iv = var186.of(var156);
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(
                        partHeaders$iv$iv, RequestBody.Companion.create(ApiClient.access$parameterToString(var42, value$iv$iv), null)
                     );
                  }
               }

               var183 = var62.build();
            } else if (!Intrinsics.areEqual(contentType$iv, "application/x-www-form-urlencoded")) {
               if (!Intrinsics.areEqual(contentType$iv, "application/json")
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api+json", false, 2, null)
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api.v2+json", false, 2, null)) {
                  if (Intrinsics.areEqual(contentType$iv, "application/xml")) {
                     throw new UnsupportedOperationException("xml not currently supported.");
                  }

                  throw new UnsupportedOperationException("requestBody currently only supports JSON body and File body.");
               }

               RequestBody.Companion var184 = RequestBody.Companion;
               var10001 = _MoshiKotlinExtensionsKt.<Object>adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(DeactivateComponentContainerRequest.class))
                  .toJson(var47);
               Intrinsics.checkNotNullExpressionValue(var10001, "moshi.adapter<T>(kotlin.\u2026eOf<T>()).toJson(content)");
               var183 = var184.create(var10001, MediaType.Companion.parse(contentType$iv));
            } else {
               okhttp3.FormBody.Builder var61 = new okhttp3.FormBody.Builder();
               okhttp3.FormBody.Builder $this$requestBody_u24lambda_u2d3$iv$iv = var61;
               int $i$a$$apply$ApiClient$requestBody$2$iv$iv = 0;
               Intrinsics.checkNotNull(var47, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var47;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var125 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$2$1$iv$iv = 0;
                  String key$iv$iv = (String)var125.getKey();
                  Object value$iv$iv = var125.getValue();
                  $this$requestBody_u24lambda_u2d3$iv$iv.add(key$iv$iv, ApiClient.access$parameterToString(var42, value$iv$iv));
               }

               var183 = var61.build();
            }

            yield var121.put(var183);
         }
         case 6 -> {
            okhttp3.Request.Builder var177 = new okhttp3.Request.Builder().url(url$iv);
            ApiClient var41 = this_$iv;
            Object var46 = localVariableConfig.getBody();
            okhttp3.Request.Builder var23 = var177;
            int $i$f$requestBody = 0;
            RequestBody var178;
            if (var46 instanceof File) {
               var178 = RequestBody.Companion.create((File)var46, MediaType.Companion.parse(contentType$iv));
            } else if (Intrinsics.areEqual(contentType$iv, "multipart/form-data")) {
               okhttp3.MultipartBody.Builder var60 = new okhttp3.MultipartBody.Builder().setType(MultipartBody.FORM);
               okhttp3.MultipartBody.Builder $this$requestBody_u24lambda_u2d1$iv$iv = var60;
               int $i$a$$apply$ApiClient$requestBody$1$iv$iv = 0;
               Intrinsics.checkNotNull(var46, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var46;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var124 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$1$1$iv$iv = 0;
                  String key$iv$iv = (String)var124.getKey();
                  Object value$iv$iv = var124.getValue();
                  if (value$iv$iv instanceof File) {
                     Headers.Companion var180 = Headers.Companion;
                     String[] fileMediaType$iv$iv = new String[]{
                        "Content-Disposition", "form-data; name=\"" + key$iv$iv + "\"; filename=\"" + ((File)value$iv$iv).getName() + "\""
                     };
                     Headers partHeaders$iv$iv = var180.of(fileMediaType$iv$iv);
                     MediaType fileMediaType$iv$iv = MediaType.Companion.parse(ApiClient.access$guessContentTypeFromFile(var41, (File)value$iv$iv));
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(partHeaders$iv$iv, RequestBody.Companion.create((File)value$iv$iv, fileMediaType$iv$iv));
                  } else {
                     Headers.Companion var181 = Headers.Companion;
                     String[] var153 = new String[]{"Content-Disposition", "form-data; name=\"" + key$iv$iv + "\""};
                     Headers partHeaders$iv$iv = var181.of(var153);
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(
                        partHeaders$iv$iv, RequestBody.Companion.create(ApiClient.access$parameterToString(var41, value$iv$iv), null)
                     );
                  }
               }

               var178 = var60.build();
            } else if (!Intrinsics.areEqual(contentType$iv, "application/x-www-form-urlencoded")) {
               if (!Intrinsics.areEqual(contentType$iv, "application/json")
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api+json", false, 2, null)
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api.v2+json", false, 2, null)) {
                  if (Intrinsics.areEqual(contentType$iv, "application/xml")) {
                     throw new UnsupportedOperationException("xml not currently supported.");
                  }

                  throw new UnsupportedOperationException("requestBody currently only supports JSON body and File body.");
               }

               RequestBody.Companion var179 = RequestBody.Companion;
               var10001 = _MoshiKotlinExtensionsKt.<Object>adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(DeactivateComponentContainerRequest.class))
                  .toJson(var46);
               Intrinsics.checkNotNullExpressionValue(var10001, "moshi.adapter<T>(kotlin.\u2026eOf<T>()).toJson(content)");
               var178 = var179.create(var10001, MediaType.Companion.parse(contentType$iv));
            } else {
               okhttp3.FormBody.Builder var59 = new okhttp3.FormBody.Builder();
               okhttp3.FormBody.Builder $this$requestBody_u24lambda_u2d3$iv$iv = var59;
               int $i$a$$apply$ApiClient$requestBody$2$iv$iv = 0;
               Intrinsics.checkNotNull(var46, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var46;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var24 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$2$1$iv$iv = 0;
                  String key$iv$iv = (String)var24.getKey();
                  Object value$iv$iv = var24.getValue();
                  $this$requestBody_u24lambda_u2d3$iv$iv.add(key$iv$iv, ApiClient.access$parameterToString(var41, value$iv$iv));
               }

               var178 = var59.build();
            }

            yield var23.post(var178);
         }
         case 7 -> new okhttp3.Request.Builder().url(url$iv).method("OPTIONS", null);
         default -> throw new NoWhenBranchMatchedException();
      };
      okhttp3.Request.Builder $this$request_u24lambda_u2d12$iv = var37;
      int $i$a$$apply$ApiClient$request$request$1$iv = 0;
      Map $this$forEach$iv$ivx = headers$ivx;
      int $i$f$forEachx = 0;

      for (Entry element$iv$iv : $this$forEach$iv$ivx.entrySet()) {
         Entry header$iv = element$iv$iv;
         int $i$a$$forEach$ApiClient$request$request$1$1$iv = 0;
         $this$request_u24lambda_u2d12$iv.addHeader((String)header$iv.getKey(), (String)header$iv.getValue());
      }

      label243: {
         Request request$iv = var37.build();
         response$iv = ApiClient.Companion.getClient().newCall(request$iv).execute();
         var173 = KotlinBruecke.Response_header$default(response$iv, "Content-Type", null, 2, null);
         if (var173 != null) {
            var173 = KotlinBruecke.StringsKt_substringBefore$default(var173, ";", null, 2, null);
            if (var173 != null) {
               String var57 = var173;
               Locale var200 = Locale.getDefault();
               Intrinsics.checkNotNullExpressionValue(var200, "getDefault()");
               var199 = var57.toLowerCase(var200);
               Intrinsics.checkNotNullExpressionValue(var199, "this as java.lang.String).toLowerCase(locale)");
               break label243;
            }
         }

         var199 = null;
      }

      String accept$iv = var199;
      ApiInfrastructureResponse var201;
      if (response$iv.isRedirect()) {
         var201 = new Redirection(response$iv.code(), response$iv.headers().toMultimap());
      } else if (ResponseExtensionsKt.isInformational(response$iv)) {
         var201 = new Informational(response$iv.message(), response$iv.code(), response$iv.headers().toMultimap());
      } else if (response$iv.isSuccessful()) {
         Success var202;
         ResponseBody body$iv$iv = response$iv.body();
         $i$f$forEachx = 0;
         Object var10002;
         if (body$iv$iv == null) {
            var10002 = null;
         } else if (Intrinsics.areEqual(GenericContainerResponse.class, File.class)) {
            File f$iv$iv = Files.createTempFile("tmp.com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.invokerPackage", null).toFile();
            f$iv$iv.deleteOnExit();
            body$iv$iv.byteStream().transferTo(Files.newOutputStream(f$iv$iv.toPath()));
            var10002 = (GenericContainerResponse)f$iv$iv;
         } else {
            String bodyContent$iv$iv = body$iv$iv.string();
            if (bodyContent$iv$iv.length() == 0) {
               var10002 = null;
            } else {
               if (!Intrinsics.areEqual(accept$iv, "application/json")
                  && (accept$iv != null ? !KotlinBruecke.StringsKt_startsWith$default(accept$iv, "application/vnd.api+json", false, 2, null) : true)
                  && (accept$iv != null ? !KotlinBruecke.StringsKt_startsWith$default(accept$iv, "application/vnd.api.v2+json", false, 2, null) : true)) {
                  throw new UnsupportedOperationException("responseBody currently only supports JSON body.");
               }

               var10002 = _MoshiKotlinExtensionsKt.adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(GenericContainerResponse.class))
                  .fromJson(bodyContent$iv$iv);
            }
         }

         var202 = new Success(var10002, response$iv.code(), response$iv.headers().toMultimap());
         var201 = var202;
      } else if (ResponseExtensionsKt.isClientError(response$iv)) {
         ResponseBody var10003 = response$iv.body();
         var201 = new ClientError(response$iv.message(), var10003 != null ? var10003.string() : null, response$iv.code(), response$iv.headers().toMultimap());
      } else {
         ResponseBody var207 = response$iv.body();
         var201 = new ServerError(response$iv.message(), var207 != null ? var207.string() : null, response$iv.code(), response$iv.headers().toMultimap());
      }

      return var201;
   }

   @NotNull
   public final RequestConfig<DeactivateComponentContainerRequest> deactivateComponentPostRequestConfig(
      @NotNull String userAgent, @NotNull DeactivateComponentContainerRequest body
   ) {
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Intrinsics.checkNotNullParameter(body, "body");
      DeactivateComponentContainerRequest localVariableBody = body;
      Map localVariableQuery = new LinkedHashMap();
      Map localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "application/json");
      localVariableHeaders.put("Content-Type", "application/json");
      String var6 = userAgent;
      String $this$deactivateComponentPostRequestConfig_u24lambda_u2d0 = var6;
      int $i$a$$apply$BikeServiceApi$deactivateComponentPostRequestConfig$1 = 0;
      localVariableHeaders.put("User-Agent", $this$deactivateComponentPostRequestConfig_u24lambda_u2d0.toString());
      RequestMethod var9 = RequestMethod.POST;
      return new RequestConfig<>(var9, "/deactivate-component", localVariableHeaders, localVariableQuery, localVariableBody);
   }

   @NotNull
   public final GenericContainerResponse resetTuningDetectionPost(
      @NotNull String userAgent, @NotNull ResetTuningDetectionContainerRequest resetTuningDetectionContainerRequest
   ) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Intrinsics.checkNotNullParameter(resetTuningDetectionContainerRequest, "resetTuningDetectionContainerRequest");
      ApiInfrastructureResponse localVarResponse = this.resetTuningDetectionPostWithHttpInfo(userAgent, resetTuningDetectionContainerRequest);
      switch (BikeServiceApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.invokerPackage.infrastructure.Success<*>"
            );
            Object var7 = ((Success)localVarResponse).getData();
            Intrinsics.checkNotNull(
               var7,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.modelPackage.GenericContainerResponse"
            );
            return (GenericContainerResponse)var7;
         case 2:
            throw new UnsupportedOperationException("Client does not support Informational responses.");
         case 3:
            throw new UnsupportedOperationException("Client does not support Redirection responses.");
         case 4:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.invokerPackage.infrastructure.ClientError<*>"
            );
            ClientError localVarError = (ClientError)localVarResponse;
            ClientException var6;
            int var8 = localVarError.getStatusCode();
            String var9 = localVarError.getMessage();
            if (var9 == null) {
               var9 = "";
            }

            var6 = new ClientException("Client error : " + var8 + " " + var9, localVarError.getStatusCode(), localVarResponse);
            throw var6;
         case 5:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.invokerPackage.infrastructure.ServerError<*>"
            );
            ServerError localVarError = (ServerError)localVarResponse;
            ServerException var10000;
            int var10002 = localVarError.getStatusCode();
            String var10003 = localVarError.getMessage();
            if (var10003 == null) {
               var10003 = "";
            }

            var10000 = new ServerException(
               "Server error : " + var10002 + " " + var10003, localVarError.getStatusCode(), localVarResponse
            );
            throw var10000;
         default:
            throw new NoWhenBranchMatchedException();
      }
   }

   @NotNull
   public final ApiInfrastructureResponse<GenericContainerResponse> resetTuningDetectionPostWithHttpInfo(
      @NotNull String userAgent, @NotNull ResetTuningDetectionContainerRequest resetTuningDetectionContainerRequest
   ) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Intrinsics.checkNotNullParameter(resetTuningDetectionContainerRequest, "resetTuningDetectionContainerRequest");
      RequestConfig localVariableConfig = this.resetTuningDetectionPostRequestConfig(userAgent, resetTuningDetectionContainerRequest);
      ApiClient this_$iv = this;
      int $i$f$request = 0;
      HttpUrl var10000 = HttpUrl.Companion.parse(this_$iv.getBaseUrl());
      if (var10000 == null) {
         throw new IllegalStateException("baseUrl is invalid.");
      }

      HttpUrl httpUrl$iv = var10000;
      ApiClient.access$updateAuthParams(this_$iv, localVariableConfig);
      Builder var170 = httpUrl$iv.newBuilder();
      String var10001 = localVariableConfig.getPath();
      char[] headers$iv = new char[]{'/'};
      Builder var30 = var170.addPathSegments(StringsKt.trimStart(var10001, headers$iv));
      Builder $this$request_u24lambda_u2d10$iv = var30;
      int $i$a$$apply$ApiClient$request$url$1$iv = 0;
      Map $this$forEach$iv$iv = localVariableConfig.getQuery();
      int $i$f$forEach = 0;

      for (Entry element$iv$iv : $this$forEach$iv$iv.entrySet()) {
         Entry query$iv = element$iv$iv;
         int $i$a$$forEach$ApiClient$request$url$1$1$iv = 0;
         Iterable $this$forEach$iv$ivx = (Iterable)query$iv.getValue();
         int $i$f$forEachx = 0;

         for (Object element$iv$ivx : $this$forEach$iv$ivx) {
            String queryValue$iv = (String)element$iv$ivx;
            int $i$a$$forEach$ApiClient$request$url$1$1$1$iv = 0;
            $this$request_u24lambda_u2d10$iv.addQueryParameter((String)query$iv.getKey(), queryValue$iv);
         }
      }

      HttpUrl url$iv = var30.build();
      CharSequence var31 = localVariableConfig.getHeaders().get("Content-Type");
      if (var31 == null || var31.length() == 0) {
         localVariableConfig.getHeaders().put("Content-Type", "application/json");
      }

      CharSequence var32 = localVariableConfig.getHeaders().get("Accept");
      if (var32 == null || var32.length() == 0) {
         localVariableConfig.getHeaders().put("Accept", "application/json");
      }

      Map headers$ivx = localVariableConfig.getHeaders();
      String var171 = (String)headers$ivx.get("Content-Type");
      if (var171 == null) {
         var171 = "";
      }

      if (Intrinsics.areEqual(var171, "")) {
         throw new IllegalStateException("Missing Content-Type header. This is required.");
      }

      String var172 = (String)headers$ivx.get("Accept");
      if (var172 == null) {
         var172 = "";
      }

      if (Intrinsics.areEqual(var172, "")) {
         throw new IllegalStateException("Missing Accept header. This is required.");
      }

      Object var173;
      Intrinsics.checkNotNull(var173, "null cannot be cast to non-null type kotlin.String");
      String var35 = KotlinBruecke.StringsKt_substringBefore$default(var173, ";", null, 2, null);
      Intrinsics.checkNotNullExpressionValue(var173, "getDefault()");
      Intrinsics.checkNotNullExpressionValue(var173, "this as java.lang.String).toLowerCase(locale)");
      String contentType$iv = (String)var173;

      headers$ivx.get("Content-Type");
      var35.toLowerCase(Locale.getDefault());
      okhttp3.Request.Builder var37 = switch (ApiClient.WhenMappings.$EnumSwitchMapping$0[localVariableConfig.getMethod().ordinal()]) {
         case 1 -> {
            okhttp3.Request.Builder var192 = new okhttp3.Request.Builder().url(url$iv);
            ApiClient var44 = this_$iv;
            Object var49 = localVariableConfig.getBody();
            okhttp3.Request.Builder var123 = var192;
            int $i$f$requestBody = 0;
            RequestBody var193;
            if (var49 instanceof File) {
               var193 = RequestBody.Companion.create((File)var49, MediaType.Companion.parse(contentType$iv));
            } else if (Intrinsics.areEqual(contentType$iv, "multipart/form-data")) {
               okhttp3.MultipartBody.Builder var66 = new okhttp3.MultipartBody.Builder().setType(MultipartBody.FORM);
               okhttp3.MultipartBody.Builder $this$requestBody_u24lambda_u2d1$iv$iv = var66;
               int $i$a$$apply$ApiClient$requestBody$1$iv$iv = 0;
               Intrinsics.checkNotNull(var49, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var49;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var130 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$1$1$iv$iv = 0;
                  String key$iv$iv = (String)var130.getKey();
                  Object value$iv$iv = var130.getValue();
                  if (value$iv$iv instanceof File) {
                     Headers.Companion var195 = Headers.Companion;
                     String[] var160 = new String[]{
                        "Content-Disposition", "form-data; name=\"" + key$iv$iv + "\"; filename=\"" + ((File)value$iv$iv).getName() + "\""
                     };
                     Headers partHeaders$iv$iv = var195.of(var160);
                     MediaType fileMediaType$iv$iv = MediaType.Companion.parse(ApiClient.access$guessContentTypeFromFile(var44, (File)value$iv$iv));
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(partHeaders$iv$iv, RequestBody.Companion.create((File)value$iv$iv, fileMediaType$iv$iv));
                  } else {
                     Headers.Companion var196 = Headers.Companion;
                     String[] var162 = new String[]{"Content-Disposition", "form-data; name=\"" + key$iv$iv + "\""};
                     Headers partHeaders$iv$iv = var196.of(var162);
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(
                        partHeaders$iv$iv, RequestBody.Companion.create(ApiClient.access$parameterToString(var44, value$iv$iv), null)
                     );
                  }
               }

               var193 = var66.build();
            } else if (!Intrinsics.areEqual(contentType$iv, "application/x-www-form-urlencoded")) {
               if (!Intrinsics.areEqual(contentType$iv, "application/json")
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api+json", false, 2, null)
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api.v2+json", false, 2, null)) {
                  if (Intrinsics.areEqual(contentType$iv, "application/xml")) {
                     throw new UnsupportedOperationException("xml not currently supported.");
                  }

                  throw new UnsupportedOperationException("requestBody currently only supports JSON body and File body.");
               }

               RequestBody.Companion var194 = RequestBody.Companion;
               var10001 = _MoshiKotlinExtensionsKt.<Object>adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(ResetTuningDetectionContainerRequest.class))
                  .toJson(var49);
               Intrinsics.checkNotNullExpressionValue(var10001, "moshi.adapter<T>(kotlin.\u2026eOf<T>()).toJson(content)");
               var193 = var194.create(var10001, MediaType.Companion.parse(contentType$iv));
            } else {
               okhttp3.FormBody.Builder var65 = new okhttp3.FormBody.Builder();
               okhttp3.FormBody.Builder $this$requestBody_u24lambda_u2d3$iv$iv = var65;
               int $i$a$$apply$ApiClient$requestBody$2$iv$iv = 0;
               Intrinsics.checkNotNull(var49, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var49;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var129 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$2$1$iv$iv = 0;
                  String key$iv$iv = (String)var129.getKey();
                  Object value$iv$iv = var129.getValue();
                  $this$requestBody_u24lambda_u2d3$iv$iv.add(key$iv$iv, ApiClient.access$parameterToString(var44, value$iv$iv));
               }

               var193 = var65.build();
            }

            yield var123.delete(var193);
         }
         case 2 -> new okhttp3.Request.Builder().url(url$iv);
         case 3 -> new okhttp3.Request.Builder().url(url$iv).head();
         case 4 -> {
            okhttp3.Request.Builder var187 = new okhttp3.Request.Builder().url(url$iv);
            ApiClient var43 = this_$iv;
            Object var48 = localVariableConfig.getBody();
            okhttp3.Request.Builder var122 = var187;
            int $i$f$requestBody = 0;
            RequestBody var188;
            if (var48 instanceof File) {
               var188 = RequestBody.Companion.create((File)var48, MediaType.Companion.parse(contentType$iv));
            } else if (Intrinsics.areEqual(contentType$iv, "multipart/form-data")) {
               okhttp3.MultipartBody.Builder var64 = new okhttp3.MultipartBody.Builder().setType(MultipartBody.FORM);
               okhttp3.MultipartBody.Builder $this$requestBody_u24lambda_u2d1$iv$iv = var64;
               int $i$a$$apply$ApiClient$requestBody$1$iv$iv = 0;
               Intrinsics.checkNotNull(var48, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var48;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var128 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$1$1$iv$iv = 0;
                  String key$iv$iv = (String)var128.getKey();
                  Object value$iv$iv = var128.getValue();
                  if (value$iv$iv instanceof File) {
                     Headers.Companion var190 = Headers.Companion;
                     String[] var157 = new String[]{
                        "Content-Disposition", "form-data; name=\"" + key$iv$iv + "\"; filename=\"" + ((File)value$iv$iv).getName() + "\""
                     };
                     Headers partHeaders$iv$iv = var190.of(var157);
                     MediaType fileMediaType$iv$iv = MediaType.Companion.parse(ApiClient.access$guessContentTypeFromFile(var43, (File)value$iv$iv));
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(partHeaders$iv$iv, RequestBody.Companion.create((File)value$iv$iv, fileMediaType$iv$iv));
                  } else {
                     Headers.Companion var191 = Headers.Companion;
                     String[] var159 = new String[]{"Content-Disposition", "form-data; name=\"" + key$iv$iv + "\""};
                     Headers partHeaders$iv$iv = var191.of(var159);
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(
                        partHeaders$iv$iv, RequestBody.Companion.create(ApiClient.access$parameterToString(var43, value$iv$iv), null)
                     );
                  }
               }

               var188 = var64.build();
            } else if (!Intrinsics.areEqual(contentType$iv, "application/x-www-form-urlencoded")) {
               if (!Intrinsics.areEqual(contentType$iv, "application/json")
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api+json", false, 2, null)
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api.v2+json", false, 2, null)) {
                  if (Intrinsics.areEqual(contentType$iv, "application/xml")) {
                     throw new UnsupportedOperationException("xml not currently supported.");
                  }

                  throw new UnsupportedOperationException("requestBody currently only supports JSON body and File body.");
               }

               RequestBody.Companion var189 = RequestBody.Companion;
               var10001 = _MoshiKotlinExtensionsKt.<Object>adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(ResetTuningDetectionContainerRequest.class))
                  .toJson(var48);
               Intrinsics.checkNotNullExpressionValue(var10001, "moshi.adapter<T>(kotlin.\u2026eOf<T>()).toJson(content)");
               var188 = var189.create(var10001, MediaType.Companion.parse(contentType$iv));
            } else {
               okhttp3.FormBody.Builder var63 = new okhttp3.FormBody.Builder();
               okhttp3.FormBody.Builder $this$requestBody_u24lambda_u2d3$iv$iv = var63;
               int $i$a$$apply$ApiClient$requestBody$2$iv$iv = 0;
               Intrinsics.checkNotNull(var48, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var48;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var127 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$2$1$iv$iv = 0;
                  String key$iv$iv = (String)var127.getKey();
                  Object value$iv$iv = var127.getValue();
                  $this$requestBody_u24lambda_u2d3$iv$iv.add(key$iv$iv, ApiClient.access$parameterToString(var43, value$iv$iv));
               }

               var188 = var63.build();
            }

            yield var122.patch(var188);
         }
         case 5 -> {
            okhttp3.Request.Builder var182 = new okhttp3.Request.Builder().url(url$iv);
            ApiClient var42 = this_$iv;
            Object var47 = localVariableConfig.getBody();
            okhttp3.Request.Builder var121 = var182;
            int $i$f$requestBody = 0;
            RequestBody var183;
            if (var47 instanceof File) {
               var183 = RequestBody.Companion.create((File)var47, MediaType.Companion.parse(contentType$iv));
            } else if (Intrinsics.areEqual(contentType$iv, "multipart/form-data")) {
               okhttp3.MultipartBody.Builder var62 = new okhttp3.MultipartBody.Builder().setType(MultipartBody.FORM);
               okhttp3.MultipartBody.Builder $this$requestBody_u24lambda_u2d1$iv$iv = var62;
               int $i$a$$apply$ApiClient$requestBody$1$iv$iv = 0;
               Intrinsics.checkNotNull(var47, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var47;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var126 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$1$1$iv$iv = 0;
                  String key$iv$iv = (String)var126.getKey();
                  Object value$iv$iv = var126.getValue();
                  if (value$iv$iv instanceof File) {
                     Headers.Companion var185 = Headers.Companion;
                     String[] var154 = new String[]{
                        "Content-Disposition", "form-data; name=\"" + key$iv$iv + "\"; filename=\"" + ((File)value$iv$iv).getName() + "\""
                     };
                     Headers partHeaders$iv$iv = var185.of(var154);
                     MediaType fileMediaType$iv$iv = MediaType.Companion.parse(ApiClient.access$guessContentTypeFromFile(var42, (File)value$iv$iv));
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(partHeaders$iv$iv, RequestBody.Companion.create((File)value$iv$iv, fileMediaType$iv$iv));
                  } else {
                     Headers.Companion var186 = Headers.Companion;
                     String[] var156 = new String[]{"Content-Disposition", "form-data; name=\"" + key$iv$iv + "\""};
                     Headers partHeaders$iv$iv = var186.of(var156);
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(
                        partHeaders$iv$iv, RequestBody.Companion.create(ApiClient.access$parameterToString(var42, value$iv$iv), null)
                     );
                  }
               }

               var183 = var62.build();
            } else if (!Intrinsics.areEqual(contentType$iv, "application/x-www-form-urlencoded")) {
               if (!Intrinsics.areEqual(contentType$iv, "application/json")
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api+json", false, 2, null)
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api.v2+json", false, 2, null)) {
                  if (Intrinsics.areEqual(contentType$iv, "application/xml")) {
                     throw new UnsupportedOperationException("xml not currently supported.");
                  }

                  throw new UnsupportedOperationException("requestBody currently only supports JSON body and File body.");
               }

               RequestBody.Companion var184 = RequestBody.Companion;
               var10001 = _MoshiKotlinExtensionsKt.<Object>adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(ResetTuningDetectionContainerRequest.class))
                  .toJson(var47);
               Intrinsics.checkNotNullExpressionValue(var10001, "moshi.adapter<T>(kotlin.\u2026eOf<T>()).toJson(content)");
               var183 = var184.create(var10001, MediaType.Companion.parse(contentType$iv));
            } else {
               okhttp3.FormBody.Builder var61 = new okhttp3.FormBody.Builder();
               okhttp3.FormBody.Builder $this$requestBody_u24lambda_u2d3$iv$iv = var61;
               int $i$a$$apply$ApiClient$requestBody$2$iv$iv = 0;
               Intrinsics.checkNotNull(var47, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var47;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var125 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$2$1$iv$iv = 0;
                  String key$iv$iv = (String)var125.getKey();
                  Object value$iv$iv = var125.getValue();
                  $this$requestBody_u24lambda_u2d3$iv$iv.add(key$iv$iv, ApiClient.access$parameterToString(var42, value$iv$iv));
               }

               var183 = var61.build();
            }

            yield var121.put(var183);
         }
         case 6 -> {
            okhttp3.Request.Builder var177 = new okhttp3.Request.Builder().url(url$iv);
            ApiClient var41 = this_$iv;
            Object var46 = localVariableConfig.getBody();
            okhttp3.Request.Builder var23 = var177;
            int $i$f$requestBody = 0;
            RequestBody var178;
            if (var46 instanceof File) {
               var178 = RequestBody.Companion.create((File)var46, MediaType.Companion.parse(contentType$iv));
            } else if (Intrinsics.areEqual(contentType$iv, "multipart/form-data")) {
               okhttp3.MultipartBody.Builder var60 = new okhttp3.MultipartBody.Builder().setType(MultipartBody.FORM);
               okhttp3.MultipartBody.Builder $this$requestBody_u24lambda_u2d1$iv$iv = var60;
               int $i$a$$apply$ApiClient$requestBody$1$iv$iv = 0;
               Intrinsics.checkNotNull(var46, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var46;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var124 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$1$1$iv$iv = 0;
                  String key$iv$iv = (String)var124.getKey();
                  Object value$iv$iv = var124.getValue();
                  if (value$iv$iv instanceof File) {
                     Headers.Companion var180 = Headers.Companion;
                     String[] fileMediaType$iv$iv = new String[]{
                        "Content-Disposition", "form-data; name=\"" + key$iv$iv + "\"; filename=\"" + ((File)value$iv$iv).getName() + "\""
                     };
                     Headers partHeaders$iv$iv = var180.of(fileMediaType$iv$iv);
                     MediaType fileMediaType$iv$iv = MediaType.Companion.parse(ApiClient.access$guessContentTypeFromFile(var41, (File)value$iv$iv));
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(partHeaders$iv$iv, RequestBody.Companion.create((File)value$iv$iv, fileMediaType$iv$iv));
                  } else {
                     Headers.Companion var181 = Headers.Companion;
                     String[] var153 = new String[]{"Content-Disposition", "form-data; name=\"" + key$iv$iv + "\""};
                     Headers partHeaders$iv$iv = var181.of(var153);
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(
                        partHeaders$iv$iv, RequestBody.Companion.create(ApiClient.access$parameterToString(var41, value$iv$iv), null)
                     );
                  }
               }

               var178 = var60.build();
            } else if (!Intrinsics.areEqual(contentType$iv, "application/x-www-form-urlencoded")) {
               if (!Intrinsics.areEqual(contentType$iv, "application/json")
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api+json", false, 2, null)
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api.v2+json", false, 2, null)) {
                  if (Intrinsics.areEqual(contentType$iv, "application/xml")) {
                     throw new UnsupportedOperationException("xml not currently supported.");
                  }

                  throw new UnsupportedOperationException("requestBody currently only supports JSON body and File body.");
               }

               RequestBody.Companion var179 = RequestBody.Companion;
               var10001 = _MoshiKotlinExtensionsKt.<Object>adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(ResetTuningDetectionContainerRequest.class))
                  .toJson(var46);
               Intrinsics.checkNotNullExpressionValue(var10001, "moshi.adapter<T>(kotlin.\u2026eOf<T>()).toJson(content)");
               var178 = var179.create(var10001, MediaType.Companion.parse(contentType$iv));
            } else {
               okhttp3.FormBody.Builder var59 = new okhttp3.FormBody.Builder();
               okhttp3.FormBody.Builder $this$requestBody_u24lambda_u2d3$iv$iv = var59;
               int $i$a$$apply$ApiClient$requestBody$2$iv$iv = 0;
               Intrinsics.checkNotNull(var46, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var46;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var24 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$2$1$iv$iv = 0;
                  String key$iv$iv = (String)var24.getKey();
                  Object value$iv$iv = var24.getValue();
                  $this$requestBody_u24lambda_u2d3$iv$iv.add(key$iv$iv, ApiClient.access$parameterToString(var41, value$iv$iv));
               }

               var178 = var59.build();
            }

            yield var23.post(var178);
         }
         case 7 -> new okhttp3.Request.Builder().url(url$iv).method("OPTIONS", null);
         default -> throw new NoWhenBranchMatchedException();
      };
      okhttp3.Request.Builder $this$request_u24lambda_u2d12$iv = var37;
      int $i$a$$apply$ApiClient$request$request$1$iv = 0;
      Map $this$forEach$iv$ivx = headers$ivx;
      int $i$f$forEachx = 0;

      for (Entry element$iv$iv : $this$forEach$iv$ivx.entrySet()) {
         Entry header$iv = element$iv$iv;
         int $i$a$$forEach$ApiClient$request$request$1$1$iv = 0;
         $this$request_u24lambda_u2d12$iv.addHeader((String)header$iv.getKey(), (String)header$iv.getValue());
      }

      label243: {
         Request request$iv = var37.build();
         response$iv = ApiClient.Companion.getClient().newCall(request$iv).execute();
         var173 = KotlinBruecke.Response_header$default(response$iv, "Content-Type", null, 2, null);
         if (var173 != null) {
            var173 = KotlinBruecke.StringsKt_substringBefore$default(var173, ";", null, 2, null);
            if (var173 != null) {
               String var57 = var173;
               Locale var200 = Locale.getDefault();
               Intrinsics.checkNotNullExpressionValue(var200, "getDefault()");
               var199 = var57.toLowerCase(var200);
               Intrinsics.checkNotNullExpressionValue(var199, "this as java.lang.String).toLowerCase(locale)");
               break label243;
            }
         }

         var199 = null;
      }

      String accept$iv = var199;
      ApiInfrastructureResponse var201;
      if (response$iv.isRedirect()) {
         var201 = new Redirection(response$iv.code(), response$iv.headers().toMultimap());
      } else if (ResponseExtensionsKt.isInformational(response$iv)) {
         var201 = new Informational(response$iv.message(), response$iv.code(), response$iv.headers().toMultimap());
      } else if (response$iv.isSuccessful()) {
         Success var202;
         ResponseBody body$iv$iv = response$iv.body();
         $i$f$forEachx = 0;
         Object var10002;
         if (body$iv$iv == null) {
            var10002 = null;
         } else if (Intrinsics.areEqual(GenericContainerResponse.class, File.class)) {
            File f$iv$iv = Files.createTempFile("tmp.com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.invokerPackage", null).toFile();
            f$iv$iv.deleteOnExit();
            body$iv$iv.byteStream().transferTo(Files.newOutputStream(f$iv$iv.toPath()));
            var10002 = (GenericContainerResponse)f$iv$iv;
         } else {
            String bodyContent$iv$iv = body$iv$iv.string();
            if (bodyContent$iv$iv.length() == 0) {
               var10002 = null;
            } else {
               if (!Intrinsics.areEqual(accept$iv, "application/json")
                  && (accept$iv != null ? !KotlinBruecke.StringsKt_startsWith$default(accept$iv, "application/vnd.api+json", false, 2, null) : true)
                  && (accept$iv != null ? !KotlinBruecke.StringsKt_startsWith$default(accept$iv, "application/vnd.api.v2+json", false, 2, null) : true)) {
                  throw new UnsupportedOperationException("responseBody currently only supports JSON body.");
               }

               var10002 = _MoshiKotlinExtensionsKt.adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(GenericContainerResponse.class))
                  .fromJson(bodyContent$iv$iv);
            }
         }

         var202 = new Success(var10002, response$iv.code(), response$iv.headers().toMultimap());
         var201 = var202;
      } else if (ResponseExtensionsKt.isClientError(response$iv)) {
         ResponseBody var10003 = response$iv.body();
         var201 = new ClientError(response$iv.message(), var10003 != null ? var10003.string() : null, response$iv.code(), response$iv.headers().toMultimap());
      } else {
         ResponseBody var207 = response$iv.body();
         var201 = new ServerError(response$iv.message(), var207 != null ? var207.string() : null, response$iv.code(), response$iv.headers().toMultimap());
      }

      return var201;
   }

   @NotNull
   public final RequestConfig<ResetTuningDetectionContainerRequest> resetTuningDetectionPostRequestConfig(
      @NotNull String userAgent, @NotNull ResetTuningDetectionContainerRequest resetTuningDetectionContainerRequest
   ) {
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Intrinsics.checkNotNullParameter(resetTuningDetectionContainerRequest, "resetTuningDetectionContainerRequest");
      ResetTuningDetectionContainerRequest localVariableBody = resetTuningDetectionContainerRequest;
      Map localVariableQuery = new LinkedHashMap();
      Map localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "application/json");
      localVariableHeaders.put("Content-Type", "application/json");
      String var6 = userAgent;
      String $this$resetTuningDetectionPostRequestConfig_u24lambda_u2d1 = var6;
      int $i$a$$apply$BikeServiceApi$resetTuningDetectionPostRequestConfig$1 = 0;
      localVariableHeaders.put("User-Agent", $this$resetTuningDetectionPostRequestConfig_u24lambda_u2d1.toString());
      RequestMethod var9 = RequestMethod.POST;
      return new RequestConfig<>(var9, "/reset-tuning-detection", localVariableHeaders, localVariableQuery, localVariableBody);
   }

   @NotNull
   public final UpdateBikeIdResponseContainers updateBikeIdPost(
      @NotNull String userAgent, @NotNull UpdateBikeIdContainerRequestBody updateBikeIdContainerRequestBody
   ) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Intrinsics.checkNotNullParameter(updateBikeIdContainerRequestBody, "updateBikeIdContainerRequestBody");
      ApiInfrastructureResponse localVarResponse = this.updateBikeIdPostWithHttpInfo(userAgent, updateBikeIdContainerRequestBody);
      switch (BikeServiceApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.invokerPackage.infrastructure.Success<*>"
            );
            Object var7 = ((Success)localVarResponse).getData();
            Intrinsics.checkNotNull(
               var7,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.modelPackage.UpdateBikeIdResponseContainers"
            );
            return (UpdateBikeIdResponseContainers)var7;
         case 2:
            throw new UnsupportedOperationException("Client does not support Informational responses.");
         case 3:
            throw new UnsupportedOperationException("Client does not support Redirection responses.");
         case 4:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.invokerPackage.infrastructure.ClientError<*>"
            );
            ClientError localVarError = (ClientError)localVarResponse;
            ClientException var6;
            int var8 = localVarError.getStatusCode();
            String var9 = localVarError.getMessage();
            if (var9 == null) {
               var9 = "";
            }

            var6 = new ClientException("Client error : " + var8 + " " + var9, localVarError.getStatusCode(), localVarResponse);
            throw var6;
         case 5:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.invokerPackage.infrastructure.ServerError<*>"
            );
            ServerError localVarError = (ServerError)localVarResponse;
            ServerException var10000;
            int var10002 = localVarError.getStatusCode();
            String var10003 = localVarError.getMessage();
            if (var10003 == null) {
               var10003 = "";
            }

            var10000 = new ServerException(
               "Server error : " + var10002 + " " + var10003, localVarError.getStatusCode(), localVarResponse
            );
            throw var10000;
         default:
            throw new NoWhenBranchMatchedException();
      }
   }

   @NotNull
   public final ApiInfrastructureResponse<UpdateBikeIdResponseContainers> updateBikeIdPostWithHttpInfo(
      @NotNull String userAgent, @NotNull UpdateBikeIdContainerRequestBody updateBikeIdContainerRequestBody
   ) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Intrinsics.checkNotNullParameter(updateBikeIdContainerRequestBody, "updateBikeIdContainerRequestBody");
      RequestConfig localVariableConfig = this.updateBikeIdPostRequestConfig(userAgent, updateBikeIdContainerRequestBody);
      ApiClient this_$iv = this;
      int $i$f$request = 0;
      HttpUrl var10000 = HttpUrl.Companion.parse(this_$iv.getBaseUrl());
      if (var10000 == null) {
         throw new IllegalStateException("baseUrl is invalid.");
      }

      HttpUrl httpUrl$iv = var10000;
      ApiClient.access$updateAuthParams(this_$iv, localVariableConfig);
      Builder var170 = httpUrl$iv.newBuilder();
      String var10001 = localVariableConfig.getPath();
      char[] headers$iv = new char[]{'/'};
      Builder var30 = var170.addPathSegments(StringsKt.trimStart(var10001, headers$iv));
      Builder $this$request_u24lambda_u2d10$iv = var30;
      int $i$a$$apply$ApiClient$request$url$1$iv = 0;
      Map $this$forEach$iv$iv = localVariableConfig.getQuery();
      int $i$f$forEach = 0;

      for (Entry element$iv$iv : $this$forEach$iv$iv.entrySet()) {
         Entry query$iv = element$iv$iv;
         int $i$a$$forEach$ApiClient$request$url$1$1$iv = 0;
         Iterable $this$forEach$iv$ivx = (Iterable)query$iv.getValue();
         int $i$f$forEachx = 0;

         for (Object element$iv$ivx : $this$forEach$iv$ivx) {
            String queryValue$iv = (String)element$iv$ivx;
            int $i$a$$forEach$ApiClient$request$url$1$1$1$iv = 0;
            $this$request_u24lambda_u2d10$iv.addQueryParameter((String)query$iv.getKey(), queryValue$iv);
         }
      }

      HttpUrl url$iv = var30.build();
      CharSequence var31 = localVariableConfig.getHeaders().get("Content-Type");
      if (var31 == null || var31.length() == 0) {
         localVariableConfig.getHeaders().put("Content-Type", "application/json");
      }

      CharSequence var32 = localVariableConfig.getHeaders().get("Accept");
      if (var32 == null || var32.length() == 0) {
         localVariableConfig.getHeaders().put("Accept", "application/json");
      }

      Map headers$ivx = localVariableConfig.getHeaders();
      String var171 = (String)headers$ivx.get("Content-Type");
      if (var171 == null) {
         var171 = "";
      }

      if (Intrinsics.areEqual(var171, "")) {
         throw new IllegalStateException("Missing Content-Type header. This is required.");
      }

      String var172 = (String)headers$ivx.get("Accept");
      if (var172 == null) {
         var172 = "";
      }

      if (Intrinsics.areEqual(var172, "")) {
         throw new IllegalStateException("Missing Accept header. This is required.");
      }

      Object var173;
      Intrinsics.checkNotNull(var173, "null cannot be cast to non-null type kotlin.String");
      String var35 = KotlinBruecke.StringsKt_substringBefore$default(var173, ";", null, 2, null);
      Intrinsics.checkNotNullExpressionValue(var173, "getDefault()");
      Intrinsics.checkNotNullExpressionValue(var173, "this as java.lang.String).toLowerCase(locale)");
      String contentType$iv = (String)var173;

      headers$ivx.get("Content-Type");
      var35.toLowerCase(Locale.getDefault());
      okhttp3.Request.Builder var37 = switch (ApiClient.WhenMappings.$EnumSwitchMapping$0[localVariableConfig.getMethod().ordinal()]) {
         case 1 -> {
            okhttp3.Request.Builder var192 = new okhttp3.Request.Builder().url(url$iv);
            ApiClient var44 = this_$iv;
            Object var49 = localVariableConfig.getBody();
            okhttp3.Request.Builder var123 = var192;
            int $i$f$requestBody = 0;
            RequestBody var193;
            if (var49 instanceof File) {
               var193 = RequestBody.Companion.create((File)var49, MediaType.Companion.parse(contentType$iv));
            } else if (Intrinsics.areEqual(contentType$iv, "multipart/form-data")) {
               okhttp3.MultipartBody.Builder var66 = new okhttp3.MultipartBody.Builder().setType(MultipartBody.FORM);
               okhttp3.MultipartBody.Builder $this$requestBody_u24lambda_u2d1$iv$iv = var66;
               int $i$a$$apply$ApiClient$requestBody$1$iv$iv = 0;
               Intrinsics.checkNotNull(var49, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var49;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var130 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$1$1$iv$iv = 0;
                  String key$iv$iv = (String)var130.getKey();
                  Object value$iv$iv = var130.getValue();
                  if (value$iv$iv instanceof File) {
                     Headers.Companion var195 = Headers.Companion;
                     String[] var160 = new String[]{
                        "Content-Disposition", "form-data; name=\"" + key$iv$iv + "\"; filename=\"" + ((File)value$iv$iv).getName() + "\""
                     };
                     Headers partHeaders$iv$iv = var195.of(var160);
                     MediaType fileMediaType$iv$iv = MediaType.Companion.parse(ApiClient.access$guessContentTypeFromFile(var44, (File)value$iv$iv));
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(partHeaders$iv$iv, RequestBody.Companion.create((File)value$iv$iv, fileMediaType$iv$iv));
                  } else {
                     Headers.Companion var196 = Headers.Companion;
                     String[] var162 = new String[]{"Content-Disposition", "form-data; name=\"" + key$iv$iv + "\""};
                     Headers partHeaders$iv$iv = var196.of(var162);
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(
                        partHeaders$iv$iv, RequestBody.Companion.create(ApiClient.access$parameterToString(var44, value$iv$iv), null)
                     );
                  }
               }

               var193 = var66.build();
            } else if (!Intrinsics.areEqual(contentType$iv, "application/x-www-form-urlencoded")) {
               if (!Intrinsics.areEqual(contentType$iv, "application/json")
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api+json", false, 2, null)
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api.v2+json", false, 2, null)) {
                  if (Intrinsics.areEqual(contentType$iv, "application/xml")) {
                     throw new UnsupportedOperationException("xml not currently supported.");
                  }

                  throw new UnsupportedOperationException("requestBody currently only supports JSON body and File body.");
               }

               RequestBody.Companion var194 = RequestBody.Companion;
               var10001 = _MoshiKotlinExtensionsKt.<Object>adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(UpdateBikeIdContainerRequestBody.class))
                  .toJson(var49);
               Intrinsics.checkNotNullExpressionValue(var10001, "moshi.adapter<T>(kotlin.\u2026eOf<T>()).toJson(content)");
               var193 = var194.create(var10001, MediaType.Companion.parse(contentType$iv));
            } else {
               okhttp3.FormBody.Builder var65 = new okhttp3.FormBody.Builder();
               okhttp3.FormBody.Builder $this$requestBody_u24lambda_u2d3$iv$iv = var65;
               int $i$a$$apply$ApiClient$requestBody$2$iv$iv = 0;
               Intrinsics.checkNotNull(var49, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var49;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var129 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$2$1$iv$iv = 0;
                  String key$iv$iv = (String)var129.getKey();
                  Object value$iv$iv = var129.getValue();
                  $this$requestBody_u24lambda_u2d3$iv$iv.add(key$iv$iv, ApiClient.access$parameterToString(var44, value$iv$iv));
               }

               var193 = var65.build();
            }

            yield var123.delete(var193);
         }
         case 2 -> new okhttp3.Request.Builder().url(url$iv);
         case 3 -> new okhttp3.Request.Builder().url(url$iv).head();
         case 4 -> {
            okhttp3.Request.Builder var187 = new okhttp3.Request.Builder().url(url$iv);
            ApiClient var43 = this_$iv;
            Object var48 = localVariableConfig.getBody();
            okhttp3.Request.Builder var122 = var187;
            int $i$f$requestBody = 0;
            RequestBody var188;
            if (var48 instanceof File) {
               var188 = RequestBody.Companion.create((File)var48, MediaType.Companion.parse(contentType$iv));
            } else if (Intrinsics.areEqual(contentType$iv, "multipart/form-data")) {
               okhttp3.MultipartBody.Builder var64 = new okhttp3.MultipartBody.Builder().setType(MultipartBody.FORM);
               okhttp3.MultipartBody.Builder $this$requestBody_u24lambda_u2d1$iv$iv = var64;
               int $i$a$$apply$ApiClient$requestBody$1$iv$iv = 0;
               Intrinsics.checkNotNull(var48, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var48;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var128 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$1$1$iv$iv = 0;
                  String key$iv$iv = (String)var128.getKey();
                  Object value$iv$iv = var128.getValue();
                  if (value$iv$iv instanceof File) {
                     Headers.Companion var190 = Headers.Companion;
                     String[] var157 = new String[]{
                        "Content-Disposition", "form-data; name=\"" + key$iv$iv + "\"; filename=\"" + ((File)value$iv$iv).getName() + "\""
                     };
                     Headers partHeaders$iv$iv = var190.of(var157);
                     MediaType fileMediaType$iv$iv = MediaType.Companion.parse(ApiClient.access$guessContentTypeFromFile(var43, (File)value$iv$iv));
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(partHeaders$iv$iv, RequestBody.Companion.create((File)value$iv$iv, fileMediaType$iv$iv));
                  } else {
                     Headers.Companion var191 = Headers.Companion;
                     String[] var159 = new String[]{"Content-Disposition", "form-data; name=\"" + key$iv$iv + "\""};
                     Headers partHeaders$iv$iv = var191.of(var159);
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(
                        partHeaders$iv$iv, RequestBody.Companion.create(ApiClient.access$parameterToString(var43, value$iv$iv), null)
                     );
                  }
               }

               var188 = var64.build();
            } else if (!Intrinsics.areEqual(contentType$iv, "application/x-www-form-urlencoded")) {
               if (!Intrinsics.areEqual(contentType$iv, "application/json")
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api+json", false, 2, null)
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api.v2+json", false, 2, null)) {
                  if (Intrinsics.areEqual(contentType$iv, "application/xml")) {
                     throw new UnsupportedOperationException("xml not currently supported.");
                  }

                  throw new UnsupportedOperationException("requestBody currently only supports JSON body and File body.");
               }

               RequestBody.Companion var189 = RequestBody.Companion;
               var10001 = _MoshiKotlinExtensionsKt.<Object>adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(UpdateBikeIdContainerRequestBody.class))
                  .toJson(var48);
               Intrinsics.checkNotNullExpressionValue(var10001, "moshi.adapter<T>(kotlin.\u2026eOf<T>()).toJson(content)");
               var188 = var189.create(var10001, MediaType.Companion.parse(contentType$iv));
            } else {
               okhttp3.FormBody.Builder var63 = new okhttp3.FormBody.Builder();
               okhttp3.FormBody.Builder $this$requestBody_u24lambda_u2d3$iv$iv = var63;
               int $i$a$$apply$ApiClient$requestBody$2$iv$iv = 0;
               Intrinsics.checkNotNull(var48, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var48;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var127 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$2$1$iv$iv = 0;
                  String key$iv$iv = (String)var127.getKey();
                  Object value$iv$iv = var127.getValue();
                  $this$requestBody_u24lambda_u2d3$iv$iv.add(key$iv$iv, ApiClient.access$parameterToString(var43, value$iv$iv));
               }

               var188 = var63.build();
            }

            yield var122.patch(var188);
         }
         case 5 -> {
            okhttp3.Request.Builder var182 = new okhttp3.Request.Builder().url(url$iv);
            ApiClient var42 = this_$iv;
            Object var47 = localVariableConfig.getBody();
            okhttp3.Request.Builder var121 = var182;
            int $i$f$requestBody = 0;
            RequestBody var183;
            if (var47 instanceof File) {
               var183 = RequestBody.Companion.create((File)var47, MediaType.Companion.parse(contentType$iv));
            } else if (Intrinsics.areEqual(contentType$iv, "multipart/form-data")) {
               okhttp3.MultipartBody.Builder var62 = new okhttp3.MultipartBody.Builder().setType(MultipartBody.FORM);
               okhttp3.MultipartBody.Builder $this$requestBody_u24lambda_u2d1$iv$iv = var62;
               int $i$a$$apply$ApiClient$requestBody$1$iv$iv = 0;
               Intrinsics.checkNotNull(var47, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var47;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var126 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$1$1$iv$iv = 0;
                  String key$iv$iv = (String)var126.getKey();
                  Object value$iv$iv = var126.getValue();
                  if (value$iv$iv instanceof File) {
                     Headers.Companion var185 = Headers.Companion;
                     String[] var154 = new String[]{
                        "Content-Disposition", "form-data; name=\"" + key$iv$iv + "\"; filename=\"" + ((File)value$iv$iv).getName() + "\""
                     };
                     Headers partHeaders$iv$iv = var185.of(var154);
                     MediaType fileMediaType$iv$iv = MediaType.Companion.parse(ApiClient.access$guessContentTypeFromFile(var42, (File)value$iv$iv));
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(partHeaders$iv$iv, RequestBody.Companion.create((File)value$iv$iv, fileMediaType$iv$iv));
                  } else {
                     Headers.Companion var186 = Headers.Companion;
                     String[] var156 = new String[]{"Content-Disposition", "form-data; name=\"" + key$iv$iv + "\""};
                     Headers partHeaders$iv$iv = var186.of(var156);
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(
                        partHeaders$iv$iv, RequestBody.Companion.create(ApiClient.access$parameterToString(var42, value$iv$iv), null)
                     );
                  }
               }

               var183 = var62.build();
            } else if (!Intrinsics.areEqual(contentType$iv, "application/x-www-form-urlencoded")) {
               if (!Intrinsics.areEqual(contentType$iv, "application/json")
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api+json", false, 2, null)
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api.v2+json", false, 2, null)) {
                  if (Intrinsics.areEqual(contentType$iv, "application/xml")) {
                     throw new UnsupportedOperationException("xml not currently supported.");
                  }

                  throw new UnsupportedOperationException("requestBody currently only supports JSON body and File body.");
               }

               RequestBody.Companion var184 = RequestBody.Companion;
               var10001 = _MoshiKotlinExtensionsKt.<Object>adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(UpdateBikeIdContainerRequestBody.class))
                  .toJson(var47);
               Intrinsics.checkNotNullExpressionValue(var10001, "moshi.adapter<T>(kotlin.\u2026eOf<T>()).toJson(content)");
               var183 = var184.create(var10001, MediaType.Companion.parse(contentType$iv));
            } else {
               okhttp3.FormBody.Builder var61 = new okhttp3.FormBody.Builder();
               okhttp3.FormBody.Builder $this$requestBody_u24lambda_u2d3$iv$iv = var61;
               int $i$a$$apply$ApiClient$requestBody$2$iv$iv = 0;
               Intrinsics.checkNotNull(var47, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var47;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var125 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$2$1$iv$iv = 0;
                  String key$iv$iv = (String)var125.getKey();
                  Object value$iv$iv = var125.getValue();
                  $this$requestBody_u24lambda_u2d3$iv$iv.add(key$iv$iv, ApiClient.access$parameterToString(var42, value$iv$iv));
               }

               var183 = var61.build();
            }

            yield var121.put(var183);
         }
         case 6 -> {
            okhttp3.Request.Builder var177 = new okhttp3.Request.Builder().url(url$iv);
            ApiClient var41 = this_$iv;
            Object var46 = localVariableConfig.getBody();
            okhttp3.Request.Builder var23 = var177;
            int $i$f$requestBody = 0;
            RequestBody var178;
            if (var46 instanceof File) {
               var178 = RequestBody.Companion.create((File)var46, MediaType.Companion.parse(contentType$iv));
            } else if (Intrinsics.areEqual(contentType$iv, "multipart/form-data")) {
               okhttp3.MultipartBody.Builder var60 = new okhttp3.MultipartBody.Builder().setType(MultipartBody.FORM);
               okhttp3.MultipartBody.Builder $this$requestBody_u24lambda_u2d1$iv$iv = var60;
               int $i$a$$apply$ApiClient$requestBody$1$iv$iv = 0;
               Intrinsics.checkNotNull(var46, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var46;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var124 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$1$1$iv$iv = 0;
                  String key$iv$iv = (String)var124.getKey();
                  Object value$iv$iv = var124.getValue();
                  if (value$iv$iv instanceof File) {
                     Headers.Companion var180 = Headers.Companion;
                     String[] fileMediaType$iv$iv = new String[]{
                        "Content-Disposition", "form-data; name=\"" + key$iv$iv + "\"; filename=\"" + ((File)value$iv$iv).getName() + "\""
                     };
                     Headers partHeaders$iv$iv = var180.of(fileMediaType$iv$iv);
                     MediaType fileMediaType$iv$iv = MediaType.Companion.parse(ApiClient.access$guessContentTypeFromFile(var41, (File)value$iv$iv));
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(partHeaders$iv$iv, RequestBody.Companion.create((File)value$iv$iv, fileMediaType$iv$iv));
                  } else {
                     Headers.Companion var181 = Headers.Companion;
                     String[] var153 = new String[]{"Content-Disposition", "form-data; name=\"" + key$iv$iv + "\""};
                     Headers partHeaders$iv$iv = var181.of(var153);
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(
                        partHeaders$iv$iv, RequestBody.Companion.create(ApiClient.access$parameterToString(var41, value$iv$iv), null)
                     );
                  }
               }

               var178 = var60.build();
            } else if (!Intrinsics.areEqual(contentType$iv, "application/x-www-form-urlencoded")) {
               if (!Intrinsics.areEqual(contentType$iv, "application/json")
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api+json", false, 2, null)
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api.v2+json", false, 2, null)) {
                  if (Intrinsics.areEqual(contentType$iv, "application/xml")) {
                     throw new UnsupportedOperationException("xml not currently supported.");
                  }

                  throw new UnsupportedOperationException("requestBody currently only supports JSON body and File body.");
               }

               RequestBody.Companion var179 = RequestBody.Companion;
               var10001 = _MoshiKotlinExtensionsKt.<Object>adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(UpdateBikeIdContainerRequestBody.class))
                  .toJson(var46);
               Intrinsics.checkNotNullExpressionValue(var10001, "moshi.adapter<T>(kotlin.\u2026eOf<T>()).toJson(content)");
               var178 = var179.create(var10001, MediaType.Companion.parse(contentType$iv));
            } else {
               okhttp3.FormBody.Builder var59 = new okhttp3.FormBody.Builder();
               okhttp3.FormBody.Builder $this$requestBody_u24lambda_u2d3$iv$iv = var59;
               int $i$a$$apply$ApiClient$requestBody$2$iv$iv = 0;
               Intrinsics.checkNotNull(var46, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var46;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var24 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$2$1$iv$iv = 0;
                  String key$iv$iv = (String)var24.getKey();
                  Object value$iv$iv = var24.getValue();
                  $this$requestBody_u24lambda_u2d3$iv$iv.add(key$iv$iv, ApiClient.access$parameterToString(var41, value$iv$iv));
               }

               var178 = var59.build();
            }

            yield var23.post(var178);
         }
         case 7 -> new okhttp3.Request.Builder().url(url$iv).method("OPTIONS", null);
         default -> throw new NoWhenBranchMatchedException();
      };
      okhttp3.Request.Builder $this$request_u24lambda_u2d12$iv = var37;
      int $i$a$$apply$ApiClient$request$request$1$iv = 0;
      Map $this$forEach$iv$ivx = headers$ivx;
      int $i$f$forEachx = 0;

      for (Entry element$iv$iv : $this$forEach$iv$ivx.entrySet()) {
         Entry header$iv = element$iv$iv;
         int $i$a$$forEach$ApiClient$request$request$1$1$iv = 0;
         $this$request_u24lambda_u2d12$iv.addHeader((String)header$iv.getKey(), (String)header$iv.getValue());
      }

      label243: {
         Request request$iv = var37.build();
         response$iv = ApiClient.Companion.getClient().newCall(request$iv).execute();
         var173 = KotlinBruecke.Response_header$default(response$iv, "Content-Type", null, 2, null);
         if (var173 != null) {
            var173 = KotlinBruecke.StringsKt_substringBefore$default(var173, ";", null, 2, null);
            if (var173 != null) {
               String var57 = var173;
               Locale var200 = Locale.getDefault();
               Intrinsics.checkNotNullExpressionValue(var200, "getDefault()");
               var199 = var57.toLowerCase(var200);
               Intrinsics.checkNotNullExpressionValue(var199, "this as java.lang.String).toLowerCase(locale)");
               break label243;
            }
         }

         var199 = null;
      }

      String accept$iv = var199;
      ApiInfrastructureResponse var201;
      if (response$iv.isRedirect()) {
         var201 = new Redirection(response$iv.code(), response$iv.headers().toMultimap());
      } else if (ResponseExtensionsKt.isInformational(response$iv)) {
         var201 = new Informational(response$iv.message(), response$iv.code(), response$iv.headers().toMultimap());
      } else if (response$iv.isSuccessful()) {
         Success var202;
         ResponseBody body$iv$iv = response$iv.body();
         $i$f$forEachx = 0;
         Object var10002;
         if (body$iv$iv == null) {
            var10002 = null;
         } else if (Intrinsics.areEqual(UpdateBikeIdResponseContainers.class, File.class)) {
            File f$iv$iv = Files.createTempFile("tmp.com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.invokerPackage", null).toFile();
            f$iv$iv.deleteOnExit();
            body$iv$iv.byteStream().transferTo(Files.newOutputStream(f$iv$iv.toPath()));
            var10002 = (UpdateBikeIdResponseContainers)f$iv$iv;
         } else {
            String bodyContent$iv$iv = body$iv$iv.string();
            if (bodyContent$iv$iv.length() == 0) {
               var10002 = null;
            } else {
               if (!Intrinsics.areEqual(accept$iv, "application/json")
                  && (accept$iv != null ? !KotlinBruecke.StringsKt_startsWith$default(accept$iv, "application/vnd.api+json", false, 2, null) : true)
                  && (accept$iv != null ? !KotlinBruecke.StringsKt_startsWith$default(accept$iv, "application/vnd.api.v2+json", false, 2, null) : true)) {
                  throw new UnsupportedOperationException("responseBody currently only supports JSON body.");
               }

               var10002 = _MoshiKotlinExtensionsKt.adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(UpdateBikeIdResponseContainers.class))
                  .fromJson(bodyContent$iv$iv);
            }
         }

         var202 = new Success(var10002, response$iv.code(), response$iv.headers().toMultimap());
         var201 = var202;
      } else if (ResponseExtensionsKt.isClientError(response$iv)) {
         ResponseBody var10003 = response$iv.body();
         var201 = new ClientError(response$iv.message(), var10003 != null ? var10003.string() : null, response$iv.code(), response$iv.headers().toMultimap());
      } else {
         ResponseBody var207 = response$iv.body();
         var201 = new ServerError(response$iv.message(), var207 != null ? var207.string() : null, response$iv.code(), response$iv.headers().toMultimap());
      }

      return var201;
   }

   @NotNull
   public final RequestConfig<UpdateBikeIdContainerRequestBody> updateBikeIdPostRequestConfig(
      @NotNull String userAgent, @NotNull UpdateBikeIdContainerRequestBody updateBikeIdContainerRequestBody
   ) {
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Intrinsics.checkNotNullParameter(updateBikeIdContainerRequestBody, "updateBikeIdContainerRequestBody");
      UpdateBikeIdContainerRequestBody localVariableBody = updateBikeIdContainerRequestBody;
      Map localVariableQuery = new LinkedHashMap();
      Map localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "application/json");
      localVariableHeaders.put("Content-Type", "application/json");
      String var6 = userAgent;
      String $this$updateBikeIdPostRequestConfig_u24lambda_u2d2 = var6;
      int $i$a$$apply$BikeServiceApi$updateBikeIdPostRequestConfig$1 = 0;
      localVariableHeaders.put("User-Agent", $this$updateBikeIdPostRequestConfig_u24lambda_u2d2.toString());
      RequestMethod var9 = RequestMethod.POST;
      return new RequestConfig<>(var9, "/update-bike-id", localVariableHeaders, localVariableQuery, localVariableBody);
   }

   public BikeServiceApi() {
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
            "Lcom/bosch/ebike/diagnostic/communication/obc/bikeconfiguration/apiPackage/BikeServiceApi$Companion;",
            "",
            "()V",
            "defaultBasePath",
            "",
            "getDefaultBasePath$annotations",
            "getDefaultBasePath",
            "()Ljava/lang/String;",
            "defaultBasePath$delegate",
            "Lkotlin/Lazy;",
            "bdp-obc-bike-configuration-client"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final String getDefaultBasePath() {
         Lazy var1 = BikeServiceApi.access$getDefaultBasePath$delegate$cp();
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
      public static final BikeServiceApi.Companion$defaultBasePath$2 INSTANCE = new BikeServiceApi.Companion$defaultBasePath$2();

      Companion$defaultBasePath$2() {
         super(0);
      }

      public final String invoke() {
         return System.getProperties()
            .getProperty(
               "com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.invokerPackage.baseUrl", "https://api.connected-biking.cloud/bike-configuration"
            );
      }
   }
}
