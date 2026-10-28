package com.bosch.ebike.diagnostic.base.domain.obc.service.obc.servicecase;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\u0002\u0010\tJ\u0015\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u00c6\u0003J\u0015\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u00c6\u0003J\u0017\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003H\u00c6\u0003J\u0015\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u00c6\u0003Jc\u0010\u0013\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00032\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u00c6\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005H\u00d6\u0003J\t\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001J\t\u0010\u0019\u001a\u00020\u0004H\u00d6\u0001R\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001f\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000b\u00a8\u0006\u001a",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/servicecase/BikeServiceCaseData;",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/servicecase/ServiceCaseData;",
         "metaData",
         "",
         "",
         "",
         "bdpData",
         "bikeData",
         "componentTestData",
         "(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V",
         "getBdpData",
         "()Ljava/util/Map;",
         "getBikeData",
         "getComponentTestData",
         "getMetaData",
         "component1",
         "component2",
         "component3",
         "component4",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "eds-domain-obc"
   }
)
public final class BikeServiceCaseData implements ServiceCaseData {
   @NotNull
   private final Map<String, Object> metaData;
   @NotNull
   private final Map<String, Object> bdpData;
   @NotNull
   private final Map<String, Object> bikeData;
   @NotNull
   private final Map<String, Object> componentTestData;

   public BikeServiceCaseData(
      @NotNull Map<String, ? extends Object> metaData,
      @NotNull Map<String, ? extends Object> bdpData,
      @NotNull Map<String, ? extends Object> bikeData,
      @NotNull Map<String, ? extends Object> componentTestData
   ) {
      super();
      Intrinsics.checkNotNullParameter(metaData, "metaData");
      Intrinsics.checkNotNullParameter(bdpData, "bdpData");
      Intrinsics.checkNotNullParameter(bikeData, "bikeData");
      Intrinsics.checkNotNullParameter(componentTestData, "componentTestData");
      this.metaData = (Map)metaData;
      this.bdpData = (Map)bdpData;
      this.bikeData = (Map)bikeData;
      this.componentTestData = (Map)componentTestData;
   }

   @NotNull
   public final Map<String, Object> getMetaData() {
      return this.metaData;
   }

   @NotNull
   public final Map<String, Object> getBdpData() {
      return this.bdpData;
   }

   @NotNull
   public final Map<String, Object> getBikeData() {
      return this.bikeData;
   }

   @NotNull
   public final Map<String, Object> getComponentTestData() {
      return this.componentTestData;
   }

   @NotNull
   public final Map<String, Object> component1() {
      return this.metaData;
   }

   @NotNull
   public final Map<String, Object> component2() {
      return this.bdpData;
   }

   @NotNull
   public final Map<String, Object> component3() {
      return this.bikeData;
   }

   @NotNull
   public final Map<String, Object> component4() {
      return this.componentTestData;
   }

   @NotNull
   public final BikeServiceCaseData copy(
      @NotNull Map<String, ? extends Object> metaData,
      @NotNull Map<String, ? extends Object> bdpData,
      @NotNull Map<String, ? extends Object> bikeData,
      @NotNull Map<String, ? extends Object> componentTestData
   ) {
      Intrinsics.checkNotNullParameter(metaData, "metaData");
      Intrinsics.checkNotNullParameter(bdpData, "bdpData");
      Intrinsics.checkNotNullParameter(bikeData, "bikeData");
      Intrinsics.checkNotNullParameter(componentTestData, "componentTestData");
      return new BikeServiceCaseData(metaData, bdpData, bikeData, componentTestData);
   }

   public static BikeServiceCaseData copy$default(BikeServiceCaseData var0, Map var1, Map var2, Map var3, Map var4, int var5, Object var6) {
      if ((var5 & 1) != 0) {
         var1 = var0.metaData;
      }

      if ((var5 & 2) != 0) {
         var2 = var0.bdpData;
      }

      if ((var5 & 4) != 0) {
         var3 = var0.bikeData;
      }

      if ((var5 & 8) != 0) {
         var4 = var0.componentTestData;
      }

      return var0.copy(var1, var2, var3, var4);
   }

   @NotNull
   @Override
   public String toString() {
      return "BikeServiceCaseData(metaData="
         + this.metaData
         + ", bdpData="
         + this.bdpData
         + ", bikeData="
         + this.bikeData
         + ", componentTestData="
         + this.componentTestData
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.metaData.hashCode();
      result = result * 31 + this.bdpData.hashCode();
      result = result * 31 + this.bikeData.hashCode();
      return result * 31 + this.componentTestData.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof BikeServiceCaseData var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.metaData, var2.metaData)) {
         return false;
      } else if (!Intrinsics.areEqual(this.bdpData, var2.bdpData)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.bikeData, var2.bikeData) ? false : Intrinsics.areEqual(this.componentTestData, var2.componentTestData);
      }
   }
}
