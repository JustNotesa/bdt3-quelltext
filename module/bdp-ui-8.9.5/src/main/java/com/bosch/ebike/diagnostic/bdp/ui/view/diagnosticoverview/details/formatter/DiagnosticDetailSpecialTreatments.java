package com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.details.formatter;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.idconflict.IdConflict.DataPoints.IsIdConflictPresent;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.CurrentRole;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.details.BdDetail;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetail;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BduComponentLockNonce;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BduSystemId;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BrcSystemId;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.SystemId;
import com.google.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u001c\u0010\u0007\u001a\u00020\b\"\u0004\b\u0000\u0010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\t0\u000bH\u0002J\u001c\u0010\f\u001a\u00020\b\"\u0004\b\u0000\u0010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\t0\u000bH\u0002J.\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\t0\u000b\"\u0004\b\u0000\u0010\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\t0\u000f2\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\t0\u000bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/diagnosticoverview/details/formatter/DiagnosticDetailSpecialTreatments;",
         "",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "(Lcom/bosch/ebike/diagnostic/common/bus/Bus;)V",
         "getBus",
         "()Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "formatSystemId",
         "",
         "T",
         "detail",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/control/details/BdDetail;",
         "hideIfIbd",
         "postProcessDetail",
         "info",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetail;",
         "bdp-ui"
   }
)
public final class DiagnosticDetailSpecialTreatments {
   @NotNull
   private final Bus bus;

   @Inject
   private DiagnosticDetailSpecialTreatments(Bus bus) {
      this.bus = bus;
   }

   @NotNull
   public final Bus getBus() {
      return this.bus;
   }

   @NotNull
   public final <T> BdDetail<T> postProcessDetail(@NotNull DiagnosticDetail<T> info, @NotNull BdDetail<T> detail) {
      Intrinsics.checkNotNullParameter(info, "info");
      Intrinsics.checkNotNullParameter(detail, "detail");
      DiagnosticDetailId detailId = info.getDetail();
      if ((Intrinsics.areEqual(detailId, BrcSystemId.INSTANCE) ? true : Intrinsics.areEqual(detailId, BduSystemId.INSTANCE))
         ? true
         : Intrinsics.areEqual(detailId, SystemId.INSTANCE)) {
         this.formatSystemId(detail);
      } else if (Intrinsics.areEqual(detailId, BduComponentLockNonce.INSTANCE)) {
         this.hideIfIbd(detail);
      }

      return detail;
   }

   private final <T> void formatSystemId(BdDetail<T> detail) {
      Boolean isBoschSystemIdErroneous = this.bus.read(IsIdConflictPresent.INSTANCE);
      detail.valueMaxLinesProperty().set(2);
      detail.valuePreferNoWordSplitProperty().set(false);
      detail.erroneousProperty().setValue(isBoschSystemIdErroneous);
   }

   private final <T> void hideIfIbd(BdDetail<T> detail) {
      RoleType currentRole = this.bus.read(CurrentRole.INSTANCE);
      boolean isIbd = currentRole != null ? currentRole.isIbd() : false;
      detail.setVisible(detail.getVisible() && !isIbd);
      detail.setManaged(detail.getManaged() && !isIbd);
   }
}
