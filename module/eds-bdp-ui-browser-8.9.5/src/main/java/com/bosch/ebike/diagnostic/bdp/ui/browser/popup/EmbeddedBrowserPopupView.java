package com.bosch.ebike.diagnostic.bdp.ui.browser.popup;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.listener.ReadableChangeListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.browser.view.EmbeddedBrowserView;
import com.bosch.ebike.diagnostic.bdp.ui.browser.view.EmbeddedBrowserViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupViewBase;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.google.inject.Inject;
import de.saxsys.mvvmfx.ViewTuple;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.Callable;
import javafx.beans.Observable;
import javafx.beans.binding.Bindings;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.collections.ObservableList;
import javafx.scene.Node;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import javafx.stage.Window;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinbruecke.KotlinBruecke;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\fB\u0005\u00a2\u0006\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\u000bH\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u00020\u00078\u0002@\u0002X\u0083.\u00a2\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u00020\t8\u0002@\u0002X\u0083.\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/browser/popup/EmbeddedBrowserPopupView;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/popup/simplepopup/BdSimplePopupViewBase;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/browser/popup/EmbeddedBrowserPopupViewModel;",
         "()V",
         "contentHeightProperty",
         "Ljavafx/beans/property/SimpleDoubleProperty;",
         "uiExecutor",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/concurrent/UIExecutor;",
         "viewLoader",
         "Lcom/bosch/ebike/diagnostic/base/ui/control/bdview/BdFluentViewLoader;",
         "extend",
         "",
         "Companion",
         "eds-bdp-ui-browser"
   }
)
public final class EmbeddedBrowserPopupView extends BdSimplePopupViewBase<EmbeddedBrowserPopupViewModel> {
   @NotNull
   public static final EmbeddedBrowserPopupView.Companion Companion = new EmbeddedBrowserPopupView.Companion(null);
   @Inject
   private BdFluentViewLoader viewLoader;
   @Inject
   private UIExecutor uiExecutor;
   @NotNull
   private final SimpleDoubleProperty contentHeightProperty = new SimpleDoubleProperty(0.0);
   @NotNull
   public static final String HEIGHT_CALCULATION_SCRIPT = "window.getComputedStyle(document.body, null).getPropertyValue('height')";

   @Override
   protected void extend() {
      BdFluentViewLoader var10000 = this.viewLoader;
      if (this.viewLoader == null) {
         Intrinsics.throwUninitializedPropertyAccessException("viewLoader");
         var10000 = null;
      }

      ViewTuple viewTuple = var10000.load(EmbeddedBrowserView.class);
      ((EmbeddedBrowserViewModel)viewTuple.getViewModel()).load();
      ((EmbeddedBrowserViewModel)viewTuple.getViewModel()).getBrowserParams().bind(this.viewModel.getBrowserParams());
      Node[] var14 = new Node[]{viewTuple.getView()};
      StackPane container = new StackPane(var14);
      container.setMinHeight(600.0);
      container.setMinWidth(700.0);
      container.setMaxWidth(800.0);
      if (Stage.getWindows().isEmpty()) {
         container.maxHeightProperty().setValue(700.0);
      } else {
         ObservableList var21 = Stage.getWindows();
         Intrinsics.checkNotNullExpressionValue(var21, "getWindows()");
         Iterable $this$maxBy$iv = var21;
         int $i$f$maxByOrThrow = 0;
         Iterator iterator$iv = $this$maxBy$iv.iterator();
         if (!iterator$iv.hasNext()) {
            throw new NoSuchElementException();
         }

         Object maxElem$iv = iterator$iv.next();
         Object var22;
         if (!iterator$iv.hasNext()) {
            var22 = maxElem$iv;
         } else {
            Window it = (Window)maxElem$iv;
            int $i$a$$maxByOrThrow$EmbeddedBrowserPopupView$extend$maxHeightWindow$1 = 0;
            double maxValue$iv = it.getHeight();

            do {
               Object e$iv = iterator$iv.next();
               Window itx = (Window)e$iv;
               int $i$a$$maxByOrThrow$EmbeddedBrowserPopupView$extend$maxHeightWindow$1x = 0;
               double v$iv = itx.getHeight();
               if (Double.compare(maxValue$iv, v$iv) < 0) {
                  maxElem$iv = e$iv;
                  maxValue$iv = v$iv;
               }
            } while (iterator$iv.hasNext());

            var22 = maxElem$iv;
         }

         Window maxHeightWindow = (Window)var22;
         DoubleProperty var23 = container.maxHeightProperty();
         Callable var10001 = () -> EmbeddedBrowserPopupView.extend$lambda$1(maxHeightWindow, container);
         Observable[] var16 = new Observable[]{maxHeightWindow.heightProperty()};
         var23.bind(Bindings.createDoubleBinding(var10001, var16));
      }

      ReadableChangeListenerHandle contentHeightListenerHandle = ListenerHandle.createReadableFor(
            ((EmbeddedBrowserViewModel)viewTuple.getViewModel()).isLoadingSite(), var2 -> EmbeddedBrowserPopupView.extend$lambda$3(viewTuple, this, var2)
         )
         .readAndSubscribe();
      this.viewModel.closeActionProperty().set(() -> EmbeddedBrowserPopupView.extend$lambda$4(contentHeightListenerHandle));
      DoubleProperty var24 = container.prefHeightProperty();
      Callable var25 = () -> EmbeddedBrowserPopupView.extend$lambda$5(this, container);
      Observable[] var17 = new Observable[]{this.contentHeightProperty, container.maxHeightProperty()};
      var24.bind(Bindings.createDoubleBinding(var25, var17));
      this.contentRegionProperty().set(container);
   }

   private static final Double extend$lambda$1(Window $maxHeightWindow, StackPane $container) {
      Intrinsics.checkNotNullParameter($container, "$container");
      return RangesKt.coerceAtLeast($maxHeightWindow.heightProperty().getValue() * 0.85, $container.getMinHeight());
   }

   private static final void extend$lambda$3$lambda$2(EmbeddedBrowserPopupView this$0, ViewTuple $viewTuple) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      SimpleDoubleProperty var10000 = this$0.contentHeightProperty;
      Object var1 = ((EmbeddedBrowserViewModel)$viewTuple.getViewModel())
         .executeScript("window.getComputedStyle(document.body, null).getPropertyValue('height')");
      if (var1 == null) {
         var1 = "";
      }

      Double var2 = StringsKt.toDoubleOrNull(KotlinBruecke.StringsKt_replace$default(var1.toString(), "px", "", false, 4, null));
      if (var2 == null) {
         var2 = 0.0;
      }

      var10000.setValue((Number)var2);
   }

   private static final void extend$lambda$3(ViewTuple $viewTuple, EmbeddedBrowserPopupView this$0, Boolean var2) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      if (!((EmbeddedBrowserViewModel)$viewTuple.getViewModel()).isLoadingSite().getValue()) {
         UIExecutor var10000 = this$0.uiExecutor;
         if (this$0.uiExecutor == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uiExecutor");
            var10000 = null;
         }

         var10000.execute(() -> EmbeddedBrowserPopupView.extend$lambda$3$lambda$2(this$0, $viewTuple));
      }
   }

   private static final void extend$lambda$4(ReadableChangeListenerHandle $contentHeightListenerHandle) {
      $contentHeightListenerHandle.unsubscribe();
   }

   private static final Double extend$lambda$5(EmbeddedBrowserPopupView this$0, StackPane $container) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($container, "$container");
      Double var10000 = this$0.contentHeightProperty.getValue();
      Intrinsics.checkNotNullExpressionValue(var10000, "contentHeightProperty.value");
      double var2 = RangesKt.coerceAtLeast(var10000.doubleValue(), $container.getMinHeight());
      Double var10001 = $container.maxHeightProperty().getValue();
      Intrinsics.checkNotNullExpressionValue(var10001, "container.maxHeightProperty().value");
      return RangesKt.coerceAtMost(var2, var10001.doubleValue());
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/browser/popup/EmbeddedBrowserPopupView$Companion;",
            "",
            "()V",
            "HEIGHT_CALCULATION_SCRIPT",
            "",
            "eds-bdp-ui-browser"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
