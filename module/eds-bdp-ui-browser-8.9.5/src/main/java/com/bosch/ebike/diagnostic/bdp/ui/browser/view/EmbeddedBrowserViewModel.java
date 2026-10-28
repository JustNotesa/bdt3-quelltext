package com.bosch.ebike.diagnostic.bdp.ui.browser.view;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.browser.EmbeddedBrowser;
import com.bosch.ebike.diagnostic.bdp.ui.browser.embedded.EmbeddedBrowserParams;
import com.google.inject.Inject;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.scene.layout.StackPane;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0013\u001a\u00020\u0014J\u0006\u0010\u0015\u001a\u00020\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0018H\u0016R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010\f\u001a\u0010\u0012\f\u0012\n \u000e*\u0004\u0018\u00010\u00070\u00070\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001a",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/browser/view/EmbeddedBrowserViewModel;",
         "Lcom/bosch/ebike/diagnostic/base/ui/control/bdview/BdViewModel;",
         "embeddedBrowser",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/browser/EmbeddedBrowser;",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/browser/EmbeddedBrowser;)V",
         "browserParams",
         "Ljavafx/beans/property/ObjectProperty;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/browser/embedded/EmbeddedBrowserParams;",
         "getBrowserParams",
         "()Ljavafx/beans/property/ObjectProperty;",
         "setBrowserParams",
         "(Ljavafx/beans/property/ObjectProperty;)V",
         "onBrowserParamsChange",
         "Ljavafx/beans/value/ChangeListener;",
         "kotlin.jvm.PlatformType",
         "executeScript",
         "",
         "script",
         "",
         "getLayout",
         "Ljavafx/scene/layout/StackPane;",
         "isLoadingSite",
         "Ljavafx/beans/property/ReadOnlyBooleanProperty;",
         "load",
         "",
         "unload",
         "eds-bdp-ui-browser"
   }
)
public final class EmbeddedBrowserViewModel implements BdViewModel {
   @NotNull
   private final EmbeddedBrowser embeddedBrowser;
   @NotNull
   private ObjectProperty<EmbeddedBrowserParams> browserParams;
   @NotNull
   private final ChangeListener<EmbeddedBrowserParams> onBrowserParamsChange;

   @Inject
   public EmbeddedBrowserViewModel(@NotNull EmbeddedBrowser embeddedBrowser) {
      super();
      Intrinsics.checkNotNullParameter(embeddedBrowser, "embeddedBrowser");
      this.embeddedBrowser = embeddedBrowser;
      this.browserParams = new SimpleObjectProperty<>();
      this.onBrowserParamsChange = (var1, var2, newParams) -> EmbeddedBrowserViewModel.onBrowserParamsChange$lambda$0(this, var1, var2, newParams);
   }

   @NotNull
   public final ObjectProperty<EmbeddedBrowserParams> getBrowserParams() {
      return this.browserParams;
   }

   public final void setBrowserParams(@NotNull ObjectProperty<EmbeddedBrowserParams> $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.browserParams = $set$$$;
   }

   @NotNull
   public final StackPane getLayout() {
      return this.embeddedBrowser.getLayout();
   }

   @Nullable
   public final Object executeScript(@NotNull String script) {
      Intrinsics.checkNotNullParameter(script, "script");
      return this.embeddedBrowser.executeScript(script);
   }

   @NotNull
   public final ReadOnlyBooleanProperty isLoadingSite() {
      return this.embeddedBrowser.isLoadingSite();
   }

   @Override
   public void load() {
      BdViewModel.super.load();
      this.browserParams.addListener(this.onBrowserParamsChange);
   }

   @Override
   public void unload() {
      BdViewModel.super.unload();
      this.browserParams.removeListener(this.onBrowserParamsChange);
   }

   private static final void onBrowserParamsChange$lambda$0(
      EmbeddedBrowserViewModel this$0, ObservableValue var1, EmbeddedBrowserParams var2, EmbeddedBrowserParams newParams
   ) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      EmbeddedBrowser var10000 = this$0.embeddedBrowser;
      Intrinsics.checkNotNullExpressionValue(newParams, "newParams");
      var10000.browseTo(newParams);
   }
}
