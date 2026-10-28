package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.delete;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import javafx.fxml.FXML;
import javafx.scene.layout.HBox;

public class ContainerDeleteView extends BdView<ContainerDeleteViewModel> {
   public static final String CONTAINER_DELETE_VIEW = "containerDeleteView";
   public static final String TXT_TITLE = "txtTitle";
   public static final String TXT_CONFIRM = "txtConfirm";
   public static final String TXT_WARNING = "txtWarning";
   public static final String TXT_ITEM = "txtItem";
   public static final String BTN_EXPORT = "btnExport";
   public static final String BTN_DELETE = "btnDelete";
   public static final String BTN_CANCEL = "btnCancel";
   public static final String BTN_CLOSE = "btnClose";
   @FXML
   private BdText txtTitle;
   @FXML
   private BdText txtConfirm;
   @FXML
   private BdText txtWarning;
   @FXML
   private BdText txtItem;
   @FXML
   private BdButton btnExport;
   @FXML
   private BdButton btnDelete;
   @FXML
   private BdButton btnCancel;
   @FXML
   private BdButton btnClose;
   @FXML
   private HBox panWarning;

   @Override
   protected void doInitialize() {
      this.txtTitle.textProperty().bind(this.viewModel.titleTextProperty());
      this.txtConfirm.textProperty().bind(this.viewModel.confirmTextProperty());
      this.txtItem.textProperty().bind(this.viewModel.itemTextProperty());
      this.txtWarning.textProperty().bind(this.viewModel.warningTextProperty());
      this.panWarning.visibleProperty().bind(this.viewModel.brandItemBooleanProperty().not());
      this.panWarning.managedProperty().bind(this.panWarning.visibleProperty());
      this.viewModel.exportButtonProperty().assign(this.btnExport);
      this.viewModel.deleteButtonProperty().assign(this.btnDelete);
      this.viewModel.cancelButtonProperty().assign(this.btnCancel);
      this.viewModel.closeButtonProperty().assign(this.btnClose);
      this.btnExport.setOnAction(event -> this.getViewModel().exportActionProperty().get().run());
   }
}
