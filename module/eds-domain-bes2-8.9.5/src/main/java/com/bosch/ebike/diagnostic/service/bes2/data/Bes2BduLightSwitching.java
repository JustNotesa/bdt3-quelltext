package com.bosch.ebike.diagnostic.service.bes2.data;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001J\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0012",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BduLightSwitching;",
         "",
         "autoSwitching",
         "",
         "driverSwitchingAllowed",
         "(ZZ)V",
         "getAutoSwitching",
         "()Z",
         "getDriverSwitchingAllowed",
         "component1",
         "component2",
         "copy",
         "equals",
         "other",
         "hashCode",
         "",
         "toString",
         "",
         "eds-domain-bes2"
   }
)
public final class Bes2BduLightSwitching {
   private final boolean autoSwitching;
   private final boolean driverSwitchingAllowed;

   public Bes2BduLightSwitching(boolean autoSwitching, boolean driverSwitchingAllowed) {
      this.autoSwitching = autoSwitching;
      this.driverSwitchingAllowed = driverSwitchingAllowed;
   }

   public final boolean getAutoSwitching() {
      return this.autoSwitching;
   }

   public final boolean getDriverSwitchingAllowed() {
      return this.driverSwitchingAllowed;
   }

   public final boolean component1() {
      return this.autoSwitching;
   }

   public final boolean component2() {
      return this.driverSwitchingAllowed;
   }

   @NotNull
   public final Bes2BduLightSwitching copy(boolean autoSwitching, boolean driverSwitchingAllowed) {
      return new Bes2BduLightSwitching(autoSwitching, driverSwitchingAllowed);
   }

   public static Bes2BduLightSwitching copy$default(Bes2BduLightSwitching var0, boolean var1, boolean var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = var0.autoSwitching;
      }

      if ((var3 & 2) != 0) {
         var2 = var0.driverSwitchingAllowed;
      }

      return var0.copy(var1, var2);
   }

   @NotNull
   @Override
   public String toString() {
      return "Bes2BduLightSwitching(autoSwitching=" + this.autoSwitching + ", driverSwitchingAllowed=" + this.driverSwitchingAllowed + ")";
   }

   @Override
   public int hashCode() {
      int var10000 = (int)(this.autoSwitching ? 1 : 0);
      if (this.autoSwitching) {
         var10000 = 1;
      }

      int result = var10000;
      var10000 = result * 31;
      byte var10001 = (byte)(this.driverSwitchingAllowed ? 1 : 0);
      if (this.driverSwitchingAllowed) {
         var10001 = 1;
      }

      return var10000 + var10001;
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Bes2BduLightSwitching var2)) {
         return false;
      } else {
         return this.autoSwitching != var2.autoSwitching ? false : this.driverSwitchingAllowed == var2.driverSwitchingAllowed;
      }
   }
}
