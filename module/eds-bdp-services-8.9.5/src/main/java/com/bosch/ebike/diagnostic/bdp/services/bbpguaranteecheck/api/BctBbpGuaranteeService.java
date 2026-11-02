package com.bosch.ebike.diagnostic.bdp.services.bbpguaranteecheck.api;

import com.bosch.ebike.diagnostic.common.service.IService;
import com.bosch.ebike.diagnostic.domain.common.bbpguaranteecheck.api.BatteryUsage;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\bH&J\u0012\u0010\u0014\u001a\u00020\u00122\b\u0010\u0002\u001a\u0004\u0018\u00010\u0004H&J\u0012\u0010\u0015\u001a\u00020\u00122\b\u0010\f\u001a\u0004\u0018\u00010\nH&R\u001a\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0007\u0010\u0006R\u001a\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000b\u0010\u0006R\u001a\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\r\u0010\u0006R\u0018\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0010\u0010\u0006\u00a8\u0006\u0016",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/services/bbpguaranteecheck/api/BctBbpGuaranteeService;",
         "Lcom/bosch/ebike/diagnostic/common/service/IService;",
         "batteryUsage",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "Lcom/bosch/ebike/diagnostic/domain/common/bbpguaranteecheck/api/BatteryUsage;",
         "getBatteryUsage",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "isInGuarantee",
         "",
         "manufacturingDate",
         "Ljava/time/LocalDate;",
         "getManufacturingDate",
         "purchasingDate",
         "getPurchasingDate",
         "testResultAssessment",
         "Lcom/bosch/ebike/diagnostic/bdp/services/bbpguaranteecheck/api/TestResultAssessment;",
         "getTestResultAssessment",
         "forceInGuaranteeToNull",
         "",
         "forced",
         "setBatteryUsage",
         "setPurchasingDate",
         "eds-bdp-services"
   }
)
public interface BctBbpGuaranteeService extends IService {
   @NotNull
   StateFlow<Boolean> isInGuarantee();

   @NotNull
   StateFlow<TestResultAssessment> getTestResultAssessment();

   @NotNull
   StateFlow<LocalDate> getPurchasingDate();

   @NotNull
   StateFlow<LocalDate> getManufacturingDate();

   @NotNull
   StateFlow<BatteryUsage> getBatteryUsage();

   void forceInGuaranteeToNull(boolean forced);

   void setPurchasingDate(@Nullable LocalDate purchasingDate);

   void setBatteryUsage(@Nullable BatteryUsage batteryUsage);
}
