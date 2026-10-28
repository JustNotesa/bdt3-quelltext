package com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.modelPackage;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0012",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/bikeconfiguration/modelPackage/UpdateBikeIdResponseContainersConfigurationContainers;",
         "",
         "bdu",
         "",
         "brc",
         "(Ljava/lang/String;Ljava/lang/String;)V",
         "getBdu",
         "()Ljava/lang/String;",
         "getBrc",
         "component1",
         "component2",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "bdp-obc-bike-configuration-client"
   }
)
public final class UpdateBikeIdResponseContainersConfigurationContainers {
   @Nullable
   private final String bdu;
   @Nullable
   private final String brc;

   public UpdateBikeIdResponseContainersConfigurationContainers(@Json(name = "bdu") @Nullable String bdu, @Json(name = "brc") @Nullable String brc) {
      this.bdu = bdu;
      this.brc = brc;
   }

   public UpdateBikeIdResponseContainersConfigurationContainers(String var1, String var2, int var3, DefaultConstructorMarker var4) {
      if ((var3 & 1) != 0) {
         var1 = null;
      }

      if ((var3 & 2) != 0) {
         var2 = null;
      }

      this(var1, var2);
   }

   @Nullable
   public final String getBdu() {
      return this.bdu;
   }

   @Nullable
   public final String getBrc() {
      return this.brc;
   }

   @Nullable
   public final String component1() {
      return this.bdu;
   }

   @Nullable
   public final String component2() {
      return this.brc;
   }

   @NotNull
   public final UpdateBikeIdResponseContainersConfigurationContainers copy(@Json(name = "bdu") @Nullable String bdu, @Json(name = "brc") @Nullable String brc) {
      return new UpdateBikeIdResponseContainersConfigurationContainers(bdu, brc);
   }

   public static UpdateBikeIdResponseContainersConfigurationContainers copy$default(
      UpdateBikeIdResponseContainersConfigurationContainers var0, String var1, String var2, int var3, Object var4
   ) {
      if ((var3 & 1) != 0) {
         var1 = var0.bdu;
      }

      if ((var3 & 2) != 0) {
         var2 = var0.brc;
      }

      return var0.copy(var1, var2);
   }

   @NotNull
   @Override
   public String toString() {
      return "UpdateBikeIdResponseContainersConfigurationContainers(bdu=" + this.bdu + ", brc=" + this.brc + ")";
   }

   @Override
   public int hashCode() {
      int result = this.bdu == null ? 0 : this.bdu.hashCode();
      return result * 31 + (this.brc == null ? 0 : this.brc.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof UpdateBikeIdResponseContainersConfigurationContainers var2)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.bdu, var2.bdu) ? false : Intrinsics.areEqual(this.brc, var2.brc);
      }
   }

   public UpdateBikeIdResponseContainersConfigurationContainers() {
      this(null, null, 3, null);
   }
}
