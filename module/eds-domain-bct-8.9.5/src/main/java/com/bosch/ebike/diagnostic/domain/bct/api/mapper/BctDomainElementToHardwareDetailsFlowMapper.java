package com.bosch.ebike.diagnostic.domain.bct.api.mapper;

import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctHardwareDetails;
import com.bosch.ebike.diagnostic.domain.bct.detail.BbpDetailsSource;
import com.bosch.ebike.diagnostic.domain.bct.detail.BbpGuaranteeDetailsSource;
import com.bosch.ebike.diagnostic.domain.bct.detail.BctDetailsSource;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00012\u00020\u0005B\u001f\b\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\b\u0010\r\u001a\u00020\u000eH\u0014J\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0010\u001a\u00020\u0002H\u0096\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/mapper/BctDomainElementToHardwareDetailsFlowMapper;",
         "Lkotlin/Function1;",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctDomain$BctDomainElement;",
         "Lkotlinx/coroutines/flow/Flow;",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctHardwareDetails;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "bctDetailsSource",
         "Lcom/bosch/ebike/diagnostic/domain/bct/detail/BctDetailsSource;",
         "bbpDetailsSource",
         "Lcom/bosch/ebike/diagnostic/domain/bct/detail/BbpDetailsSource;",
         "bbpGuaranteeDetailsSource",
         "Lcom/bosch/ebike/diagnostic/domain/bct/detail/BbpGuaranteeDetailsSource;",
         "(Lcom/bosch/ebike/diagnostic/domain/bct/detail/BctDetailsSource;Lcom/bosch/ebike/diagnostic/domain/bct/detail/BbpDetailsSource;Lcom/bosch/ebike/diagnostic/domain/bct/detail/BbpGuaranteeDetailsSource;)V",
         "doInit",
         "",
         "invoke",
         "bctDomainElement",
         "eds-domain-bct"
   }
)
public final class BctDomainElementToHardwareDetailsFlowMapper
   extends AbstractService
   implements Function1<BctDomain.BctDomainElement, Flow<? extends BctHardwareDetails>> {
   @NotNull
   private final BctDetailsSource bctDetailsSource;
   @NotNull
   private final BbpDetailsSource bbpDetailsSource;
   @NotNull
   private final BbpGuaranteeDetailsSource bbpGuaranteeDetailsSource;

   @Inject
   private BctDomainElementToHardwareDetailsFlowMapper(
      BctDetailsSource bctDetailsSource, BbpDetailsSource bbpDetailsSource, BbpGuaranteeDetailsSource bbpGuaranteeDetailsSource
   ) {
      super(CollectionsKt.emptyList());
      this.bctDetailsSource = bctDetailsSource;
      this.bbpDetailsSource = bbpDetailsSource;
      this.bbpGuaranteeDetailsSource = bbpGuaranteeDetailsSource;
   }

   @NotNull
   public Flow<BctHardwareDetails> invoke(@NotNull BctDomain.BctDomainElement bctDomainElement) {
      Intrinsics.checkNotNullParameter(bctDomainElement, "bctDomainElement");

      return switch (BctDomainElementToHardwareDetailsFlowMapper.WhenMappings.$EnumSwitchMapping$0[bctDomainElement.ordinal()]) {
         case 1 -> this.bctDetailsSource.getDetailsFlow();
         case 2 -> this.bbpDetailsSource.getDetailsFlow();
         case 3 -> this.bbpGuaranteeDetailsSource.getDetailsFlow();
         default -> FlowKt.emptyFlow();
      };
   }

   @Override
   protected void doInit() {
   }

   // $FF: synthetic class
   // REKONSTRUIERT aus Bytecode: Kotlin-WhenMappings
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] enumSwitchMapping = new int[com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctDomainElement.values().length];
         enumSwitchMapping[com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctDomainElement.BCT.ordinal()] = 1;
         enumSwitchMapping[com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctDomainElement.BATTERY.ordinal()] = 2;
         enumSwitchMapping[com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctDomainElement.CAPACITY_TEST.ordinal()] = 3;
         $EnumSwitchMapping$0 = enumSwitchMapping;
      }
   }
}
