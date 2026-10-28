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
         "configurationSetAddresses",
         "",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/ConfigurationSet;",
         "GetConfigurationSet",
         "id",
         "domain-framework"
   }
)
public final class ConfigurationSetKt {
   @NotNull
   private static final Map<Long, ConfigurationSet> configurationSetAddresses;

   @NotNull
   public static final ConfigurationSet GetConfigurationSet(long id) {
      Object var10000 = configurationSetAddresses.computeIfAbsent(id, x$0 -> ConfigurationSetKt.GetConfigurationSet$lambda$0(id, (Long)x$0));
      Intrinsics.checkNotNullExpressionValue(var10000, "configurationSetAddresse\u2026 { ConfigurationSet(id) }");
      return (ConfigurationSet)var10000;
   }

   private static final ConfigurationSet GetConfigurationSet$lambda$0(long $id, Long it) {
      Intrinsics.checkNotNullParameter(it, "it");
      return new ConfigurationSet($id);
   }

   static {
      Map var10000 = Collections.synchronizedMap(new LinkedHashMap());
      Intrinsics.checkNotNullExpressionValue(var10000, "synchronizedMap(mutableMapOf())");
      configurationSetAddresses = var10000;
   }
}
