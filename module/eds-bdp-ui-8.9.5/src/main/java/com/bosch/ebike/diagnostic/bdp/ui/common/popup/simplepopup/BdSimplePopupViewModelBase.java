package com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonBase.ButtonType;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.style.BdColor;
import javafx.beans.binding.StringExpression;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public abstract class BdSimplePopupViewModelBase implements BdViewModel {
   private final StringProperty idProperty = new SimpleStringProperty();
   private final ObjectProperty<BdColor> iconColorProperty = new SimpleObjectProperty<>(BdColor.DARK_BLUE_TO_LIGHT_BLUE);
   private final ObservableList<BdIcon> icons = FXCollections.observableArrayList();
   private final BooleanProperty rotateIcons = new SimpleBooleanProperty(false);
   private final ObservableList<BdSimplePopupImageProperty> images = FXCollections.observableArrayList();
   private final StringProperty titleTextProperty = new SimpleStringProperty();
   private final StringProperty descriptionTextProperty = new SimpleStringProperty();
   private final StringProperty subDescriptionTextProperty = new SimpleStringProperty();
   private final StringProperty agreementTextProperty = new SimpleStringProperty();
   final BooleanProperty agreementRequestedProperty = new SimpleBooleanProperty();
   final BooleanProperty agreedProperty = new SimpleBooleanProperty();
   private final ObservableList<BdButtonProperty> buttons = FXCollections.observableArrayList();
   private final ObjectProperty<Runnable> closeActionProperty = new SimpleObjectProperty<>();

   public StringProperty idProperty() {
      return this.idProperty;
   }

   public ObjectProperty<BdColor> iconColorProperty() {
      return this.iconColorProperty;
   }

   public ObservableList<BdIcon> getIcons() {
      return this.icons;
   }

   public BooleanProperty rotateIcons() {
      return this.rotateIcons;
   }

   public ObservableList<BdSimplePopupImageProperty> getImages() {
      return this.images;
   }

   public StringProperty titleTextProperty() {
      return this.titleTextProperty;
   }

   public StringProperty descriptionTextProperty() {
      return this.descriptionTextProperty;
   }

   public StringProperty subDescriptionTextProperty() {
      return this.subDescriptionTextProperty;
   }

   public StringProperty agreementTextProperty() {
      return this.agreementTextProperty;
   }

   public ReadOnlyBooleanProperty agreementRequestedProperty() {
      return this.agreementRequestedProperty;
   }

   public BooleanProperty agreedProperty() {
      return this.agreedProperty;
   }

   public ObservableList<BdButtonProperty> getButtons() {
      return this.buttons;
   }

   public ObjectProperty<Runnable> closeActionProperty() {
      return this.closeActionProperty;
   }

   public BdButtonProperty addButton(ButtonType type, StringExpression textExpression, BdIcon rightIcon, String id, Runnable onAction) {
      BdButtonProperty buttonProperty = new BdButtonProperty();
      buttonProperty.setType(type);
      buttonProperty.labelTextProperty().bind(textExpression);
      buttonProperty.setIconRight(rightIcon);
      buttonProperty.setOnAction(e -> onAction.run());
      buttonProperty.setId(id);
      this.getButtons().add(buttonProperty);
      return buttonProperty;
   }

   public BdButtonProperty addPrimaryButton(StringExpression textExpression, Runnable onAction, String id) {
      return this.addButton(ButtonType.PRIMARY, textExpression, null, id, onAction);
   }

   public BdButtonProperty addPrimaryButton(StringExpression textExpression, BdIcon rightIcon, Runnable onAction) {
      return this.addButton(ButtonType.PRIMARY, textExpression, rightIcon, null, onAction);
   }

   public BdButtonProperty addPrimaryButton(StringExpression textExpression, BdIcon rightIcon, String id, Runnable onAction) {
      return this.addButton(ButtonType.PRIMARY, textExpression, rightIcon, id, onAction);
   }

   public BdButtonProperty addSecondaryButton(StringExpression textExpression, Runnable onAction, String id) {
      return this.addButton(ButtonType.SECONDARY, textExpression, null, id, onAction);
   }

   public BdButtonProperty addSecondaryButton(StringExpression textExpression, BdIcon rightIcon, Runnable onAction) {
      return this.addButton(ButtonType.SECONDARY, textExpression, rightIcon, null, onAction);
   }

   public BdButtonProperty addSecondaryButton(StringExpression textExpression, BdIcon rightIcon, String id, Runnable onAction) {
      return this.addButton(ButtonType.SECONDARY, textExpression, rightIcon, id, onAction);
   }

   @Override
   public final void init() {
      ListenerHandle.<String>createReadableFor(this.agreementTextProperty, text -> {
         this.agreementRequestedProperty.set(text != null);
         if (text == null) {
            this.agreedProperty.set(false);
         }
      }).readAndSubscribe();
      this.extend();
   }

   protected abstract void extend();
}
