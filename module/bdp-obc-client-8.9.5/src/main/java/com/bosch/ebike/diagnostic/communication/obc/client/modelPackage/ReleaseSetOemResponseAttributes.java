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
   d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0003\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u00a2\u0006\u0002\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u00c6\u0003JK\u0010\u0017\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u00c6\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001b\u001a\u00020\u001cH\u00d6\u0001J\t\u0010\u001d\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011\u00a8\u0006\u001e",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/ReleaseSetOemResponseAttributes;",
         "",
         "language",
         "",
         "localizedDescription",
         "name",
         "minimumBdpVersion",
         "updateArtifacts",
         "",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/ReleaseSetOemResponseAttributesUpdateArtifacts;",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V",
         "getLanguage",
         "()Ljava/lang/String;",
         "getLocalizedDescription",
         "getMinimumBdpVersion",
         "getName",
         "getUpdateArtifacts",
         "()Ljava/util/List;",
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
         "",
         "toString",
         "bdp-obc-client"
   }
)
public final class ReleaseSetOemResponseAttributes {
   @Nullable
   private final String language;
   @Nullable
   private final String localizedDescription;
   @Nullable
   private final String name;
   @Nullable
   private final String minimumBdpVersion;
   @Nullable
   private final List<ReleaseSetOemResponseAttributesUpdateArtifacts> updateArtifacts;

   public ReleaseSetOemResponseAttributes(
      @Json(name = "language") @Nullable String language,
      @Json(name = "localizedDescription") @Nullable String localizedDescription,
      @Json(name = "name") @Nullable String name,
      @Json(name = "minimumBdpVersion") @Nullable String minimumBdpVersion,
      @Json(name = "updateArtifacts") @Nullable List<ReleaseSetOemResponseAttributesUpdateArtifacts> updateArtifacts
   ) {
      this.language = language;
      this.localizedDescription = localizedDescription;
      this.name = name;
      this.minimumBdpVersion = minimumBdpVersion;
      this.updateArtifacts = updateArtifacts;
   }

   public ReleaseSetOemResponseAttributes(
      String language,
      String localizedDescription,
      String name,
      String minimumBdpVersion,
      List updateArtifacts,
      int mask,
      DefaultConstructorMarker marker
   ) {
      this(
         (String)((mask & 1) != 0 ? null : language),
         (String)((mask & 2) != 0 ? null : localizedDescription),
         (String)((mask & 4) != 0 ? null : name),
         (String)((mask & 8) != 0 ? null : minimumBdpVersion),
         (List)((mask & 16) != 0 ? null : updateArtifacts)
      );
   }

   @Nullable
   public final String getLanguage() {
      return this.language;
   }

   @Nullable
   public final String getLocalizedDescription() {
      return this.localizedDescription;
   }

   @Nullable
   public final String getName() {
      return this.name;
   }

   @Nullable
   public final String getMinimumBdpVersion() {
      return this.minimumBdpVersion;
   }

   @Nullable
   public final List<ReleaseSetOemResponseAttributesUpdateArtifacts> getUpdateArtifacts() {
      return this.updateArtifacts;
   }

   @Nullable
   public final String component1() {
      return this.language;
   }

   @Nullable
   public final String component2() {
      return this.localizedDescription;
   }

   @Nullable
   public final String component3() {
      return this.name;
   }

   @Nullable
   public final String component4() {
      return this.minimumBdpVersion;
   }

   @Nullable
   public final List<ReleaseSetOemResponseAttributesUpdateArtifacts> component5() {
      return this.updateArtifacts;
   }

   @NotNull
   public final ReleaseSetOemResponseAttributes copy(
      @Json(name = "language") @Nullable String language,
      @Json(name = "localizedDescription") @Nullable String localizedDescription,
      @Json(name = "name") @Nullable String name,
      @Json(name = "minimumBdpVersion") @Nullable String minimumBdpVersion,
      @Json(name = "updateArtifacts") @Nullable List<ReleaseSetOemResponseAttributesUpdateArtifacts> updateArtifacts
   ) {
      return new ReleaseSetOemResponseAttributes(language, localizedDescription, name, minimumBdpVersion, updateArtifacts);
   }

   public static ReleaseSetOemResponseAttributes copy$default(
      ReleaseSetOemResponseAttributes self,
      String language,
      String localizedDescription,
      String name,
      String minimumBdpVersion,
      List updateArtifacts,
      int mask,
      Object marker
   ) {
      if ((mask & 1) != 0) {
         language = self.language;
      }

      if ((mask & 2) != 0) {
         localizedDescription = self.localizedDescription;
      }

      if ((mask & 4) != 0) {
         name = self.name;
      }

      if ((mask & 8) != 0) {
         minimumBdpVersion = self.minimumBdpVersion;
      }

      if ((mask & 16) != 0) {
         updateArtifacts = self.updateArtifacts;
      }

      return self.copy(language, localizedDescription, name, minimumBdpVersion, updateArtifacts);
   }

   @NotNull
   @Override
   public String toString() {
      return "ReleaseSetOemResponseAttributes(language="
         + this.language
         + ", localizedDescription="
         + this.localizedDescription
         + ", name="
         + this.name
         + ", minimumBdpVersion="
         + this.minimumBdpVersion
         + ", updateArtifacts="
         + this.updateArtifacts
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.language == null ? 0 : this.language.hashCode();
      result = result * 31 + (this.localizedDescription == null ? 0 : this.localizedDescription.hashCode());
      result = result * 31 + (this.name == null ? 0 : this.name.hashCode());
      result = result * 31 + (this.minimumBdpVersion == null ? 0 : this.minimumBdpVersion.hashCode());
      return result * 31 + (this.updateArtifacts == null ? 0 : this.updateArtifacts.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ReleaseSetOemResponseAttributes otherReleaseSetOemResponseAttributes)) {
         return false;
      } else if (!Intrinsics.areEqual(this.language, otherReleaseSetOemResponseAttributes.language)) {
         return false;
      } else if (!Intrinsics.areEqual(this.localizedDescription, otherReleaseSetOemResponseAttributes.localizedDescription)) {
         return false;
      } else if (!Intrinsics.areEqual(this.name, otherReleaseSetOemResponseAttributes.name)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.minimumBdpVersion, otherReleaseSetOemResponseAttributes.minimumBdpVersion) ? false : Intrinsics.areEqual(this.updateArtifacts, otherReleaseSetOemResponseAttributes.updateArtifacts);
      }
   }

   public ReleaseSetOemResponseAttributes() {
      this(null, null, null, null, null, 31, null);
   }
}
