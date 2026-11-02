package com.bosch.ebike.diagnostic.feature.releaseset;

import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.SoftwareUpdateResult;
import com.bosch.ebike.diagnostic.data.softwareupdate.BikeUpdateResultInfo;
import kotlin.Metadata;
import kotlinx.coroutines.flow.Flow;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH&R\u001a\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\r",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/ISoftwareUpdateResultService;",
         "",
         "lastSoftwareUpdateResult",
         "Lkotlinx/coroutines/flow/Flow;",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/SoftwareUpdateResult;",
         "getLastSoftwareUpdateResult",
         "()Lkotlinx/coroutines/flow/Flow;",
         "createSoftwareUpdateResult",
         "",
         "ibdUpdateReleaseSetInfo",
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateReleaseSetInfo;",
         "resultInfo",
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/BikeUpdateResultInfo;",
         "bdp-feature"
   }
)
public interface ISoftwareUpdateResultService {
   @NotNull
   Flow<SoftwareUpdateResult> getLastSoftwareUpdateResult();

   void createSoftwareUpdateResult(@NotNull IbdUpdateReleaseSetInfo ibdUpdateReleaseSetInfo, @NotNull BikeUpdateResultInfo resultInfo);
}
