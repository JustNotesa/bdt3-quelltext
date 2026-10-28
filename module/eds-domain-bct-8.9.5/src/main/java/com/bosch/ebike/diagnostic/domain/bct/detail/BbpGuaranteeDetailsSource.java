package com.bosch.ebike.diagnostic.domain.bct.detail;

import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BbpDetails;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctHardwareDetails;
import com.bosch.ebike.diagnostic.domain.bct.datamodel.BbpGuaranteeDetailsToBctHardwareDetailsMapper;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0014\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0014\u00a8\u0006\t",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/bct/detail/BbpGuaranteeDetailsSource;",
         "Lcom/bosch/ebike/diagnostic/domain/bct/detail/BbpDetailsSource;",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "(Lcom/bosch/ebike/diagnostic/common/bus/Bus;)V",
         "getDetailsMapper",
         "Lkotlin/Function1;",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BbpDetails;",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctHardwareDetails;",
         "eds-domain-bct"
   }
)
public final class BbpGuaranteeDetailsSource extends BbpDetailsSource {
   @Inject
   private BbpGuaranteeDetailsSource(Bus bus) {
      super(bus);
   }

   @NotNull
   @Override
   protected Function1<BbpDetails, BctHardwareDetails> getDetailsMapper() {
      return BbpGuaranteeDetailsToBctHardwareDetailsMapper.INSTANCE;
   }
}
