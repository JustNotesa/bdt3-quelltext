package com.bosch.ebike.diagnostic.communication.obc.client.modelPackage;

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
   d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0015B\u001d\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J!\u0010\r\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0016",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsErrorResponseErrors;",
         "",
         "code",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsErrorResponseErrors$Code;",
         "meta",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsErrorResponseMeta;",
         "(Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsErrorResponseErrors$Code;Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsErrorResponseMeta;)V",
         "getCode",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsErrorResponseErrors$Code;",
         "getMeta",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsErrorResponseMeta;",
         "component1",
         "component2",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "",
         "Code",
         "bdp-obc-client"
   }
)
public final class UpdateSetsErrorResponseErrors {
   @Nullable
   private final UpdateSetsErrorResponseErrors.Code code;
   @Nullable
   private final UpdateSetsErrorResponseMeta meta;

   public UpdateSetsErrorResponseErrors(
      @Json(name = "code") @Nullable UpdateSetsErrorResponseErrors.Code code, @Json(name = "meta") @Nullable UpdateSetsErrorResponseMeta meta
   ) {
      this.code = code;
      this.meta = meta;
   }

   public UpdateSetsErrorResponseErrors(
      UpdateSetsErrorResponseErrors.Code code, UpdateSetsErrorResponseMeta meta, int mask, DefaultConstructorMarker marker
   ) {
      this(
         (UpdateSetsErrorResponseErrors.Code)((mask & 1) != 0 ? null : code),
         (UpdateSetsErrorResponseMeta)((mask & 2) != 0 ? null : meta)
      );
   }

   @Nullable
   public final UpdateSetsErrorResponseErrors.Code getCode() {
      return this.code;
   }

   @Nullable
   public final UpdateSetsErrorResponseMeta getMeta() {
      return this.meta;
   }

   @Nullable
   public final UpdateSetsErrorResponseErrors.Code component1() {
      return this.code;
   }

   @Nullable
   public final UpdateSetsErrorResponseMeta component2() {
      return this.meta;
   }

   @NotNull
   public final UpdateSetsErrorResponseErrors copy(
      @Json(name = "code") @Nullable UpdateSetsErrorResponseErrors.Code code, @Json(name = "meta") @Nullable UpdateSetsErrorResponseMeta meta
   ) {
      return new UpdateSetsErrorResponseErrors(code, meta);
   }

   public static UpdateSetsErrorResponseErrors copy$default(
      UpdateSetsErrorResponseErrors self,
      UpdateSetsErrorResponseErrors.Code code,
      UpdateSetsErrorResponseMeta meta,
      int mask,
      Object marker
   ) {
      if ((mask & 1) != 0) {
         code = self.code;
      }

      if ((mask & 2) != 0) {
         meta = self.meta;
      }

      return self.copy(code, meta);
   }

   @NotNull
   @Override
   public String toString() {
      return "UpdateSetsErrorResponseErrors(code=" + this.code + ", meta=" + this.meta + ")";
   }

   @Override
   public int hashCode() {
      int result = this.code == null ? 0 : this.code.hashCode();
      return result * 31 + (this.meta == null ? 0 : this.meta.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof UpdateSetsErrorResponseErrors otherUpdateSetsErrorResponseErrors)) {
         return false;
      } else {
         return this.code != otherUpdateSetsErrorResponseErrors.code
            ? false
            : Intrinsics.areEqual(this.meta, otherUpdateSetsErrorResponseErrors.meta);
      }
   }

   public UpdateSetsErrorResponseErrors() {
      this(null, null, 3, null);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f\u00a8\u0006\r",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsErrorResponseErrors$Code;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "bootloaderMinusVersionMinusDowngrade",
            "firmwareMinusVersionMinusDowngrade",
            "applicationMinusVersionMinusDowngrade",
            "bikeMinusComponentMinusMissing",
            "bikeMinusApplicationMinusMissing",
            "minimumMinusBootloaderMinusVersionMinusMismatch",
            "bdp-obc-client"
      }
   )
   public enum Code {
      @Json(name = "bootloader-version-downgrade")
      bootloaderMinusVersionMinusDowngrade("bootloader-version-downgrade"),
      @Json(name = "firmware-version-downgrade")
      firmwareMinusVersionMinusDowngrade("firmware-version-downgrade"),
      @Json(name = "application-version-downgrade")
      applicationMinusVersionMinusDowngrade("application-version-downgrade"),
      @Json(name = "bike-component-missing")
      bikeMinusComponentMinusMissing("bike-component-missing"),
      @Json(name = "bike-application-missing")
      bikeMinusApplicationMinusMissing("bike-application-missing"),
      @Json(name = "minimum-bootloader-version-mismatch")
      minimumMinusBootloaderMinusVersionMinusMismatch("minimum-bootloader-version-mismatch");

      @NotNull
      private final String value;
      private static final UpdateSetsErrorResponseErrors.Code[] $VALUES = $values();

      Code(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final UpdateSetsErrorResponseErrors.Code[] $values() {
         return new UpdateSetsErrorResponseErrors.Code[]{
            bootloaderMinusVersionMinusDowngrade,
            firmwareMinusVersionMinusDowngrade,
            applicationMinusVersionMinusDowngrade,
            bikeMinusComponentMinusMissing,
            bikeMinusApplicationMinusMissing,
            minimumMinusBootloaderMinusVersionMinusMismatch
         };
      }
   }
}
