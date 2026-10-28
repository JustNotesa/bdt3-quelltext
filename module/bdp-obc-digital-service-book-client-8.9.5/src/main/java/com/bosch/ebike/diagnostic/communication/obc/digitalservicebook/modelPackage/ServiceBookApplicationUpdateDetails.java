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
   d1 = "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J+\u0010\u0010\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0005H\u00d6\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookApplicationUpdateDetails;",
         "",
         "version",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookApplicationUpdateDetailsVersion;",
         "id",
         "",
         "longName",
         "(Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookApplicationUpdateDetailsVersion;Ljava/lang/String;Ljava/lang/String;)V",
         "getId",
         "()Ljava/lang/String;",
         "getLongName",
         "getVersion",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookApplicationUpdateDetailsVersion;",
         "component1",
         "component2",
         "component3",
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
public final class ServiceBookApplicationUpdateDetails {
   @NotNull
   private final ServiceBookApplicationUpdateDetailsVersion version;
   @Nullable
   private final String id;
   @Nullable
   private final String longName;

   public ServiceBookApplicationUpdateDetails(
      @Json(name = "version") @NotNull ServiceBookApplicationUpdateDetailsVersion version,
      @Json(name = "id") @Nullable String id,
      @Json(name = "longName") @Nullable String longName
   ) {
      super();
      Intrinsics.checkNotNullParameter(version, "version");
      this.version = version;
      this.id = id;
      this.longName = longName;
   }

   public ServiceBookApplicationUpdateDetails(
      ServiceBookApplicationUpdateDetailsVersion var1, String var2, String var3, int var4, DefaultConstructorMarker var5
   ) {
      if ((var4 & 2) != 0) {
         var2 = null;
      }

      if ((var4 & 4) != 0) {
         var3 = null;
      }

      this(var1, var2, var3);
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

   @NotNull
   public final ServiceBookApplicationUpdateDetails copy(
      @Json(name = "version") @NotNull ServiceBookApplicationUpdateDetailsVersion version,
      @Json(name = "id") @Nullable String id,
      @Json(name = "longName") @Nullable String longName
   ) {
      Intrinsics.checkNotNullParameter(version, "version");
      return new ServiceBookApplicationUpdateDetails(version, id, longName);
   }

   public static ServiceBookApplicationUpdateDetails copy$default(
      ServiceBookApplicationUpdateDetails var0, ServiceBookApplicationUpdateDetailsVersion var1, String var2, String var3, int var4, Object var5
   ) {
      if ((var4 & 1) != 0) {
         var1 = var0.version;
      }

      if ((var4 & 2) != 0) {
         var2 = var0.id;
      }

      if ((var4 & 4) != 0) {
         var3 = var0.longName;
      }

      return var0.copy(var1, var2, var3);
   }

   @NotNull
   @Override
   public String toString() {
      return "ServiceBookApplicationUpdateDetails(version=" + this.version + ", id=" + this.id + ", longName=" + this.longName + ")";
   }

   @Override
   public int hashCode() {
      int result = this.version.hashCode();
      result = result * 31 + (this.id == null ? 0 : this.id.hashCode());
      return result * 31 + (this.longName == null ? 0 : this.longName.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ServiceBookApplicationUpdateDetails var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.version, var2.version)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.id, var2.id) ? false : Intrinsics.areEqual(this.longName, var2.longName);
      }
   }
}
