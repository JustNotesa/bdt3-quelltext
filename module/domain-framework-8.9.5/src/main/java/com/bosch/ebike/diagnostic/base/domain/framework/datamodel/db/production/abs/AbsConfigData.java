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
public class AbsConfigData extends DatabaseObject {
   static final ObjectMapper checksumCalculator = mkChecksumCalculator();
   private String version;
   private Set<Category> categories;

   @JsonIgnore
   @Transient
   @Override
   public ObjectMapper getChecksumCalculator() {
      return checksumCalculator;
   }

   public String getVersion() {
      return this.version;
   }

   public void setVersion(String version) {
      this.version = version;
   }

   @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER, orphanRemoval = true)
   @Fetch(FetchMode.SUBSELECT)
   public Set<Category> getCategories() {
      return this.categories;
   }

   public void setCategories(Set<Category> categories) {
      this.categories = categories;
   }

   @Override
   public boolean equals(Object o) {
      if (this == o) {
         return true;
      } else {
         return !(o instanceof AbsConfigData that)
            ? false
            : Objects.equals(this.getVersion(), that.getVersion()) && Objects.equals(this.getCategories(), that.getCategories());
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.getVersion(), this.getCategories());
   }
}
