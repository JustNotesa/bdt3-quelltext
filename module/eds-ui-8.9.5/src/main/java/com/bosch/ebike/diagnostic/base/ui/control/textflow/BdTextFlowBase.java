package com.bosch.ebike.diagnostic.base.ui.control.textflow;

import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringExpression;
import javafx.beans.property.ObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public interface BdTextFlowBase {
   ObjectProperty<ObservableList<BdStylableText>> textPartsProperty();

   default ObservableList<BdStylableText> getTextParts() {
      ObservableList<BdStylableText> textParts = this.textPartsProperty().get();
      if (textParts == null) {
         textParts = FXCollections.observableArrayList();
         this.setTextParts(textParts);
      }

      return textParts;
   }

   default void setTextParts(ObservableList<BdStylableText> textParts) {
      this.textPartsProperty().set(textParts);
   }

   default BdStylableText addTextPart(String text) {
      return this.addTextPart(Bindings.createStringBinding(() -> text));
   }

   default BdStylableText addTextPart(String text, String... styleClasses) {
      return this.addTextPart(Bindings.createStringBinding(() -> text), FXCollections.observableArrayList(styleClasses));
   }

   default BdStylableText addTextPart(String text, ObservableList<String> styleClasses) {
      return this.addTextPart(Bindings.createStringBinding(() -> text), styleClasses);
   }

   default BdStylableText addTextPart(StringExpression textExpression) {
      return this.addTextPart(textExpression, FXCollections.observableArrayList());
   }

   default BdStylableText addTextPart(StringExpression textExpression, String... styleClasses) {
      return this.addTextPart(textExpression, FXCollections.observableArrayList(styleClasses));
   }

   default BdStylableText addTextPart(StringExpression textExpression, ObservableList<String> styleClasses) {
      BdStylableText stylableText = new BdStylableText(textExpression, styleClasses);
      this.getTextParts().add(stylableText);
      return stylableText;
   }
}
