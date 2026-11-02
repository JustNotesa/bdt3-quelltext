package com.bosch.ebike.diagnostic.bdp.ui.view.common.details.formatter;

import com.bosch.ebike.bes3.messagebus.DriveUnitFeaturePropertiesRelease1;
import com.bosch.ebike.bes3.messagebus.RemoteControlFeaturePropertiesRelease2;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.CalibrationType;
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.FilterResult;
import com.bosch.ebike.diagnostic.bdp.ui.data.details.provider.BdDetailInfoNew;
import com.bosch.ebike.diagnostic.bdp.ui.data.details.provider.DataPointFilter;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetail;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.AbsBrakeHoseLengthFromCaliper;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.AbsBrakeHoseLengthFromMasterCylinder;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.AbsCalibrationType;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BcmLatestGnssTimestamp;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BduFeaturePropertiesRelease1;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BduLockFeatureEnabled;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BduLocked;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.Bes2BikeLightConfiguration;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.Bes3BikeLightConfiguration;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BikeLightAvailable;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BikeLightPower;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BrcFeaturePropertiesRelease2;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.ModemFirmwareVersion;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.SystemLockFeatureEnabled;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.SystemLocked;
import java.time.Instant;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\u0010\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0002J\u001a\u0010\b\u001a\u00020\u00042\u0010\u0010\t\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0002J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0002J\u001a\u0010\r\u001a\u00020\u00042\u0010\u0010\t\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0002J\u0017\u0010\u000e\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0002\u00a2\u0006\u0002\u0010\u0011J\u0012\u0010\u0012\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0002J\u001a\u0010\u0015\u001a\u00020\u00042\u0010\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0002JJ\u0010\u0016\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0017\"\u0004\b\u0001\u0010\u00182\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u0002H\u0017\u0012\u0004\u0012\u0002H\u00180\u001a2\u0010\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u00062\u0010\u0010\t\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006\u00a8\u0006\u001b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/common/details/formatter/HardwareDetailFormatterFilter;",
         "",
         "()V",
         "applyAbsHoseFilter",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/FilterResult;",
         "bdDetailInfoList",
         "",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetail;",
         "applyBduLockFilter",
         "dependencies",
         "applyBlankFilter",
         "str",
         "",
         "applyBrcLockFilter",
         "applyLatestGnssTimestampFilter",
         "value",
         "",
         "(Ljava/lang/Long;)Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/FilterResult;",
         "applyLightAvailableFilter",
         "lightAvailableConfiguration",
         "Lcom/bosch/ebike/diagnostic/service/bes3/data/Bes3BikeLightConfiguration;",
         "applyLightAvailableFilterOld",
         "filterDetail",
         "T",
         "S",
         "bdDetailInfo",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailInfoNew;",
         "bdp-ui"
   }
)
public final class HardwareDetailFormatterFilter {
   @NotNull
   public final <T, S> FilterResult filterDetail(
      @NotNull BdDetailInfoNew<T, S> bdDetailInfo,
      @NotNull List<? extends DiagnosticDetail<?>> bdDetailInfoList,
      @NotNull List<? extends DiagnosticDetail<?>> dependencies
   ) {
      Intrinsics.checkNotNullParameter(bdDetailInfo, "bdDetailInfo");
      Intrinsics.checkNotNullParameter(bdDetailInfoList, "bdDetailInfoList");
      Intrinsics.checkNotNullParameter(dependencies, "dependencies");
      DiagnosticDetailId detailId = bdDetailInfo.getDetailId();
      FilterResult filterResult;
      if (Intrinsics.areEqual(detailId, AbsBrakeHoseLengthFromCaliper.INSTANCE)) {
         filterResult = this.applyAbsHoseFilter(bdDetailInfoList);
      } else if (Intrinsics.areEqual(detailId, AbsBrakeHoseLengthFromMasterCylinder.INSTANCE)) {
         filterResult = this.applyAbsHoseFilter(bdDetailInfoList);
      } else if (Intrinsics.areEqual(detailId, BcmLatestGnssTimestamp.INSTANCE)) {
         Object gnssTimestampValue = bdDetailInfo.getValue();
         filterResult = this.applyLatestGnssTimestampFilter(gnssTimestampValue instanceof Long ? (Long)gnssTimestampValue : null);
      } else if (Intrinsics.areEqual(detailId, ModemFirmwareVersion.INSTANCE)) {
         Object modemFirmwareVersion = bdDetailInfo.getValue();
         filterResult = this.applyBlankFilter(modemFirmwareVersion instanceof String ? (String)modemFirmwareVersion : null);
      } else if (Intrinsics.areEqual(detailId, BduLockFeatureEnabled.INSTANCE)) {
         filterResult = this.applyBduLockFilter(dependencies);
      } else if (Intrinsics.areEqual(detailId, BduLocked.INSTANCE)) {
         filterResult = this.applyBduLockFilter(dependencies);
      } else if (Intrinsics.areEqual(detailId, Bes2BikeLightConfiguration.INSTANCE)) {
         filterResult = FilterResult.PASSED;
      } else if (Intrinsics.areEqual(detailId, Bes3BikeLightConfiguration.INSTANCE)) {
         Object bikeLightConfiguration = bdDetailInfo.getValue();
         filterResult = this.applyLightAvailableFilter(
            bikeLightConfiguration instanceof com.bosch.ebike.diagnostic.service.bes3.data.Bes3BikeLightConfiguration
               ? (com.bosch.ebike.diagnostic.service.bes3.data.Bes3BikeLightConfiguration)bikeLightConfiguration
               : null
         );
      } else {
         filterResult = Intrinsics.areEqual(detailId, BikeLightPower.INSTANCE)
            ? this.applyLightAvailableFilterOld(bdDetailInfoList)
            : (
               Intrinsics.areEqual(detailId, SystemLockFeatureEnabled.INSTANCE)
                  ? this.applyBrcLockFilter(dependencies)
                  : (Intrinsics.areEqual(detailId, SystemLocked.INSTANCE) ? this.applyBrcLockFilter(dependencies) : FilterResult.PASSED)
            );
      }

      return filterResult;
   }

   private final FilterResult applyAbsHoseFilter(List<? extends DiagnosticDetail<?>> bdDetailInfoList) {
      Iterable details = bdDetailInfoList;
      Iterator iterator = details.iterator();

      Object matchingDetail;
      while (true) {
         if (iterator.hasNext()) {
            Object element = iterator.next();
            DiagnosticDetail it = (DiagnosticDetail)element;
            if (!Intrinsics.areEqual(it.getDetail(), AbsCalibrationType.INSTANCE)) {
               continue;
            }

            matchingDetail = element;
            break;
         }

         matchingDetail = null;
         break;
      }

      Object absCalibrationTypeValue = (DiagnosticDetail)matchingDetail != null ? ((DiagnosticDetail)matchingDetail).getValue() : null;
      String absCalibrationType = absCalibrationTypeValue instanceof String ? (String)absCalibrationTypeValue : null;
      return CalibrationType.hasBrakeHoses(absCalibrationType) ? FilterResult.PASSED : FilterResult.NOT_APPLICABLE;
   }

   private final FilterResult applyLatestGnssTimestampFilter(Long value) {
      if (value == null) {
         return FilterResult.NOT_AVAILABLE;
      }

      Instant instant = Instant.ofEpochSecond(value, 0L);
      return instant.isBefore(DataPointFilter.Companion.getYEAR_2000()) ? FilterResult.NOT_AVAILABLE : FilterResult.PASSED;
   }

   private final FilterResult applyBlankFilter(String str) {
      return StringUtils.isBlank(str) ? FilterResult.NOT_AVAILABLE : FilterResult.PASSED;
   }

   private final FilterResult applyBduLockFilter(List<? extends DiagnosticDetail<?>> dependencies) {
      Iterable details = dependencies;
      Iterator iterator = details.iterator();

      Object matchingDetail;
      while (true) {
         if (iterator.hasNext()) {
            Object element = iterator.next();
            DiagnosticDetail it = (DiagnosticDetail)element;
            if (!Intrinsics.areEqual(it.getDetail(), BduFeaturePropertiesRelease1.INSTANCE)) {
               continue;
            }

            matchingDetail = element;
            break;
         }

         matchingDetail = null;
         break;
      }

      DiagnosticDetail bduFeatureDetail = (DiagnosticDetail)matchingDetail;
      Object featurePropertiesValue = bduFeatureDetail != null ? bduFeatureDetail.getValue() : null;
      DriveUnitFeaturePropertiesRelease1 featureProperties = featurePropertiesValue instanceof DriveUnitFeaturePropertiesRelease1
         ? (DriveUnitFeaturePropertiesRelease1)featurePropertiesValue
         : null;
      return featureProperties != null && featureProperties.getComponentLockingSupport() ? FilterResult.PASSED : FilterResult.NOT_AVAILABLE;
   }

   private final FilterResult applyBrcLockFilter(List<? extends DiagnosticDetail<?>> dependencies) {
      Iterable details = dependencies;
      Iterator iterator = details.iterator();

      Object matchingDetail;
      while (true) {
         if (iterator.hasNext()) {
            Object element = iterator.next();
            DiagnosticDetail it = (DiagnosticDetail)element;
            if (!Intrinsics.areEqual(it.getDetail(), BrcFeaturePropertiesRelease2.INSTANCE)) {
               continue;
            }

            matchingDetail = element;
            break;
         }

         matchingDetail = null;
         break;
      }

      DiagnosticDetail brcFeatureDetail = (DiagnosticDetail)matchingDetail;
      Object featurePropertiesValue = brcFeatureDetail != null ? brcFeatureDetail.getValue() : null;
      RemoteControlFeaturePropertiesRelease2 featureProperties = featurePropertiesValue instanceof RemoteControlFeaturePropertiesRelease2
         ? (RemoteControlFeaturePropertiesRelease2)featurePropertiesValue
         : null;
      return featureProperties != null && featureProperties.getSystemLocking() ? FilterResult.PASSED : FilterResult.NOT_AVAILABLE;
   }

   private final FilterResult applyLightAvailableFilter(com.bosch.ebike.diagnostic.service.bes3.data.Bes3BikeLightConfiguration lightAvailableConfiguration) {
      Boolean lightAvailable = lightAvailableConfiguration != null ? lightAvailableConfiguration.getLightAvailable() : null;
      return Intrinsics.areEqual(true, lightAvailable) ? FilterResult.PASSED : FilterResult.NOT_APPLICABLE;
   }

   private final FilterResult applyLightAvailableFilterOld(List<? extends DiagnosticDetail<?>> bdDetailInfoList) {
      Iterable details = bdDetailInfoList;
      Iterator iterator = details.iterator();

      Object matchingDetail;
      while (true) {
         if (iterator.hasNext()) {
            Object element = iterator.next();
            DiagnosticDetail it = (DiagnosticDetail)element;
            if (!Intrinsics.areEqual(it.getDetail(), BikeLightAvailable.INSTANCE)) {
               continue;
            }

            matchingDetail = element;
            break;
         }

         matchingDetail = null;
         break;
      }

      DiagnosticDetail lightAvailableDetail = (DiagnosticDetail)matchingDetail;
      Object lightAvailableValue = lightAvailableDetail != null ? lightAvailableDetail.getValue() : null;
      Boolean lightAvailable = lightAvailableValue instanceof Boolean ? (Boolean)lightAvailableValue : null;
      return Intrinsics.areEqual(lightAvailable, true) ? FilterResult.PASSED : FilterResult.NOT_APPLICABLE;
   }
}
