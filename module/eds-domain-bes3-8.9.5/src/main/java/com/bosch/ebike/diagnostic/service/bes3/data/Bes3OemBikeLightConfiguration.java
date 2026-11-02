package com.bosch.ebike.diagnostic.service.bes3.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0005H\u00c6\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b\u00a8\u0006\u0017",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes3/data/Bes3OemBikeLightConfiguration;",
         "",
         "configuration",
         "Lcom/bosch/ebike/diagnostic/service/bes3/data/Bes3BikeLightConfigurationEnum;",
         "lightAvailable",
         "",
         "lightConfigurable",
         "(Lcom/bosch/ebike/diagnostic/service/bes3/data/Bes3BikeLightConfigurationEnum;ZZ)V",
         "getConfiguration",
         "()Lcom/bosch/ebike/diagnostic/service/bes3/data/Bes3BikeLightConfigurationEnum;",
         "getLightAvailable",
         "()Z",
         "getLightConfigurable",
         "component1",
         "component2",
         "component3",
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
public final class Bes3OemBikeLightConfiguration {
   @NotNull
   private final Bes3BikeLightConfigurationEnum configuration;
   private final boolean lightAvailable;
   private final boolean lightConfigurable;

   public Bes3OemBikeLightConfiguration(@NotNull Bes3BikeLightConfigurationEnum configuration, boolean lightAvailable, boolean lightConfigurable) {
      super();
      Intrinsics.checkNotNullParameter(configuration, "configuration");
      this.configuration = configuration;
      this.lightAvailable = lightAvailable;
      this.lightConfigurable = lightConfigurable;
   }

   @NotNull
   public final Bes3BikeLightConfigurationEnum getConfiguration() {
      return this.configuration;
   }

   public final boolean getLightAvailable() {
      return this.lightAvailable;
   }

   public final boolean getLightConfigurable() {
      return this.lightConfigurable;
   }

   @NotNull
   public final Bes3BikeLightConfigurationEnum component1() {
      return this.configuration;
   }

   public final boolean component2() {
      return this.lightAvailable;
   }

   public final boolean component3() {
      return this.lightConfigurable;
   }

   @NotNull
   public final Bes3OemBikeLightConfiguration copy(@NotNull Bes3BikeLightConfigurationEnum configuration, boolean lightAvailable, boolean lightConfigurable) {
      Intrinsics.checkNotNullParameter(configuration, "configuration");
      return new Bes3OemBikeLightConfiguration(configuration, lightAvailable, lightConfigurable);
   }

   public static Bes3OemBikeLightConfiguration copy$default(
      Bes3OemBikeLightConfiguration this$0, Bes3BikeLightConfigurationEnum configuration, boolean lightAvailable, boolean lightConfigurable, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         configuration = this$0.configuration;
      }

      if ((mask & 2) != 0) {
         lightAvailable = this$0.lightAvailable;
      }

      if ((mask & 4) != 0) {
         lightConfigurable = this$0.lightConfigurable;
      }

      return this$0.copy(configuration, lightAvailable, lightConfigurable);
   }

   @NotNull
   @Override
   public String toString() {
      return "Bes3OemBikeLightConfiguration(configuration="
         + this.configuration
         + ", lightAvailable="
         + this.lightAvailable
         + ", lightConfigurable="
         + this.lightConfigurable
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.configuration.hashCode();
      int resultTimes31 = result * 31;
      byte booleanFlag = (byte)(this.lightAvailable ? 1 : 0);
      if (this.lightAvailable) {
         booleanFlag = 1;
      }

      result = resultTimes31 + booleanFlag;
      resultTimes31 = result * 31;
      booleanFlag = (byte)(this.lightConfigurable ? 1 : 0);
      if (this.lightConfigurable) {
         booleanFlag = 1;
      }

      return resultTimes31 + booleanFlag;
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Bes3OemBikeLightConfiguration otherBes3OemBikeLightConfiguration)) {
         return false;
      } else if (this.configuration != otherBes3OemBikeLightConfiguration.configuration) {
         return false;
      } else {
         return this.lightAvailable != otherBes3OemBikeLightConfiguration.lightAvailable ? false : this.lightConfigurable == otherBes3OemBikeLightConfiguration.lightConfigurable;
      }
   }
}
