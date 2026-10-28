package com.bosch.ebike.diagnostic.base.ui.i18n;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;
import javax.inject.Singleton;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
public class BdResourceBundle {
   private static final Logger LOGGER = LoggerFactory.getLogger(BdResourceBundle.class);
   public static final String DEFAULT_PATH = "/bundle/";
   public static final String DEFAULT_SUFFIX = ".properties";
   private static final Properties EMPTY_PROPERTIES = new Properties();
   private final String path;
   private final String suffix;
   private final Map<String, Properties> propertiesCache;
   private Boolean logLoadFailsI18n = true;

   public BdResourceBundle() {
      this(null, null);
   }

   public BdResourceBundle(String path, String suffix) {
      this.path = StringUtils.appendIfMissing(StringUtils.defaultIfEmpty(path, "/bundle/"), "/");
      this.suffix = StringUtils.defaultIfEmpty(suffix, ".properties");
      this.propertiesCache = new ConcurrentHashMap<>();
   }

   public Properties getProperties(String tag) {
      return this.getProperties(tag, Locale.ROOT);
   }

   public Properties getProperties(String tag, Locale locale) {
      String bundleName = this.getBundleName(tag, locale);
      Properties properties = this.propertiesCache.get(bundleName);
      if (properties != null) {
         return properties;
      }

      properties = this.loadProperties(bundleName, locale == Locale.ROOT || this.logLoadFailsI18n);
      this.propertiesCache.put(bundleName, properties);
      return properties;
   }

   private String getBundleName(String tag, Locale locale) {
      return locale == Locale.ROOT ? tag : tag + "_" + locale.getLanguage();
   }

   private Properties loadProperties(String bundleName, boolean logLoadFails) {
      String bundlePath = this.path + bundleName + this.suffix;

      try (
         InputStream inStream = BdResourceBundle.class.getResourceAsStream(bundlePath);
         InputStreamReader reader = new InputStreamReader(inStream, StandardCharsets.UTF_8);
      ) {
         Properties properties = new Properties();
         properties.load(reader);
         return properties;
      } catch (IOException | NullPointerException e) {
         if (logLoadFails) {
            LOGGER.debug("Failed to load properties {}", bundlePath, e);
         }

         return EMPTY_PROPERTIES;
      }
   }

   public void logLoadFailsI18n(boolean logLoadFailsI18n) {
      this.logLoadFailsI18n = logLoadFailsI18n;
   }
}
