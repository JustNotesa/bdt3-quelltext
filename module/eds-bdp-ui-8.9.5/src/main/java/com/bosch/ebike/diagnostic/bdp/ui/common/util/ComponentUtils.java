package com.bosch.ebike.diagnostic.bdp.ui.common.util;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Bike;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ComponentDataPoints;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit.DriveUnitDataPoints;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.BikeComponentIssue;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.Issue;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.ComponentIssueDetails.Severity;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.IbdVersionInfoBes3;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.VersionInfo;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ComponentUtils {
   private static final Logger LOGGER = LoggerFactory.getLogger(ComponentUtils.class);

   private ComponentUtils() {
      throw new IllegalStateException("Utility class");
   }

   public static boolean isUpdateAvailable(@NotNull Bus bus, @NotNull Component component) {
      VersionInfo swVersion = bus.read(component.getDataPoints().getSoftwareUpdateAvailable());
      if (!VersionInfo.isUpToDate(swVersion)) {
         return true;
      } else {
         VersionInfo blVersion = bus.read(component.getDataPoints().getBootloaderUpdateAvailable());
         if (!VersionInfo.isUpToDate(blVersion)) {
            return true;
         } else if (component instanceof DriveUnit) {
            DriveUnitDataPoints duDps = DriveUnit.INSTANCE.getDataPoints();
            Map<String, VersionInfo> assistModeVersionInfos = bus.read(duDps.getAvailableAssistModesUpdates());
            return null != assistModeVersionInfos
                  && assistModeVersionInfos.values().stream().anyMatch(it -> it instanceof IbdVersionInfoBes3 && !VersionInfo.isUpToDate(it))
               ? true
               : Set.of(
                     duDps.getGearshiftApplicationAvailableUpdate(),
                     duDps.getProductApplicationAvailableUpdate(),
                     duDps.getRegioSpeedApplicationAvailableUpdate()
                  )
                  .stream()
                  .map(bus::read)
                  .anyMatch(it -> it instanceof IbdVersionInfoBes3 && !VersionInfo.isUpToDate(it));
         } else {
            return false;
         }
      }
   }

   private static void subscribeAnyUpdateAvailable(
      @NotNull UiParticipantMixin participant, @NotNull Component component, @NotNull Consumer<Boolean> onEvaluated
   ) {
      Consumer<VersionInfo> evaluateVersionInfo = ignore -> onEvaluated.accept(isUpdateAvailable(participant.getBus(), component));
      ComponentDataPoints dps = component.getDataPoints();
      participant.subscribeToDataPointFromUi(dps.getSoftwareUpdateAvailable(), evaluateVersionInfo);
      participant.subscribeToDataPointFromUi(dps.getBootloaderUpdateAvailable(), evaluateVersionInfo);
      if (component instanceof DriveUnit) {
         DriveUnitDataPoints duDps = DriveUnit.INSTANCE.getDataPoints();
         participant.subscribeToDataPointFromUi(
            duDps.getAvailableAssistModesUpdates(), ignore -> onEvaluated.accept(isUpdateAvailable(participant.getBus(), component))
         );
         participant.subscribeToDataPointFromUi(duDps.getGearshiftApplicationAvailableUpdate(), evaluateVersionInfo);
         participant.subscribeToDataPointFromUi(duDps.getProductApplicationAvailableUpdate(), evaluateVersionInfo);
         participant.subscribeToDataPointFromUi(duDps.getRegioSpeedApplicationAvailableUpdate(), evaluateVersionInfo);
      }
   }

   public static void subscribeAndReadAnyUpdateAvailable(
      @NotNull UiParticipantMixin participant, @NotNull Component component, @NotNull Consumer<Boolean> onEvaluated
   ) {
      subscribeAnyUpdateAvailable(participant, component, onEvaluated);
      onEvaluated.accept(isUpdateAvailable(participant.getBus(), component));
   }

   private static boolean isUpdateAvailable(@NotNull Bus bus) {
      AtomicBoolean anyUpdateAvailable = new AtomicBoolean(false);
      bus.rpcSync(Bike.INSTANCE.getMethods().getGetBikeComponents()).handle(EitherUtils.log(LOGGER), components -> {
         for (Component component : components) {
            if (isUpdateAvailable(bus, component)) {
               anyUpdateAvailable.set(true);
               break;
            }
         }
      });
      return anyUpdateAvailable.get();
   }

   public static void subscribeAndReadAnyUpdateAvailable(@NotNull UiParticipantMixin participant, @NotNull Consumer<Boolean> onEvaluated) {
      participant.getBus().rpcSync(Bike.INSTANCE.getMethods().getGetBikeComponents()).handle(EitherUtils.log(LOGGER), components -> {
         for (Component component : components) {
            subscribeAnyUpdateAvailable(participant, component, ignore -> onEvaluated.accept(isUpdateAvailable(participant.getBus())));
         }
      });
      onEvaluated.accept(isUpdateAvailable(participant.getBus()));
   }

   public static Severity evaluateWorstIssueSeverity(@NotNull Bus bus, @NotNull Component component) {
      List<BikeComponentIssue> componentIssues = bus.read(component.getDataPoints().getIssues());
      return evaluateWorstIssueSeverity(componentIssues);
   }

   @Nullable
   public static Severity evaluateWorstIssueSeverity(List<? extends Issue<?>> componentIssues) {
      return Optional.ofNullable(componentIssues)
         .orElse(List.of())
         .stream()
         .map(Issue::getSeverity)
         .filter(Objects::nonNull)
         .min(Comparator.naturalOrder())
         .orElse(null);
   }
}
