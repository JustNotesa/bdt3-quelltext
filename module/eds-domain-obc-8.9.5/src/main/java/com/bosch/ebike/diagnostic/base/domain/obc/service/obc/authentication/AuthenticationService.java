package com.bosch.ebike.diagnostic.base.domain.obc.service.obc.authentication;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Authentication;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Authentication.LoginParameters;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Authentication.LogoutParameters;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Authentication.DataPoints.AccessToken;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Authentication.DataPoints.LoginTask;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Authentication.Errors.UrlProblem;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Authentication.Events.BrowserLoginLogoutComplete;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Authentication.Methods.Login;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Authentication.Methods.Logout;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Authentication.Methods.SetClientId;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Authentication.Methods.UpdateTokens;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Authentication.Methods.UpdateUrls;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.IsLoggedIn;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.ExternalSystemUrl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.UrlFileLookupMode;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.Urls;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.Urls.Methods.GetUrlObject;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.ExternalSystemUrlFromJson;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.Token;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.Token.InvalidTokenException;
import com.bosch.ebike.diagnostic.base.domain.framework.util.Tools;
import com.bosch.ebike.diagnostic.base.domain.obc.service.http.HttpHelper;
import com.bosch.ebike.diagnostic.common.bus.AbstractParticipant;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ErrorMessage;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.Interrupted;
import com.bosch.ebike.diagnostic.common.common.concurrent.Task;
import com.bosch.ebike.diagnostic.common.common.concurrent.TaskFactory;
import com.bosch.ebike.diagnostic.common.common.concurrent.function.ThrowingConsumer;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.domain.credentialmanager.CredentialManager;
import com.bosch.ebike.diagnostic.domain.credentialmanager.Credentials;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.io.IOException;
import java.net.URI;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.function.Predicate;
import kotlin.Pair;
import kotlin.Unit;
import okhttp3.FormBody;
import okhttp3.Headers;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.Headers.Builder;
import org.apache.http.client.utils.URIBuilder;
import org.jetbrains.annotations.NotNull;
import org.jose4j.http.SimpleGet;
import org.jose4j.http.SimpleResponse;
import org.jose4j.jwk.HttpsJwks;
import org.jose4j.keys.resolvers.HttpsJwksVerificationKeyResolver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
public class AuthenticationService extends AbstractParticipant {
   protected static final Logger LOGGER = LoggerFactory.getLogger(AuthenticationService.class);
   public static final int TOKEN_UPDATE_CYCLE_PERIOD_SECONDS = 600;
   public static final String FORWARD_SLASH = "/";
   private final HttpHelper httpHelper;
   private String authScheme = "https";
   private String authHost = "p8.authz.bosch.com";
   private String clientId = "bdp";
   private AuthenticationCallbackServer server;
   private Token refreshToken = null;
   protected Token idToken = null;
   private int port = 0;
   private final CredentialManager credentialManager;
   private final TaskFactory taskFactory;
   protected Task<Void> updateTokensTask;
   protected HttpsJwksVerificationKeyResolver jwksResolver;
   private boolean performValidation = true;

   @Inject
   public AuthenticationService(HttpHelper httpHelper, TaskFactory taskFactory, CredentialManager credentialManager) {
      super(Authentication.INSTANCE, List.of(AccessToken.INSTANCE, LoginTask.INSTANCE));
      this.taskFactory = taskFactory;
      this.httpHelper = httpHelper;
      this.credentialManager = credentialManager;
      this.updateJwksResolver();
   }

   @Override
   public void doInit() {
      this.registerMethod(Login.INSTANCE, this::loginSync);
      this.registerMethod(Logout.INSTANCE, this::logoutSync);
      this.registerMethod(UpdateTokens.INSTANCE, u -> Either.right(this.getAndStoreValidTokens()));
      this.registerMethodWrapped(SetClientId.INSTANCE, this::setClientId);
      this.registerMethod(UpdateUrls.INSTANCE, this::updateUrlsAndJwksResolver);
      this.afterInitialization(Urls.INSTANCE, () -> this.updateUrlsAndJwksResolver(UrlFileLookupMode.USE_RESOURCES_DEFINED_IN_SETTINGS));
      com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.AccessToken token = this.autoLogin();
      if (token == null) {
         LOGGER.debug("Auto-login unsuccessful or not requested.");
      }

      this.startUpdateTokensBackgroundJobIfLoggedIn();
   }

   @Override
   public void shutdown() {
      super.shutdown();
      if (this.updateTokensTask != null) {
         this.updateTokensTask.cancelNow();
         this.updateTokensTask = null;
      }
   }

   protected Either<ErrorResult, Unit> updateUrlsAndJwksResolver(UrlFileLookupMode urlFileLookupMode) {
      Either<ErrorResult, ExternalSystemUrlFromJson> urlObject = this.bus
         .rpcSync(GetUrlObject.INSTANCE, new Pair<>(ExternalSystemUrl.LOGIN, urlFileLookupMode));
      if (urlObject.isRight()) {
         this.authHost = urlObject.getRight().getHost();
         this.authScheme = urlObject.getRight().getScheme();
         this.updateJwksResolver();
         return Either.right(Unit.INSTANCE);
      } else {
         LOGGER.error("Error updating URLs for Login: {}. Will use fallbacks", urlObject.getLeft());
         return Either.left(UrlProblem.INSTANCE);
      }
   }

   protected void updateJwksResolver() {
      String certPath = this.authScheme + "://" + this.authHost + "/auth/realms/obc/protocol/openid-connect/certs";
      HttpsJwks jwksViaHttps = new HttpsJwks(certPath);
      var simpleHttpGet = new SimpleGet() {
         @Override
         public SimpleResponse get(String location) throws IOException {
            Headers requestHeaders = new Builder().add("Cache-Control", "no-cache").build();
            URI uri = URI.create(location);
            Response response = AuthenticationService.this.httpHelper.performRequest(uri, "GET", requestHeaders, null);
            String body = response.body().string();
            Map<String, List<String>> headers = response.headers().toMultimap();
            org.jose4j.http.Response simpleResponse = new org.jose4j.http.Response(response.code(), response.message(), headers, body);
            AuthenticationService.LOGGER.info("Calling JWKS endpoint at {} returned {}", location, simpleResponse);
            return simpleResponse;
         }
      };
      jwksViaHttps.setSimpleHttpGet(simpleHttpGet);
      this.jwksResolver = new HttpsJwksVerificationKeyResolver(jwksViaHttps);
   }

   protected void setAuthScheme(String authScheme) {
      this.authScheme = authScheme;
   }

   protected void setAuthHost(String authHost) {
      this.authHost = authHost;
   }

   public Unit setClientId(String clientId) {
      this.clientId = clientId;
      return Unit.INSTANCE;
   }

   protected void disableValidation() {
      this.performValidation = false;
   }

   public Either<ErrorResult, Boolean> logoutSync(LogoutParameters parameters) {
      boolean remoteLogoutSuccessful = true;
      if (Boolean.TRUE.equals(parameters.getDoLogoutInBrowser())) {
         remoteLogoutSuccessful = this.remoteLogoutViaBrowser(parameters.getBrowseTo());
         if (!remoteLogoutSuccessful) {
            LOGGER.error("Remote logout was not successful. Will perform the logout on BDP-side nonetheless.");
         }
      }

      boolean deleteTokensSuccessful = this.deleteTokens();
      if (!deleteTokensSuccessful) {
         LOGGER.error("Could not delete tokens.");
      }

      return Either.right(remoteLogoutSuccessful && deleteTokensSuccessful);
   }

   public synchronized Either<ErrorResult, com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.AccessToken> loginSync(LoginParameters parameters) {
      LOGGER.info("Login has been requested");
      Map<String, Token> cachedTokens = this.getAndStoreValidTokens();
      if (cachedTokens.get("access_token") == null) {
         LOGGER.debug("User has to login anew with the browser");
         return this.getAuthCodeFromBrowserLogin(parameters.getBrowseTo())
            .andThen(authCodeAndGeneratedProperties -> {
               String authCode = authCodeAndGeneratedProperties.get("code");
               String codeVerifier = authCodeAndGeneratedProperties.get("code_verifier");
               return this.exchangeAuthCodeForTokens(authCode, codeVerifier, this.clientId);
            })
            .andThen(
               liveTokens -> {
                  this.cacheAndStoreTokens(liveTokens, parameters.getStoreCredentials());
                  com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.AccessToken tokenFromLoginx = (com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.AccessToken)liveTokens.get(
                     "access_token"
                  );
                  if (tokenFromLoginx == null) {
                     LOGGER.error("Received null token.");
                     return Either.left(new ErrorResult());
                  } else {
                     LOGGER.debug("Successfully received tokens.");
                     return Either.right(tokenFromLoginx);
                  }
               }
            );
      } else {
         com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.AccessToken tokenFromLogin = (com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.AccessToken)cachedTokens.get(
            "access_token"
         );
         LOGGER.debug("Successfully received tokens.");
         return Either.right(tokenFromLogin);
      }
   }

   public com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.AccessToken getValidAccessToken() {
      Map<String, Token> tokens = this.getAndStoreValidTokens();
      return (com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.AccessToken)tokens.get("access_token");
   }

   protected com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.AccessToken autoLogin() {
      LOGGER.debug("Try to login automatically with stored refresh token");
      Map<String, Token> tokens = new HashMap<>();

      try {
         tokens = this.updateTokensFromStoredRefreshToken(tokens);
      } catch (IOException e) {
         LOGGER.error("Could not get new tokens using stored one, will delete stored tokens: {}", e.getMessage());
         this.deleteTokens();
      }

      this.cacheAndStoreTokens(tokens, true);
      return (com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.AccessToken)tokens.get("access_token");
   }

   protected Map<String, Token> getAndStoreValidTokens() {
      return this.getAndStoreValidTokens(Token::isNonNullNonExpired);
   }

   protected Map<String, Token> getAndStoreValidTokens(Predicate<Token> tokenExpirationValidation) {
      boolean storeCredentials = false;
      LOGGER.debug("New tokens have been requested");
      Map<String, Token> tokens = new HashMap<>();

      try {
         com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.AccessToken accessToken = this.readOwn(AccessToken.INSTANCE);
         if (tokenExpirationValidation.test(accessToken)) {
            LOGGER.debug("Will use cached access token");
            tokens.put("access_token", accessToken);
            return tokens;
         }

         if (Token.isNonNullNonExpired(this.refreshToken)) {
            LOGGER.debug("Using cached refresh token");
            tokens = this.getTokensFromRefreshTokenSync(this.refreshToken);
         } else {
            LOGGER.debug("Using refresh token from disk");
            tokens = this.updateTokensFromStoredRefreshToken(tokens);
            storeCredentials = true;
         }

         this.logWarningInCaseOfNullTokens(tokens);
         if (tokens.get("access_token") != null || tokens.get("refresh_token") != null) {
            this.cacheAndStoreTokens(tokens, storeCredentials);
         }

         com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.AccessToken tokenFromLogin = (com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.AccessToken)tokens.get(
            "access_token"
         );
         if (tokenFromLogin != null) {
            LOGGER.debug("Successfully received and updated tokens.");
         } else {
            LOGGER.debug("Received null token.");
         }
      } catch (IOException e) {
         LOGGER.error("Error getting tokens: {}", e.getMessage());
      }

      return tokens;
   }

   private void logWarningInCaseOfNullTokens(@NotNull Map<String, Token> tokens) {
      if (tokens.get("access_token") == null) {
         LOGGER.warn("Access token was null");
      }

      if (tokens.get("refresh_token") == null) {
         LOGGER.warn("Refresh token was null");
      }
   }

   private void cacheAndStoreTokens(Map<String, Token> tokens, boolean storeCredentials) {
      com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.AccessToken accessJWT = (com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.AccessToken)tokens.get(
         "access_token"
      );
      Token refreshJWT = tokens.get("refresh_token");
      Token idJWT = tokens.get("id_token");
      this.refreshToken = refreshJWT;
      this.idToken = idJWT;
      if (storeCredentials && refreshJWT != null) {
         boolean success = this.persistRefreshToken(refreshJWT);
         if (!success) {
            LOGGER.error("Error persisting token, you will have to log in again next time.");
         }
      }

      this.update(AccessToken.INSTANCE, accessJWT);
   }

   private Map<String, Token> updateTokensFromStoredRefreshToken(Map<String, Token> tokens) throws IOException {
      LOGGER.debug("Login from stored tokens");
      Token storedRefreshJWT = this.readRefreshToken();
      if (Token.isNonNullNonExpired(storedRefreshJWT)) {
         LOGGER.info("Using refresh token from disk");
         tokens = this.getTokensFromRefreshTokenSync(storedRefreshJWT);
      }

      return tokens;
   }

   private void startUpdateTokensBackgroundJobIfLoggedIn() {
      this.subscribeToDataPointAndRead(IsLoggedIn.INSTANCE, this::updateTokens);
   }

   protected void updateTokens(Boolean isLoggedIn) {
      synchronized (this) {
         if (this.updateTokensTask != null) {
            LOGGER.debug("cancelling background task for token refresh");
            this.updateTokensTask.cancelNow();
            this.updateTokensTask = null;
         }

         if (Boolean.TRUE.equals(isLoggedIn)) {
            LOGGER.debug("starting background task for token refresh");
            this.updateTokensTask = this.startUpdateTokensBackgroundJob();
         }
      }
   }

   private Task<Void> startUpdateTokensBackgroundJob() {
      return this.taskFactory
         .create()
         .background(() -> this.getAndStoreValidTokens(token -> Token.isNonNullWillBeValidForAtLeast(token, 600L)))
         .onDone(() -> LOGGER.debug("Successfully updated tokens"))
         .onCancel(() -> LOGGER.error("Task to update tokens got cancelled"))
         .onFailure(e -> LOGGER.error("Could not update cached tokens: ", e))
         .executeWithFixRate(300000L, 600000L);
   }

   private boolean remoteLogoutViaBrowser(ThrowingConsumer<URI> browseTo) {
      LOGGER.info("Opening browser for logout");

      try {
         synchronized (this) {
            if (this.server != null && this.port != 0) {
               this.server.close();
            }

            this.server = new AuthenticationCallbackServer(Executors.newSingleThreadScheduledExecutor());
            this.port = this.server.resetAndStart();
            if (this.port == 0) {
               LOGGER.error("Error starting logout callback server");
               return false;
            }
         }

         try (AuthenticationCallbackServer callbackServer = this.server) {
            boolean browserOpenedSuccessfully = this.openLogoutWebPage(browseTo);
            boolean result;
            if (!browserOpenedSuccessfully) {
               LOGGER.error("Problem starting browser for logout");
               result = false;
            } else if (!callbackServer.getLogoutHasBeenCalled().await(10L, TimeUnit.SECONDS)) {
               LOGGER.error("Timeout waiting for response");
               result = false;
            } else {
               LOGGER.info("Successfully received logout response");
               this.bus.publish(BrowserLoginLogoutComplete.INSTANCE, true);
               result = true;
            }

            boolean ignored = this.server.getLogoutSuccessHasBeenFetched().await(5000L, TimeUnit.MILLISECONDS);
            return result;
         }
      } catch (IOException e) {
         LOGGER.error("Error logging out remotely: {}", e.getMessage());
         return false;
      } catch (InterruptedException e) {
         LOGGER.error("Error logging out remotely: {}", e.getMessage());
         Thread.currentThread().interrupt();
         return false;
      }
   }

   private boolean deleteTokens() {
      LOGGER.debug("Deleting tokens");
      this.updateAccessTokenDatapoint(null);
      this.refreshToken = null;
      this.idToken = null;
      return this.credentialManager.getCredentialsByName("BoschDiagnostics/tokens") == null
         ? true
         : this.credentialManager.deleteCredentialsByName("BoschDiagnostics/tokens");
   }

   protected int getPort() {
      return this.port;
   }

   private Either<ErrorResult, Map<String, Token>> exchangeAuthCodeForTokens(@NotNull String authCode, String codeVerifier, String clientId) {
      okhttp3.FormBody.Builder builder = new okhttp3.FormBody.Builder()
         .addEncoded("grant_type", "authorization_code")
         .addEncoded("client_id", clientId)
         .addEncoded("code", authCode)
         .addEncoded("code_verifier", Objects.requireNonNullElse(codeVerifier, ""))
         .addEncoded("redirect_uri", "http://localhost:" + this.port + "/callback")
         .addEncoded("scope", "openid");
      FormBody body = builder.build();

      try {
         return Either.right(this.getTokensFromOBC(body));
      } catch (IOException e) {
         LOGGER.error(e.getMessage(), e);
         return Either.left(new ExceptionThrown(e));
      }
   }

   private Map<String, Token> getTokensFromRefreshTokenSync(Token refreshJWT) throws IOException {
      LOGGER.debug("Trying to get a token using refresh token");
      FormBody body = new okhttp3.FormBody.Builder()
         .addEncoded("grant_type", "refresh_token")
         .addEncoded("client_id", this.clientId)
         .addEncoded("refresh_token", refreshJWT.encodedForm())
         .addEncoded("scope", "openid")
         .build();
      return this.getTokensFromOBC(body);
   }

   private Either<ErrorResult, Map<String, String>> getAuthCodeFromBrowserLogin(ThrowingConsumer<URI> browseTo) {
      LOGGER.info("Getting auth code");
      synchronized (this) {
         if (this.server != null && this.port != 0) {
            this.server.close();
         }

         this.server = new AuthenticationCallbackServer(Executors.newSingleThreadScheduledExecutor());
         String errorMessageStart = "Error starting server";

         try {
            this.port = this.server.resetAndStart();
         } catch (IOException e) {
            LOGGER.error(errorMessageStart, e);
            return Either.left(new ExceptionThrown(e));
         }

         if (this.port == 0) {
            LOGGER.error(errorMessageStart);
            return Either.left(new ErrorMessage(errorMessageStart));
         }
      }

      try (AuthenticationCallbackServer callbackServer = this.server) {
         Either<ErrorResult, Map<String, String>> result = this.openLoginWebPage(browseTo).andThen(authCodeAndGeneratedProperties -> {
            try {
               Either<ErrorResult, Pair<String, String>> authCodeAndStateOrError = callbackServer.getAuthCodeAndState().take();
               return authCodeAndStateOrError.<String>andThen(authCodeAndState -> {
                  String state = authCodeAndState.getSecond();
                  if (!state.equals(authCodeAndGeneratedProperties.get("state"))) {
                     String msg = "Potential security issue: received state does not equal sent state.";
                     LOGGER.error(msg);
                     return Either.left(new ErrorMessage(msg));
                  } else {
                     LOGGER.debug("done getting auth. code");
                     return Either.right(authCodeAndState.getFirst());
                  }
               }).mapRight(authCode -> {
                  authCodeAndGeneratedProperties.put("code", authCode);
                  this.bus.publish(BrowserLoginLogoutComplete.INSTANCE, true);
                  return authCodeAndGeneratedProperties;
               });
            } catch (InterruptedException ex) {
               LOGGER.info("Interrupted while waiting for login. Probably canceled from outside.");
               Thread.currentThread().interrupt();
               return Either.left(new Interrupted("Task has been canceled from outside"));
            }
         });
         if (result.isLeft()) {
            boolean e = this.server.getLoginFailedHasBeenFetched().await(5000L, TimeUnit.MILLISECONDS);
         } else {
            boolean var12 = this.server.getLoginSuccessHasBeenFetched().await(5000L, TimeUnit.MILLISECONDS);
         }

         return result;
      } catch (InterruptedException e) {
         LOGGER.info("Interrupted while waiting for login success fetched. Probably canceled from outside.");
         Thread.currentThread().interrupt();
         return Either.left(new Interrupted("Task has been canceled from outside"));
      }
   }

   protected boolean openLogoutWebPage(ThrowingConsumer<URI> browseTo) {
      try {
         URIBuilder builder = new URIBuilder();
         builder.setScheme(this.authScheme);
         builder.setHost(this.authHost);
         builder.setPath("auth/realms/obc/protocol/openid-connect/logout");
         builder.addParameter("client_id", "bdp");
         builder.addParameter("post_logout_redirect_uri", "http://localhost:" + this.port + "/callback-logout");
         if (this.idToken != null) {
            builder.addParameter("id_token_hint", this.idToken.encodedForm());
         } else {
            LOGGER.error("No ID token available for logout");
         }

         URL url = builder.build().toURL();
         LOGGER.debug("Starting browser at {}", url);
         browseTo.accept(url.toURI());
         return true;
      } catch (Exception e) {
         LOGGER.error("Could not open browser for logout: {}", e.getMessage());
         return false;
      }
   }

   protected Either<ErrorResult, Map<String, String>> openLoginWebPage(ThrowingConsumer<URI> browseTo) {
      Map<String, String> attackProtectionFields = new HashMap<>();

      try {
         URIBuilder builder = new URIBuilder();
         builder.setScheme(this.authScheme);
         builder.setHost(this.authHost);
         builder.setPath("auth/realms/obc/protocol/openid-connect/auth");
         builder.addParameter("client_id", this.clientId);
         builder.addParameter("redirect_uri", "http://localhost:" + this.port + "/callback");
         builder.addParameter("scope", "openid");
         String state = this.generateRandomUUID();
         String nonce = this.generateRandomUUID();
         String codeVerifier = this.generateRandomUUID() + this.generateRandomUUID();
         String codeChallenge = Tools.applyHashAndEncode(codeVerifier);
         attackProtectionFields.put("state", state);
         attackProtectionFields.put("nonce", nonce);
         attackProtectionFields.put("code_verifier", codeVerifier);
         builder.addParameter("state", state);
         builder.addParameter("nonce", nonce);
         builder.addParameter("response_mode", "query");
         builder.addParameter("response_type", "code");
         builder.addParameter("code_challenge_method", "S256");
         builder.addParameter("code_challenge", codeChallenge);
         URL url = builder.build().toURL();
         LOGGER.debug("Starting browser at {}", url);
         browseTo.accept(url.toURI());
      } catch (Exception e) {
         LOGGER.error("Could not open browser for login: {}", e.getMessage());
         return Either.left(new ExceptionThrown(e));
      }

      return Either.right(attackProtectionFields);
   }

   protected void setRefreshToken(Token refreshToken) {
      this.refreshToken = refreshToken;
   }

   public void updateAccessTokenDatapoint(com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.AccessToken accessToken) {
      this.update(AccessToken.INSTANCE, accessToken);
   }

   protected boolean persistRefreshToken(Token jwt) {
      LOGGER.debug("persisting token");
      if (jwt == null) {
         return false;
      }

      Credentials credentials = new Credentials();
      credentials.setAddress("BoschDiagnostics/tokens");
      credentials.setUsername("token");
      credentials.setPassword(jwt.encodedForm().toCharArray());
      return this.credentialManager.writeCredentials(credentials);
   }

   private Token readRefreshToken() {
      LOGGER.debug("Trying to read token from disk");
      Credentials creds = this.credentialManager.getCredentialsByName("BoschDiagnostics/tokens");
      if (creds == null) {
         return null;
      }

      String encodedJWT = new String(creds.getPassword());
      Token refreshJWT = null;

      try {
         refreshJWT = new Token(encodedJWT);
      } catch (InvalidTokenException e) {
         LOGGER.error("Refresh token is invalid: {}. Will delete it.", e.getMessage());
         this.credentialManager.deleteCredentialsByName("BoschDiagnostics/tokens");
      }

      return refreshJWT;
   }

   private String generateRandomUUID() {
      return UUID.randomUUID().toString();
   }

   private Map<String, Token> getTokensFromOBC(RequestBody payload) throws IOException {
      Map<String, Token> tokens = new HashMap<>();
      tokens.put("id_token", null);
      tokens.put("access_token", null);
      tokens.put("refresh_token", null);
      URI uri = URI.create(this.authScheme + "://" + this.authHost + "/auth/realms/obc/protocol/openid-connect/token");
      String responseBody = this.performFormEncodedPostRequestGetBody(uri, payload);
      if (responseBody == null) {
         LOGGER.error("Response body from token endpoint was null.");
         return tokens;
      }

      LOGGER.debug("Response from token endpoint received.");
      ObjectMapper mapper = new ObjectMapper();
      JsonNode jsonObject = mapper.readTree(responseBody);
      JsonNode tokenJsonElement = jsonObject.get("access_token");
      JsonNode refreshTokenJsonElement = jsonObject.get("refresh_token");
      JsonNode idTokenElement = jsonObject.get("id_token");
      Token idJWT = null;
      Token refreshJWT = null;
      com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.AccessToken accessJWT = null;

      try {
         idJWT = idTokenElement != null ? new Token(idTokenElement.asText()) : null;
         refreshJWT = new Token(refreshTokenJsonElement.asText());
         String basepath = this.authScheme + "://" + this.authHost + "/";
         String issuerPath = basepath + "auth/realms/obc";
         accessJWT = new com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.AccessToken(
            tokenJsonElement.asText(), this.clientId, this.performValidation, issuerPath, this.jwksResolver
         );
         LOGGER.debug("Tokens received successfully");
      } catch (InvalidTokenException e) {
         LOGGER.error("One of the received tokens is invalid: {}", e.getMessage());
      }

      tokens.put("id_token", idJWT);
      tokens.put("access_token", accessJWT);
      tokens.put("refresh_token", refreshJWT);
      return tokens;
   }

   private String performFormEncodedPostRequestGetBody(URI uri, RequestBody payload) throws IOException {
      Headers headers = new Builder().add("Content-Type", "application/x-www-form-urlencoded").add("Cache-Control", "no-cache").build();
      Response response = this.httpHelper.performRequest(uri, "POST", headers, payload);
      if (response.code() >= 200 && response.code() <= 299) {
         return response.body().string();
      }

      LOGGER.error("Invalid response code {} received when trying to get token", response.code());
      return null;
   }
}
