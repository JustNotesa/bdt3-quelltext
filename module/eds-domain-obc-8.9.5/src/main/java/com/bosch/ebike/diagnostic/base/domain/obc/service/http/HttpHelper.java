package com.bosch.ebike.diagnostic.base.domain.obc.service.http;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.BdpVersion.Methods.GetCurrentBdpVersion;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Authentication.Methods.UpdateTokens;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.HttpErrors.BadStatusCode;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.HttpErrors.NoResponse;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.AccessToken;
import com.bosch.ebike.diagnostic.base.domain.obc.service.http.proxy.ProxyAuthenticatorFactory;
import com.bosch.ebike.diagnostic.common.bus.ParticipantMixin;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.concurrent.support.ThreadDispatcher;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import com.bosch.ebike.diagnostic.domain.persistence.ProxyState;
import com.bosch.ebike.diagnostic.domain.persistence.Proxy.DataPoints.State;
import com.burgstaller.okhttp.DispatchingAuthenticator;
import com.google.inject.Inject;
import com.google.inject.name.Named;
import com.vdurmont.semver4j.Semver;
import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.ServerSocket;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.InvalidParameterException;
import java.time.Duration;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import java.util.function.Function;
import java.util.function.Supplier;
import kotlin.Unit;
import okhttp3.Authenticator;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Dispatcher;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.OkHttpClient.Builder;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.Okio;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class HttpHelper {
   private static final Logger LOGGER = LoggerFactory.getLogger(HttpHelper.class);
   public static final String INVALID_MEDIATYPE_PROVIDED = "Invalid mediatype provided: ";
   public static final String INVALID_FILE_TO_UPLOAD_PROVIDED = "Invalid fileToUpload provided: ";
   public static final String OBC_TRACE_ID = "Obc-Trace-Id";
   private OkHttpClient httpClient;
   private final Settings settings;
   private final ParticipantMixin participantMixin;
   private final Consumer<Builder> httpClientConfigurationConsumer;
   private final ProxyAuthenticatorFactory proxyAuthFactory;
   @Inject
   @Named("singleThreadedExecutor")
   protected ExecutorService executorService;
   public static final Function<Response, String> RESPONSE_TO_OBC_TRACE_ID_MAPPER = response -> response.header("Obc-Trace-Id");

   @Inject
   public HttpHelper(ParticipantMixin participantMixin, Settings settings, ProxyAuthenticatorFactory proxyAuthFactory) {
      this(participantMixin, settings, HttpsConfigurationProvider::configureTlsOfHttpClient, proxyAuthFactory);
   }

   public HttpHelper(
      ParticipantMixin participantMixin, Settings settings, Consumer<Builder> httpClientConfigurationConsumer, ProxyAuthenticatorFactory proxyAuthFactory
   ) {
      this.httpClientConfigurationConsumer = httpClientConfigurationConsumer;
      this.settings = Objects.requireNonNull(settings);
      this.participantMixin = participantMixin;
      this.proxyAuthFactory = proxyAuthFactory;
      participantMixin.subscribeToDataPointAndRead(State.INSTANCE, this::onProxyChanged);
   }

   private OkHttpClient createClient(@Nullable ProxyState proxyState, List<Interceptor> customInterceptors, Duration connectTimeout, Duration readWriteTimeout) {
      Builder builder = new Builder();
      builder.followRedirects(true);
      builder.connectTimeout(connectTimeout);
      if (proxyState != null) {
         builder.proxySelector(proxyState);
         DispatchingAuthenticator authenticator = this.proxyAuthFactory.createProxyAuthenticator(proxyState);
         if (authenticator != null) {
            builder.proxyAuthenticator(authenticator);
         }
      }

      builder.readTimeout(readWriteTimeout);
      builder.writeTimeout(readWriteTimeout);
      Dispatcher dispatcher = new Dispatcher();
      dispatcher.setMaxRequestsPerHost(64);
      builder.dispatcher(dispatcher);
      this.httpClientConfigurationConsumer.accept(builder);
      builder.networkInterceptors().add(new LoggingInterceptor());
      builder.networkInterceptors().add(new UserAgentInterceptor(this.getDetermineBdpVersionSupplier()));
      builder.networkInterceptors().addAll(customInterceptors);
      builder.authenticator(this.createAuthenticator());
      // MAC-PORT TEST-STUB (nicht Bosch-Original): Im Stub-Modus laeuft die lokale
      // Keycloak-Attrappe ueber http (localhost), nicht https. OkHttp blockt sonst
      // mit "CLEARTEXT communication not enabled". Daher hier Cleartext zusaetzlich
      // erlauben - nur wenn BDT_AUTH_STUB gesetzt ist. Produktiv bleibt es bei TLS.
      if (System.getenv("BDT_AUTH_STUB") != null) {
         builder.connectionSpecs(java.util.Arrays.asList(
            okhttp3.ConnectionSpec.CLEARTEXT,
            okhttp3.ConnectionSpec.MODERN_TLS,
            okhttp3.ConnectionSpec.COMPATIBLE_TLS));
      }

      return builder.build();
   }

   private OkHttpClient createClient(@Nullable ProxyState proxyState, List<Interceptor> customInterceptors) {
      return this.createClient(proxyState, customInterceptors, this.getConnectTimeout(), this.getReadWriteTimeout());
   }

   private Supplier<String> getDetermineBdpVersionSupplier() {
      return () -> this.participantMixin == null
         ? "0.0.0"
         : this.participantMixin.getBus().rpcSync(GetCurrentBdpVersion.INSTANCE).orElse(new Semver("0.0.0")).toString();
   }

   protected okhttp3.Headers.Builder addAuthenticationIfNotNull(@NotNull okhttp3.Headers.Builder builder, @Nullable AccessToken token) {
      return token == null ? builder : this.addAuthenticationIfNotNull(builder, token.encodedForm());
   }

   private okhttp3.Headers.Builder addAuthenticationIfNotNull(@NotNull okhttp3.Headers.Builder builder, @Nullable String encodedToken) {
      return encodedToken != null ? this.addAuthentication(builder, encodedToken) : builder;
   }

   private okhttp3.Headers.Builder addAuthentication(okhttp3.Headers.Builder builder, @NotNull String encodedToken) {
      return builder.add("Authorization", "Bearer " + encodedToken);
   }

   @NotNull
   private Authenticator createAuthenticator() {
      return (route, response) -> {
         AccessToken token = this.participantMixin
            .getBus()
            .read(com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Authentication.DataPoints.AccessToken.INSTANCE);
         if (token != null && token.hasExpired()) {
            LOGGER.debug("Token expired, refreshing...");
            this.participantMixin.getBus().rpcSync(UpdateTokens.INSTANCE, Unit.INSTANCE);
            token = this.participantMixin
               .getBus()
               .read(com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Authentication.DataPoints.AccessToken.INSTANCE);
         }

         return token != null && token.encodedForm() != null
            ? response.request().newBuilder().headers(this.addAuthentication(new okhttp3.Headers.Builder(), token.encodedForm()).build()).build()
            : response.request();
      };
   }

   private Duration getConnectTimeout() {
      return Duration.ofSeconds(this.settings.get(Setting.TimeoutHttpHelperSeconds));
   }

   private Duration getReadWriteTimeout() {
      return Duration.ofSeconds(this.settings.get(Setting.TimeoutHttpHelperSeconds));
   }

   public Response performRequest(URI uri, String method, @Nullable AccessToken tokenOrNull, RequestBody body) throws IOException {
      return this.performRequest(uri, method, this.addAuthenticationIfNotNull(new okhttp3.Headers.Builder(), tokenOrNull).build(), body);
   }

   public Response performRequest(URI uri, String method, Headers headers, RequestBody body) throws IOException {
      LOGGER.debug("Performing {} request to {}", method, uri);
      Request request = this.createRequest(uri, method, headers, body);
      return this.httpClient.newCall(request).execute();
   }

   public Response performRequestWithGivenTimeout(URI uri, String method, Headers headers, RequestBody body, Duration connectAndReadWriteTimeout) throws IOException {
      LOGGER.debug("Performing {} request to {} with given timeout {}", method, uri, connectAndReadWriteTimeout);
      OkHttpClient client = this.createClient(
         this.participantMixin.getBus().read(State.INSTANCE), List.of(), connectAndReadWriteTimeout, connectAndReadWriteTimeout
      );
      Request request = this.createRequest(uri, method, headers, body);
      return client.newCall(request).execute();
   }

   public void performRequestAsync(final URI uri, final String method, Headers headers, RequestBody body, final Consumer<Response> onDone) throws MalformedURLException {
      LOGGER.debug("Performing async {} request to {}", method, uri);
      Request request = this.createRequest(uri, method, headers, body);
      var callback = new Callback() {
         @Override
         public void onFailure(@NotNull Call call, @NotNull IOException e) {
            HttpHelper.LOGGER.error("General error occurred when doing {} request to {}: {}", method, uri, e.getMessage(), e);
            onDone.accept(null);
         }

         @Override
         public void onResponse(@NotNull Call call, @NotNull Response response) throws IOException {
            HttpHelper.LOGGER.debug("Received response for {} request to {}", method, uri);
            onDone.accept(response);
         }
      };
      this.httpClient.newCall(request).enqueue(callback);
   }

   protected Request createRequest(URI uri, String method, Headers headers, RequestBody body) throws MalformedURLException {
      okhttp3.Request.Builder builder = new okhttp3.Request.Builder().url(uri.toURL());
      if (headers != null) {
         builder = builder.headers(headers);
      }

      return "get".equalsIgnoreCase(method) ? builder.get().build() : builder.method(method, body).build();
   }

   protected OkHttpClient getHttpClient() {
      return this.httpClient;
   }

   public void downloadFileAsync(
      URI uri, long expectedSize, Path outputFilePath, @Nullable AccessToken token, Consumer<Boolean> onCompletion, DoubleConsumer onProgress
   ) {
      this.downloadFileAsync(uri, expectedSize, outputFilePath, () -> onCompletion.accept(true), e -> onCompletion.accept(false), onProgress, token);
   }

   public Call downloadFileAsync(
      URI uri,
      final long expectedSize,
      Path outputFilePath,
      Runnable onCompletion,
      Consumer<ErrorResult> onError,
      DoubleConsumer onProgress,
      @Nullable AccessToken token
   ) {
      try {
         Request request = this.createDownloadRequest(uri, this.addAuthenticationIfNotNull(new okhttp3.Headers.Builder(), token).build());
         final ProgressListenerImpl downloadProgressListener = new ProgressListenerImpl("Download", onProgress);
         var onProgress2 = new Consumer<Long>() {
            long expectedSizeMut = expectedSize;

            public void accept(Long total) {
               downloadProgressListener.onNewBytesTransferred(total, this.expectedSizeMut);
            }
         };
         ThreadDispatcher<Long> dispatcher = new ThreadDispatcher<>(this.executorService::execute, onProgress2);
         Callback downloadCallback = this.createDownloadCallback(uri, outputFilePath, onCompletion, onError, onProgress2.expectedSizeMut, dispatcher);
         List<Interceptor> interceptor;
         if (expectedSize <= 0L) {
            interceptor = List.of(chain -> {
               Response originalResponse = chain.proceed(chain.request());
               ResponseBody body = originalResponse.body();
               if (body != null) {
                  long contentLength = body.contentLength();
                  if (contentLength > 0L) {
                     onProgress2.expectedSizeMut = contentLength;
                  }
               }

               return originalResponse;
            });
         } else {
            interceptor = List.of();
         }

         OkHttpClient client = this.createClient(this.participantMixin.getBus().read(State.INSTANCE), interceptor);
         Call call = client.newCall(request);
         call.enqueue(downloadCallback);
         return call;
      } catch (MalformedURLException e) {
         LOGGER.error("Error downloading file {}: {}", uri, e.getMessage(), e);
         this.handleDone(null, e, uri, outputFilePath, onCompletion, onError);
         return null;
      }
   }

   @NotNull
   private Callback createDownloadCallback(
      final URI uri,
      final Path outputFilePath,
      final Runnable onCompletion,
      final Consumer<ErrorResult> onError,
      final long expectedSize,
      final ThreadDispatcher<Long> dispatcher
   ) {
      return new Callback() {
         long totalCount = 0L;

         @Override
         public void onFailure(@NotNull Call call, @NotNull IOException e) {
            HttpHelper.LOGGER.error("General error occurred when downloading {}: {}", uri, e.getMessage(), e);
            HttpHelper.this.handleDone(null, e, uri, outputFilePath, onCompletion, onError);
         }

         @Override
         public void onResponse(@NotNull Call call, @NotNull Response response) {
            HttpHelper.LOGGER.debug("Received response for download of {}", uri);
            Throwable err = null;
            long bufferSize = HttpHelper.getBufferSize(expectedSize);

            try (
               ResponseBody body = response.body();
               BufferedSink sink = Okio.buffer(Okio.sink(outputFilePath));
               BufferedSource source = body != null ? body.source() : null;
            ) {
               boolean done;
               if (source != null) {
                  do {
                     long readCount = source.read(sink.getBuffer(), bufferSize);
                     this.totalCount += readCount;
                     done = readCount == -1L;
                     dispatcher.callOnThread(this.totalCount);
                  } while (!done);
               }
            } catch (IOException e) {
               err = e;
            }

            HttpHelper.this.handleDone(response, err, uri, outputFilePath, onCompletion, onError);
         }
      };
   }

   private static long getBufferSize(long expectedSize) {
      return expectedSize <= 0L ? 2097152L : Math.max(2097152L, expectedSize / 1000L);
   }

   private Request createDownloadRequest(URI uriFileToDownload, Headers headers) throws MalformedURLException {
      return this.createRequest(uriFileToDownload, "GET", headers, null);
   }

   public SubscribableProgress uploadFileAsync(String uploadUrl, File fileToUpload, String mediaTypeString) {
      MediaType mediaType = MediaType.parse(mediaTypeString);
      if (mediaType == null) {
         throw new InvalidParameterException("Invalid mediatype provided: " + mediaTypeString);
      } else if (fileToUpload != null && fileToUpload.exists()) {
         SubscribableProgress subscribableProgress = new SubscribableProgress();
         RequestProgress requestProgress = new RequestProgress(subscribableProgress, uploadUrl);
         RequestBody requestBody = RequestBody.create(fileToUpload, mediaType);
         ProgressRequestBody progressRequestBody = new ProgressRequestBody(requestBody, requestProgress);
         Request request = new okhttp3.Request.Builder().url(uploadUrl).put(progressRequestBody).build();
         OkHttpClient client = this.createClient(this.participantMixin.getBus().read(State.INSTANCE), List.of());
         Call uploadFileAsyncCall = client.newCall(request);
         requestProgress.setUploadFileAsyncCall(uploadFileAsyncCall);
         uploadFileAsyncCall.enqueue(requestProgress);
         return subscribableProgress;
      } else {
         throw new InvalidParameterException("Invalid fileToUpload provided: " + (fileToUpload == null ? "null" : fileToUpload.getAbsolutePath()));
      }
   }

   private void handleDone(Response response, Throwable err, URI uriFileToDownload, Path outputFilePath, Runnable onCompletion, Consumer<ErrorResult> onError) {
      if (err != null) {
         LOGGER.error("General error occurred when trying to download file {}", outputFilePath);
         this.removeFile(outputFilePath);
         onError.accept(new ExceptionThrown(err));
      } else if (response == null) {
         LOGGER.error("General error occurred when trying to download file {}", outputFilePath);
         this.removeFile(outputFilePath);
         onError.accept(NoResponse.INSTANCE);
      } else {
         int statusCode = response.code();
         if (statusCode < 300 && statusCode >= 200) {
            LOGGER.info("Successfully downloaded file {}", uriFileToDownload);
            onCompletion.run();
         } else {
            LOGGER.error("Error downloading file {}: received unexpected response status code {}", uriFileToDownload, statusCode);
            this.removeFile(outputFilePath);
            onError.accept(new BadStatusCode(statusCode));
         }
      }
   }

   private void removeFile(Path outputFilePath) {
      try {
         Files.deleteIfExists(outputFilePath);
      } catch (IOException e) {
         LOGGER.error("Could not delete possibly corrupt file {}: {}", outputFilePath, e.getMessage());
      }
   }

   public void onProxyChanged(@Nullable ProxyState newValue) {
      LOGGER.debug("Recreating client with new proxy setting \"{}\"", newValue);
      this.httpClient = this.createClient(newValue, List.of());
   }

   public static int getFirstFreePort(List<Integer> portPool) {
      for (int port : portPool) {
         try (ServerSocket sock = new ServerSocket(port)) {
            LOGGER.debug("Found free port {}.", port);
            return sock.getLocalPort();
         } catch (IOException | IllegalArgumentException e) {
            LOGGER.debug("Port {} already has been assigned or is invalid, will try to choose another one: {}", port, e.getMessage());
         }
      }

      LOGGER.error("No port is free, will use 0 instead.");
      return 0;
   }
}
