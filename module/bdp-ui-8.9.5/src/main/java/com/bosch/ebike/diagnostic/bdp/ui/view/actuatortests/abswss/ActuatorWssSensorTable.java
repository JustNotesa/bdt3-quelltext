package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.abswss;

import com.bosch.ebike.diagnostic.base.ui.control.checkbox.BdCheckboxProperty;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.tablebasic.ThreeColumnsIconTextCheckboxTableBase;
import com.google.inject.Inject;
import java.util.Objects;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ActuatorWssSensorTable extends ThreeColumnsIconTextCheckboxTableBase<ActuatorWssSensorTableRow> {
   private static final Logger LOGGER = LoggerFactory.getLogger(ActuatorWssSensorTable.class);
   private static final StringBinding EMPTY_STRING_BINDING = Bindings.createStringBinding(() -> "");
   private static final String ICON_COLOR = "bd-fill--black";
   private ActuatorTableWssSensorTexts texts;
   private final BdPopupProvider bdPopupProvider;

   @Inject
   public ActuatorWssSensorTable(BdPropertiesFactory bdPropertiesFactory, BdPopupProvider bdPopupProvider) {
      this.bdPopupProvider = bdPopupProvider;
      this.texts = bdPropertiesFactory.createTextProperties(ActuatorTableWssSensorTexts.class);
      this.firstColumnTitleTextProperty().bind(this.texts.titleColumnOne());
      this.secondColumnTitleTextProperty().bind(this.texts.titleColumnTwo());
      this.thirdColumnTitleTextProperty().bind(this.texts.titleColumnThree());
   }

   public ActuatorWssSensorTableRow createTableRow(ActuatorWssSensorTable.TESTS test) {
      ActuatorWssSensorTableRow row = new ActuatorWssSensorTableRow(
         this.texts.stateInitial(),
         this.texts.statePending(),
         this.texts.stateOk(),
         this.texts.stateIncomplete(),
         test == ActuatorWssSensorTable.TESTS.FRONT_WHEEL ? this.texts.tooltipFrontWheelSignalIncomplete() : this.texts.tooltipRearWheelSignalIncomplete(),
         this.texts.stateError(),
         test == ActuatorWssSensorTable.TESTS.FRONT_WHEEL ? this.texts.tooltipFrontWheel() : this.texts.tooltipRearWheel(),
         this.texts.tooltipNoLongerInTestingMode(),
         this.bdPopupProvider
      );
      row.firstColumnProperties().spacing().set(15.0);
      row.firstColumnProperties().textStyleClasses().set("bd-fill--black,bd-font-size--16");
      row.firstColumnProperties().text().bind(this.getTestTextBinding(test));
      row.firstColumnProperties().textVisible().set(true);
      row.firstColumnProperties().iconVisible().set(false);
      row.secondColumnProperties().text().bind(row.getTestResultTextProperty());
      row.secondColumnProperties().spacing().set(15.0);
      row.secondColumnProperties().textStyleClasses().bind(row.getTestResultTextStyleProperty());
      row.secondColumnProperties().iconStyleClasses().bind(row.getTestResultIconStyleProperty());
      row.secondColumnProperties().textVisible().set(true);
      row.secondColumnProperties().iconVisible().set(true);
      BdCheckboxProperty bdCheckBoxProperty = row.thirdColumnProperties().checkBox();
      bdCheckBoxProperty.visibleProperty().set(true);
      bdCheckBoxProperty.labelTextProperty().bind(this.texts.resultError());
      bdCheckBoxProperty.disableProperty().bind(this.testIsRunningProperty().not());
      row.errorHintVisibleProperty().bind(row.errorHintTextProperty().isNotEmpty());
      return row;
   }

   private StringBinding getTestTextBinding(ActuatorWssSensorTable.TESTS test) {
      if (Objects.isNull(test)) {
         LOGGER.warn("Test was set to null. Empty text will be shown for the test text.");
         return EMPTY_STRING_BINDING;
      }

      switch (test) {
         case FRONT_WHEEL:
            return this.texts.frontWheel();
         case REAR_WHEEL:
            return this.texts.rearWheel();
         default:
            LOGGER.warn("Test is unknown. Empty text will be shown for the test text.");
            return EMPTY_STRING_BINDING;
      }
   }

   public enum TESTS {
      FRONT_WHEEL,
      REAR_WHEEL;
   }
}
