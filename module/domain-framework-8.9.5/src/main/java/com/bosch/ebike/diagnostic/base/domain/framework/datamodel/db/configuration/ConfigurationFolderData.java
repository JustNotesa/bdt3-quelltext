package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationFolder;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationFolderKt;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationSet;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationSetKt;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.ChildObject;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.DeletionTracked;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.DeletionTracker;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Field;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.Entity;
import jakarta.persistence.Index;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import jakarta.persistence.UniqueConstraint;
import org.hibernate.annotations.Proxy;

@Entity
@Proxy(lazy = false)
@Table(
   name = "configurationFolder",
   uniqueConstraints = @UniqueConstraint(columnNames = {"parentId", "path"}),
   indexes = {@Index(name = "configfolder_created_idx", columnList = "created"), @Index(name = "configfolder_modified_idx", columnList = "modified")}
)
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public class ConfigurationFolderData extends ChildObject implements DeletionTracked<ConfigurationFolderData.ConfigurationFolderDeletion> {
   public static final String TABLE_NAME = "configurationFolder";
   public static final String IDX_CREATED = "configfolder_created_idx";
   public static final String IDX_MODIFIED = "configfolder_modified_idx";
   public static final Field<ConfigurationFolderData, String> _path = new Field<>("path");
   static final ObjectMapper checksumCalculator = mkChecksumCalculator();
   protected String path;

   @Transient
   @JsonIgnore
   @Override
   public Class<ConfigurationFolderData.ConfigurationFolderDeletion> getTrackerClass() {
      return ConfigurationFolderData.ConfigurationFolderDeletion.class;
   }

   @JsonIgnore
   @Transient
   @Override
   public ObjectMapper getChecksumCalculator() {
      return checksumCalculator;
   }

   public String getPath() {
      return this.path;
   }

   public void setPath(String path) {
      this.path = path;
   }

   @Transient
   @JsonIgnore
   public ConfigurationSet getParent() {
      return this.getParentId() == null ? null : ConfigurationSetKt.GetConfigurationSet(this.getParentId());
   }

   @Transient
   @JsonIgnore
   public ConfigurationFolder getBase() {
      return ConfigurationFolderKt.GetConfigurationFolder(this.getDbId());
   }

   @Override
   public String toString() {
      return "ConfigurationFolderData{parentId=" + this.parentId + ", dbId=" + this.dbId + ", path='" + this.path + "'}";
   }

   @Entity
   @Proxy(lazy = false)
   @Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
   @Table(
      name = "ConfigurationFolderData$ConfigurationFolderDeletion",
      indexes = {@Index(name = "configfolderdel_created_idx", columnList = "created"), @Index(name = "configfolderdel_modified_idx", columnList = "modified")}
   )
   public static class ConfigurationFolderDeletion extends DeletionTracker {
      public static final String TABLE_NAME = "ConfigurationFolderData$ConfigurationFolderDeletion";
      public static final String IDX_CREATED = "configfolderdel_created_idx";
      public static final String IDX_MODIFIED = "configfolderdel_modified_idx";
   }
}
