package com.bosch.ebike.diagnostic.common.bus;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u00a2\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u00c6\u0003J\u001f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u00c6\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u00d6\u0003J\t\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001J\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\u0012",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/common/bus/NewValue;",
         "PayloadType",
         "Lcom/bosch/ebike/diagnostic/common/bus/Event;",
         "dataPoint",
         "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
         "(Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;)V",
         "getDataPoint",
         "()Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
         "component1",
         "copy",
         "equals",
         "",
         "other",
         "",
         "hashCode",
         "",
         "toString",
         "",
         "eds-common-bus"
   }
)
public final class NewValue<PayloadType> extends Event<PayloadType> {
   @NotNull
   private final DataPoint<PayloadType> dataPoint;

   public NewValue(@NotNull DataPoint<PayloadType> dataPoint) {
      super();
      Intrinsics.checkNotNullParameter(dataPoint, "dataPoint");
      this.dataPoint = dataPoint;
   }

   @NotNull
   public final DataPoint<PayloadType> getDataPoint() {
      return this.dataPoint;
   }

   @NotNull
   public final DataPoint<PayloadType> component1() {
      return this.dataPoint;
   }

   @NotNull
   public final NewValue<PayloadType> copy(@NotNull DataPoint<PayloadType> dataPoint) {
      Intrinsics.checkNotNullParameter(dataPoint, "dataPoint");
      return new NewValue<>(dataPoint);
   }

   public static NewValue copy$default(NewValue this$0, DataPoint dataPoint, int mask, Object marker) {
      if ((mask & 1) != 0) {
         dataPoint = this$0.dataPoint;
      }

      return this$0.copy(dataPoint);
   }

   @NotNull
   @Override
   public String toString() {
      return "NewValue(dataPoint=" + this.dataPoint + ")";
   }

   @Override
   public int hashCode() {
      return this.dataPoint.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else {
         return !(other instanceof NewValue otherNewValue) ? false : Intrinsics.areEqual(this.dataPoint, otherNewValue.dataPoint);
      }
   }
}
