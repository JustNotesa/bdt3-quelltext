package com.bosch.ebike.diagnostic.bdp.ui.view.download;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutProperty;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutBase.CalloutType;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.progressbar.BdProgressBarProperty;
import com.bosch.ebike.diagnostic.base.ui.control.progressbar.BdProgressBarBase.State;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.StringProperty;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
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
   d1 = "\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002 !B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u001a\u001a\u00020\tH\u0016J\u000e\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u001dJ\u0006\u0010\u001e\u001a\u00020\u001fR\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0012\u0010\u0012\u001a\u00020\u00138\u0002@\u0002X\u0083.\u00a2\u0006\u0002\n\u0000R\u0012\u0010\u0014\u001a\u00020\u00158\u0002@\u0002X\u0083.\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0016\u001a\u00020\u0017\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019\u00a8\u0006\"",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/download/FileDownloadViewModel;",
         "Lcom/bosch/ebike/diagnostic/base/ui/control/bdview/BdViewModel;",
         "()V",
         "btnToolbarCloseProperty",
         "Lcom/bosch/ebike/diagnostic/base/ui/control/button/BdButtonProperty;",
         "getBtnToolbarCloseProperty",
         "()Lcom/bosch/ebike/diagnostic/base/ui/control/button/BdButtonProperty;",
         "closePopupCallback",
         "Lkotlin/Function0;",
         "",
         "getClosePopupCallback",
         "()Lkotlin/jvm/functions/Function0;",
         "setClosePopupCallback",
         "(Lkotlin/jvm/functions/Function0;)V",
         "coInfoTextProperty",
         "Lcom/bosch/ebike/diagnostic/base/ui/control/callout/BdCalloutProperty;",
         "getCoInfoTextProperty",
         "()Lcom/bosch/ebike/diagnostic/base/ui/control/callout/BdCalloutProperty;",
         "componentUpdateTexts",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/download/FileDownloadViewModel$ComponentUpdateTexts;",
         "fileDownloadTexts",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/download/FileDownloadViewModel$FileDownloadTexts;",
         "progressBarProperty",
         "Lcom/bosch/ebike/diagnostic/base/ui/control/progressbar/BdProgressBarProperty;",
         "getProgressBarProperty",
         "()Lcom/bosch/ebike/diagnostic/base/ui/control/progressbar/BdProgressBarProperty;",
         "init",
         "subscribeProgressBar",
         "progress",
         "Lcom/bosch/ebike/diagnostic/common/common/util/SubscribableProgress;",
         "txtToolbarTitleProperty",
         "Ljavafx/beans/binding/StringBinding;",
         "ComponentUpdateTexts",
         "FileDownloadTexts",
         "bdp-ui"
   }
)
public final class FileDownloadViewModel implements BdViewModel {
   @NotNull
   private final BdProgressBarProperty progressBarProperty = new BdProgressBarProperty();
   @NotNull
   private final BdCalloutProperty coInfoTextProperty = new BdCalloutProperty();
   @NotNull
   private final BdButtonProperty btnToolbarCloseProperty = new BdButtonProperty();
   @NotNull
   private Function0<Unit> closePopupCallback = FileDownloadViewModel.closePopupCallback$1.INSTANCE;
   @InjectTexts
   private FileDownloadViewModel.ComponentUpdateTexts componentUpdateTexts;
   @InjectTexts
   private FileDownloadViewModel.FileDownloadTexts fileDownloadTexts;

   @NotNull
   public final BdProgressBarProperty getProgressBarProperty() {
      return this.progressBarProperty;
   }

   @NotNull
   public final BdCalloutProperty getCoInfoTextProperty() {
      return this.coInfoTextProperty;
   }

   @NotNull
   public final BdButtonProperty getBtnToolbarCloseProperty() {
      return this.btnToolbarCloseProperty;
   }

   @NotNull
   public final Function0<Unit> getClosePopupCallback() {
      return this.closePopupCallback;
   }

   public final void setClosePopupCallback(@NotNull Function0<Unit> $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.closePopupCallback = $set$$$;
   }

   @Override
   public void init() {
      BdViewModel.super.init();
      this.progressBarProperty.iconProperty().set(BdIcon.CLOUD_DOWNLOAD);
      this.progressBarProperty.stateProperty().set(State.ACTIVE);
      StringProperty labelTextProperty = this.coInfoTextProperty.labelTextProperty();
      FileDownloadViewModel.ComponentUpdateTexts componentUpdateTextsValue = this.componentUpdateTexts;
      if (this.componentUpdateTexts == null) {
         Intrinsics.throwUninitializedPropertyAccessException("componentUpdateTexts");
         componentUpdateTextsValue = null;
      }

      labelTextProperty.bind(componentUpdateTextsValue.downloadHint());
      this.coInfoTextProperty.typeProperty().set(CalloutType.INFO);
      this.btnToolbarCloseProperty.onActionProperty().set((EventHandler<ActionEvent>)(event -> FileDownloadViewModel.init$lambda$0(this, event)));
   }

   public final void subscribeProgressBar(@NotNull SubscribableProgress progress) {
      Intrinsics.checkNotNullParameter(progress, "progress");
      progress.subscribeAndReadProgress(value -> FileDownloadViewModel.subscribeProgressBar$lambda$1(this, value));
      progress.subscribeAndReadCompleted(completed -> FileDownloadViewModel.subscribeProgressBar$lambda$2(progress, this, completed));
      progress.subscribeAndReadAborted(error -> FileDownloadViewModel.subscribeProgressBar$lambda$3(this, error));
   }

   @NotNull
   public final StringBinding txtToolbarTitleProperty() {
      FileDownloadViewModel.FileDownloadTexts fileDownloadTextsValue = this.fileDownloadTexts;
      if (this.fileDownloadTexts == null) {
         Intrinsics.throwUninitializedPropertyAccessException("fileDownloadTexts");
         fileDownloadTextsValue = null;
      }

      return fileDownloadTextsValue.downloading();
   }

   private static final void init$lambda$0(FileDownloadViewModel this$0, ActionEvent it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      this$0.closePopupCallback.invoke();
   }

   private static final void subscribeProgressBar$lambda$1(FileDownloadViewModel this$0, double it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      this$0.progressBarProperty.percentProperty().set((int)(it * 100));
   }

   private static final void subscribeProgressBar$lambda$2(SubscribableProgress $progress, FileDownloadViewModel this$0, Boolean completed) {
      Intrinsics.checkNotNullParameter($progress, "$progress");
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      if (Intrinsics.areEqual(true, completed) && !$progress.isAborted()) {
         this$0.progressBarProperty.stateProperty().set(State.SUCCESS);
         this$0.closePopupCallback.invoke();
      }
   }

   private static final void subscribeProgressBar$lambda$3(FileDownloadViewModel this$0, ErrorResult error) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      if (error != null) {
         this$0.progressBarProperty.stateProperty().set(State.ERROR);
         this$0.coInfoTextProperty.typeProperty().set(CalloutType.ERROR);
         StringProperty labelTextProperty = this$0.coInfoTextProperty.labelTextProperty();
         FileDownloadViewModel.ComponentUpdateTexts componentUpdateTextsValue = this$0.componentUpdateTexts;
         if (this$0.componentUpdateTexts == null) {
            Intrinsics.throwUninitializedPropertyAccessException("componentUpdateTexts");
            componentUpdateTextsValue = null;
         }

         labelTextProperty.bind(componentUpdateTextsValue.errorDownloadAborted());
      }
   }

   @Bundle(tag = "diagnostic", prefix = "ComponentUpdateStepView")
   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&\u00a8\u0006\u0005",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/view/download/FileDownloadViewModel$ComponentUpdateTexts;",
            "Lcom/bosch/ebike/diagnostic/base/ui/i18n/TextProperties;",
            "downloadHint",
            "Ljavafx/beans/binding/StringBinding;",
            "errorDownloadAborted",
            "bdp-ui"
      }
   )
   public interface ComponentUpdateTexts extends TextProperties {
      @NotNull
      StringBinding downloadHint();

      @NotNull
      StringBinding errorDownloadAborted();
   }

   @Bundle(tag = "diagnostic", prefix = "FileDownload")
   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/view/download/FileDownloadViewModel$FileDownloadTexts;",
            "Lcom/bosch/ebike/diagnostic/base/ui/i18n/TextProperties;",
            "downloading",
            "Ljavafx/beans/binding/StringBinding;",
            "bdp-ui"
      }
   )
   public interface FileDownloadTexts extends TextProperties {
      @NotNull
      StringBinding downloading();
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\b\u0002",
      d2 = {"<anonymous>", "", "invoke"}
   )
   static final class closePopupCallback$1 extends Lambda<Unit> implements Function0<Unit> {
      public static final FileDownloadViewModel.closePopupCallback$1 INSTANCE = new FileDownloadViewModel.closePopupCallback$1();

      closePopupCallback$1() {
         super(0);
      }

      // Original: void invoke() + Brücke Object invoke() -> Unit; in Java eine Methode
      public final Unit invoke() {
         return Unit.INSTANCE;
      }
   }
}
