package com.bosch.ebike.diagnostic.service;

import com.bosch.ebike.diagnostic.common.common.Initializable;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\n",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/DomainServices;",
         "Lcom/bosch/ebike/diagnostic/common/common/Initializable;",
         "generationService",
         "Lcom/bosch/ebike/diagnostic/service/GenerationService;",
         "(Lcom/bosch/ebike/diagnostic/service/GenerationService;)V",
         "getGenerationService",
         "()Lcom/bosch/ebike/diagnostic/service/GenerationService;",
         "init",
         "",
         "shutdown",
         "domain-bike"
   }
)
public final class DomainServices implements Initializable {
   @NotNull
   private final GenerationService generationService;

   @Inject
   public DomainServices(@NotNull GenerationService generationService) {
      super();
      Intrinsics.checkNotNullParameter(generationService, "generationService");
      this.generationService = generationService;
   }

   @NotNull
   public final GenerationService getGenerationService() {
      return this.generationService;
   }

   @Override
   public void init() {
      this.generationService.init();
   }

   @Override
   public void shutdown() {
      this.generationService.shutdown();
   }
}
