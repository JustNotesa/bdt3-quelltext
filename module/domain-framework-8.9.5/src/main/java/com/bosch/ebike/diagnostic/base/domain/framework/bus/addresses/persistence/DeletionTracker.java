package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.Access;
import jakarta.persistence.AccessType;
import jakarta.persistence.Basic;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.Transient;
import java.util.StringJoiner;

@MappedSuperclass
@Access(AccessType.PROPERTY)
public class DeletionTracker extends DatabaseObject {
   public static final Field<DeletionTracker, Long> _deletedId = new Field<>("deletedId");
   static final ObjectMapper checksumCalculator = mkChecksumCalculator();
   private long deletedId;

   @JsonIgnore
   @Transient
   @Override
   public ObjectMapper getChecksumCalculator() {
      return checksumCalculator;
   }

   @Basic
   public long getDeletedId() {
      return this.deletedId;
   }

   public void setDeletedId(long deletedId) {
      this.deletedId = deletedId;
   }

   @Override
   public String toString() {
      return new StringJoiner(", ", DeletionTracker.class.getSimpleName() + "[", "]")
         .add("dbId=" + this.dbId)
         .add("deletedId=" + this.deletedId)
         .add("created=" + this.created)
         .add("modified=" + this.modified)
         .toString();
   }
}
