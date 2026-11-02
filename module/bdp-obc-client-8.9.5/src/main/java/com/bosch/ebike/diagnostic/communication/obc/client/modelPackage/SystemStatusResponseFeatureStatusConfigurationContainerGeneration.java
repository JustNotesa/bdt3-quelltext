package com.bosch.ebike.diagnostic.communication.obc.client.modelPackage;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0004\u001f !\"B5\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0002\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\tH\u00c6\u0003J9\u0010\u0017\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\tH\u00c6\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001b\u001a\u00020\u001cH\u00d6\u0001J\t\u0010\u001d\u001a\u00020\u001eH\u00d6\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012\u00a8\u0006#",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/SystemStatusResponseFeatureStatusConfigurationContainerGeneration;",
         "",
         "tuningReset",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/SystemStatusResponseFeatureStatusConfigurationContainerGeneration$TuningReset;",
         "dateTime",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/SystemStatusResponseFeatureStatusConfigurationContainerGeneration$DateTime;",
         "bikeId",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/SystemStatusResponseFeatureStatusConfigurationContainerGeneration$BikeId;",
         "componentDeactivation",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/SystemStatusResponseFeatureStatusConfigurationContainerGeneration$ComponentDeactivation;",
         "(Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/SystemStatusResponseFeatureStatusConfigurationContainerGeneration$TuningReset;Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/SystemStatusResponseFeatureStatusConfigurationContainerGeneration$DateTime;Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/SystemStatusResponseFeatureStatusConfigurationContainerGeneration$BikeId;Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/SystemStatusResponseFeatureStatusConfigurationContainerGeneration$ComponentDeactivation;)V",
         "getBikeId",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/SystemStatusResponseFeatureStatusConfigurationContainerGeneration$BikeId;",
         "getComponentDeactivation",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/SystemStatusResponseFeatureStatusConfigurationContainerGeneration$ComponentDeactivation;",
         "getDateTime",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/SystemStatusResponseFeatureStatusConfigurationContainerGeneration$DateTime;",
         "getTuningReset",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/SystemStatusResponseFeatureStatusConfigurationContainerGeneration$TuningReset;",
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
         "",
         "BikeId",
         "ComponentDeactivation",
         "DateTime",
         "TuningReset",
         "bdp-obc-client"
   }
)
public final class SystemStatusResponseFeatureStatusConfigurationContainerGeneration {
   @Nullable
   private final SystemStatusResponseFeatureStatusConfigurationContainerGeneration.TuningReset tuningReset;
   @Nullable
   private final SystemStatusResponseFeatureStatusConfigurationContainerGeneration.DateTime dateTime;
   @Nullable
   private final SystemStatusResponseFeatureStatusConfigurationContainerGeneration.BikeId bikeId;
   @Nullable
   private final SystemStatusResponseFeatureStatusConfigurationContainerGeneration.ComponentDeactivation componentDeactivation;

   public SystemStatusResponseFeatureStatusConfigurationContainerGeneration(
      @Json(name = "tuningReset") @Nullable SystemStatusResponseFeatureStatusConfigurationContainerGeneration.TuningReset tuningReset,
      @Json(name = "dateTime") @Nullable SystemStatusResponseFeatureStatusConfigurationContainerGeneration.DateTime dateTime,
      @Json(name = "bikeId") @Nullable SystemStatusResponseFeatureStatusConfigurationContainerGeneration.BikeId bikeId,
      @Json(name = "componentDeactivation") @Nullable SystemStatusResponseFeatureStatusConfigurationContainerGeneration.ComponentDeactivation componentDeactivation
   ) {
      this.tuningReset = tuningReset;
      this.dateTime = dateTime;
      this.bikeId = bikeId;
      this.componentDeactivation = componentDeactivation;
   }

   public SystemStatusResponseFeatureStatusConfigurationContainerGeneration(
      SystemStatusResponseFeatureStatusConfigurationContainerGeneration.TuningReset tuningReset,
      SystemStatusResponseFeatureStatusConfigurationContainerGeneration.DateTime dateTime,
      SystemStatusResponseFeatureStatusConfigurationContainerGeneration.BikeId bikeId,
      SystemStatusResponseFeatureStatusConfigurationContainerGeneration.ComponentDeactivation componentDeactivation,
      int mask,
      DefaultConstructorMarker marker
   ) {
      this(
         (SystemStatusResponseFeatureStatusConfigurationContainerGeneration.TuningReset)((mask & 1) != 0 ? null : tuningReset),
         (SystemStatusResponseFeatureStatusConfigurationContainerGeneration.DateTime)((mask & 2) != 0 ? null : dateTime),
         (SystemStatusResponseFeatureStatusConfigurationContainerGeneration.BikeId)((mask & 4) != 0 ? null : bikeId),
         (SystemStatusResponseFeatureStatusConfigurationContainerGeneration.ComponentDeactivation)((mask & 8) != 0 ? null : componentDeactivation)
      );
   }

   @Nullable
   public final SystemStatusResponseFeatureStatusConfigurationContainerGeneration.TuningReset getTuningReset() {
      return this.tuningReset;
   }

   @Nullable
   public final SystemStatusResponseFeatureStatusConfigurationContainerGeneration.DateTime getDateTime() {
      return this.dateTime;
   }

   @Nullable
   public final SystemStatusResponseFeatureStatusConfigurationContainerGeneration.BikeId getBikeId() {
      return this.bikeId;
   }

   @Nullable
   public final SystemStatusResponseFeatureStatusConfigurationContainerGeneration.ComponentDeactivation getComponentDeactivation() {
      return this.componentDeactivation;
   }

   @Nullable
   public final SystemStatusResponseFeatureStatusConfigurationContainerGeneration.TuningReset component1() {
      return this.tuningReset;
   }

   @Nullable
   public final SystemStatusResponseFeatureStatusConfigurationContainerGeneration.DateTime component2() {
      return this.dateTime;
   }

   @Nullable
   public final SystemStatusResponseFeatureStatusConfigurationContainerGeneration.BikeId component3() {
      return this.bikeId;
   }

   @Nullable
   public final SystemStatusResponseFeatureStatusConfigurationContainerGeneration.ComponentDeactivation component4() {
      return this.componentDeactivation;
   }

   @NotNull
   public final SystemStatusResponseFeatureStatusConfigurationContainerGeneration copy(
      @Json(name = "tuningReset") @Nullable SystemStatusResponseFeatureStatusConfigurationContainerGeneration.TuningReset tuningReset,
      @Json(name = "dateTime") @Nullable SystemStatusResponseFeatureStatusConfigurationContainerGeneration.DateTime dateTime,
      @Json(name = "bikeId") @Nullable SystemStatusResponseFeatureStatusConfigurationContainerGeneration.BikeId bikeId,
      @Json(name = "componentDeactivation") @Nullable SystemStatusResponseFeatureStatusConfigurationContainerGeneration.ComponentDeactivation componentDeactivation
   ) {
      return new SystemStatusResponseFeatureStatusConfigurationContainerGeneration(tuningReset, dateTime, bikeId, componentDeactivation);
   }

   public static SystemStatusResponseFeatureStatusConfigurationContainerGeneration copy$default(
      SystemStatusResponseFeatureStatusConfigurationContainerGeneration self,
      SystemStatusResponseFeatureStatusConfigurationContainerGeneration.TuningReset tuningReset,
      SystemStatusResponseFeatureStatusConfigurationContainerGeneration.DateTime dateTime,
      SystemStatusResponseFeatureStatusConfigurationContainerGeneration.BikeId bikeId,
      SystemStatusResponseFeatureStatusConfigurationContainerGeneration.ComponentDeactivation componentDeactivation,
      int mask,
      Object marker
   ) {
      if ((mask & 1) != 0) {
         tuningReset = self.tuningReset;
      }

      if ((mask & 2) != 0) {
         dateTime = self.dateTime;
      }

      if ((mask & 4) != 0) {
         bikeId = self.bikeId;
      }

      if ((mask & 8) != 0) {
         componentDeactivation = self.componentDeactivation;
      }

      return self.copy(tuningReset, dateTime, bikeId, componentDeactivation);
   }

   @NotNull
   @Override
   public String toString() {
      return "SystemStatusResponseFeatureStatusConfigurationContainerGeneration(tuningReset="
         + this.tuningReset
         + ", dateTime="
         + this.dateTime
         + ", bikeId="
         + this.bikeId
         + ", componentDeactivation="
         + this.componentDeactivation
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.tuningReset == null ? 0 : this.tuningReset.hashCode();
      result = result * 31 + (this.dateTime == null ? 0 : this.dateTime.hashCode());
      result = result * 31 + (this.bikeId == null ? 0 : this.bikeId.hashCode());
      return result * 31 + (this.componentDeactivation == null ? 0 : this.componentDeactivation.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof SystemStatusResponseFeatureStatusConfigurationContainerGeneration otherConfigurationContainerGeneration)) {
         return false;
      } else if (this.tuningReset != otherConfigurationContainerGeneration.tuningReset) {
         return false;
      } else if (this.dateTime != otherConfigurationContainerGeneration.dateTime) {
         return false;
      } else {
         return this.bikeId != otherConfigurationContainerGeneration.bikeId
            ? false
            : this.componentDeactivation == otherConfigurationContainerGeneration.componentDeactivation;
      }
   }

   public SystemStatusResponseFeatureStatusConfigurationContainerGeneration() {
      this(null, null, null, null, 15, null);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\t",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/SystemStatusResponseFeatureStatusConfigurationContainerGeneration$BikeId;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "uP",
            "dOWN",
            "bdp-obc-client"
      }
   )
   public enum BikeId {
      @Json(name = "UP")
      uP("UP"),
      @Json(name = "DOWN")
      dOWN("DOWN");

      @NotNull
      private final String value;
      private static final SystemStatusResponseFeatureStatusConfigurationContainerGeneration.BikeId[] $VALUES = $values();

      BikeId(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final SystemStatusResponseFeatureStatusConfigurationContainerGeneration.BikeId[] $values() {
         return new SystemStatusResponseFeatureStatusConfigurationContainerGeneration.BikeId[]{uP, dOWN};
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\t",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/SystemStatusResponseFeatureStatusConfigurationContainerGeneration$ComponentDeactivation;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "uP",
            "dOWN",
            "bdp-obc-client"
      }
   )
   public enum ComponentDeactivation {
      @Json(name = "UP")
      uP("UP"),
      @Json(name = "DOWN")
      dOWN("DOWN");

      @NotNull
      private final String value;
      private static final SystemStatusResponseFeatureStatusConfigurationContainerGeneration.ComponentDeactivation[] $VALUES = $values();

      ComponentDeactivation(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final SystemStatusResponseFeatureStatusConfigurationContainerGeneration.ComponentDeactivation[] $values() {
         return new SystemStatusResponseFeatureStatusConfigurationContainerGeneration.ComponentDeactivation[]{uP, dOWN};
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\t",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/SystemStatusResponseFeatureStatusConfigurationContainerGeneration$DateTime;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "uP",
            "dOWN",
            "bdp-obc-client"
      }
   )
   public enum DateTime {
      @Json(name = "UP")
      uP("UP"),
      @Json(name = "DOWN")
      dOWN("DOWN");

      @NotNull
      private final String value;
      private static final SystemStatusResponseFeatureStatusConfigurationContainerGeneration.DateTime[] $VALUES = $values();

      DateTime(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final SystemStatusResponseFeatureStatusConfigurationContainerGeneration.DateTime[] $values() {
         return new SystemStatusResponseFeatureStatusConfigurationContainerGeneration.DateTime[]{uP, dOWN};
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\t",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/SystemStatusResponseFeatureStatusConfigurationContainerGeneration$TuningReset;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "uP",
            "dOWN",
            "bdp-obc-client"
      }
   )
   public enum TuningReset {
      @Json(name = "UP")
      uP("UP"),
      @Json(name = "DOWN")
      dOWN("DOWN");

      @NotNull
      private final String value;
      private static final SystemStatusResponseFeatureStatusConfigurationContainerGeneration.TuningReset[] $VALUES = $values();

      TuningReset(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final SystemStatusResponseFeatureStatusConfigurationContainerGeneration.TuningReset[] $values() {
         return new SystemStatusResponseFeatureStatusConfigurationContainerGeneration.TuningReset[]{uP, dOWN};
      }
   }
}
