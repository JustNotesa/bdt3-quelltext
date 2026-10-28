package com.bosch.ebike.diagnostic.bdp.ui.common.view;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.CurrentRole;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.IsLoggedIn;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import com.google.inject.Inject;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.beans.property.SimpleObjectProperty;

public abstract class BdModuleModel extends BdModel {
   @Inject
   private UiParticipantMixin uiParticipantMixin;
   private final ObjectProperty<RoleType> currentRoleProperty = new SimpleObjectProperty<>(RoleType.UNKNOWN);
   private final ObjectProperty<Boolean> isLoggedInProperty = new SimpleObjectProperty<>(null);

   @Override
   public void startSubscriptions() {
      super.startSubscriptions();
      this.getParticipant().subscribeToDataPointAndReadFromUi(CurrentRole.INSTANCE, this.currentRoleProperty::set);
      this.getParticipant().subscribeToDataPointAndReadFromUi(IsLoggedIn.INSTANCE, this.isLoggedInProperty::set);
   }

   @Override
   public void stopSubscriptions() {
      super.stopSubscriptions();
      this.isLoggedInProperty.set(null);
      this.getParticipant().getAllOpenSubscriptions().forEach(this.getParticipant()::unsubscribeAll);
   }

   protected UiParticipantMixin getParticipant() {
      return this.uiParticipantMixin;
   }

   protected Bus getBus() {
      return this.uiParticipantMixin.getBus();
   }

   public RoleType getCurrentRole() {
      return this.currentRoleProperty.get();
   }

   public ReadOnlyObjectProperty<RoleType> currentRoleProperty() {
      return this.currentRoleProperty;
   }

   public Boolean isLoggedIn() {
      return this.isLoggedInProperty.get();
   }

   public ReadOnlyObjectProperty<Boolean> isLoggedInProperty() {
      return this.isLoggedInProperty;
   }
}
