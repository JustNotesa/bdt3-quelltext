package com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.functionreset.manipulationreset;

import com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.functionreset.base.FunctionResetViewBase;

public class ManipulationResetView extends FunctionResetViewBase<ManipulationResetViewModel> {
   public static final String MANIPULATION_RESET_VIEW = "manipulationResetView";
   public static final String ICO_HEADING = "icoHeading";
   public static final String TXT_HEADING = "txtHeading";
   public static final String PRG_CIRCLE = "prgCircle";
   public static final String RESET_TITLE_SCREEN = "resetTitleScreen";
   public static final String ICO_TITLE_SCREEN = "icoTitleScreen";
   public static final String TXT_TITLE_SCREEN_HEADER = "txtTitleScreenHeader";
   public static final String TXT_TITLE_SUB_SCREEN_HEADER = "txtTitleSubScreenHeader";
   public static final String CHB_CONFIRMATION = "chbConfirmation";
   public static final String ICO_STATUS = "icoStatus";
   public static final String TXT_STATUS = "txtStatus";
   public static final String BTN_CLOSE = "btnClose";
   public static final String BTN_START = "btnStart";
   public static final String BTN_CLOSE_ON_ERROR = "btnCloseOnError";
   public static final String ICO_CANCEL = "icoCancel";

   @Override
   protected void doInitialize() {
      super.doInitialize();
      this.bindTitleScreenText();
      this.bindHeading();
   }

   private void bindTitleScreenText() {
      this.txtTitleScreenHeader.textProperty().bind(this.viewModel.getFunctionResetTexts().txtResetManipulation());
      this.txtTitleSubScreenHeader.textProperty().bind(this.viewModel.getFunctionResetTexts().txtResetManipulationConfirmation());
   }

   private void bindHeading() {
      this.txtHeading.textProperty().bind(this.viewModel.getFunctionResetTexts().txtResetManipulation());
   }
}
