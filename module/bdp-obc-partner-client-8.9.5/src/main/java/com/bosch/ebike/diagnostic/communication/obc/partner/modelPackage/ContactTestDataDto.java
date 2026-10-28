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
      UUID var1,
      String var2,
      String var3,
      String var4,
      String var5,
      String var6,
      String var7,
      String var8,
      OffsetDateTime var9,
      UUID var10,
      int var11,
      DefaultConstructorMarker var12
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
         (UUID)((var11 & 512) != 0 ? null : var10)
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
      ContactTestDataDto var0,
      UUID var1,
      String var2,
      String var3,
      String var4,
      String var5,
      String var6,
      String var7,
      String var8,
      OffsetDateTime var9,
      UUID var10,
      int var11,
      Object var12
   ) {
      if ((var11 & 1) != 0) {
         var1 = var0.contactId;
      }

      if ((var11 & 2) != 0) {
         var2 = var0.boschId;
      }

      if ((var11 & 4) != 0) {
         var3 = var0.email;
      }

      if ((var11 & 8) != 0) {
         var4 = var0.firstName;
      }

      if ((var11 & 16) != 0) {
         var5 = var0.lastName;
      }

      if ((var11 & 32) != 0) {
         var6 = var0.phoneNumber;
      }

      if ((var11 & 64) != 0) {
         var7 = var0.countryCode;
      }

      if ((var11 & 128) != 0) {
         var8 = var0.stateCode;
      }

      if ((var11 & 256) != 0) {
         var9 = var0.modifiedOn;
      }

      if ((var11 & 512) != 0) {
         var10 = var0.accountId;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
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
      } else if (!(other instanceof ContactTestDataDto var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.contactId, var2.contactId)) {
         return false;
      } else if (!Intrinsics.areEqual(this.boschId, var2.boschId)) {
         return false;
      } else if (!Intrinsics.areEqual(this.email, var2.email)) {
         return false;
      } else if (!Intrinsics.areEqual(this.firstName, var2.firstName)) {
         return false;
      } else if (!Intrinsics.areEqual(this.lastName, var2.lastName)) {
         return false;
      } else if (!Intrinsics.areEqual(this.phoneNumber, var2.phoneNumber)) {
         return false;
      } else if (!Intrinsics.areEqual(this.countryCode, var2.countryCode)) {
         return false;
      } else if (!Intrinsics.areEqual(this.stateCode, var2.stateCode)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.modifiedOn, var2.modifiedOn) ? false : Intrinsics.areEqual(this.accountId, var2.accountId);
      }
   }
}
