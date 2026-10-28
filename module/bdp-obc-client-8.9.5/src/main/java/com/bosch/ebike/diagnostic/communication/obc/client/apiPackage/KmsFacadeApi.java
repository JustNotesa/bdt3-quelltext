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
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.CertificateChainResponse;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.RenewCertificateRequestBody;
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
   d1 = "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\"\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u0003J(\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0007\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u0003J*\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000e2\u0006\u0010\u0007\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u0003J\u0016\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0012J\u001c\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0012J\u001e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0012\u00a8\u0006\u0016",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/apiPackage/KmsFacadeApi;",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/invokerPackage/infrastructure/ApiClient;",
         "basePath",
         "",
         "(Ljava/lang/String;)V",
         "certificateChainGet",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/CertificateChainResponse;",
         "artifactType",
         "productCode",
         "udsAccessLevel",
         "certificateChainGetRequestConfig",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/invokerPackage/infrastructure/RequestConfig;",
         "",
         "certificateChainGetWithHttpInfo",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/invokerPackage/infrastructure/ApiInfrastructureResponse;",
         "renewCertificatePost",
         "userAgent",
         "renewCertificateRequestBody",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/RenewCertificateRequestBody;",
         "renewCertificatePostRequestConfig",
         "renewCertificatePostWithHttpInfo",
         "Companion",
         "bdp-obc-client"
   }
)
public final class KmsFacadeApi extends ApiClient {
   @NotNull
   public static final KmsFacadeApi.Companion Companion = new KmsFacadeApi.Companion(null);
   @NotNull
   private static final Lazy<String> defaultBasePath$delegate = LazyKt.lazy(KmsFacadeApi.Companion$defaultBasePath$2.INSTANCE);

   public KmsFacadeApi(@NotNull String basePath) {
      super(basePath);
      Intrinsics.checkNotNullParameter(basePath, "basePath");
   }

   public KmsFacadeApi(String var1, int var2, DefaultConstructorMarker var3) {
      this(
         (String)((var2 & 1) != 0 ? Companion.getDefaultBasePath() : var1)
      );
   }

   @NotNull
   public final CertificateChainResponse certificateChainGet(@NotNull String artifactType, @Nullable String productCode, @Nullable String udsAccessLevel) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(artifactType, "artifactType");
      ApiInfrastructureResponse localVarResponse = this.certificateChainGetWithHttpInfo(artifactType, productCode, udsAccessLevel);
      switch (KmsFacadeApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.infrastructure.Success<*>"
            );
            Object var8 = ((Success)localVarResponse).getData();
            Intrinsics.checkNotNull(
               var8, "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.CertificateChainResponse"
            );
            return (CertificateChainResponse)var8;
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
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.infrastructure.ServerError<*>"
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
   public final ApiInfrastructureResponse<CertificateChainResponse> certificateChainGetWithHttpInfo(
      @NotNull String artifactType, @Nullable String productCode, @Nullable String udsAccessLevel
   ) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(artifactType, "artifactType");
      RequestConfig localVariableConfig = this.certificateChainGetRequestConfig(artifactType, productCode, udsAccessLevel);
      return this.<Unit, CertificateChainResponse>executeRequest(
         localVariableConfig, Reflection.nullableTypeOf(Unit.class), Reflection.nullableTypeOf(CertificateChainResponse.class), CertificateChainResponse.class
      );
   }

   @NotNull
   public final RequestConfig<Unit> certificateChainGetRequestConfig(
      @NotNull String artifactType, @Nullable String productCode, @Nullable String udsAccessLevel
   ) {
      Intrinsics.checkNotNullParameter(artifactType, "artifactType");
      Void localVariableBody = null;
      Map localVariableHeaders = new LinkedHashMap();
      Map $this$certificateChainGetRequestConfig_u24lambda_u2d0 = localVariableHeaders;
      int $i$a$$apply$KmsFacadeApi$certificateChainGetRequestConfig$localVariableQuery$1 = 0;
      $this$certificateChainGetRequestConfig_u24lambda_u2d0.put("artifact-type", CollectionsKt.listOf(artifactType.toString()));
      if (productCode != null) {
         $this$certificateChainGetRequestConfig_u24lambda_u2d0.put("product-code", CollectionsKt.listOf(productCode.toString()));
      }

      if (udsAccessLevel != null) {
         $this$certificateChainGetRequestConfig_u24lambda_u2d0.put("uds-access-level", CollectionsKt.listOf(udsAccessLevel.toString()));
      }

      Map localVariableQuery = localVariableHeaders;
      localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "application/json");
      RequestMethod var10 = RequestMethod.GET;
      return new RequestConfig<>(var10, "/certificate-chain", localVariableHeaders, localVariableQuery, localVariableBody);
   }

   @NotNull
   public final CertificateChainResponse renewCertificatePost(@NotNull String userAgent, @NotNull RenewCertificateRequestBody renewCertificateRequestBody) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Intrinsics.checkNotNullParameter(renewCertificateRequestBody, "renewCertificateRequestBody");
      ApiInfrastructureResponse localVarResponse = this.renewCertificatePostWithHttpInfo(userAgent, renewCertificateRequestBody);
      switch (KmsFacadeApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.infrastructure.Success<*>"
            );
            Object var7 = ((Success)localVarResponse).getData();
            Intrinsics.checkNotNull(
               var7, "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.CertificateChainResponse"
            );
            return (CertificateChainResponse)var7;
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
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.infrastructure.ServerError<*>"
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
   public final ApiInfrastructureResponse<CertificateChainResponse> renewCertificatePostWithHttpInfo(
      @NotNull String userAgent, @NotNull RenewCertificateRequestBody renewCertificateRequestBody
   ) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Intrinsics.checkNotNullParameter(renewCertificateRequestBody, "renewCertificateRequestBody");
      RequestConfig localVariableConfig = this.renewCertificatePostRequestConfig(userAgent, renewCertificateRequestBody);
      return this.<RenewCertificateRequestBody, CertificateChainResponse>executeRequest(
         localVariableConfig, Reflection.nullableTypeOf(RenewCertificateRequestBody.class), Reflection.nullableTypeOf(CertificateChainResponse.class), CertificateChainResponse.class
      );
   }

   @NotNull
   public final RequestConfig<RenewCertificateRequestBody> renewCertificatePostRequestConfig(
      @NotNull String userAgent, @NotNull RenewCertificateRequestBody renewCertificateRequestBody
   ) {
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Intrinsics.checkNotNullParameter(renewCertificateRequestBody, "renewCertificateRequestBody");
      RenewCertificateRequestBody localVariableBody = renewCertificateRequestBody;
      Map localVariableQuery = new LinkedHashMap();
      Map localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "*/*");
      localVariableHeaders.put("Content-Type", "application/json");
      String var6 = userAgent;
      String $this$renewCertificatePostRequestConfig_u24lambda_u2d1 = var6;
      int $i$a$$apply$KmsFacadeApi$renewCertificatePostRequestConfig$1 = 0;
      localVariableHeaders.put("User-Agent", $this$renewCertificatePostRequestConfig_u24lambda_u2d1.toString());
      RequestMethod var9 = RequestMethod.POST;
      return new RequestConfig<>(var9, "/renew-certificate", localVariableHeaders, localVariableQuery, localVariableBody);
   }

   public KmsFacadeApi() {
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
            "Lcom/bosch/ebike/diagnostic/communication/obc/client/apiPackage/KmsFacadeApi$Companion;",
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
         Lazy var1 = KmsFacadeApi.access$getDefaultBasePath$delegate$cp();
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
      public static final KmsFacadeApi.Companion$defaultBasePath$2 INSTANCE = new KmsFacadeApi.Companion$defaultBasePath$2();

      Companion$defaultBasePath$2() {
         super(0);
      }

      public final String invoke() {
         return System.getProperties()
            .getProperty("com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.baseUrl", "https://api.connected-biking.cloud/bdp");
      }
   }

   // Nachbildung der synthetischen Kotlin-Klasse KmsFacadeApi$WhenMappings (when ueber ResponseType).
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
