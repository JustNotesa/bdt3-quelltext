package com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.apiPackage;

import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.ApiClient;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.ApiInfrastructureResponse;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.ClientError;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.ClientException;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.Informational;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.Redirection;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.RequestConfig;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.RequestMethod;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.ResponseExtensionsKt;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.Serializer;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.ServerError;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.ServerException;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.Success;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.ExtendedServiceRecordResponse;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.ServiceRecordCreateBody;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.SingleServiceRecordResponse;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.UpdateBikeIdRequestBody;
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
   d1 = "\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 )2\u00020\u0001:\u0001)B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J \u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ&\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ(\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000f2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ \u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003J&\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\r2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003J(\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u000f2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003J \u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018J&\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\r2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018J(\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u000f2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018J(\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ.\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ0\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000f2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ(\u0010\u001f\u001a\u00020 2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\b\u0010!\u001a\u0004\u0018\u00010\u0003J.\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00060\r2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\b\u0010!\u001a\u0004\u0018\u00010\u0003J0\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0\u000f2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\b\u0010!\u001a\u0004\u0018\u00010\u0003J\u0018\u0010$\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00032\b\u0010%\u001a\u0004\u0018\u00010&J\u001e\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\r2\u0006\u0010\t\u001a\u00020\u00032\b\u0010%\u001a\u0004\u0018\u00010&J \u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000f2\u0006\u0010\t\u001a\u00020\u00032\b\u0010%\u001a\u0004\u0018\u00010&\u00a8\u0006*",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/apiPackage/DigitalServiceBookApi;",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/invokerPackage/infrastructure/ApiClient;",
         "basePath",
         "",
         "(Ljava/lang/String;)V",
         "serviceBooksBikeIdDelete",
         "",
         "bikeId",
         "Ljava/util/UUID;",
         "userAgent",
         "body",
         "",
         "serviceBooksBikeIdDeleteRequestConfig",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/invokerPackage/infrastructure/RequestConfig;",
         "serviceBooksBikeIdDeleteWithHttpInfo",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/invokerPackage/infrastructure/ApiInfrastructureResponse;",
         "serviceBooksBikeIdServiceRecordsGet",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ExtendedServiceRecordResponse;",
         "accept",
         "serviceBooksBikeIdServiceRecordsGetRequestConfig",
         "serviceBooksBikeIdServiceRecordsGetWithHttpInfo",
         "serviceBooksBikeIdServiceRecordsPost",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/SingleServiceRecordResponse;",
         "serviceRecordCreateBody",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceRecordCreateBody;",
         "serviceBooksBikeIdServiceRecordsPostRequestConfig",
         "serviceBooksBikeIdServiceRecordsPostWithHttpInfo",
         "serviceBooksBikeIdServiceRecordsServiceRecordIdDelete",
         "serviceRecordId",
         "serviceBooksBikeIdServiceRecordsServiceRecordIdDeleteRequestConfig",
         "serviceBooksBikeIdServiceRecordsServiceRecordIdDeleteWithHttpInfo",
         "serviceBooksBikeIdServiceRecordsServiceRecordIdGet",
         "Ljava/io/File;",
         "acceptLanguage",
         "serviceBooksBikeIdServiceRecordsServiceRecordIdGetRequestConfig",
         "serviceBooksBikeIdServiceRecordsServiceRecordIdGetWithHttpInfo",
         "serviceBooksUpdateBikeIdPost",
         "updateBikeIdRequestBody",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/UpdateBikeIdRequestBody;",
         "serviceBooksUpdateBikeIdPostRequestConfig",
         "serviceBooksUpdateBikeIdPostWithHttpInfo",
         "Companion",
         "bdp-obc-digital-service-book-client"
   }
)
public final class DigitalServiceBookApi extends ApiClient {
   @NotNull
   public static final DigitalServiceBookApi.Companion Companion = new DigitalServiceBookApi.Companion(null);
   @NotNull
   private static final Lazy<String> defaultBasePath$delegate = LazyKt.lazy(DigitalServiceBookApi.Companion$defaultBasePath$2.INSTANCE);

   public DigitalServiceBookApi(@NotNull String basePath) {
      super(basePath);
      Intrinsics.checkNotNullParameter(basePath, "basePath");
   }

   public DigitalServiceBookApi(String var1, int var2, DefaultConstructorMarker var3) {
      if ((var2 & 1) != 0) {
         var1 = Companion.getDefaultBasePath();
      }

      this(var1);
   }

   public final void serviceBooksBikeIdDelete(@NotNull UUID bikeId, @NotNull String userAgent, @Nullable Object body) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(bikeId, "bikeId");
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      ApiInfrastructureResponse localVarResponse = this.serviceBooksBikeIdDeleteWithHttpInfo(bikeId, userAgent, body);
      switch (DigitalServiceBookApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            return;
         case 2:
            throw new UnsupportedOperationException("Client does not support Informational responses.");
         case 3:
            throw new UnsupportedOperationException("Client does not support Redirection responses.");
         case 4:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.ClientError<*>"
            );
            ClientError localVarError = (ClientError)localVarResponse;
            ClientException var7;
            int var8 = localVarError.getStatusCode();
            String var9 = localVarError.getMessage();
            if (var9 == null) {
               var9 = "";
            }

            var7 = new ClientException("Client error : " + var8 + " " + var9, localVarError.getStatusCode(), localVarResponse);
            throw var7;
         case 5:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.ServerError<*>"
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
   public final ApiInfrastructureResponse<Unit> serviceBooksBikeIdDeleteWithHttpInfo(@NotNull UUID bikeId, @NotNull String userAgent, @Nullable Object body) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(bikeId, "bikeId");
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      RequestConfig localVariableConfig = this.serviceBooksBikeIdDeleteRequestConfig(bikeId, userAgent, body);
      ApiClient this_$iv = this;
      int $i$f$request = 0;
      HttpUrl var10000 = HttpUrl.Companion.parse(this_$iv.getBaseUrl());
      if (var10000 == null) {
         throw new IllegalStateException("baseUrl is invalid.");
      }

      HttpUrl httpUrl$iv = var10000;
      ApiClient.access$updateAuthParams(this_$iv, localVariableConfig);
      Builder var171 = httpUrl$iv.newBuilder();
      String var10001 = localVariableConfig.getPath();
      char[] headers$iv = new char[]{'/'};
      Builder var31 = var171.addPathSegments(StringsKt.trimStart(var10001, headers$iv));
      Builder $this$request_u24lambda_u2d10$iv = var31;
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

      HttpUrl url$iv = var31.build();
      CharSequence var32 = localVariableConfig.getHeaders().get("Content-Type");
      if (var32 == null || var32.length() == 0) {
         localVariableConfig.getHeaders().put("Content-Type", "application/json");
      }

      CharSequence var33 = localVariableConfig.getHeaders().get("Accept");
      if (var33 == null || var33.length() == 0) {
         localVariableConfig.getHeaders().put("Accept", "application/json");
      }

      Map headers$ivx = localVariableConfig.getHeaders();
      String var172 = (String)headers$ivx.get("Content-Type");
      if (var172 == null) {
         var172 = "";
      }

      if (Intrinsics.areEqual(var172, "")) {
         throw new IllegalStateException("Missing Content-Type header. This is required.");
      }

      String var173 = (String)headers$ivx.get("Accept");
      if (var173 == null) {
         var173 = "";
      }

      if (Intrinsics.areEqual(var173, "")) {
         throw new IllegalStateException("Missing Accept header. This is required.");
      }

      Object var174;
      Intrinsics.checkNotNull(var174, "null cannot be cast to non-null type kotlin.String");
      String var36 = KotlinBruecke.StringsKt_substringBefore$default(var174, ";", null, 2, null);
      Intrinsics.checkNotNullExpressionValue(var174, "getDefault()");
      Intrinsics.checkNotNullExpressionValue(var174, "this as java.lang.String).toLowerCase(locale)");
      String contentType$iv = (String)var174;

      headers$ivx.get("Content-Type");
      var36.toLowerCase(Locale.getDefault());
      okhttp3.Request.Builder var38 = switch (ApiClient.WhenMappings.$EnumSwitchMapping$0[localVariableConfig.getMethod().ordinal()]) {
         case 1 -> {
            okhttp3.Request.Builder var193 = new okhttp3.Request.Builder().url(url$iv);
            ApiClient var45 = this_$iv;
            Object var50 = localVariableConfig.getBody();
            okhttp3.Request.Builder var124 = var193;
            int $i$f$requestBody = 0;
            RequestBody var194;
            if (var50 instanceof File) {
               var194 = RequestBody.Companion.create((File)var50, MediaType.Companion.parse(contentType$iv));
            } else if (Intrinsics.areEqual(contentType$iv, "multipart/form-data")) {
               okhttp3.MultipartBody.Builder var67 = new okhttp3.MultipartBody.Builder().setType(MultipartBody.FORM);
               okhttp3.MultipartBody.Builder $this$requestBody_u24lambda_u2d1$iv$iv = var67;
               int $i$a$$apply$ApiClient$requestBody$1$iv$iv = 0;
               Intrinsics.checkNotNull(var50, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var50;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var131 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$1$1$iv$iv = 0;
                  String key$iv$iv = (String)var131.getKey();
                  Object value$iv$iv = var131.getValue();
                  if (value$iv$iv instanceof File) {
                     Headers.Companion var196 = Headers.Companion;
                     String[] var161 = new String[]{
                        "Content-Disposition", "form-data; name=\"" + key$iv$iv + "\"; filename=\"" + ((File)value$iv$iv).getName() + "\""
                     };
                     Headers partHeaders$iv$iv = var196.of(var161);
                     MediaType fileMediaType$iv$iv = MediaType.Companion.parse(ApiClient.access$guessContentTypeFromFile(var45, (File)value$iv$iv));
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(partHeaders$iv$iv, RequestBody.Companion.create((File)value$iv$iv, fileMediaType$iv$iv));
                  } else {
                     Headers.Companion var197 = Headers.Companion;
                     String[] var163 = new String[]{"Content-Disposition", "form-data; name=\"" + key$iv$iv + "\""};
                     Headers partHeaders$iv$iv = var197.of(var163);
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(
                        partHeaders$iv$iv, RequestBody.Companion.create(ApiClient.access$parameterToString(var45, value$iv$iv), null)
                     );
                  }
               }

               var194 = var67.build();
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
               var10001 = _MoshiKotlinExtensionsKt.<Object>adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(Object.class)).toJson(var50);
               Intrinsics.checkNotNullExpressionValue(var10001, "moshi.adapter<T>(kotlin.\u2026eOf<T>()).toJson(content)");
               var194 = var195.create(var10001, MediaType.Companion.parse(contentType$iv));
            } else {
               okhttp3.FormBody.Builder var66 = new okhttp3.FormBody.Builder();
               okhttp3.FormBody.Builder $this$requestBody_u24lambda_u2d3$iv$iv = var66;
               int $i$a$$apply$ApiClient$requestBody$2$iv$iv = 0;
               Intrinsics.checkNotNull(var50, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var50;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var130 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$2$1$iv$iv = 0;
                  String key$iv$iv = (String)var130.getKey();
                  Object value$iv$iv = var130.getValue();
                  $this$requestBody_u24lambda_u2d3$iv$iv.add(key$iv$iv, ApiClient.access$parameterToString(var45, value$iv$iv));
               }

               var194 = var66.build();
            }

            yield var124.delete(var194);
         }
         case 2 -> new okhttp3.Request.Builder().url(url$iv);
         case 3 -> new okhttp3.Request.Builder().url(url$iv).head();
         case 4 -> {
            okhttp3.Request.Builder var188 = new okhttp3.Request.Builder().url(url$iv);
            ApiClient var44 = this_$iv;
            Object var49 = localVariableConfig.getBody();
            okhttp3.Request.Builder var123 = var188;
            int $i$f$requestBody = 0;
            RequestBody var189;
            if (var49 instanceof File) {
               var189 = RequestBody.Companion.create((File)var49, MediaType.Companion.parse(contentType$iv));
            } else if (Intrinsics.areEqual(contentType$iv, "multipart/form-data")) {
               okhttp3.MultipartBody.Builder var65 = new okhttp3.MultipartBody.Builder().setType(MultipartBody.FORM);
               okhttp3.MultipartBody.Builder $this$requestBody_u24lambda_u2d1$iv$iv = var65;
               int $i$a$$apply$ApiClient$requestBody$1$iv$iv = 0;
               Intrinsics.checkNotNull(var49, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var49;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var129 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$1$1$iv$iv = 0;
                  String key$iv$iv = (String)var129.getKey();
                  Object value$iv$iv = var129.getValue();
                  if (value$iv$iv instanceof File) {
                     Headers.Companion var191 = Headers.Companion;
                     String[] var158 = new String[]{
                        "Content-Disposition", "form-data; name=\"" + key$iv$iv + "\"; filename=\"" + ((File)value$iv$iv).getName() + "\""
                     };
                     Headers partHeaders$iv$iv = var191.of(var158);
                     MediaType fileMediaType$iv$iv = MediaType.Companion.parse(ApiClient.access$guessContentTypeFromFile(var44, (File)value$iv$iv));
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(partHeaders$iv$iv, RequestBody.Companion.create((File)value$iv$iv, fileMediaType$iv$iv));
                  } else {
                     Headers.Companion var192 = Headers.Companion;
                     String[] var160 = new String[]{"Content-Disposition", "form-data; name=\"" + key$iv$iv + "\""};
                     Headers partHeaders$iv$iv = var192.of(var160);
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(
                        partHeaders$iv$iv, RequestBody.Companion.create(ApiClient.access$parameterToString(var44, value$iv$iv), null)
                     );
                  }
               }

               var189 = var65.build();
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
               var10001 = _MoshiKotlinExtensionsKt.<Object>adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(Object.class)).toJson(var49);
               Intrinsics.checkNotNullExpressionValue(var10001, "moshi.adapter<T>(kotlin.\u2026eOf<T>()).toJson(content)");
               var189 = var190.create(var10001, MediaType.Companion.parse(contentType$iv));
            } else {
               okhttp3.FormBody.Builder var64 = new okhttp3.FormBody.Builder();
               okhttp3.FormBody.Builder $this$requestBody_u24lambda_u2d3$iv$iv = var64;
               int $i$a$$apply$ApiClient$requestBody$2$iv$iv = 0;
               Intrinsics.checkNotNull(var49, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var49;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var128 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$2$1$iv$iv = 0;
                  String key$iv$iv = (String)var128.getKey();
                  Object value$iv$iv = var128.getValue();
                  $this$requestBody_u24lambda_u2d3$iv$iv.add(key$iv$iv, ApiClient.access$parameterToString(var44, value$iv$iv));
               }

               var189 = var64.build();
            }

            yield var123.patch(var189);
         }
         case 5 -> {
            okhttp3.Request.Builder var183 = new okhttp3.Request.Builder().url(url$iv);
            ApiClient var43 = this_$iv;
            Object var48 = localVariableConfig.getBody();
            okhttp3.Request.Builder var122 = var183;
            int $i$f$requestBody = 0;
            RequestBody var184;
            if (var48 instanceof File) {
               var184 = RequestBody.Companion.create((File)var48, MediaType.Companion.parse(contentType$iv));
            } else if (Intrinsics.areEqual(contentType$iv, "multipart/form-data")) {
               okhttp3.MultipartBody.Builder var63 = new okhttp3.MultipartBody.Builder().setType(MultipartBody.FORM);
               okhttp3.MultipartBody.Builder $this$requestBody_u24lambda_u2d1$iv$iv = var63;
               int $i$a$$apply$ApiClient$requestBody$1$iv$iv = 0;
               Intrinsics.checkNotNull(var48, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var48;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var127 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$1$1$iv$iv = 0;
                  String key$iv$iv = (String)var127.getKey();
                  Object value$iv$iv = var127.getValue();
                  if (value$iv$iv instanceof File) {
                     Headers.Companion var186 = Headers.Companion;
                     String[] var155 = new String[]{
                        "Content-Disposition", "form-data; name=\"" + key$iv$iv + "\"; filename=\"" + ((File)value$iv$iv).getName() + "\""
                     };
                     Headers partHeaders$iv$iv = var186.of(var155);
                     MediaType fileMediaType$iv$iv = MediaType.Companion.parse(ApiClient.access$guessContentTypeFromFile(var43, (File)value$iv$iv));
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(partHeaders$iv$iv, RequestBody.Companion.create((File)value$iv$iv, fileMediaType$iv$iv));
                  } else {
                     Headers.Companion var187 = Headers.Companion;
                     String[] var157 = new String[]{"Content-Disposition", "form-data; name=\"" + key$iv$iv + "\""};
                     Headers partHeaders$iv$iv = var187.of(var157);
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(
                        partHeaders$iv$iv, RequestBody.Companion.create(ApiClient.access$parameterToString(var43, value$iv$iv), null)
                     );
                  }
               }

               var184 = var63.build();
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
               var10001 = _MoshiKotlinExtensionsKt.<Object>adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(Object.class)).toJson(var48);
               Intrinsics.checkNotNullExpressionValue(var10001, "moshi.adapter<T>(kotlin.\u2026eOf<T>()).toJson(content)");
               var184 = var185.create(var10001, MediaType.Companion.parse(contentType$iv));
            } else {
               okhttp3.FormBody.Builder var62 = new okhttp3.FormBody.Builder();
               okhttp3.FormBody.Builder $this$requestBody_u24lambda_u2d3$iv$iv = var62;
               int $i$a$$apply$ApiClient$requestBody$2$iv$iv = 0;
               Intrinsics.checkNotNull(var48, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var48;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var126 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$2$1$iv$iv = 0;
                  String key$iv$iv = (String)var126.getKey();
                  Object value$iv$iv = var126.getValue();
                  $this$requestBody_u24lambda_u2d3$iv$iv.add(key$iv$iv, ApiClient.access$parameterToString(var43, value$iv$iv));
               }

               var184 = var62.build();
            }

            yield var122.put(var184);
         }
         case 6 -> {
            okhttp3.Request.Builder var178 = new okhttp3.Request.Builder().url(url$iv);
            ApiClient var42 = this_$iv;
            Object var47 = localVariableConfig.getBody();
            okhttp3.Request.Builder var24 = var178;
            int $i$f$requestBody = 0;
            RequestBody var179;
            if (var47 instanceof File) {
               var179 = RequestBody.Companion.create((File)var47, MediaType.Companion.parse(contentType$iv));
            } else if (Intrinsics.areEqual(contentType$iv, "multipart/form-data")) {
               okhttp3.MultipartBody.Builder var61 = new okhttp3.MultipartBody.Builder().setType(MultipartBody.FORM);
               okhttp3.MultipartBody.Builder $this$requestBody_u24lambda_u2d1$iv$iv = var61;
               int $i$a$$apply$ApiClient$requestBody$1$iv$iv = 0;
               Intrinsics.checkNotNull(var47, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var47;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var125 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$1$1$iv$iv = 0;
                  String key$iv$iv = (String)var125.getKey();
                  Object value$iv$iv = var125.getValue();
                  if (value$iv$iv instanceof File) {
                     Headers.Companion var181 = Headers.Companion;
                     String[] fileMediaType$iv$iv = new String[]{
                        "Content-Disposition", "form-data; name=\"" + key$iv$iv + "\"; filename=\"" + ((File)value$iv$iv).getName() + "\""
                     };
                     Headers partHeaders$iv$iv = var181.of(fileMediaType$iv$iv);
                     MediaType fileMediaType$iv$iv = MediaType.Companion.parse(ApiClient.access$guessContentTypeFromFile(var42, (File)value$iv$iv));
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(partHeaders$iv$iv, RequestBody.Companion.create((File)value$iv$iv, fileMediaType$iv$iv));
                  } else {
                     Headers.Companion var182 = Headers.Companion;
                     String[] var154 = new String[]{"Content-Disposition", "form-data; name=\"" + key$iv$iv + "\""};
                     Headers partHeaders$iv$iv = var182.of(var154);
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(
                        partHeaders$iv$iv, RequestBody.Companion.create(ApiClient.access$parameterToString(var42, value$iv$iv), null)
                     );
                  }
               }

               var179 = var61.build();
            } else if (!Intrinsics.areEqual(contentType$iv, "application/x-www-form-urlencoded")) {
               if (!Intrinsics.areEqual(contentType$iv, "application/json")
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api+json", false, 2, null)
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api.v2+json", false, 2, null)) {
                  if (Intrinsics.areEqual(contentType$iv, "application/xml")) {
                     throw new UnsupportedOperationException("xml not currently supported.");
                  }

                  throw new UnsupportedOperationException("requestBody currently only supports JSON body and File body.");
               }

               RequestBody.Companion var180 = RequestBody.Companion;
               var10001 = _MoshiKotlinExtensionsKt.<Object>adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(Object.class)).toJson(var47);
               Intrinsics.checkNotNullExpressionValue(var10001, "moshi.adapter<T>(kotlin.\u2026eOf<T>()).toJson(content)");
               var179 = var180.create(var10001, MediaType.Companion.parse(contentType$iv));
            } else {
               okhttp3.FormBody.Builder var60 = new okhttp3.FormBody.Builder();
               okhttp3.FormBody.Builder $this$requestBody_u24lambda_u2d3$iv$iv = var60;
               int $i$a$$apply$ApiClient$requestBody$2$iv$iv = 0;
               Intrinsics.checkNotNull(var47, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var47;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var25 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$2$1$iv$iv = 0;
                  String key$iv$iv = (String)var25.getKey();
                  Object value$iv$iv = var25.getValue();
                  $this$requestBody_u24lambda_u2d3$iv$iv.add(key$iv$iv, ApiClient.access$parameterToString(var42, value$iv$iv));
               }

               var179 = var60.build();
            }

            yield var24.post(var179);
         }
         case 7 -> new okhttp3.Request.Builder().url(url$iv).method("OPTIONS", null);
         default -> throw new NoWhenBranchMatchedException();
      };
      okhttp3.Request.Builder $this$request_u24lambda_u2d12$iv = var38;
      int $i$a$$apply$ApiClient$request$request$1$iv = 0;
      Map $this$forEach$iv$ivx = headers$ivx;
      int $i$f$forEachx = 0;

      for (Entry element$iv$iv : $this$forEach$iv$ivx.entrySet()) {
         Entry header$iv = element$iv$iv;
         int $i$a$$forEach$ApiClient$request$request$1$1$iv = 0;
         $this$request_u24lambda_u2d12$iv.addHeader((String)header$iv.getKey(), (String)header$iv.getValue());
      }

      label243: {
         Request request$iv = var38.build();
         response$iv = ApiClient.Companion.getClient().newCall(request$iv).execute();
         var174 = KotlinBruecke.Response_header$default(response$iv, "Content-Type", null, 2, null);
         if (var174 != null) {
            var174 = KotlinBruecke.StringsKt_substringBefore$default(var174, ";", null, 2, null);
            if (var174 != null) {
               String var58 = var174;
               Locale var201 = Locale.getDefault();
               Intrinsics.checkNotNullExpressionValue(var201, "getDefault()");
               var200 = var58.toLowerCase(var201);
               Intrinsics.checkNotNullExpressionValue(var200, "this as java.lang.String).toLowerCase(locale)");
               break label243;
            }
         }

         var200 = null;
      }

      String accept$iv = var200;
      ApiInfrastructureResponse var202;
      if (response$iv.isRedirect()) {
         var202 = new Redirection(response$iv.code(), response$iv.headers().toMultimap());
      } else if (ResponseExtensionsKt.isInformational(response$iv)) {
         var202 = new Informational(response$iv.message(), response$iv.code(), response$iv.headers().toMultimap());
      } else if (response$iv.isSuccessful()) {
         Success var203;
         ResponseBody body$iv$iv = response$iv.body();
         $i$f$forEachx = 0;
         Object var10002;
         if (body$iv$iv == null) {
            var10002 = null;
         } else if (Intrinsics.areEqual(Unit.class, File.class)) {
            File f$iv$iv = Files.createTempFile("tmp.com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage", null).toFile();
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

         var203 = new Success(var10002, response$iv.code(), response$iv.headers().toMultimap());
         var202 = var203;
      } else if (ResponseExtensionsKt.isClientError(response$iv)) {
         ResponseBody var10003 = response$iv.body();
         var202 = new ClientError(response$iv.message(), var10003 != null ? var10003.string() : null, response$iv.code(), response$iv.headers().toMultimap());
      } else {
         ResponseBody var208 = response$iv.body();
         var202 = new ServerError(response$iv.message(), var208 != null ? var208.string() : null, response$iv.code(), response$iv.headers().toMultimap());
      }

      return var202;
   }

   @NotNull
   public final RequestConfig<Object> serviceBooksBikeIdDeleteRequestConfig(@NotNull UUID bikeId, @NotNull String userAgent, @Nullable Object body) {
      Intrinsics.checkNotNullParameter(bikeId, "bikeId");
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Object localVariableBody = body;
      Map localVariableQuery = new LinkedHashMap();
      Map localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Content-Type", "application/vnd.api+json");
      String var7 = userAgent;
      String $this$serviceBooksBikeIdDeleteRequestConfig_u24lambda_u2d0 = var7;
      int $i$a$$apply$DigitalServiceBookApi$serviceBooksBikeIdDeleteRequestConfig$1 = 0;
      localVariableHeaders.put("User-Agent", $this$serviceBooksBikeIdDeleteRequestConfig_u24lambda_u2d0.toString());
      RequestMethod var10 = RequestMethod.DELETE;
      $this$serviceBooksBikeIdDeleteRequestConfig_u24lambda_u2d0 = KotlinBruecke.StringsKt_replace$default(
         "/service-books/{bikeId}", "{bikeId}", String.valueOf(bikeId), false, 4, null
      );
      return new RequestConfig<>(var10, $this$serviceBooksBikeIdDeleteRequestConfig_u24lambda_u2d0, localVariableHeaders, localVariableQuery, localVariableBody);
   }

   @NotNull
   public final ExtendedServiceRecordResponse serviceBooksBikeIdServiceRecordsGet(@NotNull UUID bikeId, @NotNull String userAgent, @Nullable String accept) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(bikeId, "bikeId");
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      ApiInfrastructureResponse localVarResponse = this.serviceBooksBikeIdServiceRecordsGetWithHttpInfo(bikeId, userAgent, accept);
      switch (DigitalServiceBookApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.Success<*>"
            );
            Object var8 = ((Success)localVarResponse).getData();
            Intrinsics.checkNotNull(
               var8,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.ExtendedServiceRecordResponse"
            );
            return (ExtendedServiceRecordResponse)var8;
         case 2:
            throw new UnsupportedOperationException("Client does not support Informational responses.");
         case 3:
            throw new UnsupportedOperationException("Client does not support Redirection responses.");
         case 4:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.ClientError<*>"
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
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.ServerError<*>"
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
   public final ApiInfrastructureResponse<ExtendedServiceRecordResponse> serviceBooksBikeIdServiceRecordsGetWithHttpInfo(
      @NotNull UUID bikeId, @NotNull String userAgent, @Nullable String accept
   ) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(bikeId, "bikeId");
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      RequestConfig localVariableConfig = this.serviceBooksBikeIdServiceRecordsGetRequestConfig(bikeId, userAgent, accept);
      ApiClient this_$iv = this;
      int $i$f$request = 0;
      HttpUrl var10000 = HttpUrl.Companion.parse(this_$iv.getBaseUrl());
      if (var10000 == null) {
         throw new IllegalStateException("baseUrl is invalid.");
      }

      HttpUrl httpUrl$iv = var10000;
      ApiClient.access$updateAuthParams(this_$iv, localVariableConfig);
      Builder var171 = httpUrl$iv.newBuilder();
      String var10001 = localVariableConfig.getPath();
      char[] headers$iv = new char[]{'/'};
      Builder var31 = var171.addPathSegments(StringsKt.trimStart(var10001, headers$iv));
      Builder $this$request_u24lambda_u2d10$iv = var31;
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

      HttpUrl url$iv = var31.build();
      CharSequence var32 = localVariableConfig.getHeaders().get("Content-Type");
      if (var32 == null || var32.length() == 0) {
         localVariableConfig.getHeaders().put("Content-Type", "application/json");
      }

      CharSequence var33 = localVariableConfig.getHeaders().get("Accept");
      if (var33 == null || var33.length() == 0) {
         localVariableConfig.getHeaders().put("Accept", "application/json");
      }

      Map headers$ivx = localVariableConfig.getHeaders();
      String var172 = (String)headers$ivx.get("Content-Type");
      if (var172 == null) {
         var172 = "";
      }

      if (Intrinsics.areEqual(var172, "")) {
         throw new IllegalStateException("Missing Content-Type header. This is required.");
      }

      String var173 = (String)headers$ivx.get("Accept");
      if (var173 == null) {
         var173 = "";
      }

      if (Intrinsics.areEqual(var173, "")) {
         throw new IllegalStateException("Missing Accept header. This is required.");
      }

      Object var174;
      Intrinsics.checkNotNull(var174, "null cannot be cast to non-null type kotlin.String");
      String var36 = KotlinBruecke.StringsKt_substringBefore$default(var174, ";", null, 2, null);
      Intrinsics.checkNotNullExpressionValue(var174, "getDefault()");
      Intrinsics.checkNotNullExpressionValue(var174, "this as java.lang.String).toLowerCase(locale)");
      String contentType$iv = (String)var174;

      headers$ivx.get("Content-Type");
      var36.toLowerCase(Locale.getDefault());
      okhttp3.Request.Builder var38 = switch (ApiClient.WhenMappings.$EnumSwitchMapping$0[localVariableConfig.getMethod().ordinal()]) {
         case 1 -> {
            okhttp3.Request.Builder var193 = new okhttp3.Request.Builder().url(url$iv);
            ApiClient var45 = this_$iv;
            Object var50 = localVariableConfig.getBody();
            okhttp3.Request.Builder var124 = var193;
            int $i$f$requestBody = 0;
            RequestBody var194;
            if (var50 instanceof File) {
               var194 = RequestBody.Companion.create((File)var50, MediaType.Companion.parse(contentType$iv));
            } else if (Intrinsics.areEqual(contentType$iv, "multipart/form-data")) {
               okhttp3.MultipartBody.Builder var67 = new okhttp3.MultipartBody.Builder().setType(MultipartBody.FORM);
               okhttp3.MultipartBody.Builder $this$requestBody_u24lambda_u2d1$iv$iv = var67;
               int $i$a$$apply$ApiClient$requestBody$1$iv$iv = 0;
               Intrinsics.checkNotNull(var50, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var50;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var131 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$1$1$iv$iv = 0;
                  String key$iv$iv = (String)var131.getKey();
                  Object value$iv$iv = var131.getValue();
                  if (value$iv$iv instanceof File) {
                     Headers.Companion var196 = Headers.Companion;
                     String[] var161 = new String[]{
                        "Content-Disposition", "form-data; name=\"" + key$iv$iv + "\"; filename=\"" + ((File)value$iv$iv).getName() + "\""
                     };
                     Headers partHeaders$iv$iv = var196.of(var161);
                     MediaType fileMediaType$iv$iv = MediaType.Companion.parse(ApiClient.access$guessContentTypeFromFile(var45, (File)value$iv$iv));
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(partHeaders$iv$iv, RequestBody.Companion.create((File)value$iv$iv, fileMediaType$iv$iv));
                  } else {
                     Headers.Companion var197 = Headers.Companion;
                     String[] var163 = new String[]{"Content-Disposition", "form-data; name=\"" + key$iv$iv + "\""};
                     Headers partHeaders$iv$iv = var197.of(var163);
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(
                        partHeaders$iv$iv, RequestBody.Companion.create(ApiClient.access$parameterToString(var45, value$iv$iv), null)
                     );
                  }
               }

               var194 = var67.build();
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
               var10001 = _MoshiKotlinExtensionsKt.<Object>adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(Unit.class)).toJson(var50);
               Intrinsics.checkNotNullExpressionValue(var10001, "moshi.adapter<T>(kotlin.\u2026eOf<T>()).toJson(content)");
               var194 = var195.create(var10001, MediaType.Companion.parse(contentType$iv));
            } else {
               okhttp3.FormBody.Builder var66 = new okhttp3.FormBody.Builder();
               okhttp3.FormBody.Builder $this$requestBody_u24lambda_u2d3$iv$iv = var66;
               int $i$a$$apply$ApiClient$requestBody$2$iv$iv = 0;
               Intrinsics.checkNotNull(var50, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var50;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var130 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$2$1$iv$iv = 0;
                  String key$iv$iv = (String)var130.getKey();
                  Object value$iv$iv = var130.getValue();
                  $this$requestBody_u24lambda_u2d3$iv$iv.add(key$iv$iv, ApiClient.access$parameterToString(var45, value$iv$iv));
               }

               var194 = var66.build();
            }

            yield var124.delete(var194);
         }
         case 2 -> new okhttp3.Request.Builder().url(url$iv);
         case 3 -> new okhttp3.Request.Builder().url(url$iv).head();
         case 4 -> {
            okhttp3.Request.Builder var188 = new okhttp3.Request.Builder().url(url$iv);
            ApiClient var44 = this_$iv;
            Object var49 = localVariableConfig.getBody();
            okhttp3.Request.Builder var123 = var188;
            int $i$f$requestBody = 0;
            RequestBody var189;
            if (var49 instanceof File) {
               var189 = RequestBody.Companion.create((File)var49, MediaType.Companion.parse(contentType$iv));
            } else if (Intrinsics.areEqual(contentType$iv, "multipart/form-data")) {
               okhttp3.MultipartBody.Builder var65 = new okhttp3.MultipartBody.Builder().setType(MultipartBody.FORM);
               okhttp3.MultipartBody.Builder $this$requestBody_u24lambda_u2d1$iv$iv = var65;
               int $i$a$$apply$ApiClient$requestBody$1$iv$iv = 0;
               Intrinsics.checkNotNull(var49, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var49;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var129 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$1$1$iv$iv = 0;
                  String key$iv$iv = (String)var129.getKey();
                  Object value$iv$iv = var129.getValue();
                  if (value$iv$iv instanceof File) {
                     Headers.Companion var191 = Headers.Companion;
                     String[] var158 = new String[]{
                        "Content-Disposition", "form-data; name=\"" + key$iv$iv + "\"; filename=\"" + ((File)value$iv$iv).getName() + "\""
                     };
                     Headers partHeaders$iv$iv = var191.of(var158);
                     MediaType fileMediaType$iv$iv = MediaType.Companion.parse(ApiClient.access$guessContentTypeFromFile(var44, (File)value$iv$iv));
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(partHeaders$iv$iv, RequestBody.Companion.create((File)value$iv$iv, fileMediaType$iv$iv));
                  } else {
                     Headers.Companion var192 = Headers.Companion;
                     String[] var160 = new String[]{"Content-Disposition", "form-data; name=\"" + key$iv$iv + "\""};
                     Headers partHeaders$iv$iv = var192.of(var160);
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(
                        partHeaders$iv$iv, RequestBody.Companion.create(ApiClient.access$parameterToString(var44, value$iv$iv), null)
                     );
                  }
               }

               var189 = var65.build();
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
               var10001 = _MoshiKotlinExtensionsKt.<Object>adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(Unit.class)).toJson(var49);
               Intrinsics.checkNotNullExpressionValue(var10001, "moshi.adapter<T>(kotlin.\u2026eOf<T>()).toJson(content)");
               var189 = var190.create(var10001, MediaType.Companion.parse(contentType$iv));
            } else {
               okhttp3.FormBody.Builder var64 = new okhttp3.FormBody.Builder();
               okhttp3.FormBody.Builder $this$requestBody_u24lambda_u2d3$iv$iv = var64;
               int $i$a$$apply$ApiClient$requestBody$2$iv$iv = 0;
               Intrinsics.checkNotNull(var49, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var49;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var128 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$2$1$iv$iv = 0;
                  String key$iv$iv = (String)var128.getKey();
                  Object value$iv$iv = var128.getValue();
                  $this$requestBody_u24lambda_u2d3$iv$iv.add(key$iv$iv, ApiClient.access$parameterToString(var44, value$iv$iv));
               }

               var189 = var64.build();
            }

            yield var123.patch(var189);
         }
         case 5 -> {
            okhttp3.Request.Builder var183 = new okhttp3.Request.Builder().url(url$iv);
            ApiClient var43 = this_$iv;
            Object var48 = localVariableConfig.getBody();
            okhttp3.Request.Builder var122 = var183;
            int $i$f$requestBody = 0;
            RequestBody var184;
            if (var48 instanceof File) {
               var184 = RequestBody.Companion.create((File)var48, MediaType.Companion.parse(contentType$iv));
            } else if (Intrinsics.areEqual(contentType$iv, "multipart/form-data")) {
               okhttp3.MultipartBody.Builder var63 = new okhttp3.MultipartBody.Builder().setType(MultipartBody.FORM);
               okhttp3.MultipartBody.Builder $this$requestBody_u24lambda_u2d1$iv$iv = var63;
               int $i$a$$apply$ApiClient$requestBody$1$iv$iv = 0;
               Intrinsics.checkNotNull(var48, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var48;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var127 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$1$1$iv$iv = 0;
                  String key$iv$iv = (String)var127.getKey();
                  Object value$iv$iv = var127.getValue();
                  if (value$iv$iv instanceof File) {
                     Headers.Companion var186 = Headers.Companion;
                     String[] var155 = new String[]{
                        "Content-Disposition", "form-data; name=\"" + key$iv$iv + "\"; filename=\"" + ((File)value$iv$iv).getName() + "\""
                     };
                     Headers partHeaders$iv$iv = var186.of(var155);
                     MediaType fileMediaType$iv$iv = MediaType.Companion.parse(ApiClient.access$guessContentTypeFromFile(var43, (File)value$iv$iv));
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(partHeaders$iv$iv, RequestBody.Companion.create((File)value$iv$iv, fileMediaType$iv$iv));
                  } else {
                     Headers.Companion var187 = Headers.Companion;
                     String[] var157 = new String[]{"Content-Disposition", "form-data; name=\"" + key$iv$iv + "\""};
                     Headers partHeaders$iv$iv = var187.of(var157);
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(
                        partHeaders$iv$iv, RequestBody.Companion.create(ApiClient.access$parameterToString(var43, value$iv$iv), null)
                     );
                  }
               }

               var184 = var63.build();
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
               var10001 = _MoshiKotlinExtensionsKt.<Object>adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(Unit.class)).toJson(var48);
               Intrinsics.checkNotNullExpressionValue(var10001, "moshi.adapter<T>(kotlin.\u2026eOf<T>()).toJson(content)");
               var184 = var185.create(var10001, MediaType.Companion.parse(contentType$iv));
            } else {
               okhttp3.FormBody.Builder var62 = new okhttp3.FormBody.Builder();
               okhttp3.FormBody.Builder $this$requestBody_u24lambda_u2d3$iv$iv = var62;
               int $i$a$$apply$ApiClient$requestBody$2$iv$iv = 0;
               Intrinsics.checkNotNull(var48, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var48;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var126 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$2$1$iv$iv = 0;
                  String key$iv$iv = (String)var126.getKey();
                  Object value$iv$iv = var126.getValue();
                  $this$requestBody_u24lambda_u2d3$iv$iv.add(key$iv$iv, ApiClient.access$parameterToString(var43, value$iv$iv));
               }

               var184 = var62.build();
            }

            yield var122.put(var184);
         }
         case 6 -> {
            okhttp3.Request.Builder var178 = new okhttp3.Request.Builder().url(url$iv);
            ApiClient var42 = this_$iv;
            Object var47 = localVariableConfig.getBody();
            okhttp3.Request.Builder var24 = var178;
            int $i$f$requestBody = 0;
            RequestBody var179;
            if (var47 instanceof File) {
               var179 = RequestBody.Companion.create((File)var47, MediaType.Companion.parse(contentType$iv));
            } else if (Intrinsics.areEqual(contentType$iv, "multipart/form-data")) {
               okhttp3.MultipartBody.Builder var61 = new okhttp3.MultipartBody.Builder().setType(MultipartBody.FORM);
               okhttp3.MultipartBody.Builder $this$requestBody_u24lambda_u2d1$iv$iv = var61;
               int $i$a$$apply$ApiClient$requestBody$1$iv$iv = 0;
               Intrinsics.checkNotNull(var47, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var47;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var125 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$1$1$iv$iv = 0;
                  String key$iv$iv = (String)var125.getKey();
                  Object value$iv$iv = var125.getValue();
                  if (value$iv$iv instanceof File) {
                     Headers.Companion var181 = Headers.Companion;
                     String[] fileMediaType$iv$iv = new String[]{
                        "Content-Disposition", "form-data; name=\"" + key$iv$iv + "\"; filename=\"" + ((File)value$iv$iv).getName() + "\""
                     };
                     Headers partHeaders$iv$iv = var181.of(fileMediaType$iv$iv);
                     MediaType fileMediaType$iv$iv = MediaType.Companion.parse(ApiClient.access$guessContentTypeFromFile(var42, (File)value$iv$iv));
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(partHeaders$iv$iv, RequestBody.Companion.create((File)value$iv$iv, fileMediaType$iv$iv));
                  } else {
                     Headers.Companion var182 = Headers.Companion;
                     String[] var154 = new String[]{"Content-Disposition", "form-data; name=\"" + key$iv$iv + "\""};
                     Headers partHeaders$iv$iv = var182.of(var154);
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(
                        partHeaders$iv$iv, RequestBody.Companion.create(ApiClient.access$parameterToString(var42, value$iv$iv), null)
                     );
                  }
               }

               var179 = var61.build();
            } else if (!Intrinsics.areEqual(contentType$iv, "application/x-www-form-urlencoded")) {
               if (!Intrinsics.areEqual(contentType$iv, "application/json")
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api+json", false, 2, null)
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api.v2+json", false, 2, null)) {
                  if (Intrinsics.areEqual(contentType$iv, "application/xml")) {
                     throw new UnsupportedOperationException("xml not currently supported.");
                  }

                  throw new UnsupportedOperationException("requestBody currently only supports JSON body and File body.");
               }

               RequestBody.Companion var180 = RequestBody.Companion;
               var10001 = _MoshiKotlinExtensionsKt.<Object>adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(Unit.class)).toJson(var47);
               Intrinsics.checkNotNullExpressionValue(var10001, "moshi.adapter<T>(kotlin.\u2026eOf<T>()).toJson(content)");
               var179 = var180.create(var10001, MediaType.Companion.parse(contentType$iv));
            } else {
               okhttp3.FormBody.Builder var60 = new okhttp3.FormBody.Builder();
               okhttp3.FormBody.Builder $this$requestBody_u24lambda_u2d3$iv$iv = var60;
               int $i$a$$apply$ApiClient$requestBody$2$iv$iv = 0;
               Intrinsics.checkNotNull(var47, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var47;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var25 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$2$1$iv$iv = 0;
                  String key$iv$iv = (String)var25.getKey();
                  Object value$iv$iv = var25.getValue();
                  $this$requestBody_u24lambda_u2d3$iv$iv.add(key$iv$iv, ApiClient.access$parameterToString(var42, value$iv$iv));
               }

               var179 = var60.build();
            }

            yield var24.post(var179);
         }
         case 7 -> new okhttp3.Request.Builder().url(url$iv).method("OPTIONS", null);
         default -> throw new NoWhenBranchMatchedException();
      };
      okhttp3.Request.Builder $this$request_u24lambda_u2d12$iv = var38;
      int $i$a$$apply$ApiClient$request$request$1$iv = 0;
      Map $this$forEach$iv$ivx = headers$ivx;
      int $i$f$forEachx = 0;

      for (Entry element$iv$iv : $this$forEach$iv$ivx.entrySet()) {
         Entry header$iv = element$iv$iv;
         int $i$a$$forEach$ApiClient$request$request$1$1$iv = 0;
         $this$request_u24lambda_u2d12$iv.addHeader((String)header$iv.getKey(), (String)header$iv.getValue());
      }

      label243: {
         Request request$iv = var38.build();
         response$iv = ApiClient.Companion.getClient().newCall(request$iv).execute();
         var174 = KotlinBruecke.Response_header$default(response$iv, "Content-Type", null, 2, null);
         if (var174 != null) {
            var174 = KotlinBruecke.StringsKt_substringBefore$default(var174, ";", null, 2, null);
            if (var174 != null) {
               String var58 = var174;
               Locale var201 = Locale.getDefault();
               Intrinsics.checkNotNullExpressionValue(var201, "getDefault()");
               var200 = var58.toLowerCase(var201);
               Intrinsics.checkNotNullExpressionValue(var200, "this as java.lang.String).toLowerCase(locale)");
               break label243;
            }
         }

         var200 = null;
      }

      String accept$iv = var200;
      ApiInfrastructureResponse var202;
      if (response$iv.isRedirect()) {
         var202 = new Redirection(response$iv.code(), response$iv.headers().toMultimap());
      } else if (ResponseExtensionsKt.isInformational(response$iv)) {
         var202 = new Informational(response$iv.message(), response$iv.code(), response$iv.headers().toMultimap());
      } else if (response$iv.isSuccessful()) {
         Success var203;
         ResponseBody body$iv$iv = response$iv.body();
         $i$f$forEachx = 0;
         Object var10002;
         if (body$iv$iv == null) {
            var10002 = null;
         } else if (Intrinsics.areEqual(ExtendedServiceRecordResponse.class, File.class)) {
            File f$iv$iv = Files.createTempFile("tmp.com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage", null).toFile();
            f$iv$iv.deleteOnExit();
            body$iv$iv.byteStream().transferTo(Files.newOutputStream(f$iv$iv.toPath()));
            var10002 = (ExtendedServiceRecordResponse)f$iv$iv;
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

               var10002 = _MoshiKotlinExtensionsKt.adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(ExtendedServiceRecordResponse.class))
                  .fromJson(bodyContent$iv$iv);
            }
         }

         var203 = new Success(var10002, response$iv.code(), response$iv.headers().toMultimap());
         var202 = var203;
      } else if (ResponseExtensionsKt.isClientError(response$iv)) {
         ResponseBody var10003 = response$iv.body();
         var202 = new ClientError(response$iv.message(), var10003 != null ? var10003.string() : null, response$iv.code(), response$iv.headers().toMultimap());
      } else {
         ResponseBody var208 = response$iv.body();
         var202 = new ServerError(response$iv.message(), var208 != null ? var208.string() : null, response$iv.code(), response$iv.headers().toMultimap());
      }

      return var202;
   }

   @NotNull
   public final RequestConfig<Unit> serviceBooksBikeIdServiceRecordsGetRequestConfig(@NotNull UUID bikeId, @NotNull String userAgent, @Nullable String accept) {
      Intrinsics.checkNotNullParameter(bikeId, "bikeId");
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Void localVariableBody = null;
      Map localVariableQuery = new LinkedHashMap();
      Map localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "application/vnd.api.v2+json");
      if (accept != null) {
         String var7 = accept;
         String $this$serviceBooksBikeIdServiceRecordsGetRequestConfig_u24lambda_u2d1 = var7;
         int $i$a$$apply$DigitalServiceBookApi$serviceBooksBikeIdServiceRecordsGetRequestConfig$1 = 0;
         localVariableHeaders.put("Accept", $this$serviceBooksBikeIdServiceRecordsGetRequestConfig_u24lambda_u2d1.toString());
      }

      String var10 = userAgent;
      String $this$serviceBooksBikeIdServiceRecordsGetRequestConfig_u24lambda_u2d2 = var10;
      int $i$a$$apply$DigitalServiceBookApi$serviceBooksBikeIdServiceRecordsGetRequestConfig$2 = 0;
      localVariableHeaders.put("User-Agent", $this$serviceBooksBikeIdServiceRecordsGetRequestConfig_u24lambda_u2d2.toString());
      RequestMethod var11 = RequestMethod.GET;
      $this$serviceBooksBikeIdServiceRecordsGetRequestConfig_u24lambda_u2d2 = KotlinBruecke.StringsKt_replace$default(
         "/service-books/{bikeId}/service-records", "{bikeId}", String.valueOf(bikeId), false, 4, null
      );
      return new RequestConfig<>(
         var11, $this$serviceBooksBikeIdServiceRecordsGetRequestConfig_u24lambda_u2d2, localVariableHeaders, localVariableQuery, localVariableBody
      );
   }

   @NotNull
   public final SingleServiceRecordResponse serviceBooksBikeIdServiceRecordsPost(
      @NotNull UUID bikeId, @NotNull String userAgent, @Nullable ServiceRecordCreateBody serviceRecordCreateBody
   ) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(bikeId, "bikeId");
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      ApiInfrastructureResponse localVarResponse = this.serviceBooksBikeIdServiceRecordsPostWithHttpInfo(bikeId, userAgent, serviceRecordCreateBody);
      switch (DigitalServiceBookApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.Success<*>"
            );
            Object var8 = ((Success)localVarResponse).getData();
            Intrinsics.checkNotNull(
               var8,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.SingleServiceRecordResponse"
            );
            return (SingleServiceRecordResponse)var8;
         case 2:
            throw new UnsupportedOperationException("Client does not support Informational responses.");
         case 3:
            throw new UnsupportedOperationException("Client does not support Redirection responses.");
         case 4:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.ClientError<*>"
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
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.ServerError<*>"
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
   public final ApiInfrastructureResponse<SingleServiceRecordResponse> serviceBooksBikeIdServiceRecordsPostWithHttpInfo(
      @NotNull UUID bikeId, @NotNull String userAgent, @Nullable ServiceRecordCreateBody serviceRecordCreateBody
   ) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(bikeId, "bikeId");
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      RequestConfig localVariableConfig = this.serviceBooksBikeIdServiceRecordsPostRequestConfig(bikeId, userAgent, serviceRecordCreateBody);
      ApiClient this_$iv = this;
      int $i$f$request = 0;
      HttpUrl var10000 = HttpUrl.Companion.parse(this_$iv.getBaseUrl());
      if (var10000 == null) {
         throw new IllegalStateException("baseUrl is invalid.");
      }

      HttpUrl httpUrl$iv = var10000;
      ApiClient.access$updateAuthParams(this_$iv, localVariableConfig);
      Builder var171 = httpUrl$iv.newBuilder();
      String var10001 = localVariableConfig.getPath();
      char[] headers$iv = new char[]{'/'};
      Builder var31 = var171.addPathSegments(StringsKt.trimStart(var10001, headers$iv));
      Builder $this$request_u24lambda_u2d10$iv = var31;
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

      HttpUrl url$iv = var31.build();
      CharSequence var32 = localVariableConfig.getHeaders().get("Content-Type");
      if (var32 == null || var32.length() == 0) {
         localVariableConfig.getHeaders().put("Content-Type", "application/json");
      }

      CharSequence var33 = localVariableConfig.getHeaders().get("Accept");
      if (var33 == null || var33.length() == 0) {
         localVariableConfig.getHeaders().put("Accept", "application/json");
      }

      Map headers$ivx = localVariableConfig.getHeaders();
      String var172 = (String)headers$ivx.get("Content-Type");
      if (var172 == null) {
         var172 = "";
      }

      if (Intrinsics.areEqual(var172, "")) {
         throw new IllegalStateException("Missing Content-Type header. This is required.");
      }

      String var173 = (String)headers$ivx.get("Accept");
      if (var173 == null) {
         var173 = "";
      }

      if (Intrinsics.areEqual(var173, "")) {
         throw new IllegalStateException("Missing Accept header. This is required.");
      }

      Object var174;
      Intrinsics.checkNotNull(var174, "null cannot be cast to non-null type kotlin.String");
      String var36 = KotlinBruecke.StringsKt_substringBefore$default(var174, ";", null, 2, null);
      Intrinsics.checkNotNullExpressionValue(var174, "getDefault()");
      Intrinsics.checkNotNullExpressionValue(var174, "this as java.lang.String).toLowerCase(locale)");
      String contentType$iv = (String)var174;

      headers$ivx.get("Content-Type");
      var36.toLowerCase(Locale.getDefault());
      okhttp3.Request.Builder var38 = switch (ApiClient.WhenMappings.$EnumSwitchMapping$0[localVariableConfig.getMethod().ordinal()]) {
         case 1 -> {
            okhttp3.Request.Builder var193 = new okhttp3.Request.Builder().url(url$iv);
            ApiClient var45 = this_$iv;
            Object var50 = localVariableConfig.getBody();
            okhttp3.Request.Builder var124 = var193;
            int $i$f$requestBody = 0;
            RequestBody var194;
            if (var50 instanceof File) {
               var194 = RequestBody.Companion.create((File)var50, MediaType.Companion.parse(contentType$iv));
            } else if (Intrinsics.areEqual(contentType$iv, "multipart/form-data")) {
               okhttp3.MultipartBody.Builder var67 = new okhttp3.MultipartBody.Builder().setType(MultipartBody.FORM);
               okhttp3.MultipartBody.Builder $this$requestBody_u24lambda_u2d1$iv$iv = var67;
               int $i$a$$apply$ApiClient$requestBody$1$iv$iv = 0;
               Intrinsics.checkNotNull(var50, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var50;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var131 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$1$1$iv$iv = 0;
                  String key$iv$iv = (String)var131.getKey();
                  Object value$iv$iv = var131.getValue();
                  if (value$iv$iv instanceof File) {
                     Headers.Companion var196 = Headers.Companion;
                     String[] var161 = new String[]{
                        "Content-Disposition", "form-data; name=\"" + key$iv$iv + "\"; filename=\"" + ((File)value$iv$iv).getName() + "\""
                     };
                     Headers partHeaders$iv$iv = var196.of(var161);
                     MediaType fileMediaType$iv$iv = MediaType.Companion.parse(ApiClient.access$guessContentTypeFromFile(var45, (File)value$iv$iv));
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(partHeaders$iv$iv, RequestBody.Companion.create((File)value$iv$iv, fileMediaType$iv$iv));
                  } else {
                     Headers.Companion var197 = Headers.Companion;
                     String[] var163 = new String[]{"Content-Disposition", "form-data; name=\"" + key$iv$iv + "\""};
                     Headers partHeaders$iv$iv = var197.of(var163);
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(
                        partHeaders$iv$iv, RequestBody.Companion.create(ApiClient.access$parameterToString(var45, value$iv$iv), null)
                     );
                  }
               }

               var194 = var67.build();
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
               var10001 = _MoshiKotlinExtensionsKt.<Object>adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(ServiceRecordCreateBody.class))
                  .toJson(var50);
               Intrinsics.checkNotNullExpressionValue(var10001, "moshi.adapter<T>(kotlin.\u2026eOf<T>()).toJson(content)");
               var194 = var195.create(var10001, MediaType.Companion.parse(contentType$iv));
            } else {
               okhttp3.FormBody.Builder var66 = new okhttp3.FormBody.Builder();
               okhttp3.FormBody.Builder $this$requestBody_u24lambda_u2d3$iv$iv = var66;
               int $i$a$$apply$ApiClient$requestBody$2$iv$iv = 0;
               Intrinsics.checkNotNull(var50, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var50;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var130 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$2$1$iv$iv = 0;
                  String key$iv$iv = (String)var130.getKey();
                  Object value$iv$iv = var130.getValue();
                  $this$requestBody_u24lambda_u2d3$iv$iv.add(key$iv$iv, ApiClient.access$parameterToString(var45, value$iv$iv));
               }

               var194 = var66.build();
            }

            yield var124.delete(var194);
         }
         case 2 -> new okhttp3.Request.Builder().url(url$iv);
         case 3 -> new okhttp3.Request.Builder().url(url$iv).head();
         case 4 -> {
            okhttp3.Request.Builder var188 = new okhttp3.Request.Builder().url(url$iv);
            ApiClient var44 = this_$iv;
            Object var49 = localVariableConfig.getBody();
            okhttp3.Request.Builder var123 = var188;
            int $i$f$requestBody = 0;
            RequestBody var189;
            if (var49 instanceof File) {
               var189 = RequestBody.Companion.create((File)var49, MediaType.Companion.parse(contentType$iv));
            } else if (Intrinsics.areEqual(contentType$iv, "multipart/form-data")) {
               okhttp3.MultipartBody.Builder var65 = new okhttp3.MultipartBody.Builder().setType(MultipartBody.FORM);
               okhttp3.MultipartBody.Builder $this$requestBody_u24lambda_u2d1$iv$iv = var65;
               int $i$a$$apply$ApiClient$requestBody$1$iv$iv = 0;
               Intrinsics.checkNotNull(var49, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var49;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var129 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$1$1$iv$iv = 0;
                  String key$iv$iv = (String)var129.getKey();
                  Object value$iv$iv = var129.getValue();
                  if (value$iv$iv instanceof File) {
                     Headers.Companion var191 = Headers.Companion;
                     String[] var158 = new String[]{
                        "Content-Disposition", "form-data; name=\"" + key$iv$iv + "\"; filename=\"" + ((File)value$iv$iv).getName() + "\""
                     };
                     Headers partHeaders$iv$iv = var191.of(var158);
                     MediaType fileMediaType$iv$iv = MediaType.Companion.parse(ApiClient.access$guessContentTypeFromFile(var44, (File)value$iv$iv));
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(partHeaders$iv$iv, RequestBody.Companion.create((File)value$iv$iv, fileMediaType$iv$iv));
                  } else {
                     Headers.Companion var192 = Headers.Companion;
                     String[] var160 = new String[]{"Content-Disposition", "form-data; name=\"" + key$iv$iv + "\""};
                     Headers partHeaders$iv$iv = var192.of(var160);
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(
                        partHeaders$iv$iv, RequestBody.Companion.create(ApiClient.access$parameterToString(var44, value$iv$iv), null)
                     );
                  }
               }

               var189 = var65.build();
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
               var10001 = _MoshiKotlinExtensionsKt.<Object>adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(ServiceRecordCreateBody.class))
                  .toJson(var49);
               Intrinsics.checkNotNullExpressionValue(var10001, "moshi.adapter<T>(kotlin.\u2026eOf<T>()).toJson(content)");
               var189 = var190.create(var10001, MediaType.Companion.parse(contentType$iv));
            } else {
               okhttp3.FormBody.Builder var64 = new okhttp3.FormBody.Builder();
               okhttp3.FormBody.Builder $this$requestBody_u24lambda_u2d3$iv$iv = var64;
               int $i$a$$apply$ApiClient$requestBody$2$iv$iv = 0;
               Intrinsics.checkNotNull(var49, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var49;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var128 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$2$1$iv$iv = 0;
                  String key$iv$iv = (String)var128.getKey();
                  Object value$iv$iv = var128.getValue();
                  $this$requestBody_u24lambda_u2d3$iv$iv.add(key$iv$iv, ApiClient.access$parameterToString(var44, value$iv$iv));
               }

               var189 = var64.build();
            }

            yield var123.patch(var189);
         }
         case 5 -> {
            okhttp3.Request.Builder var183 = new okhttp3.Request.Builder().url(url$iv);
            ApiClient var43 = this_$iv;
            Object var48 = localVariableConfig.getBody();
            okhttp3.Request.Builder var122 = var183;
            int $i$f$requestBody = 0;
            RequestBody var184;
            if (var48 instanceof File) {
               var184 = RequestBody.Companion.create((File)var48, MediaType.Companion.parse(contentType$iv));
            } else if (Intrinsics.areEqual(contentType$iv, "multipart/form-data")) {
               okhttp3.MultipartBody.Builder var63 = new okhttp3.MultipartBody.Builder().setType(MultipartBody.FORM);
               okhttp3.MultipartBody.Builder $this$requestBody_u24lambda_u2d1$iv$iv = var63;
               int $i$a$$apply$ApiClient$requestBody$1$iv$iv = 0;
               Intrinsics.checkNotNull(var48, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var48;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var127 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$1$1$iv$iv = 0;
                  String key$iv$iv = (String)var127.getKey();
                  Object value$iv$iv = var127.getValue();
                  if (value$iv$iv instanceof File) {
                     Headers.Companion var186 = Headers.Companion;
                     String[] var155 = new String[]{
                        "Content-Disposition", "form-data; name=\"" + key$iv$iv + "\"; filename=\"" + ((File)value$iv$iv).getName() + "\""
                     };
                     Headers partHeaders$iv$iv = var186.of(var155);
                     MediaType fileMediaType$iv$iv = MediaType.Companion.parse(ApiClient.access$guessContentTypeFromFile(var43, (File)value$iv$iv));
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(partHeaders$iv$iv, RequestBody.Companion.create((File)value$iv$iv, fileMediaType$iv$iv));
                  } else {
                     Headers.Companion var187 = Headers.Companion;
                     String[] var157 = new String[]{"Content-Disposition", "form-data; name=\"" + key$iv$iv + "\""};
                     Headers partHeaders$iv$iv = var187.of(var157);
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(
                        partHeaders$iv$iv, RequestBody.Companion.create(ApiClient.access$parameterToString(var43, value$iv$iv), null)
                     );
                  }
               }

               var184 = var63.build();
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
               var10001 = _MoshiKotlinExtensionsKt.<Object>adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(ServiceRecordCreateBody.class))
                  .toJson(var48);
               Intrinsics.checkNotNullExpressionValue(var10001, "moshi.adapter<T>(kotlin.\u2026eOf<T>()).toJson(content)");
               var184 = var185.create(var10001, MediaType.Companion.parse(contentType$iv));
            } else {
               okhttp3.FormBody.Builder var62 = new okhttp3.FormBody.Builder();
               okhttp3.FormBody.Builder $this$requestBody_u24lambda_u2d3$iv$iv = var62;
               int $i$a$$apply$ApiClient$requestBody$2$iv$iv = 0;
               Intrinsics.checkNotNull(var48, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var48;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var126 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$2$1$iv$iv = 0;
                  String key$iv$iv = (String)var126.getKey();
                  Object value$iv$iv = var126.getValue();
                  $this$requestBody_u24lambda_u2d3$iv$iv.add(key$iv$iv, ApiClient.access$parameterToString(var43, value$iv$iv));
               }

               var184 = var62.build();
            }

            yield var122.put(var184);
         }
         case 6 -> {
            okhttp3.Request.Builder var178 = new okhttp3.Request.Builder().url(url$iv);
            ApiClient var42 = this_$iv;
            Object var47 = localVariableConfig.getBody();
            okhttp3.Request.Builder var24 = var178;
            int $i$f$requestBody = 0;
            RequestBody var179;
            if (var47 instanceof File) {
               var179 = RequestBody.Companion.create((File)var47, MediaType.Companion.parse(contentType$iv));
            } else if (Intrinsics.areEqual(contentType$iv, "multipart/form-data")) {
               okhttp3.MultipartBody.Builder var61 = new okhttp3.MultipartBody.Builder().setType(MultipartBody.FORM);
               okhttp3.MultipartBody.Builder $this$requestBody_u24lambda_u2d1$iv$iv = var61;
               int $i$a$$apply$ApiClient$requestBody$1$iv$iv = 0;
               Intrinsics.checkNotNull(var47, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var47;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var125 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$1$1$iv$iv = 0;
                  String key$iv$iv = (String)var125.getKey();
                  Object value$iv$iv = var125.getValue();
                  if (value$iv$iv instanceof File) {
                     Headers.Companion var181 = Headers.Companion;
                     String[] fileMediaType$iv$iv = new String[]{
                        "Content-Disposition", "form-data; name=\"" + key$iv$iv + "\"; filename=\"" + ((File)value$iv$iv).getName() + "\""
                     };
                     Headers partHeaders$iv$iv = var181.of(fileMediaType$iv$iv);
                     MediaType fileMediaType$iv$iv = MediaType.Companion.parse(ApiClient.access$guessContentTypeFromFile(var42, (File)value$iv$iv));
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(partHeaders$iv$iv, RequestBody.Companion.create((File)value$iv$iv, fileMediaType$iv$iv));
                  } else {
                     Headers.Companion var182 = Headers.Companion;
                     String[] var154 = new String[]{"Content-Disposition", "form-data; name=\"" + key$iv$iv + "\""};
                     Headers partHeaders$iv$iv = var182.of(var154);
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(
                        partHeaders$iv$iv, RequestBody.Companion.create(ApiClient.access$parameterToString(var42, value$iv$iv), null)
                     );
                  }
               }

               var179 = var61.build();
            } else if (!Intrinsics.areEqual(contentType$iv, "application/x-www-form-urlencoded")) {
               if (!Intrinsics.areEqual(contentType$iv, "application/json")
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api+json", false, 2, null)
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api.v2+json", false, 2, null)) {
                  if (Intrinsics.areEqual(contentType$iv, "application/xml")) {
                     throw new UnsupportedOperationException("xml not currently supported.");
                  }

                  throw new UnsupportedOperationException("requestBody currently only supports JSON body and File body.");
               }

               RequestBody.Companion var180 = RequestBody.Companion;
               var10001 = _MoshiKotlinExtensionsKt.<Object>adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(ServiceRecordCreateBody.class))
                  .toJson(var47);
               Intrinsics.checkNotNullExpressionValue(var10001, "moshi.adapter<T>(kotlin.\u2026eOf<T>()).toJson(content)");
               var179 = var180.create(var10001, MediaType.Companion.parse(contentType$iv));
            } else {
               okhttp3.FormBody.Builder var60 = new okhttp3.FormBody.Builder();
               okhttp3.FormBody.Builder $this$requestBody_u24lambda_u2d3$iv$iv = var60;
               int $i$a$$apply$ApiClient$requestBody$2$iv$iv = 0;
               Intrinsics.checkNotNull(var47, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var47;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var25 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$2$1$iv$iv = 0;
                  String key$iv$iv = (String)var25.getKey();
                  Object value$iv$iv = var25.getValue();
                  $this$requestBody_u24lambda_u2d3$iv$iv.add(key$iv$iv, ApiClient.access$parameterToString(var42, value$iv$iv));
               }

               var179 = var60.build();
            }

            yield var24.post(var179);
         }
         case 7 -> new okhttp3.Request.Builder().url(url$iv).method("OPTIONS", null);
         default -> throw new NoWhenBranchMatchedException();
      };
      okhttp3.Request.Builder $this$request_u24lambda_u2d12$iv = var38;
      int $i$a$$apply$ApiClient$request$request$1$iv = 0;
      Map $this$forEach$iv$ivx = headers$ivx;
      int $i$f$forEachx = 0;

      for (Entry element$iv$iv : $this$forEach$iv$ivx.entrySet()) {
         Entry header$iv = element$iv$iv;
         int $i$a$$forEach$ApiClient$request$request$1$1$iv = 0;
         $this$request_u24lambda_u2d12$iv.addHeader((String)header$iv.getKey(), (String)header$iv.getValue());
      }

      label243: {
         Request request$iv = var38.build();
         response$iv = ApiClient.Companion.getClient().newCall(request$iv).execute();
         var174 = KotlinBruecke.Response_header$default(response$iv, "Content-Type", null, 2, null);
         if (var174 != null) {
            var174 = KotlinBruecke.StringsKt_substringBefore$default(var174, ";", null, 2, null);
            if (var174 != null) {
               String var58 = var174;
               Locale var201 = Locale.getDefault();
               Intrinsics.checkNotNullExpressionValue(var201, "getDefault()");
               var200 = var58.toLowerCase(var201);
               Intrinsics.checkNotNullExpressionValue(var200, "this as java.lang.String).toLowerCase(locale)");
               break label243;
            }
         }

         var200 = null;
      }

      String accept$iv = var200;
      ApiInfrastructureResponse var202;
      if (response$iv.isRedirect()) {
         var202 = new Redirection(response$iv.code(), response$iv.headers().toMultimap());
      } else if (ResponseExtensionsKt.isInformational(response$iv)) {
         var202 = new Informational(response$iv.message(), response$iv.code(), response$iv.headers().toMultimap());
      } else if (response$iv.isSuccessful()) {
         Success var203;
         ResponseBody body$iv$iv = response$iv.body();
         $i$f$forEachx = 0;
         Object var10002;
         if (body$iv$iv == null) {
            var10002 = null;
         } else if (Intrinsics.areEqual(SingleServiceRecordResponse.class, File.class)) {
            File f$iv$iv = Files.createTempFile("tmp.com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage", null).toFile();
            f$iv$iv.deleteOnExit();
            body$iv$iv.byteStream().transferTo(Files.newOutputStream(f$iv$iv.toPath()));
            var10002 = (SingleServiceRecordResponse)f$iv$iv;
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

               var10002 = _MoshiKotlinExtensionsKt.adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(SingleServiceRecordResponse.class))
                  .fromJson(bodyContent$iv$iv);
            }
         }

         var203 = new Success(var10002, response$iv.code(), response$iv.headers().toMultimap());
         var202 = var203;
      } else if (ResponseExtensionsKt.isClientError(response$iv)) {
         ResponseBody var10003 = response$iv.body();
         var202 = new ClientError(response$iv.message(), var10003 != null ? var10003.string() : null, response$iv.code(), response$iv.headers().toMultimap());
      } else {
         ResponseBody var208 = response$iv.body();
         var202 = new ServerError(response$iv.message(), var208 != null ? var208.string() : null, response$iv.code(), response$iv.headers().toMultimap());
      }

      return var202;
   }

   @NotNull
   public final RequestConfig<ServiceRecordCreateBody> serviceBooksBikeIdServiceRecordsPostRequestConfig(
      @NotNull UUID bikeId, @NotNull String userAgent, @Nullable ServiceRecordCreateBody serviceRecordCreateBody
   ) {
      Intrinsics.checkNotNullParameter(bikeId, "bikeId");
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      ServiceRecordCreateBody localVariableBody = serviceRecordCreateBody;
      Map localVariableQuery = new LinkedHashMap();
      Map localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "application/vnd.api+json");
      localVariableHeaders.put("Content-Type", "application/vnd.api+json");
      String var7 = userAgent;
      String $this$serviceBooksBikeIdServiceRecordsPostRequestConfig_u24lambda_u2d3 = var7;
      int $i$a$$apply$DigitalServiceBookApi$serviceBooksBikeIdServiceRecordsPostRequestConfig$1 = 0;
      localVariableHeaders.put("User-Agent", $this$serviceBooksBikeIdServiceRecordsPostRequestConfig_u24lambda_u2d3.toString());
      RequestMethod var10 = RequestMethod.POST;
      $this$serviceBooksBikeIdServiceRecordsPostRequestConfig_u24lambda_u2d3 = KotlinBruecke.StringsKt_replace$default(
         "/service-books/{bikeId}/service-records", "{bikeId}", String.valueOf(bikeId), false, 4, null
      );
      return new RequestConfig<>(
         var10, $this$serviceBooksBikeIdServiceRecordsPostRequestConfig_u24lambda_u2d3, localVariableHeaders, localVariableQuery, localVariableBody
      );
   }

   public final void serviceBooksBikeIdServiceRecordsServiceRecordIdDelete(
      @NotNull UUID bikeId, @NotNull UUID serviceRecordId, @NotNull String userAgent, @Nullable Object body
   ) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(bikeId, "bikeId");
      Intrinsics.checkNotNullParameter(serviceRecordId, "serviceRecordId");
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      ApiInfrastructureResponse localVarResponse = this.serviceBooksBikeIdServiceRecordsServiceRecordIdDeleteWithHttpInfo(
         bikeId, serviceRecordId, userAgent, body
      );
      switch (DigitalServiceBookApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            return;
         case 2:
            throw new UnsupportedOperationException("Client does not support Informational responses.");
         case 3:
            throw new UnsupportedOperationException("Client does not support Redirection responses.");
         case 4:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.ClientError<*>"
            );
            ClientError localVarError = (ClientError)localVarResponse;
            ClientException var8;
            int var9 = localVarError.getStatusCode();
            String var10 = localVarError.getMessage();
            if (var10 == null) {
               var10 = "";
            }

            var8 = new ClientException("Client error : " + var9 + " " + var10, localVarError.getStatusCode(), localVarResponse);
            throw var8;
         case 5:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.ServerError<*>"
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
   public final ApiInfrastructureResponse<Unit> serviceBooksBikeIdServiceRecordsServiceRecordIdDeleteWithHttpInfo(
      @NotNull UUID bikeId, @NotNull UUID serviceRecordId, @NotNull String userAgent, @Nullable Object body
   ) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(bikeId, "bikeId");
      Intrinsics.checkNotNullParameter(serviceRecordId, "serviceRecordId");
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      RequestConfig localVariableConfig = this.serviceBooksBikeIdServiceRecordsServiceRecordIdDeleteRequestConfig(bikeId, serviceRecordId, userAgent, body);
      ApiClient this_$iv = this;
      int $i$f$request = 0;
      HttpUrl var10000 = HttpUrl.Companion.parse(this_$iv.getBaseUrl());
      if (var10000 == null) {
         throw new IllegalStateException("baseUrl is invalid.");
      }

      HttpUrl httpUrl$iv = var10000;
      ApiClient.access$updateAuthParams(this_$iv, localVariableConfig);
      Builder var172 = httpUrl$iv.newBuilder();
      String var10001 = localVariableConfig.getPath();
      char[] headers$iv = new char[]{'/'};
      Builder var32 = var172.addPathSegments(StringsKt.trimStart(var10001, headers$iv));
      Builder $this$request_u24lambda_u2d10$iv = var32;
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

      HttpUrl url$iv = var32.build();
      CharSequence var33 = localVariableConfig.getHeaders().get("Content-Type");
      if (var33 == null || var33.length() == 0) {
         localVariableConfig.getHeaders().put("Content-Type", "application/json");
      }

      CharSequence var34 = localVariableConfig.getHeaders().get("Accept");
      if (var34 == null || var34.length() == 0) {
         localVariableConfig.getHeaders().put("Accept", "application/json");
      }

      Map headers$ivx = localVariableConfig.getHeaders();
      String var173 = (String)headers$ivx.get("Content-Type");
      if (var173 == null) {
         var173 = "";
      }

      if (Intrinsics.areEqual(var173, "")) {
         throw new IllegalStateException("Missing Content-Type header. This is required.");
      }

      String var174 = (String)headers$ivx.get("Accept");
      if (var174 == null) {
         var174 = "";
      }

      if (Intrinsics.areEqual(var174, "")) {
         throw new IllegalStateException("Missing Accept header. This is required.");
      }

      Object var175;
      Intrinsics.checkNotNull(var175, "null cannot be cast to non-null type kotlin.String");
      String var37 = KotlinBruecke.StringsKt_substringBefore$default(var175, ";", null, 2, null);
      Intrinsics.checkNotNullExpressionValue(var175, "getDefault()");
      Intrinsics.checkNotNullExpressionValue(var175, "this as java.lang.String).toLowerCase(locale)");
      String contentType$iv = (String)var175;

      headers$ivx.get("Content-Type");
      var37.toLowerCase(Locale.getDefault());
      okhttp3.Request.Builder var39 = switch (ApiClient.WhenMappings.$EnumSwitchMapping$0[localVariableConfig.getMethod().ordinal()]) {
         case 1 -> {
            okhttp3.Request.Builder var194 = new okhttp3.Request.Builder().url(url$iv);
            ApiClient var46 = this_$iv;
            Object var51 = localVariableConfig.getBody();
            okhttp3.Request.Builder var125 = var194;
            int $i$f$requestBody = 0;
            RequestBody var195;
            if (var51 instanceof File) {
               var195 = RequestBody.Companion.create((File)var51, MediaType.Companion.parse(contentType$iv));
            } else if (Intrinsics.areEqual(contentType$iv, "multipart/form-data")) {
               okhttp3.MultipartBody.Builder var68 = new okhttp3.MultipartBody.Builder().setType(MultipartBody.FORM);
               okhttp3.MultipartBody.Builder $this$requestBody_u24lambda_u2d1$iv$iv = var68;
               int $i$a$$apply$ApiClient$requestBody$1$iv$iv = 0;
               Intrinsics.checkNotNull(var51, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var51;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var132 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$1$1$iv$iv = 0;
                  String key$iv$iv = (String)var132.getKey();
                  Object value$iv$iv = var132.getValue();
                  if (value$iv$iv instanceof File) {
                     Headers.Companion var197 = Headers.Companion;
                     String[] var162 = new String[]{
                        "Content-Disposition", "form-data; name=\"" + key$iv$iv + "\"; filename=\"" + ((File)value$iv$iv).getName() + "\""
                     };
                     Headers partHeaders$iv$iv = var197.of(var162);
                     MediaType fileMediaType$iv$iv = MediaType.Companion.parse(ApiClient.access$guessContentTypeFromFile(var46, (File)value$iv$iv));
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(partHeaders$iv$iv, RequestBody.Companion.create((File)value$iv$iv, fileMediaType$iv$iv));
                  } else {
                     Headers.Companion var198 = Headers.Companion;
                     String[] var164 = new String[]{"Content-Disposition", "form-data; name=\"" + key$iv$iv + "\""};
                     Headers partHeaders$iv$iv = var198.of(var164);
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(
                        partHeaders$iv$iv, RequestBody.Companion.create(ApiClient.access$parameterToString(var46, value$iv$iv), null)
                     );
                  }
               }

               var195 = var68.build();
            } else if (!Intrinsics.areEqual(contentType$iv, "application/x-www-form-urlencoded")) {
               if (!Intrinsics.areEqual(contentType$iv, "application/json")
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api+json", false, 2, null)
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api.v2+json", false, 2, null)) {
                  if (Intrinsics.areEqual(contentType$iv, "application/xml")) {
                     throw new UnsupportedOperationException("xml not currently supported.");
                  }

                  throw new UnsupportedOperationException("requestBody currently only supports JSON body and File body.");
               }

               RequestBody.Companion var196 = RequestBody.Companion;
               var10001 = _MoshiKotlinExtensionsKt.<Object>adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(Object.class)).toJson(var51);
               Intrinsics.checkNotNullExpressionValue(var10001, "moshi.adapter<T>(kotlin.\u2026eOf<T>()).toJson(content)");
               var195 = var196.create(var10001, MediaType.Companion.parse(contentType$iv));
            } else {
               okhttp3.FormBody.Builder var67 = new okhttp3.FormBody.Builder();
               okhttp3.FormBody.Builder $this$requestBody_u24lambda_u2d3$iv$iv = var67;
               int $i$a$$apply$ApiClient$requestBody$2$iv$iv = 0;
               Intrinsics.checkNotNull(var51, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var51;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var131 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$2$1$iv$iv = 0;
                  String key$iv$iv = (String)var131.getKey();
                  Object value$iv$iv = var131.getValue();
                  $this$requestBody_u24lambda_u2d3$iv$iv.add(key$iv$iv, ApiClient.access$parameterToString(var46, value$iv$iv));
               }

               var195 = var67.build();
            }

            yield var125.delete(var195);
         }
         case 2 -> new okhttp3.Request.Builder().url(url$iv);
         case 3 -> new okhttp3.Request.Builder().url(url$iv).head();
         case 4 -> {
            okhttp3.Request.Builder var189 = new okhttp3.Request.Builder().url(url$iv);
            ApiClient var45 = this_$iv;
            Object var50 = localVariableConfig.getBody();
            okhttp3.Request.Builder var124 = var189;
            int $i$f$requestBody = 0;
            RequestBody var190;
            if (var50 instanceof File) {
               var190 = RequestBody.Companion.create((File)var50, MediaType.Companion.parse(contentType$iv));
            } else if (Intrinsics.areEqual(contentType$iv, "multipart/form-data")) {
               okhttp3.MultipartBody.Builder var66 = new okhttp3.MultipartBody.Builder().setType(MultipartBody.FORM);
               okhttp3.MultipartBody.Builder $this$requestBody_u24lambda_u2d1$iv$iv = var66;
               int $i$a$$apply$ApiClient$requestBody$1$iv$iv = 0;
               Intrinsics.checkNotNull(var50, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var50;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var130 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$1$1$iv$iv = 0;
                  String key$iv$iv = (String)var130.getKey();
                  Object value$iv$iv = var130.getValue();
                  if (value$iv$iv instanceof File) {
                     Headers.Companion var192 = Headers.Companion;
                     String[] var159 = new String[]{
                        "Content-Disposition", "form-data; name=\"" + key$iv$iv + "\"; filename=\"" + ((File)value$iv$iv).getName() + "\""
                     };
                     Headers partHeaders$iv$iv = var192.of(var159);
                     MediaType fileMediaType$iv$iv = MediaType.Companion.parse(ApiClient.access$guessContentTypeFromFile(var45, (File)value$iv$iv));
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(partHeaders$iv$iv, RequestBody.Companion.create((File)value$iv$iv, fileMediaType$iv$iv));
                  } else {
                     Headers.Companion var193 = Headers.Companion;
                     String[] var161 = new String[]{"Content-Disposition", "form-data; name=\"" + key$iv$iv + "\""};
                     Headers partHeaders$iv$iv = var193.of(var161);
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(
                        partHeaders$iv$iv, RequestBody.Companion.create(ApiClient.access$parameterToString(var45, value$iv$iv), null)
                     );
                  }
               }

               var190 = var66.build();
            } else if (!Intrinsics.areEqual(contentType$iv, "application/x-www-form-urlencoded")) {
               if (!Intrinsics.areEqual(contentType$iv, "application/json")
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api+json", false, 2, null)
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api.v2+json", false, 2, null)) {
                  if (Intrinsics.areEqual(contentType$iv, "application/xml")) {
                     throw new UnsupportedOperationException("xml not currently supported.");
                  }

                  throw new UnsupportedOperationException("requestBody currently only supports JSON body and File body.");
               }

               RequestBody.Companion var191 = RequestBody.Companion;
               var10001 = _MoshiKotlinExtensionsKt.<Object>adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(Object.class)).toJson(var50);
               Intrinsics.checkNotNullExpressionValue(var10001, "moshi.adapter<T>(kotlin.\u2026eOf<T>()).toJson(content)");
               var190 = var191.create(var10001, MediaType.Companion.parse(contentType$iv));
            } else {
               okhttp3.FormBody.Builder var65 = new okhttp3.FormBody.Builder();
               okhttp3.FormBody.Builder $this$requestBody_u24lambda_u2d3$iv$iv = var65;
               int $i$a$$apply$ApiClient$requestBody$2$iv$iv = 0;
               Intrinsics.checkNotNull(var50, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var50;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var129 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$2$1$iv$iv = 0;
                  String key$iv$iv = (String)var129.getKey();
                  Object value$iv$iv = var129.getValue();
                  $this$requestBody_u24lambda_u2d3$iv$iv.add(key$iv$iv, ApiClient.access$parameterToString(var45, value$iv$iv));
               }

               var190 = var65.build();
            }

            yield var124.patch(var190);
         }
         case 5 -> {
            okhttp3.Request.Builder var184 = new okhttp3.Request.Builder().url(url$iv);
            ApiClient var44 = this_$iv;
            Object var49 = localVariableConfig.getBody();
            okhttp3.Request.Builder var123 = var184;
            int $i$f$requestBody = 0;
            RequestBody var185;
            if (var49 instanceof File) {
               var185 = RequestBody.Companion.create((File)var49, MediaType.Companion.parse(contentType$iv));
            } else if (Intrinsics.areEqual(contentType$iv, "multipart/form-data")) {
               okhttp3.MultipartBody.Builder var64 = new okhttp3.MultipartBody.Builder().setType(MultipartBody.FORM);
               okhttp3.MultipartBody.Builder $this$requestBody_u24lambda_u2d1$iv$iv = var64;
               int $i$a$$apply$ApiClient$requestBody$1$iv$iv = 0;
               Intrinsics.checkNotNull(var49, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var49;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var128 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$1$1$iv$iv = 0;
                  String key$iv$iv = (String)var128.getKey();
                  Object value$iv$iv = var128.getValue();
                  if (value$iv$iv instanceof File) {
                     Headers.Companion var187 = Headers.Companion;
                     String[] var156 = new String[]{
                        "Content-Disposition", "form-data; name=\"" + key$iv$iv + "\"; filename=\"" + ((File)value$iv$iv).getName() + "\""
                     };
                     Headers partHeaders$iv$iv = var187.of(var156);
                     MediaType fileMediaType$iv$iv = MediaType.Companion.parse(ApiClient.access$guessContentTypeFromFile(var44, (File)value$iv$iv));
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(partHeaders$iv$iv, RequestBody.Companion.create((File)value$iv$iv, fileMediaType$iv$iv));
                  } else {
                     Headers.Companion var188 = Headers.Companion;
                     String[] var158 = new String[]{"Content-Disposition", "form-data; name=\"" + key$iv$iv + "\""};
                     Headers partHeaders$iv$iv = var188.of(var158);
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(
                        partHeaders$iv$iv, RequestBody.Companion.create(ApiClient.access$parameterToString(var44, value$iv$iv), null)
                     );
                  }
               }

               var185 = var64.build();
            } else if (!Intrinsics.areEqual(contentType$iv, "application/x-www-form-urlencoded")) {
               if (!Intrinsics.areEqual(contentType$iv, "application/json")
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api+json", false, 2, null)
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api.v2+json", false, 2, null)) {
                  if (Intrinsics.areEqual(contentType$iv, "application/xml")) {
                     throw new UnsupportedOperationException("xml not currently supported.");
                  }

                  throw new UnsupportedOperationException("requestBody currently only supports JSON body and File body.");
               }

               RequestBody.Companion var186 = RequestBody.Companion;
               var10001 = _MoshiKotlinExtensionsKt.<Object>adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(Object.class)).toJson(var49);
               Intrinsics.checkNotNullExpressionValue(var10001, "moshi.adapter<T>(kotlin.\u2026eOf<T>()).toJson(content)");
               var185 = var186.create(var10001, MediaType.Companion.parse(contentType$iv));
            } else {
               okhttp3.FormBody.Builder var63 = new okhttp3.FormBody.Builder();
               okhttp3.FormBody.Builder $this$requestBody_u24lambda_u2d3$iv$iv = var63;
               int $i$a$$apply$ApiClient$requestBody$2$iv$iv = 0;
               Intrinsics.checkNotNull(var49, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var49;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var127 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$2$1$iv$iv = 0;
                  String key$iv$iv = (String)var127.getKey();
                  Object value$iv$iv = var127.getValue();
                  $this$requestBody_u24lambda_u2d3$iv$iv.add(key$iv$iv, ApiClient.access$parameterToString(var44, value$iv$iv));
               }

               var185 = var63.build();
            }

            yield var123.put(var185);
         }
         case 6 -> {
            okhttp3.Request.Builder var179 = new okhttp3.Request.Builder().url(url$iv);
            ApiClient var43 = this_$iv;
            Object var48 = localVariableConfig.getBody();
            okhttp3.Request.Builder var25 = var179;
            int $i$f$requestBody = 0;
            RequestBody var180;
            if (var48 instanceof File) {
               var180 = RequestBody.Companion.create((File)var48, MediaType.Companion.parse(contentType$iv));
            } else if (Intrinsics.areEqual(contentType$iv, "multipart/form-data")) {
               okhttp3.MultipartBody.Builder var62 = new okhttp3.MultipartBody.Builder().setType(MultipartBody.FORM);
               okhttp3.MultipartBody.Builder $this$requestBody_u24lambda_u2d1$iv$iv = var62;
               int $i$a$$apply$ApiClient$requestBody$1$iv$iv = 0;
               Intrinsics.checkNotNull(var48, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var48;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var126 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$1$1$iv$iv = 0;
                  String key$iv$iv = (String)var126.getKey();
                  Object value$iv$iv = var126.getValue();
                  if (value$iv$iv instanceof File) {
                     Headers.Companion var182 = Headers.Companion;
                     String[] fileMediaType$iv$iv = new String[]{
                        "Content-Disposition", "form-data; name=\"" + key$iv$iv + "\"; filename=\"" + ((File)value$iv$iv).getName() + "\""
                     };
                     Headers partHeaders$iv$iv = var182.of(fileMediaType$iv$iv);
                     MediaType fileMediaType$iv$iv = MediaType.Companion.parse(ApiClient.access$guessContentTypeFromFile(var43, (File)value$iv$iv));
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(partHeaders$iv$iv, RequestBody.Companion.create((File)value$iv$iv, fileMediaType$iv$iv));
                  } else {
                     Headers.Companion var183 = Headers.Companion;
                     String[] var155 = new String[]{"Content-Disposition", "form-data; name=\"" + key$iv$iv + "\""};
                     Headers partHeaders$iv$iv = var183.of(var155);
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(
                        partHeaders$iv$iv, RequestBody.Companion.create(ApiClient.access$parameterToString(var43, value$iv$iv), null)
                     );
                  }
               }

               var180 = var62.build();
            } else if (!Intrinsics.areEqual(contentType$iv, "application/x-www-form-urlencoded")) {
               if (!Intrinsics.areEqual(contentType$iv, "application/json")
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api+json", false, 2, null)
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api.v2+json", false, 2, null)) {
                  if (Intrinsics.areEqual(contentType$iv, "application/xml")) {
                     throw new UnsupportedOperationException("xml not currently supported.");
                  }

                  throw new UnsupportedOperationException("requestBody currently only supports JSON body and File body.");
               }

               RequestBody.Companion var181 = RequestBody.Companion;
               var10001 = _MoshiKotlinExtensionsKt.<Object>adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(Object.class)).toJson(var48);
               Intrinsics.checkNotNullExpressionValue(var10001, "moshi.adapter<T>(kotlin.\u2026eOf<T>()).toJson(content)");
               var180 = var181.create(var10001, MediaType.Companion.parse(contentType$iv));
            } else {
               okhttp3.FormBody.Builder var61 = new okhttp3.FormBody.Builder();
               okhttp3.FormBody.Builder $this$requestBody_u24lambda_u2d3$iv$iv = var61;
               int $i$a$$apply$ApiClient$requestBody$2$iv$iv = 0;
               Intrinsics.checkNotNull(var48, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var48;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var26 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$2$1$iv$iv = 0;
                  String key$iv$iv = (String)var26.getKey();
                  Object value$iv$iv = var26.getValue();
                  $this$requestBody_u24lambda_u2d3$iv$iv.add(key$iv$iv, ApiClient.access$parameterToString(var43, value$iv$iv));
               }

               var180 = var61.build();
            }

            yield var25.post(var180);
         }
         case 7 -> new okhttp3.Request.Builder().url(url$iv).method("OPTIONS", null);
         default -> throw new NoWhenBranchMatchedException();
      };
      okhttp3.Request.Builder $this$request_u24lambda_u2d12$iv = var39;
      int $i$a$$apply$ApiClient$request$request$1$iv = 0;
      Map $this$forEach$iv$ivx = headers$ivx;
      int $i$f$forEachx = 0;

      for (Entry element$iv$iv : $this$forEach$iv$ivx.entrySet()) {
         Entry header$iv = element$iv$iv;
         int $i$a$$forEach$ApiClient$request$request$1$1$iv = 0;
         $this$request_u24lambda_u2d12$iv.addHeader((String)header$iv.getKey(), (String)header$iv.getValue());
      }

      label243: {
         Request request$iv = var39.build();
         response$iv = ApiClient.Companion.getClient().newCall(request$iv).execute();
         var175 = KotlinBruecke.Response_header$default(response$iv, "Content-Type", null, 2, null);
         if (var175 != null) {
            var175 = KotlinBruecke.StringsKt_substringBefore$default(var175, ";", null, 2, null);
            if (var175 != null) {
               String var59 = var175;
               Locale var202 = Locale.getDefault();
               Intrinsics.checkNotNullExpressionValue(var202, "getDefault()");
               var201 = var59.toLowerCase(var202);
               Intrinsics.checkNotNullExpressionValue(var201, "this as java.lang.String).toLowerCase(locale)");
               break label243;
            }
         }

         var201 = null;
      }

      String accept$iv = var201;
      ApiInfrastructureResponse var203;
      if (response$iv.isRedirect()) {
         var203 = new Redirection(response$iv.code(), response$iv.headers().toMultimap());
      } else if (ResponseExtensionsKt.isInformational(response$iv)) {
         var203 = new Informational(response$iv.message(), response$iv.code(), response$iv.headers().toMultimap());
      } else if (response$iv.isSuccessful()) {
         Success var204;
         ResponseBody body$iv$iv = response$iv.body();
         $i$f$forEachx = 0;
         Object var10002;
         if (body$iv$iv == null) {
            var10002 = null;
         } else if (Intrinsics.areEqual(Unit.class, File.class)) {
            File f$iv$iv = Files.createTempFile("tmp.com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage", null).toFile();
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

         var204 = new Success(var10002, response$iv.code(), response$iv.headers().toMultimap());
         var203 = var204;
      } else if (ResponseExtensionsKt.isClientError(response$iv)) {
         ResponseBody var10003 = response$iv.body();
         var203 = new ClientError(response$iv.message(), var10003 != null ? var10003.string() : null, response$iv.code(), response$iv.headers().toMultimap());
      } else {
         ResponseBody var209 = response$iv.body();
         var203 = new ServerError(response$iv.message(), var209 != null ? var209.string() : null, response$iv.code(), response$iv.headers().toMultimap());
      }

      return var203;
   }

   @NotNull
   public final RequestConfig<Object> serviceBooksBikeIdServiceRecordsServiceRecordIdDeleteRequestConfig(
      @NotNull UUID bikeId, @NotNull UUID serviceRecordId, @NotNull String userAgent, @Nullable Object body
   ) {
      Intrinsics.checkNotNullParameter(bikeId, "bikeId");
      Intrinsics.checkNotNullParameter(serviceRecordId, "serviceRecordId");
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Object localVariableBody = body;
      Map localVariableQuery = new LinkedHashMap();
      Map localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Content-Type", "application/vnd.api+json");
      String var8 = userAgent;
      String $this$serviceBooksBikeIdServiceRecordsServiceRecordIdDeleteRequestConfig_u24lambda_u2d4 = var8;
      int $i$a$$apply$DigitalServiceBookApi$serviceBooksBikeIdServiceRecordsServiceRecordIdDeleteRequestConfig$1 = 0;
      localVariableHeaders.put("User-Agent", $this$serviceBooksBikeIdServiceRecordsServiceRecordIdDeleteRequestConfig_u24lambda_u2d4.toString());
      RequestMethod var11 = RequestMethod.DELETE;
      $this$serviceBooksBikeIdServiceRecordsServiceRecordIdDeleteRequestConfig_u24lambda_u2d4 = KotlinBruecke.StringsKt_replace$default(
         KotlinBruecke.StringsKt_replace$default(
            "/service-books/{bikeId}/service-records/{serviceRecordId}", "{bikeId}", String.valueOf(bikeId), false, 4, null
         ),
         "{serviceRecordId}",
         String.valueOf(serviceRecordId),
         false,
         4,
         null
      );
      return new RequestConfig<>(
         var11,
         $this$serviceBooksBikeIdServiceRecordsServiceRecordIdDeleteRequestConfig_u24lambda_u2d4,
         localVariableHeaders,
         localVariableQuery,
         localVariableBody
      );
   }

   @NotNull
   public final File serviceBooksBikeIdServiceRecordsServiceRecordIdGet(
      @NotNull UUID bikeId, @NotNull UUID serviceRecordId, @NotNull String userAgent, @Nullable String acceptLanguage
   ) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(bikeId, "bikeId");
      Intrinsics.checkNotNullParameter(serviceRecordId, "serviceRecordId");
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      ApiInfrastructureResponse localVarResponse = this.serviceBooksBikeIdServiceRecordsServiceRecordIdGetWithHttpInfo(
         bikeId, serviceRecordId, userAgent, acceptLanguage
      );
      switch (DigitalServiceBookApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.Success<*>"
            );
            Object var9 = ((Success)localVarResponse).getData();
            Intrinsics.checkNotNull(var9, "null cannot be cast to non-null type java.io.File");
            return (File)var9;
         case 2:
            throw new UnsupportedOperationException("Client does not support Informational responses.");
         case 3:
            throw new UnsupportedOperationException("Client does not support Redirection responses.");
         case 4:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.ClientError<*>"
            );
            ClientError localVarError = (ClientError)localVarResponse;
            ClientException var8;
            int var10 = localVarError.getStatusCode();
            String var11 = localVarError.getMessage();
            if (var11 == null) {
               var11 = "";
            }

            var8 = new ClientException("Client error : " + var10 + " " + var11, localVarError.getStatusCode(), localVarResponse);
            throw var8;
         case 5:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.ServerError<*>"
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
   public final ApiInfrastructureResponse<File> serviceBooksBikeIdServiceRecordsServiceRecordIdGetWithHttpInfo(
      @NotNull UUID bikeId, @NotNull UUID serviceRecordId, @NotNull String userAgent, @Nullable String acceptLanguage
   ) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(bikeId, "bikeId");
      Intrinsics.checkNotNullParameter(serviceRecordId, "serviceRecordId");
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      RequestConfig localVariableConfig = this.serviceBooksBikeIdServiceRecordsServiceRecordIdGetRequestConfig(
         bikeId, serviceRecordId, userAgent, acceptLanguage
      );
      ApiClient this_$iv = this;
      int $i$f$request = 0;
      HttpUrl var10000 = HttpUrl.Companion.parse(this_$iv.getBaseUrl());
      if (var10000 == null) {
         throw new IllegalStateException("baseUrl is invalid.");
      }

      HttpUrl httpUrl$iv = var10000;
      ApiClient.access$updateAuthParams(this_$iv, localVariableConfig);
      Builder var172 = httpUrl$iv.newBuilder();
      String var10001 = localVariableConfig.getPath();
      char[] headers$iv = new char[]{'/'};
      Builder var32 = var172.addPathSegments(StringsKt.trimStart(var10001, headers$iv));
      Builder $this$request_u24lambda_u2d10$iv = var32;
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

      HttpUrl url$iv = var32.build();
      CharSequence var33 = localVariableConfig.getHeaders().get("Content-Type");
      if (var33 == null || var33.length() == 0) {
         localVariableConfig.getHeaders().put("Content-Type", "application/json");
      }

      CharSequence var34 = localVariableConfig.getHeaders().get("Accept");
      if (var34 == null || var34.length() == 0) {
         localVariableConfig.getHeaders().put("Accept", "application/json");
      }

      Map headers$ivx = localVariableConfig.getHeaders();
      String var173 = (String)headers$ivx.get("Content-Type");
      if (var173 == null) {
         var173 = "";
      }

      if (Intrinsics.areEqual(var173, "")) {
         throw new IllegalStateException("Missing Content-Type header. This is required.");
      }

      String var174 = (String)headers$ivx.get("Accept");
      if (var174 == null) {
         var174 = "";
      }

      if (Intrinsics.areEqual(var174, "")) {
         throw new IllegalStateException("Missing Accept header. This is required.");
      }

      Object var175;
      Intrinsics.checkNotNull(var175, "null cannot be cast to non-null type kotlin.String");
      String var37 = KotlinBruecke.StringsKt_substringBefore$default(var175, ";", null, 2, null);
      Intrinsics.checkNotNullExpressionValue(var175, "getDefault()");
      Intrinsics.checkNotNullExpressionValue(var175, "this as java.lang.String).toLowerCase(locale)");
      String contentType$iv = (String)var175;

      headers$ivx.get("Content-Type");
      var37.toLowerCase(Locale.getDefault());
      okhttp3.Request.Builder var39 = switch (ApiClient.WhenMappings.$EnumSwitchMapping$0[localVariableConfig.getMethod().ordinal()]) {
         case 1 -> {
            okhttp3.Request.Builder var194 = new okhttp3.Request.Builder().url(url$iv);
            ApiClient var46 = this_$iv;
            Object var51 = localVariableConfig.getBody();
            okhttp3.Request.Builder var125 = var194;
            int $i$f$requestBody = 0;
            RequestBody var195;
            if (var51 instanceof File) {
               var195 = RequestBody.Companion.create((File)var51, MediaType.Companion.parse(contentType$iv));
            } else if (Intrinsics.areEqual(contentType$iv, "multipart/form-data")) {
               okhttp3.MultipartBody.Builder var68 = new okhttp3.MultipartBody.Builder().setType(MultipartBody.FORM);
               okhttp3.MultipartBody.Builder $this$requestBody_u24lambda_u2d1$iv$iv = var68;
               int $i$a$$apply$ApiClient$requestBody$1$iv$iv = 0;
               Intrinsics.checkNotNull(var51, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var51;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var132 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$1$1$iv$iv = 0;
                  String key$iv$iv = (String)var132.getKey();
                  Object value$iv$iv = var132.getValue();
                  if (value$iv$iv instanceof File) {
                     Headers.Companion var197 = Headers.Companion;
                     String[] var162 = new String[]{
                        "Content-Disposition", "form-data; name=\"" + key$iv$iv + "\"; filename=\"" + ((File)value$iv$iv).getName() + "\""
                     };
                     Headers partHeaders$iv$iv = var197.of(var162);
                     MediaType fileMediaType$iv$iv = MediaType.Companion.parse(ApiClient.access$guessContentTypeFromFile(var46, (File)value$iv$iv));
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(partHeaders$iv$iv, RequestBody.Companion.create((File)value$iv$iv, fileMediaType$iv$iv));
                  } else {
                     Headers.Companion var198 = Headers.Companion;
                     String[] var164 = new String[]{"Content-Disposition", "form-data; name=\"" + key$iv$iv + "\""};
                     Headers partHeaders$iv$iv = var198.of(var164);
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(
                        partHeaders$iv$iv, RequestBody.Companion.create(ApiClient.access$parameterToString(var46, value$iv$iv), null)
                     );
                  }
               }

               var195 = var68.build();
            } else if (!Intrinsics.areEqual(contentType$iv, "application/x-www-form-urlencoded")) {
               if (!Intrinsics.areEqual(contentType$iv, "application/json")
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api+json", false, 2, null)
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api.v2+json", false, 2, null)) {
                  if (Intrinsics.areEqual(contentType$iv, "application/xml")) {
                     throw new UnsupportedOperationException("xml not currently supported.");
                  }

                  throw new UnsupportedOperationException("requestBody currently only supports JSON body and File body.");
               }

               RequestBody.Companion var196 = RequestBody.Companion;
               var10001 = _MoshiKotlinExtensionsKt.<Object>adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(Unit.class)).toJson(var51);
               Intrinsics.checkNotNullExpressionValue(var10001, "moshi.adapter<T>(kotlin.\u2026eOf<T>()).toJson(content)");
               var195 = var196.create(var10001, MediaType.Companion.parse(contentType$iv));
            } else {
               okhttp3.FormBody.Builder var67 = new okhttp3.FormBody.Builder();
               okhttp3.FormBody.Builder $this$requestBody_u24lambda_u2d3$iv$iv = var67;
               int $i$a$$apply$ApiClient$requestBody$2$iv$iv = 0;
               Intrinsics.checkNotNull(var51, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var51;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var131 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$2$1$iv$iv = 0;
                  String key$iv$iv = (String)var131.getKey();
                  Object value$iv$iv = var131.getValue();
                  $this$requestBody_u24lambda_u2d3$iv$iv.add(key$iv$iv, ApiClient.access$parameterToString(var46, value$iv$iv));
               }

               var195 = var67.build();
            }

            yield var125.delete(var195);
         }
         case 2 -> new okhttp3.Request.Builder().url(url$iv);
         case 3 -> new okhttp3.Request.Builder().url(url$iv).head();
         case 4 -> {
            okhttp3.Request.Builder var189 = new okhttp3.Request.Builder().url(url$iv);
            ApiClient var45 = this_$iv;
            Object var50 = localVariableConfig.getBody();
            okhttp3.Request.Builder var124 = var189;
            int $i$f$requestBody = 0;
            RequestBody var190;
            if (var50 instanceof File) {
               var190 = RequestBody.Companion.create((File)var50, MediaType.Companion.parse(contentType$iv));
            } else if (Intrinsics.areEqual(contentType$iv, "multipart/form-data")) {
               okhttp3.MultipartBody.Builder var66 = new okhttp3.MultipartBody.Builder().setType(MultipartBody.FORM);
               okhttp3.MultipartBody.Builder $this$requestBody_u24lambda_u2d1$iv$iv = var66;
               int $i$a$$apply$ApiClient$requestBody$1$iv$iv = 0;
               Intrinsics.checkNotNull(var50, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var50;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var130 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$1$1$iv$iv = 0;
                  String key$iv$iv = (String)var130.getKey();
                  Object value$iv$iv = var130.getValue();
                  if (value$iv$iv instanceof File) {
                     Headers.Companion var192 = Headers.Companion;
                     String[] var159 = new String[]{
                        "Content-Disposition", "form-data; name=\"" + key$iv$iv + "\"; filename=\"" + ((File)value$iv$iv).getName() + "\""
                     };
                     Headers partHeaders$iv$iv = var192.of(var159);
                     MediaType fileMediaType$iv$iv = MediaType.Companion.parse(ApiClient.access$guessContentTypeFromFile(var45, (File)value$iv$iv));
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(partHeaders$iv$iv, RequestBody.Companion.create((File)value$iv$iv, fileMediaType$iv$iv));
                  } else {
                     Headers.Companion var193 = Headers.Companion;
                     String[] var161 = new String[]{"Content-Disposition", "form-data; name=\"" + key$iv$iv + "\""};
                     Headers partHeaders$iv$iv = var193.of(var161);
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(
                        partHeaders$iv$iv, RequestBody.Companion.create(ApiClient.access$parameterToString(var45, value$iv$iv), null)
                     );
                  }
               }

               var190 = var66.build();
            } else if (!Intrinsics.areEqual(contentType$iv, "application/x-www-form-urlencoded")) {
               if (!Intrinsics.areEqual(contentType$iv, "application/json")
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api+json", false, 2, null)
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api.v2+json", false, 2, null)) {
                  if (Intrinsics.areEqual(contentType$iv, "application/xml")) {
                     throw new UnsupportedOperationException("xml not currently supported.");
                  }

                  throw new UnsupportedOperationException("requestBody currently only supports JSON body and File body.");
               }

               RequestBody.Companion var191 = RequestBody.Companion;
               var10001 = _MoshiKotlinExtensionsKt.<Object>adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(Unit.class)).toJson(var50);
               Intrinsics.checkNotNullExpressionValue(var10001, "moshi.adapter<T>(kotlin.\u2026eOf<T>()).toJson(content)");
               var190 = var191.create(var10001, MediaType.Companion.parse(contentType$iv));
            } else {
               okhttp3.FormBody.Builder var65 = new okhttp3.FormBody.Builder();
               okhttp3.FormBody.Builder $this$requestBody_u24lambda_u2d3$iv$iv = var65;
               int $i$a$$apply$ApiClient$requestBody$2$iv$iv = 0;
               Intrinsics.checkNotNull(var50, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var50;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var129 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$2$1$iv$iv = 0;
                  String key$iv$iv = (String)var129.getKey();
                  Object value$iv$iv = var129.getValue();
                  $this$requestBody_u24lambda_u2d3$iv$iv.add(key$iv$iv, ApiClient.access$parameterToString(var45, value$iv$iv));
               }

               var190 = var65.build();
            }

            yield var124.patch(var190);
         }
         case 5 -> {
            okhttp3.Request.Builder var184 = new okhttp3.Request.Builder().url(url$iv);
            ApiClient var44 = this_$iv;
            Object var49 = localVariableConfig.getBody();
            okhttp3.Request.Builder var123 = var184;
            int $i$f$requestBody = 0;
            RequestBody var185;
            if (var49 instanceof File) {
               var185 = RequestBody.Companion.create((File)var49, MediaType.Companion.parse(contentType$iv));
            } else if (Intrinsics.areEqual(contentType$iv, "multipart/form-data")) {
               okhttp3.MultipartBody.Builder var64 = new okhttp3.MultipartBody.Builder().setType(MultipartBody.FORM);
               okhttp3.MultipartBody.Builder $this$requestBody_u24lambda_u2d1$iv$iv = var64;
               int $i$a$$apply$ApiClient$requestBody$1$iv$iv = 0;
               Intrinsics.checkNotNull(var49, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var49;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var128 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$1$1$iv$iv = 0;
                  String key$iv$iv = (String)var128.getKey();
                  Object value$iv$iv = var128.getValue();
                  if (value$iv$iv instanceof File) {
                     Headers.Companion var187 = Headers.Companion;
                     String[] var156 = new String[]{
                        "Content-Disposition", "form-data; name=\"" + key$iv$iv + "\"; filename=\"" + ((File)value$iv$iv).getName() + "\""
                     };
                     Headers partHeaders$iv$iv = var187.of(var156);
                     MediaType fileMediaType$iv$iv = MediaType.Companion.parse(ApiClient.access$guessContentTypeFromFile(var44, (File)value$iv$iv));
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(partHeaders$iv$iv, RequestBody.Companion.create((File)value$iv$iv, fileMediaType$iv$iv));
                  } else {
                     Headers.Companion var188 = Headers.Companion;
                     String[] var158 = new String[]{"Content-Disposition", "form-data; name=\"" + key$iv$iv + "\""};
                     Headers partHeaders$iv$iv = var188.of(var158);
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(
                        partHeaders$iv$iv, RequestBody.Companion.create(ApiClient.access$parameterToString(var44, value$iv$iv), null)
                     );
                  }
               }

               var185 = var64.build();
            } else if (!Intrinsics.areEqual(contentType$iv, "application/x-www-form-urlencoded")) {
               if (!Intrinsics.areEqual(contentType$iv, "application/json")
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api+json", false, 2, null)
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api.v2+json", false, 2, null)) {
                  if (Intrinsics.areEqual(contentType$iv, "application/xml")) {
                     throw new UnsupportedOperationException("xml not currently supported.");
                  }

                  throw new UnsupportedOperationException("requestBody currently only supports JSON body and File body.");
               }

               RequestBody.Companion var186 = RequestBody.Companion;
               var10001 = _MoshiKotlinExtensionsKt.<Object>adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(Unit.class)).toJson(var49);
               Intrinsics.checkNotNullExpressionValue(var10001, "moshi.adapter<T>(kotlin.\u2026eOf<T>()).toJson(content)");
               var185 = var186.create(var10001, MediaType.Companion.parse(contentType$iv));
            } else {
               okhttp3.FormBody.Builder var63 = new okhttp3.FormBody.Builder();
               okhttp3.FormBody.Builder $this$requestBody_u24lambda_u2d3$iv$iv = var63;
               int $i$a$$apply$ApiClient$requestBody$2$iv$iv = 0;
               Intrinsics.checkNotNull(var49, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var49;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var127 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$2$1$iv$iv = 0;
                  String key$iv$iv = (String)var127.getKey();
                  Object value$iv$iv = var127.getValue();
                  $this$requestBody_u24lambda_u2d3$iv$iv.add(key$iv$iv, ApiClient.access$parameterToString(var44, value$iv$iv));
               }

               var185 = var63.build();
            }

            yield var123.put(var185);
         }
         case 6 -> {
            okhttp3.Request.Builder var179 = new okhttp3.Request.Builder().url(url$iv);
            ApiClient var43 = this_$iv;
            Object var48 = localVariableConfig.getBody();
            okhttp3.Request.Builder var25 = var179;
            int $i$f$requestBody = 0;
            RequestBody var180;
            if (var48 instanceof File) {
               var180 = RequestBody.Companion.create((File)var48, MediaType.Companion.parse(contentType$iv));
            } else if (Intrinsics.areEqual(contentType$iv, "multipart/form-data")) {
               okhttp3.MultipartBody.Builder var62 = new okhttp3.MultipartBody.Builder().setType(MultipartBody.FORM);
               okhttp3.MultipartBody.Builder $this$requestBody_u24lambda_u2d1$iv$iv = var62;
               int $i$a$$apply$ApiClient$requestBody$1$iv$iv = 0;
               Intrinsics.checkNotNull(var48, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var48;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var126 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$1$1$iv$iv = 0;
                  String key$iv$iv = (String)var126.getKey();
                  Object value$iv$iv = var126.getValue();
                  if (value$iv$iv instanceof File) {
                     Headers.Companion var182 = Headers.Companion;
                     String[] fileMediaType$iv$iv = new String[]{
                        "Content-Disposition", "form-data; name=\"" + key$iv$iv + "\"; filename=\"" + ((File)value$iv$iv).getName() + "\""
                     };
                     Headers partHeaders$iv$iv = var182.of(fileMediaType$iv$iv);
                     MediaType fileMediaType$iv$iv = MediaType.Companion.parse(ApiClient.access$guessContentTypeFromFile(var43, (File)value$iv$iv));
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(partHeaders$iv$iv, RequestBody.Companion.create((File)value$iv$iv, fileMediaType$iv$iv));
                  } else {
                     Headers.Companion var183 = Headers.Companion;
                     String[] var155 = new String[]{"Content-Disposition", "form-data; name=\"" + key$iv$iv + "\""};
                     Headers partHeaders$iv$iv = var183.of(var155);
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(
                        partHeaders$iv$iv, RequestBody.Companion.create(ApiClient.access$parameterToString(var43, value$iv$iv), null)
                     );
                  }
               }

               var180 = var62.build();
            } else if (!Intrinsics.areEqual(contentType$iv, "application/x-www-form-urlencoded")) {
               if (!Intrinsics.areEqual(contentType$iv, "application/json")
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api+json", false, 2, null)
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api.v2+json", false, 2, null)) {
                  if (Intrinsics.areEqual(contentType$iv, "application/xml")) {
                     throw new UnsupportedOperationException("xml not currently supported.");
                  }

                  throw new UnsupportedOperationException("requestBody currently only supports JSON body and File body.");
               }

               RequestBody.Companion var181 = RequestBody.Companion;
               var10001 = _MoshiKotlinExtensionsKt.<Object>adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(Unit.class)).toJson(var48);
               Intrinsics.checkNotNullExpressionValue(var10001, "moshi.adapter<T>(kotlin.\u2026eOf<T>()).toJson(content)");
               var180 = var181.create(var10001, MediaType.Companion.parse(contentType$iv));
            } else {
               okhttp3.FormBody.Builder var61 = new okhttp3.FormBody.Builder();
               okhttp3.FormBody.Builder $this$requestBody_u24lambda_u2d3$iv$iv = var61;
               int $i$a$$apply$ApiClient$requestBody$2$iv$iv = 0;
               Intrinsics.checkNotNull(var48, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var48;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var26 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$2$1$iv$iv = 0;
                  String key$iv$iv = (String)var26.getKey();
                  Object value$iv$iv = var26.getValue();
                  $this$requestBody_u24lambda_u2d3$iv$iv.add(key$iv$iv, ApiClient.access$parameterToString(var43, value$iv$iv));
               }

               var180 = var61.build();
            }

            yield var25.post(var180);
         }
         case 7 -> new okhttp3.Request.Builder().url(url$iv).method("OPTIONS", null);
         default -> throw new NoWhenBranchMatchedException();
      };
      okhttp3.Request.Builder $this$request_u24lambda_u2d12$iv = var39;
      int $i$a$$apply$ApiClient$request$request$1$iv = 0;
      Map $this$forEach$iv$ivx = headers$ivx;
      int $i$f$forEachx = 0;

      for (Entry element$iv$iv : $this$forEach$iv$ivx.entrySet()) {
         Entry header$iv = element$iv$iv;
         int $i$a$$forEach$ApiClient$request$request$1$1$iv = 0;
         $this$request_u24lambda_u2d12$iv.addHeader((String)header$iv.getKey(), (String)header$iv.getValue());
      }

      label243: {
         Request request$iv = var39.build();
         response$iv = ApiClient.Companion.getClient().newCall(request$iv).execute();
         var175 = KotlinBruecke.Response_header$default(response$iv, "Content-Type", null, 2, null);
         if (var175 != null) {
            var175 = KotlinBruecke.StringsKt_substringBefore$default(var175, ";", null, 2, null);
            if (var175 != null) {
               String var59 = var175;
               Locale var202 = Locale.getDefault();
               Intrinsics.checkNotNullExpressionValue(var202, "getDefault()");
               var201 = var59.toLowerCase(var202);
               Intrinsics.checkNotNullExpressionValue(var201, "this as java.lang.String).toLowerCase(locale)");
               break label243;
            }
         }

         var201 = null;
      }

      String accept$iv = var201;
      ApiInfrastructureResponse var203;
      if (response$iv.isRedirect()) {
         var203 = new Redirection(response$iv.code(), response$iv.headers().toMultimap());
      } else if (ResponseExtensionsKt.isInformational(response$iv)) {
         var203 = new Informational(response$iv.message(), response$iv.code(), response$iv.headers().toMultimap());
      } else if (response$iv.isSuccessful()) {
         Success var204;
         ResponseBody body$iv$iv = response$iv.body();
         $i$f$forEachx = 0;
         Object var10002;
         if (body$iv$iv == null) {
            var10002 = null;
         } else if (Intrinsics.areEqual(File.class, File.class)) {
            File f$iv$iv = Files.createTempFile("tmp.com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage", null).toFile();
            f$iv$iv.deleteOnExit();
            body$iv$iv.byteStream().transferTo(Files.newOutputStream(f$iv$iv.toPath()));
            var10002 = f$iv$iv;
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

               var10002 = _MoshiKotlinExtensionsKt.adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(File.class)).fromJson(bodyContent$iv$iv);
            }
         }

         var204 = new Success(var10002, response$iv.code(), response$iv.headers().toMultimap());
         var203 = var204;
      } else if (ResponseExtensionsKt.isClientError(response$iv)) {
         ResponseBody var10003 = response$iv.body();
         var203 = new ClientError(response$iv.message(), var10003 != null ? var10003.string() : null, response$iv.code(), response$iv.headers().toMultimap());
      } else {
         ResponseBody var209 = response$iv.body();
         var203 = new ServerError(response$iv.message(), var209 != null ? var209.string() : null, response$iv.code(), response$iv.headers().toMultimap());
      }

      return var203;
   }

   @NotNull
   public final RequestConfig<Unit> serviceBooksBikeIdServiceRecordsServiceRecordIdGetRequestConfig(
      @NotNull UUID bikeId, @NotNull UUID serviceRecordId, @NotNull String userAgent, @Nullable String acceptLanguage
   ) {
      Intrinsics.checkNotNullParameter(bikeId, "bikeId");
      Intrinsics.checkNotNullParameter(serviceRecordId, "serviceRecordId");
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Void localVariableBody = null;
      Map localVariableQuery = new LinkedHashMap();
      Map localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "application/pdf");
      if (acceptLanguage != null) {
         String var8 = acceptLanguage;
         String $this$serviceBooksBikeIdServiceRecordsServiceRecordIdGetRequestConfig_u24lambda_u2d5 = var8;
         int $i$a$$apply$DigitalServiceBookApi$serviceBooksBikeIdServiceRecordsServiceRecordIdGetRequestConfig$1 = 0;
         localVariableHeaders.put("Accept-Language", $this$serviceBooksBikeIdServiceRecordsServiceRecordIdGetRequestConfig_u24lambda_u2d5.toString());
      }

      String var11 = userAgent;
      String $this$serviceBooksBikeIdServiceRecordsServiceRecordIdGetRequestConfig_u24lambda_u2d6 = var11;
      int $i$a$$apply$DigitalServiceBookApi$serviceBooksBikeIdServiceRecordsServiceRecordIdGetRequestConfig$2 = 0;
      localVariableHeaders.put("User-Agent", $this$serviceBooksBikeIdServiceRecordsServiceRecordIdGetRequestConfig_u24lambda_u2d6.toString());
      RequestMethod var12 = RequestMethod.GET;
      $this$serviceBooksBikeIdServiceRecordsServiceRecordIdGetRequestConfig_u24lambda_u2d6 = KotlinBruecke.StringsKt_replace$default(
         KotlinBruecke.StringsKt_replace$default(
            "/service-books/{bikeId}/service-records/{serviceRecordId}", "{bikeId}", String.valueOf(bikeId), false, 4, null
         ),
         "{serviceRecordId}",
         String.valueOf(serviceRecordId),
         false,
         4,
         null
      );
      return new RequestConfig<>(
         var12,
         $this$serviceBooksBikeIdServiceRecordsServiceRecordIdGetRequestConfig_u24lambda_u2d6,
         localVariableHeaders,
         localVariableQuery,
         localVariableBody
      );
   }

   public final void serviceBooksUpdateBikeIdPost(@NotNull String userAgent, @Nullable UpdateBikeIdRequestBody updateBikeIdRequestBody) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      ApiInfrastructureResponse localVarResponse = this.serviceBooksUpdateBikeIdPostWithHttpInfo(userAgent, updateBikeIdRequestBody);
      switch (DigitalServiceBookApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            return;
         case 2:
            throw new UnsupportedOperationException("Client does not support Informational responses.");
         case 3:
            throw new UnsupportedOperationException("Client does not support Redirection responses.");
         case 4:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.ClientError<*>"
            );
            ClientError localVarError = (ClientError)localVarResponse;
            ClientException var6;
            int var7 = localVarError.getStatusCode();
            String var8 = localVarError.getMessage();
            if (var8 == null) {
               var8 = "";
            }

            var6 = new ClientException("Client error : " + var7 + " " + var8, localVarError.getStatusCode(), localVarResponse);
            throw var6;
         case 5:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.ServerError<*>"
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
   public final ApiInfrastructureResponse<Unit> serviceBooksUpdateBikeIdPostWithHttpInfo(
      @NotNull String userAgent, @Nullable UpdateBikeIdRequestBody updateBikeIdRequestBody
   ) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      RequestConfig localVariableConfig = this.serviceBooksUpdateBikeIdPostRequestConfig(userAgent, updateBikeIdRequestBody);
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
               var10001 = _MoshiKotlinExtensionsKt.<Object>adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(UpdateBikeIdRequestBody.class))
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
               var10001 = _MoshiKotlinExtensionsKt.<Object>adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(UpdateBikeIdRequestBody.class))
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
               var10001 = _MoshiKotlinExtensionsKt.<Object>adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(UpdateBikeIdRequestBody.class))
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
               var10001 = _MoshiKotlinExtensionsKt.<Object>adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(UpdateBikeIdRequestBody.class))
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
         } else if (Intrinsics.areEqual(Unit.class, File.class)) {
            File f$iv$iv = Files.createTempFile("tmp.com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage", null).toFile();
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
   public final RequestConfig<UpdateBikeIdRequestBody> serviceBooksUpdateBikeIdPostRequestConfig(
      @NotNull String userAgent, @Nullable UpdateBikeIdRequestBody updateBikeIdRequestBody
   ) {
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      UpdateBikeIdRequestBody localVariableBody = updateBikeIdRequestBody;
      Map localVariableQuery = new LinkedHashMap();
      Map localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Content-Type", "application/vnd.api+json");
      String var6 = userAgent;
      String $this$serviceBooksUpdateBikeIdPostRequestConfig_u24lambda_u2d7 = var6;
      int $i$a$$apply$DigitalServiceBookApi$serviceBooksUpdateBikeIdPostRequestConfig$1 = 0;
      localVariableHeaders.put("User-Agent", $this$serviceBooksUpdateBikeIdPostRequestConfig_u24lambda_u2d7.toString());
      RequestMethod var9 = RequestMethod.POST;
      return new RequestConfig<>(var9, "/service-books/update-bike-id", localVariableHeaders, localVariableQuery, localVariableBody);
   }

   public DigitalServiceBookApi() {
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
            "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/apiPackage/DigitalServiceBookApi$Companion;",
            "",
            "()V",
            "defaultBasePath",
            "",
            "getDefaultBasePath$annotations",
            "getDefaultBasePath",
            "()Ljava/lang/String;",
            "defaultBasePath$delegate",
            "Lkotlin/Lazy;",
            "bdp-obc-digital-service-book-client"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final String getDefaultBasePath() {
         Lazy var1 = DigitalServiceBookApi.access$getDefaultBasePath$delegate$cp();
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
      public static final DigitalServiceBookApi.Companion$defaultBasePath$2 INSTANCE = new DigitalServiceBookApi.Companion$defaultBasePath$2();

      Companion$defaultBasePath$2() {
         super(0);
      }

      public final String invoke() {
         return System.getProperties()
            .getProperty(
               "com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.baseUrl", "https://service-book.prod.connected-biking.cloud"
            );
      }
   }
}
