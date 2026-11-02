package com.bosch.ebike.diagnostic.bdp.ui.view.production.step.notes;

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

public class NotesStepViewModel extends ProductionStepViewModel {
   @Inject
   private Bus bus;
   private final StringProperty notesInputTextProperty = new SimpleStringProperty();

   @Inject
   protected NotesStepViewModel(@Assisted ProductionViewTexts translation, @Assisted ProductionStepOwner owner) {
      super(new ProductionStepProperty(owner, ProductionStepProperty.ProductionStep.NOTES, translation.notesLabel(), translation.notesHint()), owner);
   }

   @Override
   public void reset(boolean forceReset) {
      this.notesInputTextProperty.set("");
   }

   @Override
   public List<String> getInputs() {
      ArrayList<String> result = new ArrayList<>();
      result.add(this.notesInputTextProperty.get());
      return result;
   }

   @Override
   public InputValidationResult onAnyInputChanged(List<String> allInputs, ProductionStepProperty.ProductionStep focussedProductionStep) {
      String notes = this.notesInputTextProperty.get();
      ProductionStepProperty notesProperty = this.getStepProperty();
      boolean noteExists = StringUtils.isNotEmpty(notes);
      notesProperty.setInputExists(noteExists);
      notesProperty.setInputInvalid(this.evaluateNotesInvalidity(notes));
      notesProperty.setInputNotUnique(noteExists && containsAtLeastTwice(allInputs, notes));
      notesProperty.updateStepState(focussedProductionStep);
      return new InputValidationResult();
   }

   boolean evaluateNotesInvalidity(String notes) {
      return notes == null
         || !this.bus.getConstraints(DriveUnit.INSTANCE.getDataPoints().getOemFreeTextField()).validate(notes)
         || !containsOnlyValidCharacters(notes);
   }

   public StringProperty notesInputTextProperty() {
      return this.notesInputTextProperty;
   }

   public interface Factory {
      NotesStepViewModel get(ProductionViewTexts translation, ProductionStepOwner owner);
   }
}
