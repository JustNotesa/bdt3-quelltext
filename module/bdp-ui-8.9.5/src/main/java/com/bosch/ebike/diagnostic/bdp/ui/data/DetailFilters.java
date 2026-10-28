package com.bosch.ebike.diagnostic.bdp.ui.data;

import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.ArticleNumber;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.Brand;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.FullPath;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.GearshiftTypeId;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.HighPowerPortConfigurableIbd;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.HighPowerPortStatus;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.LowPowerPortConfigurableIbd;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.LowPowerPortStatus;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.MaxSpeedId;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.MultiPurposePortConfigurableIbd;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.MultiPurposePortStatus;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.Name;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.ProductLineId;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.ReleaseSet;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import org.jetbrains.annotations.NotNull;

public class DetailFilters {
   private DetailFilters() {
   }

   @NotNull
   public static Predicate<Detail<?>> getRemoteConfigChangeBlacklistFilter() {
      Set<Detail<?>> filteredDetails = Set.of(
         ReleaseSet.INSTANCE,
         FullPath.INSTANCE,
         MaxSpeedId.INSTANCE,
         ProductLineId.INSTANCE,
         GearshiftTypeId.INSTANCE,
         Brand.INSTANCE,
         ArticleNumber.INSTANCE,
         Name.INSTANCE
      );
      return detail -> !filteredDetails.contains(detail);
   }

   @NotNull
   public static Predicate<Detail<?>> getRemoteConfigChangePowerPortFilter(boolean hasMpp) {
      List noMpp = List.of(
         LowPowerPortStatus.INSTANCE, LowPowerPortConfigurableIbd.INSTANCE, HighPowerPortStatus.INSTANCE, HighPowerPortConfigurableIbd.INSTANCE
      );
      List yesMpp = List.of(MultiPurposePortStatus.INSTANCE, MultiPurposePortConfigurableIbd.INSTANCE);
      return it -> {
         if (noMpp.contains(it)) {
            return !hasMpp;
         } else {
            return yesMpp.contains(it) ? hasMpp : true;
         }
      };
   }
}
