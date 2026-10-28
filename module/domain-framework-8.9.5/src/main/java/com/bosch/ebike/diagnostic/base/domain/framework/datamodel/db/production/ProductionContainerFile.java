package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.DatabaseObject;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Lob;
import jakarta.persistence.Transient;
import org.hibernate.annotations.Proxy;

@Entity
@Proxy(lazy = false)
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public class ProductionContainerFile extends DatabaseObject {
   static final ObjectMapper checksumCalculator = mkChecksumCalculator();
   private byte[] backingContainer;

   @JsonIgnore
   @Transient
   @Override
   public ObjectMapper getChecksumCalculator() {
      return checksumCalculator;
   }

   @Lob
   @Column(length = 1073741824)
   public byte[] getBackingContainer() {
      return this.backingContainer;
   }

   public void setBackingContainer(byte[] backingContainer) {
      this.backingContainer = backingContainer;
   }

   @Override
   public Long generateChecksum() {
      return 0L;
   }
}
