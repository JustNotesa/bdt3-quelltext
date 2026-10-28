package com.bosch.ebike.diagnostic.communication.obc.client.modelPackage;

import com.squareup.moshi.Json;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0003\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u00c6\u0003J'\u0010\u000e\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0003H\u00d6\u0001R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0015",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/ProfileResponseDataAttributesOem;",
         "",
         "companyName",
         "",
         "brands",
         "",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/ProfileResponseDataAttributesOemBrands;",
         "(Ljava/lang/String;Ljava/util/List;)V",
         "getBrands",
         "()Ljava/util/List;",
         "getCompanyName",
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
         "bdp-obc-client"
   }
)
public final class ProfileResponseDataAttributesOem {
   @Nullable
   private final String companyName;
   @Nullable
   private final List<ProfileResponseDataAttributesOemBrands> brands;

   public ProfileResponseDataAttributesOem(
      @Json(name = "companyName") @Nullable String companyName, @Json(name = "brands") @Nullable List<ProfileResponseDataAttributesOemBrands> brands
   ) {
      this.companyName = companyName;
      this.brands = brands;
   }

   public ProfileResponseDataAttributesOem(String var1, List var2, int var3, DefaultConstructorMarker var4) {
      if ((var3 & 1) != 0) {
         var1 = null;
      }

      if ((var3 & 2) != 0) {
         var2 = null;
      }

      this(var1, var2);
   }

   @Nullable
   public final String getCompanyName() {
      return this.companyName;
   }

   @Nullable
   public final List<ProfileResponseDataAttributesOemBrands> getBrands() {
      return this.brands;
   }

   @Nullable
   public final String component1() {
      return this.companyName;
   }

   @Nullable
   public final List<ProfileResponseDataAttributesOemBrands> component2() {
      return this.brands;
   }

   @NotNull
   public final ProfileResponseDataAttributesOem copy(
      @Json(name = "companyName") @Nullable String companyName, @Json(name = "brands") @Nullable List<ProfileResponseDataAttributesOemBrands> brands
   ) {
      return new ProfileResponseDataAttributesOem(companyName, brands);
   }

   public static ProfileResponseDataAttributesOem copy$default(ProfileResponseDataAttributesOem var0, String var1, List var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = var0.companyName;
      }

      if ((var3 & 2) != 0) {
         var2 = var0.brands;
      }

      return var0.copy(var1, var2);
   }

   @NotNull
   @Override
   public String toString() {
      return "ProfileResponseDataAttributesOem(companyName=" + this.companyName + ", brands=" + this.brands + ")";
   }

   @Override
   public int hashCode() {
      int result = this.companyName == null ? 0 : this.companyName.hashCode();
      return result * 31 + (this.brands == null ? 0 : this.brands.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ProfileResponseDataAttributesOem var2)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.companyName, var2.companyName) ? false : Intrinsics.areEqual(this.brands, var2.brands);
      }
   }

   public ProfileResponseDataAttributesOem() {
      this(null, null, 3, null);
   }
}
