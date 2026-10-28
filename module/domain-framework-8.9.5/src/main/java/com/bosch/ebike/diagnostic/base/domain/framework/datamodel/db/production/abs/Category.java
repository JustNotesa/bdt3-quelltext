package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs;

import com.bosch.ebike.bes3.messagebus.BikeCategoryEnumType.BikeCategoryEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.DatabaseObject;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.CascadeType;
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
public class Category extends DatabaseObject {
   static final ObjectMapper checksumCalculator = mkChecksumCalculator();
   private BikeCategoryEnum eBikeCategory;
   private Set<WheelCircumferenceRearRange> wheelCircumferenceRearRanges;

   @JsonIgnore
   @Transient
   @Override
   public ObjectMapper getChecksumCalculator() {
      return checksumCalculator;
   }

   public BikeCategoryEnum geteBikeCategory() {
      return this.eBikeCategory;
   }

   public void seteBikeCategory(BikeCategoryEnum eBikeCategory) {
      this.eBikeCategory = eBikeCategory;
   }

   @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER, orphanRemoval = true)
   @Fetch(FetchMode.SUBSELECT)
   public Set<WheelCircumferenceRearRange> getWheelCircumferenceRearRanges() {
      return this.wheelCircumferenceRearRanges;
   }

   public void setWheelCircumferenceRearRanges(Set<WheelCircumferenceRearRange> wheelCircumferenceRearRanges) {
      this.wheelCircumferenceRearRanges = wheelCircumferenceRearRanges;
   }

   @Override
   public boolean equals(Object o) {
      if (this == o) {
         return true;
      } else {
         return !(o instanceof Category category)
            ? false
            : this.geteBikeCategory() == category.geteBikeCategory()
               && Objects.equals(this.getWheelCircumferenceRearRanges(), category.getWheelCircumferenceRearRanges());
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.geteBikeCategory(), this.getWheelCircumferenceRearRanges());
   }
}
