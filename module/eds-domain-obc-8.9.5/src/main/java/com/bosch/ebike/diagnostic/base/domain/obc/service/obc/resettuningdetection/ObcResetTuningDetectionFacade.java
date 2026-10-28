package com.bosch.ebike.diagnostic.base.domain.obc.service.obc.resettuningdetection;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&\u00a8\u0006\b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/resettuningdetection/ObcResetTuningDetectionFacade;",
         "",
         "getContainerFromObc",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "",
         "data",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/resettuningdetection/TuningDetectionData;",
         "eds-domain-obc"
   }
)
public interface ObcResetTuningDetectionFacade {
   @NotNull
   Either<ErrorResult, byte[]> getContainerFromObc(@NotNull TuningDetectionData var1);
}
