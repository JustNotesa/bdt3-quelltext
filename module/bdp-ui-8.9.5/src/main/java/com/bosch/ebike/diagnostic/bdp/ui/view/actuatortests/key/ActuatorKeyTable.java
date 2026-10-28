package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.key;

import com.bosch.ebike.diagnostic.base.ui.control.checkbox.BdCheckboxProperty;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.tablebasic.ThreeColumnsIconTextCheckboxTable;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.tablebasic.ThreeColumnsIconTextCheckboxTableRow;
import com.google.inject.Inject;
import java.util.Objects;
import javafx.beans.binding.StringBinding;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ActuatorKeyTable extends ThreeColumnsIconTextCheckboxTable {
   private static final Logger LOGGER = LoggerFactory.getLogger(ActuatorKeyTable.class);
   private static final String ICON_COLOR = "bd-fill--black";
   private ActuatorTableKeyTexts texts;
   private final BdPopupProvider bdPopupProvider;

   @Inject
   public ActuatorKeyTable(BdPropertiesFactory bdPropertiesFactory, BdPopupProvider bdPopupProvider) {
      this.bdPopupProvider = bdPopupProvider;
      this.texts = bdPropertiesFactory.createTextProperties(ActuatorTableKeyTexts.class);
      this.firstColumnTitleTextProperty().bind(this.texts.titleColumnOne());
      this.secondColumnTitleTextProperty().bind(this.texts.titleColumnTwo());
      this.thirdColumnTitleTextProperty().bind(this.texts.titleColumnThree());
   }

   public ThreeColumnsIconTextCheckboxTableRow createTableRow(ActuatorKeyTable.TESTS test) {
      ThreeColumnsIconTextCheckboxTableRow row = new ThreeColumnsIconTextCheckboxTableRow(
         this.texts.stateInitial(), this.texts.stateOk(), this.texts.stateError(), false, this.bdPopupProvider
      );
      row.firstColumnProperties().spacing().set(15.0);
      row.firstColumnProperties().iconStyleClasses().set("bd-fill--black," + (Objects.nonNull(test) ? test.iconClass + "," : "") + "bd-font-size--26");
      row.firstColumnProperties().textStyleClasses().set("bd-fill--black,bd-font-size--16");
      row.firstColumnProperties().text().bind(this.getTestNameBinding(test));
      row.firstColumnProperties().iconVisible().set(true);
      row.firstColumnProperties().textVisible().set(true);
      row.secondColumnProperties().spacing().set(15.0);
      row.secondColumnProperties().text().bind(row.getTestResultTextProperty());
      row.secondColumnProperties().textStyleClasses().bind(row.getTestResultTextStyleProperty());
      row.secondColumnProperties().iconStyleClasses().bind(row.getTestResultIconStyleProperty());
      row.secondColumnProperties().textVisible().set(true);
      row.secondColumnProperties().iconVisible().set(true);
      BdCheckboxProperty bdCheckBoxProperty = row.thirdColumnProperties().checkBox();
      bdCheckBoxProperty.disableProperty().bind(this.testIsRunningProperty().not());
      bdCheckBoxProperty.visibleProperty().set(true);
      bdCheckBoxProperty.labelTextProperty().bind(this.texts.resultError());
      row.errorHintVisibleProperty().bind(bdCheckBoxProperty.selectedProperty());
      row.errorHintTextProperty().bind(this.getTooltipText(test));
      return row;
   }

   private StringBinding getTestNameBinding(ActuatorKeyTable.TESTS test) {
      if (Objects.isNull(test)) {
         LOGGER.warn("The selected key test is null and could not be handled. Empty text will be shown for the key test name.");
         return EMPTY_STRING_BINDING;
      }

      switch (test) {
         case PLUS:
            return this.texts.keyPlus();
         case MINUS:
            return this.texts.keyMinus();
         case LEFT:
            return this.texts.keyLeft();
         case RIGHT:
            return this.texts.keyRight();
         case CENTER:
            return this.texts.keyCenter();
         case START:
            return this.texts.keyStart();
         case PLUS_MINUS:
            return this.texts.keyPlusMinus();
         default:
            LOGGER.warn("The selected key test is not handled. Empty text will be shown for the key test name.");
            return EMPTY_STRING_BINDING;
      }
   }

   private StringBinding getTooltipText(ActuatorKeyTable.TESTS test) {
      if (Objects.isNull(test)) {
         LOGGER.warn("The selected key test is null and could not be handled. Empty text will be shown for the tooltip");
         return EMPTY_STRING_BINDING;
      }

      switch (test) {
         case PLUS:
            return this.texts.tooltipPlus();
         case MINUS:
            return this.texts.tooltipMinus();
         case LEFT:
            return this.texts.tooltipLeft();
         case RIGHT:
            return this.texts.tooltipRight();
         case CENTER:
            return this.texts.tooltipCenter();
         case START:
            return this.texts.tooltipStart();
         case PLUS_MINUS:
            return this.texts.tooltipPlusMinus();
         default:
            LOGGER.warn("The selected key test is not handled. Empty text will be shown for the tooltip");
            return EMPTY_STRING_BINDING;
      }
   }

   public enum TESTS {
      PLUS_MINUS(BdIcon.PLUS_MINUS.getStyleClass()),
      PLUS(BdIcon.PLUS.getStyleClass()),
      MINUS(BdIcon.LESS_MINIMIZE.getStyleClass()),
      LEFT(BdIcon.BACK_LEFT.getStyleClass()),
      RIGHT(BdIcon.FORWARD_RIGHT.getStyleClass()),
      CENTER(BdIcon.STOP.getStyleClass()),
      START(BdIcon.STANDBY.getStyleClass());

      private final String iconClass;

      TESTS(String iconClass) {
         this.iconClass = iconClass;
      }

      String getIconClass() {
         return this.iconClass;
      }
   }
}
