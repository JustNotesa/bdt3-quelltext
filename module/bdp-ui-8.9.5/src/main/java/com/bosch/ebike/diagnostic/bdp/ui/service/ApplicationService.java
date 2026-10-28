package com.bosch.ebike.diagnostic.bdp.ui.service;

import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.google.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0014\u00a8\u0006\u0005",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/service/ApplicationService;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "()V",
         "doInit",
         "",
         "bdp-ui"
   }
)
public final class ApplicationService extends AbstractService {
   public ApplicationService() {
      super(CollectionsKt.emptyList());
   }

   @Override
   protected void doInit() {
   }
}
