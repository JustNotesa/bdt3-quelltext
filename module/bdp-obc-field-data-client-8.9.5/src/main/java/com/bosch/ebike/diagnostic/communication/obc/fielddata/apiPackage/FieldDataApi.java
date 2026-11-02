package com.bosch.ebike.diagnostic.communication.obc.fielddata.apiPackage;

import com.bosch.ebike.diagnostic.communication.obc.fielddata.invokerPackage.infrastructure.ApiClient;
import com.bosch.ebike.diagnostic.communication.obc.fielddata.invokerPackage.infrastructure.ApiInfrastructureResponse;
import com.bosch.ebike.diagnostic.communication.obc.fielddata.invokerPackage.infrastructure.ClientError;
import com.bosch.ebike.diagnostic.communication.obc.fielddata.invokerPackage.infrastructure.ClientException;
import com.bosch.ebike.diagnostic.communication.obc.fielddata.invokerPackage.infrastructure.Informational;
import com.bosch.ebike.diagnostic.communication.obc.fielddata.invokerPackage.infrastructure.Redirection;
import com.bosch.ebike.diagnostic.communication.obc.fielddata.invokerPackage.infrastructure.RequestConfig;
import com.bosch.ebike.diagnostic.communication.obc.fielddata.invokerPackage.infrastructure.RequestMethod;
import com.bosch.ebike.diagnostic.communication.obc.fielddata.invokerPackage.infrastructure.ResponseExtensionsKt;
import com.bosch.ebike.diagnostic.communication.obc.fielddata.invokerPackage.infrastructure.Serializer;
import com.bosch.ebike.diagnostic.communication.obc.fielddata.invokerPackage.infrastructure.ServerError;
import com.bosch.ebike.diagnostic.communication.obc.fielddata.invokerPackage.infrastructure.ServerException;
import com.bosch.ebike.diagnostic.communication.obc.fielddata.invokerPackage.infrastructure.Success;
import com.bosch.ebike.diagnostic.communication.obc.fielddata.modelPackage.InlineObject;
import com.bosch.ebike.diagnostic.communication.obc.fielddata.modelPackage.InlineObject1;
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

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u001e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nJ$\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f2\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nJ&\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000e2\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nJ&\u0010\u000f\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0013J,\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\f2\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0013J.\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000e2\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0013\u00a8\u0006\u0017",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/fielddata/apiPackage/FieldDataApi;",
         "Lcom/bosch/ebike/diagnostic/communication/obc/fielddata/invokerPackage/infrastructure/ApiClient;",
         "basePath",
         "",
         "(Ljava/lang/String;)V",
         "telemetryPlatformsAuiPlatformReportsPost",
         "",
         "userAgent",
         "aui",
         "inlineObject",
         "Lcom/bosch/ebike/diagnostic/communication/obc/fielddata/modelPackage/InlineObject;",
         "telemetryPlatformsAuiPlatformReportsPostRequestConfig",
         "Lcom/bosch/ebike/diagnostic/communication/obc/fielddata/invokerPackage/infrastructure/RequestConfig;",
         "telemetryPlatformsAuiPlatformReportsPostWithHttpInfo",
         "Lcom/bosch/ebike/diagnostic/communication/obc/fielddata/invokerPackage/infrastructure/ApiInfrastructureResponse;",
         "telemetryPlatformsAuiSessionsSessionIdPut",
         "sessionId",
         "Ljava/util/UUID;",
         "inlineObject1",
         "Lcom/bosch/ebike/diagnostic/communication/obc/fielddata/modelPackage/InlineObject1;",
         "telemetryPlatformsAuiSessionsSessionIdPutRequestConfig",
         "telemetryPlatformsAuiSessionsSessionIdPutWithHttpInfo",
         "Companion",
         "bdp-obc-field-data-client"
   }
)
public final class FieldDataApi extends ApiClient {
   @NotNull
   public static final FieldDataApi.Companion Companion = new FieldDataApi.Companion(null);
   @NotNull
   private static final Lazy<String> defaultBasePath$delegate = LazyKt.lazy(FieldDataApi.Companion$defaultBasePath$2.INSTANCE);

   public FieldDataApi(@NotNull String basePath) {
      super(basePath);
      Intrinsics.checkNotNullParameter(basePath, "basePath");
   }

   public FieldDataApi(String basePath, int mask, DefaultConstructorMarker marker) {
      this(((mask & 1) != 0 ? Companion.getDefaultBasePath() : basePath));
   }

   public final void telemetryPlatformsAuiPlatformReportsPost(@NotNull String userAgent, @NotNull String aui, @NotNull InlineObject inlineObject) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Intrinsics.checkNotNullParameter(aui, "aui");
      Intrinsics.checkNotNullParameter(inlineObject, "inlineObject");
      ApiInfrastructureResponse localVarResponse = this.telemetryPlatformsAuiPlatformReportsPostWithHttpInfo(userAgent, aui, inlineObject);
      switch (FieldDataApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            return;
         case 2:
            throw new UnsupportedOperationException("Client does not support Informational responses.");
         case 3:
            throw new UnsupportedOperationException("Client does not support Redirection responses.");
         case 4:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.fielddata.invokerPackage.infrastructure.ClientError<*>"
            );
            ClientError localVarError = (ClientError)localVarResponse;
            ClientException clientException;
            int clientErrorStatusCode = localVarError.getStatusCode();
            String clientErrorText = localVarError.getMessage();
            if (clientErrorText == null) {
               clientErrorText = "";
            }

            clientException = new ClientException("Client error : " + clientErrorStatusCode + " " + clientErrorText, localVarError.getStatusCode(), localVarResponse);
            throw clientException;
         case 5:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.fielddata.invokerPackage.infrastructure.ServerError<*>"
            );
            ServerError localVarServerError = (ServerError)localVarResponse;
            ServerException serverException;
            int serverErrorStatusCode = localVarServerError.getStatusCode();
            String serverErrorText = localVarServerError.getMessage();
            if (serverErrorText == null) {
               serverErrorText = "";
            }

            serverException = new ServerException(
               "Server error : " + serverErrorStatusCode + " " + serverErrorText, localVarServerError.getStatusCode(), localVarResponse
            );
            throw serverException;
         default:
            throw new NoWhenBranchMatchedException();
      }
   }

   @NotNull
   public final ApiInfrastructureResponse<Unit> telemetryPlatformsAuiPlatformReportsPostWithHttpInfo(
      @NotNull String userAgent, @NotNull String aui, @NotNull InlineObject inlineObject
   ) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Intrinsics.checkNotNullParameter(aui, "aui");
      Intrinsics.checkNotNullParameter(inlineObject, "inlineObject");
      RequestConfig localVariableConfig = this.telemetryPlatformsAuiPlatformReportsPostRequestConfig(userAgent, aui, inlineObject);
      return this.executeRequest(localVariableConfig, Reflection.nullableTypeOf(InlineObject.class), Reflection.nullableTypeOf(Unit.class), Unit.class);
   }

   @NotNull
   public final RequestConfig<InlineObject> telemetryPlatformsAuiPlatformReportsPostRequestConfig(
      @NotNull String userAgent, @NotNull String aui, @NotNull InlineObject inlineObject
   ) {
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Intrinsics.checkNotNullParameter(aui, "aui");
      Intrinsics.checkNotNullParameter(inlineObject, "inlineObject");
      InlineObject localVariableBody = inlineObject;
      Map localVariableQuery = new LinkedHashMap();
      Map localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Content-Type", "application/json");
      String userAgentValue = userAgent;
      String $this$telemetryPlatformsAuiPlatformReportsPostRequestConfig_u24lambda_u2d0 = userAgentValue;
      localVariableHeaders.put("User-Agent", $this$telemetryPlatformsAuiPlatformReportsPostRequestConfig_u24lambda_u2d0.toString());
      RequestMethod requestMethod = RequestMethod.POST;
      $this$telemetryPlatformsAuiPlatformReportsPostRequestConfig_u24lambda_u2d0 = KotlinBruecke.StringsKt_replace$default(
         "/telemetry/platforms/{aui}/platform-reports", "{aui}", String.valueOf(aui), false, 4, null
      );
      return new RequestConfig<>(
         requestMethod, $this$telemetryPlatformsAuiPlatformReportsPostRequestConfig_u24lambda_u2d0, localVariableHeaders, localVariableQuery, localVariableBody
      );
   }

   public final void telemetryPlatformsAuiSessionsSessionIdPut(
      @NotNull String aui, @NotNull UUID sessionId, @NotNull String userAgent, @NotNull InlineObject1 inlineObject1
   ) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(aui, "aui");
      Intrinsics.checkNotNullParameter(sessionId, "sessionId");
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Intrinsics.checkNotNullParameter(inlineObject1, "inlineObject1");
      ApiInfrastructureResponse localVarResponse = this.telemetryPlatformsAuiSessionsSessionIdPutWithHttpInfo(aui, sessionId, userAgent, inlineObject1);
      switch (FieldDataApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            return;
         case 2:
            throw new UnsupportedOperationException("Client does not support Informational responses.");
         case 3:
            throw new UnsupportedOperationException("Client does not support Redirection responses.");
         case 4:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.fielddata.invokerPackage.infrastructure.ClientError<*>"
            );
            ClientError localVarError = (ClientError)localVarResponse;
            ClientException clientException;
            int clientErrorStatusCode = localVarError.getStatusCode();
            String clientErrorText = localVarError.getMessage();
            if (clientErrorText == null) {
               clientErrorText = "";
            }

            clientException = new ClientException("Client error : " + clientErrorStatusCode + " " + clientErrorText, localVarError.getStatusCode(), localVarResponse);
            throw clientException;
         case 5:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.fielddata.invokerPackage.infrastructure.ServerError<*>"
            );
            ServerError localVarServerError = (ServerError)localVarResponse;
            ServerException serverException;
            int serverErrorStatusCode = localVarServerError.getStatusCode();
            String serverErrorText = localVarServerError.getMessage();
            if (serverErrorText == null) {
               serverErrorText = "";
            }

            serverException = new ServerException(
               "Server error : " + serverErrorStatusCode + " " + serverErrorText, localVarServerError.getStatusCode(), localVarResponse
            );
            throw serverException;
         default:
            throw new NoWhenBranchMatchedException();
      }
   }

   @NotNull
   public final ApiInfrastructureResponse<Unit> telemetryPlatformsAuiSessionsSessionIdPutWithHttpInfo(
      @NotNull String aui, @NotNull UUID sessionId, @NotNull String userAgent, @NotNull InlineObject1 inlineObject1
   ) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(aui, "aui");
      Intrinsics.checkNotNullParameter(sessionId, "sessionId");
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Intrinsics.checkNotNullParameter(inlineObject1, "inlineObject1");
      RequestConfig localVariableConfig = this.telemetryPlatformsAuiSessionsSessionIdPutRequestConfig(aui, sessionId, userAgent, inlineObject1);
      return this.executeRequest(localVariableConfig, Reflection.nullableTypeOf(InlineObject1.class), Reflection.nullableTypeOf(Unit.class), Unit.class);
   }

   @NotNull
   public final RequestConfig<InlineObject1> telemetryPlatformsAuiSessionsSessionIdPutRequestConfig(
      @NotNull String aui, @NotNull UUID sessionId, @NotNull String userAgent, @NotNull InlineObject1 inlineObject1
   ) {
      Intrinsics.checkNotNullParameter(aui, "aui");
      Intrinsics.checkNotNullParameter(sessionId, "sessionId");
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Intrinsics.checkNotNullParameter(inlineObject1, "inlineObject1");
      InlineObject1 localVariableBody = inlineObject1;
      Map localVariableQuery = new LinkedHashMap();
      Map localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Content-Type", "application/json");
      String userAgentValue = userAgent;
      String $this$telemetryPlatformsAuiSessionsSessionIdPutRequestConfig_u24lambda_u2d1 = userAgentValue;
      localVariableHeaders.put("User-Agent", $this$telemetryPlatformsAuiSessionsSessionIdPutRequestConfig_u24lambda_u2d1.toString());
      RequestMethod requestMethod = RequestMethod.PUT;
      $this$telemetryPlatformsAuiSessionsSessionIdPutRequestConfig_u24lambda_u2d1 = KotlinBruecke.StringsKt_replace$default(
         KotlinBruecke.StringsKt_replace$default("/telemetry/platforms/{aui}/sessions/{session-id}", "{aui}", String.valueOf(aui), false, 4, null),
         "{session-id}",
         String.valueOf(sessionId),
         false,
         4,
         null
      );
      return new RequestConfig<>(
         requestMethod, $this$telemetryPlatformsAuiSessionsSessionIdPutRequestConfig_u24lambda_u2d1, localVariableHeaders, localVariableQuery, localVariableBody
      );
   }

   public FieldDataApi() {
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
            "Lcom/bosch/ebike/diagnostic/communication/obc/fielddata/apiPackage/FieldDataApi$Companion;",
            "",
            "()V",
            "defaultBasePath",
            "",
            "getDefaultBasePath$annotations",
            "getDefaultBasePath",
            "()Ljava/lang/String;",
            "defaultBasePath$delegate",
            "Lkotlin/Lazy;",
            "bdp-obc-field-data-client"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final String getDefaultBasePath() {
         Lazy basePathDelegate = FieldDataApi.access$getDefaultBasePath$delegate$cp();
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
      public static final FieldDataApi.Companion$defaultBasePath$2 INSTANCE = new FieldDataApi.Companion$defaultBasePath$2();

      Companion$defaultBasePath$2() {
         super(0);
      }

      public final String invoke() {
         return System.getProperties()
            .getProperty("com.bosch.ebike.diagnostic.communication.obc.fielddata.invokerPackage.baseUrl", "https://field-data.prod.connected-biking.cloud");
      }
   }

   // $FF: synthetic class
   // REKONSTRUIERT aus Bytecode: Kotlin-WhenMappings (ResponseType)
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] mapping = new int[com.bosch.ebike.diagnostic.communication.obc.fielddata.invokerPackage.infrastructure.ResponseType.values().length];
         mapping[com.bosch.ebike.diagnostic.communication.obc.fielddata.invokerPackage.infrastructure.ResponseType.Success.ordinal()] = 1;
         mapping[com.bosch.ebike.diagnostic.communication.obc.fielddata.invokerPackage.infrastructure.ResponseType.Informational.ordinal()] = 2;
         mapping[com.bosch.ebike.diagnostic.communication.obc.fielddata.invokerPackage.infrastructure.ResponseType.Redirection.ordinal()] = 3;
         mapping[com.bosch.ebike.diagnostic.communication.obc.fielddata.invokerPackage.infrastructure.ResponseType.ClientError.ordinal()] = 4;
         mapping[com.bosch.ebike.diagnostic.communication.obc.fielddata.invokerPackage.infrastructure.ResponseType.ServerError.ordinal()] = 5;
         $EnumSwitchMapping$0 = mapping;
      }
   }
}
