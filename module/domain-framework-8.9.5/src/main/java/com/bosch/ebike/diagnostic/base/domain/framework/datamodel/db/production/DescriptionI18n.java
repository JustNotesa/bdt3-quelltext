package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.DatabaseObject;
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
public class DescriptionI18n extends DatabaseObject {
   static final ObjectMapper checksumCalculator = mkChecksumCalculator();
   private String de;
   private String en;

   @JsonIgnore
   @Transient
   @Override
   public ObjectMapper getChecksumCalculator() {
      return checksumCalculator;
   }

   public String getDe() {
      return this.de;
   }

   public String getEn() {
      return this.en;
   }

   public void setDe(String de) {
      this.de = de;
   }

   public void setEn(String en) {
      this.en = en;
   }

   @Override
   public boolean equals(Object o) {
      if (this == o) {
         return true;
      } else {
         return !(o instanceof DescriptionI18n that) ? false : Objects.equals(this.getDe(), that.getDe()) && Objects.equals(this.getEn(), that.getEn());
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.getDe(), this.getEn());
   }

   @Override
   public String toString() {
      return "DescriptionI18n(de=" + this.de + ", en=" + this.en + ")";
   }
}
