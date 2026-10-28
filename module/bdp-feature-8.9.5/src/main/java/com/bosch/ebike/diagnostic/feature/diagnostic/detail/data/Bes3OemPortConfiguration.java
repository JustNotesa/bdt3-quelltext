package com.bosch.ebike.diagnostic.feature.diagnostic.detail.data;

import com.bosch.ebike.bes3.messagebus.OemPortConfiguration;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0005H\u00c6\u0003J)\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001J\t\u0010\u0015\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/Bes3OemPortConfiguration;",
         "",
         "productCode",
         "",
         "lowPowerPortConfigurableByIbd",
         "",
         "highPowerPortConfigurableByIbd",
         "(Ljava/lang/String;ZZ)V",
         "getHighPowerPortConfigurableByIbd",
         "()Z",
         "getLowPowerPortConfigurableByIbd",
         "getProductCode",
         "()Ljava/lang/String;",
         "component1",
         "component2",
         "component3",
         "copy",
         "equals",
         "other",
         "hashCode",
         "",
         "toString",
         "Companion",
         "bdp-feature"
   }
)
public final class Bes3OemPortConfiguration {
   @NotNull
   public static final Bes3OemPortConfiguration.Companion Companion = new Bes3OemPortConfiguration.Companion(null);
   @Nullable
   private final String productCode;
   private final boolean lowPowerPortConfigurableByIbd;
   private final boolean highPowerPortConfigurableByIbd;

   public Bes3OemPortConfiguration(@Nullable String productCode, boolean lowPowerPortConfigurableByIbd, boolean highPowerPortConfigurableByIbd) {
      this.productCode = productCode;
      this.lowPowerPortConfigurableByIbd = lowPowerPortConfigurableByIbd;
      this.highPowerPortConfigurableByIbd = highPowerPortConfigurableByIbd;
   }

   @Nullable
   public final String getProductCode() {
      return this.productCode;
   }

   public final boolean getLowPowerPortConfigurableByIbd() {
      return this.lowPowerPortConfigurableByIbd;
   }

   public final boolean getHighPowerPortConfigurableByIbd() {
      return this.highPowerPortConfigurableByIbd;
   }

   @Nullable
   public final String component1() {
      return this.productCode;
   }

   public final boolean component2() {
      return this.lowPowerPortConfigurableByIbd;
   }

   public final boolean component3() {
      return this.highPowerPortConfigurableByIbd;
   }

   @NotNull
   public final Bes3OemPortConfiguration copy(@Nullable String productCode, boolean lowPowerPortConfigurableByIbd, boolean highPowerPortConfigurableByIbd) {
      return new Bes3OemPortConfiguration(productCode, lowPowerPortConfigurableByIbd, highPowerPortConfigurableByIbd);
   }

   public static Bes3OemPortConfiguration copy$default(Bes3OemPortConfiguration var0, String var1, boolean var2, boolean var3, int var4, Object var5) {
      if ((var4 & 1) != 0) {
         var1 = var0.productCode;
      }

      if ((var4 & 2) != 0) {
         var2 = var0.lowPowerPortConfigurableByIbd;
      }

      if ((var4 & 4) != 0) {
         var3 = var0.highPowerPortConfigurableByIbd;
      }

      return var0.copy(var1, var2, var3);
   }

   @NotNull
   @Override
   public String toString() {
      return "Bes3OemPortConfiguration(productCode="
         + this.productCode
         + ", lowPowerPortConfigurableByIbd="
         + this.lowPowerPortConfigurableByIbd
         + ", highPowerPortConfigurableByIbd="
         + this.highPowerPortConfigurableByIbd
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.productCode == null ? 0 : this.productCode.hashCode();
      int var10000 = result * 31;
      byte var10001 = this.lowPowerPortConfigurableByIbd;
      if (this.lowPowerPortConfigurableByIbd) {
         var10001 = 1;
      }

      result = var10000 + var10001;
      var10000 = result * 31;
      var10001 = this.highPowerPortConfigurableByIbd;
      if (this.highPowerPortConfigurableByIbd) {
         var10001 = 1;
      }

      return var10000 + var10001;
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Bes3OemPortConfiguration var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.productCode, var2.productCode)) {
         return false;
      } else {
         return this.lowPowerPortConfigurableByIbd != var2.lowPowerPortConfigurableByIbd
            ? false
            : this.highPowerPortConfigurableByIbd == var2.highPowerPortConfigurableByIbd;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b\u00a8\u0006\t",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/Bes3OemPortConfiguration$Companion;",
            "",
            "()V",
            "ofMessageBus",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/Bes3OemPortConfiguration;",
            "productCode",
            "",
            "it",
            "Lcom/bosch/ebike/bes3/messagebus/OemPortConfiguration;",
            "bdp-feature"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final Bes3OemPortConfiguration ofMessageBus(@Nullable String productCode, @NotNull OemPortConfiguration it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return new Bes3OemPortConfiguration(productCode, it.getLowPowerPortConfigurableByIbd(), it.getHighPowerPortConfigurableByIbd());
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
