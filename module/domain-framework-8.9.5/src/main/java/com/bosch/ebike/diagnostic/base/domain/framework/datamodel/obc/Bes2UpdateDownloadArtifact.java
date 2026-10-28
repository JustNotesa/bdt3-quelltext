package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc;

import java.nio.file.Path;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\b\u0010\u000b\u001a\u00020\fH\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\r",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/Bes2UpdateDownloadArtifact;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/DownloadArtifact;",
         "path",
         "Ljava/nio/file/Path;",
         "versionInfo",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/IbdVersionInfo;",
         "(Ljava/nio/file/Path;Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/IbdVersionInfo;)V",
         "getPath",
         "()Ljava/nio/file/Path;",
         "getVersionInfo",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/IbdVersionInfo;",
         "toString",
         "",
         "domain-framework"
   }
)
public final class Bes2UpdateDownloadArtifact implements DownloadArtifact {
   @NotNull
   private final Path path;
   @NotNull
   private final IbdVersionInfo versionInfo;

   public Bes2UpdateDownloadArtifact(@NotNull Path path, @NotNull IbdVersionInfo versionInfo) {
      super();
      Intrinsics.checkNotNullParameter(path, "path");
      Intrinsics.checkNotNullParameter(versionInfo, "versionInfo");
      this.path = path;
      this.versionInfo = versionInfo;
   }

   @NotNull
   @Override
   public Path getPath() {
      return this.path;
   }

   @NotNull
   public final IbdVersionInfo getVersionInfo() {
      return this.versionInfo;
   }

   @NotNull
   @Override
   public String toString() {
      return "Path = " + this.getPath() + " (" + this.versionInfo.getType() + ")";
   }
}
