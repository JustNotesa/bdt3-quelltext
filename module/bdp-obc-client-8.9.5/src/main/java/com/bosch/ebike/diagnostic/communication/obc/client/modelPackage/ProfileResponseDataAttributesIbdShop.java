package com.bosch.ebike.diagnostic.communication.obc.client.modelPackage;

import com.squareup.moshi.Json;
import java.net.URI;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bq\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\rJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003Ju\u0010\"\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010&\u001a\u00020'H\u00d6\u0001J\t\u0010(\u001a\u00020\u0005H\u00d6\u0001R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000f\u00a8\u0006)",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/ProfileResponseDataAttributesIbdShop;",
         "",
         "logoUrl",
         "Ljava/net/URI;",
         "customerNumber",
         "",
         "companyName",
         "streetName",
         "postalCode",
         "cityName",
         "phoneNumber",
         "email",
         "homepage",
         "(Ljava/net/URI;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/net/URI;)V",
         "getCityName",
         "()Ljava/lang/String;",
         "getCompanyName",
         "getCustomerNumber",
         "getEmail",
         "getHomepage",
         "()Ljava/net/URI;",
         "getLogoUrl",
         "getPhoneNumber",
         "getPostalCode",
         "getStreetName",
         "component1",
         "component2",
         "component3",
         "component4",
         "component5",
         "component6",
         "component7",
         "component8",
         "component9",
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
public final class ProfileResponseDataAttributesIbdShop {
   @Nullable
   private final URI logoUrl;
   @Nullable
   private final String customerNumber;
   @Nullable
   private final String companyName;
   @Nullable
   private final String streetName;
   @Nullable
   private final String postalCode;
   @Nullable
   private final String cityName;
   @Nullable
   private final String phoneNumber;
   @Nullable
   private final String email;
   @Nullable
   private final URI homepage;

   public ProfileResponseDataAttributesIbdShop(
      @Json(name = "logoUrl") @Nullable URI logoUrl,
      @Json(name = "customerNumber") @Nullable String customerNumber,
      @Json(name = "companyName") @Nullable String companyName,
      @Json(name = "streetName") @Nullable String streetName,
      @Json(name = "postalCode") @Nullable String postalCode,
      @Json(name = "cityName") @Nullable String cityName,
      @Json(name = "phoneNumber") @Nullable String phoneNumber,
      @Json(name = "email") @Nullable String email,
      @Json(name = "homepage") @Nullable URI homepage
   ) {
      this.logoUrl = logoUrl;
      this.customerNumber = customerNumber;
      this.companyName = companyName;
      this.streetName = streetName;
      this.postalCode = postalCode;
      this.cityName = cityName;
      this.phoneNumber = phoneNumber;
      this.email = email;
      this.homepage = homepage;
   }

   public ProfileResponseDataAttributesIbdShop(
      URI var1, String var2, String var3, String var4, String var5, String var6, String var7, String var8, URI var9, int var10, DefaultConstructorMarker var11
   ) {
      if ((var10 & 1) != 0) {
         var1 = null;
      }

      if ((var10 & 2) != 0) {
         var2 = null;
      }

      if ((var10 & 4) != 0) {
         var3 = null;
      }

      if ((var10 & 8) != 0) {
         var4 = null;
      }

      if ((var10 & 16) != 0) {
         var5 = null;
      }

      if ((var10 & 32) != 0) {
         var6 = null;
      }

      if ((var10 & 64) != 0) {
         var7 = null;
      }

      if ((var10 & 128) != 0) {
         var8 = null;
      }

      if ((var10 & 256) != 0) {
         var9 = null;
      }

      this(var1, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   @Nullable
   public final URI getLogoUrl() {
      return this.logoUrl;
   }

   @Nullable
   public final String getCustomerNumber() {
      return this.customerNumber;
   }

   @Nullable
   public final String getCompanyName() {
      return this.companyName;
   }

   @Nullable
   public final String getStreetName() {
      return this.streetName;
   }

   @Nullable
   public final String getPostalCode() {
      return this.postalCode;
   }

   @Nullable
   public final String getCityName() {
      return this.cityName;
   }

   @Nullable
   public final String getPhoneNumber() {
      return this.phoneNumber;
   }

   @Nullable
   public final String getEmail() {
      return this.email;
   }

   @Nullable
   public final URI getHomepage() {
      return this.homepage;
   }

   @Nullable
   public final URI component1() {
      return this.logoUrl;
   }

   @Nullable
   public final String component2() {
      return this.customerNumber;
   }

   @Nullable
   public final String component3() {
      return this.companyName;
   }

   @Nullable
   public final String component4() {
      return this.streetName;
   }

   @Nullable
   public final String component5() {
      return this.postalCode;
   }

   @Nullable
   public final String component6() {
      return this.cityName;
   }

   @Nullable
   public final String component7() {
      return this.phoneNumber;
   }

   @Nullable
   public final String component8() {
      return this.email;
   }

   @Nullable
   public final URI component9() {
      return this.homepage;
   }

   @NotNull
   public final ProfileResponseDataAttributesIbdShop copy(
      @Json(name = "logoUrl") @Nullable URI logoUrl,
      @Json(name = "customerNumber") @Nullable String customerNumber,
      @Json(name = "companyName") @Nullable String companyName,
      @Json(name = "streetName") @Nullable String streetName,
      @Json(name = "postalCode") @Nullable String postalCode,
      @Json(name = "cityName") @Nullable String cityName,
      @Json(name = "phoneNumber") @Nullable String phoneNumber,
      @Json(name = "email") @Nullable String email,
      @Json(name = "homepage") @Nullable URI homepage
   ) {
      return new ProfileResponseDataAttributesIbdShop(logoUrl, customerNumber, companyName, streetName, postalCode, cityName, phoneNumber, email, homepage);
   }

   public static ProfileResponseDataAttributesIbdShop copy$default(
      ProfileResponseDataAttributesIbdShop var0,
      URI var1,
      String var2,
      String var3,
      String var4,
      String var5,
      String var6,
      String var7,
      String var8,
      URI var9,
      int var10,
      Object var11
   ) {
      if ((var10 & 1) != 0) {
         var1 = var0.logoUrl;
      }

      if ((var10 & 2) != 0) {
         var2 = var0.customerNumber;
      }

      if ((var10 & 4) != 0) {
         var3 = var0.companyName;
      }

      if ((var10 & 8) != 0) {
         var4 = var0.streetName;
      }

      if ((var10 & 16) != 0) {
         var5 = var0.postalCode;
      }

      if ((var10 & 32) != 0) {
         var6 = var0.cityName;
      }

      if ((var10 & 64) != 0) {
         var7 = var0.phoneNumber;
      }

      if ((var10 & 128) != 0) {
         var8 = var0.email;
      }

      if ((var10 & 256) != 0) {
         var9 = var0.homepage;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   @NotNull
   @Override
   public String toString() {
      return "ProfileResponseDataAttributesIbdShop(logoUrl="
         + this.logoUrl
         + ", customerNumber="
         + this.customerNumber
         + ", companyName="
         + this.companyName
         + ", streetName="
         + this.streetName
         + ", postalCode="
         + this.postalCode
         + ", cityName="
         + this.cityName
         + ", phoneNumber="
         + this.phoneNumber
         + ", email="
         + this.email
         + ", homepage="
         + this.homepage
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.logoUrl == null ? 0 : this.logoUrl.hashCode();
      result = result * 31 + (this.customerNumber == null ? 0 : this.customerNumber.hashCode());
      result = result * 31 + (this.companyName == null ? 0 : this.companyName.hashCode());
      result = result * 31 + (this.streetName == null ? 0 : this.streetName.hashCode());
      result = result * 31 + (this.postalCode == null ? 0 : this.postalCode.hashCode());
      result = result * 31 + (this.cityName == null ? 0 : this.cityName.hashCode());
      result = result * 31 + (this.phoneNumber == null ? 0 : this.phoneNumber.hashCode());
      result = result * 31 + (this.email == null ? 0 : this.email.hashCode());
      return result * 31 + (this.homepage == null ? 0 : this.homepage.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ProfileResponseDataAttributesIbdShop var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.logoUrl, var2.logoUrl)) {
         return false;
      } else if (!Intrinsics.areEqual(this.customerNumber, var2.customerNumber)) {
         return false;
      } else if (!Intrinsics.areEqual(this.companyName, var2.companyName)) {
         return false;
      } else if (!Intrinsics.areEqual(this.streetName, var2.streetName)) {
         return false;
      } else if (!Intrinsics.areEqual(this.postalCode, var2.postalCode)) {
         return false;
      } else if (!Intrinsics.areEqual(this.cityName, var2.cityName)) {
         return false;
      } else if (!Intrinsics.areEqual(this.phoneNumber, var2.phoneNumber)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.email, var2.email) ? false : Intrinsics.areEqual(this.homepage, var2.homepage);
      }
   }

   public ProfileResponseDataAttributesIbdShop() {
      this(null, null, null, null, null, null, null, null, null, 511, null);
   }
}
