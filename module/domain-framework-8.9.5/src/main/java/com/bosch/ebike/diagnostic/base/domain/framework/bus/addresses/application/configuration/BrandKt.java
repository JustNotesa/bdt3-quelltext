package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 2,
   xi = 48,
   d1 = "\u0000\u0012\n\u0000\n\u0002\u0010%\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000e\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0002\"\u001a\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006",
   d2 = {
         "brandAddresses",
         "",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Brand;",
         "GetBrand",
         "id",
         "domain-framework"
   }
)
public final class BrandKt {
   @NotNull
   private static final Map<Long, Brand> brandAddresses;

   @NotNull
   public static final Brand GetBrand(long id) {
      Object var10000 = brandAddresses.computeIfAbsent(id, x$0 -> BrandKt.GetBrand$lambda$0(id, (Long)x$0));
      Intrinsics.checkNotNullExpressionValue(var10000, "brandAddresses.computeIfAbsent(id) { Brand(id) }");
      return (Brand)var10000;
   }

   private static final Brand GetBrand$lambda$0(long $id, Long it) {
      Intrinsics.checkNotNullParameter(it, "it");
      return new Brand($id);
   }

   static {
      Map var10000 = Collections.synchronizedMap(new LinkedHashMap());
      Intrinsics.checkNotNullExpressionValue(var10000, "synchronizedMap(mutableMapOf())");
      brandAddresses = var10000;
   }
}
