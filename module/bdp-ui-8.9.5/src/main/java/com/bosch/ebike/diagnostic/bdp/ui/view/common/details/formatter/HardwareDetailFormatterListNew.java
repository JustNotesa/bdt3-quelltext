package com.bosch.ebike.diagnostic.bdp.ui.view.common.details.formatter;

import com.bosch.ebike.diagnostic.bdp.ui.data.details.provider.BdDetailInfoListNew;
import com.bosch.ebike.diagnostic.bdp.ui.data.details.provider.BdDetailInfoNew;
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetail;
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId;
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.BootloaderSoftwareVersion;
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.HardwareSoftwareVersion;
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.HardwareVersion;
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.ManufacturingDate;
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.PartNumber;
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.ProductCode;
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.SerialNumber;
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.SoftwareVersion;
import com.vdurmont.semver4j.Semver;
import javax.inject.Inject;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J$\u0010\u0005\u001a\f\u0012\u0004\u0012\u0002H\u0007\u0012\u0002\b\u00030\u0006\"\u0004\b\u0000\u0010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00070\tJ5\u0010\n\u001a\u000e\u0012\u0004\u0012\u0002H\u0007\u0012\u0004\u0012\u0002H\u000b0\u0006\"\u0004\b\u0000\u0010\u0007\"\u0004\b\u0001\u0010\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u0002H\u0007\u0012\u0004\u0012\u0002H\u000b0\u0006H\u0082\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/common/details/formatter/HardwareDetailFormatterListNew;",
         "",
         "oldList",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailInfoListNew;",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailInfoListNew;)V",
         "getDetailInfo",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailInfoNew;",
         "T",
         "detail",
         "Lcom/bosch/ebike/diagnostic/feature/common/detail/HardwareDetail;",
         "typeCheck",
         "S",
         "it",
         "bdp-ui"
   }
)
@ExperimentalUnsignedTypes
public final class HardwareDetailFormatterListNew {
   @NotNull
   private final BdDetailInfoListNew oldList;

   @Inject
   public HardwareDetailFormatterListNew(@NotNull BdDetailInfoListNew oldList) {
      super();
      Intrinsics.checkNotNullParameter(oldList, "oldList");
      this.oldList = oldList;
   }

   @NotNull
   public final <T> BdDetailInfoNew<T, ?> getDetailInfo(@NotNull HardwareDetail<T> detail) {
      Intrinsics.checkNotNullParameter(detail, "detail");
      HardwareDetailId detailId = detail.getDetail();
      BdDetailInfoNew detailInfo;
      if (detailId instanceof HardwareSoftwareVersion) {
         BdDetailInfoListNew hardwareSoftwareVersionList = this.oldList;
         Object it$iv = detail.getValue();
         BdDetailInfoNew it$ivx = hardwareSoftwareVersionList.getHardwareSoftwareVersion(it$iv instanceof Semver ? (Semver)it$iv : null);
         detailInfo = it$ivx;
      } else if (detailId instanceof HardwareVersion) {
         BdDetailInfoListNew hardwareVersionList = this.oldList;
         Object hardwareVersionValue = detail.getValue();
         BdDetailInfoNew it$iv = hardwareVersionList.getHardwareVersion(hardwareVersionValue instanceof Semver ? (Semver)hardwareVersionValue : null);
         detailInfo = it$iv;
      } else if (detailId instanceof PartNumber) {
         BdDetailInfoListNew partNumberList = this.oldList;
         Object partNumberValue = detail.getValue();
         BdDetailInfoNew it$iv = partNumberList.getPartNumber(partNumberValue instanceof String ? (String)partNumberValue : null);
         detailInfo = it$iv;
      } else if (detailId instanceof ProductCode) {
         BdDetailInfoListNew productCodeList = this.oldList;
         Object productCodeValue = detail.getValue();
         BdDetailInfoNew it$iv = productCodeList.getProductCode(productCodeValue instanceof String ? (String)productCodeValue : null);
         detailInfo = it$iv;
      } else if (detailId instanceof SerialNumber) {
         BdDetailInfoListNew serialNumberList = this.oldList;
         Object serialNumberValue = detail.getValue();
         BdDetailInfoNew it$iv = serialNumberList.getSerialNumber(serialNumberValue instanceof String ? (String)serialNumberValue : null);
         detailInfo = it$iv;
      } else if (detailId instanceof SoftwareVersion) {
         BdDetailInfoListNew softwareVersionList = this.oldList;
         Object softwareVersionValue = detail.getValue();
         BdDetailInfoNew it$iv = softwareVersionList.getSoftwareVersion(softwareVersionValue instanceof Semver ? (Semver)softwareVersionValue : null);
         detailInfo = it$iv;
      } else if (detailId instanceof BootloaderSoftwareVersion) {
         BdDetailInfoListNew bootloaderSoftwareVersionList = this.oldList;
         Object bootloaderSoftwareVersionValue = detail.getValue();
         BdDetailInfoNew it$iv = bootloaderSoftwareVersionList.getBootloaderSoftwareVersion(bootloaderSoftwareVersionValue instanceof Semver ? (Semver)bootloaderSoftwareVersionValue : null);
         detailInfo = it$iv;
      } else {
         if (!(detailId instanceof ManufacturingDate)) {
            throw new NoWhenBranchMatchedException();
         }

         BdDetailInfoListNew manufacturingDateList = this.oldList;
         Object manufacturingDateValue = detail.getValue();
         BdDetailInfoNew it$iv = manufacturingDateList.getManufacturingDate(manufacturingDateValue instanceof String ? (String)manufacturingDateValue : null);
         detailInfo = it$iv;
      }

      BdDetailInfoNew result = detailInfo;
      Intrinsics.checkNotNull(
         result,
         "null cannot be cast to non-null type com.bosch.ebike.diagnostic.bdp.ui.data.details.provider.BdDetailInfoNew<T of com.bosch.ebike.diagnostic.bdp.ui.view.common.details.formatter.HardwareDetailFormatterListNew.getDetailInfo, *>"
      );
      return result;
   }

   private final <T, S> BdDetailInfoNew<T, S> typeCheck(BdDetailInfoNew<T, S> it) {
      return it;
   }
}
