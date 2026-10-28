package com.bosch.ebike.diagnostic.bdp.communication.adapter.obc;

import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.resettuningdetection.ObcResetTuningDetectionFacade;
import com.bosch.ebike.diagnostic.bdp.communication.adapter.obc.permission.ObcPermissionsFacadeImpl;
import com.bosch.ebike.diagnostic.bdp.communication.adapter.obc.tuning.ObcResetTuningDetectionFacadeImpl;
import com.bosch.ebike.diagnostic.feature.permissions.api.ObcPermissionsFacade;
import com.google.inject.AbstractModule;
import kotlin.Metadata;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0014\u00a8\u0006\u0005",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/communication/adapter/obc/ObcAdapterModule;",
         "Lcom/google/inject/AbstractModule;",
         "()V",
         "configure",
         "",
         "eds-adapter-obc"
   }
)
public final class ObcAdapterModule extends AbstractModule {
   @Override
   protected void configure() {
      super.configure();
      this.bind(ObcPermissionsFacade.class).to(ObcPermissionsFacadeImpl.class);
      this.bind(ObcResetTuningDetectionFacade.class).to(ObcResetTuningDetectionFacadeImpl.class);
   }
}
