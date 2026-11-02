package com.bosch.ebike.diagnostic.communication.obc.kms.modelPackage;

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
   d1 = "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001eB1\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\tH\u00c6\u0003J5\u0010\u0017\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\tH\u00c6\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001b\u001a\u00020\u001cH\u00d6\u0001J\t\u0010\u001d\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012\u00a8\u0006\u001f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/Bes2Challenge;",
         "",
         "challenge",
         "",
         "deviceType",
         "Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/Bes2DeviceType;",
         "diagnosisAccessLevel",
         "Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/Bes2Challenge$DiagnosisAccessLevel;",
         "oemHsmProof",
         "Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/Bes2ChallengeOemHsmProof;",
         "(Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/Bes2DeviceType;Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/Bes2Challenge$DiagnosisAccessLevel;Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/Bes2ChallengeOemHsmProof;)V",
         "getChallenge",
         "()Ljava/lang/String;",
         "getDeviceType",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/Bes2DeviceType;",
         "getDiagnosisAccessLevel",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/Bes2Challenge$DiagnosisAccessLevel;",
         "getOemHsmProof",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/Bes2ChallengeOemHsmProof;",
         "component1",
         "component2",
         "component3",
         "component4",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "DiagnosisAccessLevel",
         "bdp-obc-kms-client"
   }
)
public final class Bes2Challenge {
   @NotNull
   private final String challenge;
   @NotNull
   private final Bes2DeviceType deviceType;
   @Nullable
   private final Bes2Challenge.DiagnosisAccessLevel diagnosisAccessLevel;
   @Nullable
   private final Bes2ChallengeOemHsmProof oemHsmProof;

   public Bes2Challenge(
      @Json(name = "challenge") @NotNull String challenge,
      @Json(name = "device-type") @NotNull Bes2DeviceType deviceType,
      @Json(name = "diagnosis-access-level") @Nullable Bes2Challenge.DiagnosisAccessLevel diagnosisAccessLevel,
      @Json(name = "oemHsmProof") @Nullable Bes2ChallengeOemHsmProof oemHsmProof
   ) {
      super();
      Intrinsics.checkNotNullParameter(challenge, "challenge");
      Intrinsics.checkNotNullParameter(deviceType, "deviceType");
      this.challenge = challenge;
      this.deviceType = deviceType;
      this.diagnosisAccessLevel = diagnosisAccessLevel;
      this.oemHsmProof = oemHsmProof;
   }

   public Bes2Challenge(
      String challenge, Bes2DeviceType deviceType, Bes2Challenge.DiagnosisAccessLevel diagnosisAccessLevel, Bes2ChallengeOemHsmProof oemHsmProof, int mask, DefaultConstructorMarker marker
   ) {
      this(challenge, deviceType, ((mask & 4) != 0 ? null : diagnosisAccessLevel), ((mask & 8) != 0 ? null : oemHsmProof));
   }

   @NotNull
   public final String getChallenge() {
      return this.challenge;
   }

   @NotNull
   public final Bes2DeviceType getDeviceType() {
      return this.deviceType;
   }

   @Nullable
   public final Bes2Challenge.DiagnosisAccessLevel getDiagnosisAccessLevel() {
      return this.diagnosisAccessLevel;
   }

   @Nullable
   public final Bes2ChallengeOemHsmProof getOemHsmProof() {
      return this.oemHsmProof;
   }

   @NotNull
   public final String component1() {
      return this.challenge;
   }

   @NotNull
   public final Bes2DeviceType component2() {
      return this.deviceType;
   }

   @Nullable
   public final Bes2Challenge.DiagnosisAccessLevel component3() {
      return this.diagnosisAccessLevel;
   }

   @Nullable
   public final Bes2ChallengeOemHsmProof component4() {
      return this.oemHsmProof;
   }

   @NotNull
   public final Bes2Challenge copy(
      @Json(name = "challenge") @NotNull String challenge,
      @Json(name = "device-type") @NotNull Bes2DeviceType deviceType,
      @Json(name = "diagnosis-access-level") @Nullable Bes2Challenge.DiagnosisAccessLevel diagnosisAccessLevel,
      @Json(name = "oemHsmProof") @Nullable Bes2ChallengeOemHsmProof oemHsmProof
   ) {
      Intrinsics.checkNotNullParameter(challenge, "challenge");
      Intrinsics.checkNotNullParameter(deviceType, "deviceType");
      return new Bes2Challenge(challenge, deviceType, diagnosisAccessLevel, oemHsmProof);
   }

   public static Bes2Challenge copy$default(
      Bes2Challenge self, String challenge, Bes2DeviceType deviceType, Bes2Challenge.DiagnosisAccessLevel diagnosisAccessLevel, Bes2ChallengeOemHsmProof oemHsmProof, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         challenge = self.challenge;
      }

      if ((mask & 2) != 0) {
         deviceType = self.deviceType;
      }

      if ((mask & 4) != 0) {
         diagnosisAccessLevel = self.diagnosisAccessLevel;
      }

      if ((mask & 8) != 0) {
         oemHsmProof = self.oemHsmProof;
      }

      return self.copy(challenge, deviceType, diagnosisAccessLevel, oemHsmProof);
   }

   @NotNull
   @Override
   public String toString() {
      return "Bes2Challenge(challenge="
         + this.challenge
         + ", deviceType="
         + this.deviceType
         + ", diagnosisAccessLevel="
         + this.diagnosisAccessLevel
         + ", oemHsmProof="
         + this.oemHsmProof
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.challenge.hashCode();
      result = result * 31 + this.deviceType.hashCode();
      result = result * 31 + (this.diagnosisAccessLevel == null ? 0 : this.diagnosisAccessLevel.hashCode());
      return result * 31 + (this.oemHsmProof == null ? 0 : this.oemHsmProof.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Bes2Challenge otherBes2Challenge)) {
         return false;
      } else if (!Intrinsics.areEqual(this.challenge, otherBes2Challenge.challenge)) {
         return false;
      } else if (this.deviceType != otherBes2Challenge.deviceType) {
         return false;
      } else {
         return this.diagnosisAccessLevel != otherBes2Challenge.diagnosisAccessLevel ? false : Intrinsics.areEqual(this.oemHsmProof, otherBes2Challenge.oemHsmProof);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t\u00a8\u0006\n",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/Bes2Challenge$DiagnosisAccessLevel;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "l0",
            "l1",
            "l2",
            "bdp-obc-kms-client"
      }
   )
   public enum DiagnosisAccessLevel {
      @Json(name = "L0")
      l0("L0"),
      @Json(name = "L1")
      l1("L1"),
      @Json(name = "L2")
      l2("L2");

      @NotNull
      private final String value;
      private static final Bes2Challenge.DiagnosisAccessLevel[] $VALUES = $values();

      DiagnosisAccessLevel(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final Bes2Challenge.DiagnosisAccessLevel[] $values() {
         return new Bes2Challenge.DiagnosisAccessLevel[]{l0, l1, l2};
      }
   }
}
