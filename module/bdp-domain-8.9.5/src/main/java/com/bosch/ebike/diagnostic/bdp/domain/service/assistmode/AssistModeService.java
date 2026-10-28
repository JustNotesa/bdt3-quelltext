package com.bosch.ebike.diagnostic.bdp.domain.service.assistmode;

import com.bosch.ebike.bes3.messagebus.StartAssistModePositionEnumType.StartAssistModePositionEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.ObcFirmware.DataPoints.LastCheckForUpdatesError;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit.DriveUnitDataPoints;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.IdentifiableUtils;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.IbdAssistMode;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.IbdVersionInfoBes3;
import com.bosch.ebike.diagnostic.base.domain.framework.util.CollectionUtils;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import javax.inject.Inject;

public class AssistModeService {
   private final Bus bus;

   @Inject
   public AssistModeService(Bus bus) {
      this.bus = bus;
   }

   private <R> Collection<R> getObcAvailableAssistModes(Collection<IbdVersionInfoBes3> obcAvailable, Function<IbdVersionInfoBes3, R> resultMapper) {
      return Optional.ofNullable(obcAvailable).stream().flatMap(Collection::stream).map(resultMapper).collect(Collectors.toSet());
   }

   Collection<AssistMode> getObcAvailableAssistModes(Collection<IbdVersionInfoBes3> obcAvailable) {
      return this.getObcAvailableAssistModes(obcAvailable, AssistModeMappers::getAssistMode);
   }

   private Collection<AssistMode> getInstallableAssistModesInternal(Collection<AssistMode> obcAvailable) {
      return IdentifiableUtils.<AssistMode>idIntersector()
         .removeAll(obcAvailable.stream(), this.getBikeAvailableAssistModes().stream())
         .collect(Collectors.toSet());
   }

   public Collection<AssistMode> getInstallableAssistModes(Collection<IbdVersionInfoBes3> obcAvailable) {
      return this.getInstallableAssistModesInternal(this.getObcAvailableAssistModes(obcAvailable));
   }

   public Collection<AssistMode> getRemovableAssistModesTogetherWithReleaseSet(Collection<IbdVersionInfoBes3> ibdAssistModesFromReleaseSet) {
      Collection<String> bikeAvailableAssistModes = this.getBikeAvailableAssistModes();
      Collection<String> requiredAssistModeIds = this.getRequiredAssistModeIds();
      bikeAvailableAssistModes.removeAll(requiredAssistModeIds);
      return IdentifiableUtils.<IbdVersionInfoBes3>idIntersector()
         .retainAll(Optional.ofNullable(ibdAssistModesFromReleaseSet).stream().flatMap(Collection::stream), bikeAvailableAssistModes.stream())
         .map(AssistModeMappers::getAssistMode)
         .collect(Collectors.toSet());
   }

   public Collection<AssistMode> getRemovableAssistModes(Collection<IbdAssistMode> ibdAssistModes) {
      Collection<String> bikeAvailableAssistModes = this.getBikeAvailableAssistModes();
      Collection<String> requiredAssistModeIds = this.getRequiredAssistModeIds();
      bikeAvailableAssistModes.removeAll(requiredAssistModeIds);
      return IdentifiableUtils.<IbdAssistMode>idIntersector()
         .retainAll(Optional.ofNullable(ibdAssistModes).stream().flatMap(Collection::stream), bikeAvailableAssistModes.stream())
         .map(AssistModeMappers::getAssistMode)
         .collect(Collectors.toSet());
   }

   public Collection<AssistMode> getRemovableAssistModes() {
      return this.getRemovableAssistModes(this.bus.read(DriveUnit.INSTANCE.getDataPoints().getAssistModesInformation()));
   }

   public Collection<String> getRequiredAssistModeIds() {
      Map<String, Integer> requiredAssistModesLower = this.bus.read(DriveUnit.INSTANCE.getDataPoints().getRequiredAssistModesLower());
      Map<String, Integer> requiredAssistModesUpper = this.bus.read(DriveUnit.INSTANCE.getDataPoints().getRequiredAssistModesUpper());
      return CollectionUtils.safeUnion(requiredAssistModesLower, requiredAssistModesUpper).keySet();
   }

   public Collection<String> getCustomizedAssistModes(Collection<IbdAssistMode> ibdAssistModes) {
      Collection<String> bikeAvailableAssistModes = this.getBikeAvailableAssistModes();
      return IdentifiableUtils.<IbdAssistMode>idIntersector()
         .retainAllReversed(
            bikeAvailableAssistModes.stream(), Optional.ofNullable(ibdAssistModes).stream().flatMap(Collection::stream).filter(IbdAssistMode::getUserAdjusted)
         )
         .collect(Collectors.toSet());
   }

   public Collection<String> getCustomizedAssistModes() {
      Set<IbdAssistMode> ibdAssistModes = this.bus.read(DriveUnit.INSTANCE.getDataPoints().getAssistModesInformation());
      return this.getCustomizedAssistModes(ibdAssistModes);
   }

   public Collection<String> getBikeAvailableAssistModes() {
      DriveUnitDataPoints dataPoints = DriveUnit.INSTANCE.getDataPoints();
      Map<String, Integer> availableAssistModesLower = this.bus.read(dataPoints.getAvailableAssistModesLower());
      Map<String, Integer> availableAssistModesUpper = this.bus.read(dataPoints.getAvailableAssistModesUpper());
      Map<String, Integer> availableAssistModes = CollectionUtils.safeUnion(availableAssistModesLower, availableAssistModesUpper);
      availableAssistModes.remove("1", 0);
      Collection<String> result = new HashSet<>(availableAssistModes.keySet());
      result.addAll(this.getRequiredAssistModeIds());
      return result;
   }

   public Collection<String> getBikeActiveAssistModes(Collection<String> activeAssistModeIds) {
      return Optional.ofNullable(activeAssistModeIds).orElse(Collections.emptySet());
   }

   public Collection<String> getBikeActiveAssistModes() {
      return this.getBikeActiveAssistModes(this.bus.read(DriveUnit.INSTANCE.getDataPoints().getActiveAssistModes()));
   }

   public boolean isAddingAssistModesLocked() {
      return Boolean.TRUE.equals(this.bus.read(DriveUnit.INSTANCE.getDataPoints().getAddingAssistModesLocked()));
   }

   public StartAssistModePositionEnum getStartAssistModeConfiguration(StartAssistModePositionEnum startAssistModePosition) {
      return Optional.ofNullable(startAssistModePosition).orElse(StartAssistModePositionEnum.UNRECOGNIZED);
   }

   public StartAssistModePositionEnum getStartAssistModeConfiguration() {
      return this.getStartAssistModeConfiguration(this.bus.read(DriveUnit.INSTANCE.getDataPoints().getStartAssistModeConfiguration()));
   }

   public ErrorResult getObcCheckError() {
      return this.bus.read(LastCheckForUpdatesError.INSTANCE);
   }
}
