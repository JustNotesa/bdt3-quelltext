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
   d1 = "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0001\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\u000e\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0003H\u00d6\u0001R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0015",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/OemUserProfileOemDto;",
         "",
         "name",
         "",
         "brands",
         "",
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/OemUserProfileBrandDto;",
         "(Ljava/lang/String;Ljava/util/List;)V",
         "getBrands",
         "()Ljava/util/List;",
         "getName",
         "()Ljava/lang/String;",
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
public final class OemUserProfileOemDto {
   @NotNull
   private final String name;
   @NotNull
   private final List<OemUserProfileBrandDto> brands;

   public OemUserProfileOemDto(@Json(name = "name") @NotNull String name, @Json(name = "brands") @NotNull List<OemUserProfileBrandDto> brands) {
      super();
      Intrinsics.checkNotNullParameter(name, "name");
      Intrinsics.checkNotNullParameter(brands, "brands");
      this.name = name;
      this.brands = brands;
   }

   @NotNull
   public final String getName() {
      return this.name;
   }

   @NotNull
   public final List<OemUserProfileBrandDto> getBrands() {
      return this.brands;
   }

   @NotNull
   public final String component1() {
      return this.name;
   }

   @NotNull
   public final List<OemUserProfileBrandDto> component2() {
      return this.brands;
   }

   @NotNull
   public final OemUserProfileOemDto copy(@Json(name = "name") @NotNull String name, @Json(name = "brands") @NotNull List<OemUserProfileBrandDto> brands) {
      Intrinsics.checkNotNullParameter(name, "name");
      Intrinsics.checkNotNullParameter(brands, "brands");
      return new OemUserProfileOemDto(name, brands);
   }

   public static OemUserProfileOemDto copy$default(OemUserProfileOemDto self, String name, List brands, int mask, Object marker) {
      if ((mask & 1) != 0) {
         name = self.name;
      }

      if ((mask & 2) != 0) {
         brands = self.brands;
      }

      return self.copy(name, brands);
   }

   @NotNull
   @Override
   public String toString() {
      return "OemUserProfileOemDto(name=" + this.name + ", brands=" + this.brands + ")";
   }

   @Override
   public int hashCode() {
      int result = this.name.hashCode();
      return result * 31 + this.brands.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof OemUserProfileOemDto otherOemUserProfileOemDto)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.name, otherOemUserProfileOemDto.name) ? false : Intrinsics.areEqual(this.brands, otherOemUserProfileOemDto.brands);
      }
   }
}
