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
   d1 = "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bk\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0001\u0010\b\u001a\u00020\u0005\u0012\b\b\u0001\u0010\t\u001a\u00020\u0005\u0012\b\b\u0001\u0010\n\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0001\u0010\f\u001a\u00020\r\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u000fJ\t\u0010\u001d\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010\u001f\u001a\u00020\u0005H\u00c6\u0003J\t\u0010 \u001a\u00020\u0005H\u00c6\u0003J\t\u0010!\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\"\u001a\u00020\u0005H\u00c6\u0003J\t\u0010#\u001a\u00020\u0005H\u00c6\u0003J\t\u0010$\u001a\u00020\u0005H\u00c6\u0003J\t\u0010%\u001a\u00020\u0005H\u00c6\u0003J\t\u0010&\u001a\u00020\rH\u00c6\u0003Jo\u0010'\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u00052\b\b\u0003\u0010\u0007\u001a\u00020\u00052\b\b\u0003\u0010\b\u001a\u00020\u00052\b\b\u0003\u0010\t\u001a\u00020\u00052\b\b\u0003\u0010\n\u001a\u00020\u00052\b\b\u0003\u0010\u000b\u001a\u00020\u00052\b\b\u0003\u0010\f\u001a\u00020\r2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010+\u001a\u00020,H\u00d6\u0001J\t\u0010-\u001a\u00020\u0005H\u00d6\u0001R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\n\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0011\u0010\f\u001a\u00020\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\t\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013\u00a8\u0006.",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/ContactTestDataDto;",
         "",
         "contactId",
         "Ljava/util/UUID;",
         "boschId",
         "",
         "email",
         "firstName",
         "lastName",
         "phoneNumber",
         "countryCode",
         "stateCode",
         "modifiedOn",
         "Ljava/time/OffsetDateTime;",
         "accountId",
         "(Ljava/util/UUID;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/OffsetDateTime;Ljava/util/UUID;)V",
         "getAccountId",
         "()Ljava/util/UUID;",
         "getBoschId",
         "()Ljava/lang/String;",
         "getContactId",
         "getCountryCode",
         "getEmail",
         "getFirstName",
         "getLastName",
         "getModifiedOn",
         "()Ljava/time/OffsetDateTime;",
         "getPhoneNumber",
         "getStateCode",
         "component1",
         "component10",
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
public final class ContactTestDataDto {
   @NotNull
   private final UUID contactId;
   @NotNull
   private final String boschId;
   @NotNull
   private final String email;
   @NotNull
   private final String firstName;
   @NotNull
   private final String lastName;
   @NotNull
   private final String phoneNumber;
   @NotNull
   private final String countryCode;
   @NotNull
   private final String stateCode;
   @NotNull
   private final OffsetDateTime modifiedOn;
   @Nullable
   private final UUID accountId;

   public ContactTestDataDto(
      @Json(name = "contactId") @NotNull UUID contactId,
      @Json(name = "boschId") @NotNull String boschId,
      @Json(name = "email") @NotNull String email,
      @Json(name = "firstName") @NotNull String firstName,
      @Json(name = "lastName") @NotNull String lastName,
      @Json(name = "phoneNumber") @NotNull String phoneNumber,
      @Json(name = "countryCode") @NotNull String countryCode,
      @Json(name = "stateCode") @NotNull String stateCode,
      @Json(name = "modifiedOn") @NotNull OffsetDateTime modifiedOn,
      @Json(name = "accountId") @Nullable UUID accountId
   ) {
      super();
      Intrinsics.checkNotNullParameter(contactId, "contactId");
      Intrinsics.checkNotNullParameter(boschId, "boschId");
      Intrinsics.checkNotNullParameter(email, "email");
      Intrinsics.checkNotNullParameter(firstName, "firstName");
      Intrinsics.checkNotNullParameter(lastName, "lastName");
      Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
      Intrinsics.checkNotNullParameter(countryCode, "countryCode");
      Intrinsics.checkNotNullParameter(stateCode, "stateCode");
      Intrinsics.checkNotNullParameter(modifiedOn, "modifiedOn");
      this.contactId = contactId;
      this.boschId = boschId;
      this.email = email;
      this.firstName = firstName;
      this.lastName = lastName;
      this.phoneNumber = phoneNumber;
      this.countryCode = countryCode;
      this.stateCode = stateCode;
      this.modifiedOn = modifiedOn;
      this.accountId = accountId;
   }

   public ContactTestDataDto(
      UUID contactId,
      String boschId,
      String email,
      String firstName,
      String lastName,
      String phoneNumber,
      String countryCode,
      String stateCode,
      OffsetDateTime modifiedOn,
      UUID accountId,
      int mask,
      DefaultConstructorMarker marker
   ) {
      this(
         contactId,
         boschId,
         email,
         firstName,
         lastName,
         phoneNumber,
         countryCode,
         stateCode,
         modifiedOn,
         (UUID)((mask & 512) != 0 ? null : accountId)
      );
   }

   @NotNull
   public final UUID getContactId() {
      return this.contactId;
   }

   @NotNull
   public final String getBoschId() {
      return this.boschId;
   }

   @NotNull
   public final String getEmail() {
      return this.email;
   }

   @NotNull
   public final String getFirstName() {
      return this.firstName;
   }

   @NotNull
   public final String getLastName() {
      return this.lastName;
   }

   @NotNull
   public final String getPhoneNumber() {
      return this.phoneNumber;
   }

   @NotNull
   public final String getCountryCode() {
      return this.countryCode;
   }

   @NotNull
   public final String getStateCode() {
      return this.stateCode;
   }

   @NotNull
   public final OffsetDateTime getModifiedOn() {
      return this.modifiedOn;
   }

   @Nullable
   public final UUID getAccountId() {
      return this.accountId;
   }

   @NotNull
   public final UUID component1() {
      return this.contactId;
   }

   @NotNull
   public final String component2() {
      return this.boschId;
   }

   @NotNull
   public final String component3() {
      return this.email;
   }

   @NotNull
   public final String component4() {
      return this.firstName;
   }

   @NotNull
   public final String component5() {
      return this.lastName;
   }

   @NotNull
   public final String component6() {
      return this.phoneNumber;
   }

   @NotNull
   public final String component7() {
      return this.countryCode;
   }

   @NotNull
   public final String component8() {
      return this.stateCode;
   }

   @NotNull
   public final OffsetDateTime component9() {
      return this.modifiedOn;
   }

   @Nullable
   public final UUID component10() {
      return this.accountId;
   }

   @NotNull
   public final ContactTestDataDto copy(
      @Json(name = "contactId") @NotNull UUID contactId,
      @Json(name = "boschId") @NotNull String boschId,
      @Json(name = "email") @NotNull String email,
      @Json(name = "firstName") @NotNull String firstName,
      @Json(name = "lastName") @NotNull String lastName,
      @Json(name = "phoneNumber") @NotNull String phoneNumber,
      @Json(name = "countryCode") @NotNull String countryCode,
      @Json(name = "stateCode") @NotNull String stateCode,
      @Json(name = "modifiedOn") @NotNull OffsetDateTime modifiedOn,
      @Json(name = "accountId") @Nullable UUID accountId
   ) {
      Intrinsics.checkNotNullParameter(contactId, "contactId");
      Intrinsics.checkNotNullParameter(boschId, "boschId");
      Intrinsics.checkNotNullParameter(email, "email");
      Intrinsics.checkNotNullParameter(firstName, "firstName");
      Intrinsics.checkNotNullParameter(lastName, "lastName");
      Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
      Intrinsics.checkNotNullParameter(countryCode, "countryCode");
      Intrinsics.checkNotNullParameter(stateCode, "stateCode");
      Intrinsics.checkNotNullParameter(modifiedOn, "modifiedOn");
      return new ContactTestDataDto(contactId, boschId, email, firstName, lastName, phoneNumber, countryCode, stateCode, modifiedOn, accountId);
   }

   public static ContactTestDataDto copy$default(
      ContactTestDataDto self,
      UUID contactId,
      String boschId,
      String email,
      String firstName,
      String lastName,
      String phoneNumber,
      String countryCode,
      String stateCode,
      OffsetDateTime modifiedOn,
      UUID accountId,
      int mask,
      Object marker
   ) {
      if ((mask & 1) != 0) {
         contactId = self.contactId;
      }

      if ((mask & 2) != 0) {
         boschId = self.boschId;
      }

      if ((mask & 4) != 0) {
         email = self.email;
      }

      if ((mask & 8) != 0) {
         firstName = self.firstName;
      }

      if ((mask & 16) != 0) {
         lastName = self.lastName;
      }

      if ((mask & 32) != 0) {
         phoneNumber = self.phoneNumber;
      }

      if ((mask & 64) != 0) {
         countryCode = self.countryCode;
      }

      if ((mask & 128) != 0) {
         stateCode = self.stateCode;
      }

      if ((mask & 256) != 0) {
         modifiedOn = self.modifiedOn;
      }

      if ((mask & 512) != 0) {
         accountId = self.accountId;
      }

      return self.copy(contactId, boschId, email, firstName, lastName, phoneNumber, countryCode, stateCode, modifiedOn, accountId);
   }

   @NotNull
   @Override
   public String toString() {
      return "ContactTestDataDto(contactId="
         + this.contactId
         + ", boschId="
         + this.boschId
         + ", email="
         + this.email
         + ", firstName="
         + this.firstName
         + ", lastName="
         + this.lastName
         + ", phoneNumber="
         + this.phoneNumber
         + ", countryCode="
         + this.countryCode
         + ", stateCode="
         + this.stateCode
         + ", modifiedOn="
         + this.modifiedOn
         + ", accountId="
         + this.accountId
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.contactId.hashCode();
      result = result * 31 + this.boschId.hashCode();
      result = result * 31 + this.email.hashCode();
      result = result * 31 + this.firstName.hashCode();
      result = result * 31 + this.lastName.hashCode();
      result = result * 31 + this.phoneNumber.hashCode();
      result = result * 31 + this.countryCode.hashCode();
      result = result * 31 + this.stateCode.hashCode();
      result = result * 31 + this.modifiedOn.hashCode();
      return result * 31 + (this.accountId == null ? 0 : this.accountId.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ContactTestDataDto otherContactTestDataDto)) {
         return false;
      } else if (!Intrinsics.areEqual(this.contactId, otherContactTestDataDto.contactId)) {
         return false;
      } else if (!Intrinsics.areEqual(this.boschId, otherContactTestDataDto.boschId)) {
         return false;
      } else if (!Intrinsics.areEqual(this.email, otherContactTestDataDto.email)) {
         return false;
      } else if (!Intrinsics.areEqual(this.firstName, otherContactTestDataDto.firstName)) {
         return false;
      } else if (!Intrinsics.areEqual(this.lastName, otherContactTestDataDto.lastName)) {
         return false;
      } else if (!Intrinsics.areEqual(this.phoneNumber, otherContactTestDataDto.phoneNumber)) {
         return false;
      } else if (!Intrinsics.areEqual(this.countryCode, otherContactTestDataDto.countryCode)) {
         return false;
      } else if (!Intrinsics.areEqual(this.stateCode, otherContactTestDataDto.stateCode)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.modifiedOn, otherContactTestDataDto.modifiedOn) ? false : Intrinsics.areEqual(this.accountId, otherContactTestDataDto.accountId);
      }
   }
}
