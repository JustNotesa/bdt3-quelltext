package com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage;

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
   d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0006J\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\nJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J&\u0010\u000e\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001\u00a2\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0013\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0016",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/DeactivatedRecords;",
         "",
         "number",
         "",
         "nextDeletionTimestamp",
         "Ljava/time/OffsetDateTime;",
         "(Ljava/lang/Integer;Ljava/time/OffsetDateTime;)V",
         "getNextDeletionTimestamp",
         "()Ljava/time/OffsetDateTime;",
         "getNumber",
         "()Ljava/lang/Integer;",
         "Ljava/lang/Integer;",
         "component1",
         "component2",
         "copy",
         "(Ljava/lang/Integer;Ljava/time/OffsetDateTime;)Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/DeactivatedRecords;",
         "equals",
         "",
         "other",
         "hashCode",
         "toString",
         "",
         "bdp-obc-digital-service-book-client"
   }
)
public final class DeactivatedRecords {
   @Nullable
   private final Integer number;
   @Nullable
   private final OffsetDateTime nextDeletionTimestamp;

   public DeactivatedRecords(
      @Json(name = "number") @Nullable Integer number, @Json(name = "nextDeletionTimestamp") @Nullable OffsetDateTime nextDeletionTimestamp
   ) {
      this.number = number;
      this.nextDeletionTimestamp = nextDeletionTimestamp;
   }

   public DeactivatedRecords(Integer number, OffsetDateTime nextDeletionTimestamp, int mask, DefaultConstructorMarker marker) {
      this(((mask & 1) != 0 ? null : number), ((mask & 2) != 0 ? null : nextDeletionTimestamp));
   }

   @Nullable
   public final Integer getNumber() {
      return this.number;
   }

   @Nullable
   public final OffsetDateTime getNextDeletionTimestamp() {
      return this.nextDeletionTimestamp;
   }

   @Nullable
   public final Integer component1() {
      return this.number;
   }

   @Nullable
   public final OffsetDateTime component2() {
      return this.nextDeletionTimestamp;
   }

   @NotNull
   public final DeactivatedRecords copy(
      @Json(name = "number") @Nullable Integer number, @Json(name = "nextDeletionTimestamp") @Nullable OffsetDateTime nextDeletionTimestamp
   ) {
      return new DeactivatedRecords(number, nextDeletionTimestamp);
   }

   public static DeactivatedRecords copy$default(DeactivatedRecords instance, Integer number, OffsetDateTime nextDeletionTimestamp, int mask, Object marker) {
      if ((mask & 1) != 0) {
         number = instance.number;
      }

      if ((mask & 2) != 0) {
         nextDeletionTimestamp = instance.nextDeletionTimestamp;
      }

      return instance.copy(number, nextDeletionTimestamp);
   }

   @NotNull
   @Override
   public String toString() {
      return "DeactivatedRecords(number=" + this.number + ", nextDeletionTimestamp=" + this.nextDeletionTimestamp + ")";
   }

   @Override
   public int hashCode() {
      int result = this.number == null ? 0 : this.number.hashCode();
      return result * 31 + (this.nextDeletionTimestamp == null ? 0 : this.nextDeletionTimestamp.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof DeactivatedRecords otherRecords)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.number, otherRecords.number) ? false : Intrinsics.areEqual(this.nextDeletionTimestamp, otherRecords.nextDeletionTimestamp);
      }
   }

   public DeactivatedRecords() {
      this(null, null, 3, null);
   }
}
