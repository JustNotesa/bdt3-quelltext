package com.bosch.ebike.diagnostic.bdp.ui.view.bikeconfiguration.popups.biketransfer;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.remotebike.RemoteBikeConfiguration.Errors.HsmDongleBlocked;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Bike;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.Configuration;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.BikeConfigurationData;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.progressbar.BdProgressBarProperty;
import com.bosch.ebike.diagnostic.base.ui.control.progressbar.BdProgressBarBase.State;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.property.BdLabelProperty;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiThreadDispatcher;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.DataComparer;
import com.bosch.ebike.diagnostic.bdp.ui.data.errordialog.ErrorDialogType;
import com.bosch.ebike.diagnostic.bdp.ui.view.biketransfer.data.BikeTransferDetails;
import com.bosch.ebike.diagnostic.bdp.ui.view.checkupdate.request.CheckUpdateRequestTexts;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import com.google.inject.Inject;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BikeConfigurationTransferViewModel implements BdViewModel {
   private static final Logger LOGGER = LoggerFactory.getLogger(BikeConfigurationTransferViewModel.class);
   protected BikeTransferTexts properties;
   private final ObjectProperty<State> stateProperty = new SimpleObjectProperty<>();
   private final StringBinding internalReferenceLabelContent;
   protected final CheckUpdateRequestTexts updateRequestTexts;
   protected final ObjectProperty<BdIcon> statusIcon = new SimpleObjectProperty<>();
   protected final StringProperty statusText = new SimpleStringProperty();
   protected final BooleanProperty statusIconVisible = new SimpleBooleanProperty(true);
   protected final BooleanProperty statusTextVisible = new SimpleBooleanProperty(true);
   protected final BooleanProperty startButtonVisible = new SimpleBooleanProperty(true);
   protected final BooleanProperty closeButtonVisible = new SimpleBooleanProperty(false);
   protected final BooleanProperty progressbarVisible = new SimpleBooleanProperty(false);
   protected final BooleanProperty cancelButtonVisible = new SimpleBooleanProperty(true);
   protected final BooleanProperty bikeIconVisible = new SimpleBooleanProperty(true);
   private final ObjectProperty<ObservableList<DataComparer.BdDetailChanged<?>>> configurationDetailsDataListProperty = new SimpleObjectProperty<>();
   private final ObjectProperty<BikeConfigurationData> configuration = new SimpleObjectProperty<>();
   private final BdLabelProperty internalReferenceLabel = new BdLabelProperty();
   private final StringProperty internalReference = new SimpleStringProperty(null);
   private final ObjectProperty<Runnable> onCloseHandlerProperty = new SimpleObjectProperty<>();
   private final ObjectProperty<Runnable> onCancelHandlerProperty = new SimpleObjectProperty<>();
   protected final BooleanProperty obcUploadMode = new SimpleBooleanProperty(false);
   protected final ObservableList<BikeTransferDetails> transferDetails = FXCollections.observableArrayList();
   protected final ObjectProperty<Configuration> selectedConfigurationProperty = new SimpleObjectProperty<>();
   private final BdProgressBarProperty progressBarProperty = new BdProgressBarProperty();
   UiThreadDispatcher<Double> progressBarProgressUpdater;
   UiThreadDispatcher<State> progressBarStateUpdater;
   @Inject
   protected UiThreadDispatcher<State> stateSetter;
   @Inject
   private UIExecutor uiExecutor;
   @Inject
   protected UiParticipantMixin participantMixin;
   @Inject
   private BdPopupProvider popupProvider;

   @Inject
   public BikeConfigurationTransferViewModel(BdPropertiesFactory factory) {
      this.properties = factory.createTextProperties(BikeTransferTexts.class);
      this.updateRequestTexts = factory.createTextProperties(CheckUpdateRequestTexts.class);
      this.getConfigurationDetailsDataListProperty().setValue(FXCollections.emptyObservableList());
      this.stateProperty.addListener((obj, old, state) -> this.handleStateChange());
      this.internalReferenceLabelContent = Bindings.when(this.internalReference.isEmpty())
         .then(Bindings.createStringBinding(() -> ""))
         .otherwise(Bindings.concat(this.updateRequestTexts.internalReference(), " ", this.internalReference));
   }

   @Override
   public void init() {
      this.stateSetter.setCallback(this.stateProperty::set);
      this.progressBarProgressUpdater = new UiThreadDispatcher<>(
         this.uiExecutor, percent -> this.progressBarProperty.percentProperty().set((int)(percent * 100.0))
      );
      this.progressBarStateUpdater = new UiThreadDispatcher<>(this.uiExecutor, this.progressBarProperty.stateProperty()::set);
      this.stateSetter.callOnThread(State.PASSIVE);
      this.internalReferenceLabel.textProperty().bind(this.internalReferenceLabelContent);
   }

   @Override
   public void load() {
      if (Boolean.FALSE.equals(this.obcUploadMode().get())) {
         this.participantMixin.subscribeToDataPointAndReadFromUi(RemoteControl.INSTANCE.getDataPoints().getConnectedState(), this::handleBikeConnectedState);
      }
   }

   void handleBikeConnectedState(EConnectedState connectedState) {
      this.cancelButtonVisible.setValue(true);
      if (connectedState != EConnectedState.APPLICATION) {
         switch ((State)this.stateProperty.get()) {
            case PASSIVE:
               this.startButtonVisible.setValue(false);
               this.closeButtonVisible.setValue(true);
               LOGGER.debug("Bike was removed causing the passive production transfer to close");
               break;
            case ACTIVE:
               this.statusIcon.set(BdIcon.ALERT_ERROR_FILLED);
               this.statusText.bind(this.properties.transferFailed());
               this.startButtonVisible.setValue(false);
               this.closeButtonVisible.setValue(true);
               LOGGER.debug("Bike was removed causing the active production transfer to abort in erroneous state");
               this.stateSetter.callOnThread(State.ERROR);
               break;
            case SUCCESS:
               this.statusIcon.set(BdIcon.ALERT_SUCCESS_FILLED);
               this.statusText.bind(this.properties.transferSuccessful());
               this.startButtonVisible.setValue(false);
               this.closeButtonVisible.setValue(true);
               Runnable onCloseHandler = this.onCloseHandlerProperty().get();
               if (null != onCloseHandler) {
                  LOGGER.debug("Produced bike was removed, trying to close production transfer");
                  onCloseHandler.run();
               }
               break;
            case WARNING:
               this.statusIcon.set(BdIcon.ALERT_WARNING_FILLED);
               break;
            default:
               LOGGER.error("BikeConfigurationTransferViewModel ist in unexpected state");
         }
      }
   }

   void handleStateChange() {
      switch ((State)this.stateProperty.get()) {
         case PASSIVE:
            this.cancelButtonVisible.setValue(true);
            this.progressBarStateUpdater.callOnThread(State.PASSIVE);
            this.statusIcon.set(BdIcon.ALERT_WARNING_FILLED);
            this.bindStatusText(this.properties.doNotDisconnectBike());
            this.statusIconVisible.set(Boolean.FALSE.equals(this.obcUploadMode.get()));
            this.statusTextVisible.set(Boolean.FALSE.equals(this.obcUploadMode.get()));
            this.startButtonVisible.setValue(true);
            this.closeButtonVisible.setValue(false);
            this.progressbarVisible.set(false);
            this.bikeIconVisible.set(true);
            break;
         case ACTIVE:
            this.cancelButtonVisible.setValue(false);
            this.progressBarStateUpdater.callOnThread(State.ACTIVE);
            this.statusIcon.set(BdIcon.ALERT_WARNING_FILLED);
            this.bindStatusText(this.properties.doNotDisconnectBike());
            this.statusIconVisible.set(Boolean.FALSE.equals(this.obcUploadMode.get()));
            this.statusTextVisible.set(true);
            this.startButtonVisible.setValue(false);
            this.closeButtonVisible.setValue(false);
            this.progressbarVisible.set(true);
            this.bikeIconVisible.set(false);
            break;
         case SUCCESS:
            this.cancelButtonVisible.setValue(false);
            this.progressBarStateUpdater.callOnThread(State.SUCCESS);
            this.statusIcon.set(BdIcon.ALERT_SUCCESS_FILLED);
            this.bindStatusText(this.properties.transferSuccessful());
            this.statusIconVisible.set(true);
            this.statusTextVisible.set(true);
            this.startButtonVisible.setValue(false);
            this.closeButtonVisible.setValue(true);
            this.progressbarVisible.set(true);
            this.bikeIconVisible.set(false);
            break;
         case WARNING:
         default:
            LOGGER.error("Unsupported state {} in BikeConfigurationTransferViewModel.handleStateChange!", this.stateProperty.get());
            break;
         case ERROR:
            this.cancelButtonVisible.setValue(false);
            this.progressBarStateUpdater.callOnThread(State.ERROR);
            this.statusIcon.set(BdIcon.ALERT_ERROR_FILLED);
            this.bindStatusText(this.properties.transferFailed());
            this.statusIconVisible.set(true);
            this.statusTextVisible.set(true);
            this.startButtonVisible.setValue(false);
            this.closeButtonVisible.setValue(true);
            this.progressbarVisible.set(true);
            this.bikeIconVisible.set(false);
      }
   }

   protected void acceptProgressOrError(Either<ErrorResult, SubscribableProgress> result) {
      this.acceptProgress(result.orElseGet(SubscribableProgress::failed));
   }

   void acceptProgress(SubscribableProgress p) {
      this.stateSetter.callOnThread(State.ACTIVE);
      p.subscribeAndReadAborted(e -> {
         if (e != null) {
            EitherUtils.log(LOGGER, e);
            this.stateSetter.callOnThread(State.ERROR);
            if (e instanceof HsmDongleBlocked) {
               this.popupProvider.getErrorDialog(new ErrorDialogType.BlockedHsmDongle()).show();
            }
         }
      });
      p.subscribeAndReadProgress(d -> this.progressBarProgressUpdater.callOnThread(d));
      p.subscribeAndReadCompleted(c -> {
         if (Boolean.TRUE.equals(c)) {
            this.progressBarProgressUpdater.callOnThread(1.0);
            this.stateSetter.callOnThread(State.SUCCESS);
         }
      });
   }

   private void bindStatusText(ObservableValue<? extends String> observable) {
      if (this.statusText.isBound()) {
         this.statusText.unbind();
      }

      this.statusText.bind(observable);
   }

   public ObjectProperty<Runnable> onCloseHandlerProperty() {
      return this.onCloseHandlerProperty;
   }

   public ObjectProperty<Runnable> onCancelHandlerProperty() {
      return this.onCancelHandlerProperty;
   }

   public ObjectProperty<ObservableList<DataComparer.BdDetailChanged<?>>> getConfigurationDetailsDataListProperty() {
      return this.configurationDetailsDataListProperty;
   }

   public void setBdDetailsChangedList(ObservableList<DataComparer.BdDetailChanged<?>> configurationDetailsDataList) {
      this.configurationDetailsDataListProperty.setValue(configurationDetailsDataList);
   }

   public ObservableList<BikeTransferDetails> transferDetails() {
      return this.transferDetails;
   }

   public ObjectProperty<Configuration> selectedConfigurationProperty() {
      return this.selectedConfigurationProperty;
   }

   public BooleanProperty startButtonVisibleProperty() {
      return this.startButtonVisible;
   }

   public BikeTransferTexts getProperties() {
      return this.properties;
   }

   public void setProperties(BikeTransferTexts properties) {
      this.properties = properties;
   }

   public ObjectProperty<BdIcon> statusIconProperty() {
      return this.statusIcon;
   }

   public StringProperty statusTextProperty() {
      return this.statusText;
   }

   public BooleanProperty statusIconVisibleProperty() {
      return this.statusIconVisible;
   }

   public BooleanProperty statusTextVisibleProperty() {
      return this.statusTextVisible;
   }

   public BooleanProperty obcUploadMode() {
      return this.obcUploadMode;
   }

   public BooleanProperty closeButtonVisibleProperty() {
      return this.closeButtonVisible;
   }

   public BooleanProperty progressbarVisibleProperty() {
      return this.progressbarVisible;
   }

   public BooleanProperty cancelButtonVisibleProperty() {
      return this.cancelButtonVisible;
   }

   public BooleanProperty bikeIconVisibleProperty() {
      return this.bikeIconVisible;
   }

   public BikeConfigurationData getConfiguration() {
      return this.configuration.get();
   }

   public ObjectProperty<BikeConfigurationData> configurationProperty() {
      return this.configuration;
   }

   public void setConfiguration(BikeConfigurationData configuration) {
      this.configuration.set(configuration);
   }

   public void startTransfer() {
      this.getBus().rpcAsync(Bike.INSTANCE.getMethods().getConfigureBike(), this.configuration.get(), this::acceptProgressOrError);
   }

   @NotNull
   private Bus getBus() {
      return this.participantMixin.getBus();
   }

   protected BdProgressBarProperty progressBarProperty() {
      return this.progressBarProperty;
   }

   protected IntegerProperty percentProperty() {
      return this.progressBarProperty.percentProperty();
   }

   void setState(State state) {
      this.stateSetter.callOnThread(state);
   }

   public BdLabelProperty internalReferenceLabelProperty() {
      return this.internalReferenceLabel;
   }

   public String getInternalReference() {
      return this.internalReference.get();
   }

   public StringProperty internalReferenceProperty() {
      return this.internalReference;
   }

   public void setInternalReference(String internalReference) {
      this.internalReference.set(internalReference);
   }

   public ObjectProperty<State> stateProperty() {
      return this.stateProperty;
   }
}
