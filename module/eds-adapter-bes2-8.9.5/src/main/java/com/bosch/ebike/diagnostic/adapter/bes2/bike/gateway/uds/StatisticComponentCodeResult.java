package com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\f\u001a\u00020\rH\u00d6\u0001J\t\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/StatisticComponentCodeResult;",
         "",
         "code",
         "",
         "([B)V",
         "getCode",
         "()[B",
         "component1",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "",
         "eds-adapter-bes2"
   }
)
public final class StatisticComponentCodeResult {
   @NotNull
   private final byte[] code;

   public StatisticComponentCodeResult(@NotNull byte[] code) {
      super();
      Intrinsics.checkNotNullParameter(code, "code");
      this.code = code;
   }

   @NotNull
   public final byte[] getCode() {
      return this.code;
   }

   @NotNull
   public final byte[] component1() {
      return this.code;
   }

   @NotNull
   public final StatisticComponentCodeResult copy(@NotNull byte[] code) {
      Intrinsics.checkNotNullParameter(code, "code");
      return new StatisticComponentCodeResult(code);
   }

   public static StatisticComponentCodeResult copy$default(StatisticComponentCodeResult this$0, byte[] code, int mask, Object marker) {
      if ((mask & 1) != 0) {
         code = this$0.code;
      }

      return this$0.copy(code);
   }

   @NotNull
   @Override
   public String toString() {
      return "StatisticComponentCodeResult(code=" + Arrays.toString(this.code) + ")";
   }

   @Override
   public int hashCode() {
      return Arrays.hashCode(this.code);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else {
         return !(other instanceof StatisticComponentCodeResult otherStatisticComponentCodeResult) ? false : Intrinsics.areEqual(this.code, otherStatisticComponentCodeResult.code);
      }
   }
}
