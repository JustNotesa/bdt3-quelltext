package com.bosch.ebike.diagnostic.feature.releaseset.api;

import com.bosch.ebike.diagnostic.bdp.domain.service.releaseset.ComponentUpdateCheckStatus;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateReleaseSetInfo;
import java.util.List;
import kotlin.Metadata;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\n\u001a\u00020\u000bH&R,\u0010\u0002\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0005\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00040\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\b\u0010\t\u00a8\u0006\f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/api/ReleaseSetService;",
         "",
         "availableReleaseSets",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/releaseset/ComponentUpdateCheckStatus;",
         "",
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateReleaseSetInfo;",
         "getAvailableReleaseSets",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "triggerUpdateCheck",
         "",
         "bdp-feature"
   }
)
public interface ReleaseSetService {
   @NotNull
   StateFlow<Either<ComponentUpdateCheckStatus, ? extends List<IbdUpdateReleaseSetInfo>>> getAvailableReleaseSets();

   void triggerUpdateCheck();
}
