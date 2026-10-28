package com.bosch.ebike.diagnostic.base.domain.obc.service.obc.authentication;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.Constants;
import com.bosch.ebike.diagnostic.base.domain.obc.service.http.HttpHelper;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ErrorMessage;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.Interrupted;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.google.inject.Inject;
import com.google.inject.name.Named;
import com.sun.net.httpserver.Headers;
import com.sun.net.httpserver.HttpContext;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

class AuthenticationCallbackServer implements AutoCloseable {
   private static final Logger LOGGER = LoggerFactory.getLogger(AuthenticationCallbackServer.class);
   public static final String FORWARD_SLASH = "/";
   private HttpServer server;
   private final BlockingQueue<Either<ErrorResult, Pair<String, String>>> authCodeAndState = new LinkedBlockingQueue<>();
   private final Map<String, CountDownLatch> latches = new HashMap<>();
   private final ExecutorService executorService;

   @Inject
   protected AuthenticationCallbackServer(@Named("singleThreadedExecutor") ExecutorService executorService) {
      this.executorService = executorService;
   }

   protected int resetAndStart() throws IOException {
      int port = HttpHelper.getFirstFreePort(Constants.PORT_POOL);
      LOGGER.info("starting callback server");
      InetAddress localhost = InetAddress.getLoopbackAddress();
      InetSocketAddress socketAddress = new InetSocketAddress(localhost, port);
      this.server = HttpServer.create(socketAddress, 0);
      HttpContext contextFeedbackLoginSuccess = this.server.createContext("/feedback-login-success");
      contextFeedbackLoginSuccess.setHandler(this.createFeedbackHandler("login_success.html"));
      HttpContext contextFeedbackLogoutSuccess = this.server.createContext("/feedback-logout-success");
      contextFeedbackLogoutSuccess.setHandler(this.createFeedbackHandler("logout_success.html"));
      HttpContext contextFeedbackError = this.server.createContext("/feedback-error");
      contextFeedbackError.setHandler(this.createFeedbackHandler("error.html"));
      HttpContext contextLogin = this.server.createContext("/callback");
      contextLogin.setHandler(this::handleLoginCallback);
      this.latches.put("callback", new CountDownLatch(1));
      HttpContext contextLogout = this.server.createContext("/callback-logout");
      contextLogout.setHandler(this::handleLogoutCallback);
      this.latches.put("callback-logout", new CountDownLatch(1));
      this.server.setExecutor(this.executorService);
      this.server.start();
      return this.getPort();
   }

   protected int getPort() {
      return this.server == null ? 0 : this.server.getAddress().getPort();
   }

   protected HttpHandler createFeedbackHandler(String fileName) {
      CountDownLatch latch = new CountDownLatch(1);
      this.latches.put(fileName, latch);
      return exchange -> {
         try {
            LOGGER.debug("Received feedback callback, file {}", fileName);
            byte[] bytes = AuthenticationCallbackServer.class.getResourceAsStream("/login/" + fileName).readAllBytes();
            Headers h = exchange.getResponseHeaders();
            h.add("Content-Type", "text/html");

            try (OutputStream out = exchange.getResponseBody()) {
               exchange.sendResponseHeaders(200, bytes.length);
               out.write(bytes);
            }

            latch.countDown();
         } catch (Exception e) {
            LOGGER.error("Error returning login success page", e);
            StringWriter buf = new StringWriter();
            e.printStackTrace(new PrintWriter(buf));
            String stackTrace = buf.toString();
            exchange.sendResponseHeaders(500, stackTrace.length());

            try (OutputStream out = exchange.getResponseBody()) {
               out.write(stackTrace.getBytes(StandardCharsets.UTF_8));
            } catch (Exception inner) {
               LOGGER.error("Error opening response channel for error message", inner);
            }
         }
      };
   }

   protected void handleLoginCallback(HttpExchange exchange) throws IOException {
      LOGGER.debug("Received login callback");

      Map<String, String> params;
      try (OutputStream os = exchange.getResponseBody()) {
         if (exchange.getRequestURI().getQuery() == null) {
            this.handleLoginErrorAndNotifyCaller(exchange, "Callback did not contain required query parameters");
            return;
         }

         params = queryToMap(exchange.getRequestURI().getQuery());
         if (params.get("error") != null) {
            String errorMsg = "Keycloak error " + params.getOrDefault("error", "n/a") + ": " + params.getOrDefault("error_description", "n/a");
            this.handleLoginErrorAndNotifyCaller(exchange, errorMsg);
            return;
         }

         if (params.get("code") == null || params.get("state") == null) {
            this.handleLoginErrorAndNotifyCaller(exchange, "Required parameters missing, received: " + params);
            return;
         }

         String response = "You have successfully logged in. You may now close this browser window.";
         exchange.getResponseHeaders().add("Location", this.authEventToRelativeFeedbackPath(AuthenticationCallbackServer.FeedbackEvent.LOGIN_SUCCESS));
         exchange.sendResponseHeaders(303, 0L);
         os.write(response.getBytes());
      } catch (InterruptedException e) {
         LOGGER.info("Interrupted while passing result. Probably shut down from owner, so this is fine.");
         Thread.currentThread().interrupt();
         if (!this.authCodeAndState.offer(Either.left(new Interrupted("Task has been canceled from outside")))) {
            LOGGER.error("Error offering interrupted to caller");
         }

         return;
      } finally {
         this.latches.get("callback").countDown();
      }

      String var15 = params.get("code");
      String var16 = params.get("state");
      if (!this.authCodeAndState.offer(Either.right(new Pair<>(var15, var16)))) {
         LOGGER.error("Error passing result to caller!");
      }
   }

   protected String authEventToRelativeFeedbackPath(AuthenticationCallbackServer.FeedbackEvent event) {
      String path = "/";

      return switch (event) {
         case LOGIN_SUCCESS -> path + "feedback-login-success";
         case LOGOUT_SUCCESS -> path + "feedback-logout-success";
         default -> path + "feedback-error";
      };
   }

   private void handleLoginErrorAndNotifyCaller(HttpExchange exchange, String errorMessage) throws IOException, InterruptedException {
      exchange.getResponseHeaders().add("Location", this.authEventToRelativeFeedbackPath(AuthenticationCallbackServer.FeedbackEvent.LOGIN_ERROR));
      exchange.sendResponseHeaders(303, 0L);
      if (!this.authCodeAndState.offer(Either.left(new ErrorMessage(errorMessage)))) {
         LOGGER.error("Error passing result to caller!");
      }
   }

   protected void handleLogoutCallback(HttpExchange exchange) throws IOException {
      LOGGER.info("Received logout callback");
      this.latches.get("callback-logout").countDown();
      exchange.getResponseHeaders().add("Location", this.authEventToRelativeFeedbackPath(AuthenticationCallbackServer.FeedbackEvent.LOGOUT_SUCCESS));

      try (OutputStream os = exchange.getResponseBody()) {
         String response = "You have successfully logged out. You may now close this browser window.";
         exchange.sendResponseHeaders(303, 0L);
         os.write(response.getBytes());
      }
   }

   protected static Map<String, String> queryToMap(String queryString) {
      Map<String, String> result = new HashMap<>();

      for (String param : queryString.split("&")) {
         String[] pair = param.split("=");
         if (pair.length > 1) {
            result.put(pair[0], pair[1]);
         } else {
            result.put(pair[0], "");
         }
      }

      return result;
   }

   @Override
   public void close() {
      this.close(0);
   }

   private void close(int delayInSeconds) {
      if (this.server != null) {
         LOGGER.info("stopping callback server");
         this.server.stop(delayInSeconds);
         this.executorService.shutdownNow();

         try {
            if (!this.executorService.awaitTermination(5000L, TimeUnit.MILLISECONDS)) {
               LOGGER.error("Error shutting down, some tasks may still be running");
            }
         } catch (InterruptedException e) {
            LOGGER.error("Error shutting down, some tasks may still be running");
            Thread.currentThread().interrupt();
         }

         LOGGER.info("callback server stopped.");
         this.server = null;
      }
   }

   public BlockingQueue<Either<ErrorResult, Pair<String, String>>> getAuthCodeAndState() {
      return this.authCodeAndState;
   }

   public CountDownLatch getLogoutHasBeenCalled() {
      return this.latches.get("callback-logout");
   }

   public CountDownLatch getLoginFailedHasBeenFetched() {
      return this.latches.get("error.html");
   }

   public CountDownLatch getLoginSuccessHasBeenFetched() {
      return this.latches.get("login_success.html");
   }

   public CountDownLatch getLogoutSuccessHasBeenFetched() {
      return this.latches.get("logout_success.html");
   }

   enum FeedbackEvent {
      LOGIN_SUCCESS,
      LOGOUT_SUCCESS,
      LOGIN_ERROR;
   }
}
