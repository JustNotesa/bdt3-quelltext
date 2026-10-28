package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tree;

import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiThreadDispatcher;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationTreeItem;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser.BulkOperationUiInteraction;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser.ConfigurationClipboard;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.concurrent.TaskFactory;
import com.google.inject.Inject;
import com.google.inject.Provider;
import java.util.Deque;
import javafx.scene.control.TreeItem;
import kotlin.Pair;

public class ConfigurationTreeViewInjections {
   @Inject
   protected Bus bus;
   @Inject
   protected TaskFactory taskFactory;
   @Inject
   protected UIExecutor uiExecutor;
   @Inject
   protected ConfigurationClipboard clipboard;
   @Inject
   protected ConfigurationTreeManager configurationTreeManager;
   @Inject
   protected BdPopupProvider popupProvider;
   @Inject
   protected BdPropertiesFactory propertiesFactory;
   @Inject
   protected BulkOperationUiInteraction bulkOperationUiInteraction;
   @Inject
   protected Provider<UiThreadDispatcher<Pair<TreeItem<ConfigurationTreeItem>, Deque<String>>>> uiThreadDispatcherProvider;

   public Bus getBus() {
      return this.bus;
   }

   public TaskFactory getTaskFactory() {
      return this.taskFactory;
   }

   public UIExecutor getUiExecutor() {
      return this.uiExecutor;
   }

   public ConfigurationClipboard getClipboard() {
      return this.clipboard;
   }

   public ConfigurationTreeManager getConfigurationTreeManager() {
      return this.configurationTreeManager;
   }

   public BdPopupProvider getPopupProvider() {
      return this.popupProvider;
   }

   public BdPropertiesFactory getPropertiesFactory() {
      return this.propertiesFactory;
   }

   public BulkOperationUiInteraction getBulkOperationUiInteraction() {
      return this.bulkOperationUiInteraction;
   }

   public Provider<UiThreadDispatcher<Pair<TreeItem<ConfigurationTreeItem>, Deque<String>>>> getUiThreadDispatcherProvider() {
      return this.uiThreadDispatcherProvider;
   }
}
