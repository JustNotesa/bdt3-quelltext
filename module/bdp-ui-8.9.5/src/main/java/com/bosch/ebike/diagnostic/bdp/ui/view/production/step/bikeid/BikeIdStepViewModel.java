package com.bosch.ebike.diagnostic.bdp.ui.view.production.step.bikeid;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.BikeIdValidator;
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

public class BikeIdStepViewModel extends ProductionStepViewModel {
   @Inject
   private Bus bus;
   private final StringProperty bikeIdInputTextProperty = new SimpleStringProperty();

   @Inject
   protected BikeIdStepViewModel(@Assisted ProductionViewTexts translation, @Assisted ProductionStepOwner owner) {
      super(new ProductionStepProperty(owner, ProductionStepProperty.ProductionStep.BIKE_ID, translation.bikeIdLabel(), translation.bikeIdHint()), owner);
   }

   @Override
   public List<String> getInputs() {
      ArrayList<String> result = new ArrayList<>();
      result.add(this.bikeIdInputTextProperty.get());
      return result;
   }

   @Override
   public InputValidationResult onAnyInputChanged(List<String> allInputs, ProductionStepProperty.ProductionStep focussedProductionStep) {
      String bikeId = this.bikeIdInputTextProperty.get();
      ProductionStepProperty bikeIdProperty = this.getStepProperty();
      boolean bikeIdExists = StringUtils.isNotEmpty(bikeId);
      bikeIdProperty.setInputExists(bikeIdExists);
      bikeIdProperty.setInputInvalid(this.evaluateBikeIdInvalidity(bikeId));
      bikeIdProperty.setInputNotUnique(bikeIdExists && containsAtLeastTwice(allInputs, bikeId));
      bikeIdProperty.updateStepState(focussedProductionStep);
      return new InputValidationResult();
   }

   boolean evaluateBikeIdInvalidity(String bikeId) {
      return bikeId == null
         || !this.bus.getConstraints(DriveUnit.INSTANCE.getDataPoints().getOemBikeId()).validate(bikeId)
         || !containsOnlyValidCharacters(bikeId)
         || !BikeIdValidator.validateBikeId(bikeId);
   }

   @Override
   public void reset(boolean forceReset) {
      this.bikeIdInputTextProperty.set("");
   }

   public StringProperty bikeIdInputTextProperty() {
      return this.bikeIdInputTextProperty;
   }

   public interface Factory {
      BikeIdStepViewModel get(ProductionViewTexts translation, ProductionStepOwner owner);
   }
}
