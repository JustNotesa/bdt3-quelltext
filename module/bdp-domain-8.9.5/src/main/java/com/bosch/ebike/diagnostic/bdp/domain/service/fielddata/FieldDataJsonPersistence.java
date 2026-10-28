package com.bosch.ebike.diagnostic.bdp.domain.service.fielddata;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FieldDataJsonPersistence {
   private static final Logger LOGGER = LoggerFactory.getLogger(FieldDataJsonPersistence.class);

   private boolean isReadable(File file) {
      return file.exists() && file.isFile() && file.canRead() && file.getUsableSpace() > 0L;
   }

   public <TYPE> void writeJson(Path filePath, TYPE object) {
      ObjectMapper mapper = new ObjectMapper();

      try {
         mapper.writerWithDefaultPrettyPrinter().writeValue(filePath.toFile(), object);
      } catch (IOException e) {
         LOGGER.error("something went wrong on writing json-file", e);
      }
   }

   protected <TYPE> TYPE readJson(Path filePath, Class<TYPE> type) {
      if (!this.isReadable(filePath.toFile())) {
         return null;
      }

      ObjectMapper mapper = new ObjectMapper();

      try {
         return mapper.readValue(filePath.toFile(), type);
      } catch (IOException e) {
         LOGGER.info(e.getMessage());
         return null;
      }
   }
}
