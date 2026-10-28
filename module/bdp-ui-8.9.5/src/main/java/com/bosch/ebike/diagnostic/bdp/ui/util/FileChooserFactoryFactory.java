package com.bosch.ebike.diagnostic.bdp.ui.util;

import com.bosch.ebike.diagnostic.base.ui.system.FileChooserFactory;

public class FileChooserFactoryFactory {
   public FileChooserFactory createFactory(boolean isTestMode) {
      return FileChooserFactory.createFactory(isTestMode);
   }
}
