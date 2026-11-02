package com.bosch.ebike.diagnostic.bdp.domain.service.servicebook;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0002\u0010\u0007J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J%\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0016",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookEntries;",
         "",
         "savedRecords",
         "",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookEntry;",
         "deactivatedServiceBookEntries",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/DeactivatedServiceBookEntries;",
         "(Ljava/util/List;Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/DeactivatedServiceBookEntries;)V",
         "getDeactivatedServiceBookEntries",
         "()Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/DeactivatedServiceBookEntries;",
         "getSavedRecords",
         "()Ljava/util/List;",
         "component1",
         "component2",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "",
         "bdp-domain"
   }
)
public final class ServiceBookEntries {
   @NotNull
   private final List<ServiceBookEntry> savedRecords;
   @Nullable
   private final DeactivatedServiceBookEntries deactivatedServiceBookEntries;

   public ServiceBookEntries(@NotNull List<ServiceBookEntry> savedRecords, @Nullable DeactivatedServiceBookEntries deactivatedServiceBookEntries) {
      super();
      Intrinsics.checkNotNullParameter(savedRecords, "savedRecords");
      this.savedRecords = savedRecords;
      this.deactivatedServiceBookEntries = deactivatedServiceBookEntries;
   }

   @NotNull
   public final List<ServiceBookEntry> getSavedRecords() {
      return this.savedRecords;
   }

   @Nullable
   public final DeactivatedServiceBookEntries getDeactivatedServiceBookEntries() {
      return this.deactivatedServiceBookEntries;
   }

   @NotNull
   public final List<ServiceBookEntry> component1() {
      return this.savedRecords;
   }

   @Nullable
   public final DeactivatedServiceBookEntries component2() {
      return this.deactivatedServiceBookEntries;
   }

   @NotNull
   public final ServiceBookEntries copy(@NotNull List<ServiceBookEntry> savedRecords, @Nullable DeactivatedServiceBookEntries deactivatedServiceBookEntries) {
      Intrinsics.checkNotNullParameter(savedRecords, "savedRecords");
      return new ServiceBookEntries(savedRecords, deactivatedServiceBookEntries);
   }

   public static ServiceBookEntries copy$default(ServiceBookEntries this$0, List savedRecords, DeactivatedServiceBookEntries deactivatedServiceBookEntries, int mask, Object marker) {
      if ((mask & 1) != 0) {
         savedRecords = this$0.savedRecords;
      }

      if ((mask & 2) != 0) {
         deactivatedServiceBookEntries = this$0.deactivatedServiceBookEntries;
      }

      return this$0.copy(savedRecords, deactivatedServiceBookEntries);
   }

   @NotNull
   @Override
   public String toString() {
      return "ServiceBookEntries(savedRecords=" + this.savedRecords + ", deactivatedServiceBookEntries=" + this.deactivatedServiceBookEntries + ")";
   }

   @Override
   public int hashCode() {
      int result = this.savedRecords.hashCode();
      return result * 31 + (this.deactivatedServiceBookEntries == null ? 0 : this.deactivatedServiceBookEntries.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ServiceBookEntries otherServiceBookEntries)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.savedRecords, otherServiceBookEntries.savedRecords)
            ? false
            : Intrinsics.areEqual(this.deactivatedServiceBookEntries, otherServiceBookEntries.deactivatedServiceBookEntries);
      }
   }
}
