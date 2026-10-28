package com.bosch.ebike.diagnostic.bdp.ui.view.assistmodes.bes3;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.IbdVersionInfoBes3;
import com.bosch.ebike.diagnostic.bdp.domain.service.assistmode.AssistMode;
import com.bosch.ebike.diagnostic.bdp.domain.service.assistmode.AssistModeAddress.Methods.GetInstallableAssistModes;
import com.bosch.ebike.diagnostic.bdp.domain.service.assistmode.AssistModeAddress.Methods.GetRemovableAssistModes;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModuleModel;
import java.util.Collection;
import java.util.Collections;

public class Bes3AssistModeDetailsModel extends BdModuleModel {
   public Collection<AssistMode> getInstallableAssistModes(Collection<IbdVersionInfoBes3> obcAssistModes) {
      return this.getBus().rpcSync(GetInstallableAssistModes.INSTANCE, obcAssistModes).orElse(Collections.emptySet());
   }

   public Collection<AssistMode> getRemovableAssistModes(Collection<IbdVersionInfoBes3> obcAssistModes) {
      return this.getBus().rpcSync(GetRemovableAssistModes.INSTANCE, obcAssistModes).orElse(Collections.emptySet());
   }
}
