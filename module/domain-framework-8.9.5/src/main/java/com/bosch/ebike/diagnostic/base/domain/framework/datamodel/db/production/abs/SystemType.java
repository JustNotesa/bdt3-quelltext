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
public class SystemType extends DatabaseObject {
   static final ObjectMapper checksumCalculator = mkChecksumCalculator();
   private String value;
   private Set<FrontBrakeDiskCaliper> frontBrakeDiskCalipers;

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

   @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER, orphanRemoval = true)
   @Fetch(FetchMode.SUBSELECT)
   public Set<FrontBrakeDiskCaliper> getFrontBrakeDiskCalipers() {
      return this.frontBrakeDiskCalipers;
   }

   public void setFrontBrakeDiskCalipers(Set<FrontBrakeDiskCaliper> frontBrakeDiskCalipers) {
      this.frontBrakeDiskCalipers = frontBrakeDiskCalipers;
   }

   @Override
   public boolean equals(Object o) {
      if (this == o) {
         return true;
      } else {
         return !(o instanceof SystemType that)
            ? false
            : Objects.equals(this.getValue(), that.getValue()) && Objects.equals(this.getFrontBrakeDiskCalipers(), that.getFrontBrakeDiskCalipers());
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.getValue(), this.getFrontBrakeDiskCalipers());
   }
}
