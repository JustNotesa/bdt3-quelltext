package com.bosch.ebike.diagnostic.service.bes2;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.BikeComponentIssue;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType;
import com.vdurmont.semver4j.Semver;
import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0014\u0010*\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020-0+H&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\t\u0010\u0006R\u0018\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\f\u0010\u0006R\u001a\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000f\u0010\u0006R\u001a\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0010\u0010\u0006R\u001a\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0011\u0010\u0006R \u0010\u0012\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00130\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0015\u0010\u0006R\u001a\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0018\u0010\u0006R\u0018\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001b\u0010\u0006R\u001a\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001e\u0010\u0006R\u001a\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b \u0010\u0006R\u001a\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\"\u0010\u0006R\u001a\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b$\u0010\u0006R\u001a\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b&\u0010\u0006R\u001a\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010(0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b)\u0010\u0006\u00a8\u0006.",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BasicComponentInformationService;",
         "",
         "componentConnectedAndReadOut",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "",
         "getComponentConnectedAndReadOut",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "componentType",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType;",
         "getComponentType",
         "connectedState",
         "Lcom/bosch/ebike/diagnostic/common/common/data/EConnectedState;",
         "getConnectedState",
         "hardwareVersion",
         "Lcom/vdurmont/semver4j/Semver;",
         "getHardwareVersion",
         "isSampleHardware",
         "isSampleSoftware",
         "issues",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/common/BikeComponentIssue;",
         "getIssues",
         "manufacturingDate",
         "Ljava/time/LocalDate;",
         "getManufacturingDate",
         "openRequestCount",
         "",
         "getOpenRequestCount",
         "partNumber",
         "",
         "getPartNumber",
         "productCode",
         "getProductCode",
         "productName",
         "getProductName",
         "serialNumber",
         "getSerialNumber",
         "softwareVersion",
         "getSoftwareVersion",
         "typeVariant",
         "Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;",
         "getTypeVariant",
         "clearErrorMemory",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "",
         "eds-domain-bes2"
   }
)
public interface Bes2BasicComponentInformationService {
   @NotNull
   StateFlow<EConnectedState> getConnectedState();

   @NotNull
   StateFlow<Boolean> getComponentConnectedAndReadOut();

   @NotNull
   StateFlow<Integer> getOpenRequestCount();

   @NotNull
   StateFlow<String> getPartNumber();

   @NotNull
   StateFlow<String> getProductCode();

   @NotNull
   StateFlow<String> getSerialNumber();

   @NotNull
   StateFlow<LocalDate> getManufacturingDate();

   @NotNull
   StateFlow<Semver> getHardwareVersion();

   @NotNull
   StateFlow<Semver> getSoftwareVersion();

   @NotNull
   StateFlow<Bes2ComponentType> getComponentType();

   @NotNull
   StateFlow<Boolean> isSampleSoftware();

   @NotNull
   StateFlow<List<BikeComponentIssue>> getIssues();

   @NotNull
   StateFlow<TYPE_VARIANT> getTypeVariant();

   @NotNull
   StateFlow<String> getProductName();

   @NotNull
   StateFlow<Boolean> isSampleHardware();

   @NotNull
   Either<ErrorResult, Unit> clearErrorMemory();
}
