package com.bosch.ebike.diagnostic.communication.ga.client.modelPackage;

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
   d1 = "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J!\u0010\r\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0014",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/ga/client/modelPackage/MeasurementDTOEvents;",
         "",
         "name",
         "",
         "params",
         "Lcom/bosch/ebike/diagnostic/communication/ga/client/modelPackage/MeasurementDTOParams;",
         "(Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/ga/client/modelPackage/MeasurementDTOParams;)V",
         "getName",
         "()Ljava/lang/String;",
         "getParams",
         "()Lcom/bosch/ebike/diagnostic/communication/ga/client/modelPackage/MeasurementDTOParams;",
         "component1",
         "component2",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "bdp-ga-client"
   }
)
public final class MeasurementDTOEvents {
   @Nullable
   private final String name;
   @Nullable
   private final MeasurementDTOParams params;

   public MeasurementDTOEvents(@Json(name = "name") @Nullable String name, @Json(name = "params") @Nullable MeasurementDTOParams params) {
      this.name = name;
      this.params = params;
   }

   public MeasurementDTOEvents(String var1, MeasurementDTOParams var2, int var3, DefaultConstructorMarker var4) {
      if ((var3 & 1) != 0) {
         var1 = null;
      }

      if ((var3 & 2) != 0) {
         var2 = null;
      }

      this(var1, var2);
   }

   @Nullable
   public final String getName() {
      return this.name;
   }

   @Nullable
   public final MeasurementDTOParams getParams() {
      return this.params;
   }

   @Nullable
   public final String component1() {
      return this.name;
   }

   @Nullable
   public final MeasurementDTOParams component2() {
      return this.params;
   }

   @NotNull
   public final MeasurementDTOEvents copy(@Json(name = "name") @Nullable String name, @Json(name = "params") @Nullable MeasurementDTOParams params) {
      return new MeasurementDTOEvents(name, params);
   }

   public static MeasurementDTOEvents copy$default(MeasurementDTOEvents var0, String var1, MeasurementDTOParams var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = var0.name;
      }

      if ((var3 & 2) != 0) {
         var2 = var0.params;
      }

      return var0.copy(var1, var2);
   }

   @NotNull
   @Override
   public String toString() {
      return "MeasurementDTOEvents(name=" + this.name + ", params=" + this.params + ')';
   }

   @Override
   public int hashCode() {
      int result = this.name == null ? 0 : this.name.hashCode();
      return result * 31 + (this.params == null ? 0 : this.params.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      }

      if (!(other instanceof MeasurementDTOEvents)) {
         return false;
      }

      MeasurementDTOEvents var2 = (MeasurementDTOEvents)other;
      return !Intrinsics.areEqual(this.name, var2.name) ? false : Intrinsics.areEqual(this.params, var2.params);
   }

   public MeasurementDTOEvents() {
      this(null, null, 3, null);
   }
}
