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
   d1 = "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u001d\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\fJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0010J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0015J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0010Jb\u0010\u001e\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020\u00032\b\u0010!\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\"\u001a\u00020\u0007H\u00d6\u0001J\t\u0010#\u001a\u00020\u0005H\u00d6\u0001R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0002\u0010\u0010R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000b\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015\u00a8\u0006$",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/CustomerReportSupportMode;",
         "",
         "isActive",
         "",
         "id",
         "",
         "version",
         "",
         "shortName",
         "longName",
         "application",
         "isUserAdjusted",
         "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V",
         "getApplication",
         "()Ljava/lang/String;",
         "getId",
         "()Ljava/lang/Boolean;",
         "Ljava/lang/Boolean;",
         "getLongName",
         "getShortName",
         "getVersion",
         "()Ljava/lang/Integer;",
         "Ljava/lang/Integer;",
         "component1",
         "component2",
         "component3",
         "component4",
         "component5",
         "component6",
         "component7",
         "copy",
         "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/CustomerReportSupportMode;",
         "equals",
         "other",
         "hashCode",
         "toString",
         "bdp-obc-digital-service-book-client"
   }
)
public final class CustomerReportSupportMode {
   @Nullable
   private final Boolean isActive;
   @Nullable
   private final String id;
   @Nullable
   private final Integer version;
   @Nullable
   private final String shortName;
   @Nullable
   private final String longName;
   @Nullable
   private final String application;
   @Nullable
   private final Boolean isUserAdjusted;

   public CustomerReportSupportMode(
      @Json(name = "isActive") @Nullable Boolean isActive,
      @Json(name = "id") @Nullable String id,
      @Json(name = "version") @Nullable Integer version,
      @Json(name = "shortName") @Nullable String shortName,
      @Json(name = "longName") @Nullable String longName,
      @Json(name = "application") @Nullable String application,
      @Json(name = "isUserAdjusted") @Nullable Boolean isUserAdjusted
   ) {
      this.isActive = isActive;
      this.id = id;
      this.version = version;
      this.shortName = shortName;
      this.longName = longName;
      this.application = application;
      this.isUserAdjusted = isUserAdjusted;
   }

   public CustomerReportSupportMode(
      Boolean var1, String var2, Integer var3, String var4, String var5, String var6, Boolean var7, int var8, DefaultConstructorMarker var9
   ) {
      if ((var8 & 1) != 0) {
         var1 = null;
      }

      if ((var8 & 2) != 0) {
         var2 = null;
      }

      if ((var8 & 4) != 0) {
         var3 = null;
      }

      if ((var8 & 8) != 0) {
         var4 = null;
      }

      if ((var8 & 16) != 0) {
         var5 = null;
      }

      if ((var8 & 32) != 0) {
         var6 = null;
      }

      if ((var8 & 64) != 0) {
         var7 = null;
      }

      this(var1, var2, var3, var4, var5, var6, var7);
   }

   @Nullable
   public final Boolean isActive() {
      return this.isActive;
   }

   @Nullable
   public final String getId() {
      return this.id;
   }

   @Nullable
   public final Integer getVersion() {
      return this.version;
   }

   @Nullable
   public final String getShortName() {
      return this.shortName;
   }

   @Nullable
   public final String getLongName() {
      return this.longName;
   }

   @Nullable
   public final String getApplication() {
      return this.application;
   }

   @Nullable
   public final Boolean isUserAdjusted() {
      return this.isUserAdjusted;
   }

   @Nullable
   public final Boolean component1() {
      return this.isActive;
   }

   @Nullable
   public final String component2() {
      return this.id;
   }

   @Nullable
   public final Integer component3() {
      return this.version;
   }

   @Nullable
   public final String component4() {
      return this.shortName;
   }

   @Nullable
   public final String component5() {
      return this.longName;
   }

   @Nullable
   public final String component6() {
      return this.application;
   }

   @Nullable
   public final Boolean component7() {
      return this.isUserAdjusted;
   }

   @NotNull
   public final CustomerReportSupportMode copy(
      @Json(name = "isActive") @Nullable Boolean isActive,
      @Json(name = "id") @Nullable String id,
      @Json(name = "version") @Nullable Integer version,
      @Json(name = "shortName") @Nullable String shortName,
      @Json(name = "longName") @Nullable String longName,
      @Json(name = "application") @Nullable String application,
      @Json(name = "isUserAdjusted") @Nullable Boolean isUserAdjusted
   ) {
      return new CustomerReportSupportMode(isActive, id, version, shortName, longName, application, isUserAdjusted);
   }

   public static CustomerReportSupportMode copy$default(
      CustomerReportSupportMode var0, Boolean var1, String var2, Integer var3, String var4, String var5, String var6, Boolean var7, int var8, Object var9
   ) {
      if ((var8 & 1) != 0) {
         var1 = var0.isActive;
      }

      if ((var8 & 2) != 0) {
         var2 = var0.id;
      }

      if ((var8 & 4) != 0) {
         var3 = var0.version;
      }

      if ((var8 & 8) != 0) {
         var4 = var0.shortName;
      }

      if ((var8 & 16) != 0) {
         var5 = var0.longName;
      }

      if ((var8 & 32) != 0) {
         var6 = var0.application;
      }

      if ((var8 & 64) != 0) {
         var7 = var0.isUserAdjusted;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6, var7);
   }

   @NotNull
   @Override
   public String toString() {
      return "CustomerReportSupportMode(isActive="
         + this.isActive
         + ", id="
         + this.id
         + ", version="
         + this.version
         + ", shortName="
         + this.shortName
         + ", longName="
         + this.longName
         + ", application="
         + this.application
         + ", isUserAdjusted="
         + this.isUserAdjusted
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.isActive == null ? 0 : this.isActive.hashCode();
      result = result * 31 + (this.id == null ? 0 : this.id.hashCode());
      result = result * 31 + (this.version == null ? 0 : this.version.hashCode());
      result = result * 31 + (this.shortName == null ? 0 : this.shortName.hashCode());
      result = result * 31 + (this.longName == null ? 0 : this.longName.hashCode());
      result = result * 31 + (this.application == null ? 0 : this.application.hashCode());
      return result * 31 + (this.isUserAdjusted == null ? 0 : this.isUserAdjusted.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof CustomerReportSupportMode var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.isActive, var2.isActive)) {
         return false;
      } else if (!Intrinsics.areEqual(this.id, var2.id)) {
         return false;
      } else if (!Intrinsics.areEqual(this.version, var2.version)) {
         return false;
      } else if (!Intrinsics.areEqual(this.shortName, var2.shortName)) {
         return false;
      } else if (!Intrinsics.areEqual(this.longName, var2.longName)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.application, var2.application) ? false : Intrinsics.areEqual(this.isUserAdjusted, var2.isUserAdjusted);
      }
   }

   public CustomerReportSupportMode() {
      this(null, null, null, null, null, null, null, 127, null);
   }
}
