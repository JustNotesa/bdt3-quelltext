package com.bosch.ebike.diagnostic.communication.obc.bes2.client.apiPackage;

import com.bosch.ebike.diagnostic.communication.obc.bes2.client.invokerPackage.infrastructure.ApiClient;
import com.bosch.ebike.diagnostic.communication.obc.bes2.client.invokerPackage.infrastructure.ApiInfrastructureResponse;
import com.bosch.ebike.diagnostic.communication.obc.bes2.client.invokerPackage.infrastructure.ClientError;
import com.bosch.ebike.diagnostic.communication.obc.bes2.client.invokerPackage.infrastructure.ClientException;
import com.bosch.ebike.diagnostic.communication.obc.bes2.client.invokerPackage.infrastructure.Informational;
import com.bosch.ebike.diagnostic.communication.obc.bes2.client.invokerPackage.infrastructure.Redirection;
import com.bosch.ebike.diagnostic.communication.obc.bes2.client.invokerPackage.infrastructure.RequestConfig;
import com.bosch.ebike.diagnostic.communication.obc.bes2.client.invokerPackage.infrastructure.RequestMethod;
import com.bosch.ebike.diagnostic.communication.obc.bes2.client.invokerPackage.infrastructure.ResponseExtensionsKt;
import com.bosch.ebike.diagnostic.communication.obc.bes2.client.invokerPackage.infrastructure.Serializer;
import com.bosch.ebike.diagnostic.communication.obc.bes2.client.invokerPackage.infrastructure.ServerError;
import com.bosch.ebike.diagnostic.communication.obc.bes2.client.invokerPackage.infrastructure.ServerException;
import com.bosch.ebike.diagnostic.communication.obc.bes2.client.invokerPackage.infrastructure.Success;
import com.bosch.ebike.diagnostic.communication.obc.bes2.client.modelPackage.InstallationReportApiRequest;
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

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tJ\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tJ\u001e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\r2\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t\u00a8\u0006\u000f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/apiPackage/InstallationReportControllerApi;",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/invokerPackage/infrastructure/ApiClient;",
         "basePath",
         "",
         "(Ljava/lang/String;)V",
         "installationReportsPost",
         "",
         "userAgent",
         "installationReportApiRequest",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/InstallationReportApiRequest;",
         "installationReportsPostRequestConfig",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/invokerPackage/infrastructure/RequestConfig;",
         "installationReportsPostWithHttpInfo",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/invokerPackage/infrastructure/ApiInfrastructureResponse;",
         "Companion",
         "bdp-obc-bes2-client"
   }
)
public final class InstallationReportControllerApi extends ApiClient {
   @NotNull
   public static final InstallationReportControllerApi.Companion Companion = new InstallationReportControllerApi.Companion(null);
   @NotNull
   private static final Lazy<String> defaultBasePath$delegate = LazyKt.lazy(InstallationReportControllerApi.Companion$defaultBasePath$2.INSTANCE);

   public InstallationReportControllerApi(@NotNull String basePath) {
      super(basePath);
      Intrinsics.checkNotNullParameter(basePath, "basePath");
   }

   public InstallationReportControllerApi(String basePath, int mask, DefaultConstructorMarker marker) {
      this(((mask & 1) != 0 ? Companion.getDefaultBasePath() : basePath));
   }

   public final void installationReportsPost(@NotNull String userAgent, @NotNull InstallationReportApiRequest installationReportApiRequest) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Intrinsics.checkNotNullParameter(installationReportApiRequest, "installationReportApiRequest");
      ApiInfrastructureResponse localVarResponse = this.installationReportsPostWithHttpInfo(userAgent, installationReportApiRequest);
      switch (InstallationReportControllerApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            return;
         case 2:
            throw new UnsupportedOperationException("Client does not support Informational responses.");
         case 3:
            throw new UnsupportedOperationException("Client does not support Redirection responses.");
         case 4:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.bes2.client.invokerPackage.infrastructure.ClientError<*>"
            );
            ClientError localVarError = (ClientError)localVarResponse;
            ClientException clientException;
            StringBuilder clientErrorMessage = new StringBuilder().append("Client error : ").append(localVarError.getStatusCode()).append(' ');
            String clientErrorText = localVarError.getMessage();
            if (clientErrorText == null) {
               clientErrorText = "";
            }

            clientException = new ClientException(clientErrorMessage.append(clientErrorText).toString(), localVarError.getStatusCode(), localVarResponse);
            throw clientException;
         case 5:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.bes2.client.invokerPackage.infrastructure.ServerError<*>"
            );
            ServerError localVarServerError = (ServerError)localVarResponse;
            ServerException serverException;
            StringBuilder serverErrorMessage = new StringBuilder().append("Server error : ").append(localVarServerError.getStatusCode()).append(' ');
            String serverErrorText = localVarServerError.getMessage();
            if (serverErrorText == null) {
               serverErrorText = "";
            }

            serverException = new ServerException(serverErrorMessage.append(serverErrorText).toString(), localVarServerError.getStatusCode(), localVarResponse);
            throw serverException;
         default:
            throw new NoWhenBranchMatchedException();
      }
   }

   @NotNull
   public final ApiInfrastructureResponse<Unit> installationReportsPostWithHttpInfo(
      @NotNull String userAgent, @NotNull InstallationReportApiRequest installationReportApiRequest
   ) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Intrinsics.checkNotNullParameter(installationReportApiRequest, "installationReportApiRequest");
      RequestConfig localVariableConfig = this.installationReportsPostRequestConfig(userAgent, installationReportApiRequest);
      return this.executeRequest(localVariableConfig, Reflection.nullableTypeOf(InstallationReportApiRequest.class), Reflection.nullableTypeOf(Unit.class), Unit.class);
   }

   @NotNull
   public final RequestConfig<InstallationReportApiRequest> installationReportsPostRequestConfig(
      @NotNull String userAgent, @NotNull InstallationReportApiRequest installationReportApiRequest
   ) {
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Intrinsics.checkNotNullParameter(installationReportApiRequest, "installationReportApiRequest");
      InstallationReportApiRequest localVariableBody = installationReportApiRequest;
      Map localVariableQuery = new LinkedHashMap();
      Map localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "application/vnd.api+json");
      localVariableHeaders.put("Content-Type", "application/json");
      String userAgentValue = userAgent;
      String $this$installationReportsPostRequestConfig_u24lambda_u2d0 = userAgentValue;
      localVariableHeaders.put("User-Agent", $this$installationReportsPostRequestConfig_u24lambda_u2d0.toString());
      RequestMethod requestMethod = RequestMethod.POST;
      return new RequestConfig<>(requestMethod, "/installation-reports", localVariableHeaders, localVariableQuery, localVariableBody);
   }

   public InstallationReportControllerApi() {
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
            "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/apiPackage/InstallationReportControllerApi$Companion;",
            "",
            "()V",
            "defaultBasePath",
            "",
            "getDefaultBasePath$annotations",
            "getDefaultBasePath",
            "()Ljava/lang/String;",
            "defaultBasePath$delegate",
            "Lkotlin/Lazy;",
            "bdp-obc-bes2-client"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final String getDefaultBasePath() {
         Lazy basePathDelegate = InstallationReportControllerApi.access$getDefaultBasePath$delegate$cp();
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
      public static final InstallationReportControllerApi.Companion$defaultBasePath$2 INSTANCE = new InstallationReportControllerApi.Companion$defaultBasePath$2();

      Companion$defaultBasePath$2() {
         super(0);
      }

      public final String invoke() {
         return System.getProperties()
            .getProperty("com.bosch.ebike.diagnostic.communication.obc.bes2.client.invokerPackage.baseUrl", "https://bes2.connected-biking.cloud");
      }
   }

   // $FF: synthetic class
   // REKONSTRUIERT aus Bytecode: Kotlin-WhenMappings (ResponseType)
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] mapping = new int[com.bosch.ebike.diagnostic.communication.obc.bes2.client.invokerPackage.infrastructure.ResponseType.values().length];
         mapping[com.bosch.ebike.diagnostic.communication.obc.bes2.client.invokerPackage.infrastructure.ResponseType.Success.ordinal()] = 1;
         mapping[com.bosch.ebike.diagnostic.communication.obc.bes2.client.invokerPackage.infrastructure.ResponseType.Informational.ordinal()] = 2;
         mapping[com.bosch.ebike.diagnostic.communication.obc.bes2.client.invokerPackage.infrastructure.ResponseType.Redirection.ordinal()] = 3;
         mapping[com.bosch.ebike.diagnostic.communication.obc.bes2.client.invokerPackage.infrastructure.ResponseType.ClientError.ordinal()] = 4;
         mapping[com.bosch.ebike.diagnostic.communication.obc.bes2.client.invokerPackage.infrastructure.ResponseType.ServerError.ordinal()] = 5;
         $EnumSwitchMapping$0 = mapping;
      }
   }
}
