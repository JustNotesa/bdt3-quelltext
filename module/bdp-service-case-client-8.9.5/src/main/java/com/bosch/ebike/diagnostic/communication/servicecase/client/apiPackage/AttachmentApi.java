package com.bosch.ebike.diagnostic.communication.servicecase.client.apiPackage;

import com.bosch.ebike.diagnostic.communication.servicecase.client.invokerPackage.infrastructure.ApiClient;
import com.bosch.ebike.diagnostic.communication.servicecase.client.invokerPackage.infrastructure.ApiInfrastructureResponse;
import com.bosch.ebike.diagnostic.communication.servicecase.client.invokerPackage.infrastructure.ClientError;
import com.bosch.ebike.diagnostic.communication.servicecase.client.invokerPackage.infrastructure.ClientException;
import com.bosch.ebike.diagnostic.communication.servicecase.client.invokerPackage.infrastructure.Informational;
import com.bosch.ebike.diagnostic.communication.servicecase.client.invokerPackage.infrastructure.Redirection;
import com.bosch.ebike.diagnostic.communication.servicecase.client.invokerPackage.infrastructure.RequestConfig;
import com.bosch.ebike.diagnostic.communication.servicecase.client.invokerPackage.infrastructure.RequestMethod;
import com.bosch.ebike.diagnostic.communication.servicecase.client.invokerPackage.infrastructure.ResponseExtensionsKt;
import com.bosch.ebike.diagnostic.communication.servicecase.client.invokerPackage.infrastructure.Serializer;
import com.bosch.ebike.diagnostic.communication.servicecase.client.invokerPackage.infrastructure.ServerError;
import com.bosch.ebike.diagnostic.communication.servicecase.client.invokerPackage.infrastructure.ServerException;
import com.bosch.ebike.diagnostic.communication.servicecase.client.invokerPackage.infrastructure.Success;
import com.bosch.ebike.diagnostic.communication.servicecase.client.modelPackage.AttachmentDTO;
import com.bosch.ebike.diagnostic.communication.servicecase.client.modelPackage.AttachmentResponse;
import com.squareup.moshi._MoshiKotlinExtensionsKt;
import java.io.File;
import java.nio.file.Files;
import java.util.LinkedHashMap;
import java.util.List;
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
import kotlin.reflect.KTypeProjection;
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
   d1 = "\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J1\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u00a2\u0006\u0002\u0010\rJ7\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00060\u000f2\u0006\u0010\b\u001a\u00020\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u00a2\u0006\u0002\u0010\u0010J9\u0010\u0011\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\u00122\u0006\u0010\b\u001a\u00020\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u00a2\u0006\u0002\u0010\u0013J\u0016\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0003J\u001c\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u000f2\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0003J\u001e\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00122\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0003\u00a8\u0006\u001a",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/servicecase/client/apiPackage/AttachmentApi;",
         "Lcom/bosch/ebike/diagnostic/communication/servicecase/client/invokerPackage/infrastructure/ApiClient;",
         "basePath",
         "",
         "(Ljava/lang/String;)V",
         "addAttachment",
         "",
         "Lcom/bosch/ebike/diagnostic/communication/servicecase/client/modelPackage/AttachmentResponse;",
         "userAgent",
         "body",
         "Lcom/bosch/ebike/diagnostic/communication/servicecase/client/modelPackage/AttachmentDTO;",
         "allOrNone",
         "",
         "(Ljava/lang/String;Ljava/util/List;Ljava/lang/Boolean;)Ljava/util/List;",
         "addAttachmentRequestConfig",
         "Lcom/bosch/ebike/diagnostic/communication/servicecase/client/invokerPackage/infrastructure/RequestConfig;",
         "(Ljava/lang/String;Ljava/util/List;Ljava/lang/Boolean;)Lcom/bosch/ebike/diagnostic/communication/servicecase/client/invokerPackage/infrastructure/RequestConfig;",
         "addAttachmentWithHttpInfo",
         "Lcom/bosch/ebike/diagnostic/communication/servicecase/client/invokerPackage/infrastructure/ApiInfrastructureResponse;",
         "(Ljava/lang/String;Ljava/util/List;Ljava/lang/Boolean;)Lcom/bosch/ebike/diagnostic/communication/servicecase/client/invokerPackage/infrastructure/ApiInfrastructureResponse;",
         "getAttachmentById",
         "id",
         "getAttachmentByIdRequestConfig",
         "",
         "getAttachmentByIdWithHttpInfo",
         "Companion",
         "bdp-service-case-client"
   }
)
public final class AttachmentApi extends ApiClient {
   @NotNull
   public static final AttachmentApi.Companion Companion = new AttachmentApi.Companion(null);
   @NotNull
   private static final Lazy<String> defaultBasePath$delegate = LazyKt.lazy(AttachmentApi.Companion$defaultBasePath$2.INSTANCE);

   public AttachmentApi(@NotNull String basePath) {
      super(basePath);
      Intrinsics.checkNotNullParameter(basePath, "basePath");
   }

   public AttachmentApi(String basePath, int mask, DefaultConstructorMarker marker) {
      this(((mask & 1) != 0 ? Companion.getDefaultBasePath() : basePath));
   }

   @NotNull
   public final List<AttachmentResponse> addAttachment(@NotNull String userAgent, @NotNull List<AttachmentDTO> body, @Nullable Boolean allOrNone) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Intrinsics.checkNotNullParameter(body, "body");
      ApiInfrastructureResponse localVarResponse = this.addAttachmentWithHttpInfo(userAgent, body, allOrNone);
      switch (AttachmentApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.servicecase.client.invokerPackage.infrastructure.Success<*>"
            );
            Object successData = ((Success)localVarResponse).getData();
            Intrinsics.checkNotNull(
               successData,
               "null cannot be cast to non-null type kotlin.collections.List<com.bosch.ebike.diagnostic.communication.servicecase.client.modelPackage.AttachmentResponse>"
            );
            return (List<AttachmentResponse>)successData;
         case 2:
            throw new UnsupportedOperationException("Client does not support Informational responses.");
         case 3:
            throw new UnsupportedOperationException("Client does not support Redirection responses.");
         case 4:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.servicecase.client.invokerPackage.infrastructure.ClientError<*>"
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
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.servicecase.client.invokerPackage.infrastructure.ServerError<*>"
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
   public final ApiInfrastructureResponse<List<AttachmentResponse>> addAttachmentWithHttpInfo(
      @NotNull String userAgent, @NotNull List<AttachmentDTO> body, @Nullable Boolean allOrNone
   ) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Intrinsics.checkNotNullParameter(body, "body");
      RequestConfig localVariableConfig = this.addAttachmentRequestConfig(userAgent, body, allOrNone);
      return this.executeRequest(localVariableConfig, Reflection.nullableTypeOf(List.class, KTypeProjection.Companion.invariant(Reflection.typeOf(AttachmentDTO.class))), Reflection.nullableTypeOf(List.class, KTypeProjection.Companion.invariant(Reflection.typeOf(AttachmentResponse.class))), List.class);
   }

   @NotNull
   public final RequestConfig<List<AttachmentDTO>> addAttachmentRequestConfig(
      @NotNull String userAgent, @NotNull List<AttachmentDTO> body, @Nullable Boolean allOrNone
   ) {
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Intrinsics.checkNotNullParameter(body, "body");
      List localVariableBody = body;
      Map localVariableHeaders = new LinkedHashMap();
      Map $this$addAttachmentRequestConfig_u24lambda_u2d0 = localVariableHeaders;
      if (allOrNone != null) {
         $this$addAttachmentRequestConfig_u24lambda_u2d0.put("allOrNone", CollectionsKt.listOf(allOrNone.toString()));
      }

      Map localVariableQuery = localVariableHeaders;
      localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "application/json");
      localVariableHeaders.put("Content-Type", "application/json");
      String userAgentValue = userAgent;
      String $this$addAttachmentRequestConfig_u24lambda_u2d1 = userAgentValue;
      localVariableHeaders.put("User-Agent", $this$addAttachmentRequestConfig_u24lambda_u2d1.toString());
      RequestMethod requestMethod = RequestMethod.POST;
      return new RequestConfig<>(requestMethod, "/", localVariableHeaders, localVariableQuery, localVariableBody);
   }

   @NotNull
   public final AttachmentResponse getAttachmentById(@NotNull String id, @NotNull String userAgent) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      ApiInfrastructureResponse localVarResponse = this.getAttachmentByIdWithHttpInfo(id, userAgent);
      switch (AttachmentApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.servicecase.client.invokerPackage.infrastructure.Success<*>"
            );
            Object successData = ((Success)localVarResponse).getData();
            Intrinsics.checkNotNull(
               successData, "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.servicecase.client.modelPackage.AttachmentResponse"
            );
            return (AttachmentResponse)successData;
         case 2:
            throw new UnsupportedOperationException("Client does not support Informational responses.");
         case 3:
            throw new UnsupportedOperationException("Client does not support Redirection responses.");
         case 4:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.servicecase.client.invokerPackage.infrastructure.ClientError<*>"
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
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.servicecase.client.invokerPackage.infrastructure.ServerError<*>"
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
   public final ApiInfrastructureResponse<AttachmentResponse> getAttachmentByIdWithHttpInfo(@NotNull String id, @NotNull String userAgent) throws UnsupportedOperationException, ClientException, ServerException {
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      RequestConfig localVariableConfig = this.getAttachmentByIdRequestConfig(id, userAgent);
      return this.executeRequest(localVariableConfig, Reflection.nullableTypeOf(Unit.class), Reflection.nullableTypeOf(AttachmentResponse.class), AttachmentResponse.class);
   }

   @NotNull
   public final RequestConfig<Unit> getAttachmentByIdRequestConfig(@NotNull String id, @NotNull String userAgent) {
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Void localVariableBody = null;
      Map localVariableQuery = new LinkedHashMap();
      Map localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "application/json");
      String userAgentValue = userAgent;
      String $this$getAttachmentByIdRequestConfig_u24lambda_u2d2 = userAgentValue;
      localVariableHeaders.put("User-Agent", $this$getAttachmentByIdRequestConfig_u24lambda_u2d2.toString());
      RequestMethod requestMethod = RequestMethod.GET;
      $this$getAttachmentByIdRequestConfig_u24lambda_u2d2 = KotlinBruecke.StringsKt_replace$default("/{id}", "{id}", String.valueOf(id), false, 4, null);
      return new RequestConfig<>(requestMethod, $this$getAttachmentByIdRequestConfig_u24lambda_u2d2, localVariableHeaders, localVariableQuery, localVariableBody);
   }

   public AttachmentApi() {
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
            "Lcom/bosch/ebike/diagnostic/communication/servicecase/client/apiPackage/AttachmentApi$Companion;",
            "",
            "()V",
            "defaultBasePath",
            "",
            "getDefaultBasePath$annotations",
            "getDefaultBasePath",
            "()Ljava/lang/String;",
            "defaultBasePath$delegate",
            "Lkotlin/Lazy;",
            "bdp-service-case-client"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final String getDefaultBasePath() {
         Lazy basePathDelegate = AttachmentApi.access$getDefaultBasePath$delegate$cp();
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
      public static final AttachmentApi.Companion$defaultBasePath$2 INSTANCE = new AttachmentApi.Companion$defaultBasePath$2();

      Companion$defaultBasePath$2() {
         super(0);
      }

      public final String invoke() {
         return System.getProperties()
            .getProperty(
               "com.bosch.ebike.diagnostic.communication.servicecase.client.invokerPackage.baseUrl",
               "https://p9p3lf0b0l.execute-api.eu-central-1.amazonaws.com/dev/attachments"
            );
      }
   }

   // $FF: synthetic class
   // REKONSTRUIERT aus Bytecode: Kotlin-WhenMappings (ResponseType)
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] mapping = new int[com.bosch.ebike.diagnostic.communication.servicecase.client.invokerPackage.infrastructure.ResponseType.values().length];
         mapping[com.bosch.ebike.diagnostic.communication.servicecase.client.invokerPackage.infrastructure.ResponseType.Success.ordinal()] = 1;
         mapping[com.bosch.ebike.diagnostic.communication.servicecase.client.invokerPackage.infrastructure.ResponseType.Informational.ordinal()] = 2;
         mapping[com.bosch.ebike.diagnostic.communication.servicecase.client.invokerPackage.infrastructure.ResponseType.Redirection.ordinal()] = 3;
         mapping[com.bosch.ebike.diagnostic.communication.servicecase.client.invokerPackage.infrastructure.ResponseType.ClientError.ordinal()] = 4;
         mapping[com.bosch.ebike.diagnostic.communication.servicecase.client.invokerPackage.infrastructure.ResponseType.ServerError.ordinal()] = 5;
         $EnumSwitchMapping$0 = mapping;
      }
   }
}
