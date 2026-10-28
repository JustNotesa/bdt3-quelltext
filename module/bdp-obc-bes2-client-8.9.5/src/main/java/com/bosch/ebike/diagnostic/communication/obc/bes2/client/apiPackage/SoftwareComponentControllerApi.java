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
import com.bosch.ebike.diagnostic.communication.obc.bes2.client.modelPackage.SoftwareComponentJsonApiCreateRequest;
import com.bosch.ebike.diagnostic.communication.obc.bes2.client.modelPackage.SoftwareComponentJsonApiResponse;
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

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n2\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\f2\u0006\u0010\u0007\u001a\u00020\b\u00a8\u0006\u000e",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/apiPackage/SoftwareComponentControllerApi;",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/invokerPackage/infrastructure/ApiClient;",
         "basePath",
         "",
         "(Ljava/lang/String;)V",
         "softwareComponentsPost",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/SoftwareComponentJsonApiResponse;",
         "softwareComponentJsonApiCreateRequest",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/SoftwareComponentJsonApiCreateRequest;",
         "softwareComponentsPostRequestConfig",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/invokerPackage/infrastructure/RequestConfig;",
         "softwareComponentsPostWithHttpInfo",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/invokerPackage/infrastructure/ApiInfrastructureResponse;",
         "Companion",
         "bdp-obc-bes2-client"
   }
)
public final class SoftwareComponentControllerApi extends ApiClient {
   @NotNull
   public static final SoftwareComponentControllerApi.Companion Companion = new SoftwareComponentControllerApi.Companion(null);
   @NotNull
   private static final Lazy<String> defaultBasePath$delegate = LazyKt.lazy(SoftwareComponentControllerApi.Companion$defaultBasePath$2.INSTANCE);

   public SoftwareComponentControllerApi(@NotNull String basePath) {
      super(basePath);
      Intrinsics.checkNotNullParameter(basePath, "basePath");
   }

   public SoftwareComponentControllerApi(String var1, int var2, DefaultConstructorMarker var3) {
      this(((var2 & 1) != 0 ? Companion.getDefaultBasePath() : var1));
   }

   @NotNull
   public final SoftwareComponentJsonApiResponse softwareComponentsPost(@NotNull SoftwareComponentJsonApiCreateRequest softwareComponentJsonApiCreateRequest) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(softwareComponentJsonApiCreateRequest, "softwareComponentJsonApiCreateRequest");
      ApiInfrastructureResponse localVarResponse = this.softwareComponentsPostWithHttpInfo(softwareComponentJsonApiCreateRequest);
      switch (SoftwareComponentControllerApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.bes2.client.invokerPackage.infrastructure.Success<*>"
            );
            Object var6 = ((Success)localVarResponse).getData();
            Intrinsics.checkNotNull(
               var6,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.bes2.client.modelPackage.SoftwareComponentJsonApiResponse"
            );
            return (SoftwareComponentJsonApiResponse)var6;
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
            ClientException var5;
            StringBuilder var7 = new StringBuilder().append("Client error : ").append(localVarError.getStatusCode()).append(' ');
            String var8 = localVarError.getMessage();
            if (var8 == null) {
               var8 = "";
            }

            var5 = new ClientException(var7.append(var8).toString(), localVarError.getStatusCode(), localVarResponse);
            throw var5;
         case 5:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.bes2.client.invokerPackage.infrastructure.ServerError<*>"
            );
            ServerError localVarServerError = (ServerError)localVarResponse;
            ServerException var10000;
            StringBuilder var10002 = new StringBuilder().append("Server error : ").append(localVarServerError.getStatusCode()).append(' ');
            String var10003 = localVarServerError.getMessage();
            if (var10003 == null) {
               var10003 = "";
            }

            var10000 = new ServerException(var10002.append(var10003).toString(), localVarServerError.getStatusCode(), localVarResponse);
            throw var10000;
         default:
            throw new NoWhenBranchMatchedException();
      }
   }

   @NotNull
   public final ApiInfrastructureResponse<SoftwareComponentJsonApiResponse> softwareComponentsPostWithHttpInfo(
      @NotNull SoftwareComponentJsonApiCreateRequest softwareComponentJsonApiCreateRequest
   ) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(softwareComponentJsonApiCreateRequest, "softwareComponentJsonApiCreateRequest");
      RequestConfig localVariableConfig = this.softwareComponentsPostRequestConfig(softwareComponentJsonApiCreateRequest);
      return this.executeRequest(localVariableConfig, Reflection.nullableTypeOf(SoftwareComponentJsonApiCreateRequest.class), Reflection.nullableTypeOf(SoftwareComponentJsonApiResponse.class), SoftwareComponentJsonApiResponse.class);
   }

   @NotNull
   public final RequestConfig<SoftwareComponentJsonApiCreateRequest> softwareComponentsPostRequestConfig(
      @NotNull SoftwareComponentJsonApiCreateRequest softwareComponentJsonApiCreateRequest
   ) {
      Intrinsics.checkNotNullParameter(softwareComponentJsonApiCreateRequest, "softwareComponentJsonApiCreateRequest");
      SoftwareComponentJsonApiCreateRequest localVariableBody = softwareComponentJsonApiCreateRequest;
      Map localVariableQuery = new LinkedHashMap();
      Map localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "application/vnd.api+json");
      localVariableHeaders.put("Content-Type", "application/vnd.api+json");
      RequestMethod var5 = RequestMethod.POST;
      return new RequestConfig<>(var5, "/software-components", localVariableHeaders, localVariableQuery, localVariableBody);
   }

   public SoftwareComponentControllerApi() {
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
            "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/apiPackage/SoftwareComponentControllerApi$Companion;",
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
         Lazy var1 = SoftwareComponentControllerApi.access$getDefaultBasePath$delegate$cp();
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
      public static final SoftwareComponentControllerApi.Companion$defaultBasePath$2 INSTANCE = new SoftwareComponentControllerApi.Companion$defaultBasePath$2();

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
         int[] var0 = new int[com.bosch.ebike.diagnostic.communication.obc.bes2.client.invokerPackage.infrastructure.ResponseType.values().length];
         var0[com.bosch.ebike.diagnostic.communication.obc.bes2.client.invokerPackage.infrastructure.ResponseType.Success.ordinal()] = 1;
         var0[com.bosch.ebike.diagnostic.communication.obc.bes2.client.invokerPackage.infrastructure.ResponseType.Informational.ordinal()] = 2;
         var0[com.bosch.ebike.diagnostic.communication.obc.bes2.client.invokerPackage.infrastructure.ResponseType.Redirection.ordinal()] = 3;
         var0[com.bosch.ebike.diagnostic.communication.obc.bes2.client.invokerPackage.infrastructure.ResponseType.ClientError.ordinal()] = 4;
         var0[com.bosch.ebike.diagnostic.communication.obc.bes2.client.invokerPackage.infrastructure.ResponseType.ServerError.ordinal()] = 5;
         $EnumSwitchMapping$0 = var0;
      }
   }
}
