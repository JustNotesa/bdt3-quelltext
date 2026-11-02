package com.bosch.ebike.diagnostic.communication.obc.bes2.client.modelPackage;

import com.squareup.moshi.Json;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\u000e\b\u0001\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u000e\b\u0001\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\b\u00a2\u0006\u0002\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0005H\u00c6\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u00c6\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000b0\bH\u00c6\u0003JG\u0010\u001a\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u00052\u000e\b\u0003\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0003\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\bH\u00c6\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001e\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u001f\u001a\u00020\u0005H\u00d6\u0001R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000e\u00a8\u0006 ",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/UpdateSetRestModel;",
         "",
         "releaseSetIndex",
         "",
         "name",
         "",
         "minimumBdpVersion",
         "applications",
         "",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/ApplicationRestModel1;",
         "software",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/SoftwareRestModel;",
         "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V",
         "getApplications",
         "()Ljava/util/List;",
         "getMinimumBdpVersion",
         "()Ljava/lang/String;",
         "getName",
         "getReleaseSetIndex",
         "()I",
         "getSoftware",
         "component1",
         "component2",
         "component3",
         "component4",
         "component5",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "toString",
         "bdp-obc-bes2-client"
   }
)
public final class UpdateSetRestModel {
   private final int releaseSetIndex;
   @NotNull
   private final String name;
   @NotNull
   private final String minimumBdpVersion;
   @NotNull
   private final List<ApplicationRestModel1> applications;
   @NotNull
   private final List<SoftwareRestModel> software;

   public UpdateSetRestModel(
      @Json(name = "releaseSetIndex") int releaseSetIndex,
      @Json(name = "name") @NotNull String name,
      @Json(name = "minimumBdpVersion") @NotNull String minimumBdpVersion,
      @Json(name = "applications") @NotNull List<ApplicationRestModel1> applications,
      @Json(name = "software") @NotNull List<SoftwareRestModel> software
   ) {
      super();
      Intrinsics.checkNotNullParameter(name, "name");
      Intrinsics.checkNotNullParameter(minimumBdpVersion, "minimumBdpVersion");
      Intrinsics.checkNotNullParameter(applications, "applications");
      Intrinsics.checkNotNullParameter(software, "software");
      this.releaseSetIndex = releaseSetIndex;
      this.name = name;
      this.minimumBdpVersion = minimumBdpVersion;
      this.applications = applications;
      this.software = software;
   }

   public final int getReleaseSetIndex() {
      return this.releaseSetIndex;
   }

   @NotNull
   public final String getName() {
      return this.name;
   }

   @NotNull
   public final String getMinimumBdpVersion() {
      return this.minimumBdpVersion;
   }

   @NotNull
   public final List<ApplicationRestModel1> getApplications() {
      return this.applications;
   }

   @NotNull
   public final List<SoftwareRestModel> getSoftware() {
      return this.software;
   }

   public final int component1() {
      return this.releaseSetIndex;
   }

   @NotNull
   public final String component2() {
      return this.name;
   }

   @NotNull
   public final String component3() {
      return this.minimumBdpVersion;
   }

   @NotNull
   public final List<ApplicationRestModel1> component4() {
      return this.applications;
   }

   @NotNull
   public final List<SoftwareRestModel> component5() {
      return this.software;
   }

   @NotNull
   public final UpdateSetRestModel copy(
      @Json(name = "releaseSetIndex") int releaseSetIndex,
      @Json(name = "name") @NotNull String name,
      @Json(name = "minimumBdpVersion") @NotNull String minimumBdpVersion,
      @Json(name = "applications") @NotNull List<ApplicationRestModel1> applications,
      @Json(name = "software") @NotNull List<SoftwareRestModel> software
   ) {
      Intrinsics.checkNotNullParameter(name, "name");
      Intrinsics.checkNotNullParameter(minimumBdpVersion, "minimumBdpVersion");
      Intrinsics.checkNotNullParameter(applications, "applications");
      Intrinsics.checkNotNullParameter(software, "software");
      return new UpdateSetRestModel(releaseSetIndex, name, minimumBdpVersion, applications, software);
   }

   public static UpdateSetRestModel copy$default(UpdateSetRestModel self, int releaseSetIndex, String name, String minimumBdpVersion, List applications, List software, int mask, Object marker) {
      if ((mask & 1) != 0) {
         releaseSetIndex = self.releaseSetIndex;
      }

      if ((mask & 2) != 0) {
         name = self.name;
      }

      if ((mask & 4) != 0) {
         minimumBdpVersion = self.minimumBdpVersion;
      }

      if ((mask & 8) != 0) {
         applications = self.applications;
      }

      if ((mask & 16) != 0) {
         software = self.software;
      }

      return self.copy(releaseSetIndex, name, minimumBdpVersion, applications, software);
   }

   @NotNull
   @Override
   public String toString() {
      return "UpdateSetRestModel(releaseSetIndex="
         + this.releaseSetIndex
         + ", name="
         + this.name
         + ", minimumBdpVersion="
         + this.minimumBdpVersion
         + ", applications="
         + this.applications
         + ", software="
         + this.software
         + ')';
   }

   @Override
   public int hashCode() {
      int result = Integer.hashCode(this.releaseSetIndex);
      result = result * 31 + this.name.hashCode();
      result = result * 31 + this.minimumBdpVersion.hashCode();
      result = result * 31 + this.applications.hashCode();
      return result * 31 + this.software.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof UpdateSetRestModel)) {
         return false;
      } else {
         UpdateSetRestModel otherModel = (UpdateSetRestModel)other;
         if (this.releaseSetIndex != otherModel.releaseSetIndex) {
            return false;
         } else if (!Intrinsics.areEqual(this.name, otherModel.name)) {
            return false;
         } else if (!Intrinsics.areEqual(this.minimumBdpVersion, otherModel.minimumBdpVersion)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.applications, otherModel.applications) ? false : Intrinsics.areEqual(this.software, otherModel.software);
         }
      }
   }
}
