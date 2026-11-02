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
   d1 = "\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0003)*+BW\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\r\u00a2\u0006\u0002\u0010\u000eJ\t\u0010\u001b\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\bH\u00c6\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\nH\u00c6\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\rH\u00c6\u0003J[\u0010\"\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\rH\u00c6\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010&\u001a\u00020'H\u00d6\u0001J\t\u0010(\u001a\u00020\u0005H\u00d6\u0001R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\f\u001a\u0004\u0018\u00010\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a\u00a8\u0006,",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/InlineObject1;",
         "",
         "typeOfCertificate",
         "Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/InlineObject1$TypeOfCertificate;",
         "ownerId",
         "",
         "publicKey",
         "deviceAttributes",
         "Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/IssueLiveCertificateDeviceAttributes;",
         "formatOfCertificate",
         "Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/InlineObject1$FormatOfCertificate;",
         "signingRequest",
         "validity",
         "Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/InlineObject1$Validity;",
         "(Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/InlineObject1$TypeOfCertificate;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/IssueLiveCertificateDeviceAttributes;Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/InlineObject1$FormatOfCertificate;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/InlineObject1$Validity;)V",
         "getDeviceAttributes",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/IssueLiveCertificateDeviceAttributes;",
         "getFormatOfCertificate",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/InlineObject1$FormatOfCertificate;",
         "getOwnerId",
         "()Ljava/lang/String;",
         "getPublicKey",
         "getSigningRequest",
         "getTypeOfCertificate",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/InlineObject1$TypeOfCertificate;",
         "getValidity",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/InlineObject1$Validity;",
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
         "FormatOfCertificate",
         "TypeOfCertificate",
         "Validity",
         "bdp-obc-kms-client"
   }
)
public final class InlineObject1 {
   @NotNull
   private final InlineObject1.TypeOfCertificate typeOfCertificate;
   @Nullable
   private final String ownerId;
   @Nullable
   private final String publicKey;
   @Nullable
   private final IssueLiveCertificateDeviceAttributes deviceAttributes;
   @Nullable
   private final InlineObject1.FormatOfCertificate formatOfCertificate;
   @Nullable
   private final String signingRequest;
   @Nullable
   private final InlineObject1.Validity validity;

   public InlineObject1(
      @Json(name = "typeOfCertificate") @NotNull InlineObject1.TypeOfCertificate typeOfCertificate,
      @Json(name = "ownerId") @Nullable String ownerId,
      @Json(name = "publicKey") @Nullable String publicKey,
      @Json(name = "deviceAttributes") @Nullable IssueLiveCertificateDeviceAttributes deviceAttributes,
      @Json(name = "formatOfCertificate") @Nullable InlineObject1.FormatOfCertificate formatOfCertificate,
      @Json(name = "signingRequest") @Nullable String signingRequest,
      @Json(name = "validity") @Nullable InlineObject1.Validity validity
   ) {
      super();
      Intrinsics.checkNotNullParameter(typeOfCertificate, "typeOfCertificate");
      this.typeOfCertificate = typeOfCertificate;
      this.ownerId = ownerId;
      this.publicKey = publicKey;
      this.deviceAttributes = deviceAttributes;
      this.formatOfCertificate = formatOfCertificate;
      this.signingRequest = signingRequest;
      this.validity = validity;
   }

   public InlineObject1(
      InlineObject1.TypeOfCertificate typeOfCertificate,
      String ownerId,
      String publicKey,
      IssueLiveCertificateDeviceAttributes deviceAttributes,
      InlineObject1.FormatOfCertificate formatOfCertificate,
      String signingRequest,
      InlineObject1.Validity validity,
      int mask,
      DefaultConstructorMarker marker
   ) {
      this(typeOfCertificate, ((mask & 2) != 0 ? null : ownerId), ((mask & 4) != 0 ? null : publicKey), ((mask & 8) != 0 ? null : deviceAttributes), ((mask & 16) != 0 ? null : formatOfCertificate), ((mask & 32) != 0 ? null : signingRequest), ((mask & 64) != 0 ? null : validity));
   }

   @NotNull
   public final InlineObject1.TypeOfCertificate getTypeOfCertificate() {
      return this.typeOfCertificate;
   }

   @Nullable
   public final String getOwnerId() {
      return this.ownerId;
   }

   @Nullable
   public final String getPublicKey() {
      return this.publicKey;
   }

   @Nullable
   public final IssueLiveCertificateDeviceAttributes getDeviceAttributes() {
      return this.deviceAttributes;
   }

   @Nullable
   public final InlineObject1.FormatOfCertificate getFormatOfCertificate() {
      return this.formatOfCertificate;
   }

   @Nullable
   public final String getSigningRequest() {
      return this.signingRequest;
   }

   @Nullable
   public final InlineObject1.Validity getValidity() {
      return this.validity;
   }

   @NotNull
   public final InlineObject1.TypeOfCertificate component1() {
      return this.typeOfCertificate;
   }

   @Nullable
   public final String component2() {
      return this.ownerId;
   }

   @Nullable
   public final String component3() {
      return this.publicKey;
   }

   @Nullable
   public final IssueLiveCertificateDeviceAttributes component4() {
      return this.deviceAttributes;
   }

   @Nullable
   public final InlineObject1.FormatOfCertificate component5() {
      return this.formatOfCertificate;
   }

   @Nullable
   public final String component6() {
      return this.signingRequest;
   }

   @Nullable
   public final InlineObject1.Validity component7() {
      return this.validity;
   }

   @NotNull
   public final InlineObject1 copy(
      @Json(name = "typeOfCertificate") @NotNull InlineObject1.TypeOfCertificate typeOfCertificate,
      @Json(name = "ownerId") @Nullable String ownerId,
      @Json(name = "publicKey") @Nullable String publicKey,
      @Json(name = "deviceAttributes") @Nullable IssueLiveCertificateDeviceAttributes deviceAttributes,
      @Json(name = "formatOfCertificate") @Nullable InlineObject1.FormatOfCertificate formatOfCertificate,
      @Json(name = "signingRequest") @Nullable String signingRequest,
      @Json(name = "validity") @Nullable InlineObject1.Validity validity
   ) {
      Intrinsics.checkNotNullParameter(typeOfCertificate, "typeOfCertificate");
      return new InlineObject1(typeOfCertificate, ownerId, publicKey, deviceAttributes, formatOfCertificate, signingRequest, validity);
   }

   public static InlineObject1 copy$default(
      InlineObject1 self,
      InlineObject1.TypeOfCertificate typeOfCertificate,
      String ownerId,
      String publicKey,
      IssueLiveCertificateDeviceAttributes deviceAttributes,
      InlineObject1.FormatOfCertificate formatOfCertificate,
      String signingRequest,
      InlineObject1.Validity validity,
      int mask,
      Object marker
   ) {
      if ((mask & 1) != 0) {
         typeOfCertificate = self.typeOfCertificate;
      }

      if ((mask & 2) != 0) {
         ownerId = self.ownerId;
      }

      if ((mask & 4) != 0) {
         publicKey = self.publicKey;
      }

      if ((mask & 8) != 0) {
         deviceAttributes = self.deviceAttributes;
      }

      if ((mask & 16) != 0) {
         formatOfCertificate = self.formatOfCertificate;
      }

      if ((mask & 32) != 0) {
         signingRequest = self.signingRequest;
      }

      if ((mask & 64) != 0) {
         validity = self.validity;
      }

      return self.copy(typeOfCertificate, ownerId, publicKey, deviceAttributes, formatOfCertificate, signingRequest, validity);
   }

   @NotNull
   @Override
   public String toString() {
      return "InlineObject1(typeOfCertificate="
         + this.typeOfCertificate
         + ", ownerId="
         + this.ownerId
         + ", publicKey="
         + this.publicKey
         + ", deviceAttributes="
         + this.deviceAttributes
         + ", formatOfCertificate="
         + this.formatOfCertificate
         + ", signingRequest="
         + this.signingRequest
         + ", validity="
         + this.validity
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.typeOfCertificate.hashCode();
      result = result * 31 + (this.ownerId == null ? 0 : this.ownerId.hashCode());
      result = result * 31 + (this.publicKey == null ? 0 : this.publicKey.hashCode());
      result = result * 31 + (this.deviceAttributes == null ? 0 : this.deviceAttributes.hashCode());
      result = result * 31 + (this.formatOfCertificate == null ? 0 : this.formatOfCertificate.hashCode());
      result = result * 31 + (this.signingRequest == null ? 0 : this.signingRequest.hashCode());
      return result * 31 + (this.validity == null ? 0 : this.validity.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof InlineObject1 otherInlineObject1)) {
         return false;
      } else if (this.typeOfCertificate != otherInlineObject1.typeOfCertificate) {
         return false;
      } else if (!Intrinsics.areEqual(this.ownerId, otherInlineObject1.ownerId)) {
         return false;
      } else if (!Intrinsics.areEqual(this.publicKey, otherInlineObject1.publicKey)) {
         return false;
      } else if (!Intrinsics.areEqual(this.deviceAttributes, otherInlineObject1.deviceAttributes)) {
         return false;
      } else if (this.formatOfCertificate != otherInlineObject1.formatOfCertificate) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.signingRequest, otherInlineObject1.signingRequest) ? false : this.validity == otherInlineObject1.validity;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\t",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/InlineObject1$FormatOfCertificate;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "cvc",
            "x509",
            "bdp-obc-kms-client"
      }
   )
   public enum FormatOfCertificate {
      @Json(name = "cvc")
      cvc("cvc"),
      @Json(name = "x509")
      x509("x509");

      @NotNull
      private final String value;
      private static final InlineObject1.FormatOfCertificate[] $VALUES = $values();

      FormatOfCertificate(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final InlineObject1.FormatOfCertificate[] $values() {
         return new InlineObject1.FormatOfCertificate[]{cvc, x509};
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f\u00a8\u0006\r",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/InlineObject1$TypeOfCertificate;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "brc",
            "bdu",
            "bbp",
            "bhu",
            "bcm",
            "bas",
            "bdp-obc-kms-client"
      }
   )
   public enum TypeOfCertificate {
      @Json(name = "device-brc")
      brc("device-brc"),
      @Json(name = "device-bdu")
      bdu("device-bdu"),
      @Json(name = "device-bbp")
      bbp("device-bbp"),
      @Json(name = "device-bhu")
      bhu("device-bhu"),
      @Json(name = "device-bcm")
      bcm("device-bcm"),
      @Json(name = "device-bas")
      bas("device-bas");

      @NotNull
      private final String value;
      private static final InlineObject1.TypeOfCertificate[] $VALUES = $values();

      TypeOfCertificate(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final InlineObject1.TypeOfCertificate[] $values() {
         return new InlineObject1.TypeOfCertificate[]{brc, bdu, bbp, bhu, bcm, bas};
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n\u00a8\u0006\u000b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/InlineObject1$Validity;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "default",
            "test",
            "prodConversion",
            "unlimited",
            "bdp-obc-kms-client"
      }
   )
   public enum Validity {
      @Json(name = "default")
      default_("default"),
      @Json(name = "test")
      test("test"),
      @Json(name = "prod_conversion")
      prodConversion("prod_conversion"),
      @Json(name = "unlimited")
      unlimited("unlimited");

      @NotNull
      private final String value;
      private static final InlineObject1.Validity[] $VALUES = $values();

      Validity(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final InlineObject1.Validity[] $values() {
         return new InlineObject1.Validity[]{default_, test, prodConversion, unlimited};
      }
   }
}
