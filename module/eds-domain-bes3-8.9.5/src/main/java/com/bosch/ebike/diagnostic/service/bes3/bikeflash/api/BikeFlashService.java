package com.bosch.ebike.diagnostic.service.bes3.bikeflash.api;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.service.IService;
import kotlin.Metadata;
import kotlin.Unit;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018J\u0014\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH&J\u001c\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0006\u0010\f\u001a\u00020\tH&J\u001c\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00040\b2\u0006\u0010\u000e\u001a\u00020\u000fH&J&\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00040\b2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H&J\u001c\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00040\b2\u0006\u0010\u0013\u001a\u00020\u0014H&J\u001c\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00040\b2\u0006\u0010\u0016\u001a\u00020\u0017H&R\u001a\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0019",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashService;",
         "Lcom/bosch/ebike/diagnostic/common/service/IService;",
         "currentProgress",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/Bes3BikeUpdate;",
         "getCurrentProgress",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "clearProgress",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "",
         "createErrorProgress",
         "e",
         "uploadAndApplyResources",
         "directArgs",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashUploadArgs$Direct;",
         "customDetails",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/TransferDetails;",
         "uploadConfiguration",
         "configArgs",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashUploadArgs$Configuration;",
         "uploadConfigurationContainers",
         "configContainers",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashUploadArgs$ConfigurationContainers;",
         "Companion",
         "eds-domain-bes3"
   }
)
public interface BikeFlashService extends IService {
   @NotNull
   BikeFlashService.Companion Companion = BikeFlashService.Companion.$$INSTANCE;
   short BBP1_SOC_OK = 2;
   short BRC_SOC_OK = 16;
   int SIZE_OF_CONFIG_BACKUP_SLOT_BYTES = 238;

   @NotNull
   StateFlow<Bes3BikeUpdate> getCurrentProgress();

   @NotNull
   Either<ErrorResult, Bes3BikeUpdate> uploadConfiguration(@NotNull BikeFlashUploadArgs.Configuration configArgs);

   @NotNull
   Either<ErrorResult, Bes3BikeUpdate> uploadAndApplyResources(@NotNull BikeFlashUploadArgs.Direct directArgs, @Nullable TransferDetails customDetails);

   @NotNull
   Either<ErrorResult, Bes3BikeUpdate> uploadAndApplyResources(@NotNull BikeFlashUploadArgs.Direct directArgs);

   @NotNull
   Either<ErrorResult, Bes3BikeUpdate> uploadConfigurationContainers(@NotNull BikeFlashUploadArgs.ConfigurationContainers configContainers);

   @NotNull
   Either<ErrorResult, Unit> createErrorProgress(@NotNull ErrorResult e);

   @NotNull
   Either<ErrorResult, Unit> clearProgress();

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashService$Companion;",
            "",
            "()V",
            "BBP1_SOC_OK",
            "",
            "BRC_SOC_OK",
            "SIZE_OF_CONFIG_BACKUP_SLOT_BYTES",
            "",
            "eds-domain-bes3"
      }
   )
   final class Companion {
      static final BikeFlashService.Companion $$INSTANCE = new BikeFlashService.Companion();
      public static final short BBP1_SOC_OK = 2;
      public static final short BRC_SOC_OK = 16;
      public static final int SIZE_OF_CONFIG_BACKUP_SLOT_BYTES = 238;

      private Companion() {
      }
   }
}
