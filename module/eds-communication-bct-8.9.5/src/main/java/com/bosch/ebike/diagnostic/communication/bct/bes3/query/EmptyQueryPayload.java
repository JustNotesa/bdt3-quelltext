package com.bosch.ebike.diagnostic.communication.bct.bes3.query;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\bH\u0016\u00a8\u0006\t",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/bct/bes3/query/EmptyQueryPayload;",
         "Lcom/bosch/ebike/diagnostic/communication/bct/bes3/query/QueryPayload;",
         "()V",
         "asBytes",
         "",
         "asInt",
         "",
         "asString",
         "",
         "eds-communication-bct"
   }
)
public final class EmptyQueryPayload implements QueryPayload {
   @NotNull
   public static final EmptyQueryPayload INSTANCE = new EmptyQueryPayload();

   private EmptyQueryPayload() {
   }

   @Override
   public int asInt() {
      throw new UnsupportedOperationException("Empty payload");
   }

   @NotNull
   @Override
   public byte[] asBytes() {
      return new byte[0];
   }

   @NotNull
   @Override
   public String asString() {
      return "";
   }

   @NotNull
   @Override
   public Object unwrap() {
      return QueryPayload.DefaultImpls.unwrap(this);
   }
}
