package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.mapper;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.BduApplication;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 2,
   xi = 48,
   d1 = "\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a8\u0006\u0004",
   d2 = {
         "appAssistModeToConfigId",
         "",
         "appAssistMode",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/data/BduApplication;",
         "domain-framework"
   }
)
public final class DomainFrameworkMappersKt {
   @Nullable
   public static final String appAssistModeToConfigId(@Nullable BduApplication appAssistMode) {
      return appAssistMode != null ? appAssistMode.getConfigId() : null;
   }
}
