package com.bosch.ebike.diagnostic.domain.bct.datamodel;

import com.bosch.ebike.diagnostic.common.common.util.SemverUtils;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BbpDetails;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDetail;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDetailId;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctHardwareDetails;
import com.bosch.ebike.diagnostic.feature.common.detail.DetailGroup;
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.BootloaderSoftwareVersion;
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.ManufacturingDate;
import com.google.common.collect.ListMultimap;
import com.vdurmont.semver4j.Semver;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004J\u0011\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0096\u0002\u00a8\u0006\u0007",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/bct/datamodel/BbpDetailsToBctHardwareDetailsMapper;",
         "Lkotlin/Function1;",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BbpDetails;",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctHardwareDetails;",
         "()V",
         "invoke",
         "bbpDetails",
         "eds-domain-bct"
   }
)
public final class BbpDetailsToBctHardwareDetailsMapper implements Function1<BbpDetails, BctHardwareDetails> {
   @NotNull
   public static final BbpDetailsToBctHardwareDetailsMapper INSTANCE = new BbpDetailsToBctHardwareDetailsMapper();

   private BbpDetailsToBctHardwareDetailsMapper() {
   }

   @NotNull
   public BctHardwareDetails invoke(@NotNull BbpDetails bbpDetails) {
      Intrinsics.checkNotNullParameter(bbpDetails, "bbpDetails");
      ListMultimap hwDetailGroups = HardwareDetailsToBctHardwareDetailsMapper.INSTANCE.invoke(bbpDetails).getGroups();
      hwDetailGroups.get(DetailGroup.MANUFACTURE_INFO)
         .add(3, new BctDetail<>(new BctDetailId.WrappedHardwareDetailId<>(ManufacturingDate.INSTANCE), bbpDetails.getManufacturingDate()));
      ListMultimap groups = hwDetailGroups;
      DetailGroup detailGroup = DetailGroup.MANUFACTURE_INFO;
      BctDetailId detailId = new BctDetailId.WrappedHardwareDetailId<>(BootloaderSoftwareVersion.INSTANCE);
      String bootloaderVersion = bbpDetails.getBootloaderVersion();
      Semver semver;
      if (bootloaderVersion != null) {
         String it = bootloaderVersion;
         BctDetailId detailIdValue = detailId;
         DetailGroup detailGroupValue = detailGroup;
         ListMultimap groupsValue = hwDetailGroups;
         Semver parsedVersion = SemverUtils.tryParseVersionSafe$default(it, null, 2, null);
         groups = groupsValue;
         detailGroup = detailGroupValue;
         detailId = detailIdValue;
         semver = parsedVersion;
      } else {
         semver = null;
      }

      Semver version = semver;
      BctDetailId bootloaderDetailId = detailId;
      groups.put(detailGroup, new BctDetail<>(bootloaderDetailId, version));
      hwDetailGroups.put(DetailGroup.COMPONENT_INFO, new BctDetail<>(BctDetailId.NumberOfFullChargeCycles.INSTANCE, bbpDetails.getFullChargeCycles()));
      hwDetailGroups.put(DetailGroup.COMPONENT_INFO, new BctDetail<>(BctDetailId.NominalCapacity.INSTANCE, bbpDetails.getNominalCapacity()));
      hwDetailGroups.put(DetailGroup.COMPONENT_INFO, new BctDetail<>(BctDetailId.Soc.INSTANCE, bbpDetails.getSoc()));
      return new BctHardwareDetails(hwDetailGroups);
   }
}
