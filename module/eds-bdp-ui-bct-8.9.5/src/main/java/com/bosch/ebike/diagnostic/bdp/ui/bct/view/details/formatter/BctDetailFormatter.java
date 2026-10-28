package com.bosch.ebike.diagnostic.bdp.ui.bct.view.details.formatter;

import com.bosch.ebike.diagnostic.bdp.ui.common.control.details.BdDetail;
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.formatter.HardwareDetailFormatter;
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BdDetailInfo;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDetail;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J \u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\t0\b\"\u0004\b\u0000\u0010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\t0\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/details/formatter/BctDetailFormatter;",
         "",
         "hardwareDetailFormatter",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/formatter/HardwareDetailFormatter;",
         "detailList",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/details/formatter/BctDetailFormatterList;",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/formatter/HardwareDetailFormatter;Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/details/formatter/BctDetailFormatterList;)V",
         "toBdDetail",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/control/details/BdDetail;",
         "T",
         "detail",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctDetail;",
         "eds-bdp-ui-bct"
   }
)
public final class BctDetailFormatter {
   @NotNull
   private final HardwareDetailFormatter hardwareDetailFormatter;
   @NotNull
   private final BctDetailFormatterList detailList;

   @Inject
   private BctDetailFormatter(HardwareDetailFormatter hardwareDetailFormatter, BctDetailFormatterList detailList) {
      this.hardwareDetailFormatter = hardwareDetailFormatter;
      this.detailList = detailList;
   }

   @NotNull
   public final <T> BdDetail<T> toBdDetail(@NotNull BctDetail<T> detail) {
      Intrinsics.checkNotNullParameter(detail, "detail");
      BdDetailInfo bdDetailInfo = this.detailList.getDetailInfo(detail);
      return this.hardwareDetailFormatter.toBdDetail(bdDetailInfo, (T)detail.getValue());
   }
}
