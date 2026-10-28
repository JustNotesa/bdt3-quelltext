package com.bosch.ebike.diagnostic.service.bes3.container.util;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationData;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.sql.Timestamp;
import java.time.Instant;
import org.apache.commons.codec.digest.DigestUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ConfigurationDataExportContainer {
   private static final Logger LOGGER = LoggerFactory.getLogger(ConfigurationDataExportContainer.class);
   private int schemaVersion;
   private long checksum;
   protected String configuration;

   public String getConfiguration() {
      return this.configuration;
   }

   public int getSchemaVersion() {
      return this.schemaVersion;
   }

   public long getChecksum() {
      return this.checksum;
   }

   @JsonIgnore
   public ConfigurationData getUpdatedConfigurationData() {
      ConfigurationData data = this.configurationDataFromJson(this.configuration);
      if (data != null) {
         data.setDbChecksum(data.generateChecksum());
         data.setModified(Timestamp.from(Instant.now()));
      }

      return data;
   }

   @JsonIgnore
   private long calculateChecksum(String value) {
      byte[] sha256 = DigestUtils.sha256(value.getBytes());
      ByteBuffer buffer = ByteBuffer.wrap(sha256);
      return buffer.rewind().getLong();
   }

   @JsonIgnore
   private ConfigurationData configurationDataFromJson(String json) {
      try {
         return new ObjectMapper()
            .enable(MapperFeature.ACCEPT_CASE_INSENSITIVE_ENUMS)
            .disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)
            .reader()
            .readValue(json, ConfigurationData.class);
      } catch (IOException | IllegalArgumentException e) {
         LOGGER.error("Error parsing exported configuration data.", e);
         return null;
      }
   }

   @JsonIgnore
   public boolean isManipulated() {
      return this.checksum != this.calculateChecksum(this.configuration);
   }

   public static class Builder {
      private final ConfigurationData configurationData;

      public Builder(ConfigurationData data) {
         this.configurationData = data;
      }

      public ConfigurationDataExportContainer build() throws JsonProcessingException {
         ConfigurationDataExportContainer container = new ConfigurationDataExportContainer();
         container.schemaVersion = 30;
         container.configuration = this.jsonStringFromConfigurationData(this.configurationData);
         container.checksum = container.calculateChecksum(container.configuration);
         return container;
      }

      private String jsonStringFromConfigurationData(ConfigurationData data) throws JsonProcessingException {
         return new ObjectMapper().writer().writeValueAsString(data);
      }
   }
}
