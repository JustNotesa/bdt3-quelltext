package com.bosch.ebike.diagnostic.communication.bct.bes3.query;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 2,
   xi = 48,
   d1 = "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u00a8\u0006\u0004",
   d2 = {"createQueryPayload", "Lcom/bosch/ebike/diagnostic/communication/bct/bes3/query/QueryPayload;", "payload", "", "eds-communication-bct"}
)
public final class QueryPayloadsKt {
   @NotNull
   public static final QueryPayload createQueryPayload(@NotNull Object payload) {
      Intrinsics.checkNotNullParameter(payload, "payload");
      Object payloadValue = payload;
      QueryPayload queryPayload;
      if (payloadValue instanceof Integer) {
         queryPayload = IntQueryPayload.box$impl(IntQueryPayload.constructor$impl(((Number)payload).intValue()));
      } else if (payloadValue instanceof String) {
         queryPayload = StringQueryPayload.box$impl(StringQueryPayload.constructor$impl((String)payload));
      } else {
         if (!(payloadValue instanceof QueryPayload)) {
            throw new IllegalArgumentException("Can't create query payload from: " + payload);
         }

         queryPayload = (QueryPayload)payload;
      }

      return queryPayload;
   }
}
