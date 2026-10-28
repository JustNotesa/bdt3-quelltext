package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.overview.confirmation;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.abs.AbsTileViewTexts;
import com.google.inject.Inject;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class AbsConfirmationViewModel implements BdViewModel {
   @Inject
   private BdPropertiesFactory propertiesFactory;
   private final StringProperty frontWheelCircumference = new SimpleStringProperty();
   private final StringProperty rearWheelCircumference = new SimpleStringProperty();
   private final StringProperty bikeCategory = new SimpleStringProperty();
   private final StringProperty brakeDiscSizeFront = new SimpleStringProperty();
   private final StringProperty brakeFoundationFront = new SimpleStringProperty();
   private final StringProperty calibrationType = new SimpleStringProperty();
   private final StringProperty brakeHoseLengthFromCaliper = new SimpleStringProperty();
   private final StringProperty brakeHoseLengthFromMasterCylinder = new SimpleStringProperty();
   private AbsConfirmationTexts texts = null;
   private AbsTileViewTexts absTileViewTexts;

   public AbsConfirmationTexts getTexts() {
      if (this.texts == null) {
         this.texts = this.propertiesFactory.createTextProperties(AbsConfirmationTexts.class);
      }

      return this.texts;
   }

   public AbsTileViewTexts getAbsTileViewTexts() {
      if (this.absTileViewTexts == null) {
         this.absTileViewTexts = this.propertiesFactory.createTextProperties(AbsTileViewTexts.class);
      }

      return this.absTileViewTexts;
   }

   public String getFrontWheelCircumference() {
      return this.frontWheelCircumference.get();
   }

   public StringProperty frontWheelCircumferenceProperty() {
      return this.frontWheelCircumference;
   }

   public void setFrontWheelCircumference(String frontWheelCircumference) {
      this.frontWheelCircumference.set(frontWheelCircumference);
   }

   public String getRearWheelCircumference() {
      return this.rearWheelCircumference.get();
   }

   public StringProperty rearWheelCircumferenceProperty() {
      return this.rearWheelCircumference;
   }

   public void setRearWheelCircumference(String rearWheelCircumference) {
      this.rearWheelCircumference.set(rearWheelCircumference);
   }

   public String getBikeCategory() {
      return this.bikeCategory.get();
   }

   public StringProperty bikeCategoryProperty() {
      return this.bikeCategory;
   }

   public void setBikeCategory(String bikeCategory) {
      this.bikeCategory.set(bikeCategory);
   }

   public String getBrakeDiscSizeFront() {
      return this.brakeDiscSizeFront.get();
   }

   public StringProperty brakeDiscSizeFrontProperty() {
      return this.brakeDiscSizeFront;
   }

   public void setBrakeDiscSizeFront(String brakeDiscSizeFront) {
      this.brakeDiscSizeFront.set(brakeDiscSizeFront);
   }

   public String getBrakeFoundationFront() {
      return this.brakeFoundationFront.get();
   }

   public StringProperty brakeFoundationFrontProperty() {
      return this.brakeFoundationFront;
   }

   public void setBrakeFoundationFront(String brakeFoundationFront) {
      this.brakeFoundationFront.set(brakeFoundationFront);
   }

   public String getCalibrationType() {
      return this.calibrationType.get();
   }

   public StringProperty calibrationTypeProperty() {
      return this.calibrationType;
   }

   public void setCalibrationType(String calibrationType) {
      this.calibrationType.set(calibrationType);
   }

   public String getBrakeHoseLengthFromCaliper() {
      return this.brakeHoseLengthFromCaliper.get();
   }

   public StringProperty brakeHoseLengthFromCaliperProperty() {
      return this.brakeHoseLengthFromCaliper;
   }

   public void setBrakeHoseLengthFromCaliper(String brakeHoseLengthFromCaliper) {
      this.brakeHoseLengthFromCaliper.set(brakeHoseLengthFromCaliper);
   }

   public String getBrakeHoseLengthFromMasterCylinder() {
      return this.brakeHoseLengthFromMasterCylinder.get();
   }

   public StringProperty brakeHoseLengthFromMasterCylinderProperty() {
      return this.brakeHoseLengthFromMasterCylinder;
   }

   public void setBrakeHoseLengthFromMasterCylinder(String brakeHoseLengthFromMasterCylinder) {
      this.brakeHoseLengthFromMasterCylinder.set(brakeHoseLengthFromMasterCylinder);
   }
}
