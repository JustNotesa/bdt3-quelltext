package com.bosch.ebike.diagnostic.bdp.domain.service.assistmode;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdUpdateReleaseSetBes3;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.IdentifiableUtils;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.IbdVersionInfoBes3;
import com.bosch.ebike.diagnostic.base.domain.framework.util.Intersector;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;
import javax.inject.Inject;
import org.springframework.util.CollectionUtils;

public class AssistModeTransfer {
   public static final int MAXIMUM_NUMBER_OF_ASSIST_MODES_ON_BIKE = 16;
   private final AssistModeService assistModeService;

   @Inject
   public AssistModeTransfer(AssistModeService assistModeService) {
      this.assistModeService = assistModeService;
   }

   public boolean isTransferPossible(IbdUpdateReleaseSetBes3 releaseSet, Collection<AssistMode> toBeChangedAssistModes) {
      Collection<IbdVersionInfoBes3> transferAssistModes = this.getAssistModesToTransfer(releaseSet, toBeChangedAssistModes);
      return !transferAssistModes.isEmpty();
   }

   public Collection<IbdVersionInfoBes3> getAssistModesToTransfer(IbdUpdateReleaseSetBes3 releaseSet, Collection<AssistMode> toBeChangedAssistModes) {
      if (releaseSet == null) {
         return Set.of();
      }

      Collection<String> requiredIds = this.assistModeService.getRequiredAssistModeIds();
      Collection<AssistMode> installable = this.assistModeService.getInstallableAssistModes(releaseSet.getDuAssistModes());
      Collection<AssistMode> removable = this.assistModeService.getRemovableAssistModes();
      if (!CollectionUtils.isEmpty(requiredIds)
         && !CollectionUtils.isEmpty(toBeChangedAssistModes)
         && (!CollectionUtils.isEmpty(installable) || !CollectionUtils.isEmpty(removable))
         && requiredIds.size() + removable.size() <= 16) {
         Intersector<AssistMode, AssistMode> assistModeIntersector = IdentifiableUtils.identifiableIntersector();
         Collection<String> toBeTransferredFromRemovable = assistModeIntersector.removeAll(removable.stream(), toBeChangedAssistModes.stream())
            .map(AssistMode::getId)
            .collect(Collectors.toSet());
         Collection<String> toBeTransferredFromInstallable = assistModeIntersector.retainAll(installable.stream(), toBeChangedAssistModes.stream())
            .map(AssistMode::getId)
            .collect(Collectors.toSet());
         if (requiredIds.size() + toBeTransferredFromRemovable.size() + toBeTransferredFromInstallable.size() <= 16) {
            Collection<IbdVersionInfoBes3> obcAvailableAssistModeVersions = releaseSet.getDuAssistModes();
            Collection<String> toBeTransferredIds = new HashSet<>(requiredIds);
            toBeTransferredIds.addAll(toBeTransferredFromRemovable);
            toBeTransferredIds.addAll(toBeTransferredFromInstallable);
            return IdentifiableUtils.<IbdVersionInfoBes3>idIntersector()
               .retainAll(obcAvailableAssistModeVersions.stream(), toBeTransferredIds.stream())
               .collect(Collectors.toSet());
         }
      }

      return Collections.emptySet();
   }
}
