package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tree;

import java.util.List;

public interface TableSelectionModel {
   void clearSelection();

   void selectConfigurationsById(List<Long> configDbIds);
}
