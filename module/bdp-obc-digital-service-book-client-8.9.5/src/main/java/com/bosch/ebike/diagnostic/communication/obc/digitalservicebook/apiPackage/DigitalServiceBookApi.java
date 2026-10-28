package com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.apiPackage;

import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.ApiClient;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.ApiInfrastructureResponse;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.ClientError;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.ClientException;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.Informational;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.Redirection;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.RequestConfig;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.RequestMethod;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.ResponseExtensionsKt;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.Serializer;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.ServerError;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.ServerException;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.Success;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.ExtendedServiceRecordResponse;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.ServiceRecordCreateBody;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.SingleServiceRecordResponse;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.UpdateBikeIdRequestBody;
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
   d1 = "\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 )2\u00020\u0001:\u0001)B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J \u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ&\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ(\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000f2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ \u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003J&\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\r2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003J(\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u000f2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003J \u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018J&\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\r2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018J(\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u000f2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018J(\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ.\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ0\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000f2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ(\u0010\u001f\u001a\u00020 2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\b\u0010!\u001a\u0004\u0018\u00010\u0003J.\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00060\r2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\b\u0010!\u001a\u0004\u0018\u00010\u0003J0\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0\u000f2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\b\u0010!\u001a\u0004\u0018\u00010\u0003J\u0018\u0010$\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00032\b\u0010%\u001a\u0004\u0018\u00010&J\u001e\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\r2\u0006\u0010\t\u001a\u00020\u00032\b\u0010%\u001a\u0004\u0018\u00010&J \u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000f2\u0006\u0010\t\u001a\u00020\u00032\b\u0010%\u001a\u0004\u0018\u00010&\u00a8\u0006*",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/apiPackage/DigitalServiceBookApi;",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/invokerPackage/infrastructure/ApiClient;",
         "basePath",
         "",
         "(Ljava/lang/String;)V",
         "serviceBooksBikeIdDelete",
         "",
         "bikeId",
         "Ljava/util/UUID;",
         "userAgent",
         "body",
         "",
         "serviceBooksBikeIdDeleteRequestConfig",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/invokerPackage/infrastructure/RequestConfig;",
         "serviceBooksBikeIdDeleteWithHttpInfo",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/invokerPackage/infrastructure/ApiInfrastructureResponse;",
         "serviceBooksBikeIdServiceRecordsGet",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ExtendedServiceRecordResponse;",
         "accept",
         "serviceBooksBikeIdServiceRecordsGetRequestConfig",
         "serviceBooksBikeIdServiceRecordsGetWithHttpInfo",
         "serviceBooksBikeIdServiceRecordsPost",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/SingleServiceRecordResponse;",
         "serviceRecordCreateBody",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceRecordCreateBody;",
         "serviceBooksBikeIdServiceRecordsPostRequestConfig",
         "serviceBooksBikeIdServiceRecordsPostWithHttpInfo",
         "serviceBooksBikeIdServiceRecordsServiceRecordIdDelete",
         "serviceRecordId",
         "serviceBooksBikeIdServiceRecordsServiceRecordIdDeleteRequestConfig",
         "serviceBooksBikeIdServiceRecordsServiceRecordIdDeleteWithHttpInfo",
         "serviceBooksBikeIdServiceRecordsServiceRecordIdGet",
         "Ljava/io/File;",
         "acceptLanguage",
         "serviceBooksBikeIdServiceRecordsServiceRecordIdGetRequestConfig",
         "serviceBooksBikeIdServiceRecordsServiceRecordIdGetWithHttpInfo",
         "serviceBooksUpdateBikeIdPost",
         "updateBikeIdRequestBody",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/UpdateBikeIdRequestBody;",
         "serviceBooksUpdateBikeIdPostRequestConfig",
         "serviceBooksUpdateBikeIdPostWithHttpInfo",
         "Companion",
         "bdp-obc-digital-service-book-client"
   }
)
public final class DigitalServiceBookApi extends ApiClient {
   @NotNull
   public static final DigitalServiceBookApi.Companion Companion = new DigitalServiceBookApi.Companion(null);
   @NotNull
   private static final Lazy<String> defaultBasePath$delegate = LazyKt.lazy(DigitalServiceBookApi.Companion$defaultBasePath$2.INSTANCE);

   public DigitalServiceBookApi(@NotNull String basePath) {
      super(basePath);
      Intrinsics.checkNotNullParameter(basePath, "basePath");
   }

   public DigitalServiceBookApi(String var1, int var2, DefaultConstructorMarker var3) {
      this(((var2 & 1) != 0 ? Companion.getDefaultBasePath() : var1));
   }

   public final void serviceBooksBikeIdDelete(@NotNull UUID bikeId, @NotNull String userAgent, @Nullable Object body) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(bikeId, "bikeId");
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      ApiInfrastructureResponse localVarResponse = this.serviceBooksBikeIdDeleteWithHttpInfo(bikeId, userAgent, body);
      switch (DigitalServiceBookApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            return;
         case 2:
            throw new UnsupportedOperationException("Client does not support Informational responses.");
         case 3:
            throw new UnsupportedOperationException("Client does not support Redirection responses.");
         case 4:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.ClientError<*>"
            );
            ClientError localVarError = (ClientError)localVarResponse;
            ClientException var7;
            int var8 = localVarError.getStatusCode();
            String var9 = localVarError.getMessage();
            if (var9 == null) {
               var9 = "";
            }

            var7 = new ClientException("Client error : " + var8 + " " + var9, localVarError.getStatusCode(), localVarResponse);
            throw var7;
         case 5:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.ServerError<*>"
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
   public final ApiInfrastructureResponse<Unit> serviceBooksBikeIdDeleteWithHttpInfo(@NotNull UUID bikeId, @NotNull String userAgent, @Nullable Object body) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(bikeId, "bikeId");
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      RequestConfig localVariableConfig = this.serviceBooksBikeIdDeleteRequestConfig(bikeId, userAgent, body);
      return this.executeRequest(localVariableConfig, Reflection.nullableTypeOf(Object.class), Reflection.nullableTypeOf(Unit.class), Unit.class);
   }

   @NotNull
   public final RequestConfig<Object> serviceBooksBikeIdDeleteRequestConfig(@NotNull UUID bikeId, @NotNull String userAgent, @Nullable Object body) {
      Intrinsics.checkNotNullParameter(bikeId, "bikeId");
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Object localVariableBody = body;
      Map localVariableQuery = new LinkedHashMap();
      Map localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Content-Type", "application/vnd.api+json");
      String var7 = userAgent;
      String $this$serviceBooksBikeIdDeleteRequestConfig_u24lambda_u2d0 = var7;
      int $i$a$$apply$DigitalServiceBookApi$serviceBooksBikeIdDeleteRequestConfig$1 = 0;
      localVariableHeaders.put("User-Agent", $this$serviceBooksBikeIdDeleteRequestConfig_u24lambda_u2d0.toString());
      RequestMethod var10 = RequestMethod.DELETE;
      $this$serviceBooksBikeIdDeleteRequestConfig_u24lambda_u2d0 = KotlinBruecke.StringsKt_replace$default(
         "/service-books/{bikeId}", "{bikeId}", String.valueOf(bikeId), false, 4, null
      );
      return new RequestConfig<>(var10, $this$serviceBooksBikeIdDeleteRequestConfig_u24lambda_u2d0, localVariableHeaders, localVariableQuery, localVariableBody);
   }

   @NotNull
   public final ExtendedServiceRecordResponse serviceBooksBikeIdServiceRecordsGet(@NotNull UUID bikeId, @NotNull String userAgent, @Nullable String accept) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(bikeId, "bikeId");
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      ApiInfrastructureResponse localVarResponse = this.serviceBooksBikeIdServiceRecordsGetWithHttpInfo(bikeId, userAgent, accept);
      switch (DigitalServiceBookApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.Success<*>"
            );
            Object var8 = ((Success)localVarResponse).getData();
            Intrinsics.checkNotNull(
               var8,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.ExtendedServiceRecordResponse"
            );
            return (ExtendedServiceRecordResponse)var8;
         case 2:
            throw new UnsupportedOperationException("Client does not support Informational responses.");
         case 3:
            throw new UnsupportedOperationException("Client does not support Redirection responses.");
         case 4:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.ClientError<*>"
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
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.ServerError<*>"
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
   public final ApiInfrastructureResponse<ExtendedServiceRecordResponse> serviceBooksBikeIdServiceRecordsGetWithHttpInfo(
      @NotNull UUID bikeId, @NotNull String userAgent, @Nullable String accept
   ) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(bikeId, "bikeId");
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      RequestConfig localVariableConfig = this.serviceBooksBikeIdServiceRecordsGetRequestConfig(bikeId, userAgent, accept);
      return this.executeRequest(localVariableConfig, Reflection.nullableTypeOf(Unit.class), Reflection.nullableTypeOf(ExtendedServiceRecordResponse.class), ExtendedServiceRecordResponse.class);
   }

   @NotNull
   public final RequestConfig<Unit> serviceBooksBikeIdServiceRecordsGetRequestConfig(@NotNull UUID bikeId, @NotNull String userAgent, @Nullable String accept) {
      Intrinsics.checkNotNullParameter(bikeId, "bikeId");
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Void localVariableBody = null;
      Map localVariableQuery = new LinkedHashMap();
      Map localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "application/vnd.api.v2+json");
      if (accept != null) {
         String var7 = accept;
         String $this$serviceBooksBikeIdServiceRecordsGetRequestConfig_u24lambda_u2d1 = var7;
         int $i$a$$apply$DigitalServiceBookApi$serviceBooksBikeIdServiceRecordsGetRequestConfig$1 = 0;
         localVariableHeaders.put("Accept", $this$serviceBooksBikeIdServiceRecordsGetRequestConfig_u24lambda_u2d1.toString());
      }

      String var10 = userAgent;
      String $this$serviceBooksBikeIdServiceRecordsGetRequestConfig_u24lambda_u2d2 = var10;
      int $i$a$$apply$DigitalServiceBookApi$serviceBooksBikeIdServiceRecordsGetRequestConfig$2 = 0;
      localVariableHeaders.put("User-Agent", $this$serviceBooksBikeIdServiceRecordsGetRequestConfig_u24lambda_u2d2.toString());
      RequestMethod var11 = RequestMethod.GET;
      $this$serviceBooksBikeIdServiceRecordsGetRequestConfig_u24lambda_u2d2 = KotlinBruecke.StringsKt_replace$default(
         "/service-books/{bikeId}/service-records", "{bikeId}", String.valueOf(bikeId), false, 4, null
      );
      return new RequestConfig<>(
         var11, $this$serviceBooksBikeIdServiceRecordsGetRequestConfig_u24lambda_u2d2, localVariableHeaders, localVariableQuery, localVariableBody
      );
   }

   @NotNull
   public final SingleServiceRecordResponse serviceBooksBikeIdServiceRecordsPost(
      @NotNull UUID bikeId, @NotNull String userAgent, @Nullable ServiceRecordCreateBody serviceRecordCreateBody
   ) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(bikeId, "bikeId");
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      ApiInfrastructureResponse localVarResponse = this.serviceBooksBikeIdServiceRecordsPostWithHttpInfo(bikeId, userAgent, serviceRecordCreateBody);
      switch (DigitalServiceBookApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.Success<*>"
            );
            Object var8 = ((Success)localVarResponse).getData();
            Intrinsics.checkNotNull(
               var8,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.SingleServiceRecordResponse"
            );
            return (SingleServiceRecordResponse)var8;
         case 2:
            throw new UnsupportedOperationException("Client does not support Informational responses.");
         case 3:
            throw new UnsupportedOperationException("Client does not support Redirection responses.");
         case 4:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.ClientError<*>"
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
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.ServerError<*>"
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
   public final ApiInfrastructureResponse<SingleServiceRecordResponse> serviceBooksBikeIdServiceRecordsPostWithHttpInfo(
      @NotNull UUID bikeId, @NotNull String userAgent, @Nullable ServiceRecordCreateBody serviceRecordCreateBody
   ) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(bikeId, "bikeId");
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      RequestConfig localVariableConfig = this.serviceBooksBikeIdServiceRecordsPostRequestConfig(bikeId, userAgent, serviceRecordCreateBody);
      return this.executeRequest(localVariableConfig, Reflection.nullableTypeOf(ServiceRecordCreateBody.class), Reflection.nullableTypeOf(SingleServiceRecordResponse.class), SingleServiceRecordResponse.class);
   }

   @NotNull
   public final RequestConfig<ServiceRecordCreateBody> serviceBooksBikeIdServiceRecordsPostRequestConfig(
      @NotNull UUID bikeId, @NotNull String userAgent, @Nullable ServiceRecordCreateBody serviceRecordCreateBody
   ) {
      Intrinsics.checkNotNullParameter(bikeId, "bikeId");
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      ServiceRecordCreateBody localVariableBody = serviceRecordCreateBody;
      Map localVariableQuery = new LinkedHashMap();
      Map localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "application/vnd.api+json");
      localVariableHeaders.put("Content-Type", "application/vnd.api+json");
      String var7 = userAgent;
      String $this$serviceBooksBikeIdServiceRecordsPostRequestConfig_u24lambda_u2d3 = var7;
      int $i$a$$apply$DigitalServiceBookApi$serviceBooksBikeIdServiceRecordsPostRequestConfig$1 = 0;
      localVariableHeaders.put("User-Agent", $this$serviceBooksBikeIdServiceRecordsPostRequestConfig_u24lambda_u2d3.toString());
      RequestMethod var10 = RequestMethod.POST;
      $this$serviceBooksBikeIdServiceRecordsPostRequestConfig_u24lambda_u2d3 = KotlinBruecke.StringsKt_replace$default(
         "/service-books/{bikeId}/service-records", "{bikeId}", String.valueOf(bikeId), false, 4, null
      );
      return new RequestConfig<>(
         var10, $this$serviceBooksBikeIdServiceRecordsPostRequestConfig_u24lambda_u2d3, localVariableHeaders, localVariableQuery, localVariableBody
      );
   }

   public final void serviceBooksBikeIdServiceRecordsServiceRecordIdDelete(
      @NotNull UUID bikeId, @NotNull UUID serviceRecordId, @NotNull String userAgent, @Nullable Object body
   ) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(bikeId, "bikeId");
      Intrinsics.checkNotNullParameter(serviceRecordId, "serviceRecordId");
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      ApiInfrastructureResponse localVarResponse = this.serviceBooksBikeIdServiceRecordsServiceRecordIdDeleteWithHttpInfo(
         bikeId, serviceRecordId, userAgent, body
      );
      switch (DigitalServiceBookApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            return;
         case 2:
            throw new UnsupportedOperationException("Client does not support Informational responses.");
         case 3:
            throw new UnsupportedOperationException("Client does not support Redirection responses.");
         case 4:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.ClientError<*>"
            );
            ClientError localVarError = (ClientError)localVarResponse;
            ClientException var8;
            int var9 = localVarError.getStatusCode();
            String var10 = localVarError.getMessage();
            if (var10 == null) {
               var10 = "";
            }

            var8 = new ClientException("Client error : " + var9 + " " + var10, localVarError.getStatusCode(), localVarResponse);
            throw var8;
         case 5:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.ServerError<*>"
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
   public final ApiInfrastructureResponse<Unit> serviceBooksBikeIdServiceRecordsServiceRecordIdDeleteWithHttpInfo(
      @NotNull UUID bikeId, @NotNull UUID serviceRecordId, @NotNull String userAgent, @Nullable Object body
   ) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(bikeId, "bikeId");
      Intrinsics.checkNotNullParameter(serviceRecordId, "serviceRecordId");
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      RequestConfig localVariableConfig = this.serviceBooksBikeIdServiceRecordsServiceRecordIdDeleteRequestConfig(bikeId, serviceRecordId, userAgent, body);
      return this.executeRequest(localVariableConfig, Reflection.nullableTypeOf(Object.class), Reflection.nullableTypeOf(Unit.class), Unit.class);
   }

   @NotNull
   public final RequestConfig<Object> serviceBooksBikeIdServiceRecordsServiceRecordIdDeleteRequestConfig(
      @NotNull UUID bikeId, @NotNull UUID serviceRecordId, @NotNull String userAgent, @Nullable Object body
   ) {
      Intrinsics.checkNotNullParameter(bikeId, "bikeId");
      Intrinsics.checkNotNullParameter(serviceRecordId, "serviceRecordId");
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Object localVariableBody = body;
      Map localVariableQuery = new LinkedHashMap();
      Map localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Content-Type", "application/vnd.api+json");
      String var8 = userAgent;
      String $this$serviceBooksBikeIdServiceRecordsServiceRecordIdDeleteRequestConfig_u24lambda_u2d4 = var8;
      int $i$a$$apply$DigitalServiceBookApi$serviceBooksBikeIdServiceRecordsServiceRecordIdDeleteRequestConfig$1 = 0;
      localVariableHeaders.put("User-Agent", $this$serviceBooksBikeIdServiceRecordsServiceRecordIdDeleteRequestConfig_u24lambda_u2d4.toString());
      RequestMethod var11 = RequestMethod.DELETE;
      $this$serviceBooksBikeIdServiceRecordsServiceRecordIdDeleteRequestConfig_u24lambda_u2d4 = KotlinBruecke.StringsKt_replace$default(
         KotlinBruecke.StringsKt_replace$default(
            "/service-books/{bikeId}/service-records/{serviceRecordId}", "{bikeId}", String.valueOf(bikeId), false, 4, null
         ),
         "{serviceRecordId}",
         String.valueOf(serviceRecordId),
         false,
         4,
         null
      );
      return new RequestConfig<>(
         var11,
         $this$serviceBooksBikeIdServiceRecordsServiceRecordIdDeleteRequestConfig_u24lambda_u2d4,
         localVariableHeaders,
         localVariableQuery,
         localVariableBody
      );
   }

   @NotNull
   public final File serviceBooksBikeIdServiceRecordsServiceRecordIdGet(
      @NotNull UUID bikeId, @NotNull UUID serviceRecordId, @NotNull String userAgent, @Nullable String acceptLanguage
   ) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(bikeId, "bikeId");
      Intrinsics.checkNotNullParameter(serviceRecordId, "serviceRecordId");
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      ApiInfrastructureResponse localVarResponse = this.serviceBooksBikeIdServiceRecordsServiceRecordIdGetWithHttpInfo(
         bikeId, serviceRecordId, userAgent, acceptLanguage
      );
      switch (DigitalServiceBookApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.Success<*>"
            );
            Object var9 = ((Success)localVarResponse).getData();
            Intrinsics.checkNotNull(var9, "null cannot be cast to non-null type java.io.File");
            return (File)var9;
         case 2:
            throw new UnsupportedOperationException("Client does not support Informational responses.");
         case 3:
            throw new UnsupportedOperationException("Client does not support Redirection responses.");
         case 4:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.ClientError<*>"
            );
            ClientError localVarError = (ClientError)localVarResponse;
            ClientException var8;
            int var10 = localVarError.getStatusCode();
            String var11 = localVarError.getMessage();
            if (var11 == null) {
               var11 = "";
            }

            var8 = new ClientException("Client error : " + var10 + " " + var11, localVarError.getStatusCode(), localVarResponse);
            throw var8;
         case 5:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.ServerError<*>"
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
   public final ApiInfrastructureResponse<File> serviceBooksBikeIdServiceRecordsServiceRecordIdGetWithHttpInfo(
      @NotNull UUID bikeId, @NotNull UUID serviceRecordId, @NotNull String userAgent, @Nullable String acceptLanguage
   ) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(bikeId, "bikeId");
      Intrinsics.checkNotNullParameter(serviceRecordId, "serviceRecordId");
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      RequestConfig localVariableConfig = this.serviceBooksBikeIdServiceRecordsServiceRecordIdGetRequestConfig(
         bikeId, serviceRecordId, userAgent, acceptLanguage
      );
      return this.executeRequest(localVariableConfig, Reflection.nullableTypeOf(Unit.class), Reflection.nullableTypeOf(File.class), File.class);
   }

   @NotNull
   public final RequestConfig<Unit> serviceBooksBikeIdServiceRecordsServiceRecordIdGetRequestConfig(
      @NotNull UUID bikeId, @NotNull UUID serviceRecordId, @NotNull String userAgent, @Nullable String acceptLanguage
   ) {
      Intrinsics.checkNotNullParameter(bikeId, "bikeId");
      Intrinsics.checkNotNullParameter(serviceRecordId, "serviceRecordId");
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Void localVariableBody = null;
      Map localVariableQuery = new LinkedHashMap();
      Map localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "application/pdf");
      if (acceptLanguage != null) {
         String var8 = acceptLanguage;
         String $this$serviceBooksBikeIdServiceRecordsServiceRecordIdGetRequestConfig_u24lambda_u2d5 = var8;
         int $i$a$$apply$DigitalServiceBookApi$serviceBooksBikeIdServiceRecordsServiceRecordIdGetRequestConfig$1 = 0;
         localVariableHeaders.put("Accept-Language", $this$serviceBooksBikeIdServiceRecordsServiceRecordIdGetRequestConfig_u24lambda_u2d5.toString());
      }

      String var11 = userAgent;
      String $this$serviceBooksBikeIdServiceRecordsServiceRecordIdGetRequestConfig_u24lambda_u2d6 = var11;
      int $i$a$$apply$DigitalServiceBookApi$serviceBooksBikeIdServiceRecordsServiceRecordIdGetRequestConfig$2 = 0;
      localVariableHeaders.put("User-Agent", $this$serviceBooksBikeIdServiceRecordsServiceRecordIdGetRequestConfig_u24lambda_u2d6.toString());
      RequestMethod var12 = RequestMethod.GET;
      $this$serviceBooksBikeIdServiceRecordsServiceRecordIdGetRequestConfig_u24lambda_u2d6 = KotlinBruecke.StringsKt_replace$default(
         KotlinBruecke.StringsKt_replace$default(
            "/service-books/{bikeId}/service-records/{serviceRecordId}", "{bikeId}", String.valueOf(bikeId), false, 4, null
         ),
         "{serviceRecordId}",
         String.valueOf(serviceRecordId),
         false,
         4,
         null
      );
      return new RequestConfig<>(
         var12,
         $this$serviceBooksBikeIdServiceRecordsServiceRecordIdGetRequestConfig_u24lambda_u2d6,
         localVariableHeaders,
         localVariableQuery,
         localVariableBody
      );
   }

   public final void serviceBooksUpdateBikeIdPost(@NotNull String userAgent, @Nullable UpdateBikeIdRequestBody updateBikeIdRequestBody) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      ApiInfrastructureResponse localVarResponse = this.serviceBooksUpdateBikeIdPostWithHttpInfo(userAgent, updateBikeIdRequestBody);
      switch (DigitalServiceBookApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            return;
         case 2:
            throw new UnsupportedOperationException("Client does not support Informational responses.");
         case 3:
            throw new UnsupportedOperationException("Client does not support Redirection responses.");
         case 4:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.ClientError<*>"
            );
            ClientError localVarError = (ClientError)localVarResponse;
            ClientException var6;
            int var7 = localVarError.getStatusCode();
            String var8 = localVarError.getMessage();
            if (var8 == null) {
               var8 = "";
            }

            var6 = new ClientException("Client error : " + var7 + " " + var8, localVarError.getStatusCode(), localVarResponse);
            throw var6;
         case 5:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.ServerError<*>"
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
   public final ApiInfrastructureResponse<Unit> serviceBooksUpdateBikeIdPostWithHttpInfo(
      @NotNull String userAgent, @Nullable UpdateBikeIdRequestBody updateBikeIdRequestBody
   ) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      RequestConfig localVariableConfig = this.serviceBooksUpdateBikeIdPostRequestConfig(userAgent, updateBikeIdRequestBody);
      return this.executeRequest(localVariableConfig, Reflection.nullableTypeOf(UpdateBikeIdRequestBody.class), Reflection.nullableTypeOf(Unit.class), Unit.class);
   }

   @NotNull
   public final RequestConfig<UpdateBikeIdRequestBody> serviceBooksUpdateBikeIdPostRequestConfig(
      @NotNull String userAgent, @Nullable UpdateBikeIdRequestBody updateBikeIdRequestBody
   ) {
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      UpdateBikeIdRequestBody localVariableBody = updateBikeIdRequestBody;
      Map localVariableQuery = new LinkedHashMap();
      Map localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Content-Type", "application/vnd.api+json");
      String var6 = userAgent;
      String $this$serviceBooksUpdateBikeIdPostRequestConfig_u24lambda_u2d7 = var6;
      int $i$a$$apply$DigitalServiceBookApi$serviceBooksUpdateBikeIdPostRequestConfig$1 = 0;
      localVariableHeaders.put("User-Agent", $this$serviceBooksUpdateBikeIdPostRequestConfig_u24lambda_u2d7.toString());
      RequestMethod var9 = RequestMethod.POST;
      return new RequestConfig<>(var9, "/service-books/update-bike-id", localVariableHeaders, localVariableQuery, localVariableBody);
   }

   public DigitalServiceBookApi() {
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
            "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/apiPackage/DigitalServiceBookApi$Companion;",
            "",
            "()V",
            "defaultBasePath",
            "",
            "getDefaultBasePath$annotations",
            "getDefaultBasePath",
            "()Ljava/lang/String;",
            "defaultBasePath$delegate",
            "Lkotlin/Lazy;",
            "bdp-obc-digital-service-book-client"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final String getDefaultBasePath() {
         Lazy var1 = DigitalServiceBookApi.access$getDefaultBasePath$delegate$cp();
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
      public static final DigitalServiceBookApi.Companion$defaultBasePath$2 INSTANCE = new DigitalServiceBookApi.Companion$defaultBasePath$2();

      Companion$defaultBasePath$2() {
         super(0);
      }

      public final String invoke() {
         return System.getProperties()
            .getProperty(
               "com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.baseUrl", "https://service-book.prod.connected-biking.cloud"
            );
      }
   }

   // $FF: synthetic class
   // REKONSTRUIERT aus Bytecode: Kotlin-WhenMappings (ResponseType)
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.ResponseType.values().length];
         var0[com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.ResponseType.Success.ordinal()] = 1;
         var0[com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.ResponseType.Informational.ordinal()] = 2;
         var0[com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.ResponseType.Redirection.ordinal()] = 3;
         var0[com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.ResponseType.ClientError.ordinal()] = 4;
         var0[com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.ResponseType.ServerError.ordinal()] = 5;
         $EnumSwitchMapping$0 = var0;
      }
   }
}
