package com.bosch.ebike.diagnostic.bdp.ui.bct.view.bctactionpopup;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutProperty;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutBase.CalloutType;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconViewProperty;
import com.bosch.ebike.diagnostic.base.ui.control.progressbar.BdProgressBarProperty;
import com.bosch.ebike.diagnostic.base.ui.control.progressbar.BdProgressBarBase.State;
import com.bosch.ebike.diagnostic.base.ui.i18n.UnitTranslations;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.property.BdLabelProperty;
import com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct.BctMeasurementModel;
import com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct.BctPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.BctOverviewTexts;
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties;
import com.bosch.ebike.diagnostic.bdp.ui.data.details.provider.UnitHint;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.common.util.MathUtilsKt;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctAction;
import com.bosch.ebike.diagnostic.domain.bct.api.status.BctOperationStatus;
import com.google.inject.Inject;
import java.math.RoundingMode;
import java.text.MessageFormat;
import java.util.EnumSet;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.beans.binding.StringExpression;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import kotlin.Pair;
import org.apache.commons.lang3.time.DurationFormatUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BctActionPopupViewModel implements BdViewModel {
   private static final Logger LOGGER = LoggerFactory.getLogger(BctActionPopupViewModel.class);
   static final EnumSet<BctOperationStatus> MEASUREMENT_STATES = EnumSet.of(
      BctOperationStatus.MEASUREMENT_RUNNING,
      BctOperationStatus.MEASUREMENT_INTERRUPTED,
      BctOperationStatus.MEASUREMENT_FINISHED,
      BctOperationStatus.MEASUREMENT_ERROR
   );
   static final EnumSet<BctOperationStatus> DISCHARGE_STATES = EnumSet.of(
      BctOperationStatus.DISCHARGE_RUNNING, BctOperationStatus.DISCHARGE_INTERRUPTED, BctOperationStatus.DISCHARGE_FINISHED, BctOperationStatus.DISCHARGE_ERROR
   );
   private final ObjectProperty<Runnable> onCompleteExitProperty = new SimpleObjectProperty<>();
   private final ObjectProperty<Runnable> onCancelExitProperty = new SimpleObjectProperty<>();
   private final BdButtonProperty closeButtonProperty = new BdButtonProperty();
   private final BdButtonProperty cancelButtonProperty = new BdButtonProperty();
   private final BdProgressBarProperty progressBarProperty = new BdProgressBarProperty();
   private final BdLabelProperty lblRemainingTimeProperty = new BdLabelProperty();
   private final ObservableList<BdCalloutProperty> bctActionCalloutProperties = FXCollections.observableArrayList();
   private final BdIconViewProperty titleIconProperty = new BdIconViewProperty();
   private final BdLabelProperty popupTitleProperty = new BdLabelProperty();
   private ListenerHandle stateUpdateListenerHandle;
   @Inject
   private SharedProperties sharedProperties;
   @Inject
   private BctActionPopupModel model;
   @Inject
   private BctMeasurementModel bctMeasurementModel;
   @InjectTexts
   private BctOverviewTexts bctOverviewTexts;
   @InjectTexts
   private UnitTranslations unitTranslations;
   @Inject
   private BctPopupProvider popupProvider;
   @Inject
   private Settings settings;
   private BdPopupControl<Boolean> bctStopActionPopup;

   @Override
   public void init() {
      this.initControlProperties();
   }

   @Override
   public void load() {
      this.model.startSubscriptions();
      this.bctMeasurementModel.startSubscriptions();
      this.progressBarProperty.percentProperty().bind(this.model.getRuntimePercentage());
      this.progressBarProperty().stateProperty().set(State.PASSIVE);
      this.stateUpdateListenerHandle = ListenerHandle.createReadableFor(this.model.getOperationState(), this::updateProgressState).readAndSubscribe();
      this.closeButtonProperty.managedProperty().bind(this.closeButtonProperty.visibleProperty());
      this.cancelButtonProperty.managedProperty().bind(this.cancelButtonProperty.visibleProperty());
      this.cancelButtonProperty.visibleProperty().bind(Bindings.not(this.closeButtonProperty.visibleProperty()));
   }

   private void updateProgressState(Pair<BctOperationStatus, Boolean> statusWithPrecheck) {
      if (statusWithPrecheck != null) {
         BctOperationStatus status = statusWithPrecheck.getFirst();
         LOGGER.debug("updateProgressState invoked with state {}", status);
         this.setTitleAndButtonTexts(status);
         this.closeButtonProperty.visibleProperty().set(true);
         this.lblRemainingTimeProperty.visibleProperty().set(false);
         this.bctActionCalloutProperties.clear();
         switch (status) {
            case MEASUREMENT_FINISHED:
               this.setProgressBarSuccess();
               this.lblRemainingTimeProperty.visibleProperty().set(true);
               this.lblRemainingTimeProperty.textProperty().bind(this.sharedProperties.getTextProperty().finished());
               this.bctActionCalloutProperties
                  .addAll(
                     this.getMeasurementFinishedHintCallout(),
                     this.createCalloutProperty(this.bctOverviewTexts.bctMeasurementFinishedWarn(), CalloutType.WARNING)
                  );
               this.hideBctStopActionPopup();
               break;
            case DISCHARGE_FINISHED:
               this.setProgressBarSuccess();
               this.hideBctStopActionPopup();
               this.bctActionCalloutProperties.addAll(this.getDischargeFinishedHintCallout());
               break;
            case MEASUREMENT_ERROR:
            case DISCHARGE_ERROR:
               this.progressBarProperty.stateProperty().set(State.ERROR);
               this.bctActionCalloutProperties.add(this.createCalloutProperty(this.bctOverviewTexts.bctMeasurementError(), CalloutType.ERROR));
               this.hideBctStopActionPopup();
               break;
            case MEASUREMENT_INTERRUPTED:
            case DISCHARGE_INTERRUPTED:
               this.hideBctStopActionPopup();
               break;
            case MEASUREMENT_RUNNING:
            case DISCHARGE_RUNNING:
               if (statusWithPrecheck.getSecond()) {
                  this.updateRemainingTimeBinding();
                  this.progressBarProperty.stateProperty().set(State.ACTIVE);
                  this.bctActionCalloutProperties
                     .addAll(
                        this.createCalloutProperty(this.bctOverviewTexts.bctMeasurementRunningHint(), CalloutType.INFO),
                        this.createCalloutProperty(this.bctOverviewTexts.bctMeasurementRunningPowerWarning(), CalloutType.WARNING),
                        this.createCalloutProperty(this.getMeasurementOrDischargeText(statusWithPrecheck), CalloutType.WARNING)
                     );
               } else {
                  this.progressBarProperty.stateProperty().set(State.PASSIVE);
               }

               this.closeButtonProperty.visibleProperty().set(false);
         }
      }
   }

   private StringBinding getMeasurementOrDischargeText(Pair<BctOperationStatus, Boolean> statusWithPrecheck) {
      return statusWithPrecheck.getFirst() == BctOperationStatus.MEASUREMENT_RUNNING
         ? this.bctOverviewTexts.bctMeasurementRunningBatteryWarning()
         : this.bctOverviewTexts.dischargeRunningBatteryWarning();
   }

   private BdCalloutProperty getMeasurementFinishedHintCallout() {
      return this.createCalloutProperty(this.getMeasurementFinishedHint(), CalloutType.INFO);
   }

   private BdCalloutProperty getDischargeFinishedHintCallout() {
      return this.createCalloutProperty(this.getDischargeFinishedHint(), CalloutType.INFO);
   }

   private void setTitleAndButtonTexts(BctOperationStatus status) {
      if (MEASUREMENT_STATES.contains(status)) {
         this.popupTitleProperty.textProperty().bind(this.bctOverviewTexts.bctMeasurementRunningTitle());
         this.titleIconProperty.iconProperty().set(BdIcon.BATTERY_ANALYSIS);
         this.cancelButtonProperty.labelTextProperty().bind(this.bctOverviewTexts.bctMeasurementCancelTest());
      }

      if (DISCHARGE_STATES.contains(status)) {
         this.popupTitleProperty.textProperty().bind(this.bctOverviewTexts.prepareWinterStorageTitle());
         this.titleIconProperty.iconProperty().set(BdIcon.BATTERY_ICE);
         this.cancelButtonProperty.labelTextProperty().bind(this.bctOverviewTexts.dischargeCancel());
      }
   }

   private void setProgressBarSuccess() {
      this.progressBarProperty.stateProperty().set(State.SUCCESS);
      this.progressBarProperty.percentProperty().unbind();
      this.progressBarProperty.percentProperty().set(100);
   }

   private BdCalloutProperty createCalloutProperty(StringBinding text, CalloutType calloutType) {
      BdCalloutProperty calloutProperty = new BdCalloutProperty();
      calloutProperty.labelTextProperty().bind(text);
      calloutProperty.typeProperty().set(calloutType);
      return calloutProperty;
   }

   private StringBinding getMeasurementFinishedHint() {
      return Bindings.createStringBinding(
         () -> MessageFormat.format(
            this.bctOverviewTexts.bctMeasurementFinishedHint().get(),
            this.bctMeasurementModel.getMeasuredCapacity().get() + UnitHint.WATT_HOURS.getUnitString(),
            new MessageFormat("{0,number,percent}", this.settings.get(Setting.Language).getLocale())
               .format(new Object[]{MathUtilsKt.decimalRound(this.bctMeasurementModel.getCalculatedPercentage().get(), RoundingMode.HALF_DOWN, 2)})
         ),
         this.bctMeasurementModel.getMeasuredCapacity(),
         this.bctMeasurementModel.getCalculatedPercentage()
      );
   }

   private StringBinding getDischargeFinishedHint() {
      return Bindings.createStringBinding(
         () -> new MessageFormat(this.bctOverviewTexts.bctDischargeFinishedHint().get(), this.settings.get(Setting.Language).getLocale())
            .format(new Object[]{this.model.getBbpDetails().get().getSoc()})
            .concat(this.unitTranslations.percent().get()),
         this.model.getBbpDetails()
      );
   }

   private void updateRemainingTimeBinding() {
      this.lblRemainingTimeProperty.visibleProperty().set(true);
      StringBinding formattedRemainingTime = Bindings.createStringBinding(
         () -> DurationFormatUtils.formatDuration(this.model.getRemainingRuntimeActivity().get() * 1000L, "HH:mm", true),
         this.model.getRemainingRuntimeActivity()
      );
      this.lblRemainingTimeProperty
         .textProperty()
         .bind(
            this.sharedProperties
               .getTextProperty()
               .remaining()
               .concat(": ")
               .concat(StringExpression.stringExpression(formattedRemainingTime))
               .concat(this.unitTranslations.hours())
         );
   }

   @Override
   public void unload() {
      this.model.stopSubscriptions();
      this.bctMeasurementModel.stopSubscriptions();
      this.stateUpdateListenerHandle.unsubscribe();
      this.hideBctStopActionPopup();
   }

   public void showBctStopActionPopup() {
      this.bctStopActionPopup = this.popupProvider.getBctStopActionPopup(stopBctAction -> {
         if (stopBctAction) {
            this.model.stopBctAction();
         }
      }, this.mapBctOperationStateToBctAction(this.model.getOperationState().getValue().getFirst()));
      this.bctStopActionPopup.show();
   }

   private BctAction mapBctOperationStateToBctAction(BctOperationStatus bctOperationStatus) {
      if (DISCHARGE_STATES.contains(bctOperationStatus)) {
         return BctAction.WINTER_STORAGE;
      }

      if (!MEASUREMENT_STATES.contains(bctOperationStatus)) {
         LOGGER.error("{} cannot be mapped to Measurement or Discharge, will use Measurement.", bctOperationStatus);
      }

      return BctAction.CAPACITY_TEST;
   }

   public void hideBctStopActionPopup() {
      if (this.bctStopActionPopup != null) {
         this.bctStopActionPopup.close(false);
      }
   }

   private void initControlProperties() {
      this.initCloseButtonProperty();
   }

   void initCloseButtonProperty() {
      this.closeButtonProperty.setOnAction(event -> this.runSafe(this.onCompleteExitProperty));
      this.cancelButtonProperty.setOnAction(event -> this.runSafe(this.onCancelExitProperty));
   }

   protected BdButtonProperty closeButtonProperty() {
      return this.closeButtonProperty;
   }

   protected BdButtonProperty cancelButtonProperty() {
      return this.cancelButtonProperty;
   }

   public BdLabelProperty getLblRemainingTimeProperty() {
      return this.lblRemainingTimeProperty;
   }

   public ObservableList<BdCalloutProperty> getBctActionCalloutProperties() {
      return this.bctActionCalloutProperties;
   }

   public ObjectProperty<Runnable> onCompleteExitProperty() {
      return this.onCompleteExitProperty;
   }

   public ObjectProperty<Runnable> onCancelExitProperty() {
      return this.onCancelExitProperty;
   }

   protected BdProgressBarProperty progressBarProperty() {
      return this.progressBarProperty;
   }

   void runSafe(ObjectProperty<Runnable> runnableProperty) {
      Runnable runnable = runnableProperty.get();
      if (runnable != null) {
         runnable.run();
      }
   }

   public BdIconViewProperty getTitleIconProperty() {
      return this.titleIconProperty;
   }

   public BdLabelProperty getPopupTitleProperty() {
      return this.popupTitleProperty;
   }
}
