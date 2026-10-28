package com.bosch.ebike.diagnostic.bdp.ui.view.containerimport;

import com.bosch.ebike.diagnostic.bdp.ui.view.containerimport.exception.ContainerParsingException;
import com.bosch.ebike.diagnostic.bdp.ui.view.containerimport.model.ImportContainer;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import java.io.File;
import java.util.List;
import java.util.Set;
import javafx.beans.property.BooleanProperty;

public interface ContainerImportManager {
   ErrorResult bdpVersionToLow = new ErrorResult();

   List<ImportContainer> parseLocalContainers(List<File> var1) throws ContainerParsingException;

   BooleanProperty isLoggedInProperty();

   List<ImportContainer> downloadContainers(List<ImportContainer> var1);

   void cancelContainerDownload(ImportContainer var1);

   SubscribableProgress importContainers(Set<ImportContainer> var1);

   void onCloseActionTriggered();

   static boolean extensionIsValid(File e) {
      return e.getName().toLowerCase().endsWith(".cff4") || e.getName().toLowerCase().endsWith(".bpc");
   }
}
