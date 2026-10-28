package com.bosch.ebike.diagnostic.base.domain.bike.communication.mcsp;

import kotlin.Metadata;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\rX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R\u001a\u0010\u0015\u001a\u00020\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\b\u00a8\u0006\u0018",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/bike/communication/mcsp/McspState;",
         "",
         "()V",
         "initialCommandsReceived",
         "",
         "getInitialCommandsReceived",
         "()Z",
         "setInitialCommandsReceived",
         "(Z)V",
         "initialCommandsSent",
         "getInitialCommandsSent",
         "setInitialCommandsSent",
         "maxFromBrcPacketSize",
         "",
         "getMaxFromBrcPacketSize",
         "()I",
         "setMaxFromBrcPacketSize",
         "(I)V",
         "maxToBrcPacketSize",
         "getMaxToBrcPacketSize",
         "setMaxToBrcPacketSize",
         "usbVersionCompatible",
         "getUsbVersionCompatible",
         "setUsbVersionCompatible",
         "eds-communication-bike3"
   }
)
public final class McspState {
   private boolean initialCommandsReceived;
   private boolean initialCommandsSent;
   private boolean usbVersionCompatible;
   private int maxToBrcPacketSize = -1;
   private int maxFromBrcPacketSize = -1;

   public final boolean getInitialCommandsReceived() {
      return this.initialCommandsReceived;
   }

   public final void setInitialCommandsReceived(boolean $set$$$) {
      this.initialCommandsReceived = $set$$$;
   }

   public final boolean getInitialCommandsSent() {
      return this.initialCommandsSent;
   }

   public final void setInitialCommandsSent(boolean $set$$$) {
      this.initialCommandsSent = $set$$$;
   }

   public final boolean getUsbVersionCompatible() {
      return this.usbVersionCompatible;
   }

   public final void setUsbVersionCompatible(boolean $set$$$) {
      this.usbVersionCompatible = $set$$$;
   }

   public final int getMaxToBrcPacketSize() {
      return this.maxToBrcPacketSize;
   }

   public final void setMaxToBrcPacketSize(int $set$$$) {
      this.maxToBrcPacketSize = $set$$$;
   }

   public final int getMaxFromBrcPacketSize() {
      return this.maxFromBrcPacketSize;
   }

   public final void setMaxFromBrcPacketSize(int $set$$$) {
      this.maxFromBrcPacketSize = $set$$$;
   }
}
