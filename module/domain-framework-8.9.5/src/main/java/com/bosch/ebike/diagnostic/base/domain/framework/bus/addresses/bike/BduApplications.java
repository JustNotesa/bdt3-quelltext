package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.BduApplication;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007H\u00c6\u0003J7\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007H\u00c6\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f\u00a8\u0006\u001b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/BduApplications;",
         "",
         "product",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/data/BduApplication;",
         "gearshift",
         "speedRegion",
         "assistModes",
         "",
         "(Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/data/BduApplication;Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/data/BduApplication;Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/data/BduApplication;Ljava/util/Set;)V",
         "getAssistModes",
         "()Ljava/util/Set;",
         "getGearshift",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/data/BduApplication;",
         "getProduct",
         "getSpeedRegion",
         "component1",
         "component2",
         "component3",
         "component4",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "",
         "domain-framework"
   }
)
public final class BduApplications {
   @NotNull
   private final BduApplication product;
   @NotNull
   private final BduApplication gearshift;
   @NotNull
   private final BduApplication speedRegion;
   @NotNull
   private final Set<BduApplication> assistModes;

   public BduApplications(
      @NotNull BduApplication product, @NotNull BduApplication gearshift, @NotNull BduApplication speedRegion, @NotNull Set<BduApplication> assistModes
   ) {
      super();
      Intrinsics.checkNotNullParameter(product, "product");
      Intrinsics.checkNotNullParameter(gearshift, "gearshift");
      Intrinsics.checkNotNullParameter(speedRegion, "speedRegion");
      Intrinsics.checkNotNullParameter(assistModes, "assistModes");
      this.product = product;
      this.gearshift = gearshift;
      this.speedRegion = speedRegion;
      this.assistModes = assistModes;
   }

   @NotNull
   public final BduApplication getProduct() {
      return this.product;
   }

   @NotNull
   public final BduApplication getGearshift() {
      return this.gearshift;
   }

   @NotNull
   public final BduApplication getSpeedRegion() {
      return this.speedRegion;
   }

   @NotNull
   public final Set<BduApplication> getAssistModes() {
      return this.assistModes;
   }

   @NotNull
   public final BduApplication component1() {
      return this.product;
   }

   @NotNull
   public final BduApplication component2() {
      return this.gearshift;
   }

   @NotNull
   public final BduApplication component3() {
      return this.speedRegion;
   }

   @NotNull
   public final Set<BduApplication> component4() {
      return this.assistModes;
   }

   @NotNull
   public final BduApplications copy(
      @NotNull BduApplication product, @NotNull BduApplication gearshift, @NotNull BduApplication speedRegion, @NotNull Set<BduApplication> assistModes
   ) {
      Intrinsics.checkNotNullParameter(product, "product");
      Intrinsics.checkNotNullParameter(gearshift, "gearshift");
      Intrinsics.checkNotNullParameter(speedRegion, "speedRegion");
      Intrinsics.checkNotNullParameter(assistModes, "assistModes");
      return new BduApplications(product, gearshift, speedRegion, assistModes);
   }

   public static BduApplications copy$default(
      BduApplications this$0, BduApplication product, BduApplication gearshift, BduApplication speedRegion, Set assistModes, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         product = this$0.product;
      }

      if ((mask & 2) != 0) {
         gearshift = this$0.gearshift;
      }

      if ((mask & 4) != 0) {
         speedRegion = this$0.speedRegion;
      }

      if ((mask & 8) != 0) {
         assistModes = this$0.assistModes;
      }

      return this$0.copy(product, gearshift, speedRegion, assistModes);
   }

   @NotNull
   @Override
   public String toString() {
      return "BduApplications(product="
         + this.product
         + ", gearshift="
         + this.gearshift
         + ", speedRegion="
         + this.speedRegion
         + ", assistModes="
         + this.assistModes
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.product.hashCode();
      result = result * 31 + this.gearshift.hashCode();
      result = result * 31 + this.speedRegion.hashCode();
      return result * 31 + this.assistModes.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof BduApplications otherBduApplications)) {
         return false;
      } else if (!Intrinsics.areEqual(this.product, otherBduApplications.product)) {
         return false;
      } else if (!Intrinsics.areEqual(this.gearshift, otherBduApplications.gearshift)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.speedRegion, otherBduApplications.speedRegion) ? false : Intrinsics.areEqual(this.assistModes, otherBduApplications.assistModes);
      }
   }
}
