package com.bosch.ebike.diagnostic.bdp.ui.view.production.step.abs;

import com.bosch.ebike.bes3.messagebus.TestResultEnumType.TestResultEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.AntiLockBrakeSystem;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.EnumProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.popup.productionwsstestpopup.ProductionWssTestPopupTexts;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.details.helper.ProductionConfigurationHelper;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.ProductionViewTexts;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.InputValidationResult;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.ProductionStepOwner;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.ProductionStepProperty;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.ProductionStepViewModel;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;

public class AbsStepViewModel extends ProductionStepViewModel {
   @Inject
   private Bus bus;
   @Inject
   private UiParticipantMixin participantMixin;
   @Inject
   private BdPropertiesFactory propertiesFactory;
   @Inject
   private BdPopupProvider popupProvider;
   @Inject
   private Settings settings;
   @Inject
   private ProductionConfigurationHelper productionConfigurationHelper;
   private ProductionWssTestPopupTexts wssSensorTexts;
   private StringBinding frontWssResultText;
   private StringBinding rearWssResultText;
   private final ObjectProperty<TestResultEnum> frontWssTestResult = new SimpleObjectProperty<>(TestResultEnum.PENDING);
   private final ObjectProperty<TestResultEnum> rearWssTestResult = new SimpleObjectProperty<>(TestResultEnum.PENDING);
   private final BooleanProperty availableByConfiguration = new SimpleBooleanProperty();
   protected final BooleanProperty absAvailable = new SimpleBooleanProperty();
   private final BooleanProperty frontWssTestActive = new SimpleBooleanProperty(true);
   private final BooleanProperty rearWssTestActive = new SimpleBooleanProperty(true);
   private BdPopupControl<Boolean> wssTestPopup;
   private final Consumer<Boolean> setFrontWssTestActive = it -> {
      this.frontWssTestActive.set(it);
      this.reset(true);
   };
   private final Consumer<Boolean> setRearWssTestActive = it -> {
      this.rearWssTestActive.set(it);
      this.reset(true);
   };

   @Inject
   protected AbsStepViewModel(@Assisted ProductionViewTexts translation, @Assisted ProductionStepOwner owner) {
      super(new ProductionStepProperty(owner, ProductionStepProperty.ProductionStep.ABS, null, translation.absHint()), owner);
   }

   @Override
   public void init() {
      super.init();
      this.wssSensorTexts = this.propertiesFactory.createTextProperties(ProductionWssTestPopupTexts.class);
      AbsStepViewModel.TranslationTestResultEnum testResultEnumTexts = this.propertiesFactory.create(AbsStepViewModel.TranslationTestResultEnum.class);
      this.frontWssResultText = Bindings.createStringBinding(() -> testResultEnumTexts.translate(this.frontWssTestResult.get()).get(), this.frontWssTestResult);
      this.rearWssResultText = Bindings.createStringBinding(() -> testResultEnumTexts.translate(this.rearWssTestResult.get()).get(), this.rearWssTestResult);
      this.availableByConfiguration.addListener((observable, oldValue, newValue) -> this.reset(true));
      this.absAvailable.addListener((observable, oldValue, newValue) -> this.reset(true));
      this.reset(true);
   }

   @Override
   public void load() {
      super.load();
      this.registerListeners();
      this.settings.readAndSubscribe(Setting.AbsWssTestInProductionFront, this.setFrontWssTestActive);
      this.settings.readAndSubscribe(Setting.AbsWssTestInProductionRear, this.setRearWssTestActive);
   }

   @Override
   public void unload() {
      super.unload();
      this.unregisterListeners();
      this.settings.unsubscribe(Setting.AbsWssTestInProductionFront, this.setFrontWssTestActive);
      this.settings.unsubscribe(Setting.AbsWssTestInProductionRear, this.setRearWssTestActive);
   }

   @Override
   public void reset(boolean forceReset) {
      this.closeTestPopup();
      boolean enabledBySettings = this.settings.get(Setting.AbsWssTestInProductionFront) || this.settings.get(Setting.AbsWssTestInProductionRear);
      boolean enabledByConfiguration = this.availableByConfiguration.get();
      boolean enabledByBike = this.absAvailable.get();
      this.getStepProperty().setInputExists(false);
      if (!enabledBySettings || !enabledByConfiguration || !enabledByBike) {
         this.updateState(ProductionStepProperty.ProductionStepState.INVISIBLE);
      } else if (forceReset) {
         this.resetTestState();
      }
   }

   @Override
   public List<String> getInputs() {
      return new ArrayList<>();
   }

   @Override
   public InputValidationResult onAnyInputChanged(List<String> allInputs, ProductionStepProperty.ProductionStep focussedProductionStep) {
      return new InputValidationResult();
   }

   public StringBinding frontWheelLabelProperty() {
      return this.wssSensorTexts.textFrontWheel();
   }

   public StringBinding frontWssTestResultProperty() {
      return this.frontWssResultText;
   }

   public StringBinding rearWheelLabelProperty() {
      return this.wssSensorTexts.textRearWheel();
   }

   public StringBinding rearWssTestResultProperty() {
      return this.rearWssResultText;
   }

   public BooleanProperty availableByConfigurationProperty() {
      return this.availableByConfiguration;
   }

   public BooleanProperty frontWssTestActiveProperty() {
      return this.frontWssTestActive;
   }

   public BooleanProperty rearWssTestActiveProperty() {
      return this.rearWssTestActive;
   }

   private void registerListeners() {
      this.participantMixin.subscribeToDataPointAndReadFromUi(AntiLockBrakeSystem.INSTANCE.getDataPoints().getConnectedState(), connectedState -> {
         boolean absInApplication = connectedState == EConnectedState.APPLICATION;
         this.reset(true);
         this.absAvailable.set(absInApplication);
      });
   }

   private void unregisterListeners() {
      this.participantMixin.getAllOpenSubscriptions().forEach(this.participantMixin::unsubscribeAll);
   }

   public void startTestIfConditionsMatch() {
      boolean enabledByBike = Boolean.TRUE.equals(this.bus.read(RemoteControl.INSTANCE.getDataPoints().getAntiLockBrakeSystemAvailable()));
      boolean enabledByState = this.getStepProperty().getState() != ProductionStepProperty.ProductionStepState.INVISIBLE;
      if (enabledByBike && enabledByState) {
         this.resetTestState();
         this.getStepProperty().setState(ProductionStepProperty.ProductionStepState.FOCUSED);
         this.showTestPopup();
      }
   }

   private void resetTestState() {
      this.frontWssTestResult.set(TestResultEnum.PENDING);
      this.rearWssTestResult.set(TestResultEnum.PENDING);
      this.updateState(ProductionStepProperty.ProductionStepState.IDLE_MANDATORY);
   }

   private void showTestPopup() {
      if (this.wssTestPopup == null) {
         this.wssTestPopup = this.popupProvider.getProductionWssTestPopup(success -> {
            if (success != null) {
               this.onTestFinished();
            }
         });
      }

      this.wssTestPopup.show();
   }

   private void closeTestPopup() {
      if (null != this.wssTestPopup) {
         this.wssTestPopup.close(null);
         this.wssTestPopup = null;
      }
   }

   private void onTestFinished() {
      if (Boolean.TRUE.equals(this.frontWssTestActive.get())) {
         this.frontWssTestResult.set(this.bus.read(AntiLockBrakeSystem.INSTANCE.getDataPoints().getFrontWheelSpeedSensorAssemblyTest()));
      } else {
         this.frontWssTestResult.set(TestResultEnum.PASSED);
      }

      if (Boolean.TRUE.equals(this.rearWssTestActive.get())) {
         this.rearWssTestResult.set(this.bus.read(AntiLockBrakeSystem.INSTANCE.getDataPoints().getRearWheelSpeedSensorAssemblyTest()));
      } else {
         this.rearWssTestResult.set(TestResultEnum.PASSED);
      }

      this.evaluateTestResult();
      this.getStepProperty().setInputExists(true);
      this.getOwner().stepDone(ProductionStepProperty.ProductionStep.ABS);
   }

   private void evaluateTestResult() {
      Boolean productionAllowedWithNegativeTest = this.settings.get(Setting.AbsWssTestInProductionAllowIfNegative);
      boolean testPassed = this.frontWssTestResult.get() == TestResultEnum.PASSED && this.rearWssTestResult.get() == TestResultEnum.PASSED;
      if (testPassed) {
         this.updateState(ProductionStepProperty.ProductionStepState.VALID);
      } else if (productionAllowedWithNegativeTest) {
         this.updateState(ProductionStepProperty.ProductionStepState.MANDATORY);
      } else {
         this.updateState(ProductionStepProperty.ProductionStepState.INVALID);
      }
   }

   private void updateState(ProductionStepProperty.ProductionStepState state) {
      // REKONSTRUIERT aus Bytecode: switch über ProductionStepState - INVISIBLE/VALID/MANDATORY
      // setzen inputInvalid=false, IDLE_MANDATORY/INVALID setzen inputInvalid=true,
      // IDLE/FOCUSED/null ändern nichts.
      this.getStepProperty().setState(state);
      if (state == null) {
         return;
      }

      switch (state) {
         case INVISIBLE:
         case VALID:
         case MANDATORY:
            this.getStepProperty().setInputInvalid(false);
            break;
         case IDLE_MANDATORY:
         case INVALID:
            this.getStepProperty().setInputInvalid(true);
            break;
         default:
            break;
      }
   }

   public interface Factory {
      AbsStepViewModel get(ProductionViewTexts translation, ProductionStepOwner owner);
   }

   @Bundle(tag = "enum", prefix = "Production")
   public interface TranslationTestResultEnum extends EnumProperties<TestResultEnum> {
   }
}
