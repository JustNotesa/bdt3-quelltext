package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 2,
   xi = 48,
   d1 = "\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006",
   d2 = {
         "COMPONENT_LOCKED",
         "",
         "FEATURE_PROPERTIES_RELEASE_1",
         "FEATURE_PROPERTIES_RELEASE_2",
         "IN_SOFTWARE_INSTALLATION_STATE",
         "PRODUCTION_PLANT_CODE",
         "domain-framework"
   }
)
public final class ComponentsKt {
   @NotNull
   private static final String FEATURE_PROPERTIES_RELEASE_1 = "FeaturePropertiesRelease1/";
   @NotNull
   private static final String FEATURE_PROPERTIES_RELEASE_2 = "FeaturePropertiesRelease2/";
   @NotNull
   private static final String IN_SOFTWARE_INSTALLATION_STATE = "InSoftwareInstallationState/";
   @NotNull
   private static final String PRODUCTION_PLANT_CODE = "ProductionPlantCode/";
   @NotNull
   private static final String COMPONENT_LOCKED = "ComponentLocked/";
}
