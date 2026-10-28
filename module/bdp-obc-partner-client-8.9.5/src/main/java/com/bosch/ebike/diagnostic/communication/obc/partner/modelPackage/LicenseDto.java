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
   d1 = "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0007\u001a\u00020\b\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\bH\u00c6\u0003J\t\u0010\u0019\u001a\u00020\bH\u00c6\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003JG\u0010\u001b\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u00052\b\b\u0003\u0010\u0007\u001a\u00020\b2\b\b\u0003\u0010\t\u001a\u00020\b2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001f\u001a\u00020 H\u00d6\u0001J\t\u0010!\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\t\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014\u00a8\u0006\"",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/LicenseDto;",
         "",
         "licenseIdentifier",
         "Ljava/util/UUID;",
         "deviceFingerprint",
         "",
         "contactEmail",
         "firstAssigned",
         "Ljava/time/OffsetDateTime;",
         "lastUsed",
         "deviceName",
         "(Ljava/util/UUID;Ljava/lang/String;Ljava/lang/String;Ljava/time/OffsetDateTime;Ljava/time/OffsetDateTime;Ljava/lang/String;)V",
         "getContactEmail",
         "()Ljava/lang/String;",
         "getDeviceFingerprint",
         "getDeviceName",
         "getFirstAssigned",
         "()Ljava/time/OffsetDateTime;",
         "getLastUsed",
         "getLicenseIdentifier",
         "()Ljava/util/UUID;",
         "component1",
         "component2",
         "component3",
         "component4",
         "component5",
         "component6",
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
public final class LicenseDto {
   @NotNull
   private final UUID licenseIdentifier;
   @NotNull
   private final String deviceFingerprint;
   @NotNull
   private final String contactEmail;
   @NotNull
   private final OffsetDateTime firstAssigned;
   @NotNull
   private final OffsetDateTime lastUsed;
   @Nullable
   private final String deviceName;

   public LicenseDto(
      @Json(name = "licenseIdentifier") @NotNull UUID licenseIdentifier,
      @Json(name = "deviceFingerprint") @NotNull String deviceFingerprint,
      @Json(name = "contactEmail") @NotNull String contactEmail,
      @Json(name = "firstAssigned") @NotNull OffsetDateTime firstAssigned,
      @Json(name = "lastUsed") @NotNull OffsetDateTime lastUsed,
      @Json(name = "deviceName") @Nullable String deviceName
   ) {
      super();
      Intrinsics.checkNotNullParameter(licenseIdentifier, "licenseIdentifier");
      Intrinsics.checkNotNullParameter(deviceFingerprint, "deviceFingerprint");
      Intrinsics.checkNotNullParameter(contactEmail, "contactEmail");
      Intrinsics.checkNotNullParameter(firstAssigned, "firstAssigned");
      Intrinsics.checkNotNullParameter(lastUsed, "lastUsed");
      this.licenseIdentifier = licenseIdentifier;
      this.deviceFingerprint = deviceFingerprint;
      this.contactEmail = contactEmail;
      this.firstAssigned = firstAssigned;
      this.lastUsed = lastUsed;
      this.deviceName = deviceName;
   }

   public LicenseDto(UUID var1, String var2, String var3, OffsetDateTime var4, OffsetDateTime var5, String var6, int var7, DefaultConstructorMarker var8) {
      this(
         var1,
         var2,
         var3,
         var4,
         var5,
         (String)((var7 & 32) != 0 ? null : var6)
      );
   }

   @NotNull
   public final UUID getLicenseIdentifier() {
      return this.licenseIdentifier;
   }

   @NotNull
   public final String getDeviceFingerprint() {
      return this.deviceFingerprint;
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

   @Nullable
   public final String getDeviceName() {
      return this.deviceName;
   }

   @NotNull
   public final UUID component1() {
      return this.licenseIdentifier;
   }

   @NotNull
   public final String component2() {
      return this.deviceFingerprint;
   }

   @NotNull
   public final String component3() {
      return this.contactEmail;
   }

   @NotNull
   public final OffsetDateTime component4() {
      return this.firstAssigned;
   }

   @NotNull
   public final OffsetDateTime component5() {
      return this.lastUsed;
   }

   @Nullable
   public final String component6() {
      return this.deviceName;
   }

   @NotNull
   public final LicenseDto copy(
      @Json(name = "licenseIdentifier") @NotNull UUID licenseIdentifier,
      @Json(name = "deviceFingerprint") @NotNull String deviceFingerprint,
      @Json(name = "contactEmail") @NotNull String contactEmail,
      @Json(name = "firstAssigned") @NotNull OffsetDateTime firstAssigned,
      @Json(name = "lastUsed") @NotNull OffsetDateTime lastUsed,
      @Json(name = "deviceName") @Nullable String deviceName
   ) {
      Intrinsics.checkNotNullParameter(licenseIdentifier, "licenseIdentifier");
      Intrinsics.checkNotNullParameter(deviceFingerprint, "deviceFingerprint");
      Intrinsics.checkNotNullParameter(contactEmail, "contactEmail");
      Intrinsics.checkNotNullParameter(firstAssigned, "firstAssigned");
      Intrinsics.checkNotNullParameter(lastUsed, "lastUsed");
      return new LicenseDto(licenseIdentifier, deviceFingerprint, contactEmail, firstAssigned, lastUsed, deviceName);
   }

   public static LicenseDto copy$default(
      LicenseDto var0, UUID var1, String var2, String var3, OffsetDateTime var4, OffsetDateTime var5, String var6, int var7, Object var8
   ) {
      if ((var7 & 1) != 0) {
         var1 = var0.licenseIdentifier;
      }

      if ((var7 & 2) != 0) {
         var2 = var0.deviceFingerprint;
      }

      if ((var7 & 4) != 0) {
         var3 = var0.contactEmail;
      }

      if ((var7 & 8) != 0) {
         var4 = var0.firstAssigned;
      }

      if ((var7 & 16) != 0) {
         var5 = var0.lastUsed;
      }

      if ((var7 & 32) != 0) {
         var6 = var0.deviceName;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6);
   }

   @NotNull
   @Override
   public String toString() {
      return "LicenseDto(licenseIdentifier="
         + this.licenseIdentifier
         + ", deviceFingerprint="
         + this.deviceFingerprint
         + ", contactEmail="
         + this.contactEmail
         + ", firstAssigned="
         + this.firstAssigned
         + ", lastUsed="
         + this.lastUsed
         + ", deviceName="
         + this.deviceName
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.licenseIdentifier.hashCode();
      result = result * 31 + this.deviceFingerprint.hashCode();
      result = result * 31 + this.contactEmail.hashCode();
      result = result * 31 + this.firstAssigned.hashCode();
      result = result * 31 + this.lastUsed.hashCode();
      return result * 31 + (this.deviceName == null ? 0 : this.deviceName.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof LicenseDto var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.licenseIdentifier, var2.licenseIdentifier)) {
         return false;
      } else if (!Intrinsics.areEqual(this.deviceFingerprint, var2.deviceFingerprint)) {
         return false;
      } else if (!Intrinsics.areEqual(this.contactEmail, var2.contactEmail)) {
         return false;
      } else if (!Intrinsics.areEqual(this.firstAssigned, var2.firstAssigned)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.lastUsed, var2.lastUsed) ? false : Intrinsics.areEqual(this.deviceName, var2.deviceName);
      }
   }
}
