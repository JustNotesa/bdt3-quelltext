package com.bosch.ebike.diagnostic.communication.obc.partner.modelPackage;

import com.squareup.moshi.Json;
import java.time.OffsetDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b/\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0002@AB\u00ab\u0001\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0001\u0010\u0007\u001a\u00020\b\u0012\b\b\u0001\u0010\t\u001a\u00020\n\u0012\b\b\u0001\u0010\u000b\u001a\u00020\f\u0012\b\b\u0001\u0010\r\u001a\u00020\f\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0016J\t\u0010+\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u00102\u001a\u00020\u0003H\u00c6\u0003J\t\u00103\u001a\u00020\u0006H\u00c6\u0003J\t\u00104\u001a\u00020\bH\u00c6\u0003J\t\u00105\u001a\u00020\nH\u00c6\u0003J\t\u00106\u001a\u00020\fH\u00c6\u0003J\t\u00107\u001a\u00020\fH\u00c6\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u00af\u0001\u0010:\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00062\b\b\u0003\u0010\u0007\u001a\u00020\b2\b\b\u0003\u0010\t\u001a\u00020\n2\b\b\u0003\u0010\u000b\u001a\u00020\f2\b\b\u0003\u0010\r\u001a\u00020\f2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010;\u001a\u00020<2\b\u0010=\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010>\u001a\u00020\fH\u00d6\u0001J\t\u0010?\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\r\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001bR\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0018R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0018R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0018R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0018R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0018R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0018\u00a8\u0006B",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/IbdAccountDto;",
         "",
         "name",
         "",
         "accountId",
         "stateCode",
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/IbdAccountDto$StateCode;",
         "type",
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/IbdAccountDto$Type;",
         "modifiedOn",
         "Ljava/time/OffsetDateTime;",
         "maxAmountOfLicenses",
         "",
         "contactsCertifiedForBdp",
         "phoneNumber",
         "emailAddress",
         "parentAccountId",
         "city",
         "street",
         "postalCode",
         "countryCode",
         "websiteUrl",
         "(Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/IbdAccountDto$StateCode;Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/IbdAccountDto$Type;Ljava/time/OffsetDateTime;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V",
         "getAccountId",
         "()Ljava/lang/String;",
         "getCity",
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
         "()Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/IbdAccountDto$StateCode;",
         "getStreet",
         "getType",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/IbdAccountDto$Type;",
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
         "StateCode",
         "Type",
         "bdp-obc-partner-client"
   }
)
public final class IbdAccountDto {
   @NotNull
   private final String name;
   @NotNull
   private final String accountId;
   @NotNull
   private final IbdAccountDto.StateCode stateCode;
   @NotNull
   private final IbdAccountDto.Type type;
   @NotNull
   private final OffsetDateTime modifiedOn;
   private final int maxAmountOfLicenses;
   private final int contactsCertifiedForBdp;
   @Nullable
   private final String phoneNumber;
   @Nullable
   private final String emailAddress;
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

   public IbdAccountDto(
      @Json(name = "name") @NotNull String name,
      @Json(name = "accountId") @NotNull String accountId,
      @Json(name = "stateCode") @NotNull IbdAccountDto.StateCode stateCode,
      @Json(name = "type") @NotNull IbdAccountDto.Type type,
      @Json(name = "modifiedOn") @NotNull OffsetDateTime modifiedOn,
      @Json(name = "maxAmountOfLicenses") int maxAmountOfLicenses,
      @Json(name = "contactsCertifiedForBdp") int contactsCertifiedForBdp,
      @Json(name = "phoneNumber") @Nullable String phoneNumber,
      @Json(name = "emailAddress") @Nullable String emailAddress,
      @Json(name = "parentAccountId") @Nullable String parentAccountId,
      @Json(name = "city") @Nullable String city,
      @Json(name = "street") @Nullable String street,
      @Json(name = "postalCode") @Nullable String postalCode,
      @Json(name = "countryCode") @Nullable String countryCode,
      @Json(name = "websiteUrl") @Nullable String websiteUrl
   ) {
      super();
      Intrinsics.checkNotNullParameter(name, "name");
      Intrinsics.checkNotNullParameter(accountId, "accountId");
      Intrinsics.checkNotNullParameter(stateCode, "stateCode");
      Intrinsics.checkNotNullParameter(type, "type");
      Intrinsics.checkNotNullParameter(modifiedOn, "modifiedOn");
      this.name = name;
      this.accountId = accountId;
      this.stateCode = stateCode;
      this.type = type;
      this.modifiedOn = modifiedOn;
      this.maxAmountOfLicenses = maxAmountOfLicenses;
      this.contactsCertifiedForBdp = contactsCertifiedForBdp;
      this.phoneNumber = phoneNumber;
      this.emailAddress = emailAddress;
      this.parentAccountId = parentAccountId;
      this.city = city;
      this.street = street;
      this.postalCode = postalCode;
      this.countryCode = countryCode;
      this.websiteUrl = websiteUrl;
   }

   public IbdAccountDto(
      String name,
      String accountId,
      IbdAccountDto.StateCode stateCode,
      IbdAccountDto.Type type,
      OffsetDateTime modifiedOn,
      int maxAmountOfLicenses,
      int contactsCertifiedForBdp,
      String phoneNumber,
      String emailAddress,
      String parentAccountId,
      String city,
      String street,
      String postalCode,
      String countryCode,
      String websiteUrl,
      int mask,
      DefaultConstructorMarker marker
   ) {
      this(
         name,
         accountId,
         stateCode,
         type,
         modifiedOn,
         maxAmountOfLicenses,
         contactsCertifiedForBdp,
         (String)((mask & 128) != 0 ? null : phoneNumber),
         (String)((mask & 256) != 0 ? null : emailAddress),
         (String)((mask & 512) != 0 ? null : parentAccountId),
         (String)((mask & 1024) != 0 ? null : city),
         (String)((mask & 2048) != 0 ? null : street),
         (String)((mask & 4096) != 0 ? null : postalCode),
         (String)((mask & 8192) != 0 ? null : countryCode),
         (String)((mask & 16384) != 0 ? null : websiteUrl)
      );
   }

   @NotNull
   public final String getName() {
      return this.name;
   }

   @NotNull
   public final String getAccountId() {
      return this.accountId;
   }

   @NotNull
   public final IbdAccountDto.StateCode getStateCode() {
      return this.stateCode;
   }

   @NotNull
   public final IbdAccountDto.Type getType() {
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
   public final String getPhoneNumber() {
      return this.phoneNumber;
   }

   @Nullable
   public final String getEmailAddress() {
      return this.emailAddress;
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

   @NotNull
   public final String component1() {
      return this.name;
   }

   @NotNull
   public final String component2() {
      return this.accountId;
   }

   @NotNull
   public final IbdAccountDto.StateCode component3() {
      return this.stateCode;
   }

   @NotNull
   public final IbdAccountDto.Type component4() {
      return this.type;
   }

   @NotNull
   public final OffsetDateTime component5() {
      return this.modifiedOn;
   }

   public final int component6() {
      return this.maxAmountOfLicenses;
   }

   public final int component7() {
      return this.contactsCertifiedForBdp;
   }

   @Nullable
   public final String component8() {
      return this.phoneNumber;
   }

   @Nullable
   public final String component9() {
      return this.emailAddress;
   }

   @Nullable
   public final String component10() {
      return this.parentAccountId;
   }

   @Nullable
   public final String component11() {
      return this.city;
   }

   @Nullable
   public final String component12() {
      return this.street;
   }

   @Nullable
   public final String component13() {
      return this.postalCode;
   }

   @Nullable
   public final String component14() {
      return this.countryCode;
   }

   @Nullable
   public final String component15() {
      return this.websiteUrl;
   }

   @NotNull
   public final IbdAccountDto copy(
      @Json(name = "name") @NotNull String name,
      @Json(name = "accountId") @NotNull String accountId,
      @Json(name = "stateCode") @NotNull IbdAccountDto.StateCode stateCode,
      @Json(name = "type") @NotNull IbdAccountDto.Type type,
      @Json(name = "modifiedOn") @NotNull OffsetDateTime modifiedOn,
      @Json(name = "maxAmountOfLicenses") int maxAmountOfLicenses,
      @Json(name = "contactsCertifiedForBdp") int contactsCertifiedForBdp,
      @Json(name = "phoneNumber") @Nullable String phoneNumber,
      @Json(name = "emailAddress") @Nullable String emailAddress,
      @Json(name = "parentAccountId") @Nullable String parentAccountId,
      @Json(name = "city") @Nullable String city,
      @Json(name = "street") @Nullable String street,
      @Json(name = "postalCode") @Nullable String postalCode,
      @Json(name = "countryCode") @Nullable String countryCode,
      @Json(name = "websiteUrl") @Nullable String websiteUrl
   ) {
      Intrinsics.checkNotNullParameter(name, "name");
      Intrinsics.checkNotNullParameter(accountId, "accountId");
      Intrinsics.checkNotNullParameter(stateCode, "stateCode");
      Intrinsics.checkNotNullParameter(type, "type");
      Intrinsics.checkNotNullParameter(modifiedOn, "modifiedOn");
      return new IbdAccountDto(
         name,
         accountId,
         stateCode,
         type,
         modifiedOn,
         maxAmountOfLicenses,
         contactsCertifiedForBdp,
         phoneNumber,
         emailAddress,
         parentAccountId,
         city,
         street,
         postalCode,
         countryCode,
         websiteUrl
      );
   }

   public static IbdAccountDto copy$default(
      IbdAccountDto self,
      String name,
      String accountId,
      IbdAccountDto.StateCode stateCode,
      IbdAccountDto.Type type,
      OffsetDateTime modifiedOn,
      int maxAmountOfLicenses,
      int contactsCertifiedForBdp,
      String phoneNumber,
      String emailAddress,
      String parentAccountId,
      String city,
      String street,
      String postalCode,
      String countryCode,
      String websiteUrl,
      int mask,
      Object marker
   ) {
      if ((mask & 1) != 0) {
         name = self.name;
      }

      if ((mask & 2) != 0) {
         accountId = self.accountId;
      }

      if ((mask & 4) != 0) {
         stateCode = self.stateCode;
      }

      if ((mask & 8) != 0) {
         type = self.type;
      }

      if ((mask & 16) != 0) {
         modifiedOn = self.modifiedOn;
      }

      if ((mask & 32) != 0) {
         maxAmountOfLicenses = self.maxAmountOfLicenses;
      }

      if ((mask & 64) != 0) {
         contactsCertifiedForBdp = self.contactsCertifiedForBdp;
      }

      if ((mask & 128) != 0) {
         phoneNumber = self.phoneNumber;
      }

      if ((mask & 256) != 0) {
         emailAddress = self.emailAddress;
      }

      if ((mask & 512) != 0) {
         parentAccountId = self.parentAccountId;
      }

      if ((mask & 1024) != 0) {
         city = self.city;
      }

      if ((mask & 2048) != 0) {
         street = self.street;
      }

      if ((mask & 4096) != 0) {
         postalCode = self.postalCode;
      }

      if ((mask & 8192) != 0) {
         countryCode = self.countryCode;
      }

      if ((mask & 16384) != 0) {
         websiteUrl = self.websiteUrl;
      }

      return self.copy(
         name,
         accountId,
         stateCode,
         type,
         modifiedOn,
         maxAmountOfLicenses,
         contactsCertifiedForBdp,
         phoneNumber,
         emailAddress,
         parentAccountId,
         city,
         street,
         postalCode,
         countryCode,
         websiteUrl
      );
   }

   @NotNull
   @Override
   public String toString() {
      return "IbdAccountDto(name="
         + this.name
         + ", accountId="
         + this.accountId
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
         + ", phoneNumber="
         + this.phoneNumber
         + ", emailAddress="
         + this.emailAddress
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
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.name.hashCode();
      result = result * 31 + this.accountId.hashCode();
      result = result * 31 + this.stateCode.hashCode();
      result = result * 31 + this.type.hashCode();
      result = result * 31 + this.modifiedOn.hashCode();
      result = result * 31 + Integer.hashCode(this.maxAmountOfLicenses);
      result = result * 31 + Integer.hashCode(this.contactsCertifiedForBdp);
      result = result * 31 + (this.phoneNumber == null ? 0 : this.phoneNumber.hashCode());
      result = result * 31 + (this.emailAddress == null ? 0 : this.emailAddress.hashCode());
      result = result * 31 + (this.parentAccountId == null ? 0 : this.parentAccountId.hashCode());
      result = result * 31 + (this.city == null ? 0 : this.city.hashCode());
      result = result * 31 + (this.street == null ? 0 : this.street.hashCode());
      result = result * 31 + (this.postalCode == null ? 0 : this.postalCode.hashCode());
      result = result * 31 + (this.countryCode == null ? 0 : this.countryCode.hashCode());
      return result * 31 + (this.websiteUrl == null ? 0 : this.websiteUrl.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof IbdAccountDto otherIbdAccountDto)) {
         return false;
      } else if (!Intrinsics.areEqual(this.name, otherIbdAccountDto.name)) {
         return false;
      } else if (!Intrinsics.areEqual(this.accountId, otherIbdAccountDto.accountId)) {
         return false;
      } else if (this.stateCode != otherIbdAccountDto.stateCode) {
         return false;
      } else if (this.type != otherIbdAccountDto.type) {
         return false;
      } else if (!Intrinsics.areEqual(this.modifiedOn, otherIbdAccountDto.modifiedOn)) {
         return false;
      } else if (this.maxAmountOfLicenses != otherIbdAccountDto.maxAmountOfLicenses) {
         return false;
      } else if (this.contactsCertifiedForBdp != otherIbdAccountDto.contactsCertifiedForBdp) {
         return false;
      } else if (!Intrinsics.areEqual(this.phoneNumber, otherIbdAccountDto.phoneNumber)) {
         return false;
      } else if (!Intrinsics.areEqual(this.emailAddress, otherIbdAccountDto.emailAddress)) {
         return false;
      } else if (!Intrinsics.areEqual(this.parentAccountId, otherIbdAccountDto.parentAccountId)) {
         return false;
      } else if (!Intrinsics.areEqual(this.city, otherIbdAccountDto.city)) {
         return false;
      } else if (!Intrinsics.areEqual(this.street, otherIbdAccountDto.street)) {
         return false;
      } else if (!Intrinsics.areEqual(this.postalCode, otherIbdAccountDto.postalCode)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.countryCode, otherIbdAccountDto.countryCode) ? false : Intrinsics.areEqual(this.websiteUrl, otherIbdAccountDto.websiteUrl);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\t",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/IbdAccountDto$StateCode;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "aCTIVE",
            "iNACTIVE",
            "bdp-obc-partner-client"
      }
   )
   public enum StateCode {
      @Json(name = "ACTIVE")
      aCTIVE("ACTIVE"),
      @Json(name = "INACTIVE")
      iNACTIVE("INACTIVE");

      @NotNull
      private final String value;
      private static final IbdAccountDto.StateCode[] $VALUES = $values();

      StateCode(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final IbdAccountDto.StateCode[] $values() {
         return new IbdAccountDto.StateCode[]{aCTIVE, iNACTIVE};
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e\u00a8\u0006\u000f",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/IbdAccountDto$Type;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "aSSEMBLER",
            "iBD",
            "cOMPETITOR",
            "iNTERNAL",
            "oEM",
            "oRGANIZATION",
            "sERVICEPARTNER",
            "dEFAULT",
            "bdp-obc-partner-client"
      }
   )
   public enum Type {
      @Json(name = "ASSEMBLER")
      aSSEMBLER("ASSEMBLER"),
      @Json(name = "IBD")
      iBD("IBD"),
      @Json(name = "COMPETITOR")
      cOMPETITOR("COMPETITOR"),
      @Json(name = "INTERNAL")
      iNTERNAL("INTERNAL"),
      @Json(name = "OEM")
      oEM("OEM"),
      @Json(name = "ORGANIZATION")
      oRGANIZATION("ORGANIZATION"),
      @Json(name = "SERVICE_PARTNER")
      sERVICEPARTNER("SERVICE_PARTNER"),
      @Json(name = "DEFAULT")
      dEFAULT("DEFAULT");

      @NotNull
      private final String value;
      private static final IbdAccountDto.Type[] $VALUES = $values();

      Type(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final IbdAccountDto.Type[] $values() {
         return new IbdAccountDto.Type[]{aSSEMBLER, iBD, cOMPETITOR, iNTERNAL, oEM, oRGANIZATION, sERVICEPARTNER, dEFAULT};
      }
   }
}
