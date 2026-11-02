package com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider;

import com.bosch.ebike.diagnostic.bdp.ui.data.details.provider.UnitHint;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.function.Predicate;
import javafx.beans.binding.StringBinding;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000J\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u001b\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003B\u00b9\u0001\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0007\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0014\u0010\u0010\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\u00110\t\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0014\u0012\u000e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0014\u0012\u0010\u0010\u0016\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0017\u0012\u0006\u0010\u0018\u001a\u00020\r\u0012\u0010\u0010\u0019\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0017\u00a2\u0006\u0002\u0010\u001aR\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR$\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00078\u0006X\u0087\u0004\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001f\u0010\u0010\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\u00110\t\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001cR\u001b\u0010\u0016\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0017\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u001b\u0010\u0019\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0017\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010#R\u0011\u0010\f\u001a\u00020\r\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u0018\u001a\u00020\r\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010&R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010*R\u0019\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0014\u00a2\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0019\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0014\u00a2\u0006\b\n\u0000\u001a\u0004\b1\u0010.\u00a8\u00062",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/BdDetailInfo;",
         "T",
         "S",
         "",
         "label",
         "Ljavafx/beans/binding/StringBinding;",
         "dataPoint",
         "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
         "converter",
         "Lkotlin/Function1;",
         "unitHint",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/UnitHint;",
         "id",
         "",
         "idSuffix",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/BdDetailsIdSuffix;",
         "globalStateFilter",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/FilterResult;",
         "tooltip",
         "tooltipVisibility",
         "Ljava/util/function/Predicate;",
         "visibility",
         "globalStateFilterDependencies",
         "",
         "numberFormat",
         "globalVisibilityDependencies",
         "(Ljavafx/beans/binding/StringBinding;Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;Lkotlin/jvm/functions/Function1;Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/UnitHint;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/BdDetailsIdSuffix;Lkotlin/jvm/functions/Function1;Ljavafx/beans/binding/StringBinding;Ljava/util/function/Predicate;Ljava/util/function/Predicate;Ljava/util/Set;Ljava/lang/String;Ljava/util/Set;)V",
         "getConverter",
         "()Lkotlin/jvm/functions/Function1;",
         "getDataPoint$annotations",
         "()V",
         "getDataPoint",
         "()Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
         "getGlobalStateFilter",
         "getGlobalStateFilterDependencies",
         "()Ljava/util/Set;",
         "getGlobalVisibilityDependencies",
         "getId",
         "()Ljava/lang/String;",
         "getIdSuffix",
         "()Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/BdDetailsIdSuffix;",
         "getLabel",
         "()Ljavafx/beans/binding/StringBinding;",
         "getNumberFormat",
         "getTooltip",
         "getTooltipVisibility",
         "()Ljava/util/function/Predicate;",
         "getUnitHint",
         "()Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/UnitHint;",
         "getVisibility",
         "eds-bdp-ui"
   }
)
public final class BdDetailInfo<T, S> {
   @NotNull
   private final StringBinding label;
   /** @deprecated */
   @Nullable
   private final DataPoint<T> dataPoint;
   @NotNull
   private final Function1<T, S> converter;
   @Nullable
   private final UnitHint unitHint;
   @NotNull
   private final String id;
   @NotNull
   private final BdDetailsIdSuffix idSuffix;
   @NotNull
   private final Function1<T, FilterResult> globalStateFilter;
   @Nullable
   private final StringBinding tooltip;
   @NotNull
   private final Predicate<T> tooltipVisibility;
   @NotNull
   private final Predicate<T> visibility;
   @NotNull
   private final String numberFormat;
   @NotNull
   private final Set<DataPoint<?>> globalStateFilterDependencies;
   @NotNull
   private final Set<DataPoint<?>> globalVisibilityDependencies;

   public BdDetailInfo(
      @NotNull StringBinding label,
      @Nullable DataPoint<T> dataPoint,
      @NotNull Function1<? super T, ? extends S> converter,
      @Nullable UnitHint unitHint,
      @NotNull String id,
      @NotNull BdDetailsIdSuffix idSuffix,
      @NotNull Function1<? super T, ? extends FilterResult> globalStateFilter,
      @Nullable StringBinding tooltip,
      @NotNull Predicate<T> tooltipVisibility,
      @NotNull Predicate<T> visibility,
      @NotNull Set<? extends DataPoint<?>> globalStateFilterDependencies,
      @NotNull String numberFormat,
      @NotNull Set<? extends DataPoint<?>> globalVisibilityDependencies
   ) {
      super();
      Intrinsics.checkNotNullParameter(label, "label");
      Intrinsics.checkNotNullParameter(converter, "converter");
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(idSuffix, "idSuffix");
      Intrinsics.checkNotNullParameter(globalStateFilter, "globalStateFilter");
      Intrinsics.checkNotNullParameter(tooltipVisibility, "tooltipVisibility");
      Intrinsics.checkNotNullParameter(visibility, "visibility");
      Intrinsics.checkNotNullParameter(globalStateFilterDependencies, "globalStateFilterDependencies");
      Intrinsics.checkNotNullParameter(numberFormat, "numberFormat");
      Intrinsics.checkNotNullParameter(globalVisibilityDependencies, "globalVisibilityDependencies");
      this.label = label;
      this.dataPoint = dataPoint;
      this.converter = (Function1)converter;
      this.unitHint = unitHint;
      this.id = id;
      this.idSuffix = idSuffix;
      this.globalStateFilter = (Function1)globalStateFilter;
      this.tooltip = tooltip;
      this.tooltipVisibility = tooltipVisibility;
      this.visibility = visibility;
      this.numberFormat = numberFormat;
      Set dependenciesValue = Collections.unmodifiableSet(new HashSet<>(globalStateFilterDependencies));
      Intrinsics.checkNotNullExpressionValue(dependenciesValue, "unmodifiableSet(HashSet(\u2026StateFilterDependencies))");
      this.globalStateFilterDependencies = dependenciesValue;
      dependenciesValue = Collections.unmodifiableSet(new HashSet<>(globalVisibilityDependencies));
      Intrinsics.checkNotNullExpressionValue(dependenciesValue, "unmodifiableSet(HashSet(\u2026lVisibilityDependencies))");
      this.globalVisibilityDependencies = dependenciesValue;
   }

   @NotNull
   public final StringBinding getLabel() {
      return this.label;
   }

   /** @deprecated */
   @Nullable
   public final DataPoint<T> getDataPoint() {
      return this.dataPoint;
   }

   /** @deprecated */
   @Deprecated(message = "Don't use for anything but BES3!")
   public static void getDataPoint$annotations() {
   }

   @NotNull
   public final Function1<T, S> getConverter() {
      return this.converter;
   }

   @Nullable
   public final UnitHint getUnitHint() {
      return this.unitHint;
   }

   @NotNull
   public final String getId() {
      return this.id;
   }

   @NotNull
   public final BdDetailsIdSuffix getIdSuffix() {
      return this.idSuffix;
   }

   @NotNull
   public final Function1<T, FilterResult> getGlobalStateFilter() {
      return this.globalStateFilter;
   }

   @Nullable
   public final StringBinding getTooltip() {
      return this.tooltip;
   }

   @NotNull
   public final Predicate<T> getTooltipVisibility() {
      return this.tooltipVisibility;
   }

   @NotNull
   public final Predicate<T> getVisibility() {
      return this.visibility;
   }

   @NotNull
   public final String getNumberFormat() {
      return this.numberFormat;
   }

   @NotNull
   public final Set<DataPoint<?>> getGlobalStateFilterDependencies() {
      return this.globalStateFilterDependencies;
   }

   @NotNull
   public final Set<DataPoint<?>> getGlobalVisibilityDependencies() {
      return this.globalVisibilityDependencies;
   }
}
