package com.bosch.ebike.diagnostic.adapter.bes2.communication.uds.swpa;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class HmiMessageSequenceNumber {
   private int messageSequenceNumber = 0;
   private final ReentrantReadWriteLock lock = new ReentrantReadWriteLock();
   private final Lock writeLock = this.lock.writeLock();
   private final Lock readLock = this.lock.readLock();

   public int get() {
      this.readLock.lock();

      int sn;
      try {
         sn = this.messageSequenceNumber;
      } finally {
         this.readLock.unlock();
      }

      return sn;
   }

   public void set(int sn) {
      this.writeLock.lock();

      try {
         this.messageSequenceNumber = sn;
      } finally {
         this.writeLock.unlock();
      }
   }

   public void step() {
      this.messageSequenceNumber++;
      if (this.messageSequenceNumber > 254) {
         this.messageSequenceNumber = 0;
      }
   }
}
