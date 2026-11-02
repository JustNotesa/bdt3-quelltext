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
   d1 = "\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u0012\u000e\b\u0001\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\f\u00a2\u0006\u0002\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0007H\u00c6\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u00c6\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\fH\u00c6\u0003\u00a2\u0006\u0002\u0010\u0011JH\u0010\u001e\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u00072\u000e\b\u0003\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00c6\u0001\u00a2\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020\f2\b\u0010!\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\"\u001a\u00020#H\u00d6\u0001J\t\u0010$\u001a\u00020%H\u00d6\u0001R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u000b\u001a\u0004\u0018\u00010\f\u00a2\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018\u00a8\u0006&",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetIbdRequestApplications;",
         "",
         "product",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetIbdRequestApplicationsProduct;",
         "gear",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetIbdRequestApplicationsGear;",
         "speed",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetIbdRequestApplicationsSpeed;",
         "assistModes",
         "",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetIbdRequestApplicationsAssistModes;",
         "assistModesLocked",
         "",
         "(Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetIbdRequestApplicationsProduct;Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetIbdRequestApplicationsGear;Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetIbdRequestApplicationsSpeed;Ljava/util/List;Ljava/lang/Boolean;)V",
         "getAssistModes",
         "()Ljava/util/List;",
         "getAssistModesLocked",
         "()Ljava/lang/Boolean;",
         "Ljava/lang/Boolean;",
         "getGear",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetIbdRequestApplicationsGear;",
         "getProduct",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetIbdRequestApplicationsProduct;",
         "getSpeed",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetIbdRequestApplicationsSpeed;",
         "component1",
         "component2",
         "component3",
         "component4",
         "component5",
         "copy",
         "(Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetIbdRequestApplicationsProduct;Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetIbdRequestApplicationsGear;Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetIbdRequestApplicationsSpeed;Ljava/util/List;Ljava/lang/Boolean;)Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetIbdRequestApplications;",
         "equals",
         "other",
         "hashCode",
         "",
         "toString",
         "",
         "bdp-obc-client"
   }
)
public final class UpdateSetIbdRequestApplications {
   @NotNull
   private final UpdateSetIbdRequestApplicationsProduct product;
   @NotNull
   private final UpdateSetIbdRequestApplicationsGear gear;
   @NotNull
   private final UpdateSetIbdRequestApplicationsSpeed speed;
   @NotNull
   private final List<UpdateSetIbdRequestApplicationsAssistModes> assistModes;
   @Nullable
   private final Boolean assistModesLocked;

   public UpdateSetIbdRequestApplications(
      @Json(name = "product") @NotNull UpdateSetIbdRequestApplicationsProduct product,
      @Json(name = "gear") @NotNull UpdateSetIbdRequestApplicationsGear gear,
      @Json(name = "speed") @NotNull UpdateSetIbdRequestApplicationsSpeed speed,
      @Json(name = "assistModes") @NotNull List<UpdateSetIbdRequestApplicationsAssistModes> assistModes,
      @Json(name = "assistModesLocked") @Nullable Boolean assistModesLocked
   ) {
      super();
      Intrinsics.checkNotNullParameter(product, "product");
      Intrinsics.checkNotNullParameter(gear, "gear");
      Intrinsics.checkNotNullParameter(speed, "speed");
      Intrinsics.checkNotNullParameter(assistModes, "assistModes");
      this.product = product;
      this.gear = gear;
      this.speed = speed;
      this.assistModes = assistModes;
      this.assistModesLocked = assistModesLocked;
   }

   public UpdateSetIbdRequestApplications(
      UpdateSetIbdRequestApplicationsProduct product,
      UpdateSetIbdRequestApplicationsGear gear,
      UpdateSetIbdRequestApplicationsSpeed speed,
      List assistModes,
      Boolean assistModesLocked,
      int mask,
      DefaultConstructorMarker marker
   ) {
      this(
         product,
         gear,
         speed,
         assistModes,
         (Boolean)((mask & 16) != 0 ? null : assistModesLocked)
      );
   }

   @NotNull
   public final UpdateSetIbdRequestApplicationsProduct getProduct() {
      return this.product;
   }

   @NotNull
   public final UpdateSetIbdRequestApplicationsGear getGear() {
      return this.gear;
   }

   @NotNull
   public final UpdateSetIbdRequestApplicationsSpeed getSpeed() {
      return this.speed;
   }

   @NotNull
   public final List<UpdateSetIbdRequestApplicationsAssistModes> getAssistModes() {
      return this.assistModes;
   }

   @Nullable
   public final Boolean getAssistModesLocked() {
      return this.assistModesLocked;
   }

   @NotNull
   public final UpdateSetIbdRequestApplicationsProduct component1() {
      return this.product;
   }

   @NotNull
   public final UpdateSetIbdRequestApplicationsGear component2() {
      return this.gear;
   }

   @NotNull
   public final UpdateSetIbdRequestApplicationsSpeed component3() {
      return this.speed;
   }

   @NotNull
   public final List<UpdateSetIbdRequestApplicationsAssistModes> component4() {
      return this.assistModes;
   }

   @Nullable
   public final Boolean component5() {
      return this.assistModesLocked;
   }

   @NotNull
   public final UpdateSetIbdRequestApplications copy(
      @Json(name = "product") @NotNull UpdateSetIbdRequestApplicationsProduct product,
      @Json(name = "gear") @NotNull UpdateSetIbdRequestApplicationsGear gear,
      @Json(name = "speed") @NotNull UpdateSetIbdRequestApplicationsSpeed speed,
      @Json(name = "assistModes") @NotNull List<UpdateSetIbdRequestApplicationsAssistModes> assistModes,
      @Json(name = "assistModesLocked") @Nullable Boolean assistModesLocked
   ) {
      Intrinsics.checkNotNullParameter(product, "product");
      Intrinsics.checkNotNullParameter(gear, "gear");
      Intrinsics.checkNotNullParameter(speed, "speed");
      Intrinsics.checkNotNullParameter(assistModes, "assistModes");
      return new UpdateSetIbdRequestApplications(product, gear, speed, assistModes, assistModesLocked);
   }

   public static UpdateSetIbdRequestApplications copy$default(
      UpdateSetIbdRequestApplications self,
      UpdateSetIbdRequestApplicationsProduct product,
      UpdateSetIbdRequestApplicationsGear gear,
      UpdateSetIbdRequestApplicationsSpeed speed,
      List assistModes,
      Boolean assistModesLocked,
      int mask,
      Object marker
   ) {
      if ((mask & 1) != 0) {
         product = self.product;
      }

      if ((mask & 2) != 0) {
         gear = self.gear;
      }

      if ((mask & 4) != 0) {
         speed = self.speed;
      }

      if ((mask & 8) != 0) {
         assistModes = self.assistModes;
      }

      if ((mask & 16) != 0) {
         assistModesLocked = self.assistModesLocked;
      }

      return self.copy(product, gear, speed, assistModes, assistModesLocked);
   }

   @NotNull
   @Override
   public String toString() {
      return "UpdateSetIbdRequestApplications(product="
         + this.product
         + ", gear="
         + this.gear
         + ", speed="
         + this.speed
         + ", assistModes="
         + this.assistModes
         + ", assistModesLocked="
         + this.assistModesLocked
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.product.hashCode();
      result = result * 31 + this.gear.hashCode();
      result = result * 31 + this.speed.hashCode();
      result = result * 31 + this.assistModes.hashCode();
      return result * 31 + (this.assistModesLocked == null ? 0 : this.assistModesLocked.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof UpdateSetIbdRequestApplications otherUpdateSetIbdRequestApplications)) {
         return false;
      } else if (!Intrinsics.areEqual(this.product, otherUpdateSetIbdRequestApplications.product)) {
         return false;
      } else if (!Intrinsics.areEqual(this.gear, otherUpdateSetIbdRequestApplications.gear)) {
         return false;
      } else if (!Intrinsics.areEqual(this.speed, otherUpdateSetIbdRequestApplications.speed)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.assistModes, otherUpdateSetIbdRequestApplications.assistModes)
            ? false
            : Intrinsics.areEqual(this.assistModesLocked, otherUpdateSetIbdRequestApplications.assistModesLocked);
      }
   }
}
