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
   d1 = "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J+\u0010\u0010\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t\u00a8\u0006\u0017",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/ConfigurationChangeCase;",
         "",
         "description",
         "",
         "createdAt",
         "Ljava/time/OffsetDateTime;",
         "updatedAt",
         "(Ljava/lang/String;Ljava/time/OffsetDateTime;Ljava/time/OffsetDateTime;)V",
         "getCreatedAt",
         "()Ljava/time/OffsetDateTime;",
         "getDescription",
         "()Ljava/lang/String;",
         "getUpdatedAt",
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
         "bdp-obc-client"
   }
)
public final class ConfigurationChangeCase {
   @NotNull
   private final String description;
   @Nullable
   private final OffsetDateTime createdAt;
   @Nullable
   private final OffsetDateTime updatedAt;

   public ConfigurationChangeCase(
      @Json(name = "description") @NotNull String description,
      @Json(name = "createdAt") @Nullable OffsetDateTime createdAt,
      @Json(name = "updatedAt") @Nullable OffsetDateTime updatedAt
   ) {
      super();
      Intrinsics.checkNotNullParameter(description, "description");
      this.description = description;
      this.createdAt = createdAt;
      this.updatedAt = updatedAt;
   }

   public ConfigurationChangeCase(String description, OffsetDateTime createdAt, OffsetDateTime updatedAt, int mask, DefaultConstructorMarker marker) {
      this(
         description,
         (OffsetDateTime)((mask & 2) != 0 ? null : createdAt),
         (OffsetDateTime)((mask & 4) != 0 ? null : updatedAt)
      );
   }

   @NotNull
   public final String getDescription() {
      return this.description;
   }

   @Nullable
   public final OffsetDateTime getCreatedAt() {
      return this.createdAt;
   }

   @Nullable
   public final OffsetDateTime getUpdatedAt() {
      return this.updatedAt;
   }

   @NotNull
   public final String component1() {
      return this.description;
   }

   @Nullable
   public final OffsetDateTime component2() {
      return this.createdAt;
   }

   @Nullable
   public final OffsetDateTime component3() {
      return this.updatedAt;
   }

   @NotNull
   public final ConfigurationChangeCase copy(
      @Json(name = "description") @NotNull String description,
      @Json(name = "createdAt") @Nullable OffsetDateTime createdAt,
      @Json(name = "updatedAt") @Nullable OffsetDateTime updatedAt
   ) {
      Intrinsics.checkNotNullParameter(description, "description");
      return new ConfigurationChangeCase(description, createdAt, updatedAt);
   }

   public static ConfigurationChangeCase copy$default(
      ConfigurationChangeCase self, String description, OffsetDateTime createdAt, OffsetDateTime updatedAt, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         description = self.description;
      }

      if ((mask & 2) != 0) {
         createdAt = self.createdAt;
      }

      if ((mask & 4) != 0) {
         updatedAt = self.updatedAt;
      }

      return self.copy(description, createdAt, updatedAt);
   }

   @NotNull
   @Override
   public String toString() {
      return "ConfigurationChangeCase(description=" + this.description + ", createdAt=" + this.createdAt + ", updatedAt=" + this.updatedAt + ")";
   }

   @Override
   public int hashCode() {
      int result = this.description.hashCode();
      result = result * 31 + (this.createdAt == null ? 0 : this.createdAt.hashCode());
      return result * 31 + (this.updatedAt == null ? 0 : this.updatedAt.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ConfigurationChangeCase otherConfigurationChangeCase)) {
         return false;
      } else if (!Intrinsics.areEqual(this.description, otherConfigurationChangeCase.description)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.createdAt, otherConfigurationChangeCase.createdAt) ? false : Intrinsics.areEqual(this.updatedAt, otherConfigurationChangeCase.updatedAt);
      }
   }
}
