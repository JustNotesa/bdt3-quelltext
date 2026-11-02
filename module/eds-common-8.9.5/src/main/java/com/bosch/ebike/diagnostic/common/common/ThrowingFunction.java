package com.bosch.ebike.diagnostic.common.common;

@FunctionalInterface
public interface ThrowingFunction<T, R> {
   R apply(T value) throws Exception;
}
