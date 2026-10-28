package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.DatabaseObject;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.HasId;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.Entity;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Transient;
import java.util.Objects;
import org.hibernate.annotations.Proxy;

@Entity
@Proxy(lazy = false)
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public class BrakeDiskFront extends DatabaseObject implements HasId {
   static final ObjectMapper checksumCalculator = mkChecksumCalculator();
   private String value;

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

   @Transient
   @JsonIgnore
   @Override
   public String getId() {
      return this.getValue();
   }

   @Override
   public boolean equals(Object o) {
      if (this == o) {
         return true;
      } else {
         return !(o instanceof BrakeDiskFront that) ? false : Objects.equals(this.getValue(), that.getValue());
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.getValue());
   }
}
