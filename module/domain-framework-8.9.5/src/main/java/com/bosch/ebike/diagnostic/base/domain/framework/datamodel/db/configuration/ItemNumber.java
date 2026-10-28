package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.Configuration;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationKt;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.ChildObject;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Field;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.Entity;
import jakarta.persistence.Index;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import java.util.Objects;
import org.hibernate.annotations.Proxy;

@Entity
@Proxy(lazy = false)
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
@Table(name = "ItemNumber", indexes = @Index(name = "itemnumber_value_idx", columnList = "value"))
public class ItemNumber extends ChildObject {
   public static final String TABLE_NAME = "ItemNumber";
   public static final String IDX_VALUE = "itemnumber_value_idx";
   public static final Field<ItemNumber, String> _value = new Field<>("value");
   static final ObjectMapper checksumCalculator = mkChecksumCalculator();
   private String value;

   @JsonIgnore
   @Transient
   @Override
   public ObjectMapper getChecksumCalculator() {
      return checksumCalculator;
   }

   public ItemNumber() {
   }

   public ItemNumber(String value) {
      this.value = value;
   }

   public ItemNumber(ItemNumber other) {
      this.value = other.value;
   }

   public ItemNumber(long parentId, String value) {
      this.parentId = parentId;
      this.value = value;
   }

   @Transient
   @JsonIgnore
   public Configuration getParent() {
      return ConfigurationKt.GetConfiguration(this.getParentId());
   }

   public String getValue() {
      return this.value;
   }

   public void setValue(String value) {
      this.value = value;
   }

   @Override
   public boolean equals(Object o) {
      if (this == o) {
         return true;
      } else {
         return !(o instanceof ItemNumber that)
            ? false
            : Objects.equals(this.getValue(), that.getValue()) && Objects.equals(this.getParentId(), that.getParentId());
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.getValue(), this.getParentId());
   }

   @Override
   public String toString() {
      return "ItemNumber{parentId=" + this.parentId + ", dbId=" + this.dbId + ", value='" + this.value + "'}";
   }
}
