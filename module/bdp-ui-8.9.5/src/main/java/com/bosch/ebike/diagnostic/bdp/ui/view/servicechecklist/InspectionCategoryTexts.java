package com.bosch.ebike.diagnostic.bdp.ui.view.servicechecklist;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "InspectionCategory")
public interface InspectionCategoryTexts extends TextProperties {
   StringBinding driveUnit();

   StringBinding battery();

   StringBinding battery1();

   StringBinding battery2();

   StringBinding display();

   StringBinding abs();

   StringBinding bcm();

   StringBinding misc();

   StringBinding remote();
}
