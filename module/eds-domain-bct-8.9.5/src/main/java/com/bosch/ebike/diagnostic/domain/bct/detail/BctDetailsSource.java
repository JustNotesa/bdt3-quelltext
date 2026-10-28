package com.bosch.ebike.diagnostic.domain.bct.detail;

import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.domain.bct.api.client.BctAddress;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDetails;
import com.bosch.ebike.diagnostic.domain.bct.datamodel.HardwareDetailsToBctHardwareDetailsMapper;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\b\u0003\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\u0002\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0014J\b\u0010\b\u001a\u00020\tH\u0014\u00a8\u0006\n",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/bct/detail/BctDetailsSource;",
         "Lcom/bosch/ebike/diagnostic/domain/bct/detail/AbstractDetailsSource;",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctDetails;",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "(Lcom/bosch/ebike/diagnostic/common/bus/Bus;)V",
         "getDetailsDataPoint",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/client/BctAddress$DataPoints$BctDetails;",
         "getDetailsMapper",
         "Lcom/bosch/ebike/diagnostic/domain/bct/datamodel/HardwareDetailsToBctHardwareDetailsMapper;",
         "eds-domain-bct"
   }
)
public final class BctDetailsSource extends AbstractDetailsSource<BctDetails> {
   @Inject
   private BctDetailsSource(Bus bus) {
      super(bus);
   }

   @NotNull
   protected BctAddress.DataPoints.BctDetails getDetailsDataPoint() {
      return BctAddress.DataPoints.BctDetails.INSTANCE;
   }

   @NotNull
   protected HardwareDetailsToBctHardwareDetailsMapper getDetailsMapper() {
      return HardwareDetailsToBctHardwareDetailsMapper.INSTANCE;
   }
}
