package com.bosch.ebike.diagnostic.communication.obc.partner.apiPackage;

import com.bosch.ebike.diagnostic.communication.obc.partner.invokerPackage.infrastructure.ApiClient;
import com.bosch.ebike.diagnostic.communication.obc.partner.invokerPackage.infrastructure.ApiInfrastructureResponse;
import com.bosch.ebike.diagnostic.communication.obc.partner.invokerPackage.infrastructure.ClientError;
import com.bosch.ebike.diagnostic.communication.obc.partner.invokerPackage.infrastructure.ClientException;
import com.bosch.ebike.diagnostic.communication.obc.partner.invokerPackage.infrastructure.Informational;
import com.bosch.ebike.diagnostic.communication.obc.partner.invokerPackage.infrastructure.Redirection;
import com.bosch.ebike.diagnostic.communication.obc.partner.invokerPackage.infrastructure.RequestConfig;
import com.bosch.ebike.diagnostic.communication.obc.partner.invokerPackage.infrastructure.RequestMethod;
import com.bosch.ebike.diagnostic.communication.obc.partner.invokerPackage.infrastructure.ResponseExtensionsKt;
import com.bosch.ebike.diagnostic.communication.obc.partner.invokerPackage.infrastructure.Serializer;
import com.bosch.ebike.diagnostic.communication.obc.partner.invokerPackage.infrastructure.ResponseType;
import com.bosch.ebike.diagnostic.communication.obc.partner.invokerPackage.infrastructure.ServerError;
import com.bosch.ebike.diagnostic.communication.obc.partner.invokerPackage.infrastructure.ServerException;
import com.bosch.ebike.diagnostic.communication.obc.partner.invokerPackage.infrastructure.Success;
import com.bosch.ebike.diagnostic.communication.obc.partner.modelPackage.GetOrRenewCertificateRequestBody;
import com.bosch.ebike.diagnostic.communication.obc.partner.modelPackage.GetOrRenewCertificateResponse;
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
   d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0003J\u0018\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bJ\u001c\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bJ\u001e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000f2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bJ\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\r2\u0006\u0010\u0007\u001a\u00020\u0003J\u0016\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000f2\u0006\u0010\u0007\u001a\u00020\u0003\u00a8\u0006\u0013",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/apiPackage/InstallationCertificateControllerApi;",
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/invokerPackage/infrastructure/ApiClient;",
         "basePath",
         "",
         "(Ljava/lang/String;)V",
         "getOrRenewCertificate",
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/GetOrRenewCertificateResponse;",
         "body",
         "getOrRenewCertificate1",
         "userAgent",
         "getOrRenewCertificateRequestBody",
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/GetOrRenewCertificateRequestBody;",
         "getOrRenewCertificate1RequestConfig",
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/invokerPackage/infrastructure/RequestConfig;",
         "getOrRenewCertificate1WithHttpInfo",
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/invokerPackage/infrastructure/ApiInfrastructureResponse;",
         "getOrRenewCertificateRequestConfig",
         "getOrRenewCertificateWithHttpInfo",
         "Companion",
         "bdp-obc-partner-client"
   }
)
public final class InstallationCertificateControllerApi extends ApiClient {
   @NotNull
   public static final InstallationCertificateControllerApi.Companion Companion = new InstallationCertificateControllerApi.Companion(null);
   @NotNull
   private static final Lazy<String> defaultBasePath$delegate = LazyKt.lazy(InstallationCertificateControllerApi.Companion$defaultBasePath$2.INSTANCE);

   public InstallationCertificateControllerApi(@NotNull String basePath) {
      super(basePath);
      Intrinsics.checkNotNullParameter(basePath, "basePath");
   }

   public InstallationCertificateControllerApi(String var1, int var2, DefaultConstructorMarker var3) {
      this(
         (String)((var2 & 1) != 0 ? Companion.getDefaultBasePath() : var1)
      );
   }

   @Nullable
   public final GetOrRenewCertificateResponse getOrRenewCertificate(@NotNull String body) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(body, "body");
      ApiInfrastructureResponse localVarResponse = this.getOrRenewCertificateWithHttpInfo(body);
      switch (InstallationCertificateControllerApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.partner.invokerPackage.infrastructure.Success<*>"
            );
            return (GetOrRenewCertificateResponse)((Success)localVarResponse).getData();
         case 2:
            throw new UnsupportedOperationException("Client does not support Informational responses.");
         case 3:
            throw new UnsupportedOperationException("Client does not support Redirection responses.");
         case 4:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.partner.invokerPackage.infrastructure.ClientError<*>"
            );
            ClientError localVarError = (ClientError)localVarResponse;
            ClientException var5;
            int var6 = localVarError.getStatusCode();
            String var7 = localVarError.getMessage();
            if (var7 == null) {
               var7 = "";
            }

            var5 = new ClientException("Client error : " + var6 + " " + var7, localVarError.getStatusCode(), localVarResponse);
            throw var5;
         case 5:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.partner.invokerPackage.infrastructure.ServerError<*>"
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
   public final ApiInfrastructureResponse<GetOrRenewCertificateResponse> getOrRenewCertificateWithHttpInfo(@NotNull String body) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(body, "body");
      RequestConfig localVariableConfig = this.getOrRenewCertificateRequestConfig(body);
      return this.<String, GetOrRenewCertificateResponse>executeRequest(
         localVariableConfig, Reflection.nullableTypeOf(String.class), Reflection.nullableTypeOf(GetOrRenewCertificateResponse.class), GetOrRenewCertificateResponse.class
      );
   }

   @NotNull
   public final RequestConfig<String> getOrRenewCertificateRequestConfig(@NotNull String body) {
      Intrinsics.checkNotNullParameter(body, "body");
      String localVariableBody = body;
      Map localVariableQuery = new LinkedHashMap();
      Map localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "application/json");
      localVariableHeaders.put("Content-Type", "application/json");
      RequestMethod var5 = RequestMethod.POST;
      return new RequestConfig<>(var5, "/bdp/installation/certificate", localVariableHeaders, localVariableQuery, localVariableBody);
   }

   @Nullable
   public final GetOrRenewCertificateResponse getOrRenewCertificate1(
      @NotNull String userAgent, @NotNull GetOrRenewCertificateRequestBody getOrRenewCertificateRequestBody
   ) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Intrinsics.checkNotNullParameter(getOrRenewCertificateRequestBody, "getOrRenewCertificateRequestBody");
      ApiInfrastructureResponse localVarResponse = this.getOrRenewCertificate1WithHttpInfo(userAgent, getOrRenewCertificateRequestBody);
      switch (InstallationCertificateControllerApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.partner.invokerPackage.infrastructure.Success<*>"
            );
            return (GetOrRenewCertificateResponse)((Success)localVarResponse).getData();
         case 2:
            throw new UnsupportedOperationException("Client does not support Informational responses.");
         case 3:
            throw new UnsupportedOperationException("Client does not support Redirection responses.");
         case 4:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.partner.invokerPackage.infrastructure.ClientError<*>"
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
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.partner.invokerPackage.infrastructure.ServerError<*>"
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
   public final ApiInfrastructureResponse<GetOrRenewCertificateResponse> getOrRenewCertificate1WithHttpInfo(
      @NotNull String userAgent, @NotNull GetOrRenewCertificateRequestBody getOrRenewCertificateRequestBody
   ) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Intrinsics.checkNotNullParameter(getOrRenewCertificateRequestBody, "getOrRenewCertificateRequestBody");
      RequestConfig localVariableConfig = this.getOrRenewCertificate1RequestConfig(userAgent, getOrRenewCertificateRequestBody);
      return this.<GetOrRenewCertificateRequestBody, GetOrRenewCertificateResponse>executeRequest(
         localVariableConfig, Reflection.nullableTypeOf(GetOrRenewCertificateRequestBody.class), Reflection.nullableTypeOf(GetOrRenewCertificateResponse.class), GetOrRenewCertificateResponse.class
      );
   }

   @NotNull
   public final RequestConfig<GetOrRenewCertificateRequestBody> getOrRenewCertificate1RequestConfig(
      @NotNull String userAgent, @NotNull GetOrRenewCertificateRequestBody getOrRenewCertificateRequestBody
   ) {
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Intrinsics.checkNotNullParameter(getOrRenewCertificateRequestBody, "getOrRenewCertificateRequestBody");
      GetOrRenewCertificateRequestBody localVariableBody = getOrRenewCertificateRequestBody;
      Map localVariableQuery = new LinkedHashMap();
      Map localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "application/json");
      localVariableHeaders.put("Content-Type", "application/json");
      String var6 = userAgent;
      String $this$getOrRenewCertificate1RequestConfig_u24lambda_u2d0 = var6;
      int $i$a$$apply$InstallationCertificateControllerApi$getOrRenewCertificate1RequestConfig$1 = 0;
      localVariableHeaders.put("User-Agent", $this$getOrRenewCertificate1RequestConfig_u24lambda_u2d0.toString());
      RequestMethod var9 = RequestMethod.POST;
      return new RequestConfig<>(var9, "/v1/bdp/installation/certificate", localVariableHeaders, localVariableQuery, localVariableBody);
   }

   public InstallationCertificateControllerApi() {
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
            "Lcom/bosch/ebike/diagnostic/communication/obc/partner/apiPackage/InstallationCertificateControllerApi$Companion;",
            "",
            "()V",
            "defaultBasePath",
            "",
            "getDefaultBasePath$annotations",
            "getDefaultBasePath",
            "()Ljava/lang/String;",
            "defaultBasePath$delegate",
            "Lkotlin/Lazy;",
            "bdp-obc-partner-client"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final String getDefaultBasePath() {
         Lazy var1 = InstallationCertificateControllerApi.access$getDefaultBasePath$delegate$cp();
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
      public static final InstallationCertificateControllerApi.Companion$defaultBasePath$2 INSTANCE = new InstallationCertificateControllerApi.Companion$defaultBasePath$2();

      Companion$defaultBasePath$2() {
         super(0);
      }

      public final String invoke() {
         return System.getProperties()
            .getProperty("com.bosch.ebike.diagnostic.communication.obc.partner.invokerPackage.baseUrl", "https://api.stage.connected-biking.cloud/partner");
      }
   }

   // Nachbildung der synthetischen Kotlin-Klasse InstallationCertificateControllerApi$WhenMappings (when ueber ResponseType).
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
