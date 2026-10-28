package com.bosch.ebike.diagnostic.communication.obc.client.modelPackage;

import com.squareup.moshi.Json;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0003\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u00c6\u0003J?\u0010\u0014\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u00c6\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001J\t\u0010\u001a\u001a\u00020\u001bH\u00d6\u0001R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r\u00a8\u0006\u001c",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsResponseAttributesApplications;",
         "",
         "product",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsResponseAttributesApplicationsProduct;",
         "gear",
         "speedRegion",
         "assistModes",
         "",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsResponseAttributesApplicationsAssistModes;",
         "(Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsResponseAttributesApplicationsProduct;Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsResponseAttributesApplicationsProduct;Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsResponseAttributesApplicationsProduct;Ljava/util/List;)V",
         "getAssistModes",
         "()Ljava/util/List;",
         "getGear",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsResponseAttributesApplicationsProduct;",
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
         "bdp-obc-client"
   }
)
public final class UpdateSetsResponseAttributesApplications {
   @Nullable
   private final UpdateSetsResponseAttributesApplicationsProduct product;
   @Nullable
   private final UpdateSetsResponseAttributesApplicationsProduct gear;
   @Nullable
   private final UpdateSetsResponseAttributesApplicationsProduct speedRegion;
   @Nullable
   private final List<UpdateSetsResponseAttributesApplicationsAssistModes> assistModes;

   public UpdateSetsResponseAttributesApplications(
      @Json(name = "product") @Nullable UpdateSetsResponseAttributesApplicationsProduct product,
      @Json(name = "gear") @Nullable UpdateSetsResponseAttributesApplicationsProduct gear,
      @Json(name = "speedRegion") @Nullable UpdateSetsResponseAttributesApplicationsProduct speedRegion,
      @Json(name = "assistModes") @Nullable List<UpdateSetsResponseAttributesApplicationsAssistModes> assistModes
   ) {
      this.product = product;
      this.gear = gear;
      this.speedRegion = speedRegion;
      this.assistModes = assistModes;
   }

   public UpdateSetsResponseAttributesApplications(
      UpdateSetsResponseAttributesApplicationsProduct var1,
      UpdateSetsResponseAttributesApplicationsProduct var2,
      UpdateSetsResponseAttributesApplicationsProduct var3,
      List var4,
      int var5,
      DefaultConstructorMarker var6
   ) {
      this(
         (UpdateSetsResponseAttributesApplicationsProduct)((var5 & 1) != 0 ? null : var1),
         (UpdateSetsResponseAttributesApplicationsProduct)((var5 & 2) != 0 ? null : var2),
         (UpdateSetsResponseAttributesApplicationsProduct)((var5 & 4) != 0 ? null : var3),
         (List)((var5 & 8) != 0 ? null : var4)
      );
   }

   @Nullable
   public final UpdateSetsResponseAttributesApplicationsProduct getProduct() {
      return this.product;
   }

   @Nullable
   public final UpdateSetsResponseAttributesApplicationsProduct getGear() {
      return this.gear;
   }

   @Nullable
   public final UpdateSetsResponseAttributesApplicationsProduct getSpeedRegion() {
      return this.speedRegion;
   }

   @Nullable
   public final List<UpdateSetsResponseAttributesApplicationsAssistModes> getAssistModes() {
      return this.assistModes;
   }

   @Nullable
   public final UpdateSetsResponseAttributesApplicationsProduct component1() {
      return this.product;
   }

   @Nullable
   public final UpdateSetsResponseAttributesApplicationsProduct component2() {
      return this.gear;
   }

   @Nullable
   public final UpdateSetsResponseAttributesApplicationsProduct component3() {
      return this.speedRegion;
   }

   @Nullable
   public final List<UpdateSetsResponseAttributesApplicationsAssistModes> component4() {
      return this.assistModes;
   }

   @NotNull
   public final UpdateSetsResponseAttributesApplications copy(
      @Json(name = "product") @Nullable UpdateSetsResponseAttributesApplicationsProduct product,
      @Json(name = "gear") @Nullable UpdateSetsResponseAttributesApplicationsProduct gear,
      @Json(name = "speedRegion") @Nullable UpdateSetsResponseAttributesApplicationsProduct speedRegion,
      @Json(name = "assistModes") @Nullable List<UpdateSetsResponseAttributesApplicationsAssistModes> assistModes
   ) {
      return new UpdateSetsResponseAttributesApplications(product, gear, speedRegion, assistModes);
   }

   public static UpdateSetsResponseAttributesApplications copy$default(
      UpdateSetsResponseAttributesApplications var0,
      UpdateSetsResponseAttributesApplicationsProduct var1,
      UpdateSetsResponseAttributesApplicationsProduct var2,
      UpdateSetsResponseAttributesApplicationsProduct var3,
      List var4,
      int var5,
      Object var6
   ) {
      if ((var5 & 1) != 0) {
         var1 = var0.product;
      }

      if ((var5 & 2) != 0) {
         var2 = var0.gear;
      }

      if ((var5 & 4) != 0) {
         var3 = var0.speedRegion;
      }

      if ((var5 & 8) != 0) {
         var4 = var0.assistModes;
      }

      return var0.copy(var1, var2, var3, var4);
   }

   @NotNull
   @Override
   public String toString() {
      return "UpdateSetsResponseAttributesApplications(product="
         + this.product
         + ", gear="
         + this.gear
         + ", speedRegion="
         + this.speedRegion
         + ", assistModes="
         + this.assistModes
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.product == null ? 0 : this.product.hashCode();
      result = result * 31 + (this.gear == null ? 0 : this.gear.hashCode());
      result = result * 31 + (this.speedRegion == null ? 0 : this.speedRegion.hashCode());
      return result * 31 + (this.assistModes == null ? 0 : this.assistModes.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof UpdateSetsResponseAttributesApplications var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.product, var2.product)) {
         return false;
      } else if (!Intrinsics.areEqual(this.gear, var2.gear)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.speedRegion, var2.speedRegion) ? false : Intrinsics.areEqual(this.assistModes, var2.assistModes);
      }
   }

   public UpdateSetsResponseAttributesApplications() {
      this(null, null, null, null, 15, null);
   }
}
