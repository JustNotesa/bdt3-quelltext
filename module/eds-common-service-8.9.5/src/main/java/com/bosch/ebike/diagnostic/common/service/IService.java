package com.bosch.ebike.diagnostic.common.service;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.Initializable;
import java.util.List;
import kotlin.Metadata;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001R\u001e\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\n",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/common/service/IService;",
         "Lcom/bosch/ebike/diagnostic/common/common/Initializable;",
         "initializationErrors",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "getInitializationErrors",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "isInitialized",
         "",
         "eds-common-service"
   }
)
public interface IService extends Initializable {
   @NotNull
   StateFlow<Boolean> isInitialized();

   @NotNull
   StateFlow<List<ErrorResult>> getInitializationErrors();
}
