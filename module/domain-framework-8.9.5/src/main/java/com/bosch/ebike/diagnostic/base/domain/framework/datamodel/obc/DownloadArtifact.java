package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc;

import java.nio.file.Path;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/DownloadArtifact;",
         "",
         "path",
         "Ljava/nio/file/Path;",
         "getPath",
         "()Ljava/nio/file/Path;",
         "domain-framework"
   }
)
public interface DownloadArtifact {
   @NotNull
   Path getPath();
}
