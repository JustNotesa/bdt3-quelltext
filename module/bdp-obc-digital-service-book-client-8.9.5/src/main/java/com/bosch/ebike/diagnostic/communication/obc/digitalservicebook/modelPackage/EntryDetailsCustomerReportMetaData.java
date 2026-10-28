package com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage;

import com.squareup.moshi.Json;
import java.time.OffsetDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J-\u0010\u0010\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0005H\u00d6\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t\u00a8\u0006\u0017",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/EntryDetailsCustomerReportMetaData;",
         "",
         "toolCreationTimestamp",
         "Ljava/time/OffsetDateTime;",
         "toolVersion",
         "",
         "dataModelVersion",
         "(Ljava/time/OffsetDateTime;Ljava/lang/String;Ljava/lang/String;)V",
         "getDataModelVersion",
         "()Ljava/lang/String;",
         "getToolCreationTimestamp",
         "()Ljava/time/OffsetDateTime;",
         "getToolVersion",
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
public final class EntryDetailsCustomerReportMetaData {
   @Nullable
   private final OffsetDateTime toolCreationTimestamp;
   @Nullable
   private final String toolVersion;
   @Nullable
   private final String dataModelVersion;

   public EntryDetailsCustomerReportMetaData(
      @Json(name = "toolCreationTimestamp") @Nullable OffsetDateTime toolCreationTimestamp,
      @Json(name = "toolVersion") @Nullable String toolVersion,
      @Json(name = "dataModelVersion") @Nullable String dataModelVersion
   ) {
      this.toolCreationTimestamp = toolCreationTimestamp;
      this.toolVersion = toolVersion;
      this.dataModelVersion = dataModelVersion;
   }

   public EntryDetailsCustomerReportMetaData(OffsetDateTime var1, String var2, String var3, int var4, DefaultConstructorMarker var5) {
      if ((var4 & 1) != 0) {
         var1 = null;
      }

      if ((var4 & 2) != 0) {
         var2 = null;
      }

      if ((var4 & 4) != 0) {
         var3 = null;
      }

      this(var1, var2, var3);
   }

   @Nullable
   public final OffsetDateTime getToolCreationTimestamp() {
      return this.toolCreationTimestamp;
   }

   @Nullable
   public final String getToolVersion() {
      return this.toolVersion;
   }

   @Nullable
   public final String getDataModelVersion() {
      return this.dataModelVersion;
   }

   @Nullable
   public final OffsetDateTime component1() {
      return this.toolCreationTimestamp;
   }

   @Nullable
   public final String component2() {
      return this.toolVersion;
   }

   @Nullable
   public final String component3() {
      return this.dataModelVersion;
   }

   @NotNull
   public final EntryDetailsCustomerReportMetaData copy(
      @Json(name = "toolCreationTimestamp") @Nullable OffsetDateTime toolCreationTimestamp,
      @Json(name = "toolVersion") @Nullable String toolVersion,
      @Json(name = "dataModelVersion") @Nullable String dataModelVersion
   ) {
      return new EntryDetailsCustomerReportMetaData(toolCreationTimestamp, toolVersion, dataModelVersion);
   }

   public static EntryDetailsCustomerReportMetaData copy$default(
      EntryDetailsCustomerReportMetaData var0, OffsetDateTime var1, String var2, String var3, int var4, Object var5
   ) {
      if ((var4 & 1) != 0) {
         var1 = var0.toolCreationTimestamp;
      }

      if ((var4 & 2) != 0) {
         var2 = var0.toolVersion;
      }

      if ((var4 & 4) != 0) {
         var3 = var0.dataModelVersion;
      }

      return var0.copy(var1, var2, var3);
   }

   @NotNull
   @Override
   public String toString() {
      return "EntryDetailsCustomerReportMetaData(toolCreationTimestamp="
         + this.toolCreationTimestamp
         + ", toolVersion="
         + this.toolVersion
         + ", dataModelVersion="
         + this.dataModelVersion
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.toolCreationTimestamp == null ? 0 : this.toolCreationTimestamp.hashCode();
      result = result * 31 + (this.toolVersion == null ? 0 : this.toolVersion.hashCode());
      return result * 31 + (this.dataModelVersion == null ? 0 : this.dataModelVersion.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof EntryDetailsCustomerReportMetaData var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.toolCreationTimestamp, var2.toolCreationTimestamp)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.toolVersion, var2.toolVersion) ? false : Intrinsics.areEqual(this.dataModelVersion, var2.dataModelVersion);
      }
   }

   public EntryDetailsCustomerReportMetaData() {
      this(null, null, null, 7, null);
   }
}
