package com.bosch.ebike.diagnostic.base.domain.bike.util.mapping;

import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import java.util.stream.Stream;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/bike/util/mapping/ConnectModuleProductCodeTypeVariantMapper;",
         "Lcom/bosch/ebike/diagnostic/base/domain/bike/util/mapping/AbstractProductCodeTypeVariantMapper;",
         "()V",
         "domain-bike"
   }
)
public final class ConnectModuleProductCodeTypeVariantMapper extends AbstractProductCodeTypeVariantMapper {
   @NotNull
   public static final ConnectModuleProductCodeTypeVariantMapper INSTANCE = new ConnectModuleProductCodeTypeVariantMapper();

   private ConnectModuleProductCodeTypeVariantMapper() {
      super(init$args$0(), TYPE_VARIANT.CONNECT_MODULE_UNKNOWN);
   }

   // Anweisungen vor super(...) aus dem Konstruktor ausgelagert (Java erlaubt sie dort nicht)
   private static <T> T init$args$0() {
      Stream productCodeTypeVariants = Stream.of(TuplesKt.to("BCM31xx", TYPE_VARIANT.CONNECT_MODULE_BCM31XX));
      Intrinsics.checkNotNullExpressionValue(productCodeTypeVariants, "of((\"BCM31xx\" to TYPE_VA\u2026.CONNECT_MODULE_BCM31XX))");
      return (T)(productCodeTypeVariants);
   }
}
