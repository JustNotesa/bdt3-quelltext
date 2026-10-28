package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.driveunitassistmodes;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.domain.service.assistmode.AssistModeAddress.DataPoints.BikeAvailableAssistModes;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.google.inject.Inject;
import java.util.Collection;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class InstalledAssistModeTileViewModel implements BdViewModel {
   protected static final int MAX_ALLOWED_INSTALLATION_SLOTS = 16;
   private final DriveUnitAssistModeTextProperties textProperties;
   private final UiParticipantMixin mixin;
   private StringProperty installedAssistModes;
   private BooleanProperty isSlotFull;

   @Inject
   public InstalledAssistModeTileViewModel(BdPropertiesFactory propertiesFactory, UiParticipantMixin mixin) {
      this.textProperties = propertiesFactory.createTextProperties(DriveUnitAssistModeTextProperties.class);
      this.mixin = mixin;
      this.installedAssistModes = new SimpleStringProperty();
      this.isSlotFull = new SimpleBooleanProperty(false);
      this.mixin.subscribeToDataPointAndReadFromUi(BikeAvailableAssistModes.INSTANCE, this::loadInstalledSupportModesFromBike);
   }

   public DriveUnitAssistModeTextProperties textProperties() {
      return this.textProperties;
   }

   private void loadInstalledSupportModesFromBike(Collection<String> installedAssistModesInDatapoint) {
      if (installedAssistModesInDatapoint != null) {
         this.installedAssistModes.set(installedAssistModesInDatapoint.size() + "/" + 16);
         this.isSlotFull.setValue(16 == installedAssistModesInDatapoint.size());
      }
   }

   public BooleanProperty isSlotFullProperty() {
      return this.isSlotFull;
   }

   public StringProperty getInstalledSupportModes() {
      return this.installedAssistModes;
   }
}
