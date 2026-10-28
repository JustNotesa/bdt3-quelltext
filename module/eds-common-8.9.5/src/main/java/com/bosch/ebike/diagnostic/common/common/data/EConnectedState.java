package com.bosch.ebike.diagnostic.common.common.data;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\u0001\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t\u00a8\u0006\u000b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/common/common/data/EConnectedState;",
         "",
         "connected",
         "",
         "(Ljava/lang/String;IZ)V",
         "getConnected",
         "()Z",
         "DISCONNECTED",
         "APPLICATION",
         "BOOTLOADER",
         "Companion",
         "eds-common"
   }
)
public enum EConnectedState {
   DISCONNECTED(false),
   APPLICATION(true),
   BOOTLOADER(true);

   @NotNull
   public static final EConnectedState.Companion Companion = new EConnectedState.Companion(null);
   private final boolean connected;
   private static final EConnectedState[] $VALUES = $values();

   EConnectedState(boolean connected) {
      this.connected = connected;
   }

   public final boolean getConnected() {
      return this.connected;
   }

   private static final EConnectedState[] $values() {
      return new EConnectedState[]{DISCONNECTED, APPLICATION, BOOTLOADER};
   }

   @JvmStatic
   public static final boolean isConnected(@Nullable EConnectedState $this$isConnected) {
      return Companion.isConnected($this$isConnected);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u0004*\u0004\u0018\u00010\u0005H\u0007\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/common/common/data/EConnectedState$Companion;",
            "",
            "()V",
            "isConnected",
            "",
            "Lcom/bosch/ebike/diagnostic/common/common/data/EConnectedState;",
            "eds-common"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @JvmStatic
      public final boolean isConnected(@Nullable EConnectedState $this$isConnected) {
         return $this$isConnected != null ? $this$isConnected.getConnected() : false;
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
