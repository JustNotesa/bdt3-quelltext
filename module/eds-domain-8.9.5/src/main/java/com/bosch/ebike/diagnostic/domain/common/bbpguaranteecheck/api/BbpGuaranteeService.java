package com.bosch.ebike.diagnostic.domain.common.bbpguaranteecheck.api;

import com.bosch.ebike.diagnostic.common.service.IService;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH&\u00a8\u0006\n",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/common/bbpguaranteecheck/api/BbpGuaranteeService;",
         "Lcom/bosch/ebike/diagnostic/common/service/IService;",
         "isInGuarantee",
         "",
         "bbpGuaranteeDetails",
         "Lcom/bosch/ebike/diagnostic/domain/common/bbpguaranteecheck/api/BbpGuaranteeDetails;",
         "isWithinSpec",
         "nominalCapacity",
         "",
         "measuredCapacity",
         "eds-domain"
   }
)
public interface BbpGuaranteeService extends IService {
   boolean isInGuarantee(@NotNull BbpGuaranteeDetails bbpGuaranteeDetails);

   boolean isWithinSpec(int nominalCapacity, int measuredCapacity);
}
