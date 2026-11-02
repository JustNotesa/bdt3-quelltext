package com.bosch.ebike.diagnostic.base.domain.bike.util.mapping;

import kotlin.jvm.internal.PropertyReference1Impl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Bike;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import kotlin.ExperimentalStdlibApi;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty1;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B'\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\bJ\u0012\u0010\u000b\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005H\u0007R\u0011\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001d\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u0010",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/bike/util/mapping/AbstractProductCodeTypeVariantMapper;",
         "",
         "productCodeTypeVariants",
         "Ljava/util/stream/Stream;",
         "Lkotlin/Pair;",
         "",
         "Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;",
         "defaultTypeVariant",
         "(Ljava/util/stream/Stream;Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;)V",
         "getDefaultTypeVariant",
         "()Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;",
         "map",
         "",
         "getMap",
         "()Ljava/util/Map;",
         "productCode",
         "domain-bike"
   }
)
public abstract class AbstractProductCodeTypeVariantMapper {
   @NotNull
   private final TYPE_VARIANT defaultTypeVariant;
   @NotNull
   private final Map<String, TYPE_VARIANT> map;

   public AbstractProductCodeTypeVariantMapper(@NotNull Stream<Pair<String, TYPE_VARIANT>> productCodeTypeVariants, @NotNull TYPE_VARIANT defaultTypeVariant) {
      super();
      Intrinsics.checkNotNullParameter(productCodeTypeVariants, "productCodeTypeVariants");
      Intrinsics.checkNotNullParameter(defaultTypeVariant, "defaultTypeVariant");
      this.defaultTypeVariant = defaultTypeVariant;
      KProperty1 firstProperty = (KProperty1)AbstractProductCodeTypeVariantMapper.map$1.INSTANCE;
      KProperty1 secondProperty = (KProperty1)AbstractProductCodeTypeVariantMapper.map$2.INSTANCE;
      Object collectedMap = productCodeTypeVariants.collect(
         Collectors.toMap(
            x$0 -> AbstractProductCodeTypeVariantMapper.map$lambda$0(firstProperty, (Pair)x$0),
            x$0 -> AbstractProductCodeTypeVariantMapper.map$lambda$1(secondProperty, (Pair)x$0),
            AbstractProductCodeTypeVariantMapper::map$lambda$2,
            AbstractProductCodeTypeVariantMapper::map$lambda$3
         )
      );
      Intrinsics.checkNotNullExpressionValue(collectedMap, "productCodeTypeVariants.\u2026 }, { LinkedHashMap() }))");
      this.map = (Map<String, TYPE_VARIANT>)collectedMap;
   }

   @NotNull
   public final TYPE_VARIANT getDefaultTypeVariant() {
      return this.defaultTypeVariant;
   }

   @NotNull
   public final Map<String, TYPE_VARIANT> getMap() {
      return this.map;
   }

   @ExperimentalUnsignedTypes
   @ExperimentalStdlibApi
   @NotNull
   public final TYPE_VARIANT map(@Nullable String productCode) {
      String productCodeSafe = StringUtils.defaultString(productCode);
      Object typeVariant = this.map
         .entrySet()
         .stream()
         .filter(x$0 -> AbstractProductCodeTypeVariantMapper.map$lambda$4(productCodeSafe, (Entry)x$0))
         .map(AbstractProductCodeTypeVariantMapper::map$lambda$5)
         .findFirst()
         .orElse(this.defaultTypeVariant);
      Intrinsics.checkNotNullExpressionValue(typeVariant, "map.entries.stream().fil\u2026rElse(defaultTypeVariant)");
      return (TYPE_VARIANT)typeVariant;
   }

   private static final String map$lambda$0(KProperty1 $tmp0, Pair p0) {
      Intrinsics.checkNotNullParameter($tmp0, "$tmp0");
      return (String)$tmp0.invoke(p0);
   }

   private static final TYPE_VARIANT map$lambda$1(KProperty1 $tmp0, Pair p0) {
      Intrinsics.checkNotNullParameter($tmp0, "$tmp0");
      return (TYPE_VARIANT)$tmp0.invoke(p0);
   }

   private static final TYPE_VARIANT map$lambda$2(TYPE_VARIANT val1, TYPE_VARIANT newValue) {
      Intrinsics.checkNotNullParameter(val1, "val1");
      Intrinsics.checkNotNullParameter(newValue, "<anonymous parameter 1>");
      return val1;
   }

   private static final LinkedHashMap map$lambda$3() {
      return new LinkedHashMap();
   }

   private static final boolean map$lambda$4(String $productCodeSafe, Entry it) {
      return Pattern.compile(Bike.convertProductCodeToRegex((String)it.getKey())).matcher($productCodeSafe).find();
   }

   private static final TYPE_VARIANT map$lambda$5(Entry it) {
      return (TYPE_VARIANT)it.getValue();
   }

   // REKONSTRUIERT aus Bytecode: synthetische Kotlin-Property-Referenz Pair::first (von Vineflower weggelassen)
   static final class map$1 extends PropertyReference1Impl {
      public static final AbstractProductCodeTypeVariantMapper.map$1 INSTANCE = new AbstractProductCodeTypeVariantMapper.map$1();

      map$1() {
         super(Pair.class, "first", "getFirst()Ljava/lang/Object;", 0);
      }

      @Nullable
      @Override
      public Object get(@Nullable Object receiver0) {
         return ((Pair)receiver0).getFirst();
      }
   }

   // REKONSTRUIERT aus Bytecode: synthetische Kotlin-Property-Referenz Pair::second (von Vineflower weggelassen)
   static final class map$2 extends PropertyReference1Impl {
      public static final AbstractProductCodeTypeVariantMapper.map$2 INSTANCE = new AbstractProductCodeTypeVariantMapper.map$2();

      map$2() {
         super(Pair.class, "second", "getSecond()Ljava/lang/Object;", 0);
      }

      @Nullable
      @Override
      public Object get(@Nullable Object receiver0) {
         return ((Pair)receiver0).getSecond();
      }
   }
}
