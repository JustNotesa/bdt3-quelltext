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
   d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003\u00a2\u0006\u0002\u0010\bJ\u0015\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u00c6\u0003J\u0015\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u00c6\u0003J\u0017\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003H\u00c6\u0003JM\u0010\u0010\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0004H\u00d6\u0001R\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001f\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\n\u00a8\u0006\u0017",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/servicecase/BctServiceCaseData;",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/servicecase/ServiceCaseData;",
         "metaData",
         "",
         "",
         "",
         "bdpData",
         "capacityTesterData",
         "(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V",
         "getBdpData",
         "()Ljava/util/Map;",
         "getCapacityTesterData",
         "getMetaData",
         "component1",
         "component2",
         "component3",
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
public final class BctServiceCaseData implements ServiceCaseData {
   @NotNull
   private final Map<String, Object> metaData;
   @NotNull
   private final Map<String, Object> bdpData;
   @NotNull
   private final Map<String, Object> capacityTesterData;

   public BctServiceCaseData(
      @NotNull Map<String, ? extends Object> metaData,
      @NotNull Map<String, ? extends Object> bdpData,
      @NotNull Map<String, ? extends Object> capacityTesterData
   ) {
      super();
      Intrinsics.checkNotNullParameter(metaData, "metaData");
      Intrinsics.checkNotNullParameter(bdpData, "bdpData");
      Intrinsics.checkNotNullParameter(capacityTesterData, "capacityTesterData");
      this.metaData = (Map)metaData;
      this.bdpData = (Map)bdpData;
      this.capacityTesterData = (Map)capacityTesterData;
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
   public final Map<String, Object> getCapacityTesterData() {
      return this.capacityTesterData;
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
      return this.capacityTesterData;
   }

   @NotNull
   public final BctServiceCaseData copy(
      @NotNull Map<String, ? extends Object> metaData,
      @NotNull Map<String, ? extends Object> bdpData,
      @NotNull Map<String, ? extends Object> capacityTesterData
   ) {
      Intrinsics.checkNotNullParameter(metaData, "metaData");
      Intrinsics.checkNotNullParameter(bdpData, "bdpData");
      Intrinsics.checkNotNullParameter(capacityTesterData, "capacityTesterData");
      return new BctServiceCaseData(metaData, bdpData, capacityTesterData);
   }

   public static BctServiceCaseData copy$default(BctServiceCaseData var0, Map var1, Map var2, Map var3, int var4, Object var5) {
      if ((var4 & 1) != 0) {
         var1 = var0.metaData;
      }

      if ((var4 & 2) != 0) {
         var2 = var0.bdpData;
      }

      if ((var4 & 4) != 0) {
         var3 = var0.capacityTesterData;
      }

      return var0.copy(var1, var2, var3);
   }

   @NotNull
   @Override
   public String toString() {
      return "BctServiceCaseData(metaData=" + this.metaData + ", bdpData=" + this.bdpData + ", capacityTesterData=" + this.capacityTesterData + ")";
   }

   @Override
   public int hashCode() {
      int result = this.metaData.hashCode();
      result = result * 31 + this.bdpData.hashCode();
      return result * 31 + this.capacityTesterData.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof BctServiceCaseData var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.metaData, var2.metaData)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.bdpData, var2.bdpData) ? false : Intrinsics.areEqual(this.capacityTesterData, var2.capacityTesterData);
      }
   }
}
