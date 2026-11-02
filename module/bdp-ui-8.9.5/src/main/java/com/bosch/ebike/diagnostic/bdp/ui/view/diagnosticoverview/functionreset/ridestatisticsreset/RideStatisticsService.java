package com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.functionreset.ridestatisticsreset;

import com.bosch.ebike.bes3.messagebus.RideStatistics;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ErrorMessage;
import com.bosch.ebike.diagnostic.common.common.concurrent.TaskFactory;
import com.bosch.ebike.diagnostic.common.common.data.BikeGeneration;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.feature.permissions.api.PermissionsService;
import com.bosch.ebike.diagnostic.feature.permissions.api.data.Permission;
import com.bosch.ebike.diagnostic.service.GenerationService;
import com.bosch.ebike.diagnostic.service.bes2.Bes2MotorConfigurationService;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0002J\b\u0010\u0011\u001a\u00020\u0010H\u0002J\u0006\u0010\u0012\u001a\u00020\u0010J\b\u0010\u0013\u001a\u00020\u0010H\u0002R\u0012\u0010\u0003\u001a\u00020\u00048\u0002@\u0002X\u0083.\u00a2\u0006\u0002\n\u0000R\u0012\u0010\u0005\u001a\u00020\u00068\u0002@\u0002X\u0083.\u00a2\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u00020\b8\u0002@\u0002X\u0083.\u00a2\u0006\u0002\n\u0000R\u0012\u0010\t\u001a\u00020\n8\u0002@\u0002X\u0083.\u00a2\u0006\u0002\n\u0000R\u0012\u0010\u000b\u001a\u00020\f8\u0002@\u0002X\u0083.\u00a2\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u00020\u000e8\u0002@\u0002X\u0083.\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0015",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/diagnosticoverview/functionreset/ridestatisticsreset/RideStatisticsService;",
         "",
         "()V",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "generationService",
         "Lcom/bosch/ebike/diagnostic/service/GenerationService;",
         "motorConfigurationService",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2MotorConfigurationService;",
         "permissionsService",
         "Lcom/bosch/ebike/diagnostic/feature/permissions/api/PermissionsService;",
         "settings",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "taskFactory",
         "Lcom/bosch/ebike/diagnostic/common/common/concurrent/TaskFactory;",
         "resetBes2Statistics",
         "",
         "resetBes3Statistics",
         "resetStatistics",
         "updateBes3Statistics",
         "Companion",
         "bdp-ui"
   }
)
public final class RideStatisticsService {
   @NotNull
   public static final RideStatisticsService.Companion Companion = new RideStatisticsService.Companion(null);
   @Inject
   private Bus bus;
   @Inject
   private Settings settings;
   @Inject
   private TaskFactory taskFactory;
   @Inject
   private GenerationService generationService;
   @Inject
   private Bes2MotorConfigurationService motorConfigurationService;
   @Inject
   private PermissionsService permissionsService;
   private static final Logger LOGGER = LoggerFactory.getLogger(RideStatisticsService.class);

   public final void resetStatistics() {
      PermissionsService permissionsServiceValue = this.permissionsService;
      if (this.permissionsService == null) {
         Intrinsics.throwUninitializedPropertyAccessException("permissionsService");
         permissionsServiceValue = null;
      }

      boolean mayResetStats = permissionsServiceValue.hasPermissionNow(Permission.SERVICE_RESET_STATISTICS);
      if (!mayResetStats) {
         LOGGER.error("Missing permission to reset statistics");
      } else {
         GenerationService generationServiceValue = this.generationService;
         if (this.generationService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("generationService");
            generationServiceValue = null;
         }

         switch (RideStatisticsService.WhenMappings.$EnumSwitchMapping$0[generationServiceValue.getGeneration().getValue().ordinal()]) {
            case 1:
               this.resetBes2Statistics();
               break;
            case 2:
               this.resetBes3Statistics();
            case 3:
            case 4:
         }
      }
   }

   private final void resetBes2Statistics() {
      Bes2MotorConfigurationService motorConfigurationServiceValue = this.motorConfigurationService;
      if (this.motorConfigurationService == null) {
         Intrinsics.throwUninitializedPropertyAccessException("motorConfigurationService");
         motorConfigurationServiceValue = null;
      }

      motorConfigurationServiceValue.resetAndReadRideStatistics();
   }

   private final void resetBes3Statistics() {
      Bus busValue = this.bus;
      if (this.bus == null) {
         Intrinsics.throwUninitializedPropertyAccessException("bus");
         busValue = null;
      }

      busValue.rpcSync(DriveUnit.INSTANCE.getMethods().getResetRideStatistics())
         .guard(RideStatisticsService::resetBes3Statistics$lambda$0, RideStatisticsService::resetBes3Statistics$lambda$1)
         .andThen(it -> RideStatisticsService.resetBes3Statistics$lambda$2(this, it));
   }

   private final void updateBes3Statistics() {
      Bus busValue = this.bus;
      if (this.bus == null) {
         Intrinsics.throwUninitializedPropertyAccessException("bus");
         busValue = null;
      }

      busValue.rpcSync(DriveUnit.INSTANCE.getDataPoints().getAssistModesInformation().getForceUpdate(), true)
         .handle(RideStatisticsService::updateBes3Statistics$lambda$3, RideStatisticsService::updateBes3Statistics$lambda$4);
      busValue = this.bus;
      if (this.bus == null) {
         Intrinsics.throwUninitializedPropertyAccessException("bus");
         busValue = null;
      }

      busValue.rpcSync(DriveUnit.INSTANCE.getDataPoints().getRideStatistics().getForceUpdate(), true)
         .handle(RideStatisticsService::updateBes3Statistics$lambda$5, RideStatisticsService::updateBes3Statistics$lambda$6);
   }

   private static final boolean resetBes3Statistics$lambda$0(Boolean obj) {
      return Intrinsics.areEqual(true, obj);
   }

   private static final ErrorResult resetBes3Statistics$lambda$1(Boolean it) {
      return new ErrorMessage("Reset of ride statistics was rejected");
   }

   private static final Either resetBes3Statistics$lambda$2(RideStatisticsService this$0, Boolean it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Settings settingsValue = this$0.settings;
      if (this$0.settings == null) {
         Intrinsics.throwUninitializedPropertyAccessException("settings");
         settingsValue = null;
      }

      long delay = settingsValue.get(Setting.RideStatisticsResetDelay).longValue();
      TaskFactory taskFactoryValue = this$0.taskFactory;
      if (this$0.taskFactory == null) {
         Intrinsics.throwUninitializedPropertyAccessException("taskFactory");
         taskFactoryValue = null;
      }

      taskFactoryValue.create(this$0::updateBes3Statistics).executeWithDelay(delay);
      return Either.right(Unit.INSTANCE);
   }

   private static final void updateBes3Statistics$lambda$3(ErrorResult e) {
      LOGGER.error("Could not update assist mode info: {}", e);
   }

   private static final void updateBes3Statistics$lambda$4(Set it) {
      LOGGER.info("Successfully updated assist mode info.");
   }

   private static final void updateBes3Statistics$lambda$5(ErrorResult e) {
      LOGGER.error("Could not update ride statistic: {}", e);
   }

   private static final void updateBes3Statistics$lambda$6(RideStatistics it) {
      LOGGER.info("Successfully updated ride statistic.");
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/view/diagnosticoverview/functionreset/ridestatisticsreset/RideStatisticsService$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "bdp-ui"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   // $FF: synthetic class
   // REKONSTRUIERT aus Bytecode: Kotlin-WhenMappings
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] enumSwitchMapping = new int[BikeGeneration.values().length];
         enumSwitchMapping[BikeGeneration.BES2.ordinal()] = 1;
         enumSwitchMapping[BikeGeneration.BES3.ordinal()] = 2;
         enumSwitchMapping[BikeGeneration.AMBIGUOUS.ordinal()] = 3;
         enumSwitchMapping[BikeGeneration.NONE.ordinal()] = 4;
         $EnumSwitchMapping$0 = enumSwitchMapping;
      }
   }
}
