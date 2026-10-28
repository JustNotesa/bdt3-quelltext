/*
 *  Copyright 2021 Robert Bosch GmbH. All rights reserved.
 *
 *  This source code is copyright protected and proprietary
 *  to Robert Bosch GmbH. Only those rights that have been
 *  explicitly granted to you by Robert Bosch GmbH in written
 *  form may be exercised. All other rights remain with
 *  Robert Bosch GmbH.
 */
package com.bosch.ebike.diagnostic.bdp.ui.application.menu

import com.bosch.ebike.diagnostic.base.ui.control.BdTooltip
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon
import com.bosch.ebike.diagnostic.base.ui.control.starttile.StartTileProperty
import com.bosch.ebike.diagnostic.base.ui.control.starttile.TileState
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookAddress
import com.bosch.ebike.diagnostic.bdp.ui.application.menu.menubutton.BdMenuButton
import com.bosch.ebike.diagnostic.bdp.ui.application.menu.menubutton.BdMenuButtonFactory
import com.bosch.ebike.diagnostic.bdp.ui.application.menu.navigationpopup.NavigationMenuDropDownPopup
import com.bosch.ebike.diagnostic.bdp.ui.common.event.UserActionEvent
import com.bosch.ebike.diagnostic.bdp.ui.common.event.UserActionEventPublisher
import com.bosch.ebike.diagnostic.bdp.ui.common.event.type.MenuItem
import com.bosch.ebike.diagnostic.bdp.ui.common.service.AbstractUiService
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties.TxtProperties
import com.bosch.ebike.diagnostic.bdp.ui.view.startcenter.starttile.BctTileStateManager
import com.bosch.ebike.diagnostic.bdp.ui.view.startcenter.starttile.CloudServicesTileStateManager
import com.bosch.ebike.diagnostic.bdp.ui.view.startcenter.starttile.ConfigurationManagementTileStateManager
import com.bosch.ebike.diagnostic.bdp.ui.view.startcenter.starttile.DiagnosticTileStateManager
import com.bosch.ebike.diagnostic.bdp.ui.view.startcenter.starttile.ProductionTileStateManager
import com.bosch.ebike.diagnostic.bdp.ui.view.startcenter.starttile.ServiceReportsTileStateManager
import com.bosch.ebike.diagnostic.bdp.ui.view.ticketing.TicketingViewTexts
import com.bosch.ebike.diagnostic.common.bus.Bus
import com.bosch.ebike.diagnostic.common.bus.legacy.busFlow
import com.bosch.ebike.diagnostic.common.common.data.BikeGeneration
import com.bosch.ebike.diagnostic.domain.systemstate.SystemStateService
import com.bosch.ebike.diagnostic.domain.systemstate.context.Context
import com.bosch.ebike.diagnostic.feature.permissions.api.PermissionsService
import com.bosch.ebike.diagnostic.feature.permissions.api.data.Permission
import com.bosch.ebike.diagnostic.service.GenerationService
import javafx.beans.binding.Bindings
import javafx.beans.binding.BooleanBinding
import javafx.beans.binding.StringBinding
import javafx.beans.property.BooleanProperty
import javafx.beans.property.SimpleBooleanProperty
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton


/**
 * Create menu on start.
 */
@Singleton
class MenuModuleStarter @Inject constructor(
  private val publisher: UserActionEventPublisher,
  private val factory: BdMenuButtonFactory,
  private val propertiesFactory: BdPropertiesFactory,
  private val menu: Menu,
  private val diagnosticTileState: DiagnosticTileStateManager,
  private val bctTileState: BctTileStateManager,
  private val serviceTileStateProperty: ServiceReportsTileStateManager,
  private val productionTileState: ProductionTileStateManager,
  private val configurationManagementTileState: ConfigurationManagementTileStateManager,
  private val cloudServicesTileState: CloudServicesTileStateManager,
  private val navigationMenuDropDownPopup: NavigationMenuDropDownPopup,
  private val bus: Bus,
  private val generationService: GenerationService,
  private val permissionsService: PermissionsService,
  private val systemStateService: SystemStateService,
): AbstractUiService() {
  @Bundle(tag = "menu", prefix = "MenuModuleStarter")
  interface MenuTextProperties: TextProperties {
    // modifier req. by
    // BdPropertiesTest.searchForMissingOrEmptyProperties()
    fun diagnostic(): StringBinding
    fun diagnosticOverview(): StringBinding
    fun diagnosticProblem(): StringBinding
    fun diagnosticConfiguration(): StringBinding
    fun diagnosticSupportModi(): StringBinding
    fun cloud(): StringBinding
    fun oemConfiguration(): StringBinding
    fun production(): StringBinding
    fun mainNavigation(): StringBinding
    fun bikeHistory(): StringBinding
    fun bikeHistoryServiceInspection(): StringBinding
    fun digitalServiceBook(): StringBinding
    fun bikeHistoryClientReport(): StringBinding
    fun bikeHistoryServiceReport(): StringBinding
    fun bikeHistoryServiceReportManufacturer(): StringBinding
    fun systemIdConflict(): StringBinding
  }

  companion object {
    private const val PRODUCTION_ORDER = 10
    private const val DIAGNOSTIC_ORDER = 30
    private const val BIKE_HISTORY_ORDER = 40
    private const val OEM_CONFIGURATION_ORDER = 20
    private const val CLOUD_SERVICES_ORDER = 50
    private const val BCT_SVGICON_SCALINGFACTOR = 160.0
    private const val TICKETING_META_BUTTON_SORT_ORDER = 7
    private const val SP_TICKETING_META_BUTTON_SORT_ORDER = 8
    private const val HELP_META_BUTTON_SORT_ORDER = 10
    private const val SETTINGS_META_BUTTON_SORT_ORDER = 20
    private const val PROFILE_META_BUTTON_SORT_ORDER = 30
  }

  private val textProperties: MenuTextProperties = propertiesFactory.createTextProperties(
    MenuTextProperties::class.java)
  private val sharedTexts: TxtProperties = propertiesFactory.createTextProperties(TxtProperties::class.java)
  private val isIbd: BooleanProperty = SimpleBooleanProperty()
  private val isOem: BooleanProperty = SimpleBooleanProperty()
  private val isSp: BooleanProperty = SimpleBooleanProperty()
  private val isBes3BikeConnected: BooleanProperty = SimpleBooleanProperty()
  private val isAnyBikeConnected: BooleanProperty = SimpleBooleanProperty()
  private val isBctNavigationDomain: BooleanProperty = SimpleBooleanProperty()
  private val isIdConflictPresent: BooleanProperty = SimpleBooleanProperty()
  private val isInWorkerMode: BooleanProperty = SimpleBooleanProperty()
  private val isLoggedIn: BooleanProperty = SimpleBooleanProperty()

  private val mayUseSettings: BooleanProperty = SimpleBooleanProperty()
  private val mayViewServiceBook: BooleanProperty = SimpleBooleanProperty()
  private val mayViewComponentTests: BooleanProperty = SimpleBooleanProperty()
  private val mayViewSupportModes: BooleanProperty = SimpleBooleanProperty()
  private val mayUseProduction: BooleanProperty = SimpleBooleanProperty()
  private val mayUseConfigManagement: BooleanProperty = SimpleBooleanProperty()
  private val mayUseBikeConfiguration: BooleanProperty = SimpleBooleanProperty()
  private val mayUseServiceInspection: BooleanProperty = SimpleBooleanProperty()
  private val mayViewCustomerReport: BooleanProperty = SimpleBooleanProperty()
  private val mayViewDealerReport: BooleanProperty = SimpleBooleanProperty()
  private val mayViewManufacturerReport: BooleanProperty = SimpleBooleanProperty()
  private val mayUpdateServiceCase: BooleanProperty = SimpleBooleanProperty()

  override fun doInit() {
    publisher.registerForUserActionEvents { event: UserActionEvent ->
      if (event.clickedMenuButton == MenuItem.BCT) {
        isBctNavigationDomain.set(true)
      } else if (event.clickedMenuButton == MenuItem.HOME) { //Only way to leave BCT domain is via home screen.
        isBctNavigationDomain.set(false)
      }
    }
    generationService.generation.onEach {
      withContext(javaFx) {
        isBes3BikeConnected.value = it == BikeGeneration.BES3
        isAnyBikeConnected.value = it == BikeGeneration.BES2 || it == BikeGeneration.BES3
      }
    }.launchIn(scope)
    bus
      .busFlow(ServiceBookAddress.DataPoints.IdConflict)
      .onEach { withContext(javaFx) { isIdConflictPresent.value = it == true } }
      .launchIn(scope)
    permissionsService
      .hasPermission(Permission.GENERAL_SETTINGS)
      .onEach { withContext(javaFx) { mayUseSettings.value = it } }
      .launchIn(scope)
    permissionsService
      .hasPermission(Permission.SERVICE_DIGITAL_SERVICE_BOOK_VIEW)
      .onEach { withContext(javaFx) { mayViewServiceBook.value = it } }
      .launchIn(scope)
    permissionsService
      .hasPermission(Permission.SERVICE_COMPONENT_TEST)
      .onEach { withContext(javaFx) { mayViewComponentTests.value = it } }
      .launchIn(scope)
    permissionsService
      .hasPermission(Permission.SERVICE_SUPPORT_MODES)
      .onEach { withContext(javaFx) { mayViewSupportModes.value = it } }
      .launchIn(scope)
    permissionsService
      .hasPermission(Permission.PRODUCTION_PRODUCE_BIKE)
      .onEach { withContext(javaFx) { mayUseProduction.value = it } }
      .launchIn(scope)
    permissionsService
      .hasPermission(Permission.PRODUCTION_CONFIGURATION_MANAGEMENT)
      .onEach { withContext(javaFx) { mayUseConfigManagement.value = it } }
      .launchIn(scope)
    permissionsService
      .hasPermission(Permission.SERVICE_BIKE_CONFIGURATION)
      .onEach { withContext(javaFx) { mayUseBikeConfiguration.value = it } }
      .launchIn(scope)
    permissionsService
      .hasPermission(Permission.SERVICE_CUSTOMER_REPORT)
      .onEach { withContext(javaFx) { mayViewCustomerReport.value = it } }
      .launchIn(scope)
    permissionsService
      .hasPermission(Permission.SERVICE_DEALER_REPORT)
      .onEach { withContext(javaFx) { mayViewDealerReport.value = it } }
      .launchIn(scope)
    permissionsService
      .hasPermission(Permission.SERVICE_MANUFACTURER_REPORT)
      .onEach { mayViewManufacturerReport.value = it }
      .launchIn(scope)
    permissionsService
      .hasPermission(Permission.SERVICE_SERVICE_INSPECTION)
      .onEach { withContext(javaFx) { mayUseServiceInspection.value = it } }
      .launchIn(scope)
    permissionsService
      .hasPermission(Permission.SERVICE_SERVICE_CASE_UPDATE)
      .onEach { withContext(javaFx) { mayUpdateServiceCase.value = it } }
      .launchIn(scope)

    systemStateService.isLoggedIn.onEach { withContext(javaFx) { isLoggedIn.value = it } }.launchIn(scope)
    systemStateService.isInOemWorkerMode.onEach { withContext(javaFx) { isInWorkerMode.value = it } }.launchIn(scope)
    systemStateService.currentContext.onEach { context ->
      withContext(javaFx) {
        isIbd.set(context == Context.IBD)
        isOem.set(context == Context.OEM)
        isSp.set(context == Context.SP)
      }
    }.launchIn(scope)

    scope.launch(javaFx) {
      createHomeNavigationItemAndAddToMenu()
      createMinimizedNavigationItemAndSetToMenu()
      createProductionMenuAndAddToMenu()
      createConfigurationManagementMenuAndAddToMenu()
      createCloudServiceMenuAndAddToMenu()
      createDiagnosticMenuAndAddToMenu()
      createServiceMenuAndAddToMenu()
      createBctMenuAndAddToMenu()
      createTicketingMetaMenu()
      createSpTicketingMetaMenu()
      createHelpMetaMenu()
      createSettingsMetaMenu()
      createProfileMetaMenu()
    }
  }

  private fun createBctMenuAndAddToMenu() {
    val bctVisibleBooleanBinding = bctTileState.startTileProperty
      .tileStateProperty()
      .isNotEqualTo(TileState.INVISIBLE)
      .and(bctTileState.startTileProperty.tileStateProperty().isNotEqualTo(TileState.ANALYZE_BCT_CONNECTION_PROBLEM))
      .and(isBctNavigationDomain)
    val btcMenu = factory.createButton(MenuItem.BCT, 0, ApplicationMenuView.BTN_BCT, BdIcon.BCT_SYMBOL,
      sharedTexts.bct(), bctVisibleBooleanBinding)
    menu.addNavigationItem(btcMenu)
  }

  private fun createHomeNavigationItemAndAddToMenu() {
    val homeButton = factory.createButton(MenuItem.HOME, 0, ApplicationMenuView.BTN_HOME, BdIcon.HOME, null, null)
    menu.addHomeNavigationItem(homeButton)
  }

  private fun createMinimizedNavigationItemAndSetToMenu() {
    val minimizedMenuButton = factory.createButton(null, null, 0, ApplicationMenuView.BTN_MAIN_NAVIGATION,
      BdIcon.GRID_VIEW, textProperties.mainNavigation(), isBctNavigationDomain.not())
    navigationMenuDropDownPopup.setRootMenuButton(minimizedMenuButton)
    val navigationMenuDropDownButtons = mainNavigationPopupEntries
    navigationMenuDropDownPopup.setMenuButtons(navigationMenuDropDownButtons)
    menu.setMinimizedNavigationItem(minimizedMenuButton)
    menu.setMinimizedDropdownItems(navigationMenuDropDownButtons)
  }

  private val mainNavigationPopupEntries: List<BdMenuButton>
    get() = listOf(
      createProductionMenu(),
      createConfigurationMenu(),
      createCloudServiceMenu(),
      createDiagnosticMenu(),
      createServiceMenu(),
    )

  private fun createProductionMenuAndAddToMenu() {
    menu.addNavigationItem(createProductionMenu())
  }

  private fun createProductionMenu(): BdMenuButton {
    return factory.createButton(MenuItem.PRODUCTION, PRODUCTION_ORDER, ApplicationMenuView.BTN_PRODUCTION,
      BdIcon.INDUSTRY, textProperties.production(), createTileVisibilityBinding(productionTileState.startTileProperty)
      .and(mayUseProduction)
      .and(isBctNavigationDomain.not()))
  }

  private fun createConfigurationManagementMenuAndAddToMenu() {
    val menuButton = createConfigurationMenu()
    menu.addNavigationItem(menuButton)
  }

  private fun createConfigurationMenu(): BdMenuButton {
    return factory.createButton(MenuItem.OEM_CONFIGURATION, OEM_CONFIGURATION_ORDER,
      ApplicationMenuView.BTN_OEM_CONFIGURATION, BdIcon.DIRECTORY, textProperties.oemConfiguration(),
      createTileVisibilityBinding(configurationManagementTileState.startTileProperty)
        .and(mayUseConfigManagement)
        .and(isBctNavigationDomain.not())
        .and(isInWorkerMode.not()))
  }

  private fun createTileVisibilityBinding(tileStateProperty: StartTileProperty): BooleanBinding {
    return Bindings.createBooleanBinding({ tileStateProperty.tileState in listOf(TileState.VISIBLE, TileState.LOGIN) },
      tileStateProperty.tileStateProperty())
  }

  private fun createCloudServiceMenuAndAddToMenu() {
    menu.addNavigationItem(createCloudServiceMenu())
  }

  private fun createCloudServiceMenu(): BdMenuButton {
    return factory.createButton(MenuItem.CLOUD_SERVICES, CLOUD_SERVICES_ORDER, ApplicationMenuView.BTN_CLOUD_SERVICES,
      BdIcon.CLOUD, textProperties.cloud(), cloudServicesTileState.startTileProperty
      .tileStateProperty()
      .isEqualTo(TileState.VISIBLE)
      .and(isBctNavigationDomain.not()))
  }

  private fun createDiagnosticMenuAndAddToMenu() {
    menu.addNavigationItem(createDiagnosticMenu())
  }

  private fun createDiagnosticMenu(): BdMenuButton {
    val overviewButton = factory.createSubNavigationMenuButton(MenuItem.DIAGNOSTIC_OVERVIEW,
      ApplicationMenuView.BTN_DIAGNOSTIC_OVERVIEW, textProperties.diagnosticOverview())
    val problemButton = factory.createSubNavigationMenuButton(MenuItem.DIAGNOSTIC_PROBLEM,
      ApplicationMenuView.BTN_TROUBLESHOOT, textProperties.diagnosticProblem())
    val configurationButton = factory.createSubNavigationMenuButton(MenuItem.CONFIGURATION,
      ApplicationMenuView.BTN_CONFIGURATION, textProperties.diagnosticConfiguration())
    val supportModiButton = factory.createSubNavigationMenuButton(MenuItem.ASSIST_MODES,
      ApplicationMenuView.BTN_ASSIST_MODES, textProperties.diagnosticSupportModi())
    val disable = diagnosticTileState.startTileProperty.tileStateProperty().isNotEqualTo(TileState.VISIBLE)
    problemButton.disableProperty().bind(disable)
    configurationButton.disableProperty().bind(disable.or(isInWorkerMode).or(isIbd.and(isLoggedIn.not())))
    supportModiButton
      .disableProperty()
      .bind(
        disable.or(isIbd.and(isLoggedIn.not())).or(isOem.and(isLoggedIn.not()))) // need ibd/oem offline when visible.

    val subItems = listOf(overviewButton, problemButton, configurationButton, supportModiButton)
    val button = factory.createButton(MenuItem.DIAGNOSTIC, subItems, DIAGNOSTIC_ORDER,
      ApplicationMenuView.BTN_DIAGNOSTIC, BdIcon.HEALTH, textProperties.diagnostic(),
      createTileVisibilityBinding(diagnosticTileState.startTileProperty))

    problemButton.visibleProperty().bind(mayViewComponentTests)
    problemButton.managedProperty().bind(problemButton.visibleProperty())
    supportModiButton.visibleProperty().bind(mayViewSupportModes)
    supportModiButton.managedProperty().bind(supportModiButton.visibleProperty())
    configurationButton.visibleProperty().bind(mayUseBikeConfiguration)
    configurationButton.managedProperty().bind(configurationButton.visibleProperty())

    return button
  }

  private fun createServiceMenuAndAddToMenu() {
    val menuButton = createServiceMenu()
    menu.addNavigationItem(menuButton)
  }

  /*
   *    │ Role         │ ServiceInspection │ Service book │ Customer report │ Dealer report │ Manufacturer report
   *    ├─────────────────────────────────────────────────────────────────────────────────────────────────────────┤
   *    │ IBD_OFFLINE  │ disabled          │ disabled     │ enabled         │ enabled       │ invisible
   *    │ IBD (online) │ enabled           │ enabled      │ enabled         │ enabled       │ invisible
   *    │ OEM admin    │ enabled           │ invisible    │ enabled         │ invisible     │ enabled
   *    │ OEM worker   │ disabled          │ invisible    │ disabled        │ invisible     │ enabled
   *    │ SP (online)  │ enabled           │ invisible    │ invisible       │ invisible     │ enabled
   */
  private fun createServiceMenu(): BdMenuButton {
    val serviceInspectionButton = factory.createSubNavigationMenuButton(MenuItem.SERVICE_INSPECTION,
      ApplicationMenuView.BTN_SERVICE_INSPECTION, textProperties.bikeHistoryServiceInspection())

    val digitalServiceBookButton = factory.createSubNavigationMenuButton(MenuItem.SERVICE_BOOK,
      ApplicationMenuView.BTN_SERVICE_BOOK, textProperties.digitalServiceBook())

    ListenerHandle.createReadableFor(isIdConflictPresent) { idIdConflict ->
      if (idIdConflict) {
        digitalServiceBookButton.deactivationTextProperty().bind(textProperties.systemIdConflict())
      } else {
        digitalServiceBookButton.deactivationTextProperty().unbind()
        digitalServiceBookButton.deactivationTextProperty().set(null)
      }
    }.readAndSubscribe()

    val customerReportButton = factory.createSubNavigationMenuButton(MenuItem.REPORT_CUSTOMER,
      ApplicationMenuView.BTN_CLIENT_REPORT, textProperties.bikeHistoryClientReport())
    val dealerReportButton = factory.createSubNavigationMenuButton(MenuItem.REPORT_DEALER,
      ApplicationMenuView.BTN_DEALER_REPORT, textProperties.bikeHistoryServiceReport())
    val manufacturerReportButton = factory.createSubNavigationMenuButton(MenuItem.REPORT_MANUFACTURER,
      ApplicationMenuView.BTN_MANUFACTURER_REPORT, textProperties.bikeHistoryServiceReportManufacturer())

    digitalServiceBookButton.disableProperty().bind(isIbd.not().or(isLoggedIn.not()).or(isBes3BikeConnected.not()))
    serviceInspectionButton
      .disableProperty()
      .bind(isAnyBikeConnected.not().or(isLoggedIn.not().and(isIbd)).or(isInWorkerMode))

    val subMenuButtons = listOf(serviceInspectionButton, digitalServiceBookButton, customerReportButton,
      dealerReportButton, manufacturerReportButton)

    val btnBikeHistory = factory.createButton(MenuItem.SERVICE_AND_REPORTS, subMenuButtons, BIKE_HISTORY_ORDER,
      ApplicationMenuView.BTN_SERVICE_AND_REPORTS, BdIcon.WRENCH, textProperties.bikeHistory(),
      createTileVisibilityBinding(serviceTileStateProperty.startTileProperty))

    customerReportButton.visibleProperty().bind(mayViewCustomerReport)
    customerReportButton.managedProperty().bind(customerReportButton.visibleProperty())
    customerReportButton.disableProperty().bind(isAnyBikeConnected.not().or(isOem.and(isInWorkerMode)))

    dealerReportButton.visibleProperty().bind(mayViewDealerReport)
    dealerReportButton.managedProperty().bind(dealerReportButton.visibleProperty())
    dealerReportButton.disableProperty().bind(isAnyBikeConnected.not().or(isOem.and(isInWorkerMode)))

    manufacturerReportButton.visibleProperty().bind(mayViewManufacturerReport)
    manufacturerReportButton.managedProperty().bind(manufacturerReportButton.visibleProperty())
    manufacturerReportButton.disableProperty().bind(isAnyBikeConnected.not())

    digitalServiceBookButton.visibleProperty().bind(mayViewServiceBook)
    digitalServiceBookButton.managedProperty().bind(digitalServiceBookButton.visibleProperty())

    serviceInspectionButton.visibleProperty().bind(mayUseServiceInspection)
    serviceInspectionButton.managedProperty().bind(serviceInspectionButton.visibleProperty())

    return btnBikeHistory
  }

  private fun createTicketingMetaMenu() {
    val metaMenuButton = factory.createButton(MenuItem.TICKETING, TICKETING_META_BUTTON_SORT_ORDER,
      ApplicationMenuView.BTN_TICKETING, BdIcon.MECHANIC, null, isIbd)
    createTicketingMetaMenuTooltip(metaMenuButton)
    menu.addMetaNavigationItem(metaMenuButton)
  }

  private fun createTicketingMetaMenuTooltip(metaMenuButton: BdMenuButton) {
    val ticketingTexts = propertiesFactory.createTextProperties(TicketingViewTexts::class.java)
    val tooltip = BdTooltip()
    tooltip.install(metaMenuButton)
    tooltip.textProperty().bind(ticketingTexts.headlineBoschServices())
  }

  private fun createSpTicketingMetaMenu() {
    val metaMenuButton = factory.createButton(MenuItem.SP_TICKETING, SP_TICKETING_META_BUTTON_SORT_ORDER,
      ApplicationMenuView.BTN_SP_TICKETING, BdIcon.DOCUMENT_EDIT, null, isSp.and(mayUpdateServiceCase))
    createSpTicketingMetaMenuTooltip(metaMenuButton)
    menu.addMetaNavigationItem(metaMenuButton)
  }

  private fun createSpTicketingMetaMenuTooltip(metaMenuButton: BdMenuButton) {
    val tooltip = BdTooltip()
    tooltip.install(metaMenuButton)
    tooltip.textProperty().bind(sharedTexts.editServiceCase())
  }

  private fun createHelpMetaMenu() {
    val metaMenuButton = factory.createButton(MenuItem.HELP, HELP_META_BUTTON_SORT_ORDER, ApplicationMenuView.BTN_HELP,
      BdIcon.QUESTION_FRAME, null, null)
    menu.addMetaNavigationItem(metaMenuButton)
  }

  private fun createSettingsMetaMenu() {
    val metaMenuButton = factory.createButton(MenuItem.SETTINGS, SETTINGS_META_BUTTON_SORT_ORDER,
      ApplicationMenuView.BTN_SETTINGS, BdIcon.SETTINGS, null,
      Bindings.and(mayUseSettings, Bindings.not(isInWorkerMode)))
    menu.addMetaNavigationItem(metaMenuButton)
  }

  private fun createProfileMetaMenu() {
    val metaMenuButton = factory.createButton(MenuItem.PROFILE, PROFILE_META_BUTTON_SORT_ORDER,
      ApplicationMenuView.BTN_PROFILE, BdIcon.MY_BRAND_FRAME, null, null)
    menu.addMetaNavigationItem(metaMenuButton)
  }
}