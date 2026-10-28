package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production;

import com.bosch.ebike.bes3.messagebus.BikeCategoryEnumType.BikeCategoryEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.DatabaseObject;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.CascadeType;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Transient;
import java.util.Objects;
import java.util.Set;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import org.hibernate.annotations.Proxy;

@Entity
@Proxy(lazy = false)
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public class Compatibility extends DatabaseObject {
   static final ObjectMapper checksumCalculator = mkChecksumCalculator();
   private Set<AssistModeReference> assistModes;
   private BikeCategoryEnum category;
   private Set<String> gearIds;
   private String productId;
   private String speedRegionId;

   @JsonIgnore
   @Transient
   @Override
   public ObjectMapper getChecksumCalculator() {
      return checksumCalculator;
   }

   @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER, orphanRemoval = true)
   @Fetch(FetchMode.SUBSELECT)
   public Set<AssistModeReference> getAssistModes() {
      return this.assistModes;
   }

   public BikeCategoryEnum getCategory() {
      return this.category;
   }

   @ElementCollection
   public Set<String> getGearIds() {
      return this.gearIds;
   }

   public String getProductId() {
      return this.productId;
   }

   public String getSpeedRegionId() {
      return this.speedRegionId;
   }

   public void setAssistModes(Set<AssistModeReference> assistModes) {
      this.assistModes = assistModes;
   }

   public void setCategory(BikeCategoryEnum category) {
      this.category = category;
   }

   public void setGearIds(Set<String> gearIds) {
      this.gearIds = gearIds;
   }

   public void setProductId(String productId) {
      this.productId = productId;
   }

   public void setSpeedRegionId(String speedRegionId) {
      this.speedRegionId = speedRegionId;
   }

   @Override
   public boolean equals(Object o) {
      if (this == o) {
         return true;
      } else {
         return !(o instanceof Compatibility that)
            ? false
            : Objects.equals(this.getAssistModes(), that.getAssistModes())
               && this.getCategory() == that.getCategory()
               && Objects.equals(this.getGearIds(), that.getGearIds())
               && Objects.equals(this.getProductId(), that.getProductId())
               && Objects.equals(this.getSpeedRegionId(), that.getSpeedRegionId());
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.getAssistModes(), this.getCategory(), this.getGearIds(), this.getProductId(), this.getSpeedRegionId());
   }

   @Override
   public String toString() {
      return "Compatibility(assistModes="
         + this.assistModes
         + ", category="
         + this.category
         + ", gearIds="
         + this.gearIds
         + ", productId="
         + this.productId
         + ", speedRegionId="
         + this.speedRegionId
         + ")";
   }
}
