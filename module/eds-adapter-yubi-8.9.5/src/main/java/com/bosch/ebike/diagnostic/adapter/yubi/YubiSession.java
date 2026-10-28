package com.bosch.ebike.diagnostic.adapter.yubi;

import com.bosch.ebike.diagnostic.domain.hsm.Session;
import com.sun.jna.Pointer;
import com.sun.jna.ptr.PointerByReference;

public class YubiSession extends Session {
   private final YubiHsmDriver baseDriver;
   private final PointerByReference sessionPtrRef;

   public YubiSession(YubiHsmDriver baseDriver, PointerByReference sessionPtrRef) {
      this.baseDriver = baseDriver;
      this.sessionPtrRef = sessionPtrRef;
   }

   public PointerByReference getSessionReference() {
      return this.sessionPtrRef;
   }

   public Pointer getSession() {
      return this.sessionPtrRef.getValue();
   }

   @Override
   public void close() {
      this.baseDriver.closeSession(this);
   }
}
