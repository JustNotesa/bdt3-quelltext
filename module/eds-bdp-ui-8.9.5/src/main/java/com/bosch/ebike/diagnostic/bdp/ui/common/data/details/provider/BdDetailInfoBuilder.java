package com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider;

import com.bosch.ebike.diagnostic.bdp.ui.data.details.provider.UnitHint;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.feature.common.detail.NamedDetailId;
import java.util.Set;
import java.util.function.Predicate;
import javafx.beans.binding.StringBinding;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinbruecke.KotlinBruecke;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\\\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 1*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003:\u00011B;\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\t\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000b\u00a2\u0006\u0002\u0010\fJ\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001fJ,\u0010 \u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u0002H!0\u0000\"\u0004\b\u0002\u0010!2\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u0002H!0\u000bJ&\u0010#\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u00002\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00050\u000bJ,\u0010$\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u0002H!0\u0000\"\u0004\b\u0002\u0010!2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u0002H!0\u000bJ&\u0010%\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u00002\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u000bJ:\u0010&\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0014\u0010\u000f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\u00100\u000b2\u0010\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\u0012J\u001a\u0010'\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u0006\u001a\u00020\u0007J\u001e\u0010(\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\tJ\u001a\u0010)\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010*\u001a\u00020+J\u001a\u0010,\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u0014\u001a\u00020\u0015J\u001a\u0010-\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u0017\u001a\u00020\u0007J,\u0010.\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\b\u0010\u0018\u001a\u0004\u0018\u00010\u00052\u000e\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u001aJ\u001c\u0010/\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cJ4\u00100\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u000e\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u001a2\u0010\u0010\u0013\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\u0012R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\t8\u0002X\u0083\u0004\u00a2\u0006\b\n\u0000\u0012\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\u00100\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0018\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\u0012X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0018\u0010\u0013\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\u0012X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0014\u001a\n \u0016*\u0004\u0018\u00010\u00150\u0015X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u001aX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u001aX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u00062",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/BdDetailInfoBuilder;",
         "T",
         "S",
         "",
         "label",
         "Ljavafx/beans/binding/StringBinding;",
         "id",
         "",
         "dataPoint",
         "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
         "converter",
         "Lkotlin/Function1;",
         "(Ljavafx/beans/binding/StringBinding;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;Lkotlin/jvm/functions/Function1;)V",
         "getDataPoint$annotations",
         "()V",
         "globalStateFilter",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/FilterResult;",
         "globalStateFilterDependencies",
         "",
         "globalVisibilityDependencies",
         "idSuffix",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/BdDetailsIdSuffix;",
         "kotlin.jvm.PlatformType",
         "numberFormat",
         "tooltip",
         "tooltipVisibility",
         "Ljava/util/function/Predicate;",
         "unitHint",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/UnitHint;",
         "visibility",
         "build",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/BdDetailInfo;",
         "chainConverter",
         "S1",
         "newConverter",
         "chainConverterBinding",
         "setConverter",
         "setConverterBinding",
         "setGlobalStateFilter",
         "setId",
         "setIdFromDataPoint",
         "setIdFromDetailId",
         "detailId",
         "Lcom/bosch/ebike/diagnostic/feature/common/detail/NamedDetailId;",
         "setIdSuffix",
         "setNumberFormat",
         "setTooltip",
         "setUnitHint",
         "setVisibility",
         "Companion",
         "eds-bdp-ui"
   }
)
public final class BdDetailInfoBuilder<T, S> {
   @NotNull
   public static final BdDetailInfoBuilder.Companion Companion = new BdDetailInfoBuilder.Companion(null);
   @NotNull
   private final StringBinding label;
   @NotNull
   private String id;
   /** @deprecated */
   @Nullable
   private final DataPoint<T> dataPoint;
   @NotNull
   private Function1<? super T, ? extends S> converter;
   @Nullable
   private UnitHint unitHint;
   private BdDetailsIdSuffix idSuffix;
   @NotNull
   private Function1<? super T, ? extends FilterResult> globalStateFilter;
   @NotNull
   private Set<? extends DataPoint<?>> globalStateFilterDependencies;
   @NotNull
   private Set<? extends DataPoint<?>> globalVisibilityDependencies;
   @Nullable
   private StringBinding tooltip;
   @NotNull
   private Predicate<T> tooltipVisibility;
   @NotNull
   private Predicate<T> visibility;
   @NotNull
   private String numberFormat;

   private BdDetailInfoBuilder(StringBinding label, String id, DataPoint<T> dataPoint, Function1<? super T, ? extends S> converter) {
      this.label = label;
      this.id = id;
      this.dataPoint = dataPoint;
      this.converter = converter;
      this.idSuffix = BdDetailsIdSuffix.EMPTY;
      this.globalStateFilter = BdDetailInfoBuilder.globalStateFilter$1.INSTANCE;
      this.globalStateFilterDependencies = SetsKt.emptySet();
      this.globalVisibilityDependencies = SetsKt.emptySet();
      this.tooltipVisibility = BdDetailInfoBuilder::tooltipVisibility$lambda$0;
      this.visibility = BdDetailInfoBuilder::visibility$lambda$1;
      this.numberFormat = "#0.##";
   }

   /** @deprecated */
   @Deprecated(message = "Don't use for anything but BES3!")
   private static void getDataPoint$annotations() {
   }

   @NotNull
   public final <S1> BdDetailInfoBuilder<T, S1> setConverter(@NotNull Function1<? super T, ? extends S1> converter) {
      Intrinsics.checkNotNullParameter(converter, "converter");
      Intrinsics.checkNotNull(
         this,
         "null cannot be cast to non-null type com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BdDetailInfoBuilder<T of com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BdDetailInfoBuilder, S1 of com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BdDetailInfoBuilder.setConverter>"
      );
      BdDetailInfoBuilder result = this;
      result.converter = converter;
      return result;
   }

   @NotNull
   public final BdDetailInfoBuilder<T, String> setConverterBinding(@NotNull Function1<? super T, ? extends StringBinding> converter) {
      Intrinsics.checkNotNullParameter(converter, "converter");
      Intrinsics.checkNotNull(
         this,
         "null cannot be cast to non-null type com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BdDetailInfoBuilder<T of com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BdDetailInfoBuilder, kotlin.String>"
      );
      BdDetailInfoBuilder result = this;
      result.converter = (Function1<? super T, ? extends S>)(new BdDetailInfoBuilder.setConverterBinding$1<>(converter));
      return result;
   }

   @NotNull
   public final <S1> BdDetailInfoBuilder<T, S1> chainConverter(@NotNull Function1<? super S, ? extends S1> newConverter) {
      Intrinsics.checkNotNullParameter(newConverter, "newConverter");
      Function1 oldConverter = this.converter;
      Intrinsics.checkNotNull(
         this,
         "null cannot be cast to non-null type com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BdDetailInfoBuilder<T of com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BdDetailInfoBuilder, S1 of com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BdDetailInfoBuilder.chainConverter>"
      );
      BdDetailInfoBuilder result = this;
      result.converter = (Function1<? super T, ? extends S>)(new BdDetailInfoBuilder.chainConverter$1<>(newConverter, oldConverter));
      return result;
   }

   @NotNull
   public final BdDetailInfoBuilder<T, String> chainConverterBinding(@NotNull Function1<? super S, ? extends StringBinding> newConverter) {
      Intrinsics.checkNotNullParameter(newConverter, "newConverter");
      Function1 oldConverter = this.converter;
      Intrinsics.checkNotNull(
         this,
         "null cannot be cast to non-null type com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BdDetailInfoBuilder<T of com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BdDetailInfoBuilder, kotlin.String>"
      );
      BdDetailInfoBuilder result = this;
      result.converter = new BdDetailInfoBuilder.chainConverterBinding$1<>(newConverter, oldConverter);
      return result;
   }

   @NotNull
   public final BdDetailInfoBuilder<T, S> setUnitHint(@Nullable UnitHint unitHint) {
      this.unitHint = unitHint;
      return this;
   }

   @NotNull
   public final BdDetailInfoBuilder<T, S> setId(@NotNull String id) {
      Intrinsics.checkNotNullParameter(id, "id");
      this.id = id;
      return this;
   }

   @NotNull
   public final BdDetailInfoBuilder<T, S> setIdFromDataPoint(@NotNull DataPoint<?> dataPoint) {
      Intrinsics.checkNotNullParameter(dataPoint, "dataPoint");
      this.id = BdDetailInfoBuilder.Companion.access$getId(Companion, dataPoint);
      return this;
   }

   @NotNull
   public final BdDetailInfoBuilder<T, S> setIdFromDetailId(@NotNull NamedDetailId detailId) {
      Intrinsics.checkNotNullParameter(detailId, "detailId");
      this.id = detailId.getName();
      return this;
   }

   @NotNull
   public final BdDetailInfoBuilder<T, S> setIdSuffix(@NotNull BdDetailsIdSuffix idSuffix) {
      Intrinsics.checkNotNullParameter(idSuffix, "idSuffix");
      this.idSuffix = idSuffix;
      return this;
   }

   @NotNull
   public final BdDetailInfoBuilder<T, S> setGlobalStateFilter(
      @NotNull Function1<? super T, ? extends FilterResult> globalStateFilter, @NotNull Set<? extends DataPoint<?>> globalStateFilterDependencies
   ) {
      Intrinsics.checkNotNullParameter(globalStateFilter, "globalStateFilter");
      Intrinsics.checkNotNullParameter(globalStateFilterDependencies, "globalStateFilterDependencies");
      this.globalStateFilter = globalStateFilter;
      this.globalStateFilterDependencies = globalStateFilterDependencies;
      return this;
   }

   @NotNull
   public final BdDetailInfoBuilder<T, S> setTooltip(@Nullable StringBinding tooltip, @NotNull Predicate<T> visibility) {
      Intrinsics.checkNotNullParameter(visibility, "visibility");
      this.tooltip = tooltip;
      this.tooltipVisibility = visibility;
      return this;
   }

   @NotNull
   public final BdDetailInfoBuilder<T, S> setVisibility(@NotNull Predicate<T> visibility, @NotNull Set<? extends DataPoint<?>> globalVisibilityDependencies) {
      Intrinsics.checkNotNullParameter(visibility, "visibility");
      Intrinsics.checkNotNullParameter(globalVisibilityDependencies, "globalVisibilityDependencies");
      this.visibility = visibility;
      this.globalVisibilityDependencies = globalVisibilityDependencies;
      return this;
   }

   @NotNull
   public final BdDetailInfoBuilder<T, S> setNumberFormat(@NotNull String numberFormat) {
      Intrinsics.checkNotNullParameter(numberFormat, "numberFormat");
      this.numberFormat = numberFormat;
      return this;
   }

   @NotNull
   public final BdDetailInfo<T, S> build() {
      StringBinding var10002 = this.label;
      DataPoint var10003 = this.dataPoint;
      Function1 var10004 = this.converter;
      UnitHint var10005 = this.unitHint;
      String var10006 = this.id;
      BdDetailsIdSuffix var10007 = this.idSuffix;
      Intrinsics.checkNotNullExpressionValue(this.idSuffix, "idSuffix");
      return new BdDetailInfo<>(
         var10002,
         var10003,
         var10004,
         var10005,
         var10006,
         var10007,
         this.globalStateFilter,
         this.tooltip,
         this.tooltipVisibility,
         this.visibility,
         this.globalStateFilterDependencies,
         this.numberFormat,
         this.globalVisibilityDependencies
      );
   }

   private static final boolean tooltipVisibility$lambda$0(Object it) {
      return false;
   }

   private static final boolean visibility$lambda$1(Object it) {
      return true;
   }

   @JvmStatic
   @NotNull
   public static final <T> BdDetailInfo<T, T> simple(@NotNull StringBinding label, @NotNull DataPoint<T> dataPoint) {
      return Companion.simple(label, dataPoint);
   }

   @JvmStatic
   @NotNull
   public static final <T> BdDetailInfoBuilder<T, T> create(@NotNull StringBinding label, @Nullable DataPoint<T> dataPoint) {
      return Companion.create(label, dataPoint);
   }

   @JvmStatic
   @NotNull
   public static final <T> BdDetailInfoBuilder<T, T> create(@NotNull StringBinding label) {
      return Companion.create(label);
   }

   public BdDetailInfoBuilder(StringBinding label, String id, DataPoint dataPoint, Function1 converter, DefaultConstructorMarker $constructor_marker) {
      this(label, id, dataPoint, converter);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\"\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u0002H\u00050\u0004\"\u0004\b\u0002\u0010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007JW\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u0002H\t0\b\"\u0004\b\u0002\u0010\u0005\"\u0004\b\u0003\u0010\t2\u0006\u0010\u0006\u001a\u00020\u00072/\u0010\n\u001a+\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u0002H\u00050\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u0002H\t0\u00040\u000b\u00a2\u0006\u0002\b\fJ2\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u0002H\u00050\u0004\"\u0004\b\u0002\u0010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u0002H\u0005\u0018\u00010\u000eH\u0007J0\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u0002H\u00050\b\"\u0004\b\u0002\u0010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\u00050\u000eH\u0007J\u0010\u0010\u0010\u001a\u00020\u0011*\u0006\u0012\u0002\b\u00030\u000eH\u0002\u00a8\u0006\u0012",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/BdDetailInfoBuilder$Companion;",
            "",
            "()V",
            "create",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/BdDetailInfoBuilder;",
            "T",
            "label",
            "Ljavafx/beans/binding/StringBinding;",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/BdDetailInfo;",
            "S",
            "builder",
            "Lkotlin/Function1;",
            "Lkotlin/ExtensionFunctionType;",
            "dataPoint",
            "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
            "simple",
            "getId",
            "",
            "eds-bdp-ui"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      private final String getId(DataPoint<?> $this$getId) {
         String var10000 = $this$getId.getBaseAddress().getPath();
         Intrinsics.checkNotNullExpressionValue(var10000, "baseAddress.path");
         return KotlinBruecke.StringsKt_replace$default(var10000, "/", "", false, 4, null);
      }

      @JvmStatic
      @NotNull
      public final <T> BdDetailInfo<T, T> simple(@NotNull StringBinding label, @NotNull DataPoint<T> dataPoint) {
         Intrinsics.checkNotNullParameter(label, "label");
         Intrinsics.checkNotNullParameter(dataPoint, "dataPoint");
         return new BdDetailInfoBuilder<T, T>(label, this.getId(dataPoint), dataPoint, BdDetailInfoBuilder.Companion.simple$1.INSTANCE, null).build();
      }

      @JvmStatic
      @NotNull
      public final <T> BdDetailInfoBuilder<T, T> create(@NotNull StringBinding label, @Nullable DataPoint<T> dataPoint) {
         BdDetailInfoBuilder var10000;
         String var10003;
         label11: {
            Intrinsics.checkNotNullParameter(label, "label");

            if (dataPoint != null) {
               var10003 = this.getId(dataPoint);
               if (var10003 != null) {
                  break label11;
               }
            }

            var10003 = "";
         }

         var10000 = new BdDetailInfoBuilder(label, var10003, dataPoint, BdDetailInfoBuilder.Companion.create$1.INSTANCE, null);
         return var10000;
      }

      @JvmStatic
      @NotNull
      public final <T> BdDetailInfoBuilder<T, T> create(@NotNull StringBinding label) {
         Intrinsics.checkNotNullParameter(label, "label");
         return this.create(label, (DataPoint<T>)null);
      }

      @NotNull
      public final <T, S> BdDetailInfo<T, S> create(
         @NotNull StringBinding label, @NotNull Function1<? super BdDetailInfoBuilder<T, T>, BdDetailInfoBuilder<T, S>> builder
      ) {
         Intrinsics.checkNotNullParameter(label, "label");
         Intrinsics.checkNotNullParameter(builder, "builder");
         return ((BdDetailInfoBuilder)builder.invoke(this.create(label))).build();
      }

      public static final String access$getId(BdDetailInfoBuilder.Companion $this, DataPoint $receiver) {
         return $this.getId($receiver);
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\u0004\n\u0002\b\u0006\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0001H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
         d2 = {"<anonymous>", "T", "S", "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/Object;"}
      )
      static final class create$1<T> extends Lambda implements Function1<T, T> {
         public static final BdDetailInfoBuilder.Companion.create$1 INSTANCE = new BdDetailInfoBuilder.Companion.create$1();

         create$1() {
            super(1);
         }

         @Override
         public final T invoke(T it) {
            return (T)it;
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\u0004\n\u0002\b\u0006\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0001H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
         d2 = {"<anonymous>", "T", "S", "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/Object;"}
      )
      static final class simple$1<T> extends Lambda implements Function1<T, T> {
         public static final BdDetailInfoBuilder.Companion.simple$1 INSTANCE = new BdDetailInfoBuilder.Companion.simple$1();

         simple$1() {
            super(1);
         }

         @Override
         public final T invoke(T it) {
            return (T)it;
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0004\n\u0002\b\u0007\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\u0002\"\u0004\b\u0002\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\n\u00a2\u0006\u0004\b\u0005\u0010\u0006",
      d2 = {"<anonymous>", "S1", "T", "S", "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/Object;"}
   )
   static final class chainConverter$1<T, S1, S> extends Lambda implements Function1<T, S1> {
      final Function1<S, S1> $newConverter;
      final Function1<T, S> $oldConverter;

      chainConverter$1(Function1<? super S, ? extends S1> $newConverter, Function1<? super T, ? extends S> $oldConverter) {
         super(1);
         this.$newConverter = $newConverter;
         this.$oldConverter = $oldConverter;
      }

      @Override
      public final S1 invoke(T it) {
         return this.$newConverter.invoke(this.$oldConverter.invoke((T)it));
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001\"\u0004\b\u0000\u0010\u0003\"\u0004\b\u0001\u0010\u00042\u0006\u0010\u0005\u001a\u0002H\u0003H\n\u00a2\u0006\u0004\b\u0006\u0010\u0007",
      d2 = {"<anonymous>", "", "kotlin.jvm.PlatformType", "T", "S", "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/String;"}
   )
   static final class chainConverterBinding$1<T, S> extends Lambda implements Function1<T, String> {
      final Function1<S, StringBinding> $newConverter;
      final Function1<T, S> $oldConverter;

      chainConverterBinding$1(Function1<? super S, ? extends StringBinding> $newConverter, Function1<? super T, ? extends S> $oldConverter) {
         super(1);
         this.$newConverter = $newConverter;
         this.$oldConverter = $oldConverter;
      }

      public final String invoke(T it) {
         return this.$newConverter.invoke(this.$oldConverter.invoke((T)it)).get();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\b\u0010\u0004\u001a\u0004\u0018\u0001H\u0002H\n\u00a2\u0006\u0004\b\u0005\u0010\u0006",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/FilterResult;",
            "T",
            "S",
            "it",
            "invoke",
            "(Ljava/lang/Object;)Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/FilterResult;"
      }
   )
   static final class globalStateFilter$1<T> extends Lambda implements Function1<T, FilterResult> {
      public static final BdDetailInfoBuilder.globalStateFilter$1 INSTANCE = new BdDetailInfoBuilder.globalStateFilter$1();

      globalStateFilter$1() {
         super(1);
      }

      @NotNull
      public final FilterResult invoke(@Nullable T it) {
         return FilterResult.PASSED;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001\"\u0004\b\u0000\u0010\u0003\"\u0004\b\u0001\u0010\u00042\u0006\u0010\u0005\u001a\u0002H\u0003H\n\u00a2\u0006\u0004\b\u0006\u0010\u0007",
      d2 = {"<anonymous>", "", "kotlin.jvm.PlatformType", "T", "S", "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/String;"}
   )
   static final class setConverterBinding$1<T> extends Lambda implements Function1<T, String> {
      final Function1<T, StringBinding> $converter;

      setConverterBinding$1(Function1<? super T, ? extends StringBinding> $converter) {
         super(1);
         this.$converter = $converter;
      }

      public final String invoke(T it) {
         return this.$converter.invoke((T)it).get();
      }
   }
}
