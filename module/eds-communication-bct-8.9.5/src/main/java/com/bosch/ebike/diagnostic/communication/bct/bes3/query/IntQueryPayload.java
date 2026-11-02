package com.bosch.ebike.diagnostic.communication.bct.bes3.query;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import org.jetbrains.annotations.NotNull;

@JvmInline
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\n\b\u0087@\u0018\u00002\u00020\u0001B\u0012\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\b\t\u0010\u0005J\u000f\u0010\n\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u00d6\u0003\u00a2\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0003H\u00d6\u0001\u00a2\u0006\u0004\b\u0015\u0010\u0005J\u0010\u0010\u0016\u001a\u00020\u000bH\u00d6\u0001\u00a2\u0006\u0004\b\u0017\u0010\rJ\u000f\u0010\u0018\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002\u00f8\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u001b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/bct/bes3/query/IntQueryPayload;",
         "Lcom/bosch/ebike/diagnostic/communication/bct/bes3/query/QueryPayload;",
         "payload",
         "",
         "constructor-impl",
         "(I)I",
         "getPayload",
         "()I",
         "asInt",
         "asInt-impl",
         "asString",
         "",
         "asString-impl",
         "(I)Ljava/lang/String;",
         "equals",
         "",
         "other",
         "",
         "equals-impl",
         "(ILjava/lang/Object;)Z",
         "hashCode",
         "hashCode-impl",
         "toString",
         "toString-impl",
         "unwrap",
         "unwrap-impl",
         "(I)Ljava/lang/Integer;",
         "eds-communication-bct"
   }
)
public final class IntQueryPayload implements QueryPayload {
   private final int payload;

   public final int getPayload() {
      return this.payload;
   }

   public static int asInt$impl(int arg0) {
      return arg0;
   }

   @Override
   public int asInt() {
      return asInt$impl(this.payload);
   }

   @NotNull
   public static String asString$impl(int arg0) {
      return String.valueOf(arg0);
   }

   @NotNull
   @Override
   public String asString() {
      return asString$impl(this.payload);
   }

   @NotNull
   public static Integer unwrap$impl(int arg0) {
      return arg0;
   }

   @NotNull
   public Integer unwrap() {
      return unwrap$impl(this.payload);
   }

   @NotNull
   public static byte[] asBytes$impl(int arg0) {
      return box$impl(arg0).asBytes();
   }

   @NotNull
   @Override
   public byte[] asBytes() {
      return QueryPayload.DefaultImpls.asBytes(this);
   }

   public static String toString$impl(int arg0) {
      return "IntQueryPayload(payload=" + arg0 + ")";
   }

   @Override
   public String toString() {
      return toString$impl(this.payload);
   }

   public static int hashCode$impl(int arg0) {
      return Integer.hashCode(arg0);
   }

   @Override
   public int hashCode() {
      return hashCode$impl(this.payload);
   }

   public static boolean equals$impl(int arg0, Object other) {
      if (!(other instanceof IntQueryPayload)) {
         return false;
      }

      int otherPayload = ((IntQueryPayload)other).unbox$impl();
      return arg0 == otherPayload;
   }

   @Override
   public boolean equals(Object other) {
      return equals$impl(this.payload, other);
   }

   private IntQueryPayload(int payload) {
      this.payload = payload;
   }

   public static int constructor$impl(int payload) {
      return payload;
   }

   public static final IntQueryPayload box$impl(int v) {
      return new IntQueryPayload(v);
   }

   public final int unbox$impl() {
      return this.payload;
   }

   public static final boolean equals$impl0(int p1, int p2) {
      return p1 == p2;
   }
}
