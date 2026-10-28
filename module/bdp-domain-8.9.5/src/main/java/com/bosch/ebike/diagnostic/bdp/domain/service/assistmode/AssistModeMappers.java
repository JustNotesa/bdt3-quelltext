package com.bosch.ebike.diagnostic.bdp.domain.service.assistmode;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.IbdAssistMode;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.IbdVersionInfoBes3;
import com.google.common.base.Strings;

public class AssistModeMappers {
   private AssistModeMappers() {
   }

   public static AssistMode getAssistMode(IbdVersionInfoBes3 ibdVersionInfo) {
      return ibdVersionInfo == null
         ? null
         : new AssistMode(
            Strings.nullToEmpty(ibdVersionInfo.getId()), Strings.nullToEmpty(ibdVersionInfo.getName()), Strings.nullToEmpty(ibdVersionInfo.getDescription())
         );
   }

   public static AssistMode getAssistMode(IbdAssistMode ibdAssistMode) {
      return ibdAssistMode == null ? null : new AssistMode(ibdAssistMode.getId(), ibdAssistMode.getShortName(), ibdAssistMode.getLongName());
   }
}
