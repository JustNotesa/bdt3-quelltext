package com.bosch.ebike.diagnostic.domain.bct.datamodel;

import com.bosch.ebike.diagnostic.domain.bct.api.data.BbpDetails;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDetail;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDetailId;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctHardwareDetails;
import com.bosch.ebike.diagnostic.feature.common.detail.DetailGroup;
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.ManufacturingDate;
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.PartNumber;
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.SerialNumber;
import com.google.common.collect.LinkedListMultimap;
import com.google.common.collect.ListMultimap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004J\u0011\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0096\u0002J\u0014\u0010\u0007\u001a\u00020\b2\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\nH\u0002\u00a8\u0006\u000b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/bct/datamodel/BbpGuaranteeDetailsToBctHardwareDetailsMapper;",
         "Lkotlin/Function1;",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BbpDetails;",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctHardwareDetails;",
         "()V",
         "invoke",
         "bbpDetails",
         "isGuaranteeDetail",
         "",
         "detail",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctDetail;",
         "eds-domain-bct"
   }
)
public final class BbpGuaranteeDetailsToBctHardwareDetailsMapper implements Function1<BbpDetails, BctHardwareDetails> {
   @NotNull
   public static final BbpGuaranteeDetailsToBctHardwareDetailsMapper INSTANCE = new BbpGuaranteeDetailsToBctHardwareDetailsMapper();

   private BbpGuaranteeDetailsToBctHardwareDetailsMapper() {
   }

   @NotNull
   public BctHardwareDetails invoke(@NotNull BbpDetails bbpDetails) {
      Intrinsics.checkNotNullParameter(bbpDetails, "bbpDetails");
      BctHardwareDetails bctHardwareDetails = BbpDetailsToBctHardwareDetailsMapper.INSTANCE.invoke(bbpDetails);
      List guaranteeDetails = bctHardwareDetails.getGroups().values().stream().filter(BbpGuaranteeDetailsToBctHardwareDetailsMapper::invoke$lambda$0).toList();
      LinkedListMultimap groupsValue = LinkedListMultimap.create();
      Intrinsics.checkNotNullExpressionValue(groupsValue, "create()");
      ListMultimap groups = groupsValue;
      groups.putAll(DetailGroup.GUARANTEE_INFO, guaranteeDetails);
      return new BctHardwareDetails(groups);
   }

   private final boolean isGuaranteeDetail(BctDetail<?> detail) {
      BctDetailId bctDetailId = detail.getDetail();
      return bctDetailId instanceof BctDetailId.WrappedHardwareDetailId
         ? Intrinsics.areEqual(((BctDetailId.WrappedHardwareDetailId)bctDetailId).getHardwareDetailId(), PartNumber.INSTANCE)
            || Intrinsics.areEqual(((BctDetailId.WrappedHardwareDetailId)bctDetailId).getHardwareDetailId(), SerialNumber.INSTANCE)
            || Intrinsics.areEqual(((BctDetailId.WrappedHardwareDetailId)bctDetailId).getHardwareDetailId(), ManufacturingDate.INSTANCE)
         : bctDetailId instanceof BctDetailId.NumberOfFullChargeCycles;
   }

   private static final boolean invoke$lambda$0(BctDetail it) {
      BbpGuaranteeDetailsToBctHardwareDetailsMapper mapper = INSTANCE;
      Intrinsics.checkNotNullExpressionValue(it, "it");
      return mapper.isGuaranteeDetail(it);
   }
}
