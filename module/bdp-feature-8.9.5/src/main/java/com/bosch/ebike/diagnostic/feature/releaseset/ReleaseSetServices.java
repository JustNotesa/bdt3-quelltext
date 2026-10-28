package com.bosch.ebike.diagnostic.feature.releaseset;

import com.bosch.ebike.diagnostic.common.common.Initializable;
import com.bosch.ebike.diagnostic.common.service.ServicesInitializer;
import com.bosch.ebike.diagnostic.feature.releaseset.api.ReleaseSetServiceBes2;
import com.bosch.ebike.diagnostic.feature.releaseset.api.ReleaseSetServiceBes3;
import com.google.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001f\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\b\u00a8\u0006\t",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/ReleaseSetServices;",
         "Lcom/bosch/ebike/diagnostic/common/service/ServicesInitializer;",
         "releaseSetServiceBes2",
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/api/ReleaseSetServiceBes2;",
         "releaseSetServiceBes3",
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/api/ReleaseSetServiceBes3;",
         "releaseSetServiceBes3LegacyParticipant",
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/ReleaseSetServiceBes3LegacyParticipant;",
         "(Lcom/bosch/ebike/diagnostic/feature/releaseset/api/ReleaseSetServiceBes2;Lcom/bosch/ebike/diagnostic/feature/releaseset/api/ReleaseSetServiceBes3;Lcom/bosch/ebike/diagnostic/feature/releaseset/ReleaseSetServiceBes3LegacyParticipant;)V",
         "bdp-feature"
   }
)
public final class ReleaseSetServices extends ServicesInitializer {
   @Inject
   private ReleaseSetServices(
      ReleaseSetServiceBes2 releaseSetServiceBes2,
      ReleaseSetServiceBes3 releaseSetServiceBes3,
      ReleaseSetServiceBes3LegacyParticipant releaseSetServiceBes3LegacyParticipant
   ) {
      Initializable[] var4 = new Initializable[]{releaseSetServiceBes2, releaseSetServiceBes3, releaseSetServiceBes3LegacyParticipant};
      super(CollectionsKt.listOf(var4));
   }
}
