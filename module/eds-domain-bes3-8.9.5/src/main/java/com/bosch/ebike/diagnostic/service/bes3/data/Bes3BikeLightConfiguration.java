package com.bosch.ebike.diagnostic.service.bes3.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\bJ\t\u0010\r\u001a\u00020\u0005H\u00c6\u0003J$\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001\u00a2\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0016",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes3/data/Bes3BikeLightConfiguration;",
         "",
         "lightAvailable",
         "",
         "value",
         "Lcom/bosch/ebike/diagnostic/service/bes3/data/Bes3BikeLightConfigurationEnum;",
         "(Ljava/lang/Boolean;Lcom/bosch/ebike/diagnostic/service/bes3/data/Bes3BikeLightConfigurationEnum;)V",
         "getLightAvailable",
         "()Ljava/lang/Boolean;",
         "Ljava/lang/Boolean;",
         "getValue",
         "()Lcom/bosch/ebike/diagnostic/service/bes3/data/Bes3BikeLightConfigurationEnum;",
         "component1",
         "component2",
         "copy",
         "(Ljava/lang/Boolean;Lcom/bosch/ebike/diagnostic/service/bes3/data/Bes3BikeLightConfigurationEnum;)Lcom/bosch/ebike/diagnostic/service/bes3/data/Bes3BikeLightConfiguration;",
         "equals",
         "other",
         "hashCode",
         "",
         "toString",
         "",
         "eds-domain-bes3"
   }
)
public final class Bes3BikeLightConfiguration {
   @Nullable
   private final Boolean lightAvailable;
   @NotNull
   private final Bes3BikeLightConfigurationEnum value;

   public Bes3BikeLightConfiguration(@Nullable Boolean lightAvailable, @NotNull Bes3BikeLightConfigurationEnum value) {
      super();
      Intrinsics.checkNotNullParameter(value, "value");
      this.lightAvailable = lightAvailable;
      this.value = value;
   }

   @Nullable
   public final Boolean getLightAvailable() {
      return this.lightAvailable;
   }

   @NotNull
   public final Bes3BikeLightConfigurationEnum getValue() {
      return this.value;
   }

   @Nullable
   public final Boolean component1() {
      return this.lightAvailable;
   }

   @NotNull
   public final Bes3BikeLightConfigurationEnum component2() {
      return this.value;
   }

   @NotNull
   public final Bes3BikeLightConfiguration copy(@Nullable Boolean lightAvailable, @NotNull Bes3BikeLightConfigurationEnum value) {
      Intrinsics.checkNotNullParameter(value, "value");
      return new Bes3BikeLightConfiguration(lightAvailable, value);
   }

   public static Bes3BikeLightConfiguration copy$default(
      Bes3BikeLightConfiguration this$0, Boolean lightAvailable, Bes3BikeLightConfigurationEnum value, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         lightAvailable = this$0.lightAvailable;
      }

      if ((mask & 2) != 0) {
         value = this$0.value;
      }

      return this$0.copy(lightAvailable, value);
   }

   @NotNull
   @Override
   public String toString() {
      return "Bes3BikeLightConfiguration(lightAvailable=" + this.lightAvailable + ", value=" + this.value + ")";
   }

   @Override
   public int hashCode() {
      int result = this.lightAvailable == null ? 0 : this.lightAvailable.hashCode();
      return result * 31 + this.value.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Bes3BikeLightConfiguration otherBes3BikeLightConfiguration)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.lightAvailable, otherBes3BikeLightConfiguration.lightAvailable) ? false : this.value == otherBes3BikeLightConfiguration.value;
      }
   }
}
