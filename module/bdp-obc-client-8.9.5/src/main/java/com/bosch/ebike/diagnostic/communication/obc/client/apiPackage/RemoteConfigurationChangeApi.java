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
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.CasesGetResponseBody;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.CasesPatchRequestBody;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.CasesPostChallengeResponseRequestBody;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.CasesPostChallengeResponseResponseBody;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.CasesPostRequestBody;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.CasesPostResponseBody;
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
   d1 = "\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 !2\u00020\u0001:\u0001!B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J \u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\nJ&\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f2\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\nJ(\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000e2\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\nJ \u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003J&\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\f2\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003J(\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000e2\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003J\u001e\u0010\u0015\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0017J$\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\f2\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0017J&\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u000e2\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0017J \u0010\u001a\u001a\u00020\u001b2\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0003J&\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001d0\f2\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0003J(\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u000e2\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0003\u00a8\u0006\"",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/apiPackage/RemoteConfigurationChangeApi;",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/invokerPackage/infrastructure/ApiClient;",
         "basePath",
         "",
         "(Ljava/lang/String;)V",
         "configurationCasesCaseIdChallengeResponsePost",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/CasesPostChallengeResponseResponseBody;",
         "caseId",
         "userAgent",
         "casesPostChallengeResponseRequestBody",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/CasesPostChallengeResponseRequestBody;",
         "configurationCasesCaseIdChallengeResponsePostRequestConfig",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/invokerPackage/infrastructure/RequestConfig;",
         "configurationCasesCaseIdChallengeResponsePostWithHttpInfo",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/invokerPackage/infrastructure/ApiInfrastructureResponse;",
         "configurationCasesCaseIdGet",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/CasesGetResponseBody;",
         "fieldsConfigurationChangeCase",
         "configurationCasesCaseIdGetRequestConfig",
         "",
         "configurationCasesCaseIdGetWithHttpInfo",
         "configurationCasesCaseIdPatch",
         "casesPatchRequestBody",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/CasesPatchRequestBody;",
         "configurationCasesCaseIdPatchRequestConfig",
         "configurationCasesCaseIdPatchWithHttpInfo",
         "configurationCasesPost",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/CasesPostResponseBody;",
         "casesPostRequestBody",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/CasesPostRequestBody;",
         "acceptLanguage",
         "configurationCasesPostRequestConfig",
         "configurationCasesPostWithHttpInfo",
         "Companion",
         "bdp-obc-client"
   }
)
public final class RemoteConfigurationChangeApi extends ApiClient {
   @NotNull
   public static final RemoteConfigurationChangeApi.Companion Companion = new RemoteConfigurationChangeApi.Companion(null);
   @NotNull
   private static final Lazy<String> defaultBasePath$delegate = LazyKt.lazy(RemoteConfigurationChangeApi.Companion$defaultBasePath$2.INSTANCE);

   public RemoteConfigurationChangeApi(@NotNull String basePath) {
      super(basePath);
      Intrinsics.checkNotNullParameter(basePath, "basePath");
   }

   public RemoteConfigurationChangeApi(String basePath, int mask, DefaultConstructorMarker marker) {
      this(
         (String)((mask & 1) != 0 ? Companion.getDefaultBasePath() : basePath)
      );
   }

   @NotNull
   public final CasesPostChallengeResponseResponseBody configurationCasesCaseIdChallengeResponsePost(
      @NotNull String caseId, @NotNull String userAgent, @Nullable CasesPostChallengeResponseRequestBody casesPostChallengeResponseRequestBody
   ) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(caseId, "caseId");
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      ApiInfrastructureResponse localVarResponse = this.configurationCasesCaseIdChallengeResponsePostWithHttpInfo(
         caseId, userAgent, casesPostChallengeResponseRequestBody
      );
      switch (RemoteConfigurationChangeApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.infrastructure.Success<*>"
            );
            Object successData = ((Success)localVarResponse).getData();
            Intrinsics.checkNotNull(
               successData,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.CasesPostChallengeResponseResponseBody"
            );
            return (CasesPostChallengeResponseResponseBody)successData;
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
   public final ApiInfrastructureResponse<CasesPostChallengeResponseResponseBody> configurationCasesCaseIdChallengeResponsePostWithHttpInfo(
      @NotNull String caseId, @NotNull String userAgent, @Nullable CasesPostChallengeResponseRequestBody casesPostChallengeResponseRequestBody
   ) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(caseId, "caseId");
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      RequestConfig localVariableConfig = this.configurationCasesCaseIdChallengeResponsePostRequestConfig(
         caseId, userAgent, casesPostChallengeResponseRequestBody
      );
      return this.<CasesPostChallengeResponseRequestBody, CasesPostChallengeResponseResponseBody>executeRequest(
         localVariableConfig, Reflection.nullableTypeOf(CasesPostChallengeResponseRequestBody.class), Reflection.nullableTypeOf(CasesPostChallengeResponseResponseBody.class), CasesPostChallengeResponseResponseBody.class
      );
   }

   @NotNull
   public final RequestConfig<CasesPostChallengeResponseRequestBody> configurationCasesCaseIdChallengeResponsePostRequestConfig(
      @NotNull String caseId, @NotNull String userAgent, @Nullable CasesPostChallengeResponseRequestBody casesPostChallengeResponseRequestBody
   ) {
      Intrinsics.checkNotNullParameter(caseId, "caseId");
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      CasesPostChallengeResponseRequestBody localVariableBody = casesPostChallengeResponseRequestBody;
      Map localVariableQuery = new LinkedHashMap();
      Map localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "application/vnd.api+json;charset=UTF-8");
      localVariableHeaders.put("Content-Type", "application/vnd.api+json;charset=UTF-8");
      String userAgentValue = userAgent;
      String $this$configurationCasesCaseIdChallengeResponsePostRequestConfig_u24lambda_u2d0 = userAgentValue;
      localVariableHeaders.put("User-Agent", $this$configurationCasesCaseIdChallengeResponsePostRequestConfig_u24lambda_u2d0.toString());
      RequestMethod requestMethod = RequestMethod.POST;
      $this$configurationCasesCaseIdChallengeResponsePostRequestConfig_u24lambda_u2d0 = KotlinBruecke.StringsKt_replace$default(
         "/configuration/cases/{caseId}/challenge-response", "{caseId}", String.valueOf(caseId), false, 4, null
      );
      return new RequestConfig<>(
         requestMethod, $this$configurationCasesCaseIdChallengeResponsePostRequestConfig_u24lambda_u2d0, localVariableHeaders, localVariableQuery, localVariableBody
      );
   }

   @NotNull
   public final CasesGetResponseBody configurationCasesCaseIdGet(
      @NotNull String caseId, @NotNull String userAgent, @Nullable String fieldsConfigurationChangeCase
   ) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(caseId, "caseId");
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      ApiInfrastructureResponse localVarResponse = this.configurationCasesCaseIdGetWithHttpInfo(caseId, userAgent, fieldsConfigurationChangeCase);
      switch (RemoteConfigurationChangeApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.infrastructure.Success<*>"
            );
            Object successData = ((Success)localVarResponse).getData();
            Intrinsics.checkNotNull(
               successData, "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.CasesGetResponseBody"
            );
            return (CasesGetResponseBody)successData;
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
   public final ApiInfrastructureResponse<CasesGetResponseBody> configurationCasesCaseIdGetWithHttpInfo(
      @NotNull String caseId, @NotNull String userAgent, @Nullable String fieldsConfigurationChangeCase
   ) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(caseId, "caseId");
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      RequestConfig localVariableConfig = this.configurationCasesCaseIdGetRequestConfig(caseId, userAgent, fieldsConfigurationChangeCase);
      return this.<Unit, CasesGetResponseBody>executeRequest(
         localVariableConfig, Reflection.nullableTypeOf(Unit.class), Reflection.nullableTypeOf(CasesGetResponseBody.class), CasesGetResponseBody.class
      );
   }

   @NotNull
   public final RequestConfig<Unit> configurationCasesCaseIdGetRequestConfig(
      @NotNull String caseId, @NotNull String userAgent, @Nullable String fieldsConfigurationChangeCase
   ) {
      Intrinsics.checkNotNullParameter(caseId, "caseId");
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Void localVariableBody = null;
      Map localVariableHeaders = new LinkedHashMap();
      Map $this$configurationCasesCaseIdGetRequestConfig_u24lambda_u2d1 = localVariableHeaders;
      if (fieldsConfigurationChangeCase != null) {
         $this$configurationCasesCaseIdGetRequestConfig_u24lambda_u2d1.put(
            "fields[configuration-change-case]", CollectionsKt.listOf(fieldsConfigurationChangeCase.toString())
         );
      }

      Map localVariableQuery = localVariableHeaders;
      localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "application/vnd.api+json;charset=UTF-8");
      String userAgentValue = userAgent;
      String $this$configurationCasesCaseIdGetRequestConfig_u24lambda_u2d2 = userAgentValue;
      localVariableHeaders.put("User-Agent", $this$configurationCasesCaseIdGetRequestConfig_u24lambda_u2d2.toString());
      RequestMethod requestMethod = RequestMethod.GET;
      String requestPath = KotlinBruecke.StringsKt_replace$default("/configuration/cases/{caseId}", "{caseId}", String.valueOf(caseId), false, 4, null);
      return new RequestConfig<>(requestMethod, requestPath, localVariableHeaders, localVariableQuery, localVariableBody);
   }

   public final void configurationCasesCaseIdPatch(@NotNull String userAgent, @NotNull String caseId, @NotNull CasesPatchRequestBody casesPatchRequestBody) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Intrinsics.checkNotNullParameter(caseId, "caseId");
      Intrinsics.checkNotNullParameter(casesPatchRequestBody, "casesPatchRequestBody");
      ApiInfrastructureResponse localVarResponse = this.configurationCasesCaseIdPatchWithHttpInfo(userAgent, caseId, casesPatchRequestBody);
      switch (RemoteConfigurationChangeApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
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
   public final ApiInfrastructureResponse<Unit> configurationCasesCaseIdPatchWithHttpInfo(
      @NotNull String userAgent, @NotNull String caseId, @NotNull CasesPatchRequestBody casesPatchRequestBody
   ) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Intrinsics.checkNotNullParameter(caseId, "caseId");
      Intrinsics.checkNotNullParameter(casesPatchRequestBody, "casesPatchRequestBody");
      RequestConfig localVariableConfig = this.configurationCasesCaseIdPatchRequestConfig(userAgent, caseId, casesPatchRequestBody);
      return this.<CasesPatchRequestBody, Unit>executeRequest(
         localVariableConfig, Reflection.nullableTypeOf(CasesPatchRequestBody.class), Reflection.nullableTypeOf(Unit.class), Unit.class
      );
   }

   @NotNull
   public final RequestConfig<CasesPatchRequestBody> configurationCasesCaseIdPatchRequestConfig(
      @NotNull String userAgent, @NotNull String caseId, @NotNull CasesPatchRequestBody casesPatchRequestBody
   ) {
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Intrinsics.checkNotNullParameter(caseId, "caseId");
      Intrinsics.checkNotNullParameter(casesPatchRequestBody, "casesPatchRequestBody");
      CasesPatchRequestBody localVariableBody = casesPatchRequestBody;
      Map localVariableQuery = new LinkedHashMap();
      Map localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "application/vnd.api+json;charset=UTF-8");
      localVariableHeaders.put("Content-Type", "application/vnd.api+json;charset=UTF-8");
      String userAgentValue = userAgent;
      String $this$configurationCasesCaseIdPatchRequestConfig_u24lambda_u2d3 = userAgentValue;
      localVariableHeaders.put("User-Agent", $this$configurationCasesCaseIdPatchRequestConfig_u24lambda_u2d3.toString());
      RequestMethod requestMethod = RequestMethod.PATCH;
      $this$configurationCasesCaseIdPatchRequestConfig_u24lambda_u2d3 = KotlinBruecke.StringsKt_replace$default(
         "/configuration/cases/{caseId}", "{caseId}", String.valueOf(caseId), false, 4, null
      );
      return new RequestConfig<>(
         requestMethod, $this$configurationCasesCaseIdPatchRequestConfig_u24lambda_u2d3, localVariableHeaders, localVariableQuery, localVariableBody
      );
   }

   @NotNull
   public final CasesPostResponseBody configurationCasesPost(
      @NotNull String userAgent, @NotNull CasesPostRequestBody casesPostRequestBody, @Nullable String acceptLanguage
   ) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Intrinsics.checkNotNullParameter(casesPostRequestBody, "casesPostRequestBody");
      ApiInfrastructureResponse localVarResponse = this.configurationCasesPostWithHttpInfo(userAgent, casesPostRequestBody, acceptLanguage);
      switch (RemoteConfigurationChangeApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.infrastructure.Success<*>"
            );
            Object successData = ((Success)localVarResponse).getData();
            Intrinsics.checkNotNull(
               successData, "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.CasesPostResponseBody"
            );
            return (CasesPostResponseBody)successData;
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
   public final ApiInfrastructureResponse<CasesPostResponseBody> configurationCasesPostWithHttpInfo(
      @NotNull String userAgent, @NotNull CasesPostRequestBody casesPostRequestBody, @Nullable String acceptLanguage
   ) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Intrinsics.checkNotNullParameter(casesPostRequestBody, "casesPostRequestBody");
      RequestConfig localVariableConfig = this.configurationCasesPostRequestConfig(userAgent, casesPostRequestBody, acceptLanguage);
      return this.<CasesPostRequestBody, CasesPostResponseBody>executeRequest(
         localVariableConfig, Reflection.nullableTypeOf(CasesPostRequestBody.class), Reflection.nullableTypeOf(CasesPostResponseBody.class), CasesPostResponseBody.class
      );
   }

   @NotNull
   public final RequestConfig<CasesPostRequestBody> configurationCasesPostRequestConfig(
      @NotNull String userAgent, @NotNull CasesPostRequestBody casesPostRequestBody, @Nullable String acceptLanguage
   ) {
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Intrinsics.checkNotNullParameter(casesPostRequestBody, "casesPostRequestBody");
      CasesPostRequestBody localVariableBody = casesPostRequestBody;
      Map localVariableQuery = new LinkedHashMap();
      Map localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "application/vnd.api+json;charset=UTF-8");
      localVariableHeaders.put("Content-Type", "application/vnd.api+json;charset=UTF-8");
      String headerValue = userAgent;
      String $this$configurationCasesPostRequestConfig_u24lambda_u2d4 = headerValue;
      localVariableHeaders.put("User-Agent", $this$configurationCasesPostRequestConfig_u24lambda_u2d4.toString());
      if (acceptLanguage != null) {
         headerValue = acceptLanguage;
         $this$configurationCasesPostRequestConfig_u24lambda_u2d4 = headerValue;
         localVariableHeaders.put("Accept-Language", $this$configurationCasesPostRequestConfig_u24lambda_u2d4.toString());
      }

      RequestMethod requestMethod = RequestMethod.POST;
      return new RequestConfig<>(requestMethod, "/configuration/cases", localVariableHeaders, localVariableQuery, localVariableBody);
   }

   public RemoteConfigurationChangeApi() {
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
            "Lcom/bosch/ebike/diagnostic/communication/obc/client/apiPackage/RemoteConfigurationChangeApi$Companion;",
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
         Lazy basePathDelegate = RemoteConfigurationChangeApi.access$getDefaultBasePath$delegate$cp();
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
      public static final RemoteConfigurationChangeApi.Companion$defaultBasePath$2 INSTANCE = new RemoteConfigurationChangeApi.Companion$defaultBasePath$2();

      Companion$defaultBasePath$2() {
         super(0);
      }

      public final String invoke() {
         return System.getProperties()
            .getProperty("com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.baseUrl", "https://api.connected-biking.cloud/bdp");
      }
   }

   // Nachbildung der synthetischen Kotlin-Klasse RemoteConfigurationChangeApi$WhenMappings (when ueber ResponseType).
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
