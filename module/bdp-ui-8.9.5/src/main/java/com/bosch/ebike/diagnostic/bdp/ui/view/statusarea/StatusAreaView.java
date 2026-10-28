package com.bosch.ebike.diagnostic.bdp.ui.view.statusarea;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.util.BindingUtils;
import com.bosch.ebike.diagnostic.bdp.ui.common.event.UserActionEventPublisher;
import com.bosch.ebike.diagnostic.bdp.ui.common.event.type.MenuItem;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiThreadDispatcherArgumentless;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.statusarea.StatusAreaViewHelper;
import com.bosch.ebike.diagnostic.bdp.ui.view.statusarea.componenttile.NavigationTileView;
import com.bosch.ebike.diagnostic.bdp.ui.view.statusarea.componenttile.NavigationTileViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.statusarea.legacynavigationtile.LegacyNavigationTileView;
import com.bosch.ebike.diagnostic.bdp.ui.view.statusarea.legacynavigationtile.LegacyNavigationTileViewModel;
import de.saxsys.mvvmfx.FluentViewLoader;
import de.saxsys.mvvmfx.ViewTuple;
import de.saxsys.mvvmfx.utils.commands.Action;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.collections.ListChangeListener;
import javafx.fxml.FXML;
import javafx.scene.layout.VBox;
import javax.inject.Inject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class StatusAreaView extends BdView<StatusAreaViewModel> {
   public static final String BTN_BACK = "btnBack";
   public static final String BOSCH_COMPONENTS_HEADER = "boschComponentsHeader";
   public static final String BOSCH_COMPONENTS = "boschComponents";
   private static final Logger LOGGER = LoggerFactory.getLogger(StatusAreaView.class);
   @FXML
   private VBox boschComponents;
   @FXML
   private BdText boschComponentsHeader;
   @FXML
   private VBox wrapper;
   @FXML
   private VBox statusAreaBox;
   @FXML
   private BdButton btnBack;
   @Inject
   protected SharedProperties properties;
   @Inject
   private StatusAreaViewHelper statusAreaViewHelper;
   @Inject
   private UiThreadDispatcherArgumentless redrawDispatcher;
   @Inject
   private UserActionEventPublisher eventPublisher;
   private final BooleanProperty isAnyConnected = new SimpleBooleanProperty();
   private final BooleanProperty isAnyOutdated = new SimpleBooleanProperty();
   private ViewTuple<LegacyNavigationTileView, LegacyNavigationTileViewModel> boschSystemTileViewTuple;
   private ViewTuple<LegacyNavigationTileView, LegacyNavigationTileViewModel> bikeNotConnectedTileViewTuple;
   private BooleanBinding anyConnectedBinding;
   private BooleanBinding anyUpdateAvailableBinding;

   @Override
   protected void doInitialize() {
      this.statusAreaViewHelper.init(this.wrapper, this.statusAreaBox);
      this.viewModel.getConnectedComponentsList().addListener((ListChangeListener<ViewTuple<NavigationTileView, NavigationTileViewModel>>)c -> {
         LOGGER.trace("bike connection state has changed");
         this.updateNavigationTiles();
      });
      this.boschComponentsHeader.textProperty().bind(this.viewModel.getProperties().boschComponents());
      this.boschComponentsHeader.getParent().visibleProperty().bind(this.viewModel.componentsHeaderVisibleProperty());
      this.boschComponentsHeader.getParent().managedProperty().bind(this.boschComponentsHeader.getParent().visibleProperty());
      this.wrapper.prefWidthProperty().bind(this.statusAreaBox.widthProperty());
      this.configureBackToOverviewButton();
      this.configureBikeNotConnectedTile();
      this.configureBoschSystemTile();
      this.updateNavigationTiles();
      ListenerHandle.<String>createReadableFor(this.viewModel.idOwnerName(), idOwnerName -> {
         if (idOwnerName != null) {
            this.statusAreaBox.setId("statusAreaBox_" + idOwnerName);
         }
      }).readAndSubscribe();
   }

   private void configureBackToOverviewButton() {
      this.viewModel.getBackButtonProperty().assign(this.btnBack);
      this.btnBack.onActionProperty().set(event -> this.eventPublisher.publishEvent(MenuItem.DIAGNOSTIC_OVERVIEW));
   }

   private void configureBikeNotConnectedTile() {
      this.bikeNotConnectedTileViewTuple = FluentViewLoader.<LegacyNavigationTileView, LegacyNavigationTileViewModel>fxmlView(LegacyNavigationTileView.class)
         .load();
      this.bikeNotConnectedTileViewTuple.getViewModel().getTitleProperty().bind(this.viewModel.getBikeConnectedTexts().bikeNotConnected());
      this.bikeNotConnectedTileViewTuple.getViewModel().getNotConnectedIconVisible().set(true);
      this.bikeNotConnectedTileViewTuple.getViewModel().getBikeNotConnectedProperty().set(true);
   }

   private void configureBoschSystemTile() {
      this.boschSystemTileViewTuple = FluentViewLoader.<LegacyNavigationTileView, LegacyNavigationTileViewModel>fxmlView(LegacyNavigationTileView.class).load();
      final LegacyNavigationTileViewModel systemTileViewModel = this.boschSystemTileViewTuple.getViewModel();
      systemTileViewModel.setTileClickedAction(new Action() {
         @Override
         protected void action() throws Exception {
            if (systemTileViewModel.getConnectedProperty().get() && !systemTileViewModel.getDeactivatedProperty().get()) {
               StatusAreaView.LOGGER.info("Triggered system tile");
               StatusAreaView.this.viewModel.setSelectedComponent(null);
            }
         }
      });
      systemTileViewModel.getSelectedProperty().bind(this.viewModel.boschSystemComponentSelectedProperty());
      systemTileViewModel.getTitleProperty().bind(this.viewModel.getSystemHeadingProperty());
      systemTileViewModel.getDeactivatedProperty().bind(this.viewModel.deactivatedProperty());
      systemTileViewModel.getPreferredLayoutHeightMode().bind(this.statusAreaViewHelper.getPreferredLayoutHeigthModeProperty());
      systemTileViewModel.getPreferredIconHeightMode().bind(this.statusAreaViewHelper.getPreferredIconHeigthModeProperty());
      systemTileViewModel.getComponentTileIconsVisibility().setIconsInvisible();
   }

   protected void updateNavigationTiles() {
      this.boschComponents.getChildren().clear();
      if (!this.viewModel.bikeConnectedProperty().get() && this.viewModel.bikeNotConnectedTileVisibleProperty().get()) {
         this.boschComponents.getChildren().add(this.bikeNotConnectedTileViewTuple.getView());
      } else {
         this.viewModel.getConnectedComponentsList().forEach(navTileTuple -> {
            NavigationTileViewModel navigationTileViewModel = navTileTuple.getViewModel();
            this.styleComponentTile(navigationTileViewModel);
            this.boschComponents.getChildren().add(navTileTuple.getView());
         });
         this.anyConnectedBinding = BindingUtils.createOrBinding(
            this.viewModel.getConnectedComponentsList().stream().map(ViewTuple::getViewModel).map(NavigationTileViewModel::getConnectedProperty).toList()
         );
         this.anyUpdateAvailableBinding = BindingUtils.createOrBinding(
            this.viewModel.getConnectedComponentsList().stream().map(ViewTuple::getViewModel).map(NavigationTileViewModel::updateAvailableProperty).toList()
         );
         this.isAnyConnected.bind(this.anyConnectedBinding);
         this.isAnyOutdated.bind(this.anyUpdateAvailableBinding);
         if (this.viewModel.boschSystemTileVisibleProperty().get()) {
            this.boschSystemTileViewTuple.getViewModel().getConnectedProperty().bind(this.isAnyConnected);
            this.boschSystemTileViewTuple.getViewModel().getUpdateIconVisible().bind(this.isAnyOutdated);
            this.boschComponents.getChildren().add(0, this.boschSystemTileViewTuple.getView());
         }
      }
   }

   private void styleComponentTile(NavigationTileViewModel componentTileViewModel) {
      componentTileViewModel.preferredLayoutHeightMode().bind(this.statusAreaViewHelper.getPreferredLayoutHeigthModeProperty());
      componentTileViewModel.preferredIconHeightMode().bind(this.statusAreaViewHelper.getPreferredIconHeigthModeProperty());
   }

   public ViewTuple<LegacyNavigationTileView, LegacyNavigationTileViewModel> getBoschSystemTileViewTuple() {
      return this.boschSystemTileViewTuple;
   }
}
