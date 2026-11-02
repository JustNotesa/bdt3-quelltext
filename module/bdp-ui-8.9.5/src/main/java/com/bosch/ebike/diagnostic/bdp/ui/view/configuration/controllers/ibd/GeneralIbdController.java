package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.ibd;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.base.ui.util.BindingUtils;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.spinner.BdSpinnerValueFactory;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.KmhMphUnitSystemWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.MilliMeterInchUnitSystemWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.ibd.common.CommonTileViewModel;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.bus.Constraint;
import com.bosch.ebike.diagnostic.common.bus.Constraint.Length;
import com.google.common.base.Strings;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.binding.BooleanExpression;
import javafx.beans.property.StringProperty;
import javafx.scene.control.SpinnerValueFactory;

public class GeneralIbdController extends WorkshopConfigurationController {
   @Inject
   protected Bus bus;
   @Inject
   protected MilliMeterInchUnitSystemWrapper milliMeterInchUnitSystem;
   @Inject
   protected KmhMphUnitSystemWrapper kmhMphUnitSystem;
   private final CommonTileViewModel viewModel;
   @Inject
   private SharedProperties sharedProperties;
   @Inject
   private LanguageWrapper languageWrapper;

   @Inject
   public GeneralIbdController(@Assisted CommonTileViewModel viewModel) {
      this.viewModel = viewModel;
   }

   @Override
   protected List<WorkshopConfigurationController> getChildren() {
      return List.of();
   }

   @Override
   public void initBindings() {
      super.initBindings();
      this.bindBatteryKeyLockNumber();
      this.bindWalkAssistanceAllowed();
      this.bindWalkAssistanceEnabled();
      this.bindWalkAssistanceSpeed();
      this.bindUserWheelSizeAdjustment();
      this.bindIsValid();
   }

   private void bindIsValid() {
      Constraint<String> constraint = this.bus.getConstraints(DriveUnit.INSTANCE.getDataPoints().getBatteryKeyLockNumber());
      int maxLength;
      if (constraint instanceof Length) {
         maxLength = ((Length)constraint).getUpperLimitInclusive();
      } else {
         maxLength = 30;
      }

      StringProperty batteryLockNumber = this.getWrapper().batteryKeyLockNumberProperty();
      BooleanBinding batteryLockNumberIsNotTooLong = Bindings.createBooleanBinding(
         () -> this.bus.getConstraints(DriveUnit.INSTANCE.getDataPoints().getBatteryKeyLockNumber()).validate(Strings.nullToEmpty(batteryLockNumber.get())),
         batteryLockNumber
      );
      BooleanBinding batteryLockNumberOnlyOneByteUTF8Chars = Bindings.createBooleanBinding(
         () -> batteryLockNumber != null && batteryLockNumber.get() != null
            ? batteryLockNumber.get().length() == batteryLockNumber.get().getBytes(StandardCharsets.UTF_8).length
            : true,
         batteryLockNumber
      );
      BooleanExpression batteryLockNumberValid = this.addInvalidInputListener(
         this.getModel().getBatteryLockKeyNumber(),
         Map.of(
            batteryLockNumberIsNotTooLong,
            BindingUtils.format(this.getModel().getTextProperties().mustBeShorterThanOrEqual(), maxLength),
            batteryLockNumberOnlyOneByteUTF8Chars,
            this.getModel().getTextProperties().batteryKeyNumberAllowedChars()
         )
      );
      this.selfIsValid
         .bind(
            BindingUtils.createAndBinding(
               List.of(
                  batteryLockNumberValid,
                  this.updateWalkAssistValidation(),
                  this.updateWheelSizeCircumferenceValidation(),
                  this.getModel().correctedWheelSizeValueModificatorProperty().validValueProperty()
               )
            )
         );
   }

   private BooleanExpression updateWheelSizeCircumferenceValidation() {
      return this.addInvalidInputListener(
         this.getModel().correctedWheelSizeValueModificatorProperty(),
         Map.of(
            this.getModel().correctedWheelSizeValueModificatorProperty().validValueProperty(),
            BindingUtils.format(
               this.getModel().getTextProperties().wheelSizeCirSmallerAndGreaterThan(),
               this.milliMeterInchUnitSystem
                  .getMillimeterDoubleBinding(
                     this.getModel().correctedWheelSizeValueModificatorProperty().getSpinnerValueFactory().minProperty(), RoundingMode.UP
                  ),
               this.milliMeterInchUnitSystem
                  .getMillimeterDoubleBinding(
                     this.getModel().correctedWheelSizeValueModificatorProperty().getSpinnerValueFactory().maxProperty(), RoundingMode.DOWN
                  )
            )
         )
      );
   }

   private BooleanExpression updateWalkAssistValidation() {
      return this.addInvalidInputListener(
         this.getModel().walkAssistSpeedProperty(),
         BindingUtils.createWhenThenBinding(
            this.getModel().walkAssistSwitchProperty().selectedProperty(),
            BindingUtils.createAndBinding(List.of(this.getModel().walkAssistSpeedProperty().validValueProperty()))
         ),
         BindingUtils.format(
            this.getModel().getTextProperties().walkAssistSmallerAndGreaterThan(),
            this.kmhMphUnitSystem.getFormattedDoubleBinding(this.getModel().walkAssistSpeedProperty().getSpinnerValueFactory().minProperty(), RoundingMode.UP),
            this.kmhMphUnitSystem
               .getFormattedDoubleBinding(this.getModel().walkAssistSpeedProperty().getSpinnerValueFactory().maxProperty(), RoundingMode.DOWN)
         )
      );
   }

   private void bindBatteryKeyLockNumber() {
      this.viewModel.getBatteryLockKeyNumber().textProperty().bindBidirectional(this.getWrapper().batteryKeyLockNumberProperty());
   }

   private void bindWalkAssistanceAllowed() {
      this.viewModel
         .walkAssistSwitchProperty()
         .getDeactivationImpl()
         .deactivationTextProperty()
         .bind(
            Bindings.createStringBinding(
               () -> Boolean.TRUE.equals(this.getWrapper().getWalkAssistanceAllowed())
                  ? null
                  : this.sharedProperties.getTextProperty().lockedByManufacturerTooltip().get(),
               this.getWrapper().walkAssistanceAllowedProperty(),
               this.languageWrapper.selectedLanguageProperty()
            )
         );
   }

   private void bindWalkAssistanceEnabled() {
      this.viewModel.walkAssistSwitchProperty().selectedProperty().bindBidirectional(this.getWrapper().walkAssistanceEnabledProperty());
   }

   private void bindWalkAssistanceSpeed() {
      this.viewModel.walkAssistSpeedProperty().valueProperty().bindBidirectional(this.getWrapper().walkAssistanceSpeedProperty());
      ListenerHandle.<Double>createReadableFor(this.getWrapper().walkAssistanceMaxSpeedProperty(), max -> {
         SpinnerValueFactory<Double> valueFactory = this.viewModel.walkAssistSpeedProperty().spinnerValueFactoryProperty().get();
         if (max != null && valueFactory instanceof BdSpinnerValueFactory) {
            ((BdSpinnerValueFactory)valueFactory).setMax(max);
            this.updateWalkAssistValidation();
         }
      }).readAndSubscribe();
   }

   private void bindUserWheelSizeAdjustment() {
      this.viewModel.correctedWheelSizeValueModificatorProperty().valueProperty().bindBidirectional(this.getWrapper().curAdjustedWheelCircumferenceProperty());
      ListenerHandle.<Double>createReadableFor(this.getWrapper().minAdjustedWheelCircumferenceProperty(), min -> {
         SpinnerValueFactory<Double> valueFactory = this.viewModel.correctedWheelSizeValueModificatorProperty().spinnerValueFactoryProperty().get();
         if (min != null && valueFactory instanceof BdSpinnerValueFactory) {
            ((BdSpinnerValueFactory)valueFactory).setMin(min);
         }
      }).readAndSubscribe();
      ListenerHandle.<Double>createReadableFor(this.getWrapper().maxAdjustedWheelCircumferenceProperty(), max -> {
         SpinnerValueFactory<Double> valueFactory = this.viewModel.correctedWheelSizeValueModificatorProperty().spinnerValueFactoryProperty().get();
         if (max != null && valueFactory instanceof BdSpinnerValueFactory) {
            ((BdSpinnerValueFactory)valueFactory).setMax(max);
         }
      }).readAndSubscribe();
   }

   public CommonTileViewModel getModel() {
      return this.viewModel;
   }

   public interface Factory {
      GeneralIbdController get(CommonTileViewModel viewModel);
   }
}
