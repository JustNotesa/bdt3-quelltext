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
   d1 = "\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0003\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000b\u0012\u0010\b\u0003\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b\u00a2\u0006\u0002\u0010\u000eJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0010J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\u0011\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000bH\u00c6\u0003J\u0011\u0010 \u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000bH\u00c6\u0003Jb\u0010!\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t2\u0010\b\u0003\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000b2\u0010\b\u0003\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000bH\u00c6\u0001\u00a2\u0006\u0002\u0010\"J\u0013\u0010#\u001a\u00020\u00072\b\u0010$\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010%\u001a\u00020&H\u00d6\u0001J\t\u0010'\u001a\u00020\tH\u00d6\u0001R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a\u00a8\u0006(",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/CustomerReportComponent;",
         "",
         "typeVariant",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookTypeVariant;",
         "highestSpecialState",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/SpecialState;",
         "connected",
         "",
         "productName",
         "",
         "issues",
         "",
         "datapointValues",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/CustomerReportDataPointValue;",
         "(Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookTypeVariant;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/SpecialState;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V",
         "getConnected",
         "()Ljava/lang/Boolean;",
         "Ljava/lang/Boolean;",
         "getDatapointValues",
         "()Ljava/util/List;",
         "getHighestSpecialState",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/SpecialState;",
         "getIssues",
         "getProductName",
         "()Ljava/lang/String;",
         "getTypeVariant",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookTypeVariant;",
         "component1",
         "component2",
         "component3",
         "component4",
         "component5",
         "component6",
         "copy",
         "(Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookTypeVariant;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/SpecialState;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/CustomerReportComponent;",
         "equals",
         "other",
         "hashCode",
         "",
         "toString",
         "bdp-obc-digital-service-book-client"
   }
)
public final class CustomerReportComponent {
   @Nullable
   private final ServiceBookTypeVariant typeVariant;
   @Nullable
   private final SpecialState highestSpecialState;
   @Nullable
   private final Boolean connected;
   @Nullable
   private final String productName;
   @Nullable
   private final List<String> issues;
   @Nullable
   private final List<CustomerReportDataPointValue> datapointValues;

   public CustomerReportComponent(
      @Json(name = "typeVariant") @Nullable ServiceBookTypeVariant typeVariant,
      @Json(name = "highestSpecialState") @Nullable SpecialState highestSpecialState,
      @Json(name = "connected") @Nullable Boolean connected,
      @Json(name = "productName") @Nullable String productName,
      @Json(name = "issues") @Nullable List<String> issues,
      @Json(name = "datapointValues") @Nullable List<CustomerReportDataPointValue> datapointValues
   ) {
      this.typeVariant = typeVariant;
      this.highestSpecialState = highestSpecialState;
      this.connected = connected;
      this.productName = productName;
      this.issues = issues;
      this.datapointValues = datapointValues;
   }

   public CustomerReportComponent(
      ServiceBookTypeVariant typeVariant, SpecialState highestSpecialState, Boolean connected, String productName, List issues, List datapointValues, int mask, DefaultConstructorMarker marker
   ) {
      this(((mask & 1) != 0 ? null : typeVariant), ((mask & 2) != 0 ? null : highestSpecialState), ((mask & 4) != 0 ? null : connected), ((mask & 8) != 0 ? null : productName), ((mask & 16) != 0 ? null : issues), ((mask & 32) != 0 ? null : datapointValues));
   }

   @Nullable
   public final ServiceBookTypeVariant getTypeVariant() {
      return this.typeVariant;
   }

   @Nullable
   public final SpecialState getHighestSpecialState() {
      return this.highestSpecialState;
   }

   @Nullable
   public final Boolean getConnected() {
      return this.connected;
   }

   @Nullable
   public final String getProductName() {
      return this.productName;
   }

   @Nullable
   public final List<String> getIssues() {
      return this.issues;
   }

   @Nullable
   public final List<CustomerReportDataPointValue> getDatapointValues() {
      return this.datapointValues;
   }

   @Nullable
   public final ServiceBookTypeVariant component1() {
      return this.typeVariant;
   }

   @Nullable
   public final SpecialState component2() {
      return this.highestSpecialState;
   }

   @Nullable
   public final Boolean component3() {
      return this.connected;
   }

   @Nullable
   public final String component4() {
      return this.productName;
   }

   @Nullable
   public final List<String> component5() {
      return this.issues;
   }

   @Nullable
   public final List<CustomerReportDataPointValue> component6() {
      return this.datapointValues;
   }

   @NotNull
   public final CustomerReportComponent copy(
      @Json(name = "typeVariant") @Nullable ServiceBookTypeVariant typeVariant,
      @Json(name = "highestSpecialState") @Nullable SpecialState highestSpecialState,
      @Json(name = "connected") @Nullable Boolean connected,
      @Json(name = "productName") @Nullable String productName,
      @Json(name = "issues") @Nullable List<String> issues,
      @Json(name = "datapointValues") @Nullable List<CustomerReportDataPointValue> datapointValues
   ) {
      return new CustomerReportComponent(typeVariant, highestSpecialState, connected, productName, issues, datapointValues);
   }

   public static CustomerReportComponent copy$default(
      CustomerReportComponent instance, ServiceBookTypeVariant typeVariant, SpecialState highestSpecialState, Boolean connected, String productName, List issues, List datapointValues, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         typeVariant = instance.typeVariant;
      }

      if ((mask & 2) != 0) {
         highestSpecialState = instance.highestSpecialState;
      }

      if ((mask & 4) != 0) {
         connected = instance.connected;
      }

      if ((mask & 8) != 0) {
         productName = instance.productName;
      }

      if ((mask & 16) != 0) {
         issues = instance.issues;
      }

      if ((mask & 32) != 0) {
         datapointValues = instance.datapointValues;
      }

      return instance.copy(typeVariant, highestSpecialState, connected, productName, issues, datapointValues);
   }

   @NotNull
   @Override
   public String toString() {
      return "CustomerReportComponent(typeVariant="
         + this.typeVariant
         + ", highestSpecialState="
         + this.highestSpecialState
         + ", connected="
         + this.connected
         + ", productName="
         + this.productName
         + ", issues="
         + this.issues
         + ", datapointValues="
         + this.datapointValues
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.typeVariant == null ? 0 : this.typeVariant.hashCode();
      result = result * 31 + (this.highestSpecialState == null ? 0 : this.highestSpecialState.hashCode());
      result = result * 31 + (this.connected == null ? 0 : this.connected.hashCode());
      result = result * 31 + (this.productName == null ? 0 : this.productName.hashCode());
      result = result * 31 + (this.issues == null ? 0 : this.issues.hashCode());
      return result * 31 + (this.datapointValues == null ? 0 : this.datapointValues.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof CustomerReportComponent otherComponent)) {
         return false;
      } else if (this.typeVariant != otherComponent.typeVariant) {
         return false;
      } else if (this.highestSpecialState != otherComponent.highestSpecialState) {
         return false;
      } else if (!Intrinsics.areEqual(this.connected, otherComponent.connected)) {
         return false;
      } else if (!Intrinsics.areEqual(this.productName, otherComponent.productName)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.issues, otherComponent.issues) ? false : Intrinsics.areEqual(this.datapointValues, otherComponent.datapointValues);
      }
   }

   public CustomerReportComponent() {
      this(null, null, null, null, null, null, 63, null);
   }
}
