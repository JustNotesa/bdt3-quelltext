package com.bosch.ebike.diagnostic.communication.obc.fielddata.modelPackage;

import com.squareup.moshi.Json;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J9\u0010\u0013\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001J\t\u0010\u0019\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f\u00a8\u0006\u001a",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/fielddata/modelPackage/TelemetryPlatformsAuiSessionsSessionIdSessionData;",
         "",
         "aui",
         "",
         "numberOfTotalBikeConnections",
         "Ljava/math/BigDecimal;",
         "numberOfOfflineBikeConnections",
         "sessionLengthMs",
         "(Ljava/lang/String;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/math/BigDecimal;)V",
         "getAui",
         "()Ljava/lang/String;",
         "getNumberOfOfflineBikeConnections",
         "()Ljava/math/BigDecimal;",
         "getNumberOfTotalBikeConnections",
         "getSessionLengthMs",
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
         "bdp-obc-field-data-client"
   }
)
public final class TelemetryPlatformsAuiSessionsSessionIdSessionData {
   @Nullable
   private final String aui;
   @Nullable
   private final BigDecimal numberOfTotalBikeConnections;
   @Nullable
   private final BigDecimal numberOfOfflineBikeConnections;
   @Nullable
   private final BigDecimal sessionLengthMs;

   public TelemetryPlatformsAuiSessionsSessionIdSessionData(
      @Json(name = "aui") @Nullable String aui,
      @Json(name = "numberOfTotalBikeConnections") @Nullable BigDecimal numberOfTotalBikeConnections,
      @Json(name = "numberOfOfflineBikeConnections") @Nullable BigDecimal numberOfOfflineBikeConnections,
      @Json(name = "sessionLengthMs") @Nullable BigDecimal sessionLengthMs
   ) {
      this.aui = aui;
      this.numberOfTotalBikeConnections = numberOfTotalBikeConnections;
      this.numberOfOfflineBikeConnections = numberOfOfflineBikeConnections;
      this.sessionLengthMs = sessionLengthMs;
   }

   public TelemetryPlatformsAuiSessionsSessionIdSessionData(
      String var1, BigDecimal var2, BigDecimal var3, BigDecimal var4, int var5, DefaultConstructorMarker var6
   ) {
      if ((var5 & 1) != 0) {
         var1 = null;
      }

      if ((var5 & 2) != 0) {
         var2 = null;
      }

      if ((var5 & 4) != 0) {
         var3 = null;
      }

      if ((var5 & 8) != 0) {
         var4 = null;
      }

      this(var1, var2, var3, var4);
   }

   @Nullable
   public final String getAui() {
      return this.aui;
   }

   @Nullable
   public final BigDecimal getNumberOfTotalBikeConnections() {
      return this.numberOfTotalBikeConnections;
   }

   @Nullable
   public final BigDecimal getNumberOfOfflineBikeConnections() {
      return this.numberOfOfflineBikeConnections;
   }

   @Nullable
   public final BigDecimal getSessionLengthMs() {
      return this.sessionLengthMs;
   }

   @Nullable
   public final String component1() {
      return this.aui;
   }

   @Nullable
   public final BigDecimal component2() {
      return this.numberOfTotalBikeConnections;
   }

   @Nullable
   public final BigDecimal component3() {
      return this.numberOfOfflineBikeConnections;
   }

   @Nullable
   public final BigDecimal component4() {
      return this.sessionLengthMs;
   }

   @NotNull
   public final TelemetryPlatformsAuiSessionsSessionIdSessionData copy(
      @Json(name = "aui") @Nullable String aui,
      @Json(name = "numberOfTotalBikeConnections") @Nullable BigDecimal numberOfTotalBikeConnections,
      @Json(name = "numberOfOfflineBikeConnections") @Nullable BigDecimal numberOfOfflineBikeConnections,
      @Json(name = "sessionLengthMs") @Nullable BigDecimal sessionLengthMs
   ) {
      return new TelemetryPlatformsAuiSessionsSessionIdSessionData(aui, numberOfTotalBikeConnections, numberOfOfflineBikeConnections, sessionLengthMs);
   }

   public static TelemetryPlatformsAuiSessionsSessionIdSessionData copy$default(
      TelemetryPlatformsAuiSessionsSessionIdSessionData var0, String var1, BigDecimal var2, BigDecimal var3, BigDecimal var4, int var5, Object var6
   ) {
      if ((var5 & 1) != 0) {
         var1 = var0.aui;
      }

      if ((var5 & 2) != 0) {
         var2 = var0.numberOfTotalBikeConnections;
      }

      if ((var5 & 4) != 0) {
         var3 = var0.numberOfOfflineBikeConnections;
      }

      if ((var5 & 8) != 0) {
         var4 = var0.sessionLengthMs;
      }

      return var0.copy(var1, var2, var3, var4);
   }

   @NotNull
   @Override
   public String toString() {
      return "TelemetryPlatformsAuiSessionsSessionIdSessionData(aui="
         + this.aui
         + ", numberOfTotalBikeConnections="
         + this.numberOfTotalBikeConnections
         + ", numberOfOfflineBikeConnections="
         + this.numberOfOfflineBikeConnections
         + ", sessionLengthMs="
         + this.sessionLengthMs
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.aui == null ? 0 : this.aui.hashCode();
      result = result * 31 + (this.numberOfTotalBikeConnections == null ? 0 : this.numberOfTotalBikeConnections.hashCode());
      result = result * 31 + (this.numberOfOfflineBikeConnections == null ? 0 : this.numberOfOfflineBikeConnections.hashCode());
      return result * 31 + (this.sessionLengthMs == null ? 0 : this.sessionLengthMs.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof TelemetryPlatformsAuiSessionsSessionIdSessionData var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.aui, var2.aui)) {
         return false;
      } else if (!Intrinsics.areEqual(this.numberOfTotalBikeConnections, var2.numberOfTotalBikeConnections)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.numberOfOfflineBikeConnections, var2.numberOfOfflineBikeConnections)
            ? false
            : Intrinsics.areEqual(this.sessionLengthMs, var2.sessionLengthMs);
      }
   }

   public TelemetryPlatformsAuiSessionsSessionIdSessionData() {
      this(null, null, null, null, 15, null);
   }
}
