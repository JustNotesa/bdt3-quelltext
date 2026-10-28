package com.bosch.ebike.diagnostic.domain.bct.internal;

import com.bosch.ebike.diagnostic.domain.bct.api.client.BctService;
import com.google.inject.AbstractModule;
import kotlin.Metadata;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0014\u00a8\u0006\u0005",
   d2 = {"Lcom/bosch/ebike/diagnostic/domain/bct/internal/BctServicesModule;", "Lcom/google/inject/AbstractModule;", "()V", "configure", "", "eds-domain-bct"}
)
public final class BctServicesModule extends AbstractModule {
   @Override
   protected void configure() {
      super.configure();
      this.bind(BctService.class).to(BctServiceImpl.class);
   }
}
