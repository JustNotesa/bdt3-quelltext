package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.driveunitassistmodes;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.domain.service.assistmode.AssistModeAddress.DataPoints.BikeAvailableAssistModes;
import com.bosch.ebike.diagnostic.bdp.domain.service.assistmode.AssistModeAddress.DataPoints.CustomizedAssistModes;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.google.inject.Inject;
import java.util.Collection;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class CustomizedAssistModeTileViewModel implements BdViewModel {
   private final DriveUnitAssistModeTextProperties textProperties;
   private StringProperty countOfUserAdjustedAssistModesStr = new SimpleStringProperty();
   private final UiParticipantMixin mixin;
   private int countOfUserAdjustedAssistModes;
   private int countOfInstalledAssistModes;

   @Inject
   public CustomizedAssistModeTileViewModel(BdPropertiesFactory propertiesFactory, UiParticipantMixin mixin) {
      this.textProperties = propertiesFactory.createTextProperties(DriveUnitAssistModeTextProperties.class);
      this.mixin = mixin;
      this.mixin.subscribeToDataPointAndReadFromUi(CustomizedAssistModes.INSTANCE, this::loadCustomizedAssistModes);
      this.mixin.subscribeToDataPointAndReadFromUi(BikeAvailableAssistModes.INSTANCE, this::loadInstalledAssistModes);
   }

   private void loadCustomizedAssistModes(Collection<? extends String> userAdjustedAssistModes) {
      if (userAdjustedAssistModes != null) {
         this.countOfUserAdjustedAssistModes = userAdjustedAssistModes.size();
         this.updateCounterCustomizedAssistModesStr();
      }
   }

   private void loadInstalledAssistModes(Collection<? extends String> installedAssistModes) {
      if (installedAssistModes != null) {
         this.countOfInstalledAssistModes = installedAssistModes.size();
         this.updateCounterCustomizedAssistModesStr();
      }
   }

   private void updateCounterCustomizedAssistModesStr() {
      this.countOfUserAdjustedAssistModesStr.set(this.countOfUserAdjustedAssistModes + "/" + this.countOfInstalledAssistModes);
   }

   public DriveUnitAssistModeTextProperties textProperties() {
      return this.textProperties;
   }

   public StringProperty getCountOfUserAdjustedAssistModesStr() {
      return this.countOfUserAdjustedAssistModesStr;
   }
}
