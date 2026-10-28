package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Access;
import jakarta.persistence.AccessType;
import jakarta.persistence.Basic;
import jakarta.persistence.MappedSuperclass;

@MappedSuperclass
@Access(AccessType.PROPERTY)
public abstract class ChildObject extends DatabaseObject {
   public static final String PARENT_ID_COLUMN = "parentId";
   public static final Field<ChildObject, Long> _parentId = new Field<>("parentId");
   protected Long parentId;

   @Basic
   @JsonIgnore
   public Long getParentId() {
      return this.parentId;
   }

   public void setParentId(Long value) {
      this.parentId = value;
   }
}
