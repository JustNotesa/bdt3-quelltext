package com.bosch.ebike.diagnostic.base.ui.util;

import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import javafx.beans.property.SimpleObjectProperty;
import javafx.css.PseudoClass;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Node;

public class OnActionProperty extends SimpleObjectProperty<EventHandler<ActionEvent>> {
   private static final PseudoClass HAS_ACTION = PseudoClass.getPseudoClass("hasAction");

   public <N extends Node> OnActionProperty(N node) {
      ListenerHandle.<EventHandler<ActionEvent>>createFor(this, (oldActionHandle, newActionHandler) -> {
         if (null != oldActionHandle) {
            node.removeEventHandler(ActionEvent.ACTION, oldActionHandle);
         }

         if (null != newActionHandler) {
            node.addEventHandler(ActionEvent.ACTION, newActionHandler);
         }

         node.pseudoClassStateChanged(HAS_ACTION, null != newActionHandler);
      }).subscribe();
   }
}
