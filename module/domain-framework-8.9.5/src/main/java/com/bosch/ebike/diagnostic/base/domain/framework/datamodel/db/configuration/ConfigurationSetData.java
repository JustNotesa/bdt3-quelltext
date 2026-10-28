package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.Brand;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.BrandKt;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationSet;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationSetKt;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.ChildObject;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.DeletionTracked;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.DeletionTracker;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Field;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Entity;
import jakarta.persistence.Index;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Objects;
import org.hibernate.annotations.Proxy;

@Entity
@Proxy(lazy = false)
@Table(
   name = "ConfigurationSet",
   indexes = {@Index(name = "configset_created_idx", columnList = "created"), @Index(name = "configset_modified_idx", columnList = "modified")}
)
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public class ConfigurationSetData extends ChildObject implements DeletionTracked<ConfigurationSetData.ConfigurationSetDeletion> {
   public static final String TABLE_NAME = "ConfigurationSet";
   public static final String IDX_CREATED = "configset_created_idx";
   public static final String IDX_MODIFIED = "configset_modified_idx";
   public static final Field<ConfigurationSetData, String> _releaseSetId = new Field<>("releaseSetId");
   public static final Field<ConfigurationSetData, String> _name = new Field<>("name");
   public static final Field<ConfigurationSetData, Long> _productionContainer = new Field<>("productionContainer");
   public static final Field<ConfigurationSetData, Boolean> _grantForProduction = new Field<>("grantForProduction");
   static final ObjectMapper checksumCalculator = mkChecksumCalculator();
   protected String releaseSetId;
   protected String name;
   private Long productionContainer;
   private Boolean grantForProduction = true;

   @JsonIgnore
   @Transient
   @Override
   public ObjectMapper getChecksumCalculator() {
      return checksumCalculator;
   }

   @Transient
   @JsonIgnore
   @Override
   public Class<ConfigurationSetData.ConfigurationSetDeletion> getTrackerClass() {
      return ConfigurationSetData.ConfigurationSetDeletion.class;
   }

   @Transient
   @JsonIgnore
   public Brand getParent() {
      return BrandKt.GetBrand(this.getParentId());
   }

   public ConfigurationSetData() {
   }

   public ConfigurationSetData(String name) {
      this.name = name;
   }

   public String getReleaseSetId() {
      return this.releaseSetId;
   }

   public void setReleaseSetId(String releaseSetId) {
      this.releaseSetId = releaseSetId;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String name) {
      this.name = name;
   }

   public Long getProductionContainer() {
      return this.productionContainer;
   }

   public void setProductionContainer(Long productionContainer) {
      this.productionContainer = productionContainer;
   }

   public Boolean getGrantForProduction() {
      return this.grantForProduction;
   }

   public void setGrantForProduction(Boolean grantForProduction) {
      this.grantForProduction = grantForProduction;
   }

   @JsonIgnore
   @Transient
   public ConfigurationSet getBase() {
      return ConfigurationSetKt.GetConfigurationSet(this.getDbId());
   }

   @Override
   public boolean equals(Object o) {
      if (this == o) {
         return true;
      } else {
         return !(o instanceof ConfigurationSetData that)
            ? false
            : Objects.equals(this.getReleaseSetId(), that.getReleaseSetId())
               && Objects.equals(this.getName(), that.getName())
               && Objects.equals(this.getProductionContainer(), that.getProductionContainer());
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.getReleaseSetId(), this.getName(), this.getProductionContainer());
   }

   @Entity
   @Proxy(lazy = false)
   @Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
   @Table(
      name = "ConfigurationSetData$ConfigurationSetDeletion",
      indexes = {@Index(name = "configsetdel_created_idx", columnList = "created"), @Index(name = "configsetdel_modified_idx", columnList = "modified")}
   )
   public static class ConfigurationSetDeletion extends DeletionTracker {
      public static final String TABLE_NAME = "ConfigurationSetData$ConfigurationSetDeletion";
      public static final String IDX_CREATED = "configsetdel_created_idx";
      public static final String IDX_MODIFIED = "configsetdel_modified_idx";
   }

   public static class PathConverter implements AttributeConverter<Path, String> {
      public String convertToDatabaseColumn(Path path) {
         return path == null ? null : path.toString();
      }

      public Path convertToEntityAttribute(String path) {
         return path == null ? null : Paths.get(path);
      }
   }
}
