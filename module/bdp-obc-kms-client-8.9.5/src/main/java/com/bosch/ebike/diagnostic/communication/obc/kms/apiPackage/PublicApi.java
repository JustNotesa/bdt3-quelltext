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
import com.bosch.ebike.diagnostic.communication.obc.kms.modelPackage.Bes2Challenge;
import com.bosch.ebike.diagnostic.communication.obc.kms.modelPackage.Bes2Response;
import com.bosch.ebike.diagnostic.communication.obc.kms.modelPackage.InlineObject2;
import com.bosch.ebike.diagnostic.communication.obc.kms.modelPackage.InlineResponse200;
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
   d1 = "\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J,\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0003J2\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0007\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0003J4\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000f2\u0006\u0010\u0007\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0003J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\f2\u0006\u0010\u0012\u001a\u00020\u0013J\u0016\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u000f2\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019J\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\f2\u0006\u0010\u0018\u001a\u00020\u0019J\u0016\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u000f2\u0006\u0010\u0018\u001a\u00020\u0019\u00a8\u0006\u001d",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/kms/apiPackage/PublicApi;",
         "Lcom/bosch/ebike/diagnostic/communication/obc/kms/invokerPackage/infrastructure/ApiClient;",
         "basePath",
         "",
         "(Ljava/lang/String;)V",
         "certificateChainGet",
         "Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/InlineResponse200;",
         "artifactType",
         "productCode",
         "diagnosisAccessLevel",
         "udsAccessLevel",
         "certificateChainGetRequestConfig",
         "Lcom/bosch/ebike/diagnostic/communication/obc/kms/invokerPackage/infrastructure/RequestConfig;",
         "",
         "certificateChainGetWithHttpInfo",
         "Lcom/bosch/ebike/diagnostic/communication/obc/kms/invokerPackage/infrastructure/ApiInfrastructureResponse;",
         "challengeResponsePost",
         "Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/Bes2Response;",
         "bes2Challenge",
         "Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/Bes2Challenge;",
         "challengeResponsePostRequestConfig",
         "challengeResponsePostWithHttpInfo",
         "renewCertificatePost",
         "Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/IssueCertificateResponse;",
         "inlineObject2",
         "Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/InlineObject2;",
         "renewCertificatePostRequestConfig",
         "renewCertificatePostWithHttpInfo",
         "Companion",
         "bdp-obc-kms-client"
   }
)
public final class PublicApi extends ApiClient {
   @NotNull
   public static final PublicApi.Companion Companion = new PublicApi.Companion(null);
   @NotNull
   private static final Lazy<String> defaultBasePath$delegate = LazyKt.lazy(PublicApi.Companion$defaultBasePath$2.INSTANCE);

   public PublicApi(@NotNull String basePath) {
      super(basePath);
      Intrinsics.checkNotNullParameter(basePath, "basePath");
   }

   public PublicApi(String var1, int var2, DefaultConstructorMarker var3) {
      this(((var2 & 1) != 0 ? Companion.getDefaultBasePath() : var1));
   }

   @NotNull
   public final InlineResponse200 certificateChainGet(
      @NotNull String artifactType, @Nullable String productCode, @Nullable String diagnosisAccessLevel, @Nullable String udsAccessLevel
   ) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(artifactType, "artifactType");
      ApiInfrastructureResponse localVarResponse = this.certificateChainGetWithHttpInfo(artifactType, productCode, diagnosisAccessLevel, udsAccessLevel);
      switch (PublicApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage.infrastructure.Success<*>"
            );
            Object var9 = ((Success)localVarResponse).getData();
            Intrinsics.checkNotNull(
               var9, "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.kms.modelPackage.InlineResponse200"
            );
            return (InlineResponse200)var9;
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
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage.infrastructure.ServerError<*>"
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
   public final ApiInfrastructureResponse<InlineResponse200> certificateChainGetWithHttpInfo(
      @NotNull String artifactType, @Nullable String productCode, @Nullable String diagnosisAccessLevel, @Nullable String udsAccessLevel
   ) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(artifactType, "artifactType");
      RequestConfig localVariableConfig = this.certificateChainGetRequestConfig(artifactType, productCode, diagnosisAccessLevel, udsAccessLevel);
      return this.executeRequest(localVariableConfig, Reflection.nullableTypeOf(Unit.class), Reflection.nullableTypeOf(InlineResponse200.class), InlineResponse200.class);
   }

   @NotNull
   public final RequestConfig<Unit> certificateChainGetRequestConfig(
      @NotNull String artifactType, @Nullable String productCode, @Nullable String diagnosisAccessLevel, @Nullable String udsAccessLevel
   ) {
      Intrinsics.checkNotNullParameter(artifactType, "artifactType");
      Void localVariableBody = null;
      Map localVariableHeaders = new LinkedHashMap();
      Map $this$certificateChainGetRequestConfig_u24lambda_u2d0 = localVariableHeaders;
      int $i$a$$apply$PublicApi$certificateChainGetRequestConfig$localVariableQuery$1 = 0;
      $this$certificateChainGetRequestConfig_u24lambda_u2d0.put("artifact-type", CollectionsKt.listOf(artifactType.toString()));
      if (productCode != null) {
         $this$certificateChainGetRequestConfig_u24lambda_u2d0.put("product-code", CollectionsKt.listOf(productCode.toString()));
      }

      if (diagnosisAccessLevel != null) {
         $this$certificateChainGetRequestConfig_u24lambda_u2d0.put("diagnosis-access-level", CollectionsKt.listOf(diagnosisAccessLevel.toString()));
      }

      if (udsAccessLevel != null) {
         $this$certificateChainGetRequestConfig_u24lambda_u2d0.put("uds-access-level", CollectionsKt.listOf(udsAccessLevel.toString()));
      }

      Map localVariableQuery = localVariableHeaders;
      localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "application/json");
      RequestMethod var11 = RequestMethod.GET;
      return new RequestConfig<>(var11, "/certificate-chain", localVariableHeaders, localVariableQuery, localVariableBody);
   }

   @NotNull
   public final Bes2Response challengeResponsePost(@NotNull Bes2Challenge bes2Challenge) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(bes2Challenge, "bes2Challenge");
      ApiInfrastructureResponse localVarResponse = this.challengeResponsePostWithHttpInfo(bes2Challenge);
      switch (PublicApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage.infrastructure.Success<*>"
            );
            Object var6 = ((Success)localVarResponse).getData();
            Intrinsics.checkNotNull(var6, "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.kms.modelPackage.Bes2Response");
            return (Bes2Response)var6;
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
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage.infrastructure.ServerError<*>"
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
   public final ApiInfrastructureResponse<Bes2Response> challengeResponsePostWithHttpInfo(@NotNull Bes2Challenge bes2Challenge) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(bes2Challenge, "bes2Challenge");
      RequestConfig localVariableConfig = this.challengeResponsePostRequestConfig(bes2Challenge);
      return this.executeRequest(localVariableConfig, Reflection.nullableTypeOf(Bes2Challenge.class), Reflection.nullableTypeOf(Bes2Response.class), Bes2Response.class);
   }

   @NotNull
   public final RequestConfig<Bes2Challenge> challengeResponsePostRequestConfig(@NotNull Bes2Challenge bes2Challenge) {
      Intrinsics.checkNotNullParameter(bes2Challenge, "bes2Challenge");
      Bes2Challenge localVariableBody = bes2Challenge;
      Map localVariableQuery = new LinkedHashMap();
      Map localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "application/json");
      localVariableHeaders.put("Content-Type", "application/json");
      RequestMethod var5 = RequestMethod.POST;
      return new RequestConfig<>(var5, "/challenge-response", localVariableHeaders, localVariableQuery, localVariableBody);
   }

   @NotNull
   public final IssueCertificateResponse renewCertificatePost(@NotNull InlineObject2 inlineObject2) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(inlineObject2, "inlineObject2");
      ApiInfrastructureResponse localVarResponse = this.renewCertificatePostWithHttpInfo(inlineObject2);
      switch (PublicApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage.infrastructure.Success<*>"
            );
            Object var6 = ((Success)localVarResponse).getData();
            Intrinsics.checkNotNull(
               var6, "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.kms.modelPackage.IssueCertificateResponse"
            );
            return (IssueCertificateResponse)var6;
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
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage.infrastructure.ServerError<*>"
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
   public final ApiInfrastructureResponse<IssueCertificateResponse> renewCertificatePostWithHttpInfo(@NotNull InlineObject2 inlineObject2) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(inlineObject2, "inlineObject2");
      RequestConfig localVariableConfig = this.renewCertificatePostRequestConfig(inlineObject2);
      return this.executeRequest(localVariableConfig, Reflection.nullableTypeOf(InlineObject2.class), Reflection.nullableTypeOf(IssueCertificateResponse.class), IssueCertificateResponse.class);
   }

   @NotNull
   public final RequestConfig<InlineObject2> renewCertificatePostRequestConfig(@NotNull InlineObject2 inlineObject2) {
      Intrinsics.checkNotNullParameter(inlineObject2, "inlineObject2");
      InlineObject2 localVariableBody = inlineObject2;
      Map localVariableQuery = new LinkedHashMap();
      Map localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "application/json");
      localVariableHeaders.put("Content-Type", "application/json");
      RequestMethod var5 = RequestMethod.POST;
      return new RequestConfig<>(var5, "/renew-certificate", localVariableHeaders, localVariableQuery, localVariableBody);
   }

   public PublicApi() {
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
            "Lcom/bosch/ebike/diagnostic/communication/obc/kms/apiPackage/PublicApi$Companion;",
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
         Lazy var1 = PublicApi.access$getDefaultBasePath$delegate$cp();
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
      public static final PublicApi.Companion$defaultBasePath$2 INSTANCE = new PublicApi.Companion$defaultBasePath$2();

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
         int[] var0 = new int[com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage.infrastructure.ResponseType.values().length];
         var0[com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage.infrastructure.ResponseType.Success.ordinal()] = 1;
         var0[com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage.infrastructure.ResponseType.Informational.ordinal()] = 2;
         var0[com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage.infrastructure.ResponseType.Redirection.ordinal()] = 3;
         var0[com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage.infrastructure.ResponseType.ClientError.ordinal()] = 4;
         var0[com.bosch.ebike.diagnostic.communication.obc.kms.invokerPackage.infrastructure.ResponseType.ServerError.ordinal()] = 5;
         $EnumSwitchMapping$0 = var0;
      }
   }
}
