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
   d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b-\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u00a3\u0001\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0011J\t\u0010!\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010'\u001a\u00020\u0003H\u00c6\u0003J\t\u0010(\u001a\u00020\u0003H\u00c6\u0003J\t\u0010)\u001a\u00020\u0003H\u00c6\u0003J\t\u0010*\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u00a7\u0001\u0010/\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u00032\b\b\u0003\u0010\u0007\u001a\u00020\u00032\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u00103\u001a\u000204H\u00d6\u0001J\t\u00105\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0013R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u0013\u00a8\u00066",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/IbdAccountPutDto;",
         "",
         "accountId",
         "",
         "name",
         "stateCode",
         "type",
         "modifiedOn",
         "phoneNumber",
         "parentAccountId",
         "city",
         "street",
         "postalCode",
         "countryCode",
         "websiteUrl",
         "maxAmountOfLicenses",
         "contactsCertifiedForBdp",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V",
         "getAccountId",
         "()Ljava/lang/String;",
         "getCity",
         "getContactsCertifiedForBdp",
         "getCountryCode",
         "getMaxAmountOfLicenses",
         "getModifiedOn",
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
         "bdp-obc-partner-client"
   }
)
public final class IbdAccountPutDto {
   @NotNull
   private final String accountId;
   @NotNull
   private final String name;
   @NotNull
   private final String stateCode;
   @NotNull
   private final String type;
   @NotNull
   private final String modifiedOn;
   @Nullable
   private final String phoneNumber;
   @Nullable
   private final String parentAccountId;
   @Nullable
   private final String city;
   @Nullable
   private final String street;
   @Nullable
   private final String postalCode;
   @Nullable
   private final String countryCode;
   @Nullable
   private final String websiteUrl;
   @Nullable
   private final String maxAmountOfLicenses;
   @Nullable
   private final String contactsCertifiedForBdp;

   public IbdAccountPutDto(
      @Json(name = "accountId") @NotNull String accountId,
      @Json(name = "name") @NotNull String name,
      @Json(name = "stateCode") @NotNull String stateCode,
      @Json(name = "type") @NotNull String type,
      @Json(name = "modifiedOn") @NotNull String modifiedOn,
      @Json(name = "phoneNumber") @Nullable String phoneNumber,
      @Json(name = "parentAccountId") @Nullable String parentAccountId,
      @Json(name = "city") @Nullable String city,
      @Json(name = "street") @Nullable String street,
      @Json(name = "postalCode") @Nullable String postalCode,
      @Json(name = "countryCode") @Nullable String countryCode,
      @Json(name = "websiteUrl") @Nullable String websiteUrl,
      @Json(name = "maxAmountOfLicenses") @Nullable String maxAmountOfLicenses,
      @Json(name = "contactsCertifiedForBdp") @Nullable String contactsCertifiedForBdp
   ) {
      super();
      Intrinsics.checkNotNullParameter(accountId, "accountId");
      Intrinsics.checkNotNullParameter(name, "name");
      Intrinsics.checkNotNullParameter(stateCode, "stateCode");
      Intrinsics.checkNotNullParameter(type, "type");
      Intrinsics.checkNotNullParameter(modifiedOn, "modifiedOn");
      this.accountId = accountId;
      this.name = name;
      this.stateCode = stateCode;
      this.type = type;
      this.modifiedOn = modifiedOn;
      this.phoneNumber = phoneNumber;
      this.parentAccountId = parentAccountId;
      this.city = city;
      this.street = street;
      this.postalCode = postalCode;
      this.countryCode = countryCode;
      this.websiteUrl = websiteUrl;
      this.maxAmountOfLicenses = maxAmountOfLicenses;
      this.contactsCertifiedForBdp = contactsCertifiedForBdp;
   }

   public IbdAccountPutDto(
      String var1,
      String var2,
      String var3,
      String var4,
      String var5,
      String var6,
      String var7,
      String var8,
      String var9,
      String var10,
      String var11,
      String var12,
      String var13,
      String var14,
      int var15,
      DefaultConstructorMarker var16
   ) {
      if ((var15 & 32) != 0) {
         var6 = null;
      }

      if ((var15 & 64) != 0) {
         var7 = null;
      }

      if ((var15 & 128) != 0) {
         var8 = null;
      }

      if ((var15 & 256) != 0) {
         var9 = null;
      }

      if ((var15 & 512) != 0) {
         var10 = null;
      }

      if ((var15 & 1024) != 0) {
         var11 = null;
      }

      if ((var15 & 2048) != 0) {
         var12 = null;
      }

      if ((var15 & 4096) != 0) {
         var13 = null;
      }

      if ((var15 & 8192) != 0) {
         var14 = null;
      }

      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14);
   }

   @NotNull
   public final String getAccountId() {
      return this.accountId;
   }

   @NotNull
   public final String getName() {
      return this.name;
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
   public final String getModifiedOn() {
      return this.modifiedOn;
   }

   @Nullable
   public final String getPhoneNumber() {
      return this.phoneNumber;
   }

   @Nullable
   public final String getParentAccountId() {
      return this.parentAccountId;
   }

   @Nullable
   public final String getCity() {
      return this.city;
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
   public final String getCountryCode() {
      return this.countryCode;
   }

   @Nullable
   public final String getWebsiteUrl() {
      return this.websiteUrl;
   }

   @Nullable
   public final String getMaxAmountOfLicenses() {
      return this.maxAmountOfLicenses;
   }

   @Nullable
   public final String getContactsCertifiedForBdp() {
      return this.contactsCertifiedForBdp;
   }

   @NotNull
   public final String component1() {
      return this.accountId;
   }

   @NotNull
   public final String component2() {
      return this.name;
   }

   @NotNull
   public final String component3() {
      return this.stateCode;
   }

   @NotNull
   public final String component4() {
      return this.type;
   }

   @NotNull
   public final String component5() {
      return this.modifiedOn;
   }

   @Nullable
   public final String component6() {
      return this.phoneNumber;
   }

   @Nullable
   public final String component7() {
      return this.parentAccountId;
   }

   @Nullable
   public final String component8() {
      return this.city;
   }

   @Nullable
   public final String component9() {
      return this.street;
   }

   @Nullable
   public final String component10() {
      return this.postalCode;
   }

   @Nullable
   public final String component11() {
      return this.countryCode;
   }

   @Nullable
   public final String component12() {
      return this.websiteUrl;
   }

   @Nullable
   public final String component13() {
      return this.maxAmountOfLicenses;
   }

   @Nullable
   public final String component14() {
      return this.contactsCertifiedForBdp;
   }

   @NotNull
   public final IbdAccountPutDto copy(
      @Json(name = "accountId") @NotNull String accountId,
      @Json(name = "name") @NotNull String name,
      @Json(name = "stateCode") @NotNull String stateCode,
      @Json(name = "type") @NotNull String type,
      @Json(name = "modifiedOn") @NotNull String modifiedOn,
      @Json(name = "phoneNumber") @Nullable String phoneNumber,
      @Json(name = "parentAccountId") @Nullable String parentAccountId,
      @Json(name = "city") @Nullable String city,
      @Json(name = "street") @Nullable String street,
      @Json(name = "postalCode") @Nullable String postalCode,
      @Json(name = "countryCode") @Nullable String countryCode,
      @Json(name = "websiteUrl") @Nullable String websiteUrl,
      @Json(name = "maxAmountOfLicenses") @Nullable String maxAmountOfLicenses,
      @Json(name = "contactsCertifiedForBdp") @Nullable String contactsCertifiedForBdp
   ) {
      Intrinsics.checkNotNullParameter(accountId, "accountId");
      Intrinsics.checkNotNullParameter(name, "name");
      Intrinsics.checkNotNullParameter(stateCode, "stateCode");
      Intrinsics.checkNotNullParameter(type, "type");
      Intrinsics.checkNotNullParameter(modifiedOn, "modifiedOn");
      return new IbdAccountPutDto(
         accountId,
         name,
         stateCode,
         type,
         modifiedOn,
         phoneNumber,
         parentAccountId,
         city,
         street,
         postalCode,
         countryCode,
         websiteUrl,
         maxAmountOfLicenses,
         contactsCertifiedForBdp
      );
   }

   public static IbdAccountPutDto copy$default(
      IbdAccountPutDto var0,
      String var1,
      String var2,
      String var3,
      String var4,
      String var5,
      String var6,
      String var7,
      String var8,
      String var9,
      String var10,
      String var11,
      String var12,
      String var13,
      String var14,
      int var15,
      Object var16
   ) {
      if ((var15 & 1) != 0) {
         var1 = var0.accountId;
      }

      if ((var15 & 2) != 0) {
         var2 = var0.name;
      }

      if ((var15 & 4) != 0) {
         var3 = var0.stateCode;
      }

      if ((var15 & 8) != 0) {
         var4 = var0.type;
      }

      if ((var15 & 16) != 0) {
         var5 = var0.modifiedOn;
      }

      if ((var15 & 32) != 0) {
         var6 = var0.phoneNumber;
      }

      if ((var15 & 64) != 0) {
         var7 = var0.parentAccountId;
      }

      if ((var15 & 128) != 0) {
         var8 = var0.city;
      }

      if ((var15 & 256) != 0) {
         var9 = var0.street;
      }

      if ((var15 & 512) != 0) {
         var10 = var0.postalCode;
      }

      if ((var15 & 1024) != 0) {
         var11 = var0.countryCode;
      }

      if ((var15 & 2048) != 0) {
         var12 = var0.websiteUrl;
      }

      if ((var15 & 4096) != 0) {
         var13 = var0.maxAmountOfLicenses;
      }

      if ((var15 & 8192) != 0) {
         var14 = var0.contactsCertifiedForBdp;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14);
   }

   @NotNull
   @Override
   public String toString() {
      return "IbdAccountPutDto(accountId="
         + this.accountId
         + ", name="
         + this.name
         + ", stateCode="
         + this.stateCode
         + ", type="
         + this.type
         + ", modifiedOn="
         + this.modifiedOn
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
         + ", maxAmountOfLicenses="
         + this.maxAmountOfLicenses
         + ", contactsCertifiedForBdp="
         + this.contactsCertifiedForBdp
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.accountId.hashCode();
      result = result * 31 + this.name.hashCode();
      result = result * 31 + this.stateCode.hashCode();
      result = result * 31 + this.type.hashCode();
      result = result * 31 + this.modifiedOn.hashCode();
      result = result * 31 + (this.phoneNumber == null ? 0 : this.phoneNumber.hashCode());
      result = result * 31 + (this.parentAccountId == null ? 0 : this.parentAccountId.hashCode());
      result = result * 31 + (this.city == null ? 0 : this.city.hashCode());
      result = result * 31 + (this.street == null ? 0 : this.street.hashCode());
      result = result * 31 + (this.postalCode == null ? 0 : this.postalCode.hashCode());
      result = result * 31 + (this.countryCode == null ? 0 : this.countryCode.hashCode());
      result = result * 31 + (this.websiteUrl == null ? 0 : this.websiteUrl.hashCode());
      result = result * 31 + (this.maxAmountOfLicenses == null ? 0 : this.maxAmountOfLicenses.hashCode());
      return result * 31 + (this.contactsCertifiedForBdp == null ? 0 : this.contactsCertifiedForBdp.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof IbdAccountPutDto var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.accountId, var2.accountId)) {
         return false;
      } else if (!Intrinsics.areEqual(this.name, var2.name)) {
         return false;
      } else if (!Intrinsics.areEqual(this.stateCode, var2.stateCode)) {
         return false;
      } else if (!Intrinsics.areEqual(this.type, var2.type)) {
         return false;
      } else if (!Intrinsics.areEqual(this.modifiedOn, var2.modifiedOn)) {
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
      } else {
         return !Intrinsics.areEqual(this.maxAmountOfLicenses, var2.maxAmountOfLicenses)
            ? false
            : Intrinsics.areEqual(this.contactsCertifiedForBdp, var2.contactsCertifiedForBdp);
      }
   }
}
