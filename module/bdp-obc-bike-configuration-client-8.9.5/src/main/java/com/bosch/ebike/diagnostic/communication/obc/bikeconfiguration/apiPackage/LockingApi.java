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
import com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.modelPackage.LockMinusConfigurationMinusRequest;
import com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.modelPackage.LockMinusConfigurationMinusResponse;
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
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\u0006\u0010\u0007\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\tJ \u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\r2\u0006\u0010\u0007\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0018\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\tJ\u001e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\u0006\u0010\u0007\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\tJ \u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\r2\u0006\u0010\u0007\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\t\u00a8\u0006\u0013",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/bikeconfiguration/apiPackage/LockingApi;",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bikeconfiguration/invokerPackage/infrastructure/ApiClient;",
         "basePath",
         "",
         "(Ljava/lang/String;)V",
         "disableLockPost",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bikeconfiguration/modelPackage/LockMinusConfigurationMinusResponse;",
         "userAgent",
         "body",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bikeconfiguration/modelPackage/LockMinusConfigurationMinusRequest;",
         "disableLockPostRequestConfig",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bikeconfiguration/invokerPackage/infrastructure/RequestConfig;",
         "disableLockPostWithHttpInfo",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bikeconfiguration/invokerPackage/infrastructure/ApiInfrastructureResponse;",
         "enableLockPost",
         "lockMinusConfigurationMinusRequest",
         "enableLockPostRequestConfig",
         "enableLockPostWithHttpInfo",
         "Companion",
         "bdp-obc-bike-configuration-client"
   }
)
public final class LockingApi extends ApiClient {
   @NotNull
   public static final LockingApi.Companion Companion = new LockingApi.Companion(null);
   @NotNull
   private static final Lazy<String> defaultBasePath$delegate = LazyKt.lazy(LockingApi.Companion$defaultBasePath$2.INSTANCE);

   public LockingApi(@NotNull String basePath) {
      super(basePath);
      Intrinsics.checkNotNullParameter(basePath, "basePath");
   }

   public LockingApi(String var1, int var2, DefaultConstructorMarker var3) {
      this(((var2 & 1) != 0 ? Companion.getDefaultBasePath() : var1));
   }

   @NotNull
   public final LockMinusConfigurationMinusResponse disableLockPost(@NotNull String userAgent, @Nullable LockMinusConfigurationMinusRequest body) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      ApiInfrastructureResponse localVarResponse = this.disableLockPostWithHttpInfo(userAgent, body);
      switch (LockingApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.invokerPackage.infrastructure.Success<*>"
            );
            Object var7 = ((Success)localVarResponse).getData();
            Intrinsics.checkNotNull(
               var7,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.modelPackage.LockMinusConfigurationMinusResponse"
            );
            return (LockMinusConfigurationMinusResponse)var7;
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
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.invokerPackage.infrastructure.ServerError<*>"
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
   public final ApiInfrastructureResponse<LockMinusConfigurationMinusResponse> disableLockPostWithHttpInfo(
      @NotNull String userAgent, @Nullable LockMinusConfigurationMinusRequest body
   ) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      RequestConfig localVariableConfig = this.disableLockPostRequestConfig(userAgent, body);
      return this.executeRequest(localVariableConfig, Reflection.nullableTypeOf(LockMinusConfigurationMinusRequest.class), Reflection.nullableTypeOf(LockMinusConfigurationMinusResponse.class), LockMinusConfigurationMinusResponse.class);
   }

   @NotNull
   public final RequestConfig<LockMinusConfigurationMinusRequest> disableLockPostRequestConfig(
      @NotNull String userAgent, @Nullable LockMinusConfigurationMinusRequest body
   ) {
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      LockMinusConfigurationMinusRequest localVariableBody = body;
      Map localVariableQuery = new LinkedHashMap();
      Map localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "application/json");
      String var6 = userAgent;
      String $this$disableLockPostRequestConfig_u24lambda_u2d0 = var6;
      int $i$a$$apply$LockingApi$disableLockPostRequestConfig$1 = 0;
      localVariableHeaders.put("User-Agent", $this$disableLockPostRequestConfig_u24lambda_u2d0.toString());
      RequestMethod var9 = RequestMethod.POST;
      return new RequestConfig<>(var9, "/disable-lock", localVariableHeaders, localVariableQuery, localVariableBody);
   }

   @NotNull
   public final LockMinusConfigurationMinusResponse enableLockPost(
      @NotNull String userAgent, @Nullable LockMinusConfigurationMinusRequest lockMinusConfigurationMinusRequest
   ) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      ApiInfrastructureResponse localVarResponse = this.enableLockPostWithHttpInfo(userAgent, lockMinusConfigurationMinusRequest);
      switch (LockingApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.invokerPackage.infrastructure.Success<*>"
            );
            Object var7 = ((Success)localVarResponse).getData();
            Intrinsics.checkNotNull(
               var7,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.modelPackage.LockMinusConfigurationMinusResponse"
            );
            return (LockMinusConfigurationMinusResponse)var7;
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
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.invokerPackage.infrastructure.ServerError<*>"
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
   public final ApiInfrastructureResponse<LockMinusConfigurationMinusResponse> enableLockPostWithHttpInfo(
      @NotNull String userAgent, @Nullable LockMinusConfigurationMinusRequest lockMinusConfigurationMinusRequest
   ) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      RequestConfig localVariableConfig = this.enableLockPostRequestConfig(userAgent, lockMinusConfigurationMinusRequest);
      return this.executeRequest(localVariableConfig, Reflection.nullableTypeOf(LockMinusConfigurationMinusRequest.class), Reflection.nullableTypeOf(LockMinusConfigurationMinusResponse.class), LockMinusConfigurationMinusResponse.class);
   }

   @NotNull
   public final RequestConfig<LockMinusConfigurationMinusRequest> enableLockPostRequestConfig(
      @NotNull String userAgent, @Nullable LockMinusConfigurationMinusRequest lockMinusConfigurationMinusRequest
   ) {
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      LockMinusConfigurationMinusRequest localVariableBody = lockMinusConfigurationMinusRequest;
      Map localVariableQuery = new LinkedHashMap();
      Map localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "application/json");
      localVariableHeaders.put("Content-Type", "application/json");
      String var6 = userAgent;
      String $this$enableLockPostRequestConfig_u24lambda_u2d1 = var6;
      int $i$a$$apply$LockingApi$enableLockPostRequestConfig$1 = 0;
      localVariableHeaders.put("User-Agent", $this$enableLockPostRequestConfig_u24lambda_u2d1.toString());
      RequestMethod var9 = RequestMethod.POST;
      return new RequestConfig<>(var9, "/enable-lock", localVariableHeaders, localVariableQuery, localVariableBody);
   }

   public LockingApi() {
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
            "Lcom/bosch/ebike/diagnostic/communication/obc/bikeconfiguration/apiPackage/LockingApi$Companion;",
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
         Lazy var1 = LockingApi.access$getDefaultBasePath$delegate$cp();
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
      public static final LockingApi.Companion$defaultBasePath$2 INSTANCE = new LockingApi.Companion$defaultBasePath$2();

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
         int[] var0 = new int[com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.invokerPackage.infrastructure.ResponseType.values().length];
         var0[com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.invokerPackage.infrastructure.ResponseType.Success.ordinal()] = 1;
         var0[com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.invokerPackage.infrastructure.ResponseType.Informational.ordinal()] = 2;
         var0[com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.invokerPackage.infrastructure.ResponseType.Redirection.ordinal()] = 3;
         var0[com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.invokerPackage.infrastructure.ResponseType.ClientError.ordinal()] = 4;
         var0[com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.invokerPackage.infrastructure.ResponseType.ServerError.ordinal()] = 5;
         $EnumSwitchMapping$0 = var0;
      }
   }
}
