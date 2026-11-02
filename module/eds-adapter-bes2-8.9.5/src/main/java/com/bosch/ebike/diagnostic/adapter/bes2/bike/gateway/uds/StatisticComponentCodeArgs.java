package com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0014",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/StatisticComponentCodeArgs;",
         "",
         "blockNum",
         "",
         "privacyStatisticBlock",
         "",
         "(BZ)V",
         "getBlockNum",
         "()B",
         "getPrivacyStatisticBlock",
         "()Z",
         "component1",
         "component2",
         "copy",
         "equals",
         "other",
         "hashCode",
         "",
         "toString",
         "",
         "eds-adapter-bes2"
   }
)
public final class StatisticComponentCodeArgs {
   private final byte blockNum;
   private final boolean privacyStatisticBlock;

   public StatisticComponentCodeArgs(byte blockNum, boolean privacyStatisticBlock) {
      this.blockNum = blockNum;
      this.privacyStatisticBlock = privacyStatisticBlock;
   }

   public final byte getBlockNum() {
      return this.blockNum;
   }

   public final boolean getPrivacyStatisticBlock() {
      return this.privacyStatisticBlock;
   }

   public final byte component1() {
      return this.blockNum;
   }

   public final boolean component2() {
      return this.privacyStatisticBlock;
   }

   @NotNull
   public final StatisticComponentCodeArgs copy(byte blockNum, boolean privacyStatisticBlock) {
      return new StatisticComponentCodeArgs(blockNum, privacyStatisticBlock);
   }

   public static StatisticComponentCodeArgs copy$default(StatisticComponentCodeArgs this$0, byte blockNum, boolean privacyStatisticBlock, int mask, Object marker) {
      if ((mask & 1) != 0) {
         blockNum = this$0.blockNum;
      }

      if ((mask & 2) != 0) {
         privacyStatisticBlock = this$0.privacyStatisticBlock;
      }

      return this$0.copy(blockNum, privacyStatisticBlock);
   }

   @NotNull
   @Override
   public String toString() {
      return "StatisticComponentCodeArgs(blockNum=" + this.blockNum + ", privacyStatisticBlock=" + this.privacyStatisticBlock + ")";
   }

   @Override
   public int hashCode() {
      int result = Byte.hashCode(this.blockNum);
      int resultTimes31 = result * 31;
      int booleanFlag = this.privacyStatisticBlock ? 1 : 0;

      return resultTimes31 + booleanFlag;
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof StatisticComponentCodeArgs otherStatisticComponentCodeArgs)) {
         return false;
      } else {
         return this.blockNum != otherStatisticComponentCodeArgs.blockNum ? false : this.privacyStatisticBlock == otherStatisticComponentCodeArgs.privacyStatisticBlock;
      }
   }
}
