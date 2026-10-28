package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.DatabaseObject;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Field;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.production.CompatibilityHashKey;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.production.CompatibilityKey;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Transient;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import org.hibernate.annotations.Proxy;

@Entity
@Proxy(lazy = false)
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public class ProductionContainerData extends DatabaseObject implements HasFiles {
   public static final String TABLE_NAME = "productioncontainerdata";
   public static final Field<ProductionContainerData, Long> _containerBrandId = new Field<>("containerBrandId");
   public static final Field<ProductionContainerData, Long> _releaseSetId = new Field<>("releaseSetId");
   static final ObjectMapper checksumCalculator = mkChecksumCalculator();
   private Applications applications;
   private String containerBrandId;
   private String containerBrandName;
   private String containerExportedAt;
   private String fileType;
   private String fileTypeVersion;
   private String minimumAndroidBikeAppVersion;
   private String minimumBdpVersion;
   private String minimumIosBikeAppVersion;
   private String releaseSetCreatedAt;
   private List<Object> releaseSetExceptions;
   private String releaseSetId;
   private String releaseSetName;
   private Software software;
   private Long fileId;
   private Long absConfigId;

   @JsonIgnore
   @Transient
   @Override
   public ObjectMapper getChecksumCalculator() {
      return checksumCalculator;
   }

   @Transient
   @JsonIgnore
   @Override
   public Set<Path> getFilePaths() {
      HashSet<Path> result = new HashSet<>();
      result.addAll(this.getApplications().getFilePaths());
      result.addAll(this.getSoftware().getFilePaths());
      return result;
   }

   @Embedded
   public Applications getApplications() {
      return this.applications;
   }

   public String getContainerBrandId() {
      return this.containerBrandId;
   }

   public String getContainerBrandName() {
      return this.containerBrandName;
   }

   public String getContainerExportedAt() {
      return this.containerExportedAt;
   }

   public String getFileType() {
      return this.fileType;
   }

   public String getFileTypeVersion() {
      return this.fileTypeVersion;
   }

   public String getMinimumAndroidBikeAppVersion() {
      return this.minimumAndroidBikeAppVersion;
   }

   public String getMinimumBdpVersion() {
      return this.minimumBdpVersion;
   }

   public String getMinimumIosBikeAppVersion() {
      return this.minimumIosBikeAppVersion;
   }

   public String getReleaseSetCreatedAt() {
      return this.releaseSetCreatedAt;
   }

   @Transient
   public List<Object> getReleaseSetExceptions() {
      return this.releaseSetExceptions;
   }

   public String getReleaseSetId() {
      return this.releaseSetId;
   }

   public String getReleaseSetName() {
      return this.releaseSetName;
   }

   @Embedded
   public Software getSoftware() {
      return this.software;
   }

   @JsonIgnore
   public Long getFileId() {
      return this.fileId;
   }

   @JsonIgnore
   public Long getAbsConfigId() {
      return this.absConfigId;
   }

   public void setApplications(Applications applications) {
      this.applications = applications;
   }

   public void setContainerBrandId(String containerBrandId) {
      this.containerBrandId = containerBrandId;
   }

   public void setContainerBrandName(String containerBrandName) {
      this.containerBrandName = containerBrandName;
   }

   public void setContainerExportedAt(String containerExportedAt) {
      this.containerExportedAt = containerExportedAt;
   }

   public void setFileType(String fileType) {
      this.fileType = fileType;
   }

   public void setFileTypeVersion(String fileTypeVersion) {
      this.fileTypeVersion = fileTypeVersion;
   }

   public void setMinimumAndroidBikeAppVersion(String minimumAndroidBikeAppVersion) {
      this.minimumAndroidBikeAppVersion = minimumAndroidBikeAppVersion;
   }

   public void setMinimumBdpVersion(String minimumBdpVersion) {
      this.minimumBdpVersion = minimumBdpVersion;
   }

   public void setMinimumIosBikeAppVersion(String minimumIosBikeAppVersion) {
      this.minimumIosBikeAppVersion = minimumIosBikeAppVersion;
   }

   public void setReleaseSetCreatedAt(String releaseSetCreatedAt) {
      this.releaseSetCreatedAt = releaseSetCreatedAt;
   }

   public void setReleaseSetExceptions(List<Object> releaseSetExceptions) {
      this.releaseSetExceptions = releaseSetExceptions;
   }

   public void setReleaseSetId(String releaseSetId) {
      this.releaseSetId = releaseSetId;
   }

   public void setReleaseSetName(String releaseSetName) {
      this.releaseSetName = releaseSetName;
   }

   public void setSoftware(Software software) {
      this.software = software;
   }

   public void setFileId(Long fileId) {
      this.fileId = fileId;
   }

   public void setAbsConfigId(Long id) {
      this.absConfigId = id;
   }

   public Optional<Compatibility> getMatchingCompatibility(CompatibilityKey config) {
      CompatibilityHashKey hashKey = new CompatibilityHashKey(
         config.getBikeCategory(), config.getProductApplicationId(), config.getGearshiftTypeId(), config.getRegioSpeedId()
      );
      return Optional.ofNullable(this.getApplications().getCompatibilityMap().get(hashKey));
   }

   @Override
   public boolean equals(Object o) {
      if (this == o) {
         return true;
      } else {
         return !(o instanceof ProductionContainerData that)
            ? false
            : Objects.equals(this.getApplications(), that.getApplications())
               && Objects.equals(this.getContainerBrandId(), that.getContainerBrandId())
               && Objects.equals(this.getContainerBrandName(), that.getContainerBrandName())
               && Objects.equals(this.getContainerExportedAt(), that.getContainerExportedAt())
               && Objects.equals(this.getFileType(), that.getFileType())
               && Objects.equals(this.getFileTypeVersion(), that.getFileTypeVersion())
               && Objects.equals(this.getMinimumAndroidBikeAppVersion(), that.getMinimumAndroidBikeAppVersion())
               && Objects.equals(this.getMinimumBdpVersion(), that.getMinimumBdpVersion())
               && Objects.equals(this.getMinimumIosBikeAppVersion(), that.getMinimumIosBikeAppVersion())
               && Objects.equals(this.getReleaseSetCreatedAt(), that.getReleaseSetCreatedAt())
               && Objects.equals(this.getReleaseSetExceptions(), that.getReleaseSetExceptions())
               && Objects.equals(this.getReleaseSetId(), that.getReleaseSetId())
               && Objects.equals(this.getReleaseSetName(), that.getReleaseSetName())
               && Objects.equals(this.getSoftware(), that.getSoftware())
               && Objects.equals(this.getFileId(), that.getFileId())
               && Objects.equals(this.getAbsConfigId(), that.getAbsConfigId());
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(
         this.getApplications(),
         this.getContainerBrandId(),
         this.getContainerBrandName(),
         this.getContainerExportedAt(),
         this.getFileType(),
         this.getFileTypeVersion(),
         this.getMinimumAndroidBikeAppVersion(),
         this.getMinimumBdpVersion(),
         this.getMinimumIosBikeAppVersion(),
         this.getReleaseSetCreatedAt(),
         this.getReleaseSetExceptions(),
         this.getReleaseSetId(),
         this.getReleaseSetName(),
         this.getSoftware(),
         this.getFileId(),
         this.getAbsConfigId()
      );
   }

   @Override
   public String toString() {
      return "ProductionContainerData(applications="
         + this.applications
         + ", containerBrandId="
         + this.containerBrandId
         + ", containerBrandName="
         + this.containerBrandName
         + ", containerExportedAt="
         + this.containerExportedAt
         + ", fileType="
         + this.fileType
         + ", fileTypeVersion="
         + this.fileTypeVersion
         + ", minimumAndroidBikeAppVersion="
         + this.minimumAndroidBikeAppVersion
         + ", minimumBdpVersion="
         + this.minimumBdpVersion
         + ", minimumIosBikeAppVersion="
         + this.minimumIosBikeAppVersion
         + ", releaseSetCreatedAt="
         + this.releaseSetCreatedAt
         + ", releaseSetExceptions="
         + this.releaseSetExceptions
         + ", releaseSetId="
         + this.releaseSetId
         + ", releaseSetName="
         + this.releaseSetName
         + ", software="
         + this.software
         + ")";
   }

   @JsonIgnore
   @Transient
   protected static ObjectMapper mkChecksumCalculator() {
      ObjectMapper mapper = DatabaseObject.mkChecksumCalculator();
      mapper.addMixIn(ProductionContainerData.class, ProductionContainerData.IgnoreReleaseSetExceptions.class);
      return mapper;
   }

   private interface IgnoreReleaseSetExceptions {
      @JsonIgnore
      List<Object> getReleaseSetExceptions();
   }
}
