package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.remotebike;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.IdentificationData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.BikeProductionData;
import com.bosch.ebike.diagnostic.common.bus.AddressBook;
import com.bosch.ebike.diagnostic.common.bus.Method;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import java.io.File;
import java.net.URI;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@kotlin.Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u000b\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0012",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration;",
         "Lcom/bosch/ebike/diagnostic/common/bus/AddressBook;",
         "()V",
         "address",
         "Ljava/net/URI;",
         "getAddress",
         "()Ljava/net/URI;",
         "ComponentId",
         "Errors",
         "IbdDownloadConfigurationResult",
         "IbdToOemPayload",
         "IbdUploadConfigurationArgs",
         "Metadata",
         "Methods",
         "OemDownloadConfigurationResult",
         "OemRejectRequestArgs",
         "OemToIbdPayload",
         "OemUploadConfigurationArgs",
         "domain-framework"
   }
)
public final class RemoteBikeConfiguration extends AddressBook {
   @NotNull
   public static final RemoteBikeConfiguration INSTANCE = new RemoteBikeConfiguration();
   @NotNull
   private static final URI address = uri$init("/RemoteBikeConfiguration/");

   private RemoteBikeConfiguration() {
   }

   @NotNull
   @Override
   public URI getAddress() {
      return address;
   }

   @kotlin.Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n\u00a8\u0006\u000b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$ComponentId;",
            "",
            "(Ljava/lang/String;I)V",
            "BRC",
            "BDU",
            "BBP1",
            "BBP2",
            "BHU",
            "BAS",
            "BCM",
            "UNKNOWN",
            "domain-framework"
      }
   )
   public enum ComponentId {
      BRC,
      BDU,
      BBP1,
      BBP2,
      BHU,
      BAS,
      BCM,
      UNKNOWN;

      private static final RemoteBikeConfiguration.ComponentId[] $VALUES = $values();

      private static final RemoteBikeConfiguration.ComponentId[] $values() {
         return new RemoteBikeConfiguration.ComponentId[]{BRC, BDU, BBP1, BBP2, BHU, BAS, BCM, UNKNOWN};
      }
   }

   @kotlin.Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0003\u0004\u0005\u0006\u0007B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002\u0082\u0001\u0005\b\t\n\u000b\f\u00a8\u0006\r",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$Errors;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "()V",
            "HsmDongleBlocked",
            "NotProcessedByOem",
            "RequestRejected",
            "SchemaVersionMismatch",
            "TicketNotFound",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$Errors$HsmDongleBlocked;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$Errors$NotProcessedByOem;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$Errors$RequestRejected;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$Errors$SchemaVersionMismatch;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$Errors$TicketNotFound;",
            "domain-framework"
      }
   )
   public abstract static sealed class Errors
      extends ErrorResult
      permits RemoteBikeConfiguration.Errors.HsmDongleBlocked,
      RemoteBikeConfiguration.Errors.NotProcessedByOem,
      RemoteBikeConfiguration.Errors.RequestRejected,
      RemoteBikeConfiguration.Errors.SchemaVersionMismatch,
      RemoteBikeConfiguration.Errors.TicketNotFound {
      private Errors() {
      }

      public Errors(DefaultConstructorMarker $constructor_marker) {
         this();
      }

      @kotlin.Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$Errors$HsmDongleBlocked;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$Errors;",
               "()V",
               "domain-framework"
         }
      )
      public static final class HsmDongleBlocked extends RemoteBikeConfiguration.Errors {
         @NotNull
         public static final RemoteBikeConfiguration.Errors.HsmDongleBlocked INSTANCE = new RemoteBikeConfiguration.Errors.HsmDongleBlocked();

         private HsmDongleBlocked() {
            super(null);
         }
      }

      @kotlin.Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$Errors$NotProcessedByOem;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$Errors;",
               "internalReference",
               "",
               "(Ljava/lang/String;)V",
               "getInternalReference",
               "()Ljava/lang/String;",
               "component1",
               "copy",
               "equals",
               "",
               "other",
               "",
               "hashCode",
               "",
               "toString",
               "domain-framework"
         }
      )
      public static final class NotProcessedByOem extends RemoteBikeConfiguration.Errors {
         @Nullable
         private final String internalReference;

         public NotProcessedByOem(@Nullable String internalReference) {
            super(null);
            this.internalReference = internalReference;
         }

         @Nullable
         public final String getInternalReference() {
            return this.internalReference;
         }

         @Nullable
         public final String component1() {
            return this.internalReference;
         }

         @NotNull
         public final RemoteBikeConfiguration.Errors.NotProcessedByOem copy(@Nullable String internalReference) {
            return new RemoteBikeConfiguration.Errors.NotProcessedByOem(internalReference);
         }

         public static RemoteBikeConfiguration.Errors.NotProcessedByOem copy$default(
            RemoteBikeConfiguration.Errors.NotProcessedByOem this$0, String internalReference, int mask, Object marker
         ) {
            if ((mask & 1) != 0) {
               internalReference = this$0.internalReference;
            }

            return this$0.copy(internalReference);
         }

         @NotNull
         @Override
         public String toString() {
            return "NotProcessedByOem(internalReference=" + this.internalReference + ")";
         }

         @Override
         public int hashCode() {
            return this.internalReference == null ? 0 : this.internalReference.hashCode();
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else {
               return !(other instanceof RemoteBikeConfiguration.Errors.NotProcessedByOem otherNotProcessedByOem)
                  ? false
                  : Intrinsics.areEqual(this.internalReference, otherNotProcessedByOem.internalReference);
            }
         }
      }

      @kotlin.Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u00d6\u0003J\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001J\t\u0010\u0012\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0013",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$Errors$RequestRejected;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$Errors;",
               "internalReference",
               "",
               "reason",
               "(Ljava/lang/String;Ljava/lang/String;)V",
               "getInternalReference",
               "()Ljava/lang/String;",
               "getReason",
               "component1",
               "component2",
               "copy",
               "equals",
               "",
               "other",
               "",
               "hashCode",
               "",
               "toString",
               "domain-framework"
         }
      )
      public static final class RequestRejected extends RemoteBikeConfiguration.Errors {
         @Nullable
         private final String internalReference;
         @NotNull
         private final String reason;

         public RequestRejected(@Nullable String internalReference, @NotNull String reason) {
            super(null);
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.internalReference = internalReference;
            this.reason = reason;
         }

         @Nullable
         public final String getInternalReference() {
            return this.internalReference;
         }

         @NotNull
         public final String getReason() {
            return this.reason;
         }

         @Nullable
         public final String component1() {
            return this.internalReference;
         }

         @NotNull
         public final String component2() {
            return this.reason;
         }

         @NotNull
         public final RemoteBikeConfiguration.Errors.RequestRejected copy(@Nullable String internalReference, @NotNull String reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new RemoteBikeConfiguration.Errors.RequestRejected(internalReference, reason);
         }

         public static RemoteBikeConfiguration.Errors.RequestRejected copy$default(
            RemoteBikeConfiguration.Errors.RequestRejected this$0, String internalReference, String reason, int mask, Object marker
         ) {
            if ((mask & 1) != 0) {
               internalReference = this$0.internalReference;
            }

            if ((mask & 2) != 0) {
               reason = this$0.reason;
            }

            return this$0.copy(internalReference, reason);
         }

         @NotNull
         @Override
         public String toString() {
            return "RequestRejected(internalReference=" + this.internalReference + ", reason=" + this.reason + ")";
         }

         @Override
         public int hashCode() {
            int result = this.internalReference == null ? 0 : this.internalReference.hashCode();
            return result * 31 + this.reason.hashCode();
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else if (!(other instanceof RemoteBikeConfiguration.Errors.RequestRejected otherRequestRejected)) {
               return false;
            } else {
               return !Intrinsics.areEqual(this.internalReference, otherRequestRejected.internalReference) ? false : Intrinsics.areEqual(this.reason, otherRequestRejected.reason);
            }
         }
      }

      @kotlin.Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$Errors$SchemaVersionMismatch;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$Errors;",
               "()V",
               "domain-framework"
         }
      )
      public static final class SchemaVersionMismatch extends RemoteBikeConfiguration.Errors {
         @NotNull
         public static final RemoteBikeConfiguration.Errors.SchemaVersionMismatch INSTANCE = new RemoteBikeConfiguration.Errors.SchemaVersionMismatch();

         private SchemaVersionMismatch() {
            super(null);
         }
      }

      @kotlin.Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$Errors$TicketNotFound;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$Errors;",
               "()V",
               "domain-framework"
         }
      )
      public static final class TicketNotFound extends RemoteBikeConfiguration.Errors {
         @NotNull
         public static final RemoteBikeConfiguration.Errors.TicketNotFound INSTANCE = new RemoteBikeConfiguration.Errors.TicketNotFound();

         private TicketNotFound() {
            super(null);
         }
      }
   }

   @kotlin.Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B+\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\tR\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\f",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$IbdDownloadConfigurationResult;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$Metadata;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$OemToIbdPayload;",
            "internalReference",
            "",
            "payload",
            "createdAt",
            "Ljava/time/LocalDateTime;",
            "changedAt",
            "(Ljava/lang/String;Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$OemToIbdPayload;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;)V",
            "getInternalReference",
            "()Ljava/lang/String;",
            "domain-framework"
      }
   )
   public static class IbdDownloadConfigurationResult extends RemoteBikeConfiguration.Metadata<RemoteBikeConfiguration.OemToIbdPayload> {
      @Nullable
      private final String internalReference;

      public IbdDownloadConfigurationResult(
         @Nullable String internalReference,
         @NotNull RemoteBikeConfiguration.OemToIbdPayload payload,
         @Nullable LocalDateTime createdAt,
         @Nullable LocalDateTime changedAt
      ) {
         super(payload, createdAt, changedAt);
         Intrinsics.checkNotNullParameter(payload, "payload");
         this.internalReference = internalReference;
      }

      @Nullable
      public final String getInternalReference() {
         return this.internalReference;
      }
   }

   @kotlin.Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0016\u0018\u00002\u00020\u0001Bk\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\b0\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u00a2\u0006\u0002\u0010\u0014R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0013\u0010\f\u001a\u0004\u0018\u00010\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R&\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\b0\nX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0012\u001a\u00020\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010#R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010%\u00a8\u0006&",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$IbdToOemPayload;",
            "",
            "schemaVersion",
            "",
            "bikeProductionData",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/BikeProductionData;",
            "identificationDatas",
            "",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/IdentificationData;",
            "componentIdentifications",
            "",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$ComponentId;",
            "brcSystemId",
            "Ljava/util/UUID;",
            "bduSystemId",
            "brandId",
            "",
            "brandName",
            "isDualBatUpdateSupported",
            "",
            "(ILcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/BikeProductionData;Ljava/util/List;Ljava/util/Map;Ljava/util/UUID;Ljava/util/UUID;Ljava/lang/String;Ljava/lang/String;Z)V",
            "getBduSystemId",
            "()Ljava/util/UUID;",
            "getBikeProductionData",
            "()Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/BikeProductionData;",
            "getBrandId",
            "()Ljava/lang/String;",
            "getBrandName",
            "getBrcSystemId",
            "getComponentIdentifications",
            "()Ljava/util/Map;",
            "setComponentIdentifications",
            "(Ljava/util/Map;)V",
            "getIdentificationDatas",
            "()Ljava/util/List;",
            "()Z",
            "getSchemaVersion",
            "()I",
            "domain-framework"
      }
   )
   public static class IbdToOemPayload {
      private final int schemaVersion;
      @NotNull
      private final BikeProductionData bikeProductionData;
      @NotNull
      private final List<IdentificationData> identificationDatas;
      @NotNull
      private Map<RemoteBikeConfiguration.ComponentId, ? extends IdentificationData> componentIdentifications;
      @Nullable
      private final UUID brcSystemId;
      @Nullable
      private final UUID bduSystemId;
      @Nullable
      private final String brandId;
      @Nullable
      private final String brandName;
      private final boolean isDualBatUpdateSupported;

      public IbdToOemPayload(
         int schemaVersion,
         @NotNull BikeProductionData bikeProductionData,
         @NotNull List<? extends IdentificationData> identificationDatas,
         @NotNull Map<RemoteBikeConfiguration.ComponentId, ? extends IdentificationData> componentIdentifications,
         @Nullable UUID brcSystemId,
         @Nullable UUID bduSystemId,
         @Nullable String brandId,
         @Nullable String brandName,
         boolean isDualBatUpdateSupported
      ) {
         super();
         Intrinsics.checkNotNullParameter(bikeProductionData, "bikeProductionData");
         Intrinsics.checkNotNullParameter(identificationDatas, "identificationDatas");
         Intrinsics.checkNotNullParameter(componentIdentifications, "componentIdentifications");
         this.schemaVersion = schemaVersion;
         this.bikeProductionData = bikeProductionData;
         this.identificationDatas = (List)identificationDatas;
         this.componentIdentifications = componentIdentifications;
         this.brcSystemId = brcSystemId;
         this.bduSystemId = bduSystemId;
         this.brandId = brandId;
         this.brandName = brandName;
         this.isDualBatUpdateSupported = isDualBatUpdateSupported;
      }

      public IbdToOemPayload(
         int schemaVersion,
         BikeProductionData bikeProductionData,
         List identificationDatas,
         Map componentIdentifications,
         UUID brcSystemId,
         UUID bduSystemId,
         String brandId,
         String brandName,
         boolean isDualBatUpdateSupported,
         int mask,
         DefaultConstructorMarker marker
      ) {
         this(schemaVersion, bikeProductionData, identificationDatas, ((mask & 8) != 0 ? MapsKt.emptyMap() : componentIdentifications), brcSystemId, bduSystemId, brandId, brandName, ((mask & 256) != 0 ? false : isDualBatUpdateSupported));
      }

      public final int getSchemaVersion() {
         return this.schemaVersion;
      }

      @NotNull
      public final BikeProductionData getBikeProductionData() {
         return this.bikeProductionData;
      }

      @NotNull
      public final List<IdentificationData> getIdentificationDatas() {
         return this.identificationDatas;
      }

      @NotNull
      public final Map<RemoteBikeConfiguration.ComponentId, IdentificationData> getComponentIdentifications() {
         return (Map)this.componentIdentifications;
      }

      public final void setComponentIdentifications(@NotNull Map<RemoteBikeConfiguration.ComponentId, ? extends IdentificationData> $set$$$) {
         Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
         this.componentIdentifications = $set$$$;
      }

      @Nullable
      public final UUID getBrcSystemId() {
         return this.brcSystemId;
      }

      @Nullable
      public final UUID getBduSystemId() {
         return this.bduSystemId;
      }

      @Nullable
      public final String getBrandId() {
         return this.brandId;
      }

      @Nullable
      public final String getBrandName() {
         return this.brandName;
      }

      public final boolean isDualBatUpdateSupported() {
         return this.isDualBatUpdateSupported;
      }
   }

   @kotlin.Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u0010\u001d\u001a\u00020\u000bH\u00c6\u0003JW\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\n\u001a\u00020\u000bH\u00c6\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\"\u001a\u00020#H\u00d6\u0001J\t\u0010$\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016\u00a8\u0006%",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$IbdUploadConfigurationArgs;",
            "",
            "fileToPrintJson",
            "Ljava/io/File;",
            "description",
            "",
            "internalReference",
            "email",
            "oemEmail",
            "oemBikeId",
            "payload",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$IbdToOemPayload;",
            "(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$IbdToOemPayload;)V",
            "getDescription",
            "()Ljava/lang/String;",
            "getEmail",
            "getFileToPrintJson",
            "()Ljava/io/File;",
            "getInternalReference",
            "getOemBikeId",
            "getOemEmail",
            "getPayload",
            "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$IbdToOemPayload;",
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
   public static final class IbdUploadConfigurationArgs {
      @Nullable
      private final File fileToPrintJson;
      @NotNull
      private final String description;
      @Nullable
      private final String internalReference;
      @NotNull
      private final String email;
      @Nullable
      private final String oemEmail;
      @Nullable
      private final String oemBikeId;
      @NotNull
      private final RemoteBikeConfiguration.IbdToOemPayload payload;

      public IbdUploadConfigurationArgs(
         @Nullable File fileToPrintJson,
         @NotNull String description,
         @Nullable String internalReference,
         @NotNull String email,
         @Nullable String oemEmail,
         @Nullable String oemBikeId,
         @NotNull RemoteBikeConfiguration.IbdToOemPayload payload
      ) {
         super();
         Intrinsics.checkNotNullParameter(description, "description");
         Intrinsics.checkNotNullParameter(email, "email");
         Intrinsics.checkNotNullParameter(payload, "payload");
         this.fileToPrintJson = fileToPrintJson;
         this.description = description;
         this.internalReference = internalReference;
         this.email = email;
         this.oemEmail = oemEmail;
         this.oemBikeId = oemBikeId;
         this.payload = payload;
      }

      @Nullable
      public final File getFileToPrintJson() {
         return this.fileToPrintJson;
      }

      @NotNull
      public final String getDescription() {
         return this.description;
      }

      @Nullable
      public final String getInternalReference() {
         return this.internalReference;
      }

      @NotNull
      public final String getEmail() {
         return this.email;
      }

      @Nullable
      public final String getOemEmail() {
         return this.oemEmail;
      }

      @Nullable
      public final String getOemBikeId() {
         return this.oemBikeId;
      }

      @NotNull
      public final RemoteBikeConfiguration.IbdToOemPayload getPayload() {
         return this.payload;
      }

      @Nullable
      public final File component1() {
         return this.fileToPrintJson;
      }

      @NotNull
      public final String component2() {
         return this.description;
      }

      @Nullable
      public final String component3() {
         return this.internalReference;
      }

      @NotNull
      public final String component4() {
         return this.email;
      }

      @Nullable
      public final String component5() {
         return this.oemEmail;
      }

      @Nullable
      public final String component6() {
         return this.oemBikeId;
      }

      @NotNull
      public final RemoteBikeConfiguration.IbdToOemPayload component7() {
         return this.payload;
      }

      @NotNull
      public final RemoteBikeConfiguration.IbdUploadConfigurationArgs copy(
         @Nullable File fileToPrintJson,
         @NotNull String description,
         @Nullable String internalReference,
         @NotNull String email,
         @Nullable String oemEmail,
         @Nullable String oemBikeId,
         @NotNull RemoteBikeConfiguration.IbdToOemPayload payload
      ) {
         Intrinsics.checkNotNullParameter(description, "description");
         Intrinsics.checkNotNullParameter(email, "email");
         Intrinsics.checkNotNullParameter(payload, "payload");
         return new RemoteBikeConfiguration.IbdUploadConfigurationArgs(fileToPrintJson, description, internalReference, email, oemEmail, oemBikeId, payload);
      }

      public static RemoteBikeConfiguration.IbdUploadConfigurationArgs copy$default(
         RemoteBikeConfiguration.IbdUploadConfigurationArgs this$0,
         File fileToPrintJson,
         String description,
         String internalReference,
         String email,
         String oemEmail,
         String oemBikeId,
         RemoteBikeConfiguration.IbdToOemPayload payload,
         int mask,
         Object marker
      ) {
         if ((mask & 1) != 0) {
            fileToPrintJson = this$0.fileToPrintJson;
         }

         if ((mask & 2) != 0) {
            description = this$0.description;
         }

         if ((mask & 4) != 0) {
            internalReference = this$0.internalReference;
         }

         if ((mask & 8) != 0) {
            email = this$0.email;
         }

         if ((mask & 16) != 0) {
            oemEmail = this$0.oemEmail;
         }

         if ((mask & 32) != 0) {
            oemBikeId = this$0.oemBikeId;
         }

         if ((mask & 64) != 0) {
            payload = this$0.payload;
         }

         return this$0.copy(fileToPrintJson, description, internalReference, email, oemEmail, oemBikeId, payload);
      }

      @NotNull
      @Override
      public String toString() {
         return "IbdUploadConfigurationArgs(fileToPrintJson="
            + this.fileToPrintJson
            + ", description="
            + this.description
            + ", internalReference="
            + this.internalReference
            + ", email="
            + this.email
            + ", oemEmail="
            + this.oemEmail
            + ", oemBikeId="
            + this.oemBikeId
            + ", payload="
            + this.payload
            + ")";
      }

      @Override
      public int hashCode() {
         int result = this.fileToPrintJson == null ? 0 : this.fileToPrintJson.hashCode();
         result = result * 31 + this.description.hashCode();
         result = result * 31 + (this.internalReference == null ? 0 : this.internalReference.hashCode());
         result = result * 31 + this.email.hashCode();
         result = result * 31 + (this.oemEmail == null ? 0 : this.oemEmail.hashCode());
         result = result * 31 + (this.oemBikeId == null ? 0 : this.oemBikeId.hashCode());
         return result * 31 + this.payload.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof RemoteBikeConfiguration.IbdUploadConfigurationArgs otherIbdUploadConfigurationArgs)) {
            return false;
         } else if (!Intrinsics.areEqual(this.fileToPrintJson, otherIbdUploadConfigurationArgs.fileToPrintJson)) {
            return false;
         } else if (!Intrinsics.areEqual(this.description, otherIbdUploadConfigurationArgs.description)) {
            return false;
         } else if (!Intrinsics.areEqual(this.internalReference, otherIbdUploadConfigurationArgs.internalReference)) {
            return false;
         } else if (!Intrinsics.areEqual(this.email, otherIbdUploadConfigurationArgs.email)) {
            return false;
         } else if (!Intrinsics.areEqual(this.oemEmail, otherIbdUploadConfigurationArgs.oemEmail)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.oemBikeId, otherIbdUploadConfigurationArgs.oemBikeId) ? false : Intrinsics.areEqual(this.payload, otherIbdUploadConfigurationArgs.payload);
         }
      }
   }

   @kotlin.Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B!\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0007R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0003\u001a\u00028\u0000\u00a2\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u000e",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$Metadata;",
            "T",
            "",
            "payload",
            "createdAt",
            "Ljava/time/LocalDateTime;",
            "changedAt",
            "(Ljava/lang/Object;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;)V",
            "getChangedAt",
            "()Ljava/time/LocalDateTime;",
            "getCreatedAt",
            "getPayload",
            "()Ljava/lang/Object;",
            "Ljava/lang/Object;",
            "domain-framework"
      }
   )
   public static class Metadata<T> {
      private final T payload;
      @Nullable
      private final LocalDateTime createdAt;
      @Nullable
      private final LocalDateTime changedAt;

      public Metadata(T payload, @Nullable LocalDateTime createdAt, @Nullable LocalDateTime changedAt) {
         this.payload = (T)payload;
         this.createdAt = createdAt;
         this.changedAt = changedAt;
      }

      public final T getPayload() {
         return this.payload;
      }

      @Nullable
      public final LocalDateTime getCreatedAt() {
         return this.createdAt;
      }

      @Nullable
      public final LocalDateTime getChangedAt() {
         return this.changedAt;
      }
   }

   @kotlin.Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0003:\u0005\t\n\u000b\f\rB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0005\u000e\u000f\u0010\u0011\u0012\u00a8\u0006\u0013",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$Methods;",
            "ArgType",
            "RetType",
            "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
            "()V",
            "baseAddress",
            "Ljava/net/URI;",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "IbdDownloadConfiguration",
            "IbdUploadConfiguration",
            "OemDownloadConfiguration",
            "OemRejectRequest",
            "OemUploadConfiguration",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$Methods$IbdDownloadConfiguration;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$Methods$IbdUploadConfiguration;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$Methods$OemDownloadConfiguration;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$Methods$OemRejectRequest;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$Methods$OemUploadConfiguration;",
            "domain-framework"
      }
   )
   public abstract static sealed class Methods<ArgType, RetType>
      extends Method<ArgType, RetType>
      permits RemoteBikeConfiguration.Methods.IbdDownloadConfiguration,
      RemoteBikeConfiguration.Methods.IbdUploadConfiguration,
      RemoteBikeConfiguration.Methods.OemDownloadConfiguration,
      RemoteBikeConfiguration.Methods.OemRejectRequest,
      RemoteBikeConfiguration.Methods.OemUploadConfiguration {
      @NotNull
      private final URI baseAddress = RemoteBikeConfiguration.INSTANCE.getAddress();

      private Methods() {
      }

      @NotNull
      @Override
      public URI getBaseAddress() {
         return this.baseAddress;
      }

      public Methods(DefaultConstructorMarker $constructor_marker) {
         this();
      }

      @kotlin.Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$Methods$IbdDownloadConfiguration;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$Methods;",
               "",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$IbdDownloadConfigurationResult;",
               "()V",
               "domain-framework"
         }
      )
      public static final class IbdDownloadConfiguration
         extends RemoteBikeConfiguration.Methods<String, RemoteBikeConfiguration.IbdDownloadConfigurationResult> {
         @NotNull
         public static final RemoteBikeConfiguration.Methods.IbdDownloadConfiguration INSTANCE = new RemoteBikeConfiguration.Methods.IbdDownloadConfiguration();

         private IbdDownloadConfiguration() {
            super(null);
         }
      }

      @kotlin.Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$Methods$IbdUploadConfiguration;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$Methods;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$IbdUploadConfigurationArgs;",
               "",
               "()V",
               "domain-framework"
         }
      )
      public static final class IbdUploadConfiguration extends RemoteBikeConfiguration.Methods<RemoteBikeConfiguration.IbdUploadConfigurationArgs, String> {
         @NotNull
         public static final RemoteBikeConfiguration.Methods.IbdUploadConfiguration INSTANCE = new RemoteBikeConfiguration.Methods.IbdUploadConfiguration();

         private IbdUploadConfiguration() {
            super(null);
         }
      }

      @kotlin.Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$Methods$OemDownloadConfiguration;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$Methods;",
               "",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$OemDownloadConfigurationResult;",
               "()V",
               "domain-framework"
         }
      )
      public static final class OemDownloadConfiguration
         extends RemoteBikeConfiguration.Methods<String, RemoteBikeConfiguration.OemDownloadConfigurationResult> {
         @NotNull
         public static final RemoteBikeConfiguration.Methods.OemDownloadConfiguration INSTANCE = new RemoteBikeConfiguration.Methods.OemDownloadConfiguration();

         private OemDownloadConfiguration() {
            super(null);
         }
      }

      @kotlin.Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$Methods$OemRejectRequest;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$Methods;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$OemRejectRequestArgs;",
               "",
               "()V",
               "domain-framework"
         }
      )
      public static final class OemRejectRequest extends RemoteBikeConfiguration.Methods<RemoteBikeConfiguration.OemRejectRequestArgs, Unit> {
         @NotNull
         public static final RemoteBikeConfiguration.Methods.OemRejectRequest INSTANCE = new RemoteBikeConfiguration.Methods.OemRejectRequest();

         private OemRejectRequest() {
            super(null);
         }
      }

      @kotlin.Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$Methods$OemUploadConfiguration;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$Methods;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$OemUploadConfigurationArgs;",
               "",
               "()V",
               "domain-framework"
         }
      )
      public static final class OemUploadConfiguration extends RemoteBikeConfiguration.Methods<RemoteBikeConfiguration.OemUploadConfigurationArgs, Unit> {
         @NotNull
         public static final RemoteBikeConfiguration.Methods.OemUploadConfiguration INSTANCE = new RemoteBikeConfiguration.Methods.OemUploadConfiguration();

         private OemUploadConfiguration() {
            super(null);
         }
      }
   }

   @kotlin.Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B+\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\tR\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\f",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$OemDownloadConfigurationResult;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$Metadata;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$IbdToOemPayload;",
            "description",
            "",
            "payload",
            "createdAt",
            "Ljava/time/LocalDateTime;",
            "changedAt",
            "(Ljava/lang/String;Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$IbdToOemPayload;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;)V",
            "getDescription",
            "()Ljava/lang/String;",
            "domain-framework"
      }
   )
   public static class OemDownloadConfigurationResult extends RemoteBikeConfiguration.Metadata<RemoteBikeConfiguration.IbdToOemPayload> {
      @Nullable
      private final String description;

      public OemDownloadConfigurationResult(
         @Nullable String description,
         @NotNull RemoteBikeConfiguration.IbdToOemPayload payload,
         @Nullable LocalDateTime createdAt,
         @Nullable LocalDateTime changedAt
      ) {
         super(payload, createdAt, changedAt);
         Intrinsics.checkNotNullParameter(payload, "payload");
         this.description = description;
      }

      @Nullable
      public final String getDescription() {
         return this.description;
      }
   }

   @kotlin.Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0012",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$OemRejectRequestArgs;",
            "",
            "id",
            "",
            "msg",
            "(Ljava/lang/String;Ljava/lang/String;)V",
            "getId",
            "()Ljava/lang/String;",
            "getMsg",
            "component1",
            "component2",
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
   public static final class OemRejectRequestArgs {
      @NotNull
      private final String id;
      @NotNull
      private final String msg;

      public OemRejectRequestArgs(@NotNull String id, @NotNull String msg) {
         super();
         Intrinsics.checkNotNullParameter(id, "id");
         Intrinsics.checkNotNullParameter(msg, "msg");
         this.id = id;
         this.msg = msg;
      }

      @NotNull
      public final String getId() {
         return this.id;
      }

      @NotNull
      public final String getMsg() {
         return this.msg;
      }

      @NotNull
      public final String component1() {
         return this.id;
      }

      @NotNull
      public final String component2() {
         return this.msg;
      }

      @NotNull
      public final RemoteBikeConfiguration.OemRejectRequestArgs copy(@NotNull String id, @NotNull String msg) {
         Intrinsics.checkNotNullParameter(id, "id");
         Intrinsics.checkNotNullParameter(msg, "msg");
         return new RemoteBikeConfiguration.OemRejectRequestArgs(id, msg);
      }

      public static RemoteBikeConfiguration.OemRejectRequestArgs copy$default(
         RemoteBikeConfiguration.OemRejectRequestArgs this$0, String id, String msg, int mask, Object marker
      ) {
         if ((mask & 1) != 0) {
            id = this$0.id;
         }

         if ((mask & 2) != 0) {
            msg = this$0.msg;
         }

         return this$0.copy(id, msg);
      }

      @NotNull
      @Override
      public String toString() {
         return "OemRejectRequestArgs(id=" + this.id + ", msg=" + this.msg + ")";
      }

      @Override
      public int hashCode() {
         int result = this.id.hashCode();
         return result * 31 + this.msg.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof RemoteBikeConfiguration.OemRejectRequestArgs otherOemRejectRequestArgs)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.id, otherOemRejectRequestArgs.id) ? false : Intrinsics.areEqual(this.msg, otherOemRejectRequestArgs.msg);
         }
      }
   }

   @kotlin.Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\b\u0016\u0018\u00002\u00020\u0001B\u0099\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b0\u0007\u0012\u0018\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b0\u0007\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0007\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\r0\u000f\u0012\u0006\u0010\u0011\u001a\u00020\n\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u0016\u001a\u00020\u0013\u00a2\u0006\u0002\u0010\u0017R\u0011\u0010\u0011\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u001d\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\r0\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR,\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b0\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R#\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010!R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010!R\u0011\u0010\u0016\u001a\u00020\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010'R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010'R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010+\u00a8\u0006,",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$OemToIbdPayload;",
            "",
            "schemaVersion",
            "",
            "bikeProductionData",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/BikeProductionData;",
            "files",
            "",
            "Lkotlin/Pair;",
            "",
            "",
            "configFiles",
            "identificationDatas",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/IdentificationData;",
            "componentIdentifications",
            "",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$ComponentId;",
            "bduBackup",
            "oldBrcSystemId",
            "Ljava/util/UUID;",
            "oldBduSystemId",
            "brandId",
            "newBikeId",
            "(ILcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/BikeProductionData;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/Map;[BLjava/util/UUID;Ljava/util/UUID;Ljava/lang/String;Ljava/util/UUID;)V",
            "getBduBackup",
            "()[B",
            "getBikeProductionData",
            "()Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/BikeProductionData;",
            "getBrandId",
            "()Ljava/lang/String;",
            "getComponentIdentifications",
            "()Ljava/util/Map;",
            "getConfigFiles",
            "()Ljava/util/List;",
            "setConfigFiles",
            "(Ljava/util/List;)V",
            "getFiles",
            "getIdentificationDatas",
            "getNewBikeId",
            "()Ljava/util/UUID;",
            "getOldBduSystemId",
            "getOldBrcSystemId",
            "getSchemaVersion",
            "()I",
            "domain-framework"
      }
   )
   public static class OemToIbdPayload {
      private final int schemaVersion;
      @NotNull
      private final BikeProductionData bikeProductionData;
      @NotNull
      private final List<Pair<String, byte[]>> files;
      @NotNull
      private List<Pair<String, byte[]>> configFiles;
      @NotNull
      private final List<IdentificationData> identificationDatas;
      @NotNull
      private final Map<RemoteBikeConfiguration.ComponentId, IdentificationData> componentIdentifications;
      @NotNull
      private final byte[] bduBackup;
      @Nullable
      private final UUID oldBrcSystemId;
      @Nullable
      private final UUID oldBduSystemId;
      @Nullable
      private final String brandId;
      @NotNull
      private final UUID newBikeId;

      public OemToIbdPayload(
         int schemaVersion,
         @NotNull BikeProductionData bikeProductionData,
         @NotNull List<Pair<String, byte[]>> files,
         @NotNull List<Pair<String, byte[]>> configFiles,
         @NotNull List<? extends IdentificationData> identificationDatas,
         @NotNull Map<RemoteBikeConfiguration.ComponentId, ? extends IdentificationData> componentIdentifications,
         @NotNull byte[] bduBackup,
         @Nullable UUID oldBrcSystemId,
         @Nullable UUID oldBduSystemId,
         @Nullable String brandId,
         @NotNull UUID newBikeId
      ) {
         super();
         Intrinsics.checkNotNullParameter(bikeProductionData, "bikeProductionData");
         Intrinsics.checkNotNullParameter(files, "files");
         Intrinsics.checkNotNullParameter(configFiles, "configFiles");
         Intrinsics.checkNotNullParameter(identificationDatas, "identificationDatas");
         Intrinsics.checkNotNullParameter(componentIdentifications, "componentIdentifications");
         Intrinsics.checkNotNullParameter(bduBackup, "bduBackup");
         Intrinsics.checkNotNullParameter(newBikeId, "newBikeId");
         this.schemaVersion = schemaVersion;
         this.bikeProductionData = bikeProductionData;
         this.files = files;
         this.configFiles = configFiles;
         this.identificationDatas = (List)identificationDatas;
         this.componentIdentifications = (Map)componentIdentifications;
         this.bduBackup = bduBackup;
         this.oldBrcSystemId = oldBrcSystemId;
         this.oldBduSystemId = oldBduSystemId;
         this.brandId = brandId;
         this.newBikeId = newBikeId;
      }

      public final int getSchemaVersion() {
         return this.schemaVersion;
      }

      @NotNull
      public final BikeProductionData getBikeProductionData() {
         return this.bikeProductionData;
      }

      @NotNull
      public final List<Pair<String, byte[]>> getFiles() {
         return this.files;
      }

      @NotNull
      public final List<Pair<String, byte[]>> getConfigFiles() {
         return this.configFiles;
      }

      public final void setConfigFiles(@NotNull List<Pair<String, byte[]>> $set$$$) {
         Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
         this.configFiles = $set$$$;
      }

      @NotNull
      public final List<IdentificationData> getIdentificationDatas() {
         return this.identificationDatas;
      }

      @NotNull
      public final Map<RemoteBikeConfiguration.ComponentId, IdentificationData> getComponentIdentifications() {
         return this.componentIdentifications;
      }

      @NotNull
      public final byte[] getBduBackup() {
         return this.bduBackup;
      }

      @Nullable
      public final UUID getOldBrcSystemId() {
         return this.oldBrcSystemId;
      }

      @Nullable
      public final UUID getOldBduSystemId() {
         return this.oldBduSystemId;
      }

      @Nullable
      public final String getBrandId() {
         return this.brandId;
      }

      @NotNull
      public final UUID getNewBikeId() {
         return this.newBikeId;
      }
   }

   @kotlin.Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0007H\u00c6\u0003J)\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001J\t\u0010\u0018\u001a\u00020\u0005H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u0019",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$OemUploadConfigurationArgs;",
            "",
            "fileToPrintJson",
            "Ljava/io/File;",
            "id",
            "",
            "payload",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$OemToIbdPayload;",
            "(Ljava/io/File;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$OemToIbdPayload;)V",
            "getFileToPrintJson",
            "()Ljava/io/File;",
            "getId",
            "()Ljava/lang/String;",
            "getPayload",
            "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$OemToIbdPayload;",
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
            "domain-framework"
      }
   )
   public static final class OemUploadConfigurationArgs {
      @Nullable
      private final File fileToPrintJson;
      @NotNull
      private final String id;
      @NotNull
      private final RemoteBikeConfiguration.OemToIbdPayload payload;

      public OemUploadConfigurationArgs(@Nullable File fileToPrintJson, @NotNull String id, @NotNull RemoteBikeConfiguration.OemToIbdPayload payload) {
         super();
         Intrinsics.checkNotNullParameter(id, "id");
         Intrinsics.checkNotNullParameter(payload, "payload");
         this.fileToPrintJson = fileToPrintJson;
         this.id = id;
         this.payload = payload;
      }

      @Nullable
      public final File getFileToPrintJson() {
         return this.fileToPrintJson;
      }

      @NotNull
      public final String getId() {
         return this.id;
      }

      @NotNull
      public final RemoteBikeConfiguration.OemToIbdPayload getPayload() {
         return this.payload;
      }

      @Nullable
      public final File component1() {
         return this.fileToPrintJson;
      }

      @NotNull
      public final String component2() {
         return this.id;
      }

      @NotNull
      public final RemoteBikeConfiguration.OemToIbdPayload component3() {
         return this.payload;
      }

      @NotNull
      public final RemoteBikeConfiguration.OemUploadConfigurationArgs copy(
         @Nullable File fileToPrintJson, @NotNull String id, @NotNull RemoteBikeConfiguration.OemToIbdPayload payload
      ) {
         Intrinsics.checkNotNullParameter(id, "id");
         Intrinsics.checkNotNullParameter(payload, "payload");
         return new RemoteBikeConfiguration.OemUploadConfigurationArgs(fileToPrintJson, id, payload);
      }

      public static RemoteBikeConfiguration.OemUploadConfigurationArgs copy$default(
         RemoteBikeConfiguration.OemUploadConfigurationArgs this$0, File fileToPrintJson, String id, RemoteBikeConfiguration.OemToIbdPayload payload, int mask, Object marker
      ) {
         if ((mask & 1) != 0) {
            fileToPrintJson = this$0.fileToPrintJson;
         }

         if ((mask & 2) != 0) {
            id = this$0.id;
         }

         if ((mask & 4) != 0) {
            payload = this$0.payload;
         }

         return this$0.copy(fileToPrintJson, id, payload);
      }

      @NotNull
      @Override
      public String toString() {
         return "OemUploadConfigurationArgs(fileToPrintJson=" + this.fileToPrintJson + ", id=" + this.id + ", payload=" + this.payload + ")";
      }

      @Override
      public int hashCode() {
         int result = this.fileToPrintJson == null ? 0 : this.fileToPrintJson.hashCode();
         result = result * 31 + this.id.hashCode();
         return result * 31 + this.payload.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof RemoteBikeConfiguration.OemUploadConfigurationArgs otherOemUploadConfigurationArgs)) {
            return false;
         } else if (!Intrinsics.areEqual(this.fileToPrintJson, otherOemUploadConfigurationArgs.fileToPrintJson)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.id, otherOemUploadConfigurationArgs.id) ? false : Intrinsics.areEqual(this.payload, otherOemUploadConfigurationArgs.payload);
         }
      }
   }

   // Kotlin kennt keine geprüften Ausnahmen: new URI(...) wirft URISyntaxException unverändert weiter (sneakyThrow)
   private static java.net.URI uri$init(String uri) {
      try {
         return new java.net.URI(uri);
      } catch (java.net.URISyntaxException e) {
         throw uri$sneakyThrow(e);
      }
   }

   @SuppressWarnings("unchecked")
   private static <E extends Throwable> E uri$sneakyThrow(Throwable e) throws E {
      throw (E)e;
   }
}
