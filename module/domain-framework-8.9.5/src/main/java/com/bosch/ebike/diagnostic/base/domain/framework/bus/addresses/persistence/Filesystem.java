package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence;

import com.bosch.ebike.diagnostic.common.bus.AddressBook;
import com.bosch.ebike.diagnostic.common.bus.Method;
import java.net.URI;
import java.nio.file.Path;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0001\u0007B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem;",
         "Lcom/bosch/ebike/diagnostic/common/bus/AddressBook;",
         "()V",
         "address",
         "Ljava/net/URI;",
         "getAddress",
         "()Ljava/net/URI;",
         "Methods",
         "domain-framework"
   }
)
public final class Filesystem extends AddressBook {
   @NotNull
   public static final Filesystem INSTANCE = new Filesystem();
   @NotNull
   private static final URI address = uri$init("/Filesystem/");

   private Filesystem() {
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
      d1 = "\u0000x\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u0002H\u00010\u0002:\u0017\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001fB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0017 !\"#$%&'()*+,-./0123456\u00a8\u00067",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods;",
            "T",
            "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
            "",
            "()V",
            "baseAddress",
            "Ljava/net/URI;",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "BdpUpdate",
            "ConfigurationContainers",
            "Database",
            "Dev",
            "Documents",
            "FieldData",
            "Firmwares",
            "Html",
            "IbdLogo",
            "IssueOverview",
            "Issues",
            "LocalDatabasePath",
            "Logs",
            "OemFirmwares",
            "ProductionContainers",
            "ProductionLogs",
            "Profile",
            "ProgramData",
            "Temp",
            "UpdateContainers",
            "Urls",
            "UserHome",
            "UserManual",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods$BdpUpdate;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods$ConfigurationContainers;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods$Database;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods$Dev;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods$Documents;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods$FieldData;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods$Firmwares;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods$Html;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods$IbdLogo;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods$IssueOverview;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods$Issues;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods$LocalDatabasePath;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods$Logs;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods$OemFirmwares;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods$ProductionContainers;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods$ProductionLogs;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods$Profile;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods$ProgramData;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods$Temp;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods$UpdateContainers;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods$Urls;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods$UserHome;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods$UserManual;",
            "domain-framework"
      }
   )
   public abstract static sealed class Methods<T>
      extends Method<Unit, T>
      permits Filesystem.Methods.BdpUpdate,
      Filesystem.Methods.ConfigurationContainers,
      Filesystem.Methods.Database,
      Filesystem.Methods.Dev,
      Filesystem.Methods.Documents,
      Filesystem.Methods.FieldData,
      Filesystem.Methods.Firmwares,
      Filesystem.Methods.Html,
      Filesystem.Methods.IbdLogo,
      Filesystem.Methods.IssueOverview,
      Filesystem.Methods.Issues,
      Filesystem.Methods.LocalDatabasePath,
      Filesystem.Methods.Logs,
      Filesystem.Methods.OemFirmwares,
      Filesystem.Methods.ProductionContainers,
      Filesystem.Methods.ProductionLogs,
      Filesystem.Methods.Profile,
      Filesystem.Methods.ProgramData,
      Filesystem.Methods.Temp,
      Filesystem.Methods.UpdateContainers,
      Filesystem.Methods.Urls,
      Filesystem.Methods.UserHome,
      Filesystem.Methods.UserManual {
      @NotNull
      private final URI baseAddress = Filesystem.INSTANCE.getAddress();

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
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods$BdpUpdate;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods;",
               "Ljava/nio/file/Path;",
               "()V",
               "domain-framework"
         }
      )
      public static final class BdpUpdate extends Filesystem.Methods<Path> {
         @NotNull
         public static final Filesystem.Methods.BdpUpdate INSTANCE = new Filesystem.Methods.BdpUpdate();

         private BdpUpdate() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods$ConfigurationContainers;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods;",
               "Ljava/nio/file/Path;",
               "()V",
               "domain-framework"
         }
      )
      public static final class ConfigurationContainers extends Filesystem.Methods<Path> {
         @NotNull
         public static final Filesystem.Methods.ConfigurationContainers INSTANCE = new Filesystem.Methods.ConfigurationContainers();

         private ConfigurationContainers() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods$Database;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods;",
               "Ljava/nio/file/Path;",
               "()V",
               "domain-framework"
         }
      )
      public static final class Database extends Filesystem.Methods<Path> {
         @NotNull
         public static final Filesystem.Methods.Database INSTANCE = new Filesystem.Methods.Database();

         private Database() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods$Dev;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods;",
               "Ljava/nio/file/Path;",
               "()V",
               "domain-framework"
         }
      )
      public static final class Dev extends Filesystem.Methods<Path> {
         @NotNull
         public static final Filesystem.Methods.Dev INSTANCE = new Filesystem.Methods.Dev();

         private Dev() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods$Documents;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods;",
               "Ljava/nio/file/Path;",
               "()V",
               "domain-framework"
         }
      )
      public static final class Documents extends Filesystem.Methods<Path> {
         @NotNull
         public static final Filesystem.Methods.Documents INSTANCE = new Filesystem.Methods.Documents();

         private Documents() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods$FieldData;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods;",
               "Ljava/nio/file/Path;",
               "()V",
               "domain-framework"
         }
      )
      public static final class FieldData extends Filesystem.Methods<Path> {
         @NotNull
         public static final Filesystem.Methods.FieldData INSTANCE = new Filesystem.Methods.FieldData();

         private FieldData() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods$Firmwares;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods;",
               "Ljava/nio/file/Path;",
               "()V",
               "domain-framework"
         }
      )
      public static final class Firmwares extends Filesystem.Methods<Path> {
         @NotNull
         public static final Filesystem.Methods.Firmwares INSTANCE = new Filesystem.Methods.Firmwares();

         private Firmwares() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods$Html;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods;",
               "Ljava/nio/file/Path;",
               "()V",
               "domain-framework"
         }
      )
      public static final class Html extends Filesystem.Methods<Path> {
         @NotNull
         public static final Filesystem.Methods.Html INSTANCE = new Filesystem.Methods.Html();

         private Html() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods$IbdLogo;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods;",
               "Ljava/nio/file/Path;",
               "()V",
               "domain-framework"
         }
      )
      public static final class IbdLogo extends Filesystem.Methods<Path> {
         @NotNull
         public static final Filesystem.Methods.IbdLogo INSTANCE = new Filesystem.Methods.IbdLogo();

         private IbdLogo() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods$IssueOverview;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods;",
               "Ljava/nio/file/Path;",
               "()V",
               "domain-framework"
         }
      )
      public static final class IssueOverview extends Filesystem.Methods<Path> {
         @NotNull
         public static final Filesystem.Methods.IssueOverview INSTANCE = new Filesystem.Methods.IssueOverview();

         private IssueOverview() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods$Issues;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods;",
               "Ljava/nio/file/Path;",
               "()V",
               "domain-framework"
         }
      )
      public static final class Issues extends Filesystem.Methods<Path> {
         @NotNull
         public static final Filesystem.Methods.Issues INSTANCE = new Filesystem.Methods.Issues();

         private Issues() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods$LocalDatabasePath;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods;",
               "",
               "()V",
               "domain-framework"
         }
      )
      public static final class LocalDatabasePath extends Filesystem.Methods<String> {
         @NotNull
         public static final Filesystem.Methods.LocalDatabasePath INSTANCE = new Filesystem.Methods.LocalDatabasePath();

         private LocalDatabasePath() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods$Logs;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods;",
               "Ljava/nio/file/Path;",
               "()V",
               "domain-framework"
         }
      )
      public static final class Logs extends Filesystem.Methods<Path> {
         @NotNull
         public static final Filesystem.Methods.Logs INSTANCE = new Filesystem.Methods.Logs();

         private Logs() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods$OemFirmwares;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods;",
               "Ljava/nio/file/Path;",
               "()V",
               "domain-framework"
         }
      )
      public static final class OemFirmwares extends Filesystem.Methods<Path> {
         @NotNull
         public static final Filesystem.Methods.OemFirmwares INSTANCE = new Filesystem.Methods.OemFirmwares();

         private OemFirmwares() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods$ProductionContainers;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods;",
               "Ljava/nio/file/Path;",
               "()V",
               "domain-framework"
         }
      )
      public static final class ProductionContainers extends Filesystem.Methods<Path> {
         @NotNull
         public static final Filesystem.Methods.ProductionContainers INSTANCE = new Filesystem.Methods.ProductionContainers();

         private ProductionContainers() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods$ProductionLogs;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods;",
               "Ljava/nio/file/Path;",
               "()V",
               "domain-framework"
         }
      )
      public static final class ProductionLogs extends Filesystem.Methods<Path> {
         @NotNull
         public static final Filesystem.Methods.ProductionLogs INSTANCE = new Filesystem.Methods.ProductionLogs();

         private ProductionLogs() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods$Profile;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods;",
               "Ljava/nio/file/Path;",
               "()V",
               "domain-framework"
         }
      )
      public static final class Profile extends Filesystem.Methods<Path> {
         @NotNull
         public static final Filesystem.Methods.Profile INSTANCE = new Filesystem.Methods.Profile();

         private Profile() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods$ProgramData;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods;",
               "Ljava/nio/file/Path;",
               "()V",
               "domain-framework"
         }
      )
      public static final class ProgramData extends Filesystem.Methods<Path> {
         @NotNull
         public static final Filesystem.Methods.ProgramData INSTANCE = new Filesystem.Methods.ProgramData();

         private ProgramData() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods$Temp;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods;",
               "Ljava/nio/file/Path;",
               "()V",
               "domain-framework"
         }
      )
      public static final class Temp extends Filesystem.Methods<Path> {
         @NotNull
         public static final Filesystem.Methods.Temp INSTANCE = new Filesystem.Methods.Temp();

         private Temp() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods$UpdateContainers;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods;",
               "Ljava/nio/file/Path;",
               "()V",
               "domain-framework"
         }
      )
      public static final class UpdateContainers extends Filesystem.Methods<Path> {
         @NotNull
         public static final Filesystem.Methods.UpdateContainers INSTANCE = new Filesystem.Methods.UpdateContainers();

         private UpdateContainers() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods$Urls;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods;",
               "Ljava/nio/file/Path;",
               "()V",
               "domain-framework"
         }
      )
      public static final class Urls extends Filesystem.Methods<Path> {
         @NotNull
         public static final Filesystem.Methods.Urls INSTANCE = new Filesystem.Methods.Urls();

         private Urls() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods$UserHome;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods;",
               "Ljava/nio/file/Path;",
               "()V",
               "domain-framework"
         }
      )
      public static final class UserHome extends Filesystem.Methods<Path> {
         @NotNull
         public static final Filesystem.Methods.UserHome INSTANCE = new Filesystem.Methods.UserHome();

         private UserHome() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods$UserManual;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods;",
               "Ljava/nio/file/Path;",
               "()V",
               "domain-framework"
         }
      )
      public static final class UserManual extends Filesystem.Methods<Path> {
         @NotNull
         public static final Filesystem.Methods.UserManual INSTANCE = new Filesystem.Methods.UserManual();

         private UserManual() {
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
