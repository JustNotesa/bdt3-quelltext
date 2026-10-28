package com.bosch.ebike.diagnostic.bdp.domain.service.ibdupdate;

import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes3IbdUpdateFacade;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.IbdUpdateFacade;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.IbdUpdateFacade.Methods.GetAvailableReleaseSets;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.IbdUpdateFacade.Methods.ReportInstallationResult;
import com.bosch.ebike.diagnostic.common.bus.legacy.LegacyParticipant;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/ibdupdate/Bes3IbdUpdateFacadeLegacyParticipant;",
         "Lcom/bosch/ebike/diagnostic/common/bus/legacy/LegacyParticipant;",
         "delegate",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/Bes3IbdUpdateFacade;",
         "(Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/Bes3IbdUpdateFacade;)V",
         "doInit",
         "",
         "bdp-domain"
   }
)
public final class Bes3IbdUpdateFacadeLegacyParticipant extends LegacyParticipant {
   @NotNull
   private final Bes3IbdUpdateFacade delegate;

   @Inject
   private Bes3IbdUpdateFacadeLegacyParticipant(Bes3IbdUpdateFacade delegate) {
      super(IbdUpdateFacade.INSTANCE, CollectionsKt.emptyList());
      this.delegate = delegate;
   }

   @Override
   protected void doInit() {
      this.afterInitialization(this.delegate, Bes3IbdUpdateFacadeLegacyParticipant::doInit$lambda$0);
   }

   private static final void doInit$lambda$0(Bes3IbdUpdateFacadeLegacyParticipant this$0) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      this$0.registerMethod(GetAvailableReleaseSets.INSTANCE, new Bes3IbdUpdateFacadeLegacyParticipant.doInit$1$1(this$0.delegate));
      this$0.registerMethod(ReportInstallationResult.INSTANCE, new Bes3IbdUpdateFacadeLegacyParticipant.doInit$1$2(this$0.delegate));
   }
}
