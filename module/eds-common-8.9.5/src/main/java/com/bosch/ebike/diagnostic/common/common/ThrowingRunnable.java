package com.bosch.ebike.diagnostic.common.common;

@FunctionalInterface
public interface ThrowingRunnable {
   void run() throws Exception;
}
