package com.bosch.ebike.diagnostic.service.bes2.update;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003H&J\u001c\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u00032\u0006\u0010\u0007\u001a\u00020\u0001H&\u00a8\u0006\b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/update/Bes2GatewayResource;",
         "",
         "lockExclusive",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "unlockExclusive",
         "",
         "stamp",
         "eds-domain-bes2"
   }
)
public interface Bes2GatewayResource {
   @NotNull
   Either<ErrorResult, Object> lockExclusive();

   @NotNull
   Either<ErrorResult, Unit> unlockExclusive(@NotNull Object stamp);
}
