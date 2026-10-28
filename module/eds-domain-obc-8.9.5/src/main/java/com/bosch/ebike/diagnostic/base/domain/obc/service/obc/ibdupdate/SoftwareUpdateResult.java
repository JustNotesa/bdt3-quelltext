package com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate;

import com.bosch.ebike.diagnostic.data.softwareupdate.ApplicationUpdateDetails;
import com.bosch.ebike.diagnostic.data.softwareupdate.AssistModeUpdateDetails;
import com.bosch.ebike.diagnostic.data.softwareupdate.SoftwareUpdateGeneralInfo;
import java.util.ArrayList;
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
   d1 = "\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0002\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u0005H\u00c6\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\nH\u00c6\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\nH\u00c6\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\nH\u00c6\u0003JW\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\nH\u00c6\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010!\u001a\u00020\"H\u00d6\u0001J\t\u0010#\u001a\u00020$H\u00d6\u0001R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\f\u001a\u0004\u0018\u00010\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012\u00a8\u0006%",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/SoftwareUpdateResult;",
         "",
         "softwareUpdateGeneralInfo",
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/SoftwareUpdateGeneralInfo;",
         "assistModeUpdateDetails",
         "",
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/AssistModeUpdateDetails;",
         "componentUpdateDetails",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/ComponentSoftwareUpdateDetails;",
         "gearShift",
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/ApplicationUpdateDetails;",
         "product",
         "speedRegion",
         "(Lcom/bosch/ebike/diagnostic/data/softwareupdate/SoftwareUpdateGeneralInfo;Ljava/util/List;Ljava/util/List;Lcom/bosch/ebike/diagnostic/data/softwareupdate/ApplicationUpdateDetails;Lcom/bosch/ebike/diagnostic/data/softwareupdate/ApplicationUpdateDetails;Lcom/bosch/ebike/diagnostic/data/softwareupdate/ApplicationUpdateDetails;)V",
         "getAssistModeUpdateDetails",
         "()Ljava/util/List;",
         "getComponentUpdateDetails",
         "getGearShift",
         "()Lcom/bosch/ebike/diagnostic/data/softwareupdate/ApplicationUpdateDetails;",
         "getProduct",
         "getSoftwareUpdateGeneralInfo",
         "()Lcom/bosch/ebike/diagnostic/data/softwareupdate/SoftwareUpdateGeneralInfo;",
         "getSpeedRegion",
         "component1",
         "component2",
         "component3",
         "component4",
         "component5",
         "component6",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "",
         "eds-domain-obc"
   }
)
public final class SoftwareUpdateResult {
   @NotNull
   private final SoftwareUpdateGeneralInfo softwareUpdateGeneralInfo;
   @NotNull
   private final List<AssistModeUpdateDetails> assistModeUpdateDetails;
   @NotNull
   private final List<ComponentSoftwareUpdateDetails> componentUpdateDetails;
   @Nullable
   private final ApplicationUpdateDetails gearShift;
   @Nullable
   private final ApplicationUpdateDetails product;
   @Nullable
   private final ApplicationUpdateDetails speedRegion;

   public SoftwareUpdateResult(
      @NotNull SoftwareUpdateGeneralInfo softwareUpdateGeneralInfo,
      @NotNull List<AssistModeUpdateDetails> assistModeUpdateDetails,
      @NotNull List<ComponentSoftwareUpdateDetails> componentUpdateDetails,
      @Nullable ApplicationUpdateDetails gearShift,
      @Nullable ApplicationUpdateDetails product,
      @Nullable ApplicationUpdateDetails speedRegion
   ) {
      super();
      Intrinsics.checkNotNullParameter(softwareUpdateGeneralInfo, "softwareUpdateGeneralInfo");
      Intrinsics.checkNotNullParameter(assistModeUpdateDetails, "assistModeUpdateDetails");
      Intrinsics.checkNotNullParameter(componentUpdateDetails, "componentUpdateDetails");
      this.softwareUpdateGeneralInfo = softwareUpdateGeneralInfo;
      this.assistModeUpdateDetails = assistModeUpdateDetails;
      this.componentUpdateDetails = componentUpdateDetails;
      this.gearShift = gearShift;
      this.product = product;
      this.speedRegion = speedRegion;
   }

   public SoftwareUpdateResult(
      SoftwareUpdateGeneralInfo var1,
      List var2,
      List var3,
      ApplicationUpdateDetails var4,
      ApplicationUpdateDetails var5,
      ApplicationUpdateDetails var6,
      int var7,
      DefaultConstructorMarker var8
   ) {
      if ((var7 & 2) != 0) {
         var2 = new ArrayList();
      }

      if ((var7 & 4) != 0) {
         var3 = new ArrayList();
      }

      if ((var7 & 8) != 0) {
         var4 = null;
      }

      if ((var7 & 16) != 0) {
         var5 = null;
      }

      if ((var7 & 32) != 0) {
         var6 = null;
      }

      this(var1, var2, var3, var4, var5, var6);
   }

   @NotNull
   public final SoftwareUpdateGeneralInfo getSoftwareUpdateGeneralInfo() {
      return this.softwareUpdateGeneralInfo;
   }

   @NotNull
   public final List<AssistModeUpdateDetails> getAssistModeUpdateDetails() {
      return this.assistModeUpdateDetails;
   }

   @NotNull
   public final List<ComponentSoftwareUpdateDetails> getComponentUpdateDetails() {
      return this.componentUpdateDetails;
   }

   @Nullable
   public final ApplicationUpdateDetails getGearShift() {
      return this.gearShift;
   }

   @Nullable
   public final ApplicationUpdateDetails getProduct() {
      return this.product;
   }

   @Nullable
   public final ApplicationUpdateDetails getSpeedRegion() {
      return this.speedRegion;
   }

   @NotNull
   public final SoftwareUpdateGeneralInfo component1() {
      return this.softwareUpdateGeneralInfo;
   }

   @NotNull
   public final List<AssistModeUpdateDetails> component2() {
      return this.assistModeUpdateDetails;
   }

   @NotNull
   public final List<ComponentSoftwareUpdateDetails> component3() {
      return this.componentUpdateDetails;
   }

   @Nullable
   public final ApplicationUpdateDetails component4() {
      return this.gearShift;
   }

   @Nullable
   public final ApplicationUpdateDetails component5() {
      return this.product;
   }

   @Nullable
   public final ApplicationUpdateDetails component6() {
      return this.speedRegion;
   }

   @NotNull
   public final SoftwareUpdateResult copy(
      @NotNull SoftwareUpdateGeneralInfo softwareUpdateGeneralInfo,
      @NotNull List<AssistModeUpdateDetails> assistModeUpdateDetails,
      @NotNull List<ComponentSoftwareUpdateDetails> componentUpdateDetails,
      @Nullable ApplicationUpdateDetails gearShift,
      @Nullable ApplicationUpdateDetails product,
      @Nullable ApplicationUpdateDetails speedRegion
   ) {
      Intrinsics.checkNotNullParameter(softwareUpdateGeneralInfo, "softwareUpdateGeneralInfo");
      Intrinsics.checkNotNullParameter(assistModeUpdateDetails, "assistModeUpdateDetails");
      Intrinsics.checkNotNullParameter(componentUpdateDetails, "componentUpdateDetails");
      return new SoftwareUpdateResult(softwareUpdateGeneralInfo, assistModeUpdateDetails, componentUpdateDetails, gearShift, product, speedRegion);
   }

   public static SoftwareUpdateResult copy$default(
      SoftwareUpdateResult var0,
      SoftwareUpdateGeneralInfo var1,
      List var2,
      List var3,
      ApplicationUpdateDetails var4,
      ApplicationUpdateDetails var5,
      ApplicationUpdateDetails var6,
      int var7,
      Object var8
   ) {
      if ((var7 & 1) != 0) {
         var1 = var0.softwareUpdateGeneralInfo;
      }

      if ((var7 & 2) != 0) {
         var2 = var0.assistModeUpdateDetails;
      }

      if ((var7 & 4) != 0) {
         var3 = var0.componentUpdateDetails;
      }

      if ((var7 & 8) != 0) {
         var4 = var0.gearShift;
      }

      if ((var7 & 16) != 0) {
         var5 = var0.product;
      }

      if ((var7 & 32) != 0) {
         var6 = var0.speedRegion;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6);
   }

   @NotNull
   @Override
   public String toString() {
      return "SoftwareUpdateResult(softwareUpdateGeneralInfo="
         + this.softwareUpdateGeneralInfo
         + ", assistModeUpdateDetails="
         + this.assistModeUpdateDetails
         + ", componentUpdateDetails="
         + this.componentUpdateDetails
         + ", gearShift="
         + this.gearShift
         + ", product="
         + this.product
         + ", speedRegion="
         + this.speedRegion
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.softwareUpdateGeneralInfo.hashCode();
      result = result * 31 + this.assistModeUpdateDetails.hashCode();
      result = result * 31 + this.componentUpdateDetails.hashCode();
      result = result * 31 + (this.gearShift == null ? 0 : this.gearShift.hashCode());
      result = result * 31 + (this.product == null ? 0 : this.product.hashCode());
      return result * 31 + (this.speedRegion == null ? 0 : this.speedRegion.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof SoftwareUpdateResult var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.softwareUpdateGeneralInfo, var2.softwareUpdateGeneralInfo)) {
         return false;
      } else if (!Intrinsics.areEqual(this.assistModeUpdateDetails, var2.assistModeUpdateDetails)) {
         return false;
      } else if (!Intrinsics.areEqual(this.componentUpdateDetails, var2.componentUpdateDetails)) {
         return false;
      } else if (!Intrinsics.areEqual(this.gearShift, var2.gearShift)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.product, var2.product) ? false : Intrinsics.areEqual(this.speedRegion, var2.speedRegion);
      }
   }
}
