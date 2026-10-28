package com.bosch.ebike.diagnostic.bdp.ui.data.details.provider;

import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BdDetailsIdSuffix;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId;
import javafx.beans.binding.StringBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003B[\b\u0000\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00018\u0000\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u000e\u00a2\u0006\u0002\u0010\u0012R\u001d\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0015\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\r\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u000f\u001a\u00020\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0011\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0015\u0010\b\u001a\u0004\u0018\u00018\u0000\u00a2\u0006\n\n\u0002\u0010\"\u001a\u0004\b \u0010!\u00a8\u0006#",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailInfoNew;",
         "T",
         "S",
         "",
         "detailId",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
         "label",
         "Ljavafx/beans/binding/StringBinding;",
         "value",
         "converter",
         "Lkotlin/Function1;",
         "unitHint",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/UnitHint;",
         "id",
         "",
         "idSuffix",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/BdDetailsIdSuffix;",
         "numberFormat",
         "(Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;Ljavafx/beans/binding/StringBinding;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/UnitHint;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/BdDetailsIdSuffix;Ljava/lang/String;)V",
         "getConverter",
         "()Lkotlin/jvm/functions/Function1;",
         "getDetailId",
         "()Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
         "getId",
         "()Ljava/lang/String;",
         "getIdSuffix",
         "()Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/BdDetailsIdSuffix;",
         "getLabel",
         "()Ljavafx/beans/binding/StringBinding;",
         "getNumberFormat",
         "getUnitHint",
         "()Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/UnitHint;",
         "getValue",
         "()Ljava/lang/Object;",
         "Ljava/lang/Object;",
         "bdp-ui"
   }
)
public final class BdDetailInfoNew<T, S> {
   @NotNull
   private final DiagnosticDetailId<?> detailId;
   @NotNull
   private final StringBinding label;
   @Nullable
   private final T value;
   @NotNull
   private final Function1<T, S> converter;
   @Nullable
   private final UnitHint unitHint;
   @NotNull
   private final String id;
   @NotNull
   private final BdDetailsIdSuffix idSuffix;
   @NotNull
   private final String numberFormat;

   public BdDetailInfoNew(
      @NotNull DiagnosticDetailId<?> detailId,
      @NotNull StringBinding label,
      @Nullable T value,
      @NotNull Function1<? super T, ? extends S> converter,
      @Nullable UnitHint unitHint,
      @NotNull String id,
      @NotNull BdDetailsIdSuffix idSuffix,
      @NotNull String numberFormat
   ) {
      super();
      Intrinsics.checkNotNullParameter(detailId, "detailId");
      Intrinsics.checkNotNullParameter(label, "label");
      Intrinsics.checkNotNullParameter(converter, "converter");
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(idSuffix, "idSuffix");
      Intrinsics.checkNotNullParameter(numberFormat, "numberFormat");
      this.detailId = detailId;
      this.label = label;
      this.value = (T)value;
      // Kotlin: Function1<in T, out S> ist in Java Function1<? super T, ? extends S> - Zuweisung per Cast
      this.converter = (Function1<T, S>)(Object)converter;
      this.unitHint = unitHint;
      this.id = id;
      this.idSuffix = idSuffix;
      this.numberFormat = numberFormat;
   }

   @NotNull
   public final DiagnosticDetailId<?> getDetailId() {
      return this.detailId;
   }

   @NotNull
   public final StringBinding getLabel() {
      return this.label;
   }

   @Nullable
   public final T getValue() {
      return this.value;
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
   public final String getNumberFormat() {
      return this.numberFormat;
   }
}
