package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.DatabaseObject;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Field;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.Basic;
import jakarta.persistence.Entity;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Transient;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Objects;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.Proxy;

@Entity
@Proxy(lazy = false)
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public class Product extends DatabaseObject implements HasPath, HasId, HasProductCode {
   public static final Field<Product, String> _pki = new Field<>("pki");
   static final ObjectMapper checksumCalculator = mkChecksumCalculator();
   private String filename;
   private String id;
   private long minimumRequiredSystemRelaseId;
   private String name;
   private String path;
   private String productCode;
   private String pki = "UNKNOWN";
   private String sha256;
   private long version;

   @JsonIgnore
   @Transient
   @Override
   public ObjectMapper getChecksumCalculator() {
      return checksumCalculator;
   }

   @Transient
   @JsonIgnore
   @Override
   public Path getFilePath() {
      return Paths.get(this.getPath(), this.getFilename());
   }

   public String getFilename() {
      return this.filename;
   }

   @Override
   public String getId() {
      return this.id;
   }

   public long getMinimumRequiredSystemRelaseId() {
      return this.minimumRequiredSystemRelaseId;
   }

   public String getName() {
      return this.name;
   }

   public String getPath() {
      return this.path;
   }

   @Override
   public String getProductCode() {
      return this.productCode;
   }

   @Basic
   @ColumnDefault("'UNKNOWN'")
   @Override
   public String getPki() {
      return this.pki;
   }

   public String getSha256() {
      return this.sha256;
   }

   public long getVersion() {
      return this.version;
   }

   public void setFilename(String filename) {
      this.filename = filename;
   }

   public void setId(String id) {
      this.id = id;
   }

   public void setMinimumRequiredSystemRelaseId(long minimumRequiredSystemRelaseId) {
      this.minimumRequiredSystemRelaseId = minimumRequiredSystemRelaseId;
   }

   public void setName(String name) {
      this.name = name;
   }

   public void setPath(String path) {
      this.path = path;
   }

   public void setProductCode(String productCode) {
      this.productCode = productCode;
   }

   @Override
   public void setPki(String pki) {
      this.pki = pki;
   }

   public void setSha256(String sha256) {
      this.sha256 = sha256;
   }

   public void setVersion(long version) {
      this.version = version;
   }

   @Override
   public boolean equals(Object o) {
      if (this == o) {
         return true;
      } else {
         return !(o instanceof Product product)
            ? false
            : this.getMinimumRequiredSystemRelaseId() == product.getMinimumRequiredSystemRelaseId()
               && this.getVersion() == product.getVersion()
               && Objects.equals(this.getFilename(), product.getFilename())
               && Objects.equals(this.getId(), product.getId())
               && Objects.equals(this.getName(), product.getName())
               && Objects.equals(this.getPath(), product.getPath())
               && Objects.equals(this.getProductCode(), product.getProductCode())
               && Objects.equals(this.getPki(), product.getPki())
               && Objects.equals(this.getSha256(), product.getSha256());
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(
         this.getFilename(),
         this.getId(),
         this.getMinimumRequiredSystemRelaseId(),
         this.getName(),
         this.getPath(),
         this.getProductCode(),
         this.getPki(),
         this.getSha256(),
         this.getVersion()
      );
   }

   @Override
   public String toString() {
      return "Product(filename="
         + this.filename
         + ", id="
         + this.id
         + ", minimumRequiredSystemRelaseId="
         + this.minimumRequiredSystemRelaseId
         + ", name="
         + this.name
         + ", path="
         + this.path
         + ", productCode="
         + this.productCode
         + ", pki="
         + this.pki
         + ", sha256="
         + this.sha256
         + ", version="
         + this.version
         + ")";
   }
}
