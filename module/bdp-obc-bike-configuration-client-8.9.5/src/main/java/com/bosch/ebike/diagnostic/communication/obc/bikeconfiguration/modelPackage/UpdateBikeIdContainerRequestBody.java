package com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.modelPackage;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001aB#\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0007H\u00c6\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u0007H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001J\t\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u001b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/bikeconfiguration/modelPackage/UpdateBikeIdContainerRequestBody;",
         "",
         "keepBikeId",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bikeconfiguration/modelPackage/UpdateBikeIdContainerRequestBody$KeepBikeId;",
         "bdu",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bikeconfiguration/modelPackage/UpdateBikeIdContainerRequestBodyBdu;",
         "brc",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bikeconfiguration/modelPackage/UpdateBikeIdContainerRequestBodyBrc;",
         "(Lcom/bosch/ebike/diagnostic/communication/obc/bikeconfiguration/modelPackage/UpdateBikeIdContainerRequestBody$KeepBikeId;Lcom/bosch/ebike/diagnostic/communication/obc/bikeconfiguration/modelPackage/UpdateBikeIdContainerRequestBodyBdu;Lcom/bosch/ebike/diagnostic/communication/obc/bikeconfiguration/modelPackage/UpdateBikeIdContainerRequestBodyBrc;)V",
         "getBdu",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/bikeconfiguration/modelPackage/UpdateBikeIdContainerRequestBodyBdu;",
         "getBrc",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/bikeconfiguration/modelPackage/UpdateBikeIdContainerRequestBodyBrc;",
         "getKeepBikeId",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/bikeconfiguration/modelPackage/UpdateBikeIdContainerRequestBody$KeepBikeId;",
         "component1",
         "component2",
         "component3",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "",
         "KeepBikeId",
         "bdp-obc-bike-configuration-client"
   }
)
public final class UpdateBikeIdContainerRequestBody {
   @NotNull
   private final UpdateBikeIdContainerRequestBody.KeepBikeId keepBikeId;
   @NotNull
   private final UpdateBikeIdContainerRequestBodyBdu bdu;
   @NotNull
   private final UpdateBikeIdContainerRequestBodyBrc brc;

   public UpdateBikeIdContainerRequestBody(
      @Json(name = "keepBikeId") @NotNull UpdateBikeIdContainerRequestBody.KeepBikeId keepBikeId,
      @Json(name = "bdu") @NotNull UpdateBikeIdContainerRequestBodyBdu bdu,
      @Json(name = "brc") @NotNull UpdateBikeIdContainerRequestBodyBrc brc
   ) {
      super();
      Intrinsics.checkNotNullParameter(keepBikeId, "keepBikeId");
      Intrinsics.checkNotNullParameter(bdu, "bdu");
      Intrinsics.checkNotNullParameter(brc, "brc");
      this.keepBikeId = keepBikeId;
      this.bdu = bdu;
      this.brc = brc;
   }

   @NotNull
   public final UpdateBikeIdContainerRequestBody.KeepBikeId getKeepBikeId() {
      return this.keepBikeId;
   }

   @NotNull
   public final UpdateBikeIdContainerRequestBodyBdu getBdu() {
      return this.bdu;
   }

   @NotNull
   public final UpdateBikeIdContainerRequestBodyBrc getBrc() {
      return this.brc;
   }

   @NotNull
   public final UpdateBikeIdContainerRequestBody.KeepBikeId component1() {
      return this.keepBikeId;
   }

   @NotNull
   public final UpdateBikeIdContainerRequestBodyBdu component2() {
      return this.bdu;
   }

   @NotNull
   public final UpdateBikeIdContainerRequestBodyBrc component3() {
      return this.brc;
   }

   @NotNull
   public final UpdateBikeIdContainerRequestBody copy(
      @Json(name = "keepBikeId") @NotNull UpdateBikeIdContainerRequestBody.KeepBikeId keepBikeId,
      @Json(name = "bdu") @NotNull UpdateBikeIdContainerRequestBodyBdu bdu,
      @Json(name = "brc") @NotNull UpdateBikeIdContainerRequestBodyBrc brc
   ) {
      Intrinsics.checkNotNullParameter(keepBikeId, "keepBikeId");
      Intrinsics.checkNotNullParameter(bdu, "bdu");
      Intrinsics.checkNotNullParameter(brc, "brc");
      return new UpdateBikeIdContainerRequestBody(keepBikeId, bdu, brc);
   }

   public static UpdateBikeIdContainerRequestBody copy$default(
      UpdateBikeIdContainerRequestBody requestBody,
      UpdateBikeIdContainerRequestBody.KeepBikeId keepBikeId,
      UpdateBikeIdContainerRequestBodyBdu bdu,
      UpdateBikeIdContainerRequestBodyBrc brc,
      int mask,
      Object marker
   ) {
      if ((mask & 1) != 0) {
         keepBikeId = requestBody.keepBikeId;
      }

      if ((mask & 2) != 0) {
         bdu = requestBody.bdu;
      }

      if ((mask & 4) != 0) {
         brc = requestBody.brc;
      }

      return requestBody.copy(keepBikeId, bdu, brc);
   }

   @NotNull
   @Override
   public String toString() {
      return "UpdateBikeIdContainerRequestBody(keepBikeId=" + this.keepBikeId + ", bdu=" + this.bdu + ", brc=" + this.brc + ")";
   }

   @Override
   public int hashCode() {
      int result = this.keepBikeId.hashCode();
      result = result * 31 + this.bdu.hashCode();
      return result * 31 + this.brc.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof UpdateBikeIdContainerRequestBody otherBody)) {
         return false;
      } else if (this.keepBikeId != otherBody.keepBikeId) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.bdu, otherBody.bdu) ? false : Intrinsics.areEqual(this.brc, otherBody.brc);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t\u00a8\u0006\n",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/obc/bikeconfiguration/modelPackage/UpdateBikeIdContainerRequestBody$KeepBikeId;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "none",
            "bdu",
            "brc",
            "bdp-obc-bike-configuration-client"
      }
   )
   public enum KeepBikeId {
      @Json(name = "none")
      none("none"),
      @Json(name = "bdu")
      bdu("bdu"),
      @Json(name = "brc")
      brc("brc");

      @NotNull
      private final String value;
      private static final UpdateBikeIdContainerRequestBody.KeepBikeId[] $VALUES = $values();

      KeepBikeId(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final UpdateBikeIdContainerRequestBody.KeepBikeId[] $values() {
         return new UpdateBikeIdContainerRequestBody.KeepBikeId[]{none, bdu, brc};
      }
   }
}
