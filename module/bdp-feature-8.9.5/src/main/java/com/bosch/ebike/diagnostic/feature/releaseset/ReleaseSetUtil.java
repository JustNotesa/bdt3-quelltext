package com.bosch.ebike.diagnostic.feature.releaseset;

import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.IbdUpdateFacade.Errors.HttpError;
import com.bosch.ebike.diagnostic.bdp.domain.service.releaseset.ComponentUpdateCheckStatus;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007\u00a8\u0006\u0007",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/ReleaseSetUtil;",
         "",
         "()V",
         "mapErrorResult",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/releaseset/ComponentUpdateCheckStatus;",
         "errorResult",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "bdp-feature"
   }
)
public final class ReleaseSetUtil {
   @NotNull
   public static final ReleaseSetUtil INSTANCE = new ReleaseSetUtil();

   private ReleaseSetUtil() {
   }

   @JvmStatic
   @NotNull
   public static final ComponentUpdateCheckStatus mapErrorResult(@NotNull ErrorResult errorResult) {
      Intrinsics.checkNotNullParameter(errorResult, "errorResult");
      return errorResult instanceof HttpError && ((HttpError)errorResult).getCode() == 422
         ? ComponentUpdateCheckStatus.INCOMPATIBLE_BIKE
         : ComponentUpdateCheckStatus.UPDATE_CHECK_FAILED;
   }
}
