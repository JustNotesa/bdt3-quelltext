package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0005H\u00d6\u0001J\t\u0010\u0012\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0013",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/data/BduApplication;",
         "",
         "configId",
         "",
         "configVersion",
         "",
         "(Ljava/lang/String;I)V",
         "getConfigId",
         "()Ljava/lang/String;",
         "getConfigVersion",
         "()I",
         "component1",
         "component2",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "toString",
         "domain-framework"
   }
)
public final class BduApplication {
   @NotNull
   private final String configId;
   private final int configVersion;

   public BduApplication(@NotNull String configId, int configVersion) {
      super();
      Intrinsics.checkNotNullParameter(configId, "configId");
      this.configId = configId;
      this.configVersion = configVersion;
   }

   @NotNull
   public final String getConfigId() {
      return this.configId;
   }

   public final int getConfigVersion() {
      return this.configVersion;
   }

   @NotNull
   public final String component1() {
      return this.configId;
   }

   public final int component2() {
      return this.configVersion;
   }

   @NotNull
   public final BduApplication copy(@NotNull String configId, int configVersion) {
      Intrinsics.checkNotNullParameter(configId, "configId");
      return new BduApplication(configId, configVersion);
   }

   public static BduApplication copy$default(BduApplication this$0, String configId, int configVersion, int mask, Object marker) {
      if ((mask & 1) != 0) {
         configId = this$0.configId;
      }

      if ((mask & 2) != 0) {
         configVersion = this$0.configVersion;
      }

      return this$0.copy(configId, configVersion);
   }

   @NotNull
   @Override
   public String toString() {
      return "BduApplication(configId=" + this.configId + ", configVersion=" + this.configVersion + ")";
   }

   @Override
   public int hashCode() {
      int result = this.configId.hashCode();
      return result * 31 + Integer.hashCode(this.configVersion);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof BduApplication otherBduApplication)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.configId, otherBduApplication.configId) ? false : this.configVersion == otherBduApplication.configVersion;
      }
   }
}
