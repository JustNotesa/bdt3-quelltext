package com.bosch.ebike.diagnostic.bdp.ui.common.view.serviceinterval;

import com.bosch.ebike.diagnostic.bdp.ui.common.view.serviceinterval.input.BdServiceIntervalLabelText;
import java.util.regex.Pattern;
import javafx.beans.binding.StringBinding;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class ValidationControl {
   @NotNull
   private final Pattern pattern;
   @NotNull
   private final BdServiceIntervalLabelText.ValidationType validationType;
   @Nullable
   private final StringBinding errorText;

   @NotNull
   public final Pattern getPattern() {
      return this.pattern;
   }

   @NotNull
   public final BdServiceIntervalLabelText.ValidationType getValidationType() {
      return this.validationType;
   }

   @Nullable
   public final StringBinding getErrorText() {
      return this.errorText;
   }

   public ValidationControl(@NotNull Pattern pattern, @NotNull BdServiceIntervalLabelText.ValidationType validationType, @Nullable StringBinding errorText) {
      this.pattern = pattern;
      this.validationType = validationType;
      this.errorText = errorText;
   }
}
