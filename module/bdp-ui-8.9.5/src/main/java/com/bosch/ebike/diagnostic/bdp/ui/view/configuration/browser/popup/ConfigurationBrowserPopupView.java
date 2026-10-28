package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser.popup;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.actionbar.ActionBarControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.actionbar.ActionBarView;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ProductionConfiguration;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser.ConfigurationBrowserView;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser.ConfigurationBrowserViewModel;
import com.google.inject.Inject;
import de.saxsys.mvvmfx.ViewTuple;
import java.util.function.Consumer;
import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;

public class ConfigurationBrowserPopupView extends BdView<ConfigurationBrowserPopupViewModel> {
   @FXML
   private BorderPane configurationBrowserPopupViewRoot;
   @FXML
   private VBox panActionArea;
   @Inject
   private BdFluentViewLoader viewLoader;
   private Consumer<ProductionConfiguration> onDone = p -> {};

   @Override
   protected void doInitialize() {
      ViewTuple<ConfigurationBrowserView, ConfigurationBrowserViewModel> viewModuleTuple = this.viewLoader.load(ConfigurationBrowserView.class);
      ConfigurationBrowserViewModel actualViewModel = viewModuleTuple.getViewModel();
      this.viewModel.setActualViewModel(actualViewModel);
      ViewTuple<ActionBarView, ActionBarControl> actionBarViewTuple = this.viewLoader.load(ActionBarView.class, actualViewModel.getActionBarControl());
      actionBarViewTuple.getView().getStyleClass().add("config-browser-actionbar");
      Parent actualViewNode = viewModuleTuple.getView();
      this.configurationBrowserPopupViewRoot.setCenter(actualViewNode);
      this.configurationBrowserPopupViewRoot.setRight(actionBarViewTuple.getView());
      ConfigurationBrowserView actualView = viewModuleTuple.getCodeBehind();
      actualView.setOnAcceptAction(event -> this.onDone.accept(actualViewModel.selectedConfigurationExpression().get()));
      actualView.setOnCancelAction(event -> this.onDone.accept(null));
      actualViewNode.addEventFilter(KeyEvent.KEY_RELEASED, event -> {
         if (event.getCode() == KeyCode.ESCAPE) {
            this.onDone.accept(null);
            event.consume();
         }
      });
   }

   public BorderPane getConfigurationBrowserPopupViewRoot() {
      return this.configurationBrowserPopupViewRoot;
   }

   public void setOnDone(Consumer<ProductionConfiguration> onDone) {
      this.onDone = onDone;
   }
}
