package com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage;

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
   d1 = "\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0002\u0010\fJ\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0007H\u00c6\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003\u00a2\u0006\u0002\u0010\u0016JD\u0010\u001d\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u000bH\u00c6\u0001\u00a2\u0006\u0002\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\"\u001a\u00020#H\u00d6\u0001J\t\u0010$\u001a\u00020%H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016\u00a8\u0006&",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceRecordResponseItemAttributes;",
         "",
         "details",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/EntryDetails;",
         "bikeId",
         "Ljava/util/UUID;",
         "createdAt",
         "Ljava/time/OffsetDateTime;",
         "ibd",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceRecordIbd;",
         "odometerValue",
         "",
         "(Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/EntryDetails;Ljava/util/UUID;Ljava/time/OffsetDateTime;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceRecordIbd;Ljava/lang/Long;)V",
         "getBikeId",
         "()Ljava/util/UUID;",
         "getCreatedAt",
         "()Ljava/time/OffsetDateTime;",
         "getDetails",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/EntryDetails;",
         "getIbd",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceRecordIbd;",
         "getOdometerValue",
         "()Ljava/lang/Long;",
         "Ljava/lang/Long;",
         "component1",
         "component2",
         "component3",
         "component4",
         "component5",
         "copy",
         "(Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/EntryDetails;Ljava/util/UUID;Ljava/time/OffsetDateTime;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceRecordIbd;Ljava/lang/Long;)Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceRecordResponseItemAttributes;",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "",
         "bdp-obc-digital-service-book-client"
   }
)
public final class ServiceRecordResponseItemAttributes {
   @NotNull
   private final EntryDetails details;
   @NotNull
   private final UUID bikeId;
   @NotNull
   private final OffsetDateTime createdAt;
   @Nullable
   private final ServiceRecordIbd ibd;
   @Nullable
   private final Long odometerValue;

   public ServiceRecordResponseItemAttributes(
      @Json(name = "details") @NotNull EntryDetails details,
      @Json(name = "bikeId") @NotNull UUID bikeId,
      @Json(name = "createdAt") @NotNull OffsetDateTime createdAt,
      @Json(name = "ibd") @Nullable ServiceRecordIbd ibd,
      @Json(name = "odometerValue") @Nullable Long odometerValue
   ) {
      super();
      Intrinsics.checkNotNullParameter(details, "details");
      Intrinsics.checkNotNullParameter(bikeId, "bikeId");
      Intrinsics.checkNotNullParameter(createdAt, "createdAt");
      this.details = details;
      this.bikeId = bikeId;
      this.createdAt = createdAt;
      this.ibd = ibd;
      this.odometerValue = odometerValue;
   }

   public ServiceRecordResponseItemAttributes(
      EntryDetails var1, UUID var2, OffsetDateTime var3, ServiceRecordIbd var4, Long var5, int var6, DefaultConstructorMarker var7
   ) {
      if ((var6 & 8) != 0) {
         var4 = null;
      }

      if ((var6 & 16) != 0) {
         var5 = null;
      }

      this(var1, var2, var3, var4, var5);
   }

   @NotNull
   public final EntryDetails getDetails() {
      return this.details;
   }

   @NotNull
   public final UUID getBikeId() {
      return this.bikeId;
   }

   @NotNull
   public final OffsetDateTime getCreatedAt() {
      return this.createdAt;
   }

   @Nullable
   public final ServiceRecordIbd getIbd() {
      return this.ibd;
   }

   @Nullable
   public final Long getOdometerValue() {
      return this.odometerValue;
   }

   @NotNull
   public final EntryDetails component1() {
      return this.details;
   }

   @NotNull
   public final UUID component2() {
      return this.bikeId;
   }

   @NotNull
   public final OffsetDateTime component3() {
      return this.createdAt;
   }

   @Nullable
   public final ServiceRecordIbd component4() {
      return this.ibd;
   }

   @Nullable
   public final Long component5() {
      return this.odometerValue;
   }

   @NotNull
   public final ServiceRecordResponseItemAttributes copy(
      @Json(name = "details") @NotNull EntryDetails details,
      @Json(name = "bikeId") @NotNull UUID bikeId,
      @Json(name = "createdAt") @NotNull OffsetDateTime createdAt,
      @Json(name = "ibd") @Nullable ServiceRecordIbd ibd,
      @Json(name = "odometerValue") @Nullable Long odometerValue
   ) {
      Intrinsics.checkNotNullParameter(details, "details");
      Intrinsics.checkNotNullParameter(bikeId, "bikeId");
      Intrinsics.checkNotNullParameter(createdAt, "createdAt");
      return new ServiceRecordResponseItemAttributes(details, bikeId, createdAt, ibd, odometerValue);
   }

   public static ServiceRecordResponseItemAttributes copy$default(
      ServiceRecordResponseItemAttributes var0, EntryDetails var1, UUID var2, OffsetDateTime var3, ServiceRecordIbd var4, Long var5, int var6, Object var7
   ) {
      if ((var6 & 1) != 0) {
         var1 = var0.details;
      }

      if ((var6 & 2) != 0) {
         var2 = var0.bikeId;
      }

      if ((var6 & 4) != 0) {
         var3 = var0.createdAt;
      }

      if ((var6 & 8) != 0) {
         var4 = var0.ibd;
      }

      if ((var6 & 16) != 0) {
         var5 = var0.odometerValue;
      }

      return var0.copy(var1, var2, var3, var4, var5);
   }

   @NotNull
   @Override
   public String toString() {
      return "ServiceRecordResponseItemAttributes(details="
         + this.details
         + ", bikeId="
         + this.bikeId
         + ", createdAt="
         + this.createdAt
         + ", ibd="
         + this.ibd
         + ", odometerValue="
         + this.odometerValue
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.details.hashCode();
      result = result * 31 + this.bikeId.hashCode();
      result = result * 31 + this.createdAt.hashCode();
      result = result * 31 + (this.ibd == null ? 0 : this.ibd.hashCode());
      return result * 31 + (this.odometerValue == null ? 0 : this.odometerValue.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ServiceRecordResponseItemAttributes var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.details, var2.details)) {
         return false;
      } else if (!Intrinsics.areEqual(this.bikeId, var2.bikeId)) {
         return false;
      } else if (!Intrinsics.areEqual(this.createdAt, var2.createdAt)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.ibd, var2.ibd) ? false : Intrinsics.areEqual(this.odometerValue, var2.odometerValue);
      }
   }
}
