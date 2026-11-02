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
   d1 = "\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0002\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\tH\u00c6\u0003J9\u0010\u0017\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\tH\u00c6\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001b\u001a\u00020\u001cH\u00d6\u0001J\t\u0010\u001d\u001a\u00020\u001eH\u00d6\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012\u00a8\u0006\u001f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/EntryDetailsCustomerReport;",
         "",
         "metaData",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/EntryDetailsCustomerReportMetaData;",
         "bike",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/CustomerReportBike;",
         "deactivatedRecords",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/DeactivatedRecords;",
         "nextServiceInformation",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/NextServiceInformation;",
         "(Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/EntryDetailsCustomerReportMetaData;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/CustomerReportBike;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/DeactivatedRecords;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/NextServiceInformation;)V",
         "getBike",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/CustomerReportBike;",
         "getDeactivatedRecords",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/DeactivatedRecords;",
         "getMetaData",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/EntryDetailsCustomerReportMetaData;",
         "getNextServiceInformation",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/NextServiceInformation;",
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
         "",
         "bdp-obc-digital-service-book-client"
   }
)
public final class EntryDetailsCustomerReport {
   @Nullable
   private final EntryDetailsCustomerReportMetaData metaData;
   @Nullable
   private final CustomerReportBike bike;
   @Nullable
   private final DeactivatedRecords deactivatedRecords;
   @Nullable
   private final NextServiceInformation nextServiceInformation;

   public EntryDetailsCustomerReport(
      @Json(name = "metaData") @Nullable EntryDetailsCustomerReportMetaData metaData,
      @Json(name = "bike") @Nullable CustomerReportBike bike,
      @Json(name = "deactivatedRecords") @Nullable DeactivatedRecords deactivatedRecords,
      @Json(name = "nextServiceInformation") @Nullable NextServiceInformation nextServiceInformation
   ) {
      this.metaData = metaData;
      this.bike = bike;
      this.deactivatedRecords = deactivatedRecords;
      this.nextServiceInformation = nextServiceInformation;
   }

   public EntryDetailsCustomerReport(
      EntryDetailsCustomerReportMetaData metaData,
      CustomerReportBike bike,
      DeactivatedRecords deactivatedRecords,
      NextServiceInformation nextServiceInformation,
      int mask,
      DefaultConstructorMarker marker
   ) {
      this(((mask & 1) != 0 ? null : metaData), ((mask & 2) != 0 ? null : bike), ((mask & 4) != 0 ? null : deactivatedRecords), ((mask & 8) != 0 ? null : nextServiceInformation));
   }

   @Nullable
   public final EntryDetailsCustomerReportMetaData getMetaData() {
      return this.metaData;
   }

   @Nullable
   public final CustomerReportBike getBike() {
      return this.bike;
   }

   @Nullable
   public final DeactivatedRecords getDeactivatedRecords() {
      return this.deactivatedRecords;
   }

   @Nullable
   public final NextServiceInformation getNextServiceInformation() {
      return this.nextServiceInformation;
   }

   @Nullable
   public final EntryDetailsCustomerReportMetaData component1() {
      return this.metaData;
   }

   @Nullable
   public final CustomerReportBike component2() {
      return this.bike;
   }

   @Nullable
   public final DeactivatedRecords component3() {
      return this.deactivatedRecords;
   }

   @Nullable
   public final NextServiceInformation component4() {
      return this.nextServiceInformation;
   }

   @NotNull
   public final EntryDetailsCustomerReport copy(
      @Json(name = "metaData") @Nullable EntryDetailsCustomerReportMetaData metaData,
      @Json(name = "bike") @Nullable CustomerReportBike bike,
      @Json(name = "deactivatedRecords") @Nullable DeactivatedRecords deactivatedRecords,
      @Json(name = "nextServiceInformation") @Nullable NextServiceInformation nextServiceInformation
   ) {
      return new EntryDetailsCustomerReport(metaData, bike, deactivatedRecords, nextServiceInformation);
   }

   public static EntryDetailsCustomerReport copy$default(
      EntryDetailsCustomerReport instance,
      EntryDetailsCustomerReportMetaData metaData,
      CustomerReportBike bike,
      DeactivatedRecords deactivatedRecords,
      NextServiceInformation nextServiceInformation,
      int mask,
      Object marker
   ) {
      if ((mask & 1) != 0) {
         metaData = instance.metaData;
      }

      if ((mask & 2) != 0) {
         bike = instance.bike;
      }

      if ((mask & 4) != 0) {
         deactivatedRecords = instance.deactivatedRecords;
      }

      if ((mask & 8) != 0) {
         nextServiceInformation = instance.nextServiceInformation;
      }

      return instance.copy(metaData, bike, deactivatedRecords, nextServiceInformation);
   }

   @NotNull
   @Override
   public String toString() {
      return "EntryDetailsCustomerReport(metaData="
         + this.metaData
         + ", bike="
         + this.bike
         + ", deactivatedRecords="
         + this.deactivatedRecords
         + ", nextServiceInformation="
         + this.nextServiceInformation
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.metaData == null ? 0 : this.metaData.hashCode();
      result = result * 31 + (this.bike == null ? 0 : this.bike.hashCode());
      result = result * 31 + (this.deactivatedRecords == null ? 0 : this.deactivatedRecords.hashCode());
      return result * 31 + (this.nextServiceInformation == null ? 0 : this.nextServiceInformation.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof EntryDetailsCustomerReport otherEntryDetailsCustomerReport)) {
         return false;
      } else if (!Intrinsics.areEqual(this.metaData, otherEntryDetailsCustomerReport.metaData)) {
         return false;
      } else if (!Intrinsics.areEqual(this.bike, otherEntryDetailsCustomerReport.bike)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.deactivatedRecords, otherEntryDetailsCustomerReport.deactivatedRecords)
            ? false
            : Intrinsics.areEqual(this.nextServiceInformation, otherEntryDetailsCustomerReport.nextServiceInformation);
      }
   }

   public EntryDetailsCustomerReport() {
      this(null, null, null, null, 15, null);
   }
}
