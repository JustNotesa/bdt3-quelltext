package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.DownloadProgress;
import com.bosch.ebike.diagnostic.common.bus.AddressBook;
import com.bosch.ebike.diagnostic.common.bus.Method;
import com.bosch.ebike.diagnostic.common.bus.WritableDataPoint;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import java.net.URI;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0003\u0007\b\tB\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\n",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/ObcFirmware;",
         "Lcom/bosch/ebike/diagnostic/common/bus/AddressBook;",
         "()V",
         "address",
         "Ljava/net/URI;",
         "getAddress",
         "()Ljava/net/URI;",
         "DataPoints",
         "Errors",
         "Methods",
         "domain-framework"
   }
)
public final class ObcFirmware extends AddressBook {
   @NotNull
   public static final ObcFirmware INSTANCE = new ObcFirmware();
   @NotNull
   private static final URI address = uri$init("/Firmware/");

   private ObcFirmware() {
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
      d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0001\bB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0001\t\u00a8\u0006\n",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/ObcFirmware$DataPoints;",
            "T",
            "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
            "()V",
            "baseAddress",
            "Ljava/net/URI;",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "LastCheckForUpdatesError",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/ObcFirmware$DataPoints$LastCheckForUpdatesError;",
            "domain-framework"
      }
   )
   public abstract static sealed class DataPoints<T> extends WritableDataPoint<T> permits ObcFirmware.DataPoints.LastCheckForUpdatesError {
      @NotNull
      private final URI baseAddress = ObcFirmware.INSTANCE.getAddress();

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
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/ObcFirmware$DataPoints$LastCheckForUpdatesError;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/ObcFirmware$DataPoints;",
               "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
               "()V",
               "domain-framework"
         }
      )
      public static final class LastCheckForUpdatesError extends ObcFirmware.DataPoints<ErrorResult> {
         @NotNull
         public static final ObcFirmware.DataPoints.LastCheckForUpdatesError INSTANCE = new ObcFirmware.DataPoints.LastCheckForUpdatesError();

         private LastCheckForUpdatesError() {
            super(null);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002\u0082\u0001\u0001\u0004\u00a8\u0006\u0005",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/ObcFirmware$Errors;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "()V",
            "NotLoggedIn",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/ObcFirmware$Errors$NotLoggedIn;",
            "domain-framework"
      }
   )
   public abstract static sealed class Errors extends ErrorResult permits ObcFirmware.Errors.NotLoggedIn {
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
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/ObcFirmware$Errors$NotLoggedIn;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/ObcFirmware$Errors;",
               "()V",
               "domain-framework"
         }
      )
      public static final class NotLoggedIn extends ObcFirmware.Errors {
         @NotNull
         public static final ObcFirmware.Errors.NotLoggedIn INSTANCE = new ObcFirmware.Errors.NotLoggedIn();

         private NotLoggedIn() {
            super(null);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0003:\u0002\t\nB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0002\u000b\f\u00a8\u0006\r",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/ObcFirmware$Methods;",
            "A",
            "R",
            "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
            "()V",
            "baseAddress",
            "Ljava/net/URI;",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "CheckForUpdates",
            "DownloadUpdates",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/ObcFirmware$Methods$CheckForUpdates;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/ObcFirmware$Methods$DownloadUpdates;",
            "domain-framework"
      }
   )
   public abstract static sealed class Methods<A, R> extends Method<A, R> permits ObcFirmware.Methods.CheckForUpdates, ObcFirmware.Methods.DownloadUpdates {
      @NotNull
      private final URI baseAddress = ObcFirmware.INSTANCE.getAddress();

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
         d1 = "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\"\u0012\u0018\u0012\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002\u0012\u0004\u0012\u00020\u00060\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/ObcFirmware$Methods$CheckForUpdates;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/ObcFirmware$Methods;",
               "Lkotlin/Pair;",
               "",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
               "Ljava/util/UUID;",
               "",
               "()V",
               "domain-framework"
         }
      )
      public static final class CheckForUpdates extends ObcFirmware.Methods<Pair<? extends Set<Component>, ? extends UUID>, Unit> {
         @NotNull
         public static final ObcFirmware.Methods.CheckForUpdates INSTANCE = new ObcFirmware.Methods.CheckForUpdates();

         private CheckForUpdates() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0007",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/ObcFirmware$Methods$DownloadUpdates;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/ObcFirmware$Methods;",
               "",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
               "",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/DownloadProgress;",
               "()V",
               "domain-framework"
         }
      )
      public static final class DownloadUpdates extends ObcFirmware.Methods<Set<Component>, List<DownloadProgress>> {
         @NotNull
         public static final ObcFirmware.Methods.DownloadUpdates INSTANCE = new ObcFirmware.Methods.DownloadUpdates();

         private DownloadUpdates() {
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
