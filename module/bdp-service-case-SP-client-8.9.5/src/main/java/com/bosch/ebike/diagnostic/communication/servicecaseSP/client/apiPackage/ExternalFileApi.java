package com.bosch.ebike.diagnostic.communication.servicecaseSP.client.apiPackage;

import com.bosch.ebike.diagnostic.communication.servicecaseSP.client.invokerPackage.infrastructure.ApiClient;
import com.bosch.ebike.diagnostic.communication.servicecaseSP.client.invokerPackage.infrastructure.ApiInfrastructureResponse;
import com.bosch.ebike.diagnostic.communication.servicecaseSP.client.invokerPackage.infrastructure.ClientError;
import com.bosch.ebike.diagnostic.communication.servicecaseSP.client.invokerPackage.infrastructure.ClientException;
import com.bosch.ebike.diagnostic.communication.servicecaseSP.client.invokerPackage.infrastructure.Informational;
import com.bosch.ebike.diagnostic.communication.servicecaseSP.client.invokerPackage.infrastructure.Redirection;
import com.bosch.ebike.diagnostic.communication.servicecaseSP.client.invokerPackage.infrastructure.RequestConfig;
import com.bosch.ebike.diagnostic.communication.servicecaseSP.client.invokerPackage.infrastructure.RequestMethod;
import com.bosch.ebike.diagnostic.communication.servicecaseSP.client.invokerPackage.infrastructure.ResponseExtensionsKt;
import com.bosch.ebike.diagnostic.communication.servicecaseSP.client.invokerPackage.infrastructure.Serializer;
import com.bosch.ebike.diagnostic.communication.servicecaseSP.client.invokerPackage.infrastructure.ResponseType;
import com.bosch.ebike.diagnostic.communication.servicecaseSP.client.invokerPackage.infrastructure.ServerError;
import com.bosch.ebike.diagnostic.communication.servicecaseSP.client.invokerPackage.infrastructure.ServerException;
import com.bosch.ebike.diagnostic.communication.servicecaseSP.client.invokerPackage.infrastructure.Success;
import com.bosch.ebike.diagnostic.communication.servicecaseSP.client.modelPackage.ExternalFile;
import com.bosch.ebike.diagnostic.communication.servicecaseSP.client.modelPackage.ExternalFileCollectionResponse;
import com.bosch.ebike.diagnostic.communication.servicecaseSP.client.modelPackage.ExternalFileResponse;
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
   d1 = "\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\u0018\u0000 %2\u00020\u0001:\u0001%B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n2\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\f2\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0003J\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\n2\u0006\u0010\u000e\u001a\u00020\u0003J\u0016\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\f2\u0006\u0010\u000e\u001a\u00020\u0003J=\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u001aJC\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00100\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u001cJE\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u001eJ\u0018\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u0003J\u001e\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00100\n2\u0006\u0010\u000e\u001a\u00020\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u0003J \u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\f2\u0006\u0010\u000e\u001a\u00020\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u0003J\u0016\u0010\"\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bJ\u001c\u0010#\u001a\b\u0012\u0004\u0012\u00020\b0\n2\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bJ\u001e\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\f2\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b\u00a8\u0006&",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/apiPackage/ExternalFileApi;",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/invokerPackage/infrastructure/ApiClient;",
         "basePath",
         "",
         "(Ljava/lang/String;)V",
         "addExternalFile",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/ExternalFileResponse;",
         "externalFile",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/ExternalFile;",
         "addExternalFileRequestConfig",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/invokerPackage/infrastructure/RequestConfig;",
         "addExternalFileWithHttpInfo",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/invokerPackage/infrastructure/ApiInfrastructureResponse;",
         "deleteExternalFileById",
         "id",
         "deleteExternalFileByIdRequestConfig",
         "",
         "deleteExternalFileByIdWithHttpInfo",
         "findExternalFile",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/ExternalFileCollectionResponse;",
         "limit",
         "",
         "offset",
         "sort",
         "search",
         "populate",
         "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/ExternalFileCollectionResponse;",
         "findExternalFileRequestConfig",
         "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/invokerPackage/infrastructure/RequestConfig;",
         "findExternalFileWithHttpInfo",
         "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/invokerPackage/infrastructure/ApiInfrastructureResponse;",
         "getExternalFileById",
         "getExternalFileByIdRequestConfig",
         "getExternalFileByIdWithHttpInfo",
         "updateExternalFile",
         "updateExternalFileRequestConfig",
         "updateExternalFileWithHttpInfo",
         "Companion",
         "bdp-service-case-SP-client"
   }
)
public final class ExternalFileApi extends ApiClient {
   @NotNull
   public static final ExternalFileApi.Companion Companion = new ExternalFileApi.Companion(null);
   @NotNull
   private static final Lazy<String> defaultBasePath$delegate = LazyKt.lazy(ExternalFileApi.Companion$defaultBasePath$2.INSTANCE);

   public ExternalFileApi(@NotNull String basePath) {
      super(basePath);
      Intrinsics.checkNotNullParameter(basePath, "basePath");
   }

   public ExternalFileApi(String basePath, int mask, DefaultConstructorMarker marker) {
      this(
         (String)((mask & 1) != 0 ? Companion.getDefaultBasePath() : basePath)
      );
   }

   @NotNull
   public final ExternalFileResponse addExternalFile(@NotNull ExternalFile externalFile) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(externalFile, "externalFile");
      ApiInfrastructureResponse localVarResponse = this.addExternalFileWithHttpInfo(externalFile);
      switch (ExternalFileApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.servicecaseSP.client.invokerPackage.infrastructure.Success<*>"
            );
            Object data = ((Success)localVarResponse).getData();
            Intrinsics.checkNotNull(
               data, "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.servicecaseSP.client.modelPackage.ExternalFileResponse"
            );
            return (ExternalFileResponse)data;
         case 2:
            throw new UnsupportedOperationException("Client does not support Informational responses.");
         case 3:
            throw new UnsupportedOperationException("Client does not support Redirection responses.");
         case 4:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.servicecaseSP.client.invokerPackage.infrastructure.ClientError<*>"
            );
            ClientError localVarError = (ClientError)localVarResponse;
            ClientException clientException;
            int clientStatusCode = localVarError.getStatusCode();
            String clientErrorMessage = localVarError.getMessage();
            if (clientErrorMessage == null) {
               clientErrorMessage = "";
            }

            clientException = new ClientException("Client error : " + clientStatusCode + " " + clientErrorMessage, localVarError.getStatusCode(), localVarResponse);
            throw clientException;
         case 5:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.servicecaseSP.client.invokerPackage.infrastructure.ServerError<*>"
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
   public final ApiInfrastructureResponse<ExternalFileResponse> addExternalFileWithHttpInfo(@NotNull ExternalFile externalFile) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(externalFile, "externalFile");
      RequestConfig localVariableConfig = this.addExternalFileRequestConfig(externalFile);
      return this.<ExternalFile, ExternalFileResponse>executeRequest(
         localVariableConfig, Reflection.nullableTypeOf(ExternalFile.class), Reflection.nullableTypeOf(ExternalFileResponse.class), ExternalFileResponse.class
      );
   }

   @NotNull
   public final RequestConfig<ExternalFile> addExternalFileRequestConfig(@NotNull ExternalFile externalFile) {
      Intrinsics.checkNotNullParameter(externalFile, "externalFile");
      ExternalFile localVariableBody = externalFile;
      Map localVariableQuery = new LinkedHashMap();
      Map localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "application/json");
      localVariableHeaders.put("Content-Type", "application/json");
      RequestMethod method = RequestMethod.POST;
      return new RequestConfig<>(method, "/resource/external-file", localVariableHeaders, localVariableQuery, localVariableBody);
   }

   @NotNull
   public final ExternalFileResponse deleteExternalFileById(@NotNull String id) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(id, "id");
      ApiInfrastructureResponse localVarResponse = this.deleteExternalFileByIdWithHttpInfo(id);
      switch (ExternalFileApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.servicecaseSP.client.invokerPackage.infrastructure.Success<*>"
            );
            Object data = ((Success)localVarResponse).getData();
            Intrinsics.checkNotNull(
               data, "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.servicecaseSP.client.modelPackage.ExternalFileResponse"
            );
            return (ExternalFileResponse)data;
         case 2:
            throw new UnsupportedOperationException("Client does not support Informational responses.");
         case 3:
            throw new UnsupportedOperationException("Client does not support Redirection responses.");
         case 4:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.servicecaseSP.client.invokerPackage.infrastructure.ClientError<*>"
            );
            ClientError localVarError = (ClientError)localVarResponse;
            ClientException clientException;
            int clientStatusCode = localVarError.getStatusCode();
            String clientErrorMessage = localVarError.getMessage();
            if (clientErrorMessage == null) {
               clientErrorMessage = "";
            }

            clientException = new ClientException("Client error : " + clientStatusCode + " " + clientErrorMessage, localVarError.getStatusCode(), localVarResponse);
            throw clientException;
         case 5:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.servicecaseSP.client.invokerPackage.infrastructure.ServerError<*>"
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
   public final ApiInfrastructureResponse<ExternalFileResponse> deleteExternalFileByIdWithHttpInfo(@NotNull String id) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(id, "id");
      RequestConfig localVariableConfig = this.deleteExternalFileByIdRequestConfig(id);
      return this.<Unit, ExternalFileResponse>executeRequest(
         localVariableConfig, Reflection.nullableTypeOf(Unit.class), Reflection.nullableTypeOf(ExternalFileResponse.class), ExternalFileResponse.class
      );
   }

   @NotNull
   public final RequestConfig<Unit> deleteExternalFileByIdRequestConfig(@NotNull String id) {
      Intrinsics.checkNotNullParameter(id, "id");
      Void localVariableBody = null;
      Map localVariableQuery = new LinkedHashMap();
      Map localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "application/json");
      RequestMethod method = RequestMethod.DELETE;
      String path = KotlinBruecke.StringsKt_replace$default("/resource/external-file/{id}", "{id}", String.valueOf(id), false, 4, null);
      return new RequestConfig<>(method, path, localVariableHeaders, localVariableQuery, localVariableBody);
   }

   @NotNull
   public final ExternalFileCollectionResponse findExternalFile(
      @Nullable Integer limit, @Nullable Integer offset, @Nullable String sort, @Nullable String search, @Nullable String populate
   ) throws UnsupportedOperationException, ClientException, ServerException {
      ApiInfrastructureResponse localVarResponse = this.findExternalFileWithHttpInfo(limit, offset, sort, search, populate);
      switch (ExternalFileApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.servicecaseSP.client.invokerPackage.infrastructure.Success<*>"
            );
            Object data = ((Success)localVarResponse).getData();
            Intrinsics.checkNotNull(
               data,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.servicecaseSP.client.modelPackage.ExternalFileCollectionResponse"
            );
            return (ExternalFileCollectionResponse)data;
         case 2:
            throw new UnsupportedOperationException("Client does not support Informational responses.");
         case 3:
            throw new UnsupportedOperationException("Client does not support Redirection responses.");
         case 4:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.servicecaseSP.client.invokerPackage.infrastructure.ClientError<*>"
            );
            ClientError localVarError = (ClientError)localVarResponse;
            ClientException clientException;
            int clientStatusCode = localVarError.getStatusCode();
            String clientErrorMessage = localVarError.getMessage();
            if (clientErrorMessage == null) {
               clientErrorMessage = "";
            }

            clientException = new ClientException("Client error : " + clientStatusCode + " " + clientErrorMessage, localVarError.getStatusCode(), localVarResponse);
            throw clientException;
         case 5:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.servicecaseSP.client.invokerPackage.infrastructure.ServerError<*>"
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
   public final ApiInfrastructureResponse<ExternalFileCollectionResponse> findExternalFileWithHttpInfo(
      @Nullable Integer limit, @Nullable Integer offset, @Nullable String sort, @Nullable String search, @Nullable String populate
   ) throws UnsupportedOperationException, ClientException, ServerException {
      RequestConfig localVariableConfig = this.findExternalFileRequestConfig(limit, offset, sort, search, populate);
      return this.<Unit, ExternalFileCollectionResponse>executeRequest(
         localVariableConfig, Reflection.nullableTypeOf(Unit.class), Reflection.nullableTypeOf(ExternalFileCollectionResponse.class), ExternalFileCollectionResponse.class
      );
   }

   @NotNull
   public final RequestConfig<Unit> findExternalFileRequestConfig(
      @Nullable Integer limit, @Nullable Integer offset, @Nullable String sort, @Nullable String search, @Nullable String populate
   ) {
      Void localVariableBody = null;
      Map localVariableHeaders = new LinkedHashMap();
      Map $this$findExternalFileRequestConfig_u24lambda_u2d0 = localVariableHeaders;
      if (limit != null) {
         $this$findExternalFileRequestConfig_u24lambda_u2d0.put("limit", CollectionsKt.listOf(limit.toString()));
      }

      if (offset != null) {
         $this$findExternalFileRequestConfig_u24lambda_u2d0.put("offset", CollectionsKt.listOf(offset.toString()));
      }

      if (sort != null) {
         $this$findExternalFileRequestConfig_u24lambda_u2d0.put("sort", CollectionsKt.listOf(sort.toString()));
      }

      if (search != null) {
         $this$findExternalFileRequestConfig_u24lambda_u2d0.put("search", CollectionsKt.listOf(search.toString()));
      }

      if (populate != null) {
         $this$findExternalFileRequestConfig_u24lambda_u2d0.put("populate", CollectionsKt.listOf(populate.toString()));
      }

      Map localVariableQuery = localVariableHeaders;
      localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "application/json");
      RequestMethod method = RequestMethod.GET;
      return new RequestConfig<>(method, "/resource/external-file", localVariableHeaders, localVariableQuery, localVariableBody);
   }

   @NotNull
   public final ExternalFileResponse getExternalFileById(@NotNull String id, @Nullable String populate) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(id, "id");
      ApiInfrastructureResponse localVarResponse = this.getExternalFileByIdWithHttpInfo(id, populate);
      switch (ExternalFileApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.servicecaseSP.client.invokerPackage.infrastructure.Success<*>"
            );
            Object data = ((Success)localVarResponse).getData();
            Intrinsics.checkNotNull(
               data, "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.servicecaseSP.client.modelPackage.ExternalFileResponse"
            );
            return (ExternalFileResponse)data;
         case 2:
            throw new UnsupportedOperationException("Client does not support Informational responses.");
         case 3:
            throw new UnsupportedOperationException("Client does not support Redirection responses.");
         case 4:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.servicecaseSP.client.invokerPackage.infrastructure.ClientError<*>"
            );
            ClientError localVarError = (ClientError)localVarResponse;
            ClientException clientException;
            int clientStatusCode = localVarError.getStatusCode();
            String clientErrorMessage = localVarError.getMessage();
            if (clientErrorMessage == null) {
               clientErrorMessage = "";
            }

            clientException = new ClientException("Client error : " + clientStatusCode + " " + clientErrorMessage, localVarError.getStatusCode(), localVarResponse);
            throw clientException;
         case 5:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.servicecaseSP.client.invokerPackage.infrastructure.ServerError<*>"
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
   public final ApiInfrastructureResponse<ExternalFileResponse> getExternalFileByIdWithHttpInfo(@NotNull String id, @Nullable String populate) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(id, "id");
      RequestConfig localVariableConfig = this.getExternalFileByIdRequestConfig(id, populate);
      return this.<Unit, ExternalFileResponse>executeRequest(
         localVariableConfig, Reflection.nullableTypeOf(Unit.class), Reflection.nullableTypeOf(ExternalFileResponse.class), ExternalFileResponse.class
      );
   }

   @NotNull
   public final RequestConfig<Unit> getExternalFileByIdRequestConfig(@NotNull String id, @Nullable String populate) {
      Intrinsics.checkNotNullParameter(id, "id");
      Void localVariableBody = null;
      Map localVariableHeaders = new LinkedHashMap();
      Map $this$getExternalFileByIdRequestConfig_u24lambda_u2d1 = localVariableHeaders;
      if (populate != null) {
         $this$getExternalFileByIdRequestConfig_u24lambda_u2d1.put("populate", CollectionsKt.listOf(populate.toString()));
      }

      Map localVariableQuery = localVariableHeaders;
      localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "application/json");
      RequestMethod method = RequestMethod.GET;
      String path = KotlinBruecke.StringsKt_replace$default("/resource/external-file/{id}", "{id}", String.valueOf(id), false, 4, null);
      return new RequestConfig<>(method, path, localVariableHeaders, localVariableQuery, localVariableBody);
   }

   @NotNull
   public final ExternalFileResponse updateExternalFile(@NotNull String id, @NotNull ExternalFile externalFile) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(externalFile, "externalFile");
      ApiInfrastructureResponse localVarResponse = this.updateExternalFileWithHttpInfo(id, externalFile);
      switch (ExternalFileApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.servicecaseSP.client.invokerPackage.infrastructure.Success<*>"
            );
            Object data = ((Success)localVarResponse).getData();
            Intrinsics.checkNotNull(
               data, "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.servicecaseSP.client.modelPackage.ExternalFileResponse"
            );
            return (ExternalFileResponse)data;
         case 2:
            throw new UnsupportedOperationException("Client does not support Informational responses.");
         case 3:
            throw new UnsupportedOperationException("Client does not support Redirection responses.");
         case 4:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.servicecaseSP.client.invokerPackage.infrastructure.ClientError<*>"
            );
            ClientError localVarError = (ClientError)localVarResponse;
            ClientException clientException;
            int clientStatusCode = localVarError.getStatusCode();
            String clientErrorMessage = localVarError.getMessage();
            if (clientErrorMessage == null) {
               clientErrorMessage = "";
            }

            clientException = new ClientException("Client error : " + clientStatusCode + " " + clientErrorMessage, localVarError.getStatusCode(), localVarResponse);
            throw clientException;
         case 5:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.servicecaseSP.client.invokerPackage.infrastructure.ServerError<*>"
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
   public final ApiInfrastructureResponse<ExternalFileResponse> updateExternalFileWithHttpInfo(@NotNull String id, @NotNull ExternalFile externalFile) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(externalFile, "externalFile");
      RequestConfig localVariableConfig = this.updateExternalFileRequestConfig(id, externalFile);
      return this.<ExternalFile, ExternalFileResponse>executeRequest(
         localVariableConfig, Reflection.nullableTypeOf(ExternalFile.class), Reflection.nullableTypeOf(ExternalFileResponse.class), ExternalFileResponse.class
      );
   }

   @NotNull
   public final RequestConfig<ExternalFile> updateExternalFileRequestConfig(@NotNull String id, @NotNull ExternalFile externalFile) {
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(externalFile, "externalFile");
      ExternalFile localVariableBody = externalFile;
      Map localVariableQuery = new LinkedHashMap();
      Map localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "application/json");
      localVariableHeaders.put("Content-Type", "application/json");
      RequestMethod method = RequestMethod.PATCH;
      String path = KotlinBruecke.StringsKt_replace$default("/resource/external-file/{id}", "{id}", String.valueOf(id), false, 4, null);
      return new RequestConfig<>(method, path, localVariableHeaders, localVariableQuery, localVariableBody);
   }

   public ExternalFileApi() {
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
            "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/apiPackage/ExternalFileApi$Companion;",
            "",
            "()V",
            "defaultBasePath",
            "",
            "getDefaultBasePath$annotations",
            "getDefaultBasePath",
            "()Ljava/lang/String;",
            "defaultBasePath$delegate",
            "Lkotlin/Lazy;",
            "bdp-service-case-SP-client"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final String getDefaultBasePath() {
         Lazy lazyDelegate = ExternalFileApi.access$getDefaultBasePath$delegate$cp();
         Object value = lazyDelegate.getValue();
         Intrinsics.checkNotNullExpressionValue(value, "<get-defaultBasePath>(...)");
         return (String)value;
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
      public static final ExternalFileApi.Companion$defaultBasePath$2 INSTANCE = new ExternalFileApi.Companion$defaultBasePath$2();

      Companion$defaultBasePath$2() {
         super(0);
      }

      public final String invoke() {
         return System.getProperties()
            .getProperty(
               "com.bosch.ebike.diagnostic.communication.servicecaseSP.client.invokerPackage.baseUrl", "https://crm-sf-api.prod.connected-biking.cloud"
            );
      }
   }

   // Nachbildung der synthetischen Kotlin-Klasse ExternalFileApi$WhenMappings (when ueber ResponseType).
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
