package com.bosch.ebike.diagnostic.bdp.ui.data.details.provider;

import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BikeLightConfiguration;
import kotlin.Metadata;

// $VF: synthetic class
@Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
public final class BdDetailInfoListNew$getBes2BikeLightConfiguration$1$1$WhenMappings {
   public static final int[] $EnumSwitchMapping$0;

   static {
      int[] bikeLightConfigurationMapping = new int[Bes2BikeLightConfiguration.values().length];
      bikeLightConfigurationMapping[Bes2BikeLightConfiguration.ALWAYS_OFF.ordinal()] = 1;
      bikeLightConfigurationMapping[Bes2BikeLightConfiguration.USE_LIGHT_STATUS_AT_SHUTDOWN.ordinal()] = 2;
      bikeLightConfigurationMapping[Bes2BikeLightConfiguration.ALWAYS_ON.ordinal()] = 3;
      $EnumSwitchMapping$0 = bikeLightConfigurationMapping;
   }
}
