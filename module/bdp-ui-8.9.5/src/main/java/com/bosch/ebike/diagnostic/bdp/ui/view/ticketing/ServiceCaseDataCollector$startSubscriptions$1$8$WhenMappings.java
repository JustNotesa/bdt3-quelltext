package com.bosch.ebike.diagnostic.bdp.ui.view.ticketing;

import com.bosch.ebike.diagnostic.common.common.data.BikeGeneration;
import kotlin.Metadata;

// $VF: synthetic class
@Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
public final class ServiceCaseDataCollector$startSubscriptions$1$8$WhenMappings {
   public static final int[] $EnumSwitchMapping$0;

   static {
      int[] enumSwitchMapping = new int[BikeGeneration.values().length];
      enumSwitchMapping[BikeGeneration.BES2.ordinal()] = 1;
      enumSwitchMapping[BikeGeneration.BES3.ordinal()] = 2;
      enumSwitchMapping[BikeGeneration.NONE.ordinal()] = 3;
      enumSwitchMapping[BikeGeneration.AMBIGUOUS.ordinal()] = 4;
      $EnumSwitchMapping$0 = enumSwitchMapping;
   }
}
