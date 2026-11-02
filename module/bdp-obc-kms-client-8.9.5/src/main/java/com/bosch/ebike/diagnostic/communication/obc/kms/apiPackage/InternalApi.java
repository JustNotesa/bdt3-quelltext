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
import com.bosch.ebike.diagnostic.communication.obc.kms.modelPackage.InlineObject;
import com.bosch.ebike.diagnostic.communication.obc.kms.modelPackage.InlineObject1;
import com.bosch.ebike.diagnostic.communication.obc.kms.modelPackage.InlineObject3;
import com.bosch.ebike.diagnostic.communication.obc.kms.modelPackage.InlineResponse2001;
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
   d1 = "\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 12\u00020\u0001:\u00011B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0003J\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0007\u001a\u00020\u0003J\u0016\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\f2\u0006\u0010\u0007\u001a\u00020\u0003J\u0016\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010J\u001c\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\t2\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010J\u001e\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\f2\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010J\u0010\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\t2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016J\u0018\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016J\u0016\u0010\u0019\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010J\u001c\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00100\t2\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010J\u001e\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\f2\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fJ\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\t2\u0006\u0010\u001e\u001a\u00020\u001fJ\u0016\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\f2\u0006\u0010\u001e\u001a\u00020\u001fJ\u000e\u0010\"\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020$J\u0014\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\t2\u0006\u0010#\u001a\u00020$J\u0016\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\f2\u0006\u0010#\u001a\u00020$J\u000e\u0010'\u001a\u00020\u00102\u0006\u0010(\u001a\u00020\u0003J\u0014\u0010)\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010(\u001a\u00020\u0003J\u0016\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\f2\u0006\u0010(\u001a\u00020\u0003J4\u0010+\u001a\u00020\n2\u0006\u0010,\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\u0010-\u001a\u0004\u0018\u00010\u00032\b\u0010.\u001a\u0004\u0018\u00010\u0003J:\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00100\t2\u0006\u0010,\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\u0010-\u001a\u0004\u0018\u00010\u00032\b\u0010.\u001a\u0004\u0018\u00010\u0003J<\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\f2\u0006\u0010,\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\u0010-\u001a\u0004\u0018\u00010\u00032\b\u0010.\u001a\u0004\u0018\u00010\u0003\u00a8\u00062",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/kms/apiPackage/InternalApi;",
         "Lcom/bosch/ebike/diagnostic/communication/obc/kms/invokerPackage/infrastructure/ApiClient;",
         "basePath",
         "",
         "(Ljava/lang/String;)V",
         "certificatesGet",
         "",
         "ownerId",
         "certificatesGetRequestConfig",
         "Lcom/bosch/ebike/diagnostic/communication/obc/kms/invokerPackage/infrastructure/RequestConfig;",
         "",
         "certificatesGetWithHttpInfo",
         "Lcom/bosch/ebike/diagnostic/communication/obc/kms/invokerPackage/infrastructure/ApiInfrastructureResponse;",
         "decryptPost",
         "productCode",
         "body",
         "Ljava/io/File;",
         "decryptPostRequestConfig",
         "decryptPostWithHttpInfo",
         "derivedKeysPost",
         "Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/InlineResponse2001;",
         "inlineObject3",
         "Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/InlineObject3;",
         "derivedKeysPostRequestConfig",
         "derivedKeysPostWithHttpInfo",
         "encryptPost",
         "encryptPostRequestConfig",
         "encryptPostWithHttpInfo",
         "issueCertificatePost",
         "Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/IssueCertificateResponse;",
         "inlineObject",
         "Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/InlineObject;",
         "issueCertificatePostRequestConfig",
         "issueCertificatePostWithHttpInfo",
         "issueLiveCertificatePost",
         "inlineObject1",
         "Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/InlineObject1;",
         "issueLiveCertificatePostRequestConfig",
         "issueLiveCertificatePostWithHttpInfo",
         "keyGet",
         "deviceType",
         "keyGetRequestConfig",
         "keyGetWithHttpInfo",
         "signPost",
         "artifactType",
         "diagnosisAccessLevel",
         "udsAccessLevel",
         "signPostRequestConfig",
         "signPostWithHttpInfo",
         "Companion",
         "bdp-obc-kms-client"
   }
)
public final class InternalApi extends ApiClient {
   @NotNull
   public static final InternalApi.Companion Companion = new InternalApi.Companion(null);
   @NotNull
   private static final Lazy<String> defaultBasePath$delegate = LazyKt.lazy(InternalApi.Companion$defaultBasePath$2.INSTANCE);

   public InternalApi(@NotNull String basePath) {
      super(basePath);
      Intrinsics.checkNotNullParameter(basePath, "basePath");
   }

   public InternalApi(String basePath, int mask, DefaultConstructorMarker marker) {
      this(((mask & 1) != 0 ? Companion.getDefaultBasePath() : basePath));
   }

   @NotNull
   public final Object certificatesGet(@NotNull String ownerId) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(ownerId, "ownerId");
      ApiInfrastructureResponse localVarResponse = this.certificatesGetWithHttpInfo(ownerId);
      switch (InternalApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage.infrastructure.Success<*>"
            );
            Object data = ((Success)localVarResponse).getData();
            Intrinsics.checkNotNull(data, "null cannot be cast to non-null type kotlin.Any");
            return data;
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
            ClientException clientException;
            int statusCode = localVarError.getStatusCode();
            String errorMessage = localVarError.getMessage();
            if (errorMessage == null) {
               errorMessage = "";
            }

            clientException = new ClientException("Client error : " + statusCode + " " + errorMessage, localVarError.getStatusCode(), localVarResponse);
            throw clientException;
         case 5:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage.infrastructure.ServerError<*>"
            );
            ServerError localVarServerError = (ServerError)localVarResponse;
            ServerException serverException;
            int serverStatusCode = localVarServerError.getStatusCode();
            String serverErrorMessage = localVarServerError.getMessage();
            if (serverErrorMessage == null) {
               serverErrorMessage = "";
            }

            serverException = new ServerException(
               "Server error : " + serverStatusCode + " " + serverErrorMessage, localVarServerError.getStatusCode(), localVarResponse
            );
            throw serverException;
         default:
            throw new NoWhenBranchMatchedException();
      }
   }

   @NotNull
   public final ApiInfrastructureResponse<Object> certificatesGetWithHttpInfo(@NotNull String ownerId) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(ownerId, "ownerId");
      RequestConfig localVariableConfig = this.certificatesGetRequestConfig(ownerId);
      return this.executeRequest(localVariableConfig, Reflection.nullableTypeOf(Unit.class), Reflection.nullableTypeOf(Object.class), Object.class);
   }

   @NotNull
   public final RequestConfig<Unit> certificatesGetRequestConfig(@NotNull String ownerId) {
      Intrinsics.checkNotNullParameter(ownerId, "ownerId");
      Void localVariableBody = null;
      Map localVariableHeaders = new LinkedHashMap();
      Map $this$certificatesGetRequestConfig_u24lambda_u2d0 = localVariableHeaders;
      $this$certificatesGetRequestConfig_u24lambda_u2d0.put("ownerId", CollectionsKt.listOf(ownerId.toString()));
      Map localVariableQuery = localVariableHeaders;
      localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "application/json");
      RequestMethod requestMethod = RequestMethod.GET;
      return new RequestConfig<>(requestMethod, "/certificates", localVariableHeaders, localVariableQuery, localVariableBody);
   }

   public final void decryptPost(@NotNull String productCode, @NotNull File body) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(productCode, "productCode");
      Intrinsics.checkNotNullParameter(body, "body");
      ApiInfrastructureResponse localVarResponse = this.decryptPostWithHttpInfo(productCode, body);
      switch (InternalApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            return;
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
            ClientException clientException;
            int statusCode = localVarError.getStatusCode();
            String errorMessage = localVarError.getMessage();
            if (errorMessage == null) {
               errorMessage = "";
            }

            clientException = new ClientException("Client error : " + statusCode + " " + errorMessage, localVarError.getStatusCode(), localVarResponse);
            throw clientException;
         case 5:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage.infrastructure.ServerError<*>"
            );
            ServerError localVarServerError = (ServerError)localVarResponse;
            ServerException serverException;
            int serverStatusCode = localVarServerError.getStatusCode();
            String serverErrorMessage = localVarServerError.getMessage();
            if (serverErrorMessage == null) {
               serverErrorMessage = "";
            }

            serverException = new ServerException(
               "Server error : " + serverStatusCode + " " + serverErrorMessage, localVarServerError.getStatusCode(), localVarResponse
            );
            throw serverException;
         default:
            throw new NoWhenBranchMatchedException();
      }
   }

   @NotNull
   public final ApiInfrastructureResponse<Unit> decryptPostWithHttpInfo(@NotNull String productCode, @NotNull File body) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(productCode, "productCode");
      Intrinsics.checkNotNullParameter(body, "body");
      RequestConfig localVariableConfig = this.decryptPostRequestConfig(productCode, body);
      return this.executeRequest(localVariableConfig, Reflection.nullableTypeOf(File.class), Reflection.nullableTypeOf(Unit.class), Unit.class);
   }

   @NotNull
   public final RequestConfig<File> decryptPostRequestConfig(@NotNull String productCode, @NotNull File body) {
      Intrinsics.checkNotNullParameter(productCode, "productCode");
      Intrinsics.checkNotNullParameter(body, "body");
      File localVariableBody = body;
      Map localVariableHeaders = new LinkedHashMap();
      Map $this$decryptPostRequestConfig_u24lambda_u2d1 = localVariableHeaders;
      $this$decryptPostRequestConfig_u24lambda_u2d1.put("product-code", CollectionsKt.listOf(productCode.toString()));
      Map localVariableQuery = localVariableHeaders;
      localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "application/octet-stream");
      localVariableHeaders.put("Content-Type", "application/octet-stream");
      RequestMethod requestMethod = RequestMethod.POST;
      return new RequestConfig<>(requestMethod, "/decrypt", localVariableHeaders, localVariableQuery, localVariableBody);
   }

   @NotNull
   public final InlineResponse2001 derivedKeysPost(@Nullable InlineObject3 inlineObject3) throws UnsupportedOperationException, ClientException, ServerException {
      ApiInfrastructureResponse localVarResponse = this.derivedKeysPostWithHttpInfo(inlineObject3);
      switch (InternalApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage.infrastructure.Success<*>"
            );
            Object data = ((Success)localVarResponse).getData();
            Intrinsics.checkNotNull(
               data, "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.kms.modelPackage.InlineResponse2001"
            );
            return (InlineResponse2001)data;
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
            ClientException clientException;
            int statusCode = localVarError.getStatusCode();
            String errorMessage = localVarError.getMessage();
            if (errorMessage == null) {
               errorMessage = "";
            }

            clientException = new ClientException("Client error : " + statusCode + " " + errorMessage, localVarError.getStatusCode(), localVarResponse);
            throw clientException;
         case 5:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage.infrastructure.ServerError<*>"
            );
            ServerError localVarServerError = (ServerError)localVarResponse;
            ServerException serverException;
            int serverStatusCode = localVarServerError.getStatusCode();
            String serverErrorMessage = localVarServerError.getMessage();
            if (serverErrorMessage == null) {
               serverErrorMessage = "";
            }

            serverException = new ServerException(
               "Server error : " + serverStatusCode + " " + serverErrorMessage, localVarServerError.getStatusCode(), localVarResponse
            );
            throw serverException;
         default:
            throw new NoWhenBranchMatchedException();
      }
   }

   @NotNull
   public final ApiInfrastructureResponse<InlineResponse2001> derivedKeysPostWithHttpInfo(@Nullable InlineObject3 inlineObject3) throws UnsupportedOperationException, ClientException, ServerException {
      RequestConfig localVariableConfig = this.derivedKeysPostRequestConfig(inlineObject3);
      return this.executeRequest(localVariableConfig, Reflection.nullableTypeOf(InlineObject3.class), Reflection.nullableTypeOf(InlineResponse2001.class), InlineResponse2001.class);
   }

   @NotNull
   public final RequestConfig<InlineObject3> derivedKeysPostRequestConfig(@Nullable InlineObject3 inlineObject3) {
      InlineObject3 localVariableBody = inlineObject3;
      Map localVariableQuery = new LinkedHashMap();
      Map localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "application/json");
      localVariableHeaders.put("Content-Type", "application/json");
      RequestMethod requestMethod = RequestMethod.POST;
      return new RequestConfig<>(requestMethod, "/derived-keys", localVariableHeaders, localVariableQuery, localVariableBody);
   }

   public final void encryptPost(@NotNull String productCode, @NotNull File body) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(productCode, "productCode");
      Intrinsics.checkNotNullParameter(body, "body");
      ApiInfrastructureResponse localVarResponse = this.encryptPostWithHttpInfo(productCode, body);
      switch (InternalApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            return;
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
            ClientException clientException;
            int statusCode = localVarError.getStatusCode();
            String errorMessage = localVarError.getMessage();
            if (errorMessage == null) {
               errorMessage = "";
            }

            clientException = new ClientException("Client error : " + statusCode + " " + errorMessage, localVarError.getStatusCode(), localVarResponse);
            throw clientException;
         case 5:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage.infrastructure.ServerError<*>"
            );
            ServerError localVarServerError = (ServerError)localVarResponse;
            ServerException serverException;
            int serverStatusCode = localVarServerError.getStatusCode();
            String serverErrorMessage = localVarServerError.getMessage();
            if (serverErrorMessage == null) {
               serverErrorMessage = "";
            }

            serverException = new ServerException(
               "Server error : " + serverStatusCode + " " + serverErrorMessage, localVarServerError.getStatusCode(), localVarResponse
            );
            throw serverException;
         default:
            throw new NoWhenBranchMatchedException();
      }
   }

   @NotNull
   public final ApiInfrastructureResponse<Unit> encryptPostWithHttpInfo(@NotNull String productCode, @NotNull File body) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(productCode, "productCode");
      Intrinsics.checkNotNullParameter(body, "body");
      RequestConfig localVariableConfig = this.encryptPostRequestConfig(productCode, body);
      return this.executeRequest(localVariableConfig, Reflection.nullableTypeOf(File.class), Reflection.nullableTypeOf(Unit.class), Unit.class);
   }

   @NotNull
   public final RequestConfig<File> encryptPostRequestConfig(@NotNull String productCode, @NotNull File body) {
      Intrinsics.checkNotNullParameter(productCode, "productCode");
      Intrinsics.checkNotNullParameter(body, "body");
      File localVariableBody = body;
      Map localVariableHeaders = new LinkedHashMap();
      Map $this$encryptPostRequestConfig_u24lambda_u2d2 = localVariableHeaders;
      $this$encryptPostRequestConfig_u24lambda_u2d2.put("product-code", CollectionsKt.listOf(productCode.toString()));
      Map localVariableQuery = localVariableHeaders;
      localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "application/octet-stream");
      localVariableHeaders.put("Content-Type", "application/octet-stream");
      RequestMethod requestMethod = RequestMethod.POST;
      return new RequestConfig<>(requestMethod, "/encrypt", localVariableHeaders, localVariableQuery, localVariableBody);
   }

   @NotNull
   public final IssueCertificateResponse issueCertificatePost(@NotNull InlineObject inlineObject) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(inlineObject, "inlineObject");
      ApiInfrastructureResponse localVarResponse = this.issueCertificatePostWithHttpInfo(inlineObject);
      switch (InternalApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage.infrastructure.Success<*>"
            );
            Object data = ((Success)localVarResponse).getData();
            Intrinsics.checkNotNull(
               data, "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.kms.modelPackage.IssueCertificateResponse"
            );
            return (IssueCertificateResponse)data;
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
            ClientException clientException;
            int statusCode = localVarError.getStatusCode();
            String errorMessage = localVarError.getMessage();
            if (errorMessage == null) {
               errorMessage = "";
            }

            clientException = new ClientException("Client error : " + statusCode + " " + errorMessage, localVarError.getStatusCode(), localVarResponse);
            throw clientException;
         case 5:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage.infrastructure.ServerError<*>"
            );
            ServerError localVarServerError = (ServerError)localVarResponse;
            ServerException serverException;
            int serverStatusCode = localVarServerError.getStatusCode();
            String serverErrorMessage = localVarServerError.getMessage();
            if (serverErrorMessage == null) {
               serverErrorMessage = "";
            }

            serverException = new ServerException(
               "Server error : " + serverStatusCode + " " + serverErrorMessage, localVarServerError.getStatusCode(), localVarResponse
            );
            throw serverException;
         default:
            throw new NoWhenBranchMatchedException();
      }
   }

   @NotNull
   public final ApiInfrastructureResponse<IssueCertificateResponse> issueCertificatePostWithHttpInfo(@NotNull InlineObject inlineObject) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(inlineObject, "inlineObject");
      RequestConfig localVariableConfig = this.issueCertificatePostRequestConfig(inlineObject);
      return this.executeRequest(localVariableConfig, Reflection.nullableTypeOf(InlineObject.class), Reflection.nullableTypeOf(IssueCertificateResponse.class), IssueCertificateResponse.class);
   }

   @NotNull
   public final RequestConfig<InlineObject> issueCertificatePostRequestConfig(@NotNull InlineObject inlineObject) {
      Intrinsics.checkNotNullParameter(inlineObject, "inlineObject");
      InlineObject localVariableBody = inlineObject;
      Map localVariableQuery = new LinkedHashMap();
      Map localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "application/json");
      localVariableHeaders.put("Content-Type", "application/json");
      RequestMethod requestMethod = RequestMethod.POST;
      return new RequestConfig<>(requestMethod, "/issue-certificate", localVariableHeaders, localVariableQuery, localVariableBody);
   }

   @NotNull
   public final IssueCertificateResponse issueLiveCertificatePost(@NotNull InlineObject1 inlineObject1) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(inlineObject1, "inlineObject1");
      ApiInfrastructureResponse localVarResponse = this.issueLiveCertificatePostWithHttpInfo(inlineObject1);
      switch (InternalApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage.infrastructure.Success<*>"
            );
            Object data = ((Success)localVarResponse).getData();
            Intrinsics.checkNotNull(
               data, "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.kms.modelPackage.IssueCertificateResponse"
            );
            return (IssueCertificateResponse)data;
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
            ClientException clientException;
            int statusCode = localVarError.getStatusCode();
            String errorMessage = localVarError.getMessage();
            if (errorMessage == null) {
               errorMessage = "";
            }

            clientException = new ClientException("Client error : " + statusCode + " " + errorMessage, localVarError.getStatusCode(), localVarResponse);
            throw clientException;
         case 5:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage.infrastructure.ServerError<*>"
            );
            ServerError localVarServerError = (ServerError)localVarResponse;
            ServerException serverException;
            int serverStatusCode = localVarServerError.getStatusCode();
            String serverErrorMessage = localVarServerError.getMessage();
            if (serverErrorMessage == null) {
               serverErrorMessage = "";
            }

            serverException = new ServerException(
               "Server error : " + serverStatusCode + " " + serverErrorMessage, localVarServerError.getStatusCode(), localVarResponse
            );
            throw serverException;
         default:
            throw new NoWhenBranchMatchedException();
      }
   }

   @NotNull
   public final ApiInfrastructureResponse<IssueCertificateResponse> issueLiveCertificatePostWithHttpInfo(@NotNull InlineObject1 inlineObject1) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(inlineObject1, "inlineObject1");
      RequestConfig localVariableConfig = this.issueLiveCertificatePostRequestConfig(inlineObject1);
      return this.executeRequest(localVariableConfig, Reflection.nullableTypeOf(InlineObject1.class), Reflection.nullableTypeOf(IssueCertificateResponse.class), IssueCertificateResponse.class);
   }

   @NotNull
   public final RequestConfig<InlineObject1> issueLiveCertificatePostRequestConfig(@NotNull InlineObject1 inlineObject1) {
      Intrinsics.checkNotNullParameter(inlineObject1, "inlineObject1");
      InlineObject1 localVariableBody = inlineObject1;
      Map localVariableQuery = new LinkedHashMap();
      Map localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "application/json");
      localVariableHeaders.put("Content-Type", "application/json");
      RequestMethod requestMethod = RequestMethod.POST;
      return new RequestConfig<>(requestMethod, "/issue-live-certificate", localVariableHeaders, localVariableQuery, localVariableBody);
   }

   @NotNull
   public final File keyGet(@NotNull String deviceType) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(deviceType, "deviceType");
      ApiInfrastructureResponse localVarResponse = this.keyGetWithHttpInfo(deviceType);
      switch (InternalApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage.infrastructure.Success<*>"
            );
            Object data = ((Success)localVarResponse).getData();
            Intrinsics.checkNotNull(data, "null cannot be cast to non-null type java.io.File");
            return (File)data;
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
            ClientException clientException;
            int statusCode = localVarError.getStatusCode();
            String errorMessage = localVarError.getMessage();
            if (errorMessage == null) {
               errorMessage = "";
            }

            clientException = new ClientException("Client error : " + statusCode + " " + errorMessage, localVarError.getStatusCode(), localVarResponse);
            throw clientException;
         case 5:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage.infrastructure.ServerError<*>"
            );
            ServerError localVarServerError = (ServerError)localVarResponse;
            ServerException serverException;
            int serverStatusCode = localVarServerError.getStatusCode();
            String serverErrorMessage = localVarServerError.getMessage();
            if (serverErrorMessage == null) {
               serverErrorMessage = "";
            }

            serverException = new ServerException(
               "Server error : " + serverStatusCode + " " + serverErrorMessage, localVarServerError.getStatusCode(), localVarResponse
            );
            throw serverException;
         default:
            throw new NoWhenBranchMatchedException();
      }
   }

   @NotNull
   public final ApiInfrastructureResponse<File> keyGetWithHttpInfo(@NotNull String deviceType) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(deviceType, "deviceType");
      RequestConfig localVariableConfig = this.keyGetRequestConfig(deviceType);
      return this.executeRequest(localVariableConfig, Reflection.nullableTypeOf(Unit.class), Reflection.nullableTypeOf(File.class), File.class);
   }

   @NotNull
   public final RequestConfig<Unit> keyGetRequestConfig(@NotNull String deviceType) {
      Intrinsics.checkNotNullParameter(deviceType, "deviceType");
      Void localVariableBody = null;
      Map localVariableHeaders = new LinkedHashMap();
      Map $this$keyGetRequestConfig_u24lambda_u2d3 = localVariableHeaders;
      $this$keyGetRequestConfig_u24lambda_u2d3.put("device-type", CollectionsKt.listOf(deviceType.toString()));
      Map localVariableQuery = localVariableHeaders;
      localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "application/json");
      RequestMethod requestMethod = RequestMethod.GET;
      return new RequestConfig<>(requestMethod, "/key", localVariableHeaders, localVariableQuery, localVariableBody);
   }

   public final void signPost(
      @NotNull String artifactType, @NotNull File body, @Nullable String productCode, @Nullable String diagnosisAccessLevel, @Nullable String udsAccessLevel
   ) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(artifactType, "artifactType");
      Intrinsics.checkNotNullParameter(body, "body");
      ApiInfrastructureResponse localVarResponse = this.signPostWithHttpInfo(artifactType, body, productCode, diagnosisAccessLevel, udsAccessLevel);
      switch (InternalApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            return;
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
            ClientException clientException;
            int statusCode = localVarError.getStatusCode();
            String errorMessage = localVarError.getMessage();
            if (errorMessage == null) {
               errorMessage = "";
            }

            clientException = new ClientException("Client error : " + statusCode + " " + errorMessage, localVarError.getStatusCode(), localVarResponse);
            throw clientException;
         case 5:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage.infrastructure.ServerError<*>"
            );
            ServerError localVarServerError = (ServerError)localVarResponse;
            ServerException serverException;
            int serverStatusCode = localVarServerError.getStatusCode();
            String serverErrorMessage = localVarServerError.getMessage();
            if (serverErrorMessage == null) {
               serverErrorMessage = "";
            }

            serverException = new ServerException(
               "Server error : " + serverStatusCode + " " + serverErrorMessage, localVarServerError.getStatusCode(), localVarResponse
            );
            throw serverException;
         default:
            throw new NoWhenBranchMatchedException();
      }
   }

   @NotNull
   public final ApiInfrastructureResponse<Unit> signPostWithHttpInfo(
      @NotNull String artifactType, @NotNull File body, @Nullable String productCode, @Nullable String diagnosisAccessLevel, @Nullable String udsAccessLevel
   ) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(artifactType, "artifactType");
      Intrinsics.checkNotNullParameter(body, "body");
      RequestConfig localVariableConfig = this.signPostRequestConfig(artifactType, body, productCode, diagnosisAccessLevel, udsAccessLevel);
      return this.executeRequest(localVariableConfig, Reflection.nullableTypeOf(File.class), Reflection.nullableTypeOf(Unit.class), Unit.class);
   }

   @NotNull
   public final RequestConfig<File> signPostRequestConfig(
      @NotNull String artifactType, @NotNull File body, @Nullable String productCode, @Nullable String diagnosisAccessLevel, @Nullable String udsAccessLevel
   ) {
      Intrinsics.checkNotNullParameter(artifactType, "artifactType");
      Intrinsics.checkNotNullParameter(body, "body");
      File localVariableBody = body;
      Map localVariableHeaders = new LinkedHashMap();
      Map $this$signPostRequestConfig_u24lambda_u2d4 = localVariableHeaders;
      $this$signPostRequestConfig_u24lambda_u2d4.put("artifact-type", CollectionsKt.listOf(artifactType.toString()));
      if (productCode != null) {
         $this$signPostRequestConfig_u24lambda_u2d4.put("product-code", CollectionsKt.listOf(productCode.toString()));
      }

      if (diagnosisAccessLevel != null) {
         $this$signPostRequestConfig_u24lambda_u2d4.put("diagnosis-access-level", CollectionsKt.listOf(diagnosisAccessLevel.toString()));
      }

      if (udsAccessLevel != null) {
         $this$signPostRequestConfig_u24lambda_u2d4.put("uds-access-level", CollectionsKt.listOf(udsAccessLevel.toString()));
      }

      Map localVariableQuery = localVariableHeaders;
      localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "application/octet-stream");
      localVariableHeaders.put("Content-Type", "application/octet-stream");
      RequestMethod requestMethod = RequestMethod.POST;
      return new RequestConfig<>(requestMethod, "/sign", localVariableHeaders, localVariableQuery, localVariableBody);
   }

   public InternalApi() {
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
            "Lcom/bosch/ebike/diagnostic/communication/obc/kms/apiPackage/InternalApi$Companion;",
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
         Lazy lazyDelegate = InternalApi.access$getDefaultBasePath$delegate$cp();
         Object basePath = lazyDelegate.getValue();
         Intrinsics.checkNotNullExpressionValue(basePath, "<get-defaultBasePath>(...)");
         return (String)basePath;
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
      public static final InternalApi.Companion$defaultBasePath$2 INSTANCE = new InternalApi.Companion$defaultBasePath$2();

      Companion$defaultBasePath$2() {
         super(0);
      }

      public final String invoke() {
         return System.getProperties()
            .getProperty("com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage.baseUrl", "https://api.connected-biking.cloud/kms-facade");
      }
   }

   // $FF: synthetic class
   // REKONSTRUIERT aus Bytecode: Kotlin-WhenMappings (ResponseType)
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] switchMapping = new int[com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage.infrastructure.ResponseType.values().length];
         switchMapping[com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage.infrastructure.ResponseType.Success.ordinal()] = 1;
         switchMapping[com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage.infrastructure.ResponseType.Informational.ordinal()] = 2;
         switchMapping[com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage.infrastructure.ResponseType.Redirection.ordinal()] = 3;
         switchMapping[com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage.infrastructure.ResponseType.ClientError.ordinal()] = 4;
         switchMapping[com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage.infrastructure.ResponseType.ServerError.ordinal()] = 5;
         $EnumSwitchMapping$0 = switchMapping;
      }
   }
}
