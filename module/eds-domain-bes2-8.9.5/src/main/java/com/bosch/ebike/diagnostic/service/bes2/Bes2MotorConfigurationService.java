package com.bosch.ebike.diagnostic.service.bes2;

import com.bosch.ebike.diagnostic.common.service.AbstractService;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0014J\u0006\u0010\u0007\u001a\u00020\u0006R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2MotorConfigurationService;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "adapter",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BduAdapter;",
         "(Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BduAdapter;)V",
         "doInit",
         "",
         "resetAndReadRideStatistics",
         "eds-domain-bes2"
   }
)
public final class Bes2MotorConfigurationService extends AbstractService {
   @NotNull
   private final Bes2BduAdapter adapter;

   @Inject
   public Bes2MotorConfigurationService(@NotNull Bes2BduAdapter adapter) {
      super(CollectionsKt.listOf(adapter));
      Intrinsics.checkNotNullParameter(adapter, "adapter");
      this.adapter = adapter;
   }

   @Override
   protected void doInit() {
   }

   public final void resetAndReadRideStatistics() {
      this.adapter.resetRideStatistics();
      this.adapter.readRideStatistics();
   }
}
