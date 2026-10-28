package com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdatedetails;

import java.util.ArrayList;
import java.util.List;
import java.util.function.UnaryOperator;
import javafx.beans.binding.StringBinding;
import javafx.beans.binding.StringExpression;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class ComponentUpdateParameter {
   private final String name;
   private final String description;
   private final List<String> possibleValues;
   private final StringProperty valueProperty;
   private final BooleanProperty disabledProperty;
   private final StringBinding invalidInputReason;

   public ComponentUpdateParameter(String name, String description, List<String> possibleValues, String initialValue) {
      this(name, description, possibleValues, initialValue, null);
   }

   public ComponentUpdateParameter(
      String name, String description, List<String> possibleValues, String initialValue, final UnaryOperator<String> valueValidator
   ) {
      this.name = name;
      this.description = description;
      this.possibleValues = possibleValues != null ? possibleValues : new ArrayList<>();
      this.valueProperty = new SimpleStringProperty(initialValue);
      this.disabledProperty = new SimpleBooleanProperty(false);
      this.invalidInputReason = new StringBinding() {
         {
            this.bind(ComponentUpdateParameter.this.valueProperty);
         }

         @Override
         protected String computeValue() {
            return valueValidator != null ? valueValidator.apply(ComponentUpdateParameter.this.valueProperty.get()) : null;
         }
      };
   }

   public String getName() {
      return this.name;
   }

   public String getDescription() {
      return this.description;
   }

   public List<String> getPossibleValues() {
      return this.possibleValues;
   }

   public StringProperty valueProperty() {
      return this.valueProperty;
   }

   public BooleanProperty disableProperty() {
      return this.disabledProperty;
   }

   public StringExpression invalidInputReason() {
      return this.invalidInputReason;
   }
}
