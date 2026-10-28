package com.bosch.ebike.diagnostic.common.common.concurrent.function;

@FunctionalInterface
public interface ThrowingConsumer<T> {
   void accept(T var1) throws Exception;
}
