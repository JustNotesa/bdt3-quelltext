package com.bosch.ebike.diagnostic.common.common.either;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 2,
   xi = 48,
   d1 = "\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0004\n\u0002\b\u0002\u001aZ\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0004\"\u0004\b\u0002\u0010\u0003*\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00040\u00012\u001e\u0010\u0005\u001a\u001a\u0012\u0004\u0012\u0002H\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00010\u0006H\u0086\b\u00f8\u0001\u0000\u001a:\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00040\b0\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0004*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00040\u00010\t\u001a:\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00040\b0\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0004*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00040\u00010\n\u001a:\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00040\f0\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0004*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00040\u00010\t\u001a:\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00040\f0\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0004*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00040\u00010\n\u001a!\u0010\r\u001a\u0002H\u000e\"\u0004\b\u0000\u0010\u000e*\u000e\u0012\u0004\u0012\u0002H\u000e\u0012\u0004\u0012\u0002H\u000e0\u0001\u00a2\u0006\u0002\u0010\u000f\u001aP\u0010\u0010\u001a\u00020\u0011\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0004*\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00040\u00012\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00110\u00062\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u00020\u00110\u0006H\u0086\b\u00f8\u0001\u0000\u001a-\u0010\u0014\u001a\u0004\u0018\u0001H\u0004\"\u0004\b\u0000\u0010\u0002\"\b\b\u0001\u0010\u0004*\u00020\u0015*\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00040\u0001\u00a2\u0006\u0002\u0010\u0016\u0082\u0002\u0007\n\u0005\b\u009920\u0001\u00a8\u0006\u0017",
   d2 = {
         "andThenKt",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "LEFT",
         "R",
         "RIGHT",
         "f",
         "Lkotlin/Function1;",
         "flattenAsList",
         "",
         "",
         "Lkotlin/sequences/Sequence;",
         "flattenAsSet",
         "",
         "fromEither",
         "T",
         "(Lcom/bosch/ebike/diagnostic/common/common/either/Either;)Ljava/lang/Object;",
         "handleKt",
         "",
         "onLeft",
         "onRight",
         "nonNegativeOrNull",
         "",
         "(Lcom/bosch/ebike/diagnostic/common/common/either/Either;)Ljava/lang/Number;",
         "eds-common"
   }
)
public final class KEitherUtilsKt {
   @NotNull
   public static final <LEFT, RIGHT, R> Either<LEFT, R> andThenKt(
      @NotNull Either<LEFT, RIGHT> $this$andThenKt, @NotNull Function1<? super RIGHT, ? extends Either<LEFT, R>> f
   ) {
      Intrinsics.checkNotNullParameter($this$andThenKt, "<this>");
      Intrinsics.checkNotNullParameter(f, "f");
      Either result;
      if ($this$andThenKt.isLeft()) {
         result = $this$andThenKt.coerceLeft();
         Intrinsics.checkNotNullExpressionValue(result, "{\n    this.coerceLeft()\n  }");
      } else {
         result = (Either)f.invoke($this$andThenKt.getRight());
      }

      return result;
   }

   public static final <T> T fromEither(@NotNull Either<T, T> $this$fromEither) {
      Intrinsics.checkNotNullParameter($this$fromEither, "<this>");
      return Either.fromEither($this$fromEither);
   }

   @Nullable
   public static final <LEFT, RIGHT extends Number> RIGHT nonNegativeOrNull(@NotNull Either<LEFT, RIGHT> $this$nonNegativeOrNull) {
      Intrinsics.checkNotNullParameter($this$nonNegativeOrNull, "<this>");
      return $this$nonNegativeOrNull.guardOrElse(KEitherUtilsKt::nonNegativeOrNull$lambda$0, null);
   }

   public static final <LEFT, RIGHT> void handleKt(
      @NotNull Either<LEFT, RIGHT> $this$handleKt, @NotNull Function1<? super LEFT, Unit> onLeft, @NotNull Function1<? super RIGHT, Unit> onRight
   ) {
      Intrinsics.checkNotNullParameter($this$handleKt, "<this>");
      Intrinsics.checkNotNullParameter(onLeft, "onLeft");
      Intrinsics.checkNotNullParameter(onRight, "onRight");
      if ($this$handleKt.isLeft()) {
         onLeft.invoke($this$handleKt.getLeft());
      } else {
         onRight.invoke($this$handleKt.getRight());
      }
   }

   @NotNull
   public static final <LEFT, RIGHT> Either<LEFT, List<RIGHT>> flattenAsList(@NotNull Iterable<? extends Either<LEFT, RIGHT>> $this$flattenAsList) {
      Intrinsics.checkNotNullParameter($this$flattenAsList, "<this>");
      List results = new ArrayList();
      Iterable $this$forEach$iv = $this$flattenAsList;

      for (Object element$iv : $this$forEach$iv) {
         Either entry = (Either)element$iv;
         Either $this$handleKt$iv = entry;
         if ($this$handleKt$iv.isLeft()) {
            Object it = $this$handleKt$iv.getLeft();
            Either leftValue = entry.coerceLeft();
            Intrinsics.checkNotNullExpressionValue(leftValue, "entry.coerceLeft()");
            return leftValue;
         }

         Object it = $this$handleKt$iv.getRight();
         results.add(it);
      }

      Either rightValue = Either.right(results);
      Intrinsics.checkNotNullExpressionValue(rightValue, "right(results)");
      return rightValue;
   }

   @NotNull
   public static final <LEFT, RIGHT> Either<LEFT, List<RIGHT>> flattenAsList(@NotNull Sequence<? extends Either<LEFT, RIGHT>> $this$flattenAsList) {
      Intrinsics.checkNotNullParameter($this$flattenAsList, "<this>");
      List results = new ArrayList();
      Sequence $this$forEach$iv = $this$flattenAsList;

      for (java.util.Iterator element$iv$it = $this$forEach$iv.iterator(); element$iv$it.hasNext(); ) {
         Object element$iv = (Object)element$iv$it.next();
         Either entry = (Either)element$iv;
         Either $this$handleKt$iv = entry;
         if ($this$handleKt$iv.isLeft()) {
            Object it = $this$handleKt$iv.getLeft();
            Either leftValue = entry.coerceLeft();
            Intrinsics.checkNotNullExpressionValue(leftValue, "entry.coerceLeft()");
            return leftValue;
         }

         Object it = $this$handleKt$iv.getRight();
         results.add(it);
      }

      Either rightValue = Either.right(results);
      Intrinsics.checkNotNullExpressionValue(rightValue, "right(results)");
      return rightValue;
   }

   @NotNull
   public static final <LEFT, RIGHT> Either<LEFT, Set<RIGHT>> flattenAsSet(@NotNull Iterable<? extends Either<LEFT, RIGHT>> $this$flattenAsSet) {
      Intrinsics.checkNotNullParameter($this$flattenAsSet, "<this>");
      Set results = new LinkedHashSet();
      Iterable $this$forEach$iv = $this$flattenAsSet;

      for (Object element$iv : $this$forEach$iv) {
         Either entry = (Either)element$iv;
         Either $this$handleKt$iv = entry;
         if ($this$handleKt$iv.isLeft()) {
            Object it = $this$handleKt$iv.getLeft();
            Either leftValue = entry.coerceLeft();
            Intrinsics.checkNotNullExpressionValue(leftValue, "entry.coerceLeft()");
            return leftValue;
         }

         Object it = $this$handleKt$iv.getRight();
         results.add(it);
      }

      Either rightValue = Either.right(results);
      Intrinsics.checkNotNullExpressionValue(rightValue, "right(results)");
      return rightValue;
   }

   @NotNull
   public static final <LEFT, RIGHT> Either<LEFT, Set<RIGHT>> flattenAsSet(@NotNull Sequence<? extends Either<LEFT, RIGHT>> $this$flattenAsSet) {
      Intrinsics.checkNotNullParameter($this$flattenAsSet, "<this>");
      Set results = new LinkedHashSet();
      Sequence $this$forEach$iv = $this$flattenAsSet;

      for (java.util.Iterator element$iv$it = $this$forEach$iv.iterator(); element$iv$it.hasNext(); ) {
         Object element$iv = (Object)element$iv$it.next();
         Either entry = (Either)element$iv;
         Either $this$handleKt$iv = entry;
         if ($this$handleKt$iv.isLeft()) {
            Object it = $this$handleKt$iv.getLeft();
            Either leftValue = entry.coerceLeft();
            Intrinsics.checkNotNullExpressionValue(leftValue, "entry.coerceLeft()");
            return leftValue;
         }

         Object it = $this$handleKt$iv.getRight();
         results.add(it);
      }

      Either rightValue = Either.right(results);
      Intrinsics.checkNotNullExpressionValue(rightValue, "right(results)");
      return rightValue;
   }

   private static final boolean nonNegativeOrNull$lambda$0(Number it) {
      return it.doubleValue() >= 0.0;
   }
}
