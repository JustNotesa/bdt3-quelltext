package com.bosch.ebike.diagnostic.common.common.concurrent.function;

@FunctionalInterface
public interface ThrowingSupplier<T> {
   T get() throws Exception;
}
