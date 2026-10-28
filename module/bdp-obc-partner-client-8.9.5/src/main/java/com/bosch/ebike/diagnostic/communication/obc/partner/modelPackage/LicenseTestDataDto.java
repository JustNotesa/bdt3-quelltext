package com.bosch.ebike.diagnostic.communication.obc.partner.modelPackage;

import com.squareup.moshi.Json;
import java.time.OffsetDateTime;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0001\u0010\b\u001a\u00020\t\u0012\b\b\u0001\u0010\n\u001a\u00020\t\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\tH\u00c6\u0003J\t\u0010\u001c\u001a\u00020\tH\u00c6\u0003J\t\u0010\u001d\u001a\u00020\u0003H\u00c6\u0003JO\u0010\u001e\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u00052\b\b\u0003\u0010\u0007\u001a\u00020\u00052\b\b\u0003\u0010\b\u001a\u00020\t2\b\b\u0003\u0010\n\u001a\u00020\t2\b\b\u0003\u0010\u000b\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\"\u001a\u00020#H\u00d6\u0001J\t\u0010$\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u000b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\n\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010\u00a8\u0006%",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/LicenseTestDataDto;",
         "",
         "licenseId",
         "Ljava/util/UUID;",
         "systemIdentifier",
         "",
         "deviceName",
         "contactEmail",
         "firstAssigned",
         "Ljava/time/OffsetDateTime;",
         "lastUsed",
         "accountId",
         "(Ljava/util/UUID;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/OffsetDateTime;Ljava/time/OffsetDateTime;Ljava/util/UUID;)V",
         "getAccountId",
         "()Ljava/util/UUID;",
         "getContactEmail",
         "()Ljava/lang/String;",
         "getDeviceName",
         "getFirstAssigned",
         "()Ljava/time/OffsetDateTime;",
         "getLastUsed",
         "getLicenseId",
         "getSystemIdentifier",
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
public final class LicenseTestDataDto {
   @NotNull
   private final UUID licenseId;
   @NotNull
   private final String systemIdentifier;
   @NotNull
   private final String deviceName;
   @NotNull
   private final String contactEmail;
   @NotNull
   private final OffsetDateTime firstAssigned;
   @NotNull
   private final OffsetDateTime lastUsed;
   @NotNull
   private final UUID accountId;

   public LicenseTestDataDto(
      @Json(name = "licenseId") @NotNull UUID licenseId,
      @Json(name = "systemIdentifier") @NotNull String systemIdentifier,
      @Json(name = "deviceName") @NotNull String deviceName,
      @Json(name = "contactEmail") @NotNull String contactEmail,
      @Json(name = "firstAssigned") @NotNull OffsetDateTime firstAssigned,
      @Json(name = "lastUsed") @NotNull OffsetDateTime lastUsed,
      @Json(name = "accountId") @NotNull UUID accountId
   ) {
      super();
      Intrinsics.checkNotNullParameter(licenseId, "licenseId");
      Intrinsics.checkNotNullParameter(systemIdentifier, "systemIdentifier");
      Intrinsics.checkNotNullParameter(deviceName, "deviceName");
      Intrinsics.checkNotNullParameter(contactEmail, "contactEmail");
      Intrinsics.checkNotNullParameter(firstAssigned, "firstAssigned");
      Intrinsics.checkNotNullParameter(lastUsed, "lastUsed");
      Intrinsics.checkNotNullParameter(accountId, "accountId");
      this.licenseId = licenseId;
      this.systemIdentifier = systemIdentifier;
      this.deviceName = deviceName;
      this.contactEmail = contactEmail;
      this.firstAssigned = firstAssigned;
      this.lastUsed = lastUsed;
      this.accountId = accountId;
   }

   @NotNull
   public final UUID getLicenseId() {
      return this.licenseId;
   }

   @NotNull
   public final String getSystemIdentifier() {
      return this.systemIdentifier;
   }

   @NotNull
   public final String getDeviceName() {
      return this.deviceName;
   }

   @NotNull
   public final String getContactEmail() {
      return this.contactEmail;
   }

   @NotNull
   public final OffsetDateTime getFirstAssigned() {
      return this.firstAssigned;
   }

   @NotNull
   public final OffsetDateTime getLastUsed() {
      return this.lastUsed;
   }

   @NotNull
   public final UUID getAccountId() {
      return this.accountId;
   }

   @NotNull
   public final UUID component1() {
      return this.licenseId;
   }

   @NotNull
   public final String component2() {
      return this.systemIdentifier;
   }

   @NotNull
   public final String component3() {
      return this.deviceName;
   }

   @NotNull
   public final String component4() {
      return this.contactEmail;
   }

   @NotNull
   public final OffsetDateTime component5() {
      return this.firstAssigned;
   }

   @NotNull
   public final OffsetDateTime component6() {
      return this.lastUsed;
   }

   @NotNull
   public final UUID component7() {
      return this.accountId;
   }

   @NotNull
   public final LicenseTestDataDto copy(
      @Json(name = "licenseId") @NotNull UUID licenseId,
      @Json(name = "systemIdentifier") @NotNull String systemIdentifier,
      @Json(name = "deviceName") @NotNull String deviceName,
      @Json(name = "contactEmail") @NotNull String contactEmail,
      @Json(name = "firstAssigned") @NotNull OffsetDateTime firstAssigned,
      @Json(name = "lastUsed") @NotNull OffsetDateTime lastUsed,
      @Json(name = "accountId") @NotNull UUID accountId
   ) {
      Intrinsics.checkNotNullParameter(licenseId, "licenseId");
      Intrinsics.checkNotNullParameter(systemIdentifier, "systemIdentifier");
      Intrinsics.checkNotNullParameter(deviceName, "deviceName");
      Intrinsics.checkNotNullParameter(contactEmail, "contactEmail");
      Intrinsics.checkNotNullParameter(firstAssigned, "firstAssigned");
      Intrinsics.checkNotNullParameter(lastUsed, "lastUsed");
      Intrinsics.checkNotNullParameter(accountId, "accountId");
      return new LicenseTestDataDto(licenseId, systemIdentifier, deviceName, contactEmail, firstAssigned, lastUsed, accountId);
   }

   public static LicenseTestDataDto copy$default(
      LicenseTestDataDto var0, UUID var1, String var2, String var3, String var4, OffsetDateTime var5, OffsetDateTime var6, UUID var7, int var8, Object var9
   ) {
      if ((var8 & 1) != 0) {
         var1 = var0.licenseId;
      }

      if ((var8 & 2) != 0) {
         var2 = var0.systemIdentifier;
      }

      if ((var8 & 4) != 0) {
         var3 = var0.deviceName;
      }

      if ((var8 & 8) != 0) {
         var4 = var0.contactEmail;
      }

      if ((var8 & 16) != 0) {
         var5 = var0.firstAssigned;
      }

      if ((var8 & 32) != 0) {
         var6 = var0.lastUsed;
      }

      if ((var8 & 64) != 0) {
         var7 = var0.accountId;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6, var7);
   }

   @NotNull
   @Override
   public String toString() {
      return "LicenseTestDataDto(licenseId="
         + this.licenseId
         + ", systemIdentifier="
         + this.systemIdentifier
         + ", deviceName="
         + this.deviceName
         + ", contactEmail="
         + this.contactEmail
         + ", firstAssigned="
         + this.firstAssigned
         + ", lastUsed="
         + this.lastUsed
         + ", accountId="
         + this.accountId
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.licenseId.hashCode();
      result = result * 31 + this.systemIdentifier.hashCode();
      result = result * 31 + this.deviceName.hashCode();
      result = result * 31 + this.contactEmail.hashCode();
      result = result * 31 + this.firstAssigned.hashCode();
      result = result * 31 + this.lastUsed.hashCode();
      return result * 31 + this.accountId.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof LicenseTestDataDto var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.licenseId, var2.licenseId)) {
         return false;
      } else if (!Intrinsics.areEqual(this.systemIdentifier, var2.systemIdentifier)) {
         return false;
      } else if (!Intrinsics.areEqual(this.deviceName, var2.deviceName)) {
         return false;
      } else if (!Intrinsics.areEqual(this.contactEmail, var2.contactEmail)) {
         return false;
      } else if (!Intrinsics.areEqual(this.firstAssigned, var2.firstAssigned)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.lastUsed, var2.lastUsed) ? false : Intrinsics.areEqual(this.accountId, var2.accountId);
      }
   }
}
