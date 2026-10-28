package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.DatabaseObject;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Field;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Transient;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Objects;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.Proxy;

@Entity
@Proxy(lazy = false)
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public class AssistMode extends DatabaseObject implements HasPath, HasProductCode {
   public static final Field<AssistMode, String> _pki = new Field<>("pki");
   static final ObjectMapper checksumCalculator = mkChecksumCalculator();
   private DescriptionI18n descriptionI18n;
   private String filename;
   private String id;
   private long minimumRequiredSystemRelaseId;
   private long modeRange;
   private long modeStrength;
   private NameI18n nameI18n;
   private String path;
   private String productCode;
   private String pki = "UNKNOWN";
   private String sha256;
   private String shortName;
   private long version;

   @JsonIgnore
   @Transient
   @Override
   public ObjectMapper getChecksumCalculator() {
      return checksumCalculator;
   }

   @JsonIgnore
   @Transient
   @Override
   public Path getFilePath() {
      return Paths.get(this.getPath(), this.getFilename());
   }

   @OneToOne(cascade = CascadeType.ALL)
   public DescriptionI18n getDescriptionI18n() {
      return this.descriptionI18n;
   }

   public String getFilename() {
      return this.filename;
   }

   public String getId() {
      return this.id;
   }

   public long getMinimumRequiredSystemRelaseId() {
      return this.minimumRequiredSystemRelaseId;
   }

   public long getModeRange() {
      return this.modeRange;
   }

   public long getModeStrength() {
      return this.modeStrength;
   }

   @OneToOne(cascade = CascadeType.ALL)
   public NameI18n getNameI18n() {
      return this.nameI18n;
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

   public String getShortName() {
      return this.shortName;
   }

   public long getVersion() {
      return this.version;
   }

   public void setDescriptionI18n(DescriptionI18n descriptionI18n) {
      this.descriptionI18n = descriptionI18n;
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

   public void setModeRange(long modeRange) {
      this.modeRange = modeRange;
   }

   public void setModeStrength(long modeStrength) {
      this.modeStrength = modeStrength;
   }

   public void setNameI18n(NameI18n nameI18n) {
      this.nameI18n = nameI18n;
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

   public void setShortName(String shortName) {
      this.shortName = shortName;
   }

   public void setVersion(long version) {
      this.version = version;
   }

   @Override
   public boolean equals(Object o) {
      if (this == o) {
         return true;
      } else {
         return !(o instanceof AssistMode that)
            ? false
            : this.getMinimumRequiredSystemRelaseId() == that.getMinimumRequiredSystemRelaseId()
               && this.getModeRange() == that.getModeRange()
               && this.getModeStrength() == that.getModeStrength()
               && this.getVersion() == that.getVersion()
               && Objects.equals(this.getDescriptionI18n(), that.getDescriptionI18n())
               && Objects.equals(this.getFilename(), that.getFilename())
               && Objects.equals(this.getId(), that.getId())
               && Objects.equals(this.getNameI18n(), that.getNameI18n())
               && Objects.equals(this.getPath(), that.getPath())
               && Objects.equals(this.getProductCode(), that.getProductCode())
               && Objects.equals(this.getPki(), that.getPki())
               && Objects.equals(this.getSha256(), that.getSha256())
               && Objects.equals(this.getShortName(), that.getShortName());
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(
         this.getDescriptionI18n(),
         this.getFilename(),
         this.getId(),
         this.getMinimumRequiredSystemRelaseId(),
         this.getModeRange(),
         this.getModeStrength(),
         this.getNameI18n(),
         this.getPath(),
         this.getProductCode(),
         this.getPki(),
         this.getSha256(),
         this.getShortName(),
         this.getVersion()
      );
   }

   @Override
   public String toString() {
      return "AssistMode(descriptionI18n="
         + this.descriptionI18n
         + ", filename="
         + this.filename
         + ", id="
         + this.id
         + ", minimumRequiredSystemRelaseId="
         + this.minimumRequiredSystemRelaseId
         + ", modeRange="
         + this.modeRange
         + ", modeStrength="
         + this.modeStrength
         + ", nameI18n="
         + this.nameI18n
         + ", path="
         + this.path
         + ", productCode="
         + this.productCode
         + ", pki="
         + this.pki
         + ", sha256="
         + this.sha256
         + ", shortName="
         + this.shortName
         + ", version="
         + this.version
         + ")";
   }
}
