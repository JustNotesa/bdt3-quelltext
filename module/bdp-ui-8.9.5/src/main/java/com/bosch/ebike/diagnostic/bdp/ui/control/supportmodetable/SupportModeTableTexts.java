package com.bosch.ebike.diagnostic.bdp.ui.control.supportmodetable;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle.Key;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "SupportModeTable")
public interface SupportModeTableTexts extends TextProperties {
   StringBinding header();

   StringBinding setting();

   StringBinding description();

   StringBinding displayName();

   StringBinding completeDescription();

   @Key(tag = "shared", prefix = "SharedProperties")
   StringBinding noContentPlaceholder();

   StringBinding applicationNumber();

   StringBinding inactiveModes();

   StringBinding active();

   StringBinding action();

   StringBinding inactive();

   StringBinding install();

   StringBinding deinstall();
}
