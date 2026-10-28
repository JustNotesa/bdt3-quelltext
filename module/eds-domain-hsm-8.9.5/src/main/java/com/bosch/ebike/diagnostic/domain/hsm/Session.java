package com.bosch.ebike.diagnostic.domain.hsm;

public abstract class Session implements AutoCloseable {
   @Override
   public abstract void close();
}
