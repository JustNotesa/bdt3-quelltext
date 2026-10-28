package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser;

import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.overview.ConfigurationOverviewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.overview.ConfigurationOverviewViewModel;

public abstract class ConfigurationEditResult {
   private final boolean shouldClose;
   private final ConfigurationOverviewPopup popup;

   ConfigurationEditResult(boolean shouldClose, ConfigurationOverviewPopup bdPopup) {
      this.shouldClose = shouldClose;
      this.popup = bdPopup;
   }

   public boolean shouldClose() {
      return this.shouldClose;
   }

   public ConfigurationOverviewPopup getPopup() {
      return this.popup;
   }

   public static class Discard extends ConfigurationEditResult {
      protected final ConfigurationOverviewViewModel config;

      public Discard(ConfigurationOverviewViewModel config, boolean shouldClose, ConfigurationOverviewPopup bdPopup) {
         super(shouldClose, bdPopup);
         this.config = config;
      }

      public ConfigurationOverviewViewModel getConfig() {
         return this.config;
      }
   }

   public static class DoNothing extends ConfigurationEditResult {
      public DoNothing() {
         super(false, null);
      }
   }

   public static class DuplicateConfig extends ConfigurationEditResult {
      protected final ConfigurationOverviewViewModel config;

      public DuplicateConfig(ConfigurationOverviewViewModel config, boolean shouldClose, ConfigurationOverviewPopup bdPopup) {
         super(shouldClose, bdPopup);
         this.config = config;
      }

      public ConfigurationOverviewViewModel getConfig() {
         return this.config;
      }
   }

   public static class SaveConfig extends ConfigurationEditResult {
      protected final ConfigurationOverviewViewModel config;

      public SaveConfig(ConfigurationOverviewViewModel config, boolean shouldClose, ConfigurationOverviewPopup bdPopup) {
         super(shouldClose, bdPopup);
         this.config = config;
      }

      public ConfigurationOverviewViewModel getConfig() {
         return this.config;
      }
   }

   public static class TransferConfigToBike extends ConfigurationEditResult {
      protected final ConfigurationOverviewViewModel config;

      public TransferConfigToBike(ConfigurationOverviewViewModel config, boolean shouldClose, ConfigurationOverviewPopup bdPopup) {
         super(shouldClose, bdPopup);
         this.config = config;
      }

      public ConfigurationOverviewViewModel getConfig() {
         return this.config;
      }
   }
}
