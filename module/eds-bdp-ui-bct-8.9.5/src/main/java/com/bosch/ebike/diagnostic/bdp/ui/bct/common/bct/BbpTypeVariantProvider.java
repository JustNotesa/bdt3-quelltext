package com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct;

import com.bosch.ebike.diagnostic.base.domain.bike.service.bike.subcomponents.BatteryParticipant;
import com.bosch.ebike.diagnostic.base.domain.framework.util.ProductCodeUtils;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import java.util.Map;
import kotlin.Metadata;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a8\u0006\u0007",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/common/bct/BbpTypeVariantProvider;",
         "",
         "()V",
         "getBbpTypeVariant",
         "Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;",
         "productCode",
         "",
         "eds-bdp-ui-bct"
   }
)
public final class BbpTypeVariantProvider {
   @Nullable
   public final TYPE_VARIANT getBbpTypeVariant(@Nullable String productCode) {
      TYPE_VARIANT typeVariant;
      if (StringUtils.isNotBlank(productCode)) {
         Map batteries = BatteryParticipant.getBatteryMap();
         String key = ProductCodeUtils.determineKey(productCode, batteries.keySet());
         typeVariant = (TYPE_VARIANT)batteries.get(key);
      } else {
         typeVariant = null;
      }

      return typeVariant;
   }
}
