package com.bosch.ebike.diagnostic.base.domain.framework.util;

import java.util.Objects;
import java.util.function.BiPredicate;
import java.util.function.Function;
import java.util.function.Predicate;

public class PredicateUtils {
   public static final BiPredicate<Object, Object> TO_STRING_MATCHER = (o1, o2) -> o1 != null && o2 != null && o1.toString().equals(o2.toString());

   private PredicateUtils() {
   }

   public static <X, Y> BiPredicate<X, Y> toStringMatcher() {
      return (BiPredicate<X, Y>)TO_STRING_MATCHER;
   }

   public static <A, B> Predicate<A> compose(Function<A, ? extends B> function, Predicate<B> predicate) {
      Objects.requireNonNull(predicate, "predicate");
      Objects.requireNonNull(function, "function");
      return a -> predicate.test((B)function.apply(a));
   }

   public static <A, B> BiPredicate<B, A> reverse(BiPredicate<A, B> biPredicate) {
      Objects.requireNonNull(biPredicate, "biPredicate");
      return (b, a) -> biPredicate.test(a, b);
   }

   public static <A, B> Predicate<B> toPredicate(BiPredicate<A, B> biPredicate, A a) {
      Objects.requireNonNull(biPredicate, "biPredicate");
      return b -> biPredicate.test(a, b);
   }
}
