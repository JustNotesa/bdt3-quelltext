package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0007",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/common/BikeComponentIssue;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/common/Issue;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/common/BikeComponentIssueMetaData;",
         "metaData",
         "details",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/common/ComponentIssueDetails;",
         "(Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/common/BikeComponentIssueMetaData;Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/common/ComponentIssueDetails;)V",
         "domain-framework"
   }
)
public final class BikeComponentIssue extends Issue<BikeComponentIssueMetaData> {
   public BikeComponentIssue(@NotNull BikeComponentIssueMetaData metaData, @NotNull ComponentIssueDetails details) {
      super(metaData, details);
      Intrinsics.checkNotNullParameter(metaData, "metaData");
      Intrinsics.checkNotNullParameter(details, "details");
   }
}
