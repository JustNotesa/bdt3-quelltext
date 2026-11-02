package com.bosch.ebike.diagnostic.feature.diagnostic.detail.data;

import com.bosch.ebike.bes3.messagebus.OemMultiPurposePortConfiguration;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001f\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001J\t\u0010\u0012\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0014",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/Bes3MultiPurposePortConfiguration;",
         "",
         "productCode",
         "",
         "multiPurposePortConfigurableByIbd",
         "",
         "(Ljava/lang/String;Z)V",
         "getMultiPurposePortConfigurableByIbd",
         "()Z",
         "getProductCode",
         "()Ljava/lang/String;",
         "component1",
         "component2",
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
public final class Bes3MultiPurposePortConfiguration {
   @NotNull
   public static final Bes3MultiPurposePortConfiguration.Companion Companion = new Bes3MultiPurposePortConfiguration.Companion(null);
   @Nullable
   private final String productCode;
   private final boolean multiPurposePortConfigurableByIbd;

   public Bes3MultiPurposePortConfiguration(@Nullable String productCode, boolean multiPurposePortConfigurableByIbd) {
      this.productCode = productCode;
      this.multiPurposePortConfigurableByIbd = multiPurposePortConfigurableByIbd;
   }

   @Nullable
   public final String getProductCode() {
      return this.productCode;
   }

   public final boolean getMultiPurposePortConfigurableByIbd() {
      return this.multiPurposePortConfigurableByIbd;
   }

   @Nullable
   public final String component1() {
      return this.productCode;
   }

   public final boolean component2() {
      return this.multiPurposePortConfigurableByIbd;
   }

   @NotNull
   public final Bes3MultiPurposePortConfiguration copy(@Nullable String productCode, boolean multiPurposePortConfigurableByIbd) {
      return new Bes3MultiPurposePortConfiguration(productCode, multiPurposePortConfigurableByIbd);
   }

   public static Bes3MultiPurposePortConfiguration copy$default(Bes3MultiPurposePortConfiguration this$0, String productCode, boolean multiPurposePortConfigurableByIbd, int mask, Object marker) {
      if ((mask & 1) != 0) {
         productCode = this$0.productCode;
      }

      if ((mask & 2) != 0) {
         multiPurposePortConfigurableByIbd = this$0.multiPurposePortConfigurableByIbd;
      }

      return this$0.copy(productCode, multiPurposePortConfigurableByIbd);
   }

   @NotNull
   @Override
   public String toString() {
      return "Bes3MultiPurposePortConfiguration(productCode="
         + this.productCode
         + ", multiPurposePortConfigurableByIbd="
         + this.multiPurposePortConfigurableByIbd
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.productCode == null ? 0 : this.productCode.hashCode();
      int resultTimes31 = result * 31;
      byte multiPurposePortConfigurableByIbdFlag = (byte)(this.multiPurposePortConfigurableByIbd ? 1 : 0);

      return resultTimes31 + multiPurposePortConfigurableByIbdFlag;
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Bes3MultiPurposePortConfiguration otherBes3MultiPurposePortConfiguration)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.productCode, otherBes3MultiPurposePortConfiguration.productCode)
            ? false
            : this.multiPurposePortConfigurableByIbd == otherBes3MultiPurposePortConfiguration.multiPurposePortConfigurableByIbd;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b\u00a8\u0006\t",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/Bes3MultiPurposePortConfiguration$Companion;",
            "",
            "()V",
            "ofMessageBus",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/Bes3MultiPurposePortConfiguration;",
            "productCode",
            "",
            "it",
            "Lcom/bosch/ebike/bes3/messagebus/OemMultiPurposePortConfiguration;",
            "bdp-feature"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final Bes3MultiPurposePortConfiguration ofMessageBus(@Nullable String productCode, @NotNull OemMultiPurposePortConfiguration it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return new Bes3MultiPurposePortConfiguration(productCode, it.getMultiPurposePortConfigurableByIbd());
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
