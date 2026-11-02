package com.bosch.ebike.diagnostic.data.softwareupdate;

import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\tH\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u000bH\u00c6\u0003J?\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u00c6\u0001J\u0013\u0010\u001d\u001a\u00020\u000b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001f\u001a\u00020 H\u00d6\u0001J\t\u0010!\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016\u00a8\u0006\"",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/SoftwareUpdateGeneralInfo;",
         "",
         "releaseSetId",
         "Ljava/util/UUID;",
         "releaseSetName",
         "",
         "updateSource",
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/SoftwareUpdateSource;",
         "bikeInfo",
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/SoftwareUpdateBikeInfo;",
         "forcedUpdate",
         "",
         "(Ljava/util/UUID;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/data/softwareupdate/SoftwareUpdateSource;Lcom/bosch/ebike/diagnostic/data/softwareupdate/SoftwareUpdateBikeInfo;Z)V",
         "getBikeInfo",
         "()Lcom/bosch/ebike/diagnostic/data/softwareupdate/SoftwareUpdateBikeInfo;",
         "getForcedUpdate",
         "()Z",
         "getReleaseSetId",
         "()Ljava/util/UUID;",
         "getReleaseSetName",
         "()Ljava/lang/String;",
         "getUpdateSource",
         "()Lcom/bosch/ebike/diagnostic/data/softwareupdate/SoftwareUpdateSource;",
         "component1",
         "component2",
         "component3",
         "component4",
         "component5",
         "copy",
         "equals",
         "other",
         "hashCode",
         "",
         "toString",
         "domain-bike"
   }
)
public final class SoftwareUpdateGeneralInfo {
   @Nullable
   private final UUID releaseSetId;
   @Nullable
   private final String releaseSetName;
   @NotNull
   private final SoftwareUpdateSource updateSource;
   @NotNull
   private final SoftwareUpdateBikeInfo bikeInfo;
   private final boolean forcedUpdate;

   public SoftwareUpdateGeneralInfo(
      @Nullable UUID releaseSetId,
      @Nullable String releaseSetName,
      @NotNull SoftwareUpdateSource updateSource,
      @NotNull SoftwareUpdateBikeInfo bikeInfo,
      boolean forcedUpdate
   ) {
      super();
      Intrinsics.checkNotNullParameter(updateSource, "updateSource");
      Intrinsics.checkNotNullParameter(bikeInfo, "bikeInfo");
      this.releaseSetId = releaseSetId;
      this.releaseSetName = releaseSetName;
      this.updateSource = updateSource;
      this.bikeInfo = bikeInfo;
      this.forcedUpdate = forcedUpdate;
   }

   public SoftwareUpdateGeneralInfo(
      UUID releaseSetId, String releaseSetName, SoftwareUpdateSource updateSource, SoftwareUpdateBikeInfo bikeInfo, boolean forcedUpdate, int mask, DefaultConstructorMarker marker
   ) {
      this(releaseSetId, releaseSetName, ((mask & 4) != 0 ? SoftwareUpdateSource.BDP : updateSource), bikeInfo, forcedUpdate);
   }

   @Nullable
   public final UUID getReleaseSetId() {
      return this.releaseSetId;
   }

   @Nullable
   public final String getReleaseSetName() {
      return this.releaseSetName;
   }

   @NotNull
   public final SoftwareUpdateSource getUpdateSource() {
      return this.updateSource;
   }

   @NotNull
   public final SoftwareUpdateBikeInfo getBikeInfo() {
      return this.bikeInfo;
   }

   public final boolean getForcedUpdate() {
      return this.forcedUpdate;
   }

   @Nullable
   public final UUID component1() {
      return this.releaseSetId;
   }

   @Nullable
   public final String component2() {
      return this.releaseSetName;
   }

   @NotNull
   public final SoftwareUpdateSource component3() {
      return this.updateSource;
   }

   @NotNull
   public final SoftwareUpdateBikeInfo component4() {
      return this.bikeInfo;
   }

   public final boolean component5() {
      return this.forcedUpdate;
   }

   @NotNull
   public final SoftwareUpdateGeneralInfo copy(
      @Nullable UUID releaseSetId,
      @Nullable String releaseSetName,
      @NotNull SoftwareUpdateSource updateSource,
      @NotNull SoftwareUpdateBikeInfo bikeInfo,
      boolean forcedUpdate
   ) {
      Intrinsics.checkNotNullParameter(updateSource, "updateSource");
      Intrinsics.checkNotNullParameter(bikeInfo, "bikeInfo");
      return new SoftwareUpdateGeneralInfo(releaseSetId, releaseSetName, updateSource, bikeInfo, forcedUpdate);
   }

   public static SoftwareUpdateGeneralInfo copy$default(
      SoftwareUpdateGeneralInfo self, UUID releaseSetId, String releaseSetName, SoftwareUpdateSource updateSource, SoftwareUpdateBikeInfo bikeInfo, boolean forcedUpdate, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         releaseSetId = self.releaseSetId;
      }

      if ((mask & 2) != 0) {
         releaseSetName = self.releaseSetName;
      }

      if ((mask & 4) != 0) {
         updateSource = self.updateSource;
      }

      if ((mask & 8) != 0) {
         bikeInfo = self.bikeInfo;
      }

      if ((mask & 16) != 0) {
         forcedUpdate = self.forcedUpdate;
      }

      return self.copy(releaseSetId, releaseSetName, updateSource, bikeInfo, forcedUpdate);
   }

   @NotNull
   @Override
   public String toString() {
      return "SoftwareUpdateGeneralInfo(releaseSetId="
         + this.releaseSetId
         + ", releaseSetName="
         + this.releaseSetName
         + ", updateSource="
         + this.updateSource
         + ", bikeInfo="
         + this.bikeInfo
         + ", forcedUpdate="
         + this.forcedUpdate
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.releaseSetId == null ? 0 : this.releaseSetId.hashCode();
      result = result * 31 + (this.releaseSetName == null ? 0 : this.releaseSetName.hashCode());
      result = result * 31 + this.updateSource.hashCode();
      result = result * 31 + this.bikeInfo.hashCode();
      int resultTimes31 = result * 31;
      byte forcedUpdateFlag = (byte)(this.forcedUpdate ? 1 : 0);
      if (this.forcedUpdate) {
         forcedUpdateFlag = 1;
      }

      return resultTimes31 + forcedUpdateFlag;
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof SoftwareUpdateGeneralInfo otherGeneralInfo)) {
         return false;
      } else if (!Intrinsics.areEqual(this.releaseSetId, otherGeneralInfo.releaseSetId)) {
         return false;
      } else if (!Intrinsics.areEqual(this.releaseSetName, otherGeneralInfo.releaseSetName)) {
         return false;
      } else if (this.updateSource != otherGeneralInfo.updateSource) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.bikeInfo, otherGeneralInfo.bikeInfo) ? false : this.forcedUpdate == otherGeneralInfo.forcedUpdate;
      }
   }
}
