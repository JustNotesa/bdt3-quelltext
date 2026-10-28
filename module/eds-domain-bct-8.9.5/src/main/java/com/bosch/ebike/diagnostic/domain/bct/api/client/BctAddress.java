package com.bosch.ebike.diagnostic.domain.bct.api.client;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.BctIssue;
import com.bosch.ebike.diagnostic.common.bus.AddressBook;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.bus.Method;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.domain.bct.api.communication.BctError;
import com.bosch.ebike.diagnostic.domain.bct.api.communication.BctStatusInfo;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctAction;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctBatterySpecialState;
import java.net.URI;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0002\u0007\bB\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\t",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/client/BctAddress;",
         "Lcom/bosch/ebike/diagnostic/common/bus/AddressBook;",
         "()V",
         "address",
         "Ljava/net/URI;",
         "getAddress",
         "()Ljava/net/URI;",
         "DataPoints",
         "Methods",
         "eds-domain-bct"
   }
)
public final class BctAddress extends AddressBook {
   @NotNull
   public static final BctAddress INSTANCE = new BctAddress();
   @NotNull
   private static final URI address = uri$init("/Bct/");

   private BctAddress() {
   }

   // Kotlin kennt keine geprüften Ausnahmen: new URI(...) wirft URISyntaxException unverändert weiter (sneakyThrow)
   private static URI uri$init(String uri) {
      try {
         return new URI(uri);
      } catch (java.net.URISyntaxException e) {
         throw uri$sneakyThrow(e);
      }
   }

   @SuppressWarnings("unchecked")
   private static <E extends Throwable> E uri$sneakyThrow(Throwable e) throws E {
      throw (E)e;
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
      d1 = "\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\n\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\n\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u00a8\u0006\u001c",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/domain/bct/api/client/BctAddress$DataPoints;",
            "T",
            "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
            "()V",
            "baseAddress",
            "Ljava/net/URI;",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "BbpDetails",
            "BbpSpecialStates",
            "BctDetails",
            "DisconnectTimeout",
            "Issues",
            "MeasuredCapacity",
            "NumberOfBcts",
            "RemainingRuntimeAction",
            "Status",
            "TotalRuntimeAction",
            "Lcom/bosch/ebike/diagnostic/domain/bct/api/client/BctAddress$DataPoints$BbpDetails;",
            "Lcom/bosch/ebike/diagnostic/domain/bct/api/client/BctAddress$DataPoints$BbpSpecialStates;",
            "Lcom/bosch/ebike/diagnostic/domain/bct/api/client/BctAddress$DataPoints$BctDetails;",
            "Lcom/bosch/ebike/diagnostic/domain/bct/api/client/BctAddress$DataPoints$DisconnectTimeout;",
            "Lcom/bosch/ebike/diagnostic/domain/bct/api/client/BctAddress$DataPoints$Issues;",
            "Lcom/bosch/ebike/diagnostic/domain/bct/api/client/BctAddress$DataPoints$MeasuredCapacity;",
            "Lcom/bosch/ebike/diagnostic/domain/bct/api/client/BctAddress$DataPoints$NumberOfBcts;",
            "Lcom/bosch/ebike/diagnostic/domain/bct/api/client/BctAddress$DataPoints$RemainingRuntimeAction;",
            "Lcom/bosch/ebike/diagnostic/domain/bct/api/client/BctAddress$DataPoints$Status;",
            "Lcom/bosch/ebike/diagnostic/domain/bct/api/client/BctAddress$DataPoints$TotalRuntimeAction;",
            "eds-domain-bct"
      }
   )
   public abstract static sealed class DataPoints<T>
      extends DataPoint<T>
      permits BctAddress.DataPoints.BbpDetails,
      BctAddress.DataPoints.BbpSpecialStates,
      BctAddress.DataPoints.BctDetails,
      BctAddress.DataPoints.DisconnectTimeout,
      BctAddress.DataPoints.Issues,
      BctAddress.DataPoints.MeasuredCapacity,
      BctAddress.DataPoints.NumberOfBcts,
      BctAddress.DataPoints.RemainingRuntimeAction,
      BctAddress.DataPoints.Status,
      BctAddress.DataPoints.TotalRuntimeAction {
      @NotNull
      private final URI baseAddress = BctAddress.INSTANCE.getAddress();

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
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/domain/bct/api/client/BctAddress$DataPoints$BbpDetails;",
               "Lcom/bosch/ebike/diagnostic/domain/bct/api/client/BctAddress$DataPoints;",
               "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BbpDetails;",
               "()V",
               "eds-domain-bct"
         }
      )
      public static final class BbpDetails extends BctAddress.DataPoints<com.bosch.ebike.diagnostic.domain.bct.api.data.BbpDetails> {
         @NotNull
         public static final BctAddress.DataPoints.BbpDetails INSTANCE = new BctAddress.DataPoints.BbpDetails();

         private BbpDetails() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/domain/bct/api/client/BctAddress$DataPoints$BbpSpecialStates;",
               "Lcom/bosch/ebike/diagnostic/domain/bct/api/client/BctAddress$DataPoints;",
               "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctBatterySpecialState;",
               "()V",
               "eds-domain-bct"
         }
      )
      public static final class BbpSpecialStates extends BctAddress.DataPoints<BctBatterySpecialState> {
         @NotNull
         public static final BctAddress.DataPoints.BbpSpecialStates INSTANCE = new BctAddress.DataPoints.BbpSpecialStates();

         private BbpSpecialStates() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/domain/bct/api/client/BctAddress$DataPoints$BctDetails;",
               "Lcom/bosch/ebike/diagnostic/domain/bct/api/client/BctAddress$DataPoints;",
               "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctDetails;",
               "()V",
               "eds-domain-bct"
         }
      )
      public static final class BctDetails extends BctAddress.DataPoints<com.bosch.ebike.diagnostic.domain.bct.api.data.BctDetails> {
         @NotNull
         public static final BctAddress.DataPoints.BctDetails INSTANCE = new BctAddress.DataPoints.BctDetails();

         private BctDetails() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/domain/bct/api/client/BctAddress$DataPoints$DisconnectTimeout;",
               "Lcom/bosch/ebike/diagnostic/domain/bct/api/client/BctAddress$DataPoints;",
               "",
               "()V",
               "eds-domain-bct"
         }
      )
      public static final class DisconnectTimeout extends BctAddress.DataPoints<Integer> {
         @NotNull
         public static final BctAddress.DataPoints.DisconnectTimeout INSTANCE = new BctAddress.DataPoints.DisconnectTimeout();

         private DisconnectTimeout() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/domain/bct/api/client/BctAddress$DataPoints$Issues;",
               "Lcom/bosch/ebike/diagnostic/domain/bct/api/client/BctAddress$DataPoints;",
               "",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/common/BctIssue;",
               "()V",
               "eds-domain-bct"
         }
      )
      public static final class Issues extends BctAddress.DataPoints<List<? extends BctIssue>> {
         @NotNull
         public static final BctAddress.DataPoints.Issues INSTANCE = new BctAddress.DataPoints.Issues();

         private Issues() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/domain/bct/api/client/BctAddress$DataPoints$MeasuredCapacity;",
               "Lcom/bosch/ebike/diagnostic/domain/bct/api/client/BctAddress$DataPoints;",
               "",
               "()V",
               "eds-domain-bct"
         }
      )
      public static final class MeasuredCapacity extends BctAddress.DataPoints<Integer> {
         @NotNull
         public static final BctAddress.DataPoints.MeasuredCapacity INSTANCE = new BctAddress.DataPoints.MeasuredCapacity();

         private MeasuredCapacity() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/domain/bct/api/client/BctAddress$DataPoints$NumberOfBcts;",
               "Lcom/bosch/ebike/diagnostic/domain/bct/api/client/BctAddress$DataPoints;",
               "",
               "()V",
               "eds-domain-bct"
         }
      )
      public static final class NumberOfBcts extends BctAddress.DataPoints<Integer> {
         @NotNull
         public static final BctAddress.DataPoints.NumberOfBcts INSTANCE = new BctAddress.DataPoints.NumberOfBcts();

         private NumberOfBcts() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/domain/bct/api/client/BctAddress$DataPoints$RemainingRuntimeAction;",
               "Lcom/bosch/ebike/diagnostic/domain/bct/api/client/BctAddress$DataPoints;",
               "",
               "()V",
               "eds-domain-bct"
         }
      )
      public static final class RemainingRuntimeAction extends BctAddress.DataPoints<Integer> {
         @NotNull
         public static final BctAddress.DataPoints.RemainingRuntimeAction INSTANCE = new BctAddress.DataPoints.RemainingRuntimeAction();

         private RemainingRuntimeAction() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/domain/bct/api/client/BctAddress$DataPoints$Status;",
               "Lcom/bosch/ebike/diagnostic/domain/bct/api/client/BctAddress$DataPoints;",
               "Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctStatusInfo;",
               "()V",
               "eds-domain-bct"
         }
      )
      public static final class Status extends BctAddress.DataPoints<BctStatusInfo> {
         @NotNull
         public static final BctAddress.DataPoints.Status INSTANCE = new BctAddress.DataPoints.Status();

         private Status() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/domain/bct/api/client/BctAddress$DataPoints$TotalRuntimeAction;",
               "Lcom/bosch/ebike/diagnostic/domain/bct/api/client/BctAddress$DataPoints;",
               "",
               "()V",
               "eds-domain-bct"
         }
      )
      public static final class TotalRuntimeAction extends BctAddress.DataPoints<Integer> {
         @NotNull
         public static final BctAddress.DataPoints.TotalRuntimeAction INSTANCE = new BctAddress.DataPoints.TotalRuntimeAction();

         private TotalRuntimeAction() {
            super(null);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u00006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0003:\u0007\t\n\u000b\f\r\u000e\u000fB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0007\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u00a8\u0006\u0017",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/domain/bct/api/client/BctAddress$Methods;",
            "A",
            "R",
            "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
            "()V",
            "baseAddress",
            "Ljava/net/URI;",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "ConnectBattery",
            "DeleteAllIssues",
            "LoadIssues",
            "MapStatusToBctActionIssues",
            "ReinitBattery",
            "StartBctAction",
            "StopBctAction",
            "Lcom/bosch/ebike/diagnostic/domain/bct/api/client/BctAddress$Methods$ConnectBattery;",
            "Lcom/bosch/ebike/diagnostic/domain/bct/api/client/BctAddress$Methods$DeleteAllIssues;",
            "Lcom/bosch/ebike/diagnostic/domain/bct/api/client/BctAddress$Methods$LoadIssues;",
            "Lcom/bosch/ebike/diagnostic/domain/bct/api/client/BctAddress$Methods$MapStatusToBctActionIssues;",
            "Lcom/bosch/ebike/diagnostic/domain/bct/api/client/BctAddress$Methods$ReinitBattery;",
            "Lcom/bosch/ebike/diagnostic/domain/bct/api/client/BctAddress$Methods$StartBctAction;",
            "Lcom/bosch/ebike/diagnostic/domain/bct/api/client/BctAddress$Methods$StopBctAction;",
            "eds-domain-bct"
      }
   )
   public abstract static sealed class Methods<A, R>
      extends Method<A, R>
      permits BctAddress.Methods.ConnectBattery,
      BctAddress.Methods.DeleteAllIssues,
      BctAddress.Methods.LoadIssues,
      BctAddress.Methods.MapStatusToBctActionIssues,
      BctAddress.Methods.ReinitBattery,
      BctAddress.Methods.StartBctAction,
      BctAddress.Methods.StopBctAction {
      @NotNull
      private final URI baseAddress = BctAddress.INSTANCE.getAddress();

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
         d1 = "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002 \u0012\u0004\u0012\u00020\u0002\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/domain/bct/api/client/BctAddress$Methods$ConnectBattery;",
               "Lcom/bosch/ebike/diagnostic/domain/bct/api/client/BctAddress$Methods;",
               "",
               "Ljava/util/concurrent/CompletableFuture;",
               "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
               "Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctError;",
               "Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctStatusInfo;",
               "()V",
               "eds-domain-bct"
         }
      )
      public static final class ConnectBattery extends BctAddress.Methods<Unit, CompletableFuture<Either<BctError, BctStatusInfo>>> {
         @NotNull
         public static final BctAddress.Methods.ConnectBattery INSTANCE = new BctAddress.Methods.ConnectBattery();

         private ConnectBattery() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/domain/bct/api/client/BctAddress$Methods$DeleteAllIssues;",
               "Lcom/bosch/ebike/diagnostic/domain/bct/api/client/BctAddress$Methods;",
               "",
               "Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctStatusInfo;",
               "()V",
               "eds-domain-bct"
         }
      )
      public static final class DeleteAllIssues extends BctAddress.Methods<Unit, BctStatusInfo> {
         @NotNull
         public static final BctAddress.Methods.DeleteAllIssues INSTANCE = new BctAddress.Methods.DeleteAllIssues();

         private DeleteAllIssues() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0005\u00a8\u0006\u0006",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/domain/bct/api/client/BctAddress$Methods$LoadIssues;",
               "Lcom/bosch/ebike/diagnostic/domain/bct/api/client/BctAddress$Methods;",
               "",
               "",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/common/BctIssue;",
               "()V",
               "eds-domain-bct"
         }
      )
      public static final class LoadIssues extends BctAddress.Methods<Unit, List<? extends BctIssue>> {
         @NotNull
         public static final BctAddress.Methods.LoadIssues INSTANCE = new BctAddress.Methods.LoadIssues();

         private LoadIssues() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0005\u00a8\u0006\u0006",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/domain/bct/api/client/BctAddress$Methods$MapStatusToBctActionIssues;",
               "Lcom/bosch/ebike/diagnostic/domain/bct/api/client/BctAddress$Methods;",
               "Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctStatusInfo;",
               "",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/common/BctIssue;",
               "()V",
               "eds-domain-bct"
         }
      )
      public static final class MapStatusToBctActionIssues extends BctAddress.Methods<BctStatusInfo, List<? extends BctIssue>> {
         @NotNull
         public static final BctAddress.Methods.MapStatusToBctActionIssues INSTANCE = new BctAddress.Methods.MapStatusToBctActionIssues();

         private MapStatusToBctActionIssues() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/domain/bct/api/client/BctAddress$Methods$ReinitBattery;",
               "Lcom/bosch/ebike/diagnostic/domain/bct/api/client/BctAddress$Methods;",
               "",
               "()V",
               "eds-domain-bct"
         }
      )
      public static final class ReinitBattery extends BctAddress.Methods<Unit, Unit> {
         @NotNull
         public static final BctAddress.Methods.ReinitBattery INSTANCE = new BctAddress.Methods.ReinitBattery();

         private ReinitBattery() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/domain/bct/api/client/BctAddress$Methods$StartBctAction;",
               "Lcom/bosch/ebike/diagnostic/domain/bct/api/client/BctAddress$Methods;",
               "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctAction;",
               "",
               "()V",
               "eds-domain-bct"
         }
      )
      public static final class StartBctAction extends BctAddress.Methods<BctAction, Unit> {
         @NotNull
         public static final BctAddress.Methods.StartBctAction INSTANCE = new BctAddress.Methods.StartBctAction();

         private StartBctAction() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/domain/bct/api/client/BctAddress$Methods$StopBctAction;",
               "Lcom/bosch/ebike/diagnostic/domain/bct/api/client/BctAddress$Methods;",
               "",
               "()V",
               "eds-domain-bct"
         }
      )
      public static final class StopBctAction extends BctAddress.Methods<Unit, Unit> {
         @NotNull
         public static final BctAddress.Methods.StopBctAction INSTANCE = new BctAddress.Methods.StopBctAction();

         private StopBctAction() {
            super(null);
         }
      }
   }
}
