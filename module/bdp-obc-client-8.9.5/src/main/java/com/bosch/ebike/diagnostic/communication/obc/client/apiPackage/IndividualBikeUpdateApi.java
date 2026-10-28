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
import com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.infrastructure.ServerError;
import com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.infrastructure.ServerException;
import com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.infrastructure.Success;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.InstallationReportRequest;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.UpdateSetIbdRequest;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.UpdateSetsResponse;
import com.squareup.moshi._MoshiKotlinExtensionsKt;
import java.io.File;
import java.nio.file.Files;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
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
   d1 = "\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J2\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u00032\b\u0010\r\u001a\u0004\u0018\u00010\bJ8\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000f2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u00032\b\u0010\r\u001a\u0004\u0018\u00010\bJ:\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00112\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u00032\b\u0010\r\u001a\u0004\u0018\u00010\bJ0\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\r\u001a\u0004\u0018\u00010\bJ6\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u000f2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\r\u001a\u0004\u0018\u00010\bJ8\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00112\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\r\u001a\u0004\u0018\u00010\b\u00a8\u0006\u001a",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/apiPackage/IndividualBikeUpdateApi;",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/invokerPackage/infrastructure/ApiClient;",
         "basePath",
         "",
         "(Ljava/lang/String;)V",
         "bikesBikeIdUpdateSetsPost",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsResponse;",
         "bikeId",
         "Ljava/util/UUID;",
         "userAgent",
         "updateSetIbdRequest",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetIbdRequest;",
         "acceptLanguage",
         "xUpdateSession",
         "bikesBikeIdUpdateSetsPostRequestConfig",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/invokerPackage/infrastructure/RequestConfig;",
         "bikesBikeIdUpdateSetsPostWithHttpInfo",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/invokerPackage/infrastructure/ApiInfrastructureResponse;",
         "bikesBikeIdUpdateSetsUpdateSetIdInstallationReportPost",
         "",
         "updateSetId",
         "installationReportRequest",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/InstallationReportRequest;",
         "bikesBikeIdUpdateSetsUpdateSetIdInstallationReportPostRequestConfig",
         "bikesBikeIdUpdateSetsUpdateSetIdInstallationReportPostWithHttpInfo",
         "Companion",
         "bdp-obc-client"
   }
)
public final class IndividualBikeUpdateApi extends ApiClient {
   @NotNull
   public static final IndividualBikeUpdateApi.Companion Companion = new IndividualBikeUpdateApi.Companion(null);
   @NotNull
   private static final Lazy<String> defaultBasePath$delegate = LazyKt.lazy(IndividualBikeUpdateApi.Companion$defaultBasePath$2.INSTANCE);

   public IndividualBikeUpdateApi(@NotNull String basePath) {
      super(basePath);
      Intrinsics.checkNotNullParameter(basePath, "basePath");
   }

   public IndividualBikeUpdateApi(String var1, int var2, DefaultConstructorMarker var3) {
      if ((var2 & 1) != 0) {
         var1 = Companion.getDefaultBasePath();
      }

      this(var1);
   }

   @NotNull
   public final UpdateSetsResponse bikesBikeIdUpdateSetsPost(
      @NotNull UUID bikeId,
      @NotNull String userAgent,
      @NotNull UpdateSetIbdRequest updateSetIbdRequest,
      @Nullable String acceptLanguage,
      @Nullable UUID xUpdateSession
   ) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(bikeId, "bikeId");
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Intrinsics.checkNotNullParameter(updateSetIbdRequest, "updateSetIbdRequest");
      ApiInfrastructureResponse localVarResponse = this.bikesBikeIdUpdateSetsPostWithHttpInfo(
         bikeId, userAgent, updateSetIbdRequest, acceptLanguage, xUpdateSession
      );
      switch (IndividualBikeUpdateApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.infrastructure.Success<*>"
            );
            Object var10 = ((Success)localVarResponse).getData();
            Intrinsics.checkNotNull(
               var10, "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.UpdateSetsResponse"
            );
            return (UpdateSetsResponse)var10;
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
            ClientException var9;
            int var11 = localVarError.getStatusCode();
            String var12 = localVarError.getMessage();
            if (var12 == null) {
               var12 = "";
            }

            var9 = new ClientException("Client error : " + var11 + " " + var12, localVarError.getStatusCode(), localVarResponse);
            throw var9;
         case 5:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.infrastructure.ServerError<*>"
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
   public final ApiInfrastructureResponse<UpdateSetsResponse> bikesBikeIdUpdateSetsPostWithHttpInfo(
      @NotNull UUID bikeId,
      @NotNull String userAgent,
      @NotNull UpdateSetIbdRequest updateSetIbdRequest,
      @Nullable String acceptLanguage,
      @Nullable UUID xUpdateSession
   ) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(bikeId, "bikeId");
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Intrinsics.checkNotNullParameter(updateSetIbdRequest, "updateSetIbdRequest");
      RequestConfig localVariableConfig = this.bikesBikeIdUpdateSetsPostRequestConfig(bikeId, userAgent, updateSetIbdRequest, acceptLanguage, xUpdateSession);
      ApiClient this_$iv = this;
      int $i$f$request = 0;
      HttpUrl var10000 = HttpUrl.Companion.parse(this_$iv.getBaseUrl());
      if (var10000 == null) {
         throw new IllegalStateException("baseUrl is invalid.");
      }

      HttpUrl httpUrl$iv = var10000;
      ApiClient.access$updateAuthParams(this_$iv, localVariableConfig);
      Builder var173 = httpUrl$iv.newBuilder();
      String var10001 = localVariableConfig.getPath();
      char[] headers$iv = new char[]{'/'};
      Builder var33 = var173.addPathSegments(StringsKt.trimStart(var10001, headers$iv));
      Builder $this$request_u24lambda_u2d10$iv = var33;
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

      HttpUrl url$iv = var33.build();
      CharSequence var34 = localVariableConfig.getHeaders().get("Content-Type");
      if (var34 == null || var34.length() == 0) {
         localVariableConfig.getHeaders().put("Content-Type", "application/json");
      }

      CharSequence var35 = localVariableConfig.getHeaders().get("Accept");
      if (var35 == null || var35.length() == 0) {
         localVariableConfig.getHeaders().put("Accept", "application/json");
      }

      Map headers$ivx = localVariableConfig.getHeaders();
      String var174 = (String)headers$ivx.get("Content-Type");
      if (var174 == null) {
         var174 = "";
      }

      if (Intrinsics.areEqual(var174, "")) {
         throw new IllegalStateException("Missing Content-Type header. This is required.");
      }

      String var175 = (String)headers$ivx.get("Accept");
      if (var175 == null) {
         var175 = "";
      }

      if (Intrinsics.areEqual(var175, "")) {
         throw new IllegalStateException("Missing Accept header. This is required.");
      }

      Object var176;
      Intrinsics.checkNotNull(var176, "null cannot be cast to non-null type kotlin.String");
      String var38 = KotlinBruecke.StringsKt_substringBefore$default(var176, ";", null, 2, null);
      Intrinsics.checkNotNullExpressionValue(var176, "getDefault()");
      Intrinsics.checkNotNullExpressionValue(var176, "this as java.lang.String).toLowerCase(locale)");
      String contentType$iv = (String)var176;

      headers$ivx.get("Content-Type");
      var38.toLowerCase(Locale.getDefault());
      okhttp3.Request.Builder var40 = switch (ApiClient.WhenMappings.$EnumSwitchMapping$0[localVariableConfig.getMethod().ordinal()]) {
         case 1 -> {
            okhttp3.Request.Builder var195 = new okhttp3.Request.Builder().url(url$iv);
            ApiClient var47 = this_$iv;
            Object var52 = localVariableConfig.getBody();
            okhttp3.Request.Builder var126 = var195;
            int $i$f$requestBody = 0;
            RequestBody var196;
            if (var52 instanceof File) {
               var196 = RequestBody.Companion.create((File)var52, MediaType.Companion.parse(contentType$iv));
            } else if (Intrinsics.areEqual(contentType$iv, "multipart/form-data")) {
               okhttp3.MultipartBody.Builder var69 = new okhttp3.MultipartBody.Builder().setType(MultipartBody.FORM);
               okhttp3.MultipartBody.Builder $this$requestBody_u24lambda_u2d1$iv$iv = var69;
               int $i$a$$apply$ApiClient$requestBody$1$iv$iv = 0;
               Intrinsics.checkNotNull(var52, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var52;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var133 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$1$1$iv$iv = 0;
                  String key$iv$iv = (String)var133.getKey();
                  Object value$iv$iv = var133.getValue();
                  if (value$iv$iv instanceof File) {
                     Headers.Companion var198 = Headers.Companion;
                     String[] var163 = new String[]{
                        "Content-Disposition", "form-data; name=\"" + key$iv$iv + "\"; filename=\"" + ((File)value$iv$iv).getName() + "\""
                     };
                     Headers partHeaders$iv$iv = var198.of(var163);
                     MediaType fileMediaType$iv$iv = MediaType.Companion.parse(ApiClient.access$guessContentTypeFromFile(var47, (File)value$iv$iv));
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(partHeaders$iv$iv, RequestBody.Companion.create((File)value$iv$iv, fileMediaType$iv$iv));
                  } else {
                     Headers.Companion var199 = Headers.Companion;
                     String[] var165 = new String[]{"Content-Disposition", "form-data; name=\"" + key$iv$iv + "\""};
                     Headers partHeaders$iv$iv = var199.of(var165);
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(
                        partHeaders$iv$iv, RequestBody.Companion.create(ApiClient.access$parameterToString(var47, value$iv$iv), null)
                     );
                  }
               }

               var196 = var69.build();
            } else if (!Intrinsics.areEqual(contentType$iv, "application/x-www-form-urlencoded")) {
               if (!Intrinsics.areEqual(contentType$iv, "application/json")
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api+json", false, 2, null)
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api.v2+json", false, 2, null)) {
                  if (Intrinsics.areEqual(contentType$iv, "application/xml")) {
                     throw new UnsupportedOperationException("xml not currently supported.");
                  }

                  throw new UnsupportedOperationException("requestBody currently only supports JSON body and File body.");
               }

               RequestBody.Companion var197 = RequestBody.Companion;
               var10001 = _MoshiKotlinExtensionsKt.<Object>adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(UpdateSetIbdRequest.class)).toJson(var52);
               Intrinsics.checkNotNullExpressionValue(var10001, "moshi.adapter<T>(kotlin.\u2026eOf<T>()).toJson(content)");
               var196 = var197.create(var10001, MediaType.Companion.parse(contentType$iv));
            } else {
               okhttp3.FormBody.Builder var68 = new okhttp3.FormBody.Builder();
               okhttp3.FormBody.Builder $this$requestBody_u24lambda_u2d3$iv$iv = var68;
               int $i$a$$apply$ApiClient$requestBody$2$iv$iv = 0;
               Intrinsics.checkNotNull(var52, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var52;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var132 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$2$1$iv$iv = 0;
                  String key$iv$iv = (String)var132.getKey();
                  Object value$iv$iv = var132.getValue();
                  $this$requestBody_u24lambda_u2d3$iv$iv.add(key$iv$iv, ApiClient.access$parameterToString(var47, value$iv$iv));
               }

               var196 = var68.build();
            }

            yield var126.delete(var196);
         }
         case 2 -> new okhttp3.Request.Builder().url(url$iv);
         case 3 -> new okhttp3.Request.Builder().url(url$iv).head();
         case 4 -> {
            okhttp3.Request.Builder var190 = new okhttp3.Request.Builder().url(url$iv);
            ApiClient var46 = this_$iv;
            Object var51 = localVariableConfig.getBody();
            okhttp3.Request.Builder var125 = var190;
            int $i$f$requestBody = 0;
            RequestBody var191;
            if (var51 instanceof File) {
               var191 = RequestBody.Companion.create((File)var51, MediaType.Companion.parse(contentType$iv));
            } else if (Intrinsics.areEqual(contentType$iv, "multipart/form-data")) {
               okhttp3.MultipartBody.Builder var67 = new okhttp3.MultipartBody.Builder().setType(MultipartBody.FORM);
               okhttp3.MultipartBody.Builder $this$requestBody_u24lambda_u2d1$iv$iv = var67;
               int $i$a$$apply$ApiClient$requestBody$1$iv$iv = 0;
               Intrinsics.checkNotNull(var51, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var51;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var131 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$1$1$iv$iv = 0;
                  String key$iv$iv = (String)var131.getKey();
                  Object value$iv$iv = var131.getValue();
                  if (value$iv$iv instanceof File) {
                     Headers.Companion var193 = Headers.Companion;
                     String[] var160 = new String[]{
                        "Content-Disposition", "form-data; name=\"" + key$iv$iv + "\"; filename=\"" + ((File)value$iv$iv).getName() + "\""
                     };
                     Headers partHeaders$iv$iv = var193.of(var160);
                     MediaType fileMediaType$iv$iv = MediaType.Companion.parse(ApiClient.access$guessContentTypeFromFile(var46, (File)value$iv$iv));
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(partHeaders$iv$iv, RequestBody.Companion.create((File)value$iv$iv, fileMediaType$iv$iv));
                  } else {
                     Headers.Companion var194 = Headers.Companion;
                     String[] var162 = new String[]{"Content-Disposition", "form-data; name=\"" + key$iv$iv + "\""};
                     Headers partHeaders$iv$iv = var194.of(var162);
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(
                        partHeaders$iv$iv, RequestBody.Companion.create(ApiClient.access$parameterToString(var46, value$iv$iv), null)
                     );
                  }
               }

               var191 = var67.build();
            } else if (!Intrinsics.areEqual(contentType$iv, "application/x-www-form-urlencoded")) {
               if (!Intrinsics.areEqual(contentType$iv, "application/json")
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api+json", false, 2, null)
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api.v2+json", false, 2, null)) {
                  if (Intrinsics.areEqual(contentType$iv, "application/xml")) {
                     throw new UnsupportedOperationException("xml not currently supported.");
                  }

                  throw new UnsupportedOperationException("requestBody currently only supports JSON body and File body.");
               }

               RequestBody.Companion var192 = RequestBody.Companion;
               var10001 = _MoshiKotlinExtensionsKt.<Object>adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(UpdateSetIbdRequest.class)).toJson(var51);
               Intrinsics.checkNotNullExpressionValue(var10001, "moshi.adapter<T>(kotlin.\u2026eOf<T>()).toJson(content)");
               var191 = var192.create(var10001, MediaType.Companion.parse(contentType$iv));
            } else {
               okhttp3.FormBody.Builder var66 = new okhttp3.FormBody.Builder();
               okhttp3.FormBody.Builder $this$requestBody_u24lambda_u2d3$iv$iv = var66;
               int $i$a$$apply$ApiClient$requestBody$2$iv$iv = 0;
               Intrinsics.checkNotNull(var51, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var51;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var130 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$2$1$iv$iv = 0;
                  String key$iv$iv = (String)var130.getKey();
                  Object value$iv$iv = var130.getValue();
                  $this$requestBody_u24lambda_u2d3$iv$iv.add(key$iv$iv, ApiClient.access$parameterToString(var46, value$iv$iv));
               }

               var191 = var66.build();
            }

            yield var125.patch(var191);
         }
         case 5 -> {
            okhttp3.Request.Builder var185 = new okhttp3.Request.Builder().url(url$iv);
            ApiClient var45 = this_$iv;
            Object var50 = localVariableConfig.getBody();
            okhttp3.Request.Builder var124 = var185;
            int $i$f$requestBody = 0;
            RequestBody var186;
            if (var50 instanceof File) {
               var186 = RequestBody.Companion.create((File)var50, MediaType.Companion.parse(contentType$iv));
            } else if (Intrinsics.areEqual(contentType$iv, "multipart/form-data")) {
               okhttp3.MultipartBody.Builder var65 = new okhttp3.MultipartBody.Builder().setType(MultipartBody.FORM);
               okhttp3.MultipartBody.Builder $this$requestBody_u24lambda_u2d1$iv$iv = var65;
               int $i$a$$apply$ApiClient$requestBody$1$iv$iv = 0;
               Intrinsics.checkNotNull(var50, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var50;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var129 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$1$1$iv$iv = 0;
                  String key$iv$iv = (String)var129.getKey();
                  Object value$iv$iv = var129.getValue();
                  if (value$iv$iv instanceof File) {
                     Headers.Companion var188 = Headers.Companion;
                     String[] var157 = new String[]{
                        "Content-Disposition", "form-data; name=\"" + key$iv$iv + "\"; filename=\"" + ((File)value$iv$iv).getName() + "\""
                     };
                     Headers partHeaders$iv$iv = var188.of(var157);
                     MediaType fileMediaType$iv$iv = MediaType.Companion.parse(ApiClient.access$guessContentTypeFromFile(var45, (File)value$iv$iv));
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(partHeaders$iv$iv, RequestBody.Companion.create((File)value$iv$iv, fileMediaType$iv$iv));
                  } else {
                     Headers.Companion var189 = Headers.Companion;
                     String[] var159 = new String[]{"Content-Disposition", "form-data; name=\"" + key$iv$iv + "\""};
                     Headers partHeaders$iv$iv = var189.of(var159);
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(
                        partHeaders$iv$iv, RequestBody.Companion.create(ApiClient.access$parameterToString(var45, value$iv$iv), null)
                     );
                  }
               }

               var186 = var65.build();
            } else if (!Intrinsics.areEqual(contentType$iv, "application/x-www-form-urlencoded")) {
               if (!Intrinsics.areEqual(contentType$iv, "application/json")
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api+json", false, 2, null)
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api.v2+json", false, 2, null)) {
                  if (Intrinsics.areEqual(contentType$iv, "application/xml")) {
                     throw new UnsupportedOperationException("xml not currently supported.");
                  }

                  throw new UnsupportedOperationException("requestBody currently only supports JSON body and File body.");
               }

               RequestBody.Companion var187 = RequestBody.Companion;
               var10001 = _MoshiKotlinExtensionsKt.<Object>adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(UpdateSetIbdRequest.class)).toJson(var50);
               Intrinsics.checkNotNullExpressionValue(var10001, "moshi.adapter<T>(kotlin.\u2026eOf<T>()).toJson(content)");
               var186 = var187.create(var10001, MediaType.Companion.parse(contentType$iv));
            } else {
               okhttp3.FormBody.Builder var64 = new okhttp3.FormBody.Builder();
               okhttp3.FormBody.Builder $this$requestBody_u24lambda_u2d3$iv$iv = var64;
               int $i$a$$apply$ApiClient$requestBody$2$iv$iv = 0;
               Intrinsics.checkNotNull(var50, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var50;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var128 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$2$1$iv$iv = 0;
                  String key$iv$iv = (String)var128.getKey();
                  Object value$iv$iv = var128.getValue();
                  $this$requestBody_u24lambda_u2d3$iv$iv.add(key$iv$iv, ApiClient.access$parameterToString(var45, value$iv$iv));
               }

               var186 = var64.build();
            }

            yield var124.put(var186);
         }
         case 6 -> {
            okhttp3.Request.Builder var180 = new okhttp3.Request.Builder().url(url$iv);
            ApiClient var44 = this_$iv;
            Object var49 = localVariableConfig.getBody();
            okhttp3.Request.Builder var26 = var180;
            int $i$f$requestBody = 0;
            RequestBody var181;
            if (var49 instanceof File) {
               var181 = RequestBody.Companion.create((File)var49, MediaType.Companion.parse(contentType$iv));
            } else if (Intrinsics.areEqual(contentType$iv, "multipart/form-data")) {
               okhttp3.MultipartBody.Builder var63 = new okhttp3.MultipartBody.Builder().setType(MultipartBody.FORM);
               okhttp3.MultipartBody.Builder $this$requestBody_u24lambda_u2d1$iv$iv = var63;
               int $i$a$$apply$ApiClient$requestBody$1$iv$iv = 0;
               Intrinsics.checkNotNull(var49, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var49;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var127 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$1$1$iv$iv = 0;
                  String key$iv$iv = (String)var127.getKey();
                  Object value$iv$iv = var127.getValue();
                  if (value$iv$iv instanceof File) {
                     Headers.Companion var183 = Headers.Companion;
                     String[] fileMediaType$iv$iv = new String[]{
                        "Content-Disposition", "form-data; name=\"" + key$iv$iv + "\"; filename=\"" + ((File)value$iv$iv).getName() + "\""
                     };
                     Headers partHeaders$iv$iv = var183.of(fileMediaType$iv$iv);
                     MediaType fileMediaType$iv$iv = MediaType.Companion.parse(ApiClient.access$guessContentTypeFromFile(var44, (File)value$iv$iv));
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(partHeaders$iv$iv, RequestBody.Companion.create((File)value$iv$iv, fileMediaType$iv$iv));
                  } else {
                     Headers.Companion var184 = Headers.Companion;
                     String[] var156 = new String[]{"Content-Disposition", "form-data; name=\"" + key$iv$iv + "\""};
                     Headers partHeaders$iv$iv = var184.of(var156);
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(
                        partHeaders$iv$iv, RequestBody.Companion.create(ApiClient.access$parameterToString(var44, value$iv$iv), null)
                     );
                  }
               }

               var181 = var63.build();
            } else if (!Intrinsics.areEqual(contentType$iv, "application/x-www-form-urlencoded")) {
               if (!Intrinsics.areEqual(contentType$iv, "application/json")
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api+json", false, 2, null)
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api.v2+json", false, 2, null)) {
                  if (Intrinsics.areEqual(contentType$iv, "application/xml")) {
                     throw new UnsupportedOperationException("xml not currently supported.");
                  }

                  throw new UnsupportedOperationException("requestBody currently only supports JSON body and File body.");
               }

               RequestBody.Companion var182 = RequestBody.Companion;
               var10001 = _MoshiKotlinExtensionsKt.<Object>adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(UpdateSetIbdRequest.class)).toJson(var49);
               Intrinsics.checkNotNullExpressionValue(var10001, "moshi.adapter<T>(kotlin.\u2026eOf<T>()).toJson(content)");
               var181 = var182.create(var10001, MediaType.Companion.parse(contentType$iv));
            } else {
               okhttp3.FormBody.Builder var62 = new okhttp3.FormBody.Builder();
               okhttp3.FormBody.Builder $this$requestBody_u24lambda_u2d3$iv$iv = var62;
               int $i$a$$apply$ApiClient$requestBody$2$iv$iv = 0;
               Intrinsics.checkNotNull(var49, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var49;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var27 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$2$1$iv$iv = 0;
                  String key$iv$iv = (String)var27.getKey();
                  Object value$iv$iv = var27.getValue();
                  $this$requestBody_u24lambda_u2d3$iv$iv.add(key$iv$iv, ApiClient.access$parameterToString(var44, value$iv$iv));
               }

               var181 = var62.build();
            }

            yield var26.post(var181);
         }
         case 7 -> new okhttp3.Request.Builder().url(url$iv).method("OPTIONS", null);
         default -> throw new NoWhenBranchMatchedException();
      };
      okhttp3.Request.Builder $this$request_u24lambda_u2d12$iv = var40;
      int $i$a$$apply$ApiClient$request$request$1$iv = 0;
      Map $this$forEach$iv$ivx = headers$ivx;
      int $i$f$forEachx = 0;

      for (Entry element$iv$iv : $this$forEach$iv$ivx.entrySet()) {
         Entry header$iv = element$iv$iv;
         int $i$a$$forEach$ApiClient$request$request$1$1$iv = 0;
         $this$request_u24lambda_u2d12$iv.addHeader((String)header$iv.getKey(), (String)header$iv.getValue());
      }

      label243: {
         Request request$iv = var40.build();
         response$iv = ApiClient.Companion.getClient().newCall(request$iv).execute();
         var176 = KotlinBruecke.Response_header$default(response$iv, "Content-Type", null, 2, null);
         if (var176 != null) {
            var176 = KotlinBruecke.StringsKt_substringBefore$default(var176, ";", null, 2, null);
            if (var176 != null) {
               String var60 = var176;
               Locale var203 = Locale.getDefault();
               Intrinsics.checkNotNullExpressionValue(var203, "getDefault()");
               var202 = var60.toLowerCase(var203);
               Intrinsics.checkNotNullExpressionValue(var202, "this as java.lang.String).toLowerCase(locale)");
               break label243;
            }
         }

         var202 = null;
      }

      String accept$iv = var202;
      ApiInfrastructureResponse var204;
      if (response$iv.isRedirect()) {
         var204 = new Redirection(response$iv.code(), response$iv.headers().toMultimap());
      } else if (ResponseExtensionsKt.isInformational(response$iv)) {
         var204 = new Informational(response$iv.message(), response$iv.code(), response$iv.headers().toMultimap());
      } else if (response$iv.isSuccessful()) {
         Success var205;
         ResponseBody body$iv$iv = response$iv.body();
         $i$f$forEachx = 0;
         Object var10002;
         if (body$iv$iv == null) {
            var10002 = null;
         } else if (Intrinsics.areEqual(UpdateSetsResponse.class, File.class)) {
            File f$iv$iv = Files.createTempFile("tmp.com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage", null).toFile();
            f$iv$iv.deleteOnExit();
            body$iv$iv.byteStream().transferTo(Files.newOutputStream(f$iv$iv.toPath()));
            var10002 = (UpdateSetsResponse)f$iv$iv;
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

               var10002 = _MoshiKotlinExtensionsKt.adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(UpdateSetsResponse.class))
                  .fromJson(bodyContent$iv$iv);
            }
         }

         var205 = new Success(var10002, response$iv.code(), response$iv.headers().toMultimap());
         var204 = var205;
      } else if (ResponseExtensionsKt.isClientError(response$iv)) {
         ResponseBody var10003 = response$iv.body();
         var204 = new ClientError(response$iv.message(), var10003 != null ? var10003.string() : null, response$iv.code(), response$iv.headers().toMultimap());
      } else {
         ResponseBody var210 = response$iv.body();
         var204 = new ServerError(response$iv.message(), var210 != null ? var210.string() : null, response$iv.code(), response$iv.headers().toMultimap());
      }

      return var204;
   }

   @NotNull
   public final RequestConfig<UpdateSetIbdRequest> bikesBikeIdUpdateSetsPostRequestConfig(
      @NotNull UUID bikeId,
      @NotNull String userAgent,
      @NotNull UpdateSetIbdRequest updateSetIbdRequest,
      @Nullable String acceptLanguage,
      @Nullable UUID xUpdateSession
   ) {
      Intrinsics.checkNotNullParameter(bikeId, "bikeId");
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Intrinsics.checkNotNullParameter(updateSetIbdRequest, "updateSetIbdRequest");
      UpdateSetIbdRequest localVariableBody = updateSetIbdRequest;
      Map localVariableQuery = new LinkedHashMap();
      Map localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "*/*");
      localVariableHeaders.put("Content-Type", "application/json");
      if (acceptLanguage != null) {
         String var9 = acceptLanguage;
         String $this$bikesBikeIdUpdateSetsPostRequestConfig_u24lambda_u2d0 = var9;
         int $i$a$$apply$IndividualBikeUpdateApi$bikesBikeIdUpdateSetsPostRequestConfig$1 = 0;
         localVariableHeaders.put("Accept-Language", $this$bikesBikeIdUpdateSetsPostRequestConfig_u24lambda_u2d0.toString());
      }

      String var15 = userAgent;
      String $this$bikesBikeIdUpdateSetsPostRequestConfig_u24lambda_u2d1 = var15;
      int $i$a$$apply$IndividualBikeUpdateApi$bikesBikeIdUpdateSetsPostRequestConfig$2 = 0;
      localVariableHeaders.put("User-Agent", $this$bikesBikeIdUpdateSetsPostRequestConfig_u24lambda_u2d1.toString());
      if (xUpdateSession != null) {
         UUID var16 = xUpdateSession;
         UUID $this$bikesBikeIdUpdateSetsPostRequestConfig_u24lambda_u2d2 = var16;
         $i$a$$apply$IndividualBikeUpdateApi$bikesBikeIdUpdateSetsPostRequestConfig$2 = 0;
         Map var12 = localVariableHeaders;
         String var13 = "X-Update-Session";
         String var10000 = $this$bikesBikeIdUpdateSetsPostRequestConfig_u24lambda_u2d2.toString();
         Intrinsics.checkNotNullExpressionValue(var10000, "this.toString()");
         String var14 = var10000;
         var12.put(var13, var14);
      }

      RequestMethod var17 = RequestMethod.POST;
      $this$bikesBikeIdUpdateSetsPostRequestConfig_u24lambda_u2d1 = KotlinBruecke.StringsKt_replace$default(
         "/bikes/{bikeId}/update-sets", "{bikeId}", String.valueOf(bikeId), false, 4, null
      );
      return new RequestConfig<>(
         var17, $this$bikesBikeIdUpdateSetsPostRequestConfig_u24lambda_u2d1, localVariableHeaders, localVariableQuery, localVariableBody
      );
   }

   public final void bikesBikeIdUpdateSetsUpdateSetIdInstallationReportPost(
      @NotNull UUID bikeId,
      @NotNull UUID updateSetId,
      @NotNull String userAgent,
      @NotNull InstallationReportRequest installationReportRequest,
      @Nullable UUID xUpdateSession
   ) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(bikeId, "bikeId");
      Intrinsics.checkNotNullParameter(updateSetId, "updateSetId");
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Intrinsics.checkNotNullParameter(installationReportRequest, "installationReportRequest");
      ApiInfrastructureResponse localVarResponse = this.bikesBikeIdUpdateSetsUpdateSetIdInstallationReportPostWithHttpInfo(
         bikeId, updateSetId, userAgent, installationReportRequest, xUpdateSession
      );
      switch (IndividualBikeUpdateApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            return;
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
            ClientException var9;
            int var10 = localVarError.getStatusCode();
            String var11 = localVarError.getMessage();
            if (var11 == null) {
               var11 = "";
            }

            var9 = new ClientException("Client error : " + var10 + " " + var11, localVarError.getStatusCode(), localVarResponse);
            throw var9;
         case 5:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.infrastructure.ServerError<*>"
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
   public final ApiInfrastructureResponse<Unit> bikesBikeIdUpdateSetsUpdateSetIdInstallationReportPostWithHttpInfo(
      @NotNull UUID bikeId,
      @NotNull UUID updateSetId,
      @NotNull String userAgent,
      @NotNull InstallationReportRequest installationReportRequest,
      @Nullable UUID xUpdateSession
   ) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(bikeId, "bikeId");
      Intrinsics.checkNotNullParameter(updateSetId, "updateSetId");
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Intrinsics.checkNotNullParameter(installationReportRequest, "installationReportRequest");
      RequestConfig localVariableConfig = this.bikesBikeIdUpdateSetsUpdateSetIdInstallationReportPostRequestConfig(
         bikeId, updateSetId, userAgent, installationReportRequest, xUpdateSession
      );
      ApiClient this_$iv = this;
      int $i$f$request = 0;
      HttpUrl var10000 = HttpUrl.Companion.parse(this_$iv.getBaseUrl());
      if (var10000 == null) {
         throw new IllegalStateException("baseUrl is invalid.");
      }

      HttpUrl httpUrl$iv = var10000;
      ApiClient.access$updateAuthParams(this_$iv, localVariableConfig);
      Builder var173 = httpUrl$iv.newBuilder();
      String var10001 = localVariableConfig.getPath();
      char[] headers$iv = new char[]{'/'};
      Builder var33 = var173.addPathSegments(StringsKt.trimStart(var10001, headers$iv));
      Builder $this$request_u24lambda_u2d10$iv = var33;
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

      HttpUrl url$iv = var33.build();
      CharSequence var34 = localVariableConfig.getHeaders().get("Content-Type");
      if (var34 == null || var34.length() == 0) {
         localVariableConfig.getHeaders().put("Content-Type", "application/json");
      }

      CharSequence var35 = localVariableConfig.getHeaders().get("Accept");
      if (var35 == null || var35.length() == 0) {
         localVariableConfig.getHeaders().put("Accept", "application/json");
      }

      Map headers$ivx = localVariableConfig.getHeaders();
      String var174 = (String)headers$ivx.get("Content-Type");
      if (var174 == null) {
         var174 = "";
      }

      if (Intrinsics.areEqual(var174, "")) {
         throw new IllegalStateException("Missing Content-Type header. This is required.");
      }

      String var175 = (String)headers$ivx.get("Accept");
      if (var175 == null) {
         var175 = "";
      }

      if (Intrinsics.areEqual(var175, "")) {
         throw new IllegalStateException("Missing Accept header. This is required.");
      }

      Object var176;
      Intrinsics.checkNotNull(var176, "null cannot be cast to non-null type kotlin.String");
      String var38 = KotlinBruecke.StringsKt_substringBefore$default(var176, ";", null, 2, null);
      Intrinsics.checkNotNullExpressionValue(var176, "getDefault()");
      Intrinsics.checkNotNullExpressionValue(var176, "this as java.lang.String).toLowerCase(locale)");
      String contentType$iv = (String)var176;

      headers$ivx.get("Content-Type");
      var38.toLowerCase(Locale.getDefault());
      okhttp3.Request.Builder var40 = switch (ApiClient.WhenMappings.$EnumSwitchMapping$0[localVariableConfig.getMethod().ordinal()]) {
         case 1 -> {
            okhttp3.Request.Builder var195 = new okhttp3.Request.Builder().url(url$iv);
            ApiClient var47 = this_$iv;
            Object var52 = localVariableConfig.getBody();
            okhttp3.Request.Builder var126 = var195;
            int $i$f$requestBody = 0;
            RequestBody var196;
            if (var52 instanceof File) {
               var196 = RequestBody.Companion.create((File)var52, MediaType.Companion.parse(contentType$iv));
            } else if (Intrinsics.areEqual(contentType$iv, "multipart/form-data")) {
               okhttp3.MultipartBody.Builder var69 = new okhttp3.MultipartBody.Builder().setType(MultipartBody.FORM);
               okhttp3.MultipartBody.Builder $this$requestBody_u24lambda_u2d1$iv$iv = var69;
               int $i$a$$apply$ApiClient$requestBody$1$iv$iv = 0;
               Intrinsics.checkNotNull(var52, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var52;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var133 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$1$1$iv$iv = 0;
                  String key$iv$iv = (String)var133.getKey();
                  Object value$iv$iv = var133.getValue();
                  if (value$iv$iv instanceof File) {
                     Headers.Companion var198 = Headers.Companion;
                     String[] var163 = new String[]{
                        "Content-Disposition", "form-data; name=\"" + key$iv$iv + "\"; filename=\"" + ((File)value$iv$iv).getName() + "\""
                     };
                     Headers partHeaders$iv$iv = var198.of(var163);
                     MediaType fileMediaType$iv$iv = MediaType.Companion.parse(ApiClient.access$guessContentTypeFromFile(var47, (File)value$iv$iv));
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(partHeaders$iv$iv, RequestBody.Companion.create((File)value$iv$iv, fileMediaType$iv$iv));
                  } else {
                     Headers.Companion var199 = Headers.Companion;
                     String[] var165 = new String[]{"Content-Disposition", "form-data; name=\"" + key$iv$iv + "\""};
                     Headers partHeaders$iv$iv = var199.of(var165);
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(
                        partHeaders$iv$iv, RequestBody.Companion.create(ApiClient.access$parameterToString(var47, value$iv$iv), null)
                     );
                  }
               }

               var196 = var69.build();
            } else if (!Intrinsics.areEqual(contentType$iv, "application/x-www-form-urlencoded")) {
               if (!Intrinsics.areEqual(contentType$iv, "application/json")
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api+json", false, 2, null)
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api.v2+json", false, 2, null)) {
                  if (Intrinsics.areEqual(contentType$iv, "application/xml")) {
                     throw new UnsupportedOperationException("xml not currently supported.");
                  }

                  throw new UnsupportedOperationException("requestBody currently only supports JSON body and File body.");
               }

               RequestBody.Companion var197 = RequestBody.Companion;
               var10001 = _MoshiKotlinExtensionsKt.<Object>adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(InstallationReportRequest.class))
                  .toJson(var52);
               Intrinsics.checkNotNullExpressionValue(var10001, "moshi.adapter<T>(kotlin.\u2026eOf<T>()).toJson(content)");
               var196 = var197.create(var10001, MediaType.Companion.parse(contentType$iv));
            } else {
               okhttp3.FormBody.Builder var68 = new okhttp3.FormBody.Builder();
               okhttp3.FormBody.Builder $this$requestBody_u24lambda_u2d3$iv$iv = var68;
               int $i$a$$apply$ApiClient$requestBody$2$iv$iv = 0;
               Intrinsics.checkNotNull(var52, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var52;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var132 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$2$1$iv$iv = 0;
                  String key$iv$iv = (String)var132.getKey();
                  Object value$iv$iv = var132.getValue();
                  $this$requestBody_u24lambda_u2d3$iv$iv.add(key$iv$iv, ApiClient.access$parameterToString(var47, value$iv$iv));
               }

               var196 = var68.build();
            }

            yield var126.delete(var196);
         }
         case 2 -> new okhttp3.Request.Builder().url(url$iv);
         case 3 -> new okhttp3.Request.Builder().url(url$iv).head();
         case 4 -> {
            okhttp3.Request.Builder var190 = new okhttp3.Request.Builder().url(url$iv);
            ApiClient var46 = this_$iv;
            Object var51 = localVariableConfig.getBody();
            okhttp3.Request.Builder var125 = var190;
            int $i$f$requestBody = 0;
            RequestBody var191;
            if (var51 instanceof File) {
               var191 = RequestBody.Companion.create((File)var51, MediaType.Companion.parse(contentType$iv));
            } else if (Intrinsics.areEqual(contentType$iv, "multipart/form-data")) {
               okhttp3.MultipartBody.Builder var67 = new okhttp3.MultipartBody.Builder().setType(MultipartBody.FORM);
               okhttp3.MultipartBody.Builder $this$requestBody_u24lambda_u2d1$iv$iv = var67;
               int $i$a$$apply$ApiClient$requestBody$1$iv$iv = 0;
               Intrinsics.checkNotNull(var51, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var51;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var131 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$1$1$iv$iv = 0;
                  String key$iv$iv = (String)var131.getKey();
                  Object value$iv$iv = var131.getValue();
                  if (value$iv$iv instanceof File) {
                     Headers.Companion var193 = Headers.Companion;
                     String[] var160 = new String[]{
                        "Content-Disposition", "form-data; name=\"" + key$iv$iv + "\"; filename=\"" + ((File)value$iv$iv).getName() + "\""
                     };
                     Headers partHeaders$iv$iv = var193.of(var160);
                     MediaType fileMediaType$iv$iv = MediaType.Companion.parse(ApiClient.access$guessContentTypeFromFile(var46, (File)value$iv$iv));
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(partHeaders$iv$iv, RequestBody.Companion.create((File)value$iv$iv, fileMediaType$iv$iv));
                  } else {
                     Headers.Companion var194 = Headers.Companion;
                     String[] var162 = new String[]{"Content-Disposition", "form-data; name=\"" + key$iv$iv + "\""};
                     Headers partHeaders$iv$iv = var194.of(var162);
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(
                        partHeaders$iv$iv, RequestBody.Companion.create(ApiClient.access$parameterToString(var46, value$iv$iv), null)
                     );
                  }
               }

               var191 = var67.build();
            } else if (!Intrinsics.areEqual(contentType$iv, "application/x-www-form-urlencoded")) {
               if (!Intrinsics.areEqual(contentType$iv, "application/json")
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api+json", false, 2, null)
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api.v2+json", false, 2, null)) {
                  if (Intrinsics.areEqual(contentType$iv, "application/xml")) {
                     throw new UnsupportedOperationException("xml not currently supported.");
                  }

                  throw new UnsupportedOperationException("requestBody currently only supports JSON body and File body.");
               }

               RequestBody.Companion var192 = RequestBody.Companion;
               var10001 = _MoshiKotlinExtensionsKt.<Object>adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(InstallationReportRequest.class))
                  .toJson(var51);
               Intrinsics.checkNotNullExpressionValue(var10001, "moshi.adapter<T>(kotlin.\u2026eOf<T>()).toJson(content)");
               var191 = var192.create(var10001, MediaType.Companion.parse(contentType$iv));
            } else {
               okhttp3.FormBody.Builder var66 = new okhttp3.FormBody.Builder();
               okhttp3.FormBody.Builder $this$requestBody_u24lambda_u2d3$iv$iv = var66;
               int $i$a$$apply$ApiClient$requestBody$2$iv$iv = 0;
               Intrinsics.checkNotNull(var51, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var51;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var130 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$2$1$iv$iv = 0;
                  String key$iv$iv = (String)var130.getKey();
                  Object value$iv$iv = var130.getValue();
                  $this$requestBody_u24lambda_u2d3$iv$iv.add(key$iv$iv, ApiClient.access$parameterToString(var46, value$iv$iv));
               }

               var191 = var66.build();
            }

            yield var125.patch(var191);
         }
         case 5 -> {
            okhttp3.Request.Builder var185 = new okhttp3.Request.Builder().url(url$iv);
            ApiClient var45 = this_$iv;
            Object var50 = localVariableConfig.getBody();
            okhttp3.Request.Builder var124 = var185;
            int $i$f$requestBody = 0;
            RequestBody var186;
            if (var50 instanceof File) {
               var186 = RequestBody.Companion.create((File)var50, MediaType.Companion.parse(contentType$iv));
            } else if (Intrinsics.areEqual(contentType$iv, "multipart/form-data")) {
               okhttp3.MultipartBody.Builder var65 = new okhttp3.MultipartBody.Builder().setType(MultipartBody.FORM);
               okhttp3.MultipartBody.Builder $this$requestBody_u24lambda_u2d1$iv$iv = var65;
               int $i$a$$apply$ApiClient$requestBody$1$iv$iv = 0;
               Intrinsics.checkNotNull(var50, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var50;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var129 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$1$1$iv$iv = 0;
                  String key$iv$iv = (String)var129.getKey();
                  Object value$iv$iv = var129.getValue();
                  if (value$iv$iv instanceof File) {
                     Headers.Companion var188 = Headers.Companion;
                     String[] var157 = new String[]{
                        "Content-Disposition", "form-data; name=\"" + key$iv$iv + "\"; filename=\"" + ((File)value$iv$iv).getName() + "\""
                     };
                     Headers partHeaders$iv$iv = var188.of(var157);
                     MediaType fileMediaType$iv$iv = MediaType.Companion.parse(ApiClient.access$guessContentTypeFromFile(var45, (File)value$iv$iv));
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(partHeaders$iv$iv, RequestBody.Companion.create((File)value$iv$iv, fileMediaType$iv$iv));
                  } else {
                     Headers.Companion var189 = Headers.Companion;
                     String[] var159 = new String[]{"Content-Disposition", "form-data; name=\"" + key$iv$iv + "\""};
                     Headers partHeaders$iv$iv = var189.of(var159);
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(
                        partHeaders$iv$iv, RequestBody.Companion.create(ApiClient.access$parameterToString(var45, value$iv$iv), null)
                     );
                  }
               }

               var186 = var65.build();
            } else if (!Intrinsics.areEqual(contentType$iv, "application/x-www-form-urlencoded")) {
               if (!Intrinsics.areEqual(contentType$iv, "application/json")
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api+json", false, 2, null)
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api.v2+json", false, 2, null)) {
                  if (Intrinsics.areEqual(contentType$iv, "application/xml")) {
                     throw new UnsupportedOperationException("xml not currently supported.");
                  }

                  throw new UnsupportedOperationException("requestBody currently only supports JSON body and File body.");
               }

               RequestBody.Companion var187 = RequestBody.Companion;
               var10001 = _MoshiKotlinExtensionsKt.<Object>adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(InstallationReportRequest.class))
                  .toJson(var50);
               Intrinsics.checkNotNullExpressionValue(var10001, "moshi.adapter<T>(kotlin.\u2026eOf<T>()).toJson(content)");
               var186 = var187.create(var10001, MediaType.Companion.parse(contentType$iv));
            } else {
               okhttp3.FormBody.Builder var64 = new okhttp3.FormBody.Builder();
               okhttp3.FormBody.Builder $this$requestBody_u24lambda_u2d3$iv$iv = var64;
               int $i$a$$apply$ApiClient$requestBody$2$iv$iv = 0;
               Intrinsics.checkNotNull(var50, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var50;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var128 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$2$1$iv$iv = 0;
                  String key$iv$iv = (String)var128.getKey();
                  Object value$iv$iv = var128.getValue();
                  $this$requestBody_u24lambda_u2d3$iv$iv.add(key$iv$iv, ApiClient.access$parameterToString(var45, value$iv$iv));
               }

               var186 = var64.build();
            }

            yield var124.put(var186);
         }
         case 6 -> {
            okhttp3.Request.Builder var180 = new okhttp3.Request.Builder().url(url$iv);
            ApiClient var44 = this_$iv;
            Object var49 = localVariableConfig.getBody();
            okhttp3.Request.Builder var26 = var180;
            int $i$f$requestBody = 0;
            RequestBody var181;
            if (var49 instanceof File) {
               var181 = RequestBody.Companion.create((File)var49, MediaType.Companion.parse(contentType$iv));
            } else if (Intrinsics.areEqual(contentType$iv, "multipart/form-data")) {
               okhttp3.MultipartBody.Builder var63 = new okhttp3.MultipartBody.Builder().setType(MultipartBody.FORM);
               okhttp3.MultipartBody.Builder $this$requestBody_u24lambda_u2d1$iv$iv = var63;
               int $i$a$$apply$ApiClient$requestBody$1$iv$iv = 0;
               Intrinsics.checkNotNull(var49, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var49;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var127 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$1$1$iv$iv = 0;
                  String key$iv$iv = (String)var127.getKey();
                  Object value$iv$iv = var127.getValue();
                  if (value$iv$iv instanceof File) {
                     Headers.Companion var183 = Headers.Companion;
                     String[] fileMediaType$iv$iv = new String[]{
                        "Content-Disposition", "form-data; name=\"" + key$iv$iv + "\"; filename=\"" + ((File)value$iv$iv).getName() + "\""
                     };
                     Headers partHeaders$iv$iv = var183.of(fileMediaType$iv$iv);
                     MediaType fileMediaType$iv$iv = MediaType.Companion.parse(ApiClient.access$guessContentTypeFromFile(var44, (File)value$iv$iv));
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(partHeaders$iv$iv, RequestBody.Companion.create((File)value$iv$iv, fileMediaType$iv$iv));
                  } else {
                     Headers.Companion var184 = Headers.Companion;
                     String[] var156 = new String[]{"Content-Disposition", "form-data; name=\"" + key$iv$iv + "\""};
                     Headers partHeaders$iv$iv = var184.of(var156);
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(
                        partHeaders$iv$iv, RequestBody.Companion.create(ApiClient.access$parameterToString(var44, value$iv$iv), null)
                     );
                  }
               }

               var181 = var63.build();
            } else if (!Intrinsics.areEqual(contentType$iv, "application/x-www-form-urlencoded")) {
               if (!Intrinsics.areEqual(contentType$iv, "application/json")
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api+json", false, 2, null)
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api.v2+json", false, 2, null)) {
                  if (Intrinsics.areEqual(contentType$iv, "application/xml")) {
                     throw new UnsupportedOperationException("xml not currently supported.");
                  }

                  throw new UnsupportedOperationException("requestBody currently only supports JSON body and File body.");
               }

               RequestBody.Companion var182 = RequestBody.Companion;
               var10001 = _MoshiKotlinExtensionsKt.<Object>adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(InstallationReportRequest.class))
                  .toJson(var49);
               Intrinsics.checkNotNullExpressionValue(var10001, "moshi.adapter<T>(kotlin.\u2026eOf<T>()).toJson(content)");
               var181 = var182.create(var10001, MediaType.Companion.parse(contentType$iv));
            } else {
               okhttp3.FormBody.Builder var62 = new okhttp3.FormBody.Builder();
               okhttp3.FormBody.Builder $this$requestBody_u24lambda_u2d3$iv$iv = var62;
               int $i$a$$apply$ApiClient$requestBody$2$iv$iv = 0;
               Intrinsics.checkNotNull(var49, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var49;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var27 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$2$1$iv$iv = 0;
                  String key$iv$iv = (String)var27.getKey();
                  Object value$iv$iv = var27.getValue();
                  $this$requestBody_u24lambda_u2d3$iv$iv.add(key$iv$iv, ApiClient.access$parameterToString(var44, value$iv$iv));
               }

               var181 = var62.build();
            }

            yield var26.post(var181);
         }
         case 7 -> new okhttp3.Request.Builder().url(url$iv).method("OPTIONS", null);
         default -> throw new NoWhenBranchMatchedException();
      };
      okhttp3.Request.Builder $this$request_u24lambda_u2d12$iv = var40;
      int $i$a$$apply$ApiClient$request$request$1$iv = 0;
      Map $this$forEach$iv$ivx = headers$ivx;
      int $i$f$forEachx = 0;

      for (Entry element$iv$iv : $this$forEach$iv$ivx.entrySet()) {
         Entry header$iv = element$iv$iv;
         int $i$a$$forEach$ApiClient$request$request$1$1$iv = 0;
         $this$request_u24lambda_u2d12$iv.addHeader((String)header$iv.getKey(), (String)header$iv.getValue());
      }

      label243: {
         Request request$iv = var40.build();
         response$iv = ApiClient.Companion.getClient().newCall(request$iv).execute();
         var176 = KotlinBruecke.Response_header$default(response$iv, "Content-Type", null, 2, null);
         if (var176 != null) {
            var176 = KotlinBruecke.StringsKt_substringBefore$default(var176, ";", null, 2, null);
            if (var176 != null) {
               String var60 = var176;
               Locale var203 = Locale.getDefault();
               Intrinsics.checkNotNullExpressionValue(var203, "getDefault()");
               var202 = var60.toLowerCase(var203);
               Intrinsics.checkNotNullExpressionValue(var202, "this as java.lang.String).toLowerCase(locale)");
               break label243;
            }
         }

         var202 = null;
      }

      String accept$iv = var202;
      ApiInfrastructureResponse var204;
      if (response$iv.isRedirect()) {
         var204 = new Redirection(response$iv.code(), response$iv.headers().toMultimap());
      } else if (ResponseExtensionsKt.isInformational(response$iv)) {
         var204 = new Informational(response$iv.message(), response$iv.code(), response$iv.headers().toMultimap());
      } else if (response$iv.isSuccessful()) {
         Success var205;
         ResponseBody body$iv$iv = response$iv.body();
         $i$f$forEachx = 0;
         Object var10002;
         if (body$iv$iv == null) {
            var10002 = null;
         } else if (Intrinsics.areEqual(Unit.class, File.class)) {
            File f$iv$iv = Files.createTempFile("tmp.com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage", null).toFile();
            f$iv$iv.deleteOnExit();
            body$iv$iv.byteStream().transferTo(Files.newOutputStream(f$iv$iv.toPath()));
            var10002 = (Unit)f$iv$iv;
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

               var10002 = _MoshiKotlinExtensionsKt.adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(Unit.class)).fromJson(bodyContent$iv$iv);
            }
         }

         var205 = new Success(var10002, response$iv.code(), response$iv.headers().toMultimap());
         var204 = var205;
      } else if (ResponseExtensionsKt.isClientError(response$iv)) {
         ResponseBody var10003 = response$iv.body();
         var204 = new ClientError(response$iv.message(), var10003 != null ? var10003.string() : null, response$iv.code(), response$iv.headers().toMultimap());
      } else {
         ResponseBody var210 = response$iv.body();
         var204 = new ServerError(response$iv.message(), var210 != null ? var210.string() : null, response$iv.code(), response$iv.headers().toMultimap());
      }

      return var204;
   }

   @NotNull
   public final RequestConfig<InstallationReportRequest> bikesBikeIdUpdateSetsUpdateSetIdInstallationReportPostRequestConfig(
      @NotNull UUID bikeId,
      @NotNull UUID updateSetId,
      @NotNull String userAgent,
      @NotNull InstallationReportRequest installationReportRequest,
      @Nullable UUID xUpdateSession
   ) {
      Intrinsics.checkNotNullParameter(bikeId, "bikeId");
      Intrinsics.checkNotNullParameter(updateSetId, "updateSetId");
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Intrinsics.checkNotNullParameter(installationReportRequest, "installationReportRequest");
      InstallationReportRequest localVariableBody = installationReportRequest;
      Map localVariableQuery = new LinkedHashMap();
      Map localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Content-Type", "application/json");
      String var9 = userAgent;
      String $this$bikesBikeIdUpdateSetsUpdateSetIdInstallationReportPostRequestConfig_u24lambda_u2d3 = var9;
      int $i$a$$apply$IndividualBikeUpdateApi$bikesBikeIdUpdateSetsUpdateSetIdInstallationReportPostRequestConfig$1 = 0;
      localVariableHeaders.put("User-Agent", $this$bikesBikeIdUpdateSetsUpdateSetIdInstallationReportPostRequestConfig_u24lambda_u2d3.toString());
      if (xUpdateSession != null) {
         UUID var15 = xUpdateSession;
         UUID $this$bikesBikeIdUpdateSetsUpdateSetIdInstallationReportPostRequestConfig_u24lambda_u2d4 = var15;
         $i$a$$apply$IndividualBikeUpdateApi$bikesBikeIdUpdateSetsUpdateSetIdInstallationReportPostRequestConfig$1 = 0;
         Map var12 = localVariableHeaders;
         String var13 = "X-Update-Session";
         String var10000 = $this$bikesBikeIdUpdateSetsUpdateSetIdInstallationReportPostRequestConfig_u24lambda_u2d4.toString();
         Intrinsics.checkNotNullExpressionValue(var10000, "this.toString()");
         String var14 = var10000;
         var12.put(var13, var14);
      }

      RequestMethod var16 = RequestMethod.POST;
      $this$bikesBikeIdUpdateSetsUpdateSetIdInstallationReportPostRequestConfig_u24lambda_u2d3 = KotlinBruecke.StringsKt_replace$default(
         KotlinBruecke.StringsKt_replace$default(
            "/bikes/{bikeId}/update-sets/{updateSetId}/installation-report", "{bikeId}", String.valueOf(bikeId), false, 4, null
         ),
         "{updateSetId}",
         String.valueOf(updateSetId),
         false,
         4,
         null
      );
      return new RequestConfig<>(
         var16,
         $this$bikesBikeIdUpdateSetsUpdateSetIdInstallationReportPostRequestConfig_u24lambda_u2d3,
         localVariableHeaders,
         localVariableQuery,
         localVariableBody
      );
   }

   public IndividualBikeUpdateApi() {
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
            "Lcom/bosch/ebike/diagnostic/communication/obc/client/apiPackage/IndividualBikeUpdateApi$Companion;",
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
         Lazy var1 = IndividualBikeUpdateApi.access$getDefaultBasePath$delegate$cp();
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
      public static final IndividualBikeUpdateApi.Companion$defaultBasePath$2 INSTANCE = new IndividualBikeUpdateApi.Companion$defaultBasePath$2();

      Companion$defaultBasePath$2() {
         super(0);
      }

      public final String invoke() {
         return System.getProperties()
            .getProperty("com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.baseUrl", "https://api.connected-biking.cloud/bdp");
      }
   }
}
