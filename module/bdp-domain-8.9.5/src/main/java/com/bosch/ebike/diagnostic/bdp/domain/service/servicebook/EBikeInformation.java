package com.bosch.ebike.diagnostic.bdp.domain.service.servicebook;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J+\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b\u00a8\u0006\u0015",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/EBikeInformation;",
         "",
         "oemBikeId",
         "",
         "brandName",
         "systemId",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V",
         "getBrandName",
         "()Ljava/lang/String;",
         "getOemBikeId",
         "getSystemId",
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
         "bdp-domain"
   }
)
public final class EBikeInformation {
   @Nullable
   private final String oemBikeId;
   @Nullable
   private final String brandName;
   @NotNull
   private final String systemId;

   public EBikeInformation(@Nullable String oemBikeId, @Nullable String brandName, @NotNull String systemId) {
      super();
      Intrinsics.checkNotNullParameter(systemId, "systemId");
      this.oemBikeId = oemBikeId;
      this.brandName = brandName;
      this.systemId = systemId;
   }

   @Nullable
   public final String getOemBikeId() {
      return this.oemBikeId;
   }

   @Nullable
   public final String getBrandName() {
      return this.brandName;
   }

   @NotNull
   public final String getSystemId() {
      return this.systemId;
   }

   @Nullable
   public final String component1() {
      return this.oemBikeId;
   }

   @Nullable
   public final String component2() {
      return this.brandName;
   }

   @NotNull
   public final String component3() {
      return this.systemId;
   }

   @NotNull
   public final EBikeInformation copy(@Nullable String oemBikeId, @Nullable String brandName, @NotNull String systemId) {
      Intrinsics.checkNotNullParameter(systemId, "systemId");
      return new EBikeInformation(oemBikeId, brandName, systemId);
   }

   public static EBikeInformation copy$default(EBikeInformation this$0, String oemBikeId, String brandName, String systemId, int mask, Object marker) {
      if ((mask & 1) != 0) {
         oemBikeId = this$0.oemBikeId;
      }

      if ((mask & 2) != 0) {
         brandName = this$0.brandName;
      }

      if ((mask & 4) != 0) {
         systemId = this$0.systemId;
      }

      return this$0.copy(oemBikeId, brandName, systemId);
   }

   @NotNull
   @Override
   public String toString() {
      return "EBikeInformation(oemBikeId=" + this.oemBikeId + ", brandName=" + this.brandName + ", systemId=" + this.systemId + ")";
   }

   @Override
   public int hashCode() {
      int result = this.oemBikeId == null ? 0 : this.oemBikeId.hashCode();
      result = result * 31 + (this.brandName == null ? 0 : this.brandName.hashCode());
      return result * 31 + this.systemId.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof EBikeInformation otherEBikeInformation)) {
         return false;
      } else if (!Intrinsics.areEqual(this.oemBikeId, otherEBikeInformation.oemBikeId)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.brandName, otherEBikeInformation.brandName) ? false : Intrinsics.areEqual(this.systemId, otherEBikeInformation.systemId);
      }
   }
}
