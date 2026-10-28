package com.bosch.ebike.diagnostic.bdp.ui.view.confirmation;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.google.inject.Inject;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class ConfirmationViewModel implements BdViewModel {
   @Inject
   protected BdPropertiesFactory propertiesFactory;
   protected ConfirmationTexts confirmationTexts;
   protected BooleanProperty dontAskAgain = new SimpleBooleanProperty();
   protected StringProperty localizedType = new SimpleStringProperty("File");
   protected StringProperty localizedName = new SimpleStringProperty("foo.txt");

   @Override
   public void init() {
      this.confirmationTexts = this.propertiesFactory.createTextProperties(ConfirmationTexts.class);
   }

   public ConfirmationTexts getConfirmationTexts() {
      return this.confirmationTexts;
   }

   public boolean isDontAskAgain() {
      return this.dontAskAgain.get();
   }

   public BooleanProperty dontAskAgainProperty() {
      return this.dontAskAgain;
   }

   public String getLocalizedType() {
      return this.localizedType.get();
   }

   public StringProperty localizedTypeProperty() {
      return this.localizedType;
   }

   public void setLocalizedType(String localizedType) {
      this.localizedType.set(localizedType);
   }

   public String getLocalizedName() {
      return this.localizedName.get();
   }

   public StringProperty localizedNameProperty() {
      return this.localizedName;
   }

   public void setLocalizedName(String localizedName) {
      this.localizedName.set(localizedName);
   }
}
