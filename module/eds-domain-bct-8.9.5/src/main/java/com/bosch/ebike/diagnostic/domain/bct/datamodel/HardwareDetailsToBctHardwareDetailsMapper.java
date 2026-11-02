package com.bosch.ebike.diagnostic.domain.bct.datamodel;

import com.bosch.ebike.diagnostic.common.common.util.SemverUtils;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDetail;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDetailId;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctHardwareDetails;
import com.bosch.ebike.diagnostic.feature.common.detail.DetailGroup;
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetails;
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.HardwareVersion;
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.PartNumber;
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.ProductCode;
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.SerialNumber;
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.SoftwareVersion;
import com.google.common.collect.LinkedListMultimap;
import com.google.common.collect.ListMultimap;
import com.vdurmont.semver4j.Semver;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u0016\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004J\u0019\u0010\u0005\u001a\u00020\u00032\u000e\u0010\u0006\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0002H\u0096\u0002\u00a8\u0006\u0007",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/bct/datamodel/HardwareDetailsToBctHardwareDetailsMapper;",
         "Lkotlin/Function1;",
         "Lcom/bosch/ebike/diagnostic/feature/common/detail/HardwareDetails;",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctHardwareDetails;",
         "()V",
         "invoke",
         "hardwareDetails",
         "eds-domain-bct"
   }
)
public final class HardwareDetailsToBctHardwareDetailsMapper implements Function1<HardwareDetails<?, ?>, BctHardwareDetails> {
   @NotNull
   public static final HardwareDetailsToBctHardwareDetailsMapper INSTANCE = new HardwareDetailsToBctHardwareDetailsMapper();

   private HardwareDetailsToBctHardwareDetailsMapper() {
   }

   @NotNull
   public BctHardwareDetails invoke(@NotNull HardwareDetails<?, ?> hardwareDetails) {
      Intrinsics.checkNotNullParameter(hardwareDetails, "hardwareDetails");
      ListMultimap groupsValue = LinkedListMultimap.create();
      Intrinsics.checkNotNullExpressionValue(groupsValue, "create()");
      ListMultimap groups = groupsValue;
      groupsValue = groups;
      DetailGroup detailGroup = DetailGroup.MANUFACTURE_INFO;
      BctDetail[] details = new BctDetail[5];
      details[0] = new BctDetail<>(new BctDetailId.WrappedHardwareDetailId<>(PartNumber.INSTANCE), hardwareDetails.getPartNumber());
      BctDetailId productCodeDetailId = new BctDetailId.WrappedHardwareDetailId<>(ProductCode.INSTANCE);
      Object productCode = hardwareDetails.getProductCode();
      details[1] = new BctDetail<>(productCodeDetailId, productCode != null ? productCode.toString() : null);
      details[2] = new BctDetail<>(new BctDetailId.WrappedHardwareDetailId<>(SerialNumber.INSTANCE), hardwareDetails.getSerialNumber());
      BctDetail[] detailsValue = details;
      byte detailIndex = 3;
      BctDetailId detailId = new BctDetailId.WrappedHardwareDetailId<>(HardwareVersion.INSTANCE);
      String version = hardwareDetails.getHwVersion();
      Semver hwVersionSemver;
      if (version != null) {
         String hwVersionString = version;
         String hwVersionToParse = hwVersionString;
         BctDetailId detailIdCopy = detailId;
         byte detailIndexCopy = 3;
         BctDetail[] detailsCopy = details;
         DetailGroup detailGroupCopy = detailGroup;
         ListMultimap groupsCopy = groups;
         Semver parsedHwVersion = SemverUtils.tryParseVersionSafe$default(hwVersionToParse, null, 2, null);
         groupsValue = groupsCopy;
         detailGroup = detailGroupCopy;
         detailsValue = detailsCopy;
         detailIndex = detailIndexCopy;
         detailId = detailIdCopy;
         hwVersionSemver = parsedHwVersion;
      } else {
         hwVersionSemver = null;
      }

      Semver hwVersion = hwVersionSemver;
      BctDetailId hwVersionDetailId = detailId;
      detailsValue[detailIndex] = new BctDetail<>(hwVersionDetailId, hwVersion);
      detailsValue = details;
      detailIndex = 4;
      detailId = new BctDetailId.WrappedHardwareDetailId<>(SoftwareVersion.INSTANCE);
      version = hardwareDetails.getSwVersion();
      Semver swVersionSemver;
      if (version != null) {
         String swVersionString = version;
         String swVersionToParse = swVersionString;
         BctDetailId swDetailIdCopy = detailId;
         byte swDetailIndexCopy = 4;
         BctDetail[] swDetailsCopy = details;
         DetailGroup swDetailGroupCopy = detailGroup;
         ListMultimap swGroupsCopy = groupsValue;
         Semver parsedSwVersion = SemverUtils.tryParseVersionSafe$default(swVersionToParse, null, 2, null);
         groupsValue = swGroupsCopy;
         detailGroup = swDetailGroupCopy;
         detailsValue = swDetailsCopy;
         detailIndex = swDetailIndexCopy;
         detailId = swDetailIdCopy;
         swVersionSemver = parsedSwVersion;
      } else {
         swVersionSemver = null;
      }

      Semver swVersion = swVersionSemver;
      BctDetailId swVersionDetailId = detailId;
      detailsValue[detailIndex] = new BctDetail<>(swVersionDetailId, swVersion);
      groupsValue.putAll(detailGroup, CollectionsKt.listOf(details));
      return new BctHardwareDetails(groups);
   }
}
