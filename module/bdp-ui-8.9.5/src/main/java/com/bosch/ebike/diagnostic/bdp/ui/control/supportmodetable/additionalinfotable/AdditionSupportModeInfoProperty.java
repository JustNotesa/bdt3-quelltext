package com.bosch.ebike.diagnostic.bdp.ui.control.supportmodetable.additionalinfotable;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class AdditionSupportModeInfoProperty {
   private final StringProperty assistanceModeConfiguration = new SimpleStringProperty();
   private final StringProperty startSupportMode = new SimpleStringProperty();
   private final StringProperty approvalOfSettings = new SimpleStringProperty();

   public StringProperty assistanceModeConfigurationProperty() {
      return this.assistanceModeConfiguration;
   }

   public StringProperty startSupportModeProperty() {
      return this.startSupportMode;
   }

   public StringProperty approvalOfSettingsProperty() {
      return this.approvalOfSettings;
   }
}
