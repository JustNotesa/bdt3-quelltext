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

   public IndividualBikeUpdateApi(String basePath, int mask, DefaultConstructorMarker marker) {
      this(
         (String)((mask & 1) != 0 ? Companion.getDefaultBasePath() : basePath)
      );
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
            Object successData = ((Success)localVarResponse).getData();
            Intrinsics.checkNotNull(
               successData, "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.UpdateSetsResponse"
            );
            return (UpdateSetsResponse)successData;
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
            ClientException clientException;
            int clientErrorStatusCode = localVarError.getStatusCode();
            String clientErrorText = localVarError.getMessage();
            if (clientErrorText == null) {
               clientErrorText = "";
            }

            clientException = new ClientException("Client error : " + clientErrorStatusCode + " " + clientErrorText, localVarError.getStatusCode(), localVarResponse);
            throw clientException;
         case 5:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.infrastructure.ServerError<*>"
            );
            ServerError localVarServerError = (ServerError)localVarResponse;
            ServerException serverException;
            int serverErrorStatusCode = localVarServerError.getStatusCode();
            String serverErrorText = localVarServerError.getMessage();
            if (serverErrorText == null) {
               serverErrorText = "";
            }

            serverException = new ServerException(
               "Server error : " + serverErrorStatusCode + " " + serverErrorText, localVarServerError.getStatusCode(), localVarResponse
            );
            throw serverException;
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
      return this.<UpdateSetIbdRequest, UpdateSetsResponse>executeRequest(
         localVariableConfig, Reflection.nullableTypeOf(UpdateSetIbdRequest.class), Reflection.nullableTypeOf(UpdateSetsResponse.class), UpdateSetsResponse.class
      );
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
         String acceptLanguageValue = acceptLanguage;
         String $this$bikesBikeIdUpdateSetsPostRequestConfig_u24lambda_u2d0 = acceptLanguageValue;
         localVariableHeaders.put("Accept-Language", $this$bikesBikeIdUpdateSetsPostRequestConfig_u24lambda_u2d0.toString());
      }

      String userAgentValue = userAgent;
      String $this$bikesBikeIdUpdateSetsPostRequestConfig_u24lambda_u2d1 = userAgentValue;
      localVariableHeaders.put("User-Agent", $this$bikesBikeIdUpdateSetsPostRequestConfig_u24lambda_u2d1.toString());
      if (xUpdateSession != null) {
         UUID updateSessionUuid = xUpdateSession;
         UUID $this$bikesBikeIdUpdateSetsPostRequestConfig_u24lambda_u2d2 = updateSessionUuid;
         Map headers = localVariableHeaders;
         String headerName = "X-Update-Session";
         String updateSessionValueRaw = $this$bikesBikeIdUpdateSetsPostRequestConfig_u24lambda_u2d2.toString();
         Intrinsics.checkNotNullExpressionValue(updateSessionValueRaw, "this.toString()");
         String updateSessionValue = updateSessionValueRaw;
         headers.put(headerName, updateSessionValue);
      }

      RequestMethod requestMethod = RequestMethod.POST;
      $this$bikesBikeIdUpdateSetsPostRequestConfig_u24lambda_u2d1 = KotlinBruecke.StringsKt_replace$default(
         "/bikes/{bikeId}/update-sets", "{bikeId}", String.valueOf(bikeId), false, 4, null
      );
      return new RequestConfig<>(
         requestMethod, $this$bikesBikeIdUpdateSetsPostRequestConfig_u24lambda_u2d1, localVariableHeaders, localVariableQuery, localVariableBody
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
            ClientException clientException;
            int clientErrorStatusCode = localVarError.getStatusCode();
            String clientErrorText = localVarError.getMessage();
            if (clientErrorText == null) {
               clientErrorText = "";
            }

            clientException = new ClientException("Client error : " + clientErrorStatusCode + " " + clientErrorText, localVarError.getStatusCode(), localVarResponse);
            throw clientException;
         case 5:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.infrastructure.ServerError<*>"
            );
            ServerError localVarServerError = (ServerError)localVarResponse;
            ServerException serverException;
            int serverErrorStatusCode = localVarServerError.getStatusCode();
            String serverErrorText = localVarServerError.getMessage();
            if (serverErrorText == null) {
               serverErrorText = "";
            }

            serverException = new ServerException(
               "Server error : " + serverErrorStatusCode + " " + serverErrorText, localVarServerError.getStatusCode(), localVarResponse
            );
            throw serverException;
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
      return this.<InstallationReportRequest, Unit>executeRequest(
         localVariableConfig, Reflection.nullableTypeOf(InstallationReportRequest.class), Reflection.nullableTypeOf(Unit.class), Unit.class
      );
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
      String userAgentValue = userAgent;
      String $this$bikesBikeIdUpdateSetsUpdateSetIdInstallationReportPostRequestConfig_u24lambda_u2d3 = userAgentValue;
      localVariableHeaders.put("User-Agent", $this$bikesBikeIdUpdateSetsUpdateSetIdInstallationReportPostRequestConfig_u24lambda_u2d3.toString());
      if (xUpdateSession != null) {
         UUID updateSessionUuid = xUpdateSession;
         UUID $this$bikesBikeIdUpdateSetsUpdateSetIdInstallationReportPostRequestConfig_u24lambda_u2d4 = updateSessionUuid;
         Map headers = localVariableHeaders;
         String headerName = "X-Update-Session";
         String updateSessionValueRaw = $this$bikesBikeIdUpdateSetsUpdateSetIdInstallationReportPostRequestConfig_u24lambda_u2d4.toString();
         Intrinsics.checkNotNullExpressionValue(updateSessionValueRaw, "this.toString()");
         String updateSessionValue = updateSessionValueRaw;
         headers.put(headerName, updateSessionValue);
      }

      RequestMethod requestMethod = RequestMethod.POST;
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
         requestMethod,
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
         Lazy basePathDelegate = IndividualBikeUpdateApi.access$getDefaultBasePath$delegate$cp();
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
      public static final IndividualBikeUpdateApi.Companion$defaultBasePath$2 INSTANCE = new IndividualBikeUpdateApi.Companion$defaultBasePath$2();

      Companion$defaultBasePath$2() {
         super(0);
      }

      public final String invoke() {
         return System.getProperties()
            .getProperty("com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.baseUrl", "https://api.connected-biking.cloud/bdp");
      }
   }

   // Nachbildung der synthetischen Kotlin-Klasse IndividualBikeUpdateApi$WhenMappings (when ueber ResponseType).
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] mapping = new int[ResponseType.values().length];
         mapping[ResponseType.Success.ordinal()] = 1;
         mapping[ResponseType.Informational.ordinal()] = 2;
         mapping[ResponseType.Redirection.ordinal()] = 3;
         mapping[ResponseType.ClientError.ordinal()] = 4;
         mapping[ResponseType.ServerError.ordinal()] = 5;
         $EnumSwitchMapping$0 = mapping;
      }

      private WhenMappings() {
      }
   }
}
