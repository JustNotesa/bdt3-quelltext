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
   d1 = "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0001\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\u000e\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0015",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/OemUserProfileAffiliatedGroupDto;",
         "",
         "name",
         "",
         "oems",
         "",
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/OemUserProfileOemDto;",
         "(Ljava/lang/String;Ljava/util/List;)V",
         "getName",
         "()Ljava/lang/String;",
         "getOems",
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
         "bdp-obc-partner-client"
   }
)
public final class OemUserProfileAffiliatedGroupDto {
   @NotNull
   private final String name;
   @NotNull
   private final List<OemUserProfileOemDto> oems;

   public OemUserProfileAffiliatedGroupDto(@Json(name = "name") @NotNull String name, @Json(name = "oems") @NotNull List<OemUserProfileOemDto> oems) {
      super();
      Intrinsics.checkNotNullParameter(name, "name");
      Intrinsics.checkNotNullParameter(oems, "oems");
      this.name = name;
      this.oems = oems;
   }

   @NotNull
   public final String getName() {
      return this.name;
   }

   @NotNull
   public final List<OemUserProfileOemDto> getOems() {
      return this.oems;
   }

   @NotNull
   public final String component1() {
      return this.name;
   }

   @NotNull
   public final List<OemUserProfileOemDto> component2() {
      return this.oems;
   }

   @NotNull
   public final OemUserProfileAffiliatedGroupDto copy(@Json(name = "name") @NotNull String name, @Json(name = "oems") @NotNull List<OemUserProfileOemDto> oems) {
      Intrinsics.checkNotNullParameter(name, "name");
      Intrinsics.checkNotNullParameter(oems, "oems");
      return new OemUserProfileAffiliatedGroupDto(name, oems);
   }

   public static OemUserProfileAffiliatedGroupDto copy$default(OemUserProfileAffiliatedGroupDto self, String name, List oems, int mask, Object marker) {
      if ((mask & 1) != 0) {
         name = self.name;
      }

      if ((mask & 2) != 0) {
         oems = self.oems;
      }

      return self.copy(name, oems);
   }

   @NotNull
   @Override
   public String toString() {
      return "OemUserProfileAffiliatedGroupDto(name=" + this.name + ", oems=" + this.oems + ")";
   }

   @Override
   public int hashCode() {
      int result = this.name.hashCode();
      return result * 31 + this.oems.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof OemUserProfileAffiliatedGroupDto otherOemUserProfileAffiliatedGroupDto)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.name, otherOemUserProfileAffiliatedGroupDto.name) ? false : Intrinsics.areEqual(this.oems, otherOemUserProfileAffiliatedGroupDto.oems);
      }
   }
}
