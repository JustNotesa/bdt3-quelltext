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
   d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001aB%\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0005H\u00c6\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\fJ.\u0010\u0013\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0018\u001a\u00020\u0007H\u00d6\u0001J\t\u0010\u0019\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u00a8\u0006\u001b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/InlineObject3;",
         "",
         "typeOfDevice",
         "Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/InlineObject3$TypeOfDevice;",
         "deviceIdentifier",
         "",
         "keycount",
         "",
         "(Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/InlineObject3$TypeOfDevice;Ljava/lang/String;Ljava/lang/Integer;)V",
         "getDeviceIdentifier",
         "()Ljava/lang/String;",
         "getKeycount",
         "()Ljava/lang/Integer;",
         "Ljava/lang/Integer;",
         "getTypeOfDevice",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/InlineObject3$TypeOfDevice;",
         "component1",
         "component2",
         "component3",
         "copy",
         "(Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/InlineObject3$TypeOfDevice;Ljava/lang/String;Ljava/lang/Integer;)Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/InlineObject3;",
         "equals",
         "",
         "other",
         "hashCode",
         "toString",
         "TypeOfDevice",
         "bdp-obc-kms-client"
   }
)
public final class InlineObject3 {
   @NotNull
   private final InlineObject3.TypeOfDevice typeOfDevice;
   @NotNull
   private final String deviceIdentifier;
   @Nullable
   private final Integer keycount;

   public InlineObject3(
      @Json(name = "typeOfDevice") @NotNull InlineObject3.TypeOfDevice typeOfDevice,
      @Json(name = "deviceIdentifier") @NotNull String deviceIdentifier,
      @Json(name = "keycount") @Nullable Integer keycount
   ) {
      super();
      Intrinsics.checkNotNullParameter(typeOfDevice, "typeOfDevice");
      Intrinsics.checkNotNullParameter(deviceIdentifier, "deviceIdentifier");
      this.typeOfDevice = typeOfDevice;
      this.deviceIdentifier = deviceIdentifier;
      this.keycount = keycount;
   }

   public InlineObject3(InlineObject3.TypeOfDevice typeOfDevice, String deviceIdentifier, Integer keycount, int mask, DefaultConstructorMarker marker) {
      this(typeOfDevice, deviceIdentifier, ((mask & 4) != 0 ? null : keycount));
   }

   @NotNull
   public final InlineObject3.TypeOfDevice getTypeOfDevice() {
      return this.typeOfDevice;
   }

   @NotNull
   public final String getDeviceIdentifier() {
      return this.deviceIdentifier;
   }

   @Nullable
   public final Integer getKeycount() {
      return this.keycount;
   }

   @NotNull
   public final InlineObject3.TypeOfDevice component1() {
      return this.typeOfDevice;
   }

   @NotNull
   public final String component2() {
      return this.deviceIdentifier;
   }

   @Nullable
   public final Integer component3() {
      return this.keycount;
   }

   @NotNull
   public final InlineObject3 copy(
      @Json(name = "typeOfDevice") @NotNull InlineObject3.TypeOfDevice typeOfDevice,
      @Json(name = "deviceIdentifier") @NotNull String deviceIdentifier,
      @Json(name = "keycount") @Nullable Integer keycount
   ) {
      Intrinsics.checkNotNullParameter(typeOfDevice, "typeOfDevice");
      Intrinsics.checkNotNullParameter(deviceIdentifier, "deviceIdentifier");
      return new InlineObject3(typeOfDevice, deviceIdentifier, keycount);
   }

   public static InlineObject3 copy$default(InlineObject3 self, InlineObject3.TypeOfDevice typeOfDevice, String deviceIdentifier, Integer keycount, int mask, Object marker) {
      if ((mask & 1) != 0) {
         typeOfDevice = self.typeOfDevice;
      }

      if ((mask & 2) != 0) {
         deviceIdentifier = self.deviceIdentifier;
      }

      if ((mask & 4) != 0) {
         keycount = self.keycount;
      }

      return self.copy(typeOfDevice, deviceIdentifier, keycount);
   }

   @NotNull
   @Override
   public String toString() {
      return "InlineObject3(typeOfDevice=" + this.typeOfDevice + ", deviceIdentifier=" + this.deviceIdentifier + ", keycount=" + this.keycount + ")";
   }

   @Override
   public int hashCode() {
      int result = this.typeOfDevice.hashCode();
      result = result * 31 + this.deviceIdentifier.hashCode();
      return result * 31 + (this.keycount == null ? 0 : this.keycount.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof InlineObject3 otherInlineObject3)) {
         return false;
      } else if (this.typeOfDevice != otherInlineObject3.typeOfDevice) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.deviceIdentifier, otherInlineObject3.deviceIdentifier) ? false : Intrinsics.areEqual(this.keycount, otherInlineObject3.keycount);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f\u00a8\u0006\r",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/InlineObject3$TypeOfDevice;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "bbp",
            "bdu",
            "bas",
            "bcm",
            "bhu",
            "brc",
            "bdp-obc-kms-client"
      }
   )
   public enum TypeOfDevice {
      @Json(name = "device-bbp")
      bbp("device-bbp"),
      @Json(name = "device-bdu")
      bdu("device-bdu"),
      @Json(name = "device-bas")
      bas("device-bas"),
      @Json(name = "device-bcm")
      bcm("device-bcm"),
      @Json(name = "device-bhu")
      bhu("device-bhu"),
      @Json(name = "device-brc")
      brc("device-brc");

      @NotNull
      private final String value;
      private static final InlineObject3.TypeOfDevice[] $VALUES = $values();

      TypeOfDevice(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final InlineObject3.TypeOfDevice[] $values() {
         return new InlineObject3.TypeOfDevice[]{bbp, bdu, bas, bcm, bhu, brc};
      }
   }
}
