package com.bosch.ebike.diagnostic.bdp.ui.data.configuration;

import java.util.Comparator;
import javafx.beans.binding.StringExpression;
import org.jetbrains.annotations.NotNull;

public class CompatibilityIssue {
   @NotNull
   final CompatibilityIssue.Severity severity;
   @NotNull
   final StringExpression content;

   public static Comparator<CompatibilityIssue> getDefaultComparator() {
      return Comparator.comparing(CompatibilityIssue::getSeverity);
   }

   public CompatibilityIssue(@NotNull CompatibilityIssue.Severity severity, @NotNull StringExpression content) {
      this.severity = severity;
      this.content = content;
   }

   @NotNull
   public CompatibilityIssue.Severity getSeverity() {
      return this.severity;
   }

   public String getContent() {
      return this.content.get();
   }

   @NotNull
   public StringExpression contentProperty() {
      return this.content;
   }

   public enum Severity {
      ERROR,
      WARNING,
      INFO;
   }
}
