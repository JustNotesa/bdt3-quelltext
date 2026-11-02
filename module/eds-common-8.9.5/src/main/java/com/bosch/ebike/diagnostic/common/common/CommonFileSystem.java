package com.bosch.ebike.diagnostic.common.common;

import java.nio.file.Path;
import java.nio.file.Paths;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u00048F\u00a2\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/common/common/CommonFileSystem;",
         "",
         "()V",
         "temp",
         "Ljava/nio/file/Path;",
         "getTemp",
         "()Ljava/nio/file/Path;",
         "eds-common"
   }
)
public final class CommonFileSystem {
   @NotNull
   public final Path getTemp() {
      String tempValue = System.getenv("temp");
      Intrinsics.checkNotNullExpressionValue(tempValue, "getenv(\"temp\")");
      Path tempPath = Paths.get(tempValue);
      Intrinsics.checkNotNullExpressionValue(tempPath, "get(path)");
      return tempPath;
   }
}
