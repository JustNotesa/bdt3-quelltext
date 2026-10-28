package com.bosch.ebike.diagnostic.bdp.ui.view.toolupdatemanager;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.BdpUpdateState;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.BdpVersion.LatestBdpVersionInfo;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ToolUpdate.DataPoints.AvailableUpdateInfo;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ToolUpdate.DataPoints.UpdateManagerState;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ToolUpdate.Events.DownloadComplete;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.CurrentRole;
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.service.ApplicationService;
import com.bosch.ebike.diagnostic.common.bus.AdHocAddressBook;
import com.bosch.ebike.diagnostic.common.bus.legacy.LegacyParticipant;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import com.bosch.ebike.diagnostic.feature.permissions.api.PermissionsService;
import com.bosch.ebike.diagnostic.feature.permissions.api.data.Permission;
import java.net.URI;
import java.util.List;
import java.util.function.Consumer;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Unit;

@Singleton
public class ToolUpdateManagerStarter extends LegacyParticipant {
   public static final String BTN_TOOL_UPDATE = "btnToolUpdate";
   @Inject
   private BdPopupProvider popupProvider;
   @Inject
   protected UIExecutor uiExecutor;
   @Inject
   protected ApplicationService application;
   @Inject
   private PermissionsService permissionsService;
   @Inject
   private ToolUpdateButtonProvider updateButtonProvider;
   protected final BooleanProperty isIbdLoggedInProperty = new SimpleBooleanProperty();
   protected volatile BdPopupControl<Void> toolUpdateManagerPopup;

   @Inject
   private ToolUpdateManagerStarter() {
      super(new AdHocAddressBook(URI.create("/ToolUpdateManagerStarter/")), List.of());
   }

   @Override
   protected void doInit() {
      this.subscribe(DownloadComplete.INSTANCE, (Consumer<Unit>) u -> this.onDownloadComplete());
      this.subscribeToDataPointAndRead(AvailableUpdateInfo.INSTANCE, this::onInfoChanged);
      this.subscribeToDataPointAndRead(UpdateManagerState.INSTANCE, this::updateStateChanged);
      this.afterInitialization(this.application, this::onStart);
      this.subscribeToDataPointAndRead(CurrentRole.INSTANCE, (Consumer<RoleType>) it -> this.isIbdLoggedInProperty.set(RoleType.IBD.equals(it)));
   }

   @Override
   public void shutdown() {
   }

   private void onStart() {
      this.uiExecutor.execute(() -> this.updateButtonProvider.createUpdateButton(this::getToolUpdateManagerPopup));
   }

   private void onDownloadComplete() {
      this.requestUpdateManagerPopup();
   }

   private synchronized BdPopupControl<Void> getToolUpdateManagerPopup() {
      if (this.toolUpdateManagerPopup == null) {
         this.toolUpdateManagerPopup = this.popupProvider.getToolUpdateManagerPopup(onClose -> {
            synchronized (this) {
               this.toolUpdateManagerPopup = null;
            }
         });
      }

      return this.toolUpdateManagerPopup;
   }

   private void onInfoChanged(LatestBdpVersionInfo info) {
      if (info != null) {
         this.requestUpdateManagerPopup();
      }
   }

   private void updateStateChanged(BdpUpdateState bdpUpdateState) {
      if (BdpUpdateState.UPDATE_DOWNLOAD_ERROR.equals(bdpUpdateState)) {
         this.requestUpdateManagerPopup();
      }
   }

   private void requestUpdateManagerPopup() {
      if (this.permissionsService.hasPermissionNow(Permission.GENERAL_BDP_UPDATE)) {
         this.getToolUpdateManagerPopup().show();
      }
   }
}
