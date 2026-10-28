package com.bosch.ebike.diagnostic.bdp.ui.popup.assistmode.bes3;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonBase.ButtonType;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutProperty;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutBase.CalloutType;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts;
import com.bosch.ebike.diagnostic.bdp.ui.popup.assistmode.AssistModeTransferSummaryTexts;
import com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.functionreset.base.FunctionResetTexts;
import javafx.beans.binding.StringBinding;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Bes3AssistModeTransferSummaryViewModel implements BdViewModel {
   private Runnable transferAction = () -> {};
   private Runnable cancelAction = () -> {};
   private final BdButtonProperty btnCancelProperty = new BdButtonProperty();
   private final BdButtonProperty btnStartTransferProperty = new BdButtonProperty();
   private final BdCalloutProperty calInfoProperty = new BdCalloutProperty();
   private final ObservableList<Bes3AssistModeTransfer> assistModeList = FXCollections.observableArrayList();
   @InjectTexts
   private AssistModeTransferSummaryTexts.TableTexts tableTexts;
   @InjectTexts
   private AssistModeTransferSummaryTexts.TransferTexts transferViewTexts;
   @InjectTexts
   private AssistModeTransferSummaryTexts.SharedTexts sharedTexts;
   @InjectTexts
   private FunctionResetTexts functionResetTexts;

   @Override
   public void init() {
      this.btnCancelProperty.setOnAction(discard -> this.cancelAction.run());
      this.btnCancelProperty.labelTextProperty().bind(this.sharedTexts.cancel());
      this.btnCancelProperty.typeProperty().set(ButtonType.SECONDARY);
      this.btnStartTransferProperty.setOnAction(discard -> this.transferAction.run());
      this.btnStartTransferProperty.labelTextProperty().bind(this.transferViewTexts.transferToBike());
      this.btnStartTransferProperty.typeProperty().set(ButtonType.PRIMARY);
      this.calInfoProperty.typeProperty().set(CalloutType.INFO);
   }

   public StringBinding titleTextBinding() {
      return this.transferViewTexts.transferToBike();
   }

   public BdButtonProperty getBtnCancelProperty() {
      return this.btnCancelProperty;
   }

   public StringBinding infoText() {
      return this.functionResetTexts.txtRestartEbike();
   }

   public BdButtonProperty getBtnStartTransferProperty() {
      return this.btnStartTransferProperty;
   }

   public BdCalloutProperty getCalInfoProperty() {
      return this.calInfoProperty;
   }

   public void setTransferAction(Runnable transferAction) {
      this.transferAction = transferAction;
   }

   public void setCancelAction(Runnable cancelAction) {
      this.cancelAction = cancelAction;
   }

   public ObservableList<Bes3AssistModeTransfer> getAssistModeList() {
      return this.assistModeList;
   }

   public StringBinding firstColumTitle() {
      return this.tableTexts.action();
   }

   public StringBinding secondColumnTitle() {
      return this.tableTexts.displayName();
   }

   public StringBinding thirdColumnTitle() {
      return this.tableTexts.description();
   }

   public StringBinding actionInstallText() {
      return this.tableTexts.install();
   }

   public StringBinding actionDeinstallText() {
      return this.tableTexts.deinstall();
   }
}
