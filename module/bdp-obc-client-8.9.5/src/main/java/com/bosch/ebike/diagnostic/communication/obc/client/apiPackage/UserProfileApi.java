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
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.ProfileResponse;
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
   d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0006\u0010\u0005\u001a\u00020\u0006J\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bJ\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000b\u00a8\u0006\r",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/apiPackage/UserProfileApi;",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/invokerPackage/infrastructure/ApiClient;",
         "basePath",
         "",
         "(Ljava/lang/String;)V",
         "userProfileGet",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/ProfileResponse;",
         "userProfileGetRequestConfig",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/invokerPackage/infrastructure/RequestConfig;",
         "",
         "userProfileGetWithHttpInfo",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/invokerPackage/infrastructure/ApiInfrastructureResponse;",
         "Companion",
         "bdp-obc-client"
   }
)
public final class UserProfileApi extends ApiClient {
   @NotNull
   public static final UserProfileApi.Companion Companion = new UserProfileApi.Companion(null);
   @NotNull
   private static final Lazy<String> defaultBasePath$delegate = LazyKt.lazy(UserProfileApi.Companion$defaultBasePath$2.INSTANCE);

   public UserProfileApi(@NotNull String basePath) {
      super(basePath);
      Intrinsics.checkNotNullParameter(basePath, "basePath");
   }

   public UserProfileApi(String basePath, int mask, DefaultConstructorMarker marker) {
      this(
         (String)((mask & 1) != 0 ? Companion.getDefaultBasePath() : basePath)
      );
   }

   @NotNull
   public final ProfileResponse userProfileGet() throws UnsupportedOperationException, ClientException, ServerException {
      ApiInfrastructureResponse localVarResponse = this.userProfileGetWithHttpInfo();
      switch (UserProfileApi.WhenMappings.$EnumSwitchMapping$0[localVarResponse.getResponseType().ordinal()]) {
         case 1:
            Intrinsics.checkNotNull(
               localVarResponse,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.infrastructure.Success<*>"
            );
            Object successData = ((Success)localVarResponse).getData();
            Intrinsics.checkNotNull(
               successData, "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.ProfileResponse"
            );
            return (ProfileResponse)successData;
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
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.infrastructure.ServerError<*>"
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
   public final ApiInfrastructureResponse<ProfileResponse> userProfileGetWithHttpInfo() throws UnsupportedOperationException, ClientException, ServerException {
      RequestConfig localVariableConfig = this.userProfileGetRequestConfig();
      return this.<Unit, ProfileResponse>executeRequest(
         localVariableConfig, Reflection.nullableTypeOf(Unit.class), Reflection.nullableTypeOf(ProfileResponse.class), ProfileResponse.class
      );
   }

   @NotNull
   public final RequestConfig<Unit> userProfileGetRequestConfig() {
      Void localVariableBody = null;
      Map localVariableQuery = new LinkedHashMap();
      Map localVariableHeaders = new LinkedHashMap();
      localVariableHeaders.put("Accept", "application/vnd.api+json;charset=UTF-8");
      RequestMethod requestMethod = RequestMethod.GET;
      return new RequestConfig<>(requestMethod, "/user/profile", localVariableHeaders, localVariableQuery, localVariableBody);
   }

   public UserProfileApi() {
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
            "Lcom/bosch/ebike/diagnostic/communication/obc/client/apiPackage/UserProfileApi$Companion;",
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
         Lazy basePathDelegate = UserProfileApi.access$getDefaultBasePath$delegate$cp();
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
      public static final UserProfileApi.Companion$defaultBasePath$2 INSTANCE = new UserProfileApi.Companion$defaultBasePath$2();

      Companion$defaultBasePath$2() {
         super(0);
      }

      public final String invoke() {
         return System.getProperties()
            .getProperty("com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.baseUrl", "https://api.connected-biking.cloud/bdp");
      }
   }

   // Nachbildung der synthetischen Kotlin-Klasse UserProfileApi$WhenMappings (when ueber ResponseType).
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] mapping = new int[ResponseType.values().length];
         mapping[ResponseType.Success.ordinal()] = 1;
         mapping[ResponseType.Informational.ordinal()] = 2;
         mapping[ResponseType.Redirection.ordinal()] = 3;
         mapping[ResponseType.ClientError.ordinal()] = 4;
         mapping[ResponseType.ServerError.ordinal()] = 5;
         $EnumSwitchMapping$0 = mapping;
      }

      private WhenMappings() {
      }
   }
}
