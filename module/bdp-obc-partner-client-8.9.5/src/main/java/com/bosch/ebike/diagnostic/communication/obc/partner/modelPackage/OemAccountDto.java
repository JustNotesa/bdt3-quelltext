package com.bosch.ebike.diagnostic.communication.obc.partner.modelPackage;

import com.squareup.moshi.Json;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\b\u0001\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0003\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\u0011",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/OemAccountDto;",
         "",
         "affiliateGroups",
         "",
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/AffiliatedGroupDto;",
         "(Ljava/util/List;)V",
         "getAffiliateGroups",
         "()Ljava/util/List;",
         "component1",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "",
         "bdp-obc-partner-client"
   }
)
public final class OemAccountDto {
   @NotNull
   private final List<AffiliatedGroupDto> affiliateGroups;

   public OemAccountDto(@Json(name = "affiliateGroups") @NotNull List<AffiliatedGroupDto> affiliateGroups) {
      super();
      Intrinsics.checkNotNullParameter(affiliateGroups, "affiliateGroups");
      this.affiliateGroups = affiliateGroups;
   }

   @NotNull
   public final List<AffiliatedGroupDto> getAffiliateGroups() {
      return this.affiliateGroups;
   }

   @NotNull
   public final List<AffiliatedGroupDto> component1() {
      return this.affiliateGroups;
   }

   @NotNull
   public final OemAccountDto copy(@Json(name = "affiliateGroups") @NotNull List<AffiliatedGroupDto> affiliateGroups) {
      Intrinsics.checkNotNullParameter(affiliateGroups, "affiliateGroups");
      return new OemAccountDto(affiliateGroups);
   }

   public static OemAccountDto copy$default(OemAccountDto self, List affiliateGroups, int mask, Object marker) {
      if ((mask & 1) != 0) {
         affiliateGroups = self.affiliateGroups;
      }

      return self.copy(affiliateGroups);
   }

   @NotNull
   @Override
   public String toString() {
      return "OemAccountDto(affiliateGroups=" + this.affiliateGroups + ")";
   }

   @Override
   public int hashCode() {
      return this.affiliateGroups.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else {
         return !(other instanceof OemAccountDto otherOemAccountDto) ? false : Intrinsics.areEqual(this.affiliateGroups, otherOemAccountDto.affiliateGroups);
      }
   }
}
