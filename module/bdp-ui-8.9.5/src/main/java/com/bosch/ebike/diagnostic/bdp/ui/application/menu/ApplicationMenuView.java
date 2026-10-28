package com.bosch.ebike.diagnostic.bdp.ui.application.menu;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.application.menu.menubutton.BdMenuButton;
import java.util.List;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;

public class ApplicationMenuView extends BdView<ApplicationMenuViewModel> {
   public static final String NAVIGATION_AREA = "navigationArea";
   public static final String HOME_NAVIGATION_MENU = "homeNavigationMenu";
   public static final String MAIN_NAVIGATION_MENU = "mainNavigationMenu";
   public static final String META_NAVIGATION_MENU = "metaNavigationMenu";
   public static final String SUB_NAVIGATION_MENU = "subNavigationMenu";
   public static final String BTN_HOME = "btnHome";
   public static final String BTN_MAIN_NAVIGATION = "btnMainNavigation";
   public static final String BTN_PRODUCTION = "btnProduction";
   public static final String BTN_OEM_CONFIGURATION = "btnOemConfiguration";
   public static final String BTN_DIAGNOSTIC = "btnDiagnostic";
   public static final String BTN_CLOUD_SERVICES = "btnCloudServices";
   public static final String BTN_DIAGNOSTIC_OVERVIEW = "btnDiagnosticOverview";
   public static final String BTN_ASSIST_MODES = "btnAssistModes";
   public static final String BTN_TROUBLESHOOT = "btnTroubleshoot";
   public static final String BTN_CONFIGURATION = "btnConfiguration";
   public static final String BTN_SERVICE_AND_REPORTS = "btnServiceAndReports";
   public static final String BTN_SERVICE_INSPECTION = "btnServiceInspection";
   public static final String BTN_SERVICE_BOOK = "btnServiceBook";
   public static final String BTN_CLIENT_REPORT = "btnClientReport";
   public static final String BTN_DEALER_REPORT = "btnDealerReport";
   public static final String BTN_MANUFACTURER_REPORT = "btnManufacturerReport";
   public static final String BTN_BCT = "btnBCT";
   public static final String BTN_TICKETING = "btnTicketing";
   public static final String BTN_SP_TICKETING = "btnSpTicketing";
   public static final String BTN_HELP = "btnHelp";
   public static final String BTN_SETTINGS = "btnSettings";
   public static final String BTN_PROFILE = "btnProfile";
   @FXML
   private StackPane panApplicationMenu;
   @FXML
   private GridPane navigationArea;
   @FXML
   private ColumnConstraints homeMenuConstraints;
   @FXML
   private ColumnConstraints metaMenuConstraints;
   @FXML
   private HBox homeNavigationMenu;
   @FXML
   private HBox mainNavigationMenu;
   @FXML
   private HBox metaNavigationMenu;
   @FXML
   private HBox subNavigationMenu;

   @Override
   protected void doInitialize() {
      this.configureHomeNavigationMenu();
      this.configureMainNavigationMenu();
      this.configureSubNavigationMenu();
      this.configureMetaNavigationMenu();
   }

   void configureHomeNavigationMenu() {
      ListenerHandle.createReadableFor(
            this.getViewModel().getHomeNavigationItems(), this.homeNavigationMenu.getChildren()::add, this.homeNavigationMenu.getChildren()::remove
         )
         .readAndSubscribe();
   }

   void configureMainNavigationMenu() {
      ListenerHandle.<Node>createReadableFor(this.mainNavigationMenu.getChildren(), added -> {
         added.getStyleClass().add("main-navigation");
         added.applyCss();
      }, removed -> removed.getStyleClass().remove("main-navigation")).readAndSubscribe();
      ListenerHandle.createReadableFor(this.panApplicationMenu.widthProperty(), this::updateNavigationItems).readAndSubscribe();
      ListenerHandle.<BdMenuButton>createReadableFor(
            this.viewModel.getMaximizedNavigationItems(),
            added -> ListenerHandle.createReadableFor(added.managedProperty(), this::updateNavigationItems)
               .readAndSubscribeUntilObjectRemoved(this.viewModel.getMaximizedNavigationItems(), added),
            removed -> this.updateNavigationItems()
         )
         .readAndSubscribe();
      ListenerHandle.<BdMenuButton>createReadableFor(
            this.viewModel.getMinimizedNavigationItems(),
            added -> ListenerHandle.createReadableFor(added.managedProperty(), this::updateNavigationItems)
               .readAndSubscribeUntilObjectRemoved(this.viewModel.getMinimizedNavigationItems(), added),
            removed -> this.updateNavigationItems()
         )
         .readAndSubscribe();
   }

   void configureSubNavigationMenu() {
      ListenerHandle.<BdMenuButton>createReadableFor(this.getViewModel().getSubNavigationItems(), addedButton -> {
         this.subNavigationMenu.getChildren().add(addedButton);
         addedButton.getStyleClass().add("main-navigation");
         addedButton.applyCss();
      }, removedButton -> {
         this.subNavigationMenu.getChildren().remove(removedButton);
         removedButton.getStyleClass().remove("main-navigation");
      }).readAndSubscribe();
   }

   void configureMetaNavigationMenu() {
      ListenerHandle.<BdMenuButton>createReadableFor(
            this.getViewModel().getMetaNavigationItems(), () -> this.metaNavigationMenu.getChildren().setAll(this.getViewModel().getMetaNavigationItems())
         )
         .readAndSubscribe();
   }

   private void updateNavigationItems() {
      double maximizedMenuWidth = this.getMaximizedMenuWidth();
      this.mainNavigationMenu
         .getChildren()
         .setAll(
            maximizedMenuWidth < this.panApplicationMenu.getWidth()
               ? this.getViewModel().getMaximizedNavigationItems()
               : this.getViewModel().getMinimizedNavigationItems()
         );
   }

   private double getMaximizedMenuWidth() {
      double width = this.homeMenuConstraints.getMinWidth();
      width += this.getMenuWidth(this.mainNavigationMenu, this.viewModel.getMaximizedNavigationItems());
      return width + this.getMenuWidth(this.metaNavigationMenu, this.viewModel.getMetaNavigationItems());
   }

   private double getMenuWidth(HBox menu, List<BdMenuButton> items) {
      double width = 0.0;
      int numMenuItems = 0;

      for (BdMenuButton item : items) {
         if (item.isManaged()) {
            numMenuItems++;
            width += item.prefWidth(-1.0);
         }
      }

      if (numMenuItems > 0) {
         width += menu.getPadding().getLeft() + (numMenuItems - 1) * menu.getSpacing() + menu.getPadding().getRight();
      }

      return width;
   }
}
