package com.bosch.ebike.diagnostic.bdp.ui.bct.control.batteryinformation;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlBase;
import com.bosch.ebike.diagnostic.base.ui.control.base.behavior.ControlBaseBehavior;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.style.BdColor;
import com.bosch.ebike.diagnostic.bdp.ui.data.details.provider.UnitHint;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.DoubleBinding;
import javafx.beans.binding.ObjectBinding;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Paint;
import javafx.scene.shape.FillRule;
import javafx.scene.shape.SVGPath;
import javafx.scene.text.TextBoundsType;

public class BdBatteryInformation extends HBox implements BdBatteryInformationBase {
   private final IntegerProperty percentProperty = new SimpleIntegerProperty();
   private final IntegerProperty capacityProperty = new SimpleIntegerProperty();
   private final BooleanProperty isGreyProperty = new SimpleBooleanProperty();
   private final ControlBaseBehavior baseBehavior;

   @Override
   public ControlBase getBaseImpl() {
      return this.baseBehavior;
   }

   @Override
   public IntegerProperty percentProperty() {
      return this.percentProperty;
   }

   @Override
   public IntegerProperty capacityProperty() {
      return this.capacityProperty;
   }

   @Override
   public BooleanProperty isGreyProperty() {
      return this.isGreyProperty;
   }

   public BdBatteryInformation() {
      this.getStyleClass().add("bd-battery-information");
      this.baseBehavior = new ControlBaseBehavior(this);
      this.setSpacing(10.0);
      this.setAlignment(Pos.BOTTOM_LEFT);
      this.addBatterySymbol();
      this.addCapacityText();
   }

   private void addBatterySymbol() {
      SVGPath symbol = new SVGPath();
      symbol.setContent(BdIcon.BATTERY_INFORMATION_SYMBOL.getPath());
      symbol.setFillRule(FillRule.EVEN_ODD);
      symbol.getStyleClass().add("bd-battery-information-symbol");
      ObjectBinding<Paint> colorBinding = Bindings.createObjectBinding(
         () -> this.isGreyProperty.get() ? BdColor.GRAY_80.get() : BdColor.BLUE_50.get(), this.isGreyProperty
      );
      symbol.fillProperty().bind(colorBinding);
      DoubleBinding scaleBinding = Bindings.createDoubleBinding(() -> Math.sqrt(this.percentProperty.doubleValue() / 100.0), this.percentProperty);
      symbol.scaleXProperty().bind(scaleBinding);
      symbol.scaleYProperty().bind(scaleBinding);
      this.getChildren().add(new Group(symbol));
   }

   private void addCapacityText() {
      ObjectBinding<String> colorBinding = Bindings.createObjectBinding(
         () -> this.isGreyProperty.get() ? "-fx-fill: bd-color--gray-80" : "", this.isGreyProperty
      );
      StringBinding percentStringBinding = Bindings.createStringBinding(() -> this.percentProperty.get() + "%", this.percentProperty);
      BdText percentText = new BdText(percentStringBinding);
      percentText.setBoundsType(TextBoundsType.LOGICAL_VERTICAL_CENTER);
      percentText.getStyleClass().addAll("bd-font-size--22", "bd-font-weight--bold", "bd-battery-information-text-percent");
      percentText.styleProperty().bind(colorBinding);
      StringBinding wattStringBinding = Bindings.createStringBinding(
         () -> "(" + this.capacityProperty.get() + UnitHint.WATT_HOURS.getUnitString() + ")", this.capacityProperty
      );
      BdText wattText = new BdText(wattStringBinding);
      wattText.setBoundsType(TextBoundsType.LOGICAL_VERTICAL_CENTER);
      wattText.getStyleClass().addAll("bd-font-size--18", "bd-battery-information-text-capacity");
      wattText.styleProperty().bind(colorBinding);
      wattText.setId("wattText");
      VBox textBox = new VBox();
      textBox.setAlignment(Pos.BOTTOM_LEFT);
      textBox.getChildren().add(percentText);
      textBox.getChildren().add(wattText);
      this.getChildren().add(textBox);
   }
}
