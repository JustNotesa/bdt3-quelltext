package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.DatabaseObject;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.Entity;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Transient;
import org.hibernate.annotations.Proxy;

@Entity
@Proxy(lazy = false)
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public class FrontBrakeHoseLengthMasterCylinderControlUnit extends DatabaseObject {
   static final ObjectMapper checksumCalculator = mkChecksumCalculator();
   private int min;
   private int max;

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
}
