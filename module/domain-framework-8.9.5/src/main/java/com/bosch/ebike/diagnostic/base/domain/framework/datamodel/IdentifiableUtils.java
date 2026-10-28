package com.bosch.ebike.diagnostic.base.domain.framework.datamodel;

import com.bosch.ebike.diagnostic.base.domain.framework.util.Intersector;
import java.util.Objects;
import java.util.function.BiPredicate;

public class IdentifiableUtils {
   private static final BiPredicate<? extends Identifiable, ? extends Identifiable> ID_MATCHER = (i1, i2) -> Objects.equals(i1.getId(), i2.getId());
   public static final Intersector<Identifiable, String> ID_INTERSECTOR = new Intersector<>((identifiable, id) -> Objects.equals(identifiable.getId(), id));
   public static final Intersector<Identifiable, Identifiable> IDENTIFIABLE_INTERSECTOR = new Intersector<>(idMatcher());

   private IdentifiableUtils() {
   }

   public static <I1 extends Identifiable, I2 extends Identifiable> BiPredicate<I1, I2> idMatcher() {
      return (BiPredicate<I1, I2>)ID_MATCHER;
   }

   public static <I extends Identifiable> Intersector<I, String> idIntersector() {
      return (Intersector<I, String>)ID_INTERSECTOR;
   }

   public static <I1 extends Identifiable, I2 extends Identifiable> Intersector<I1, I2> identifiableIntersector() {
      return (Intersector<I1, I2>)IDENTIFIABLE_INTERSECTOR;
   }
}
