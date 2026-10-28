package com.bosch.ebike.diagnostic.base.domain.framework.util;

import java.lang.System.Logger;
import java.lang.System.LoggerFinder;
import java.lang.System.Logger.Level;
import java.util.ResourceBundle;
import org.slf4j.LoggerFactory;

public class Slf4JSystemLogger implements Logger {
   private final org.slf4j.Logger logger;
   private final String name;

   public Slf4JSystemLogger(String name) {
      this.name = name;
      this.logger = LoggerFactory.getLogger(name);
   }

   @Override
   public String getName() {
      return this.name;
   }

   @Override
   public boolean isLoggable(Level level) {
      switch (level) {
         case INFO:
            return this.logger.isInfoEnabled();
         case WARNING:
            return this.logger.isWarnEnabled();
         case DEBUG:
            return this.logger.isDebugEnabled();
         case ERROR:
            return this.logger.isErrorEnabled();
         default:
            return this.logger.isTraceEnabled();
      }
   }

   @Override
   public void log(Level level, ResourceBundle bundle, String msg, Throwable thrown) {
      if (this.isLoggable(level)) {
         switch (level) {
            case INFO:
               this.logger.info(msg, thrown);
               break;
            case WARNING:
               this.logger.warn(msg, thrown);
               break;
            case DEBUG:
               this.logger.debug(msg, thrown);
               break;
            case ERROR:
               this.logger.error(msg, thrown);
               break;
            case TRACE:
               this.logger.trace(msg, thrown);
         }
      }
   }

   @Override
   public void log(Level level, ResourceBundle bundle, String format, Object... params) {
      if (this.isLoggable(level)) {
         if (params != null) {
            format = this.fixFormat(format, params.length);
         }

         switch (level) {
            case INFO:
               this.logger.info(format, params);
               break;
            case WARNING:
               this.logger.warn(format, params);
               break;
            case DEBUG:
               this.logger.debug(format, params);
               break;
            case ERROR:
               this.logger.error(format, params);
               break;
            case TRACE:
               this.logger.trace(format, params);
         }
      }
   }

   private String fixFormat(String format, int paramsLength) {
      StringBuilder stringBuilder = new StringBuilder(format);
      if (!format.contains("{}")) {
         stringBuilder.append(" {}".repeat(Math.max(0, paramsLength)));
      }

      return stringBuilder.toString();
   }

   public static class Slf4JSystemLoggerFinder extends LoggerFinder {
      @Override
      public Logger getLogger(String name, Module module) {
         return new Slf4JSystemLogger(name);
      }
   }
}
