package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc;

import com.bosch.ebike.bes3.messagebus.BikeCategoryEnumType.BikeCategoryEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.BduApplications;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.IdentificationData;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.vdurmont.semver4j.Semver;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u00a2\u0006\u0002\u0010\u0011J\u0015\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u00c6\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u000eH\u00c6\u0003J\t\u0010%\u001a\u00020\u0010H\u00c6\u0003Je\u0010&\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u00c6\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010*\u001a\u00020+H\u00d6\u0001J\t\u0010,\u001a\u00020\tH\u00d6\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u000f\u001a\u00020\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\f\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001d\u00a8\u0006-",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/BikeInformation;",
         "",
         "identificationData",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/IdentificationData;",
         "applications",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/BduApplications;",
         "oemBrandIdentifier",
         "",
         "bikeId",
         "Ljava/util/UUID;",
         "oemBikeId",
         "bikeCategory",
         "Lcom/bosch/ebike/bes3/messagebus/BikeCategoryEnumType$BikeCategoryEnum;",
         "bdpVersion",
         "Lcom/vdurmont/semver4j/Semver;",
         "(Ljava/util/Map;Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/BduApplications;Ljava/lang/String;Ljava/util/UUID;Ljava/lang/String;Lcom/bosch/ebike/bes3/messagebus/BikeCategoryEnumType$BikeCategoryEnum;Lcom/vdurmont/semver4j/Semver;)V",
         "getApplications",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/BduApplications;",
         "getBdpVersion",
         "()Lcom/vdurmont/semver4j/Semver;",
         "getBikeCategory",
         "()Lcom/bosch/ebike/bes3/messagebus/BikeCategoryEnumType$BikeCategoryEnum;",
         "getBikeId",
         "()Ljava/util/UUID;",
         "getIdentificationData",
         "()Ljava/util/Map;",
         "getOemBikeId",
         "()Ljava/lang/String;",
         "getOemBrandIdentifier",
         "component1",
         "component2",
         "component3",
         "component4",
         "component5",
         "component6",
         "component7",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "domain-framework"
   }
)
public final class BikeInformation {
   @NotNull
   private final Map<Component, IdentificationData> identificationData;
   @Nullable
   private final BduApplications applications;
   @Nullable
   private final String oemBrandIdentifier;
   @Nullable
   private final UUID bikeId;
   @Nullable
   private final String oemBikeId;
   @Nullable
   private final BikeCategoryEnum bikeCategory;
   @NotNull
   private final Semver bdpVersion;

   public BikeInformation(
      @NotNull Map<Component, ? extends IdentificationData> identificationData,
      @Nullable BduApplications applications,
      @Nullable String oemBrandIdentifier,
      @Nullable UUID bikeId,
      @Nullable String oemBikeId,
      @Nullable BikeCategoryEnum bikeCategory,
      @NotNull Semver bdpVersion
   ) {
      super();
      Intrinsics.checkNotNullParameter(identificationData, "identificationData");
      Intrinsics.checkNotNullParameter(bdpVersion, "bdpVersion");
      this.identificationData = (Map)identificationData;
      this.applications = applications;
      this.oemBrandIdentifier = oemBrandIdentifier;
      this.bikeId = bikeId;
      this.oemBikeId = oemBikeId;
      this.bikeCategory = bikeCategory;
      this.bdpVersion = bdpVersion;
   }

   @NotNull
   public final Map<Component, IdentificationData> getIdentificationData() {
      return this.identificationData;
   }

   @Nullable
   public final BduApplications getApplications() {
      return this.applications;
   }

   @Nullable
   public final String getOemBrandIdentifier() {
      return this.oemBrandIdentifier;
   }

   @Nullable
   public final UUID getBikeId() {
      return this.bikeId;
   }

   @Nullable
   public final String getOemBikeId() {
      return this.oemBikeId;
   }

   @Nullable
   public final BikeCategoryEnum getBikeCategory() {
      return this.bikeCategory;
   }

   @NotNull
   public final Semver getBdpVersion() {
      return this.bdpVersion;
   }

   @NotNull
   public final Map<Component, IdentificationData> component1() {
      return this.identificationData;
   }

   @Nullable
   public final BduApplications component2() {
      return this.applications;
   }

   @Nullable
   public final String component3() {
      return this.oemBrandIdentifier;
   }

   @Nullable
   public final UUID component4() {
      return this.bikeId;
   }

   @Nullable
   public final String component5() {
      return this.oemBikeId;
   }

   @Nullable
   public final BikeCategoryEnum component6() {
      return this.bikeCategory;
   }

   @NotNull
   public final Semver component7() {
      return this.bdpVersion;
   }

   @NotNull
   public final BikeInformation copy(
      @NotNull Map<Component, ? extends IdentificationData> identificationData,
      @Nullable BduApplications applications,
      @Nullable String oemBrandIdentifier,
      @Nullable UUID bikeId,
      @Nullable String oemBikeId,
      @Nullable BikeCategoryEnum bikeCategory,
      @NotNull Semver bdpVersion
   ) {
      Intrinsics.checkNotNullParameter(identificationData, "identificationData");
      Intrinsics.checkNotNullParameter(bdpVersion, "bdpVersion");
      return new BikeInformation(identificationData, applications, oemBrandIdentifier, bikeId, oemBikeId, bikeCategory, bdpVersion);
   }

   public static BikeInformation copy$default(
      BikeInformation original, Map identificationData, BduApplications applications, String oemBrandIdentifier, UUID bikeId, String oemBikeId, BikeCategoryEnum bikeCategory, Semver bdpVersion, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         identificationData = original.identificationData;
      }

      if ((mask & 2) != 0) {
         applications = original.applications;
      }

      if ((mask & 4) != 0) {
         oemBrandIdentifier = original.oemBrandIdentifier;
      }

      if ((mask & 8) != 0) {
         bikeId = original.bikeId;
      }

      if ((mask & 16) != 0) {
         oemBikeId = original.oemBikeId;
      }

      if ((mask & 32) != 0) {
         bikeCategory = original.bikeCategory;
      }

      if ((mask & 64) != 0) {
         bdpVersion = original.bdpVersion;
      }

      return original.copy(identificationData, applications, oemBrandIdentifier, bikeId, oemBikeId, bikeCategory, bdpVersion);
   }

   @NotNull
   @Override
   public String toString() {
      return "BikeInformation(identificationData="
         + this.identificationData
         + ", applications="
         + this.applications
         + ", oemBrandIdentifier="
         + this.oemBrandIdentifier
         + ", bikeId="
         + this.bikeId
         + ", oemBikeId="
         + this.oemBikeId
         + ", bikeCategory="
         + this.bikeCategory
         + ", bdpVersion="
         + this.bdpVersion
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.identificationData.hashCode();
      result = result * 31 + (this.applications == null ? 0 : this.applications.hashCode());
      result = result * 31 + (this.oemBrandIdentifier == null ? 0 : this.oemBrandIdentifier.hashCode());
      result = result * 31 + (this.bikeId == null ? 0 : this.bikeId.hashCode());
      result = result * 31 + (this.oemBikeId == null ? 0 : this.oemBikeId.hashCode());
      result = result * 31 + (this.bikeCategory == null ? 0 : this.bikeCategory.hashCode());
      return result * 31 + this.bdpVersion.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof BikeInformation bikeInformation)) {
         return false;
      } else if (!Intrinsics.areEqual(this.identificationData, bikeInformation.identificationData)) {
         return false;
      } else if (!Intrinsics.areEqual(this.applications, bikeInformation.applications)) {
         return false;
      } else if (!Intrinsics.areEqual(this.oemBrandIdentifier, bikeInformation.oemBrandIdentifier)) {
         return false;
      } else if (!Intrinsics.areEqual(this.bikeId, bikeInformation.bikeId)) {
         return false;
      } else if (!Intrinsics.areEqual(this.oemBikeId, bikeInformation.oemBikeId)) {
         return false;
      } else {
         return this.bikeCategory != bikeInformation.bikeCategory ? false : Intrinsics.areEqual(this.bdpVersion, bikeInformation.bdpVersion);
      }
   }
}
