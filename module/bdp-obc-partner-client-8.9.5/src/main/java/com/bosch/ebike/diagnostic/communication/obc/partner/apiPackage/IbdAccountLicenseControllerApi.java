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
import com.bosch.ebike.diagnostic.communication.obc.partner.modelPackage.JsonApiDocumentIbdAccountLicenseOverviewDto;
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
   d1 = "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b2\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\r2\u0006\u0010\u0007\u001a\u00020\bJ\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b2\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\r2\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0013\u001a\u00020\u0003J\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b2\u0006\u0010\u0013\u001a\u00020\u0003J\u0016\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\r2\u0006\u0010\u0013\u001a\u00020\u0003J\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u000bJ\u000e\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\r\u00a8\u0006\u0019",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/apiPackage/IbdAccountLicenseControllerApi;",
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/invokerPackage/infrastructure/ApiClient;",
         "basePath",
         "",
         "(Ljava/lang/String;)V",
         "deleteLicenseBinding",
         "",
         "licenseIdentifier",
         "Ljava/util/UUID;",
         "deleteLicenseBinding1",
         "deleteLicenseBinding1RequestConfig",
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/invokerPackage/infrastructure/RequestConfig;",
         "deleteLicenseBinding1WithHttpInfo",
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/invokerPackage/infrastructure/ApiInfrastructureResponse;",
         "deleteLicenseBindingRequestConfig",
         "deleteLicenseBindingWithHttpInfo",
         "getIbdAccountLicenseList",
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/JsonApiDocumentIbdAccountLicenseOverviewDto;",
         "getIbdAccountLicenseList1",
         "userAgent",
         "getIbdAccountLicenseList1RequestConfig",
         "getIbdAccountLicenseList1WithHttpInfo",
         "getIbdAccountLicenseListRequestConfig",
         "getIbdAccountLicenseListWithHttpInfo",
         "Companion",
         "bdp-obc-partner-client"
   }
)
public final class IbdAccountLicenseControllerApi extends ApiClient {
   @NotNull
   public static final IbdAccountLicenseControllerApi.Companion Companion = new IbdAccountLicenseControllerApi.Companion(null);
   @NotNull
   private static final Lazy<String> defaultBasePath$delegate = LazyKt.lazy(IbdAccountLicenseControllerApi.Companion$defaultBasePath$2.INSTANCE);

   public IbdAccountLicenseControllerApi(@NotNull String basePath) {
      super(basePath);
      Intrinsics.checkNotNullParameter(basePath, "basePath");
   }

   public IbdAccountLicenseControllerApi(String basePath, int mask, DefaultConstructorMarker marker) {
      this(
         (String)((mask & 1) != 0 ? Companion.getDefaultBasePath() : basePath)
      );
   }

   public final void deleteLicenseBinding(@NotNull UUID licenseIdentifier) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(licenseIdentifier, "licenseIdentifier");
      ApiInfrastructureResponse localVarResponse = this.deleteLicenseBindingWithHttpInfo(licenseIdentifier);
      switch (IbdAccountLicenseControllerApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            return;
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
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.partner.invokerPackage.infrastructure.ServerError<*>"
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
   public final ApiInfrastructureResponse<Unit> deleteLicenseBindingWithHttpInfo(@NotNull UUID licenseIdentifier) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(licenseIdentifier, "licenseIdentifier");
      RequestConfig localVariableConfig = this.deleteLicenseBindingRequestConfig(licenseIdentifier);
      return this.<Unit, Unit>executeRequest(
         localVariableConfig, Reflection.nullableTypeOf(Unit.class), Reflection.nullableTypeOf(Unit.class), Unit.class
      );
   }

   @NotNull
   public final RequestConfig<Unit> deleteLicenseBindingRequestConfig(@NotNull UUID licenseIdentifier) {
      Intrinsics.checkNotNullParameter(licenseIdentifier, "licenseIdentifier");
      Void localVariableBody = null;
      Map localVariableQuery = new LinkedHashMap();
      Map localVariableHeaders = new LinkedHashMap();
      RequestMethod requestMethod = RequestMethod.DELETE;
      String path = KotlinBruecke.StringsKt_replace$default(
         "/ibd/account/license/{licenseIdentifier}", "{licenseIdentifier}", String.valueOf(licenseIdentifier), false, 4, null
      );
      return new RequestConfig<>(requestMethod, path, localVariableHeaders, localVariableQuery, localVariableBody);
   }

   public final void deleteLicenseBinding1(@NotNull UUID licenseIdentifier) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(licenseIdentifier, "licenseIdentifier");
      ApiInfrastructureResponse localVarResponse = this.deleteLicenseBinding1WithHttpInfo(licenseIdentifier);
      switch (IbdAccountLicenseControllerApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            return;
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
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.partner.invokerPackage.infrastructure.ServerError<*>"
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
   public final ApiInfrastructureResponse<Unit> deleteLicenseBinding1WithHttpInfo(@NotNull UUID licenseIdentifier) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(licenseIdentifier, "licenseIdentifier");
      RequestConfig localVariableConfig = this.deleteLicenseBinding1RequestConfig(licenseIdentifier);
      return this.<Unit, Unit>executeRequest(
         localVariableConfig, Reflection.nullableTypeOf(Unit.class), Reflection.nullableTypeOf(Unit.class), Unit.class
      );
   }

   @NotNull
   public final RequestConfig<Unit> deleteLicenseBinding1RequestConfig(@NotNull UUID licenseIdentifier) {
      Intrinsics.checkNotNullParameter(licenseIdentifier, "licenseIdentifier");
      Void localVariableBody = null;
      Map localVariableQuery = new LinkedHashMap();
      Map localVariableHeaders = new LinkedHashMap();
      RequestMethod requestMethod = RequestMethod.DELETE;
      String path = KotlinBruecke.StringsKt_replace$default(
         "/v1/ibd/account/license/{licenseIdentifier}", "{licenseIdentifier}", String.valueOf(licenseIdentifier), false, 4, null
      );
      return new RequestConfig<>(requestMethod, path, localVariableHeaders, localVariableQuery, localVariableBody);
   }

   @Nullable
   public final JsonApiDocumentIbdAccountLicenseOverviewDto getIbdAccountLicenseList() throws UnsupportedOperationException, ClientException, ServerException {
      ApiInfrastructureResponse localVarResponse = this.getIbdAccountLicenseListWithHttpInfo();
      switch (IbdAccountLicenseControllerApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.partner.invokerPackage.infrastructure.Success<*>"
            );
            return (JsonApiDocumentIbdAccountLicenseOverviewDto)((Success)localVarResponse).getData();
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
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.partner.invokerPackage.infrastructure.ServerError<*>"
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
   public final ApiInfrastructureResponse<JsonApiDocumentIbdAccountLicenseOverviewDto> getIbdAccountLicenseListWithHttpInfo() throws UnsupportedOperationException, ClientException, ServerException {
      RequestConfig localVariableConfig = this.getIbdAccountLicenseListRequestConfig();
      return this.<Unit, JsonApiDocumentIbdAccountLicenseOverviewDto>executeRequest(
         localVariableConfig, Reflection.nullableTypeOf(Unit.class), Reflection.nullableTypeOf(JsonApiDocumentIbdAccountLicenseOverviewDto.class), JsonApiDocumentIbdAccountLicenseOverviewDto.class
      );
   }

   @NotNull
   public final RequestConfig<Unit> getIbdAccountLicenseListRequestConfig() {
      Void localVariableBody = null;
      Map localVariableQuery = new LinkedHashMap();
      Map localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "*/*");
      RequestMethod requestMethod = RequestMethod.GET;
      return new RequestConfig<>(requestMethod, "/ibd/account/license", localVariableHeaders, localVariableQuery, localVariableBody);
   }

   @Nullable
   public final JsonApiDocumentIbdAccountLicenseOverviewDto getIbdAccountLicenseList1(@NotNull String userAgent) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      ApiInfrastructureResponse localVarResponse = this.getIbdAccountLicenseList1WithHttpInfo(userAgent);
      switch (IbdAccountLicenseControllerApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.partner.invokerPackage.infrastructure.Success<*>"
            );
            return (JsonApiDocumentIbdAccountLicenseOverviewDto)((Success)localVarResponse).getData();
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
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.partner.invokerPackage.infrastructure.ServerError<*>"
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
   public final ApiInfrastructureResponse<JsonApiDocumentIbdAccountLicenseOverviewDto> getIbdAccountLicenseList1WithHttpInfo(@NotNull String userAgent) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      RequestConfig localVariableConfig = this.getIbdAccountLicenseList1RequestConfig(userAgent);
      return this.<Unit, JsonApiDocumentIbdAccountLicenseOverviewDto>executeRequest(
         localVariableConfig, Reflection.nullableTypeOf(Unit.class), Reflection.nullableTypeOf(JsonApiDocumentIbdAccountLicenseOverviewDto.class), JsonApiDocumentIbdAccountLicenseOverviewDto.class
      );
   }

   @NotNull
   public final RequestConfig<Unit> getIbdAccountLicenseList1RequestConfig(@NotNull String userAgent) {
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Void localVariableBody = null;
      Map localVariableQuery = new LinkedHashMap();
      Map localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "*/*");
      String userAgentValue = userAgent;
      String $this$getIbdAccountLicenseList1RequestConfig_u24lambda_u2d0 = userAgentValue;
      localVariableHeaders.put("User-Agent", $this$getIbdAccountLicenseList1RequestConfig_u24lambda_u2d0.toString());
      RequestMethod requestMethod = RequestMethod.GET;
      return new RequestConfig<>(requestMethod, "/v1/ibd/account/license", localVariableHeaders, localVariableQuery, localVariableBody);
   }

   public IbdAccountLicenseControllerApi() {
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
            "Lcom/bosch/ebike/diagnostic/communication/obc/partner/apiPackage/IbdAccountLicenseControllerApi$Companion;",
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
         Lazy basePathDelegate = IbdAccountLicenseControllerApi.access$getDefaultBasePath$delegate$cp();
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
      public static final IbdAccountLicenseControllerApi.Companion$defaultBasePath$2 INSTANCE = new IbdAccountLicenseControllerApi.Companion$defaultBasePath$2();

      Companion$defaultBasePath$2() {
         super(0);
      }

      public final String invoke() {
         return System.getProperties()
            .getProperty("com.bosch.ebike.diagnostic.communication.obc.partner.invokerPackage.baseUrl", "https://api.stage.connected-biking.cloud/partner");
      }
   }

   // Nachbildung der synthetischen Kotlin-Klasse IbdAccountLicenseControllerApi$WhenMappings (when ueber ResponseType).
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] responseTypeMapping = new int[ResponseType.values().length];
         responseTypeMapping[ResponseType.Success.ordinal()] = 1;
         responseTypeMapping[ResponseType.Informational.ordinal()] = 2;
         responseTypeMapping[ResponseType.Redirection.ordinal()] = 3;
         responseTypeMapping[ResponseType.ClientError.ordinal()] = 4;
         responseTypeMapping[ResponseType.ServerError.ordinal()] = 5;
         $EnumSwitchMapping$0 = responseTypeMapping;
      }

      private WhenMappings() {
      }
   }
}
