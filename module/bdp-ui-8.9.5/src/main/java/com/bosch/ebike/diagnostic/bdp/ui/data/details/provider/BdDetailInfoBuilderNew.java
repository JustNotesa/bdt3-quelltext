package com.bosch.ebike.diagnostic.bdp.ui.data.details.provider;

import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BdDetailsIdSuffix;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId;
import javafx.beans.binding.StringBinding;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000B\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 !*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003:\u0001!B9\b\u0002\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00018\u0000\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\n\u00a2\u0006\u0002\u0010\u000bJ\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0016J,\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u0002H\u00180\u0000\"\u0004\b\u0002\u0010\u00182\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u0002H\u00180\nJ&\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\r0\u00002\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00070\nJ,\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u0002H\u00180\u0000\"\u0004\b\u0002\u0010\u00182\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u0002H\u00180\nJ&\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\r0\u00002\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\nJ\u001a\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\f\u001a\u00020\rJ\u001a\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u000e\u001a\u00020\u000fJ\u001a\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u0011\u001a\u00020\rJ\u001c\u0010 \u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0012\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u0004\u0018\u00018\u0000X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0014\u00a8\u0006\"",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailInfoBuilderNew;",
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
         "(Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;Ljavafx/beans/binding/StringBinding;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V",
         "id",
         "",
         "idSuffix",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/BdDetailsIdSuffix;",
         "kotlin.jvm.PlatformType",
         "numberFormat",
         "unitHint",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/UnitHint;",
         "Ljava/lang/Object;",
         "build",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailInfoNew;",
         "chainConverter",
         "S1",
         "newConverter",
         "chainConverterBinding",
         "setConverter",
         "setConverterBinding",
         "setId",
         "setIdSuffix",
         "setNumberFormat",
         "setUnitHint",
         "Companion",
         "bdp-ui"
   }
)
@ExperimentalUnsignedTypes
public final class BdDetailInfoBuilderNew<T, S> {
   @NotNull
   public static final BdDetailInfoBuilderNew.Companion Companion = new BdDetailInfoBuilderNew.Companion(null);
   @NotNull
   private final DiagnosticDetailId<?> detailId;
   @NotNull
   private final StringBinding label;
   @Nullable
   private final T value;
   @NotNull
   private Function1<? super T, ? extends S> converter;
   @Nullable
   private UnitHint unitHint;
   @NotNull
   private String id;
   private BdDetailsIdSuffix idSuffix;
   @NotNull
   private String numberFormat;

   private BdDetailInfoBuilderNew(DiagnosticDetailId<?> detailId, StringBinding label, T value, Function1<? super T, ? extends S> converter) {
      this.detailId = detailId;
      this.label = label;
      this.value = (T)value;
      this.converter = converter;
      this.id = this.detailId.getName();
      this.idSuffix = BdDetailsIdSuffix.EMPTY;
      this.numberFormat = "#0.##";
   }

   @NotNull
   public final <S1> BdDetailInfoBuilderNew<T, S1> setConverter(@NotNull Function1<? super T, ? extends S1> converter) {
      Intrinsics.checkNotNullParameter(converter, "converter");
      Intrinsics.checkNotNull(
         this,
         "null cannot be cast to non-null type com.bosch.ebike.diagnostic.bdp.ui.data.details.provider.BdDetailInfoBuilderNew<T of com.bosch.ebike.diagnostic.bdp.ui.data.details.provider.BdDetailInfoBuilderNew, S1 of com.bosch.ebike.diagnostic.bdp.ui.data.details.provider.BdDetailInfoBuilderNew.setConverter>"
      );
      BdDetailInfoBuilderNew result = this;
      result.converter = converter;
      return result;
   }

   @NotNull
   public final BdDetailInfoBuilderNew<T, String> setConverterBinding(@NotNull Function1<? super T, ? extends StringBinding> converter) {
      Intrinsics.checkNotNullParameter(converter, "converter");
      Intrinsics.checkNotNull(
         this,
         "null cannot be cast to non-null type com.bosch.ebike.diagnostic.bdp.ui.data.details.provider.BdDetailInfoBuilderNew<T of com.bosch.ebike.diagnostic.bdp.ui.data.details.provider.BdDetailInfoBuilderNew, kotlin.String>"
      );
      BdDetailInfoBuilderNew result = this;
      result.converter = (Function1<? super T, ? extends S>)(new BdDetailInfoBuilderNew.setConverterBinding$1<>(converter));
      return result;
   }

   @NotNull
   public final <S1> BdDetailInfoBuilderNew<T, S1> chainConverter(@NotNull Function1<? super S, ? extends S1> newConverter) {
      Intrinsics.checkNotNullParameter(newConverter, "newConverter");
      Function1 oldConverter = this.converter;
      Intrinsics.checkNotNull(
         this,
         "null cannot be cast to non-null type com.bosch.ebike.diagnostic.bdp.ui.data.details.provider.BdDetailInfoBuilderNew<T of com.bosch.ebike.diagnostic.bdp.ui.data.details.provider.BdDetailInfoBuilderNew, S1 of com.bosch.ebike.diagnostic.bdp.ui.data.details.provider.BdDetailInfoBuilderNew.chainConverter>"
      );
      BdDetailInfoBuilderNew result = this;
      result.converter = (Function1<? super T, ? extends S>)(new BdDetailInfoBuilderNew.chainConverter$1<>(newConverter, oldConverter));
      return result;
   }

   @NotNull
   public final BdDetailInfoBuilderNew<T, String> chainConverterBinding(@NotNull Function1<? super S, ? extends StringBinding> newConverter) {
      Intrinsics.checkNotNullParameter(newConverter, "newConverter");
      Function1 oldConverter = this.converter;
      Intrinsics.checkNotNull(
         this,
         "null cannot be cast to non-null type com.bosch.ebike.diagnostic.bdp.ui.data.details.provider.BdDetailInfoBuilderNew<T of com.bosch.ebike.diagnostic.bdp.ui.data.details.provider.BdDetailInfoBuilderNew, kotlin.String>"
      );
      BdDetailInfoBuilderNew result = this;
      result.converter = new BdDetailInfoBuilderNew.chainConverterBinding$1<>(newConverter, oldConverter);
      return result;
   }

   @NotNull
   public final BdDetailInfoBuilderNew<T, S> setUnitHint(@Nullable UnitHint unitHint) {
      this.unitHint = unitHint;
      return this;
   }

   @NotNull
   public final BdDetailInfoBuilderNew<T, S> setId(@NotNull String id) {
      Intrinsics.checkNotNullParameter(id, "id");
      this.id = id;
      return this;
   }

   @NotNull
   public final BdDetailInfoBuilderNew<T, S> setIdSuffix(@NotNull BdDetailsIdSuffix idSuffix) {
      Intrinsics.checkNotNullParameter(idSuffix, "idSuffix");
      this.idSuffix = idSuffix;
      return this;
   }

   @NotNull
   public final BdDetailInfoBuilderNew<T, S> setNumberFormat(@NotNull String numberFormat) {
      Intrinsics.checkNotNullParameter(numberFormat, "numberFormat");
      this.numberFormat = numberFormat;
      return this;
   }

   @NotNull
   public final BdDetailInfoNew<T, S> build() {
      DiagnosticDetailId var10002 = this.detailId;
      StringBinding var10003 = this.label;
      Object var10004 = this.value;
      Function1 var10005 = this.converter;
      UnitHint var10006 = this.unitHint;
      String var10007 = this.id;
      BdDetailsIdSuffix var10008 = this.idSuffix;
      Intrinsics.checkNotNullExpressionValue(this.idSuffix, "idSuffix");
      return new BdDetailInfoNew<>(var10002, var10003, (T)var10004, var10005, var10006, var10007, var10008, this.numberFormat);
   }

   @JvmStatic
   @NotNull
   public static final <T> BdDetailInfoNew<T, T> simple(@NotNull DiagnosticDetailId<?> detailId, @NotNull StringBinding label, @Nullable T value) {
      return Companion.simple(detailId, label, (T)value);
   }

   @JvmStatic
   @NotNull
   public static final <T> BdDetailInfoBuilderNew<T, T> create(@NotNull DiagnosticDetailId<?> detailId, @NotNull StringBinding label, @Nullable T value) {
      return Companion.create(detailId, label, (T)value);
   }

   public BdDetailInfoBuilderNew(
      DiagnosticDetailId detailId, StringBinding label, Object value, Function1 converter, DefaultConstructorMarker $constructor_marker
   ) {
      this(detailId, label, (T)value, converter);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J=\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u0002H\u00050\u0004\"\u0004\b\u0002\u0010\u00052\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u0001H\u0005H\u0007\u00a2\u0006\u0002\u0010\u000bJr\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u0002H\r0\f\"\u0004\b\u0002\u0010\u0005\"\u0004\b\u0003\u0010\r2\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u0001H\u00052/\u0010\u000e\u001a+\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u0002H\u00050\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u0002H\r0\u00040\u000f\u00a2\u0006\u0002\b\u0010\u00a2\u0006\u0002\u0010\u0011J=\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u0002H\u00050\f\"\u0004\b\u0002\u0010\u00052\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u0001H\u0005H\u0007\u00a2\u0006\u0002\u0010\u0013\u00a8\u0006\u0014",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailInfoBuilderNew$Companion;",
            "",
            "()V",
            "create",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailInfoBuilderNew;",
            "T",
            "detailId",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "label",
            "Ljavafx/beans/binding/StringBinding;",
            "value",
            "(Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;Ljavafx/beans/binding/StringBinding;Ljava/lang/Object;)Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailInfoBuilderNew;",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailInfoNew;",
            "S",
            "builder",
            "Lkotlin/Function1;",
            "Lkotlin/ExtensionFunctionType;",
            "(Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;Ljavafx/beans/binding/StringBinding;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailInfoNew;",
            "simple",
            "(Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;Ljavafx/beans/binding/StringBinding;Ljava/lang/Object;)Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailInfoNew;",
            "bdp-ui"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @JvmStatic
      @NotNull
      public final <T> BdDetailInfoNew<T, T> simple(@NotNull DiagnosticDetailId<?> detailId, @NotNull StringBinding label, @Nullable T value) {
         Intrinsics.checkNotNullParameter(detailId, "detailId");
         Intrinsics.checkNotNullParameter(label, "label");
         return new BdDetailInfoBuilderNew<T, T>(detailId, label, value, BdDetailInfoBuilderNew.Companion.simple$1.INSTANCE, null).build();
      }

      @JvmStatic
      @NotNull
      public final <T> BdDetailInfoBuilderNew<T, T> create(@NotNull DiagnosticDetailId<?> detailId, @NotNull StringBinding label, @Nullable T value) {
         Intrinsics.checkNotNullParameter(detailId, "detailId");
         Intrinsics.checkNotNullParameter(label, "label");
         return new BdDetailInfoBuilderNew<>(detailId, label, value, BdDetailInfoBuilderNew.Companion.create$1.INSTANCE, null);
      }

      @NotNull
      public final <T, S> BdDetailInfoNew<T, S> create(
         @NotNull DiagnosticDetailId<?> detailId,
         @NotNull StringBinding label,
         @Nullable T value,
         @NotNull Function1<? super BdDetailInfoBuilderNew<T, T>, BdDetailInfoBuilderNew<T, S>> builder
      ) {
         Intrinsics.checkNotNullParameter(detailId, "detailId");
         Intrinsics.checkNotNullParameter(label, "label");
         Intrinsics.checkNotNullParameter(builder, "builder");
         return ((BdDetailInfoBuilderNew)builder.invoke(this.create(detailId, label, value))).build();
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
         public static final BdDetailInfoBuilderNew.Companion.create$1 INSTANCE = new BdDetailInfoBuilderNew.Companion.create$1();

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
         public static final BdDetailInfoBuilderNew.Companion.simple$1 INSTANCE = new BdDetailInfoBuilderNew.Companion.simple$1();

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
