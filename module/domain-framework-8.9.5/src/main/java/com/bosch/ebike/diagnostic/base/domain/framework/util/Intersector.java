package com.bosch.ebike.diagnostic.base.domain.framework.util;

import java.util.List;
import java.util.Objects;
import java.util.function.BiPredicate;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.apache.commons.lang3.tuple.Pair;

public class Intersector<L, R> {
   protected BiPredicate<L, R> matcher;

   public Intersector(BiPredicate<L, R> matcher) {
      this.matcher = Objects.requireNonNull(matcher, "matcher");
   }

   public Intersector() {
      this(Objects::equals);
   }

   private <X, Y> Stream<X> intersect(
      Stream<? extends X> xs, Stream<? extends Y> ys, BiPredicate<X, Y> relativeMatcher, UnaryOperator<Predicate<? super X>> filterDecision
   ) {
      Objects.requireNonNull(xs, "left stream");
      Objects.requireNonNull(ys, "right stream");
      List<? extends Y> yList = ys.collect(Collectors.toList());
      Predicate<? super X> memberOfPredicate = xElement -> yList.stream().anyMatch(PredicateUtils.toPredicate(relativeMatcher, (X)xElement));
      return (Stream<X>)xs.filter(filterDecision.apply(memberOfPredicate));
   }

   public Stream<L> retainAll(Stream<? extends L> left, Stream<? extends R> right) {
      return this.intersect(left, right, this.matcher, UnaryOperator.identity());
   }

   public Stream<R> retainAllReversed(Stream<? extends R> right, Stream<? extends L> left) {
      return this.intersect(right, left, PredicateUtils.reverse(this.matcher), UnaryOperator.identity());
   }

   public Stream<Pair<L, R>> retainAllPairs(Stream<? extends L> left, Stream<? extends R> right) {
      Objects.requireNonNull(left, "left stream");
      Objects.requireNonNull(right, "right stream");
      List<? extends R> rights = right.collect(Collectors.toList());
      return left.flatMap(
         leftElement -> rights.stream().filter(PredicateUtils.toPredicate(this.matcher, (L)leftElement)).map(r -> Pair.of((L)leftElement, (R)r))
      );
   }

   public Stream<L> removeAll(Stream<? extends L> left, Stream<? extends R> right) {
      return this.intersect(left, right, this.matcher, Predicate::negate);
   }

   public Stream<R> removeAllReversed(Stream<? extends R> right, Stream<? extends L> left) {
      return this.intersect(right, left, PredicateUtils.reverse(this.matcher), Predicate::negate);
   }
}
