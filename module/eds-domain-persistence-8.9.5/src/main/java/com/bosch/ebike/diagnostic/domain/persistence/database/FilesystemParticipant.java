package com.bosch.ebike.diagnostic.domain.persistence.database;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Filesystem;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Filesystem.Methods.BdpUpdate;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Filesystem.Methods.ConfigurationContainers;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Filesystem.Methods.Database;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Filesystem.Methods.Dev;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Filesystem.Methods.Documents;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Filesystem.Methods.FieldData;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Filesystem.Methods.Firmwares;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Filesystem.Methods.Html;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Filesystem.Methods.IbdLogo;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Filesystem.Methods.IssueOverview;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Filesystem.Methods.Issues;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Filesystem.Methods.LocalDatabasePath;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Filesystem.Methods.Logs;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Filesystem.Methods.OemFirmwares;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Filesystem.Methods.ProductionContainers;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Filesystem.Methods.ProductionLogs;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Filesystem.Methods.Profile;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Filesystem.Methods.ProgramData;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Filesystem.Methods.Temp;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Filesystem.Methods.UpdateContainers;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Filesystem.Methods.Urls;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Filesystem.Methods.UserHome;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Filesystem.Methods.UserManual;
import com.bosch.ebike.diagnostic.common.bus.AbstractParticipant;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.common.util.Advapi32UtilWrapper;
import com.google.common.base.Strings;
import com.google.inject.Inject;
import com.sun.jna.platform.win32.Win32Exception;
import com.sun.jna.platform.win32.WinReg;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FilesystemParticipant extends AbstractParticipant {
   private static final Path PROGRAMDATA = Paths.get(System.getenv("PROGRAMDATA"), "BoschDiagnosticTool3");
   private static final Path DATABASE = PROGRAMDATA.resolve("db");
   private static final Path FIRMWARES = PROGRAMDATA.resolve("firmwares");
   private static final Path OEM_FIRMWARES = FIRMWARES.resolve("oem");
   private static final Path UPDATE_CONTAINERS = PROGRAMDATA.resolve("update_containers");
   private static final Path CONFIGURATION_CONTAINERS = PROGRAMDATA.resolve("configuration_containers");
   private static final Path PRODUCTION_LOGS = PROGRAMDATA.resolve("production_logs");
   private static final Path PRODUCTION_CONTAINERS = PROGRAMDATA.resolve("production_containers");
   private static final Path PROFILE = PROGRAMDATA.resolve("profile");
   private static final Path USER_MANUAL = PROGRAMDATA.resolve("manual");
   private static final Path ISSUES = PROGRAMDATA.resolve("issues");
   private static final Path ISSUE_OVERVIEW = PROGRAMDATA.resolve("issues");
   private static final Path URLS = PROGRAMDATA.resolve("urls");
   private static final Path DEV = PROGRAMDATA.resolve("dev");
   private static final Path HTML = PROGRAMDATA.resolve("html");
   private static final Path LOGS = PROGRAMDATA.resolve("logs");
   private static final Path TEMP = PROGRAMDATA.resolve("temp");
   private static final Path DATA_MINING_LOG = PROGRAMDATA.resolve("data");
   private static final String USER_HOME_PROPERTY = "user.home";
   private static final Path USER_HOME = Paths.get(System.getProperty("user.home"));
   private static final Path DOCUMENTS_FALLBACK = USER_HOME.resolve("Documents");
   private static final Path DOWNLOADS_FALLBACK = USER_HOME.resolve("Downloads");
   private static final Logger LOGGER = LoggerFactory.getLogger(FilesystemParticipant.class);
   private final Settings settings;
   private final Advapi32UtilWrapper advapi32Util;

   @Inject
   protected FilesystemParticipant(Settings settings, Advapi32UtilWrapper advapi32Util) {
      super(Filesystem.INSTANCE, List.of());
      this.settings = settings;
      this.advapi32Util = advapi32Util;
   }

   @Override
   protected void doInit() {
      this.registerMethod(ProgramData.INSTANCE, wrap(PROGRAMDATA));
      this.registerMethod(Database.INSTANCE, wrap(DATABASE));
      this.registerMethod(Firmwares.INSTANCE, wrap(FIRMWARES));
      this.registerMethod(OemFirmwares.INSTANCE, wrap(OEM_FIRMWARES));
      this.registerMethod(UpdateContainers.INSTANCE, wrap(UPDATE_CONTAINERS));
      this.registerMethod(ConfigurationContainers.INSTANCE, wrap(CONFIGURATION_CONTAINERS));
      this.registerMethod(ProductionLogs.INSTANCE, wrap(PRODUCTION_LOGS));
      this.registerMethod(ProductionContainers.INSTANCE, wrap(PRODUCTION_CONTAINERS));
      this.registerMethod(Profile.INSTANCE, wrap(PROFILE));
      this.registerMethod(BdpUpdate.INSTANCE, this.getDownloads());
      this.registerMethod(Issues.INSTANCE, wrap(ISSUES));
      this.registerMethod(IssueOverview.INSTANCE, wrap(ISSUE_OVERVIEW));
      this.registerMethod(UserManual.INSTANCE, wrap(USER_MANUAL));
      this.registerMethod(Urls.INSTANCE, wrap(URLS));
      this.registerMethod(Dev.INSTANCE, wrap(DEV));
      this.registerMethod(Html.INSTANCE, wrap(HTML));
      this.registerMethod(Logs.INSTANCE, wrap(LOGS));
      this.registerMethod(Temp.INSTANCE, wrap(TEMP));
      this.registerMethod(FieldData.INSTANCE, wrap(DATA_MINING_LOG));
      this.registerMethod(UserHome.INSTANCE, wrap(USER_HOME));
      this.registerMethod(Documents.INSTANCE, this.getDocuments());
      this.registerMethod(IbdLogo.INSTANCE, unit -> wrap(PROFILE).invoke(unit).mapRight(profile -> profile.resolve("ibd_logo.png")));
      this.registerMethod(LocalDatabasePath.INSTANCE, this::getLocalDatabasePath);
   }

   protected Function1<Unit, Either<ErrorResult, Path>> getDownloads() {
      String settingsOverride = this.settings.get(Setting.BdpUpdateDownloadOverride);
      if (!Strings.isNullOrEmpty(settingsOverride)) {
         return wrap(Path.of(expandEnv(settingsOverride)));
      }

      try {
         String pathString = this.advapi32Util
            .registryGetStringValue(
               WinReg.HKEY_CURRENT_USER, "Software\\Microsoft\\Windows\\CurrentVersion\\Explorer\\User Shell Folders", "{374DE290-123F-4565-9164-39C4925E467B}"
            );
         return wrap(Path.of(expandEnv(pathString)));
      } catch (Win32Exception e) {
         LOGGER.error("Error getting downloads folder, using fallback", e);
         return wrap(DOWNLOADS_FALLBACK);
      }
   }

   protected Function1<Unit, Either<ErrorResult, Path>> getDocuments() {
      try {
         String pathString = this.advapi32Util
            .registryGetStringValue(WinReg.HKEY_CURRENT_USER, "Software\\Microsoft\\Windows\\CurrentVersion\\Explorer\\User Shell Folders", "Personal");
         return wrap(Path.of(expandEnv(pathString)));
      } catch (Win32Exception e) {
         LOGGER.error("Error getting documents folder, using fallback", e);
         return wrap(DOCUMENTS_FALLBACK);
      }
   }

   protected static String expandEnv(String s) {
      StringBuilder result = new StringBuilder();
      String pattern = "%(\\w+)%";
      Matcher matcher = Pattern.compile(pattern).matcher(s);

      while (matcher.find()) {
         String varname = matcher.group(1);
         String replacement = Strings.nullToEmpty(System.getenv(varname));
         matcher.appendReplacement(result, Matcher.quoteReplacement(replacement));
      }

      matcher.appendTail(result);
      return result.toString();
   }

   protected static Function1<Unit, Either<ErrorResult, Path>> wrap(Path p) {
      return unit -> {
         try {
            return Either.right(Files.createDirectories(p));
         } catch (IOException e) {
            LOGGER.error(e.getMessage(), e);
            return Either.left(new ExceptionThrown(e));
         }
      };
   }

   protected String getLocalDatabasePath(Path basePath) {
      return "file:" + basePath.resolve("configurations").toAbsolutePath().toString().replace('\\', '/');
   }

   private Either<ErrorResult, String> getLocalDatabasePath(Unit unit) {
      Path path = this.settings.get(Setting.DatabasePath);
      return path != null ? Either.right("file:" + path + "\\configurations;WRITE_DELAY=0") : wrap(DATABASE).invoke(unit).mapRight(this::getLocalDatabasePath);
   }
}
