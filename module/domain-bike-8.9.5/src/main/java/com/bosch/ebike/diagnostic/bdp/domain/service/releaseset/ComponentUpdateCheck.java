package com.bosch.ebike.diagnostic.bdp.domain.service.releaseset;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdUpdateReleaseSetBes3;
import java.util.List;

public class ComponentUpdateCheck {
   private final ComponentUpdateCheckStatus status;
   private final List<IbdUpdateReleaseSetBes3> availableReleaseSets;

   public ComponentUpdateCheck(ComponentUpdateCheckStatus status, List<IbdUpdateReleaseSetBes3> availableReleaseSets) {
      this.status = status;
      this.availableReleaseSets = availableReleaseSets;
   }

   public ComponentUpdateCheckStatus getStatus() {
      return this.status;
   }

   public List<IbdUpdateReleaseSetBes3> getAvailableReleseSets() {
      return this.availableReleaseSets;
   }
}
