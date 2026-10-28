package com.bosch.ebike.diagnostic.service.spec;

import com.bosch.ebike.diagnostic.data.serviceinspection.ServiceInspectionResult;
import kotlin.Metadata;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u001a\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/spec/IServiceInspectionService;",
         "",
         "lastInspectionResult",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "Lcom/bosch/ebike/diagnostic/data/serviceinspection/ServiceInspectionResult;",
         "getLastInspectionResult",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "domain-bike"
   }
)
public interface IServiceInspectionService {
   @NotNull
   StateFlow<ServiceInspectionResult> getLastInspectionResult();
}
