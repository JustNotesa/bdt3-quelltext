package com.bosch.ebike.diagnostic.feature.serviceinspection;

import com.bosch.ebike.diagnostic.data.serviceinspection.InspectionCategory;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.flow.Flow;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 3,
   xi = 48,
   d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0005\u0010\u0000\u001a\f\u0012\u0006\u0012\u0004\u0018\u0001H\u0002\u0018\u00010\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001\"\u0004\b\u0001\u0010\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006",
   d2 = {"<anonymous>", "", "T", "R", "invoke", "()[Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__ZipKt$combine$6$1"}
)
public final class ServiceInspectionSourceBes2$_get_connectedComponents_$lambda$1$$inlined$combine$1$$2
   extends Lambda<InspectionCategory[]>
   implements Function0<InspectionCategory[]> {
   final Flow[] $flowArray;

   public ServiceInspectionSourceBes2$_get_connectedComponents_$lambda$1$$inlined$combine$1$$2(Flow[] $flowArray) {
      super(0);
      this.$flowArray = $flowArray;
   }

   @Nullable
   public final Object[] invoke() {
      return new InspectionCategory[this.$flowArray.length];
   }
}
