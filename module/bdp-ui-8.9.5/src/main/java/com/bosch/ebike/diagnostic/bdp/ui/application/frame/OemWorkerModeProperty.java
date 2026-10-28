package com.bosch.ebike.diagnostic.bdp.ui.application.frame;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.CurrentRole;
import com.bosch.ebike.diagnostic.common.bus.ParticipantMixin;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import javafx.beans.property.SimpleBooleanProperty;
import javax.inject.Inject;
import javax.inject.Singleton;

@Singleton
public class OemWorkerModeProperty extends SimpleBooleanProperty {
   protected final ParticipantMixin mixin;

   @Inject
   public OemWorkerModeProperty(ParticipantMixin mixin) {
      this.mixin = mixin;
   }

   @Inject
   public void init() {
      this.mixin.subscribeToDataPoint(CurrentRole.INSTANCE, this::onCurrentRole);
   }

   private void onCurrentRole(RoleType role) {
      this.set(role == RoleType.OEM_WORKER);
   }
}
