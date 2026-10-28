package com.bosch.ebike.diagnostic.bdp.ui.view.toolupdatemanager.callout;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.BdpVersion.LatestBdpVersionInfo;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ToolUpdate.DataPoints.AvailableUpdateInfo;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.CurrentRole;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutProperty;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiThreadDispatcher;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import com.google.inject.Inject;
import javafx.beans.binding.StringBinding;

public class UpdateAvailableCalloutBehaviour {
   @InjectTexts
   protected UpdateAvailableCalloutTexts updateAvailableCalloutTexts;
   @Inject
   protected Bus bus;
   protected final UiThreadDispatcher<Boolean> calloutShower;
   private final BdCalloutProperty calloutProperty = new BdCalloutProperty();

   @Inject
   protected UpdateAvailableCalloutBehaviour(UiThreadDispatcher<Boolean> calloutShower) {
      this.calloutProperty.managedProperty().bind(this.calloutProperty.visibleProperty());
      this.calloutProperty.visibleProperty().set(false);
      this.calloutShower = calloutShower;
      calloutShower.setCallback(this.calloutProperty.visibleProperty()::setValue);
   }

   public void setLocation(UpdateAvailableCalloutBehaviour.Location location) {
      this.calloutProperty.labelTextProperty().bind(this.getText(location));
   }

   public void checkUpdateAvailable() {
      RoleType currentRole = this.bus.read(CurrentRole.INSTANCE);
      LatestBdpVersionInfo info = this.bus.read(AvailableUpdateInfo.INSTANCE);
      boolean hidden = currentRole != RoleType.IBD;
      this.calloutShower.callOnThread(!hidden && info != null);
   }

   private StringBinding getText(UpdateAvailableCalloutBehaviour.Location location) {
      switch (location) {
         case START_CENTER:
            return this.updateAvailableCalloutTexts.startCenterText();
         case IBD_FIRMWARE_UPDATE:
            return this.updateAvailableCalloutTexts.ibdFirmwareUpdateText();
         default:
            return null;
      }
   }

   public BdCalloutProperty getCalloutProperty() {
      return this.calloutProperty;
   }

   public enum Location {
      START_CENTER,
      IBD_FIRMWARE_UPDATE;
   }
}
