package com.bosch.ebike.diagnostic.domain.bct.detail;

import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.domain.bct.api.client.BctAddress;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BbpDetails;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctHardwareDetails;
import com.bosch.ebike.diagnostic.domain.bct.datamodel.BbpDetailsToBctHardwareDetailsMapper;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\u0002\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0014J\u0014\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n0\tH\u0014\u00a8\u0006\u000b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/bct/detail/BbpDetailsSource;",
         "Lcom/bosch/ebike/diagnostic/domain/bct/detail/AbstractDetailsSource;",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BbpDetails;",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "(Lcom/bosch/ebike/diagnostic/common/bus/Bus;)V",
         "getDetailsDataPoint",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/client/BctAddress$DataPoints$BbpDetails;",
         "getDetailsMapper",
         "Lkotlin/Function1;",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctHardwareDetails;",
         "eds-domain-bct"
   }
)
public class BbpDetailsSource extends AbstractDetailsSource<BbpDetails> {
   @Inject
   public BbpDetailsSource(@NotNull Bus bus) {
      super(bus);
      Intrinsics.checkNotNullParameter(bus, "bus");
   }

   @NotNull
   protected BctAddress.DataPoints.BbpDetails getDetailsDataPoint() {
      return BctAddress.DataPoints.BbpDetails.INSTANCE;
   }

   @NotNull
   @Override
   protected Function1<BbpDetails, BctHardwareDetails> getDetailsMapper() {
      return BbpDetailsToBctHardwareDetailsMapper.INSTANCE;
   }
}
