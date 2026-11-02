package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.Identifiable;
import com.vdurmont.semver4j.Semver;
import java.util.Objects;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003Bw\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u0013\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\u0014J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)H\u0096\u0002J\b\u0010*\u001a\u00020+H\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u0007X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u0007X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0016\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0014\u0010\u0013\u001a\u00020\u0007X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R\u0014\u0010\f\u001a\u00020\rX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0014\u0010$\u001a\u00020\u00078VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b%\u0010\u0016\u00a8\u0006,",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/IbdVersionInfoBes3;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/VersionInfo;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/IbdVersionInfo;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/Identifiable;",
         "updateSetId",
         "Ljava/util/UUID;",
         "id",
         "",
         "name",
         "productCodePattern",
         "serialNumber",
         "description",
         "type",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/IbdVersionInfo$Type;",
         "version",
         "Lcom/vdurmont/semver4j/Semver;",
         "hardwareSoftwareVersion",
         "downloadUrl",
         "localizedReleaseNotes",
         "pki",
         "(Ljava/util/UUID;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/IbdVersionInfo$Type;Lcom/vdurmont/semver4j/Semver;Lcom/vdurmont/semver4j/Semver;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V",
         "getDescription",
         "()Ljava/lang/String;",
         "getDownloadUrl",
         "getHardwareSoftwareVersion",
         "()Lcom/vdurmont/semver4j/Semver;",
         "getId",
         "getLocalizedReleaseNotes",
         "getName",
         "getPki",
         "getProductCodePattern",
         "getSerialNumber",
         "getType",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/IbdVersionInfo$Type;",
         "getUpdateSetId",
         "()Ljava/util/UUID;",
         "versionString",
         "getVersionString",
         "equals",
         "",
         "other",
         "",
         "hashCode",
         "",
         "domain-framework"
   }
)
public class IbdVersionInfoBes3 extends VersionInfo implements IbdVersionInfo, Identifiable {
   @Nullable
   private final UUID updateSetId;
   @Nullable
   private final String id;
   @Nullable
   private final String name;
   @Nullable
   private final String productCodePattern;
   @Nullable
   private final String serialNumber;
   @Nullable
   private final String description;
   @NotNull
   private final IbdVersionInfo.Type type;
   @Nullable
   private final Semver hardwareSoftwareVersion;
   @Nullable
   private final String downloadUrl;
   @Nullable
   private final String localizedReleaseNotes;
   @NotNull
   private final String pki;

   public IbdVersionInfoBes3(
      @Nullable UUID updateSetId,
      @Nullable String id,
      @Nullable String name,
      @Nullable String productCodePattern,
      @Nullable String serialNumber,
      @Nullable String description,
      @NotNull IbdVersionInfo.Type type,
      @NotNull Semver version,
      @Nullable Semver hardwareSoftwareVersion,
      @Nullable String downloadUrl,
      @Nullable String localizedReleaseNotes,
      @NotNull String pki
   ) {
      super(version);
      Intrinsics.checkNotNullParameter(type, "type");
      Intrinsics.checkNotNullParameter(version, "version");
      Intrinsics.checkNotNullParameter(pki, "pki");
      this.updateSetId = updateSetId;
      this.id = id;
      this.name = name;
      this.productCodePattern = productCodePattern;
      this.serialNumber = serialNumber;
      this.description = description;
      this.type = type;
      this.hardwareSoftwareVersion = hardwareSoftwareVersion;
      this.downloadUrl = downloadUrl;
      this.localizedReleaseNotes = localizedReleaseNotes;
      this.pki = pki;
   }

   @Nullable
   public final UUID getUpdateSetId() {
      return this.updateSetId;
   }

   @Nullable
   @Override
   public String getId() {
      return this.id;
   }

   @Nullable
   @Override
   public String getName() {
      return this.name;
   }

   @Nullable
   public final String getProductCodePattern() {
      return this.productCodePattern;
   }

   @Nullable
   public final String getSerialNumber() {
      return this.serialNumber;
   }

   @Nullable
   public final String getDescription() {
      return this.description;
   }

   @NotNull
   @Override
   public IbdVersionInfo.Type getType() {
      return this.type;
   }

   @Nullable
   public final Semver getHardwareSoftwareVersion() {
      return this.hardwareSoftwareVersion;
   }

   @Nullable
   @Override
   public String getDownloadUrl() {
      return this.downloadUrl;
   }

   @Nullable
   @Override
   public String getLocalizedReleaseNotes() {
      return this.localizedReleaseNotes;
   }

   @NotNull
   @Override
   public String getPki() {
      return this.pki;
   }

   @NotNull
   @Override
   public String getVersionString() {
      String versionString;
      if (this.getType() == IbdVersionInfo.Type.APPLICATION) {
         versionString = String.valueOf(this.getVersion().getMinor());
      } else {
         versionString = this.getVersion().toString();
         Intrinsics.checkNotNullExpressionValue(versionString, "{\n      version.toString()\n    }");
      }

      return versionString;
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      }

      if (other == null || !Intrinsics.areEqual(this.getClass(), other.getClass())) {
         return false;
      }

      if (!super.equals(other)) {
         return false;
      }

      IbdVersionInfoBes3 that = (IbdVersionInfoBes3)other;
      return Intrinsics.areEqual(this.getId(), that.getId())
         && Intrinsics.areEqual(this.updateSetId, that.updateSetId)
         && Intrinsics.areEqual(this.getPki(), that.getPki());
   }

   @Override
   public int hashCode() {
      Object[] hashValues = new Object[]{super.hashCode(), this.getId(), this.updateSetId, this.getPki()};
      return Objects.hash(hashValues);
   }
}
