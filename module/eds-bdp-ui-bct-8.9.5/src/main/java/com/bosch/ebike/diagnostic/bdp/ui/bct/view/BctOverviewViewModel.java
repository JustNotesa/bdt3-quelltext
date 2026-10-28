package com.bosch.ebike.diagnostic.bdp.ui.bct.view;

import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct.BctBbpModel;
import com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct.BctDomainElementSelectionHolder;
import com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct.BctIssuesModel;
import com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct.BctPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.bct.control.bct.BctOverviewTileIssueIconViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.bct.control.bct.BctOverviewTileViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.componentpanel.BctDetailsViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.event.UserActionEvent;
import com.bosch.ebike.diagnostic.bdp.ui.common.event.UserActionEventPublisher;
import com.bosch.ebike.diagnostic.bdp.ui.common.event.UserActionListener;
import com.bosch.ebike.diagnostic.bdp.ui.common.event.type.MenuItem;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties.TxtProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModuleViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.ModuleId;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctBatterySpecialState;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctDomainElement;
import com.google.inject.Inject;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import kotlin.Unit;

public class BctOverviewViewModel extends BdModuleViewModel implements UserActionListener {
   public static final String BCT_PRODUCT_CODE = "BCT3990";
   private final BooleanProperty overviewVisible = new SimpleBooleanProperty(true);
   private final UserActionEventPublisher eventPublisher;
   public static final String BCT_REINIT_BATTERY_BTN = "bctReinitBatteryBtn";
   public static final String BCT_RELOAD_BATTERY_BTN = "bctReloadBatteryDataBtn";
   private static final String BCT_CREATE_SERVICE_CASE_BTN = "bctCreateServiceCaseBtn";
   private static final String BCT_UPDATE_SERVICE_CASE_BTN = "bctUpdateServiceCaseBtn";
   @Inject
   private BctBbpModel bctBbpModel;
   @Inject
   private BctDetailsViewModel bctDetailsViewModel;
   @Inject
   private BctDomainElementSelectionHolder bctDomainElementSelectionHolder;
   @Inject
   private BctOverviewTileControllerHolder tileControllerHolder;
   @Inject
   private BctIssuesModel issuesModel;
   @Inject
   private BctOverviewModel bctOverviewModel;
   private BctOverviewTexts bctOverviewTexts;
   private TxtProperties sharedTexts;
   private final BooleanProperty savedBatteryDataAvailableProperty = new SimpleBooleanProperty(false);
   private final BdButtonProperty resetSavedDataButtonProperty = new BdButtonProperty();
   private final BdButtonProperty reloadBbpDataButtonProperty = new BdButtonProperty();
   private final BdButtonProperty createServiceCaseButtonProperty = new BdButtonProperty();
   private final BdButtonProperty updateServiceCaseButtonProperty = new BdButtonProperty();
   private ListenerHandle specialStateUpdateListenerHandle;
   private BctPopupProvider popupProvider;

   @Inject
   public BctOverviewViewModel(
      Bus bus, UIExecutor uiExecutor, UserActionEventPublisher eventPublisher, BdPropertiesFactory propertiesFactory, BctPopupProvider popupProvider
   ) {
      super(bus, uiExecutor, ModuleId.BCT_OVERVIEW);
      this.eventPublisher = eventPublisher;
      this.popupProvider = popupProvider;
      this.bctOverviewTexts = propertiesFactory.createTextProperties(BctOverviewTexts.class);
      this.sharedTexts = propertiesFactory.createTextProperties(TxtProperties.class);
   }

   @Override
   public void init() {
      super.init();
      this.bctDomainElementSelectionHolder.selectedBctDomainElement.addListener((observable, oldValue, newValue) -> this.onComponentSelected(newValue));
      this.eventPublisher.registerForUserActionEvents(this);
      this.initButtonProperties();
   }

   public void onButtonClose() {
      this.switchToMainView();
   }

   public void switchToMainView() {
      this.bctDomainElementSelectionHolder.selectedBctDomainElement.set(BctDomainElement.UNKNOWN);
      this.bctDetailsViewModel.unload();
      this.issuesModel.loadIssues();
      this.overviewVisibleProperty().set(true);
      this.statusAreaVisibleProperty().set(false);
   }

   public Either<ErrorResult, Unit> reinitBattery() {
      return this.bctBbpModel.reinitBattery();
   }

   public void connectBattery() {
      this.bctBbpModel.connectBattery();
   }

   private void initButtonProperties() {
      this.resetSavedDataButtonProperty.setId("bctReinitBatteryBtn");
      this.resetSavedDataButtonProperty.labelTextProperty().bind(this.bctOverviewTexts.resetSavedData());
      this.resetSavedDataButtonProperty.iconProperty().set(BdIcon.RESET);
      this.resetSavedDataButtonProperty.disableProperty().bind(this.savedBatteryDataAvailableProperty.not());
      BdPopupControl<Boolean> popup = this.popupProvider.getBctResetSavedDataPopup(confirmed -> {
         if (confirmed) {
            this.reinitBattery();
            this.connectBattery();
         }
      });
      this.resetSavedDataButtonProperty.onActionProperty().set(e1 -> popup.show());
      this.reloadBbpDataButtonProperty.setId("bctReloadBatteryDataBtn");
      this.reloadBbpDataButtonProperty.labelTextProperty().bind(this.sharedTexts.reloadData());
      this.reloadBbpDataButtonProperty.iconProperty().set(BdIcon.BATTERY_REFRESH);
      this.reloadBbpDataButtonProperty.disableProperty().bind(this.savedBatteryDataAvailableProperty);
      this.reloadBbpDataButtonProperty.onActionProperty().set(event -> this.connectBattery());
      this.createServiceCaseButtonProperty.setId("bctCreateServiceCaseBtn");
      this.createServiceCaseButtonProperty.labelTextProperty().bind(this.sharedTexts.createNewServiceCase());
      this.createServiceCaseButtonProperty.iconProperty().set(BdIcon.DOCUMENT_ADD);
      this.createServiceCaseButtonProperty.visibleProperty().bind(this.bctOverviewModel.getMayCreateServiceCase());
      this.createServiceCaseButtonProperty.managedProperty().bind(this.createServiceCaseButtonProperty.visibleProperty());
      this.createServiceCaseButtonProperty.onActionProperty().set(event -> this.bctOverviewModel.createServiceCase());
      this.createServiceCaseButtonProperty
         .deactivationTextProperty()
         .bind(this.deactivationBindingCreateServiceCase(this.sharedTexts.userNotLoggedInTooltip(), this.sharedTexts.notAvailable()));
      this.updateServiceCaseButtonProperty.setId("bctUpdateServiceCaseBtn");
      this.updateServiceCaseButtonProperty.labelTextProperty().bind(this.sharedTexts.editServiceCase());
      this.updateServiceCaseButtonProperty.iconProperty().set(BdIcon.DOCUMENT_EDIT);
      this.updateServiceCaseButtonProperty.visibleProperty().bind(this.bctOverviewModel.getMayUpdateServiceCase().and(this.bctOverviewModel.isContextSp()));
      this.updateServiceCaseButtonProperty.managedProperty().bind(this.updateServiceCaseButtonProperty.visibleProperty());
      this.updateServiceCaseButtonProperty.onActionProperty().set(event -> this.bctOverviewModel.updateServiceCase());
      this.updateServiceCaseButtonProperty
         .deactivationTextProperty()
         .bind(this.deactivationBindingUpdateServiceCase(this.sharedTexts.userNotLoggedInTooltip()));
   }

   private StringBinding deactivationBindingCreateServiceCase(StringBinding notLoggedInText, StringBinding notAvailableText) {
      return Bindings.createStringBinding(() -> {
         if (Boolean.FALSE.equals(this.bctOverviewModel.isContextIbd().get())) {
            return notAvailableText.get();
         } else {
            return Boolean.FALSE.equals(this.bctOverviewModel.isLoggedIn().get()) ? notLoggedInText.get() : null;
         }
      }, this.bctOverviewModel.isLoggedIn(), this.bctOverviewModel.isContextIbd(), notLoggedInText, notAvailableText);
   }

   private StringBinding deactivationBindingUpdateServiceCase(StringBinding notLoggedInText) {
      return Bindings.createStringBinding(
         () -> Boolean.FALSE.equals(this.bctOverviewModel.isLoggedIn().get()) ? notLoggedInText.get() : null,
         this.bctOverviewModel.isLoggedIn(),
         notLoggedInText
      );
   }

   @Override
   public void load() {
      super.load();
      this.overviewVisible.set(true);
      this.bctBbpModel.startSubscriptions();
      this.bctOverviewModel.startSubscriptions();
      this.specialStateUpdateListenerHandle = ListenerHandle.createReadableFor(this.bctBbpModel.getSpecialState(), this::setSavedBatteryDataAvailableProperty)
         .readAndSubscribe();
   }

   @Override
   public void unload() {
      super.unload();
      this.overviewVisible.set(false);
      this.bctBbpModel.stopSubscriptions();
      this.bctOverviewModel.stopSubscriptions();
      this.specialStateUpdateListenerHandle.unsubscribe();
   }

   public BooleanProperty overviewVisibleProperty() {
      return this.overviewVisible;
   }

   void onComponentSelected(BctDomainElement component) {
      this.overviewVisibleProperty().set(false);
      this.statusAreaVisibleProperty().set(true);
      this.bctDomainElementSelectionHolder.selectedBctDomainElement.set(component);
   }

   public BctDetailsViewModel getBctDetailsViewModel() {
      return this.bctDetailsViewModel;
   }

   @Override
   public void onUserAction(UserActionEvent event) {
      if (event.getClickedMenuButton() == MenuItem.BCT) {
         this.switchToMainView();
      }
   }

   public BooleanProperty getSavedBatteryDataAvailableProperty() {
      return this.savedBatteryDataAvailableProperty;
   }

   public BooleanProperty getIsLoggedInProperty() {
      return this.bctOverviewModel.isLoggedIn();
   }

   private void setSavedBatteryDataAvailableProperty(BctBatterySpecialState bctBatterySpecialState) {
      this.savedBatteryDataAvailableProperty.set(bctBatterySpecialState == BctBatterySpecialState.STORED_DATA);
   }

   public BctOverviewTileViewModel getBbpViewModel() {
      return this.tileControllerHolder.getBbpTileController().getViewModel();
   }

   public BctOverviewTileIssueIconViewModel getBctViewModel() {
      return this.tileControllerHolder.getBctTileController().getViewModel();
   }

   public BctOverviewTileViewModel getCapacityTestViewModel() {
      return this.tileControllerHolder.getCapacityTestTileController().getViewModel();
   }

   public BctOverviewTileViewModel getWinterStorageViewModel() {
      return this.tileControllerHolder.getWinterStorageTileController().getViewModel();
   }

   public BdButtonProperty getResetSavedDataButtonProperty() {
      return this.resetSavedDataButtonProperty;
   }

   public BdButtonProperty getReloadBbpDataButtonProperty() {
      return this.reloadBbpDataButtonProperty;
   }

   public BdButtonProperty getCreateServiceCaseButtonProperty() {
      return this.createServiceCaseButtonProperty;
   }

   public BdButtonProperty getUpdateServiceCaseButtonProperty() {
      return this.updateServiceCaseButtonProperty;
   }
}
