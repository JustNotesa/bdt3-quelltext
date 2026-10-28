package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application;

import com.bosch.ebike.diagnostic.common.bus.AddressBook;
import com.bosch.ebike.diagnostic.common.bus.Event;
import com.bosch.ebike.diagnostic.common.bus.Method;
import com.bosch.ebike.diagnostic.common.bus.WritableDataPoint;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import java.net.URI;
import java.util.concurrent.CompletableFuture;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0004\u0007\b\t\nB\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u000b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ToolUpdate;",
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
         "domain-framework"
   }
)
public final class ToolUpdate extends AddressBook {
   @NotNull
   public static final ToolUpdate INSTANCE = new ToolUpdate();
   @NotNull
   private static final URI address = uri$init("/ToolUpdateAddress/");

   private ToolUpdate() {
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
      d1 = "\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0003\b\t\nB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r\u00a8\u0006\u000e",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ToolUpdate$DataPoints;",
            "T",
            "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
            "()V",
            "baseAddress",
            "Ljava/net/URI;",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "AvailableUpdateInfo",
            "RunningOrCompletedDownload",
            "UpdateManagerState",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ToolUpdate$DataPoints$AvailableUpdateInfo;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ToolUpdate$DataPoints$RunningOrCompletedDownload;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ToolUpdate$DataPoints$UpdateManagerState;",
            "domain-framework"
      }
   )
   public abstract static sealed class DataPoints<T>
      extends WritableDataPoint<T>
      permits ToolUpdate.DataPoints.AvailableUpdateInfo,
      ToolUpdate.DataPoints.RunningOrCompletedDownload,
      ToolUpdate.DataPoints.UpdateManagerState {
      @NotNull
      private final URI baseAddress = ToolUpdate.INSTANCE.getAddress();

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
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ToolUpdate$DataPoints$AvailableUpdateInfo;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ToolUpdate$DataPoints;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpVersion$LatestBdpVersionInfo;",
               "()V",
               "domain-framework"
         }
      )
      public static final class AvailableUpdateInfo extends ToolUpdate.DataPoints<BdpVersion.LatestBdpVersionInfo> {
         @NotNull
         public static final ToolUpdate.DataPoints.AvailableUpdateInfo INSTANCE = new ToolUpdate.DataPoints.AvailableUpdateInfo();

         private AvailableUpdateInfo() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ToolUpdate$DataPoints$RunningOrCompletedDownload;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ToolUpdate$DataPoints;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/RunningDownloadInfo;",
               "()V",
               "domain-framework"
         }
      )
      public static final class RunningOrCompletedDownload extends ToolUpdate.DataPoints<RunningDownloadInfo> {
         @NotNull
         public static final ToolUpdate.DataPoints.RunningOrCompletedDownload INSTANCE = new ToolUpdate.DataPoints.RunningOrCompletedDownload();

         private RunningOrCompletedDownload() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ToolUpdate$DataPoints$UpdateManagerState;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ToolUpdate$DataPoints;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpUpdateState;",
               "()V",
               "domain-framework"
         }
      )
      public static final class UpdateManagerState extends ToolUpdate.DataPoints<BdpUpdateState> {
         @NotNull
         public static final ToolUpdate.DataPoints.UpdateManagerState INSTANCE = new ToolUpdate.DataPoints.UpdateManagerState();

         private UpdateManagerState() {
            super(null);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b\u00a8\u0006\t",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ToolUpdate$Errors;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "()V",
            "DownloadAlreadyRunning",
            "DownloadCancelled",
            "UpdateCheckSkipped",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ToolUpdate$Errors$DownloadAlreadyRunning;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ToolUpdate$Errors$DownloadCancelled;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ToolUpdate$Errors$UpdateCheckSkipped;",
            "domain-framework"
      }
   )
   public abstract static sealed class Errors
      extends ErrorResult
      permits ToolUpdate.Errors.DownloadAlreadyRunning,
      ToolUpdate.Errors.DownloadCancelled,
      ToolUpdate.Errors.UpdateCheckSkipped {
      private Errors() {
      }

      public Errors(DefaultConstructorMarker $constructor_marker) {
         this();
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ToolUpdate$Errors$DownloadAlreadyRunning;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ToolUpdate$Errors;",
               "()V",
               "domain-framework"
         }
      )
      public static final class DownloadAlreadyRunning extends ToolUpdate.Errors {
         @NotNull
         public static final ToolUpdate.Errors.DownloadAlreadyRunning INSTANCE = new ToolUpdate.Errors.DownloadAlreadyRunning();

         private DownloadAlreadyRunning() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ToolUpdate$Errors$DownloadCancelled;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ToolUpdate$Errors;",
               "()V",
               "domain-framework"
         }
      )
      public static final class DownloadCancelled extends ToolUpdate.Errors {
         @NotNull
         public static final ToolUpdate.Errors.DownloadCancelled INSTANCE = new ToolUpdate.Errors.DownloadCancelled();

         private DownloadCancelled() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ToolUpdate$Errors$UpdateCheckSkipped;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ToolUpdate$Errors;",
               "()V",
               "domain-framework"
         }
      )
      public static final class UpdateCheckSkipped extends ToolUpdate.Errors {
         @NotNull
         public static final ToolUpdate.Errors.UpdateCheckSkipped INSTANCE = new ToolUpdate.Errors.UpdateCheckSkipped();

         private UpdateCheckSkipped() {
            super(null);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0001\u0004B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0003\u0082\u0001\u0001\u0005\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ToolUpdate$Events;",
            "T",
            "Lcom/bosch/ebike/diagnostic/common/bus/Event;",
            "()V",
            "DownloadComplete",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ToolUpdate$Events$DownloadComplete;",
            "domain-framework"
      }
   )
   public abstract static sealed class Events<T> extends Event<T> permits ToolUpdate.Events.DownloadComplete {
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
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ToolUpdate$Events$DownloadComplete;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ToolUpdate$Events;",
               "",
               "()V",
               "domain-framework"
         }
      )
      public static final class DownloadComplete extends ToolUpdate.Events<Unit> {
         @NotNull
         public static final ToolUpdate.Events.DownloadComplete INSTANCE = new ToolUpdate.Events.DownloadComplete();

         private DownloadComplete() {
            super(null);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u00002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0003:\u0006\t\n\u000b\f\r\u000eB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0006\u000f\u0010\u0011\u0012\u0013\u0014\u00a8\u0006\u0015",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ToolUpdate$Methods;",
            "A",
            "T",
            "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
            "()V",
            "baseAddress",
            "Ljava/net/URI;",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "CancelBdpDownload",
            "ClearDownloadIfErrorneous",
            "ClearDownloadedInstaller",
            "StartBdpDownload",
            "StartInstallation",
            "TriggerUpdateCheck",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ToolUpdate$Methods$CancelBdpDownload;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ToolUpdate$Methods$ClearDownloadIfErrorneous;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ToolUpdate$Methods$ClearDownloadedInstaller;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ToolUpdate$Methods$StartBdpDownload;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ToolUpdate$Methods$StartInstallation;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ToolUpdate$Methods$TriggerUpdateCheck;",
            "domain-framework"
      }
   )
   public abstract static sealed class Methods<A, T>
      extends Method<A, T>
      permits ToolUpdate.Methods.CancelBdpDownload,
      ToolUpdate.Methods.ClearDownloadIfErrorneous,
      ToolUpdate.Methods.ClearDownloadedInstaller,
      ToolUpdate.Methods.StartBdpDownload,
      ToolUpdate.Methods.StartInstallation,
      ToolUpdate.Methods.TriggerUpdateCheck {
      @NotNull
      private final URI baseAddress = ToolUpdate.INSTANCE.getAddress();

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
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ToolUpdate$Methods$CancelBdpDownload;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ToolUpdate$Methods;",
               "",
               "()V",
               "domain-framework"
         }
      )
      public static final class CancelBdpDownload extends ToolUpdate.Methods<Unit, Unit> {
         @NotNull
         public static final ToolUpdate.Methods.CancelBdpDownload INSTANCE = new ToolUpdate.Methods.CancelBdpDownload();

         private CancelBdpDownload() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ToolUpdate$Methods$ClearDownloadIfErrorneous;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ToolUpdate$Methods;",
               "",
               "()V",
               "domain-framework"
         }
      )
      public static final class ClearDownloadIfErrorneous extends ToolUpdate.Methods<Unit, Unit> {
         @NotNull
         public static final ToolUpdate.Methods.ClearDownloadIfErrorneous INSTANCE = new ToolUpdate.Methods.ClearDownloadIfErrorneous();

         private ClearDownloadIfErrorneous() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ToolUpdate$Methods$ClearDownloadedInstaller;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ToolUpdate$Methods;",
               "",
               "()V",
               "domain-framework"
         }
      )
      public static final class ClearDownloadedInstaller extends ToolUpdate.Methods<Unit, Unit> {
         @NotNull
         public static final ToolUpdate.Methods.ClearDownloadedInstaller INSTANCE = new ToolUpdate.Methods.ClearDownloadedInstaller();

         private ClearDownloadedInstaller() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ToolUpdate$Methods$StartBdpDownload;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ToolUpdate$Methods;",
               "",
               "Lcom/bosch/ebike/diagnostic/common/common/util/SubscribableProgress;",
               "()V",
               "domain-framework"
         }
      )
      public static final class StartBdpDownload extends ToolUpdate.Methods<Unit, SubscribableProgress> {
         @NotNull
         public static final ToolUpdate.Methods.StartBdpDownload INSTANCE = new ToolUpdate.Methods.StartBdpDownload();

         private StartBdpDownload() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ToolUpdate$Methods$StartInstallation;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ToolUpdate$Methods;",
               "",
               "()V",
               "domain-framework"
         }
      )
      public static final class StartInstallation extends ToolUpdate.Methods<Unit, Unit> {
         @NotNull
         public static final ToolUpdate.Methods.StartInstallation INSTANCE = new ToolUpdate.Methods.StartInstallation();

         private StartInstallation() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002 \u0012\u0004\u0012\u00020\u0002\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ToolUpdate$Methods$TriggerUpdateCheck;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ToolUpdate$Methods;",
               "",
               "Ljava/util/concurrent/CompletableFuture;",
               "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
               "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpVersion$LatestBdpVersionInfo;",
               "()V",
               "domain-framework"
         }
      )
      public static final class TriggerUpdateCheck extends ToolUpdate.Methods<Unit, CompletableFuture<Either<ErrorResult, BdpVersion.LatestBdpVersionInfo>>> {
         @NotNull
         public static final ToolUpdate.Methods.TriggerUpdateCheck INSTANCE = new ToolUpdate.Methods.TriggerUpdateCheck();

         private TriggerUpdateCheck() {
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
