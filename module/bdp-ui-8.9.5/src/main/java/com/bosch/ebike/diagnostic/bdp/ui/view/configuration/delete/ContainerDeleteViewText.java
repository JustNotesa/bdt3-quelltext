package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.delete;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ContainerDeleteView")
public interface ContainerDeleteViewText extends TextProperties {
   StringBinding deleteContainer();

   StringBinding deleteFolder();

   StringBinding deleteBrand();

   StringBinding confirmContainer();

   StringBinding confirmFolder();

   StringBinding confirmBrand();

   StringBinding exportContainer();

   StringBinding exportFolder();

   StringBinding warning();

   StringBinding delete();

   StringBinding cancel();
}
