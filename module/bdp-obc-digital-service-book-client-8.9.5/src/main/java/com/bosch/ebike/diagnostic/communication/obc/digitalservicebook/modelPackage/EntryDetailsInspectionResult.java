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
   d1 = "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\tH\u00c6\u0003J5\u0010\u0017\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\tH\u00c6\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001b\u001a\u00020\u001cH\u00d6\u0001J\t\u0010\u001d\u001a\u00020\tH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012\u00a8\u0006\u001e",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/EntryDetailsInspectionResult;",
         "",
         "categoryType",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookCategoryType;",
         "services",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/EntryDetailsInspectionResultServices;",
         "typeVariant",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookTypeVariant;",
         "productName",
         "",
         "(Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookCategoryType;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/EntryDetailsInspectionResultServices;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookTypeVariant;Ljava/lang/String;)V",
         "getCategoryType",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookCategoryType;",
         "getProductName",
         "()Ljava/lang/String;",
         "getServices",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/EntryDetailsInspectionResultServices;",
         "getTypeVariant",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookTypeVariant;",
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
         "bdp-obc-digital-service-book-client"
   }
)
public final class EntryDetailsInspectionResult {
   @NotNull
   private final ServiceBookCategoryType categoryType;
   @NotNull
   private final EntryDetailsInspectionResultServices services;
   @Nullable
   private final ServiceBookTypeVariant typeVariant;
   @Nullable
   private final String productName;

   public EntryDetailsInspectionResult(
      @Json(name = "categoryType") @NotNull ServiceBookCategoryType categoryType,
      @Json(name = "services") @NotNull EntryDetailsInspectionResultServices services,
      @Json(name = "typeVariant") @Nullable ServiceBookTypeVariant typeVariant,
      @Json(name = "productName") @Nullable String productName
   ) {
      super();
      Intrinsics.checkNotNullParameter(categoryType, "categoryType");
      Intrinsics.checkNotNullParameter(services, "services");
      this.categoryType = categoryType;
      this.services = services;
      this.typeVariant = typeVariant;
      this.productName = productName;
   }

   public EntryDetailsInspectionResult(
      ServiceBookCategoryType categoryType,
      EntryDetailsInspectionResultServices services,
      ServiceBookTypeVariant typeVariant,
      String productName,
      int mask,
      DefaultConstructorMarker marker
   ) {
      this(categoryType, services, ((mask & 4) != 0 ? null : typeVariant), ((mask & 8) != 0 ? null : productName));
   }

   @NotNull
   public final ServiceBookCategoryType getCategoryType() {
      return this.categoryType;
   }

   @NotNull
   public final EntryDetailsInspectionResultServices getServices() {
      return this.services;
   }

   @Nullable
   public final ServiceBookTypeVariant getTypeVariant() {
      return this.typeVariant;
   }

   @Nullable
   public final String getProductName() {
      return this.productName;
   }

   @NotNull
   public final ServiceBookCategoryType component1() {
      return this.categoryType;
   }

   @NotNull
   public final EntryDetailsInspectionResultServices component2() {
      return this.services;
   }

   @Nullable
   public final ServiceBookTypeVariant component3() {
      return this.typeVariant;
   }

   @Nullable
   public final String component4() {
      return this.productName;
   }

   @NotNull
   public final EntryDetailsInspectionResult copy(
      @Json(name = "categoryType") @NotNull ServiceBookCategoryType categoryType,
      @Json(name = "services") @NotNull EntryDetailsInspectionResultServices services,
      @Json(name = "typeVariant") @Nullable ServiceBookTypeVariant typeVariant,
      @Json(name = "productName") @Nullable String productName
   ) {
      Intrinsics.checkNotNullParameter(categoryType, "categoryType");
      Intrinsics.checkNotNullParameter(services, "services");
      return new EntryDetailsInspectionResult(categoryType, services, typeVariant, productName);
   }

   public static EntryDetailsInspectionResult copy$default(
      EntryDetailsInspectionResult instance,
      ServiceBookCategoryType categoryType,
      EntryDetailsInspectionResultServices services,
      ServiceBookTypeVariant typeVariant,
      String productName,
      int mask,
      Object marker
   ) {
      if ((mask & 1) != 0) {
         categoryType = instance.categoryType;
      }

      if ((mask & 2) != 0) {
         services = instance.services;
      }

      if ((mask & 4) != 0) {
         typeVariant = instance.typeVariant;
      }

      if ((mask & 8) != 0) {
         productName = instance.productName;
      }

      return instance.copy(categoryType, services, typeVariant, productName);
   }

   @NotNull
   @Override
   public String toString() {
      return "EntryDetailsInspectionResult(categoryType="
         + this.categoryType
         + ", services="
         + this.services
         + ", typeVariant="
         + this.typeVariant
         + ", productName="
         + this.productName
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.categoryType.hashCode();
      result = result * 31 + this.services.hashCode();
      result = result * 31 + (this.typeVariant == null ? 0 : this.typeVariant.hashCode());
      return result * 31 + (this.productName == null ? 0 : this.productName.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof EntryDetailsInspectionResult otherEntryDetailsInspectionResult)) {
         return false;
      } else if (this.categoryType != otherEntryDetailsInspectionResult.categoryType) {
         return false;
      } else if (!Intrinsics.areEqual(this.services, otherEntryDetailsInspectionResult.services)) {
         return false;
      } else {
         return this.typeVariant != otherEntryDetailsInspectionResult.typeVariant ? false : Intrinsics.areEqual(this.productName, otherEntryDetailsInspectionResult.productName);
      }
   }
}
