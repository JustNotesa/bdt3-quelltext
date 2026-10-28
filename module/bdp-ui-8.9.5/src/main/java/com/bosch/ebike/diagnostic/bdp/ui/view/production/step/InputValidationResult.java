package com.bosch.ebike.diagnostic.bdp.ui.view.production.step;

import java.util.ArrayList;
import java.util.List;
import javafx.beans.binding.StringExpression;

public class InputValidationResult {
   private final List<StringExpression> errors;
   private final List<StringExpression> warnings;

   public InputValidationResult() {
      this(List.of(), List.of());
   }

   public InputValidationResult(List<StringExpression> errors, List<StringExpression> warnings) {
      this.errors = errors;
      this.warnings = warnings;
   }

   public List<StringExpression> getErrors() {
      return this.errors;
   }

   public List<StringExpression> getWarnings() {
      return this.warnings;
   }

   public InputValidationResult merge(InputValidationResult other) {
      ArrayList<StringExpression> mergedErrors = new ArrayList<>(this.errors);
      mergedErrors.addAll(other.errors);
      ArrayList<StringExpression> mergedWarnings = new ArrayList<>(this.warnings);
      mergedWarnings.addAll(other.warnings);
      return new InputValidationResult(mergedErrors, mergedWarnings);
   }
}
