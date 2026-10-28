package com.bosch.ebike.diagnostic.bdp.ui.popup.ble.pairing;

import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.table.BdTable;
import com.bosch.ebike.diagnostic.base.ui.control.table.cells.IconCell;
import com.bosch.ebike.diagnostic.base.ui.control.table.cells.IconCellProperties;
import com.bosch.ebike.diagnostic.base.ui.style.BdFormatter;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.scene.control.SelectionMode;
import javafx.scene.control.TableColumn;

public class BluetoothDeviceTable extends BdTable<BluetoothDevice> {
   private BdFormatter formatter;

   public BluetoothDeviceTable() {
      this.setNoBorderAtLastRowProperty(true);
      this.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
      this.setHeadlessMode(true);
      this.getColumns().add(this.createNameColumn());
      this.getColumns().add(this.createSignalStrengthColumn());
   }

   public void setFormatter(BdFormatter formatter) {
      this.formatter = formatter;
   }

   private TableColumn<BluetoothDevice, String> createNameColumn() {
      TableColumn<BluetoothDevice, String> column = new TableColumn<>();
      column.setCellFactory(BdTable.createLabelCellFactory(label -> {
         label.setPreferNoEllipsis(true);
         label.setMaxLines(1);
      }));
      column.setCellValueFactory(
         cellData -> new SimpleStringProperty(cellData.getValue().getName() + " (" + this.formatter.macToString(cellData.getValue().getAddress()) + ")")
      );
      column.setReorderable(false);
      column.setSortable(false);
      column.setMaxWidth(320.0);
      column.setMinWidth(320.0);
      return column;
   }

   private TableColumn<BluetoothDevice, IconCellProperties> createSignalStrengthColumn() {
      TableColumn<BluetoothDevice, IconCellProperties> column = new TableColumn<>();
      column.setCellFactory(col -> new IconCell<>());
      column.setCellValueFactory(cellData -> {
         IconCellProperties iconCellProperties = new IconCellProperties();
         iconCellProperties.iconStyleClasses().set(this.getIconForSignalStrength(cellData.getValue().getSignalStrength()));
         iconCellProperties.iconVisible().set(true);
         return new SimpleObjectProperty<>(iconCellProperties);
      });
      column.setReorderable(false);
      column.setSortable(false);
      column.setMaxWidth(40.0);
      column.setMinWidth(40.0);
      return column;
   }

   private String getIconForSignalStrength(int signalStrength) {
      if (signalStrength < -60) {
         return BdIcon.SIGNAL_VERY_LOW.getStyleClass();
      } else if (signalStrength < -30) {
         return BdIcon.SIGNAL_LOW.getStyleClass();
      } else if (signalStrength < -10) {
         return BdIcon.SIGNAL_HALF.getStyleClass();
      } else {
         return signalStrength < 0 ? BdIcon.SIGNAL_HIGH.getStyleClass() : BdIcon.SIGNAL_FULL.getStyleClass();
      }
   }
}
