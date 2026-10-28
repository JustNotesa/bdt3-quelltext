package com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider;

import com.bosch.ebike.diagnostic.bdp.ui.common.control.details.BdDetail;
import java.util.List;

public interface BdDetailManager {
   <T> BdDetail<T> addDataPointWithValue(BdDetailInfo<T, ?> var1, T var2);

   List<BdDetail<?>> getDetails();
}
