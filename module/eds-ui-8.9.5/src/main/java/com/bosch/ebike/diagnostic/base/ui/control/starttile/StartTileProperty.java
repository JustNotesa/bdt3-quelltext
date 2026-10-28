package com.bosch.ebike.diagnostic.base.ui.control.starttile;

import com.bosch.ebike.diagnostic.base.ui.control.base.ControlProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlDeactivationProperty;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.property.property.ObjectPropertyProperty;
import com.bosch.ebike.diagnostic.base.ui.property.property.StringPropertyProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.StringProperty;
import javafx.scene.paint.Paint;

public class StartTileProperty implements StartTileBase, ControlProperty<StartTile> {
   private final ObjectPropertyProperty<TileState> lazyTileStateProperty = new ObjectPropertyProperty<>();
   private final ObjectPropertyProperty<BdButtonProperty> lazyDisabledButtonActionProperty = new ObjectPropertyProperty<>();
   private final ObjectPropertyProperty<BdIcon> lazyIconProperty = new ObjectPropertyProperty<>();
   private final ObjectPropertyProperty<Paint> lazyIconFillProperty = new ObjectPropertyProperty<>();
   private final StringPropertyProperty lazyHeadingProperty = new StringPropertyProperty();
   private final StringPropertyProperty lazyDescriptionProperty = new StringPropertyProperty();
   private final ControlDeactivationProperty deactivationProperty = new ControlDeactivationProperty();

   public void assign(StartTile control) {
      this.lazyTileStateProperty.assign(control.tileStateProperty());
      this.lazyDisabledButtonActionProperty.assign(control.btnDisabledActionProperty());
      this.lazyIconProperty.assign(control.iconProperty());
      this.lazyIconFillProperty.assign(control.iconFillProperty());
      this.lazyHeadingProperty.assign(control.headingProperty());
      this.lazyDescriptionProperty.assign(control.descriptionProperty());
      this.deactivationProperty.assign(control);
   }

   public void unassign(StartTile control) {
      this.lazyTileStateProperty.unassign(control.tileStateProperty());
      this.lazyDisabledButtonActionProperty.unassign(control.btnDisabledActionProperty());
      this.lazyIconProperty.unassign(control.iconProperty());
      this.lazyIconFillProperty.unassign(control.iconFillProperty());
      this.lazyHeadingProperty.unassign(control.headingProperty());
      this.lazyDescriptionProperty.unassign(control.descriptionProperty());
      this.deactivationProperty.unassign(control);
   }

   @Override
   public ObjectProperty<TileState> tileStateProperty() {
      return this.lazyTileStateProperty.property();
   }

   @Override
   public TileState getTileState() {
      return this.lazyTileStateProperty.get();
   }

   public void setTileState(TileState tileState) {
      this.lazyTileStateProperty.set(tileState);
   }

   @Override
   public ObjectProperty<BdButtonProperty> btnDisabledActionProperty() {
      return this.lazyDisabledButtonActionProperty.property();
   }

   @Override
   public BdButtonProperty getBtnDisabledActionProperty() {
      return this.lazyDisabledButtonActionProperty.get();
   }

   @Override
   public void setBtnDisabledActionProperty(BdButtonProperty bdButtonProperty) {
      this.lazyDisabledButtonActionProperty.set(bdButtonProperty);
   }

   @Override
   public ObjectProperty<BdIcon> iconProperty() {
      return this.lazyIconProperty.property();
   }

   @Override
   public BdIcon getIcon() {
      return this.lazyIconProperty.get();
   }

   @Override
   public void setIcon(BdIcon icon) {
      this.lazyIconProperty.set(icon);
   }

   @Override
   public ObjectProperty<Paint> iconFillProperty() {
      return this.lazyIconFillProperty.property();
   }

   @Override
   public Paint getIconFill() {
      return this.lazyIconFillProperty.get();
   }

   @Override
   public void setIconFill(Paint fill) {
      this.lazyIconFillProperty.set(fill);
   }

   @Override
   public StringProperty headingProperty() {
      return this.lazyHeadingProperty.property();
   }

   @Override
   public String getHeading() {
      return this.lazyHeadingProperty.get();
   }

   @Override
   public void setHeading(String text) {
      this.lazyHeadingProperty.set(text);
   }

   @Override
   public StringProperty descriptionProperty() {
      return this.lazyDescriptionProperty.property();
   }

   @Override
   public String getDescription() {
      return this.lazyDescriptionProperty.get();
   }

   @Override
   public void setDescription(String description) {
      this.lazyDescriptionProperty.set(description);
   }

   public ControlDeactivationProperty getDeactivationImpl() {
      return this.deactivationProperty;
   }
}
