package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc;

import java.nio.file.Path;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/SimpleDownloadArtifact;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/DownloadArtifact;",
         "path",
         "Ljava/nio/file/Path;",
         "(Ljava/nio/file/Path;)V",
         "getPath",
         "()Ljava/nio/file/Path;",
         "domain-framework"
   }
)
public final class SimpleDownloadArtifact implements DownloadArtifact {
   @NotNull
   private final Path path;

   public SimpleDownloadArtifact(@NotNull Path path) {
      super();
      Intrinsics.checkNotNullParameter(path, "path");
      this.path = path;
   }

   @NotNull
   @Override
   public Path getPath() {
      return this.path;
   }
}
