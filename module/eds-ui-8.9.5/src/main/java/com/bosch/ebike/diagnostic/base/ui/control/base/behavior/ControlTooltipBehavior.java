package com.bosch.ebike.diagnostic.base.ui.control.base.behavior;

import com.bosch.ebike.diagnostic.base.ui.control.BdTooltip;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlTooltip;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import javafx.beans.property.ObjectProperty;
import javafx.beans.value.ObservableValue;
import javafx.css.PseudoClass;
import javafx.scene.Node;

public class ControlTooltipBehavior implements ControlTooltip {
   protected static final PseudoClass PSEUDO_CLASS_TOOLTIP = PseudoClass.getPseudoClass("tooltip");
   protected final Node control;
   BdTooltip _tooltip;

   public Node getControl() {
      return this.control;
   }

   public ControlTooltipBehavior(Node control) {
      this.control = control;
   }

   public BdTooltip getTooltip() {
      if (null == this._tooltip) {
         this._tooltip = new BdTooltip();
         ListenerHandle.<Boolean>createReadableFor(this._tooltip.contentAssignedProperty(), contentAssigned -> {
            if (contentAssigned) {
               this._tooltip.install(this.control);
               this.control.pseudoClassStateChanged(PSEUDO_CLASS_TOOLTIP, true);
            } else {
               this._tooltip.uninstall(this.control);
               this.control.pseudoClassStateChanged(PSEUDO_CLASS_TOOLTIP, false);
            }
         }).subscribe();
      }

      return this._tooltip;
   }

   public void removeTooltipContent() {
      BdTooltip tooltip = this.getTooltip();
      tooltip.graphicProperty().unbind();
      tooltip.graphicProperty().set(null);
   }

   public void removeTooltipText() {
      BdTooltip tooltip = this.getTooltip();
      tooltip.textProperty().unbind();
      tooltip.textProperty().set(null);
   }

   public void assignTooltipContent(ObjectProperty<Node> contentProperty) {
      this.removeTooltipContent();
      this.getTooltip().graphicProperty().bind(contentProperty);
   }

   public void assignTooltipText(ObservableValue<String> textProperty) {
      this.removeTooltipText();
      this.getTooltip().textProperty().bind(textProperty);
   }

   public void assignTooltipContent(Node content) {
      this.removeTooltipContent();
      this.getTooltip().graphicProperty().set(content);
   }

   public void assignTooltipText(String text) {
      this.removeTooltipText();
      this.getTooltip().textProperty().set(text);
   }
}
