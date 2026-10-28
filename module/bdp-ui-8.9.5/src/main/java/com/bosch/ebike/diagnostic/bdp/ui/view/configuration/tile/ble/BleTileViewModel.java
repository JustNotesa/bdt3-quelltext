package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.ble;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.property.BdLabelProperty;
import com.bosch.ebike.diagnostic.base.ui.property.BdSwitchProperty;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.spinner.BdSpinnerProperty;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.spinner.BdSpinnerValueFactory.ShortSpinnerValueFactory;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties.TxtProperties;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.MultiUserGroupConfigurationTileViewModel;
import com.google.inject.Inject;
import javafx.beans.binding.Bindings;

public class BleTileViewModel extends MultiUserGroupConfigurationTileViewModel implements BdViewModel {
   public static final short MAX_NUMBER_OF_BLE_DEVICES = 7;
   public static final short MIN_NUMBER_OF_BLE_DEVICES = 1;
   private final BdSwitchProperty connectBleDevicesSwitchProperty = new BdSwitchProperty();
   private final BdSpinnerProperty<Short> numberOfBleDevicesProperty = new BdSpinnerProperty<>();
   private final BdLabelProperty maxNumberOfBleDevicesLabelProperty = new BdLabelProperty();
   @Inject
   private BdPropertiesFactory propertiesFactory;
   private BleTileViewTexts textProperties;
   private TxtProperties sharedTexts;

   @Override
   public void init() {
      this.textProperties = this.getPropertiesFactory().createTextProperties(BleTileViewTexts.class);
      this.sharedTexts = this.getPropertiesFactory().createTextProperties(TxtProperties.class);
      this.getConnectBleDevicesSwitchProperty().labelTextProperty().bind(this.getTextProperties().connectBleDevicesSwitchDescription());
      this.getMaxNumberOfBleDevicesLabelProperty().textProperty().bind(Bindings.format(this.getTextProperties().maxNumberOfBleDevicesHint().get(), (short)7));
      this.getNumberOfBleDevicesProperty().setSpinnerValueFactory(new ShortSpinnerValueFactory((short)1, (short)7));
      this.getNumberOfBleDevicesProperty().labelTextProperty().bind(this.getTextProperties().numberOfBleDevicesSelectionHeading());
   }

   public BdSwitchProperty getConnectBleDevicesSwitchProperty() {
      return this.connectBleDevicesSwitchProperty;
   }

   public BdSpinnerProperty<Short> getNumberOfBleDevicesProperty() {
      return this.numberOfBleDevicesProperty;
   }

   public BdLabelProperty getMaxNumberOfBleDevicesLabelProperty() {
      return this.maxNumberOfBleDevicesLabelProperty;
   }

   public BdPropertiesFactory getPropertiesFactory() {
      return this.propertiesFactory;
   }

   public BleTileViewTexts getTextProperties() {
      return this.textProperties;
   }

   public TxtProperties getSharedTexts() {
      return this.sharedTexts;
   }
}
