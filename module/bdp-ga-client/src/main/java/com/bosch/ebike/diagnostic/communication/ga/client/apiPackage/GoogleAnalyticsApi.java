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

   public GoogleAnalyticsApi(String basePath, int mask, DefaultConstructorMarker marker) {
      this(((mask & 1) != 0 ? Companion.getDefaultBasePath() : basePath));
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
            ClientException clientException;
            StringBuilder clientErrorMessage = new StringBuilder().append("Client error : ").append(localVarError.getStatusCode()).append(' ');
            String clientErrorText = localVarError.getMessage();
            if (clientErrorText == null) {
               clientErrorText = "";
            }

            clientException = new ClientException(clientErrorMessage.append(clientErrorText).toString(), localVarError.getStatusCode(), localVarResponse);
            throw clientException;
         case 5:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.ga.client.invokerPackage.infrastructure.ServerError<*>"
            );
            ServerError localVarServerError = (ServerError)localVarResponse;
            ServerException serverException;
            StringBuilder serverErrorMessage = new StringBuilder().append("Server error : ").append(localVarServerError.getStatusCode()).append(' ');
            String serverErrorText = localVarServerError.getMessage();
            if (serverErrorText == null) {
               serverErrorText = "";
            }

            serverException = new ServerException(serverErrorMessage.append(serverErrorText).toString(), localVarServerError.getStatusCode(), localVarResponse);
            throw serverException;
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
      return this.executeRequest(localVariableConfig, Reflection.nullableTypeOf(MeasurementDTO.class), Reflection.nullableTypeOf(Unit.class), Unit.class);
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
      if (apiSecret != null) {
         $this$sendEventRequestConfig_u24lambda_u2d0.put("api_secret", CollectionsKt.listOf(apiSecret.toString()));
      }

      if (measurementId != null) {
         $this$sendEventRequestConfig_u24lambda_u2d0.put("measurement_id", CollectionsKt.listOf(measurementId.toString()));
      }

      Map localVariableQuery = localVariableHeaders;
      localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Content-Type", "application/json");
      String contentTypeValue = contentType;
      String $this$sendEventRequestConfig_u24lambda_u2d1 = contentTypeValue;
      localVariableHeaders.put("Content-Type", $this$sendEventRequestConfig_u24lambda_u2d1.toString());
      String acceptValue = accept;
      String $this$sendEventRequestConfig_u24lambda_u2d2 = acceptValue;
      localVariableHeaders.put("Accept", $this$sendEventRequestConfig_u24lambda_u2d2.toString());
      String acceptEncodingValue = acceptEncoding;
      String $this$sendEventRequestConfig_u24lambda_u2d3 = acceptEncodingValue;
      localVariableHeaders.put("Accept-Encoding", $this$sendEventRequestConfig_u24lambda_u2d3.toString());
      String originValue = origin;
      String $this$sendEventRequestConfig_u24lambda_u2d4 = originValue;
      localVariableHeaders.put("Origin", $this$sendEventRequestConfig_u24lambda_u2d4.toString());
      String refererValue = referer;
      String $this$sendEventRequestConfig_u24lambda_u2d5 = refererValue;
      localVariableHeaders.put("Referer", $this$sendEventRequestConfig_u24lambda_u2d5.toString());
      RequestMethod requestMethod = RequestMethod.POST;
      return new RequestConfig<>(requestMethod, "/mp/collect", localVariableHeaders, localVariableQuery, localVariableBody);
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
         Lazy basePathDelegate = GoogleAnalyticsApi.access$getDefaultBasePath$delegate$cp();
         Object basePathValue = basePathDelegate.getValue();
         Intrinsics.checkNotNullExpressionValue(basePathValue, "<get-defaultBasePath>(...)");
         return (String)basePathValue;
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

   // $FF: synthetic class
   // REKONSTRUIERT aus Bytecode: Kotlin-WhenMappings (ResponseType)
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] mapping = new int[com.bosch.ebike.diagnostic.communication.ga.client.invokerPackage.infrastructure.ResponseType.values().length];
         mapping[com.bosch.ebike.diagnostic.communication.ga.client.invokerPackage.infrastructure.ResponseType.Success.ordinal()] = 1;
         mapping[com.bosch.ebike.diagnostic.communication.ga.client.invokerPackage.infrastructure.ResponseType.Informational.ordinal()] = 2;
         mapping[com.bosch.ebike.diagnostic.communication.ga.client.invokerPackage.infrastructure.ResponseType.Redirection.ordinal()] = 3;
         mapping[com.bosch.ebike.diagnostic.communication.ga.client.invokerPackage.infrastructure.ResponseType.ClientError.ordinal()] = 4;
         mapping[com.bosch.ebike.diagnostic.communication.ga.client.invokerPackage.infrastructure.ResponseType.ServerError.ordinal()] = 5;
         $EnumSwitchMapping$0 = mapping;
      }
   }
}
