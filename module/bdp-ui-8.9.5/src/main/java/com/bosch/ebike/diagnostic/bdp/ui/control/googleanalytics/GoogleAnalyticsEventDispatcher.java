package com.bosch.ebike.diagnostic.bdp.ui.control.googleanalytics;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.googleanalytics.GoogleAnalyticsEvent;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.googleanalytics.GoogleAnalyticsAddress.Methods.SendEvent;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlGoogleAnalyticsEventDispatcher;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.google.inject.Inject;
import javafx.scene.Node;

public class GoogleAnalyticsEventDispatcher implements ControlGoogleAnalyticsEventDispatcher {
   private final Bus bus;

   @Inject
   public GoogleAnalyticsEventDispatcher(Bus bus) {
      this.bus = bus;
   }

   @Override
   public void sendGoogleAnalyticsEvent(Node node) {
      if (node != null && node.getId() != null && !node.getId().isBlank()) {
         GoogleAnalyticsEvent googleAnalyticsEvent = new GoogleAnalyticsEvent(node.getId(), this.getPath(node));
         this.bus.rpcAsync(SendEvent.INSTANCE, googleAnalyticsEvent, e -> {});
      }
   }

   private String getPath(Node node) {
      StringBuilder sb = new StringBuilder(node.getId());

      for (Node parent = node.getParent(); parent != null; parent = parent.getParent()) {
         if (parent.getId() != null && !parent.getId().isBlank()) {
            sb.insert(0, parent.getId() + "_");
         }
      }

      return sb.toString();
   }
}
