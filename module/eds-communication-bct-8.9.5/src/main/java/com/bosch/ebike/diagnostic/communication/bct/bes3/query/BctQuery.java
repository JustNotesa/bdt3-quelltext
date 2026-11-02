package com.bosch.ebike.diagnostic.communication.bct.bes3.query;

import com.bosch.ebike.diagnostic.communication.bct.bes3.BctBulkMessage;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0007",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/bct/bes3/query/BctQuery;",
         "Lcom/bosch/ebike/diagnostic/communication/bct/bes3/BctBulkMessage;",
         "commandId",
         "Lcom/bosch/ebike/diagnostic/communication/bct/bes3/query/BctCommand;",
         "queryPayload",
         "Lcom/bosch/ebike/diagnostic/communication/bct/bes3/query/QueryPayload;",
         "(Lcom/bosch/ebike/diagnostic/communication/bct/bes3/query/BctCommand;Lcom/bosch/ebike/diagnostic/communication/bct/bes3/query/QueryPayload;)V",
         "eds-communication-bct"
   }
)
@ExperimentalUnsignedTypes
public final class BctQuery extends BctBulkMessage {
   public BctQuery(@NotNull BctCommand commandId, @NotNull QueryPayload queryPayload) {
      super(commandId, false, queryPayload.asBytes());
      Intrinsics.checkNotNullParameter(commandId, "commandId");
      Intrinsics.checkNotNullParameter(queryPayload, "queryPayload");
   }

   public BctQuery(BctCommand commandId, QueryPayload queryPayload, int mask, DefaultConstructorMarker marker) {
      // Kotlin-Standardargumente in den Aufruf gezogen (Java verlangt this/super zuerst)
      this(commandId, ((mask & 2) != 0 ? EmptyQueryPayload.INSTANCE : queryPayload));
   }
}
