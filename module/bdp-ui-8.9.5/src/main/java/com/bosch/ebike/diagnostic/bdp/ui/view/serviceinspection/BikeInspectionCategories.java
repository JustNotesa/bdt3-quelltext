package com.bosch.ebike.diagnostic.bdp.ui.view.serviceinspection;

import com.bosch.ebike.diagnostic.data.serviceinspection.InspectionCategory;
import com.bosch.ebike.diagnostic.feature.serviceinspection.data.BikeIdentifier;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0006H\u00c6\u0003J#\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0016",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/serviceinspection/BikeInspectionCategories;",
         "",
         "inspectionCategories",
         "",
         "Lcom/bosch/ebike/diagnostic/data/serviceinspection/InspectionCategory;",
         "bikeIdentifier",
         "Lcom/bosch/ebike/diagnostic/feature/serviceinspection/data/BikeIdentifier;",
         "(Ljava/util/List;Lcom/bosch/ebike/diagnostic/feature/serviceinspection/data/BikeIdentifier;)V",
         "getBikeIdentifier",
         "()Lcom/bosch/ebike/diagnostic/feature/serviceinspection/data/BikeIdentifier;",
         "getInspectionCategories",
         "()Ljava/util/List;",
         "component1",
         "component2",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "",
         "bdp-ui"
   }
)
public final class BikeInspectionCategories {
   @NotNull
   private final List<InspectionCategory> inspectionCategories;
   @NotNull
   private final BikeIdentifier bikeIdentifier;

   public BikeInspectionCategories(@NotNull List<InspectionCategory> inspectionCategories, @NotNull BikeIdentifier bikeIdentifier) {
      super();
      Intrinsics.checkNotNullParameter(inspectionCategories, "inspectionCategories");
      Intrinsics.checkNotNullParameter(bikeIdentifier, "bikeIdentifier");
      this.inspectionCategories = inspectionCategories;
      this.bikeIdentifier = bikeIdentifier;
   }

   @NotNull
   public final List<InspectionCategory> getInspectionCategories() {
      return this.inspectionCategories;
   }

   @NotNull
   public final BikeIdentifier getBikeIdentifier() {
      return this.bikeIdentifier;
   }

   @NotNull
   public final List<InspectionCategory> component1() {
      return this.inspectionCategories;
   }

   @NotNull
   public final BikeIdentifier component2() {
      return this.bikeIdentifier;
   }

   @NotNull
   public final BikeInspectionCategories copy(@NotNull List<InspectionCategory> inspectionCategories, @NotNull BikeIdentifier bikeIdentifier) {
      Intrinsics.checkNotNullParameter(inspectionCategories, "inspectionCategories");
      Intrinsics.checkNotNullParameter(bikeIdentifier, "bikeIdentifier");
      return new BikeInspectionCategories(inspectionCategories, bikeIdentifier);
   }

   public static BikeInspectionCategories copy$default(BikeInspectionCategories instance, List inspectionCategories, BikeIdentifier bikeIdentifier, int mask, Object marker) {
      if ((mask & 1) != 0) {
         inspectionCategories = instance.inspectionCategories;
      }

      if ((mask & 2) != 0) {
         bikeIdentifier = instance.bikeIdentifier;
      }

      return instance.copy(inspectionCategories, bikeIdentifier);
   }

   @NotNull
   @Override
   public String toString() {
      return "BikeInspectionCategories(inspectionCategories=" + this.inspectionCategories + ", bikeIdentifier=" + this.bikeIdentifier + ")";
   }

   @Override
   public int hashCode() {
      int result = this.inspectionCategories.hashCode();
      return result * 31 + this.bikeIdentifier.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof BikeInspectionCategories otherBikeInspectionCategories)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.inspectionCategories, otherBikeInspectionCategories.inspectionCategories)
            ? false
            : Intrinsics.areEqual(this.bikeIdentifier, otherBikeInspectionCategories.bikeIdentifier);
      }
   }
}
