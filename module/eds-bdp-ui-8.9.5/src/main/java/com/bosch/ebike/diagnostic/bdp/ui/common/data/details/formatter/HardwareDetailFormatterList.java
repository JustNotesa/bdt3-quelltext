package com.bosch.ebike.diagnostic.bdp.ui.common.data.details.formatter;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BdDetailInfo;
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BdDetailInfoListBase;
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
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J.\u0010\u000b\u001a\f\u0012\u0004\u0012\u0002H\r\u0012\u0002\b\u00030\f\"\u0004\b\u0000\u0010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\r0\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0011J?\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u0002H\u00130\f\"\u0004\b\u0000\u0010\r\"\u0004\b\u0001\u0010\u0013*\b\u0012\u0004\u0012\u0002H\r0\u00142\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u0002H\u00130\fH\u0082\bR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0016",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/formatter/HardwareDetailFormatterList;",
         "",
         "oldList",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/BdDetailInfoListBase;",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/BdDetailInfoListBase;)V",
         "dummyComponent",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl;",
         "getDummyComponent",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl;",
         "getOldList",
         "()Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/BdDetailInfoListBase;",
         "getDetailInfo",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/BdDetailInfo;",
         "T",
         "detail",
         "Lcom/bosch/ebike/diagnostic/feature/common/detail/HardwareDetail;",
         "component",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
         "typeCheck",
         "S",
         "Lcom/bosch/ebike/diagnostic/feature/common/detail/HardwareDetailId;",
         "it",
         "eds-bdp-ui"
   }
)
public final class HardwareDetailFormatterList {
   @NotNull
   private final BdDetailInfoListBase oldList;
   @NotNull
   private final RemoteControl dummyComponent;

   @Inject
   public HardwareDetailFormatterList(@NotNull BdDetailInfoListBase oldList) {
      super();
      Intrinsics.checkNotNullParameter(oldList, "oldList");
      this.oldList = oldList;
      this.dummyComponent = RemoteControl.INSTANCE;
   }

   @NotNull
   public final BdDetailInfoListBase getOldList() {
      return this.oldList;
   }

   @NotNull
   public final <T> BdDetailInfo<T, ?> getDetailInfo(@NotNull HardwareDetail<T> detail, @NotNull Component component) {
      Intrinsics.checkNotNullParameter(detail, "detail");
      Intrinsics.checkNotNullParameter(component, "component");
      HardwareDetailId var4 = detail.getDetail();
      BdDetailInfo var10000;
      if (var4 instanceof HardwareSoftwareVersion) {
         var10000 = this.oldList.getHardwareSoftwareVersion(component);
      } else if (var4 instanceof HardwareVersion) {
         var10000 = this.oldList.getHardwareVersion(component);
      } else if (var4 instanceof PartNumber) {
         var10000 = this.oldList.getPartNumber(component);
      } else if (var4 instanceof ProductCode) {
         var10000 = this.oldList.getProductCode(component);
      } else if (var4 instanceof SerialNumber) {
         var10000 = this.oldList.getSerialNumber(component);
      } else if (var4 instanceof SoftwareVersion) {
         var10000 = this.oldList.getSoftwareVersion(component);
      } else if (var4 instanceof BootloaderSoftwareVersion) {
         var10000 = this.oldList.getBootloaderSoftwareVersion(component);
      } else {
         if (!(var4 instanceof ManufacturingDate)) {
            throw new NoWhenBranchMatchedException();
         }

         var10000 = this.oldList.getManufacturingDate(component);
      }

      BdDetailInfo result = var10000;
      Intrinsics.checkNotNull(
         result,
         "null cannot be cast to non-null type com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BdDetailInfo<T of com.bosch.ebike.diagnostic.bdp.ui.common.data.details.formatter.HardwareDetailFormatterList.getDetailInfo, *>"
      );
      return result;
   }

   public static BdDetailInfo getDetailInfo$default(HardwareDetailFormatterList var0, HardwareDetail var1, Component var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = var0.dummyComponent;
      }

      return var0.getDetailInfo(var1, var2);
   }

   @NotNull
   public final RemoteControl getDummyComponent() {
      return this.dummyComponent;
   }

   private final <T, S> BdDetailInfo<T, S> typeCheck(HardwareDetailId<T> $this$typeCheck, BdDetailInfo<T, S> it) {
      int $i$f$typeCheck = 0;
      return it;
   }
}
