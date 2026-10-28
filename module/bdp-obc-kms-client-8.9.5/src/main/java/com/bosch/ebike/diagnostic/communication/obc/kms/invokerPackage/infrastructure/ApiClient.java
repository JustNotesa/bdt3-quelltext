package com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage.infrastructure;

import com.squareup.moshi.Moshi;
import com.squareup.moshi._MoshiKotlinExtensionsKt;
import java.io.File;
import java.net.URLConnection;
import java.nio.file.Files;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.time.OffsetTime;
import java.util.Date;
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
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import okhttp3.OkHttpClient.Builder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0016\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0004J\u0012\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0004J\"\u0010\f\u001a\u00020\u0003\"\n\b\u0000\u0010\r\u0018\u0001*\u00020\u00012\u0006\u0010\u000b\u001a\u0002H\rH\u0084\b\u00a2\u0006\u0002\u0010\u000eJ/\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H\r0\u0010\"\u0006\b\u0000\u0010\u0011\u0018\u0001\"\u0006\b\u0001\u0010\r\u0018\u00012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00110\u0013H\u0084\bJ(\u0010\u0014\u001a\u00020\u0015\"\u0006\b\u0000\u0010\r\u0018\u00012\u0006\u0010\u0016\u001a\u0002H\r2\b\b\u0002\u0010\u0017\u001a\u00020\u0003H\u0084\b\u00a2\u0006\u0002\u0010\u0018J.\u0010\u0019\u001a\u0004\u0018\u0001H\r\"\u0006\b\u0000\u0010\r\u0018\u00012\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003H\u0084\b\u00a2\u0006\u0002\u0010\u001cJ\u001c\u0010\u001d\u001a\u00020\u001e\"\u0004\b\u0000\u0010\r2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\r0\u0013H\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006 ",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/kms/invokerPackage/infrastructure/ApiClient;",
         "",
         "baseUrl",
         "",
         "(Ljava/lang/String;)V",
         "getBaseUrl",
         "()Ljava/lang/String;",
         "guessContentTypeFromFile",
         "file",
         "Ljava/io/File;",
         "parameterToString",
         "value",
         "parseDateToQueryString",
         "T",
         "(Ljava/lang/Object;)Ljava/lang/String;",
         "request",
         "Lcom/bosch/ebike/diagnostic/communication/obc/kms/invokerPackage/infrastructure/ApiInfrastructureResponse;",
         "I",
         "requestConfig",
         "Lcom/bosch/ebike/diagnostic/communication/obc/kms/invokerPackage/infrastructure/RequestConfig;",
         "requestBody",
         "Lokhttp3/RequestBody;",
         "content",
         "mediaType",
         "(Ljava/lang/Object;Ljava/lang/String;)Lokhttp3/RequestBody;",
         "responseBody",
         "body",
         "Lokhttp3/ResponseBody;",
         "(Lokhttp3/ResponseBody;Ljava/lang/String;)Ljava/lang/Object;",
         "updateAuthParams",
         "",
         "Companion",
         "bdp-obc-kms-client"
   }
)
public class ApiClient {
   @NotNull
   public static final ApiClient.Companion Companion = new ApiClient.Companion(null);
   @NotNull
   private final String baseUrl;
   @NotNull
   protected static final String ContentType = "Content-Type";
   @NotNull
   protected static final String Accept = "Accept";
   @NotNull
   protected static final String Authorization = "Authorization";
   @NotNull
   protected static final String JsonMediaType = "application/json";
   @NotNull
   protected static final String VendorSpecificJsonMediaType = "application/vnd.api+json";
   @NotNull
   protected static final String VendorSpecificJsonMediaTypeV2 = "application/vnd.api.v2+json";
   @NotNull
   protected static final String FormDataMediaType = "multipart/form-data";
   @NotNull
   protected static final String FormUrlEncMediaType = "application/x-www-form-urlencoded";
   @NotNull
   protected static final String XmlMediaType = "application/xml";
   @NotNull
   private static final Map<String, String> apiKey = new LinkedHashMap<>();
   @NotNull
   private static final Map<String, String> apiKeyPrefix = new LinkedHashMap<>();
   @Nullable
   private static String username;
   @Nullable
   private static String password;
   @Nullable
   private static String accessToken;
   @NotNull
   private static final Lazy<OkHttpClient> client$delegate = LazyKt.lazy(ApiClient.Companion$client$2.INSTANCE);
   @NotNull
   private static final Builder builder = new Builder();

   public ApiClient(@NotNull String baseUrl) {
      super();
      Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
      this.baseUrl = baseUrl;
   }

   @NotNull
   public final String getBaseUrl() {
      return this.baseUrl;
   }

   @NotNull
   protected final String guessContentTypeFromFile(@NotNull File file) {
      Intrinsics.checkNotNullParameter(file, "file");
      String contentType = URLConnection.guessContentTypeFromName(file.getName());
      String var10000 = contentType;
      if (contentType == null) {
         var10000 = "application/octet-stream";
      }

      return var10000;
   }

   protected final <T> RequestBody requestBody(T content, String mediaType) {
      Intrinsics.checkNotNullParameter(mediaType, "mediaType");
      int $i$f$requestBody = 0;
      RequestBody var10000;
      if (content instanceof File) {
         var10000 = RequestBody.Companion.create((File)content, MediaType.Companion.parse(mediaType));
      } else if (Intrinsics.areEqual(mediaType, "multipart/form-data")) {
         okhttp3.MultipartBody.Builder var4 = new okhttp3.MultipartBody.Builder().setType(MultipartBody.FORM);
         okhttp3.MultipartBody.Builder $this$requestBody_u24lambda_u2d1 = var4;
         int $i$a$$apply$ApiClient$requestBody$1 = 0;
         Intrinsics.checkNotNull(content, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
         Map $this$forEach$iv = (Map)content;
         int $i$f$forEach = 0;

         for (Entry element$iv : $this$forEach$iv.entrySet()) {
            Entry var11 = element$iv;
            int $i$a$$forEach$ApiClient$requestBody$1$1 = 0;
            String key = (String)var11.getKey();
            Object value = var11.getValue();
            if (value instanceof File) {
               Headers.Companion var31 = Headers.Companion;
               String[] fileMediaType = new String[]{"Content-Disposition", "form-data; name=\"" + key + "\"; filename=\"" + ((File)value).getName() + "\""};
               Headers partHeaders = var31.of(fileMediaType);
               MediaType fileMediaTypex = MediaType.Companion.parse(access$guessContentTypeFromFile(this, (File)value));
               $this$requestBody_u24lambda_u2d1.addPart(partHeaders, RequestBody.Companion.create((File)value, fileMediaTypex));
            } else {
               Headers.Companion var32 = Headers.Companion;
               String[] var29 = new String[]{"Content-Disposition", "form-data; name=\"" + key + "\""};
               Headers partHeaders = var32.of(var29);
               $this$requestBody_u24lambda_u2d1.addPart(partHeaders, RequestBody.Companion.create(access$parameterToString(this, value), null));
            }
         }

         var10000 = var4.build();
      } else if (Intrinsics.areEqual(mediaType, "application/x-www-form-urlencoded")) {
         okhttp3.FormBody.Builder var17 = new okhttp3.FormBody.Builder();
         okhttp3.FormBody.Builder $this$requestBody_u24lambda_u2d3 = var17;
         int $i$a$$apply$ApiClient$requestBody$2 = 0;
         Intrinsics.checkNotNull(content, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
         Map $this$forEach$iv = (Map)content;
         int $i$f$forEach = 0;

         for (Entry element$iv : $this$forEach$iv.entrySet()) {
            Entry var24 = element$iv;
            int $i$a$$forEach$ApiClient$requestBody$2$1 = 0;
            String key = (String)var24.getKey();
            Object value = var24.getValue();
            $this$requestBody_u24lambda_u2d3.add(key, access$parameterToString(this, value));
         }

         var10000 = var17.build();
      } else {
         if (!Intrinsics.areEqual(mediaType, "application/json")
            && !KotlinBruecke.StringsKt_startsWith$default(mediaType, "application/vnd.api+json", false, 2, null)
            && !KotlinBruecke.StringsKt_startsWith$default(mediaType, "application/vnd.api.v2+json", false, 2, null)) {
            if (Intrinsics.areEqual(mediaType, "application/xml")) {
               throw new UnsupportedOperationException("xml not currently supported.");
            }

            throw new UnsupportedOperationException("requestBody currently only supports JSON body and File body.");
         }

         RequestBody.Companion var33 = RequestBody.Companion;
         Moshi var10001 = Serializer.getMoshi();
         Intrinsics.reifiedOperationMarker(6, "T");
         String var34 = _MoshiKotlinExtensionsKt.<Object>adapter(var10001, null).toJson(content);
         Intrinsics.checkNotNullExpressionValue(var34, "moshi.adapter<T>(kotlin.\u2026eOf<T>()).toJson(content)");
         var10000 = var33.create(var34, MediaType.Companion.parse(mediaType));
      }

      return var10000;
   }

   public static RequestBody requestBody$default(ApiClient $this, Object content, String mediaType, int $i$f$requestBody, Object var4) {
      if (var4 != null) {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestBody");
      }

      if (($i$f$requestBody & 2) != 0) {
         mediaType = "application/json";
      }

      Intrinsics.checkNotNullParameter(mediaType, "mediaType");
      $i$f$requestBody = 0;
      RequestBody var10000;
      if (content instanceof File) {
         var10000 = RequestBody.Companion.create((File)content, MediaType.Companion.parse(mediaType));
      } else if (Intrinsics.areEqual(mediaType, "multipart/form-data")) {
         var4 = new okhttp3.MultipartBody.Builder().setType(MultipartBody.FORM);
         okhttp3.MultipartBody.Builder $this$requestBody_u24lambda_u2d1 = var4;
         int $i$a$$apply$ApiClient$requestBody$1 = 0;
         Intrinsics.checkNotNull(content, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
         Map $this$forEach$iv = (Map)content;
         int $i$f$forEach = 0;

         for (Entry element$iv : $this$forEach$iv.entrySet()) {
            Entry var11 = element$iv;
            int $i$a$$forEach$ApiClient$requestBody$1$1 = 0;
            String key = (String)var11.getKey();
            Object value = var11.getValue();
            if (value instanceof File) {
               Headers.Companion var33 = Headers.Companion;
               String[] fileMediaType = new String[]{"Content-Disposition", "form-data; name=\"" + key + "\"; filename=\"" + ((File)value).getName() + "\""};
               Headers partHeaders = var33.of(fileMediaType);
               MediaType fileMediaTypex = MediaType.Companion.parse(access$guessContentTypeFromFile($this, (File)value));
               $this$requestBody_u24lambda_u2d1.addPart(partHeaders, RequestBody.Companion.create((File)value, fileMediaTypex));
            } else {
               Headers.Companion var34 = Headers.Companion;
               String[] var31 = new String[]{"Content-Disposition", "form-data; name=\"" + key + "\""};
               Headers partHeaders = var34.of(var31);
               $this$requestBody_u24lambda_u2d1.addPart(partHeaders, RequestBody.Companion.create(access$parameterToString($this, value), null));
            }
         }

         var10000 = var4.build();
      } else if (Intrinsics.areEqual(mediaType, "application/x-www-form-urlencoded")) {
         okhttp3.FormBody.Builder var19 = new okhttp3.FormBody.Builder();
         okhttp3.FormBody.Builder $this$requestBody_u24lambda_u2d3 = var19;
         int $i$a$$apply$ApiClient$requestBody$2 = 0;
         Intrinsics.checkNotNull(content, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
         Map $this$forEach$iv = (Map)content;
         int $i$f$forEach = 0;

         for (Entry element$iv : $this$forEach$iv.entrySet()) {
            Entry var26 = element$iv;
            int $i$a$$forEach$ApiClient$requestBody$2$1 = 0;
            String key = (String)var26.getKey();
            Object value = var26.getValue();
            $this$requestBody_u24lambda_u2d3.add(key, access$parameterToString($this, value));
         }

         var10000 = var19.build();
      } else {
         if (!Intrinsics.areEqual(mediaType, "application/json")
            && !KotlinBruecke.StringsKt_startsWith$default(mediaType, "application/vnd.api+json", false, 2, null)
            && !KotlinBruecke.StringsKt_startsWith$default(mediaType, "application/vnd.api.v2+json", false, 2, null)) {
            if (Intrinsics.areEqual(mediaType, "application/xml")) {
               throw new UnsupportedOperationException("xml not currently supported.");
            }

            throw new UnsupportedOperationException("requestBody currently only supports JSON body and File body.");
         }

         RequestBody.Companion var35 = RequestBody.Companion;
         Moshi var10001 = Serializer.getMoshi();
         Intrinsics.reifiedOperationMarker(6, "T");
         String var36 = _MoshiKotlinExtensionsKt.<Object>adapter(var10001, null).toJson(content);
         Intrinsics.checkNotNullExpressionValue(var36, "moshi.adapter<T>(kotlin.\u2026eOf<T>()).toJson(content)");
         var10000 = var35.create(var36, MediaType.Companion.parse(mediaType));
      }

      return var10000;
   }

   protected final <T> T responseBody(ResponseBody body, String mediaType) {
      int $i$f$responseBody = 0;
      if (body == null) {
         return null;
      }

      Intrinsics.reifiedOperationMarker(4, "T");
      if (Intrinsics.areEqual(Object.class, File.class)) {
         File f = Files.createTempFile("tmp.com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage", null).toFile();
         f.deleteOnExit();
         body.byteStream().transferTo(Files.newOutputStream(f.toPath()));
         Intrinsics.reifiedOperationMarker(1, "T");
         return (T)f;
      }

      String bodyContent = body.string();
      if (bodyContent.length() == 0) {
         return null;
      }

      if (!Intrinsics.areEqual(mediaType, "application/json")
         && (mediaType != null ? !KotlinBruecke.StringsKt_startsWith$default(mediaType, "application/vnd.api+json", false, 2, null) : true)
         && (mediaType != null ? !KotlinBruecke.StringsKt_startsWith$default(mediaType, "application/vnd.api.v2+json", false, 2, null) : true)) {
         throw new UnsupportedOperationException("responseBody currently only supports JSON body.");
      }

      Moshi var10000 = Serializer.getMoshi();
      Intrinsics.reifiedOperationMarker(6, "T");
      return _MoshiKotlinExtensionsKt.<T>adapter(var10000, null).fromJson(bodyContent);
   }

   public static Object responseBody$default(ApiClient $this, ResponseBody body, String mediaType, int $i$f$responseBody, Object bodyContent) {
      if (f != null) {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: responseBody");
      }

      if (($i$f$responseBody & 2) != 0) {
         mediaType = "application/json";
      }

      $i$f$responseBody = 0;
      if (body == null) {
         return null;
      }

      Intrinsics.reifiedOperationMarker(4, "T");
      if (Intrinsics.areEqual(Object.class, File.class)) {
         f = Files.createTempFile("tmp.com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage", null).toFile();
         f.deleteOnExit();
         body.byteStream().transferTo(Files.newOutputStream(f.toPath()));
         Intrinsics.reifiedOperationMarker(1, "T");
         return f;
      }

      String bodyContentx = body.string();
      if (bodyContentx.length() == 0) {
         return null;
      }

      if (!Intrinsics.areEqual(mediaType, "application/json")
         && (mediaType != null ? !KotlinBruecke.StringsKt_startsWith$default(mediaType, "application/vnd.api+json", false, 2, null) : true)
         && (mediaType != null ? !KotlinBruecke.StringsKt_startsWith$default(mediaType, "application/vnd.api.v2+json", false, 2, null) : true)) {
         throw new UnsupportedOperationException("responseBody currently only supports JSON body.");
      }

      Moshi var10000 = Serializer.getMoshi();
      Intrinsics.reifiedOperationMarker(6, "T");
      return _MoshiKotlinExtensionsKt.adapter(var10000, null).fromJson(bodyContentx);
   }

   protected final <T> void updateAuthParams(@NotNull RequestConfig<T> requestConfig) {
      Intrinsics.checkNotNullParameter(requestConfig, "requestConfig");
      CharSequence var2 = requestConfig.getHeaders().get("Authorization");
      if (var2 == null || var2.length() == 0) {
         if (ApiClient.accessToken != null) {
            String accessToken = ApiClient.accessToken;
            int $i$a$$let$ApiClient$updateAuthParams$1 = 0;
            requestConfig.getHeaders().put("Authorization", "Bearer " + accessToken + " ");
         }
      }

      var2 = requestConfig.getHeaders().get("Authorization");
      if (var2 == null || var2.length() == 0) {
         if (ApiClient.accessToken != null) {
            String accessToken = ApiClient.accessToken;
            int $i$a$$let$ApiClient$updateAuthParams$2 = 0;
            requestConfig.getHeaders().put("Authorization", "Bearer " + accessToken + " ");
         }
      }

      var2 = requestConfig.getHeaders().get("Authorization");
      if (var2 == null || var2.length() == 0) {
         if (ApiClient.accessToken != null) {
            String accessToken = ApiClient.accessToken;
            int $i$a$$let$ApiClient$updateAuthParams$3 = 0;
            requestConfig.getHeaders().put("Authorization", "Bearer " + accessToken + " ");
         }
      }

      var2 = requestConfig.getHeaders().get("Authorization");
      if (var2 == null || var2.length() == 0) {
         if (ApiClient.accessToken != null) {
            String accessToken = ApiClient.accessToken;
            int $i$a$$let$ApiClient$updateAuthParams$4 = 0;
            requestConfig.getHeaders().put("Authorization", "Bearer " + accessToken + " ");
         }
      }

      var2 = requestConfig.getHeaders().get("Authorization");
      if (var2 == null || var2.length() == 0) {
         if (ApiClient.accessToken != null) {
            String accessToken = ApiClient.accessToken;
            int $i$a$$let$ApiClient$updateAuthParams$5 = 0;
            requestConfig.getHeaders().put("Authorization", "Bearer " + accessToken + " ");
         }
      }

      var2 = requestConfig.getHeaders().get("Authorization");
      if (var2 == null || var2.length() == 0) {
         if (ApiClient.accessToken != null) {
            String accessToken = ApiClient.accessToken;
            int $i$a$$let$ApiClient$updateAuthParams$6 = 0;
            requestConfig.getHeaders().put("Authorization", "Bearer " + accessToken + " ");
         }
      }

      var2 = requestConfig.getHeaders().get("Authorization");
      if (var2 == null || var2.length() == 0) {
         if (ApiClient.accessToken != null) {
            String accessToken = ApiClient.accessToken;
            int $i$a$$let$ApiClient$updateAuthParams$7 = 0;
            requestConfig.getHeaders().put("Authorization", "Bearer " + accessToken + " ");
         }
      }

      var2 = requestConfig.getHeaders().get("Authorization");
      if (var2 == null || var2.length() == 0) {
         if (ApiClient.accessToken != null) {
            String accessToken = ApiClient.accessToken;
            int $i$a$$let$ApiClient$updateAuthParams$8 = 0;
            requestConfig.getHeaders().put("Authorization", "Bearer " + accessToken + " ");
         }
      }
   }

   protected final <I, T> ApiInfrastructureResponse<T> request(RequestConfig<I> requestConfig) {
      Intrinsics.checkNotNullParameter(requestConfig, "requestConfig");
      int $i$f$request = 0;
      HttpUrl var10000 = HttpUrl.Companion.parse(this.getBaseUrl());
      if (var10000 == null) {
         throw new IllegalStateException("baseUrl is invalid.");
      }

      HttpUrl httpUrl = var10000;
      access$updateAuthParams(this, requestConfig);
      okhttp3.HttpUrl.Builder var167 = httpUrl.newBuilder();
      String var10001 = requestConfig.getPath();
      char[] headers = new char[]{'/'};
      okhttp3.HttpUrl.Builder var27 = var167.addPathSegments(StringsKt.trimStart(var10001, headers));
      okhttp3.HttpUrl.Builder $this$request_u24lambda_u2d14 = var27;
      int $i$a$$apply$ApiClient$request$url$1 = 0;
      Map $this$forEach$iv = requestConfig.getQuery();
      int $i$f$forEach = 0;

      for (Entry element$iv : $this$forEach$iv.entrySet()) {
         Entry query = element$iv;
         int $i$a$$forEach$ApiClient$request$url$1$1 = 0;
         Iterable $this$forEach$ivx = (Iterable)query.getValue();
         int $i$f$forEachx = 0;

         for (Object element$ivx : $this$forEach$ivx) {
            String queryValue = (String)element$ivx;
            int $i$a$$forEach$ApiClient$request$url$1$1$1 = 0;
            $this$request_u24lambda_u2d14.addQueryParameter((String)query.getKey(), queryValue);
         }
      }

      HttpUrl url = var27.build();
      CharSequence var28 = requestConfig.getHeaders().get("Content-Type");
      if (var28 == null || var28.length() == 0) {
         requestConfig.getHeaders().put("Content-Type", "application/json");
      }

      CharSequence var29 = requestConfig.getHeaders().get("Accept");
      if (var29 == null || var29.length() == 0) {
         requestConfig.getHeaders().put("Accept", "application/json");
      }

      Map headersx = requestConfig.getHeaders();
      String var168 = (String)headersx.get("Content-Type");
      if (var168 == null) {
         var168 = "";
      }

      if (Intrinsics.areEqual(var168, "")) {
         throw new IllegalStateException("Missing Content-Type header. This is required.");
      }

      String var169 = (String)headersx.get("Accept");
      if (var169 == null) {
         var169 = "";
      }

      if (Intrinsics.areEqual(var169, "")) {
         throw new IllegalStateException("Missing Accept header. This is required.");
      }

      Object var170;
      Intrinsics.checkNotNull(var170, "null cannot be cast to non-null type kotlin.String");
      String var32 = KotlinBruecke.StringsKt_substringBefore$default(var170, ";", null, 2, null);
      Intrinsics.checkNotNullExpressionValue(var170, "getDefault()");
      Intrinsics.checkNotNullExpressionValue(var170, "this as java.lang.String).toLowerCase(locale)");
      String contentType = (String)var170;

      headersx.get("Content-Type");
      var32.toLowerCase(Locale.getDefault());
      okhttp3.Request.Builder var34 = switch (ApiClient.WhenMappings.$EnumSwitchMapping$0[requestConfig.getMethod().ordinal()]) {
         case 1 -> {
            okhttp3.Request.Builder var189 = new okhttp3.Request.Builder().url(url);
            ApiClient var41 = this;
            Object var46 = requestConfig.getBody();
            okhttp3.Request.Builder var166 = var189;
            int $i$f$requestBody = 0;
            RequestBody var190;
            if (var46 instanceof File) {
               var190 = RequestBody.Companion.create((File)var46, MediaType.Companion.parse(contentType));
            } else if (Intrinsics.areEqual(contentType, "multipart/form-data")) {
               okhttp3.MultipartBody.Builder var63 = new okhttp3.MultipartBody.Builder().setType(MultipartBody.FORM);
               okhttp3.MultipartBody.Builder $this$requestBody_u24lambda_u2d1$iv = var63;
               int $i$a$$apply$ApiClient$requestBody$1$iv = 0;
               Intrinsics.checkNotNull(var46, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv = (Map)var46;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv : $this$forEach$iv$iv.entrySet()) {
                  Entry var124 = element$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$1$1$iv = 0;
                  String key$iv = (String)var124.getKey();
                  Object value$iv = var124.getValue();
                  if (value$iv instanceof File) {
                     Headers.Companion var192 = Headers.Companion;
                     String[] var154 = new String[]{
                        "Content-Disposition", "form-data; name=\"" + key$iv + "\"; filename=\"" + ((File)value$iv).getName() + "\""
                     };
                     Headers partHeaders$iv = var192.of(var154);
                     MediaType fileMediaType$iv = MediaType.Companion.parse(access$guessContentTypeFromFile(var41, (File)value$iv));
                     $this$requestBody_u24lambda_u2d1$iv.addPart(partHeaders$iv, RequestBody.Companion.create((File)value$iv, fileMediaType$iv));
                  } else {
                     Headers.Companion var193 = Headers.Companion;
                     String[] var156 = new String[]{"Content-Disposition", "form-data; name=\"" + key$iv + "\""};
                     Headers partHeaders$iv = var193.of(var156);
                     $this$requestBody_u24lambda_u2d1$iv.addPart(partHeaders$iv, RequestBody.Companion.create(access$parameterToString(var41, value$iv), null));
                  }
               }

               var190 = var63.build();
            } else if (!Intrinsics.areEqual(contentType, "application/x-www-form-urlencoded")) {
               if (!Intrinsics.areEqual(contentType, "application/json")
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType, "application/vnd.api+json", false, 2, null)
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType, "application/vnd.api.v2+json", false, 2, null)) {
                  if (Intrinsics.areEqual(contentType, "application/xml")) {
                     throw new UnsupportedOperationException("xml not currently supported.");
                  }

                  throw new UnsupportedOperationException("requestBody currently only supports JSON body and File body.");
               }

               RequestBody.Companion var191 = RequestBody.Companion;
               Moshi var206 = Serializer.getMoshi();
               Intrinsics.reifiedOperationMarker(6, "I?");
               var10001 = _MoshiKotlinExtensionsKt.<Object>adapter(var206, null).toJson(var46);
               Intrinsics.checkNotNullExpressionValue(var10001, "moshi.adapter<T>(kotlin.\u2026eOf<T>()).toJson(content)");
               var190 = var191.create(var10001, MediaType.Companion.parse(contentType));
            } else {
               okhttp3.FormBody.Builder var62 = new okhttp3.FormBody.Builder();
               okhttp3.FormBody.Builder $this$requestBody_u24lambda_u2d3$iv = var62;
               int $i$a$$apply$ApiClient$requestBody$2$iv = 0;
               Intrinsics.checkNotNull(var46, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv = (Map)var46;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv : $this$forEach$iv$iv.entrySet()) {
                  Entry var123 = element$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$2$1$iv = 0;
                  String key$iv = (String)var123.getKey();
                  Object value$iv = var123.getValue();
                  $this$requestBody_u24lambda_u2d3$iv.add(key$iv, access$parameterToString(var41, value$iv));
               }

               var190 = var62.build();
            }

            yield var166.delete(var190);
         }
         case 2 -> new okhttp3.Request.Builder().url(url);
         case 3 -> new okhttp3.Request.Builder().url(url).head();
         case 4 -> {
            okhttp3.Request.Builder var184 = new okhttp3.Request.Builder().url(url);
            ApiClient var40 = this;
            Object var45 = requestConfig.getBody();
            okhttp3.Request.Builder var165 = var184;
            int $i$f$requestBody = 0;
            RequestBody var185;
            if (var45 instanceof File) {
               var185 = RequestBody.Companion.create((File)var45, MediaType.Companion.parse(contentType));
            } else if (Intrinsics.areEqual(contentType, "multipart/form-data")) {
               okhttp3.MultipartBody.Builder var61 = new okhttp3.MultipartBody.Builder().setType(MultipartBody.FORM);
               okhttp3.MultipartBody.Builder $this$requestBody_u24lambda_u2d1$iv = var61;
               int $i$a$$apply$ApiClient$requestBody$1$iv = 0;
               Intrinsics.checkNotNull(var45, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv = (Map)var45;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv : $this$forEach$iv$iv.entrySet()) {
                  Entry var122 = element$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$1$1$iv = 0;
                  String key$iv = (String)var122.getKey();
                  Object value$iv = var122.getValue();
                  if (value$iv instanceof File) {
                     Headers.Companion var187 = Headers.Companion;
                     String[] var151 = new String[]{
                        "Content-Disposition", "form-data; name=\"" + key$iv + "\"; filename=\"" + ((File)value$iv).getName() + "\""
                     };
                     Headers partHeaders$iv = var187.of(var151);
                     MediaType fileMediaType$iv = MediaType.Companion.parse(access$guessContentTypeFromFile(var40, (File)value$iv));
                     $this$requestBody_u24lambda_u2d1$iv.addPart(partHeaders$iv, RequestBody.Companion.create((File)value$iv, fileMediaType$iv));
                  } else {
                     Headers.Companion var188 = Headers.Companion;
                     String[] var153 = new String[]{"Content-Disposition", "form-data; name=\"" + key$iv + "\""};
                     Headers partHeaders$iv = var188.of(var153);
                     $this$requestBody_u24lambda_u2d1$iv.addPart(partHeaders$iv, RequestBody.Companion.create(access$parameterToString(var40, value$iv), null));
                  }
               }

               var185 = var61.build();
            } else if (!Intrinsics.areEqual(contentType, "application/x-www-form-urlencoded")) {
               if (!Intrinsics.areEqual(contentType, "application/json")
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType, "application/vnd.api+json", false, 2, null)
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType, "application/vnd.api.v2+json", false, 2, null)) {
                  if (Intrinsics.areEqual(contentType, "application/xml")) {
                     throw new UnsupportedOperationException("xml not currently supported.");
                  }

                  throw new UnsupportedOperationException("requestBody currently only supports JSON body and File body.");
               }

               RequestBody.Companion var186 = RequestBody.Companion;
               Moshi var204 = Serializer.getMoshi();
               Intrinsics.reifiedOperationMarker(6, "I?");
               var10001 = _MoshiKotlinExtensionsKt.<Object>adapter(var204, null).toJson(var45);
               Intrinsics.checkNotNullExpressionValue(var10001, "moshi.adapter<T>(kotlin.\u2026eOf<T>()).toJson(content)");
               var185 = var186.create(var10001, MediaType.Companion.parse(contentType));
            } else {
               okhttp3.FormBody.Builder var60 = new okhttp3.FormBody.Builder();
               okhttp3.FormBody.Builder $this$requestBody_u24lambda_u2d3$iv = var60;
               int $i$a$$apply$ApiClient$requestBody$2$iv = 0;
               Intrinsics.checkNotNull(var45, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv = (Map)var45;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv : $this$forEach$iv$iv.entrySet()) {
                  Entry var121 = element$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$2$1$iv = 0;
                  String key$iv = (String)var121.getKey();
                  Object value$iv = var121.getValue();
                  $this$requestBody_u24lambda_u2d3$iv.add(key$iv, access$parameterToString(var40, value$iv));
               }

               var185 = var60.build();
            }

            yield var165.patch(var185);
         }
         case 5 -> {
            okhttp3.Request.Builder var179 = new okhttp3.Request.Builder().url(url);
            ApiClient var39 = this;
            Object var44 = requestConfig.getBody();
            okhttp3.Request.Builder var164 = var179;
            int $i$f$requestBody = 0;
            RequestBody var180;
            if (var44 instanceof File) {
               var180 = RequestBody.Companion.create((File)var44, MediaType.Companion.parse(contentType));
            } else if (Intrinsics.areEqual(contentType, "multipart/form-data")) {
               okhttp3.MultipartBody.Builder var59 = new okhttp3.MultipartBody.Builder().setType(MultipartBody.FORM);
               okhttp3.MultipartBody.Builder $this$requestBody_u24lambda_u2d1$iv = var59;
               int $i$a$$apply$ApiClient$requestBody$1$iv = 0;
               Intrinsics.checkNotNull(var44, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv = (Map)var44;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv : $this$forEach$iv$iv.entrySet()) {
                  Entry var120 = element$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$1$1$iv = 0;
                  String key$iv = (String)var120.getKey();
                  Object value$iv = var120.getValue();
                  if (value$iv instanceof File) {
                     Headers.Companion var182 = Headers.Companion;
                     String[] var148 = new String[]{
                        "Content-Disposition", "form-data; name=\"" + key$iv + "\"; filename=\"" + ((File)value$iv).getName() + "\""
                     };
                     Headers partHeaders$iv = var182.of(var148);
                     MediaType fileMediaType$iv = MediaType.Companion.parse(access$guessContentTypeFromFile(var39, (File)value$iv));
                     $this$requestBody_u24lambda_u2d1$iv.addPart(partHeaders$iv, RequestBody.Companion.create((File)value$iv, fileMediaType$iv));
                  } else {
                     Headers.Companion var183 = Headers.Companion;
                     String[] var150 = new String[]{"Content-Disposition", "form-data; name=\"" + key$iv + "\""};
                     Headers partHeaders$iv = var183.of(var150);
                     $this$requestBody_u24lambda_u2d1$iv.addPart(partHeaders$iv, RequestBody.Companion.create(access$parameterToString(var39, value$iv), null));
                  }
               }

               var180 = var59.build();
            } else if (!Intrinsics.areEqual(contentType, "application/x-www-form-urlencoded")) {
               if (!Intrinsics.areEqual(contentType, "application/json")
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType, "application/vnd.api+json", false, 2, null)
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType, "application/vnd.api.v2+json", false, 2, null)) {
                  if (Intrinsics.areEqual(contentType, "application/xml")) {
                     throw new UnsupportedOperationException("xml not currently supported.");
                  }

                  throw new UnsupportedOperationException("requestBody currently only supports JSON body and File body.");
               }

               RequestBody.Companion var181 = RequestBody.Companion;
               Moshi var202 = Serializer.getMoshi();
               Intrinsics.reifiedOperationMarker(6, "I?");
               var10001 = _MoshiKotlinExtensionsKt.<Object>adapter(var202, null).toJson(var44);
               Intrinsics.checkNotNullExpressionValue(var10001, "moshi.adapter<T>(kotlin.\u2026eOf<T>()).toJson(content)");
               var180 = var181.create(var10001, MediaType.Companion.parse(contentType));
            } else {
               okhttp3.FormBody.Builder var58 = new okhttp3.FormBody.Builder();
               okhttp3.FormBody.Builder $this$requestBody_u24lambda_u2d3$iv = var58;
               int $i$a$$apply$ApiClient$requestBody$2$iv = 0;
               Intrinsics.checkNotNull(var44, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv = (Map)var44;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv : $this$forEach$iv$iv.entrySet()) {
                  Entry var119 = element$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$2$1$iv = 0;
                  String key$iv = (String)var119.getKey();
                  Object value$iv = var119.getValue();
                  $this$requestBody_u24lambda_u2d3$iv.add(key$iv, access$parameterToString(var39, value$iv));
               }

               var180 = var58.build();
            }

            yield var164.put(var180);
         }
         case 6 -> {
            okhttp3.Request.Builder var174 = new okhttp3.Request.Builder().url(url);
            ApiClient var38 = this;
            Object var43 = requestConfig.getBody();
            okhttp3.Request.Builder var26 = var174;
            int $i$f$requestBody = 0;
            RequestBody var175;
            if (var43 instanceof File) {
               var175 = RequestBody.Companion.create((File)var43, MediaType.Companion.parse(contentType));
            } else if (Intrinsics.areEqual(contentType, "multipart/form-data")) {
               okhttp3.MultipartBody.Builder var57 = new okhttp3.MultipartBody.Builder().setType(MultipartBody.FORM);
               okhttp3.MultipartBody.Builder $this$requestBody_u24lambda_u2d1$iv = var57;
               int $i$a$$apply$ApiClient$requestBody$1$iv = 0;
               Intrinsics.checkNotNull(var43, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv = (Map)var43;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv : $this$forEach$iv$iv.entrySet()) {
                  Entry var118 = element$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$1$1$iv = 0;
                  String key$iv = (String)var118.getKey();
                  Object value$iv = var118.getValue();
                  if (value$iv instanceof File) {
                     Headers.Companion var177 = Headers.Companion;
                     String[] fileMediaType$iv = new String[]{
                        "Content-Disposition", "form-data; name=\"" + key$iv + "\"; filename=\"" + ((File)value$iv).getName() + "\""
                     };
                     Headers partHeaders$iv = var177.of(fileMediaType$iv);
                     MediaType fileMediaType$iv = MediaType.Companion.parse(access$guessContentTypeFromFile(var38, (File)value$iv));
                     $this$requestBody_u24lambda_u2d1$iv.addPart(partHeaders$iv, RequestBody.Companion.create((File)value$iv, fileMediaType$iv));
                  } else {
                     Headers.Companion var178 = Headers.Companion;
                     String[] var147 = new String[]{"Content-Disposition", "form-data; name=\"" + key$iv + "\""};
                     Headers partHeaders$iv = var178.of(var147);
                     $this$requestBody_u24lambda_u2d1$iv.addPart(partHeaders$iv, RequestBody.Companion.create(access$parameterToString(var38, value$iv), null));
                  }
               }

               var175 = var57.build();
            } else if (!Intrinsics.areEqual(contentType, "application/x-www-form-urlencoded")) {
               if (!Intrinsics.areEqual(contentType, "application/json")
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType, "application/vnd.api+json", false, 2, null)
                  && !KotlinBruecke.StringsKt_startsWith$default(contentType, "application/vnd.api.v2+json", false, 2, null)) {
                  if (Intrinsics.areEqual(contentType, "application/xml")) {
                     throw new UnsupportedOperationException("xml not currently supported.");
                  }

                  throw new UnsupportedOperationException("requestBody currently only supports JSON body and File body.");
               }

               RequestBody.Companion var176 = RequestBody.Companion;
               Moshi var200 = Serializer.getMoshi();
               Intrinsics.reifiedOperationMarker(6, "I?");
               var10001 = _MoshiKotlinExtensionsKt.<Object>adapter(var200, null).toJson(var43);
               Intrinsics.checkNotNullExpressionValue(var10001, "moshi.adapter<T>(kotlin.\u2026eOf<T>()).toJson(content)");
               var175 = var176.create(var10001, MediaType.Companion.parse(contentType));
            } else {
               okhttp3.FormBody.Builder var56 = new okhttp3.FormBody.Builder();
               okhttp3.FormBody.Builder $this$requestBody_u24lambda_u2d3$iv = var56;
               int $i$a$$apply$ApiClient$requestBody$2$iv = 0;
               Intrinsics.checkNotNull(var43, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
               Map $this$forEach$iv$iv = (Map)var43;
               int $i$f$forEach = 0;

               for (Entry element$iv$iv : $this$forEach$iv$iv.entrySet()) {
                  Entry var20 = element$iv$iv;
                  int $i$a$$forEach$ApiClient$requestBody$2$1$iv = 0;
                  String key$iv = (String)var20.getKey();
                  Object value$iv = var20.getValue();
                  $this$requestBody_u24lambda_u2d3$iv.add(key$iv, access$parameterToString(var38, value$iv));
               }

               var175 = var56.build();
            }

            yield var26.post(var175);
         }
         case 7 -> new okhttp3.Request.Builder().url(url).method("OPTIONS", null);
         default -> throw new NoWhenBranchMatchedException();
      };
      okhttp3.Request.Builder $this$request_u24lambda_u2d16 = var34;
      int $i$a$$apply$ApiClient$request$request$1 = 0;
      Map $this$forEach$ivx = headersx;
      int $i$f$forEachx = 0;

      for (Entry element$iv : $this$forEach$ivx.entrySet()) {
         Entry header = element$iv;
         int $i$a$$forEach$ApiClient$request$request$1$1 = 0;
         $this$request_u24lambda_u2d16.addHeader((String)header.getKey(), (String)header.getValue());
      }

      label243: {
         Request request = var34.build();
         response = Companion.getClient().newCall(request).execute();
         var170 = KotlinBruecke.Response_header$default(response, "Content-Type", null, 2, null);
         if (var170 != null) {
            var170 = KotlinBruecke.StringsKt_substringBefore$default(var170, ";", null, 2, null);
            if (var170 != null) {
               String var54 = var170;
               Locale var197 = Locale.getDefault();
               Intrinsics.checkNotNullExpressionValue(var197, "getDefault()");
               var196 = var54.toLowerCase(var197);
               Intrinsics.checkNotNullExpressionValue(var196, "this as java.lang.String).toLowerCase(locale)");
               break label243;
            }
         }

         var196 = null;
      }

      String accept = var196;
      ApiInfrastructureResponse var198;
      if (response.isRedirect()) {
         var198 = new Redirection(response.code(), response.headers().toMultimap());
      } else if (ResponseExtensionsKt.isInformational(response)) {
         var198 = new Informational(response.message(), response.code(), response.headers().toMultimap());
      } else if (response.isSuccessful()) {
         Success var199;
         ResponseBody body$iv = response.body();
         $i$f$forEachx = 0;
         Object var10002;
         if (body$iv == null) {
            var10002 = null;
         } else {
            Intrinsics.reifiedOperationMarker(4, "T?");
            if (Intrinsics.areEqual(Object.class, File.class)) {
               File f$iv = Files.createTempFile("tmp.com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage", null).toFile();
               f$iv.deleteOnExit();
               body$iv.byteStream().transferTo(Files.newOutputStream(f$iv.toPath()));
               Intrinsics.reifiedOperationMarker(1, "T?");
               var10002 = (Moshi)f$iv;
            } else {
               String bodyContent$iv = body$iv.string();
               if (bodyContent$iv.length() == 0) {
                  var10002 = null;
               } else {
                  if (!Intrinsics.areEqual(accept, "application/json")
                     && (accept != null ? !KotlinBruecke.StringsKt_startsWith$default(accept, "application/vnd.api+json", false, 2, null) : true)
                     && (accept != null ? !KotlinBruecke.StringsKt_startsWith$default(accept, "application/vnd.api.v2+json", false, 2, null) : true)) {
                     throw new UnsupportedOperationException("responseBody currently only supports JSON body.");
                  }

                  var10002 = Serializer.getMoshi();
                  Intrinsics.reifiedOperationMarker(6, "T?");
                  var10002 = _MoshiKotlinExtensionsKt.<Moshi>adapter(var10002, null).fromJson(bodyContent$iv);
               }
            }
         }

         var199 = new Success(var10002, response.code(), response.headers().toMultimap());
         var198 = var199;
      } else if (ResponseExtensionsKt.isClientError(response)) {
         ResponseBody var10003 = response.body();
         var198 = new ClientError(response.message(), var10003 != null ? var10003.string() : null, response.code(), response.headers().toMultimap());
      } else {
         ResponseBody var209 = response.body();
         var198 = new ServerError(response.message(), var209 != null ? var209.string() : null, response.code(), response.headers().toMultimap());
      }

      return var198;
   }

   @NotNull
   protected final String parameterToString(@Nullable Object value) {
      Object var2 = value;
      String var10000;
      if (var2 == null) {
         var10000 = "";
      } else if (var2 instanceof Object[]) {
         var10000 = ApiAbstractionsKt.toMultiValue$default((Object[])value, "csv", null, 4, null).toString();
      } else if (var2 instanceof Iterable) {
         var10000 = ApiAbstractionsKt.toMultiValue$default((Iterable)value, "csv", null, 4, null).toString();
      } else if ((
            (((var2 instanceof OffsetDateTime ? true : var2 instanceof OffsetTime) ? true : var2 instanceof LocalDateTime) ? true : var2 instanceof LocalDate)
               ? true
               : var2 instanceof LocalTime
         )
         ? true
         : var2 instanceof Date) {
         int $i$f$parseDateToQueryString = 0;
         var10000 = _MoshiKotlinExtensionsKt.<Object>adapter(Serializer.getMoshi(), Reflection.typeOf(Object.class)).toJson(value);
         Intrinsics.checkNotNullExpressionValue(var10000, "moshi.adapter<T>(kotlin.\u2026ypeOf<T>()).toJson(value)");
         var10000 = KotlinBruecke.StringsKt_replace$default(var10000, "\"", "", false, 4, null);
      } else {
         var10000 = value.toString();
      }

      return var10000;
   }

   protected final <T> String parseDateToQueryString(T value) {
      Intrinsics.checkNotNullParameter(value, "value");
      int $i$f$parseDateToQueryString = 0;
      Moshi var10000 = Serializer.getMoshi();
      Intrinsics.reifiedOperationMarker(6, "T");
      String var3 = _MoshiKotlinExtensionsKt.<Object>adapter(var10000, null).toJson(value);
      Intrinsics.checkNotNullExpressionValue(var3, "moshi.adapter<T>(kotlin.\u2026ypeOf<T>()).toJson(value)");
      return KotlinBruecke.StringsKt_replace$default(var3, "\"", "", false, 4, null);
   }

   @NotNull
   public static final OkHttpClient getClient() {
      return Companion.getClient();
   }

   @NotNull
   public static final Builder getBuilder() {
      return Companion.getBuilder();
   }

   public static final Map access$getApiKey$cp() {
      return apiKey;
   }

   public static final Map access$getApiKeyPrefix$cp() {
      return apiKeyPrefix;
   }

   public static final String access$getUsername$cp() {
      return username;
   }

   public static final void access$setUsername$cp(String $set$$$) {
      username = $set$$$;
   }

   public static final String access$getPassword$cp() {
      return password;
   }

   public static final void access$setPassword$cp(String $set$$$) {
      password = $set$$$;
   }

   public static final String access$getAccessToken$cp() {
      return accessToken;
   }

   public static final void access$setAccessToken$cp(String $set$$$) {
      accessToken = $set$$$;
   }

   public static final Lazy access$getClient$delegate$cp() {
      return client$delegate;
   }

   public static final Builder access$getBuilder$cp() {
      return builder;
   }

   public static final void access$updateAuthParams(ApiClient $this, RequestConfig requestConfig) {
      $this.updateAuthParams(requestConfig);
   }

   public static final String access$guessContentTypeFromFile(ApiClient $this, File file) {
      return $this.guessContentTypeFromFile(file);
   }

   public static final String access$parameterToString(ApiClient $this, Object value) {
      return $this.parameterToString(value);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0084T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0084T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0084T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0084T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0084T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0084T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0084T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0084T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0084T\u00a2\u0006\u0002\n\u0000R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u001c\u0010\u0018\u001a\u00020\u00198\u0006X\u0087\u0004\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u001a\u0010\u0002\u001a\u0004\b\u001b\u0010\u001cR!\u0010\u001d\u001a\u00020\u001e8FX\u0087\u0084\u0002\u00a2\u0006\u0012\n\u0004\b\"\u0010#\u0012\u0004\b\u001f\u0010\u0002\u001a\u0004\b \u0010!R\u001c\u0010$\u001a\u0004\u0018\u00010\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u000f\"\u0004\b&\u0010\u0011R\u001c\u0010'\u001a\u0004\u0018\u00010\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u000f\"\u0004\b)\u0010\u0011\u00a8\u0006*",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/obc/kms/invokerPackage/infrastructure/ApiClient$Companion;",
            "",
            "()V",
            "Accept",
            "",
            "Authorization",
            "ContentType",
            "FormDataMediaType",
            "FormUrlEncMediaType",
            "JsonMediaType",
            "VendorSpecificJsonMediaType",
            "VendorSpecificJsonMediaTypeV2",
            "XmlMediaType",
            "accessToken",
            "getAccessToken",
            "()Ljava/lang/String;",
            "setAccessToken",
            "(Ljava/lang/String;)V",
            "apiKey",
            "",
            "getApiKey",
            "()Ljava/util/Map;",
            "apiKeyPrefix",
            "getApiKeyPrefix",
            "builder",
            "Lokhttp3/OkHttpClient$Builder;",
            "getBuilder$annotations",
            "getBuilder",
            "()Lokhttp3/OkHttpClient$Builder;",
            "client",
            "Lokhttp3/OkHttpClient;",
            "getClient$annotations",
            "getClient",
            "()Lokhttp3/OkHttpClient;",
            "client$delegate",
            "Lkotlin/Lazy;",
            "password",
            "getPassword",
            "setPassword",
            "username",
            "getUsername",
            "setUsername",
            "bdp-obc-kms-client"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final Map<String, String> getApiKey() {
         return ApiClient.access$getApiKey$cp();
      }

      @NotNull
      public final Map<String, String> getApiKeyPrefix() {
         return ApiClient.access$getApiKeyPrefix$cp();
      }

      @Nullable
      public final String getUsername() {
         return ApiClient.access$getUsername$cp();
      }

      public final void setUsername(@Nullable String $set$$$) {
         ApiClient.access$setUsername$cp($set$$$);
      }

      @Nullable
      public final String getPassword() {
         return ApiClient.access$getPassword$cp();
      }

      public final void setPassword(@Nullable String $set$$$) {
         ApiClient.access$setPassword$cp($set$$$);
      }

      @Nullable
      public final String getAccessToken() {
         return ApiClient.access$getAccessToken$cp();
      }

      public final void setAccessToken(@Nullable String $set$$$) {
         ApiClient.access$setAccessToken$cp($set$$$);
      }

      @NotNull
      public final OkHttpClient getClient() {
         Lazy var1 = ApiClient.access$getClient$delegate$cp();
         return (OkHttpClient)var1.getValue();
      }

      /** @deprecated */
      @JvmStatic
      public static void getClient$annotations() {
      }

      @NotNull
      public final Builder getBuilder() {
         return ApiClient.access$getBuilder$cp();
      }

      /** @deprecated */
      @JvmStatic
      public static void getBuilder$annotations() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\b\u0002",
      d2 = {"<anonymous>", "Lokhttp3/OkHttpClient;", "invoke"}
   )
   static final class Companion$client$2 extends Lambda<OkHttpClient> implements Function0<OkHttpClient> {
      public static final ApiClient.Companion$client$2 INSTANCE = new ApiClient.Companion$client$2();

      Companion$client$2() {
         super(0);
      }

      @NotNull
      public final OkHttpClient invoke() {
         return ApiClient.Companion.getBuilder().build();
      }
   }
}
