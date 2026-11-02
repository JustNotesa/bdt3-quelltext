package com.bosch.ebike.diagnostic.service.bes3.bike.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0006H\u00c6\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0006H\u00d6\u0001J\t\u0010\u0015\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t\u00a8\u0006\u0016",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/BduApplicationWithName;",
         "",
         "name",
         "",
         "configId",
         "configVersion",
         "",
         "(Ljava/lang/String;Ljava/lang/String;I)V",
         "getConfigId",
         "()Ljava/lang/String;",
         "getConfigVersion",
         "()I",
         "getName",
         "component1",
         "component2",
         "component3",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "toString",
         "eds-domain-bes3"
   }
)
public final class BduApplicationWithName {
   @NotNull
   private final String name;
   @NotNull
   private final String configId;
   private final int configVersion;

   public BduApplicationWithName(@NotNull String name, @NotNull String configId, int configVersion) {
      super();
      Intrinsics.checkNotNullParameter(name, "name");
      Intrinsics.checkNotNullParameter(configId, "configId");
      this.name = name;
      this.configId = configId;
      this.configVersion = configVersion;
   }

   @NotNull
   public final String getName() {
      return this.name;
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
      return this.name;
   }

   @NotNull
   public final String component2() {
      return this.configId;
   }

   public final int component3() {
      return this.configVersion;
   }

   @NotNull
   public final BduApplicationWithName copy(@NotNull String name, @NotNull String configId, int configVersion) {
      Intrinsics.checkNotNullParameter(name, "name");
      Intrinsics.checkNotNullParameter(configId, "configId");
      return new BduApplicationWithName(name, configId, configVersion);
   }

   public static BduApplicationWithName copy$default(BduApplicationWithName this$0, String name, String configId, int configVersion, int mask, Object marker) {
      if ((mask & 1) != 0) {
         name = this$0.name;
      }

      if ((mask & 2) != 0) {
         configId = this$0.configId;
      }

      if ((mask & 4) != 0) {
         configVersion = this$0.configVersion;
      }

      return this$0.copy(name, configId, configVersion);
   }

   @NotNull
   @Override
   public String toString() {
      return "BduApplicationWithName(name=" + this.name + ", configId=" + this.configId + ", configVersion=" + this.configVersion + ")";
   }

   @Override
   public int hashCode() {
      int result = this.name.hashCode();
      result = result * 31 + this.configId.hashCode();
      return result * 31 + Integer.hashCode(this.configVersion);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof BduApplicationWithName otherBduApplicationWithName)) {
         return false;
      } else if (!Intrinsics.areEqual(this.name, otherBduApplicationWithName.name)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.configId, otherBduApplicationWithName.configId) ? false : this.configVersion == otherBduApplicationWithName.configVersion;
      }
   }
}
