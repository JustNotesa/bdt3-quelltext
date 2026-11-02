package com.bosch.ebike.diagnostic.communication.obc.bes2.client.modelPackage;

import com.squareup.moshi.Json;
import java.util.List;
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
   d1 = "\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0086\b\u0018\u00002\u00020\u0001:\u0001*Bc\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007\u0012\u000e\b\u0001\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u000e\b\u0001\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\b\b\u0001\u0010\r\u001a\u00020\u000e\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\u0010J\t\u0010\u001d\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001e\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001f\u001a\u00020\u0007H\u00c6\u0003J\t\u0010 \u001a\u00020\u0007H\u00c6\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u00c6\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u00c6\u0003J\t\u0010#\u001a\u00020\u000eH\u00c6\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003Jg\u0010%\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u00072\b\b\u0003\u0010\b\u001a\u00020\u00072\u000e\b\u0003\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u000e\b\u0003\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0003\u0010\r\u001a\u00020\u000e2\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0007H\u00c6\u0001J\u0013\u0010&\u001a\u00020\u00052\b\u0010'\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010(\u001a\u00020\u0003H\u00d6\u0001J\t\u0010)\u001a\u00020\u0007H\u00d6\u0001R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\r\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012\u00a8\u0006+",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/CreateReleaseSetRestModel;",
         "",
         "releaseSetIndex",
         "",
         "isActive",
         "",
         "releaseSetName",
         "",
         "minimumBdpVersion",
         "softwareComponents",
         "",
         "Ljava/util/UUID;",
         "applications",
         "releaseChannel",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/CreateReleaseSetRestModel$ReleaseChannel;",
         "internalDescription",
         "(IZLjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/CreateReleaseSetRestModel$ReleaseChannel;Ljava/lang/String;)V",
         "getApplications",
         "()Ljava/util/List;",
         "getInternalDescription",
         "()Ljava/lang/String;",
         "()Z",
         "getMinimumBdpVersion",
         "getReleaseChannel",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/CreateReleaseSetRestModel$ReleaseChannel;",
         "getReleaseSetIndex",
         "()I",
         "getReleaseSetName",
         "getSoftwareComponents",
         "component1",
         "component2",
         "component3",
         "component4",
         "component5",
         "component6",
         "component7",
         "component8",
         "copy",
         "equals",
         "other",
         "hashCode",
         "toString",
         "ReleaseChannel",
         "bdp-obc-bes2-client"
   }
)
public final class CreateReleaseSetRestModel {
   private final int releaseSetIndex;
   private final boolean isActive;
   @NotNull
   private final String releaseSetName;
   @NotNull
   private final String minimumBdpVersion;
   @NotNull
   private final List<UUID> softwareComponents;
   @NotNull
   private final List<UUID> applications;
   @NotNull
   private final CreateReleaseSetRestModel.ReleaseChannel releaseChannel;
   @Nullable
   private final String internalDescription;

   public CreateReleaseSetRestModel(
      @Json(name = "releaseSetIndex") int releaseSetIndex,
      @Json(name = "isActive") boolean isActive,
      @Json(name = "releaseSetName") @NotNull String releaseSetName,
      @Json(name = "minimumBdpVersion") @NotNull String minimumBdpVersion,
      @Json(name = "softwareComponents") @NotNull List<UUID> softwareComponents,
      @Json(name = "applications") @NotNull List<UUID> applications,
      @Json(name = "releaseChannel") @NotNull CreateReleaseSetRestModel.ReleaseChannel releaseChannel,
      @Json(name = "internalDescription") @Nullable String internalDescription
   ) {
      super();
      Intrinsics.checkNotNullParameter(releaseSetName, "releaseSetName");
      Intrinsics.checkNotNullParameter(minimumBdpVersion, "minimumBdpVersion");
      Intrinsics.checkNotNullParameter(softwareComponents, "softwareComponents");
      Intrinsics.checkNotNullParameter(applications, "applications");
      Intrinsics.checkNotNullParameter(releaseChannel, "releaseChannel");
      this.releaseSetIndex = releaseSetIndex;
      this.isActive = isActive;
      this.releaseSetName = releaseSetName;
      this.minimumBdpVersion = minimumBdpVersion;
      this.softwareComponents = softwareComponents;
      this.applications = applications;
      this.releaseChannel = releaseChannel;
      this.internalDescription = internalDescription;
   }

   public CreateReleaseSetRestModel(
      int releaseSetIndex,
      boolean isActive,
      String releaseSetName,
      String minimumBdpVersion,
      List softwareComponents,
      List applications,
      CreateReleaseSetRestModel.ReleaseChannel releaseChannel,
      String internalDescription,
      int mask,
      DefaultConstructorMarker marker
   ) {
      this(releaseSetIndex, isActive, releaseSetName, minimumBdpVersion, softwareComponents, applications, releaseChannel, ((mask & 128) != 0 ? null : internalDescription));
   }

   public final int getReleaseSetIndex() {
      return this.releaseSetIndex;
   }

   public final boolean isActive() {
      return this.isActive;
   }

   @NotNull
   public final String getReleaseSetName() {
      return this.releaseSetName;
   }

   @NotNull
   public final String getMinimumBdpVersion() {
      return this.minimumBdpVersion;
   }

   @NotNull
   public final List<UUID> getSoftwareComponents() {
      return this.softwareComponents;
   }

   @NotNull
   public final List<UUID> getApplications() {
      return this.applications;
   }

   @NotNull
   public final CreateReleaseSetRestModel.ReleaseChannel getReleaseChannel() {
      return this.releaseChannel;
   }

   @Nullable
   public final String getInternalDescription() {
      return this.internalDescription;
   }

   public final int component1() {
      return this.releaseSetIndex;
   }

   public final boolean component2() {
      return this.isActive;
   }

   @NotNull
   public final String component3() {
      return this.releaseSetName;
   }

   @NotNull
   public final String component4() {
      return this.minimumBdpVersion;
   }

   @NotNull
   public final List<UUID> component5() {
      return this.softwareComponents;
   }

   @NotNull
   public final List<UUID> component6() {
      return this.applications;
   }

   @NotNull
   public final CreateReleaseSetRestModel.ReleaseChannel component7() {
      return this.releaseChannel;
   }

   @Nullable
   public final String component8() {
      return this.internalDescription;
   }

   @NotNull
   public final CreateReleaseSetRestModel copy(
      @Json(name = "releaseSetIndex") int releaseSetIndex,
      @Json(name = "isActive") boolean isActive,
      @Json(name = "releaseSetName") @NotNull String releaseSetName,
      @Json(name = "minimumBdpVersion") @NotNull String minimumBdpVersion,
      @Json(name = "softwareComponents") @NotNull List<UUID> softwareComponents,
      @Json(name = "applications") @NotNull List<UUID> applications,
      @Json(name = "releaseChannel") @NotNull CreateReleaseSetRestModel.ReleaseChannel releaseChannel,
      @Json(name = "internalDescription") @Nullable String internalDescription
   ) {
      Intrinsics.checkNotNullParameter(releaseSetName, "releaseSetName");
      Intrinsics.checkNotNullParameter(minimumBdpVersion, "minimumBdpVersion");
      Intrinsics.checkNotNullParameter(softwareComponents, "softwareComponents");
      Intrinsics.checkNotNullParameter(applications, "applications");
      Intrinsics.checkNotNullParameter(releaseChannel, "releaseChannel");
      return new CreateReleaseSetRestModel(
         releaseSetIndex, isActive, releaseSetName, minimumBdpVersion, softwareComponents, applications, releaseChannel, internalDescription
      );
   }

   public static CreateReleaseSetRestModel copy$default(
      CreateReleaseSetRestModel self,
      int releaseSetIndex,
      boolean isActive,
      String releaseSetName,
      String minimumBdpVersion,
      List softwareComponents,
      List applications,
      CreateReleaseSetRestModel.ReleaseChannel releaseChannel,
      String internalDescription,
      int mask,
      Object marker
   ) {
      if ((mask & 1) != 0) {
         releaseSetIndex = self.releaseSetIndex;
      }

      if ((mask & 2) != 0) {
         isActive = self.isActive;
      }

      if ((mask & 4) != 0) {
         releaseSetName = self.releaseSetName;
      }

      if ((mask & 8) != 0) {
         minimumBdpVersion = self.minimumBdpVersion;
      }

      if ((mask & 16) != 0) {
         softwareComponents = self.softwareComponents;
      }

      if ((mask & 32) != 0) {
         applications = self.applications;
      }

      if ((mask & 64) != 0) {
         releaseChannel = self.releaseChannel;
      }

      if ((mask & 128) != 0) {
         internalDescription = self.internalDescription;
      }

      return self.copy(releaseSetIndex, isActive, releaseSetName, minimumBdpVersion, softwareComponents, applications, releaseChannel, internalDescription);
   }

   @NotNull
   @Override
   public String toString() {
      return "CreateReleaseSetRestModel(releaseSetIndex="
         + this.releaseSetIndex
         + ", isActive="
         + this.isActive
         + ", releaseSetName="
         + this.releaseSetName
         + ", minimumBdpVersion="
         + this.minimumBdpVersion
         + ", softwareComponents="
         + this.softwareComponents
         + ", applications="
         + this.applications
         + ", releaseChannel="
         + this.releaseChannel
         + ", internalDescription="
         + this.internalDescription
         + ')';
   }

   @Override
   public int hashCode() {
      int result = Integer.hashCode(this.releaseSetIndex);
      int resultTimes31 = result * 31;
      byte isActiveFlag = (byte)(this.isActive ? 1 : 0);
      if (this.isActive) {
         isActiveFlag = 1;
      }

      result = resultTimes31 + isActiveFlag;
      result = result * 31 + this.releaseSetName.hashCode();
      result = result * 31 + this.minimumBdpVersion.hashCode();
      result = result * 31 + this.softwareComponents.hashCode();
      result = result * 31 + this.applications.hashCode();
      result = result * 31 + this.releaseChannel.hashCode();
      return result * 31 + (this.internalDescription == null ? 0 : this.internalDescription.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof CreateReleaseSetRestModel)) {
         return false;
      } else {
         CreateReleaseSetRestModel otherModel = (CreateReleaseSetRestModel)other;
         if (this.releaseSetIndex != otherModel.releaseSetIndex) {
            return false;
         } else if (this.isActive != otherModel.isActive) {
            return false;
         } else if (!Intrinsics.areEqual(this.releaseSetName, otherModel.releaseSetName)) {
            return false;
         } else if (!Intrinsics.areEqual(this.minimumBdpVersion, otherModel.minimumBdpVersion)) {
            return false;
         } else if (!Intrinsics.areEqual(this.softwareComponents, otherModel.softwareComponents)) {
            return false;
         } else if (!Intrinsics.areEqual(this.applications, otherModel.applications)) {
            return false;
         } else {
            return this.releaseChannel != otherModel.releaseChannel ? false : Intrinsics.areEqual(this.internalDescription, otherModel.internalDescription);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\t",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/CreateReleaseSetRestModel$ReleaseChannel;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "sTABLE",
            "tESTING",
            "bdp-obc-bes2-client"
      }
   )
   public enum ReleaseChannel {
      @Json(name = "STABLE")
      sTABLE("STABLE"),
      @Json(name = "TESTING")
      tESTING("TESTING");

      @NotNull
      private final String value;
      private static final CreateReleaseSetRestModel.ReleaseChannel[] $VALUES = $values();

      ReleaseChannel(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final CreateReleaseSetRestModel.ReleaseChannel[] $values() {
         return new CreateReleaseSetRestModel.ReleaseChannel[]{sTABLE, tESTING};
      }
   }
}
