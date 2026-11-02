package com.bosch.ebike.diagnostic.bdp.domain.service.servicebook;

import com.bosch.ebike.diagnostic.bdp.domain.service.bikeidchange.BikeIdChangeInformation;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J\u001c\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J$\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007H&J\u001c\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e0\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u001c\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\u0010\u001a\u00020\u0011H&\u00a8\u0006\u0012",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookCloudFacade;",
         "",
         "createEntryInCloud",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "",
         "bikeId",
         "Ljava/util/UUID;",
         "entry",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookEntry;",
         "deleteAllEntriesFromCloud",
         "deleteEntryFromCloud",
         "entryId",
         "fetchEntriesFromCloud",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookEntries;",
         "updateBikeIdInCloud",
         "bikeIdChangeInformation",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/bikeidchange/BikeIdChangeInformation;",
         "bdp-domain"
   }
)
public interface ServiceBookCloudFacade {
   @NotNull
   Either<ErrorResult, ServiceBookEntries> fetchEntriesFromCloud(@NotNull UUID bikeId);

   @NotNull
   Either<ErrorResult, Unit> createEntryInCloud(@NotNull UUID bikeId, @NotNull ServiceBookEntry entry);

   @NotNull
   Either<ErrorResult, Unit> deleteEntryFromCloud(@NotNull UUID bikeId, @NotNull UUID entryId);

   @NotNull
   Either<ErrorResult, Unit> deleteAllEntriesFromCloud(@NotNull UUID bikeId);

   @NotNull
   Either<ErrorResult, Unit> updateBikeIdInCloud(@NotNull BikeIdChangeInformation bikeIdChangeInformation);
}
