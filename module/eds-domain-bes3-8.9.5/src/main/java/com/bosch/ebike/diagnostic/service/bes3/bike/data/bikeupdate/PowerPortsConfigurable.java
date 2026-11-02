package com.bosch.ebike.diagnostic.service.bes3.bike.data.bikeupdate;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001J\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0012",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/bikeupdate/PowerPortsConfigurable;",
         "",
         "lppConfigurable",
         "",
         "hppConfigurable",
         "(ZZ)V",
         "getHppConfigurable",
         "()Z",
         "getLppConfigurable",
         "component1",
         "component2",
         "copy",
         "equals",
         "other",
         "hashCode",
         "",
         "toString",
         "",
         "eds-domain-bes3"
   }
)
public final class PowerPortsConfigurable {
   private final boolean lppConfigurable;
   private final boolean hppConfigurable;

   public PowerPortsConfigurable(boolean lppConfigurable, boolean hppConfigurable) {
      this.lppConfigurable = lppConfigurable;
      this.hppConfigurable = hppConfigurable;
   }

   public final boolean getLppConfigurable() {
      return this.lppConfigurable;
   }

   public final boolean getHppConfigurable() {
      return this.hppConfigurable;
   }

   public final boolean component1() {
      return this.lppConfigurable;
   }

   public final boolean component2() {
      return this.hppConfigurable;
   }

   @NotNull
   public final PowerPortsConfigurable copy(boolean lppConfigurable, boolean hppConfigurable) {
      return new PowerPortsConfigurable(lppConfigurable, hppConfigurable);
   }

   public static PowerPortsConfigurable copy$default(PowerPortsConfigurable this$0, boolean lppConfigurable, boolean hppConfigurable, int mask, Object marker) {
      if ((mask & 1) != 0) {
         lppConfigurable = this$0.lppConfigurable;
      }

      if ((mask & 2) != 0) {
         hppConfigurable = this$0.hppConfigurable;
      }

      return this$0.copy(lppConfigurable, hppConfigurable);
   }

   @NotNull
   @Override
   public String toString() {
      return "PowerPortsConfigurable(lppConfigurable=" + this.lppConfigurable + ", hppConfigurable=" + this.hppConfigurable + ")";
   }

   @Override
   public int hashCode() {
      int resultTimes31 = (int)(this.lppConfigurable ? 1 : 0);
      if (this.lppConfigurable) {
         resultTimes31 = 1;
      }

      int result = resultTimes31;
      resultTimes31 = result * 31;
      byte booleanFlag = (byte)(this.hppConfigurable ? 1 : 0);
      if (this.hppConfigurable) {
         booleanFlag = 1;
      }

      return resultTimes31 + booleanFlag;
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof PowerPortsConfigurable otherPowerPortsConfigurable)) {
         return false;
      } else {
         return this.lppConfigurable != otherPowerPortsConfigurable.lppConfigurable ? false : this.hppConfigurable == otherPowerPortsConfigurable.hppConfigurable;
      }
   }
}
