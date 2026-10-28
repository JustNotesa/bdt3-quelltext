package com.bosch.ebike.diagnostic.bdp.ui.view.servicebook.table;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle.Key;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ServiceBookTable")
public interface ServiceBookTableTextProperties extends TextProperties {
   StringBinding date();

   StringBinding today();

   StringBinding mileage();

   StringBinding type();

   StringBinding invalid();

   StringBinding unknown();

   StringBinding dealer();

   StringBinding action();

   StringBinding pdf();

   StringBinding pdfViewNotAvailable();

   StringBinding serviceInspection();

   StringBinding actuatorTest();

   StringBinding softwareUpdate();

   StringBinding customerReport();

   StringBinding bikeIdChange();

   @Key(tag = "shared", prefix = "SharedProperties")
   StringBinding noContentPlaceholder();
}
