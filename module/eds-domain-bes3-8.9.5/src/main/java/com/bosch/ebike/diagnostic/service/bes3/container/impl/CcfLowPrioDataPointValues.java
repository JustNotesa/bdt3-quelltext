package com.bosch.ebike.diagnostic.service.bes3.container.impl;

import com.bosch.ebike.bes3.messagebus.ArrayOf8AssistModeIdentifier;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\f\u001a\u00020\rH\u00d6\u0001J\t\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes3/container/impl/CcfLowPrioDataPointValues;",
         "",
         "assistModesHigher",
         "Lcom/bosch/ebike/bes3/messagebus/ArrayOf8AssistModeIdentifier;",
         "(Lcom/bosch/ebike/bes3/messagebus/ArrayOf8AssistModeIdentifier;)V",
         "getAssistModesHigher",
         "()Lcom/bosch/ebike/bes3/messagebus/ArrayOf8AssistModeIdentifier;",
         "component1",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "",
         "eds-domain-bes3"
   }
)
public final class CcfLowPrioDataPointValues {
   @NotNull
   private final ArrayOf8AssistModeIdentifier assistModesHigher;

   public CcfLowPrioDataPointValues(@NotNull ArrayOf8AssistModeIdentifier assistModesHigher) {
      super();
      Intrinsics.checkNotNullParameter(assistModesHigher, "assistModesHigher");
      this.assistModesHigher = assistModesHigher;
   }

   @NotNull
   public final ArrayOf8AssistModeIdentifier getAssistModesHigher() {
      return this.assistModesHigher;
   }

   @NotNull
   public final ArrayOf8AssistModeIdentifier component1() {
      return this.assistModesHigher;
   }

   @NotNull
   public final CcfLowPrioDataPointValues copy(@NotNull ArrayOf8AssistModeIdentifier assistModesHigher) {
      Intrinsics.checkNotNullParameter(assistModesHigher, "assistModesHigher");
      return new CcfLowPrioDataPointValues(assistModesHigher);
   }

   public static CcfLowPrioDataPointValues copy$default(CcfLowPrioDataPointValues this$0, ArrayOf8AssistModeIdentifier assistModesHigher, int mask, Object marker) {
      if ((mask & 1) != 0) {
         assistModesHigher = this$0.assistModesHigher;
      }

      return this$0.copy(assistModesHigher);
   }

   @NotNull
   @Override
   public String toString() {
      return "CcfLowPrioDataPointValues(assistModesHigher=" + this.assistModesHigher + ")";
   }

   @Override
   public int hashCode() {
      return this.assistModesHigher.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else {
         return !(other instanceof CcfLowPrioDataPointValues otherCcfLowPrioDataPointValues) ? false : Intrinsics.areEqual(this.assistModesHigher, otherCcfLowPrioDataPointValues.assistModesHigher);
      }
   }
}
