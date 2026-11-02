package com.bosch.ebike.diagnostic.communication.bct.bes3.query;

import com.google.common.base.CaseFormat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\tH\u0016j\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e\u00a8\u0006\u000f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/bct/bes3/query/BctRuntime;",
         "",
         "Lcom/bosch/ebike/diagnostic/communication/bct/bes3/query/QueryPayload;",
         "(Ljava/lang/String;I)V",
         "asBytes",
         "",
         "asInt",
         "",
         "asString",
         "",
         "TOTAL_RUNTIME_MEASUREMENT",
         "REMAINING_RUNTIME_MEASUREMENT",
         "TOTAL_RUNTIME_DISCHARGE",
         "REMAINING_RUNTIME_DISCHARGE",
         "DISCONNECT_TIMEOUT",
         "eds-communication-bct"
   }
)
public enum BctRuntime implements QueryPayload {
   TOTAL_RUNTIME_MEASUREMENT,
   REMAINING_RUNTIME_MEASUREMENT,
   TOTAL_RUNTIME_DISCHARGE,
   REMAINING_RUNTIME_DISCHARGE,
   DISCONNECT_TIMEOUT;

   private static final BctRuntime[] $VALUES = $values();

   @Override
   public int asInt() {
      return this.ordinal();
   }

   @NotNull
   @Override
   public byte[] asBytes() {
      int index = 0;
      byte[] bytes = new byte[1];

      while (index < 1) {
         int storeIndex = index;
         bytes[storeIndex] = (byte)this.ordinal();
         index++;
      }

      return bytes;
   }

   @NotNull
   @Override
   public String asString() {
      String stringValue = CaseFormat.UPPER_UNDERSCORE.to(CaseFormat.LOWER_CAMEL, this.name());
      Intrinsics.checkNotNullExpressionValue(stringValue, "UPPER_UNDERSCORE.to(LOWER_CAMEL, name)");
      return stringValue;
   }

   @NotNull
   @Override
   public Object unwrap() {
      return QueryPayload.DefaultImpls.unwrap(this);
   }

   private static final BctRuntime[] $values() {
      return new BctRuntime[]{
         TOTAL_RUNTIME_MEASUREMENT, REMAINING_RUNTIME_MEASUREMENT, TOTAL_RUNTIME_DISCHARGE, REMAINING_RUNTIME_DISCHARGE, DISCONNECT_TIMEOUT
      };
   }
}
