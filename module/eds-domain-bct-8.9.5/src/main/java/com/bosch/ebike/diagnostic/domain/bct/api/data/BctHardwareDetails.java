package com.bosch.ebike.diagnostic.domain.bct.api.data;

import com.bosch.ebike.diagnostic.feature.common.detail.DetailGroup;
import com.google.common.collect.ListMultimap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0003\u00a2\u0006\u0002\u0010\u0006J\u0019\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0003H\u00c6\u0003J#\u0010\n\u001a\u00020\u00002\u0018\b\u0002\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0003H\u00c6\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001J\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001R!\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\u0012",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctHardwareDetails;",
         "",
         "groups",
         "Lcom/google/common/collect/ListMultimap;",
         "Lcom/bosch/ebike/diagnostic/feature/common/detail/DetailGroup;",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctDetail;",
         "(Lcom/google/common/collect/ListMultimap;)V",
         "getGroups",
         "()Lcom/google/common/collect/ListMultimap;",
         "component1",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "",
         "eds-domain-bct"
   }
)
public final class BctHardwareDetails {
   @NotNull
   private final ListMultimap<DetailGroup, BctDetail<?>> groups;

   public BctHardwareDetails(@NotNull ListMultimap<DetailGroup, BctDetail<?>> groups) {
      super();
      Intrinsics.checkNotNullParameter(groups, "groups");
      this.groups = groups;
   }

   @NotNull
   public final ListMultimap<DetailGroup, BctDetail<?>> getGroups() {
      return this.groups;
   }

   @NotNull
   public final ListMultimap<DetailGroup, BctDetail<?>> component1() {
      return this.groups;
   }

   @NotNull
   public final BctHardwareDetails copy(@NotNull ListMultimap<DetailGroup, BctDetail<?>> groups) {
      Intrinsics.checkNotNullParameter(groups, "groups");
      return new BctHardwareDetails(groups);
   }

   public static BctHardwareDetails copy$default(BctHardwareDetails this$0, ListMultimap groups, int mask, Object marker) {
      if ((mask & 1) != 0) {
         groups = this$0.groups;
      }

      return this$0.copy(groups);
   }

   @NotNull
   @Override
   public String toString() {
      return "BctHardwareDetails(groups=" + this.groups + ")";
   }

   @Override
   public int hashCode() {
      return this.groups.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else {
         return !(other instanceof BctHardwareDetails otherBctHardwareDetails) ? false : Intrinsics.areEqual(this.groups, otherBctHardwareDetails.groups);
      }
   }
}
