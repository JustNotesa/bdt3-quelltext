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
import com.bosch.ebike.diagnostic.communication.servicecaseSP.client.modelPackage.Case;
import com.bosch.ebike.diagnostic.communication.servicecaseSP.client.modelPackage.CaseCollectionResponse;
import com.bosch.ebike.diagnostic.communication.servicecaseSP.client.modelPackage.CaseResponse;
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
   d1 = "\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0001,B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n2\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\f2\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0003J\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\n2\u0006\u0010\u000e\u001a\u00020\u0003J\u0016\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\f2\u0006\u0010\u000e\u001a\u00020\u0003JE\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u001bJK\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00100\n2\u0006\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u001dJM\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\f2\u0006\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u001fJ\u0018\u0010 \u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003J\u001e\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00100\n2\u0006\u0010\u000e\u001a\u00020\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003J \u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\f2\u0006\u0010\u000e\u001a\u00020\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003J\u000e\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&J\u0014\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00100\n2\u0006\u0010%\u001a\u00020&J\u0016\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0\f2\u0006\u0010%\u001a\u00020&J\u001e\u0010)\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bJ$\u0010*\u001a\b\u0012\u0004\u0012\u00020\b0\n2\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bJ&\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\f2\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b\u00a8\u0006-",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/apiPackage/CaseApi;",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/invokerPackage/infrastructure/ApiClient;",
         "basePath",
         "",
         "(Ljava/lang/String;)V",
         "addCase",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/CaseResponse;",
         "case",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Case;",
         "addCaseRequestConfig",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/invokerPackage/infrastructure/RequestConfig;",
         "addCaseWithHttpInfo",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/invokerPackage/infrastructure/ApiInfrastructureResponse;",
         "deleteCaseById",
         "id",
         "deleteCaseByIdRequestConfig",
         "",
         "deleteCaseByIdWithHttpInfo",
         "findCase",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/CaseCollectionResponse;",
         "userAgent",
         "limit",
         "",
         "offset",
         "sort",
         "search",
         "populate",
         "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/CaseCollectionResponse;",
         "findCaseRequestConfig",
         "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/invokerPackage/infrastructure/RequestConfig;",
         "findCaseWithHttpInfo",
         "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/invokerPackage/infrastructure/ApiInfrastructureResponse;",
         "getCaseById",
         "getCaseByIdRequestConfig",
         "getCaseByIdWithHttpInfo",
         "getCreateCaseFormState",
         "",
         "transactionId",
         "Ljava/util/UUID;",
         "getCreateCaseFormStateRequestConfig",
         "getCreateCaseFormStateWithHttpInfo",
         "updateCase",
         "updateCaseRequestConfig",
         "updateCaseWithHttpInfo",
         "Companion",
         "bdp-service-case-SP-client"
   }
)
public final class CaseApi extends ApiClient {
   @NotNull
   public static final CaseApi.Companion Companion = new CaseApi.Companion(null);
   @NotNull
   private static final Lazy<String> defaultBasePath$delegate = LazyKt.lazy(CaseApi.Companion$defaultBasePath$2.INSTANCE);

   public CaseApi(@NotNull String basePath) {
      super(basePath);
      Intrinsics.checkNotNullParameter(basePath, "basePath");
   }

   public CaseApi(String var1, int var2, DefaultConstructorMarker var3) {
      this(
         (String)((var2 & 1) != 0 ? Companion.getDefaultBasePath() : var1)
      );
   }

   @NotNull
   public final CaseResponse addCase(@NotNull Case case_) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(case_, "case");
      ApiInfrastructureResponse localVarResponse = this.addCaseWithHttpInfo(case_);
      switch (CaseApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.servicecaseSP.client.invokerPackage.infrastructure.Success<*>"
            );
            Object var6 = ((Success)localVarResponse).getData();
            Intrinsics.checkNotNull(
               var6, "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.servicecaseSP.client.modelPackage.CaseResponse"
            );
            return (CaseResponse)var6;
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
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.servicecaseSP.client.invokerPackage.infrastructure.ServerError<*>"
            );
            ServerError localVarServerError = (ServerError)localVarResponse;
            ServerException var10000;
            int var10002 = localVarServerError.getStatusCode();
            String var10003 = localVarServerError.getMessage();
            if (var10003 == null) {
               var10003 = "";
            }

            var10000 = new ServerException(
               "Server error : " + var10002 + " " + var10003, localVarServerError.getStatusCode(), localVarResponse
            );
            throw var10000;
         default:
            throw new NoWhenBranchMatchedException();
      }
   }

   @NotNull
   public final ApiInfrastructureResponse<CaseResponse> addCaseWithHttpInfo(@NotNull Case case_) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(case_, "case");
      RequestConfig localVariableConfig = this.addCaseRequestConfig(case_);
      return this.<Case, CaseResponse>executeRequest(
         localVariableConfig, Reflection.nullableTypeOf(Case.class), Reflection.nullableTypeOf(CaseResponse.class), CaseResponse.class
      );
   }

   @NotNull
   public final RequestConfig<Case> addCaseRequestConfig(@NotNull Case case_) {
      Intrinsics.checkNotNullParameter(case_, "case");
      Case localVariableBody = case_;
      Map localVariableQuery = new LinkedHashMap();
      Map localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "application/json");
      localVariableHeaders.put("Content-Type", "application/json");
      RequestMethod var5 = RequestMethod.POST;
      return new RequestConfig<>(var5, "/resource/case", localVariableHeaders, localVariableQuery, localVariableBody);
   }

   @NotNull
   public final CaseResponse deleteCaseById(@NotNull String id) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(id, "id");
      ApiInfrastructureResponse localVarResponse = this.deleteCaseByIdWithHttpInfo(id);
      switch (CaseApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.servicecaseSP.client.invokerPackage.infrastructure.Success<*>"
            );
            Object var6 = ((Success)localVarResponse).getData();
            Intrinsics.checkNotNull(
               var6, "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.servicecaseSP.client.modelPackage.CaseResponse"
            );
            return (CaseResponse)var6;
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
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.servicecaseSP.client.invokerPackage.infrastructure.ServerError<*>"
            );
            ServerError localVarServerError = (ServerError)localVarResponse;
            ServerException var10000;
            int var10002 = localVarServerError.getStatusCode();
            String var10003 = localVarServerError.getMessage();
            if (var10003 == null) {
               var10003 = "";
            }

            var10000 = new ServerException(
               "Server error : " + var10002 + " " + var10003, localVarServerError.getStatusCode(), localVarResponse
            );
            throw var10000;
         default:
            throw new NoWhenBranchMatchedException();
      }
   }

   @NotNull
   public final ApiInfrastructureResponse<CaseResponse> deleteCaseByIdWithHttpInfo(@NotNull String id) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(id, "id");
      RequestConfig localVariableConfig = this.deleteCaseByIdRequestConfig(id);
      return this.<Unit, CaseResponse>executeRequest(
         localVariableConfig, Reflection.nullableTypeOf(Unit.class), Reflection.nullableTypeOf(CaseResponse.class), CaseResponse.class
      );
   }

   @NotNull
   public final RequestConfig<Unit> deleteCaseByIdRequestConfig(@NotNull String id) {
      Intrinsics.checkNotNullParameter(id, "id");
      Void localVariableBody = null;
      Map localVariableQuery = new LinkedHashMap();
      Map localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "application/json");
      RequestMethod var5 = RequestMethod.DELETE;
      String var6 = KotlinBruecke.StringsKt_replace$default("/resource/case/{id}", "{id}", String.valueOf(id), false, 4, null);
      return new RequestConfig<>(var5, var6, localVariableHeaders, localVariableQuery, localVariableBody);
   }

   @NotNull
   public final CaseCollectionResponse findCase(
      @NotNull String userAgent, @Nullable Integer limit, @Nullable Integer offset, @Nullable String sort, @Nullable String search, @Nullable String populate
   ) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      ApiInfrastructureResponse localVarResponse = this.findCaseWithHttpInfo(userAgent, limit, offset, sort, search, populate);
      switch (CaseApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.servicecaseSP.client.invokerPackage.infrastructure.Success<*>"
            );
            Object var11 = ((Success)localVarResponse).getData();
            Intrinsics.checkNotNull(
               var11, "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.servicecaseSP.client.modelPackage.CaseCollectionResponse"
            );
            return (CaseCollectionResponse)var11;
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
            ClientException var10;
            int var12 = localVarError.getStatusCode();
            String var13 = localVarError.getMessage();
            if (var13 == null) {
               var13 = "";
            }

            var10 = new ClientException("Client error : " + var12 + " " + var13, localVarError.getStatusCode(), localVarResponse);
            throw var10;
         case 5:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.servicecaseSP.client.invokerPackage.infrastructure.ServerError<*>"
            );
            ServerError localVarServerError = (ServerError)localVarResponse;
            ServerException var10000;
            int var10002 = localVarServerError.getStatusCode();
            String var10003 = localVarServerError.getMessage();
            if (var10003 == null) {
               var10003 = "";
            }

            var10000 = new ServerException(
               "Server error : " + var10002 + " " + var10003, localVarServerError.getStatusCode(), localVarResponse
            );
            throw var10000;
         default:
            throw new NoWhenBranchMatchedException();
      }
   }

   @NotNull
   public final ApiInfrastructureResponse<CaseCollectionResponse> findCaseWithHttpInfo(
      @NotNull String userAgent, @Nullable Integer limit, @Nullable Integer offset, @Nullable String sort, @Nullable String search, @Nullable String populate
   ) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      RequestConfig localVariableConfig = this.findCaseRequestConfig(userAgent, limit, offset, sort, search, populate);
      return this.<Unit, CaseCollectionResponse>executeRequest(
         localVariableConfig, Reflection.nullableTypeOf(Unit.class), Reflection.nullableTypeOf(CaseCollectionResponse.class), CaseCollectionResponse.class
      );
   }

   @NotNull
   public final RequestConfig<Unit> findCaseRequestConfig(
      @NotNull String userAgent, @Nullable Integer limit, @Nullable Integer offset, @Nullable String sort, @Nullable String search, @Nullable String populate
   ) {
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Void localVariableBody = null;
      Map localVariableHeaders = new LinkedHashMap();
      Map $this$findCaseRequestConfig_u24lambda_u2d0 = localVariableHeaders;
      int $i$a$$apply$CaseApi$findCaseRequestConfig$localVariableQuery$1 = 0;
      if (limit != null) {
         $this$findCaseRequestConfig_u24lambda_u2d0.put("limit", CollectionsKt.listOf(limit.toString()));
      }

      if (offset != null) {
         $this$findCaseRequestConfig_u24lambda_u2d0.put("offset", CollectionsKt.listOf(offset.toString()));
      }

      if (sort != null) {
         $this$findCaseRequestConfig_u24lambda_u2d0.put("sort", CollectionsKt.listOf(sort.toString()));
      }

      if (search != null) {
         $this$findCaseRequestConfig_u24lambda_u2d0.put("search", CollectionsKt.listOf(search.toString()));
      }

      if (populate != null) {
         $this$findCaseRequestConfig_u24lambda_u2d0.put("populate", CollectionsKt.listOf(populate.toString()));
      }

      Map localVariableQuery = localVariableHeaders;
      localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "application/json");
      String var14 = userAgent;
      String $this$findCaseRequestConfig_u24lambda_u2d1 = var14;
      int $i$a$$apply$CaseApi$findCaseRequestConfig$1 = 0;
      localVariableHeaders.put("User-Agent", $this$findCaseRequestConfig_u24lambda_u2d1.toString());
      RequestMethod var15 = RequestMethod.GET;
      return new RequestConfig<>(var15, "/resource/case", localVariableHeaders, localVariableQuery, localVariableBody);
   }

   @NotNull
   public final CaseResponse getCaseById(@NotNull String id, @Nullable String populate) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(id, "id");
      ApiInfrastructureResponse localVarResponse = this.getCaseByIdWithHttpInfo(id, populate);
      switch (CaseApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.servicecaseSP.client.invokerPackage.infrastructure.Success<*>"
            );
            Object var7 = ((Success)localVarResponse).getData();
            Intrinsics.checkNotNull(
               var7, "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.servicecaseSP.client.modelPackage.CaseResponse"
            );
            return (CaseResponse)var7;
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
            ClientException var6;
            int var8 = localVarError.getStatusCode();
            String var9 = localVarError.getMessage();
            if (var9 == null) {
               var9 = "";
            }

            var6 = new ClientException("Client error : " + var8 + " " + var9, localVarError.getStatusCode(), localVarResponse);
            throw var6;
         case 5:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.servicecaseSP.client.invokerPackage.infrastructure.ServerError<*>"
            );
            ServerError localVarServerError = (ServerError)localVarResponse;
            ServerException var10000;
            int var10002 = localVarServerError.getStatusCode();
            String var10003 = localVarServerError.getMessage();
            if (var10003 == null) {
               var10003 = "";
            }

            var10000 = new ServerException(
               "Server error : " + var10002 + " " + var10003, localVarServerError.getStatusCode(), localVarResponse
            );
            throw var10000;
         default:
            throw new NoWhenBranchMatchedException();
      }
   }

   @NotNull
   public final ApiInfrastructureResponse<CaseResponse> getCaseByIdWithHttpInfo(@NotNull String id, @Nullable String populate) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(id, "id");
      RequestConfig localVariableConfig = this.getCaseByIdRequestConfig(id, populate);
      return this.<Unit, CaseResponse>executeRequest(
         localVariableConfig, Reflection.nullableTypeOf(Unit.class), Reflection.nullableTypeOf(CaseResponse.class), CaseResponse.class
      );
   }

   @NotNull
   public final RequestConfig<Unit> getCaseByIdRequestConfig(@NotNull String id, @Nullable String populate) {
      Intrinsics.checkNotNullParameter(id, "id");
      Void localVariableBody = null;
      Map localVariableHeaders = new LinkedHashMap();
      Map $this$getCaseByIdRequestConfig_u24lambda_u2d2 = localVariableHeaders;
      int $i$a$$apply$CaseApi$getCaseByIdRequestConfig$localVariableQuery$1 = 0;
      if (populate != null) {
         $this$getCaseByIdRequestConfig_u24lambda_u2d2.put("populate", CollectionsKt.listOf(populate.toString()));
      }

      Map localVariableQuery = localVariableHeaders;
      localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "application/json");
      RequestMethod var9 = RequestMethod.GET;
      String var10 = KotlinBruecke.StringsKt_replace$default("/resource/case/{id}", "{id}", String.valueOf(id), false, 4, null);
      return new RequestConfig<>(var9, var10, localVariableHeaders, localVariableQuery, localVariableBody);
   }

   @NotNull
   public final Object getCreateCaseFormState(@NotNull UUID transactionId) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(transactionId, "transactionId");
      ApiInfrastructureResponse localVarResponse = this.getCreateCaseFormStateWithHttpInfo(transactionId);
      switch (CaseApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.servicecaseSP.client.invokerPackage.infrastructure.Success<*>"
            );
            Object var6 = ((Success)localVarResponse).getData();
            Intrinsics.checkNotNull(var6, "null cannot be cast to non-null type kotlin.Any");
            return var6;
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
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.servicecaseSP.client.invokerPackage.infrastructure.ServerError<*>"
            );
            ServerError localVarServerError = (ServerError)localVarResponse;
            ServerException var10000;
            int var10002 = localVarServerError.getStatusCode();
            String var10003 = localVarServerError.getMessage();
            if (var10003 == null) {
               var10003 = "";
            }

            var10000 = new ServerException(
               "Server error : " + var10002 + " " + var10003, localVarServerError.getStatusCode(), localVarResponse
            );
            throw var10000;
         default:
            throw new NoWhenBranchMatchedException();
      }
   }

   @NotNull
   public final ApiInfrastructureResponse<Object> getCreateCaseFormStateWithHttpInfo(@NotNull UUID transactionId) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(transactionId, "transactionId");
      RequestConfig localVariableConfig = this.getCreateCaseFormStateRequestConfig(transactionId);
      return this.<Unit, Object>executeRequest(
         localVariableConfig, Reflection.nullableTypeOf(Unit.class), Reflection.nullableTypeOf(Object.class), Object.class
      );
   }

   @NotNull
   public final RequestConfig<Unit> getCreateCaseFormStateRequestConfig(@NotNull UUID transactionId) {
      Intrinsics.checkNotNullParameter(transactionId, "transactionId");
      Void localVariableBody = null;
      Map localVariableHeaders = new LinkedHashMap();
      Map $this$getCreateCaseFormStateRequestConfig_u24lambda_u2d3 = localVariableHeaders;
      int $i$a$$apply$CaseApi$getCreateCaseFormStateRequestConfig$localVariableQuery$1 = 0;
      $this$getCreateCaseFormStateRequestConfig_u24lambda_u2d3.put("transactionId", CollectionsKt.listOf(transactionId.toString()));
      Map localVariableQuery = localVariableHeaders;
      localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "application/json");
      RequestMethod var8 = RequestMethod.GET;
      return new RequestConfig<>(var8, "/action/create-case-form-state", localVariableHeaders, localVariableQuery, localVariableBody);
   }

   @NotNull
   public final CaseResponse updateCase(@NotNull String id, @NotNull String userAgent, @NotNull Case case_) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Intrinsics.checkNotNullParameter(case_, "case");
      ApiInfrastructureResponse localVarResponse = this.updateCaseWithHttpInfo(id, userAgent, case_);
      switch (CaseApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.servicecaseSP.client.invokerPackage.infrastructure.Success<*>"
            );
            Object var8 = ((Success)localVarResponse).getData();
            Intrinsics.checkNotNull(
               var8, "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.servicecaseSP.client.modelPackage.CaseResponse"
            );
            return (CaseResponse)var8;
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
            ClientException var7;
            int var9 = localVarError.getStatusCode();
            String var10 = localVarError.getMessage();
            if (var10 == null) {
               var10 = "";
            }

            var7 = new ClientException("Client error : " + var9 + " " + var10, localVarError.getStatusCode(), localVarResponse);
            throw var7;
         case 5:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.servicecaseSP.client.invokerPackage.infrastructure.ServerError<*>"
            );
            ServerError localVarServerError = (ServerError)localVarResponse;
            ServerException var10000;
            int var10002 = localVarServerError.getStatusCode();
            String var10003 = localVarServerError.getMessage();
            if (var10003 == null) {
               var10003 = "";
            }

            var10000 = new ServerException(
               "Server error : " + var10002 + " " + var10003, localVarServerError.getStatusCode(), localVarResponse
            );
            throw var10000;
         default:
            throw new NoWhenBranchMatchedException();
      }
   }

   @NotNull
   public final ApiInfrastructureResponse<CaseResponse> updateCaseWithHttpInfo(@NotNull String id, @NotNull String userAgent, @NotNull Case case_) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Intrinsics.checkNotNullParameter(case_, "case");
      RequestConfig localVariableConfig = this.updateCaseRequestConfig(id, userAgent, case_);
      return this.<Case, CaseResponse>executeRequest(
         localVariableConfig, Reflection.nullableTypeOf(Case.class), Reflection.nullableTypeOf(CaseResponse.class), CaseResponse.class
      );
   }

   @NotNull
   public final RequestConfig<Case> updateCaseRequestConfig(@NotNull String id, @NotNull String userAgent, @NotNull Case case_) {
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Intrinsics.checkNotNullParameter(case_, "case");
      Case localVariableBody = case_;
      Map localVariableQuery = new LinkedHashMap();
      Map localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "application/json");
      localVariableHeaders.put("Content-Type", "application/json");
      String var7 = userAgent;
      String $this$updateCaseRequestConfig_u24lambda_u2d4 = var7;
      int $i$a$$apply$CaseApi$updateCaseRequestConfig$1 = 0;
      localVariableHeaders.put("User-Agent", $this$updateCaseRequestConfig_u24lambda_u2d4.toString());
      RequestMethod var10 = RequestMethod.PATCH;
      $this$updateCaseRequestConfig_u24lambda_u2d4 = KotlinBruecke.StringsKt_replace$default("/resource/case/{id}", "{id}", String.valueOf(id), false, 4, null);
      return new RequestConfig<>(var10, $this$updateCaseRequestConfig_u24lambda_u2d4, localVariableHeaders, localVariableQuery, localVariableBody);
   }

   public CaseApi() {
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
            "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/apiPackage/CaseApi$Companion;",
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
         Lazy var1 = CaseApi.access$getDefaultBasePath$delegate$cp();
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
      public static final CaseApi.Companion$defaultBasePath$2 INSTANCE = new CaseApi.Companion$defaultBasePath$2();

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

   // Nachbildung der synthetischen Kotlin-Klasse CaseApi$WhenMappings (when ueber ResponseType).
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[ResponseType.values().length];
         var0[ResponseType.Success.ordinal()] = 1;
         var0[ResponseType.Informational.ordinal()] = 2;
         var0[ResponseType.Redirection.ordinal()] = 3;
         var0[ResponseType.ClientError.ordinal()] = 4;
         var0[ResponseType.ServerError.ordinal()] = 5;
         $EnumSwitchMapping$0 = var0;
      }

      private WhenMappings() {
      }
   }
}
