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
   d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b$\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B}\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0001\u0010\b\u001a\u00020\u0003\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u000eJ\t\u0010\u001b\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010\u001e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010 \u001a\u00020\u0003H\u00c6\u0003J\t\u0010!\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\"\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0081\u0001\u0010&\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u00032\b\b\u0003\u0010\u0007\u001a\u00020\u00032\b\b\u0003\u0010\b\u001a\u00020\u00032\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010*\u001a\u00020+H\u00d6\u0001J\t\u0010,\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0010\u00a8\u0006-",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/IbdContactPutDto;",
         "",
         "contactId",
         "",
         "globalBoschId",
         "lastName",
         "stateCode",
         "modifiedOn",
         "eidpId",
         "eIdpId",
         "firstName",
         "phoneNumber",
         "countryCode",
         "accountId",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V",
         "getAccountId",
         "()Ljava/lang/String;",
         "getContactId",
         "getCountryCode",
         "getEIdpId",
         "getEidpId",
         "getFirstName",
         "getGlobalBoschId",
         "getLastName",
         "getModifiedOn",
         "getPhoneNumber",
         "getStateCode",
         "component1",
         "component10",
         "component11",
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
public final class IbdContactPutDto {
   @NotNull
   private final String contactId;
   @NotNull
   private final String globalBoschId;
   @NotNull
   private final String lastName;
   @NotNull
   private final String stateCode;
   @NotNull
   private final String modifiedOn;
   @NotNull
   private final String eidpId;
   @Nullable
   private final String eIdpId;
   @Nullable
   private final String firstName;
   @Nullable
   private final String phoneNumber;
   @Nullable
   private final String countryCode;
   @Nullable
   private final String accountId;

   public IbdContactPutDto(
      @Json(name = "contactId") @NotNull String contactId,
      @Json(name = "globalBoschId") @NotNull String globalBoschId,
      @Json(name = "lastName") @NotNull String lastName,
      @Json(name = "stateCode") @NotNull String stateCode,
      @Json(name = "modifiedOn") @NotNull String modifiedOn,
      @Json(name = "eidpId") @NotNull String eidpId,
      @Json(name = "eIdpId") @Nullable String eIdpId,
      @Json(name = "firstName") @Nullable String firstName,
      @Json(name = "phoneNumber") @Nullable String phoneNumber,
      @Json(name = "countryCode") @Nullable String countryCode,
      @Json(name = "accountId") @Nullable String accountId
   ) {
      super();
      Intrinsics.checkNotNullParameter(contactId, "contactId");
      Intrinsics.checkNotNullParameter(globalBoschId, "globalBoschId");
      Intrinsics.checkNotNullParameter(lastName, "lastName");
      Intrinsics.checkNotNullParameter(stateCode, "stateCode");
      Intrinsics.checkNotNullParameter(modifiedOn, "modifiedOn");
      Intrinsics.checkNotNullParameter(eidpId, "eidpId");
      this.contactId = contactId;
      this.globalBoschId = globalBoschId;
      this.lastName = lastName;
      this.stateCode = stateCode;
      this.modifiedOn = modifiedOn;
      this.eidpId = eidpId;
      this.eIdpId = eIdpId;
      this.firstName = firstName;
      this.phoneNumber = phoneNumber;
      this.countryCode = countryCode;
      this.accountId = accountId;
   }

   public IbdContactPutDto(
      String contactId,
      String globalBoschId,
      String lastName,
      String stateCode,
      String modifiedOn,
      String eidpId,
      String eIdpId,
      String firstName,
      String phoneNumber,
      String countryCode,
      String accountId,
      int mask,
      DefaultConstructorMarker marker
   ) {
      this(
         contactId,
         globalBoschId,
         lastName,
         stateCode,
         modifiedOn,
         eidpId,
         (String)((mask & 64) != 0 ? null : eIdpId),
         (String)((mask & 128) != 0 ? null : firstName),
         (String)((mask & 256) != 0 ? null : phoneNumber),
         (String)((mask & 512) != 0 ? null : countryCode),
         (String)((mask & 1024) != 0 ? null : accountId)
      );
   }

   @NotNull
   public final String getContactId() {
      return this.contactId;
   }

   @NotNull
   public final String getGlobalBoschId() {
      return this.globalBoschId;
   }

   @NotNull
   public final String getLastName() {
      return this.lastName;
   }

   @NotNull
   public final String getStateCode() {
      return this.stateCode;
   }

   @NotNull
   public final String getModifiedOn() {
      return this.modifiedOn;
   }

   @NotNull
   public final String getEidpId() {
      return this.eidpId;
   }

   @Nullable
   public final String getEIdpId() {
      return this.eIdpId;
   }

   @Nullable
   public final String getFirstName() {
      return this.firstName;
   }

   @Nullable
   public final String getPhoneNumber() {
      return this.phoneNumber;
   }

   @Nullable
   public final String getCountryCode() {
      return this.countryCode;
   }

   @Nullable
   public final String getAccountId() {
      return this.accountId;
   }

   @NotNull
   public final String component1() {
      return this.contactId;
   }

   @NotNull
   public final String component2() {
      return this.globalBoschId;
   }

   @NotNull
   public final String component3() {
      return this.lastName;
   }

   @NotNull
   public final String component4() {
      return this.stateCode;
   }

   @NotNull
   public final String component5() {
      return this.modifiedOn;
   }

   @NotNull
   public final String component6() {
      return this.eidpId;
   }

   @Nullable
   public final String component7() {
      return this.eIdpId;
   }

   @Nullable
   public final String component8() {
      return this.firstName;
   }

   @Nullable
   public final String component9() {
      return this.phoneNumber;
   }

   @Nullable
   public final String component10() {
      return this.countryCode;
   }

   @Nullable
   public final String component11() {
      return this.accountId;
   }

   @NotNull
   public final IbdContactPutDto copy(
      @Json(name = "contactId") @NotNull String contactId,
      @Json(name = "globalBoschId") @NotNull String globalBoschId,
      @Json(name = "lastName") @NotNull String lastName,
      @Json(name = "stateCode") @NotNull String stateCode,
      @Json(name = "modifiedOn") @NotNull String modifiedOn,
      @Json(name = "eidpId") @NotNull String eidpId,
      @Json(name = "eIdpId") @Nullable String eIdpId,
      @Json(name = "firstName") @Nullable String firstName,
      @Json(name = "phoneNumber") @Nullable String phoneNumber,
      @Json(name = "countryCode") @Nullable String countryCode,
      @Json(name = "accountId") @Nullable String accountId
   ) {
      Intrinsics.checkNotNullParameter(contactId, "contactId");
      Intrinsics.checkNotNullParameter(globalBoschId, "globalBoschId");
      Intrinsics.checkNotNullParameter(lastName, "lastName");
      Intrinsics.checkNotNullParameter(stateCode, "stateCode");
      Intrinsics.checkNotNullParameter(modifiedOn, "modifiedOn");
      Intrinsics.checkNotNullParameter(eidpId, "eidpId");
      return new IbdContactPutDto(contactId, globalBoschId, lastName, stateCode, modifiedOn, eidpId, eIdpId, firstName, phoneNumber, countryCode, accountId);
   }

   public static IbdContactPutDto copy$default(
      IbdContactPutDto instance,
      String contactId,
      String globalBoschId,
      String lastName,
      String stateCode,
      String modifiedOn,
      String eidpId,
      String eIdpId,
      String firstName,
      String phoneNumber,
      String countryCode,
      String accountId,
      int mask,
      Object marker
   ) {
      if ((mask & 1) != 0) {
         contactId = instance.contactId;
      }

      if ((mask & 2) != 0) {
         globalBoschId = instance.globalBoschId;
      }

      if ((mask & 4) != 0) {
         lastName = instance.lastName;
      }

      if ((mask & 8) != 0) {
         stateCode = instance.stateCode;
      }

      if ((mask & 16) != 0) {
         modifiedOn = instance.modifiedOn;
      }

      if ((mask & 32) != 0) {
         eidpId = instance.eidpId;
      }

      if ((mask & 64) != 0) {
         eIdpId = instance.eIdpId;
      }

      if ((mask & 128) != 0) {
         firstName = instance.firstName;
      }

      if ((mask & 256) != 0) {
         phoneNumber = instance.phoneNumber;
      }

      if ((mask & 512) != 0) {
         countryCode = instance.countryCode;
      }

      if ((mask & 1024) != 0) {
         accountId = instance.accountId;
      }

      return instance.copy(contactId, globalBoschId, lastName, stateCode, modifiedOn, eidpId, eIdpId, firstName, phoneNumber, countryCode, accountId);
   }

   @NotNull
   @Override
   public String toString() {
      return "IbdContactPutDto(contactId="
         + this.contactId
         + ", globalBoschId="
         + this.globalBoschId
         + ", lastName="
         + this.lastName
         + ", stateCode="
         + this.stateCode
         + ", modifiedOn="
         + this.modifiedOn
         + ", eidpId="
         + this.eidpId
         + ", eIdpId="
         + this.eIdpId
         + ", firstName="
         + this.firstName
         + ", phoneNumber="
         + this.phoneNumber
         + ", countryCode="
         + this.countryCode
         + ", accountId="
         + this.accountId
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.contactId.hashCode();
      result = result * 31 + this.globalBoschId.hashCode();
      result = result * 31 + this.lastName.hashCode();
      result = result * 31 + this.stateCode.hashCode();
      result = result * 31 + this.modifiedOn.hashCode();
      result = result * 31 + this.eidpId.hashCode();
      result = result * 31 + (this.eIdpId == null ? 0 : this.eIdpId.hashCode());
      result = result * 31 + (this.firstName == null ? 0 : this.firstName.hashCode());
      result = result * 31 + (this.phoneNumber == null ? 0 : this.phoneNumber.hashCode());
      result = result * 31 + (this.countryCode == null ? 0 : this.countryCode.hashCode());
      return result * 31 + (this.accountId == null ? 0 : this.accountId.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof IbdContactPutDto otherIbdContactPutDto)) {
         return false;
      } else if (!Intrinsics.areEqual(this.contactId, otherIbdContactPutDto.contactId)) {
         return false;
      } else if (!Intrinsics.areEqual(this.globalBoschId, otherIbdContactPutDto.globalBoschId)) {
         return false;
      } else if (!Intrinsics.areEqual(this.lastName, otherIbdContactPutDto.lastName)) {
         return false;
      } else if (!Intrinsics.areEqual(this.stateCode, otherIbdContactPutDto.stateCode)) {
         return false;
      } else if (!Intrinsics.areEqual(this.modifiedOn, otherIbdContactPutDto.modifiedOn)) {
         return false;
      } else if (!Intrinsics.areEqual(this.eidpId, otherIbdContactPutDto.eidpId)) {
         return false;
      } else if (!Intrinsics.areEqual(this.eIdpId, otherIbdContactPutDto.eIdpId)) {
         return false;
      } else if (!Intrinsics.areEqual(this.firstName, otherIbdContactPutDto.firstName)) {
         return false;
      } else if (!Intrinsics.areEqual(this.phoneNumber, otherIbdContactPutDto.phoneNumber)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.countryCode, otherIbdContactPutDto.countryCode) ? false : Intrinsics.areEqual(this.accountId, otherIbdContactPutDto.accountId);
      }
   }
}
