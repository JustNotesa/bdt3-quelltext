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
public class FrontBrakeDiskCaliper extends DatabaseObject {
   static final ObjectMapper checksumCalculator = mkChecksumCalculator();
   public static final String MAGURA_2_PISTON = "m2pfc";
   public static final String MAGURA_4_PISTON = "m4pfc";
   public static final String TEKTRO_2_PISTON = "tek2pfc";
   public static final String TEKTRO_4_PISTON = "tek4pfc";
   public static final String TRP_4_PISTON = "trp4pfc";
   private String value;
   private String productCode;
   private Set<BrakeDiskFront> brakeDisksFront;

   @JsonIgnore
   @Transient
   @Override
   public ObjectMapper getChecksumCalculator() {
      return checksumCalculator;
   }

   public String getValue() {
      return this.value;
   }

   public void setValue(String value) {
      this.value = value;
   }

   public String getProductCode() {
      return this.productCode;
   }

   public void setProductCode(String productCode) {
      this.productCode = productCode;
   }

   @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER, orphanRemoval = true)
   @Fetch(FetchMode.SUBSELECT)
   public Set<BrakeDiskFront> getBrakeDisksFront() {
      return this.brakeDisksFront;
   }

   public void setBrakeDisksFront(Set<BrakeDiskFront> brakeDisksFront) {
      this.brakeDisksFront = brakeDisksFront;
   }

   @Override
   public boolean equals(Object o) {
      if (this == o) {
         return true;
      } else {
         return !(o instanceof FrontBrakeDiskCaliper that)
            ? false
            : Objects.equals(this.getValue(), that.getValue())
               && Objects.equals(this.getProductCode(), that.getProductCode())
               && Objects.equals(this.getBrakeDisksFront(), that.getBrakeDisksFront());
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.getValue(), this.getProductCode(), this.getBrakeDisksFront());
   }
}
