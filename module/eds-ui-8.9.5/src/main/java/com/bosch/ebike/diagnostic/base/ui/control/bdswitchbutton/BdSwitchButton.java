package com.bosch.ebike.diagnostic.base.ui.control.bdswitchbutton;

import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonBase;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.scene.layout.HBox;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BdSwitchButton extends HBox implements BdSwitchButtonBase {
   private static final Logger LOGGER = LoggerFactory.getLogger(BdSwitchButton.class);
   public static final String BTN_OFF = "btnOff";
   public static final String BTN_ON = "btnOn";
   private final BdButton btnOff = new BdButton();
   private final BdButton btnOn = new BdButton();
   private final BooleanProperty selected = new SimpleBooleanProperty();
   private final ObjectProperty<BdIcon> offIcon = new SimpleObjectProperty<>();
   private final ObjectProperty<BdIcon> onIcon = new SimpleObjectProperty<>();
   private final StringProperty offTooltip = new SimpleStringProperty();
   private final StringProperty onTooltip = new SimpleStringProperty();

   public BdSwitchButton() {
      this.btnOff.setOnAction(e -> this.selected.set(false));
      this.btnOn.setOnAction(e -> this.selected.set(true));
      this.btnOff.setId("btnOff");
      this.btnOn.setId("btnOn");
      this.getChildren().addAll(this.btnOff, this.btnOn);
      ListenerHandle.<Boolean>createReadableFor(this.selected, nv -> {
         if (Boolean.TRUE.equals(nv)) {
            this.btnOn.typeProperty().set(BdButtonBase.ButtonType.PRIMARY);
            this.btnOff.typeProperty().set(BdButtonBase.ButtonType.SECONDARY);
         } else {
            this.btnOn.typeProperty().set(BdButtonBase.ButtonType.SECONDARY);
            this.btnOff.typeProperty().set(BdButtonBase.ButtonType.PRIMARY);
         }
      }).readAndSubscribe();
      ListenerHandle.createReadableFor(this.offIcon, this.btnOff::setIcon).readAndSubscribe();
      ListenerHandle.createReadableFor(this.onIcon, this.btnOn::setIcon).readAndSubscribe();
      this.btnOff.setId("btnOff");
      this.btnOn.setId("btnOn");
      this.btnOff.infoTextProperty().bind(this.offTooltip);
      this.btnOn.infoTextProperty().bind(this.onTooltip);
   }

   protected BdButton getButtonOff() {
      return this.btnOff;
   }

   protected BdButton getButtonOn() {
      return this.btnOn;
   }

   @Override
   public BooleanProperty selectedProperty() {
      return this.selected;
   }

   @Override
   public ObjectProperty<BdIcon> offIconProperty() {
      return this.offIcon;
   }

   @Override
   public ObjectProperty<BdIcon> onIconProperty() {
      return this.onIcon;
   }

   @Override
   public StringProperty offTooltipProperty() {
      return this.offTooltip;
   }

   @Override
   public StringProperty onTooltipProperty() {
      return this.onTooltip;
   }
}
