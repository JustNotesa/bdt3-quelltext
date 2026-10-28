package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tree;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ConfigurationTreeView")
public interface ConfigurationTreeViewTexts extends TextProperties {
   StringBinding newFolder();

   StringBinding cutItem();

   StringBinding copyItem();

   StringBinding pasteItem();

   StringBinding renameItem();

   StringBinding exportItem();

   StringBinding propertiesItem();

   StringBinding deleteItem();

   StringBinding releaseForProductionItem();

   StringBinding retractFromProductionItem();

   StringBinding errorCreatingFolder();
}
