package com.bosch.ebike.diagnostic.service.bes3.bike;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.IdentificationData;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.IssueRole;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.service.IService;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.Bes3Component;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.BikeState;
import com.vdurmont.semver4j.Semver;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J%\u0010$\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020'0%2\u0006\u0010(\u001a\u00020)H\u00a6@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010*J\u0014\u0010+\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020,0%H&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\bX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0012\u0010\f\u001a\u00020\rX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0012\u0010\u0006R\u001a\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\bX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0014\u0010\u000bR\u001a\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\bX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0016\u0010\u000bR\u001a\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\bX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0019\u0010\u000bR\u001a\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\bX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001b\u0010\u000bR\u001a\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\bX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001d\u0010\u000bR\u001a\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\bX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001f\u0010\u000bR\u001a\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\bX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b!\u0010\u000bR\u001a\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\bX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b#\u0010\u000b\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006-",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3ComponentAdapter;",
         "Lcom/bosch/ebike/diagnostic/common/service/IService;",
         "availableAtSomePoint",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "",
         "getAvailableAtSomePoint",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "bootloaderVersion",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/BikeState;",
         "Lcom/vdurmont/semver4j/Semver;",
         "getBootloaderVersion",
         "()Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/BikeState;",
         "componentId",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Bes3Component;",
         "getComponentId",
         "()Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Bes3Component;",
         "connectedState",
         "Lcom/bosch/ebike/diagnostic/common/common/data/EConnectedState;",
         "getConnectedState",
         "hardwareSoftwareVersion",
         "getHardwareSoftwareVersion",
         "hardwareVersion",
         "getHardwareVersion",
         "manufacturingDate",
         "",
         "getManufacturingDate",
         "partNumber",
         "getPartNumber",
         "productCode",
         "getProductCode",
         "productName",
         "getProductName",
         "serialNumber",
         "getSerialNumber",
         "softwareVersion",
         "getSoftwareVersion",
         "deleteAllIssues",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "",
         "issueRole",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/IssueRole;",
         "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/IssueRole;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "getIdentificationData",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/IdentificationData;",
         "eds-domain-bes3"
   }
)
public interface Bes3ComponentAdapter extends IService {
   @NotNull
   Bes3Component getComponentId();

   @NotNull
   StateFlow<EConnectedState> getConnectedState();

   @NotNull
   StateFlow<Boolean> getAvailableAtSomePoint();

   @NotNull
   BikeState<String> getProductCode();

   @NotNull
   BikeState<String> getSerialNumber();

   @NotNull
   BikeState<String> getPartNumber();

   @NotNull
   BikeState<Semver> getSoftwareVersion();

   @NotNull
   BikeState<Semver> getBootloaderVersion();

   @NotNull
   BikeState<Semver> getHardwareSoftwareVersion();

   @NotNull
   BikeState<Semver> getHardwareVersion();

   @NotNull
   BikeState<String> getManufacturingDate();

   @NotNull
   BikeState<String> getProductName();

   @NotNull
   Either<ErrorResult, IdentificationData> getIdentificationData();

   @Nullable
   Object deleteAllIssues(@NotNull IssueRole issueRole, @NotNull Continuation<? super Either<ErrorResult, Unit>> completion);
}
