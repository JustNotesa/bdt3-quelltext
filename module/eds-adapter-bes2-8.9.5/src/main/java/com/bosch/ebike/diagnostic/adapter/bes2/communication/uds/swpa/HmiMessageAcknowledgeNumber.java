package com.bosch.ebike.diagnostic.adapter.bes2.communication.uds.swpa;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class HmiMessageAcknowledgeNumber {
   private byte messageAcknowledgeNumber = 0;
   private final ReentrantReadWriteLock lock = new ReentrantReadWriteLock();
   private final Lock writeLock = this.lock.writeLock();
   private final Lock readLock = this.lock.readLock();

   public byte get() {
      this.readLock.lock();

      byte an;
      try {
         an = this.messageAcknowledgeNumber;
      } finally {
         this.readLock.unlock();
      }

      return an;
   }

   public void set(byte an) {
      this.writeLock.lock();

      try {
         this.messageAcknowledgeNumber = an;
      } finally {
         this.writeLock.unlock();
      }
   }
}
