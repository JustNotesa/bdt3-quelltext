package com.bosch.ebike.diagnostic.base.domain.obc.service.obc.servicecase;

import kotlin.Metadata;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001\u0082\u0001\u0002\u0002\u0003\u00a8\u0006\u0004",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/servicecase/ServiceCaseData;",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/servicecase/BctServiceCaseData;",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/servicecase/BikeServiceCaseData;",
         "eds-domain-obc"
   }
)
public sealed interface ServiceCaseData permits BctServiceCaseData, BikeServiceCaseData {
}
