package com.bosch.ebike.diagnostic.base.ui.control.callout;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlBase;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlLabel;
import com.bosch.ebike.diagnostic.base.ui.control.base.behavior.ControlBaseBehavior;
import com.bosch.ebike.diagnostic.base.ui.control.base.behavior.ControlBehavior;
import com.bosch.ebike.diagnostic.base.ui.control.base.behavior.ControlLabelBehavior;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.util.BdStyling;
import java.util.List;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.css.CssMetaData;
import javafx.css.SimpleStyleableObjectProperty;
import javafx.css.Styleable;
import javafx.css.StyleableObjectProperty;
import javafx.css.StyleablePropertyFactory;
import javafx.scene.layout.HBox;

public class BdCallout extends HBox implements BdCalloutBase {
   private static final String CLASS_NAME = "bd-callout";
   private static final StyleablePropertyFactory<BdCallout> propertyFactory = new StyleablePropertyFactory<>(HBox.getClassCssMetaData());
   private final ControlBaseBehavior baseData;
   private final ControlLabelBehavior labelData;
   private static final CssMetaData<BdCallout, BdCalloutBase.CalloutType> typeCssMetaData = propertyFactory.createEnumCssMetaData(
      BdCalloutBase.CalloutType.class, "-bd-callout-type", s -> s.typeProperty
   );
   protected final StyleableObjectProperty<BdCalloutBase.CalloutType> typeProperty = new SimpleStyleableObjectProperty<>(
      typeCssMetaData, this, "typeProperty", null
   );
   protected final ObjectProperty<BdIcon> customIconProperty = new SimpleObjectProperty<>(null);
   BdIconView icoCallout = new BdIconView();
   BdLabel lblCallout = new BdLabel();

   public static List<CssMetaData<? extends Styleable, ?>> getClassCssMetaData() {
      return propertyFactory.getCssMetaData();
   }

   @Override
   public List<CssMetaData<? extends Styleable, ?>> getCssMetaData() {
      return getClassCssMetaData();
   }

   @Override
   public ControlBase getBaseImpl() {
      return this.baseData;
   }

   @Override
   public ControlLabel getLabelImpl() {
      return this.labelData;
   }

   @Override
   public final ObjectProperty<BdCalloutBase.CalloutType> typeProperty() {
      return this.typeProperty;
   }

   @Override
   public void setType(BdCalloutBase.CalloutType type) {
      this.typeProperty().set(type);
   }

   @Override
   public BdCalloutBase.CalloutType getType() {
      return this.typeProperty().get();
   }

   @Override
   public ObjectProperty<BdIcon> customIconProperty() {
      return this.customIconProperty;
   }

   @Override
   public void setCustomIcon(BdIcon icon) {
      this.customIconProperty().set(icon);
   }

   @Override
   public BdIcon getCustomIcon() {
      return this.customIconProperty().get();
   }

   public BdCallout() {
      this.getStyleClass().addAll("bd-callout", "bd-font-weight--bold");
      this.setMaxHeight(Double.NEGATIVE_INFINITY);
      this.baseData = new ControlBaseBehavior(this);
      this.labelData = new ControlLabelBehavior(this);
      this.getChildren().add(this.icoCallout);
      this.icoCallout.visibleProperty().bind(this.icoCallout.iconProperty().isNotNull());
      this.icoCallout.managedProperty().bind(this.icoCallout.visibleProperty());
      this.getChildren().add(this.lblCallout);
      this.lblCallout.textProperty().bind(ControlBehavior.createLabelTextBinding(this));
      this.lblCallout.visibleProperty().bind(ControlBehavior.createLabelVisibilityBinding(this));
      this.lblCallout.managedProperty().bind(this.lblCallout.visibleProperty());
      BdStyling.propagateFromEnum(this, this.typeProperty);
      ListenerHandle.createReadableFor(this.typeProperty, this::updateIcon).subscribe();
      ListenerHandle.createReadableFor(this.customIconProperty, this::updateIcon).subscribe();
   }

   private void updateIcon() {
      BdCalloutBase.CalloutType type = this.getType();
      BdIcon customIcon = this.customIconProperty().get();
      if (customIcon != null) {
         this.icoCallout.setIcon(customIcon);
      } else if (type != null) {
         this.icoCallout.setIcon(type.getIcon());
      } else {
         this.icoCallout.setIcon(null);
      }
   }
}
