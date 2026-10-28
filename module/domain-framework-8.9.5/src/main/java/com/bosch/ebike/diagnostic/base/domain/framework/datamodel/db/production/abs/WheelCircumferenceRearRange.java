package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs;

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
public class WheelCircumferenceRearRange extends DatabaseObject {
   static final ObjectMapper checksumCalculator = mkChecksumCalculator();
   private int min;
   private int max;
   private Set<WheelCircumferenceFrontRange> wheelCircumferenceFrontRanges;

   @JsonIgnore
   @Transient
   @Override
   public ObjectMapper getChecksumCalculator() {
      return checksumCalculator;
   }

   public int getMin() {
      return this.min;
   }

   public void setMin(int min) {
      this.min = min;
   }

   public int getMax() {
      return this.max;
   }

   public void setMax(int max) {
      this.max = max;
   }

   @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER, orphanRemoval = true)
   @Fetch(FetchMode.SUBSELECT)
   public Set<WheelCircumferenceFrontRange> getWheelCircumferenceFrontRanges() {
      return this.wheelCircumferenceFrontRanges;
   }

   public void setWheelCircumferenceFrontRanges(Set<WheelCircumferenceFrontRange> wheelCircumferenceFrontRanges) {
      this.wheelCircumferenceFrontRanges = wheelCircumferenceFrontRanges;
   }

   @Override
   public boolean equals(Object o) {
      if (this == o) {
         return true;
      } else {
         return !(o instanceof WheelCircumferenceRearRange that)
            ? false
            : this.getMin() == that.getMin()
               && this.getMax() == that.getMax()
               && Objects.equals(this.getWheelCircumferenceFrontRanges(), that.getWheelCircumferenceFrontRanges());
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.getMin(), this.getMax(), this.getWheelCircumferenceFrontRanges());
   }
}
