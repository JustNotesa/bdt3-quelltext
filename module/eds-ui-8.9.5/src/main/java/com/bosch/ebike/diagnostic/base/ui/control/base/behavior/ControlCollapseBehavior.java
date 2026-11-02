package com.bosch.ebike.diagnostic.base.ui.control.base.behavior;

import com.bosch.ebike.diagnostic.base.ui.control.base.ControlCollapse;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.css.PseudoClass;
import javafx.scene.Node;

public abstract class ControlCollapseBehavior implements ControlCollapse {
   protected static final PseudoClass PSEUDO_CLASS_COLLAPSED = PseudoClass.getPseudoClass("collapsed");
   protected final Node control;
   protected BooleanProperty _collapseProperty = null;
   protected BooleanProperty _collapsedProperty = null;

   public ControlCollapseBehavior(Node control) {
      this.control = control;
   }

   public Node getControl() {
      return this.control;
   }

   @Override
   public BooleanProperty collapseProperty() {
      if (null == this._collapseProperty) {
         this._collapseProperty = new SimpleBooleanProperty(false);
         ListenerHandle.createReadableFor(this._collapseProperty, this::onCollapseChanged).subscribe();
      }

      return this._collapseProperty;
   }

   @Override
   public void setCollapse(boolean collapse) {
      this.collapseProperty().set(collapse);
   }

   @Override
   public boolean getCollapse() {
      return null != this._collapseProperty ? this._collapseProperty.get() : false;
   }

   protected abstract boolean allowCollapseChangedRequest(boolean collapse);

   public void onCollapseChanged(boolean collapse) {
      this.setCollapsed(collapse && this.allowCollapseChangedRequest(collapse));
   }

   public BooleanProperty collapsedProperty() {
      if (null == this._collapsedProperty) {
         this._collapsedProperty = new SimpleBooleanProperty(this.isCollapsed());
         ListenerHandle.createReadableFor(this._collapsedProperty, collapsed -> this.control.pseudoClassStateChanged(PSEUDO_CLASS_COLLAPSED, collapsed));
      }

      return this._collapsedProperty;
   }

   public void setCollapsed(boolean collapsed) {
      this.collapsedProperty().set(collapsed);
   }

   @Override
   public boolean isCollapsed() {
      return null != this._collapsedProperty && this._collapsedProperty.get();
   }
}
