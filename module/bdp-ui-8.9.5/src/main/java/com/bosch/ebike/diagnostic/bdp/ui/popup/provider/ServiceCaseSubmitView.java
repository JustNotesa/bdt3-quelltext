package com.bosch.ebike.diagnostic.bdp.ui.popup.provider;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.link.BdLink;
import com.bosch.ebike.diagnostic.base.ui.control.textflow.BdTextFlow;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupViewBase;
import javafx.geometry.Pos;
import org.jetbrains.annotations.NotNull;

public class ServiceCaseSubmitView extends BdSimplePopupViewBase<ServiceCaseSubmitViewModel> {
   public static final String SUBMITTING_ATTACHMENT_VIEW = "submittingAttachmentView";
   public static final String SUBMIT_ATTACHMENT_SUCCESS_VIEW = "submitAttachmentSuccessfulView";
   public static final String SUBMIT_ATTACHMENT_FAILURE_VIEW = "submitAttachmentCreationFailedView";
   public static final String BD_FONT_WEIGHT_LIGHT = "bd-font-weight--light";
   public static final String BD_FONT_WEIGHT_BOLD = "bd-font-weight--bold";
   public static final String BD_FONT_SIZE_18 = "bd-font-size--18";

   @Override
   protected void extend() {
      this.setContent();
   }

   void setSubmittingContent() {
      this.setId("submittingAttachmentView");
   }

   void setSubmitSuccessContent() {
      this.setId("submitAttachmentSuccessfulView");
   }

   void setSubmitFailureContent() {
      this.setId("submitAttachmentCreationFailedView");
   }

   void setLinkAction(@NotNull Runnable linkAction) {
      BdLink link = new BdLink();
      link.textProperty().bind(this.viewModel.dealerPortal());
      link.alignmentProperty().set(Pos.CENTER_LEFT);
      link.setOnAction(event -> linkAction.run());
      ((BdTextFlow)this.contentRegionProperty().get()).getChildren().add(link);
   }

   private void setContent() {
      BdText text1 = new BdText();
      text1.getStyleClass().addAll("bd-font-weight--light", "bd-font-size--18");
      text1.textProperty().bind(this.viewModel.leadingTextProperty());
      BdText text2 = new BdText();
      text2.textProperty().bind(this.viewModel.fileNameProperty());
      text2.getStyleClass().addAll("bd-font-weight--bold", "bd-font-size--18");
      BdText text3 = new BdText();
      text3.textProperty().bind(this.viewModel.trailingTextProperty());
      text3.getStyleClass().addAll("bd-font-weight--light", "bd-font-size--18");
      BdTextFlow textFlow = new BdTextFlow(text1, text2, text3);
      this.contentRegionProperty().set(textFlow);
   }
}
