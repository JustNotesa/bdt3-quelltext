package com.bosch.ebike.diagnostic.communication.bct.bes3.query;

import com.bosch.ebike.diagnostic.common.common.ConversionsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\u0001H\u0016\u00a8\u0006\t",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/bct/bes3/query/QueryPayload;",
         "",
         "asBytes",
         "",
         "asInt",
         "",
         "asString",
         "",
         "unwrap",
         "eds-communication-bct"
   }
)
public interface QueryPayload {
   int asInt();

   @NotNull
   byte[] asBytes();

   @NotNull
   String asString();

   @NotNull
   Object unwrap();

   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   final class DefaultImpls {
      @NotNull
      public static byte[] asBytes(@NotNull QueryPayload $this) {
         return ConversionsKt.toByteArray($this.unwrap());
      }

      @NotNull
      public static Object unwrap(@NotNull QueryPayload $this) {
         return $this;
      }
   }
}
