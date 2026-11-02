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
   d1 = "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\bH\u00c6\u0003\u00a2\u0006\u0002\u0010\fJ<\u0010\u0015\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\bH\u00c6\u0001\u00a2\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001J\t\u0010\u001b\u001a\u00020\u0005H\u00d6\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u0007\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010\u00a8\u0006\u001c",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookAssistModeUpdateDetails;",
         "",
         "version",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookApplicationUpdateDetailsVersion;",
         "id",
         "",
         "longName",
         "isActive",
         "",
         "(Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookApplicationUpdateDetailsVersion;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V",
         "getId",
         "()Ljava/lang/String;",
         "()Ljava/lang/Boolean;",
         "Ljava/lang/Boolean;",
         "getLongName",
         "getVersion",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookApplicationUpdateDetailsVersion;",
         "component1",
         "component2",
         "component3",
         "component4",
         "copy",
         "(Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookApplicationUpdateDetailsVersion;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookAssistModeUpdateDetails;",
         "equals",
         "other",
         "hashCode",
         "",
         "toString",
         "bdp-obc-digital-service-book-client"
   }
)
public final class ServiceBookAssistModeUpdateDetails {
   @NotNull
   private final ServiceBookApplicationUpdateDetailsVersion version;
   @Nullable
   private final String id;
   @Nullable
   private final String longName;
   @Nullable
   private final Boolean isActive;

   public ServiceBookAssistModeUpdateDetails(
      @Json(name = "version") @NotNull ServiceBookApplicationUpdateDetailsVersion version,
      @Json(name = "id") @Nullable String id,
      @Json(name = "longName") @Nullable String longName,
      @Json(name = "isActive") @Nullable Boolean isActive
   ) {
      super();
      Intrinsics.checkNotNullParameter(version, "version");
      this.version = version;
      this.id = id;
      this.longName = longName;
      this.isActive = isActive;
   }

   public ServiceBookAssistModeUpdateDetails(
      ServiceBookApplicationUpdateDetailsVersion version, String id, String longName, Boolean isActive, int mask, DefaultConstructorMarker marker
   ) {
      this(version, ((mask & 2) != 0 ? null : id), ((mask & 4) != 0 ? null : longName), ((mask & 8) != 0 ? null : isActive));
   }

   @NotNull
   public final ServiceBookApplicationUpdateDetailsVersion getVersion() {
      return this.version;
   }

   @Nullable
   public final String getId() {
      return this.id;
   }

   @Nullable
   public final String getLongName() {
      return this.longName;
   }

   @Nullable
   public final Boolean isActive() {
      return this.isActive;
   }

   @NotNull
   public final ServiceBookApplicationUpdateDetailsVersion component1() {
      return this.version;
   }

   @Nullable
   public final String component2() {
      return this.id;
   }

   @Nullable
   public final String component3() {
      return this.longName;
   }

   @Nullable
   public final Boolean component4() {
      return this.isActive;
   }

   @NotNull
   public final ServiceBookAssistModeUpdateDetails copy(
      @Json(name = "version") @NotNull ServiceBookApplicationUpdateDetailsVersion version,
      @Json(name = "id") @Nullable String id,
      @Json(name = "longName") @Nullable String longName,
      @Json(name = "isActive") @Nullable Boolean isActive
   ) {
      Intrinsics.checkNotNullParameter(version, "version");
      return new ServiceBookAssistModeUpdateDetails(version, id, longName, isActive);
   }

   public static ServiceBookAssistModeUpdateDetails copy$default(
      ServiceBookAssistModeUpdateDetails instance, ServiceBookApplicationUpdateDetailsVersion version, String id, String longName, Boolean isActive, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         version = instance.version;
      }

      if ((mask & 2) != 0) {
         id = instance.id;
      }

      if ((mask & 4) != 0) {
         longName = instance.longName;
      }

      if ((mask & 8) != 0) {
         isActive = instance.isActive;
      }

      return instance.copy(version, id, longName, isActive);
   }

   @NotNull
   @Override
   public String toString() {
      return "ServiceBookAssistModeUpdateDetails(version="
         + this.version
         + ", id="
         + this.id
         + ", longName="
         + this.longName
         + ", isActive="
         + this.isActive
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.version.hashCode();
      result = result * 31 + (this.id == null ? 0 : this.id.hashCode());
      result = result * 31 + (this.longName == null ? 0 : this.longName.hashCode());
      return result * 31 + (this.isActive == null ? 0 : this.isActive.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ServiceBookAssistModeUpdateDetails otherAssistModeDetails)) {
         return false;
      } else if (!Intrinsics.areEqual(this.version, otherAssistModeDetails.version)) {
         return false;
      } else if (!Intrinsics.areEqual(this.id, otherAssistModeDetails.id)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.longName, otherAssistModeDetails.longName) ? false : Intrinsics.areEqual(this.isActive, otherAssistModeDetails.isActive);
      }
   }
}
