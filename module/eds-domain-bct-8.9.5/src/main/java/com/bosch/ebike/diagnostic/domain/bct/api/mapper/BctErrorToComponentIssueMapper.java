package com.bosch.ebike.diagnostic.domain.bct.api.mapper;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.BctIssue;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.BctIssueMetaData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.ComponentIssueDetails;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.ComponentIssueDetails.Severity;
import com.bosch.ebike.diagnostic.domain.bct.api.communication.BctError;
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
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/mapper/BctErrorToComponentIssueMapper;",
         "Lkotlin/Function1;",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctError;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/common/BctIssue;",
         "()V",
         "invoke",
         "error",
         "eds-domain-bct"
   }
)
public final class BctErrorToComponentIssueMapper implements Function1<BctError, BctIssue> {
   @NotNull
   public static final BctErrorToComponentIssueMapper INSTANCE = new BctErrorToComponentIssueMapper();

   private BctErrorToComponentIssueMapper() {
   }

   @NotNull
   public BctIssue invoke(@NotNull BctError error) {
      Intrinsics.checkNotNullParameter(error, "error");
      ComponentIssueDetails componentIssueDetails = new ComponentIssueDetails();
      componentIssueDetails.setSeverity(Severity.ERROR);
      return new BctIssue(new BctIssueMetaData(error.getStatus().toString(), 0, null, 6, null), componentIssueDetails);
   }
}
