package com.bosch.ebike.diagnostic.base.ui.control.base;

import com.google.inject.Inject;

public class ControlGoogleAnalyticsEventDispatcherFactory {
   @Inject
   private static ControlGoogleAnalyticsEventDispatcher controlGoogleAnalyticsEventDispatcher;

   private ControlGoogleAnalyticsEventDispatcherFactory() {
   }

   public static ControlGoogleAnalyticsEventDispatcher getControlGoogleAnalyticsEventDispatcherInstance() {
      return controlGoogleAnalyticsEventDispatcher;
   }
}
