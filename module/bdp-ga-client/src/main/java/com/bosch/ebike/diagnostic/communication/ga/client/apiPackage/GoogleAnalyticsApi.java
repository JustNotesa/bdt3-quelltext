package com.bosch.ebike.diagnostic.communication.ga.client.apiPackage;

import com.bosch.ebike.diagnostic.communication.ga.client.invokerPackage.infrastructure.ApiClient;
import com.bosch.ebike.diagnostic.communication.ga.client.invokerPackage.infrastructure.ApiInfrastructureResponse;
import com.bosch.ebike.diagnostic.communication.ga.client.invokerPackage.infrastructure.ClientError;
import com.bosch.ebike.diagnostic.communication.ga.client.invokerPackage.infrastructure.ClientException;
import com.bosch.ebike.diagnostic.communication.ga.client.invokerPackage.infrastructure.Informational;
import com.bosch.ebike.diagnostic.communication.ga.client.invokerPackage.infrastructure.Redirection;
import com.bosch.ebike.diagnostic.communication.ga.client.invokerPackage.infrastructure.RequestConfig;
import com.bosch.ebike.diagnostic.communication.ga.client.invokerPackage.infrastructure.RequestMethod;
import com.bosch.ebike.diagnostic.communication.ga.client.invokerPackage.infrastructure.ResponseExtensionsKt;
import com.bosch.ebike.diagnostic.communication.ga.client.invokerPackage.infrastructure.Serializer;
import com.bosch.ebike.diagnostic.communication.ga.client.invokerPackage.infrastructure.ServerError;
import com.bosch.ebike.diagnostic.communication.ga.client.invokerPackage.infrastructure.ServerException;
import com.bosch.ebike.diagnostic.communication.ga.client.invokerPackage.infrastructure.Success;
import com.bosch.ebike.diagnostic.communication.ga.client.modelPackage.MeasurementDTO;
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
import kotlin.collections.CollectionsKt;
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
   d1 = "\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004JJ\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003JP\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u00112\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003JR\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00132\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u00a8\u0006\u0015",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/ga/client/apiPackage/GoogleAnalyticsApi;",
         "Lcom/bosch/ebike/diagnostic/communication/ga/client/invokerPackage/infrastructure/ApiClient;",
         "basePath",
         "",
         "(Ljava/lang/String;)V",
         "sendEvent",
         "",
         "contentType",
         "accept",
         "acceptEncoding",
         "origin",
         "referer",
         "body",
         "Lcom/bosch/ebike/diagnostic/communication/ga/client/modelPackage/MeasurementDTO;",
         "apiSecret",
         "measurementId",
         "sendEventRequestConfig",
         "Lcom/bosch/ebike/diagnostic/communication/ga/client/invokerPackage/infrastructure/RequestConfig;",
         "sendEventWithHttpInfo",
         "Lcom/bosch/ebike/diagnostic/communication/ga/client/invokerPackage/infrastructure/ApiInfrastructureResponse;",
         "Companion",
         "bdp-ga-client"
   }
)
public final class GoogleAnalyticsApi extends ApiClient {
   @NotNull
   public static final GoogleAnalyticsApi.Companion Companion = new GoogleAnalyticsApi.Companion(null);
   @NotNull
   private static final Lazy<String> defaultBasePath$delegate = LazyKt.lazy(GoogleAnalyticsApi.Companion$defaultBasePath$2.INSTANCE);

   public GoogleAnalyticsApi(@NotNull String basePath) {
      super(basePath);
      Intrinsics.checkNotNullParameter(basePath, "basePath");
   }

   public GoogleAnalyticsApi(String var1, int var2, DefaultConstructorMarker var3) {
      if ((var2 & 1) != 0) {
         var1 = Companion.getDefaultBasePath();
      }

      this(var1);
   }

   public final void sendEvent(
      @NotNull String contentType,
      @NotNull String accept,
      @NotNull String acceptEncoding,
      @NotNull String origin,
      @NotNull String referer,
      @NotNull MeasurementDTO body,
      @Nullable String apiSecret,
      @Nullable String measurementId
   ) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(contentType, "contentType");
      Intrinsics.checkNotNullParameter(accept, "accept");
      Intrinsics.checkNotNullParameter(acceptEncoding, "acceptEncoding");
      Intrinsics.checkNotNullParameter(origin, "origin");
      Intrinsics.checkNotNullParameter(referer, "referer");
      Intrinsics.checkNotNullParameter(body, "body");
      ApiInfrastructureResponse localVarResponse = this.sendEventWithHttpInfo(
         contentType, accept, acceptEncoding, origin, referer, body, apiSecret, measurementId
      );
      switch (GoogleAnalyticsApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            return;
         case 2:
            throw new UnsupportedOperationException("Client does not support Informational responses.");
         case 3:
            throw new UnsupportedOperationException("Client does not support Redirection responses.");
         case 4:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.ga.client.invokerPackage.infrastructure.ClientError<*>"
            );
            ClientError localVarError = (ClientError)localVarResponse;
            ClientException var12;
            StringBuilder var13 = new StringBuilder().append("Client error : ").append(localVarError.getStatusCode()).append(' ');
            String var14 = localVarError.getMessage();
            if (var14 == null) {
               var14 = "";
            }

            var12 = new ClientException(var13.append(var14).toString(), localVarError.getStatusCode(), localVarResponse);
            throw var12;
         case 5:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.ga.client.invokerPackage.infrastructure.ServerError<*>"
            );
            ServerError localVarError = (ServerError)localVarResponse;
            ServerException var10000;
            StringBuilder var10002 = new StringBuilder().append("Server error : ").append(localVarError.getStatusCode()).append(' ');
            String var10003 = localVarError.getMessage();
            if (var10003 == null) {
               var10003 = "";
            }

            var10000 = new ServerException(var10002.append(var10003).toString(), localVarError.getStatusCode(), localVarResponse);
            throw var10000;
         default:
            throw new NoWhenBranchMatchedException();
      }
   }

   @NotNull
   public final ApiInfrastructureResponse<Unit> sendEventWithHttpInfo(
      @NotNull String contentType,
      @NotNull String accept,
      @NotNull String acceptEncoding,
      @NotNull String origin,
      @NotNull String referer,
      @NotNull MeasurementDTO body,
      @Nullable String apiSecret,
      @Nullable String measurementId
   ) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(contentType, "contentType");
      Intrinsics.checkNotNullParameter(accept, "accept");
      Intrinsics.checkNotNullParameter(acceptEncoding, "acceptEncoding");
      Intrinsics.checkNotNullParameter(origin, "origin");
      Intrinsics.checkNotNullParameter(referer, "referer");
      Intrinsics.checkNotNullParameter(body, "body");
      RequestConfig localVariableConfig = this.sendEventRequestConfig(contentType, accept, acceptEncoding, origin, referer, body, apiSecret, measurementId);
      ApiClient this_$iv = this;
      int $i$f$request = 0;
      HttpUrl var10000 = HttpUrl.Companion.parse(this_$iv.getBaseUrl());
      if (var10000 == null) {
         throw new IllegalStateException("baseUrl is invalid.");
      }

      HttpUrl httpUrl$iv = var10000;
      Builder var176 = httpUrl$iv.newBuilder();
      String var10001 = localVariableConfig.getPath();
      char[] headers$iv = new char[]{'/'};
      Builder var36 = var176.addPathSegments(StringsKt.trimStart(var10001, headers$iv));
      Builder $this$request_u24lambda_u2d6$iv = var36;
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
            $this$request_u24lambda_u2d6$iv.addQueryParameter((String)query$iv.getKey(), queryValue$iv);
         }
      }

      HttpUrl url$iv = var36.build();
      CharSequence var37 = localVariableConfig.getHeaders().get("Content-Type");
      if (var37 == null || var37.length() == 0) {
         localVariableConfig.getHeaders().put("Content-Type", "application/json");
      }

      CharSequence var38 = localVariableConfig.getHeaders().get("Accept");
      if (var38 == null || var38.length() == 0) {
         localVariableConfig.getHeaders().put("Accept", "application/json");
      }

      Map headers$ivx = localVariableConfig.getHeaders();
      String var177 = (String)headers$ivx.get("Content-Type");
      if (var177 == null) {
         var177 = "";
      }

      if (Intrinsics.areEqual(var177, "")) {
         throw new IllegalStateException("Missing Content-Type header. This is required.");
      }

      String var178 = (String)headers$ivx.get("Accept");
      if (var178 == null) {
         var178 = "";
      }

      if (Intrinsics.areEqual(var178, "")) {
         throw new IllegalStateException("Missing Accept header. This is required.");
      }

      Object var179 = headers$ivx.get("Content-Type");
      Intrinsics.checkNotNull(var179, "null cannot be cast to non-null type kotlin.String");
      String var41 = KotlinBruecke.StringsKt_substringBefore$default((String)var179, ";", null, 2, null);
      Locale var180 = Locale.getDefault();
      Intrinsics.checkNotNullExpressionValue(var180, "getDefault()");
      String var181 = var41.toLowerCase(var180);
      Intrinsics.checkNotNullExpressionValue(var181, "this as java.lang.String).toLowerCase(locale)");
      String contentType$iv = var181;
      okhttp3.Request.Builder var182;
      switch (ApiClient.WhenMappings.$EnumSwitchMapping$0[localVariableConfig.getMethod().ordinal()]) {
         case 1:
            okhttp3.Request.Builder var198 = new okhttp3.Request.Builder().url(url$iv);
            ApiClient var50 = this_$iv;
            Object var55 = localVariableConfig.getBody();
            okhttp3.Request.Builder var129 = var198;
            int $i$f$requestBody = 0;
            RequestBody var199;
            if (var55 instanceof File) {
               var199 = RequestBody.Companion.create((File)var55, MediaType.Companion.parse(contentType$iv));
            } else if (Intrinsics.areEqual(contentType$iv, "multipart/form-data")) {
               okhttp3.MultipartBody.Builder var72 = new okhttp3.MultipartBody.Builder().setType(MultipartBody.FORM);
               okhttp3.MultipartBody.Builder $this$requestBody_u24lambda_u2d1$iv$iv = var72;
               int $i$a$$apply$ApiClient$requestBody$1$iv$iv = 0;
               Intrinsics.checkNotNull(var55, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var55;
               int $i$f$forEachx = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var136 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$1$1$iv$iv = 0;
                  String key$iv$iv = (String)var136.getKey();
                  Object value$iv$iv = var136.getValue();
                  if (value$iv$iv instanceof File) {
                     Headers.Companion var201 = Headers.Companion;
                     String[] var166 = new String[]{
                        "Content-Disposition", "form-data; name=\"" + key$iv$iv + "\"; filename=\"" + ((File)value$iv$iv).getName() + '"'
                     };
                     Headers partHeaders$iv$iv = var201.of(var166);
                     MediaType fileMediaType$iv$iv = MediaType.Companion.parse(ApiClient.access$guessContentTypeFromFile(var50, (File)value$iv$iv));
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(partHeaders$iv$iv, RequestBody.Companion.create((File)value$iv$iv, fileMediaType$iv$iv));
                  } else {
                     Headers.Companion var202 = Headers.Companion;
                     String[] var168 = new String[]{"Content-Disposition", "form-data; name=\"" + key$iv$iv + '"'};
                     Headers partHeaders$iv$iv = var202.of(var168);
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(
                        partHeaders$iv$iv, RequestBody.Companion.create(ApiClient.access$parameterToString(var50, value$iv$iv), null)
                     );
                  }
               }

               var199 = var72.build();
            } else if (!Intrinsics.areEqual(contentType$iv, "application/x-www-form-urlencoded")) {
               if (!Intrinsics.areEqual(contentType$iv, "application/json")
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api+json", false, 2, null)
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api.v2+json", false, 2, null)) {
                  if (Intrinsics.areEqual(contentType$iv, "application/xml")) {
                     throw new UnsupportedOperationException("xml not currently supported.");
                  }

                  throw new UnsupportedOperationException("requestBody currently only supports JSON body and File body.");
               }

               RequestBody.Companion var200 = RequestBody.Companion;
               var10001 = _MoshiKotlinExtensionsKt.<Object>adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(MeasurementDTO.class)).toJson(var55);
               Intrinsics.checkNotNullExpressionValue(var10001, "moshi.adapter<T>(kotlin.\u2026eOf<T>()).toJson(content)");
               var199 = var200.create(var10001, MediaType.Companion.parse(contentType$iv));
            } else {
               okhttp3.FormBody.Builder var71 = new okhttp3.FormBody.Builder();
               okhttp3.FormBody.Builder $this$requestBody_u24lambda_u2d3$iv$iv = var71;
               int $i$a$$apply$ApiClient$requestBody$2$iv$iv = 0;
               Intrinsics.checkNotNull(var55, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var55;
               int $i$f$forEachx = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var135 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$2$1$iv$iv = 0;
                  String key$iv$iv = (String)var135.getKey();
                  Object value$iv$iv = var135.getValue();
                  $this$requestBody_u24lambda_u2d3$iv$iv.add(key$iv$iv, ApiClient.access$parameterToString(var50, value$iv$iv));
               }

               var199 = var71.build();
            }

            var182 = var129.delete(var199);
            break;
         case 2:
            var182 = new okhttp3.Request.Builder().url(url$iv);
            break;
         case 3:
            var182 = new okhttp3.Request.Builder().url(url$iv).head();
            break;
         case 4:
            okhttp3.Request.Builder var193 = new okhttp3.Request.Builder().url(url$iv);
            ApiClient var49 = this_$iv;
            Object var54 = localVariableConfig.getBody();
            okhttp3.Request.Builder var128 = var193;
            int $i$f$requestBody = 0;
            RequestBody var194;
            if (var54 instanceof File) {
               var194 = RequestBody.Companion.create((File)var54, MediaType.Companion.parse(contentType$iv));
            } else if (Intrinsics.areEqual(contentType$iv, "multipart/form-data")) {
               okhttp3.MultipartBody.Builder var70 = new okhttp3.MultipartBody.Builder().setType(MultipartBody.FORM);
               okhttp3.MultipartBody.Builder $this$requestBody_u24lambda_u2d1$iv$iv = var70;
               int $i$a$$apply$ApiClient$requestBody$1$iv$iv = 0;
               Intrinsics.checkNotNull(var54, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var54;
               int $i$f$forEachx = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var134 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$1$1$iv$iv = 0;
                  String key$iv$iv = (String)var134.getKey();
                  Object value$iv$iv = var134.getValue();
                  if (value$iv$iv instanceof File) {
                     Headers.Companion var196 = Headers.Companion;
                     String[] var163 = new String[]{
                        "Content-Disposition", "form-data; name=\"" + key$iv$iv + "\"; filename=\"" + ((File)value$iv$iv).getName() + '"'
                     };
                     Headers partHeaders$iv$iv = var196.of(var163);
                     MediaType fileMediaType$iv$iv = MediaType.Companion.parse(ApiClient.access$guessContentTypeFromFile(var49, (File)value$iv$iv));
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(partHeaders$iv$iv, RequestBody.Companion.create((File)value$iv$iv, fileMediaType$iv$iv));
                  } else {
                     Headers.Companion var197 = Headers.Companion;
                     String[] var165 = new String[]{"Content-Disposition", "form-data; name=\"" + key$iv$iv + '"'};
                     Headers partHeaders$iv$iv = var197.of(var165);
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(
                        partHeaders$iv$iv, RequestBody.Companion.create(ApiClient.access$parameterToString(var49, value$iv$iv), null)
                     );
                  }
               }

               var194 = var70.build();
            } else if (!Intrinsics.areEqual(contentType$iv, "application/x-www-form-urlencoded")) {
               if (!Intrinsics.areEqual(contentType$iv, "application/json")
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api+json", false, 2, null)
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api.v2+json", false, 2, null)) {
                  if (Intrinsics.areEqual(contentType$iv, "application/xml")) {
                     throw new UnsupportedOperationException("xml not currently supported.");
                  }

                  throw new UnsupportedOperationException("requestBody currently only supports JSON body and File body.");
               }

               RequestBody.Companion var195 = RequestBody.Companion;
               var10001 = _MoshiKotlinExtensionsKt.<Object>adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(MeasurementDTO.class)).toJson(var54);
               Intrinsics.checkNotNullExpressionValue(var10001, "moshi.adapter<T>(kotlin.\u2026eOf<T>()).toJson(content)");
               var194 = var195.create(var10001, MediaType.Companion.parse(contentType$iv));
            } else {
               okhttp3.FormBody.Builder var69 = new okhttp3.FormBody.Builder();
               okhttp3.FormBody.Builder $this$requestBody_u24lambda_u2d3$iv$iv = var69;
               int $i$a$$apply$ApiClient$requestBody$2$iv$iv = 0;
               Intrinsics.checkNotNull(var54, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var54;
               int $i$f$forEachx = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var133 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$2$1$iv$iv = 0;
                  String key$iv$iv = (String)var133.getKey();
                  Object value$iv$iv = var133.getValue();
                  $this$requestBody_u24lambda_u2d3$iv$iv.add(key$iv$iv, ApiClient.access$parameterToString(var49, value$iv$iv));
               }

               var194 = var69.build();
            }

            var182 = var128.patch(var194);
            break;
         case 5:
            okhttp3.Request.Builder var188 = new okhttp3.Request.Builder().url(url$iv);
            ApiClient var48 = this_$iv;
            Object var53 = localVariableConfig.getBody();
            okhttp3.Request.Builder var127 = var188;
            int $i$f$requestBody = 0;
            RequestBody var189;
            if (var53 instanceof File) {
               var189 = RequestBody.Companion.create((File)var53, MediaType.Companion.parse(contentType$iv));
            } else if (Intrinsics.areEqual(contentType$iv, "multipart/form-data")) {
               okhttp3.MultipartBody.Builder var68 = new okhttp3.MultipartBody.Builder().setType(MultipartBody.FORM);
               okhttp3.MultipartBody.Builder $this$requestBody_u24lambda_u2d1$iv$iv = var68;
               int $i$a$$apply$ApiClient$requestBody$1$iv$iv = 0;
               Intrinsics.checkNotNull(var53, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var53;
               int $i$f$forEachx = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var132 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$1$1$iv$iv = 0;
                  String key$iv$iv = (String)var132.getKey();
                  Object value$iv$iv = var132.getValue();
                  if (value$iv$iv instanceof File) {
                     Headers.Companion var191 = Headers.Companion;
                     String[] var160 = new String[]{
                        "Content-Disposition", "form-data; name=\"" + key$iv$iv + "\"; filename=\"" + ((File)value$iv$iv).getName() + '"'
                     };
                     Headers partHeaders$iv$iv = var191.of(var160);
                     MediaType fileMediaType$iv$iv = MediaType.Companion.parse(ApiClient.access$guessContentTypeFromFile(var48, (File)value$iv$iv));
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(partHeaders$iv$iv, RequestBody.Companion.create((File)value$iv$iv, fileMediaType$iv$iv));
                  } else {
                     Headers.Companion var192 = Headers.Companion;
                     String[] var162 = new String[]{"Content-Disposition", "form-data; name=\"" + key$iv$iv + '"'};
                     Headers partHeaders$iv$iv = var192.of(var162);
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(
                        partHeaders$iv$iv, RequestBody.Companion.create(ApiClient.access$parameterToString(var48, value$iv$iv), null)
                     );
                  }
               }

               var189 = var68.build();
            } else if (!Intrinsics.areEqual(contentType$iv, "application/x-www-form-urlencoded")) {
               if (!Intrinsics.areEqual(contentType$iv, "application/json")
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api+json", false, 2, null)
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api.v2+json", false, 2, null)) {
                  if (Intrinsics.areEqual(contentType$iv, "application/xml")) {
                     throw new UnsupportedOperationException("xml not currently supported.");
                  }

                  throw new UnsupportedOperationException("requestBody currently only supports JSON body and File body.");
               }

               RequestBody.Companion var190 = RequestBody.Companion;
               var10001 = _MoshiKotlinExtensionsKt.<Object>adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(MeasurementDTO.class)).toJson(var53);
               Intrinsics.checkNotNullExpressionValue(var10001, "moshi.adapter<T>(kotlin.\u2026eOf<T>()).toJson(content)");
               var189 = var190.create(var10001, MediaType.Companion.parse(contentType$iv));
            } else {
               okhttp3.FormBody.Builder var67 = new okhttp3.FormBody.Builder();
               okhttp3.FormBody.Builder $this$requestBody_u24lambda_u2d3$iv$iv = var67;
               int $i$a$$apply$ApiClient$requestBody$2$iv$iv = 0;
               Intrinsics.checkNotNull(var53, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var53;
               int $i$f$forEachx = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var131 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$2$1$iv$iv = 0;
                  String key$iv$iv = (String)var131.getKey();
                  Object value$iv$iv = var131.getValue();
                  $this$requestBody_u24lambda_u2d3$iv$iv.add(key$iv$iv, ApiClient.access$parameterToString(var48, value$iv$iv));
               }

               var189 = var67.build();
            }

            var182 = var127.put(var189);
            break;
         case 6:
            okhttp3.Request.Builder var183 = new okhttp3.Request.Builder().url(url$iv);
            ApiClient var47 = this_$iv;
            Object var52 = localVariableConfig.getBody();
            okhttp3.Request.Builder var29 = var183;
            int $i$f$requestBody = 0;
            RequestBody var184;
            if (var52 instanceof File) {
               var184 = RequestBody.Companion.create((File)var52, MediaType.Companion.parse(contentType$iv));
            } else if (Intrinsics.areEqual(contentType$iv, "multipart/form-data")) {
               okhttp3.MultipartBody.Builder var66 = new okhttp3.MultipartBody.Builder().setType(MultipartBody.FORM);
               okhttp3.MultipartBody.Builder $this$requestBody_u24lambda_u2d1$iv$iv = var66;
               int $i$a$$apply$ApiClient$requestBody$1$iv$iv = 0;
               Intrinsics.checkNotNull(var52, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var52;
               int $i$f$forEachx = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var130 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$1$1$iv$iv = 0;
                  String key$iv$iv = (String)var130.getKey();
                  Object value$iv$iv = var130.getValue();
                  if (value$iv$iv instanceof File) {
                     Headers.Companion var186 = Headers.Companion;
                     String[] fileMediaType$iv$iv = new String[]{
                        "Content-Disposition", "form-data; name=\"" + key$iv$iv + "\"; filename=\"" + ((File)value$iv$iv).getName() + '"'
                     };
                     Headers partHeaders$iv$iv = var186.of(fileMediaType$iv$iv);
                     MediaType fileMediaType$iv$ivx = MediaType.Companion.parse(ApiClient.access$guessContentTypeFromFile(var47, (File)value$iv$iv));
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(partHeaders$iv$iv, RequestBody.Companion.create((File)value$iv$iv, fileMediaType$iv$ivx));
                  } else {
                     Headers.Companion var187 = Headers.Companion;
                     String[] var159 = new String[]{"Content-Disposition", "form-data; name=\"" + key$iv$iv + '"'};
                     Headers partHeaders$iv$iv = var187.of(var159);
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(
                        partHeaders$iv$iv, RequestBody.Companion.create(ApiClient.access$parameterToString(var47, value$iv$iv), null)
                     );
                  }
               }

               var184 = var66.build();
            } else if (!Intrinsics.areEqual(contentType$iv, "application/x-www-form-urlencoded")) {
               if (!Intrinsics.areEqual(contentType$iv, "application/json")
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api+json", false, 2, null)
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api.v2+json", false, 2, null)) {
                  if (Intrinsics.areEqual(contentType$iv, "application/xml")) {
                     throw new UnsupportedOperationException("xml not currently supported.");
                  }

                  throw new UnsupportedOperationException("requestBody currently only supports JSON body and File body.");
               }

               RequestBody.Companion var185 = RequestBody.Companion;
               var10001 = _MoshiKotlinExtensionsKt.<Object>adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(MeasurementDTO.class)).toJson(var52);
               Intrinsics.checkNotNullExpressionValue(var10001, "moshi.adapter<T>(kotlin.\u2026eOf<T>()).toJson(content)");
               var184 = var185.create(var10001, MediaType.Companion.parse(contentType$iv));
            } else {
               okhttp3.FormBody.Builder var65 = new okhttp3.FormBody.Builder();
               okhttp3.FormBody.Builder $this$requestBody_u24lambda_u2d3$iv$iv = var65;
               int $i$a$$apply$ApiClient$requestBody$2$iv$iv = 0;
               Intrinsics.checkNotNull(var52, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var52;
               int $i$f$forEachx = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var30 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$2$1$iv$iv = 0;
                  String key$iv$iv = (String)var30.getKey();
                  Object value$iv$iv = var30.getValue();
                  $this$requestBody_u24lambda_u2d3$iv$iv.add(key$iv$iv, ApiClient.access$parameterToString(var47, value$iv$iv));
               }

               var184 = var65.build();
            }

            var182 = var29.post(var184);
            break;
         case 7:
            var182 = new okhttp3.Request.Builder().url(url$iv).method("OPTIONS", null);
            break;
         default:
            throw new NoWhenBranchMatchedException();
      }

      okhttp3.Request.Builder var43 = var182;
      okhttp3.Request.Builder $this$request_u24lambda_u2d8$iv = var43;
      int $i$a$$apply$ApiClient$request$request$1$iv = 0;
      Map $this$forEach$iv$ivx = headers$ivx;
      int $i$f$forEachx = 0;

      for (Entry element$iv$iv : $this$forEach$iv$ivx.entrySet()) {
         Entry header$iv = element$iv$iv;
         int $i$a$$forEach$ApiClient$request$request$1$1$iv = 0;
         $this$request_u24lambda_u2d8$iv.addHeader((String)header$iv.getKey(), (String)header$iv.getValue());
      }

      label243: {
         Request request$iv = var43.build();
         response$iv = ApiClient.Companion.getClient().newCall(request$iv).execute();
         String var203 = KotlinBruecke.Response_header$default(response$iv, "Content-Type", null, 2, null);
         if (var203 != null) {
            String var204 = KotlinBruecke.StringsKt_substringBefore$default(var203, ";", null, 2, null);
            if (var204 != null) {
               String var63 = var204;
               var180 = Locale.getDefault();
               Intrinsics.checkNotNullExpressionValue(var180, "getDefault()");
               var205 = var63.toLowerCase(var180);
               Intrinsics.checkNotNullExpressionValue(var205, "this as java.lang.String).toLowerCase(locale)");
               break label243;
            }
         }

         var205 = null;
      }

      String accept$iv = var205;
      ApiInfrastructureResponse var207;
      if (response$iv.isRedirect()) {
         var207 = new Redirection(response$iv.code(), response$iv.headers().toMultimap());
      } else if (ResponseExtensionsKt.isInformational(response$iv)) {
         var207 = new Informational(response$iv.message(), response$iv.code(), response$iv.headers().toMultimap());
      } else if (response$iv.isSuccessful()) {
         Success var208;
         ResponseBody body$iv$iv = response$iv.body();
         $i$f$forEachx = 0;
         Object var10002;
         if (body$iv$iv == null) {
            var10002 = null;
         } else if (Intrinsics.areEqual(Unit.class, File.class)) {
            File f$iv$iv = Files.createTempFile("tmp.com.bosch.ebike.diagnostic.communication.ga.client.invokerPackage", null).toFile();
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

         var208 = new Success(var10002, response$iv.code(), response$iv.headers().toMultimap());
         var207 = var208;
      } else if (ResponseExtensionsKt.isClientError(response$iv)) {
         ResponseBody var10003 = response$iv.body();
         var207 = new ClientError(response$iv.message(), var10003 != null ? var10003.string() : null, response$iv.code(), response$iv.headers().toMultimap());
      } else {
         ResponseBody var213 = response$iv.body();
         var207 = new ServerError(response$iv.message(), var213 != null ? var213.string() : null, response$iv.code(), response$iv.headers().toMultimap());
      }

      return var207;
   }

   @NotNull
   public final RequestConfig<MeasurementDTO> sendEventRequestConfig(
      @NotNull String contentType,
      @NotNull String accept,
      @NotNull String acceptEncoding,
      @NotNull String origin,
      @NotNull String referer,
      @NotNull MeasurementDTO body,
      @Nullable String apiSecret,
      @Nullable String measurementId
   ) {
      Intrinsics.checkNotNullParameter(contentType, "contentType");
      Intrinsics.checkNotNullParameter(accept, "accept");
      Intrinsics.checkNotNullParameter(acceptEncoding, "acceptEncoding");
      Intrinsics.checkNotNullParameter(origin, "origin");
      Intrinsics.checkNotNullParameter(referer, "referer");
      Intrinsics.checkNotNullParameter(body, "body");
      MeasurementDTO localVariableBody = body;
      Map localVariableHeaders = new LinkedHashMap();
      Map $this$sendEventRequestConfig_u24lambda_u2d0 = localVariableHeaders;
      int $i$a$$apply$GoogleAnalyticsApi$sendEventRequestConfig$localVariableQuery$1 = 0;
      if (apiSecret != null) {
         $this$sendEventRequestConfig_u24lambda_u2d0.put("api_secret", CollectionsKt.listOf(apiSecret.toString()));
      }

      if (measurementId != null) {
         $this$sendEventRequestConfig_u24lambda_u2d0.put("measurement_id", CollectionsKt.listOf(measurementId.toString()));
      }

      Map localVariableQuery = localVariableHeaders;
      localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Content-Type", "application/json");
      String var16 = contentType;
      String $this$sendEventRequestConfig_u24lambda_u2d1 = var16;
      int $i$a$$apply$GoogleAnalyticsApi$sendEventRequestConfig$1 = 0;
      localVariableHeaders.put("Content-Type", $this$sendEventRequestConfig_u24lambda_u2d1.toString());
      String var17 = accept;
      String $this$sendEventRequestConfig_u24lambda_u2d2 = var17;
      $i$a$$apply$GoogleAnalyticsApi$sendEventRequestConfig$1 = 0;
      localVariableHeaders.put("Accept", $this$sendEventRequestConfig_u24lambda_u2d2.toString());
      String var18 = acceptEncoding;
      String $this$sendEventRequestConfig_u24lambda_u2d3 = var18;
      $i$a$$apply$GoogleAnalyticsApi$sendEventRequestConfig$1 = 0;
      localVariableHeaders.put("Accept-Encoding", $this$sendEventRequestConfig_u24lambda_u2d3.toString());
      String var19 = origin;
      String $this$sendEventRequestConfig_u24lambda_u2d4 = var19;
      $i$a$$apply$GoogleAnalyticsApi$sendEventRequestConfig$1 = 0;
      localVariableHeaders.put("Origin", $this$sendEventRequestConfig_u24lambda_u2d4.toString());
      String var20 = referer;
      String $this$sendEventRequestConfig_u24lambda_u2d5 = var20;
      $i$a$$apply$GoogleAnalyticsApi$sendEventRequestConfig$1 = 0;
      localVariableHeaders.put("Referer", $this$sendEventRequestConfig_u24lambda_u2d5.toString());
      RequestMethod var21 = RequestMethod.POST;
      return new RequestConfig<>(var21, "/mp/collect", localVariableHeaders, localVariableQuery, localVariableBody);
   }

   public GoogleAnalyticsApi() {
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
            "Lcom/bosch/ebike/diagnostic/communication/ga/client/apiPackage/GoogleAnalyticsApi$Companion;",
            "",
            "()V",
            "defaultBasePath",
            "",
            "getDefaultBasePath$annotations",
            "getDefaultBasePath",
            "()Ljava/lang/String;",
            "defaultBasePath$delegate",
            "Lkotlin/Lazy;",
            "bdp-ga-client"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final String getDefaultBasePath() {
         Lazy var1 = GoogleAnalyticsApi.access$getDefaultBasePath$delegate$cp();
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
      public static final GoogleAnalyticsApi.Companion$defaultBasePath$2 INSTANCE = new GoogleAnalyticsApi.Companion$defaultBasePath$2();

      Companion$defaultBasePath$2() {
         super(0);
      }

      public final String invoke() {
         return System.getProperties()
            .getProperty("com.bosch.ebike.diagnostic.communication.ga.client.invokerPackage.baseUrl", "https://www.google-analytics.com");
      }
   }
}
