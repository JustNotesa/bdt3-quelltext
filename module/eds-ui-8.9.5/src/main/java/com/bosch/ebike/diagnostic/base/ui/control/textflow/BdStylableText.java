package com.bosch.ebike.diagnostic.base.ui.control.textflow;

import javafx.beans.binding.StringExpression;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import org.jetbrains.annotations.NotNull;

public class BdStylableText {
   private StringExpression textExpression;
   private ObservableList<String> styleClasses;

   public BdStylableText(StringExpression textExpression) {
      this(textExpression, FXCollections.observableArrayList());
   }

   public BdStylableText(StringExpression textExpression, String... styleClasses) {
      this(textExpression, FXCollections.observableArrayList(styleClasses));
   }

   public BdStylableText(@NotNull StringExpression textExpression, @NotNull ObservableList<String> styleClasses) {
      this.textExpression = textExpression;
      this.styleClasses = styleClasses;
   }

   public StringExpression textExpression() {
      return this.textExpression;
   }

   public ObservableList<String> styleClasses() {
      return this.styleClasses;
   }

   public void addStyleClass(String styleClass) {
      this.styleClasses.add(styleClass);
   }

   public void removeStyleClass(String styleClass) {
      this.styleClasses.removeAll(styleClass);
   }
}
