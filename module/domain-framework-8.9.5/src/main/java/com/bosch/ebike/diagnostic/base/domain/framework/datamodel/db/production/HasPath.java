package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production;

import com.fasterxml.jackson.annotation.JsonIgnore;
import java.nio.file.Path;
import java.util.Set;

public interface HasPath extends HasFiles {
   String COLUMN_DEFAULT_PKI = "'UNKNOWN'";
   String DEFAULT_PKI_VALUE = "UNKNOWN";

   static String getResourceIdFromPath(Path p) {
      return p.getFileName().toString();
   }

   @JsonIgnore
   default String getResourceId() {
      return getResourceIdFromPath(this.getFilePath());
   }

   Path getFilePath();

   @JsonIgnore
   @Override
   default Set<Path> getFilePaths() {
      return Set.of(this.getFilePath());
   }

   String getPki();

   void setPki(String var1);
}
