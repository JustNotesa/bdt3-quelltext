package com.bosch.ebike.diagnostic.base.domain.framework.persistence.properties;

import java.util.Properties;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ConfigurationProperties {
   private static final Logger LOGGER = LoggerFactory.getLogger(ConfigurationProperties.class);
   private static final int DEFAULT_CORE_THREAD_COUNT = 16;
   private Properties properties;

   public ConfigurationProperties() {
   }

   public ConfigurationProperties(Properties properties) {
      this.properties = properties;
   }

   public Properties getProperties() {
      return this.properties;
   }

   public void setProperties(Properties properties) {
      this.properties = properties;
   }

   public int getIntProperty(String propertyName, int defaultValue) {
      String propertyValue = this.properties == null ? null : this.properties.getProperty(propertyName);
      if (propertyValue != null) {
         try {
            return Integer.parseInt(propertyValue);
         } catch (NumberFormatException e) {
            LOGGER.warn("The \"{}\" value of the \"{}\" property is not of type int", propertyValue, propertyName);
         }
      }

      return defaultValue;
   }

   public int getThreadPoolCoreThreadCount() {
      return this.getIntProperty("concurrent.threadPool.coreThreadCount", 16);
   }
}
