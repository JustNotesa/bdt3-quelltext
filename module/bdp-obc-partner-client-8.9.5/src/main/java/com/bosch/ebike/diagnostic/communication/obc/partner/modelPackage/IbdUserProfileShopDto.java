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
   d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Be\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u000bJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003Ji\u0010\u001d\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010!\u001a\u00020\"H\u00d6\u0001J\t\u0010#\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\r\u00a8\u0006$",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/IbdUserProfileShopDto;",
         "",
         "customerNumber",
         "",
         "name",
         "emailAddress",
         "street",
         "postalCode",
         "city",
         "phoneNumber",
         "homepage",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V",
         "getCity",
         "()Ljava/lang/String;",
         "getCustomerNumber",
         "getEmailAddress",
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
         "component8",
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
public final class IbdUserProfileShopDto {
   @Nullable
   private final String customerNumber;
   @Nullable
   private final String name;
   @Nullable
   private final String emailAddress;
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

   public IbdUserProfileShopDto(
      @Json(name = "customerNumber") @Nullable String customerNumber,
      @Json(name = "name") @Nullable String name,
      @Json(name = "emailAddress") @Nullable String emailAddress,
      @Json(name = "street") @Nullable String street,
      @Json(name = "postalCode") @Nullable String postalCode,
      @Json(name = "city") @Nullable String city,
      @Json(name = "phoneNumber") @Nullable String phoneNumber,
      @Json(name = "homepage") @Nullable String homepage
   ) {
      this.customerNumber = customerNumber;
      this.name = name;
      this.emailAddress = emailAddress;
      this.street = street;
      this.postalCode = postalCode;
      this.city = city;
      this.phoneNumber = phoneNumber;
      this.homepage = homepage;
   }

   public IbdUserProfileShopDto(
      String customerNumber, String name, String emailAddress, String street, String postalCode, String city, String phoneNumber, String homepage, int mask, DefaultConstructorMarker marker
   ) {
      this(
         (String)((mask & 1) != 0 ? null : customerNumber),
         (String)((mask & 2) != 0 ? null : name),
         (String)((mask & 4) != 0 ? null : emailAddress),
         (String)((mask & 8) != 0 ? null : street),
         (String)((mask & 16) != 0 ? null : postalCode),
         (String)((mask & 32) != 0 ? null : city),
         (String)((mask & 64) != 0 ? null : phoneNumber),
         (String)((mask & 128) != 0 ? null : homepage)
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
   public final String getEmailAddress() {
      return this.emailAddress;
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
      return this.emailAddress;
   }

   @Nullable
   public final String component4() {
      return this.street;
   }

   @Nullable
   public final String component5() {
      return this.postalCode;
   }

   @Nullable
   public final String component6() {
      return this.city;
   }

   @Nullable
   public final String component7() {
      return this.phoneNumber;
   }

   @Nullable
   public final String component8() {
      return this.homepage;
   }

   @NotNull
   public final IbdUserProfileShopDto copy(
      @Json(name = "customerNumber") @Nullable String customerNumber,
      @Json(name = "name") @Nullable String name,
      @Json(name = "emailAddress") @Nullable String emailAddress,
      @Json(name = "street") @Nullable String street,
      @Json(name = "postalCode") @Nullable String postalCode,
      @Json(name = "city") @Nullable String city,
      @Json(name = "phoneNumber") @Nullable String phoneNumber,
      @Json(name = "homepage") @Nullable String homepage
   ) {
      return new IbdUserProfileShopDto(customerNumber, name, emailAddress, street, postalCode, city, phoneNumber, homepage);
   }

   public static IbdUserProfileShopDto copy$default(
      IbdUserProfileShopDto instance,
      String customerNumber,
      String name,
      String emailAddress,
      String street,
      String postalCode,
      String city,
      String phoneNumber,
      String homepage,
      int mask,
      Object marker
   ) {
      if ((mask & 1) != 0) {
         customerNumber = instance.customerNumber;
      }

      if ((mask & 2) != 0) {
         name = instance.name;
      }

      if ((mask & 4) != 0) {
         emailAddress = instance.emailAddress;
      }

      if ((mask & 8) != 0) {
         street = instance.street;
      }

      if ((mask & 16) != 0) {
         postalCode = instance.postalCode;
      }

      if ((mask & 32) != 0) {
         city = instance.city;
      }

      if ((mask & 64) != 0) {
         phoneNumber = instance.phoneNumber;
      }

      if ((mask & 128) != 0) {
         homepage = instance.homepage;
      }

      return instance.copy(customerNumber, name, emailAddress, street, postalCode, city, phoneNumber, homepage);
   }

   @NotNull
   @Override
   public String toString() {
      return "IbdUserProfileShopDto(customerNumber="
         + this.customerNumber
         + ", name="
         + this.name
         + ", emailAddress="
         + this.emailAddress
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
      result = result * 31 + (this.emailAddress == null ? 0 : this.emailAddress.hashCode());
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
      } else if (!(other instanceof IbdUserProfileShopDto otherIbdUserProfileShopDto)) {
         return false;
      } else if (!Intrinsics.areEqual(this.customerNumber, otherIbdUserProfileShopDto.customerNumber)) {
         return false;
      } else if (!Intrinsics.areEqual(this.name, otherIbdUserProfileShopDto.name)) {
         return false;
      } else if (!Intrinsics.areEqual(this.emailAddress, otherIbdUserProfileShopDto.emailAddress)) {
         return false;
      } else if (!Intrinsics.areEqual(this.street, otherIbdUserProfileShopDto.street)) {
         return false;
      } else if (!Intrinsics.areEqual(this.postalCode, otherIbdUserProfileShopDto.postalCode)) {
         return false;
      } else if (!Intrinsics.areEqual(this.city, otherIbdUserProfileShopDto.city)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.phoneNumber, otherIbdUserProfileShopDto.phoneNumber) ? false : Intrinsics.areEqual(this.homepage, otherIbdUserProfileShopDto.homepage);
      }
   }

   public IbdUserProfileShopDto() {
      this(null, null, null, null, null, null, null, null, 255, null);
   }
}
