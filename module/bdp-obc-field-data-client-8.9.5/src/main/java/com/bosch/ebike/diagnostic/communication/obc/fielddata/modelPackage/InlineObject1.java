package com.bosch.ebike.diagnostic.communication.obc.fielddata.modelPackage;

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
   d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\f\u001a\u00020\rH\u00d6\u0001J\t\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/fielddata/modelPackage/InlineObject1;",
         "",
         "sessionData",
         "Lcom/bosch/ebike/diagnostic/communication/obc/fielddata/modelPackage/TelemetryPlatformsAuiSessionsSessionIdSessionData;",
         "(Lcom/bosch/ebike/diagnostic/communication/obc/fielddata/modelPackage/TelemetryPlatformsAuiSessionsSessionIdSessionData;)V",
         "getSessionData",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/fielddata/modelPackage/TelemetryPlatformsAuiSessionsSessionIdSessionData;",
         "component1",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "",
         "bdp-obc-field-data-client"
   }
)
public final class InlineObject1 {
   @Nullable
   private final TelemetryPlatformsAuiSessionsSessionIdSessionData sessionData;

   public InlineObject1(@Json(name = "sessionData") @Nullable TelemetryPlatformsAuiSessionsSessionIdSessionData sessionData) {
      this.sessionData = sessionData;
   }

   public InlineObject1(TelemetryPlatformsAuiSessionsSessionIdSessionData var1, int var2, DefaultConstructorMarker var3) {
      if ((var2 & 1) != 0) {
         var1 = null;
      }

      this(var1);
   }

   @Nullable
   public final TelemetryPlatformsAuiSessionsSessionIdSessionData getSessionData() {
      return this.sessionData;
   }

   @Nullable
   public final TelemetryPlatformsAuiSessionsSessionIdSessionData component1() {
      return this.sessionData;
   }

   @NotNull
   public final InlineObject1 copy(@Json(name = "sessionData") @Nullable TelemetryPlatformsAuiSessionsSessionIdSessionData sessionData) {
      return new InlineObject1(sessionData);
   }

   public static InlineObject1 copy$default(InlineObject1 var0, TelemetryPlatformsAuiSessionsSessionIdSessionData var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = var0.sessionData;
      }

      return var0.copy(var1);
   }

   @NotNull
   @Override
   public String toString() {
      return "InlineObject1(sessionData=" + this.sessionData + ")";
   }

   @Override
   public int hashCode() {
      return this.sessionData == null ? 0 : this.sessionData.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else {
         return !(other instanceof InlineObject1 var2) ? false : Intrinsics.areEqual(this.sessionData, var2.sessionData);
      }
   }

   public InlineObject1() {
      this(null, 1, null);
   }
}
