package com.bosch.ebike.diagnostic.service.bes2.container.cff;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import java.nio.file.Path;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&\u00a8\u0006\b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/container/cff/CffParser;",
         "",
         "parseCff",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/container/cff/CffContainer;",
         "filePath",
         "Ljava/nio/file/Path;",
         "eds-domain-bes2"
   }
)
public interface CffParser {
   @NotNull
   Either<ErrorResult, CffContainer> parseCff(@NotNull Path filePath);
}
