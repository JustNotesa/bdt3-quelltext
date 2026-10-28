package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.tablebasic;

import com.bosch.ebike.diagnostic.base.ui.property.BdRadioButtonProperty;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.lcd.ThreeColumnsTests;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.scene.control.ToggleGroup;
import org.jetbrains.annotations.NotNull;

public abstract class ThreeColumnsRadioRadioTable<T extends ThreeColumnsTests> extends ActuatorBasicTable<ThreeColumnsRadioRadioTableRow> {
   private StringProperty thirdColumnTitleText = new SimpleStringProperty();
   protected final BdPopupProvider bdPopupProvider;

   public StringProperty thirdColumnTitleTextProperty() {
      return this.thirdColumnTitleText;
   }

   public ThreeColumnsRadioRadioTable(BdPopupProvider bdPopupProvider) {
      this.bdPopupProvider = bdPopupProvider;
   }

   public ThreeColumnsRadioRadioTableRow createTableRow(@NotNull T test) {
      StringBinding secondColumnLabel = this.getSecondColumnLabel(test);
      StringBinding thirdColumnLabel = this.getThirdColumnLabel(test);
      ThreeColumnsRadioRadioTableRow row = new ThreeColumnsRadioRadioTableRow(EMPTY_STRING_BINDING, secondColumnLabel, thirdColumnLabel, this.bdPopupProvider);
      ToggleGroup toggleGroup = new ToggleGroup();
      row.firstColumnProperties().spacing().set(15.0);
      row.firstColumnProperties().iconStyleClasses().set(test.getIcon() + "," + test.getIconColor());
      row.firstColumnProperties().textStyleClasses().set(test.getTextColor() + ",bd-font-size--16");
      row.firstColumnProperties().text().bind(this.getFirstColumnLabel(test));
      row.firstColumnProperties().iconVisible().set(true);
      row.firstColumnProperties().textVisible().set(true);
      BdRadioButtonProperty radioOk = row.secondColumnProperties().radioButton();
      radioOk.toggleGroupProperty().set(toggleGroup);
      radioOk.disableProperty().bind(this.testIsRunningProperty().not());
      radioOk.visibleProperty().set(true);
      radioOk.labelTextProperty().bind(this.getSecondColumnLabel(test));
      BdRadioButtonProperty radioNok = row.thirdColumnProperties().radioButton();
      radioNok.toggleGroupProperty().set(toggleGroup);
      radioNok.disableProperty().bind(this.testIsRunningProperty().not());
      radioNok.visibleProperty().set(true);
      radioNok.labelTextProperty().bind(thirdColumnLabel);
      row.errorHintTextProperty().bind(this.getHintColumnLabel(test));
      row.errorHintVisibleProperty().bind(radioNok.selectedProperty());
      return row;
   }

   protected abstract StringBinding getFirstColumnLabel(T var1);

   protected abstract StringBinding getSecondColumnLabel(T var1);

   protected abstract StringBinding getThirdColumnLabel(T var1);

   protected abstract StringBinding getHintColumnLabel(T var1);
}
