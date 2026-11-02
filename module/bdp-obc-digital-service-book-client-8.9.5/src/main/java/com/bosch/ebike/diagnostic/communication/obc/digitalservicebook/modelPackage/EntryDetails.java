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
   d1 = "\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Bo\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u00a2\u0006\u0002\u0010\u0013J\t\u0010&\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\rH\u00c6\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0001H\u00c6\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0010H\u00c6\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0012H\u00c6\u0003Js\u0010/\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u00012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u00c6\u0001J\u0013\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u00103\u001a\u00020\u0003H\u00d6\u0001J\t\u00104\u001a\u00020\u0005H\u00d6\u0001R\u0013\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0001\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\f\u001a\u0004\u0018\u00010\r\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010%\u00a8\u00065",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/EntryDetails;",
         "",
         "version",
         "",
         "toolVersion",
         "",
         "bike",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/BikeInformation;",
         "actuatorTest",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/EntryDetailsActuatorTest;",
         "inspection",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/EntryDetailsInspection;",
         "softwareUpdate",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/EntryDetailsSoftwareUpdate;",
         "configurationChange",
         "customerReport",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/EntryDetailsCustomerReport;",
         "bikeIdChange",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/EntryDetailsBikeIdChange;",
         "(ILjava/lang/String;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/BikeInformation;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/EntryDetailsActuatorTest;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/EntryDetailsInspection;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/EntryDetailsSoftwareUpdate;Ljava/lang/Object;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/EntryDetailsCustomerReport;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/EntryDetailsBikeIdChange;)V",
         "getActuatorTest",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/EntryDetailsActuatorTest;",
         "getBike",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/BikeInformation;",
         "getBikeIdChange",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/EntryDetailsBikeIdChange;",
         "getConfigurationChange",
         "()Ljava/lang/Object;",
         "getCustomerReport",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/EntryDetailsCustomerReport;",
         "getInspection",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/EntryDetailsInspection;",
         "getSoftwareUpdate",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/EntryDetailsSoftwareUpdate;",
         "getToolVersion",
         "()Ljava/lang/String;",
         "getVersion",
         "()I",
         "component1",
         "component2",
         "component3",
         "component4",
         "component5",
         "component6",
         "component7",
         "component8",
         "component9",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "toString",
         "bdp-obc-digital-service-book-client"
   }
)
public final class EntryDetails {
   private final int version;
   @Nullable
   private final String toolVersion;
   @Nullable
   private final BikeInformation bike;
   @Nullable
   private final EntryDetailsActuatorTest actuatorTest;
   @Nullable
   private final EntryDetailsInspection inspection;
   @Nullable
   private final EntryDetailsSoftwareUpdate softwareUpdate;
   @Nullable
   private final Object configurationChange;
   @Nullable
   private final EntryDetailsCustomerReport customerReport;
   @Nullable
   private final EntryDetailsBikeIdChange bikeIdChange;

   public EntryDetails(
      @Json(name = "version") int version,
      @Json(name = "toolVersion") @Nullable String toolVersion,
      @Json(name = "bike") @Nullable BikeInformation bike,
      @Json(name = "actuatorTest") @Nullable EntryDetailsActuatorTest actuatorTest,
      @Json(name = "inspection") @Nullable EntryDetailsInspection inspection,
      @Json(name = "softwareUpdate") @Nullable EntryDetailsSoftwareUpdate softwareUpdate,
      @Json(name = "configurationChange") @Nullable Object configurationChange,
      @Json(name = "customerReport") @Nullable EntryDetailsCustomerReport customerReport,
      @Json(name = "bikeIdChange") @Nullable EntryDetailsBikeIdChange bikeIdChange
   ) {
      this.version = version;
      this.toolVersion = toolVersion;
      this.bike = bike;
      this.actuatorTest = actuatorTest;
      this.inspection = inspection;
      this.softwareUpdate = softwareUpdate;
      this.configurationChange = configurationChange;
      this.customerReport = customerReport;
      this.bikeIdChange = bikeIdChange;
   }

   public EntryDetails(
      int version,
      String toolVersion,
      BikeInformation bike,
      EntryDetailsActuatorTest actuatorTest,
      EntryDetailsInspection inspection,
      EntryDetailsSoftwareUpdate softwareUpdate,
      Object configurationChange,
      EntryDetailsCustomerReport customerReport,
      EntryDetailsBikeIdChange bikeIdChange,
      int mask,
      DefaultConstructorMarker marker
   ) {
      this(version, ((mask & 2) != 0 ? null : toolVersion), ((mask & 4) != 0 ? null : bike), ((mask & 8) != 0 ? null : actuatorTest), ((mask & 16) != 0 ? null : inspection), ((mask & 32) != 0 ? null : softwareUpdate), ((mask & 64) != 0 ? null : configurationChange), ((mask & 128) != 0 ? null : customerReport), ((mask & 256) != 0 ? null : bikeIdChange));
   }

   public final int getVersion() {
      return this.version;
   }

   @Nullable
   public final String getToolVersion() {
      return this.toolVersion;
   }

   @Nullable
   public final BikeInformation getBike() {
      return this.bike;
   }

   @Nullable
   public final EntryDetailsActuatorTest getActuatorTest() {
      return this.actuatorTest;
   }

   @Nullable
   public final EntryDetailsInspection getInspection() {
      return this.inspection;
   }

   @Nullable
   public final EntryDetailsSoftwareUpdate getSoftwareUpdate() {
      return this.softwareUpdate;
   }

   @Nullable
   public final Object getConfigurationChange() {
      return this.configurationChange;
   }

   @Nullable
   public final EntryDetailsCustomerReport getCustomerReport() {
      return this.customerReport;
   }

   @Nullable
   public final EntryDetailsBikeIdChange getBikeIdChange() {
      return this.bikeIdChange;
   }

   public final int component1() {
      return this.version;
   }

   @Nullable
   public final String component2() {
      return this.toolVersion;
   }

   @Nullable
   public final BikeInformation component3() {
      return this.bike;
   }

   @Nullable
   public final EntryDetailsActuatorTest component4() {
      return this.actuatorTest;
   }

   @Nullable
   public final EntryDetailsInspection component5() {
      return this.inspection;
   }

   @Nullable
   public final EntryDetailsSoftwareUpdate component6() {
      return this.softwareUpdate;
   }

   @Nullable
   public final Object component7() {
      return this.configurationChange;
   }

   @Nullable
   public final EntryDetailsCustomerReport component8() {
      return this.customerReport;
   }

   @Nullable
   public final EntryDetailsBikeIdChange component9() {
      return this.bikeIdChange;
   }

   @NotNull
   public final EntryDetails copy(
      @Json(name = "version") int version,
      @Json(name = "toolVersion") @Nullable String toolVersion,
      @Json(name = "bike") @Nullable BikeInformation bike,
      @Json(name = "actuatorTest") @Nullable EntryDetailsActuatorTest actuatorTest,
      @Json(name = "inspection") @Nullable EntryDetailsInspection inspection,
      @Json(name = "softwareUpdate") @Nullable EntryDetailsSoftwareUpdate softwareUpdate,
      @Json(name = "configurationChange") @Nullable Object configurationChange,
      @Json(name = "customerReport") @Nullable EntryDetailsCustomerReport customerReport,
      @Json(name = "bikeIdChange") @Nullable EntryDetailsBikeIdChange bikeIdChange
   ) {
      return new EntryDetails(version, toolVersion, bike, actuatorTest, inspection, softwareUpdate, configurationChange, customerReport, bikeIdChange);
   }

   public static EntryDetails copy$default(
      EntryDetails instance,
      int version,
      String toolVersion,
      BikeInformation bike,
      EntryDetailsActuatorTest actuatorTest,
      EntryDetailsInspection inspection,
      EntryDetailsSoftwareUpdate softwareUpdate,
      Object configurationChange,
      EntryDetailsCustomerReport customerReport,
      EntryDetailsBikeIdChange bikeIdChange,
      int mask,
      Object marker
   ) {
      if ((mask & 1) != 0) {
         version = instance.version;
      }

      if ((mask & 2) != 0) {
         toolVersion = instance.toolVersion;
      }

      if ((mask & 4) != 0) {
         bike = instance.bike;
      }

      if ((mask & 8) != 0) {
         actuatorTest = instance.actuatorTest;
      }

      if ((mask & 16) != 0) {
         inspection = instance.inspection;
      }

      if ((mask & 32) != 0) {
         softwareUpdate = instance.softwareUpdate;
      }

      if ((mask & 64) != 0) {
         configurationChange = instance.configurationChange;
      }

      if ((mask & 128) != 0) {
         customerReport = instance.customerReport;
      }

      if ((mask & 256) != 0) {
         bikeIdChange = instance.bikeIdChange;
      }

      return instance.copy(version, toolVersion, bike, actuatorTest, inspection, softwareUpdate, configurationChange, customerReport, bikeIdChange);
   }

   @NotNull
   @Override
   public String toString() {
      return "EntryDetails(version="
         + this.version
         + ", toolVersion="
         + this.toolVersion
         + ", bike="
         + this.bike
         + ", actuatorTest="
         + this.actuatorTest
         + ", inspection="
         + this.inspection
         + ", softwareUpdate="
         + this.softwareUpdate
         + ", configurationChange="
         + this.configurationChange
         + ", customerReport="
         + this.customerReport
         + ", bikeIdChange="
         + this.bikeIdChange
         + ")";
   }

   @Override
   public int hashCode() {
      int result = Integer.hashCode(this.version);
      result = result * 31 + (this.toolVersion == null ? 0 : this.toolVersion.hashCode());
      result = result * 31 + (this.bike == null ? 0 : this.bike.hashCode());
      result = result * 31 + (this.actuatorTest == null ? 0 : this.actuatorTest.hashCode());
      result = result * 31 + (this.inspection == null ? 0 : this.inspection.hashCode());
      result = result * 31 + (this.softwareUpdate == null ? 0 : this.softwareUpdate.hashCode());
      result = result * 31 + (this.configurationChange == null ? 0 : this.configurationChange.hashCode());
      result = result * 31 + (this.customerReport == null ? 0 : this.customerReport.hashCode());
      return result * 31 + (this.bikeIdChange == null ? 0 : this.bikeIdChange.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof EntryDetails otherEntryDetails)) {
         return false;
      } else if (this.version != otherEntryDetails.version) {
         return false;
      } else if (!Intrinsics.areEqual(this.toolVersion, otherEntryDetails.toolVersion)) {
         return false;
      } else if (!Intrinsics.areEqual(this.bike, otherEntryDetails.bike)) {
         return false;
      } else if (!Intrinsics.areEqual(this.actuatorTest, otherEntryDetails.actuatorTest)) {
         return false;
      } else if (!Intrinsics.areEqual(this.inspection, otherEntryDetails.inspection)) {
         return false;
      } else if (!Intrinsics.areEqual(this.softwareUpdate, otherEntryDetails.softwareUpdate)) {
         return false;
      } else if (!Intrinsics.areEqual(this.configurationChange, otherEntryDetails.configurationChange)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.customerReport, otherEntryDetails.customerReport) ? false : Intrinsics.areEqual(this.bikeIdChange, otherEntryDetails.bikeIdChange);
      }
   }
}
