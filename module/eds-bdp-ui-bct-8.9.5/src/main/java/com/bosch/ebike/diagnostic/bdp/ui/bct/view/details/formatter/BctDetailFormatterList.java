package com.bosch.ebike.diagnostic.bdp.ui.bct.view.details.formatter;

import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.formatter.HardwareDetailFormatterList;
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BdDetailInfo;
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BdDetailInfoBuilder;
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BdDetailInfoListBase;
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.NumberFilter;
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BdDetailInfoBuilder.Companion;
import com.bosch.ebike.diagnostic.bdp.ui.data.details.provider.UnitHint;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDetail;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDetailId;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDetailId.NominalCapacity;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDetailId.NumberOfFullChargeCycles;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDetailId.Soc;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDetailId.WrappedHardwareDetailId;
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetail;
import javafx.beans.binding.StringBinding;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ$\u0010\u0013\u001a\f\u0012\u0004\u0012\u0002H\u0014\u0012\u0002\b\u00030\n\"\u0004\b\u0000\u0010\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0016R\u001d\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u001d\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000e\u00a8\u0006\u0017",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/details/formatter/BctDetailFormatterList;",
         "",
         "list",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/BdDetailInfoListBase;",
         "hardwareDetailFormatterList",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/formatter/HardwareDetailFormatterList;",
         "numberFilter",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/NumberFilter;",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/BdDetailInfoListBase;Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/formatter/HardwareDetailFormatterList;Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/NumberFilter;)V",
         "bbpNumberOfFullChargeCycles",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/BdDetailInfo;",
         "",
         "",
         "getBbpNumberOfFullChargeCycles",
         "()Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/BdDetailInfo;",
         "nominalCapacity",
         "getNominalCapacity",
         "soc",
         "getSoc",
         "getDetailInfo",
         "T",
         "detail",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctDetail;",
         "eds-bdp-ui-bct"
   }
)
public final class BctDetailFormatterList {
   @NotNull
   private final HardwareDetailFormatterList hardwareDetailFormatterList;
   @NotNull
   private final BdDetailInfo<Double, Integer> bbpNumberOfFullChargeCycles;
   @NotNull
   private final BdDetailInfo<Integer, Integer> nominalCapacity;
   @NotNull
   private final BdDetailInfo<Integer, Integer> soc;

   @Inject
   public BctDetailFormatterList(
      @NotNull BdDetailInfoListBase list, @NotNull HardwareDetailFormatterList hardwareDetailFormatterList, @NotNull NumberFilter numberFilter
   ) {
      super();
      Intrinsics.checkNotNullParameter(list, "list");
      Intrinsics.checkNotNullParameter(hardwareDetailFormatterList, "hardwareDetailFormatterList");
      Intrinsics.checkNotNullParameter(numberFilter, "numberFilter");
      this.hardwareDetailFormatterList = hardwareDetailFormatterList;
      Companion detailInfoBuilder = BdDetailInfoBuilder.Companion;
      StringBinding textBinding = list.getBdDetailsSharedComponentDetailsTexts().numberOfChargeCycles();
      Intrinsics.checkNotNullExpressionValue(textBinding, "list.bdDetailsSharedComp\u2026ts.numberOfChargeCycles()");
      this.bbpNumberOfFullChargeCycles = detailInfoBuilder.<Double>create(textBinding)
         .setIdFromDetailId(NumberOfFullChargeCycles.INSTANCE)
         .setConverter(BctDetailFormatterList.bbpNumberOfFullChargeCycles$1.INSTANCE)
         .build();
      detailInfoBuilder = BdDetailInfoBuilder.Companion;
      textBinding = list.getBdDetailsSharedComponentDetailsTexts().nominalCapacity();
      Intrinsics.checkNotNullExpressionValue(textBinding, "list.bdDetailsSharedComp\u2026lsTexts.nominalCapacity()");
      this.nominalCapacity = detailInfoBuilder.<Integer>create(textBinding)
         .setIdFromDetailId(NominalCapacity.INSTANCE)
         .setGlobalStateFilter(numberFilter.getNegativeFilter(), SetsKt.emptySet())
         .setUnitHint(UnitHint.WATT_HOURS)
         .build();
      detailInfoBuilder = BdDetailInfoBuilder.Companion;
      textBinding = list.getBdDetailsSharedComponentDetailsTexts().stateOfCharge();
      Intrinsics.checkNotNullExpressionValue(textBinding, "list.bdDetailsSharedComp\u2026ailsTexts.stateOfCharge()");
      this.soc = detailInfoBuilder.<Integer>create(textBinding)
         .setIdFromDetailId(Soc.INSTANCE)
         .setGlobalStateFilter(numberFilter.getNegativeFilter(), SetsKt.emptySet())
         .setUnitHint(UnitHint.PERCENT)
         .build();
   }

   @NotNull
   public final BdDetailInfo<Double, Integer> getBbpNumberOfFullChargeCycles() {
      return this.bbpNumberOfFullChargeCycles;
   }

   @NotNull
   public final BdDetailInfo<Integer, Integer> getNominalCapacity() {
      return this.nominalCapacity;
   }

   @NotNull
   public final BdDetailInfo<Integer, Integer> getSoc() {
      return this.soc;
   }

   @NotNull
   public final <T> BdDetailInfo<T, ?> getDetailInfo(@NotNull BctDetail<T> detail) {
      Intrinsics.checkNotNullParameter(detail, "detail");
      BctDetailId d = detail.getDetail();
      BdDetailInfo detailInfo;
      if (d instanceof WrappedHardwareDetailId) {
         detailInfo = HardwareDetailFormatterList.getDetailInfo$default(
            this.hardwareDetailFormatterList, new HardwareDetail<>(((WrappedHardwareDetailId)d).getHardwareDetailId(), detail.getValue()), null, 2, null
         );
      } else if (d instanceof NumberOfFullChargeCycles) {
         detailInfo = this.bbpNumberOfFullChargeCycles;
      } else if (d instanceof NominalCapacity) {
         detailInfo = this.nominalCapacity;
      } else {
         if (!(d instanceof Soc)) {
            throw new NoWhenBranchMatchedException();
         }

         detailInfo = this.soc;
      }

      BdDetailInfo result = detailInfo;
      Intrinsics.checkNotNull(
         result,
         "null cannot be cast to non-null type com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BdDetailInfo<T of com.bosch.ebike.diagnostic.bdp.ui.bct.view.details.formatter.BctDetailFormatterList.getDetailInfo, *>"
      );
      return result;
   }

   // REKONSTRUIERT aus Bytecode: Kotlin-Funktionsreferenz Double::toInt (von Vineflower ausgelassen)
   static final class bbpNumberOfFullChargeCycles$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1 {
      public static final BctDetailFormatterList.bbpNumberOfFullChargeCycles$1 INSTANCE = new BctDetailFormatterList.bbpNumberOfFullChargeCycles$1();

      bbpNumberOfFullChargeCycles$1() {
         super(1, Double.TYPE, "toInt", "intValue()I", 0);
      }

      public final Integer invoke(double p0) {
         return (int)p0;
      }

      @Override
      public Object invoke(Object p0) {
         return this.invoke(((Number)p0).doubleValue());
      }
   }
}
