package com.bosch.ebike.diagnostic.service.bes3.production.api;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ProductionContainer.WithResource;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.IdentificationData;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.ProductionContainerFlash.CollectFilesForTransferArgs;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.BikeProductionData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.HasPath;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import com.bosch.ebike.diagnostic.common.service.IService;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J.\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00050\u00032\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H&J*\u0010\n\u001a\u001c\u0012\u0004\u0012\u00020\u0004\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\r0\f0\u000b0\u00032\u0006\u0010\u000e\u001a\u00020\u000fH&J\u001c\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00110\u00032\u0006\u0010\u0012\u001a\u00020\u0013H&\u00a8\u0006\u0014",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes3/production/api/ProductionContainerFlashService;",
         "Lcom/bosch/ebike/diagnostic/common/service/IService;",
         "checkCompatibility",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "",
         "pair",
         "Lkotlin/Pair;",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/IdentificationData;",
         "collectFilesForTransfer",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$WithResource;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/HasPath;",
         "args",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/ProductionContainerFlash$CollectFilesForTransferArgs;",
         "startTransfer",
         "Lcom/bosch/ebike/diagnostic/common/common/util/SubscribableProgress;",
         "productionData",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/BikeProductionData;",
         "eds-domain-bes3"
   }
)
public interface ProductionContainerFlashService extends IService {
   @NotNull
   Either<ErrorResult, List<ErrorResult>> checkCompatibility(@NotNull Pair<Long, ? extends IdentificationData> pair);

   @NotNull
   Either<ErrorResult, SubscribableProgress> startTransfer(@NotNull BikeProductionData productionData);

   @NotNull
   Either<ErrorResult, Set<WithResource<? extends HasPath>>> collectFilesForTransfer(@NotNull CollectFilesForTransferArgs args);
}
