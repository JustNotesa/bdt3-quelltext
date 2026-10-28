package com.bosch.ebike.diagnostic.communication.bct.bes3.query;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@JvmInline
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\t\b\u0087@\u0018\u00002\u00020\u0001B\u0012\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\b\u001a\u00020\tH\u0016\u00a2\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\b\r\u0010\u0005J\u001a\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u00d6\u0003\u00a2\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\tH\u00d6\u0001\u00a2\u0006\u0004\b\u0015\u0010\u000bJ\u0010\u0010\u0016\u001a\u00020\u0003H\u00d6\u0001\u00a2\u0006\u0004\b\u0017\u0010\u0005J\u000f\u0010\u0018\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\b\u0019\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002\u00f8\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u001a",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/bct/bes3/query/StringQueryPayload;",
         "Lcom/bosch/ebike/diagnostic/communication/bct/bes3/query/QueryPayload;",
         "payload",
         "",
         "constructor-impl",
         "(Ljava/lang/String;)Ljava/lang/String;",
         "getPayload",
         "()Ljava/lang/String;",
         "asInt",
         "",
         "asInt-impl",
         "(Ljava/lang/String;)I",
         "asString",
         "asString-impl",
         "equals",
         "",
         "other",
         "",
         "equals-impl",
         "(Ljava/lang/String;Ljava/lang/Object;)Z",
         "hashCode",
         "hashCode-impl",
         "toString",
         "toString-impl",
         "unwrap",
         "unwrap-impl",
         "eds-communication-bct"
   }
)
public final class StringQueryPayload implements QueryPayload {
   @NotNull
   private final String payload;

   @NotNull
   public final String getPayload() {
      return this.payload;
   }

   public static int asInt$impl(String arg0) {
      return Integer.parseInt(arg0, 16);
   }

   @Override
   public int asInt() {
      return asInt$impl(this.payload);
   }

   @NotNull
   public static String asString$impl(String arg0) {
      return arg0;
   }

   @NotNull
   @Override
   public String asString() {
      return asString$impl(this.payload);
   }

   @NotNull
   public static String unwrap$impl(String arg0) {
      return arg0;
   }

   @NotNull
   public String unwrap() {
      return unwrap$impl(this.payload);
   }

   @NotNull
   public static byte[] asBytes$impl(String arg0) {
      return box$impl(arg0).asBytes();
   }

   @NotNull
   @Override
   public byte[] asBytes() {
      return QueryPayload.DefaultImpls.asBytes(this);
   }

   public static String toString$impl(String arg0) {
      return "StringQueryPayload(payload=" + arg0 + ")";
   }

   @Override
   public String toString() {
      return toString$impl(this.payload);
   }

   public static int hashCode$impl(String arg0) {
      return arg0.hashCode();
   }

   @Override
   public int hashCode() {
      return hashCode$impl(this.payload);
   }

   public static boolean equals$impl(String arg0, Object other) {
      return !(other instanceof StringQueryPayload) ? false : Intrinsics.areEqual(arg0, ((StringQueryPayload)other).unbox$impl());
   }

   @Override
   public boolean equals(Object other) {
      return equals$impl(this.payload, other);
   }

   private StringQueryPayload(String payload) {
      this.payload = payload;
   }

   @NotNull
   public static String constructor$impl(@NotNull String payload) {
      Intrinsics.checkNotNullParameter(payload, "payload");
      return payload;
   }

   public static final StringQueryPayload box$impl(String v) {
      return new StringQueryPayload(v);
   }

   public final String unbox$impl() {
      return this.payload;
   }

   public static final boolean equals$impl0(String p1, String p2) {
      return Intrinsics.areEqual(p1, p2);
   }
}
