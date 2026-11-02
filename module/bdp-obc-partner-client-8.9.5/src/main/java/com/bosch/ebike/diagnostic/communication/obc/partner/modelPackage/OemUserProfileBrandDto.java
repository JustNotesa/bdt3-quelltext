package com.bosch.ebike.diagnostic.communication.obc.partner.modelPackage;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0012",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/OemUserProfileBrandDto;",
         "",
         "name",
         "",
         "id",
         "(Ljava/lang/String;Ljava/lang/String;)V",
         "getId",
         "()Ljava/lang/String;",
         "getName",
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
public final class OemUserProfileBrandDto {
   @NotNull
   private final String name;
   @NotNull
   private final String id;

   public OemUserProfileBrandDto(@Json(name = "name") @NotNull String name, @Json(name = "id") @NotNull String id) {
      super();
      Intrinsics.checkNotNullParameter(name, "name");
      Intrinsics.checkNotNullParameter(id, "id");
      this.name = name;
      this.id = id;
   }

   @NotNull
   public final String getName() {
      return this.name;
   }

   @NotNull
   public final String getId() {
      return this.id;
   }

   @NotNull
   public final String component1() {
      return this.name;
   }

   @NotNull
   public final String component2() {
      return this.id;
   }

   @NotNull
   public final OemUserProfileBrandDto copy(@Json(name = "name") @NotNull String name, @Json(name = "id") @NotNull String id) {
      Intrinsics.checkNotNullParameter(name, "name");
      Intrinsics.checkNotNullParameter(id, "id");
      return new OemUserProfileBrandDto(name, id);
   }

   public static OemUserProfileBrandDto copy$default(OemUserProfileBrandDto self, String name, String id, int mask, Object marker) {
      if ((mask & 1) != 0) {
         name = self.name;
      }

      if ((mask & 2) != 0) {
         id = self.id;
      }

      return self.copy(name, id);
   }

   @NotNull
   @Override
   public String toString() {
      return "OemUserProfileBrandDto(name=" + this.name + ", id=" + this.id + ")";
   }

   @Override
   public int hashCode() {
      int result = this.name.hashCode();
      return result * 31 + this.id.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof OemUserProfileBrandDto otherOemUserProfileBrandDto)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.name, otherOemUserProfileBrandDto.name) ? false : Intrinsics.areEqual(this.id, otherOemUserProfileBrandDto.id);
      }
   }
}
