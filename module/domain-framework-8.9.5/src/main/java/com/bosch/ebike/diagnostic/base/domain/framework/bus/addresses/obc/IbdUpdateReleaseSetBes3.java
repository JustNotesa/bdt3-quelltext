package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.IbdVersionInfoBes3;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.UpdateSetsResponseAttributes.ReleaseState;
import com.vdurmont.semver4j.Semver;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0083\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u000e\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u00a2\u0006\u0002\u0010\u0016J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u000eH\u00c6\u0003J\u000f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u00c6\u0003J\t\u0010.\u001a\u00020\u0015H\u00c6\u0003J\t\u0010/\u001a\u00020\u0005H\u00c6\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\t\u00102\u001a\u00020\u000bH\u00c6\u0003J\u000f\u00103\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u00c6\u0003J\u000f\u00104\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u00c6\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u000eH\u00c6\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u000eH\u00c6\u0003J\u009f\u0001\u00107\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000e2\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0002\u0010\u0014\u001a\u00020\u0015H\u00c6\u0001J\u0013\u00108\u001a\u0002092\b\u0010:\u001a\u0004\u0018\u00010;H\u00d6\u0003J\t\u0010<\u001a\u00020=H\u00d6\u0001J\t\u0010>\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0014\u001a\u00020\u0015\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u001aR\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010*\u00a8\u0006?",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdUpdateReleaseSetBes3;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdUpdateReleaseSet;",
         "id",
         "Ljava/util/UUID;",
         "name",
         "",
         "releaseState",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsResponseAttributes$ReleaseState;",
         "lastChangedAt",
         "Ljava/time/OffsetDateTime;",
         "minimumBdpVersion",
         "Lcom/vdurmont/semver4j/Semver;",
         "firmwares",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/IbdVersionInfoBes3;",
         "bootloaders",
         "duProduct",
         "duGearshift",
         "duSpeedRegion",
         "duAssistModes",
         "bikeInformation",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/BikeInformation;",
         "(Ljava/util/UUID;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsResponseAttributes$ReleaseState;Ljava/time/OffsetDateTime;Lcom/vdurmont/semver4j/Semver;Ljava/util/List;Ljava/util/List;Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/IbdVersionInfoBes3;Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/IbdVersionInfoBes3;Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/IbdVersionInfoBes3;Ljava/util/List;Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/BikeInformation;)V",
         "getBikeInformation",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/BikeInformation;",
         "getBootloaders",
         "()Ljava/util/List;",
         "getDuAssistModes",
         "getDuGearshift",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/IbdVersionInfoBes3;",
         "getDuProduct",
         "getDuSpeedRegion",
         "getFirmwares",
         "getId",
         "()Ljava/util/UUID;",
         "getLastChangedAt",
         "()Ljava/time/OffsetDateTime;",
         "getMinimumBdpVersion",
         "()Lcom/vdurmont/semver4j/Semver;",
         "getName",
         "()Ljava/lang/String;",
         "getReleaseState",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsResponseAttributes$ReleaseState;",
         "component1",
         "component10",
         "component11",
         "component12",
         "component2",
         "component3",
         "component4",
         "component5",
         "component6",
         "component7",
         "component8",
         "component9",
         "copy",
         "equals",
         "",
         "other",
         "",
         "hashCode",
         "",
         "toString",
         "domain-framework"
   }
)
public final class IbdUpdateReleaseSetBes3 implements IbdUpdateReleaseSet {
   @Nullable
   private final UUID id;
   @NotNull
   private final String name;
   @Nullable
   private final ReleaseState releaseState;
   @Nullable
   private final OffsetDateTime lastChangedAt;
   @NotNull
   private final Semver minimumBdpVersion;
   @NotNull
   private final List<IbdVersionInfoBes3> firmwares;
   @NotNull
   private final List<IbdVersionInfoBes3> bootloaders;
   @Nullable
   private final IbdVersionInfoBes3 duProduct;
   @Nullable
   private final IbdVersionInfoBes3 duGearshift;
   @Nullable
   private final IbdVersionInfoBes3 duSpeedRegion;
   @NotNull
   private final List<IbdVersionInfoBes3> duAssistModes;
   @NotNull
   private final BikeInformation bikeInformation;

   public IbdUpdateReleaseSetBes3(
      @Nullable UUID id,
      @NotNull String name,
      @Nullable ReleaseState releaseState,
      @Nullable OffsetDateTime lastChangedAt,
      @NotNull Semver minimumBdpVersion,
      @NotNull List<? extends IbdVersionInfoBes3> firmwares,
      @NotNull List<? extends IbdVersionInfoBes3> bootloaders,
      @Nullable IbdVersionInfoBes3 duProduct,
      @Nullable IbdVersionInfoBes3 duGearshift,
      @Nullable IbdVersionInfoBes3 duSpeedRegion,
      @NotNull List<? extends IbdVersionInfoBes3> duAssistModes,
      @NotNull BikeInformation bikeInformation
   ) {
      super();
      Intrinsics.checkNotNullParameter(name, "name");
      Intrinsics.checkNotNullParameter(minimumBdpVersion, "minimumBdpVersion");
      Intrinsics.checkNotNullParameter(firmwares, "firmwares");
      Intrinsics.checkNotNullParameter(bootloaders, "bootloaders");
      Intrinsics.checkNotNullParameter(duAssistModes, "duAssistModes");
      Intrinsics.checkNotNullParameter(bikeInformation, "bikeInformation");
      this.id = id;
      this.name = name;
      this.releaseState = releaseState;
      this.lastChangedAt = lastChangedAt;
      this.minimumBdpVersion = minimumBdpVersion;
      this.firmwares = (List)firmwares;
      this.bootloaders = (List)bootloaders;
      this.duProduct = duProduct;
      this.duGearshift = duGearshift;
      this.duSpeedRegion = duSpeedRegion;
      this.duAssistModes = (List)duAssistModes;
      this.bikeInformation = bikeInformation;
   }

   @Nullable
   @Override
   public UUID getId() {
      return this.id;
   }

   @NotNull
   @Override
   public String getName() {
      return this.name;
   }

   @Nullable
   public final ReleaseState getReleaseState() {
      return this.releaseState;
   }

   @Nullable
   public final OffsetDateTime getLastChangedAt() {
      return this.lastChangedAt;
   }

   @NotNull
   @Override
   public Semver getMinimumBdpVersion() {
      return this.minimumBdpVersion;
   }

   @NotNull
   public final List<IbdVersionInfoBes3> getFirmwares() {
      return this.firmwares;
   }

   @NotNull
   public final List<IbdVersionInfoBes3> getBootloaders() {
      return this.bootloaders;
   }

   @Nullable
   public final IbdVersionInfoBes3 getDuProduct() {
      return this.duProduct;
   }

   @Nullable
   public final IbdVersionInfoBes3 getDuGearshift() {
      return this.duGearshift;
   }

   @Nullable
   public final IbdVersionInfoBes3 getDuSpeedRegion() {
      return this.duSpeedRegion;
   }

   @NotNull
   public final List<IbdVersionInfoBes3> getDuAssistModes() {
      return this.duAssistModes;
   }

   @NotNull
   public final BikeInformation getBikeInformation() {
      return this.bikeInformation;
   }

   @Nullable
   public final UUID component1() {
      return this.getId();
   }

   @NotNull
   public final String component2() {
      return this.getName();
   }

   @Nullable
   public final ReleaseState component3() {
      return this.releaseState;
   }

   @Nullable
   public final OffsetDateTime component4() {
      return this.lastChangedAt;
   }

   @NotNull
   public final Semver component5() {
      return this.getMinimumBdpVersion();
   }

   @NotNull
   public final List<IbdVersionInfoBes3> component6() {
      return this.firmwares;
   }

   @NotNull
   public final List<IbdVersionInfoBes3> component7() {
      return this.bootloaders;
   }

   @Nullable
   public final IbdVersionInfoBes3 component8() {
      return this.duProduct;
   }

   @Nullable
   public final IbdVersionInfoBes3 component9() {
      return this.duGearshift;
   }

   @Nullable
   public final IbdVersionInfoBes3 component10() {
      return this.duSpeedRegion;
   }

   @NotNull
   public final List<IbdVersionInfoBes3> component11() {
      return this.duAssistModes;
   }

   @NotNull
   public final BikeInformation component12() {
      return this.bikeInformation;
   }

   @NotNull
   public final IbdUpdateReleaseSetBes3 copy(
      @Nullable UUID id,
      @NotNull String name,
      @Nullable ReleaseState releaseState,
      @Nullable OffsetDateTime lastChangedAt,
      @NotNull Semver minimumBdpVersion,
      @NotNull List<? extends IbdVersionInfoBes3> firmwares,
      @NotNull List<? extends IbdVersionInfoBes3> bootloaders,
      @Nullable IbdVersionInfoBes3 duProduct,
      @Nullable IbdVersionInfoBes3 duGearshift,
      @Nullable IbdVersionInfoBes3 duSpeedRegion,
      @NotNull List<? extends IbdVersionInfoBes3> duAssistModes,
      @NotNull BikeInformation bikeInformation
   ) {
      Intrinsics.checkNotNullParameter(name, "name");
      Intrinsics.checkNotNullParameter(minimumBdpVersion, "minimumBdpVersion");
      Intrinsics.checkNotNullParameter(firmwares, "firmwares");
      Intrinsics.checkNotNullParameter(bootloaders, "bootloaders");
      Intrinsics.checkNotNullParameter(duAssistModes, "duAssistModes");
      Intrinsics.checkNotNullParameter(bikeInformation, "bikeInformation");
      return new IbdUpdateReleaseSetBes3(
         id,
         name,
         releaseState,
         lastChangedAt,
         minimumBdpVersion,
         firmwares,
         bootloaders,
         duProduct,
         duGearshift,
         duSpeedRegion,
         duAssistModes,
         bikeInformation
      );
   }

   public static IbdUpdateReleaseSetBes3 copy$default(
      IbdUpdateReleaseSetBes3 this$0,
      UUID id,
      String name,
      ReleaseState releaseState,
      OffsetDateTime lastChangedAt,
      Semver minimumBdpVersion,
      List firmwares,
      List bootloaders,
      IbdVersionInfoBes3 duProduct,
      IbdVersionInfoBes3 duGearshift,
      IbdVersionInfoBes3 duSpeedRegion,
      List duAssistModes,
      BikeInformation bikeInformation,
      int mask,
      Object marker
   ) {
      if ((mask & 1) != 0) {
         id = this$0.getId();
      }

      if ((mask & 2) != 0) {
         name = this$0.getName();
      }

      if ((mask & 4) != 0) {
         releaseState = this$0.releaseState;
      }

      if ((mask & 8) != 0) {
         lastChangedAt = this$0.lastChangedAt;
      }

      if ((mask & 16) != 0) {
         minimumBdpVersion = this$0.getMinimumBdpVersion();
      }

      if ((mask & 32) != 0) {
         firmwares = this$0.firmwares;
      }

      if ((mask & 64) != 0) {
         bootloaders = this$0.bootloaders;
      }

      if ((mask & 128) != 0) {
         duProduct = this$0.duProduct;
      }

      if ((mask & 256) != 0) {
         duGearshift = this$0.duGearshift;
      }

      if ((mask & 512) != 0) {
         duSpeedRegion = this$0.duSpeedRegion;
      }

      if ((mask & 1024) != 0) {
         duAssistModes = this$0.duAssistModes;
      }

      if ((mask & 2048) != 0) {
         bikeInformation = this$0.bikeInformation;
      }

      return this$0.copy(id, name, releaseState, lastChangedAt, minimumBdpVersion, firmwares, bootloaders, duProduct, duGearshift, duSpeedRegion, duAssistModes, bikeInformation);
   }

   @NotNull
   @Override
   public String toString() {
      return "IbdUpdateReleaseSetBes3(id="
         + this.getId()
         + ", name="
         + this.getName()
         + ", releaseState="
         + this.releaseState
         + ", lastChangedAt="
         + this.lastChangedAt
         + ", minimumBdpVersion="
         + this.getMinimumBdpVersion()
         + ", firmwares="
         + this.firmwares
         + ", bootloaders="
         + this.bootloaders
         + ", duProduct="
         + this.duProduct
         + ", duGearshift="
         + this.duGearshift
         + ", duSpeedRegion="
         + this.duSpeedRegion
         + ", duAssistModes="
         + this.duAssistModes
         + ", bikeInformation="
         + this.bikeInformation
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.getId() == null ? 0 : this.getId().hashCode();
      result = result * 31 + this.getName().hashCode();
      result = result * 31 + (this.releaseState == null ? 0 : this.releaseState.hashCode());
      result = result * 31 + (this.lastChangedAt == null ? 0 : this.lastChangedAt.hashCode());
      result = result * 31 + this.getMinimumBdpVersion().hashCode();
      result = result * 31 + this.firmwares.hashCode();
      result = result * 31 + this.bootloaders.hashCode();
      result = result * 31 + (this.duProduct == null ? 0 : this.duProduct.hashCode());
      result = result * 31 + (this.duGearshift == null ? 0 : this.duGearshift.hashCode());
      result = result * 31 + (this.duSpeedRegion == null ? 0 : this.duSpeedRegion.hashCode());
      result = result * 31 + this.duAssistModes.hashCode();
      return result * 31 + this.bikeInformation.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof IbdUpdateReleaseSetBes3 otherIbdUpdateReleaseSetBes3)) {
         return false;
      } else if (!Intrinsics.areEqual(this.getId(), otherIbdUpdateReleaseSetBes3.getId())) {
         return false;
      } else if (!Intrinsics.areEqual(this.getName(), otherIbdUpdateReleaseSetBes3.getName())) {
         return false;
      } else if (this.releaseState != otherIbdUpdateReleaseSetBes3.releaseState) {
         return false;
      } else if (!Intrinsics.areEqual(this.lastChangedAt, otherIbdUpdateReleaseSetBes3.lastChangedAt)) {
         return false;
      } else if (!Intrinsics.areEqual(this.getMinimumBdpVersion(), otherIbdUpdateReleaseSetBes3.getMinimumBdpVersion())) {
         return false;
      } else if (!Intrinsics.areEqual(this.firmwares, otherIbdUpdateReleaseSetBes3.firmwares)) {
         return false;
      } else if (!Intrinsics.areEqual(this.bootloaders, otherIbdUpdateReleaseSetBes3.bootloaders)) {
         return false;
      } else if (!Intrinsics.areEqual(this.duProduct, otherIbdUpdateReleaseSetBes3.duProduct)) {
         return false;
      } else if (!Intrinsics.areEqual(this.duGearshift, otherIbdUpdateReleaseSetBes3.duGearshift)) {
         return false;
      } else if (!Intrinsics.areEqual(this.duSpeedRegion, otherIbdUpdateReleaseSetBes3.duSpeedRegion)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.duAssistModes, otherIbdUpdateReleaseSetBes3.duAssistModes) ? false : Intrinsics.areEqual(this.bikeInformation, otherIbdUpdateReleaseSetBes3.bikeInformation);
      }
   }
}
