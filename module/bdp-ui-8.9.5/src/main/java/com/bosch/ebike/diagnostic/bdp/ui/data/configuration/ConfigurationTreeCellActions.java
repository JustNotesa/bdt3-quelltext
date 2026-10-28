package com.bosch.ebike.diagnostic.bdp.ui.data.configuration;

import javafx.beans.binding.BooleanBinding;
import javafx.beans.property.ReadOnlyBooleanProperty;

public interface ConfigurationTreeCellActions {
   BooleanBinding adaptableProperty();

   ReadOnlyBooleanProperty clippedProperty();

   ReadOnlyBooleanProperty renameModeProperty();

   boolean setRenameMode(boolean var1);

   ReadOnlyBooleanProperty contextMenuShowingProperty();

   boolean showContextMenu(boolean var1);
}
