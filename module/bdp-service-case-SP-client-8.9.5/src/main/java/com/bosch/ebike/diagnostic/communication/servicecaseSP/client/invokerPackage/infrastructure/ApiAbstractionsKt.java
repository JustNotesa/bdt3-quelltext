package com.bosch.ebike.diagnostic.communication.servicecaseSP.client.invokerPackage.infrastructure;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinbruecke.KotlinBruecke;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 2,
   xi = 48,
   d1 = "\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0000\n\u0002\u0010%\n\u0000\u001a\u000e\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006\u001aR\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\f\"\u0004\b\u0000\u0010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\r0\u000f2\u0006\u0010\n\u001a\u00020\u00062#\b\u0002\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u0011H\r\u00a2\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0005\u0012\u0004\u0012\u00020\u00060\u0001\u00a2\u0006\u0002\u0010\u0011\u001aM\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\f\"\u0004\b\u0000\u0010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\r0\u00122\u0006\u0010\n\u001a\u00020\u00062#\b\u0002\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u0011H\r\u00a2\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0005\u0012\u0004\u0012\u00020\u00060\u0001\".\u0010\u0000\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0002\u00a2\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0005\u0012\u0004\u0012\u00020\u00060\u0001\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b*.\u0010\u0013\"\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\f0\u00142\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\f0\u0014\u00a8\u0006\u0015",
   d2 = {
         "defaultMultiValueConverter",
         "Lkotlin/Function1;",
         "",
         "Lkotlin/ParameterName;",
         "name",
         "item",
         "",
         "getDefaultMultiValueConverter",
         "()Lkotlin/jvm/functions/Function1;",
         "collectionDelimiter",
         "collectionFormat",
         "toMultiValue",
         "",
         "T",
         "items",
         "",
         "map",
         "([Ljava/lang/Object;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/util/List;",
         "",
         "MultiValueMap",
         "",
         "bdp-service-case-SP-client"
   }
)
public final class ApiAbstractionsKt {
   private ApiAbstractionsKt() {
   }

   @NotNull
   private static final Function1<Object, String> defaultMultiValueConverter = ApiAbstractionsKt.defaultMultiValueConverter$1.INSTANCE;

   @NotNull
   public static final String collectionDelimiter(@NotNull String collectionFormat) {
      Intrinsics.checkNotNullParameter(collectionFormat, "collectionFormat");
      switch (collectionFormat) {
         case "csv":
            return ",";
         case "tsv":
            return "\t";
         case "pipe":
            return "|";
         case "space":
            return " ";
      }

      return "";
   }

   @NotNull
   public static final Function1<Object, String> getDefaultMultiValueConverter() {
      return defaultMultiValueConverter;
   }

   @NotNull
   public static final <T> List<String> toMultiValue(@NotNull T[] items, @NotNull String collectionFormat, @NotNull Function1<? super T, String> map) {
      Intrinsics.checkNotNullParameter(items, "items");
      Intrinsics.checkNotNullParameter(collectionFormat, "collectionFormat");
      Intrinsics.checkNotNullParameter(map, "map");
      return toMultiValue(ArraysKt.asIterable(items), collectionFormat, map);
   }

   public static List toMultiValue$default(Object[] items, String collectionFormat, Function1 map, int mask, Object marker) {
      if ((mask & 4) != 0) {
         map = defaultMultiValueConverter;
      }

      return toMultiValue(items, collectionFormat, map);
   }

   @NotNull
   public static final <T> List<String> toMultiValue(
      @NotNull Iterable<? extends T> items, @NotNull String collectionFormat, @NotNull Function1<? super T, String> map
   ) {
      Intrinsics.checkNotNullParameter(items, "items");
      Intrinsics.checkNotNullParameter(collectionFormat, "collectionFormat");
      Intrinsics.checkNotNullParameter(map, "map");
      List result;
      if (Intrinsics.areEqual(collectionFormat, "multi")) {
         Iterable $this$map$iv = items;
         Iterable $this$mapTo$iv$iv = $this$map$iv;
         var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

         for (Object item$iv$iv : $this$mapTo$iv$iv) {
            destination$iv$iv.add(((Function1)map).invoke(item$iv$iv));
         }

         result = (List)destination$iv$iv;
      } else {
         result = CollectionsKt.listOf(
            KotlinBruecke.CollectionsKt_joinToString$default(items, collectionDelimiter(collectionFormat), null, null, 0, null, map, 30, null)
         );
      }

      return result;
   }

   public static List toMultiValue$default(Iterable items, String collectionFormat, Function1 map, int mask, Object marker) {
      if ((mask & 4) != 0) {
         map = defaultMultiValueConverter;
      }

      return toMultiValue(items, collectionFormat, map);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {"<anonymous>", "", "item", "", "invoke"}
   )
   static final class defaultMultiValueConverter$1 extends Lambda<String> implements Function1<Object, String> {
      public static final ApiAbstractionsKt.defaultMultiValueConverter$1 INSTANCE = new ApiAbstractionsKt.defaultMultiValueConverter$1();

      defaultMultiValueConverter$1() {
         super(1);
      }

      @NotNull
      public final String invoke(@Nullable Object item) {
         return String.valueOf(item);
      }
   }
}
