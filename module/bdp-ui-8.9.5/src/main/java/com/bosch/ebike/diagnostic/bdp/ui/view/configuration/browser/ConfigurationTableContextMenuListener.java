package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser;

public interface ConfigurationTableContextMenuListener {
   void actionSelected(ConfigurationTableContextMenuListener.Action action);

   enum Action {
      EDIT,
      COPY,
      PATH_COPY,
      CUT,
      PASTE,
      EXPORT,
      DELETE,
      RELEASE_FOR_PRODUCTION,
      RETRACT_FROM_PRODUCTION;
   }
}
