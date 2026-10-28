package com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage;

import com.squareup.moshi.Json;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0010\b\u0003\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0002\u0010\u0007J\u0011\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J'\u0010\u000e\u001a\u00020\u00002\u0010\b\u0003\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0016",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ExtendedServiceRecordResponseData;",
         "",
         "serviceRecords",
         "",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceRecordResponseItem;",
         "deactivatedRecords",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/DeactivatedRecords;",
         "(Ljava/util/List;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/DeactivatedRecords;)V",
         "getDeactivatedRecords",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/DeactivatedRecords;",
         "getServiceRecords",
         "()Ljava/util/List;",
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
         "bdp-obc-digital-service-book-client"
   }
)
public final class ExtendedServiceRecordResponseData {
   @Nullable
   private final List<ServiceRecordResponseItem> serviceRecords;
   @Nullable
   private final DeactivatedRecords deactivatedRecords;

   public ExtendedServiceRecordResponseData(
      @Json(name = "serviceRecords") @Nullable List<ServiceRecordResponseItem> serviceRecords,
      @Json(name = "deactivatedRecords") @Nullable DeactivatedRecords deactivatedRecords
   ) {
      this.serviceRecords = serviceRecords;
      this.deactivatedRecords = deactivatedRecords;
   }

   public ExtendedServiceRecordResponseData(List var1, DeactivatedRecords var2, int var3, DefaultConstructorMarker var4) {
      if ((var3 & 1) != 0) {
         var1 = null;
      }

      if ((var3 & 2) != 0) {
         var2 = null;
      }

      this(var1, var2);
   }

   @Nullable
   public final List<ServiceRecordResponseItem> getServiceRecords() {
      return this.serviceRecords;
   }

   @Nullable
   public final DeactivatedRecords getDeactivatedRecords() {
      return this.deactivatedRecords;
   }

   @Nullable
   public final List<ServiceRecordResponseItem> component1() {
      return this.serviceRecords;
   }

   @Nullable
   public final DeactivatedRecords component2() {
      return this.deactivatedRecords;
   }

   @NotNull
   public final ExtendedServiceRecordResponseData copy(
      @Json(name = "serviceRecords") @Nullable List<ServiceRecordResponseItem> serviceRecords,
      @Json(name = "deactivatedRecords") @Nullable DeactivatedRecords deactivatedRecords
   ) {
      return new ExtendedServiceRecordResponseData(serviceRecords, deactivatedRecords);
   }

   public static ExtendedServiceRecordResponseData copy$default(
      ExtendedServiceRecordResponseData var0, List var1, DeactivatedRecords var2, int var3, Object var4
   ) {
      if ((var3 & 1) != 0) {
         var1 = var0.serviceRecords;
      }

      if ((var3 & 2) != 0) {
         var2 = var0.deactivatedRecords;
      }

      return var0.copy(var1, var2);
   }

   @NotNull
   @Override
   public String toString() {
      return "ExtendedServiceRecordResponseData(serviceRecords=" + this.serviceRecords + ", deactivatedRecords=" + this.deactivatedRecords + ")";
   }

   @Override
   public int hashCode() {
      int result = this.serviceRecords == null ? 0 : this.serviceRecords.hashCode();
      return result * 31 + (this.deactivatedRecords == null ? 0 : this.deactivatedRecords.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ExtendedServiceRecordResponseData var2)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.serviceRecords, var2.serviceRecords) ? false : Intrinsics.areEqual(this.deactivatedRecords, var2.deactivatedRecords);
      }
   }

   public ExtendedServiceRecordResponseData() {
      this(null, null, 3, null);
   }
}
