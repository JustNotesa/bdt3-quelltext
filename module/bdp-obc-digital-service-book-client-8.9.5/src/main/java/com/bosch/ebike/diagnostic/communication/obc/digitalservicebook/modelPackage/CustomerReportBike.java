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
   d1 = "\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0003\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0010\b\u0003\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\rJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\nH\u00c6\u0003J\u0011\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0007H\u00c6\u0003JQ\u0010\u001c\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0003\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\n2\u0010\b\u0003\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0007H\u00c6\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010 \u001a\u00020!H\u00d6\u0001J\t\u0010\"\u001a\u00020#H\u00d6\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013\u00a8\u0006$",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/CustomerReportBike;",
         "",
         "bikeInformation",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/CustomerReportBikeInformation;",
         "additionalInformation",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/CustomerReportAdditionalInformation;",
         "supportModes",
         "",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/CustomerReportSupportMode;",
         "statistics",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/CustomerReportStatistics;",
         "components",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/CustomerReportComponent;",
         "(Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/CustomerReportBikeInformation;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/CustomerReportAdditionalInformation;Ljava/util/List;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/CustomerReportStatistics;Ljava/util/List;)V",
         "getAdditionalInformation",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/CustomerReportAdditionalInformation;",
         "getBikeInformation",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/CustomerReportBikeInformation;",
         "getComponents",
         "()Ljava/util/List;",
         "getStatistics",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/CustomerReportStatistics;",
         "getSupportModes",
         "component1",
         "component2",
         "component3",
         "component4",
         "component5",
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
public final class CustomerReportBike {
   @Nullable
   private final CustomerReportBikeInformation bikeInformation;
   @Nullable
   private final CustomerReportAdditionalInformation additionalInformation;
   @Nullable
   private final List<CustomerReportSupportMode> supportModes;
   @Nullable
   private final CustomerReportStatistics statistics;
   @Nullable
   private final List<CustomerReportComponent> components;

   public CustomerReportBike(
      @Json(name = "bikeInformation") @Nullable CustomerReportBikeInformation bikeInformation,
      @Json(name = "additionalInformation") @Nullable CustomerReportAdditionalInformation additionalInformation,
      @Json(name = "supportModes") @Nullable List<CustomerReportSupportMode> supportModes,
      @Json(name = "statistics") @Nullable CustomerReportStatistics statistics,
      @Json(name = "components") @Nullable List<CustomerReportComponent> components
   ) {
      this.bikeInformation = bikeInformation;
      this.additionalInformation = additionalInformation;
      this.supportModes = supportModes;
      this.statistics = statistics;
      this.components = components;
   }

   public CustomerReportBike(
      CustomerReportBikeInformation bikeInformation,
      CustomerReportAdditionalInformation additionalInformation,
      List supportModes,
      CustomerReportStatistics statistics,
      List components,
      int mask,
      DefaultConstructorMarker marker
   ) {
      this(((mask & 1) != 0 ? null : bikeInformation), ((mask & 2) != 0 ? null : additionalInformation), ((mask & 4) != 0 ? null : supportModes), ((mask & 8) != 0 ? null : statistics), ((mask & 16) != 0 ? null : components));
   }

   @Nullable
   public final CustomerReportBikeInformation getBikeInformation() {
      return this.bikeInformation;
   }

   @Nullable
   public final CustomerReportAdditionalInformation getAdditionalInformation() {
      return this.additionalInformation;
   }

   @Nullable
   public final List<CustomerReportSupportMode> getSupportModes() {
      return this.supportModes;
   }

   @Nullable
   public final CustomerReportStatistics getStatistics() {
      return this.statistics;
   }

   @Nullable
   public final List<CustomerReportComponent> getComponents() {
      return this.components;
   }

   @Nullable
   public final CustomerReportBikeInformation component1() {
      return this.bikeInformation;
   }

   @Nullable
   public final CustomerReportAdditionalInformation component2() {
      return this.additionalInformation;
   }

   @Nullable
   public final List<CustomerReportSupportMode> component3() {
      return this.supportModes;
   }

   @Nullable
   public final CustomerReportStatistics component4() {
      return this.statistics;
   }

   @Nullable
   public final List<CustomerReportComponent> component5() {
      return this.components;
   }

   @NotNull
   public final CustomerReportBike copy(
      @Json(name = "bikeInformation") @Nullable CustomerReportBikeInformation bikeInformation,
      @Json(name = "additionalInformation") @Nullable CustomerReportAdditionalInformation additionalInformation,
      @Json(name = "supportModes") @Nullable List<CustomerReportSupportMode> supportModes,
      @Json(name = "statistics") @Nullable CustomerReportStatistics statistics,
      @Json(name = "components") @Nullable List<CustomerReportComponent> components
   ) {
      return new CustomerReportBike(bikeInformation, additionalInformation, supportModes, statistics, components);
   }

   public static CustomerReportBike copy$default(
      CustomerReportBike instance,
      CustomerReportBikeInformation bikeInformation,
      CustomerReportAdditionalInformation additionalInformation,
      List supportModes,
      CustomerReportStatistics statistics,
      List components,
      int mask,
      Object marker
   ) {
      if ((mask & 1) != 0) {
         bikeInformation = instance.bikeInformation;
      }

      if ((mask & 2) != 0) {
         additionalInformation = instance.additionalInformation;
      }

      if ((mask & 4) != 0) {
         supportModes = instance.supportModes;
      }

      if ((mask & 8) != 0) {
         statistics = instance.statistics;
      }

      if ((mask & 16) != 0) {
         components = instance.components;
      }

      return instance.copy(bikeInformation, additionalInformation, supportModes, statistics, components);
   }

   @NotNull
   @Override
   public String toString() {
      return "CustomerReportBike(bikeInformation="
         + this.bikeInformation
         + ", additionalInformation="
         + this.additionalInformation
         + ", supportModes="
         + this.supportModes
         + ", statistics="
         + this.statistics
         + ", components="
         + this.components
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.bikeInformation == null ? 0 : this.bikeInformation.hashCode();
      result = result * 31 + (this.additionalInformation == null ? 0 : this.additionalInformation.hashCode());
      result = result * 31 + (this.supportModes == null ? 0 : this.supportModes.hashCode());
      result = result * 31 + (this.statistics == null ? 0 : this.statistics.hashCode());
      return result * 31 + (this.components == null ? 0 : this.components.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof CustomerReportBike otherBike)) {
         return false;
      } else if (!Intrinsics.areEqual(this.bikeInformation, otherBike.bikeInformation)) {
         return false;
      } else if (!Intrinsics.areEqual(this.additionalInformation, otherBike.additionalInformation)) {
         return false;
      } else if (!Intrinsics.areEqual(this.supportModes, otherBike.supportModes)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.statistics, otherBike.statistics) ? false : Intrinsics.areEqual(this.components, otherBike.components);
      }
   }

   public CustomerReportBike() {
      this(null, null, null, null, null, 31, null);
   }
}
