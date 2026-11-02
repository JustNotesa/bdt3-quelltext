package com.bosch.ebike.diagnostic.service.bes3.bike.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0005H\u00c6\u0003J1\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u0014\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001J\t\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001R\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f\u00a8\u0006\u001a",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/OemSpeedSourceConfiguration;",
         "",
         "speedSource",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/SpeedSource;",
         "secondSpeedSourceRequired",
         "",
         "secondSpeedSource",
         "speedSourceConfigurableIbd",
         "(Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/SpeedSource;ZLcom/bosch/ebike/diagnostic/service/bes3/bike/data/SpeedSource;Z)V",
         "getSecondSpeedSource",
         "()Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/SpeedSource;",
         "getSecondSpeedSourceRequired",
         "()Z",
         "getSpeedSource",
         "getSpeedSourceConfigurableIbd",
         "component1",
         "component2",
         "component3",
         "component4",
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
public final class OemSpeedSourceConfiguration {
   @NotNull
   private final SpeedSource speedSource;
   private final boolean secondSpeedSourceRequired;
   @NotNull
   private final SpeedSource secondSpeedSource;
   private final boolean speedSourceConfigurableIbd;

   public OemSpeedSourceConfiguration(
      @NotNull SpeedSource speedSource, boolean secondSpeedSourceRequired, @NotNull SpeedSource secondSpeedSource, boolean speedSourceConfigurableIbd
   ) {
      super();
      Intrinsics.checkNotNullParameter(speedSource, "speedSource");
      Intrinsics.checkNotNullParameter(secondSpeedSource, "secondSpeedSource");
      this.speedSource = speedSource;
      this.secondSpeedSourceRequired = secondSpeedSourceRequired;
      this.secondSpeedSource = secondSpeedSource;
      this.speedSourceConfigurableIbd = speedSourceConfigurableIbd;
   }

   @NotNull
   public final SpeedSource getSpeedSource() {
      return this.speedSource;
   }

   public final boolean getSecondSpeedSourceRequired() {
      return this.secondSpeedSourceRequired;
   }

   @NotNull
   public final SpeedSource getSecondSpeedSource() {
      return this.secondSpeedSource;
   }

   public final boolean getSpeedSourceConfigurableIbd() {
      return this.speedSourceConfigurableIbd;
   }

   @NotNull
   public final SpeedSource component1() {
      return this.speedSource;
   }

   public final boolean component2() {
      return this.secondSpeedSourceRequired;
   }

   @NotNull
   public final SpeedSource component3() {
      return this.secondSpeedSource;
   }

   public final boolean component4() {
      return this.speedSourceConfigurableIbd;
   }

   @NotNull
   public final OemSpeedSourceConfiguration copy(
      @NotNull SpeedSource speedSource, boolean secondSpeedSourceRequired, @NotNull SpeedSource secondSpeedSource, boolean speedSourceConfigurableIbd
   ) {
      Intrinsics.checkNotNullParameter(speedSource, "speedSource");
      Intrinsics.checkNotNullParameter(secondSpeedSource, "secondSpeedSource");
      return new OemSpeedSourceConfiguration(speedSource, secondSpeedSourceRequired, secondSpeedSource, speedSourceConfigurableIbd);
   }

   public static OemSpeedSourceConfiguration copy$default(
      OemSpeedSourceConfiguration this$0, SpeedSource speedSource, boolean secondSpeedSourceRequired, SpeedSource secondSpeedSource, boolean speedSourceConfigurableIbd, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         speedSource = this$0.speedSource;
      }

      if ((mask & 2) != 0) {
         secondSpeedSourceRequired = this$0.secondSpeedSourceRequired;
      }

      if ((mask & 4) != 0) {
         secondSpeedSource = this$0.secondSpeedSource;
      }

      if ((mask & 8) != 0) {
         speedSourceConfigurableIbd = this$0.speedSourceConfigurableIbd;
      }

      return this$0.copy(speedSource, secondSpeedSourceRequired, secondSpeedSource, speedSourceConfigurableIbd);
   }

   @NotNull
   @Override
   public String toString() {
      return "OemSpeedSourceConfiguration(speedSource="
         + this.speedSource
         + ", secondSpeedSourceRequired="
         + this.secondSpeedSourceRequired
         + ", secondSpeedSource="
         + this.secondSpeedSource
         + ", speedSourceConfigurableIbd="
         + this.speedSourceConfigurableIbd
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.speedSource.hashCode();
      int resultTimes31 = result * 31;
      byte booleanFlag = (byte)(this.secondSpeedSourceRequired ? 1 : 0);
      if (this.secondSpeedSourceRequired) {
         booleanFlag = 1;
      }

      result = resultTimes31 + booleanFlag;
      result = result * 31 + this.secondSpeedSource.hashCode();
      resultTimes31 = result * 31;
      booleanFlag = (byte)(this.speedSourceConfigurableIbd ? 1 : 0);
      if (this.speedSourceConfigurableIbd) {
         booleanFlag = 1;
      }

      return resultTimes31 + booleanFlag;
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof OemSpeedSourceConfiguration otherOemSpeedSourceConfiguration)) {
         return false;
      } else if (this.speedSource != otherOemSpeedSourceConfiguration.speedSource) {
         return false;
      } else if (this.secondSpeedSourceRequired != otherOemSpeedSourceConfiguration.secondSpeedSourceRequired) {
         return false;
      } else {
         return this.secondSpeedSource != otherOemSpeedSourceConfiguration.secondSpeedSource ? false : this.speedSourceConfigurableIbd == otherOemSpeedSourceConfiguration.speedSourceConfigurableIbd;
      }
   }
}
