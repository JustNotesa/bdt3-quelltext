package com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct;

import com.bosch.ebike.diagnostic.domain.bct.api.data.BbpDetails;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J!\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007\u00a2\u0006\u0002\u0010\bJ!\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0007\u00a2\u0006\u0002\u0010\nJ!\u0010\u000b\u001a\u00020\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007\u00a2\u0006\u0002\u0010\rJ!\u0010\u000b\u001a\u00020\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0007\u00a2\u0006\u0002\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00102\b\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0003\u00a2\u0006\u0002\u0010\u0011\u00a8\u0006\u0012",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/common/bct/BctMeasurementCalculationsUtils;",
         "",
         "()V",
         "calcMeasuredCapacity",
         "",
         "measuredCapacity",
         "bbpDetails",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BbpDetails;",
         "(Ljava/lang/Integer;Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BbpDetails;)I",
         "nominalCapacity",
         "(Ljava/lang/Integer;Ljava/lang/Integer;)I",
         "calcMeasuredPercentage",
         "",
         "(Ljava/lang/Integer;Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BbpDetails;)D",
         "(Ljava/lang/Integer;Ljava/lang/Integer;)D",
         "checkBbpDetailsConditions",
         "",
         "(Ljava/lang/Integer;)Z",
         "eds-bdp-ui-bct"
   }
)
public final class BctMeasurementCalculationsUtils {
   @NotNull
   public static final BctMeasurementCalculationsUtils INSTANCE = new BctMeasurementCalculationsUtils();

   private BctMeasurementCalculationsUtils() {
   }

   @JvmStatic
   public static final int calcMeasuredCapacity(@Nullable Integer measuredCapacity, @Nullable Integer nominalCapacity) {
      if (measuredCapacity != null) {
         byte minusOne = -1;
         if (measuredCapacity != minusOne) {
            if (checkBbpDetailsConditions(nominalCapacity)) {
               int measuredCapacityValue = measuredCapacity;
               Intrinsics.checkNotNull(nominalCapacity);
               if (measuredCapacityValue > nominalCapacity) {
                  return nominalCapacity;
               }
            }

            return measuredCapacity;
         }
      }

      return -1;
   }

   @JvmStatic
   public static final double calcMeasuredPercentage(@Nullable Integer measuredCapacity, @Nullable Integer nominalCapacity) {
      int calculatedCapacity = calcMeasuredCapacity(measuredCapacity, nominalCapacity);
      double measuredPercentage;
      if (calculatedCapacity != -1 && checkBbpDetailsConditions(nominalCapacity)) {
         measuredPercentage = calculatedCapacity;
         Intrinsics.checkNotNull(nominalCapacity);
         measuredPercentage = Math.min(measuredPercentage / nominalCapacity.intValue(), 1.0);
      } else {
         measuredPercentage = 0.0;
      }

      return measuredPercentage;
   }

   @JvmStatic
   public static final double calcMeasuredPercentage(@Nullable Integer measuredCapacity, @Nullable BbpDetails bbpDetails) {
      return calcMeasuredPercentage(measuredCapacity, bbpDetails != null ? bbpDetails.getNominalCapacity() : null);
   }

   @JvmStatic
   private static final boolean checkBbpDetailsConditions(Integer nominalCapacity) {
      return nominalCapacity != null && nominalCapacity > 0;
   }

   @JvmStatic
   public static final int calcMeasuredCapacity(@Nullable Integer measuredCapacity, @Nullable BbpDetails bbpDetails) {
      return calcMeasuredCapacity(measuredCapacity, bbpDetails != null ? bbpDetails.getNominalCapacity() : null);
   }
}
