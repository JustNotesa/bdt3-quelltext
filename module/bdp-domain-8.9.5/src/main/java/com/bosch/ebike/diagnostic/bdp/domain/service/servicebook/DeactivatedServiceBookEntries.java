package com.bosch.ebike.diagnostic.bdp.domain.service.servicebook;

import java.time.OffsetDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0006J\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\nJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J&\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001\u00a2\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0013\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0016",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/DeactivatedServiceBookEntries;",
         "",
         "number",
         "",
         "nextDeletionTime",
         "Ljava/time/OffsetDateTime;",
         "(Ljava/lang/Integer;Ljava/time/OffsetDateTime;)V",
         "getNextDeletionTime",
         "()Ljava/time/OffsetDateTime;",
         "getNumber",
         "()Ljava/lang/Integer;",
         "Ljava/lang/Integer;",
         "component1",
         "component2",
         "copy",
         "(Ljava/lang/Integer;Ljava/time/OffsetDateTime;)Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/DeactivatedServiceBookEntries;",
         "equals",
         "",
         "other",
         "hashCode",
         "toString",
         "",
         "bdp-domain"
   }
)
public final class DeactivatedServiceBookEntries {
   @Nullable
   private final Integer number;
   @Nullable
   private final OffsetDateTime nextDeletionTime;

   public DeactivatedServiceBookEntries(@Nullable Integer number, @Nullable OffsetDateTime nextDeletionTime) {
      this.number = number;
      this.nextDeletionTime = nextDeletionTime;
   }

   @Nullable
   public final Integer getNumber() {
      return this.number;
   }

   @Nullable
   public final OffsetDateTime getNextDeletionTime() {
      return this.nextDeletionTime;
   }

   @Nullable
   public final Integer component1() {
      return this.number;
   }

   @Nullable
   public final OffsetDateTime component2() {
      return this.nextDeletionTime;
   }

   @NotNull
   public final DeactivatedServiceBookEntries copy(@Nullable Integer number, @Nullable OffsetDateTime nextDeletionTime) {
      return new DeactivatedServiceBookEntries(number, nextDeletionTime);
   }

   public static DeactivatedServiceBookEntries copy$default(DeactivatedServiceBookEntries var0, Integer var1, OffsetDateTime var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = var0.number;
      }

      if ((var3 & 2) != 0) {
         var2 = var0.nextDeletionTime;
      }

      return var0.copy(var1, var2);
   }

   @NotNull
   @Override
   public String toString() {
      return "DeactivatedServiceBookEntries(number=" + this.number + ", nextDeletionTime=" + this.nextDeletionTime + ")";
   }

   @Override
   public int hashCode() {
      int result = this.number == null ? 0 : this.number.hashCode();
      return result * 31 + (this.nextDeletionTime == null ? 0 : this.nextDeletionTime.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof DeactivatedServiceBookEntries var2)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.number, var2.number) ? false : Intrinsics.areEqual(this.nextDeletionTime, var2.nextDeletionTime);
      }
   }
}
