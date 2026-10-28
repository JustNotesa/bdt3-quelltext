package com.bosch.ebike.diagnostic.communication.obc.kms.apiPackage;

import com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage.infrastructure.ApiClient;
import com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage.infrastructure.ApiInfrastructureResponse;
import com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage.infrastructure.ClientError;
import com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage.infrastructure.ClientException;
import com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage.infrastructure.Informational;
import com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage.infrastructure.Redirection;
import com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage.infrastructure.RequestConfig;
import com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage.infrastructure.RequestMethod;
import com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage.infrastructure.ResponseExtensionsKt;
import com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage.infrastructure.Serializer;
import com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage.infrastructure.ServerError;
import com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage.infrastructure.ServerException;
import com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage.infrastructure.Success;
import com.bosch.ebike.diagnostic.communication.obc.kms.modelPackage.Bes2Challenge;
import com.bosch.ebike.diagnostic.communication.obc.kms.modelPackage.Bes2Response;
import com.bosch.ebike.diagnostic.communication.obc.kms.modelPackage.InlineObject2;
import com.bosch.ebike.diagnostic.communication.obc.kms.modelPackage.InlineResponse200;
import com.bosch.ebike.diagnostic.communication.obc.kms.modelPackage.IssueCertificateResponse;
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
   d1 = "\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J,\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0003J2\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0007\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0003J4\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000f2\u0006\u0010\u0007\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0003J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\f2\u0006\u0010\u0012\u001a\u00020\u0013J\u0016\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u000f2\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019J\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\f2\u0006\u0010\u0018\u001a\u00020\u0019J\u0016\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u000f2\u0006\u0010\u0018\u001a\u00020\u0019\u00a8\u0006\u001d",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/kms/apiPackage/PublicApi;",
         "Lcom/bosch/ebike/diagnostic/communication/obc/kms/invokerPackage/infrastructure/ApiClient;",
         "basePath",
         "",
         "(Ljava/lang/String;)V",
         "certificateChainGet",
         "Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/InlineResponse200;",
         "artifactType",
         "productCode",
         "diagnosisAccessLevel",
         "udsAccessLevel",
         "certificateChainGetRequestConfig",
         "Lcom/bosch/ebike/diagnostic/communication/obc/kms/invokerPackage/infrastructure/RequestConfig;",
         "",
         "certificateChainGetWithHttpInfo",
         "Lcom/bosch/ebike/diagnostic/communication/obc/kms/invokerPackage/infrastructure/ApiInfrastructureResponse;",
         "challengeResponsePost",
         "Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/Bes2Response;",
         "bes2Challenge",
         "Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/Bes2Challenge;",
         "challengeResponsePostRequestConfig",
         "challengeResponsePostWithHttpInfo",
         "renewCertificatePost",
         "Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/IssueCertificateResponse;",
         "inlineObject2",
         "Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/InlineObject2;",
         "renewCertificatePostRequestConfig",
         "renewCertificatePostWithHttpInfo",
         "Companion",
         "bdp-obc-kms-client"
   }
)
public final class PublicApi extends ApiClient {
   @NotNull
   public static final PublicApi.Companion Companion = new PublicApi.Companion(null);
   @NotNull
   private static final Lazy<String> defaultBasePath$delegate = LazyKt.lazy(PublicApi.Companion$defaultBasePath$2.INSTANCE);

   public PublicApi(@NotNull String basePath) {
      super(basePath);
      Intrinsics.checkNotNullParameter(basePath, "basePath");
   }

   public PublicApi(String var1, int var2, DefaultConstructorMarker var3) {
      if ((var2 & 1) != 0) {
         var1 = Companion.getDefaultBasePath();
      }

      this(var1);
   }

   @NotNull
   public final InlineResponse200 certificateChainGet(
      @NotNull String artifactType, @Nullable String productCode, @Nullable String diagnosisAccessLevel, @Nullable String udsAccessLevel
   ) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(artifactType, "artifactType");
      ApiInfrastructureResponse localVarResponse = this.certificateChainGetWithHttpInfo(artifactType, productCode, diagnosisAccessLevel, udsAccessLevel);
      switch (PublicApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage.infrastructure.Success<*>"
            );
            Object var9 = ((Success)localVarResponse).getData();
            Intrinsics.checkNotNull(
               var9, "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.kms.modelPackage.InlineResponse200"
            );
            return (InlineResponse200)var9;
         case 2:
            throw new UnsupportedOperationException("Client does not support Informational responses.");
         case 3:
            throw new UnsupportedOperationException("Client does not support Redirection responses.");
         case 4:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage.infrastructure.ClientError<*>"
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
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage.infrastructure.ServerError<*>"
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
   public final ApiInfrastructureResponse<InlineResponse200> certificateChainGetWithHttpInfo(
      @NotNull String artifactType, @Nullable String productCode, @Nullable String diagnosisAccessLevel, @Nullable String udsAccessLevel
   ) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(artifactType, "artifactType");
      RequestConfig localVariableConfig = this.certificateChainGetRequestConfig(artifactType, productCode, diagnosisAccessLevel, udsAccessLevel);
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
      Builder $this$request_u24lambda_u2d14$iv = var32;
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
            $this$request_u24lambda_u2d14$iv.addQueryParameter((String)query$iv.getKey(), queryValue$iv);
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
      okhttp3.Request.Builder $this$request_u24lambda_u2d16$iv = var39;
      int $i$a$$apply$ApiClient$request$request$1$iv = 0;
      Map $this$forEach$iv$ivx = headers$ivx;
      int $i$f$forEachx = 0;

      for (Entry element$iv$iv : $this$forEach$iv$ivx.entrySet()) {
         Entry header$iv = element$iv$iv;
         int $i$a$$forEach$ApiClient$request$request$1$1$iv = 0;
         $this$request_u24lambda_u2d16$iv.addHeader((String)header$iv.getKey(), (String)header$iv.getValue());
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
         } else if (Intrinsics.areEqual(InlineResponse200.class, File.class)) {
            File f$iv$iv = Files.createTempFile("tmp.com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage", null).toFile();
            f$iv$iv.deleteOnExit();
            body$iv$iv.byteStream().transferTo(Files.newOutputStream(f$iv$iv.toPath()));
            var10002 = (InlineResponse200)f$iv$iv;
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

               var10002 = _MoshiKotlinExtensionsKt.adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(InlineResponse200.class))
                  .fromJson(bodyContent$iv$iv);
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
   public final RequestConfig<Unit> certificateChainGetRequestConfig(
      @NotNull String artifactType, @Nullable String productCode, @Nullable String diagnosisAccessLevel, @Nullable String udsAccessLevel
   ) {
      Intrinsics.checkNotNullParameter(artifactType, "artifactType");
      Void localVariableBody = null;
      Map localVariableHeaders = new LinkedHashMap();
      Map $this$certificateChainGetRequestConfig_u24lambda_u2d0 = localVariableHeaders;
      int $i$a$$apply$PublicApi$certificateChainGetRequestConfig$localVariableQuery$1 = 0;
      $this$certificateChainGetRequestConfig_u24lambda_u2d0.put("artifact-type", CollectionsKt.listOf(artifactType.toString()));
      if (productCode != null) {
         $this$certificateChainGetRequestConfig_u24lambda_u2d0.put("product-code", CollectionsKt.listOf(productCode.toString()));
      }

      if (diagnosisAccessLevel != null) {
         $this$certificateChainGetRequestConfig_u24lambda_u2d0.put("diagnosis-access-level", CollectionsKt.listOf(diagnosisAccessLevel.toString()));
      }

      if (udsAccessLevel != null) {
         $this$certificateChainGetRequestConfig_u24lambda_u2d0.put("uds-access-level", CollectionsKt.listOf(udsAccessLevel.toString()));
      }

      Map localVariableQuery = localVariableHeaders;
      localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "application/json");
      RequestMethod var11 = RequestMethod.GET;
      return new RequestConfig<>(var11, "/certificate-chain", localVariableHeaders, localVariableQuery, localVariableBody);
   }

   @NotNull
   public final Bes2Response challengeResponsePost(@NotNull Bes2Challenge bes2Challenge) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(bes2Challenge, "bes2Challenge");
      ApiInfrastructureResponse localVarResponse = this.challengeResponsePostWithHttpInfo(bes2Challenge);
      switch (PublicApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage.infrastructure.Success<*>"
            );
            Object var6 = ((Success)localVarResponse).getData();
            Intrinsics.checkNotNull(var6, "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.kms.modelPackage.Bes2Response");
            return (Bes2Response)var6;
         case 2:
            throw new UnsupportedOperationException("Client does not support Informational responses.");
         case 3:
            throw new UnsupportedOperationException("Client does not support Redirection responses.");
         case 4:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage.infrastructure.ClientError<*>"
            );
            ClientError localVarError = (ClientError)localVarResponse;
            ClientException var5;
            int var7 = localVarError.getStatusCode();
            String var8 = localVarError.getMessage();
            if (var8 == null) {
               var8 = "";
            }

            var5 = new ClientException("Client error : " + var7 + " " + var8, localVarError.getStatusCode(), localVarResponse);
            throw var5;
         case 5:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage.infrastructure.ServerError<*>"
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
   public final ApiInfrastructureResponse<Bes2Response> challengeResponsePostWithHttpInfo(@NotNull Bes2Challenge bes2Challenge) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(bes2Challenge, "bes2Challenge");
      RequestConfig localVariableConfig = this.challengeResponsePostRequestConfig(bes2Challenge);
      ApiClient this_$iv = this;
      int $i$f$request = 0;
      HttpUrl var10000 = HttpUrl.Companion.parse(this_$iv.getBaseUrl());
      if (var10000 == null) {
         throw new IllegalStateException("baseUrl is invalid.");
      }

      HttpUrl httpUrl$iv = var10000;
      ApiClient.access$updateAuthParams(this_$iv, localVariableConfig);
      Builder var169 = httpUrl$iv.newBuilder();
      String var10001 = localVariableConfig.getPath();
      char[] headers$iv = new char[]{'/'};
      Builder var29 = var169.addPathSegments(StringsKt.trimStart(var10001, headers$iv));
      Builder $this$request_u24lambda_u2d14$iv = var29;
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
            $this$request_u24lambda_u2d14$iv.addQueryParameter((String)query$iv.getKey(), queryValue$iv);
         }
      }

      HttpUrl url$iv = var29.build();
      CharSequence var30 = localVariableConfig.getHeaders().get("Content-Type");
      if (var30 == null || var30.length() == 0) {
         localVariableConfig.getHeaders().put("Content-Type", "application/json");
      }

      CharSequence var31 = localVariableConfig.getHeaders().get("Accept");
      if (var31 == null || var31.length() == 0) {
         localVariableConfig.getHeaders().put("Accept", "application/json");
      }

      Map headers$ivx = localVariableConfig.getHeaders();
      String var170 = (String)headers$ivx.get("Content-Type");
      if (var170 == null) {
         var170 = "";
      }

      if (Intrinsics.areEqual(var170, "")) {
         throw new IllegalStateException("Missing Content-Type header. This is required.");
      }

      String var171 = (String)headers$ivx.get("Accept");
      if (var171 == null) {
         var171 = "";
      }

      if (Intrinsics.areEqual(var171, "")) {
         throw new IllegalStateException("Missing Accept header. This is required.");
      }

      Object var172;
      Intrinsics.checkNotNull(var172, "null cannot be cast to non-null type kotlin.String");
      String var34 = KotlinBruecke.StringsKt_substringBefore$default(var172, ";", null, 2, null);
      Intrinsics.checkNotNullExpressionValue(var172, "getDefault()");
      Intrinsics.checkNotNullExpressionValue(var172, "this as java.lang.String).toLowerCase(locale)");
      String contentType$iv = (String)var172;

      headers$ivx.get("Content-Type");
      var34.toLowerCase(Locale.getDefault());
      okhttp3.Request.Builder var36 = switch (ApiClient.WhenMappings.$EnumSwitchMapping$0[localVariableConfig.getMethod().ordinal()]) {
         case 1 -> {
            okhttp3.Request.Builder var191 = new okhttp3.Request.Builder().url(url$iv);
            ApiClient var43 = this_$iv;
            Object var48 = localVariableConfig.getBody();
            okhttp3.Request.Builder var122 = var191;
            int $i$f$requestBody = 0;
            RequestBody var192;
            if (var48 instanceof File) {
               var192 = RequestBody.Companion.create((File)var48, MediaType.Companion.parse(contentType$iv));
            } else if (Intrinsics.areEqual(contentType$iv, "multipart/form-data")) {
               okhttp3.MultipartBody.Builder var65 = new okhttp3.MultipartBody.Builder().setType(MultipartBody.FORM);
               okhttp3.MultipartBody.Builder $this$requestBody_u24lambda_u2d1$iv$iv = var65;
               int $i$a$$apply$ApiClient$requestBody$1$iv$iv = 0;
               Intrinsics.checkNotNull(var48, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var48;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var129 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$1$1$iv$iv = 0;
                  String key$iv$iv = (String)var129.getKey();
                  Object value$iv$iv = var129.getValue();
                  if (value$iv$iv instanceof File) {
                     Headers.Companion var194 = Headers.Companion;
                     String[] var159 = new String[]{
                        "Content-Disposition", "form-data; name=\"" + key$iv$iv + "\"; filename=\"" + ((File)value$iv$iv).getName() + "\""
                     };
                     Headers partHeaders$iv$iv = var194.of(var159);
                     MediaType fileMediaType$iv$iv = MediaType.Companion.parse(ApiClient.access$guessContentTypeFromFile(var43, (File)value$iv$iv));
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(partHeaders$iv$iv, RequestBody.Companion.create((File)value$iv$iv, fileMediaType$iv$iv));
                  } else {
                     Headers.Companion var195 = Headers.Companion;
                     String[] var161 = new String[]{"Content-Disposition", "form-data; name=\"" + key$iv$iv + "\""};
                     Headers partHeaders$iv$iv = var195.of(var161);
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(
                        partHeaders$iv$iv, RequestBody.Companion.create(ApiClient.access$parameterToString(var43, value$iv$iv), null)
                     );
                  }
               }

               var192 = var65.build();
            } else if (!Intrinsics.areEqual(contentType$iv, "application/x-www-form-urlencoded")) {
               if (!Intrinsics.areEqual(contentType$iv, "application/json")
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api+json", false, 2, null)
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api.v2+json", false, 2, null)) {
                  if (Intrinsics.areEqual(contentType$iv, "application/xml")) {
                     throw new UnsupportedOperationException("xml not currently supported.");
                  }

                  throw new UnsupportedOperationException("requestBody currently only supports JSON body and File body.");
               }

               RequestBody.Companion var193 = RequestBody.Companion;
               var10001 = _MoshiKotlinExtensionsKt.<Object>adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(Bes2Challenge.class)).toJson(var48);
               Intrinsics.checkNotNullExpressionValue(var10001, "moshi.adapter<T>(kotlin.\u2026eOf<T>()).toJson(content)");
               var192 = var193.create(var10001, MediaType.Companion.parse(contentType$iv));
            } else {
               okhttp3.FormBody.Builder var64 = new okhttp3.FormBody.Builder();
               okhttp3.FormBody.Builder $this$requestBody_u24lambda_u2d3$iv$iv = var64;
               int $i$a$$apply$ApiClient$requestBody$2$iv$iv = 0;
               Intrinsics.checkNotNull(var48, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var48;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var128 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$2$1$iv$iv = 0;
                  String key$iv$iv = (String)var128.getKey();
                  Object value$iv$iv = var128.getValue();
                  $this$requestBody_u24lambda_u2d3$iv$iv.add(key$iv$iv, ApiClient.access$parameterToString(var43, value$iv$iv));
               }

               var192 = var64.build();
            }

            yield var122.delete(var192);
         }
         case 2 -> new okhttp3.Request.Builder().url(url$iv);
         case 3 -> new okhttp3.Request.Builder().url(url$iv).head();
         case 4 -> {
            okhttp3.Request.Builder var186 = new okhttp3.Request.Builder().url(url$iv);
            ApiClient var42 = this_$iv;
            Object var47 = localVariableConfig.getBody();
            okhttp3.Request.Builder var121 = var186;
            int $i$f$requestBody = 0;
            RequestBody var187;
            if (var47 instanceof File) {
               var187 = RequestBody.Companion.create((File)var47, MediaType.Companion.parse(contentType$iv));
            } else if (Intrinsics.areEqual(contentType$iv, "multipart/form-data")) {
               okhttp3.MultipartBody.Builder var63 = new okhttp3.MultipartBody.Builder().setType(MultipartBody.FORM);
               okhttp3.MultipartBody.Builder $this$requestBody_u24lambda_u2d1$iv$iv = var63;
               int $i$a$$apply$ApiClient$requestBody$1$iv$iv = 0;
               Intrinsics.checkNotNull(var47, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var47;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var127 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$1$1$iv$iv = 0;
                  String key$iv$iv = (String)var127.getKey();
                  Object value$iv$iv = var127.getValue();
                  if (value$iv$iv instanceof File) {
                     Headers.Companion var189 = Headers.Companion;
                     String[] var156 = new String[]{
                        "Content-Disposition", "form-data; name=\"" + key$iv$iv + "\"; filename=\"" + ((File)value$iv$iv).getName() + "\""
                     };
                     Headers partHeaders$iv$iv = var189.of(var156);
                     MediaType fileMediaType$iv$iv = MediaType.Companion.parse(ApiClient.access$guessContentTypeFromFile(var42, (File)value$iv$iv));
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(partHeaders$iv$iv, RequestBody.Companion.create((File)value$iv$iv, fileMediaType$iv$iv));
                  } else {
                     Headers.Companion var190 = Headers.Companion;
                     String[] var158 = new String[]{"Content-Disposition", "form-data; name=\"" + key$iv$iv + "\""};
                     Headers partHeaders$iv$iv = var190.of(var158);
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(
                        partHeaders$iv$iv, RequestBody.Companion.create(ApiClient.access$parameterToString(var42, value$iv$iv), null)
                     );
                  }
               }

               var187 = var63.build();
            } else if (!Intrinsics.areEqual(contentType$iv, "application/x-www-form-urlencoded")) {
               if (!Intrinsics.areEqual(contentType$iv, "application/json")
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api+json", false, 2, null)
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api.v2+json", false, 2, null)) {
                  if (Intrinsics.areEqual(contentType$iv, "application/xml")) {
                     throw new UnsupportedOperationException("xml not currently supported.");
                  }

                  throw new UnsupportedOperationException("requestBody currently only supports JSON body and File body.");
               }

               RequestBody.Companion var188 = RequestBody.Companion;
               var10001 = _MoshiKotlinExtensionsKt.<Object>adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(Bes2Challenge.class)).toJson(var47);
               Intrinsics.checkNotNullExpressionValue(var10001, "moshi.adapter<T>(kotlin.\u2026eOf<T>()).toJson(content)");
               var187 = var188.create(var10001, MediaType.Companion.parse(contentType$iv));
            } else {
               okhttp3.FormBody.Builder var62 = new okhttp3.FormBody.Builder();
               okhttp3.FormBody.Builder $this$requestBody_u24lambda_u2d3$iv$iv = var62;
               int $i$a$$apply$ApiClient$requestBody$2$iv$iv = 0;
               Intrinsics.checkNotNull(var47, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var47;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var126 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$2$1$iv$iv = 0;
                  String key$iv$iv = (String)var126.getKey();
                  Object value$iv$iv = var126.getValue();
                  $this$requestBody_u24lambda_u2d3$iv$iv.add(key$iv$iv, ApiClient.access$parameterToString(var42, value$iv$iv));
               }

               var187 = var62.build();
            }

            yield var121.patch(var187);
         }
         case 5 -> {
            okhttp3.Request.Builder var181 = new okhttp3.Request.Builder().url(url$iv);
            ApiClient var41 = this_$iv;
            Object var46 = localVariableConfig.getBody();
            okhttp3.Request.Builder var120 = var181;
            int $i$f$requestBody = 0;
            RequestBody var182;
            if (var46 instanceof File) {
               var182 = RequestBody.Companion.create((File)var46, MediaType.Companion.parse(contentType$iv));
            } else if (Intrinsics.areEqual(contentType$iv, "multipart/form-data")) {
               okhttp3.MultipartBody.Builder var61 = new okhttp3.MultipartBody.Builder().setType(MultipartBody.FORM);
               okhttp3.MultipartBody.Builder $this$requestBody_u24lambda_u2d1$iv$iv = var61;
               int $i$a$$apply$ApiClient$requestBody$1$iv$iv = 0;
               Intrinsics.checkNotNull(var46, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var46;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var125 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$1$1$iv$iv = 0;
                  String key$iv$iv = (String)var125.getKey();
                  Object value$iv$iv = var125.getValue();
                  if (value$iv$iv instanceof File) {
                     Headers.Companion var184 = Headers.Companion;
                     String[] var153 = new String[]{
                        "Content-Disposition", "form-data; name=\"" + key$iv$iv + "\"; filename=\"" + ((File)value$iv$iv).getName() + "\""
                     };
                     Headers partHeaders$iv$iv = var184.of(var153);
                     MediaType fileMediaType$iv$iv = MediaType.Companion.parse(ApiClient.access$guessContentTypeFromFile(var41, (File)value$iv$iv));
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(partHeaders$iv$iv, RequestBody.Companion.create((File)value$iv$iv, fileMediaType$iv$iv));
                  } else {
                     Headers.Companion var185 = Headers.Companion;
                     String[] var155 = new String[]{"Content-Disposition", "form-data; name=\"" + key$iv$iv + "\""};
                     Headers partHeaders$iv$iv = var185.of(var155);
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(
                        partHeaders$iv$iv, RequestBody.Companion.create(ApiClient.access$parameterToString(var41, value$iv$iv), null)
                     );
                  }
               }

               var182 = var61.build();
            } else if (!Intrinsics.areEqual(contentType$iv, "application/x-www-form-urlencoded")) {
               if (!Intrinsics.areEqual(contentType$iv, "application/json")
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api+json", false, 2, null)
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api.v2+json", false, 2, null)) {
                  if (Intrinsics.areEqual(contentType$iv, "application/xml")) {
                     throw new UnsupportedOperationException("xml not currently supported.");
                  }

                  throw new UnsupportedOperationException("requestBody currently only supports JSON body and File body.");
               }

               RequestBody.Companion var183 = RequestBody.Companion;
               var10001 = _MoshiKotlinExtensionsKt.<Object>adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(Bes2Challenge.class)).toJson(var46);
               Intrinsics.checkNotNullExpressionValue(var10001, "moshi.adapter<T>(kotlin.\u2026eOf<T>()).toJson(content)");
               var182 = var183.create(var10001, MediaType.Companion.parse(contentType$iv));
            } else {
               okhttp3.FormBody.Builder var60 = new okhttp3.FormBody.Builder();
               okhttp3.FormBody.Builder $this$requestBody_u24lambda_u2d3$iv$iv = var60;
               int $i$a$$apply$ApiClient$requestBody$2$iv$iv = 0;
               Intrinsics.checkNotNull(var46, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var46;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var124 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$2$1$iv$iv = 0;
                  String key$iv$iv = (String)var124.getKey();
                  Object value$iv$iv = var124.getValue();
                  $this$requestBody_u24lambda_u2d3$iv$iv.add(key$iv$iv, ApiClient.access$parameterToString(var41, value$iv$iv));
               }

               var182 = var60.build();
            }

            yield var120.put(var182);
         }
         case 6 -> {
            okhttp3.Request.Builder var176 = new okhttp3.Request.Builder().url(url$iv);
            ApiClient var40 = this_$iv;
            Object var45 = localVariableConfig.getBody();
            okhttp3.Request.Builder var22 = var176;
            int $i$f$requestBody = 0;
            RequestBody var177;
            if (var45 instanceof File) {
               var177 = RequestBody.Companion.create((File)var45, MediaType.Companion.parse(contentType$iv));
            } else if (Intrinsics.areEqual(contentType$iv, "multipart/form-data")) {
               okhttp3.MultipartBody.Builder var59 = new okhttp3.MultipartBody.Builder().setType(MultipartBody.FORM);
               okhttp3.MultipartBody.Builder $this$requestBody_u24lambda_u2d1$iv$iv = var59;
               int $i$a$$apply$ApiClient$requestBody$1$iv$iv = 0;
               Intrinsics.checkNotNull(var45, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var45;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var123 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$1$1$iv$iv = 0;
                  String key$iv$iv = (String)var123.getKey();
                  Object value$iv$iv = var123.getValue();
                  if (value$iv$iv instanceof File) {
                     Headers.Companion var179 = Headers.Companion;
                     String[] fileMediaType$iv$iv = new String[]{
                        "Content-Disposition", "form-data; name=\"" + key$iv$iv + "\"; filename=\"" + ((File)value$iv$iv).getName() + "\""
                     };
                     Headers partHeaders$iv$iv = var179.of(fileMediaType$iv$iv);
                     MediaType fileMediaType$iv$iv = MediaType.Companion.parse(ApiClient.access$guessContentTypeFromFile(var40, (File)value$iv$iv));
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(partHeaders$iv$iv, RequestBody.Companion.create((File)value$iv$iv, fileMediaType$iv$iv));
                  } else {
                     Headers.Companion var180 = Headers.Companion;
                     String[] var152 = new String[]{"Content-Disposition", "form-data; name=\"" + key$iv$iv + "\""};
                     Headers partHeaders$iv$iv = var180.of(var152);
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(
                        partHeaders$iv$iv, RequestBody.Companion.create(ApiClient.access$parameterToString(var40, value$iv$iv), null)
                     );
                  }
               }

               var177 = var59.build();
            } else if (!Intrinsics.areEqual(contentType$iv, "application/x-www-form-urlencoded")) {
               if (!Intrinsics.areEqual(contentType$iv, "application/json")
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api+json", false, 2, null)
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api.v2+json", false, 2, null)) {
                  if (Intrinsics.areEqual(contentType$iv, "application/xml")) {
                     throw new UnsupportedOperationException("xml not currently supported.");
                  }

                  throw new UnsupportedOperationException("requestBody currently only supports JSON body and File body.");
               }

               RequestBody.Companion var178 = RequestBody.Companion;
               var10001 = _MoshiKotlinExtensionsKt.<Object>adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(Bes2Challenge.class)).toJson(var45);
               Intrinsics.checkNotNullExpressionValue(var10001, "moshi.adapter<T>(kotlin.\u2026eOf<T>()).toJson(content)");
               var177 = var178.create(var10001, MediaType.Companion.parse(contentType$iv));
            } else {
               okhttp3.FormBody.Builder var58 = new okhttp3.FormBody.Builder();
               okhttp3.FormBody.Builder $this$requestBody_u24lambda_u2d3$iv$iv = var58;
               int $i$a$$apply$ApiClient$requestBody$2$iv$iv = 0;
               Intrinsics.checkNotNull(var45, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var45;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var23 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$2$1$iv$iv = 0;
                  String key$iv$iv = (String)var23.getKey();
                  Object value$iv$iv = var23.getValue();
                  $this$requestBody_u24lambda_u2d3$iv$iv.add(key$iv$iv, ApiClient.access$parameterToString(var40, value$iv$iv));
               }

               var177 = var58.build();
            }

            yield var22.post(var177);
         }
         case 7 -> new okhttp3.Request.Builder().url(url$iv).method("OPTIONS", null);
         default -> throw new NoWhenBranchMatchedException();
      };
      okhttp3.Request.Builder $this$request_u24lambda_u2d16$iv = var36;
      int $i$a$$apply$ApiClient$request$request$1$iv = 0;
      Map $this$forEach$iv$ivx = headers$ivx;
      int $i$f$forEachx = 0;

      for (Entry element$iv$iv : $this$forEach$iv$ivx.entrySet()) {
         Entry header$iv = element$iv$iv;
         int $i$a$$forEach$ApiClient$request$request$1$1$iv = 0;
         $this$request_u24lambda_u2d16$iv.addHeader((String)header$iv.getKey(), (String)header$iv.getValue());
      }

      label243: {
         Request request$iv = var36.build();
         response$iv = ApiClient.Companion.getClient().newCall(request$iv).execute();
         var172 = KotlinBruecke.Response_header$default(response$iv, "Content-Type", null, 2, null);
         if (var172 != null) {
            var172 = KotlinBruecke.StringsKt_substringBefore$default(var172, ";", null, 2, null);
            if (var172 != null) {
               String var56 = var172;
               Locale var199 = Locale.getDefault();
               Intrinsics.checkNotNullExpressionValue(var199, "getDefault()");
               var198 = var56.toLowerCase(var199);
               Intrinsics.checkNotNullExpressionValue(var198, "this as java.lang.String).toLowerCase(locale)");
               break label243;
            }
         }

         var198 = null;
      }

      String accept$iv = var198;
      ApiInfrastructureResponse var200;
      if (response$iv.isRedirect()) {
         var200 = new Redirection(response$iv.code(), response$iv.headers().toMultimap());
      } else if (ResponseExtensionsKt.isInformational(response$iv)) {
         var200 = new Informational(response$iv.message(), response$iv.code(), response$iv.headers().toMultimap());
      } else if (response$iv.isSuccessful()) {
         Success var201;
         ResponseBody body$iv$iv = response$iv.body();
         $i$f$forEachx = 0;
         Object var10002;
         if (body$iv$iv == null) {
            var10002 = null;
         } else if (Intrinsics.areEqual(Bes2Response.class, File.class)) {
            File f$iv$iv = Files.createTempFile("tmp.com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage", null).toFile();
            f$iv$iv.deleteOnExit();
            body$iv$iv.byteStream().transferTo(Files.newOutputStream(f$iv$iv.toPath()));
            var10002 = (Bes2Response)f$iv$iv;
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

               var10002 = _MoshiKotlinExtensionsKt.adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(Bes2Response.class)).fromJson(bodyContent$iv$iv);
            }
         }

         var201 = new Success(var10002, response$iv.code(), response$iv.headers().toMultimap());
         var200 = var201;
      } else if (ResponseExtensionsKt.isClientError(response$iv)) {
         ResponseBody var10003 = response$iv.body();
         var200 = new ClientError(response$iv.message(), var10003 != null ? var10003.string() : null, response$iv.code(), response$iv.headers().toMultimap());
      } else {
         ResponseBody var206 = response$iv.body();
         var200 = new ServerError(response$iv.message(), var206 != null ? var206.string() : null, response$iv.code(), response$iv.headers().toMultimap());
      }

      return var200;
   }

   @NotNull
   public final RequestConfig<Bes2Challenge> challengeResponsePostRequestConfig(@NotNull Bes2Challenge bes2Challenge) {
      Intrinsics.checkNotNullParameter(bes2Challenge, "bes2Challenge");
      Bes2Challenge localVariableBody = bes2Challenge;
      Map localVariableQuery = new LinkedHashMap();
      Map localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "application/json");
      localVariableHeaders.put("Content-Type", "application/json");
      RequestMethod var5 = RequestMethod.POST;
      return new RequestConfig<>(var5, "/challenge-response", localVariableHeaders, localVariableQuery, localVariableBody);
   }

   @NotNull
   public final IssueCertificateResponse renewCertificatePost(@NotNull InlineObject2 inlineObject2) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(inlineObject2, "inlineObject2");
      ApiInfrastructureResponse localVarResponse = this.renewCertificatePostWithHttpInfo(inlineObject2);
      switch (PublicApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage.infrastructure.Success<*>"
            );
            Object var6 = ((Success)localVarResponse).getData();
            Intrinsics.checkNotNull(
               var6, "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.kms.modelPackage.IssueCertificateResponse"
            );
            return (IssueCertificateResponse)var6;
         case 2:
            throw new UnsupportedOperationException("Client does not support Informational responses.");
         case 3:
            throw new UnsupportedOperationException("Client does not support Redirection responses.");
         case 4:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage.infrastructure.ClientError<*>"
            );
            ClientError localVarError = (ClientError)localVarResponse;
            ClientException var5;
            int var7 = localVarError.getStatusCode();
            String var8 = localVarError.getMessage();
            if (var8 == null) {
               var8 = "";
            }

            var5 = new ClientException("Client error : " + var7 + " " + var8, localVarError.getStatusCode(), localVarResponse);
            throw var5;
         case 5:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage.infrastructure.ServerError<*>"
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
   public final ApiInfrastructureResponse<IssueCertificateResponse> renewCertificatePostWithHttpInfo(@NotNull InlineObject2 inlineObject2) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(inlineObject2, "inlineObject2");
      RequestConfig localVariableConfig = this.renewCertificatePostRequestConfig(inlineObject2);
      ApiClient this_$iv = this;
      int $i$f$request = 0;
      HttpUrl var10000 = HttpUrl.Companion.parse(this_$iv.getBaseUrl());
      if (var10000 == null) {
         throw new IllegalStateException("baseUrl is invalid.");
      }

      HttpUrl httpUrl$iv = var10000;
      ApiClient.access$updateAuthParams(this_$iv, localVariableConfig);
      Builder var169 = httpUrl$iv.newBuilder();
      String var10001 = localVariableConfig.getPath();
      char[] headers$iv = new char[]{'/'};
      Builder var29 = var169.addPathSegments(StringsKt.trimStart(var10001, headers$iv));
      Builder $this$request_u24lambda_u2d14$iv = var29;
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
            $this$request_u24lambda_u2d14$iv.addQueryParameter((String)query$iv.getKey(), queryValue$iv);
         }
      }

      HttpUrl url$iv = var29.build();
      CharSequence var30 = localVariableConfig.getHeaders().get("Content-Type");
      if (var30 == null || var30.length() == 0) {
         localVariableConfig.getHeaders().put("Content-Type", "application/json");
      }

      CharSequence var31 = localVariableConfig.getHeaders().get("Accept");
      if (var31 == null || var31.length() == 0) {
         localVariableConfig.getHeaders().put("Accept", "application/json");
      }

      Map headers$ivx = localVariableConfig.getHeaders();
      String var170 = (String)headers$ivx.get("Content-Type");
      if (var170 == null) {
         var170 = "";
      }

      if (Intrinsics.areEqual(var170, "")) {
         throw new IllegalStateException("Missing Content-Type header. This is required.");
      }

      String var171 = (String)headers$ivx.get("Accept");
      if (var171 == null) {
         var171 = "";
      }

      if (Intrinsics.areEqual(var171, "")) {
         throw new IllegalStateException("Missing Accept header. This is required.");
      }

      Object var172;
      Intrinsics.checkNotNull(var172, "null cannot be cast to non-null type kotlin.String");
      String var34 = KotlinBruecke.StringsKt_substringBefore$default(var172, ";", null, 2, null);
      Intrinsics.checkNotNullExpressionValue(var172, "getDefault()");
      Intrinsics.checkNotNullExpressionValue(var172, "this as java.lang.String).toLowerCase(locale)");
      String contentType$iv = (String)var172;

      headers$ivx.get("Content-Type");
      var34.toLowerCase(Locale.getDefault());
      okhttp3.Request.Builder var36 = switch (ApiClient.WhenMappings.$EnumSwitchMapping$0[localVariableConfig.getMethod().ordinal()]) {
         case 1 -> {
            okhttp3.Request.Builder var191 = new okhttp3.Request.Builder().url(url$iv);
            ApiClient var43 = this_$iv;
            Object var48 = localVariableConfig.getBody();
            okhttp3.Request.Builder var122 = var191;
            int $i$f$requestBody = 0;
            RequestBody var192;
            if (var48 instanceof File) {
               var192 = RequestBody.Companion.create((File)var48, MediaType.Companion.parse(contentType$iv));
            } else if (Intrinsics.areEqual(contentType$iv, "multipart/form-data")) {
               okhttp3.MultipartBody.Builder var65 = new okhttp3.MultipartBody.Builder().setType(MultipartBody.FORM);
               okhttp3.MultipartBody.Builder $this$requestBody_u24lambda_u2d1$iv$iv = var65;
               int $i$a$$apply$ApiClient$requestBody$1$iv$iv = 0;
               Intrinsics.checkNotNull(var48, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var48;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var129 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$1$1$iv$iv = 0;
                  String key$iv$iv = (String)var129.getKey();
                  Object value$iv$iv = var129.getValue();
                  if (value$iv$iv instanceof File) {
                     Headers.Companion var194 = Headers.Companion;
                     String[] var159 = new String[]{
                        "Content-Disposition", "form-data; name=\"" + key$iv$iv + "\"; filename=\"" + ((File)value$iv$iv).getName() + "\""
                     };
                     Headers partHeaders$iv$iv = var194.of(var159);
                     MediaType fileMediaType$iv$iv = MediaType.Companion.parse(ApiClient.access$guessContentTypeFromFile(var43, (File)value$iv$iv));
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(partHeaders$iv$iv, RequestBody.Companion.create((File)value$iv$iv, fileMediaType$iv$iv));
                  } else {
                     Headers.Companion var195 = Headers.Companion;
                     String[] var161 = new String[]{"Content-Disposition", "form-data; name=\"" + key$iv$iv + "\""};
                     Headers partHeaders$iv$iv = var195.of(var161);
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(
                        partHeaders$iv$iv, RequestBody.Companion.create(ApiClient.access$parameterToString(var43, value$iv$iv), null)
                     );
                  }
               }

               var192 = var65.build();
            } else if (!Intrinsics.areEqual(contentType$iv, "application/x-www-form-urlencoded")) {
               if (!Intrinsics.areEqual(contentType$iv, "application/json")
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api+json", false, 2, null)
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api.v2+json", false, 2, null)) {
                  if (Intrinsics.areEqual(contentType$iv, "application/xml")) {
                     throw new UnsupportedOperationException("xml not currently supported.");
                  }

                  throw new UnsupportedOperationException("requestBody currently only supports JSON body and File body.");
               }

               RequestBody.Companion var193 = RequestBody.Companion;
               var10001 = _MoshiKotlinExtensionsKt.<Object>adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(InlineObject2.class)).toJson(var48);
               Intrinsics.checkNotNullExpressionValue(var10001, "moshi.adapter<T>(kotlin.\u2026eOf<T>()).toJson(content)");
               var192 = var193.create(var10001, MediaType.Companion.parse(contentType$iv));
            } else {
               okhttp3.FormBody.Builder var64 = new okhttp3.FormBody.Builder();
               okhttp3.FormBody.Builder $this$requestBody_u24lambda_u2d3$iv$iv = var64;
               int $i$a$$apply$ApiClient$requestBody$2$iv$iv = 0;
               Intrinsics.checkNotNull(var48, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var48;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var128 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$2$1$iv$iv = 0;
                  String key$iv$iv = (String)var128.getKey();
                  Object value$iv$iv = var128.getValue();
                  $this$requestBody_u24lambda_u2d3$iv$iv.add(key$iv$iv, ApiClient.access$parameterToString(var43, value$iv$iv));
               }

               var192 = var64.build();
            }

            yield var122.delete(var192);
         }
         case 2 -> new okhttp3.Request.Builder().url(url$iv);
         case 3 -> new okhttp3.Request.Builder().url(url$iv).head();
         case 4 -> {
            okhttp3.Request.Builder var186 = new okhttp3.Request.Builder().url(url$iv);
            ApiClient var42 = this_$iv;
            Object var47 = localVariableConfig.getBody();
            okhttp3.Request.Builder var121 = var186;
            int $i$f$requestBody = 0;
            RequestBody var187;
            if (var47 instanceof File) {
               var187 = RequestBody.Companion.create((File)var47, MediaType.Companion.parse(contentType$iv));
            } else if (Intrinsics.areEqual(contentType$iv, "multipart/form-data")) {
               okhttp3.MultipartBody.Builder var63 = new okhttp3.MultipartBody.Builder().setType(MultipartBody.FORM);
               okhttp3.MultipartBody.Builder $this$requestBody_u24lambda_u2d1$iv$iv = var63;
               int $i$a$$apply$ApiClient$requestBody$1$iv$iv = 0;
               Intrinsics.checkNotNull(var47, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var47;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var127 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$1$1$iv$iv = 0;
                  String key$iv$iv = (String)var127.getKey();
                  Object value$iv$iv = var127.getValue();
                  if (value$iv$iv instanceof File) {
                     Headers.Companion var189 = Headers.Companion;
                     String[] var156 = new String[]{
                        "Content-Disposition", "form-data; name=\"" + key$iv$iv + "\"; filename=\"" + ((File)value$iv$iv).getName() + "\""
                     };
                     Headers partHeaders$iv$iv = var189.of(var156);
                     MediaType fileMediaType$iv$iv = MediaType.Companion.parse(ApiClient.access$guessContentTypeFromFile(var42, (File)value$iv$iv));
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(partHeaders$iv$iv, RequestBody.Companion.create((File)value$iv$iv, fileMediaType$iv$iv));
                  } else {
                     Headers.Companion var190 = Headers.Companion;
                     String[] var158 = new String[]{"Content-Disposition", "form-data; name=\"" + key$iv$iv + "\""};
                     Headers partHeaders$iv$iv = var190.of(var158);
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(
                        partHeaders$iv$iv, RequestBody.Companion.create(ApiClient.access$parameterToString(var42, value$iv$iv), null)
                     );
                  }
               }

               var187 = var63.build();
            } else if (!Intrinsics.areEqual(contentType$iv, "application/x-www-form-urlencoded")) {
               if (!Intrinsics.areEqual(contentType$iv, "application/json")
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api+json", false, 2, null)
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api.v2+json", false, 2, null)) {
                  if (Intrinsics.areEqual(contentType$iv, "application/xml")) {
                     throw new UnsupportedOperationException("xml not currently supported.");
                  }

                  throw new UnsupportedOperationException("requestBody currently only supports JSON body and File body.");
               }

               RequestBody.Companion var188 = RequestBody.Companion;
               var10001 = _MoshiKotlinExtensionsKt.<Object>adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(InlineObject2.class)).toJson(var47);
               Intrinsics.checkNotNullExpressionValue(var10001, "moshi.adapter<T>(kotlin.\u2026eOf<T>()).toJson(content)");
               var187 = var188.create(var10001, MediaType.Companion.parse(contentType$iv));
            } else {
               okhttp3.FormBody.Builder var62 = new okhttp3.FormBody.Builder();
               okhttp3.FormBody.Builder $this$requestBody_u24lambda_u2d3$iv$iv = var62;
               int $i$a$$apply$ApiClient$requestBody$2$iv$iv = 0;
               Intrinsics.checkNotNull(var47, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var47;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var126 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$2$1$iv$iv = 0;
                  String key$iv$iv = (String)var126.getKey();
                  Object value$iv$iv = var126.getValue();
                  $this$requestBody_u24lambda_u2d3$iv$iv.add(key$iv$iv, ApiClient.access$parameterToString(var42, value$iv$iv));
               }

               var187 = var62.build();
            }

            yield var121.patch(var187);
         }
         case 5 -> {
            okhttp3.Request.Builder var181 = new okhttp3.Request.Builder().url(url$iv);
            ApiClient var41 = this_$iv;
            Object var46 = localVariableConfig.getBody();
            okhttp3.Request.Builder var120 = var181;
            int $i$f$requestBody = 0;
            RequestBody var182;
            if (var46 instanceof File) {
               var182 = RequestBody.Companion.create((File)var46, MediaType.Companion.parse(contentType$iv));
            } else if (Intrinsics.areEqual(contentType$iv, "multipart/form-data")) {
               okhttp3.MultipartBody.Builder var61 = new okhttp3.MultipartBody.Builder().setType(MultipartBody.FORM);
               okhttp3.MultipartBody.Builder $this$requestBody_u24lambda_u2d1$iv$iv = var61;
               int $i$a$$apply$ApiClient$requestBody$1$iv$iv = 0;
               Intrinsics.checkNotNull(var46, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var46;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var125 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$1$1$iv$iv = 0;
                  String key$iv$iv = (String)var125.getKey();
                  Object value$iv$iv = var125.getValue();
                  if (value$iv$iv instanceof File) {
                     Headers.Companion var184 = Headers.Companion;
                     String[] var153 = new String[]{
                        "Content-Disposition", "form-data; name=\"" + key$iv$iv + "\"; filename=\"" + ((File)value$iv$iv).getName() + "\""
                     };
                     Headers partHeaders$iv$iv = var184.of(var153);
                     MediaType fileMediaType$iv$iv = MediaType.Companion.parse(ApiClient.access$guessContentTypeFromFile(var41, (File)value$iv$iv));
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(partHeaders$iv$iv, RequestBody.Companion.create((File)value$iv$iv, fileMediaType$iv$iv));
                  } else {
                     Headers.Companion var185 = Headers.Companion;
                     String[] var155 = new String[]{"Content-Disposition", "form-data; name=\"" + key$iv$iv + "\""};
                     Headers partHeaders$iv$iv = var185.of(var155);
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(
                        partHeaders$iv$iv, RequestBody.Companion.create(ApiClient.access$parameterToString(var41, value$iv$iv), null)
                     );
                  }
               }

               var182 = var61.build();
            } else if (!Intrinsics.areEqual(contentType$iv, "application/x-www-form-urlencoded")) {
               if (!Intrinsics.areEqual(contentType$iv, "application/json")
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api+json", false, 2, null)
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api.v2+json", false, 2, null)) {
                  if (Intrinsics.areEqual(contentType$iv, "application/xml")) {
                     throw new UnsupportedOperationException("xml not currently supported.");
                  }

                  throw new UnsupportedOperationException("requestBody currently only supports JSON body and File body.");
               }

               RequestBody.Companion var183 = RequestBody.Companion;
               var10001 = _MoshiKotlinExtensionsKt.<Object>adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(InlineObject2.class)).toJson(var46);
               Intrinsics.checkNotNullExpressionValue(var10001, "moshi.adapter<T>(kotlin.\u2026eOf<T>()).toJson(content)");
               var182 = var183.create(var10001, MediaType.Companion.parse(contentType$iv));
            } else {
               okhttp3.FormBody.Builder var60 = new okhttp3.FormBody.Builder();
               okhttp3.FormBody.Builder $this$requestBody_u24lambda_u2d3$iv$iv = var60;
               int $i$a$$apply$ApiClient$requestBody$2$iv$iv = 0;
               Intrinsics.checkNotNull(var46, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var46;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var124 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$2$1$iv$iv = 0;
                  String key$iv$iv = (String)var124.getKey();
                  Object value$iv$iv = var124.getValue();
                  $this$requestBody_u24lambda_u2d3$iv$iv.add(key$iv$iv, ApiClient.access$parameterToString(var41, value$iv$iv));
               }

               var182 = var60.build();
            }

            yield var120.put(var182);
         }
         case 6 -> {
            okhttp3.Request.Builder var176 = new okhttp3.Request.Builder().url(url$iv);
            ApiClient var40 = this_$iv;
            Object var45 = localVariableConfig.getBody();
            okhttp3.Request.Builder var22 = var176;
            int $i$f$requestBody = 0;
            RequestBody var177;
            if (var45 instanceof File) {
               var177 = RequestBody.Companion.create((File)var45, MediaType.Companion.parse(contentType$iv));
            } else if (Intrinsics.areEqual(contentType$iv, "multipart/form-data")) {
               okhttp3.MultipartBody.Builder var59 = new okhttp3.MultipartBody.Builder().setType(MultipartBody.FORM);
               okhttp3.MultipartBody.Builder $this$requestBody_u24lambda_u2d1$iv$iv = var59;
               int $i$a$$apply$ApiClient$requestBody$1$iv$iv = 0;
               Intrinsics.checkNotNull(var45, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var45;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var123 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$1$1$iv$iv = 0;
                  String key$iv$iv = (String)var123.getKey();
                  Object value$iv$iv = var123.getValue();
                  if (value$iv$iv instanceof File) {
                     Headers.Companion var179 = Headers.Companion;
                     String[] fileMediaType$iv$iv = new String[]{
                        "Content-Disposition", "form-data; name=\"" + key$iv$iv + "\"; filename=\"" + ((File)value$iv$iv).getName() + "\""
                     };
                     Headers partHeaders$iv$iv = var179.of(fileMediaType$iv$iv);
                     MediaType fileMediaType$iv$iv = MediaType.Companion.parse(ApiClient.access$guessContentTypeFromFile(var40, (File)value$iv$iv));
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(partHeaders$iv$iv, RequestBody.Companion.create((File)value$iv$iv, fileMediaType$iv$iv));
                  } else {
                     Headers.Companion var180 = Headers.Companion;
                     String[] var152 = new String[]{"Content-Disposition", "form-data; name=\"" + key$iv$iv + "\""};
                     Headers partHeaders$iv$iv = var180.of(var152);
                     $this$requestBody_u24lambda_u2d1$iv$iv.addPart(
                        partHeaders$iv$iv, RequestBody.Companion.create(ApiClient.access$parameterToString(var40, value$iv$iv), null)
                     );
                  }
               }

               var177 = var59.build();
            } else if (!Intrinsics.areEqual(contentType$iv, "application/x-www-form-urlencoded")) {
               if (!Intrinsics.areEqual(contentType$iv, "application/json")
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api+json", false, 2, null)
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType$iv, "application/vnd.api.v2+json", false, 2, null)) {
                  if (Intrinsics.areEqual(contentType$iv, "application/xml")) {
                     throw new UnsupportedOperationException("xml not currently supported.");
                  }

                  throw new UnsupportedOperationException("requestBody currently only supports JSON body and File body.");
               }

               RequestBody.Companion var178 = RequestBody.Companion;
               var10001 = _MoshiKotlinExtensionsKt.<Object>adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(InlineObject2.class)).toJson(var45);
               Intrinsics.checkNotNullExpressionValue(var10001, "moshi.adapter<T>(kotlin.\u2026eOf<T>()).toJson(content)");
               var177 = var178.create(var10001, MediaType.Companion.parse(contentType$iv));
            } else {
               okhttp3.FormBody.Builder var58 = new okhttp3.FormBody.Builder();
               okhttp3.FormBody.Builder $this$requestBody_u24lambda_u2d3$iv$iv = var58;
               int $i$a$$apply$ApiClient$requestBody$2$iv$iv = 0;
               Intrinsics.checkNotNull(var45, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv$iv = (Map)var45;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv$iv : $this$forEach$iv$iv$iv.entrySet()) {
                  Entry var23 = element$iv$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$2$1$iv$iv = 0;
                  String key$iv$iv = (String)var23.getKey();
                  Object value$iv$iv = var23.getValue();
                  $this$requestBody_u24lambda_u2d3$iv$iv.add(key$iv$iv, ApiClient.access$parameterToString(var40, value$iv$iv));
               }

               var177 = var58.build();
            }

            yield var22.post(var177);
         }
         case 7 -> new okhttp3.Request.Builder().url(url$iv).method("OPTIONS", null);
         default -> throw new NoWhenBranchMatchedException();
      };
      okhttp3.Request.Builder $this$request_u24lambda_u2d16$iv = var36;
      int $i$a$$apply$ApiClient$request$request$1$iv = 0;
      Map $this$forEach$iv$ivx = headers$ivx;
      int $i$f$forEachx = 0;

      for (Entry element$iv$iv : $this$forEach$iv$ivx.entrySet()) {
         Entry header$iv = element$iv$iv;
         int $i$a$$forEach$ApiClient$request$request$1$1$iv = 0;
         $this$request_u24lambda_u2d16$iv.addHeader((String)header$iv.getKey(), (String)header$iv.getValue());
      }

      label243: {
         Request request$iv = var36.build();
         response$iv = ApiClient.Companion.getClient().newCall(request$iv).execute();
         var172 = KotlinBruecke.Response_header$default(response$iv, "Content-Type", null, 2, null);
         if (var172 != null) {
            var172 = KotlinBruecke.StringsKt_substringBefore$default(var172, ";", null, 2, null);
            if (var172 != null) {
               String var56 = var172;
               Locale var199 = Locale.getDefault();
               Intrinsics.checkNotNullExpressionValue(var199, "getDefault()");
               var198 = var56.toLowerCase(var199);
               Intrinsics.checkNotNullExpressionValue(var198, "this as java.lang.String).toLowerCase(locale)");
               break label243;
            }
         }

         var198 = null;
      }

      String accept$iv = var198;
      ApiInfrastructureResponse var200;
      if (response$iv.isRedirect()) {
         var200 = new Redirection(response$iv.code(), response$iv.headers().toMultimap());
      } else if (ResponseExtensionsKt.isInformational(response$iv)) {
         var200 = new Informational(response$iv.message(), response$iv.code(), response$iv.headers().toMultimap());
      } else if (response$iv.isSuccessful()) {
         Success var201;
         ResponseBody body$iv$iv = response$iv.body();
         $i$f$forEachx = 0;
         Object var10002;
         if (body$iv$iv == null) {
            var10002 = null;
         } else if (Intrinsics.areEqual(IssueCertificateResponse.class, File.class)) {
            File f$iv$iv = Files.createTempFile("tmp.com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage", null).toFile();
            f$iv$iv.deleteOnExit();
            body$iv$iv.byteStream().transferTo(Files.newOutputStream(f$iv$iv.toPath()));
            var10002 = (IssueCertificateResponse)f$iv$iv;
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

               var10002 = _MoshiKotlinExtensionsKt.adapter(Serializer.getMoshi(), Reflection.nullableTypeOf(IssueCertificateResponse.class))
                  .fromJson(bodyContent$iv$iv);
            }
         }

         var201 = new Success(var10002, response$iv.code(), response$iv.headers().toMultimap());
         var200 = var201;
      } else if (ResponseExtensionsKt.isClientError(response$iv)) {
         ResponseBody var10003 = response$iv.body();
         var200 = new ClientError(response$iv.message(), var10003 != null ? var10003.string() : null, response$iv.code(), response$iv.headers().toMultimap());
      } else {
         ResponseBody var206 = response$iv.body();
         var200 = new ServerError(response$iv.message(), var206 != null ? var206.string() : null, response$iv.code(), response$iv.headers().toMultimap());
      }

      return var200;
   }

   @NotNull
   public final RequestConfig<InlineObject2> renewCertificatePostRequestConfig(@NotNull InlineObject2 inlineObject2) {
      Intrinsics.checkNotNullParameter(inlineObject2, "inlineObject2");
      InlineObject2 localVariableBody = inlineObject2;
      Map localVariableQuery = new LinkedHashMap();
      Map localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "application/json");
      localVariableHeaders.put("Content-Type", "application/json");
      RequestMethod var5 = RequestMethod.POST;
      return new RequestConfig<>(var5, "/renew-certificate", localVariableHeaders, localVariableQuery, localVariableBody);
   }

   public PublicApi() {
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
            "Lcom/bosch/ebike/diagnostic/communication/obc/kms/apiPackage/PublicApi$Companion;",
            "",
            "()V",
            "defaultBasePath",
            "",
            "getDefaultBasePath$annotations",
            "getDefaultBasePath",
            "()Ljava/lang/String;",
            "defaultBasePath$delegate",
            "Lkotlin/Lazy;",
            "bdp-obc-kms-client"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final String getDefaultBasePath() {
         Lazy var1 = PublicApi.access$getDefaultBasePath$delegate$cp();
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
      public static final PublicApi.Companion$defaultBasePath$2 INSTANCE = new PublicApi.Companion$defaultBasePath$2();

      Companion$defaultBasePath$2() {
         super(0);
      }

      public final String invoke() {
         return System.getProperties()
            .getProperty("com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage.baseUrl", "https://api.connected-biking.cloud/kms-facade");
      }
   }
}
