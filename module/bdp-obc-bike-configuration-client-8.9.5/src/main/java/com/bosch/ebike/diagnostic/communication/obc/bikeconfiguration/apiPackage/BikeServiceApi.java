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

   public BikeServiceApi(String basePath, int mask, DefaultConstructorMarker marker) {
      this(((mask & 1) != 0 ? Companion.getDefaultBasePath() : basePath));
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
            Object successData = ((Success)localVarResponse).getData();
            Intrinsics.checkNotNull(
               successData,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.modelPackage.GenericContainerResponse"
            );
            return (GenericContainerResponse)successData;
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
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.invokerPackage.infrastructure.ServerError<*>"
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
   public final ApiInfrastructureResponse<GenericContainerResponse> deactivateComponentPostWithHttpInfo(
      @NotNull String userAgent, @NotNull DeactivateComponentContainerRequest body
   ) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Intrinsics.checkNotNullParameter(body, "body");
      RequestConfig localVariableConfig = this.deactivateComponentPostRequestConfig(userAgent, body);
      return this.executeRequest(localVariableConfig, Reflection.nullableTypeOf(DeactivateComponentContainerRequest.class), Reflection.nullableTypeOf(GenericContainerResponse.class), GenericContainerResponse.class);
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
      String userAgentValue = userAgent;
      String $this$deactivateComponentPostRequestConfig_u24lambda_u2d0 = userAgentValue;
      localVariableHeaders.put("User-Agent", $this$deactivateComponentPostRequestConfig_u24lambda_u2d0.toString());
      RequestMethod requestMethod = RequestMethod.POST;
      return new RequestConfig<>(requestMethod, "/deactivate-component", localVariableHeaders, localVariableQuery, localVariableBody);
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
            Object successData = ((Success)localVarResponse).getData();
            Intrinsics.checkNotNull(
               successData,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.modelPackage.GenericContainerResponse"
            );
            return (GenericContainerResponse)successData;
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
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.invokerPackage.infrastructure.ServerError<*>"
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
   public final ApiInfrastructureResponse<GenericContainerResponse> resetTuningDetectionPostWithHttpInfo(
      @NotNull String userAgent, @NotNull ResetTuningDetectionContainerRequest resetTuningDetectionContainerRequest
   ) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Intrinsics.checkNotNullParameter(resetTuningDetectionContainerRequest, "resetTuningDetectionContainerRequest");
      RequestConfig localVariableConfig = this.resetTuningDetectionPostRequestConfig(userAgent, resetTuningDetectionContainerRequest);
      return this.executeRequest(localVariableConfig, Reflection.nullableTypeOf(ResetTuningDetectionContainerRequest.class), Reflection.nullableTypeOf(GenericContainerResponse.class), GenericContainerResponse.class);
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
      String userAgentValue = userAgent;
      String $this$resetTuningDetectionPostRequestConfig_u24lambda_u2d1 = userAgentValue;
      localVariableHeaders.put("User-Agent", $this$resetTuningDetectionPostRequestConfig_u24lambda_u2d1.toString());
      RequestMethod requestMethod = RequestMethod.POST;
      return new RequestConfig<>(requestMethod, "/reset-tuning-detection", localVariableHeaders, localVariableQuery, localVariableBody);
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
            Object successData = ((Success)localVarResponse).getData();
            Intrinsics.checkNotNull(
               successData,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.modelPackage.UpdateBikeIdResponseContainers"
            );
            return (UpdateBikeIdResponseContainers)successData;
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
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.invokerPackage.infrastructure.ServerError<*>"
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
   public final ApiInfrastructureResponse<UpdateBikeIdResponseContainers> updateBikeIdPostWithHttpInfo(
      @NotNull String userAgent, @NotNull UpdateBikeIdContainerRequestBody updateBikeIdContainerRequestBody
   ) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Intrinsics.checkNotNullParameter(updateBikeIdContainerRequestBody, "updateBikeIdContainerRequestBody");
      RequestConfig localVariableConfig = this.updateBikeIdPostRequestConfig(userAgent, updateBikeIdContainerRequestBody);
      return this.executeRequest(localVariableConfig, Reflection.nullableTypeOf(UpdateBikeIdContainerRequestBody.class), Reflection.nullableTypeOf(UpdateBikeIdResponseContainers.class), UpdateBikeIdResponseContainers.class);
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
      String userAgentValue = userAgent;
      String $this$updateBikeIdPostRequestConfig_u24lambda_u2d2 = userAgentValue;
      localVariableHeaders.put("User-Agent", $this$updateBikeIdPostRequestConfig_u24lambda_u2d2.toString());
      RequestMethod requestMethod = RequestMethod.POST;
      return new RequestConfig<>(requestMethod, "/update-bike-id", localVariableHeaders, localVariableQuery, localVariableBody);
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
         Lazy basePathDelegate = BikeServiceApi.access$getDefaultBasePath$delegate$cp();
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

   // $FF: synthetic class
   // REKONSTRUIERT aus Bytecode: Kotlin-WhenMappings (ResponseType)
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] mapping = new int[com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.invokerPackage.infrastructure.ResponseType.values().length];
         mapping[com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.invokerPackage.infrastructure.ResponseType.Success.ordinal()] = 1;
         mapping[com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.invokerPackage.infrastructure.ResponseType.Informational.ordinal()] = 2;
         mapping[com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.invokerPackage.infrastructure.ResponseType.Redirection.ordinal()] = 3;
         mapping[com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.invokerPackage.infrastructure.ResponseType.ClientError.ordinal()] = 4;
         mapping[com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.invokerPackage.infrastructure.ResponseType.ServerError.ordinal()] = 5;
         $EnumSwitchMapping$0 = mapping;
      }
   }
}
