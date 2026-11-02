package com.bosch.ebike.diagnostic.domain.bct.api.adapter;

import com.bosch.ebike.diagnostic.domain.bct.api.communication.BctInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0014",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/adapter/BctConnectionState;",
         "",
         "connected",
         "",
         "bct",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctInterface;",
         "(ZLcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctInterface;)V",
         "getBct",
         "()Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctInterface;",
         "getConnected",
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
         "eds-domain-bct"
   }
)
public final class BctConnectionState {
   private final boolean connected;
   @NotNull
   private final BctInterface bct;

   public BctConnectionState(boolean connected, @NotNull BctInterface bct) {
      super();
      Intrinsics.checkNotNullParameter(bct, "bct");
      this.connected = connected;
      this.bct = bct;
   }

   public final boolean getConnected() {
      return this.connected;
   }

   @NotNull
   public final BctInterface getBct() {
      return this.bct;
   }

   public final boolean component1() {
      return this.connected;
   }

   @NotNull
   public final BctInterface component2() {
      return this.bct;
   }

   @NotNull
   public final BctConnectionState copy(boolean connected, @NotNull BctInterface bct) {
      Intrinsics.checkNotNullParameter(bct, "bct");
      return new BctConnectionState(connected, bct);
   }

   public static BctConnectionState copy$default(BctConnectionState this$0, boolean connected, BctInterface bct, int mask, Object marker) {
      if ((mask & 1) != 0) {
         connected = this$0.connected;
      }

      if ((mask & 2) != 0) {
         bct = this$0.bct;
      }

      return this$0.copy(connected, bct);
   }

   @NotNull
   @Override
   public String toString() {
      return "BctConnectionState(connected=" + this.connected + ", bct=" + this.bct + ")";
   }

   @Override
   public int hashCode() {
      byte connectedFlag = (byte)(this.connected ? 1 : 0);

      int result = connectedFlag;
      return result * 31 + this.bct.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof BctConnectionState otherBctConnectionState)) {
         return false;
      } else {
         return this.connected != otherBctConnectionState.connected ? false : Intrinsics.areEqual(this.bct, otherBctConnectionState.bct);
      }
   }
}
