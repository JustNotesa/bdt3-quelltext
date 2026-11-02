package com.bosch.ebike.diagnostic.domain.bct.api.communication;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.BctIssue;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.domain.bct.api.adapter.BctDatamining;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctAction;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain;
import java.util.EnumMap;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H&J\u0016\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003H&J$\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00032\b\b\u0002\u0010\n\u001a\u00020\u0005H&J \u0010\u000b\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f0\u0003H&J\u0014\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00100\u0003H&J\u0014\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e0\u0003H&J\u0014\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00130\u0003H&J\u0014\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00100\u0003H&J\u0014\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00100\u0003H&J\u001a\u0010\u0016\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0003H&J\u0014\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00180\u0003H&J\u0014\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00100\u0003H&J\u0014\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e0\u0003H&J\u0014\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e0\u0003H&J\u0014\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00100\u0003H&J\u0014\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00100\u0003H&J\b\u0010\u001e\u001a\u00020\u001fH&J\u0014\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00100\u0003H&J\b\u0010!\u001a\u00020\"H&J\u0014\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00100\u0003H&J\u0014\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e0\u0003H&J\u0014\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e0\u0003H&J\u0014\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00100\u0003H&J\u0014\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00100\u0003H&J\u0014\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e0\u0003H&J\b\u0010)\u001a\u00020\u0005H&J\u0014\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00100\u0003H&J\u0014\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00100\u0003H&J\u0014\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e0\u0003H&J\u0014\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e0\u0003H&J\u0014\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020/0\u0003H&J\u001c\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020/0\u00032\u0006\u00101\u001a\u000202H&J\u001c\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020/0\u00032\u0006\u00101\u001a\u000202H&\u00a8\u00064",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctInterface;",
         "",
         "connectBattery",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctError;",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctStatusInfo;",
         "deleteAllIssues",
         "getBctActionIssues",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/common/BctIssue;",
         "status",
         "getBctMiningData",
         "Ljava/util/EnumMap;",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/adapter/BctDatamining;",
         "",
         "getBootloaderVersionBbp",
         "",
         "getDisconnectTimeout",
         "getFullChargeCycles",
         "",
         "getHwVersionBbp",
         "getHwVersionBct",
         "getIssues",
         "getLastBikeId",
         "Ljava/util/UUID;",
         "getManufacturingDateBbp",
         "getMeasuredCapacity",
         "getNomCapacity",
         "getPartNumberBbp",
         "getPartNumberBct",
         "getProductCode",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctDomain$BctProductCode;",
         "getProductCodeBbp",
         "getProductName",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctDomain$BctDomainElement;",
         "getProductNameBbp",
         "getRemainingRuntimeDischarge",
         "getRemainingRuntimeMeasurement",
         "getSerialNumberBbp",
         "getSerialNumberBct",
         "getSoc",
         "getStatus",
         "getSwVersionBbp",
         "getSwVersionBct",
         "getTotalRuntimeDischarge",
         "getTotalRuntimeMeasurement",
         "reinitBattery",
         "",
         "startBctAction",
         "bctAction",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctAction;",
         "stopBctAction",
         "eds-domain-bct"
   }
)
public interface BctInterface {
   @NotNull
   Either<BctError, String> getSerialNumberBct();

   @NotNull
   Either<BctError, String> getHwVersionBct();

   @NotNull
   Either<BctError, String> getSwVersionBct();

   @NotNull
   Either<BctError, String> getPartNumberBct();

   @NotNull
   Either<BctError, String> getSerialNumberBbp();

   @NotNull
   Either<BctError, String> getManufacturingDateBbp();

   @NotNull
   Either<BctError, Integer> getNomCapacity();

   @NotNull
   Either<BctError, String> getPartNumberBbp();

   @NotNull
   Either<BctError, String> getProductCodeBbp();

   @NotNull
   Either<BctError, String> getProductNameBbp();

   @NotNull
   Either<BctError, String> getSwVersionBbp();

   @NotNull
   Either<BctError, String> getBootloaderVersionBbp();

   @NotNull
   Either<BctError, String> getHwVersionBbp();

   @NotNull
   Either<BctError, UUID> getLastBikeId();

   @NotNull
   Either<BctError, Double> getFullChargeCycles();

   @NotNull
   Either<BctError, BctStatusInfo> connectBattery();

   @NotNull
   Either<BctError, Unit> startBctAction(@NotNull BctAction bctAction);

   @NotNull
   Either<BctError, Unit> stopBctAction(@NotNull BctAction bctAction);

   @NotNull
   Either<BctError, Unit> reinitBattery();

   @NotNull
   BctStatusInfo getStatus();

   @NotNull
   Either<BctError, List<BctIssue>> getIssues();

   @NotNull
   Either<BctError, EnumMap<BctDatamining, Integer>> getBctMiningData();

   @NotNull
   Either<BctError, List<BctIssue>> getBctActionIssues(@NotNull BctStatusInfo status);

   @NotNull
   Either<BctError, Integer> getTotalRuntimeMeasurement();

   @NotNull
   Either<BctError, Integer> getRemainingRuntimeMeasurement();

   @NotNull
   Either<BctError, Integer> getTotalRuntimeDischarge();

   @NotNull
   Either<BctError, Integer> getRemainingRuntimeDischarge();

   @NotNull
   Either<BctError, Integer> getDisconnectTimeout();

   @NotNull
   Either<BctError, Integer> getMeasuredCapacity();

   @NotNull
   Either<BctError, Integer> getSoc();

   @NotNull
   BctDomain.BctDomainElement getProductName();

   @NotNull
   BctDomain.BctProductCode getProductCode();

   @NotNull
   Either<BctError, BctStatusInfo> deleteAllIssues();

   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   final class DefaultImpls {
      public static Either getBctActionIssues$default(BctInterface this$0, BctStatusInfo status, int mask, Object marker) {
         if (marker != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getBctActionIssues");
         }

         if ((mask & 1) != 0) {
            status = this$0.getStatus();
         }

         return this$0.getBctActionIssues(status);
      }
   }
}
