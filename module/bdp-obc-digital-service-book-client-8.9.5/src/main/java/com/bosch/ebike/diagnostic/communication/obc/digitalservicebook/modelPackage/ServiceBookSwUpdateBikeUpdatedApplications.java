package com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage;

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
   d1 = "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u000e\b\u0001\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0002\u0010\tJ\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J=\u0010\u0014\u001a\u00020\u00002\u000e\b\u0003\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0006H\u00c6\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001J\t\u0010\u001a\u001a\u00020\u001bH\u00d6\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r\u00a8\u0006\u001c",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookSwUpdateBikeUpdatedApplications;",
         "",
         "assistModes",
         "",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookAssistModeUpdateDetails;",
         "product",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookApplicationUpdateDetails;",
         "gear",
         "speed",
         "(Ljava/util/List;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookApplicationUpdateDetails;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookApplicationUpdateDetails;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookApplicationUpdateDetails;)V",
         "getAssistModes",
         "()Ljava/util/List;",
         "getGear",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookApplicationUpdateDetails;",
         "getProduct",
         "getSpeed",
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
         "bdp-obc-digital-service-book-client"
   }
)
public final class ServiceBookSwUpdateBikeUpdatedApplications {
   @NotNull
   private final List<ServiceBookAssistModeUpdateDetails> assistModes;
   @Nullable
   private final ServiceBookApplicationUpdateDetails product;
   @Nullable
   private final ServiceBookApplicationUpdateDetails gear;
   @Nullable
   private final ServiceBookApplicationUpdateDetails speed;

   public ServiceBookSwUpdateBikeUpdatedApplications(
      @Json(name = "assistModes") @NotNull List<ServiceBookAssistModeUpdateDetails> assistModes,
      @Json(name = "product") @Nullable ServiceBookApplicationUpdateDetails product,
      @Json(name = "gear") @Nullable ServiceBookApplicationUpdateDetails gear,
      @Json(name = "speed") @Nullable ServiceBookApplicationUpdateDetails speed
   ) {
      super();
      Intrinsics.checkNotNullParameter(assistModes, "assistModes");
      this.assistModes = assistModes;
      this.product = product;
      this.gear = gear;
      this.speed = speed;
   }

   public ServiceBookSwUpdateBikeUpdatedApplications(
      List var1,
      ServiceBookApplicationUpdateDetails var2,
      ServiceBookApplicationUpdateDetails var3,
      ServiceBookApplicationUpdateDetails var4,
      int var5,
      DefaultConstructorMarker var6
   ) {
      if ((var5 & 2) != 0) {
         var2 = null;
      }

      if ((var5 & 4) != 0) {
         var3 = null;
      }

      if ((var5 & 8) != 0) {
         var4 = null;
      }

      this(var1, var2, var3, var4);
   }

   @NotNull
   public final List<ServiceBookAssistModeUpdateDetails> getAssistModes() {
      return this.assistModes;
   }

   @Nullable
   public final ServiceBookApplicationUpdateDetails getProduct() {
      return this.product;
   }

   @Nullable
   public final ServiceBookApplicationUpdateDetails getGear() {
      return this.gear;
   }

   @Nullable
   public final ServiceBookApplicationUpdateDetails getSpeed() {
      return this.speed;
   }

   @NotNull
   public final List<ServiceBookAssistModeUpdateDetails> component1() {
      return this.assistModes;
   }

   @Nullable
   public final ServiceBookApplicationUpdateDetails component2() {
      return this.product;
   }

   @Nullable
   public final ServiceBookApplicationUpdateDetails component3() {
      return this.gear;
   }

   @Nullable
   public final ServiceBookApplicationUpdateDetails component4() {
      return this.speed;
   }

   @NotNull
   public final ServiceBookSwUpdateBikeUpdatedApplications copy(
      @Json(name = "assistModes") @NotNull List<ServiceBookAssistModeUpdateDetails> assistModes,
      @Json(name = "product") @Nullable ServiceBookApplicationUpdateDetails product,
      @Json(name = "gear") @Nullable ServiceBookApplicationUpdateDetails gear,
      @Json(name = "speed") @Nullable ServiceBookApplicationUpdateDetails speed
   ) {
      Intrinsics.checkNotNullParameter(assistModes, "assistModes");
      return new ServiceBookSwUpdateBikeUpdatedApplications(assistModes, product, gear, speed);
   }

   public static ServiceBookSwUpdateBikeUpdatedApplications copy$default(
      ServiceBookSwUpdateBikeUpdatedApplications var0,
      List var1,
      ServiceBookApplicationUpdateDetails var2,
      ServiceBookApplicationUpdateDetails var3,
      ServiceBookApplicationUpdateDetails var4,
      int var5,
      Object var6
   ) {
      if ((var5 & 1) != 0) {
         var1 = var0.assistModes;
      }

      if ((var5 & 2) != 0) {
         var2 = var0.product;
      }

      if ((var5 & 4) != 0) {
         var3 = var0.gear;
      }

      if ((var5 & 8) != 0) {
         var4 = var0.speed;
      }

      return var0.copy(var1, var2, var3, var4);
   }

   @NotNull
   @Override
   public String toString() {
      return "ServiceBookSwUpdateBikeUpdatedApplications(assistModes="
         + this.assistModes
         + ", product="
         + this.product
         + ", gear="
         + this.gear
         + ", speed="
         + this.speed
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.assistModes.hashCode();
      result = result * 31 + (this.product == null ? 0 : this.product.hashCode());
      result = result * 31 + (this.gear == null ? 0 : this.gear.hashCode());
      return result * 31 + (this.speed == null ? 0 : this.speed.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ServiceBookSwUpdateBikeUpdatedApplications var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.assistModes, var2.assistModes)) {
         return false;
      } else if (!Intrinsics.areEqual(this.product, var2.product)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.gear, var2.gear) ? false : Intrinsics.areEqual(this.speed, var2.speed);
      }
   }
}
