package com.bosch.ebike.diagnostic.bdp.ui.view.idconflict;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.control.progressbar.BdProgressBarBase;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookEntry;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookAddress.Methods.DiscardUnsavedEntries;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookAddress.Methods.UnsavedEntries;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiThreadDispatcher;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties;
import com.bosch.ebike.diagnostic.bdp.ui.view.idconflict.downloadbikeconfiguration.DownloadBikeConfigurationViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.idconflict.resolveidconflict.ResolveIdConflictViewModel;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import de.saxsys.mvvmfx.utils.commands.Action;
import de.saxsys.mvvmfx.utils.commands.DelegateCommand;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.function.Consumer;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.event.ActionEvent;
import javax.inject.Inject;

public class ResolveIdConflictPopupViewModel implements BdViewModel {
   private final BdButtonProperty closeButtonProperty = new BdButtonProperty();
   private final ObjectProperty<ComponentWithIdConflict> componentDetailsBrc = new SimpleObjectProperty<>();
   private final ObjectProperty<ResolveIdConflictPopupViewModel.State> state = new SimpleObjectProperty<>(ResolveIdConflictPopupViewModel.State.IDLE);
   private final UiThreadDispatcher<ResolveIdConflictPopupViewModel.State> stateUpdater;
   private final DownloadBikeConfigurationViewModel downloadBikeConfigurationViewModel;
   private final ResolveIdConflictViewModel resolveConflictViewModel;
   private final ResolveIdConflictModel resolveIdConflictModel;
   private final ResolveIdConflictText textProperties;
   private final List<ServiceBookEntry> unsavedServiceBookEntries;
   private final BooleanProperty unsavedServiceBookEntriesWillBeDeleted = new SimpleBooleanProperty(false);
   private final Bus bus;
   private final SharedProperties sharedProperties;

   @Inject
   public ResolveIdConflictPopupViewModel(
      BdPropertiesFactory propertiesFactory,
      DownloadBikeConfigurationViewModel downloadBikeConfigurationViewModel,
      ResolveIdConflictViewModel resolveConflictViewModel,
      ResolveIdConflictModel resolveIdConflictModel,
      SharedProperties sharedProperties,
      Bus bus,
      UIExecutor uiExecutor
   ) {
      this.textProperties = propertiesFactory.createTextProperties(ResolveIdConflictText.class);
      this.downloadBikeConfigurationViewModel = downloadBikeConfigurationViewModel;
      this.resolveConflictViewModel = resolveConflictViewModel;
      this.resolveIdConflictModel = resolveIdConflictModel;
      this.stateUpdater = new UiThreadDispatcher<>(uiExecutor, this.state::set);
      this.sharedProperties = sharedProperties;
      this.bus = bus;
      this.unsavedServiceBookEntries = new ArrayList<>();
   }

   @Override
   public void init() {
      this.closeButtonProperty.visibleProperty().bind(this.stateProperty().isNotEqualTo(ResolveIdConflictPopupViewModel.State.FLASH_CONTAINER_TO_BIKE_ACTIVE));
      this.resolveConflictViewModel.setCloseAction(new DelegateCommand(() -> new Action() {
         @Override
         protected void action() {
            ResolveIdConflictPopupViewModel.this.closeButtonProperty.fireEvent(new ActionEvent());
         }
      }));
      this.updateComponentDetails();
      this.createServiceBookBindings();
      UUID bikeId = this.bus.read(RemoteControl.INSTANCE.getDataPoints().getBikeId());
      if (bikeId != null) {
         this.unsavedServiceBookEntries.addAll(this.bus.rpcSync(UnsavedEntries.INSTANCE, bikeId).orElse(List.of()));
         this.unsavedServiceBookEntriesWillBeDeleted.set(!this.unsavedServiceBookEntries.isEmpty());
      }

      this.state.addListener((observable, oldValue, newValue) -> {
         if (newValue == ResolveIdConflictPopupViewModel.State.CONTAINER_DOWNLOAD_FROM_OBC_DONE) {
            this.resolveIdConflictModel.updateSystemIdInCloud();
            this.stateUpdater.callOnThread(ResolveIdConflictPopupViewModel.State.FLASH_CONTAINER_TO_BIKE_ACTIVE);
            this.resolveConflictViewModel.flashContainerToBike();
         }
      });
      this.downloadBikeConfigurationViewModel.setTransferAction(() -> {
         this.stateUpdater.callOnThread(ResolveIdConflictPopupViewModel.State.CONTAINER_DOWNLOAD_FROM_OBC_ACTIVE);
         this.resolveConflictViewModel.progressBarProperty().stateProperty().set(BdProgressBarBase.State.ACTIVE);
         this.resolveConflictViewModel.downloadContainerFromObc(this.createReportStateConsumer());
         this.bus.rpcSync(DiscardUnsavedEntries.INSTANCE, this.unsavedServiceBookEntries);
      });
      this.resolveConflictViewModel.stateProperty().addListener((observable, oldValue, newValue) -> {
         if (newValue == BdProgressBarBase.State.ERROR) {
            this.stateUpdater.callOnThread(ResolveIdConflictPopupViewModel.State.FLASH_CONTAINER_TO_BIKE_FAILED);
         } else if (newValue == BdProgressBarBase.State.SUCCESS) {
            this.stateUpdater.callOnThread(ResolveIdConflictPopupViewModel.State.FLASH_CONTAINER_TO_BIKE_DONE);
         }
      });
   }

   private void createServiceBookBindings() {
      this.downloadBikeConfigurationViewModel.serviceBookWillBeDeactivated().bind(this.resolveIdConflictModel.getServiceBookWillBeDeactivated());
      this.downloadBikeConfigurationViewModel.serviceBookWillBeTransferred().bind(this.resolveIdConflictModel.getServiceBookWillBeTransferred());
      this.resolveConflictViewModel.serviceBookWillBeDeactivated().bind(this.resolveIdConflictModel.getServiceBookWillBeDeactivated());
      this.resolveConflictViewModel.serviceBookWillBeTransferred().bind(this.resolveIdConflictModel.getServiceBookWillBeTransferred());
   }

   void updateComponentDetails() {
      UUID bikeIdBdu = this.bus.read(DriveUnit.INSTANCE.getDataPoints().getBikeId());
      UUID bikeIdBrc = this.bus.read(RemoteControl.INSTANCE.getDataPoints().getBikeId());
      TYPE_VARIANT typeVariantBrc = this.bus.read(RemoteControl.INSTANCE.getDataPoints().getTypeVariant());
      this.componentDetailsBrc
         .set(
            new ComponentWithIdConflict(
               this.sharedProperties.typeVariantToIcon(typeVariantBrc), this.sharedProperties.typeToProperty(typeVariantBrc).get(), bikeIdBrc, bikeIdBdu
            )
         );
   }

   @Override
   public void load() {
      BdViewModel.super.load();
      this.resolveIdConflictModel.updateServiceBookProperties();
   }

   private Consumer<ResolveIdConflictPopupViewModel.State> createReportStateConsumer() {
      return this.stateUpdater::callOnThread;
   }

   public ResolveIdConflictText getTextProperties() {
      return this.textProperties;
   }

   public DownloadBikeConfigurationViewModel getDownloadBikeConfigurationViewModel() {
      return this.downloadBikeConfigurationViewModel;
   }

   public ResolveIdConflictViewModel getResolveConflictViewModel() {
      return this.resolveConflictViewModel;
   }

   public ObjectProperty<ResolveIdConflictPopupViewModel.State> stateProperty() {
      return this.state;
   }

   public ReadOnlyBooleanProperty unsavedServiceBookEntriesWillBeDeleted() {
      return this.unsavedServiceBookEntriesWillBeDeleted;
   }

   public BdButtonProperty closeButtonProperty() {
      return this.closeButtonProperty;
   }

   public ReadOnlyObjectProperty<ComponentWithIdConflict> componentDetailsBrc() {
      return this.componentDetailsBrc;
   }

   public enum State {
      IDLE,
      CONTAINER_DOWNLOAD_FROM_OBC_ACTIVE,
      CONTAINER_DOWNLOAD_FROM_OBC_DONE,
      CONTAINER_DOWNLOAD_FROM_OBC_FAILED,
      FLASH_CONTAINER_TO_BIKE_ACTIVE,
      FLASH_CONTAINER_TO_BIKE_DONE,
      FLASH_CONTAINER_TO_BIKE_FAILED;
   }
}
