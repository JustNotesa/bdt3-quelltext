package com.bosch.ebike.diagnostic.domain.systemstate;

import com.bosch.ebike.diagnostic.common.service.IService;
import com.bosch.ebike.diagnostic.domain.systemstate.context.Context;
import com.google.inject.ImplementedBy;
import kotlin.Metadata;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;

@ImplementedBy(SystemStateServiceImpl.class)
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\bg\u0018\u00002\u00020\u0001J\b\u0010\f\u001a\u00020\u0004H&J\b\u0010\r\u001a\u00020\bH&J\b\u0010\u000e\u001a\u00020\bH&J\b\u0010\u000f\u001a\u00020\bH&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\t\u0010\u0006R\u0018\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\n\u0010\u0006R\u0018\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000b\u0010\u0006\u00a8\u0006\u0010",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/systemstate/SystemStateService;",
         "Lcom/bosch/ebike/diagnostic/common/service/IService;",
         "currentContext",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "Lcom/bosch/ebike/diagnostic/domain/systemstate/context/Context;",
         "getCurrentContext",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "hasValidCertificate",
         "",
         "getHasValidCertificate",
         "isInOemWorkerMode",
         "isLoggedIn",
         "getCurrentContextNow",
         "hasValidCertificateNow",
         "isInOemWorkerModeNow",
         "isLoggedInNow",
         "eds-domain-system-state"
   }
)
public interface SystemStateService extends IService {
   @NotNull
   StateFlow<Boolean> isInOemWorkerMode();

   @NotNull
   StateFlow<Boolean> isLoggedIn();

   @NotNull
   StateFlow<Context> getCurrentContext();

   @NotNull
   StateFlow<Boolean> getHasValidCertificate();

   @NotNull
   Context getCurrentContextNow();

   boolean isInOemWorkerModeNow();

   boolean isLoggedInNow();

   boolean hasValidCertificateNow();
}
