package com.bosch.ebike.diagnostic.common.common.settings.impl;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.AclEntry;
import java.nio.file.attribute.AclEntryFlag;
import java.nio.file.attribute.AclEntryPermission;
import java.nio.file.attribute.AclEntryType;
import java.nio.file.attribute.AclFileAttributeView;
import java.nio.file.attribute.GroupPrincipal;
import java.nio.file.attribute.UserPrincipalLookupService;
import java.nio.file.attribute.AclEntry.Builder;
import java.util.List;
import java.util.Properties;
import java.util.function.Function;
import java.util.function.Supplier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

final class SettingsPropertiesWrapper {
   private static final Logger LOGGER = LoggerFactory.getLogger(SettingsPropertiesWrapper.class);
   private static Properties instance = new Properties();
   private static final Path SETTINGS_PATH = Path.of(System.getenv("PROGRAMDATA"), "BoschDiagnosticTool3");
   public static final Path DEFAULT_SETTINGS_FILE = SETTINGS_PATH.resolve("settings.properties");
   private static Path SETTINGS_FILE = DEFAULT_SETTINGS_FILE;

   public static void setSettingsFile(Path settingsFile) throws IOException {
      SETTINGS_FILE = settingsFile;
      instance = new Properties();

      try (InputStream inputStream = Files.newInputStream(settingsFile)) {
         instance.load(inputStream);
      }
   }

   private static void makeFolderWritable(Path path) throws IOException {
      AclFileAttributeView aclView = Files.getFileAttributeView(path, AclFileAttributeView.class);
      UserPrincipalLookupService userLookupService = path.getFileSystem().getUserPrincipalLookupService();
      GroupPrincipal users = userLookupService.lookupPrincipalByGroupName("Users");
      Builder permissionBuilder = AclEntry.newBuilder();
      permissionBuilder.setPermissions(
            AclEntryPermission.READ_DATA,
            AclEntryPermission.WRITE_DATA,
            AclEntryPermission.APPEND_DATA,
            AclEntryPermission.WRITE_ATTRIBUTES,
            AclEntryPermission.WRITE_NAMED_ATTRS,
            AclEntryPermission.ADD_SUBDIRECTORY,
            AclEntryPermission.ADD_FILE,
            AclEntryPermission.DELETE_CHILD,
            AclEntryPermission.READ_NAMED_ATTRS,
            AclEntryPermission.READ_ACL,
            AclEntryPermission.SYNCHRONIZE
         )
         .setFlags(AclEntryFlag.DIRECTORY_INHERIT, AclEntryFlag.FILE_INHERIT)
         .setPrincipal(users)
         .setType(AclEntryType.ALLOW);
      List<AclEntry> acls = aclView.getAcl();
      acls.add(permissionBuilder.build());
      aclView.setAcl(acls);
   }

   private SettingsPropertiesWrapper() {
   }

   public static String get(SettingName key) {
      String value = instance.getProperty(key.name(), null);
      LOGGER.debug("Value for key: {} has value: {}", key, value);
      return value;
   }

   public static long getLong(SettingName key, long onNull) {
      return getAndConvert(key, s -> {
         try {
            return Long.parseLong(s.trim());
         } catch (NumberFormatException e) {
            return onNull;
         }
      }, () -> onNull);
   }

   public static int getInt(SettingName key, int onNull) {
      return getAndConvert(key, s -> {
         try {
            return Integer.parseInt(s.trim());
         } catch (NumberFormatException e) {
            return onNull;
         }
      }, () -> onNull);
   }

   public static boolean getBoolean(SettingName key) {
      return getBooleanOrElse(key, false);
   }

   public static boolean getBooleanOrElse(SettingName key, boolean orElse) {
      return getAndConvert(key, s -> Boolean.valueOf(s.trim()), () -> orElse);
   }

   public static <T extends Enum<T>> T getEnum(SettingName key, Class<T> clazz) {
      return getEnum(key, clazz, null);
   }

   public static <T extends Enum<T>> T getEnum(SettingName key, Class<T> clazz, T defaultValue) {
      return getAndConvert(key, it -> Enum.valueOf(clazz, it.trim()), () -> defaultValue);
   }

   public static double getDouble(SettingName key, double onNull) {
      return getAndConvert(key, s -> {
         try {
            return Double.parseDouble(s.trim());
         } catch (NumberFormatException e) {
            return onNull;
         }
      }, () -> onNull);
   }

   public static <T> T getAndConvert(SettingName key, Function<String, T> converter, Supplier<T> onNull) {
      String value = get(key);
      if (value == null) {
         return onNull.get();
      }

      try {
         return converter.apply(value);
      } catch (Exception e) {
         return onNull.get();
      }
   }

   public static void put(SettingName key, String value) {
      LOGGER.debug("Write Settings: value: {} into key: {}", value, key);
      instance.setProperty(key.name(), value);
      flushChanges();
   }

   public static void remove(SettingName key) {
      LOGGER.debug("Remove from Settings: key: {}", key);
      instance.remove(key.name());
      flushChanges();
   }

   public static synchronized void flushChanges() {
      try (OutputStream outputStream = Files.newOutputStream(SETTINGS_FILE)) {
         instance.store(outputStream, null);
      } catch (IOException e) {
         LOGGER.error("Error flushing changes to settings file!", e);
      }
   }

   static {
      try {
         Files.createDirectories(SETTINGS_PATH);
         if (SETTINGS_FILE.toFile().exists()) {
            try (InputStream inputStream = Files.newInputStream(SETTINGS_FILE)) {
               instance.load(inputStream);
            }
         } else {
            makeFolderWritable(SETTINGS_PATH);
            Files.createFile(SETTINGS_FILE);
         }
      } catch (IOException e) {
         LOGGER.error("Error loading settings from file!", e);
      }
   }
}
