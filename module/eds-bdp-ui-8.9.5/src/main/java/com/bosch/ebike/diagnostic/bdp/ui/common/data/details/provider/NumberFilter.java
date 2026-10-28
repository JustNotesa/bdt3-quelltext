package com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0004\n\u0000\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u0001H\u0005\u0012\u0004\u0012\u00020\u00060\u0004\"\b\b\u0000\u0010\u0005*\u00020\u0007\u00a8\u0006\b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/NumberFilter;",
         "",
         "()V",
         "getNegativeFilter",
         "Lkotlin/Function1;",
         "N",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/FilterResult;",
         "",
         "eds-bdp-ui"
   }
)
public final class NumberFilter {
   @NotNull
   public final <N extends Number> Function1<N, FilterResult> getNegativeFilter() {
      return NumberFilter.getNegativeFilter$1.INSTANCE;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0004\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u0001H\u0002H\n\u00a2\u0006\u0004\b\u0005\u0010\u0006",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/FilterResult;",
            "N",
            "",
            "it",
            "invoke",
            "(Ljava/lang/Number;)Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/FilterResult;"
      }
   )
   static final class getNegativeFilter$1<N extends Number> extends Lambda<FilterResult> implements Function1<N, FilterResult> {
      public static final NumberFilter.getNegativeFilter$1 INSTANCE = new NumberFilter.getNegativeFilter$1();

      getNegativeFilter$1() {
         super(1);
      }

      @NotNull
      public final FilterResult invoke(@Nullable N it) {
         return it != null && !(it.doubleValue() < 0.0) ? FilterResult.PASSED : FilterResult.NOT_AVAILABLE;
      }
   }
}
