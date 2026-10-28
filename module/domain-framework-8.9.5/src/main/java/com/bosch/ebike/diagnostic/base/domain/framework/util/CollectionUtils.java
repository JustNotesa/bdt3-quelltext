package com.bosch.ebike.diagnostic.base.domain.framework.util;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import java.util.stream.Stream;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class CollectionUtils {
   private CollectionUtils() {
   }

   @NotNull
   public static <K, V> Map<K, V> safeUnion(@Nullable Map<? extends K, ? extends V> m1, @Nullable Map<? extends K, ? extends V> m2) {
      HashMap<K, V> result;
      if (m1 instanceof SortedMap && m2 instanceof SortedMap) {
         result = new LinkedHashMap<>();
      } else {
         result = new HashMap<>();
      }

      if (m1 != null) {
         result.putAll(m1);
      }

      if (m2 != null) {
         result.putAll(m2);
      }

      return result;
   }

   public static <T> Stream<T> intercalate(@NotNull List<T> ts, T element) {
      return ts.stream().flatMap(tt -> Stream.of((T[])(new Object[]{tt, element}))).limit(Math.max(2L * ts.size() - 1L, 0L));
   }
}
