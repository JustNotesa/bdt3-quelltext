package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc;

import com.vdurmont.semver4j.Semver;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001:\u0001\u0016R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0014\u0010\b\u001a\u0004\u0018\u00010\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\t\u0010\u0005R\u0012\u0010\n\u001a\u00020\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000b\u0010\u0005R\u0014\u0010\f\u001a\u0004\u0018\u00010\rX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0012\u0010\u0010\u001a\u00020\u0011X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0012\u0010\u0014\u001a\u00020\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0015\u0010\u0005\u00a8\u0006\u0017",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/IbdVersionInfo;",
         "",
         "downloadUrl",
         "",
         "getDownloadUrl",
         "()Ljava/lang/String;",
         "localizedReleaseNotes",
         "getLocalizedReleaseNotes",
         "name",
         "getName",
         "pki",
         "getPki",
         "type",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/IbdVersionInfo$Type;",
         "getType",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/IbdVersionInfo$Type;",
         "version",
         "Lcom/vdurmont/semver4j/Semver;",
         "getVersion",
         "()Lcom/vdurmont/semver4j/Semver;",
         "versionString",
         "getVersionString",
         "Type",
         "domain-framework"
   }
)
public interface IbdVersionInfo {
   @Nullable
   String getLocalizedReleaseNotes();

   @NotNull
   String getPki();

   @Nullable
   IbdVersionInfo.Type getType();

   @Nullable
   String getName();

   @NotNull
   Semver getVersion();

   @NotNull
   String getVersionString();

   @Nullable
   String getDownloadUrl();

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/IbdVersionInfo$Type;",
            "",
            "(Ljava/lang/String;I)V",
            "FIRMWARE",
            "BOOTLOADER",
            "APPLICATION",
            "domain-framework"
      }
   )
   enum Type {
      FIRMWARE,
      BOOTLOADER,
      APPLICATION;

      private static final IbdVersionInfo.Type[] $VALUES = $values();

      private static final IbdVersionInfo.Type[] $values() {
         return new IbdVersionInfo.Type[]{FIRMWARE, BOOTLOADER, APPLICATION};
      }
   }
}
