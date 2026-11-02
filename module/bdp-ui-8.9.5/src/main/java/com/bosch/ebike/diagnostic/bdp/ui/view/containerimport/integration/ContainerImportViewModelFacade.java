package com.bosch.ebike.diagnostic.bdp.ui.view.containerimport.integration;

import com.bosch.ebike.diagnostic.bdp.ui.view.containerimport.model.ImportContainer;
import java.util.List;

public interface ContainerImportViewModelFacade {
   void switchToImportActiveMode(List<ImportContainer> containers);

   void switchToSourceChooseMode();

   void onCloseActionTriggered();
}
