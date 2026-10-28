package com.bosch.ebike.diagnostic.base.domain.framework.util;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class JsonUtils {
   protected static final Logger LOGGER = LoggerFactory.getLogger(FileTools.class);

   private JsonUtils() {
   }

   private static ObjectMapper getObjectMapper() {
      return new ObjectMapper().enable(MapperFeature.ACCEPT_CASE_INSENSITIVE_ENUMS).disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
   }

   public static <T> T jsonResourceToObject(@NotNull String resourceName, @NotNull Class<T> type) throws IOException {
      InputStream stream = FileTools.class.getResourceAsStream(resourceName);
      if (stream == null) {
         throw new IOException("Could not open json resource: " + resourceName);
      }

      InputStreamReader reader = new InputStreamReader(stream, StandardCharsets.UTF_8);
      return getObjectMapper().readValue(reader, type);
   }

   public static <T> T jsonFileToObject(Path jsonFile, Class<T> type) throws IOException {
      InputStream stream = Files.newInputStream(jsonFile);
      InputStreamReader reader = new InputStreamReader(stream, StandardCharsets.UTF_8);
      return getObjectMapper().readValue(reader, type);
   }

   public static <T> T jsonStringToObject(String jsonString, Class<T> type) throws IOException {
      InputStream stream = new ByteArrayInputStream(jsonString.getBytes());
      InputStreamReader reader = new InputStreamReader(stream, StandardCharsets.UTF_8);
      return getObjectMapper().readValue(reader, type);
   }
}
