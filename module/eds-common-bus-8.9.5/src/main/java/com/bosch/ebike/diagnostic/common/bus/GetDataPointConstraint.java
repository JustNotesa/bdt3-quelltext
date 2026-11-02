package com.bosch.ebike.diagnostic.common.bus;

import java.net.URI;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0002B\u0013\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u00a2\u0006\u0002\u0010\u0007J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u00c6\u0003J\u001f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u00c6\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u00a8\u0006\u0018",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/common/bus/GetDataPointConstraint;",
         "T",
         "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
         "",
         "Lcom/bosch/ebike/diagnostic/common/bus/Constraint;",
         "dp",
         "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
         "(Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;)V",
         "baseAddress",
         "Ljava/net/URI;",
         "getBaseAddress",
         "()Ljava/net/URI;",
         "getDp",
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
public final class GetDataPointConstraint<T> extends Method<Unit, Constraint<? super T>> {
   @NotNull
   private final DataPoint<T> dp;
   @NotNull
   private final URI baseAddress;

   public GetDataPointConstraint(@NotNull DataPoint<T> dp) {
      super();
      Intrinsics.checkNotNullParameter(dp, "dp");
      this.dp = dp;
      this.baseAddress = this.dp.getBaseAddress();
   }

   @NotNull
   public final DataPoint<T> getDp() {
      return this.dp;
   }

   @NotNull
   @Override
   public URI getBaseAddress() {
      return this.baseAddress;
   }

   @NotNull
   public final DataPoint<T> component1() {
      return this.dp;
   }

   @NotNull
   public final GetDataPointConstraint<T> copy(@NotNull DataPoint<T> dp) {
      Intrinsics.checkNotNullParameter(dp, "dp");
      return new GetDataPointConstraint<>(dp);
   }

   public static GetDataPointConstraint copy$default(GetDataPointConstraint this$0, DataPoint dp, int mask, Object marker) {
      if ((mask & 1) != 0) {
         dp = this$0.dp;
      }

      return this$0.copy(dp);
   }

   @NotNull
   @Override
   public String toString() {
      return "GetDataPointConstraint(dp=" + this.dp + ")";
   }

   @Override
   public int hashCode() {
      return this.dp.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else {
         return !(other instanceof GetDataPointConstraint otherGetDataPointConstraint) ? false : Intrinsics.areEqual(this.dp, otherGetDataPointConstraint.dp);
      }
   }
}
