package com.bosch.ebike.diagnostic.communication.bct.bes3.connectionstate;

import com.bosch.ebike.diagnostic.base.domain.communication.simpleprotocol.SimpleProtocolTransport;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0007H\u00c6\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001J\t\u0010\u0017\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u0018",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/bct/bes3/connectionstate/Bes3BctConnectionState;",
         "",
         "connected",
         "",
         "devicePath",
         "",
         "simpleProtocolTransport",
         "Lcom/bosch/ebike/diagnostic/base/domain/communication/simpleprotocol/SimpleProtocolTransport;",
         "(ZLjava/lang/String;Lcom/bosch/ebike/diagnostic/base/domain/communication/simpleprotocol/SimpleProtocolTransport;)V",
         "getConnected",
         "()Z",
         "getDevicePath",
         "()Ljava/lang/String;",
         "getSimpleProtocolTransport",
         "()Lcom/bosch/ebike/diagnostic/base/domain/communication/simpleprotocol/SimpleProtocolTransport;",
         "component1",
         "component2",
         "component3",
         "copy",
         "equals",
         "other",
         "hashCode",
         "",
         "toString",
         "eds-communication-bct"
   }
)
public final class Bes3BctConnectionState {
   private final boolean connected;
   @NotNull
   private final String devicePath;
   @NotNull
   private final SimpleProtocolTransport simpleProtocolTransport;

   public Bes3BctConnectionState(boolean connected, @NotNull String devicePath, @NotNull SimpleProtocolTransport simpleProtocolTransport) {
      super();
      Intrinsics.checkNotNullParameter(devicePath, "devicePath");
      Intrinsics.checkNotNullParameter(simpleProtocolTransport, "simpleProtocolTransport");
      this.connected = connected;
      this.devicePath = devicePath;
      this.simpleProtocolTransport = simpleProtocolTransport;
   }

   public final boolean getConnected() {
      return this.connected;
   }

   @NotNull
   public final String getDevicePath() {
      return this.devicePath;
   }

   @NotNull
   public final SimpleProtocolTransport getSimpleProtocolTransport() {
      return this.simpleProtocolTransport;
   }

   public final boolean component1() {
      return this.connected;
   }

   @NotNull
   public final String component2() {
      return this.devicePath;
   }

   @NotNull
   public final SimpleProtocolTransport component3() {
      return this.simpleProtocolTransport;
   }

   @NotNull
   public final Bes3BctConnectionState copy(boolean connected, @NotNull String devicePath, @NotNull SimpleProtocolTransport simpleProtocolTransport) {
      Intrinsics.checkNotNullParameter(devicePath, "devicePath");
      Intrinsics.checkNotNullParameter(simpleProtocolTransport, "simpleProtocolTransport");
      return new Bes3BctConnectionState(connected, devicePath, simpleProtocolTransport);
   }

   public static Bes3BctConnectionState copy$default(
      Bes3BctConnectionState this$0, boolean connected, String devicePath, SimpleProtocolTransport simpleProtocolTransport, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         connected = this$0.connected;
      }

      if ((mask & 2) != 0) {
         devicePath = this$0.devicePath;
      }

      if ((mask & 4) != 0) {
         simpleProtocolTransport = this$0.simpleProtocolTransport;
      }

      return this$0.copy(connected, devicePath, simpleProtocolTransport);
   }

   @NotNull
   @Override
   public String toString() {
      return "Bes3BctConnectionState(connected="
         + this.connected
         + ", devicePath="
         + this.devicePath
         + ", simpleProtocolTransport="
         + this.simpleProtocolTransport
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.connected ? 1 : 0;
      result = result * 31 + this.devicePath.hashCode();
      return result * 31 + this.simpleProtocolTransport.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Bes3BctConnectionState otherBes3BctConnectionState)) {
         return false;
      } else if (this.connected != otherBes3BctConnectionState.connected) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.devicePath, otherBes3BctConnectionState.devicePath)
            ? false
            : Intrinsics.areEqual(this.simpleProtocolTransport, otherBes3BctConnectionState.simpleProtocolTransport);
      }
   }
}
