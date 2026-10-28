package com.bosch.ebike.diagnostic.bdp.ui.view.production.step;

import javafx.beans.binding.StringBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;

public final class ProductionStepProperty {
   private final ProductionStepOwner owner;
   private final ProductionStepProperty.ProductionStep step;
   private final StringBinding name;
   private final StringBinding instruction;
   private int index;
   private final BooleanProperty optional = new SimpleBooleanProperty(false);
   private final BooleanProperty inputExists = new SimpleBooleanProperty(false);
   private final BooleanProperty inputInvalid = new SimpleBooleanProperty(false);
   private final BooleanProperty inputNotUnique = new SimpleBooleanProperty(false);
   private final ObjectProperty<ProductionStepProperty.ProductionStepState> state = new SimpleObjectProperty<>();

   public ProductionStepProperty(ProductionStepOwner owner, ProductionStepProperty.ProductionStep step, StringBinding name, StringBinding instruction) {
      this.owner = owner;
      this.step = step;
      this.name = name;
      this.instruction = instruction;
      this.index = step.getDefaultIndex();
   }

   public String getName() {
      return this.name.get();
   }

   public int getIndex() {
      return this.index;
   }

   public void setIndex(int index) {
      this.index = index;
   }

   public ProductionStepProperty.ProductionStep getStep() {
      return this.step;
   }

   public StringBinding nameProperty() {
      return this.name;
   }

   public String getInstruction() {
      return this.instruction.get();
   }

   public StringBinding instructionProperty() {
      return this.instruction;
   }

   public boolean getOptional() {
      return this.optional.get();
   }

   public BooleanProperty optionalProperty() {
      return this.optional;
   }

   public void setOptional(boolean optional) {
      this.optional.set(optional);
   }

   public boolean getInputExists() {
      return this.inputExists.get();
   }

   public BooleanProperty inputExistsProperty() {
      return this.inputExists;
   }

   public void setInputExists(boolean inputExists) {
      this.inputExists.set(inputExists);
   }

   public boolean getInputInvalid() {
      return this.inputInvalid.get();
   }

   public BooleanProperty inputInvalidProperty() {
      return this.inputInvalid;
   }

   public void setInputInvalid(boolean inputInvalid) {
      this.inputInvalid.set(inputInvalid);
   }

   public boolean isInputNotUnique() {
      return this.inputNotUnique.get();
   }

   public BooleanProperty inputNotUniqueProperty() {
      return this.inputNotUnique;
   }

   public void setInputNotUnique(boolean inputNotUnique) {
      this.inputNotUnique.set(inputNotUnique);
   }

   public ProductionStepProperty.ProductionStepState getState() {
      return this.state.get();
   }

   public ObjectProperty<ProductionStepProperty.ProductionStepState> stateProperty() {
      return this.state;
   }

   public void setState(ProductionStepProperty.ProductionStepState state) {
      this.state.set(state);
   }

   public boolean isInputValid() {
      return !this.inputInvalid.get()
         && !this.inputNotUnique.get()
         && (this.inputExists.get() || this.optional.get() || ProductionStepProperty.ProductionStepState.INVISIBLE == this.state.get());
   }

   public void updateStepState(ProductionStepProperty.ProductionStep focusedStep) {
      if (ProductionStepProperty.ProductionStep.ABS != this.step
         && ProductionStepProperty.ProductionStepState.INVISIBLE != this.state.get()
         && focusedStep != null) {
         if (this.step == focusedStep) {
            this.state.set(ProductionStepProperty.ProductionStepState.FOCUSED);
         } else if (!this.inputExists.get()) {
            this.updateStepStateIfInputNotExists(focusedStep);
         } else if (!this.inputInvalid.get() && !this.inputNotUnique.get()) {
            this.state.set(ProductionStepProperty.ProductionStepState.VALID);
         } else {
            this.state.set(ProductionStepProperty.ProductionStepState.INVALID);
         }
      }
   }

   private void updateStepStateIfInputNotExists(ProductionStepProperty.ProductionStep focusedStep) {
      if (ProductionStepProperty.ProductionStep.TRANSFER != focusedStep) {
         if (this.optional.get()) {
            this.state.set(ProductionStepProperty.ProductionStepState.IDLE);
         } else if (this.owner.compareStep(this.step, focusedStep) < 0) {
            this.state.set(ProductionStepProperty.ProductionStepState.MANDATORY);
         } else if (this.step == ProductionStepProperty.ProductionStep.TRANSFER) {
            this.state.set(ProductionStepProperty.ProductionStepState.IDLE);
         } else {
            this.state.set(ProductionStepProperty.ProductionStepState.IDLE_MANDATORY);
         }
      } else if (this.optional.get()) {
         this.state.set(ProductionStepProperty.ProductionStepState.IDLE);
      } else {
         this.state.set(ProductionStepProperty.ProductionStepState.INVALID);
      }
   }

   public enum ProductionStep {
      CONFIGURATION(0),
      ARTICLE_NUMBER(1),
      BIKE_ID(2),
      BATTERY_LOCK_KEY(3),
      NOTES(4),
      BLE(5),
      ABS(6),
      TRANSFER(7);

      private final int defaultPosition;

      ProductionStep(int index) {
         this.defaultPosition = index;
      }

      public int getDefaultIndex() {
         return this.defaultPosition;
      }
   }

   public enum ProductionStepState {
      IDLE,
      IDLE_MANDATORY,
      MANDATORY,
      VALID,
      INVALID,
      FOCUSED,
      INVISIBLE;
   }
}
