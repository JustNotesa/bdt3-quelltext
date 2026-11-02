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
import com.bosch.ebike.diagnostic.communication.servicecaseSP.client.modelPackage.Product2;
import com.bosch.ebike.diagnostic.communication.servicecaseSP.client.modelPackage.Product2CollectionResponse;
import com.bosch.ebike.diagnostic.communication.servicecaseSP.client.modelPackage.Product2Response;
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
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/apiPackage/Product2Api;",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/invokerPackage/infrastructure/ApiClient;",
         "basePath",
         "",
         "(Ljava/lang/String;)V",
         "addProduct2",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Product2Response;",
         "product2",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Product2;",
         "addProduct2RequestConfig",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/invokerPackage/infrastructure/RequestConfig;",
         "addProduct2WithHttpInfo",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/invokerPackage/infrastructure/ApiInfrastructureResponse;",
         "deleteProduct2ById",
         "id",
         "deleteProduct2ByIdRequestConfig",
         "",
         "deleteProduct2ByIdWithHttpInfo",
         "findProduct2",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Product2CollectionResponse;",
         "limit",
         "",
         "offset",
         "sort",
         "search",
         "populate",
         "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Product2CollectionResponse;",
         "findProduct2RequestConfig",
         "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/invokerPackage/infrastructure/RequestConfig;",
         "findProduct2WithHttpInfo",
         "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/invokerPackage/infrastructure/ApiInfrastructureResponse;",
         "getProduct2ById",
         "getProduct2ByIdRequestConfig",
         "getProduct2ByIdWithHttpInfo",
         "updateProduct2",
         "updateProduct2RequestConfig",
         "updateProduct2WithHttpInfo",
         "Companion",
         "bdp-service-case-SP-client"
   }
)
public final class Product2Api extends ApiClient {
   @NotNull
   public static final Product2Api.Companion Companion = new Product2Api.Companion(null);
   @NotNull
   private static final Lazy<String> defaultBasePath$delegate = LazyKt.lazy(Product2Api.Companion$defaultBasePath$2.INSTANCE);

   public Product2Api(@NotNull String basePath) {
      super(basePath);
      Intrinsics.checkNotNullParameter(basePath, "basePath");
   }

   public Product2Api(String basePath, int mask, DefaultConstructorMarker marker) {
      this(
         (String)((mask & 1) != 0 ? Companion.getDefaultBasePath() : basePath)
      );
   }

   @NotNull
   public final Product2Response addProduct2(@NotNull Product2 product2) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(product2, "product2");
      ApiInfrastructureResponse localVarResponse = this.addProduct2WithHttpInfo(product2);
      switch (Product2Api.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.servicecaseSP.client.invokerPackage.infrastructure.Success<*>"
            );
            Object data = ((Success)localVarResponse).getData();
            Intrinsics.checkNotNull(
               data, "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.servicecaseSP.client.modelPackage.Product2Response"
            );
            return (Product2Response)data;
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
   public final ApiInfrastructureResponse<Product2Response> addProduct2WithHttpInfo(@NotNull Product2 product2) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(product2, "product2");
      RequestConfig localVariableConfig = this.addProduct2RequestConfig(product2);
      return this.<Product2, Product2Response>executeRequest(
         localVariableConfig, Reflection.nullableTypeOf(Product2.class), Reflection.nullableTypeOf(Product2Response.class), Product2Response.class
      );
   }

   @NotNull
   public final RequestConfig<Product2> addProduct2RequestConfig(@NotNull Product2 product2) {
      Intrinsics.checkNotNullParameter(product2, "product2");
      Product2 localVariableBody = product2;
      Map localVariableQuery = new LinkedHashMap();
      Map localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "application/json");
      localVariableHeaders.put("Content-Type", "application/json");
      RequestMethod method = RequestMethod.POST;
      return new RequestConfig<>(method, "/resource/product2", localVariableHeaders, localVariableQuery, localVariableBody);
   }

   @NotNull
   public final Product2Response deleteProduct2ById(@NotNull String id) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(id, "id");
      ApiInfrastructureResponse localVarResponse = this.deleteProduct2ByIdWithHttpInfo(id);
      switch (Product2Api.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.servicecaseSP.client.invokerPackage.infrastructure.Success<*>"
            );
            Object data = ((Success)localVarResponse).getData();
            Intrinsics.checkNotNull(
               data, "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.servicecaseSP.client.modelPackage.Product2Response"
            );
            return (Product2Response)data;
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
   public final ApiInfrastructureResponse<Product2Response> deleteProduct2ByIdWithHttpInfo(@NotNull String id) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(id, "id");
      RequestConfig localVariableConfig = this.deleteProduct2ByIdRequestConfig(id);
      return this.<Unit, Product2Response>executeRequest(
         localVariableConfig, Reflection.nullableTypeOf(Unit.class), Reflection.nullableTypeOf(Product2Response.class), Product2Response.class
      );
   }

   @NotNull
   public final RequestConfig<Unit> deleteProduct2ByIdRequestConfig(@NotNull String id) {
      Intrinsics.checkNotNullParameter(id, "id");
      Void localVariableBody = null;
      Map localVariableQuery = new LinkedHashMap();
      Map localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "application/json");
      RequestMethod method = RequestMethod.DELETE;
      String path = KotlinBruecke.StringsKt_replace$default("/resource/product2/{id}", "{id}", String.valueOf(id), false, 4, null);
      return new RequestConfig<>(method, path, localVariableHeaders, localVariableQuery, localVariableBody);
   }

   @NotNull
   public final Product2CollectionResponse findProduct2(
      @Nullable Integer limit, @Nullable Integer offset, @Nullable String sort, @Nullable String search, @Nullable String populate
   ) throws UnsupportedOperationException, ClientException, ServerException {
      ApiInfrastructureResponse localVarResponse = this.findProduct2WithHttpInfo(limit, offset, sort, search, populate);
      switch (Product2Api.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.servicecaseSP.client.invokerPackage.infrastructure.Success<*>"
            );
            Object data = ((Success)localVarResponse).getData();
            Intrinsics.checkNotNull(
               data,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.servicecaseSP.client.modelPackage.Product2CollectionResponse"
            );
            return (Product2CollectionResponse)data;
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
   public final ApiInfrastructureResponse<Product2CollectionResponse> findProduct2WithHttpInfo(
      @Nullable Integer limit, @Nullable Integer offset, @Nullable String sort, @Nullable String search, @Nullable String populate
   ) throws UnsupportedOperationException, ClientException, ServerException {
      RequestConfig localVariableConfig = this.findProduct2RequestConfig(limit, offset, sort, search, populate);
      return this.<Unit, Product2CollectionResponse>executeRequest(
         localVariableConfig, Reflection.nullableTypeOf(Unit.class), Reflection.nullableTypeOf(Product2CollectionResponse.class), Product2CollectionResponse.class
      );
   }

   @NotNull
   public final RequestConfig<Unit> findProduct2RequestConfig(
      @Nullable Integer limit, @Nullable Integer offset, @Nullable String sort, @Nullable String search, @Nullable String populate
   ) {
      Void localVariableBody = null;
      Map localVariableHeaders = new LinkedHashMap();
      Map $this$findProduct2RequestConfig_u24lambda_u2d0 = localVariableHeaders;
      if (limit != null) {
         $this$findProduct2RequestConfig_u24lambda_u2d0.put("limit", CollectionsKt.listOf(limit.toString()));
      }

      if (offset != null) {
         $this$findProduct2RequestConfig_u24lambda_u2d0.put("offset", CollectionsKt.listOf(offset.toString()));
      }

      if (sort != null) {
         $this$findProduct2RequestConfig_u24lambda_u2d0.put("sort", CollectionsKt.listOf(sort.toString()));
      }

      if (search != null) {
         $this$findProduct2RequestConfig_u24lambda_u2d0.put("search", CollectionsKt.listOf(search.toString()));
      }

      if (populate != null) {
         $this$findProduct2RequestConfig_u24lambda_u2d0.put("populate", CollectionsKt.listOf(populate.toString()));
      }

      Map localVariableQuery = localVariableHeaders;
      localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "application/json");
      RequestMethod method = RequestMethod.GET;
      return new RequestConfig<>(method, "/resource/product2", localVariableHeaders, localVariableQuery, localVariableBody);
   }

   @NotNull
   public final Product2Response getProduct2ById(@NotNull String id, @Nullable String populate) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(id, "id");
      ApiInfrastructureResponse localVarResponse = this.getProduct2ByIdWithHttpInfo(id, populate);
      switch (Product2Api.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.servicecaseSP.client.invokerPackage.infrastructure.Success<*>"
            );
            Object data = ((Success)localVarResponse).getData();
            Intrinsics.checkNotNull(
               data, "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.servicecaseSP.client.modelPackage.Product2Response"
            );
            return (Product2Response)data;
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
   public final ApiInfrastructureResponse<Product2Response> getProduct2ByIdWithHttpInfo(@NotNull String id, @Nullable String populate) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(id, "id");
      RequestConfig localVariableConfig = this.getProduct2ByIdRequestConfig(id, populate);
      return this.<Unit, Product2Response>executeRequest(
         localVariableConfig, Reflection.nullableTypeOf(Unit.class), Reflection.nullableTypeOf(Product2Response.class), Product2Response.class
      );
   }

   @NotNull
   public final RequestConfig<Unit> getProduct2ByIdRequestConfig(@NotNull String id, @Nullable String populate) {
      Intrinsics.checkNotNullParameter(id, "id");
      Void localVariableBody = null;
      Map localVariableHeaders = new LinkedHashMap();
      Map $this$getProduct2ByIdRequestConfig_u24lambda_u2d1 = localVariableHeaders;
      if (populate != null) {
         $this$getProduct2ByIdRequestConfig_u24lambda_u2d1.put("populate", CollectionsKt.listOf(populate.toString()));
      }

      Map localVariableQuery = localVariableHeaders;
      localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "application/json");
      RequestMethod method = RequestMethod.GET;
      String path = KotlinBruecke.StringsKt_replace$default("/resource/product2/{id}", "{id}", String.valueOf(id), false, 4, null);
      return new RequestConfig<>(method, path, localVariableHeaders, localVariableQuery, localVariableBody);
   }

   @NotNull
   public final Product2Response updateProduct2(@NotNull String id, @NotNull Product2 product2) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(product2, "product2");
      ApiInfrastructureResponse localVarResponse = this.updateProduct2WithHttpInfo(id, product2);
      switch (Product2Api.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.servicecaseSP.client.invokerPackage.infrastructure.Success<*>"
            );
            Object data = ((Success)localVarResponse).getData();
            Intrinsics.checkNotNull(
               data, "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.servicecaseSP.client.modelPackage.Product2Response"
            );
            return (Product2Response)data;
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
   public final ApiInfrastructureResponse<Product2Response> updateProduct2WithHttpInfo(@NotNull String id, @NotNull Product2 product2) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(product2, "product2");
      RequestConfig localVariableConfig = this.updateProduct2RequestConfig(id, product2);
      return this.<Product2, Product2Response>executeRequest(
         localVariableConfig, Reflection.nullableTypeOf(Product2.class), Reflection.nullableTypeOf(Product2Response.class), Product2Response.class
      );
   }

   @NotNull
   public final RequestConfig<Product2> updateProduct2RequestConfig(@NotNull String id, @NotNull Product2 product2) {
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(product2, "product2");
      Product2 localVariableBody = product2;
      Map localVariableQuery = new LinkedHashMap();
      Map localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "application/json");
      localVariableHeaders.put("Content-Type", "application/json");
      RequestMethod method = RequestMethod.PATCH;
      String path = KotlinBruecke.StringsKt_replace$default("/resource/product2/{id}", "{id}", String.valueOf(id), false, 4, null);
      return new RequestConfig<>(method, path, localVariableHeaders, localVariableQuery, localVariableBody);
   }

   public Product2Api() {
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
            "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/apiPackage/Product2Api$Companion;",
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
         Lazy lazyDelegate = Product2Api.access$getDefaultBasePath$delegate$cp();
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
      public static final Product2Api.Companion$defaultBasePath$2 INSTANCE = new Product2Api.Companion$defaultBasePath$2();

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

   // Nachbildung der synthetischen Kotlin-Klasse Product2Api$WhenMappings (when ueber ResponseType).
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
