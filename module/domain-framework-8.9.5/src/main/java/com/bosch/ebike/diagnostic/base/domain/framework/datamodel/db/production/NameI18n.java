package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.DatabaseObject;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Field;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.Entity;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Transient;
import java.lang.reflect.InvocationTargetException;
import java.util.Objects;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.reflect.MethodUtils;
import org.hibernate.annotations.Proxy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Entity
@Proxy(lazy = false)
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public class NameI18n extends DatabaseObject {
   private static final Logger LOGGER = LoggerFactory.getLogger(NameI18n.class);
   public static final Field<NameI18n, String> _de = new Field<>("de");
   public static final Field<NameI18n, String> _en = new Field<>("en");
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

   @Transient
   public String getTranslated(String langIdentifier) {
      String getterName = "get" + StringUtils.capitalize(langIdentifier.toLowerCase());

      try {
         return (String)MethodUtils.invokeMethod(this, getterName);
      } catch (NoSuchMethodException | IllegalAccessException | InvocationTargetException | ClassCastException e) {
         LOGGER.error(e.getMessage(), e);
         return this.getEn();
      }
   }

   @Override
   public boolean equals(Object o) {
      if (this == o) {
         return true;
      } else {
         return !(o instanceof NameI18n nameI18n) ? false : Objects.equals(this.getDe(), nameI18n.getDe()) && Objects.equals(this.getEn(), nameI18n.getEn());
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.getDe(), this.getEn());
   }

   @Override
   public String toString() {
      return "NameI18n(de=" + this.de + ", en=" + this.en + ")";
   }
}
