package com.bosch.ebike.diagnostic.bdp.ui.data.details.provider;

import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BduLightOutput;
import kotlin.Metadata;

// $VF: synthetic class
@Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
public final class BdDetailInfoListNew$getBikeLightOutput$1$1$WhenMappings {
   public static final int[] $EnumSwitchMapping$0;

   static {
      int[] bikeLightOutputMapping = new int[Bes2BduLightOutput.values().length];
      bikeLightOutputMapping[Bes2BduLightOutput.INVALID.ordinal()] = 1;
      bikeLightOutputMapping[Bes2BduLightOutput._6V.ordinal()] = 2;
      bikeLightOutputMapping[Bes2BduLightOutput._12V.ordinal()] = 3;
      $EnumSwitchMapping$0 = bikeLightOutputMapping;
   }
}
