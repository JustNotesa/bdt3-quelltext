package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser.bikeconnected;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiThreadDispatcher;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.google.inject.Inject;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class BikeConnectedViewModel implements BdViewModel {
   @Inject
   private BdPropertiesFactory propertiesFactory;
   @Inject
   protected UiParticipantMixin mixin;
   private BikeConnectedTexts texts;
   private final StringProperty bikeStateText = new SimpleStringProperty();
   private final StringProperty bikeStateStyle = new SimpleStringProperty();
   private final ObjectProperty<EConnectedState> connectionState = new SimpleObjectProperty<>();
   @Inject
   protected UiThreadDispatcher<EConnectedState> bikeConnectionStateDispatcher;

   @Override
   public void init() {
      this.texts = this.propertiesFactory.createTextProperties(BikeConnectedTexts.class);
      this.bikeConnectionStateDispatcher.setCallback(this::updateBikeConnectionState);
   }

   @Override
   public void load() {
      this.mixin
         .subscribeToDataPointAndReadFromUi(RemoteControl.INSTANCE.getDataPoints().getConnectedState(), this.bikeConnectionStateDispatcher::callOnThread);
   }

   @Override
   public void unload() {
      this.mixin.unsubscribeAllFromDataPoint(RemoteControl.INSTANCE.getDataPoints().getConnectedState());
   }

   public StringProperty bikeStateTextProperty() {
      return this.bikeStateText;
   }

   public StringProperty bikeStateStyleProperty() {
      return this.bikeStateStyle;
   }

   private void updateBikeConnectionState(EConnectedState isBikeConnected) {
      this.connectionState.set(isBikeConnected);
      this.bikeStateText.unbind();
      if (isBikeConnected == EConnectedState.APPLICATION) {
         this.bikeStateText.bind(this.texts.bikeConnected());
         this.bikeStateStyle.set(BdIcon.CONNECTION_ON.getStyleClass());
      } else if (isBikeConnected == EConnectedState.BOOTLOADER) {
         this.bikeStateText.bind(this.texts.bikeBootloader());
         this.bikeStateStyle.set(BdIcon.CONNECTION_ON.getStyleClass());
      } else {
         this.bikeStateText.bind(this.texts.bikeNotConnected());
         this.bikeStateStyle.set(BdIcon.CONNECTION_OFF.getStyleClass());
      }
   }

   public EConnectedState getConnectionState() {
      return this.connectionState.get();
   }

   public ObjectProperty<EConnectedState> connectionStateProperty() {
      return this.connectionState;
   }
}
