package com.bosch.ebike.diagnostic.adapter.bes2.communication.uds.swpa;

import java.util.Vector;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class SyncMessageInputBuffer {
   private final Vector<CanMessage> sharedBuffer = new Vector<>();
   private final ReentrantReadWriteLock lock = new ReentrantReadWriteLock();
   private final Lock writeLock = this.lock.writeLock();
   private final Lock readLock = this.lock.readLock();

   public void add(CanMessage inputMessage) {
      this.writeLock.lock();

      try {
         this.sharedBuffer.add(inputMessage);
      } finally {
         this.writeLock.unlock();
      }
   }

   public CanMessage get(int index) {
      CanMessage message = null;
      this.readLock.lock();

      try {
         message = this.sharedBuffer.get(index);
      } finally {
         this.readLock.unlock();
      }

      return message;
   }

   public void remove(int index) {
      this.writeLock.lock();

      try {
         this.sharedBuffer.remove(index);
      } finally {
         this.writeLock.unlock();
      }
   }

   public int getBufferLength() {
      int bufferLength = 0;
      this.readLock.lock();

      try {
         bufferLength = this.sharedBuffer.size();
      } finally {
         this.readLock.unlock();
      }

      return bufferLength;
   }
}
