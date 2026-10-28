package com.bosch.ebike.diagnostic.bdp.ui.view.containerimport.choose;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ContainerSourceChooseView")
public interface ContainerSourceChooseViewTexts extends TextProperties {
   StringBinding containerSourceButtonGroupLocal();

   StringBinding containerSourceButtonGroupRemote();

   StringBinding containerSourceButtonGroupRemoteTooltip();

   StringBinding brandNameDropdownTitle();

   StringBinding errorLoadingBrandsFromCloudTooltip();

   StringBinding errorLoadingReleaseSetsFromCloudTooltip();

   StringBinding brandNameDropdownDefaultText();

   StringBinding releaseSetDropdownTitle();

   StringBinding releaseSetDropdownDefaultText();

   StringBinding downloadButton();

   StringBinding productionContainer();
}
