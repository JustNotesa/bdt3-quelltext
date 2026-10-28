package com.bosch.ebike.diagnostic.service.bes2;

import com.bosch.ebike.diagnostic.common.service.AbstractService;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\u0002\u0010\u0005J\b\u0010\r\u001a\u00020\u000eH\u0014R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u000f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BootloaderDetectionService;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/BootLoaderDetectionService;",
         "bbpManager",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BbpManager;",
         "(Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BbpManager;)V",
         "batteryInFblDetected",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "",
         "getBatteryInFblDetected",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "getBbpManager",
         "()Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BbpManager;",
         "doInit",
         "",
         "eds-domain-bes2"
   }
)
public final class Bes2BootloaderDetectionService extends AbstractService implements BootLoaderDetectionService {
   @NotNull
   private final Bes2BbpManager bbpManager;

   @Inject
   public Bes2BootloaderDetectionService(@NotNull Bes2BbpManager bbpManager) {
      super(CollectionsKt.listOf(bbpManager));
      Intrinsics.checkNotNullParameter(bbpManager, "bbpManager");
      this.bbpManager = bbpManager;
   }

   @NotNull
   public final Bes2BbpManager getBbpManager() {
      return this.bbpManager;
   }

   @NotNull
   @Override
   public StateFlow<Boolean> getBatteryInFblDetected() {
      return this.bbpManager.getBatteryInFblDetected();
   }

   @Override
   protected void doInit() {
   }
}
