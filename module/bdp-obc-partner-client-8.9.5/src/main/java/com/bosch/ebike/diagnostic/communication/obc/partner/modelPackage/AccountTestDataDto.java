package com.bosch.ebike.diagnostic.communication.obc.partner.modelPackage;

import com.squareup.moshi.Json;
import java.time.OffsetDateTime;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b'\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u009d\u0001\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0001\u0010\b\u001a\u00020\u0005\u0012\b\b\u0001\u0010\t\u001a\u00020\u0005\u0012\b\b\u0001\u0010\n\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0001\u0010\f\u001a\u00020\u0005\u0012\b\b\u0001\u0010\r\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u000e\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0001\u0010\u0011\u001a\u00020\u0012\u0012\b\b\u0001\u0010\u0013\u001a\u00020\u0012\u0012\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0015J\t\u0010)\u001a\u00020\u0003H\u00c6\u0003J\t\u0010*\u001a\u00020\u0005H\u00c6\u0003J\t\u0010+\u001a\u00020\u0005H\u00c6\u0003J\t\u0010,\u001a\u00020\u0010H\u00c6\u0003J\t\u0010-\u001a\u00020\u0012H\u00c6\u0003J\t\u0010.\u001a\u00020\u0012H\u00c6\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u00100\u001a\u00020\u0005H\u00c6\u0003J\t\u00101\u001a\u00020\u0005H\u00c6\u0003J\t\u00102\u001a\u00020\u0003H\u00c6\u0003J\t\u00103\u001a\u00020\u0005H\u00c6\u0003J\t\u00104\u001a\u00020\u0005H\u00c6\u0003J\t\u00105\u001a\u00020\u0005H\u00c6\u0003J\t\u00106\u001a\u00020\u0005H\u00c6\u0003J\t\u00107\u001a\u00020\u0005H\u00c6\u0003J\u00a1\u0001\u00108\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u00052\b\b\u0003\u0010\u0007\u001a\u00020\u00032\b\b\u0003\u0010\b\u001a\u00020\u00052\b\b\u0003\u0010\t\u001a\u00020\u00052\b\b\u0003\u0010\n\u001a\u00020\u00052\b\b\u0003\u0010\u000b\u001a\u00020\u00052\b\b\u0003\u0010\f\u001a\u00020\u00052\b\b\u0003\u0010\r\u001a\u00020\u00052\b\b\u0003\u0010\u000e\u001a\u00020\u00052\b\b\u0003\u0010\u000f\u001a\u00020\u00102\b\b\u0003\u0010\u0011\u001a\u00020\u00122\b\b\u0003\u0010\u0013\u001a\u00020\u00122\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001J\u0013\u00109\u001a\u00020:2\b\u0010;\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010<\u001a\u00020\u0012H\u00d6\u0001J\t\u0010=\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\b\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0013\u001a\u00020\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u0011\u0010\u0011\u001a\u00020\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001bR\u0011\u0010\u000f\u001a\u00020\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0019R\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0019R\u0011\u0010\n\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0019R\u0011\u0010\r\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0019R\u0011\u0010\t\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0019R\u0011\u0010\u000e\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0019R\u0011\u0010\f\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0019\u00a8\u0006>",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/AccountTestDataDto;",
         "",
         "accountId",
         "Ljava/util/UUID;",
         "name",
         "",
         "phoneNumber",
         "parentAccountId",
         "city",
         "street",
         "postalCode",
         "countryCode",
         "websiteUrl",
         "stateCode",
         "type",
         "modifiedOn",
         "Ljava/time/OffsetDateTime;",
         "maxAmountOfLicenses",
         "",
         "contactsCertifiedForBdp",
         "emailAddress",
         "(Ljava/util/UUID;Ljava/lang/String;Ljava/lang/String;Ljava/util/UUID;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/OffsetDateTime;IILjava/lang/String;)V",
         "getAccountId",
         "()Ljava/util/UUID;",
         "getCity",
         "()Ljava/lang/String;",
         "getContactsCertifiedForBdp",
         "()I",
         "getCountryCode",
         "getEmailAddress",
         "getMaxAmountOfLicenses",
         "getModifiedOn",
         "()Ljava/time/OffsetDateTime;",
         "getName",
         "getParentAccountId",
         "getPhoneNumber",
         "getPostalCode",
         "getStateCode",
         "getStreet",
         "getType",
         "getWebsiteUrl",
         "component1",
         "component10",
         "component11",
         "component12",
         "component13",
         "component14",
         "component15",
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
         "toString",
         "bdp-obc-partner-client"
   }
)
public final class AccountTestDataDto {
   @NotNull
   private final UUID accountId;
   @NotNull
   private final String name;
   @NotNull
   private final String phoneNumber;
   @NotNull
   private final UUID parentAccountId;
   @NotNull
   private final String city;
   @NotNull
   private final String street;
   @NotNull
   private final String postalCode;
   @NotNull
   private final String countryCode;
   @NotNull
   private final String websiteUrl;
   @NotNull
   private final String stateCode;
   @NotNull
   private final String type;
   @NotNull
   private final OffsetDateTime modifiedOn;
   private final int maxAmountOfLicenses;
   private final int contactsCertifiedForBdp;
   @Nullable
   private final String emailAddress;

   public AccountTestDataDto(
      @Json(name = "accountId") @NotNull UUID accountId,
      @Json(name = "name") @NotNull String name,
      @Json(name = "phoneNumber") @NotNull String phoneNumber,
      @Json(name = "parentAccountId") @NotNull UUID parentAccountId,
      @Json(name = "city") @NotNull String city,
      @Json(name = "street") @NotNull String street,
      @Json(name = "postalCode") @NotNull String postalCode,
      @Json(name = "countryCode") @NotNull String countryCode,
      @Json(name = "websiteUrl") @NotNull String websiteUrl,
      @Json(name = "stateCode") @NotNull String stateCode,
      @Json(name = "type") @NotNull String type,
      @Json(name = "modifiedOn") @NotNull OffsetDateTime modifiedOn,
      @Json(name = "maxAmountOfLicenses") int maxAmountOfLicenses,
      @Json(name = "contactsCertifiedForBdp") int contactsCertifiedForBdp,
      @Json(name = "emailAddress") @Nullable String emailAddress
   ) {
      super();
      Intrinsics.checkNotNullParameter(accountId, "accountId");
      Intrinsics.checkNotNullParameter(name, "name");
      Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
      Intrinsics.checkNotNullParameter(parentAccountId, "parentAccountId");
      Intrinsics.checkNotNullParameter(city, "city");
      Intrinsics.checkNotNullParameter(street, "street");
      Intrinsics.checkNotNullParameter(postalCode, "postalCode");
      Intrinsics.checkNotNullParameter(countryCode, "countryCode");
      Intrinsics.checkNotNullParameter(websiteUrl, "websiteUrl");
      Intrinsics.checkNotNullParameter(stateCode, "stateCode");
      Intrinsics.checkNotNullParameter(type, "type");
      Intrinsics.checkNotNullParameter(modifiedOn, "modifiedOn");
      this.accountId = accountId;
      this.name = name;
      this.phoneNumber = phoneNumber;
      this.parentAccountId = parentAccountId;
      this.city = city;
      this.street = street;
      this.postalCode = postalCode;
      this.countryCode = countryCode;
      this.websiteUrl = websiteUrl;
      this.stateCode = stateCode;
      this.type = type;
      this.modifiedOn = modifiedOn;
      this.maxAmountOfLicenses = maxAmountOfLicenses;
      this.contactsCertifiedForBdp = contactsCertifiedForBdp;
      this.emailAddress = emailAddress;
   }

   public AccountTestDataDto(
      UUID var1,
      String var2,
      String var3,
      UUID var4,
      String var5,
      String var6,
      String var7,
      String var8,
      String var9,
      String var10,
      String var11,
      OffsetDateTime var12,
      int var13,
      int var14,
      String var15,
      int var16,
      DefaultConstructorMarker var17
   ) {
      this(
         var1,
         var2,
         var3,
         var4,
         var5,
         var6,
         var7,
         var8,
         var9,
         var10,
         var11,
         var12,
         var13,
         var14,
         (String)((var16 & 16384) != 0 ? null : var15)
      );
   }

   @NotNull
   public final UUID getAccountId() {
      return this.accountId;
   }

   @NotNull
   public final String getName() {
      return this.name;
   }

   @NotNull
   public final String getPhoneNumber() {
      return this.phoneNumber;
   }

   @NotNull
   public final UUID getParentAccountId() {
      return this.parentAccountId;
   }

   @NotNull
   public final String getCity() {
      return this.city;
   }

   @NotNull
   public final String getStreet() {
      return this.street;
   }

   @NotNull
   public final String getPostalCode() {
      return this.postalCode;
   }

   @NotNull
   public final String getCountryCode() {
      return this.countryCode;
   }

   @NotNull
   public final String getWebsiteUrl() {
      return this.websiteUrl;
   }

   @NotNull
   public final String getStateCode() {
      return this.stateCode;
   }

   @NotNull
   public final String getType() {
      return this.type;
   }

   @NotNull
   public final OffsetDateTime getModifiedOn() {
      return this.modifiedOn;
   }

   public final int getMaxAmountOfLicenses() {
      return this.maxAmountOfLicenses;
   }

   public final int getContactsCertifiedForBdp() {
      return this.contactsCertifiedForBdp;
   }

   @Nullable
   public final String getEmailAddress() {
      return this.emailAddress;
   }

   @NotNull
   public final UUID component1() {
      return this.accountId;
   }

   @NotNull
   public final String component2() {
      return this.name;
   }

   @NotNull
   public final String component3() {
      return this.phoneNumber;
   }

   @NotNull
   public final UUID component4() {
      return this.parentAccountId;
   }

   @NotNull
   public final String component5() {
      return this.city;
   }

   @NotNull
   public final String component6() {
      return this.street;
   }

   @NotNull
   public final String component7() {
      return this.postalCode;
   }

   @NotNull
   public final String component8() {
      return this.countryCode;
   }

   @NotNull
   public final String component9() {
      return this.websiteUrl;
   }

   @NotNull
   public final String component10() {
      return this.stateCode;
   }

   @NotNull
   public final String component11() {
      return this.type;
   }

   @NotNull
   public final OffsetDateTime component12() {
      return this.modifiedOn;
   }

   public final int component13() {
      return this.maxAmountOfLicenses;
   }

   public final int component14() {
      return this.contactsCertifiedForBdp;
   }

   @Nullable
   public final String component15() {
      return this.emailAddress;
   }

   @NotNull
   public final AccountTestDataDto copy(
      @Json(name = "accountId") @NotNull UUID accountId,
      @Json(name = "name") @NotNull String name,
      @Json(name = "phoneNumber") @NotNull String phoneNumber,
      @Json(name = "parentAccountId") @NotNull UUID parentAccountId,
      @Json(name = "city") @NotNull String city,
      @Json(name = "street") @NotNull String street,
      @Json(name = "postalCode") @NotNull String postalCode,
      @Json(name = "countryCode") @NotNull String countryCode,
      @Json(name = "websiteUrl") @NotNull String websiteUrl,
      @Json(name = "stateCode") @NotNull String stateCode,
      @Json(name = "type") @NotNull String type,
      @Json(name = "modifiedOn") @NotNull OffsetDateTime modifiedOn,
      @Json(name = "maxAmountOfLicenses") int maxAmountOfLicenses,
      @Json(name = "contactsCertifiedForBdp") int contactsCertifiedForBdp,
      @Json(name = "emailAddress") @Nullable String emailAddress
   ) {
      Intrinsics.checkNotNullParameter(accountId, "accountId");
      Intrinsics.checkNotNullParameter(name, "name");
      Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
      Intrinsics.checkNotNullParameter(parentAccountId, "parentAccountId");
      Intrinsics.checkNotNullParameter(city, "city");
      Intrinsics.checkNotNullParameter(street, "street");
      Intrinsics.checkNotNullParameter(postalCode, "postalCode");
      Intrinsics.checkNotNullParameter(countryCode, "countryCode");
      Intrinsics.checkNotNullParameter(websiteUrl, "websiteUrl");
      Intrinsics.checkNotNullParameter(stateCode, "stateCode");
      Intrinsics.checkNotNullParameter(type, "type");
      Intrinsics.checkNotNullParameter(modifiedOn, "modifiedOn");
      return new AccountTestDataDto(
         accountId,
         name,
         phoneNumber,
         parentAccountId,
         city,
         street,
         postalCode,
         countryCode,
         websiteUrl,
         stateCode,
         type,
         modifiedOn,
         maxAmountOfLicenses,
         contactsCertifiedForBdp,
         emailAddress
      );
   }

   public static AccountTestDataDto copy$default(
      AccountTestDataDto var0,
      UUID var1,
      String var2,
      String var3,
      UUID var4,
      String var5,
      String var6,
      String var7,
      String var8,
      String var9,
      String var10,
      String var11,
      OffsetDateTime var12,
      int var13,
      int var14,
      String var15,
      int var16,
      Object var17
   ) {
      if ((var16 & 1) != 0) {
         var1 = var0.accountId;
      }

      if ((var16 & 2) != 0) {
         var2 = var0.name;
      }

      if ((var16 & 4) != 0) {
         var3 = var0.phoneNumber;
      }

      if ((var16 & 8) != 0) {
         var4 = var0.parentAccountId;
      }

      if ((var16 & 16) != 0) {
         var5 = var0.city;
      }

      if ((var16 & 32) != 0) {
         var6 = var0.street;
      }

      if ((var16 & 64) != 0) {
         var7 = var0.postalCode;
      }

      if ((var16 & 128) != 0) {
         var8 = var0.countryCode;
      }

      if ((var16 & 256) != 0) {
         var9 = var0.websiteUrl;
      }

      if ((var16 & 512) != 0) {
         var10 = var0.stateCode;
      }

      if ((var16 & 1024) != 0) {
         var11 = var0.type;
      }

      if ((var16 & 2048) != 0) {
         var12 = var0.modifiedOn;
      }

      if ((var16 & 4096) != 0) {
         var13 = var0.maxAmountOfLicenses;
      }

      if ((var16 & 8192) != 0) {
         var14 = var0.contactsCertifiedForBdp;
      }

      if ((var16 & 16384) != 0) {
         var15 = var0.emailAddress;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15);
   }

   @NotNull
   @Override
   public String toString() {
      return "AccountTestDataDto(accountId="
         + this.accountId
         + ", name="
         + this.name
         + ", phoneNumber="
         + this.phoneNumber
         + ", parentAccountId="
         + this.parentAccountId
         + ", city="
         + this.city
         + ", street="
         + this.street
         + ", postalCode="
         + this.postalCode
         + ", countryCode="
         + this.countryCode
         + ", websiteUrl="
         + this.websiteUrl
         + ", stateCode="
         + this.stateCode
         + ", type="
         + this.type
         + ", modifiedOn="
         + this.modifiedOn
         + ", maxAmountOfLicenses="
         + this.maxAmountOfLicenses
         + ", contactsCertifiedForBdp="
         + this.contactsCertifiedForBdp
         + ", emailAddress="
         + this.emailAddress
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.accountId.hashCode();
      result = result * 31 + this.name.hashCode();
      result = result * 31 + this.phoneNumber.hashCode();
      result = result * 31 + this.parentAccountId.hashCode();
      result = result * 31 + this.city.hashCode();
      result = result * 31 + this.street.hashCode();
      result = result * 31 + this.postalCode.hashCode();
      result = result * 31 + this.countryCode.hashCode();
      result = result * 31 + this.websiteUrl.hashCode();
      result = result * 31 + this.stateCode.hashCode();
      result = result * 31 + this.type.hashCode();
      result = result * 31 + this.modifiedOn.hashCode();
      result = result * 31 + Integer.hashCode(this.maxAmountOfLicenses);
      result = result * 31 + Integer.hashCode(this.contactsCertifiedForBdp);
      return result * 31 + (this.emailAddress == null ? 0 : this.emailAddress.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof AccountTestDataDto var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.accountId, var2.accountId)) {
         return false;
      } else if (!Intrinsics.areEqual(this.name, var2.name)) {
         return false;
      } else if (!Intrinsics.areEqual(this.phoneNumber, var2.phoneNumber)) {
         return false;
      } else if (!Intrinsics.areEqual(this.parentAccountId, var2.parentAccountId)) {
         return false;
      } else if (!Intrinsics.areEqual(this.city, var2.city)) {
         return false;
      } else if (!Intrinsics.areEqual(this.street, var2.street)) {
         return false;
      } else if (!Intrinsics.areEqual(this.postalCode, var2.postalCode)) {
         return false;
      } else if (!Intrinsics.areEqual(this.countryCode, var2.countryCode)) {
         return false;
      } else if (!Intrinsics.areEqual(this.websiteUrl, var2.websiteUrl)) {
         return false;
      } else if (!Intrinsics.areEqual(this.stateCode, var2.stateCode)) {
         return false;
      } else if (!Intrinsics.areEqual(this.type, var2.type)) {
         return false;
      } else if (!Intrinsics.areEqual(this.modifiedOn, var2.modifiedOn)) {
         return false;
      } else if (this.maxAmountOfLicenses != var2.maxAmountOfLicenses) {
         return false;
      } else {
         return this.contactsCertifiedForBdp != var2.contactsCertifiedForBdp ? false : Intrinsics.areEqual(this.emailAddress, var2.emailAddress);
      }
   }
}
