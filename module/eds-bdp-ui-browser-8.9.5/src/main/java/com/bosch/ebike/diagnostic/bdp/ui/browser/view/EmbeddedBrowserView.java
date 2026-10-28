package com.bosch.ebike.diagnostic.bdp.ui.browser.view;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import javafx.fxml.FXML;
import javafx.scene.layout.StackPane;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\u000bH\u0014R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t\u00a8\u0006\f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/browser/view/EmbeddedBrowserView;",
         "Lcom/bosch/ebike/diagnostic/base/ui/control/bdview/BdView;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/browser/view/EmbeddedBrowserViewModel;",
         "()V",
         "embeddedBrowserPane",
         "Ljavafx/scene/layout/StackPane;",
         "getEmbeddedBrowserPane",
         "()Ljavafx/scene/layout/StackPane;",
         "setEmbeddedBrowserPane",
         "(Ljavafx/scene/layout/StackPane;)V",
         "doInitialize",
         "",
         "eds-bdp-ui-browser"
   }
)
public final class EmbeddedBrowserView extends BdView<EmbeddedBrowserViewModel> {
   @FXML
   public StackPane embeddedBrowserPane;

   @NotNull
   public final StackPane getEmbeddedBrowserPane() {
      if (this.embeddedBrowserPane != null) {
         return this.embeddedBrowserPane;
      }

      Intrinsics.throwUninitializedPropertyAccessException("embeddedBrowserPane");
      return null;
   }

   public final void setEmbeddedBrowserPane(@NotNull StackPane $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.embeddedBrowserPane = $set$$$;
   }

   @Override
   protected void doInitialize() {
      this.getEmbeddedBrowserPane().getChildren().add(this.viewModel.getLayout());
   }
}
