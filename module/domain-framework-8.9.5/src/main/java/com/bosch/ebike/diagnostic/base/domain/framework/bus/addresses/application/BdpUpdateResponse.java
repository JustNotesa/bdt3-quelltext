package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\f\u001a\u00020\rH\u00d6\u0001J\t\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpUpdateResponse;",
         "",
         "v2",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpUpdateResponseV2;",
         "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpUpdateResponseV2;)V",
         "getV2",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpUpdateResponseV2;",
         "component1",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "",
         "domain-framework"
   }
)
public final class BdpUpdateResponse {
   @NotNull
   private final BdpUpdateResponseV2 v2;

   public BdpUpdateResponse(@NotNull BdpUpdateResponseV2 v2) {
      super();
      Intrinsics.checkNotNullParameter(v2, "v2");
      this.v2 = v2;
   }

   @NotNull
   public final BdpUpdateResponseV2 getV2() {
      return this.v2;
   }

   @NotNull
   public final BdpUpdateResponseV2 component1() {
      return this.v2;
   }

   @NotNull
   public final BdpUpdateResponse copy(@NotNull BdpUpdateResponseV2 v2) {
      Intrinsics.checkNotNullParameter(v2, "v2");
      return new BdpUpdateResponse(v2);
   }

   public static BdpUpdateResponse copy$default(BdpUpdateResponse this$0, BdpUpdateResponseV2 v2, int mask, Object marker) {
      if ((mask & 1) != 0) {
         v2 = this$0.v2;
      }

      return this$0.copy(v2);
   }

   @NotNull
   @Override
   public String toString() {
      return "BdpUpdateResponse(v2=" + this.v2 + ")";
   }

   @Override
   public int hashCode() {
      return this.v2.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else {
         return !(other instanceof BdpUpdateResponse otherResponse) ? false : Intrinsics.areEqual(this.v2, otherResponse.v2);
      }
   }
}
