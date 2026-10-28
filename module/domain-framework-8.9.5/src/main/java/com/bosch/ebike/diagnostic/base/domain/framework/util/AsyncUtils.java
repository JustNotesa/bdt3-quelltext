package com.bosch.ebike.diagnostic.base.domain.framework.util;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class AsyncUtils {
   private AsyncUtils() {
   }

   public static <T> CompletableFuture<List<T>> collectList(List<CompletableFuture<T>> futures) {
      return CompletableFuture.allOf(futures.toArray(CompletableFuture[]::new))
         .thenApply(nul -> futures.stream().map(future -> future.getNow(null)).collect(Collectors.toList()));
   }

   public static <T> CompletableFuture<Stream<T>> collectStream(List<CompletableFuture<T>> futures) {
      return CompletableFuture.allOf(futures.toArray(CompletableFuture[]::new)).thenApply(nul -> futures.stream().map(future -> future.getNow(null)));
   }
}
