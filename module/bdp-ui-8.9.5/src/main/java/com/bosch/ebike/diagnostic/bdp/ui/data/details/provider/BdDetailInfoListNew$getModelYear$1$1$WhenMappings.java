package com.bosch.ebike.diagnostic.bdp.ui.data.details.provider;

import com.bosch.ebike.diagnostic.service.bes2.data.Bes2ModelYear;
import kotlin.Metadata;

// $VF: synthetic class
@Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
public final class BdDetailInfoListNew$getModelYear$1$1$WhenMappings {
   public static final int[] $EnumSwitchMapping$0;

   static {
      int[] modelYearMapping = new int[Bes2ModelYear.values().length];
      modelYearMapping[Bes2ModelYear.BEFORE_MY17.ordinal()] = 1;
      modelYearMapping[Bes2ModelYear.UNDEFINED.ordinal()] = 2;
      $EnumSwitchMapping$0 = modelYearMapping;
   }
}
