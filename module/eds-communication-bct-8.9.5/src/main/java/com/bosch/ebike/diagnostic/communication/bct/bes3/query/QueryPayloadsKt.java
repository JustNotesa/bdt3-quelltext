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
      Object var1 = payload;
      QueryPayload var10000;
      if (var1 instanceof Integer) {
         var10000 = IntQueryPayload.box$impl(IntQueryPayload.constructor$impl(((Number)payload).intValue()));
      } else if (var1 instanceof String) {
         var10000 = StringQueryPayload.box$impl(StringQueryPayload.constructor$impl((String)payload));
      } else {
         if (!(var1 instanceof QueryPayload)) {
            throw new IllegalArgumentException("Can't create query payload from: " + payload);
         }

         var10000 = (QueryPayload)payload;
      }

      return var10000;
   }
}
