package com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.functionreset.base;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.control.checkbox.BdCheckboxProperty;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.progresscircle.BdProgressCircle.State;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.BikeFlashService;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.BikeFlashErrors.LowBbp1Charge;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.BikeFlashErrors.LowBbp2Charge;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.BikeFlashErrors.LowBrcCharge;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FunctionResetViewModelBase implements BdViewModel {
   private static final Logger LOGGER = LoggerFactory.getLogger(FunctionResetViewModelBase.class);
   private static final String STATUS_ICON_SUCCESS_FILLED = BdIcon.ALERT_SUCCESS_FILLED.getStyleClass();
   private static final String STATUS_ICON_ERROR_FILLED = BdIcon.ALERT_ERROR_FILLED.getStyleClass();
   private static final String STATUS_ICON_WARNING = BdIcon.ALERT_WARNING_FILLED.getStyleClass();
   protected final FunctionResetTexts functionResetTexts;
   protected final FunctionResetSharedTexts bikeTransferViewTexts;
   private final StringProperty statusIcon = new SimpleStringProperty();
   private final StringProperty statusText = new SimpleStringProperty();
   private final BooleanProperty statusIconTextVisible = new SimpleBooleanProperty(false);
   private final BooleanProperty startButtonVisible = new SimpleBooleanProperty(true);
   private final BooleanProperty closeButtonVisible = new SimpleBooleanProperty(false);
   private final BooleanProperty progressbarVisible = new SimpleBooleanProperty(false);
   private final BooleanProperty cancelIconVisible = new SimpleBooleanProperty(true);
   private final BooleanProperty retryButtonsVisible = new SimpleBooleanProperty(false);
   private final BooleanProperty resetTitleScreen = new SimpleBooleanProperty(true);
   private final BooleanProperty flashInProgress = new SimpleBooleanProperty(false);
   private final ObjectProperty<State> stateProperty = new SimpleObjectProperty<>();
   private final IntegerProperty progressProperty = new SimpleIntegerProperty(0);
   private final ObjectProperty<Runnable> onCloseHandlerProperty = new SimpleObjectProperty<>();
   protected BdPropertiesFactory propertiesFactory;
   protected final Bus bus;
   protected final BikeFlashService bikeFlashService;
   protected final BdCheckboxProperty confirmationCheckboxProperty = new BdCheckboxProperty();
   protected final BdButtonProperty startButtonProperty = new BdButtonProperty();
   protected UIExecutor uiExecutor;

   public FunctionResetViewModelBase(Bus bus, BdPropertiesFactory factory, UIExecutor uiExecutor, BikeFlashService bikeFlashService) {
      this.bus = bus;
      this.bikeFlashService = bikeFlashService;
      this.uiExecutor = uiExecutor;
      this.functionResetTexts = factory.createTextProperties(FunctionResetTexts.class);
      this.bikeTransferViewTexts = factory.createTextProperties(FunctionResetSharedTexts.class);
      this.stateProperty.addListener((obj, old, state) -> this.handleStateChange());
      this.progressProperty.addListener((obj, old, progress) -> this.handleProgressChange());
      this.stateProperty.set(State.PASSIVE);
      uiExecutor.execute(() -> this.progressProperty.set(0));
   }

   @Override
   public void init() {
      this.confirmationCheckboxProperty.setMaxLines(0);
      this.startButtonProperty.visibleProperty().bind(this.startButtonVisible);
      this.startButtonProperty.managedProperty().bind(this.startButtonVisible);
   }

   protected void initOnErrorListener(SubscribableProgress progress, String errorMessage) {
      progress.subscribeAndReadAborted(e -> {
         if (e != null) {
            EitherUtils.log(LOGGER, e, errorMessage);
            if (e == LowBrcCharge.INSTANCE) {
               this.setState(State.LOW_BRC_CHARGE);
            } else if (e != LowBbp1Charge.INSTANCE && e != LowBbp2Charge.INSTANCE) {
               this.setState(State.ERRONEOUS);
            } else {
               this.setState(State.LOW_BBP_CHARGE);
            }

            this.bikeFlashService.clearProgress().handleLeft(EitherUtils.log(LOGGER, "Error clearing progress"));
         }
      });
   }

   protected void initOnSuccessListener(SubscribableProgress progress) {
      progress.subscribeAndReadCompleted(completed -> {
         if (Boolean.TRUE.equals(completed)) {
            this.setProgress(100);
            this.setState(State.COMPLETE);
            this.bikeFlashService.clearProgress().handleLeft(EitherUtils.log(LOGGER, "Error clearing progress"));
         }
      });
   }

   private void handleStateChange() {
      switch ((State)this.stateProperty.get()) {
         case PASSIVE:
            this.passiveState();
            break;
         case ACTIVE:
            this.activeState();
            break;
         case LOW_BBP_CHARGE:
            this.errorState();
            this.statusText.bind(this.bikeTransferViewTexts.lowBatteryCharge());
            break;
         case LOW_BRC_CHARGE:
            this.errorState();
            this.statusText.bind(this.bikeTransferViewTexts.lowBrcCharge());
            break;
         case ERRONEOUS:
            this.errorState();
            this.bindErrorText();
            break;
         case COMPLETE:
            this.completeState();
            break;
         case WARNING:
         default:
            LOGGER.warn("Not expected progress state: {}", this.stateProperty.get());
      }
   }

   protected void bindErrorText() {
      this.statusText.bind(this.functionResetTexts.txtTransferFailed());
   }

   private void completeState() {
      this.statusIconTextVisible.setValue(true);
      this.cancelIconVisible.setValue(true);
      this.retryButtonsVisible.setValue(false);
      this.statusIcon.set(STATUS_ICON_SUCCESS_FILLED);
      if (this.statusText.isBound()) {
         this.statusText.unbind();
      }

      this.statusText.bind(this.functionResetTexts.txtTransferSuccessful());
      this.startButtonVisible.setValue(false);
      this.closeButtonVisible.setValue(true);
      this.progressbarVisible.set(true);
      this.resetTitleScreen.set(false);
      this.flashInProgress.set(false);
   }

   private void errorState() {
      this.statusIconTextVisible.setValue(true);
      this.cancelIconVisible.setValue(true);
      this.retryButtonsVisible.setValue(true);
      this.statusIcon.set(STATUS_ICON_ERROR_FILLED);
      if (this.statusText.isBound()) {
         this.statusText.unbind();
      }

      this.startButtonVisible.setValue(false);
      this.closeButtonVisible.setValue(false);
      this.progressbarVisible.set(true);
      this.resetTitleScreen.set(false);
      this.flashInProgress.set(false);
   }

   private void activeState() {
      this.statusIconTextVisible.setValue(true);
      this.cancelIconVisible.setValue(false);
      this.retryButtonsVisible.setValue(false);
      this.statusIcon.set(STATUS_ICON_WARNING);
      if (this.statusText.isBound()) {
         this.statusText.unbind();
      }

      this.statusText.bind(this.functionResetTexts.txtDoNotDisconnectBike());
      this.startButtonVisible.setValue(false);
      this.closeButtonVisible.setValue(false);
      this.progressbarVisible.set(true);
      this.resetTitleScreen.set(false);
      this.flashInProgress.set(true);
   }

   private void passiveState() {
      this.statusIconTextVisible.setValue(false);
      this.cancelIconVisible.setValue(true);
      this.startButtonVisible.setValue(true);
      this.closeButtonVisible.setValue(false);
      this.retryButtonsVisible.setValue(false);
      this.progressbarVisible.set(false);
      this.resetTitleScreen.set(true);
      this.flashInProgress.set(false);
   }

   private void handleProgressChange() {
      int progress = this.progressProperty.get();
      if (0 == progress) {
         this.stateProperty.set(State.PASSIVE);
      } else if (100 == progress) {
         this.stateProperty.set(State.COMPLETE);
      } else {
         this.stateProperty.set(State.ACTIVE);
      }
   }

   public ObjectProperty<State> stateProperty() {
      return this.stateProperty;
   }

   public IntegerProperty progressProperty() {
      return this.progressProperty;
   }

   public ObjectProperty<Runnable> onCloseHandlerProperty() {
      return this.onCloseHandlerProperty;
   }

   protected void setProgress(int progress) {
      this.uiExecutor.execute(() -> this.progressProperty.set(progress));
   }

   protected void setState(State state) {
      this.uiExecutor.execute(() -> this.stateProperty.set(state));
   }

   public FunctionResetTexts getFunctionResetTexts() {
      return this.functionResetTexts;
   }

   public StringProperty statusIconProperty() {
      return this.statusIcon;
   }

   public StringProperty statusTextProperty() {
      return this.statusText;
   }

   public BooleanProperty statusIconTextVisibleProperty() {
      return this.statusIconTextVisible;
   }

   public BooleanProperty closeButtonVisibleProperty() {
      return this.closeButtonVisible;
   }

   public BooleanProperty progressbarVisibleProperty() {
      return this.progressbarVisible;
   }

   public BooleanProperty cancelIconVisibleProperty() {
      return this.cancelIconVisible;
   }

   public BooleanProperty resetTitleScreenProperty() {
      return this.resetTitleScreen;
   }

   public BooleanProperty getRetryButtonsVisible() {
      return this.retryButtonsVisible;
   }

   public BdButtonProperty startButtonProperty() {
      return this.startButtonProperty;
   }

   public BdCheckboxProperty confirmationCheckboxProperty() {
      return this.confirmationCheckboxProperty;
   }

   public UIExecutor getUiExecutor() {
      return this.uiExecutor;
   }

   public void setUiExecutor(UIExecutor uiExecutor) {
      this.uiExecutor = uiExecutor;
   }

   public boolean isFlashInProgress() {
      return this.flashInProgress.get();
   }

   public BooleanProperty flashInProgressProperty() {
      return this.flashInProgress;
   }
}
