package com.bosch.ebike.diagnostic.service.bes3.bike.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0015",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Button;",
         "",
         "device",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/ButtonDevice;",
         "keyCode",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/ButtonKeyCode;",
         "(Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/ButtonDevice;Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/ButtonKeyCode;)V",
         "getDevice",
         "()Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/ButtonDevice;",
         "getKeyCode",
         "()Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/ButtonKeyCode;",
         "component1",
         "component2",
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
public final class Button {
   @NotNull
   private final ButtonDevice device;
   @NotNull
   private final ButtonKeyCode keyCode;

   public Button(@NotNull ButtonDevice device, @NotNull ButtonKeyCode keyCode) {
      super();
      Intrinsics.checkNotNullParameter(device, "device");
      Intrinsics.checkNotNullParameter(keyCode, "keyCode");
      this.device = device;
      this.keyCode = keyCode;
   }

   @NotNull
   public final ButtonDevice getDevice() {
      return this.device;
   }

   @NotNull
   public final ButtonKeyCode getKeyCode() {
      return this.keyCode;
   }

   @NotNull
   public final ButtonDevice component1() {
      return this.device;
   }

   @NotNull
   public final ButtonKeyCode component2() {
      return this.keyCode;
   }

   @NotNull
   public final Button copy(@NotNull ButtonDevice device, @NotNull ButtonKeyCode keyCode) {
      Intrinsics.checkNotNullParameter(device, "device");
      Intrinsics.checkNotNullParameter(keyCode, "keyCode");
      return new Button(device, keyCode);
   }

   public static Button copy$default(Button this$0, ButtonDevice device, ButtonKeyCode keyCode, int mask, Object marker) {
      if ((mask & 1) != 0) {
         device = this$0.device;
      }

      if ((mask & 2) != 0) {
         keyCode = this$0.keyCode;
      }

      return this$0.copy(device, keyCode);
   }

   @NotNull
   @Override
   public String toString() {
      return "Button(device=" + this.device + ", keyCode=" + this.keyCode + ")";
   }

   @Override
   public int hashCode() {
      int result = this.device.hashCode();
      return result * 31 + this.keyCode.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Button otherButton)) {
         return false;
      } else {
         return this.device != otherButton.device ? false : this.keyCode == otherButton.keyCode;
      }
   }
}
