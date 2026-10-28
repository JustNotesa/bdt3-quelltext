package com.bosch.ebike.diagnostic.bdp.ui.view.toolupdatemanager.menu;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.BdpUpdateState;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.BdpVersion.LatestBdpVersionInfo;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ToolUpdate.DataPoints.AvailableUpdateInfo;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ToolUpdate.DataPoints.UpdateManagerState;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.event.UserActionEvent;
import com.bosch.ebike.diagnostic.bdp.ui.common.event.UserActionEventPublisher;
import com.bosch.ebike.diagnostic.bdp.ui.common.event.type.MenuItem;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.common.bus.ParticipantMixin;
import java.util.function.Supplier;
import javafx.beans.binding.Bindings;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javax.inject.Inject;
import javax.inject.Singleton;

@Singleton
public class ToolUpdateManagerMetaNavigationButtonViewModel implements BdViewModel {
   @Inject
   private UIExecutor uiExecutor;
   @Inject
   private UserActionEventPublisher publisher;
   @Inject
   protected ParticipantMixin participantMixin;
   private final ObjectProperty<BdpUpdateState> state = new SimpleObjectProperty<>();
   private final ObjectProperty<LatestBdpVersionInfo> updateInfo = new SimpleObjectProperty<>();
   private final BooleanProperty updateAvailableIconVisible = new SimpleBooleanProperty();
   private final BooleanProperty downloadingIconVisible = new SimpleBooleanProperty();
   private final BooleanProperty downloadFinishedIconVisible = new SimpleBooleanProperty();
   private final BooleanProperty isAnyIconVisible = new SimpleBooleanProperty();
   protected Supplier<BdPopupControl<Void>> toolUpdateManagerPopupSupplier;

   @Override
   public void init() {
      this.participantMixin.subscribeToDataPointAndRead(UpdateManagerState.INSTANCE, this::onStateChange);
      this.participantMixin.subscribeToDataPointAndRead(AvailableUpdateInfo.INSTANCE, this::onUpdateInfoChange);
      this.publisher.registerForUserActionEvents(this::onUserAction);
      this.updateAvailableIconVisible
         .bind(
            this.state
               .isEqualTo(BdpUpdateState.UPDATES_DOWNLOADING)
               .or(this.state.isEqualTo(BdpUpdateState.UPDATE_DOWNLOAD_FINISHED))
               .not()
               .and(this.updateInfo.isNotNull())
         );
      this.downloadingIconVisible.bind(this.state.isEqualTo(BdpUpdateState.UPDATES_DOWNLOADING));
      this.downloadFinishedIconVisible.bind(this.state.isEqualTo(BdpUpdateState.UPDATE_DOWNLOAD_FINISHED));
      this.isAnyIconVisible.bind(Bindings.or(this.updateAvailableIconVisible, Bindings.or(this.downloadingIconVisible, this.downloadFinishedIconVisible)));
   }

   public ReadOnlyBooleanProperty getUpdateAvailableIconVisible() {
      return this.updateAvailableIconVisible;
   }

   public ReadOnlyBooleanProperty getDownloadingIconVisible() {
      return this.downloadingIconVisible;
   }

   public ReadOnlyBooleanProperty getDownloadFinishedIconVisible() {
      return this.downloadFinishedIconVisible;
   }

   public ReadOnlyBooleanProperty isAnyIconVisible() {
      return this.isAnyIconVisible;
   }

   private void onStateChange(BdpUpdateState state) {
      this.uiExecutor.execute(() -> this.state.set(state));
   }

   private void onUpdateInfoChange(LatestBdpVersionInfo info) {
      this.uiExecutor.execute(() -> this.updateInfo.set(info));
   }

   private void onUserAction(UserActionEvent event) {
      if (event.getClickedMenuButton() == MenuItem.TOOL_UPDATE) {
         this.getToolUpdateManagerPopup().show();
      }
   }

   public void setToolUpdateManagerPopupSupplier(Supplier<BdPopupControl<Void>> toolUpdateManagerPopupSupplier) {
      this.toolUpdateManagerPopupSupplier = toolUpdateManagerPopupSupplier;
   }

   private BdPopupControl<Void> getToolUpdateManagerPopup() {
      return this.toolUpdateManagerPopupSupplier.get();
   }
}
