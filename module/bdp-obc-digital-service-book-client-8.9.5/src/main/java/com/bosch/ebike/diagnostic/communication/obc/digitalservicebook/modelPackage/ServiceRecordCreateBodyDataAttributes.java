package com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage;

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
   d1 = "\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000eJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J0\u0010\u0013\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001J\t\u0010\u001a\u001a\u00020\u001bH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u001c",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceRecordCreateBodyDataAttributes;",
         "",
         "details",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/EntryDetails;",
         "odometerValue",
         "",
         "ibd",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceRecordIbd;",
         "(Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/EntryDetails;Ljava/lang/Long;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceRecordIbd;)V",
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
         "copy",
         "(Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/EntryDetails;Ljava/lang/Long;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceRecordIbd;)Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceRecordCreateBodyDataAttributes;",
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
public final class ServiceRecordCreateBodyDataAttributes {
   @NotNull
   private final EntryDetails details;
   @Nullable
   private final Long odometerValue;
   @Nullable
   private final ServiceRecordIbd ibd;

   public ServiceRecordCreateBodyDataAttributes(
      @Json(name = "details") @NotNull EntryDetails details,
      @Json(name = "odometerValue") @Nullable Long odometerValue,
      @Json(name = "ibd") @Nullable ServiceRecordIbd ibd
   ) {
      super();
      Intrinsics.checkNotNullParameter(details, "details");
      this.details = details;
      this.odometerValue = odometerValue;
      this.ibd = ibd;
   }

   public ServiceRecordCreateBodyDataAttributes(EntryDetails var1, Long var2, ServiceRecordIbd var3, int var4, DefaultConstructorMarker var5) {
      if ((var4 & 2) != 0) {
         var2 = null;
      }

      if ((var4 & 4) != 0) {
         var3 = null;
      }

      this(var1, var2, var3);
   }

   @NotNull
   public final EntryDetails getDetails() {
      return this.details;
   }

   @Nullable
   public final Long getOdometerValue() {
      return this.odometerValue;
   }

   @Nullable
   public final ServiceRecordIbd getIbd() {
      return this.ibd;
   }

   @NotNull
   public final EntryDetails component1() {
      return this.details;
   }

   @Nullable
   public final Long component2() {
      return this.odometerValue;
   }

   @Nullable
   public final ServiceRecordIbd component3() {
      return this.ibd;
   }

   @NotNull
   public final ServiceRecordCreateBodyDataAttributes copy(
      @Json(name = "details") @NotNull EntryDetails details,
      @Json(name = "odometerValue") @Nullable Long odometerValue,
      @Json(name = "ibd") @Nullable ServiceRecordIbd ibd
   ) {
      Intrinsics.checkNotNullParameter(details, "details");
      return new ServiceRecordCreateBodyDataAttributes(details, odometerValue, ibd);
   }

   public static ServiceRecordCreateBodyDataAttributes copy$default(
      ServiceRecordCreateBodyDataAttributes var0, EntryDetails var1, Long var2, ServiceRecordIbd var3, int var4, Object var5
   ) {
      if ((var4 & 1) != 0) {
         var1 = var0.details;
      }

      if ((var4 & 2) != 0) {
         var2 = var0.odometerValue;
      }

      if ((var4 & 4) != 0) {
         var3 = var0.ibd;
      }

      return var0.copy(var1, var2, var3);
   }

   @NotNull
   @Override
   public String toString() {
      return "ServiceRecordCreateBodyDataAttributes(details=" + this.details + ", odometerValue=" + this.odometerValue + ", ibd=" + this.ibd + ")";
   }

   @Override
   public int hashCode() {
      int result = this.details.hashCode();
      result = result * 31 + (this.odometerValue == null ? 0 : this.odometerValue.hashCode());
      return result * 31 + (this.ibd == null ? 0 : this.ibd.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ServiceRecordCreateBodyDataAttributes var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.details, var2.details)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.odometerValue, var2.odometerValue) ? false : Intrinsics.areEqual(this.ibd, var2.ibd);
      }
   }
}
