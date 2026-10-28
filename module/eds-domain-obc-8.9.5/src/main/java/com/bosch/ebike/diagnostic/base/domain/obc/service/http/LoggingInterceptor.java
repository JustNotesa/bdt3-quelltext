package com.bosch.ebike.diagnostic.base.domain.obc.service.http;

import com.fasterxml.jackson.core.JacksonException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.Interceptor.Chain;
import okio.Buffer;
import okio.BufferedSource;
import okio.GzipSource;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LoggingInterceptor implements Interceptor {
   private static final Logger LOGGER = LoggerFactory.getLogger(LoggingInterceptor.class);
   public static final String CONTENT_ENCODING = "Content-Encoding";
   public static final String CONTENT_TYPE = "Content-Type";

   @NotNull
   @Override
   public Response intercept(@NotNull Chain chain) throws IOException {
      Request request = chain.request();
      this.logRequest(request);
      long t1 = System.currentTimeMillis();
      Response response = chain.proceed(request);
      this.logResponse(t1, response);
      return response;
   }

   private void logResponse(long t1, Response response) throws IOException {
      long t2 = System.currentTimeMillis();
      LOGGER.info(
         "Received '{}' response from '{}' in '{}' ms with {} '{}'",
         response.code(),
         response.request().url(),
         t2 - t1,
         "Obc-Trace-Id",
         HttpHelper.RESPONSE_TO_OBC_TRACE_ID_MAPPER.apply(response)
      );
      LOGGER.trace("Received headers: '{}'", this.formatHeaderLogging(response.headers()));
      if (response.body() != null) {
         boolean isJson = this.checkResponseBodyIsJson(response);
         if (isJson) {
            boolean isGzipped = this.checkRequestBodyIsGzipped(response);
            String bodyAsString;
            if (isGzipped) {
               bodyAsString = this.unpackGzipJson(response);
            } else {
               bodyAsString = this.getResponseBodyAsString(response);
            }

            boolean logAsError = 400 <= response.code();
            this.logJsonBody(bodyAsString, false, logAsError);
         } else {
            LOGGER.trace("Response body: no json content. Will not be logged.");
         }
      }
   }

   private void logRequest(Request request) throws IOException {
      LOGGER.info("Sending '{}' request to '{}'", request.method(), request.url());
      LOGGER.trace("Request headers: '{}'", this.formatHeaderLogging(request.headers()));
      if (request.body() != null) {
         boolean isJson = this.checkRequestBodyIsJson(request);
         if (isJson) {
            String bodyAsString = this.getRequestBodyAsString(request);
            this.logJsonBody(bodyAsString, true, false);
         } else {
            LOGGER.trace("Request body: no json content. Will not be logged.");
         }
      }
   }

   @NotNull
   private String getRequestBodyAsString(Request request) throws IOException {
      MediaType contentType = request.body().contentType();
      Charset charset;
      if (contentType != null) {
         charset = contentType.charset(StandardCharsets.UTF_8);
      } else {
         charset = StandardCharsets.UTF_8;
      }

      Buffer sink = new Buffer();
      request.body().writeTo(sink);
      return sink.readString(charset);
   }

   @NotNull
   private String getResponseBodyAsString(Response response) throws IOException {
      MediaType contentType = response.body().contentType();
      Charset charset;
      if (contentType != null) {
         charset = contentType.charset(StandardCharsets.UTF_8);
      } else {
         charset = StandardCharsets.UTF_8;
      }

      BufferedSource responseBodySource = response.body().source();
      responseBodySource.request(Long.MAX_VALUE);
      return responseBodySource.getBuffer().clone().readString(charset);
   }

   private void logJsonBody(String encodedBody, boolean isRequest, boolean logAsError) {
      String logStart = isRequest ? "Request" : "Response";

      try {
         ObjectMapper objectMapper = new ObjectMapper();
         JsonNode jsonObject = objectMapper.readValue(encodedBody, JsonNode.class);
         String bodyForLog = jsonObject.toString();
         if (logAsError) {
            LOGGER.error("{} body: {}", logStart, bodyForLog);
         } else {
            LOGGER.trace("{} body: {}", logStart, bodyForLog);
         }
      } catch (JacksonException e) {
         LOGGER.warn("{} contains invalid body: {}", logStart, e.getMessage());
      }
   }

   private String formatHeaderLogging(Headers headers) {
      return headers.toString().replace("\n", ", ");
   }

   private boolean checkRequestBodyIsJson(Request request) {
      boolean isJson = false;
      if (request.body().contentType() != null) {
         isJson = request.body().contentType().subtype().toLowerCase().contains("json");
      } else if (request.headers().get("Content-Encoding") != null) {
         isJson = request.headers().get("Content-Encoding").toLowerCase().contains("json");
      } else if (request.headers().get("Content-Type") != null) {
         MediaType contentType = MediaType.parse(request.headers().get("Content-Type"));
         isJson = contentType.subtype().toLowerCase().contains("json");
      }

      return isJson;
   }

   private boolean checkResponseBodyIsJson(Response response) {
      boolean isJson = false;
      if (response.body().contentType() != null) {
         isJson = response.body().contentType().subtype().toLowerCase().contains("json");
      } else if (response.headers().get("Content-Encoding") != null) {
         isJson = response.headers().get("Content-Encoding").toLowerCase().contains("json");
      } else if (response.headers().get("Content-Type") != null) {
         MediaType contentType = MediaType.parse(response.headers().get("Content-Type"));
         isJson = contentType.subtype().toLowerCase().contains("json");
      }

      return isJson;
   }

   private boolean checkRequestBodyIsGzipped(Response response) {
      if (response.headers().names().contains("Content-Encoding")) {
         String encoding = response.header("Content-Encoding");
         return "gzip".equalsIgnoreCase(encoding);
      } else {
         return false;
      }
   }

   private String unpackGzipJson(Response response) throws IOException {
      BufferedSource source = response.body().source();
      source.request(Long.MAX_VALUE);
      Buffer sourceBuffer = source.buffer().clone();
      GzipSource gzipSource = new GzipSource(sourceBuffer);

      try (Buffer buffer = new Buffer()) {
         buffer.writeAll(gzipSource);
         return buffer.readString(StandardCharsets.UTF_8);
      }
   }
}
