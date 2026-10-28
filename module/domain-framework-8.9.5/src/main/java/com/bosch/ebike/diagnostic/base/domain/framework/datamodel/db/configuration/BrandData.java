package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.Brand;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.BrandKt;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationDb;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.DatabaseObject;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.DeletionTracked;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.DeletionTracker;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Field;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.Basic;
import jakarta.persistence.Entity;
import jakarta.persistence.Index;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import java.util.Objects;
import java.util.StringJoiner;
import org.hibernate.annotations.NaturalId;
import org.hibernate.annotations.Proxy;

@Entity
@Proxy(lazy = false)
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
@Table(name = "Brand", indexes = {@Index(name = "brand_created_idx", columnList = "created"), @Index(name = "brand_modified_idx", columnList = "modified")})
public class BrandData extends DatabaseObject implements DeletionTracked<BrandData.BrandDeletion> {
   public static final String TABLE_NAME = "Brand";
   public static final String IDX_CREATED = "brand_created_idx";
   public static final String IDX_MODIFIED = "brand_modified_idx";
   public static final Field<BrandData, String> _brandId = new Field<>("brandId");
   public static final Field<BrandData, String> _name = new Field<>("name");
   static final ObjectMapper checksumCalculator = mkChecksumCalculator();
   private String brandId;
   private String name;

   @JsonIgnore
   @Transient
   @Override
   public ObjectMapper getChecksumCalculator() {
      return checksumCalculator;
   }

   @Transient
   @JsonIgnore
   @Override
   public Class<BrandData.BrandDeletion> getTrackerClass() {
      return BrandData.BrandDeletion.class;
   }

   public BrandData() {
   }

   public BrandData(String name) {
      this.name = name;
   }

   @Transient
   @JsonIgnore
   public ConfigurationDb getParent() {
      return ConfigurationDb.INSTANCE;
   }

   @NaturalId(mutable = true)
   public String getBrandId() {
      return this.brandId;
   }

   public void setBrandId(String brandId) {
      this.brandId = brandId;
   }

   @Basic
   public String getName() {
      return this.name;
   }

   public void setName(String name) {
      this.name = name;
   }

   @Transient
   @JsonIgnore
   public Brand getBase() {
      return BrandKt.GetBrand(this.getDbId());
   }

   @Override
   public boolean equals(Object o) {
      if (this == o) {
         return true;
      } else {
         return !(o instanceof BrandData brandData)
            ? false
            : Objects.equals(this.getBrandId(), brandData.getBrandId()) && Objects.equals(this.getName(), brandData.getName());
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.getBrandId(), this.getName());
   }

   @Override
   public String toString() {
      return new StringJoiner(", ", BrandData.class.getSimpleName() + "[", "]")
         .add("brandId='" + this.brandId + "'")
         .add("name='" + this.name + "'")
         .toString();
   }

   @Entity
   @Proxy(lazy = false)
   @Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
   @Table(
      name = "BrandData$BrandDeletion",
      indexes = {@Index(name = "branddel_created_idx", columnList = "created"), @Index(name = "branddel_modified_idx", columnList = "modified")}
   )
   public static class BrandDeletion extends DeletionTracker {
      public static final String TABLE_NAME = "BrandData$BrandDeletion";
      public static final String IDX_CREATED = "branddel_created_idx";
      public static final String IDX_MODIFIED = "branddel_modified_idx";
   }
}
