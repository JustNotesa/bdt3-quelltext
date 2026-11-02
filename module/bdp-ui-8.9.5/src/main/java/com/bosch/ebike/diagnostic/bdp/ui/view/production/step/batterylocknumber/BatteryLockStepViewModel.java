package com.bosch.ebike.diagnostic.bdp.ui.view.production.step.batterylocknumber;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.ProductionViewTexts;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.InputValidationResult;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.ProductionStepOwner;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.ProductionStepProperty;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.ProductionStepViewModel;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.ArrayList;
import java.util.List;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import org.apache.commons.lang3.StringUtils;

public class BatteryLockStepViewModel extends ProductionStepViewModel {
   @Inject
   private Bus bus;
   private final StringProperty batteryLockInputTextProperty = new SimpleStringProperty();

   @Inject
   protected BatteryLockStepViewModel(@Assisted ProductionViewTexts translation, @Assisted ProductionStepOwner owner) {
      super(
         new ProductionStepProperty(
            owner, ProductionStepProperty.ProductionStep.BATTERY_LOCK_KEY, translation.batteryLockKeyNumberLabel(), translation.batteryLockKeyNumberHint()
         ),
         owner
      );
   }

   @Override
   public void reset(boolean forceReset) {
      this.batteryLockInputTextProperty.set("");
   }

   @Override
   public List<String> getInputs() {
      ArrayList<String> result = new ArrayList<>();
      result.add(this.batteryLockInputTextProperty.get());
      return result;
   }

   @Override
   public InputValidationResult onAnyInputChanged(List<String> allInputs, ProductionStepProperty.ProductionStep focussedProductionStep) {
      String batteryLockKey = this.batteryLockInputTextProperty.get();
      boolean keyExists = StringUtils.isNotEmpty(batteryLockKey);
      ProductionStepProperty keyProperty = this.getStepProperty();
      keyProperty.setInputExists(keyExists);
      keyProperty.setInputInvalid(this.evaluateBatteryLockKeyInvalidity(batteryLockKey));
      keyProperty.setInputNotUnique(keyExists && containsAtLeastTwice(allInputs, batteryLockKey));
      keyProperty.updateStepState(focussedProductionStep);
      return new InputValidationResult();
   }

   boolean evaluateBatteryLockKeyInvalidity(String batteryLockKey) {
      return batteryLockKey == null
         || !this.bus.getConstraints(DriveUnit.INSTANCE.getDataPoints().getBatteryKeyLockNumber()).validate(batteryLockKey)
         || !containsOnlyValidCharacters(batteryLockKey);
   }

   public StringProperty batteryLockInputTextProperty() {
      return this.batteryLockInputTextProperty;
   }

   public interface Factory {
      BatteryLockStepViewModel get(ProductionViewTexts translation, ProductionStepOwner owner);
   }
}
