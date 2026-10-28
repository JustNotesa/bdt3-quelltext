package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls;

import kotlin.Metadata;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005\u00a8\u0006\u0006",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/urls/UrlFileLookupMode;",
         "",
         "(Ljava/lang/String;I)V",
         "USE_RESOURCES_DEFINED_IN_SETTINGS",
         "FORCE_DEV_URLS_FROM_RESOURCES",
         "FORCE_PRODUCTION_URLS_FROM_RESOURCES",
         "domain-framework"
   }
)
public enum UrlFileLookupMode {
   USE_RESOURCES_DEFINED_IN_SETTINGS,
   FORCE_DEV_URLS_FROM_RESOURCES,
   FORCE_PRODUCTION_URLS_FROM_RESOURCES;

   private static final UrlFileLookupMode[] $VALUES = $values();

   private static final UrlFileLookupMode[] $values() {
      return new UrlFileLookupMode[]{USE_RESOURCES_DEFINED_IN_SETTINGS, FORCE_DEV_URLS_FROM_RESOURCES, FORCE_PRODUCTION_URLS_FROM_RESOURCES};
   }
}
