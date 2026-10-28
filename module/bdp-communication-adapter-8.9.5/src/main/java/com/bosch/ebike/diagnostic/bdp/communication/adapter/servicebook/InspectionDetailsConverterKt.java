package com.bosch.ebike.diagnostic.bdp.communication.adapter.servicebook;

import com.bosch.ebike.diagnostic.data.serviceinspection.InspectionCategoryName;
import com.bosch.ebike.diagnostic.data.serviceinspection.InspectionCategoryName.Empty;
import com.bosch.ebike.diagnostic.data.serviceinspection.InspectionCategoryName.Given;
import kotlin.Metadata;

@Metadata(
   mv = {1, 7, 1},
   k = 2,
   xi = 48,
   d1 = "\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u0002\u001a\u000e\u0010\u0003\u001a\u00020\u0002*\u0004\u0018\u00010\u0001H\u0002\u00a8\u0006\u0004",
   d2 = {"asString", "", "Lcom/bosch/ebike/diagnostic/data/serviceinspection/InspectionCategoryName;", "toCategoryName", "bdp-communication-adapter"}
)
public final class InspectionDetailsConverterKt {
   private static final String asString(InspectionCategoryName $this$asString) {
      return $this$asString instanceof Given ? ((Given)$this$asString).getName() : null;
   }

   private static final InspectionCategoryName toCategoryName(String $this$toCategoryName) {
      return $this$toCategoryName == null ? Empty.INSTANCE : new Given($this$toCategoryName);
   }

   public static final InspectionCategoryName access$toCategoryName(String $receiver) {
      return toCategoryName($receiver);
   }

   public static final String access$asString(InspectionCategoryName $receiver) {
      return asString($receiver);
   }
}
