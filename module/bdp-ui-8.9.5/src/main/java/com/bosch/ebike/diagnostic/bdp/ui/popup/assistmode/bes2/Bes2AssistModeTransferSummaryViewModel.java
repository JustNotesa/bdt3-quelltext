package com.bosch.ebike.diagnostic.bdp.ui.popup.assistmode.bes2;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonBase.ButtonType;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutProperty;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutBase.CalloutType;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts;
import com.bosch.ebike.diagnostic.bdp.ui.popup.assistmode.AssistModeTransferSummaryTexts;
import com.bosch.ebike.diagnostic.bdp.ui.view.assistmodes.bes2.Bes2ApplicationsTableTexts;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0006\u0010'\u001a\u00020(J\u0006\u0010)\u001a\u00020(J\u0006\u0010*\u001a\u00020(J\u0006\u0010+\u001a\u00020(J\b\u0010,\u001a\u00020\u0017H\u0016J\u0006\u0010-\u001a\u00020(J\u0006\u0010.\u001a\u00020(J\u0006\u0010/\u001a\u00020(R5\u0010\u0003\u001a&\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005 \u0006*\u0012\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u00040\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0012\u0010\t\u001a\u00020\n8\u0002@\u0002X\u0083.\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u000b\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0011\u001a\u00020\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R \u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0012\u0010\u001c\u001a\u00020\u001d8\u0002@\u0002X\u0083.\u00a2\u0006\u0002\n\u0000R\u0012\u0010\u001e\u001a\u00020\u001f8\u0002@\u0002X\u0083.\u00a2\u0006\u0002\n\u0000R \u0010 \u001a\b\u0012\u0004\u0012\u00020\u00170\u0016X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0019\"\u0004\b\"\u0010\u001bR\u0012\u0010#\u001a\u00020$8\u0002@\u0002X\u0083.\u00a2\u0006\u0002\n\u0000R\u0012\u0010%\u001a\u00020&8\u0002@\u0002X\u0083.\u00a2\u0006\u0002\n\u0000\u00a8\u00060",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/popup/assistmode/bes2/Bes2AssistModeTransferSummaryViewModel;",
         "Lcom/bosch/ebike/diagnostic/base/ui/control/bdview/BdViewModel;",
         "()V",
         "assistModeTransferList",
         "Ljavafx/collections/ObservableList;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/popup/assistmode/bes2/Bes2AssistModeTransfer;",
         "kotlin.jvm.PlatformType",
         "getAssistModeTransferList",
         "()Ljavafx/collections/ObservableList;",
         "bes2TableTexts",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/assistmodes/bes2/Bes2ApplicationsTableTexts;",
         "btnCancelProperty",
         "Lcom/bosch/ebike/diagnostic/base/ui/control/button/BdButtonProperty;",
         "getBtnCancelProperty",
         "()Lcom/bosch/ebike/diagnostic/base/ui/control/button/BdButtonProperty;",
         "btnStartTransferProperty",
         "getBtnStartTransferProperty",
         "calInfoProperty",
         "Lcom/bosch/ebike/diagnostic/base/ui/control/callout/BdCalloutProperty;",
         "getCalInfoProperty",
         "()Lcom/bosch/ebike/diagnostic/base/ui/control/callout/BdCalloutProperty;",
         "cancelAction",
         "Lkotlin/Function0;",
         "",
         "getCancelAction",
         "()Lkotlin/jvm/functions/Function0;",
         "setCancelAction",
         "(Lkotlin/jvm/functions/Function0;)V",
         "infoTexts",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/popup/assistmode/AssistModeTransferSummaryTexts$TableTexts;",
         "sharedTexts",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/popup/assistmode/AssistModeTransferSummaryTexts$SharedTexts;",
         "transferAction",
         "getTransferAction",
         "setTransferAction",
         "transferTexts",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/popup/assistmode/AssistModeTransferSummaryTexts$AssistModeTransferTexts;",
         "transferViewTexts",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/popup/assistmode/AssistModeTransferSummaryTexts$TransferTexts;",
         "actionDeinstallText",
         "Ljavafx/beans/binding/StringBinding;",
         "actionInstallText",
         "firstColumTitle",
         "infoText",
         "init",
         "secondColumnTitle",
         "thirdColumnTitle",
         "titleTextBinding",
         "bdp-ui"
   }
)
public final class Bes2AssistModeTransferSummaryViewModel implements BdViewModel {
   @NotNull
   private Function0<Unit> transferAction = Bes2AssistModeTransferSummaryViewModel.transferAction$1.INSTANCE;
   @NotNull
   private Function0<Unit> cancelAction = Bes2AssistModeTransferSummaryViewModel.cancelAction$1.INSTANCE;
   @NotNull
   private final BdButtonProperty btnCancelProperty = new BdButtonProperty();
   @NotNull
   private final BdButtonProperty btnStartTransferProperty = new BdButtonProperty();
   @NotNull
   private final BdCalloutProperty calInfoProperty = new BdCalloutProperty();
   private final ObservableList<Bes2AssistModeTransfer> assistModeTransferList = FXCollections.observableArrayList();
   @InjectTexts
   private Bes2ApplicationsTableTexts bes2TableTexts;
   @InjectTexts
   private AssistModeTransferSummaryTexts.TableTexts infoTexts;
   @InjectTexts
   private AssistModeTransferSummaryTexts.TransferTexts transferViewTexts;
   @InjectTexts
   private AssistModeTransferSummaryTexts.SharedTexts sharedTexts;
   @InjectTexts
   private AssistModeTransferSummaryTexts.AssistModeTransferTexts transferTexts;

   @NotNull
   public final Function0<Unit> getTransferAction() {
      return this.transferAction;
   }

   public final void setTransferAction(@NotNull Function0<Unit> $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.transferAction = $set$$$;
   }

   @NotNull
   public final Function0<Unit> getCancelAction() {
      return this.cancelAction;
   }

   public final void setCancelAction(@NotNull Function0<Unit> $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.cancelAction = $set$$$;
   }

   @NotNull
   public final BdButtonProperty getBtnCancelProperty() {
      return this.btnCancelProperty;
   }

   @NotNull
   public final BdButtonProperty getBtnStartTransferProperty() {
      return this.btnStartTransferProperty;
   }

   @NotNull
   public final BdCalloutProperty getCalInfoProperty() {
      return this.calInfoProperty;
   }

   public final ObservableList<Bes2AssistModeTransfer> getAssistModeTransferList() {
      return this.assistModeTransferList;
   }

   @Override
   public void init() {
      this.btnCancelProperty.setOnAction(event -> init$lambda$0(this, event));
      StringProperty buttonLabelText = this.btnCancelProperty.labelTextProperty();
      AssistModeTransferSummaryTexts.SharedTexts sharedTextsValue = this.sharedTexts;
      if (this.sharedTexts == null) {
         Intrinsics.throwUninitializedPropertyAccessException("sharedTexts");
         sharedTextsValue = null;
      }

      buttonLabelText.bind(sharedTextsValue.cancel());
      this.btnCancelProperty.typeProperty().set(ButtonType.SECONDARY);
      this.btnStartTransferProperty.setOnAction(event -> init$lambda$1(this, event));
      buttonLabelText = this.btnStartTransferProperty.labelTextProperty();
      AssistModeTransferSummaryTexts.TransferTexts transferViewTextsValue = this.transferViewTexts;
      if (this.transferViewTexts == null) {
         Intrinsics.throwUninitializedPropertyAccessException("transferViewTexts");
         transferViewTextsValue = null;
      }

      buttonLabelText.bind(transferViewTextsValue.transferToBike());
      this.btnStartTransferProperty.typeProperty().set(ButtonType.PRIMARY);
      this.calInfoProperty.typeProperty().set(CalloutType.INFO);
   }

   @NotNull
   public final StringBinding titleTextBinding() {
      AssistModeTransferSummaryTexts.TransferTexts transferViewTextsValue = this.transferViewTexts;
      if (this.transferViewTexts == null) {
         Intrinsics.throwUninitializedPropertyAccessException("transferViewTexts");
         transferViewTextsValue = null;
      }

      StringBinding textBinding = transferViewTextsValue.transferToBike();
      Intrinsics.checkNotNullExpressionValue(textBinding, "transferViewTexts.transferToBike()");
      return textBinding;
   }

   @NotNull
   public final StringBinding infoText() {
      AssistModeTransferSummaryTexts.AssistModeTransferTexts transferTextsValue = this.transferTexts;
      if (this.transferTexts == null) {
         Intrinsics.throwUninitializedPropertyAccessException("transferTexts");
         transferTextsValue = null;
      }

      StringBinding textBinding = transferTextsValue.hintBikeShutdown();
      Intrinsics.checkNotNullExpressionValue(textBinding, "transferTexts.hintBikeShutdown()");
      return textBinding;
   }

   @NotNull
   public final StringBinding firstColumTitle() {
      Bes2ApplicationsTableTexts bes2TableTextsValue = this.bes2TableTexts;
      if (this.bes2TableTexts == null) {
         Intrinsics.throwUninitializedPropertyAccessException("bes2TableTexts");
         bes2TableTextsValue = null;
      }

      StringBinding textBinding = bes2TableTextsValue.headingId();
      Intrinsics.checkNotNullExpressionValue(textBinding, "bes2TableTexts.headingId()");
      return textBinding;
   }

   @NotNull
   public final StringBinding secondColumnTitle() {
      Bes2ApplicationsTableTexts bes2TableTextsValue = this.bes2TableTexts;
      if (this.bes2TableTexts == null) {
         Intrinsics.throwUninitializedPropertyAccessException("bes2TableTexts");
         bes2TableTextsValue = null;
      }

      StringBinding textBinding = bes2TableTextsValue.headingName();
      Intrinsics.checkNotNullExpressionValue(textBinding, "bes2TableTexts.headingName()");
      return textBinding;
   }

   @NotNull
   public final StringBinding thirdColumnTitle() {
      Bes2ApplicationsTableTexts bes2TableTextsValue = this.bes2TableTexts;
      if (this.bes2TableTexts == null) {
         Intrinsics.throwUninitializedPropertyAccessException("bes2TableTexts");
         bes2TableTextsValue = null;
      }

      StringBinding textBinding = bes2TableTextsValue.headingDescription();
      Intrinsics.checkNotNullExpressionValue(textBinding, "bes2TableTexts.headingDescription()");
      return textBinding;
   }

   @NotNull
   public final StringBinding actionInstallText() {
      AssistModeTransferSummaryTexts.TableTexts infoTextsValue = this.infoTexts;
      if (this.infoTexts == null) {
         Intrinsics.throwUninitializedPropertyAccessException("infoTexts");
         infoTextsValue = null;
      }

      StringBinding textBinding = infoTextsValue.install();
      Intrinsics.checkNotNullExpressionValue(textBinding, "infoTexts.install()");
      return textBinding;
   }

   @NotNull
   public final StringBinding actionDeinstallText() {
      AssistModeTransferSummaryTexts.TableTexts infoTextsValue = this.infoTexts;
      if (this.infoTexts == null) {
         Intrinsics.throwUninitializedPropertyAccessException("infoTexts");
         infoTextsValue = null;
      }

      StringBinding textBinding = infoTextsValue.deinstall();
      Intrinsics.checkNotNullExpressionValue(textBinding, "infoTexts.deinstall()");
      return textBinding;
   }

   private static final void init$lambda$0(Bes2AssistModeTransferSummaryViewModel this$0, ActionEvent it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      this$0.cancelAction.invoke();
   }

   private static final void init$lambda$1(Bes2AssistModeTransferSummaryViewModel this$0, ActionEvent it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      this$0.transferAction.invoke();
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\b\u0002",
      d2 = {"<anonymous>", "", "invoke"}
   )
   static final class cancelAction$1 extends Lambda<Unit> implements Function0<Unit> {
      public static final Bes2AssistModeTransferSummaryViewModel.cancelAction$1 INSTANCE = new Bes2AssistModeTransferSummaryViewModel.cancelAction$1();

      cancelAction$1() {
         super(0);
      }

      // Kotlin: void invoke() + Bruecke Object invoke(); in Java zusammengefasst
      public final Unit invoke() {
         return Unit.INSTANCE;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\b\u0002",
      d2 = {"<anonymous>", "", "invoke"}
   )
   static final class transferAction$1 extends Lambda<Unit> implements Function0<Unit> {
      public static final Bes2AssistModeTransferSummaryViewModel.transferAction$1 INSTANCE = new Bes2AssistModeTransferSummaryViewModel.transferAction$1();

      transferAction$1() {
         super(0);
      }

      // Kotlin: void invoke() + Bruecke Object invoke(); in Java zusammengefasst
      public final Unit invoke() {
         return Unit.INSTANCE;
      }
   }
}
