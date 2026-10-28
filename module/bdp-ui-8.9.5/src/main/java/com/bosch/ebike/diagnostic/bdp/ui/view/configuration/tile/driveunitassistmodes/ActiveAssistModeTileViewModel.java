package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.driveunitassistmodes;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.domain.service.assistmode.AssistModeAddress.DataPoints.BikeActiveAssistModes;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.google.inject.Inject;
import java.util.Collection;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class ActiveAssistModeTileViewModel implements BdViewModel {
   private static final int MAX_ALLOWED_SELECTED_MODES = 4;
   private final DriveUnitAssistModeTextProperties textProperties;
   private final UiParticipantMixin mixin;
   private StringProperty activeAssistModes = new SimpleStringProperty();

   @Inject
   public ActiveAssistModeTileViewModel(BdPropertiesFactory propertiesFactory, UiParticipantMixin mixin) {
      this.textProperties = propertiesFactory.createTextProperties(DriveUnitAssistModeTextProperties.class);
      this.mixin = mixin;
      this.mixin.subscribeToDataPointAndReadFromUi(BikeActiveAssistModes.INSTANCE, this::loadActiveSupportModesFromBike);
   }

   private void loadActiveSupportModesFromBike(Collection<? extends String> activeAssistModesInDatapoint) {
      if (activeAssistModesInDatapoint != null) {
         int countOfActiveAssistModes = activeAssistModesInDatapoint.size();
         this.activeAssistModes.set(countOfActiveAssistModes + "/" + 4);
      }
   }

   public DriveUnitAssistModeTextProperties textProperties() {
      return this.textProperties;
   }

   public StringProperty getActiveSupportModes() {
      return this.activeAssistModes;
   }
}
