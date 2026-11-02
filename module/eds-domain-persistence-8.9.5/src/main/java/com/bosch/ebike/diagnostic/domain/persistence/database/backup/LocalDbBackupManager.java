package com.bosch.ebike.diagnostic.domain.persistence.database.backup;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.DatabaseObject;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Filesystem.Methods.Database;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.DbConf;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.domain.credentialmanager.Credentials;
import com.bosch.ebike.diagnostic.domain.persistence.database.connector.DatabaseConnector;
import com.google.inject.Inject;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileTime;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Regex;
import kotlin.time.ExperimentalTime;
import kotlin.time.TimeSource.Monotonic;
import kotlinbruecke.KotlinBruecke;
import org.h2.tools.Script;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000 *2\u00020\u0001:\u0001*B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0006\u0010\u0016\u001a\u00020\u0017J\u0018\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cJ \u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cJ\u0006\u0010 \u001a\u00020\u001eJ\u001b\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001e0\"2\u0006\u0010#\u001a\u00020\u001eH\u0000\u00a2\u0006\u0002\b$J\u0010\u0010%\u001a\u0004\u0018\u00010&2\u0006\u0010#\u001a\u00020\u001eJ'\u0010'\u001a\u00020(2\u0006\u0010#\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0000\u00a2\u0006\u0002\b)R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR#\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\n8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0010\u001a\u00020\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015\u00a8\u0006+",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/persistence/database/backup/LocalDbBackupManager;",
         "",
         "settings",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "(Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;Lcom/bosch/ebike/diagnostic/common/bus/Bus;)V",
         "getBus",
         "()Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "dateTimeFormat",
         "Ljava/time/format/DateTimeFormatter;",
         "kotlin.jvm.PlatformType",
         "getDateTimeFormat",
         "()Ljava/time/format/DateTimeFormatter;",
         "dateTimeFormat$delegate",
         "Lkotlin/Lazy;",
         "filenameRegex",
         "Lkotlin/text/Regex;",
         "getFilenameRegex",
         "()Lkotlin/text/Regex;",
         "getSettings",
         "()Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "autoDeleteOldBackups",
         "",
         "checkAndCreateBackup",
         "dbConf",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/DbConf;",
         "creds",
         "Lcom/bosch/ebike/diagnostic/domain/credentialmanager/Credentials;",
         "createBackup",
         "Ljava/nio/file/Path;",
         "targetPath",
         "getBackupFolderPath",
         "getBackups",
         "Ljava/util/stream/Stream;",
         "backupPath",
         "getBackups$eds_domain_persistence",
         "getLatestBackupTimestamp",
         "Ljava/nio/file/attribute/FileTime;",
         "shouldCreateBackup",
         "",
         "shouldCreateBackup$eds_domain_persistence",
         "Companion",
         "eds-domain-persistence"
   }
)
@ExperimentalTime
public final class LocalDbBackupManager {
   @NotNull
   public static final LocalDbBackupManager.Companion Companion = new LocalDbBackupManager.Companion(null);
   @NotNull
   private final Settings settings;
   @NotNull
   private final Bus bus;
   @NotNull
   private final Regex filenameRegex;
   @NotNull
   private final Lazy dateTimeFormat$delegate;
   private static final Logger LOGGER = LoggerFactory.getLogger(LocalDbBackupManager.class);

   @Inject
   public LocalDbBackupManager(@NotNull Settings settings, @NotNull Bus bus) {
      super();
      Intrinsics.checkNotNullParameter(settings, "settings");
      Intrinsics.checkNotNullParameter(bus, "bus");
      this.settings = settings;
      this.bus = bus;
      this.filenameRegex = new Regex("backup_([0-9]{8}-[0-9]{6}).zip");
      this.dateTimeFormat$delegate = LazyKt.lazy(LocalDbBackupManager.dateTimeFormat$2.INSTANCE);
   }

   @NotNull
   public final Settings getSettings() {
      return this.settings;
   }

   @NotNull
   public final Bus getBus() {
      return this.bus;
   }

   @NotNull
   public final Regex getFilenameRegex() {
      return this.filenameRegex;
   }

   public final DateTimeFormatter getDateTimeFormat() {
      Lazy dateTimeFormatDelegate = this.dateTimeFormat$delegate;
      return (DateTimeFormatter)dateTimeFormatDelegate.getValue();
   }

   @NotNull
   public final Path getBackupFolderPath() {
      try {
         Path customPath = this.settings.get(Setting.DatabaseBackupPath);
         if (customPath != null) {
            return customPath;
         }

         Path customDbPath = this.settings.get(Setting.DatabasePath);
         if (customDbPath != null) {
            return customDbPath;
         }

         Object pathValue = this.bus.rpcSync(Database.INSTANCE).getRight();
         Intrinsics.checkNotNullExpressionValue(pathValue, "bus.rpcSync(Filesystem.Methods.Database).right");
         return (Path)pathValue;
      } catch (Exception e) {
         LOGGER.warn("Error getting DB backup path, using fallback...");
         String programData = System.getenv("PROGRAMDATA");
         String[] pathParts = new String[]{"BoschDiagnosticTool3"};
         Path backupPath = Path.of(programData, pathParts).resolve("db");
         Intrinsics.checkNotNullExpressionValue(backupPath, "of(System.getenv(\"PROGRA\u2026sticTool3\").resolve(\"db\")");
         return backupPath;
      }
   }

   public final void checkAndCreateBackup(@NotNull DbConf dbConf, @Nullable Credentials creds) {
      Intrinsics.checkNotNullParameter(dbConf, "dbConf");
      Path backupPath = this.getBackupFolderPath();
      if (this.shouldCreateBackup$eds_domain_persistence(backupPath, dbConf, creds)) {
         LOGGER.info("Creating backup at {}", backupPath);
         this.createBackup(backupPath, dbConf, creds);
      }
   }

   public final void autoDeleteOldBackups() {
      int maxBackups = this.settings.get(Setting.DatabaseBackupMaxcount).intValue();
      List filesToDelete = this.getBackups$eds_domain_persistence(this.getBackupFolderPath())
         .sorted(Comparator.comparing(LocalDbBackupManager::autoDeleteOldBackups$lambda$0).reversed())
         .skip(maxBackups)
         .toList();
      Intrinsics.checkNotNullExpressionValue(filesToDelete, "filesToDelete");
      Iterable $this$forEach$iv = filesToDelete;

      for (Object element$iv : $this$forEach$iv) {
         Path it = (Path)element$iv;

         try {
            Intrinsics.checkNotNullExpressionValue(it, "it");
            Files.deleteIfExists(it);
         } catch (Exception e) {
            LOGGER.warn("Error deleting backup {}", it, e);
         }
      }
   }

   public final boolean shouldCreateBackup$eds_domain_persistence(@NotNull Path backupPath, @NotNull DbConf dbConf, @Nullable Credentials creds) {
      Intrinsics.checkNotNullParameter(backupPath, "backupPath");
      Intrinsics.checkNotNullParameter(dbConf, "dbConf");
      if (this.settings.get(Setting.DatabaseBackupDisable)) {
         return false;
      }

      FileTime latestBackupValue = this.getLatestBackupTimestamp(backupPath);
      if (latestBackupValue == null) {
         return true;
      }

      FileTime latestBackup = latestBackupValue;
      Object lastModified = new String[]{"Configuration", "ConfigurationData$ConfigurationDeletion", "productioncontainerdata"};
      List<String> tablesToCheck = CollectionsKt.<String>listOf((String[])lastModified);
      lastModified = null;
      lastModified = Timestamp.from(latestBackup.toInstant());

      try {
         var e = DatabaseConnector.INSTANCE.getConnection(dbConf, creds);
         Throwable connectionThrowable = null;

         try {
            Connection conn = (Connection)e;
            var statement = conn.createStatement();
            Throwable statementThrowable = null;

            try {
               Statement stmt = (Statement)statement;

               for (String table : tablesToCheck) {
                  try {
                     var ex = stmt.executeQuery(
                        "SELECT MAX(" + DatabaseObject._created.getName() + "), MAX(" + DatabaseObject._modified.getName() + ") FROM " + table
                     );
                     Throwable resultSetThrowable = null;

                     try {
                        ResultSet resultSet = (ResultSet)ex;
                        if (resultSet.next()) {
                           Timestamp created = resultSet.getTimestamp(1);
                           Timestamp modified = resultSet.getTimestamp(2);
                           Comparable lastModifiedValue = (Comparable)lastModified;
                           Comparable createdValue = (Comparable)created;
                           if (created == null) {
                              createdValue = (Comparable)(Timestamp)lastModified;
                           }

                           createdValue = createdValue;
                           Comparable modifiedValue = (Comparable)modified;
                           if (modified == null) {
                              modifiedValue = (Comparable)(Timestamp)lastModified;
                           }

                           lastModified = ComparisonsKt.<Comparable<Object>>maxOf(lastModifiedValue, createdValue, modifiedValue);
                        }

                        Unit unitResult = Unit.INSTANCE;
                     } catch (Throwable caughtThrowable) {
                        resultSetThrowable = caughtThrowable;
                        throw caughtThrowable;
                     } finally {
                        AutoCloseableKt.closeFinally(ex, resultSetThrowable);
                     }
                  } catch (SQLException ex) {
                     LOGGER.info("Error reading DB, this is probably fine (table not found or smth.)", ex);
                  }
               }

               Unit unitResult = Unit.INSTANCE;
            } catch (Throwable caughtThrowable) {
               statementThrowable = caughtThrowable;
               throw caughtThrowable;
            } finally {
               AutoCloseableKt.closeFinally(statement, statementThrowable);
            }

            Unit unitResult = Unit.INSTANCE;
         } catch (Throwable caughtThrowable) {
            connectionThrowable = caughtThrowable;
            throw caughtThrowable;
         } finally {
            AutoCloseableKt.closeFinally(e, connectionThrowable);
         }
      } catch (SQLException e) {
         LOGGER.error("Error reading DB!", e);
      }

      return ((Timestamp)lastModified).toInstant().isAfter(latestBackup.toInstant());
   }

   @Nullable
   public final FileTime getLatestBackupTimestamp(@NotNull Path backupPath) {
      Intrinsics.checkNotNullParameter(backupPath, "backupPath");
      return this.getBackups$eds_domain_persistence(backupPath)
         .map(LocalDbBackupManager::getLatestBackupTimestamp$lambda$5)
         .max(Comparator.naturalOrder())
         .orElse(null);
   }

   @NotNull
   public final Stream<Path> getBackups$eds_domain_persistence(@NotNull Path backupPath) {
      Intrinsics.checkNotNullParameter(backupPath, "backupPath");
      Stream backups;
      if (!Files.exists(backupPath)) {
         backups = Stream.of();
         Intrinsics.checkNotNullExpressionValue(backups, "{\n      Stream.of()\n    }");
      } else {
         try {
            backups = Files.list(backupPath).filter(x$0 -> LocalDbBackupManager.getBackups$lambda$6(this, (Path)x$0));
         } catch (IOException $e) {
            throw LocalDbBackupManager.<RuntimeException>$sneakyThrow($e);
         }

         Intrinsics.checkNotNullExpressionValue(backups, "{\n      Files.list(backu\u2026eName.toString()) }\n    }");
      }

      return backups;
   }

   @NotNull
   public final Path createBackup(@NotNull Path targetPath, @NotNull DbConf dbConf, @Nullable Credentials creds) {
      Intrinsics.checkNotNullParameter(targetPath, "targetPath");
      Intrinsics.checkNotNullParameter(dbConf, "dbConf");
      try {
         Files.createDirectories(targetPath);
      } catch (IOException $e) {
         throw LocalDbBackupManager.<RuntimeException>$sneakyThrow($e);
      }
      Path backupFilePath = targetPath.resolve("backup_" + LocalDateTime.now().format(this.getDateTimeFormat()) + ".zip");
      Monotonic $this$measureTime$iv$iv = Monotonic.INSTANCE;
      long mark$iv$iv = KotlinBruecke.TimeSource_Monotonic_markNow$z9LOYto($this$measureTime$iv$iv);
      String jdbcPath = dbConf.getJdbcPath();
      String usernameRaw = creds != null ? creds.getUsername() : null;
      String username;
      if (usernameRaw == null) {
         username = "";
      } else {
         Intrinsics.checkNotNullExpressionValue(usernameRaw, "creds?.username ?: \"\"");
         username = usernameRaw;
      }

      String password;
      label21: {
         if (creds != null) {
            char[] passwordChars = creds.getPassword();
            if (passwordChars != null) {
               char[] p0 = passwordChars;
               String usernameValue = username;
               String jdbcPathValue = jdbcPath;
               String passwordValue = new String(p0);
               jdbcPath = jdbcPathValue;
               username = usernameValue;
               password = passwordValue;
               break label21;
            }
         }

         password = "";
      }

      try {
         Script.process(jdbcPath, username, password, backupFilePath.toString(), "", "compression zip");
      } catch (SQLException $e) {
         throw LocalDbBackupManager.<RuntimeException>$sneakyThrow($e);
      }
      long elapsed = KotlinBruecke.TimeSource_Monotonic_ValueTimeMark_elapsedNow$UwyO8pc(mark$iv$iv);
      LOGGER.info("Created backup in {}", KotlinBruecke.Duration_box$impl(elapsed));
      Intrinsics.checkNotNullExpressionValue(backupFilePath, "backupFilePath");
      return backupFilePath;
   }

   private static final FileTime autoDeleteOldBackups$lambda$0(Path it) {
      Intrinsics.checkNotNullExpressionValue(it, "it");
      Path path = it;
      LinkOption[] options = new LinkOption[]{LinkOption.NOFOLLOW_LINKS};
      options = options;
      FileTime lastModifiedTime;
      try {
         lastModifiedTime = Files.getLastModifiedTime(path, Arrays.copyOf(options, options.length));
      } catch (IOException $e) {
         throw LocalDbBackupManager.<RuntimeException>$sneakyThrow($e);
      }
      Intrinsics.checkNotNullExpressionValue(lastModifiedTime, "getLastModifiedTime(this, *options)");
      return lastModifiedTime;
   }

   private static final FileTime getLatestBackupTimestamp$lambda$5(Path it) {
      Intrinsics.checkNotNullExpressionValue(it, "it");
      Path path = it;
      LinkOption[] options = new LinkOption[]{LinkOption.NOFOLLOW_LINKS};
      options = options;
      FileTime lastModifiedTime;
      try {
         lastModifiedTime = Files.getLastModifiedTime(path, Arrays.copyOf(options, options.length));
      } catch (IOException $e) {
         throw LocalDbBackupManager.<RuntimeException>$sneakyThrow($e);
      }
      Intrinsics.checkNotNullExpressionValue(lastModifiedTime, "getLastModifiedTime(this, *options)");
      return lastModifiedTime;
   }

   private static final boolean getBackups$lambda$6(LocalDbBackupManager this$0, Path it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      return this$0.filenameRegex.matches(it.getFileName().toString());
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/domain/persistence/database/backup/LocalDbBackupManager$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "eds-domain-persistence"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n\u00a2\u0006\u0002\b\u0003",
      d2 = {"<anonymous>", "Ljava/time/format/DateTimeFormatter;", "kotlin.jvm.PlatformType", "invoke"}
   )
   static final class dateTimeFormat$2 extends Lambda<DateTimeFormatter> implements Function0<DateTimeFormatter> {
      public static final LocalDbBackupManager.dateTimeFormat$2 INSTANCE = new LocalDbBackupManager.dateTimeFormat$2();

      dateTimeFormat$2() {
         super(0);
      }

      public final DateTimeFormatter invoke() {
         return DateTimeFormatter.ofPattern("yyyyMMdd-kkmmss");
      }
   }

   @SuppressWarnings("unchecked")
   private static <T extends Throwable> RuntimeException $sneakyThrow(Throwable t) throws T {
      throw (T)t; // Kotlin kennt keine geprüften Ausnahmen: unverändert weiterwerfen
   }
}
