package com.bosch.ebike.diagnostic.bdp.ui.common.control.callout;

import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutProperty;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.ModuleId;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class BdApplicationCalloutProperty extends BdCalloutProperty {
   private List<ModuleId> supportedModules;

   public BdApplicationCalloutProperty(ModuleId... modules) {
      this.supportedModules = new ArrayList<>(Arrays.asList(modules));
   }

   public Boolean isModuleSupported(ModuleId module) {
      return this.supportedModules.contains(module);
   }
}
