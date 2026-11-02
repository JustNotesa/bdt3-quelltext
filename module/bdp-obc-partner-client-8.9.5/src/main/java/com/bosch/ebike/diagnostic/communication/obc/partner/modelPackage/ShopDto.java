package com.bosch.ebike.diagnostic.communication.obc.partner.modelPackage;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J]\u0010\u001a\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001e\u001a\u00020\u001fH\u00d6\u0001J\t\u0010 \u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f\u00a8\u0006!",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/ShopDto;",
         "",
         "customerNumber",
         "",
         "name",
         "street",
         "postalCode",
         "city",
         "phoneNumber",
         "homepage",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V",
         "getCity",
         "()Ljava/lang/String;",
         "getCustomerNumber",
         "getHomepage",
         "getName",
         "getPhoneNumber",
         "getPostalCode",
         "getStreet",
         "component1",
         "component2",
         "component3",
         "component4",
         "component5",
         "component6",
         "component7",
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
public final class ShopDto {
   @Nullable
   private final String customerNumber;
   @Nullable
   private final String name;
   @Nullable
   private final String street;
   @Nullable
   private final String postalCode;
   @Nullable
   private final String city;
   @Nullable
   private final String phoneNumber;
   @Nullable
   private final String homepage;

   public ShopDto(
      @Json(name = "customerNumber") @Nullable String customerNumber,
      @Json(name = "name") @Nullable String name,
      @Json(name = "street") @Nullable String street,
      @Json(name = "postalCode") @Nullable String postalCode,
      @Json(name = "city") @Nullable String city,
      @Json(name = "phoneNumber") @Nullable String phoneNumber,
      @Json(name = "homepage") @Nullable String homepage
   ) {
      this.customerNumber = customerNumber;
      this.name = name;
      this.street = street;
      this.postalCode = postalCode;
      this.city = city;
      this.phoneNumber = phoneNumber;
      this.homepage = homepage;
   }

   public ShopDto(String customerNumber, String name, String street, String postalCode, String city, String phoneNumber, String homepage, int mask, DefaultConstructorMarker marker) {
      this(
         (String)((mask & 1) != 0 ? null : customerNumber),
         (String)((mask & 2) != 0 ? null : name),
         (String)((mask & 4) != 0 ? null : street),
         (String)((mask & 8) != 0 ? null : postalCode),
         (String)((mask & 16) != 0 ? null : city),
         (String)((mask & 32) != 0 ? null : phoneNumber),
         (String)((mask & 64) != 0 ? null : homepage)
      );
   }

   @Nullable
   public final String getCustomerNumber() {
      return this.customerNumber;
   }

   @Nullable
   public final String getName() {
      return this.name;
   }

   @Nullable
   public final String getStreet() {
      return this.street;
   }

   @Nullable
   public final String getPostalCode() {
      return this.postalCode;
   }

   @Nullable
   public final String getCity() {
      return this.city;
   }

   @Nullable
   public final String getPhoneNumber() {
      return this.phoneNumber;
   }

   @Nullable
   public final String getHomepage() {
      return this.homepage;
   }

   @Nullable
   public final String component1() {
      return this.customerNumber;
   }

   @Nullable
   public final String component2() {
      return this.name;
   }

   @Nullable
   public final String component3() {
      return this.street;
   }

   @Nullable
   public final String component4() {
      return this.postalCode;
   }

   @Nullable
   public final String component5() {
      return this.city;
   }

   @Nullable
   public final String component6() {
      return this.phoneNumber;
   }

   @Nullable
   public final String component7() {
      return this.homepage;
   }

   @NotNull
   public final ShopDto copy(
      @Json(name = "customerNumber") @Nullable String customerNumber,
      @Json(name = "name") @Nullable String name,
      @Json(name = "street") @Nullable String street,
      @Json(name = "postalCode") @Nullable String postalCode,
      @Json(name = "city") @Nullable String city,
      @Json(name = "phoneNumber") @Nullable String phoneNumber,
      @Json(name = "homepage") @Nullable String homepage
   ) {
      return new ShopDto(customerNumber, name, street, postalCode, city, phoneNumber, homepage);
   }

   public static ShopDto copy$default(
      ShopDto self, String customerNumber, String name, String street, String postalCode, String city, String phoneNumber, String homepage, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         customerNumber = self.customerNumber;
      }

      if ((mask & 2) != 0) {
         name = self.name;
      }

      if ((mask & 4) != 0) {
         street = self.street;
      }

      if ((mask & 8) != 0) {
         postalCode = self.postalCode;
      }

      if ((mask & 16) != 0) {
         city = self.city;
      }

      if ((mask & 32) != 0) {
         phoneNumber = self.phoneNumber;
      }

      if ((mask & 64) != 0) {
         homepage = self.homepage;
      }

      return self.copy(customerNumber, name, street, postalCode, city, phoneNumber, homepage);
   }

   @NotNull
   @Override
   public String toString() {
      return "ShopDto(customerNumber="
         + this.customerNumber
         + ", name="
         + this.name
         + ", street="
         + this.street
         + ", postalCode="
         + this.postalCode
         + ", city="
         + this.city
         + ", phoneNumber="
         + this.phoneNumber
         + ", homepage="
         + this.homepage
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.customerNumber == null ? 0 : this.customerNumber.hashCode();
      result = result * 31 + (this.name == null ? 0 : this.name.hashCode());
      result = result * 31 + (this.street == null ? 0 : this.street.hashCode());
      result = result * 31 + (this.postalCode == null ? 0 : this.postalCode.hashCode());
      result = result * 31 + (this.city == null ? 0 : this.city.hashCode());
      result = result * 31 + (this.phoneNumber == null ? 0 : this.phoneNumber.hashCode());
      return result * 31 + (this.homepage == null ? 0 : this.homepage.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ShopDto otherShopDto)) {
         return false;
      } else if (!Intrinsics.areEqual(this.customerNumber, otherShopDto.customerNumber)) {
         return false;
      } else if (!Intrinsics.areEqual(this.name, otherShopDto.name)) {
         return false;
      } else if (!Intrinsics.areEqual(this.street, otherShopDto.street)) {
         return false;
      } else if (!Intrinsics.areEqual(this.postalCode, otherShopDto.postalCode)) {
         return false;
      } else if (!Intrinsics.areEqual(this.city, otherShopDto.city)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.phoneNumber, otherShopDto.phoneNumber) ? false : Intrinsics.areEqual(this.homepage, otherShopDto.homepage);
      }
   }

   public ShopDto() {
      this(null, null, null, null, null, null, null, 127, null);
   }
}
