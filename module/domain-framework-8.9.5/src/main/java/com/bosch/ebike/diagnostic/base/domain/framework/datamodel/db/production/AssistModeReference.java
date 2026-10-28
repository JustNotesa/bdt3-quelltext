package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.DatabaseObject;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.Entity;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Transient;
import java.util.Objects;
import java.util.StringJoiner;
import org.hibernate.annotations.Proxy;

@Entity
@Proxy(lazy = false)
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public class AssistModeReference extends DatabaseObject {
   static final ObjectMapper checksumCalculator = mkChecksumCalculator();
   private String id;
   private Boolean isDefault;

   @JsonIgnore
   @Transient
   @Override
   public ObjectMapper getChecksumCalculator() {
      return checksumCalculator;
   }

   public String getId() {
      return this.id;
   }

   public void setId(String id) {
      this.id = id;
   }

   public Boolean getIsDefault() {
      return this.isDefault;
   }

   public void setIsDefault(Boolean aDefault) {
      this.isDefault = aDefault;
   }

   @Override
   public boolean equals(Object o) {
      if (this == o) {
         return true;
      } else {
         return !(o instanceof AssistModeReference that) ? false : Objects.equals(this.getId(), that.getId()) && Objects.equals(this.isDefault, that.isDefault);
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.getId(), this.isDefault);
   }

   @Override
   public String toString() {
      return new StringJoiner(", ", AssistModeReference.class.getSimpleName() + "[", "]")
         .add("id='" + this.id + "'")
         .add("isDefault=" + this.isDefault)
         .toString();
   }
}
