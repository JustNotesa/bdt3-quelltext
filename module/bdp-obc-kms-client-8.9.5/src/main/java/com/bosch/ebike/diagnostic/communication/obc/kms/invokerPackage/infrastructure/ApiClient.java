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
import kotlin.reflect.KType;
import java.util.List;
import java.io.IOException;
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
      String resolvedContentType = contentType;
      if (contentType == null) {
         resolvedContentType = "application/octet-stream";
      }

      return resolvedContentType;
   }

   protected final <T> RequestBody requestBody(T content, String mediaType) {
      Intrinsics.checkNotNullParameter(mediaType, "mediaType");
      return this.requestBodyImpl(content, mediaType, null, true);
   }

   public static RequestBody requestBody$default(ApiClient $this, Object content, String mediaType, int mask, Object marker) {
      if (marker != null) {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestBody");
      }

      if ((mask & 2) != 0) {
         mediaType = "application/json";
      }

      Intrinsics.checkNotNullParameter(mediaType, "mediaType");
      return $this.requestBodyImpl(content, mediaType, null, true);
   }

   // REKONSTRUIERT aus Bytecode: Rumpf der Kotlin-inline-Funktion requestBody<T> (reified). Der Typ T wird als
   // KType übergeben (an der Aufrufstelle: Reflection.nullableTypeOf(...)). reified=true bildet den Rumpf der direkt
   // aufrufbaren Fassung nach (Intrinsics.reifiedOperationMarker wirft an derselben Stelle wie im Original).
   private RequestBody requestBodyImpl(Object content, String mediaType, KType contentType, boolean reified) {
      if (content instanceof File) {
         return RequestBody.Companion.create((File)content, MediaType.Companion.parse(mediaType));
      } else if (Intrinsics.areEqual(mediaType, "multipart/form-data")) {
         okhttp3.MultipartBody.Builder builder = new okhttp3.MultipartBody.Builder().setType(MultipartBody.FORM);
         Intrinsics.checkNotNull(content, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");

         for (Entry<?, ?> element : ((Map<?, ?>)content).entrySet()) {
            String key = (String)element.getKey();
            Object value = element.getValue();
            if (value instanceof File) {
               Headers partHeaders = Headers.Companion.of(
                  new String[]{"Content-Disposition", "form-data; name=\"" + key + "\"; filename=\"" + ((File)value).getName() + "\""}
               );
               MediaType fileMediaType = MediaType.Companion.parse(access$guessContentTypeFromFile(this, (File)value));
               builder.addPart(partHeaders, RequestBody.Companion.create((File)value, fileMediaType));
            } else {
               Headers partHeaders = Headers.Companion.of(new String[]{"Content-Disposition", "form-data; name=\"" + key + "\""});
               builder.addPart(partHeaders, RequestBody.Companion.create(access$parameterToString(this, value), null));
            }
         }

         return builder.build();
      } else if (Intrinsics.areEqual(mediaType, "application/x-www-form-urlencoded")) {
         okhttp3.FormBody.Builder builder = new okhttp3.FormBody.Builder();
         Intrinsics.checkNotNull(content, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");

         for (Entry<?, ?> element : ((Map<?, ?>)content).entrySet()) {
            String key = (String)element.getKey();
            Object value = element.getValue();
            builder.add(key, access$parameterToString(this, value));
         }

         return builder.build();
      } else {
         if (!Intrinsics.areEqual(mediaType, "application/json")
            && !KotlinBruecke.StringsKt_startsWith$default(mediaType, "application/vnd.api+json", false, 2, null)
            && !KotlinBruecke.StringsKt_startsWith$default(mediaType, "application/vnd.api.v2+json", false, 2, null)) {
            if (Intrinsics.areEqual(mediaType, "application/xml")) {
               throw new UnsupportedOperationException("xml not currently supported.");
            }

            throw new UnsupportedOperationException("requestBody currently only supports JSON body and File body.");
         }

         RequestBody.Companion companion = RequestBody.Companion;
         Moshi moshi = Serializer.getMoshi();
         if (reified) {
            Intrinsics.reifiedOperationMarker(6, "T");
         }

         String json = _MoshiKotlinExtensionsKt.<Object>adapter(moshi, contentType).toJson(content);
         Intrinsics.checkNotNullExpressionValue(json, "moshi.adapter<T>(kotlin.…eOf<T>()).toJson(content)");
         return companion.create(json, MediaType.Companion.parse(mediaType));
      }
   }

   protected final <T> T responseBody(ResponseBody body, String mediaType) {
      try {
         return (T)this.responseBodyImpl(body, mediaType, null, null, true);
      } catch (IOException e) {
         throw ApiClient.<RuntimeException>sneakyThrow(e);
      }
   }

   public static Object responseBody$default(ApiClient $this, ResponseBody body, String mediaType, int mask, Object marker) {
      if (marker != null) {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: responseBody");
      }

      if ((mask & 2) != 0) {
         mediaType = "application/json";
      }

      try {
         return $this.responseBodyImpl(body, mediaType, null, null, true);
      } catch (IOException e) {
         throw ApiClient.<RuntimeException>sneakyThrow(e);
      }
   }

   // Kotlin kennt keine geprüften Ausnahmen; IOException u. a. werden unverändert weitergeworfen.
   @SuppressWarnings("unchecked")
   private static <E extends Throwable> E sneakyThrow(Throwable e) throws E {
      throw (E)e;
   }

   // REKONSTRUIERT aus Bytecode: Rumpf der Kotlin-inline-Funktion responseBody<T> (reified). T wird als KType (für Moshi)
   // und als Class (für die Prüfung T::class.java == File::class.java) übergeben.
   private Object responseBodyImpl(ResponseBody body, String mediaType, KType type, Class<?> typeClass, boolean reified) throws IOException {
      if (body == null) {
         return null;
      }

      if (reified) {
         Intrinsics.reifiedOperationMarker(4, "T");
      }

      if (Intrinsics.areEqual(typeClass, File.class)) {
         File f = Files.createTempFile("tmp.com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage", null).toFile();
         f.deleteOnExit();
         body.byteStream().transferTo(Files.newOutputStream(f.toPath()));
         if (reified) {
            Intrinsics.reifiedOperationMarker(1, "T");
         }

         return f;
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

      Moshi moshi = Serializer.getMoshi();
      if (reified) {
         Intrinsics.reifiedOperationMarker(6, "T");
      }

      return _MoshiKotlinExtensionsKt.<Object>adapter(moshi, type).fromJson(bodyContent);
   }


   protected final <T> void updateAuthParams(@NotNull RequestConfig<T> requestConfig) {
      Intrinsics.checkNotNullParameter(requestConfig, "requestConfig");
      CharSequence authorizationHeader = requestConfig.getHeaders().get("Authorization");
      if (authorizationHeader == null || authorizationHeader.length() == 0) {
         if (ApiClient.accessToken != null) {
            String accessToken = ApiClient.accessToken;
            requestConfig.getHeaders().put("Authorization", "Bearer " + accessToken + " ");
         }
      }

      authorizationHeader = requestConfig.getHeaders().get("Authorization");
      if (authorizationHeader == null || authorizationHeader.length() == 0) {
         if (ApiClient.accessToken != null) {
            String accessToken = ApiClient.accessToken;
            requestConfig.getHeaders().put("Authorization", "Bearer " + accessToken + " ");
         }
      }

      authorizationHeader = requestConfig.getHeaders().get("Authorization");
      if (authorizationHeader == null || authorizationHeader.length() == 0) {
         if (ApiClient.accessToken != null) {
            String accessToken = ApiClient.accessToken;
            requestConfig.getHeaders().put("Authorization", "Bearer " + accessToken + " ");
         }
      }

      authorizationHeader = requestConfig.getHeaders().get("Authorization");
      if (authorizationHeader == null || authorizationHeader.length() == 0) {
         if (ApiClient.accessToken != null) {
            String accessToken = ApiClient.accessToken;
            requestConfig.getHeaders().put("Authorization", "Bearer " + accessToken + " ");
         }
      }

      authorizationHeader = requestConfig.getHeaders().get("Authorization");
      if (authorizationHeader == null || authorizationHeader.length() == 0) {
         if (ApiClient.accessToken != null) {
            String accessToken = ApiClient.accessToken;
            requestConfig.getHeaders().put("Authorization", "Bearer " + accessToken + " ");
         }
      }

      authorizationHeader = requestConfig.getHeaders().get("Authorization");
      if (authorizationHeader == null || authorizationHeader.length() == 0) {
         if (ApiClient.accessToken != null) {
            String accessToken = ApiClient.accessToken;
            requestConfig.getHeaders().put("Authorization", "Bearer " + accessToken + " ");
         }
      }

      authorizationHeader = requestConfig.getHeaders().get("Authorization");
      if (authorizationHeader == null || authorizationHeader.length() == 0) {
         if (ApiClient.accessToken != null) {
            String accessToken = ApiClient.accessToken;
            requestConfig.getHeaders().put("Authorization", "Bearer " + accessToken + " ");
         }
      }

      authorizationHeader = requestConfig.getHeaders().get("Authorization");
      if (authorizationHeader == null || authorizationHeader.length() == 0) {
         if (ApiClient.accessToken != null) {
            String accessToken = ApiClient.accessToken;
            requestConfig.getHeaders().put("Authorization", "Bearer " + accessToken + " ");
         }
      }
   }

   protected final <I, T> ApiInfrastructureResponse<T> request(RequestConfig<I> requestConfig) {
      Intrinsics.checkNotNullParameter(requestConfig, "requestConfig");
      try {
         return this.requestImpl(requestConfig, null, null, null, true);
      } catch (IOException e) {
         throw ApiClient.<RuntimeException>sneakyThrow(e);
      }
   }

   // REKONSTRUIERT: Die Kotlin-Funktion `protected inline fun <reified I, reified T> request(requestConfig)` wird vom
   // Kotlin-Compiler in jede API-Methode (…WithHttpInfo) eingebettet. Diese Methode ist derselbe Ablauf als normale
   // Java-Methode; die reified Typen kommen als Parameter:
   //   requestBodyType – KType von I (Moshi-Adapter für toJson des Request-Bodys)
   //   responseType    – KType von T (Moshi-Adapter für fromJson der Antwort)
   //   responseClass   – T::class.java (Vergleich mit File::class.java: Antwort als Temp-Datei)
   // Ablauf und Aufrufreihenfolge entsprechen dem eingebetteten Bytecode der …WithHttpInfo-Methoden.
   @NotNull
   protected final <I, T> ApiInfrastructureResponse<T> executeRequest(
      @NotNull RequestConfig<I> requestConfig, @Nullable KType requestBodyType, @Nullable KType responseType, @Nullable Class<?> responseClass
   ) {
      try {
         return this.requestImpl(requestConfig, requestBodyType, responseType, responseClass, false);
      } catch (IOException e) {
         throw ApiClient.<RuntimeException>sneakyThrow(e);
      }
   }

   private <I, T> ApiInfrastructureResponse<T> requestImpl(
      RequestConfig<I> requestConfig, KType requestBodyType, KType responseType, Class<?> responseClass, boolean reified
   ) throws IOException {
      HttpUrl parsedBaseUrl = HttpUrl.Companion.parse(this.getBaseUrl());
      if (parsedBaseUrl == null) {
         throw new IllegalStateException("baseUrl is invalid.");
      }

      HttpUrl httpUrl = parsedBaseUrl;
      this.updateAuthParams(requestConfig);
      okhttp3.HttpUrl.Builder urlBuilder = httpUrl.newBuilder().addPathSegments(StringsKt.trimStart(requestConfig.getPath(), new char[]{'/'}));

      for (Entry<String, List<String>> query : requestConfig.getQuery().entrySet()) {
         for (String queryValue : (Iterable<String>)query.getValue()) {
            urlBuilder.addQueryParameter(query.getKey(), queryValue);
         }
      }

      HttpUrl url = urlBuilder.build();
      CharSequence contentTypeHeader = requestConfig.getHeaders().get("Content-Type");
      if (contentTypeHeader == null || contentTypeHeader.length() == 0) {
         requestConfig.getHeaders().put("Content-Type", "application/json");
      }

      CharSequence acceptHeader = requestConfig.getHeaders().get("Accept");
      if (acceptHeader == null || acceptHeader.length() == 0) {
         requestConfig.getHeaders().put("Accept", "application/json");
      }

      Map<String, String> headers = requestConfig.getHeaders();
      String contentTypeValue = headers.get("Content-Type");
      if (contentTypeValue == null) {
         contentTypeValue = "";
      }

      if (Intrinsics.areEqual(contentTypeValue, "")) {
         throw new IllegalStateException("Missing Content-Type header. This is required.");
      }

      String acceptValue = headers.get("Accept");
      if (acceptValue == null) {
         acceptValue = "";
      }

      if (Intrinsics.areEqual(acceptValue, "")) {
         throw new IllegalStateException("Missing Accept header. This is required.");
      }

      Object rawContentType = headers.get("Content-Type");
      Intrinsics.checkNotNull(rawContentType, "null cannot be cast to non-null type kotlin.String");
      String mediaTypePart = KotlinBruecke.StringsKt_substringBefore$default((String)rawContentType, ";", null, 2, null);
      Locale locale = Locale.getDefault();
      Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
      String lowerCaseMediaType = mediaTypePart.toLowerCase(locale);
      Intrinsics.checkNotNullExpressionValue(lowerCaseMediaType, "this as java.lang.String).toLowerCase(locale)");
      String contentType = lowerCaseMediaType;
      okhttp3.Request.Builder requestBuilder;
      switch (ApiClient.WhenMappings.$EnumSwitchMapping$0[requestConfig.getMethod().ordinal()]) {
         case 1:
            requestBuilder = new okhttp3.Request.Builder().url(url);
            requestBuilder = requestBuilder.delete(this.requestBodyImpl(requestConfig.getBody(), contentType, requestBodyType, reified));
            break;
         case 2:
            requestBuilder = new okhttp3.Request.Builder().url(url);
            break;
         case 3:
            requestBuilder = new okhttp3.Request.Builder().url(url).head();
            break;
         case 4:
            requestBuilder = new okhttp3.Request.Builder().url(url);
            requestBuilder = requestBuilder.patch(this.requestBodyImpl(requestConfig.getBody(), contentType, requestBodyType, reified));
            break;
         case 5:
            requestBuilder = new okhttp3.Request.Builder().url(url);
            requestBuilder = requestBuilder.put(this.requestBodyImpl(requestConfig.getBody(), contentType, requestBodyType, reified));
            break;
         case 6:
            requestBuilder = new okhttp3.Request.Builder().url(url);
            requestBuilder = requestBuilder.post(this.requestBodyImpl(requestConfig.getBody(), contentType, requestBodyType, reified));
            break;
         case 7:
            requestBuilder = new okhttp3.Request.Builder().url(url).method("OPTIONS", null);
            break;
         default:
            throw new NoWhenBranchMatchedException();
      }

      for (Entry<String, String> header : headers.entrySet()) {
         requestBuilder.addHeader(header.getKey(), header.getValue());
      }

      Request request = requestBuilder.build();
      okhttp3.Response response = Companion.getClient().newCall(request).execute();
      String accept;
      String responseContentType = KotlinBruecke.Response_header$default(response, "Content-Type", null, 2, null);
      if (responseContentType != null) {
         String responseMediaTypePart = KotlinBruecke.StringsKt_substringBefore$default(responseContentType, ";", null, 2, null);
         if (responseMediaTypePart != null) {
            Locale responseLocale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(responseLocale, "getDefault()");
            accept = responseMediaTypePart.toLowerCase(responseLocale);
            Intrinsics.checkNotNullExpressionValue(accept, "this as java.lang.String).toLowerCase(locale)");
         } else {
            accept = null;
         }
      } else {
         accept = null;
      }

      ApiInfrastructureResponse result;
      if (response.isRedirect()) {
         result = new Redirection(response.code(), response.headers().toMultimap());
      } else if (ResponseExtensionsKt.isInformational(response)) {
         result = new Informational(response.message(), response.code(), response.headers().toMultimap());
      } else if (response.isSuccessful()) {
         result = new Success(this.responseBodyImpl(response.body(), accept, responseType, responseClass, reified), response.code(), response.headers().toMultimap());
      } else if (ResponseExtensionsKt.isClientError(response)) {
         ResponseBody clientErrorBody = response.body();
         result = new ClientError(response.message(), clientErrorBody != null ? clientErrorBody.string() : null, response.code(), response.headers().toMultimap());
      } else {
         ResponseBody serverErrorBody = response.body();
         result = new ServerError(response.message(), serverErrorBody != null ? serverErrorBody.string() : null, response.code(), response.headers().toMultimap());
      }

      return (ApiInfrastructureResponse<T>)result;
   }

   @NotNull
   protected final String parameterToString(@Nullable Object value) {
      Object paramValue = value;
      String stringValue;
      if (paramValue == null) {
         stringValue = "";
      } else if (paramValue instanceof Object[]) {
         stringValue = ApiAbstractionsKt.toMultiValue$default((Object[])value, "csv", null, 4, null).toString();
      } else if (paramValue instanceof Iterable) {
         stringValue = ApiAbstractionsKt.toMultiValue$default((Iterable)value, "csv", null, 4, null).toString();
      } else if ((
            (((paramValue instanceof OffsetDateTime ? true : paramValue instanceof OffsetTime) ? true : paramValue instanceof LocalDateTime) ? true : paramValue instanceof LocalDate)
               ? true
               : paramValue instanceof LocalTime
         )
         ? true
         : paramValue instanceof Date) {
         stringValue = _MoshiKotlinExtensionsKt.<Object>adapter(Serializer.getMoshi(), Reflection.typeOf(Object.class)).toJson(value);
         Intrinsics.checkNotNullExpressionValue(stringValue, "moshi.adapter<T>(kotlin.\u2026ypeOf<T>()).toJson(value)");
         stringValue = KotlinBruecke.StringsKt_replace$default(stringValue, "\"", "", false, 4, null);
      } else {
         stringValue = value.toString();
      }

      return stringValue;
   }

   protected final <T> String parseDateToQueryString(T value) {
      Intrinsics.checkNotNullParameter(value, "value");
      Moshi moshi = Serializer.getMoshi();
      Intrinsics.reifiedOperationMarker(6, "T");
      String json = _MoshiKotlinExtensionsKt.<Object>adapter(moshi, null).toJson(value);
      Intrinsics.checkNotNullExpressionValue(json, "moshi.adapter<T>(kotlin.\u2026ypeOf<T>()).toJson(value)");
      return KotlinBruecke.StringsKt_replace$default(json, "\"", "", false, 4, null);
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
         Lazy clientDelegate = ApiClient.access$getClient$delegate$cp();
         return (OkHttpClient)clientDelegate.getValue();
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

   // $FF: synthetic class
   // REKONSTRUIERT aus Bytecode: Kotlin-WhenMappings (ApiClient$WhenMappings)
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] switchMapping = new int[RequestMethod.values().length];
         switchMapping[RequestMethod.DELETE.ordinal()] = 1;
         switchMapping[RequestMethod.GET.ordinal()] = 2;
         switchMapping[RequestMethod.HEAD.ordinal()] = 3;
         switchMapping[RequestMethod.PATCH.ordinal()] = 4;
         switchMapping[RequestMethod.PUT.ordinal()] = 5;
         switchMapping[RequestMethod.POST.ordinal()] = 6;
         switchMapping[RequestMethod.OPTIONS.ordinal()] = 7;
         $EnumSwitchMapping$0 = switchMapping;
      }
   }
}
