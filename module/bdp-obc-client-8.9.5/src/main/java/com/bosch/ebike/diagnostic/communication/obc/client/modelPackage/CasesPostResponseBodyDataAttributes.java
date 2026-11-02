package com.bosch.ebike.diagnostic.communication.obc.client.modelPackage;

import com.squareup.moshi.Json;
import java.time.OffsetDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\f\u001a\u00020\rH\u00d6\u0001J\t\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/CasesPostResponseBodyDataAttributes;",
         "",
         "createdAt",
         "Ljava/time/OffsetDateTime;",
         "(Ljava/time/OffsetDateTime;)V",
         "getCreatedAt",
         "()Ljava/time/OffsetDateTime;",
         "component1",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "",
         "bdp-obc-client"
   }
)
public final class CasesPostResponseBodyDataAttributes {
   @Nullable
   private final OffsetDateTime createdAt;

   public CasesPostResponseBodyDataAttributes(@Json(name = "createdAt") @Nullable OffsetDateTime createdAt) {
      this.createdAt = createdAt;
   }

   public CasesPostResponseBodyDataAttributes(OffsetDateTime createdAt, int mask, DefaultConstructorMarker marker) {
      this(
         (OffsetDateTime)((mask & 1) != 0 ? null : createdAt)
      );
   }

   @Nullable
   public final OffsetDateTime getCreatedAt() {
      return this.createdAt;
   }

   @Nullable
   public final OffsetDateTime component1() {
      return this.createdAt;
   }

   @NotNull
   public final CasesPostResponseBodyDataAttributes copy(@Json(name = "createdAt") @Nullable OffsetDateTime createdAt) {
      return new CasesPostResponseBodyDataAttributes(createdAt);
   }

   public static CasesPostResponseBodyDataAttributes copy$default(CasesPostResponseBodyDataAttributes self, OffsetDateTime createdAt, int mask, Object marker) {
      if ((mask & 1) != 0) {
         createdAt = self.createdAt;
      }

      return self.copy(createdAt);
   }

   @NotNull
   @Override
   public String toString() {
      return "CasesPostResponseBodyDataAttributes(createdAt=" + this.createdAt + ")";
   }

   @Override
   public int hashCode() {
      return this.createdAt == null ? 0 : this.createdAt.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else {
         return !(other instanceof CasesPostResponseBodyDataAttributes otherCasesPostResponseBodyDataAttributes) ? false : Intrinsics.areEqual(this.createdAt, otherCasesPostResponseBodyDataAttributes.createdAt);
      }
   }

   public CasesPostResponseBodyDataAttributes() {
      this(null, 1, null);
   }
}
