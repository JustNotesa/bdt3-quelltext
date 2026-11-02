package com.bosch.ebike.diagnostic.service.bes2.data;

import com.vdurmont.semver4j.Semver;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u00a2\u0006\u0002\u0010\u000eJ\t\u0010\u001b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001d\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u001e\u001a\u00020\tH\u00c6\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\rH\u00c6\u0003JI\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rH\u00c6\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010%\u001a\u00020&H\u00d6\u0001J\b\u0010'\u001a\u00020\rH\u0016R\u0013\u0010\f\u001a\u0004\u0018\u00010\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a\u00a8\u0006(",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2UpdatePackage;",
         "",
         "step",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2UpdateStep;",
         "componentType",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType;",
         "softwareVersion",
         "Lcom/vdurmont/semver4j/Semver;",
         "flashData",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2FlashData;",
         "productLine",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2DuProductLine;",
         "applicationId",
         "",
         "(Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2UpdateStep;Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType;Lcom/vdurmont/semver4j/Semver;Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2FlashData;Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2DuProductLine;Ljava/lang/String;)V",
         "getApplicationId",
         "()Ljava/lang/String;",
         "getComponentType",
         "()Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType;",
         "getFlashData",
         "()Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2FlashData;",
         "getProductLine",
         "()Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2DuProductLine;",
         "getSoftwareVersion",
         "()Lcom/vdurmont/semver4j/Semver;",
         "getStep",
         "()Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2UpdateStep;",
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
         "eds-domain-bes2"
   }
)
public final class Bes2UpdatePackage {
   @NotNull
   private final Bes2UpdateStep step;
   @NotNull
   private final Bes2ComponentType componentType;
   @NotNull
   private final Semver softwareVersion;
   @NotNull
   private final Bes2FlashData flashData;
   @Nullable
   private final Bes2DuProductLine productLine;
   @Nullable
   private final String applicationId;

   public Bes2UpdatePackage(
      @NotNull Bes2UpdateStep step,
      @NotNull Bes2ComponentType componentType,
      @NotNull Semver softwareVersion,
      @NotNull Bes2FlashData flashData,
      @Nullable Bes2DuProductLine productLine,
      @Nullable String applicationId
   ) {
      super();
      Intrinsics.checkNotNullParameter(step, "step");
      Intrinsics.checkNotNullParameter(componentType, "componentType");
      Intrinsics.checkNotNullParameter(softwareVersion, "softwareVersion");
      Intrinsics.checkNotNullParameter(flashData, "flashData");
      this.step = step;
      this.componentType = componentType;
      this.softwareVersion = softwareVersion;
      this.flashData = flashData;
      this.productLine = productLine;
      this.applicationId = applicationId;
   }

   public Bes2UpdatePackage(
      Bes2UpdateStep step,
      Bes2ComponentType componentType,
      Semver softwareVersion,
      Bes2FlashData flashData,
      Bes2DuProductLine productLine,
      String applicationId,
      int mask,
      DefaultConstructorMarker marker
   ) {
      this(step, componentType, softwareVersion, flashData, (mask & 16) != 0 ? null : productLine, (mask & 32) != 0 ? null : applicationId);
   }

   @NotNull
   public final Bes2UpdateStep getStep() {
      return this.step;
   }

   @NotNull
   public final Bes2ComponentType getComponentType() {
      return this.componentType;
   }

   @NotNull
   public final Semver getSoftwareVersion() {
      return this.softwareVersion;
   }

   @NotNull
   public final Bes2FlashData getFlashData() {
      return this.flashData;
   }

   @Nullable
   public final Bes2DuProductLine getProductLine() {
      return this.productLine;
   }

   @Nullable
   public final String getApplicationId() {
      return this.applicationId;
   }

   @NotNull
   @Override
   public String toString() {
      Bes2UpdateStep step = this.step;
      Bes2ComponentType componentType = this.componentType;
      Semver softwareVersion = this.softwareVersion;
      Bes2FlashDataSet fblData = this.flashData.getFblData();
      return step
         + ", "
         + componentType
         + ", "
         + softwareVersion
         + ", Driver: "
         + (fblData != null ? fblData.getDataSize() : null)
         + ", Firmware: "
         + this.flashData.getAppData().getDataSize();
   }

   @NotNull
   public final Bes2UpdateStep component1() {
      return this.step;
   }

   @NotNull
   public final Bes2ComponentType component2() {
      return this.componentType;
   }

   @NotNull
   public final Semver component3() {
      return this.softwareVersion;
   }

   @NotNull
   public final Bes2FlashData component4() {
      return this.flashData;
   }

   @Nullable
   public final Bes2DuProductLine component5() {
      return this.productLine;
   }

   @Nullable
   public final String component6() {
      return this.applicationId;
   }

   @NotNull
   public final Bes2UpdatePackage copy(
      @NotNull Bes2UpdateStep step,
      @NotNull Bes2ComponentType componentType,
      @NotNull Semver softwareVersion,
      @NotNull Bes2FlashData flashData,
      @Nullable Bes2DuProductLine productLine,
      @Nullable String applicationId
   ) {
      Intrinsics.checkNotNullParameter(step, "step");
      Intrinsics.checkNotNullParameter(componentType, "componentType");
      Intrinsics.checkNotNullParameter(softwareVersion, "softwareVersion");
      Intrinsics.checkNotNullParameter(flashData, "flashData");
      return new Bes2UpdatePackage(step, componentType, softwareVersion, flashData, productLine, applicationId);
   }

   public static Bes2UpdatePackage copy$default(
      Bes2UpdatePackage this$0,
      Bes2UpdateStep step,
      Bes2ComponentType componentType,
      Semver softwareVersion,
      Bes2FlashData flashData,
      Bes2DuProductLine productLine,
      String applicationId,
      int mask,
      Object marker
   ) {
      if ((mask & 1) != 0) {
         step = this$0.step;
      }

      if ((mask & 2) != 0) {
         componentType = this$0.componentType;
      }

      if ((mask & 4) != 0) {
         softwareVersion = this$0.softwareVersion;
      }

      if ((mask & 8) != 0) {
         flashData = this$0.flashData;
      }

      if ((mask & 16) != 0) {
         productLine = this$0.productLine;
      }

      if ((mask & 32) != 0) {
         applicationId = this$0.applicationId;
      }

      return this$0.copy(step, componentType, softwareVersion, flashData, productLine, applicationId);
   }

   @Override
   public int hashCode() {
      int result = this.step.hashCode();
      result = result * 31 + this.componentType.hashCode();
      result = result * 31 + this.softwareVersion.hashCode();
      result = result * 31 + this.flashData.hashCode();
      result = result * 31 + (this.productLine == null ? 0 : this.productLine.hashCode());
      return result * 31 + (this.applicationId == null ? 0 : this.applicationId.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Bes2UpdatePackage otherBes2UpdatePackage)) {
         return false;
      } else if (this.step != otherBes2UpdatePackage.step) {
         return false;
      } else if (this.componentType != otherBes2UpdatePackage.componentType) {
         return false;
      } else if (!Intrinsics.areEqual(this.softwareVersion, otherBes2UpdatePackage.softwareVersion)) {
         return false;
      } else if (!Intrinsics.areEqual(this.flashData, otherBes2UpdatePackage.flashData)) {
         return false;
      } else {
         return this.productLine != otherBes2UpdatePackage.productLine ? false : Intrinsics.areEqual(this.applicationId, otherBes2UpdatePackage.applicationId);
      }
   }
}
