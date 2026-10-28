package com.bosch.ebike.diagnostic.bdp.ui.common.view;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.StringProperty;

public interface BdModuleStatusArea {
   StringProperty idOwnerName();

   BooleanProperty deactivatedProperty();

   BooleanProperty backButtonVisibleProperty();

   BooleanProperty componentIssuesVisibleProperty();

   BooleanProperty subTextProductionModeProperty();

   BooleanProperty componentsHeaderVisibleProperty();

   BooleanProperty boschSystemTileVisibleProperty();

   BooleanProperty bikeNotConnectedTileVisibleProperty();

   BooleanProperty notConnectedIconVisibleProperty();
}
