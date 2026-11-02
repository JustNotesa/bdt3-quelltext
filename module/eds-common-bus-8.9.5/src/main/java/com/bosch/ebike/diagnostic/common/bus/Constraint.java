package com.bosch.ebike.diagnostic.common.bus;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b&\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00020\u0002:\f\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016B\u0005\u00a2\u0006\u0002\u0010\u0003J\u0017\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00028\u0000H&\u00a2\u0006\u0002\u0010\u0007J\u0015\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00028\u0000H\u0016\u00a2\u0006\u0002\u0010\n\u00a8\u0006\u0017",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/common/bus/Constraint;",
         "T",
         "",
         "()V",
         "getMessage",
         "",
         "t",
         "(Ljava/lang/Object;)Ljava/lang/String;",
         "validate",
         "",
         "(Ljava/lang/Object;)Z",
         "Absurdity",
         "And",
         "DependsOn",
         "Gt",
         "GtE",
         "Length",
         "Lift",
         "Lt",
         "LtE",
         "Or",
         "Range",
         "Tautology",
         "eds-common-bus"
   }
)
public abstract class Constraint<T> {
   public boolean validate(T t) {
      return this.getMessage((T)t) == null;
   }

   @Nullable
   public abstract String getMessage(T t);

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016\u00a8\u0006\u0007",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/common/bus/Constraint$Absurdity;",
            "Lcom/bosch/ebike/diagnostic/common/bus/Constraint;",
            "",
            "()V",
            "getMessage",
            "",
            "t",
            "eds-common-bus"
      }
   )
   public static final class Absurdity extends Constraint<Object> {
      @NotNull
      public static final Constraint.Absurdity INSTANCE = new Constraint.Absurdity();

      private Absurdity() {
      }

      @Nullable
      @Override
      public String getMessage(@Nullable Object t) {
         return "Absurdity will never match anything, not even " + t;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u00002\b\u0012\u0004\u0012\u0002H\u00010\u0002B!\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\u00a2\u0006\u0002\u0010\u0005J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002H\u00c6\u0003J\u000f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002H\u00c6\u0003J/\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u00022\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u00d6\u0003J\u0017\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00028\u0001H\u0016\u00a2\u0006\u0002\u0010\u0013J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0011H\u00d6\u0001J\u0015\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00028\u0001H\u0016\u00a2\u0006\u0002\u0010\u0018R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0019",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/common/bus/Constraint$And;",
            "T",
            "Lcom/bosch/ebike/diagnostic/common/bus/Constraint;",
            "left",
            "right",
            "(Lcom/bosch/ebike/diagnostic/common/bus/Constraint;Lcom/bosch/ebike/diagnostic/common/bus/Constraint;)V",
            "getLeft",
            "()Lcom/bosch/ebike/diagnostic/common/bus/Constraint;",
            "getRight",
            "component1",
            "component2",
            "copy",
            "equals",
            "",
            "other",
            "",
            "getMessage",
            "",
            "t",
            "(Ljava/lang/Object;)Ljava/lang/String;",
            "hashCode",
            "",
            "toString",
            "validate",
            "(Ljava/lang/Object;)Z",
            "eds-common-bus"
      }
   )
   public static final class And<T> extends Constraint<T> {
      @NotNull
      private final Constraint<T> left;
      @NotNull
      private final Constraint<T> right;

      public And(@NotNull Constraint<? super T> left, @NotNull Constraint<? super T> right) {
         super();
         Intrinsics.checkNotNullParameter(left, "left");
         Intrinsics.checkNotNullParameter(right, "right");
         this.left = (Constraint)(Object)left;
         this.right = (Constraint)(Object)right;
      }

      @NotNull
      public final Constraint<T> getLeft() {
         return this.left;
      }

      @NotNull
      public final Constraint<T> getRight() {
         return this.right;
      }

      @Override
      public boolean validate(T t) {
         return this.left.validate((T)t) && this.right.validate((T)t);
      }

      @Nullable
      @Override
      public String getMessage(T t) {
         if (!this.left.validate((T)t) && !this.right.validate((T)t)) {
            return "Both " + this.left.getMessage((T)t) + " and " + this.right.getMessage((T)t);
         }

         String message = this.left.getMessage((T)t);
         if (message == null) {
            message = this.right.getMessage((T)t);
         }

         return message;
      }

      @NotNull
      public final Constraint<T> component1() {
         return this.left;
      }

      @NotNull
      public final Constraint<T> component2() {
         return this.right;
      }

      @NotNull
      public final Constraint.And<T> copy(@NotNull Constraint<? super T> left, @NotNull Constraint<? super T> right) {
         Intrinsics.checkNotNullParameter(left, "left");
         Intrinsics.checkNotNullParameter(right, "right");
         return new Constraint.And<>(left, right);
      }

      public static Constraint.And copy$default(Constraint.And this$0, Constraint left, Constraint right, int mask, Object marker) {
         if ((mask & 1) != 0) {
            left = this$0.left;
         }

         if ((mask & 2) != 0) {
            right = this$0.right;
         }

         return this$0.copy(left, right);
      }

      @NotNull
      @Override
      public String toString() {
         return "And(left=" + this.left + ", right=" + this.right + ")";
      }

      @Override
      public int hashCode() {
         int result = this.left.hashCode();
         return result * 31 + this.right.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof Constraint.And otherAnd)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.left, otherAnd.left) ? false : Intrinsics.areEqual(this.right, otherAnd.right);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u00008\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u0000*\u0004\b\u0002\u0010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B+\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00020\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00020\u0003\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0005H\u00c4\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00020\u0007H\u00c4\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00020\u0003H\u00c4\u0003JA\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00020\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u00d6\u0003J\u0017\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00028\u0001H\u0016\u00a2\u0006\u0002\u0010\u001bJ\t\u0010\u001c\u001a\u00020\u001dH\u00d6\u0001J\t\u0010\u001e\u001a\u00020\u0019H\u00d6\u0001R\u0014\u0010\u0004\u001a\u00020\u0005X\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00020\u0003X\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00020\u0007X\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u00a8\u0006\u001f",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/common/bus/Constraint$DependsOn;",
            "T",
            "T1",
            "Lcom/bosch/ebike/diagnostic/common/bus/Constraint;",
            "bus",
            "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
            "otherDataPoint",
            "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
            "otherConstraint",
            "(Lcom/bosch/ebike/diagnostic/common/bus/Bus;Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;Lcom/bosch/ebike/diagnostic/common/bus/Constraint;)V",
            "getBus",
            "()Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
            "getOtherConstraint",
            "()Lcom/bosch/ebike/diagnostic/common/bus/Constraint;",
            "getOtherDataPoint",
            "()Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
            "component1",
            "component2",
            "component3",
            "copy",
            "equals",
            "",
            "other",
            "",
            "getMessage",
            "",
            "t",
            "(Ljava/lang/Object;)Ljava/lang/String;",
            "hashCode",
            "",
            "toString",
            "eds-common-bus"
      }
   )
   public static final class DependsOn<T, T1> extends Constraint<T> {
      @NotNull
      private final Bus bus;
      @NotNull
      private final DataPoint<T1> otherDataPoint;
      @NotNull
      private final Constraint<T1> otherConstraint;

      public DependsOn(@NotNull Bus bus, @NotNull DataPoint<T1> otherDataPoint, @NotNull Constraint<? super T1> otherConstraint) {
         super();
         Intrinsics.checkNotNullParameter(bus, "bus");
         Intrinsics.checkNotNullParameter(otherDataPoint, "otherDataPoint");
         Intrinsics.checkNotNullParameter(otherConstraint, "otherConstraint");
         this.bus = bus;
         this.otherDataPoint = otherDataPoint;
         this.otherConstraint = (Constraint)(Object)otherConstraint;
      }

      @NotNull
      protected final Bus getBus() {
         return this.bus;
      }

      @NotNull
      protected final DataPoint<T1> getOtherDataPoint() {
         return this.otherDataPoint;
      }

      @NotNull
      protected final Constraint<T1> getOtherConstraint() {
         return this.otherConstraint;
      }

      @Nullable
      @Override
      public String getMessage(T t) {
         Object t1 = this.bus.read(this.otherDataPoint);
         String otherMsg = this.otherConstraint.getMessage((T1)t1);
         return otherMsg != null ? "May not write, since " + this.otherDataPoint + " is " + t1 + ", which is not allowed: " + otherMsg : null;
      }

      @NotNull
      protected final Bus component1() {
         return this.bus;
      }

      @NotNull
      protected final DataPoint<T1> component2() {
         return this.otherDataPoint;
      }

      @NotNull
      protected final Constraint<T1> component3() {
         return this.otherConstraint;
      }

      @NotNull
      public final Constraint.DependsOn<T, T1> copy(@NotNull Bus bus, @NotNull DataPoint<T1> otherDataPoint, @NotNull Constraint<? super T1> otherConstraint) {
         Intrinsics.checkNotNullParameter(bus, "bus");
         Intrinsics.checkNotNullParameter(otherDataPoint, "otherDataPoint");
         Intrinsics.checkNotNullParameter(otherConstraint, "otherConstraint");
         return new Constraint.DependsOn<>(bus, otherDataPoint, otherConstraint);
      }

      public static Constraint.DependsOn copy$default(Constraint.DependsOn this$0, Bus bus, DataPoint otherDataPoint, Constraint otherConstraint, int mask, Object marker) {
         if ((mask & 1) != 0) {
            bus = this$0.bus;
         }

         if ((mask & 2) != 0) {
            otherDataPoint = this$0.otherDataPoint;
         }

         if ((mask & 4) != 0) {
            otherConstraint = this$0.otherConstraint;
         }

         return this$0.copy(bus, otherDataPoint, otherConstraint);
      }

      @NotNull
      @Override
      public String toString() {
         return "DependsOn(bus=" + this.bus + ", otherDataPoint=" + this.otherDataPoint + ", otherConstraint=" + this.otherConstraint + ")";
      }

      @Override
      public int hashCode() {
         int result = this.bus.hashCode();
         result = result * 31 + this.otherDataPoint.hashCode();
         return result * 31 + this.otherConstraint.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof Constraint.DependsOn otherDependsOn)) {
            return false;
         } else if (!Intrinsics.areEqual(this.bus, otherDependsOn.bus)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.otherDataPoint, otherDependsOn.otherDataPoint) ? false : Intrinsics.areEqual(this.otherConstraint, otherDependsOn.otherConstraint);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0004\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u0000*\u0014\b\u0001\u0010\u0001 \u0000*\u00020\u0002*\b\u0012\u0004\u0012\u0002H\u00010\u00032\b\u0012\u0004\u0012\u0002H\u00010\u0004B\r\u0012\u0006\u0010\u0005\u001a\u00028\u0001\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\b\u001a\u00028\u0001H\u00c8\u0003\u00a2\u0006\u0002\u0010\tJ\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0005\u001a\u00028\u0001H\u00c6\u0001\u00a2\u0006\u0002\u0010\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u00d6\u0003J\u0017\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00028\u0001H\u0016\u00a2\u0006\u0002\u0010\u0013J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0011H\u00d6\u0001R\u0010\u0010\u0005\u001a\u00028\u0001X\u0088\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0007\u00a8\u0006\u0017",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/common/bus/Constraint$Gt;",
            "T",
            "",
            "",
            "Lcom/bosch/ebike/diagnostic/common/bus/Constraint;",
            "limit",
            "(Ljava/lang/Number;)V",
            "Ljava/lang/Number;",
            "component1",
            "()Ljava/lang/Number;",
            "copy",
            "(Ljava/lang/Number;)Lcom/bosch/ebike/diagnostic/common/bus/Constraint$Gt;",
            "equals",
            "",
            "other",
            "",
            "getMessage",
            "",
            "t",
            "(Ljava/lang/Number;)Ljava/lang/String;",
            "hashCode",
            "",
            "toString",
            "eds-common-bus"
      }
   )
   public static final class Gt<T extends Number & Comparable<? super T>> extends Constraint<T> {
      @NotNull
      private final T limit;

      public Gt(@NotNull T limit) {
         super();
         Intrinsics.checkNotNullParameter(limit, "limit");
         this.limit = (T)limit;
      }

      @Nullable
      public String getMessage(@NotNull T t) {
         Intrinsics.checkNotNullParameter(t, "t");
         return ((Comparable)t).compareTo(this.limit) <= 0 ? t + " <= " + this.limit : null;
      }

      private final T component1() {
         return this.limit;
      }

      @NotNull
      public final Constraint.Gt<T> copy(@NotNull T limit) {
         Intrinsics.checkNotNullParameter(limit, "limit");
         return new Constraint.Gt((T)limit);
      }

      public static Constraint.Gt copy$default(Constraint.Gt this$0, Number limit, int mask, Object marker) {
         if ((mask & 1) != 0) {
            limit = this$0.limit;
         }

         return this$0.copy((Number)limit);
      }

      @NotNull
      @Override
      public String toString() {
         return "Gt(limit=" + this.limit + ")";
      }

      @Override
      public int hashCode() {
         return this.limit.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else {
            return !(other instanceof Constraint.Gt otherGt) ? false : Intrinsics.areEqual(this.limit, otherGt.limit);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0004\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u0000*\u0014\b\u0001\u0010\u0001 \u0000*\u00020\u0002*\b\u0012\u0004\u0012\u0002H\u00010\u00032\b\u0012\u0004\u0012\u0002H\u00010\u0004B\r\u0012\u0006\u0010\u0005\u001a\u00028\u0001\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\b\u001a\u00028\u0001H\u00c8\u0003\u00a2\u0006\u0002\u0010\tJ\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0005\u001a\u00028\u0001H\u00c6\u0001\u00a2\u0006\u0002\u0010\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u00d6\u0003J\u0017\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00028\u0001H\u0016\u00a2\u0006\u0002\u0010\u0013J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0011H\u00d6\u0001R\u0010\u0010\u0005\u001a\u00028\u0001X\u0088\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0007\u00a8\u0006\u0017",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/common/bus/Constraint$GtE;",
            "T",
            "",
            "",
            "Lcom/bosch/ebike/diagnostic/common/bus/Constraint;",
            "limit",
            "(Ljava/lang/Number;)V",
            "Ljava/lang/Number;",
            "component1",
            "()Ljava/lang/Number;",
            "copy",
            "(Ljava/lang/Number;)Lcom/bosch/ebike/diagnostic/common/bus/Constraint$GtE;",
            "equals",
            "",
            "other",
            "",
            "getMessage",
            "",
            "t",
            "(Ljava/lang/Number;)Ljava/lang/String;",
            "hashCode",
            "",
            "toString",
            "eds-common-bus"
      }
   )
   public static final class GtE<T extends Number & Comparable<? super T>> extends Constraint<T> {
      @NotNull
      private final T limit;

      public GtE(@NotNull T limit) {
         super();
         Intrinsics.checkNotNullParameter(limit, "limit");
         this.limit = (T)limit;
      }

      @Nullable
      public String getMessage(@NotNull T t) {
         Intrinsics.checkNotNullParameter(t, "t");
         return ((Comparable)t).compareTo(this.limit) < 0 ? t + " < " + this.limit : null;
      }

      private final T component1() {
         return this.limit;
      }

      @NotNull
      public final Constraint.GtE<T> copy(@NotNull T limit) {
         Intrinsics.checkNotNullParameter(limit, "limit");
         return new Constraint.GtE((T)limit);
      }

      public static Constraint.GtE copy$default(Constraint.GtE this$0, Number limit, int mask, Object marker) {
         if ((mask & 1) != 0) {
            limit = this$0.limit;
         }

         return this$0.copy((Number)limit);
      }

      @NotNull
      @Override
      public String toString() {
         return "GtE(limit=" + this.limit + ")";
      }

      @Override
      public int hashCode() {
         return this.limit.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else {
            return !(other instanceof Constraint.GtE otherGtE) ? false : Intrinsics.areEqual(this.limit, otherGtE.limit);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0002\u0010\u0006J\t\u0010\n\u001a\u00020\u0004H\u00c6\u0003J\t\u0010\u000b\u001a\u00020\u0004H\u00c6\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u00c6\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u00d6\u0003J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0012\u001a\u00020\u0002H\u0016J\t\u0010\u0013\u001a\u00020\u0004H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0002H\u00d6\u0001R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b\u00a8\u0006\u0015",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/common/bus/Constraint$Length;",
            "Lcom/bosch/ebike/diagnostic/common/bus/Constraint;",
            "",
            "lowerLimitInclusive",
            "",
            "upperLimitInclusive",
            "(II)V",
            "getLowerLimitInclusive",
            "()I",
            "getUpperLimitInclusive",
            "component1",
            "component2",
            "copy",
            "equals",
            "",
            "other",
            "",
            "getMessage",
            "t",
            "hashCode",
            "toString",
            "eds-common-bus"
      }
   )
   public static final class Length extends Constraint<String> {
      private final int lowerLimitInclusive;
      private final int upperLimitInclusive;

      public Length(int lowerLimitInclusive, int upperLimitInclusive) {
         this.lowerLimitInclusive = lowerLimitInclusive;
         this.upperLimitInclusive = upperLimitInclusive;
      }

      public final int getLowerLimitInclusive() {
         return this.lowerLimitInclusive;
      }

      public final int getUpperLimitInclusive() {
         return this.upperLimitInclusive;
      }

      @Nullable
      public String getMessage(@NotNull String t) {
         Intrinsics.checkNotNullParameter(t, "t");
         return t.length() < this.lowerLimitInclusive
            ? t + " < " + this.lowerLimitInclusive
            : (t.length() > this.upperLimitInclusive ? t + " > " + this.upperLimitInclusive : null);
      }

      public final int component1() {
         return this.lowerLimitInclusive;
      }

      public final int component2() {
         return this.upperLimitInclusive;
      }

      @NotNull
      public final Constraint.Length copy(int lowerLimitInclusive, int upperLimitInclusive) {
         return new Constraint.Length(lowerLimitInclusive, upperLimitInclusive);
      }

      public static Constraint.Length copy$default(Constraint.Length this$0, int lowerLimitInclusive, int upperLimitInclusive, int mask, Object marker) {
         if ((mask & 1) != 0) {
            lowerLimitInclusive = this$0.lowerLimitInclusive;
         }

         if ((mask & 2) != 0) {
            upperLimitInclusive = this$0.upperLimitInclusive;
         }

         return this$0.copy(lowerLimitInclusive, upperLimitInclusive);
      }

      @NotNull
      @Override
      public String toString() {
         return "Length(lowerLimitInclusive=" + this.lowerLimitInclusive + ", upperLimitInclusive=" + this.upperLimitInclusive + ")";
      }

      @Override
      public int hashCode() {
         int result = Integer.hashCode(this.lowerLimitInclusive);
         return result * 31 + Integer.hashCode(this.upperLimitInclusive);
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof Constraint.Length otherLength)) {
            return false;
         } else {
            return this.lowerLimitInclusive != otherLength.lowerLimitInclusive ? false : this.upperLimitInclusive == otherLength.upperLimitInclusive;
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003J\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016\u00a2\u0006\u0002\u0010\u0007\u00a8\u0006\b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/common/bus/Constraint$Lift;",
            "Lcom/bosch/ebike/diagnostic/common/bus/Constraint;",
            "",
            "()V",
            "getMessage",
            "",
            "t",
            "(Ljava/lang/Boolean;)Ljava/lang/String;",
            "eds-common-bus"
      }
   )
   public static final class Lift extends Constraint<Boolean> {
      @NotNull
      public static final Constraint.Lift INSTANCE = new Constraint.Lift();

      private Lift() {
      }

      @Nullable
      public String getMessage(@Nullable Boolean t) {
         return Intrinsics.areEqual(t, true) ? null : "Invalid: " + t + " is null or false";
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0004\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u0000*\u0014\b\u0001\u0010\u0001 \u0000*\u00020\u0002*\b\u0012\u0004\u0012\u0002H\u00010\u00032\b\u0012\u0004\u0012\u0002H\u00010\u0004B\r\u0012\u0006\u0010\u0005\u001a\u00028\u0001\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\b\u001a\u00028\u0001H\u00c8\u0003\u00a2\u0006\u0002\u0010\tJ\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0005\u001a\u00028\u0001H\u00c6\u0001\u00a2\u0006\u0002\u0010\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u00d6\u0003J\u0017\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00028\u0001H\u0016\u00a2\u0006\u0002\u0010\u0013J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0011H\u00d6\u0001R\u0010\u0010\u0005\u001a\u00028\u0001X\u0088\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0007\u00a8\u0006\u0017",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/common/bus/Constraint$Lt;",
            "T",
            "",
            "",
            "Lcom/bosch/ebike/diagnostic/common/bus/Constraint;",
            "limit",
            "(Ljava/lang/Number;)V",
            "Ljava/lang/Number;",
            "component1",
            "()Ljava/lang/Number;",
            "copy",
            "(Ljava/lang/Number;)Lcom/bosch/ebike/diagnostic/common/bus/Constraint$Lt;",
            "equals",
            "",
            "other",
            "",
            "getMessage",
            "",
            "t",
            "(Ljava/lang/Number;)Ljava/lang/String;",
            "hashCode",
            "",
            "toString",
            "eds-common-bus"
      }
   )
   public static final class Lt<T extends Number & Comparable<? super T>> extends Constraint<T> {
      @NotNull
      private final T limit;

      public Lt(@NotNull T limit) {
         super();
         Intrinsics.checkNotNullParameter(limit, "limit");
         this.limit = (T)limit;
      }

      @Nullable
      public String getMessage(@NotNull T t) {
         Intrinsics.checkNotNullParameter(t, "t");
         return ((Comparable)t).compareTo(this.limit) >= 0 ? t + " >= " + this.limit : null;
      }

      private final T component1() {
         return this.limit;
      }

      @NotNull
      public final Constraint.Lt<T> copy(@NotNull T limit) {
         Intrinsics.checkNotNullParameter(limit, "limit");
         return new Constraint.Lt((T)limit);
      }

      public static Constraint.Lt copy$default(Constraint.Lt this$0, Number limit, int mask, Object marker) {
         if ((mask & 1) != 0) {
            limit = this$0.limit;
         }

         return this$0.copy((Number)limit);
      }

      @NotNull
      @Override
      public String toString() {
         return "Lt(limit=" + this.limit + ")";
      }

      @Override
      public int hashCode() {
         return this.limit.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else {
            return !(other instanceof Constraint.Lt otherLt) ? false : Intrinsics.areEqual(this.limit, otherLt.limit);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0004\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u0000*\u0014\b\u0001\u0010\u0001 \u0000*\u00020\u0002*\b\u0012\u0004\u0012\u0002H\u00010\u00032\b\u0012\u0004\u0012\u0002H\u00010\u0004B\r\u0012\u0006\u0010\u0005\u001a\u00028\u0001\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\b\u001a\u00028\u0001H\u00c8\u0003\u00a2\u0006\u0002\u0010\tJ\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0005\u001a\u00028\u0001H\u00c6\u0001\u00a2\u0006\u0002\u0010\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u00d6\u0003J\u0017\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00028\u0001H\u0016\u00a2\u0006\u0002\u0010\u0013J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0011H\u00d6\u0001R\u0010\u0010\u0005\u001a\u00028\u0001X\u0088\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0007\u00a8\u0006\u0017",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/common/bus/Constraint$LtE;",
            "T",
            "",
            "",
            "Lcom/bosch/ebike/diagnostic/common/bus/Constraint;",
            "limit",
            "(Ljava/lang/Number;)V",
            "Ljava/lang/Number;",
            "component1",
            "()Ljava/lang/Number;",
            "copy",
            "(Ljava/lang/Number;)Lcom/bosch/ebike/diagnostic/common/bus/Constraint$LtE;",
            "equals",
            "",
            "other",
            "",
            "getMessage",
            "",
            "t",
            "(Ljava/lang/Number;)Ljava/lang/String;",
            "hashCode",
            "",
            "toString",
            "eds-common-bus"
      }
   )
   public static final class LtE<T extends Number & Comparable<? super T>> extends Constraint<T> {
      @NotNull
      private final T limit;

      public LtE(@NotNull T limit) {
         super();
         Intrinsics.checkNotNullParameter(limit, "limit");
         this.limit = (T)limit;
      }

      @Nullable
      public String getMessage(@NotNull T t) {
         Intrinsics.checkNotNullParameter(t, "t");
         return ((Comparable)t).compareTo(this.limit) > 0 ? t + " > " + this.limit : null;
      }

      private final T component1() {
         return this.limit;
      }

      @NotNull
      public final Constraint.LtE<T> copy(@NotNull T limit) {
         Intrinsics.checkNotNullParameter(limit, "limit");
         return new Constraint.LtE((T)limit);
      }

      public static Constraint.LtE copy$default(Constraint.LtE this$0, Number limit, int mask, Object marker) {
         if ((mask & 1) != 0) {
            limit = this$0.limit;
         }

         return this$0.copy((Number)limit);
      }

      @NotNull
      @Override
      public String toString() {
         return "LtE(limit=" + this.limit + ")";
      }

      @Override
      public int hashCode() {
         return this.limit.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else {
            return !(other instanceof Constraint.LtE otherLtE) ? false : Intrinsics.areEqual(this.limit, otherLtE.limit);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u00002\b\u0012\u0004\u0012\u0002H\u00010\u0002B!\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\u00a2\u0006\u0002\u0010\u0005J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002H\u00c6\u0003J\u000f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002H\u00c6\u0003J/\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u00022\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u00d6\u0003J\u0017\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00028\u0001H\u0016\u00a2\u0006\u0002\u0010\u0013J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0011H\u00d6\u0001J\u0015\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00028\u0001H\u0016\u00a2\u0006\u0002\u0010\u0018R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0019",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/common/bus/Constraint$Or;",
            "T",
            "Lcom/bosch/ebike/diagnostic/common/bus/Constraint;",
            "left",
            "right",
            "(Lcom/bosch/ebike/diagnostic/common/bus/Constraint;Lcom/bosch/ebike/diagnostic/common/bus/Constraint;)V",
            "getLeft",
            "()Lcom/bosch/ebike/diagnostic/common/bus/Constraint;",
            "getRight",
            "component1",
            "component2",
            "copy",
            "equals",
            "",
            "other",
            "",
            "getMessage",
            "",
            "t",
            "(Ljava/lang/Object;)Ljava/lang/String;",
            "hashCode",
            "",
            "toString",
            "validate",
            "(Ljava/lang/Object;)Z",
            "eds-common-bus"
      }
   )
   public static final class Or<T> extends Constraint<T> {
      @NotNull
      private final Constraint<T> left;
      @NotNull
      private final Constraint<T> right;

      public Or(@NotNull Constraint<? super T> left, @NotNull Constraint<? super T> right) {
         super();
         Intrinsics.checkNotNullParameter(left, "left");
         Intrinsics.checkNotNullParameter(right, "right");
         this.left = (Constraint)(Object)left;
         this.right = (Constraint)(Object)right;
      }

      @NotNull
      public final Constraint<T> getLeft() {
         return this.left;
      }

      @NotNull
      public final Constraint<T> getRight() {
         return this.right;
      }

      @Override
      public boolean validate(T t) {
         return this.left.validate((T)t) || this.right.validate((T)t);
      }

      @Nullable
      @Override
      public String getMessage(T t) {
         return !this.left.validate((T)t) && !this.right.validate((T)t) ? "Both " + this.left.getMessage((T)t) + ", and " + this.right.getMessage((T)t) : null;
      }

      @NotNull
      public final Constraint<T> component1() {
         return this.left;
      }

      @NotNull
      public final Constraint<T> component2() {
         return this.right;
      }

      @NotNull
      public final Constraint.Or<T> copy(@NotNull Constraint<? super T> left, @NotNull Constraint<? super T> right) {
         Intrinsics.checkNotNullParameter(left, "left");
         Intrinsics.checkNotNullParameter(right, "right");
         return new Constraint.Or<>(left, right);
      }

      public static Constraint.Or copy$default(Constraint.Or this$0, Constraint left, Constraint right, int mask, Object marker) {
         if ((mask & 1) != 0) {
            left = this$0.left;
         }

         if ((mask & 2) != 0) {
            right = this$0.right;
         }

         return this$0.copy(left, right);
      }

      @NotNull
      @Override
      public String toString() {
         return "Or(left=" + this.left + ", right=" + this.right + ")";
      }

      @Override
      public int hashCode() {
         int result = this.left.hashCode();
         return result * 31 + this.right.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof Constraint.Or otherOr)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.left, otherOr.left) ? false : Intrinsics.areEqual(this.right, otherOr.right);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0004\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u0000*\u0012\b\u0001\u0010\u0001*\u00020\u0002*\b\u0012\u0004\u0012\u0002H\u00010\u00032\b\u0012\u0004\u0012\u0002H\u00010\u0004B\u0015\u0012\u0006\u0010\u0005\u001a\u00028\u0001\u0012\u0006\u0010\u0006\u001a\u00028\u0001\u00a2\u0006\u0002\u0010\u0007J\u000e\u0010\f\u001a\u00028\u0001H\u00c6\u0003\u00a2\u0006\u0002\u0010\tJ\u000e\u0010\r\u001a\u00028\u0001H\u00c6\u0003\u00a2\u0006\u0002\u0010\tJ(\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0005\u001a\u00028\u00012\b\b\u0002\u0010\u0006\u001a\u00028\u0001H\u00c6\u0001\u00a2\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u00d6\u0003J\u0017\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00028\u0001H\u0016\u00a2\u0006\u0002\u0010\u0017J\t\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001J\t\u0010\u001a\u001a\u00020\u0015H\u00d6\u0001R\u0013\u0010\u0005\u001a\u00028\u0001\u00a2\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0006\u001a\u00028\u0001\u00a2\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000b\u0010\t\u00a8\u0006\u001b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/common/bus/Constraint$Range;",
            "T",
            "",
            "",
            "Lcom/bosch/ebike/diagnostic/common/bus/Constraint;",
            "lowerLimit",
            "upperLimit",
            "(Ljava/lang/Number;Ljava/lang/Number;)V",
            "getLowerLimit",
            "()Ljava/lang/Number;",
            "Ljava/lang/Number;",
            "getUpperLimit",
            "component1",
            "component2",
            "copy",
            "(Ljava/lang/Number;Ljava/lang/Number;)Lcom/bosch/ebike/diagnostic/common/bus/Constraint$Range;",
            "equals",
            "",
            "other",
            "",
            "getMessage",
            "",
            "t",
            "(Ljava/lang/Number;)Ljava/lang/String;",
            "hashCode",
            "",
            "toString",
            "eds-common-bus"
      }
   )
   public static final class Range<T extends Number & Comparable<? super T>> extends Constraint<T> {
      @NotNull
      private final T lowerLimit;
      @NotNull
      private final T upperLimit;

      public Range(@NotNull T lowerLimit, @NotNull T upperLimit) {
         super();
         Intrinsics.checkNotNullParameter(lowerLimit, "lowerLimit");
         Intrinsics.checkNotNullParameter(upperLimit, "upperLimit");
         this.lowerLimit = (T)lowerLimit;
         this.upperLimit = (T)upperLimit;
      }

      @NotNull
      public final T getLowerLimit() {
         return this.lowerLimit;
      }

      @NotNull
      public final T getUpperLimit() {
         return this.upperLimit;
      }

      @Nullable
      public String getMessage(@NotNull T t) {
         Intrinsics.checkNotNullParameter(t, "t");
         if (((Comparable)t).compareTo(this.lowerLimit) < 0) {
            return t + " < " + this.lowerLimit;
         } else {
            return ((Comparable)t).compareTo(this.upperLimit) > 0 ? t + " > " + this.upperLimit : null;
         }
      }

      @NotNull
      public final T component1() {
         return this.lowerLimit;
      }

      @NotNull
      public final T component2() {
         return this.upperLimit;
      }

      @NotNull
      public final Constraint.Range<T> copy(@NotNull T lowerLimit, @NotNull T upperLimit) {
         Intrinsics.checkNotNullParameter(lowerLimit, "lowerLimit");
         Intrinsics.checkNotNullParameter(upperLimit, "upperLimit");
         return new Constraint.Range((T)lowerLimit, (T)upperLimit);
      }

      public static Constraint.Range copy$default(Constraint.Range this$0, Number lowerLimit, Number upperLimit, int mask, Object marker) {
         if ((mask & 1) != 0) {
            lowerLimit = this$0.lowerLimit;
         }

         if ((mask & 2) != 0) {
            upperLimit = this$0.upperLimit;
         }

         return this$0.copy((Number)lowerLimit, (Number)upperLimit);
      }

      @NotNull
      @Override
      public String toString() {
         return "Range(lowerLimit=" + this.lowerLimit + ", upperLimit=" + this.upperLimit + ")";
      }

      @Override
      public int hashCode() {
         int result = this.lowerLimit.hashCode();
         return result * 31 + this.upperLimit.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof Constraint.Range otherRange)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.lowerLimit, otherRange.lowerLimit) ? false : Intrinsics.areEqual(this.upperLimit, otherRange.upperLimit);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016\u00a8\u0006\u0007",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/common/bus/Constraint$Tautology;",
            "Lcom/bosch/ebike/diagnostic/common/bus/Constraint;",
            "",
            "()V",
            "getMessage",
            "",
            "t",
            "eds-common-bus"
      }
   )
   public static final class Tautology extends Constraint<Object> {
      @NotNull
      public static final Constraint.Tautology INSTANCE = new Constraint.Tautology();

      private Tautology() {
      }

      @Nullable
      @Override
      public String getMessage(@Nullable Object t) {
         return null;
      }
   }
}
