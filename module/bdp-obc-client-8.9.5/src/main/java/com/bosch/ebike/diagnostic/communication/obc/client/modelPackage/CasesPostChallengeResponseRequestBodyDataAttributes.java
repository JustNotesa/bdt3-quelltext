package com.bosch.ebike.diagnostic.communication.obc.client.modelPackage;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0014",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/CasesPostChallengeResponseRequestBodyDataAttributes;",
         "",
         "challenge",
         "",
         "deviceType",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/Bes2DeviceType;",
         "(Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/Bes2DeviceType;)V",
         "getChallenge",
         "()Ljava/lang/String;",
         "getDeviceType",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/Bes2DeviceType;",
         "component1",
         "component2",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "bdp-obc-client"
   }
)
public final class CasesPostChallengeResponseRequestBodyDataAttributes {
   @NotNull
   private final String challenge;
   @NotNull
   private final Bes2DeviceType deviceType;

   public CasesPostChallengeResponseRequestBodyDataAttributes(
      @Json(name = "challenge") @NotNull String challenge, @Json(name = "device-type") @NotNull Bes2DeviceType deviceType
   ) {
      super();
      Intrinsics.checkNotNullParameter(challenge, "challenge");
      Intrinsics.checkNotNullParameter(deviceType, "deviceType");
      this.challenge = challenge;
      this.deviceType = deviceType;
   }

   @NotNull
   public final String getChallenge() {
      return this.challenge;
   }

   @NotNull
   public final Bes2DeviceType getDeviceType() {
      return this.deviceType;
   }

   @NotNull
   public final String component1() {
      return this.challenge;
   }

   @NotNull
   public final Bes2DeviceType component2() {
      return this.deviceType;
   }

   @NotNull
   public final CasesPostChallengeResponseRequestBodyDataAttributes copy(
      @Json(name = "challenge") @NotNull String challenge, @Json(name = "device-type") @NotNull Bes2DeviceType deviceType
   ) {
      Intrinsics.checkNotNullParameter(challenge, "challenge");
      Intrinsics.checkNotNullParameter(deviceType, "deviceType");
      return new CasesPostChallengeResponseRequestBodyDataAttributes(challenge, deviceType);
   }

   public static CasesPostChallengeResponseRequestBodyDataAttributes copy$default(
      CasesPostChallengeResponseRequestBodyDataAttributes self, String challenge, Bes2DeviceType deviceType, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         challenge = self.challenge;
      }

      if ((mask & 2) != 0) {
         deviceType = self.deviceType;
      }

      return self.copy(challenge, deviceType);
   }

   @NotNull
   @Override
   public String toString() {
      return "CasesPostChallengeResponseRequestBodyDataAttributes(challenge=" + this.challenge + ", deviceType=" + this.deviceType + ")";
   }

   @Override
   public int hashCode() {
      int result = this.challenge.hashCode();
      return result * 31 + this.deviceType.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof CasesPostChallengeResponseRequestBodyDataAttributes otherCasesPostChallengeResponseRequestBodyDataAttributes)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.challenge, otherCasesPostChallengeResponseRequestBodyDataAttributes.challenge)
            ? false
            : this.deviceType == otherCasesPostChallengeResponseRequestBodyDataAttributes.deviceType;
      }
   }
}
