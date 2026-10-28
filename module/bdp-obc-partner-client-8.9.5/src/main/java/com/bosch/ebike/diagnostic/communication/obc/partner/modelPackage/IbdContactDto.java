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
   d1 = "\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001-Bg\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0001\u0010\b\u001a\u00020\t\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\u0002\u0010\u000fJ\t\u0010\u001d\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010 \u001a\u00020\u0007H\u00c6\u0003J\t\u0010!\u001a\u00020\tH\u00c6\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u000eH\u00c6\u0003Jk\u0010&\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u00072\b\b\u0003\u0010\b\u001a\u00020\t2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u000eH\u00c6\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010*\u001a\u00020+H\u00d6\u0001J\t\u0010,\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c\u00a8\u0006.",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/IbdContactDto;",
         "",
         "boschId",
         "",
         "email",
         "lastName",
         "stateCode",
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/IbdContactDto$StateCode;",
         "modifiedOn",
         "Ljava/time/OffsetDateTime;",
         "firstName",
         "phoneNumber",
         "countryCode",
         "accountId",
         "Ljava/util/UUID;",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/IbdContactDto$StateCode;Ljava/time/OffsetDateTime;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/UUID;)V",
         "getAccountId",
         "()Ljava/util/UUID;",
         "getBoschId",
         "()Ljava/lang/String;",
         "getCountryCode",
         "getEmail",
         "getFirstName",
         "getLastName",
         "getModifiedOn",
         "()Ljava/time/OffsetDateTime;",
         "getPhoneNumber",
         "getStateCode",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/IbdContactDto$StateCode;",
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
         "StateCode",
         "bdp-obc-partner-client"
   }
)
public final class IbdContactDto {
   @NotNull
   private final String boschId;
   @NotNull
   private final String email;
   @NotNull
   private final String lastName;
   @NotNull
   private final IbdContactDto.StateCode stateCode;
   @NotNull
   private final OffsetDateTime modifiedOn;
   @Nullable
   private final String firstName;
   @Nullable
   private final String phoneNumber;
   @Nullable
   private final String countryCode;
   @Nullable
   private final UUID accountId;

   public IbdContactDto(
      @Json(name = "boschId") @NotNull String boschId,
      @Json(name = "email") @NotNull String email,
      @Json(name = "lastName") @NotNull String lastName,
      @Json(name = "stateCode") @NotNull IbdContactDto.StateCode stateCode,
      @Json(name = "modifiedOn") @NotNull OffsetDateTime modifiedOn,
      @Json(name = "firstName") @Nullable String firstName,
      @Json(name = "phoneNumber") @Nullable String phoneNumber,
      @Json(name = "countryCode") @Nullable String countryCode,
      @Json(name = "accountId") @Nullable UUID accountId
   ) {
      super();
      Intrinsics.checkNotNullParameter(boschId, "boschId");
      Intrinsics.checkNotNullParameter(email, "email");
      Intrinsics.checkNotNullParameter(lastName, "lastName");
      Intrinsics.checkNotNullParameter(stateCode, "stateCode");
      Intrinsics.checkNotNullParameter(modifiedOn, "modifiedOn");
      this.boschId = boschId;
      this.email = email;
      this.lastName = lastName;
      this.stateCode = stateCode;
      this.modifiedOn = modifiedOn;
      this.firstName = firstName;
      this.phoneNumber = phoneNumber;
      this.countryCode = countryCode;
      this.accountId = accountId;
   }

   public IbdContactDto(
      String var1,
      String var2,
      String var3,
      IbdContactDto.StateCode var4,
      OffsetDateTime var5,
      String var6,
      String var7,
      String var8,
      UUID var9,
      int var10,
      DefaultConstructorMarker var11
   ) {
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

   @NotNull
   public final String getBoschId() {
      return this.boschId;
   }

   @NotNull
   public final String getEmail() {
      return this.email;
   }

   @NotNull
   public final String getLastName() {
      return this.lastName;
   }

   @NotNull
   public final IbdContactDto.StateCode getStateCode() {
      return this.stateCode;
   }

   @NotNull
   public final OffsetDateTime getModifiedOn() {
      return this.modifiedOn;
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
   public final UUID getAccountId() {
      return this.accountId;
   }

   @NotNull
   public final String component1() {
      return this.boschId;
   }

   @NotNull
   public final String component2() {
      return this.email;
   }

   @NotNull
   public final String component3() {
      return this.lastName;
   }

   @NotNull
   public final IbdContactDto.StateCode component4() {
      return this.stateCode;
   }

   @NotNull
   public final OffsetDateTime component5() {
      return this.modifiedOn;
   }

   @Nullable
   public final String component6() {
      return this.firstName;
   }

   @Nullable
   public final String component7() {
      return this.phoneNumber;
   }

   @Nullable
   public final String component8() {
      return this.countryCode;
   }

   @Nullable
   public final UUID component9() {
      return this.accountId;
   }

   @NotNull
   public final IbdContactDto copy(
      @Json(name = "boschId") @NotNull String boschId,
      @Json(name = "email") @NotNull String email,
      @Json(name = "lastName") @NotNull String lastName,
      @Json(name = "stateCode") @NotNull IbdContactDto.StateCode stateCode,
      @Json(name = "modifiedOn") @NotNull OffsetDateTime modifiedOn,
      @Json(name = "firstName") @Nullable String firstName,
      @Json(name = "phoneNumber") @Nullable String phoneNumber,
      @Json(name = "countryCode") @Nullable String countryCode,
      @Json(name = "accountId") @Nullable UUID accountId
   ) {
      Intrinsics.checkNotNullParameter(boschId, "boschId");
      Intrinsics.checkNotNullParameter(email, "email");
      Intrinsics.checkNotNullParameter(lastName, "lastName");
      Intrinsics.checkNotNullParameter(stateCode, "stateCode");
      Intrinsics.checkNotNullParameter(modifiedOn, "modifiedOn");
      return new IbdContactDto(boschId, email, lastName, stateCode, modifiedOn, firstName, phoneNumber, countryCode, accountId);
   }

   public static IbdContactDto copy$default(
      IbdContactDto var0,
      String var1,
      String var2,
      String var3,
      IbdContactDto.StateCode var4,
      OffsetDateTime var5,
      String var6,
      String var7,
      String var8,
      UUID var9,
      int var10,
      Object var11
   ) {
      if ((var10 & 1) != 0) {
         var1 = var0.boschId;
      }

      if ((var10 & 2) != 0) {
         var2 = var0.email;
      }

      if ((var10 & 4) != 0) {
         var3 = var0.lastName;
      }

      if ((var10 & 8) != 0) {
         var4 = var0.stateCode;
      }

      if ((var10 & 16) != 0) {
         var5 = var0.modifiedOn;
      }

      if ((var10 & 32) != 0) {
         var6 = var0.firstName;
      }

      if ((var10 & 64) != 0) {
         var7 = var0.phoneNumber;
      }

      if ((var10 & 128) != 0) {
         var8 = var0.countryCode;
      }

      if ((var10 & 256) != 0) {
         var9 = var0.accountId;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   @NotNull
   @Override
   public String toString() {
      return "IbdContactDto(boschId="
         + this.boschId
         + ", email="
         + this.email
         + ", lastName="
         + this.lastName
         + ", stateCode="
         + this.stateCode
         + ", modifiedOn="
         + this.modifiedOn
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
      int result = this.boschId.hashCode();
      result = result * 31 + this.email.hashCode();
      result = result * 31 + this.lastName.hashCode();
      result = result * 31 + this.stateCode.hashCode();
      result = result * 31 + this.modifiedOn.hashCode();
      result = result * 31 + (this.firstName == null ? 0 : this.firstName.hashCode());
      result = result * 31 + (this.phoneNumber == null ? 0 : this.phoneNumber.hashCode());
      result = result * 31 + (this.countryCode == null ? 0 : this.countryCode.hashCode());
      return result * 31 + (this.accountId == null ? 0 : this.accountId.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof IbdContactDto var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.boschId, var2.boschId)) {
         return false;
      } else if (!Intrinsics.areEqual(this.email, var2.email)) {
         return false;
      } else if (!Intrinsics.areEqual(this.lastName, var2.lastName)) {
         return false;
      } else if (this.stateCode != var2.stateCode) {
         return false;
      } else if (!Intrinsics.areEqual(this.modifiedOn, var2.modifiedOn)) {
         return false;
      } else if (!Intrinsics.areEqual(this.firstName, var2.firstName)) {
         return false;
      } else if (!Intrinsics.areEqual(this.phoneNumber, var2.phoneNumber)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.countryCode, var2.countryCode) ? false : Intrinsics.areEqual(this.accountId, var2.accountId);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\t",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/IbdContactDto$StateCode;",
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
      private static final IbdContactDto.StateCode[] $VALUES = $values();

      StateCode(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final IbdContactDto.StateCode[] $values() {
         return new IbdContactDto.StateCode[]{aCTIVE, iNACTIVE};
      }
   }
}
