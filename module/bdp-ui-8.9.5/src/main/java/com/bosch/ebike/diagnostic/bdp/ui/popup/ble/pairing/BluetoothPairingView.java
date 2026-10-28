package com.bosch.ebike.diagnostic.bdp.ui.popup.ble.pairing;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.labeltext.BdLabelText;
import com.bosch.ebike.diagnostic.base.ui.control.labeltext.BdLabelTextButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.control.labeltext.BdLabelTextProperty;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandleHelper;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.progressspinner.ProgressSpinnerSingleIcon;
import java.util.List;
import javafx.beans.binding.Bindings;
import javafx.beans.property.ObjectProperty;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.SelectionMode;
import javafx.scene.control.Separator;
import javafx.scene.control.TableRow;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class BluetoothPairingView extends BdView<BluetoothPairingViewModel> {
   @FXML
   private BdButton btnClose;
   @FXML
   private BdButton btnCancel;
   @FXML
   private BdButton btnSave;
   @FXML
   private BdButton btnBluetoothGuide;
   @FXML
   private BdLabel txtTitle;
   @FXML
   private BdLabel txtBookmark;
   @FXML
   private BdLabelText txtDevice1;
   @FXML
   private BdLabelText txtDevice2;
   @FXML
   private BdLabelText txtDevice3;
   @FXML
   private BdLabelText txtDevice4;
   @FXML
   private BdLabelText txtDevice5;
   @FXML
   private BdLabelText txtDevice6;
   @FXML
   private BdLabelText txtDevice7;
   @FXML
   private Separator dynamicScanBoxSeparator;
   @FXML
   private VBox dynamicScanBox;
   @FXML
   private BdLabel txtScan;
   @FXML
   private ProgressSpinnerSingleIcon progressSpinnerSingleIcon;
   @FXML
   private BdLabelText txtFilter;
   @FXML
   private BluetoothDeviceTable tblOnlineDevices;
   @FXML
   private BdButton btnAddDevices;

   @Override
   protected void doInitialize() {
      this.initCommonArea();
      this.initBookmarkArea();
      this.initScanArea();
   }

   private void initCommonArea() {
      this.txtTitle.textProperty().bind(this.getViewModel().titleTextProperty());
      this.getViewModel().btnCloseProperty().assign(this.btnClose);
      this.getViewModel().btnSaveProperty().assign(this.btnSave);
      this.getViewModel().btnCancelProperty().assign(this.btnCancel);
      this.getViewModel().btnBluetoothGuideProperty().assign(this.btnBluetoothGuide);
   }

   private void initBookmarkArea() {
      this.txtBookmark.textProperty().bind(this.getViewModel().bookmarkTextProperty());
      this.initDeviceTextField(this.txtDevice1, this.getViewModel().getDeviceProperty(1));
      this.initDeviceTextField(this.txtDevice2, this.getViewModel().getDeviceProperty(2));
      this.initDeviceTextField(this.txtDevice3, this.getViewModel().getDeviceProperty(3));
      this.initDeviceTextField(this.txtDevice4, this.getViewModel().getDeviceProperty(4));
      this.initDeviceTextField(this.txtDevice5, this.getViewModel().getDeviceProperty(5));
      this.initDeviceTextField(this.txtDevice6, this.getViewModel().getDeviceProperty(6));
      this.initDeviceTextField(this.txtDevice7, this.getViewModel().getDeviceProperty(7));
   }

   private void initScanArea() {
      this.dynamicScanBoxSeparator.visibleProperty().bind(this.getViewModel().dynamicPairingEnabledProperty());
      this.dynamicScanBoxSeparator.managedProperty().bind(this.getViewModel().dynamicPairingEnabledProperty());
      this.dynamicScanBox.visibleProperty().bind(this.getViewModel().dynamicPairingEnabledProperty());
      this.dynamicScanBox.managedProperty().bind(this.getViewModel().dynamicPairingEnabledProperty());
      this.txtScan.textProperty().bind(this.getViewModel().scanDevicesTextProperty());
      this.getViewModel().txtFilterProperty().assign(this.txtFilter);
      this.getViewModel().btnAddDevicesProperty().assign(this.btnAddDevices);
      this.getViewModel().tblOnlineDevicesProperty().assign(this.tblOnlineDevices);
      this.tblOnlineDevices.setItems(this.getViewModel().filteredOnlineDevices());
      this.tblOnlineDevices.setFormatter(this.viewModel.getFormatter());
      this.tblOnlineDevices.setPlaceholder(this.createNoDevicePlaceholder());
      this.tblOnlineDevices.getSelectionModel().setSelectionMode(SelectionMode.SINGLE);
      this.tblOnlineDevices.setRowFactory(tv -> {
         TableRow<BluetoothDevice> row = new TableRow<>();
         row.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2 && !row.isEmpty()) {
               this.viewModel.addSelectionToBookmark();
            }
         });
         return row;
      });
      this.viewModel.setSelectedOnlineItemsList(this.tblOnlineDevices.getSelectionModel().getSelectedItems());
      this.viewModel.scanningSpinnerIconProperty().assign(this.progressSpinnerSingleIcon);
   }

   private Node createNoDevicePlaceholder() {
      HBox box = new HBox(new BdLabel(this.viewModel.noDevicesTextProperty()));
      box.setAlignment(Pos.CENTER);
      return box;
   }

   private void initDeviceTextField(BdLabelText labelText, BdLabelTextProperty labelTextProperty) {
      ObjectProperty<List<BdLabelTextButtonProperty>> deleteButtonProperties = ListenerHandleHelper.filterItems(
         labelTextProperty.buttonProperties(), property -> property.showProperty().and(property.iconProperty().isEqualTo(BdIcon.DELETE))
      );
      labelText.getTextField().editableProperty().bind(Bindings.createBooleanBinding(() -> deleteButtonProperties.get().isEmpty(), deleteButtonProperties));
      labelTextProperty.assign(labelText);
   }
}
