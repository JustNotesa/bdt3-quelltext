package com.bosch.ebike.diagnostic.bdp.domain.service.servicebook;

import com.bosch.ebike.diagnostic.common.bus.AddressBook;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.bus.Event;
import com.bosch.ebike.diagnostic.common.bus.Method;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import java.net.URI;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0004\u0007\b\t\nB\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u000b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress;",
         "Lcom/bosch/ebike/diagnostic/common/bus/AddressBook;",
         "()V",
         "address",
         "Ljava/net/URI;",
         "getAddress",
         "()Ljava/net/URI;",
         "DataPoints",
         "Errors",
         "Events",
         "Methods",
         "bdp-domain"
   }
)
public final class ServiceBookAddress extends AddressBook {
   @NotNull
   public static final ServiceBookAddress INSTANCE = new ServiceBookAddress();
   @NotNull
   private static final URI address = uri$init("/ServiceBook/");

   private ServiceBookAddress() {
   }

   @NotNull
   @Override
   public URI getAddress() {
      return address;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\b\b\t\n\u000b\f\r\u000e\u000fB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\b\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u00a8\u0006\u0018",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$DataPoints;",
            "PayloadType",
            "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
            "()V",
            "baseAddress",
            "Ljava/net/URI;",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "ConsentGrantedForCurrentBike",
            "DeactivatedEntriesOfCurrentBike",
            "IdConflict",
            "IdsOfMissingSystemsWithUnsavedServices",
            "SavedEntriesOfCurrentBike",
            "SavedEntriesOfCurrentBikeLoadingState",
            "UnsavedEntriesOfCurrentBike",
            "UnsavedEntriesOfLastMissingBike",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$DataPoints$ConsentGrantedForCurrentBike;",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$DataPoints$DeactivatedEntriesOfCurrentBike;",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$DataPoints$IdConflict;",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$DataPoints$IdsOfMissingSystemsWithUnsavedServices;",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$DataPoints$SavedEntriesOfCurrentBike;",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$DataPoints$SavedEntriesOfCurrentBikeLoadingState;",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$DataPoints$UnsavedEntriesOfCurrentBike;",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$DataPoints$UnsavedEntriesOfLastMissingBike;",
            "bdp-domain"
      }
   )
   public abstract static sealed class DataPoints<PayloadType>
      extends DataPoint<PayloadType>
      permits ServiceBookAddress.DataPoints.ConsentGrantedForCurrentBike,
      ServiceBookAddress.DataPoints.DeactivatedEntriesOfCurrentBike,
      ServiceBookAddress.DataPoints.IdConflict,
      ServiceBookAddress.DataPoints.IdsOfMissingSystemsWithUnsavedServices,
      ServiceBookAddress.DataPoints.SavedEntriesOfCurrentBike,
      ServiceBookAddress.DataPoints.SavedEntriesOfCurrentBikeLoadingState,
      ServiceBookAddress.DataPoints.UnsavedEntriesOfCurrentBike,
      ServiceBookAddress.DataPoints.UnsavedEntriesOfLastMissingBike {
      @NotNull
      private final URI baseAddress = ServiceBookAddress.INSTANCE.getAddress();

      private DataPoints() {
      }

      @NotNull
      @Override
      public URI getBaseAddress() {
         return this.baseAddress;
      }

      public DataPoints(DefaultConstructorMarker $constructor_marker) {
         this();
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$DataPoints$ConsentGrantedForCurrentBike;",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$DataPoints;",
               "",
               "()V",
               "bdp-domain"
         }
      )
      public static final class ConsentGrantedForCurrentBike extends ServiceBookAddress.DataPoints<Boolean> {
         @NotNull
         public static final ServiceBookAddress.DataPoints.ConsentGrantedForCurrentBike INSTANCE = new ServiceBookAddress.DataPoints.ConsentGrantedForCurrentBike();

         private ConsentGrantedForCurrentBike() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$DataPoints$DeactivatedEntriesOfCurrentBike;",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$DataPoints;",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/DeactivatedServiceBookEntries;",
               "()V",
               "bdp-domain"
         }
      )
      public static final class DeactivatedEntriesOfCurrentBike extends ServiceBookAddress.DataPoints<DeactivatedServiceBookEntries> {
         @NotNull
         public static final ServiceBookAddress.DataPoints.DeactivatedEntriesOfCurrentBike INSTANCE = new ServiceBookAddress.DataPoints.DeactivatedEntriesOfCurrentBike();

         private DeactivatedEntriesOfCurrentBike() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$DataPoints$IdConflict;",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$DataPoints;",
               "",
               "()V",
               "bdp-domain"
         }
      )
      public static final class IdConflict extends ServiceBookAddress.DataPoints<Boolean> {
         @NotNull
         public static final ServiceBookAddress.DataPoints.IdConflict INSTANCE = new ServiceBookAddress.DataPoints.IdConflict();

         private IdConflict() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$DataPoints$IdsOfMissingSystemsWithUnsavedServices;",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$DataPoints;",
               "",
               "Ljava/util/UUID;",
               "()V",
               "bdp-domain"
         }
      )
      public static final class IdsOfMissingSystemsWithUnsavedServices extends ServiceBookAddress.DataPoints<List<? extends UUID>> {
         @NotNull
         public static final ServiceBookAddress.DataPoints.IdsOfMissingSystemsWithUnsavedServices INSTANCE = new ServiceBookAddress.DataPoints.IdsOfMissingSystemsWithUnsavedServices();

         private IdsOfMissingSystemsWithUnsavedServices() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$DataPoints$SavedEntriesOfCurrentBike;",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$DataPoints;",
               "",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookEntry;",
               "()V",
               "bdp-domain"
         }
      )
      public static final class SavedEntriesOfCurrentBike extends ServiceBookAddress.DataPoints<List<? extends ServiceBookEntry>> {
         @NotNull
         public static final ServiceBookAddress.DataPoints.SavedEntriesOfCurrentBike INSTANCE = new ServiceBookAddress.DataPoints.SavedEntriesOfCurrentBike();

         private SavedEntriesOfCurrentBike() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$DataPoints$SavedEntriesOfCurrentBikeLoadingState;",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$DataPoints;",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/LoadingState;",
               "()V",
               "bdp-domain"
         }
      )
      public static final class SavedEntriesOfCurrentBikeLoadingState extends ServiceBookAddress.DataPoints<LoadingState> {
         @NotNull
         public static final ServiceBookAddress.DataPoints.SavedEntriesOfCurrentBikeLoadingState INSTANCE = new ServiceBookAddress.DataPoints.SavedEntriesOfCurrentBikeLoadingState();

         private SavedEntriesOfCurrentBikeLoadingState() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$DataPoints$UnsavedEntriesOfCurrentBike;",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$DataPoints;",
               "",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookEntry;",
               "()V",
               "bdp-domain"
         }
      )
      public static final class UnsavedEntriesOfCurrentBike extends ServiceBookAddress.DataPoints<List<? extends ServiceBookEntry>> {
         @NotNull
         public static final ServiceBookAddress.DataPoints.UnsavedEntriesOfCurrentBike INSTANCE = new ServiceBookAddress.DataPoints.UnsavedEntriesOfCurrentBike();

         private UnsavedEntriesOfCurrentBike() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$DataPoints$UnsavedEntriesOfLastMissingBike;",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$DataPoints;",
               "",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookEntry;",
               "()V",
               "bdp-domain"
         }
      )
      public static final class UnsavedEntriesOfLastMissingBike extends ServiceBookAddress.DataPoints<List<? extends ServiceBookEntry>> {
         @NotNull
         public static final ServiceBookAddress.DataPoints.UnsavedEntriesOfLastMissingBike INSTANCE = new ServiceBookAddress.DataPoints.UnsavedEntriesOfLastMissingBike();

         private UnsavedEntriesOfLastMissingBike() {
            super(null);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\t\u0003\u0004\u0005\u0006\u0007\b\t\n\u000bB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002\u0082\u0001\t\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u00a8\u0006\u0015",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Errors;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "()V",
            "ConnectionError",
            "EntryDetailsWereNull",
            "EntryIdWasNull",
            "EntryWasNotPresent",
            "HttpError",
            "InvalidEntrySystemId",
            "ParsingError",
            "SystemIdWasNull",
            "UnspecificConnectionError",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Errors$ConnectionError;",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Errors$EntryDetailsWereNull;",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Errors$EntryIdWasNull;",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Errors$EntryWasNotPresent;",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Errors$HttpError;",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Errors$InvalidEntrySystemId;",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Errors$ParsingError;",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Errors$SystemIdWasNull;",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Errors$UnspecificConnectionError;",
            "bdp-domain"
      }
   )
   public abstract static sealed class Errors
      extends ErrorResult
      permits ServiceBookAddress.Errors.ConnectionError,
      ServiceBookAddress.Errors.EntryDetailsWereNull,
      ServiceBookAddress.Errors.EntryIdWasNull,
      ServiceBookAddress.Errors.EntryWasNotPresent,
      ServiceBookAddress.Errors.HttpError,
      ServiceBookAddress.Errors.InvalidEntrySystemId,
      ServiceBookAddress.Errors.ParsingError,
      ServiceBookAddress.Errors.SystemIdWasNull,
      ServiceBookAddress.Errors.UnspecificConnectionError {
      private Errors() {
      }

      public Errors(DefaultConstructorMarker $constructor_marker) {
         this();
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Errors$ConnectionError;",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Errors;",
               "msg",
               "",
               "(Ljava/lang/String;)V",
               "getMsg",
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
               "bdp-domain"
         }
      )
      public static final class ConnectionError extends ServiceBookAddress.Errors {
         @NotNull
         private final String msg;

         public ConnectionError(@NotNull String msg) {
            super(null);
            Intrinsics.checkNotNullParameter(msg, "msg");
            this.msg = msg;
         }

         @NotNull
         public final String getMsg() {
            return this.msg;
         }

         @NotNull
         public final String component1() {
            return this.msg;
         }

         @NotNull
         public final ServiceBookAddress.Errors.ConnectionError copy(@NotNull String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            return new ServiceBookAddress.Errors.ConnectionError(msg);
         }

         public static ServiceBookAddress.Errors.ConnectionError copy$default(
            ServiceBookAddress.Errors.ConnectionError this$0, String msg, int mask, Object marker
         ) {
            if ((mask & 1) != 0) {
               msg = this$0.msg;
            }

            return this$0.copy(msg);
         }

         @NotNull
         @Override
         public String toString() {
            return "ConnectionError(msg=" + this.msg + ")";
         }

         @Override
         public int hashCode() {
            return this.msg.hashCode();
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else {
               return !(other instanceof ServiceBookAddress.Errors.ConnectionError otherConnectionError) ? false : Intrinsics.areEqual(this.msg, otherConnectionError.msg);
            }
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Errors$EntryDetailsWereNull;",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Errors;",
               "()V",
               "bdp-domain"
         }
      )
      public static final class EntryDetailsWereNull extends ServiceBookAddress.Errors {
         @NotNull
         public static final ServiceBookAddress.Errors.EntryDetailsWereNull INSTANCE = new ServiceBookAddress.Errors.EntryDetailsWereNull();

         private EntryDetailsWereNull() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0011",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Errors$EntryIdWasNull;",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Errors;",
               "entry",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookEntry;",
               "(Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookEntry;)V",
               "getEntry",
               "()Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookEntry;",
               "component1",
               "copy",
               "equals",
               "",
               "other",
               "",
               "hashCode",
               "",
               "toString",
               "",
               "bdp-domain"
         }
      )
      public static final class EntryIdWasNull extends ServiceBookAddress.Errors {
         @NotNull
         private final ServiceBookEntry entry;

         public EntryIdWasNull(@NotNull ServiceBookEntry entry) {
            super(null);
            Intrinsics.checkNotNullParameter(entry, "entry");
            this.entry = entry;
         }

         @NotNull
         public final ServiceBookEntry getEntry() {
            return this.entry;
         }

         @NotNull
         public final ServiceBookEntry component1() {
            return this.entry;
         }

         @NotNull
         public final ServiceBookAddress.Errors.EntryIdWasNull copy(@NotNull ServiceBookEntry entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            return new ServiceBookAddress.Errors.EntryIdWasNull(entry);
         }

         public static ServiceBookAddress.Errors.EntryIdWasNull copy$default(
            ServiceBookAddress.Errors.EntryIdWasNull this$0, ServiceBookEntry entry, int mask, Object marker
         ) {
            if ((mask & 1) != 0) {
               entry = this$0.entry;
            }

            return this$0.copy(entry);
         }

         @NotNull
         @Override
         public String toString() {
            return "EntryIdWasNull(entry=" + this.entry + ")";
         }

         @Override
         public int hashCode() {
            return this.entry.hashCode();
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else {
               return !(other instanceof ServiceBookAddress.Errors.EntryIdWasNull otherEntryIdWasNull) ? false : Intrinsics.areEqual(this.entry, otherEntryIdWasNull.entry);
            }
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0011",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Errors$EntryWasNotPresent;",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Errors;",
               "entry",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookEntry;",
               "(Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookEntry;)V",
               "getEntry",
               "()Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookEntry;",
               "component1",
               "copy",
               "equals",
               "",
               "other",
               "",
               "hashCode",
               "",
               "toString",
               "",
               "bdp-domain"
         }
      )
      public static final class EntryWasNotPresent extends ServiceBookAddress.Errors {
         @NotNull
         private final ServiceBookEntry entry;

         public EntryWasNotPresent(@NotNull ServiceBookEntry entry) {
            super(null);
            Intrinsics.checkNotNullParameter(entry, "entry");
            this.entry = entry;
         }

         @NotNull
         public final ServiceBookEntry getEntry() {
            return this.entry;
         }

         @NotNull
         public final ServiceBookEntry component1() {
            return this.entry;
         }

         @NotNull
         public final ServiceBookAddress.Errors.EntryWasNotPresent copy(@NotNull ServiceBookEntry entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            return new ServiceBookAddress.Errors.EntryWasNotPresent(entry);
         }

         public static ServiceBookAddress.Errors.EntryWasNotPresent copy$default(
            ServiceBookAddress.Errors.EntryWasNotPresent this$0, ServiceBookEntry entry, int mask, Object marker
         ) {
            if ((mask & 1) != 0) {
               entry = this$0.entry;
            }

            return this$0.copy(entry);
         }

         @NotNull
         @Override
         public String toString() {
            return "EntryWasNotPresent(entry=" + this.entry + ")";
         }

         @Override
         public int hashCode() {
            return this.entry.hashCode();
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else {
               return !(other instanceof ServiceBookAddress.Errors.EntryWasNotPresent otherEntryWasNotPresent) ? false : Intrinsics.areEqual(this.entry, otherEntryWasNotPresent.entry);
            }
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\nJ$\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001\u00a2\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0005H\u00d6\u0001J\t\u0010\u0015\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0016",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Errors$HttpError;",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Errors;",
               "msg",
               "",
               "statusCode",
               "",
               "(Ljava/lang/String;Ljava/lang/Integer;)V",
               "getMsg",
               "()Ljava/lang/String;",
               "getStatusCode",
               "()Ljava/lang/Integer;",
               "Ljava/lang/Integer;",
               "component1",
               "component2",
               "copy",
               "(Ljava/lang/String;Ljava/lang/Integer;)Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Errors$HttpError;",
               "equals",
               "",
               "other",
               "",
               "hashCode",
               "toString",
               "bdp-domain"
         }
      )
      public static final class HttpError extends ServiceBookAddress.Errors {
         @NotNull
         private final String msg;
         @Nullable
         private final Integer statusCode;

         public HttpError(@NotNull String msg, @Nullable Integer statusCode) {
            super(null);
            Intrinsics.checkNotNullParameter(msg, "msg");
            this.msg = msg;
            this.statusCode = statusCode;
         }

         @NotNull
         public final String getMsg() {
            return this.msg;
         }

         @Nullable
         public final Integer getStatusCode() {
            return this.statusCode;
         }

         @NotNull
         public final String component1() {
            return this.msg;
         }

         @Nullable
         public final Integer component2() {
            return this.statusCode;
         }

         @NotNull
         public final ServiceBookAddress.Errors.HttpError copy(@NotNull String msg, @Nullable Integer statusCode) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            return new ServiceBookAddress.Errors.HttpError(msg, statusCode);
         }

         public static ServiceBookAddress.Errors.HttpError copy$default(
            ServiceBookAddress.Errors.HttpError this$0, String msg, Integer statusCode, int mask, Object marker
         ) {
            if ((mask & 1) != 0) {
               msg = this$0.msg;
            }

            if ((mask & 2) != 0) {
               statusCode = this$0.statusCode;
            }

            return this$0.copy(msg, statusCode);
         }

         @NotNull
         @Override
         public String toString() {
            return "HttpError(msg=" + this.msg + ", statusCode=" + this.statusCode + ")";
         }

         @Override
         public int hashCode() {
            int result = this.msg.hashCode();
            return result * 31 + (this.statusCode == null ? 0 : this.statusCode.hashCode());
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else if (!(other instanceof ServiceBookAddress.Errors.HttpError otherHttpError)) {
               return false;
            } else {
               return !Intrinsics.areEqual(this.msg, otherHttpError.msg) ? false : Intrinsics.areEqual(this.statusCode, otherHttpError.statusCode);
            }
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0011",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Errors$InvalidEntrySystemId;",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Errors;",
               "entry",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookEntry;",
               "(Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookEntry;)V",
               "getEntry",
               "()Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookEntry;",
               "component1",
               "copy",
               "equals",
               "",
               "other",
               "",
               "hashCode",
               "",
               "toString",
               "",
               "bdp-domain"
         }
      )
      public static final class InvalidEntrySystemId extends ServiceBookAddress.Errors {
         @NotNull
         private final ServiceBookEntry entry;

         public InvalidEntrySystemId(@NotNull ServiceBookEntry entry) {
            super(null);
            Intrinsics.checkNotNullParameter(entry, "entry");
            this.entry = entry;
         }

         @NotNull
         public final ServiceBookEntry getEntry() {
            return this.entry;
         }

         @NotNull
         public final ServiceBookEntry component1() {
            return this.entry;
         }

         @NotNull
         public final ServiceBookAddress.Errors.InvalidEntrySystemId copy(@NotNull ServiceBookEntry entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            return new ServiceBookAddress.Errors.InvalidEntrySystemId(entry);
         }

         public static ServiceBookAddress.Errors.InvalidEntrySystemId copy$default(
            ServiceBookAddress.Errors.InvalidEntrySystemId this$0, ServiceBookEntry entry, int mask, Object marker
         ) {
            if ((mask & 1) != 0) {
               entry = this$0.entry;
            }

            return this$0.copy(entry);
         }

         @NotNull
         @Override
         public String toString() {
            return "InvalidEntrySystemId(entry=" + this.entry + ")";
         }

         @Override
         public int hashCode() {
            return this.entry.hashCode();
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else {
               return !(other instanceof ServiceBookAddress.Errors.InvalidEntrySystemId otherInvalidEntrySystemId) ? false : Intrinsics.areEqual(this.entry, otherInvalidEntrySystemId.entry);
            }
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Errors$ParsingError;",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Errors;",
               "msg",
               "",
               "(Ljava/lang/String;)V",
               "getMsg",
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
               "bdp-domain"
         }
      )
      public static final class ParsingError extends ServiceBookAddress.Errors {
         @NotNull
         private final String msg;

         public ParsingError(@NotNull String msg) {
            super(null);
            Intrinsics.checkNotNullParameter(msg, "msg");
            this.msg = msg;
         }

         @NotNull
         public final String getMsg() {
            return this.msg;
         }

         @NotNull
         public final String component1() {
            return this.msg;
         }

         @NotNull
         public final ServiceBookAddress.Errors.ParsingError copy(@NotNull String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            return new ServiceBookAddress.Errors.ParsingError(msg);
         }

         public static ServiceBookAddress.Errors.ParsingError copy$default(ServiceBookAddress.Errors.ParsingError this$0, String msg, int mask, Object marker) {
            if ((mask & 1) != 0) {
               msg = this$0.msg;
            }

            return this$0.copy(msg);
         }

         @NotNull
         @Override
         public String toString() {
            return "ParsingError(msg=" + this.msg + ")";
         }

         @Override
         public int hashCode() {
            return this.msg.hashCode();
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else {
               return !(other instanceof ServiceBookAddress.Errors.ParsingError otherParsingError) ? false : Intrinsics.areEqual(this.msg, otherParsingError.msg);
            }
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Errors$SystemIdWasNull;",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Errors;",
               "msg",
               "",
               "(Ljava/lang/String;)V",
               "getMsg",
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
               "bdp-domain"
         }
      )
      public static final class SystemIdWasNull extends ServiceBookAddress.Errors {
         @NotNull
         private final String msg;

         public SystemIdWasNull(@NotNull String msg) {
            super(null);
            Intrinsics.checkNotNullParameter(msg, "msg");
            this.msg = msg;
         }

         @NotNull
         public final String getMsg() {
            return this.msg;
         }

         @NotNull
         public final String component1() {
            return this.msg;
         }

         @NotNull
         public final ServiceBookAddress.Errors.SystemIdWasNull copy(@NotNull String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            return new ServiceBookAddress.Errors.SystemIdWasNull(msg);
         }

         public static ServiceBookAddress.Errors.SystemIdWasNull copy$default(
            ServiceBookAddress.Errors.SystemIdWasNull this$0, String msg, int mask, Object marker
         ) {
            if ((mask & 1) != 0) {
               msg = this$0.msg;
            }

            return this$0.copy(msg);
         }

         @NotNull
         @Override
         public String toString() {
            return "SystemIdWasNull(msg=" + this.msg + ")";
         }

         @Override
         public int hashCode() {
            return this.msg.hashCode();
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else {
               return !(other instanceof ServiceBookAddress.Errors.SystemIdWasNull otherSystemIdWasNull) ? false : Intrinsics.areEqual(this.msg, otherSystemIdWasNull.msg);
            }
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Errors$UnspecificConnectionError;",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Errors;",
               "msg",
               "",
               "(Ljava/lang/String;)V",
               "getMsg",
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
               "bdp-domain"
         }
      )
      public static final class UnspecificConnectionError extends ServiceBookAddress.Errors {
         @NotNull
         private final String msg;

         public UnspecificConnectionError(@NotNull String msg) {
            super(null);
            Intrinsics.checkNotNullParameter(msg, "msg");
            this.msg = msg;
         }

         @NotNull
         public final String getMsg() {
            return this.msg;
         }

         @NotNull
         public final String component1() {
            return this.msg;
         }

         @NotNull
         public final ServiceBookAddress.Errors.UnspecificConnectionError copy(@NotNull String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            return new ServiceBookAddress.Errors.UnspecificConnectionError(msg);
         }

         public static ServiceBookAddress.Errors.UnspecificConnectionError copy$default(
            ServiceBookAddress.Errors.UnspecificConnectionError this$0, String msg, int mask, Object marker
         ) {
            if ((mask & 1) != 0) {
               msg = this$0.msg;
            }

            return this$0.copy(msg);
         }

         @NotNull
         @Override
         public String toString() {
            return "UnspecificConnectionError(msg=" + this.msg + ")";
         }

         @Override
         public int hashCode() {
            return this.msg.hashCode();
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else {
               return !(other instanceof ServiceBookAddress.Errors.UnspecificConnectionError otherUnspecificConnectionError) ? false : Intrinsics.areEqual(this.msg, otherUnspecificConnectionError.msg);
            }
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0001\u0004B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0003\u0082\u0001\u0001\u0005\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Events;",
            "T",
            "Lcom/bosch/ebike/diagnostic/common/bus/Event;",
            "()V",
            "BikeReconnectedWithExistingUnsavedEntries",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Events$BikeReconnectedWithExistingUnsavedEntries;",
            "bdp-domain"
      }
   )
   public abstract static sealed class Events<T> extends Event<T> permits ServiceBookAddress.Events.BikeReconnectedWithExistingUnsavedEntries {
      private Events() {
      }

      public Events(DefaultConstructorMarker $constructor_marker) {
         this();
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Events$BikeReconnectedWithExistingUnsavedEntries;",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Events;",
               "",
               "()V",
               "bdp-domain"
         }
      )
      public static final class BikeReconnectedWithExistingUnsavedEntries extends ServiceBookAddress.Events<Unit> {
         @NotNull
         public static final ServiceBookAddress.Events.BikeReconnectedWithExistingUnsavedEntries INSTANCE = new ServiceBookAddress.Events.BikeReconnectedWithExistingUnsavedEntries();

         private BikeReconnectedWithExistingUnsavedEntries() {
            super(null);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000B\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0003:\n\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u0082\u0001\n\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u00a8\u0006\u001d",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Methods;",
            "A",
            "R",
            "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
            "()V",
            "baseAddress",
            "Ljava/net/URI;",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "AddUnsavedCustomerReportEntry",
            "DeleteAllEntriesOfCurrentBikeFromCloud",
            "DeleteEntryFromCloud",
            "DiscardUnsavedEntries",
            "FetchEntriesForCurrentBikeFromCloud",
            "GrantConsentForCurrentBike",
            "IsServiceBookNonEmptyForId",
            "UnsavedEntries",
            "UpdateSystemIdInCloud",
            "UploadEntriesToCloud",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Methods$AddUnsavedCustomerReportEntry;",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Methods$DeleteAllEntriesOfCurrentBikeFromCloud;",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Methods$DeleteEntryFromCloud;",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Methods$DiscardUnsavedEntries;",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Methods$FetchEntriesForCurrentBikeFromCloud;",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Methods$GrantConsentForCurrentBike;",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Methods$IsServiceBookNonEmptyForId;",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Methods$UnsavedEntries;",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Methods$UpdateSystemIdInCloud;",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Methods$UploadEntriesToCloud;",
            "bdp-domain"
      }
   )
   public abstract static sealed class Methods<A, R>
      extends Method<A, R>
      permits ServiceBookAddress.Methods.AddUnsavedCustomerReportEntry,
      ServiceBookAddress.Methods.DeleteAllEntriesOfCurrentBikeFromCloud,
      ServiceBookAddress.Methods.DeleteEntryFromCloud,
      ServiceBookAddress.Methods.DiscardUnsavedEntries,
      ServiceBookAddress.Methods.FetchEntriesForCurrentBikeFromCloud,
      ServiceBookAddress.Methods.GrantConsentForCurrentBike,
      ServiceBookAddress.Methods.IsServiceBookNonEmptyForId,
      ServiceBookAddress.Methods.UnsavedEntries,
      ServiceBookAddress.Methods.UpdateSystemIdInCloud,
      ServiceBookAddress.Methods.UploadEntriesToCloud {
      @NotNull
      private final URI baseAddress = ServiceBookAddress.INSTANCE.getAddress();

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

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u001c\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002\u0012\u0004\u0012\u00020\u00050\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0007",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Methods$AddUnsavedCustomerReportEntry;",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Methods;",
               "Lkotlin/Pair;",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/EntryDetail$CustomerReportDetails;",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/DealerInformation;",
               "",
               "()V",
               "bdp-domain"
         }
      )
      public static final class AddUnsavedCustomerReportEntry
         extends ServiceBookAddress.Methods<Pair<? extends EntryDetail.CustomerReportDetails, ? extends DealerInformation>, Unit> {
         @NotNull
         public static final ServiceBookAddress.Methods.AddUnsavedCustomerReportEntry INSTANCE = new ServiceBookAddress.Methods.AddUnsavedCustomerReportEntry();

         private AddUnsavedCustomerReportEntry() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0005\u00a8\u0006\u0006",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Methods$DeleteAllEntriesOfCurrentBikeFromCloud;",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Methods;",
               "",
               "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
               "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
               "()V",
               "bdp-domain"
         }
      )
      public static final class DeleteAllEntriesOfCurrentBikeFromCloud extends ServiceBookAddress.Methods<Unit, Either<ErrorResult, Unit>> {
         @NotNull
         public static final ServiceBookAddress.Methods.DeleteAllEntriesOfCurrentBikeFromCloud INSTANCE = new ServiceBookAddress.Methods.DeleteAllEntriesOfCurrentBikeFromCloud();

         private DeleteAllEntriesOfCurrentBikeFromCloud() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Methods$DeleteEntryFromCloud;",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Methods;",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookEntry;",
               "",
               "()V",
               "bdp-domain"
         }
      )
      public static final class DeleteEntryFromCloud extends ServiceBookAddress.Methods<ServiceBookEntry, Unit> {
         @NotNull
         public static final ServiceBookAddress.Methods.DeleteEntryFromCloud INSTANCE = new ServiceBookAddress.Methods.DeleteEntryFromCloud();

         private DeleteEntryFromCloud() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002 \u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Methods$DiscardUnsavedEntries;",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Methods;",
               "",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookEntry;",
               "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
               "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
               "",
               "()V",
               "bdp-domain"
         }
      )
      public static final class DiscardUnsavedEntries extends ServiceBookAddress.Methods<List<? extends ServiceBookEntry>, Either<ErrorResult, Unit>> {
         @NotNull
         public static final ServiceBookAddress.Methods.DiscardUnsavedEntries INSTANCE = new ServiceBookAddress.Methods.DiscardUnsavedEntries();

         private DiscardUnsavedEntries() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Methods$FetchEntriesForCurrentBikeFromCloud;",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Methods;",
               "",
               "()V",
               "bdp-domain"
         }
      )
      public static final class FetchEntriesForCurrentBikeFromCloud extends ServiceBookAddress.Methods<Unit, Unit> {
         @NotNull
         public static final ServiceBookAddress.Methods.FetchEntriesForCurrentBikeFromCloud INSTANCE = new ServiceBookAddress.Methods.FetchEntriesForCurrentBikeFromCloud();

         private FetchEntriesForCurrentBikeFromCloud() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0005\u00a8\u0006\u0006",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Methods$GrantConsentForCurrentBike;",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Methods;",
               "",
               "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
               "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
               "()V",
               "bdp-domain"
         }
      )
      public static final class GrantConsentForCurrentBike extends ServiceBookAddress.Methods<Unit, Either<ErrorResult, Unit>> {
         @NotNull
         public static final ServiceBookAddress.Methods.GrantConsentForCurrentBike INSTANCE = new ServiceBookAddress.Methods.GrantConsentForCurrentBike();

         private GrantConsentForCurrentBike() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Methods$IsServiceBookNonEmptyForId;",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Methods;",
               "Ljava/util/UUID;",
               "",
               "()V",
               "bdp-domain"
         }
      )
      public static final class IsServiceBookNonEmptyForId extends ServiceBookAddress.Methods<UUID, Boolean> {
         @NotNull
         public static final ServiceBookAddress.Methods.IsServiceBookNonEmptyForId INSTANCE = new ServiceBookAddress.Methods.IsServiceBookNonEmptyForId();

         private IsServiceBookNonEmptyForId() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0005\u00a8\u0006\u0006",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Methods$UnsavedEntries;",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Methods;",
               "Ljava/util/UUID;",
               "",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookEntry;",
               "()V",
               "bdp-domain"
         }
      )
      public static final class UnsavedEntries extends ServiceBookAddress.Methods<UUID, List<? extends ServiceBookEntry>> {
         @NotNull
         public static final ServiceBookAddress.Methods.UnsavedEntries INSTANCE = new ServiceBookAddress.Methods.UnsavedEntries();

         private UnsavedEntries() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Methods$UpdateSystemIdInCloud;",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Methods;",
               "",
               "()V",
               "bdp-domain"
         }
      )
      public static final class UpdateSystemIdInCloud extends ServiceBookAddress.Methods<Unit, Unit> {
         @NotNull
         public static final ServiceBookAddress.Methods.UpdateSystemIdInCloud INSTANCE = new ServiceBookAddress.Methods.UpdateSystemIdInCloud();

         private UpdateSystemIdInCloud() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0004\u0012\u00020\u00040\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0005\u00a8\u0006\u0006",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Methods$UploadEntriesToCloud;",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookAddress$Methods;",
               "",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookEntry;",
               "Lcom/bosch/ebike/diagnostic/common/common/util/SubscribableProgress;",
               "()V",
               "bdp-domain"
         }
      )
      public static final class UploadEntriesToCloud extends ServiceBookAddress.Methods<List<? extends ServiceBookEntry>, SubscribableProgress> {
         @NotNull
         public static final ServiceBookAddress.Methods.UploadEntriesToCloud INSTANCE = new ServiceBookAddress.Methods.UploadEntriesToCloud();

         private UploadEntriesToCloud() {
            super(null);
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
