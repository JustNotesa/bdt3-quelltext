package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.key;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ActuatorTableKey")
public interface ActuatorTableKeyTexts extends TextProperties {
   StringBinding keyCenter();

   StringBinding keyLeft();

   StringBinding keyMinus();

   StringBinding keyPlus();

   StringBinding keyPlusMinus();

   StringBinding keyRight();

   StringBinding keyStart();

   StringBinding resultError();

   StringBinding stateError();

   StringBinding stateInitial();

   StringBinding stateOk();

   StringBinding titleColumnOne();

   StringBinding titleColumnThree();

   StringBinding titleColumnTwo();

   StringBinding tooltipCenter();

   StringBinding tooltipLeft();

   StringBinding tooltipMinus();

   StringBinding tooltipPlus();

   StringBinding tooltipPlusMinus();

   StringBinding tooltipRight();

   StringBinding tooltipStart();
}
