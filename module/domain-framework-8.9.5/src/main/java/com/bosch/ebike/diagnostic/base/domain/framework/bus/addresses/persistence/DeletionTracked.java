package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence;

import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.Transient;

@MappedSuperclass
public interface DeletionTracked<T extends DeletionTracker> {
   @Transient
   Class<T> getTrackerClass();
}
