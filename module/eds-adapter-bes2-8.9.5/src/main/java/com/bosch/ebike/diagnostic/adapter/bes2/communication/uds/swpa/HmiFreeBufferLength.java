package com.bosch.ebike.diagnostic.adapter.bes2.communication.uds.swpa;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class HmiFreeBufferLength {
   private int freeBufferLength = 0;
   private final ReentrantReadWriteLock lock = new ReentrantReadWriteLock();
   private final Lock writeLock = this.lock.writeLock();
   private final Lock readLock = this.lock.readLock();

   public int get() {
      this.readLock.lock();

      int length;
      try {
         length = this.freeBufferLength;
      } finally {
         this.readLock.unlock();
      }

      return length;
   }

   public void set(int length) {
      this.writeLock.lock();

      try {
         this.freeBufferLength = length;
      } finally {
         this.writeLock.unlock();
      }
   }

   public void subtract(int value) {
      this.writeLock.lock();

      try {
         this.freeBufferLength -= value;
         if (this.freeBufferLength < 0) {
            this.freeBufferLength = 0;
         }
      } finally {
         this.writeLock.unlock();
      }
   }
}
