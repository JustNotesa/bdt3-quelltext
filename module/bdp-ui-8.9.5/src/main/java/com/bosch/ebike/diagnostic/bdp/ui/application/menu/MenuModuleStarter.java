package com.bosch.ebike.diagnostic.bdp.ui.application.menu;

import com.bosch.ebike.diagnostic.base.ui.control.BdTooltip;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.starttile.StartTileProperty;
import com.bosch.ebike.diagnostic.base.ui.control.starttile.TileState;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookAddress.DataPoints.IdConflict;
import com.bosch.ebike.diagnostic.bdp.ui.application.menu.menubutton.BdMenuButton;
import com.bosch.ebike.diagnostic.bdp.ui.application.menu.menubutton.BdMenuButtonFactory;
import com.bosch.ebike.diagnostic.bdp.ui.application.menu.navigationpopup.NavigationMenuDropDownPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.event.UserActionEvent;
import com.bosch.ebike.diagnostic.bdp.ui.common.event.UserActionEventPublisher;
import com.bosch.ebike.diagnostic.bdp.ui.common.event.type.MenuItem;
import com.bosch.ebike.diagnostic.bdp.ui.common.service.AbstractUiService;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties.TxtProperties;
import com.bosch.ebike.diagnostic.bdp.ui.view.startcenter.starttile.BctTileStateManager;
import com.bosch.ebike.diagnostic.bdp.ui.view.startcenter.starttile.CloudServicesTileStateManager;
import com.bosch.ebike.diagnostic.bdp.ui.view.startcenter.starttile.ConfigurationManagementTileStateManager;
import com.bosch.ebike.diagnostic.bdp.ui.view.startcenter.starttile.DiagnosticTileStateManager;
import com.bosch.ebike.diagnostic.bdp.ui.view.startcenter.starttile.ProductionTileStateManager;
import com.bosch.ebike.diagnostic.bdp.ui.view.startcenter.starttile.ServiceReportsTileStateManager;
import com.bosch.ebike.diagnostic.bdp.ui.view.ticketing.TicketingViewTexts;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.bus.legacy.BusFlowKt;
import com.bosch.ebike.diagnostic.common.common.data.BikeGeneration;
import com.bosch.ebike.diagnostic.domain.systemstate.SystemStateService;
import com.bosch.ebike.diagnostic.domain.systemstate.context.Context;
import com.bosch.ebike.diagnostic.feature.permissions.api.PermissionsService;
import com.bosch.ebike.diagnostic.feature.permissions.api.data.Permission;
import com.bosch.ebike.diagnostic.service.GenerationService;
import java.util.List;
import javafx.beans.Observable;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 [2\u00020\u0001:\u0002[\\B\u007f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u0012\u0006\u0010\u001c\u001a\u00020\u001d\u0012\u0006\u0010\u001e\u001a\u00020\u001f\u00a2\u0006\u0002\u0010 J\b\u0010@\u001a\u00020AH\u0002J\b\u0010B\u001a\u00020-H\u0002J\b\u0010C\u001a\u00020AH\u0002J\b\u0010D\u001a\u00020AH\u0002J\b\u0010E\u001a\u00020-H\u0002J\b\u0010F\u001a\u00020-H\u0002J\b\u0010G\u001a\u00020AH\u0002J\b\u0010H\u001a\u00020AH\u0002J\b\u0010I\u001a\u00020AH\u0002J\b\u0010J\u001a\u00020AH\u0002J\b\u0010K\u001a\u00020-H\u0002J\b\u0010L\u001a\u00020AH\u0002J\b\u0010M\u001a\u00020AH\u0002J\b\u0010N\u001a\u00020-H\u0002J\b\u0010O\u001a\u00020AH\u0002J\b\u0010P\u001a\u00020AH\u0002J\b\u0010Q\u001a\u00020AH\u0002J\u0010\u0010R\u001a\u00020A2\u0006\u0010S\u001a\u00020-H\u0002J\b\u0010T\u001a\u00020AH\u0002J\u0010\u0010U\u001a\u00020A2\u0006\u0010S\u001a\u00020-H\u0002J\u0010\u0010V\u001a\u00020W2\u0006\u0010X\u001a\u00020YH\u0002J\b\u0010Z\u001a\u00020AH\u0014R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\"X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\"X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\"X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\"X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\"X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\"X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\"X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\"X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020-0,8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b.\u0010/R\u000e\u00100\u001a\u00020\"X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\"X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\"X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\"X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\"X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\"X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\"X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\"X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\"X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\"X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\"X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\"X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020=X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020?X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006]",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/application/menu/MenuModuleStarter;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/service/AbstractUiService;",
         "publisher",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/event/UserActionEventPublisher;",
         "factory",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/application/menu/menubutton/BdMenuButtonFactory;",
         "propertiesFactory",
         "Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;",
         "menu",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/application/menu/Menu;",
         "diagnosticTileState",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/startcenter/starttile/DiagnosticTileStateManager;",
         "bctTileState",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/startcenter/starttile/BctTileStateManager;",
         "serviceTileStateProperty",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/startcenter/starttile/ServiceReportsTileStateManager;",
         "productionTileState",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/startcenter/starttile/ProductionTileStateManager;",
         "configurationManagementTileState",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/startcenter/starttile/ConfigurationManagementTileStateManager;",
         "cloudServicesTileState",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/startcenter/starttile/CloudServicesTileStateManager;",
         "navigationMenuDropDownPopup",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/application/menu/navigationpopup/NavigationMenuDropDownPopup;",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "generationService",
         "Lcom/bosch/ebike/diagnostic/service/GenerationService;",
         "permissionsService",
         "Lcom/bosch/ebike/diagnostic/feature/permissions/api/PermissionsService;",
         "systemStateService",
         "Lcom/bosch/ebike/diagnostic/domain/systemstate/SystemStateService;",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/common/event/UserActionEventPublisher;Lcom/bosch/ebike/diagnostic/bdp/ui/application/menu/menubutton/BdMenuButtonFactory;Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;Lcom/bosch/ebike/diagnostic/bdp/ui/application/menu/Menu;Lcom/bosch/ebike/diagnostic/bdp/ui/view/startcenter/starttile/DiagnosticTileStateManager;Lcom/bosch/ebike/diagnostic/bdp/ui/view/startcenter/starttile/BctTileStateManager;Lcom/bosch/ebike/diagnostic/bdp/ui/view/startcenter/starttile/ServiceReportsTileStateManager;Lcom/bosch/ebike/diagnostic/bdp/ui/view/startcenter/starttile/ProductionTileStateManager;Lcom/bosch/ebike/diagnostic/bdp/ui/view/startcenter/starttile/ConfigurationManagementTileStateManager;Lcom/bosch/ebike/diagnostic/bdp/ui/view/startcenter/starttile/CloudServicesTileStateManager;Lcom/bosch/ebike/diagnostic/bdp/ui/application/menu/navigationpopup/NavigationMenuDropDownPopup;Lcom/bosch/ebike/diagnostic/common/bus/Bus;Lcom/bosch/ebike/diagnostic/service/GenerationService;Lcom/bosch/ebike/diagnostic/feature/permissions/api/PermissionsService;Lcom/bosch/ebike/diagnostic/domain/systemstate/SystemStateService;)V",
         "isAnyBikeConnected",
         "Ljavafx/beans/property/BooleanProperty;",
         "isBctNavigationDomain",
         "isBes3BikeConnected",
         "isIbd",
         "isIdConflictPresent",
         "isInWorkerMode",
         "isLoggedIn",
         "isOem",
         "isSp",
         "mainNavigationPopupEntries",
         "",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/application/menu/menubutton/BdMenuButton;",
         "getMainNavigationPopupEntries",
         "()Ljava/util/List;",
         "mayUpdateServiceCase",
         "mayUseBikeConfiguration",
         "mayUseConfigManagement",
         "mayUseProduction",
         "mayUseServiceInspection",
         "mayUseSettings",
         "mayViewComponentTests",
         "mayViewCustomerReport",
         "mayViewDealerReport",
         "mayViewManufacturerReport",
         "mayViewServiceBook",
         "mayViewSupportModes",
         "sharedTexts",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$TxtProperties;",
         "textProperties",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/application/menu/MenuModuleStarter$MenuTextProperties;",
         "createBctMenuAndAddToMenu",
         "",
         "createCloudServiceMenu",
         "createCloudServiceMenuAndAddToMenu",
         "createConfigurationManagementMenuAndAddToMenu",
         "createConfigurationMenu",
         "createDiagnosticMenu",
         "createDiagnosticMenuAndAddToMenu",
         "createHelpMetaMenu",
         "createHomeNavigationItemAndAddToMenu",
         "createMinimizedNavigationItemAndSetToMenu",
         "createProductionMenu",
         "createProductionMenuAndAddToMenu",
         "createProfileMetaMenu",
         "createServiceMenu",
         "createServiceMenuAndAddToMenu",
         "createSettingsMetaMenu",
         "createSpTicketingMetaMenu",
         "createSpTicketingMetaMenuTooltip",
         "metaMenuButton",
         "createTicketingMetaMenu",
         "createTicketingMetaMenuTooltip",
         "createTileVisibilityBinding",
         "Ljavafx/beans/binding/BooleanBinding;",
         "tileStateProperty",
         "Lcom/bosch/ebike/diagnostic/base/ui/control/starttile/StartTileProperty;",
         "doInit",
         "Companion",
         "MenuTextProperties",
         "bdp-ui"
   }
)
public final class MenuModuleStarter extends AbstractUiService {
   @NotNull
   public static final MenuModuleStarter.Companion Companion = new MenuModuleStarter.Companion(null);
   @NotNull
   private final UserActionEventPublisher publisher;
   @NotNull
   private final BdMenuButtonFactory factory;
   @NotNull
   private final BdPropertiesFactory propertiesFactory;
   @NotNull
   private final Menu menu;
   @NotNull
   private final DiagnosticTileStateManager diagnosticTileState;
   @NotNull
   private final BctTileStateManager bctTileState;
   @NotNull
   private final ServiceReportsTileStateManager serviceTileStateProperty;
   @NotNull
   private final ProductionTileStateManager productionTileState;
   @NotNull
   private final ConfigurationManagementTileStateManager configurationManagementTileState;
   @NotNull
   private final CloudServicesTileStateManager cloudServicesTileState;
   @NotNull
   private final NavigationMenuDropDownPopup navigationMenuDropDownPopup;
   @NotNull
   private final Bus bus;
   @NotNull
   private final GenerationService generationService;
   @NotNull
   private final PermissionsService permissionsService;
   @NotNull
   private final SystemStateService systemStateService;
   @NotNull
   private final MenuModuleStarter.MenuTextProperties textProperties;
   @NotNull
   private final TxtProperties sharedTexts;
   @NotNull
   private final BooleanProperty isIbd;
   @NotNull
   private final BooleanProperty isOem;
   @NotNull
   private final BooleanProperty isSp;
   @NotNull
   private final BooleanProperty isBes3BikeConnected;
   @NotNull
   private final BooleanProperty isAnyBikeConnected;
   @NotNull
   private final BooleanProperty isBctNavigationDomain;
   @NotNull
   private final BooleanProperty isIdConflictPresent;
   @NotNull
   private final BooleanProperty isInWorkerMode;
   @NotNull
   private final BooleanProperty isLoggedIn;
   @NotNull
   private final BooleanProperty mayUseSettings;
   @NotNull
   private final BooleanProperty mayViewServiceBook;
   @NotNull
   private final BooleanProperty mayViewComponentTests;
   @NotNull
   private final BooleanProperty mayViewSupportModes;
   @NotNull
   private final BooleanProperty mayUseProduction;
   @NotNull
   private final BooleanProperty mayUseConfigManagement;
   @NotNull
   private final BooleanProperty mayUseBikeConfiguration;
   @NotNull
   private final BooleanProperty mayUseServiceInspection;
   @NotNull
   private final BooleanProperty mayViewCustomerReport;
   @NotNull
   private final BooleanProperty mayViewDealerReport;
   @NotNull
   private final BooleanProperty mayViewManufacturerReport;
   @NotNull
   private final BooleanProperty mayUpdateServiceCase;
   private static final int PRODUCTION_ORDER = 10;
   private static final int DIAGNOSTIC_ORDER = 30;
   private static final int BIKE_HISTORY_ORDER = 40;
   private static final int OEM_CONFIGURATION_ORDER = 20;
   private static final int CLOUD_SERVICES_ORDER = 50;
   private static final double BCT_SVGICON_SCALINGFACTOR = 160.0;
   private static final int TICKETING_META_BUTTON_SORT_ORDER = 7;
   private static final int SP_TICKETING_META_BUTTON_SORT_ORDER = 8;
   private static final int HELP_META_BUTTON_SORT_ORDER = 10;
   private static final int SETTINGS_META_BUTTON_SORT_ORDER = 20;
   private static final int PROFILE_META_BUTTON_SORT_ORDER = 30;

   @Inject
   public MenuModuleStarter(
      @NotNull UserActionEventPublisher publisher,
      @NotNull BdMenuButtonFactory factory,
      @NotNull BdPropertiesFactory propertiesFactory,
      @NotNull Menu menu,
      @NotNull DiagnosticTileStateManager diagnosticTileState,
      @NotNull BctTileStateManager bctTileState,
      @NotNull ServiceReportsTileStateManager serviceTileStateProperty,
      @NotNull ProductionTileStateManager productionTileState,
      @NotNull ConfigurationManagementTileStateManager configurationManagementTileState,
      @NotNull CloudServicesTileStateManager cloudServicesTileState,
      @NotNull NavigationMenuDropDownPopup navigationMenuDropDownPopup,
      @NotNull Bus bus,
      @NotNull GenerationService generationService,
      @NotNull PermissionsService permissionsService,
      @NotNull SystemStateService systemStateService
   ) {
      super(null, 1, null);
      Intrinsics.checkNotNullParameter(publisher, "publisher");
      Intrinsics.checkNotNullParameter(factory, "factory");
      Intrinsics.checkNotNullParameter(propertiesFactory, "propertiesFactory");
      Intrinsics.checkNotNullParameter(menu, "menu");
      Intrinsics.checkNotNullParameter(diagnosticTileState, "diagnosticTileState");
      Intrinsics.checkNotNullParameter(bctTileState, "bctTileState");
      Intrinsics.checkNotNullParameter(serviceTileStateProperty, "serviceTileStateProperty");
      Intrinsics.checkNotNullParameter(productionTileState, "productionTileState");
      Intrinsics.checkNotNullParameter(configurationManagementTileState, "configurationManagementTileState");
      Intrinsics.checkNotNullParameter(cloudServicesTileState, "cloudServicesTileState");
      Intrinsics.checkNotNullParameter(navigationMenuDropDownPopup, "navigationMenuDropDownPopup");
      Intrinsics.checkNotNullParameter(bus, "bus");
      Intrinsics.checkNotNullParameter(generationService, "generationService");
      Intrinsics.checkNotNullParameter(permissionsService, "permissionsService");
      Intrinsics.checkNotNullParameter(systemStateService, "systemStateService");
      this.publisher = publisher;
      this.factory = factory;
      this.propertiesFactory = propertiesFactory;
      this.menu = menu;
      this.diagnosticTileState = diagnosticTileState;
      this.bctTileState = bctTileState;
      this.serviceTileStateProperty = serviceTileStateProperty;
      this.productionTileState = productionTileState;
      this.configurationManagementTileState = configurationManagementTileState;
      this.cloudServicesTileState = cloudServicesTileState;
      this.navigationMenuDropDownPopup = navigationMenuDropDownPopup;
      this.bus = bus;
      this.generationService = generationService;
      this.permissionsService = permissionsService;
      this.systemStateService = systemStateService;
      TextProperties createdProperties = this.propertiesFactory.createTextProperties(MenuModuleStarter.MenuTextProperties.class);
      Intrinsics.checkNotNullExpressionValue(createdProperties, "propertiesFactory.create\u2026xtProperties::class.java)");
      this.textProperties = (MenuModuleStarter.MenuTextProperties)createdProperties;
      createdProperties = this.propertiesFactory.createTextProperties(TxtProperties.class);
      Intrinsics.checkNotNullExpressionValue(createdProperties, "propertiesFactory.create\u2026xtProperties::class.java)");
      this.sharedTexts = (TxtProperties)createdProperties;
      this.isIbd = new SimpleBooleanProperty();
      this.isOem = new SimpleBooleanProperty();
      this.isSp = new SimpleBooleanProperty();
      this.isBes3BikeConnected = new SimpleBooleanProperty();
      this.isAnyBikeConnected = new SimpleBooleanProperty();
      this.isBctNavigationDomain = new SimpleBooleanProperty();
      this.isIdConflictPresent = new SimpleBooleanProperty();
      this.isInWorkerMode = new SimpleBooleanProperty();
      this.isLoggedIn = new SimpleBooleanProperty();
      this.mayUseSettings = new SimpleBooleanProperty();
      this.mayViewServiceBook = new SimpleBooleanProperty();
      this.mayViewComponentTests = new SimpleBooleanProperty();
      this.mayViewSupportModes = new SimpleBooleanProperty();
      this.mayUseProduction = new SimpleBooleanProperty();
      this.mayUseConfigManagement = new SimpleBooleanProperty();
      this.mayUseBikeConfiguration = new SimpleBooleanProperty();
      this.mayUseServiceInspection = new SimpleBooleanProperty();
      this.mayViewCustomerReport = new SimpleBooleanProperty();
      this.mayViewDealerReport = new SimpleBooleanProperty();
      this.mayViewManufacturerReport = new SimpleBooleanProperty();
      this.mayUpdateServiceCase = new SimpleBooleanProperty();
   }

   @Override
   protected void doInit() {
      this.publisher.registerForUserActionEvents((UserActionEvent event) -> MenuModuleStarter.doInit$lambda$0(this, event));
      FlowKt.launchIn(FlowKt.onEach(this.generationService.getGeneration(), new MenuModuleStarter.doInit$2(this, null)), this.getScope());
      FlowKt.launchIn(FlowKt.onEach(BusFlowKt.busFlow(this.bus, IdConflict.INSTANCE), new MenuModuleStarter.doInit$3(this, null)), this.getScope());
      FlowKt.launchIn(
         FlowKt.onEach(this.permissionsService.hasPermission(Permission.GENERAL_SETTINGS), new MenuModuleStarter.doInit$4(this, null)), this.getScope()
      );
      FlowKt.launchIn(
         FlowKt.onEach(this.permissionsService.hasPermission(Permission.SERVICE_DIGITAL_SERVICE_BOOK_VIEW), new MenuModuleStarter.doInit$5(this, null)),
         this.getScope()
      );
      FlowKt.launchIn(
         FlowKt.onEach(this.permissionsService.hasPermission(Permission.SERVICE_COMPONENT_TEST), new MenuModuleStarter.doInit$6(this, null)), this.getScope()
      );
      FlowKt.launchIn(
         FlowKt.onEach(this.permissionsService.hasPermission(Permission.SERVICE_SUPPORT_MODES), new MenuModuleStarter.doInit$7(this, null)), this.getScope()
      );
      FlowKt.launchIn(
         FlowKt.onEach(this.permissionsService.hasPermission(Permission.PRODUCTION_PRODUCE_BIKE), new MenuModuleStarter.doInit$8(this, null)), this.getScope()
      );
      FlowKt.launchIn(
         FlowKt.onEach(this.permissionsService.hasPermission(Permission.PRODUCTION_CONFIGURATION_MANAGEMENT), new MenuModuleStarter.doInit$9(this, null)),
         this.getScope()
      );
      FlowKt.launchIn(
         FlowKt.onEach(this.permissionsService.hasPermission(Permission.SERVICE_BIKE_CONFIGURATION), new MenuModuleStarter.doInit$10(this, null)),
         this.getScope()
      );
      FlowKt.launchIn(
         FlowKt.onEach(this.permissionsService.hasPermission(Permission.SERVICE_CUSTOMER_REPORT), new MenuModuleStarter.doInit$11(this, null)), this.getScope()
      );
      FlowKt.launchIn(
         FlowKt.onEach(this.permissionsService.hasPermission(Permission.SERVICE_DEALER_REPORT), new MenuModuleStarter.doInit$12(this, null)), this.getScope()
      );
      FlowKt.launchIn(
         FlowKt.onEach(this.permissionsService.hasPermission(Permission.SERVICE_MANUFACTURER_REPORT), new MenuModuleStarter.doInit$13(this, null)),
         this.getScope()
      );
      FlowKt.launchIn(
         FlowKt.onEach(this.permissionsService.hasPermission(Permission.SERVICE_SERVICE_INSPECTION), new MenuModuleStarter.doInit$14(this, null)),
         this.getScope()
      );
      FlowKt.launchIn(
         FlowKt.onEach(this.permissionsService.hasPermission(Permission.SERVICE_SERVICE_CASE_UPDATE), new MenuModuleStarter.doInit$15(this, null)),
         this.getScope()
      );
      FlowKt.launchIn(FlowKt.onEach(this.systemStateService.isLoggedIn(), new MenuModuleStarter.doInit$16(this, null)), this.getScope());
      FlowKt.launchIn(FlowKt.onEach(this.systemStateService.isInOemWorkerMode(), new MenuModuleStarter.doInit$17(this, null)), this.getScope());
      FlowKt.launchIn(FlowKt.onEach(this.systemStateService.getCurrentContext(), new MenuModuleStarter.doInit$18(this, null)), this.getScope());
      KotlinBruecke.BuildersKt_launch$default(this.getScope(), this.getJavaFx(), null, new MenuModuleStarter.doInit$19(this, null), 2, null);
   }

   private final void createBctMenuAndAddToMenu() {
      BooleanBinding bctVisibleBooleanBinding = this.bctTileState
         .getStartTileProperty()
         .tileStateProperty()
         .isNotEqualTo(TileState.INVISIBLE)
         .and(this.bctTileState.getStartTileProperty().tileStateProperty().isNotEqualTo(TileState.ANALYZE_BCT_CONNECTION_PROBLEM))
         .and(this.isBctNavigationDomain);
      BdMenuButton btcMenu = this.factory.createButton(MenuItem.BCT, 0, "btnBCT", BdIcon.BCT_SYMBOL, this.sharedTexts.bct(), bctVisibleBooleanBinding);
      this.menu.addNavigationItem(btcMenu);
   }

   private final void createHomeNavigationItemAndAddToMenu() {
      BdMenuButton homeButton = this.factory.createButton(MenuItem.HOME, 0, "btnHome", BdIcon.HOME, null, null);
      this.menu.addHomeNavigationItem(homeButton);
   }

   private final void createMinimizedNavigationItemAndSetToMenu() {
      BdMenuButton minimizedMenuButton = this.factory
         .createButton(null, null, 0, "btnMainNavigation", BdIcon.GRID_VIEW, this.textProperties.mainNavigation(), this.isBctNavigationDomain.not());
      this.navigationMenuDropDownPopup.setRootMenuButton(minimizedMenuButton);
      List navigationMenuDropDownButtons = this.getMainNavigationPopupEntries();
      this.navigationMenuDropDownPopup.setMenuButtons(navigationMenuDropDownButtons);
      this.menu.setMinimizedNavigationItem(minimizedMenuButton);
      this.menu.setMinimizedDropdownItems(navigationMenuDropDownButtons);
   }

   private final List<BdMenuButton> getMainNavigationPopupEntries() {
      BdMenuButton[] menuButtons = new BdMenuButton[]{
         this.createProductionMenu(), this.createConfigurationMenu(), this.createCloudServiceMenu(), this.createDiagnosticMenu(), this.createServiceMenu()
      };
      return CollectionsKt.listOf(menuButtons);
   }

   private final void createProductionMenuAndAddToMenu() {
      this.menu.addNavigationItem(this.createProductionMenu());
   }

   private final BdMenuButton createProductionMenu() {
      BdMenuButton menuButton = this.factory
         .createButton(
            MenuItem.PRODUCTION,
            10,
            "btnProduction",
            BdIcon.INDUSTRY,
            this.textProperties.production(),
            this.createTileVisibilityBinding(this.productionTileState.getStartTileProperty()).and(this.mayUseProduction).and(this.isBctNavigationDomain.not())
         );
      Intrinsics.checkNotNullExpressionValue(menuButton, "factory.createButton(Men\u2026tNavigationDomain.not()))");
      return menuButton;
   }

   private final void createConfigurationManagementMenuAndAddToMenu() {
      BdMenuButton menuButton = this.createConfigurationMenu();
      this.menu.addNavigationItem(menuButton);
   }

   private final BdMenuButton createConfigurationMenu() {
      BdMenuButton menuButton = this.factory
         .createButton(
            MenuItem.OEM_CONFIGURATION,
            20,
            "btnOemConfiguration",
            BdIcon.DIRECTORY,
            this.textProperties.oemConfiguration(),
            this.createTileVisibilityBinding(this.configurationManagementTileState.getStartTileProperty())
               .and(this.mayUseConfigManagement)
               .and(this.isBctNavigationDomain.not())
               .and(this.isInWorkerMode.not())
         );
      Intrinsics.checkNotNullExpressionValue(menuButton, "factory.createButton(Men\u2026nd(isInWorkerMode.not()))");
      return menuButton;
   }

   private final BooleanBinding createTileVisibilityBinding(StartTileProperty tileStateProperty) {
      Observable[] observables = new Observable[]{tileStateProperty.tileStateProperty()};
      BooleanBinding visibilityBinding = Bindings.createBooleanBinding(() -> MenuModuleStarter.createTileVisibilityBinding$lambda$1(tileStateProperty), observables);
      Intrinsics.checkNotNullExpressionValue(visibilityBinding, "createBooleanBinding({ t\u2026erty.tileStateProperty())");
      return visibilityBinding;
   }

   private final void createCloudServiceMenuAndAddToMenu() {
      this.menu.addNavigationItem(this.createCloudServiceMenu());
   }

   private final BdMenuButton createCloudServiceMenu() {
      BdMenuButton menuButton = this.factory
         .createButton(
            MenuItem.CLOUD_SERVICES,
            50,
            "btnCloudServices",
            BdIcon.CLOUD,
            this.textProperties.cloud(),
            this.cloudServicesTileState.getStartTileProperty().tileStateProperty().isEqualTo(TileState.VISIBLE).and(this.isBctNavigationDomain.not())
         );
      Intrinsics.checkNotNullExpressionValue(menuButton, "factory.createButton(Men\u2026tNavigationDomain.not()))");
      return menuButton;
   }

   private final void createDiagnosticMenuAndAddToMenu() {
      this.menu.addNavigationItem(this.createDiagnosticMenu());
   }

   private final BdMenuButton createDiagnosticMenu() {
      BdMenuButton overviewButton = this.factory
         .createSubNavigationMenuButton(MenuItem.DIAGNOSTIC_OVERVIEW, "btnDiagnosticOverview", this.textProperties.diagnosticOverview());
      BdMenuButton problemButton = this.factory
         .createSubNavigationMenuButton(MenuItem.DIAGNOSTIC_PROBLEM, "btnTroubleshoot", this.textProperties.diagnosticProblem());
      BdMenuButton configurationButton = this.factory
         .createSubNavigationMenuButton(MenuItem.CONFIGURATION, "btnConfiguration", this.textProperties.diagnosticConfiguration());
      BdMenuButton supportModiButton = this.factory
         .createSubNavigationMenuButton(MenuItem.ASSIST_MODES, "btnAssistModes", this.textProperties.diagnosticSupportModi());
      BooleanBinding disable = this.diagnosticTileState.getStartTileProperty().tileStateProperty().isNotEqualTo(TileState.VISIBLE);
      problemButton.disableProperty().bind(disable);
      configurationButton.disableProperty().bind(disable.or(this.isInWorkerMode).or(this.isIbd.and(this.isLoggedIn.not())));
      supportModiButton.disableProperty().bind(disable.or(this.isIbd.and(this.isLoggedIn.not())).or(this.isOem.and(this.isLoggedIn.not())));
      BdMenuButton[] button = new BdMenuButton[]{overviewButton, problemButton, configurationButton, supportModiButton};
      List subItems = CollectionsKt.listOf(button);
      BdMenuButton buttonx = this.factory
         .createButton(
            MenuItem.DIAGNOSTIC,
            subItems,
            30,
            "btnDiagnostic",
            BdIcon.HEALTH,
            this.textProperties.diagnostic(),
            this.createTileVisibilityBinding(this.diagnosticTileState.getStartTileProperty())
         );
      problemButton.visibleProperty().bind(this.mayViewComponentTests);
      problemButton.managedProperty().bind(problemButton.visibleProperty());
      supportModiButton.visibleProperty().bind(this.mayViewSupportModes);
      supportModiButton.managedProperty().bind(supportModiButton.visibleProperty());
      configurationButton.visibleProperty().bind(this.mayUseBikeConfiguration);
      configurationButton.managedProperty().bind(configurationButton.visibleProperty());
      Intrinsics.checkNotNullExpressionValue(buttonx, "button");
      return buttonx;
   }

   private final void createServiceMenuAndAddToMenu() {
      BdMenuButton menuButton = this.createServiceMenu();
      this.menu.addNavigationItem(menuButton);
   }

   private final BdMenuButton createServiceMenu() {
      BdMenuButton serviceInspectionButton = this.factory
         .createSubNavigationMenuButton(MenuItem.SERVICE_INSPECTION, "btnServiceInspection", this.textProperties.bikeHistoryServiceInspection());
      BdMenuButton digitalServiceBookButton = this.factory
         .createSubNavigationMenuButton(MenuItem.SERVICE_BOOK, "btnServiceBook", this.textProperties.digitalServiceBook());
      ListenerHandle.createReadableFor(this.isIdConflictPresent, (Boolean idIdConflict) -> MenuModuleStarter.createServiceMenu$lambda$2(digitalServiceBookButton, this, idIdConflict)).readAndSubscribe();
      BdMenuButton customerReportButton = this.factory
         .createSubNavigationMenuButton(MenuItem.REPORT_CUSTOMER, "btnClientReport", this.textProperties.bikeHistoryClientReport());
      BdMenuButton dealerReportButton = this.factory
         .createSubNavigationMenuButton(MenuItem.REPORT_DEALER, "btnDealerReport", this.textProperties.bikeHistoryServiceReport());
      BdMenuButton manufacturerReportButton = this.factory
         .createSubNavigationMenuButton(MenuItem.REPORT_MANUFACTURER, "btnManufacturerReport", this.textProperties.bikeHistoryServiceReportManufacturer());
      digitalServiceBookButton.disableProperty().bind(this.isIbd.not().or(this.isLoggedIn.not()).or(this.isBes3BikeConnected.not()));
      serviceInspectionButton.disableProperty().bind(this.isAnyBikeConnected.not().or(this.isLoggedIn.not().and(this.isIbd)).or(this.isInWorkerMode));
      BdMenuButton[] btnBikeHistory = new BdMenuButton[]{
         serviceInspectionButton, digitalServiceBookButton, customerReportButton, dealerReportButton, manufacturerReportButton
      };
      List subMenuButtons = CollectionsKt.listOf(btnBikeHistory);
      BdMenuButton btnBikeHistoryx = this.factory
         .createButton(
            MenuItem.SERVICE_AND_REPORTS,
            subMenuButtons,
            40,
            "btnServiceAndReports",
            BdIcon.WRENCH,
            this.textProperties.bikeHistory(),
            this.createTileVisibilityBinding(this.serviceTileStateProperty.getStartTileProperty())
         );
      customerReportButton.visibleProperty().bind(this.mayViewCustomerReport);
      customerReportButton.managedProperty().bind(customerReportButton.visibleProperty());
      customerReportButton.disableProperty().bind(this.isAnyBikeConnected.not().or(this.isOem.and(this.isInWorkerMode)));
      dealerReportButton.visibleProperty().bind(this.mayViewDealerReport);
      dealerReportButton.managedProperty().bind(dealerReportButton.visibleProperty());
      dealerReportButton.disableProperty().bind(this.isAnyBikeConnected.not().or(this.isOem.and(this.isInWorkerMode)));
      manufacturerReportButton.visibleProperty().bind(this.mayViewManufacturerReport);
      manufacturerReportButton.managedProperty().bind(manufacturerReportButton.visibleProperty());
      manufacturerReportButton.disableProperty().bind(this.isAnyBikeConnected.not());
      digitalServiceBookButton.visibleProperty().bind(this.mayViewServiceBook);
      digitalServiceBookButton.managedProperty().bind(digitalServiceBookButton.visibleProperty());
      serviceInspectionButton.visibleProperty().bind(this.mayUseServiceInspection);
      serviceInspectionButton.managedProperty().bind(serviceInspectionButton.visibleProperty());
      Intrinsics.checkNotNullExpressionValue(btnBikeHistoryx, "btnBikeHistory");
      return btnBikeHistoryx;
   }

   private final void createTicketingMetaMenu() {
      BdMenuButton metaMenuButton = this.factory.createButton(MenuItem.TICKETING, 7, "btnTicketing", BdIcon.MECHANIC, null, this.isIbd);
      Intrinsics.checkNotNullExpressionValue(metaMenuButton, "metaMenuButton");
      this.createTicketingMetaMenuTooltip(metaMenuButton);
      this.menu.addMetaNavigationItem(metaMenuButton);
   }

   private final void createTicketingMetaMenuTooltip(BdMenuButton metaMenuButton) {
      TicketingViewTexts ticketingTexts = this.propertiesFactory.createTextProperties(TicketingViewTexts.class);
      BdTooltip tooltip = new BdTooltip();
      tooltip.install(metaMenuButton);
      tooltip.textProperty().bind(ticketingTexts.headlineBoschServices());
   }

   private final void createSpTicketingMetaMenu() {
      BdMenuButton metaMenuButton = this.factory
         .createButton(MenuItem.SP_TICKETING, 8, "btnSpTicketing", BdIcon.DOCUMENT_EDIT, null, this.isSp.and(this.mayUpdateServiceCase));
      Intrinsics.checkNotNullExpressionValue(metaMenuButton, "metaMenuButton");
      this.createSpTicketingMetaMenuTooltip(metaMenuButton);
      this.menu.addMetaNavigationItem(metaMenuButton);
   }

   private final void createSpTicketingMetaMenuTooltip(BdMenuButton metaMenuButton) {
      BdTooltip tooltip = new BdTooltip();
      tooltip.install(metaMenuButton);
      tooltip.textProperty().bind(this.sharedTexts.editServiceCase());
   }

   private final void createHelpMetaMenu() {
      BdMenuButton metaMenuButton = this.factory.createButton(MenuItem.HELP, 10, "btnHelp", BdIcon.QUESTION_FRAME, null, null);
      this.menu.addMetaNavigationItem(metaMenuButton);
   }

   private final void createSettingsMetaMenu() {
      BdMenuButton metaMenuButton = this.factory
         .createButton(MenuItem.SETTINGS, 20, "btnSettings", BdIcon.SETTINGS, null, Bindings.and(this.mayUseSettings, Bindings.not(this.isInWorkerMode)));
      this.menu.addMetaNavigationItem(metaMenuButton);
   }

   private final void createProfileMetaMenu() {
      BdMenuButton metaMenuButton = this.factory.createButton(MenuItem.PROFILE, 30, "btnProfile", BdIcon.MY_BRAND_FRAME, null, null);
      this.menu.addMetaNavigationItem(metaMenuButton);
   }

   private static final void doInit$lambda$0(MenuModuleStarter this$0, UserActionEvent event) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter(event, "event");
      if (event.getClickedMenuButton() == MenuItem.BCT) {
         this$0.isBctNavigationDomain.set(true);
      } else if (event.getClickedMenuButton() == MenuItem.HOME) {
         this$0.isBctNavigationDomain.set(false);
      }
   }

   private static final Boolean createTileVisibilityBinding$lambda$1(StartTileProperty $tileStateProperty) {
      Intrinsics.checkNotNullParameter($tileStateProperty, "$tileStateProperty");
      TileState[] visibleStates = new TileState[]{TileState.VISIBLE, TileState.LOGIN};
      return CollectionsKt.listOf(visibleStates).contains($tileStateProperty.getTileState());
   }

   private static final void createServiceMenu$lambda$2(BdMenuButton $digitalServiceBookButton, MenuModuleStarter this$0, Boolean idIdConflict) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullExpressionValue(idIdConflict, "idIdConflict");
      if (idIdConflict) {
         $digitalServiceBookButton.deactivationTextProperty().bind(this$0.textProperties.systemIdConflict());
      } else {
         $digitalServiceBookButton.deactivationTextProperty().unbind();
         $digitalServiceBookButton.deactivationTextProperty().set(null);
      }
   }

   public static final CoroutineDispatcher access$getJavaFx(MenuModuleStarter $this) {
      return $this.getJavaFx();
   }

   public static final BooleanProperty access$isBes3BikeConnected$p(MenuModuleStarter $this) {
      return $this.isBes3BikeConnected;
   }

   public static final BooleanProperty access$isAnyBikeConnected$p(MenuModuleStarter $this) {
      return $this.isAnyBikeConnected;
   }

   public static final BooleanProperty access$isIdConflictPresent$p(MenuModuleStarter $this) {
      return $this.isIdConflictPresent;
   }

   public static final BooleanProperty access$getMayUseSettings$p(MenuModuleStarter $this) {
      return $this.mayUseSettings;
   }

   public static final BooleanProperty access$getMayViewServiceBook$p(MenuModuleStarter $this) {
      return $this.mayViewServiceBook;
   }

   public static final BooleanProperty access$getMayViewComponentTests$p(MenuModuleStarter $this) {
      return $this.mayViewComponentTests;
   }

   public static final BooleanProperty access$getMayViewSupportModes$p(MenuModuleStarter $this) {
      return $this.mayViewSupportModes;
   }

   public static final BooleanProperty access$getMayUseProduction$p(MenuModuleStarter $this) {
      return $this.mayUseProduction;
   }

   public static final BooleanProperty access$getMayUseConfigManagement$p(MenuModuleStarter $this) {
      return $this.mayUseConfigManagement;
   }

   public static final BooleanProperty access$getMayUseBikeConfiguration$p(MenuModuleStarter $this) {
      return $this.mayUseBikeConfiguration;
   }

   public static final BooleanProperty access$getMayViewCustomerReport$p(MenuModuleStarter $this) {
      return $this.mayViewCustomerReport;
   }

   public static final BooleanProperty access$getMayViewDealerReport$p(MenuModuleStarter $this) {
      return $this.mayViewDealerReport;
   }

   public static final BooleanProperty access$getMayViewManufacturerReport$p(MenuModuleStarter $this) {
      return $this.mayViewManufacturerReport;
   }

   public static final BooleanProperty access$getMayUseServiceInspection$p(MenuModuleStarter $this) {
      return $this.mayUseServiceInspection;
   }

   public static final BooleanProperty access$getMayUpdateServiceCase$p(MenuModuleStarter $this) {
      return $this.mayUpdateServiceCase;
   }

   public static final BooleanProperty access$isLoggedIn$p(MenuModuleStarter $this) {
      return $this.isLoggedIn;
   }

   public static final BooleanProperty access$isInWorkerMode$p(MenuModuleStarter $this) {
      return $this.isInWorkerMode;
   }

   public static final BooleanProperty access$isIbd$p(MenuModuleStarter $this) {
      return $this.isIbd;
   }

   public static final BooleanProperty access$isOem$p(MenuModuleStarter $this) {
      return $this.isOem;
   }

   public static final BooleanProperty access$isSp$p(MenuModuleStarter $this) {
      return $this.isSp;
   }

   public static final void access$createHomeNavigationItemAndAddToMenu(MenuModuleStarter $this) {
      $this.createHomeNavigationItemAndAddToMenu();
   }

   public static final void access$createMinimizedNavigationItemAndSetToMenu(MenuModuleStarter $this) {
      $this.createMinimizedNavigationItemAndSetToMenu();
   }

   public static final void access$createProductionMenuAndAddToMenu(MenuModuleStarter $this) {
      $this.createProductionMenuAndAddToMenu();
   }

   public static final void access$createConfigurationManagementMenuAndAddToMenu(MenuModuleStarter $this) {
      $this.createConfigurationManagementMenuAndAddToMenu();
   }

   public static final void access$createCloudServiceMenuAndAddToMenu(MenuModuleStarter $this) {
      $this.createCloudServiceMenuAndAddToMenu();
   }

   public static final void access$createDiagnosticMenuAndAddToMenu(MenuModuleStarter $this) {
      $this.createDiagnosticMenuAndAddToMenu();
   }

   public static final void access$createServiceMenuAndAddToMenu(MenuModuleStarter $this) {
      $this.createServiceMenuAndAddToMenu();
   }

   public static final void access$createBctMenuAndAddToMenu(MenuModuleStarter $this) {
      $this.createBctMenuAndAddToMenu();
   }

   public static final void access$createTicketingMetaMenu(MenuModuleStarter $this) {
      $this.createTicketingMetaMenu();
   }

   public static final void access$createSpTicketingMetaMenu(MenuModuleStarter $this) {
      $this.createSpTicketingMetaMenu();
   }

   public static final void access$createHelpMetaMenu(MenuModuleStarter $this) {
      $this.createHelpMetaMenu();
   }

   public static final void access$createSettingsMetaMenu(MenuModuleStarter $this) {
      $this.createSettingsMetaMenu();
   }

   public static final void access$createProfileMetaMenu(MenuModuleStarter $this) {
      $this.createProfileMetaMenu();
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/application/menu/MenuModuleStarter$Companion;",
            "",
            "()V",
            "BCT_SVGICON_SCALINGFACTOR",
            "",
            "BIKE_HISTORY_ORDER",
            "",
            "CLOUD_SERVICES_ORDER",
            "DIAGNOSTIC_ORDER",
            "HELP_META_BUTTON_SORT_ORDER",
            "OEM_CONFIGURATION_ORDER",
            "PRODUCTION_ORDER",
            "PROFILE_META_BUTTON_SORT_ORDER",
            "SETTINGS_META_BUTTON_SORT_ORDER",
            "SP_TICKETING_META_BUTTON_SORT_ORDER",
            "TICKETING_META_BUTTON_SORT_ORDER",
            "bdp-ui"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @Bundle(tag = "menu", prefix = "MenuModuleStarter")
   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&J\b\u0010\u000e\u001a\u00020\u0003H&J\b\u0010\u000f\u001a\u00020\u0003H&J\b\u0010\u0010\u001a\u00020\u0003H&J\b\u0010\u0011\u001a\u00020\u0003H&J\b\u0010\u0012\u001a\u00020\u0003H&\u00a8\u0006\u0013",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/application/menu/MenuModuleStarter$MenuTextProperties;",
            "Lcom/bosch/ebike/diagnostic/base/ui/i18n/TextProperties;",
            "bikeHistory",
            "Ljavafx/beans/binding/StringBinding;",
            "bikeHistoryClientReport",
            "bikeHistoryServiceInspection",
            "bikeHistoryServiceReport",
            "bikeHistoryServiceReportManufacturer",
            "cloud",
            "diagnostic",
            "diagnosticConfiguration",
            "diagnosticOverview",
            "diagnosticProblem",
            "diagnosticSupportModi",
            "digitalServiceBook",
            "mainNavigation",
            "oemConfiguration",
            "production",
            "systemIdConflict",
            "bdp-ui"
      }
   )
   public interface MenuTextProperties extends TextProperties {
      @NotNull
      StringBinding diagnostic();

      @NotNull
      StringBinding diagnosticOverview();

      @NotNull
      StringBinding diagnosticProblem();

      @NotNull
      StringBinding diagnosticConfiguration();

      @NotNull
      StringBinding diagnosticSupportModi();

      @NotNull
      StringBinding cloud();

      @NotNull
      StringBinding oemConfiguration();

      @NotNull
      StringBinding production();

      @NotNull
      StringBinding mainNavigation();

      @NotNull
      StringBinding bikeHistory();

      @NotNull
      StringBinding bikeHistoryServiceInspection();

      @NotNull
      StringBinding digitalServiceBook();

      @NotNull
      StringBinding bikeHistoryClientReport();

      @NotNull
      StringBinding bikeHistoryServiceReport();

      @NotNull
      StringBinding bikeHistoryServiceReportManufacturer();

      @NotNull
      StringBinding systemIdConflict();
   }

   @DebugMetadata(
      f = "MenuModuleStarter.kt",
      l = 184,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.application.menu.MenuModuleStarter$doInit$10"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class doInit$10 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
      int label;
      boolean Z$0;
      final MenuModuleStarter this$0;

      doInit$10(MenuModuleStarter $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspendedResult = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               boolean it = this.Z$0;
               CoroutineContext javaFxContext = MenuModuleStarter.access$getJavaFx(this.this$0);
               Function2 block = new MenuModuleStarter.doInit$10.$1(this.this$0, it, null);
               Continuation continuation = this;
               this.label = 1;
               if (BuildersKt.withContext(javaFxContext, block, continuation) == suspendedResult) {
                  return suspendedResult;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         MenuModuleStarter.doInit$10 continuation = new MenuModuleStarter.doInit$10(this.this$0, $completion);
         continuation.Z$0 = (Boolean)value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable Boolean p1, @Nullable Continuation<? super Unit> p2) {
         return ((MenuModuleStarter.doInit$10)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "MenuModuleStarter.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.application.menu.MenuModuleStarter$doInit$10$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
         d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
      )
      static final class $1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
         int label;
         final MenuModuleStarter this$0;
         final boolean $it;

         $1(MenuModuleStarter $receiver, boolean $it, Continuation $completion) {
            super(2, $completion);
            this.this$0 = $receiver;
            this.$it = $it;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  MenuModuleStarter.access$getMayUseBikeConfiguration$p(this.this$0).setValue(Boxing.boxBoolean(this.$it));
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new MenuModuleStarter.doInit$10.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((MenuModuleStarter.doInit$10.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "MenuModuleStarter.kt",
      l = 188,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.application.menu.MenuModuleStarter$doInit$11"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class doInit$11 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
      int label;
      boolean Z$0;
      final MenuModuleStarter this$0;

      doInit$11(MenuModuleStarter $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspendedResult = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               boolean it = this.Z$0;
               CoroutineContext javaFxContext = MenuModuleStarter.access$getJavaFx(this.this$0);
               Function2 block = new MenuModuleStarter.doInit$11.$1(this.this$0, it, null);
               Continuation continuation = this;
               this.label = 1;
               if (BuildersKt.withContext(javaFxContext, block, continuation) == suspendedResult) {
                  return suspendedResult;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         MenuModuleStarter.doInit$11 continuation = new MenuModuleStarter.doInit$11(this.this$0, $completion);
         continuation.Z$0 = (Boolean)value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable Boolean p1, @Nullable Continuation<? super Unit> p2) {
         return ((MenuModuleStarter.doInit$11)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "MenuModuleStarter.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.application.menu.MenuModuleStarter$doInit$11$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
         d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
      )
      static final class $1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
         int label;
         final MenuModuleStarter this$0;
         final boolean $it;

         $1(MenuModuleStarter $receiver, boolean $it, Continuation $completion) {
            super(2, $completion);
            this.this$0 = $receiver;
            this.$it = $it;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  MenuModuleStarter.access$getMayViewCustomerReport$p(this.this$0).setValue(Boxing.boxBoolean(this.$it));
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new MenuModuleStarter.doInit$11.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((MenuModuleStarter.doInit$11.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "MenuModuleStarter.kt",
      l = 192,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.application.menu.MenuModuleStarter$doInit$12"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class doInit$12 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
      int label;
      boolean Z$0;
      final MenuModuleStarter this$0;

      doInit$12(MenuModuleStarter $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspendedResult = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               boolean it = this.Z$0;
               CoroutineContext javaFxContext = MenuModuleStarter.access$getJavaFx(this.this$0);
               Function2 block = new MenuModuleStarter.doInit$12.$1(this.this$0, it, null);
               Continuation continuation = this;
               this.label = 1;
               if (BuildersKt.withContext(javaFxContext, block, continuation) == suspendedResult) {
                  return suspendedResult;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         MenuModuleStarter.doInit$12 continuation = new MenuModuleStarter.doInit$12(this.this$0, $completion);
         continuation.Z$0 = (Boolean)value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable Boolean p1, @Nullable Continuation<? super Unit> p2) {
         return ((MenuModuleStarter.doInit$12)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "MenuModuleStarter.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.application.menu.MenuModuleStarter$doInit$12$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
         d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
      )
      static final class $1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
         int label;
         final MenuModuleStarter this$0;
         final boolean $it;

         $1(MenuModuleStarter $receiver, boolean $it, Continuation $completion) {
            super(2, $completion);
            this.this$0 = $receiver;
            this.$it = $it;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  MenuModuleStarter.access$getMayViewDealerReport$p(this.this$0).setValue(Boxing.boxBoolean(this.$it));
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new MenuModuleStarter.doInit$12.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((MenuModuleStarter.doInit$12.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "MenuModuleStarter.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.application.menu.MenuModuleStarter$doInit$13"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class doInit$13 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
      int label;
      boolean Z$0;
      final MenuModuleStarter this$0;

      doInit$13(MenuModuleStarter $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               boolean it = this.Z$0;
               MenuModuleStarter.access$getMayViewManufacturerReport$p(this.this$0).setValue(Boxing.boxBoolean(it));
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         MenuModuleStarter.doInit$13 continuation = new MenuModuleStarter.doInit$13(this.this$0, $completion);
         continuation.Z$0 = (Boolean)value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable Boolean p1, @Nullable Continuation<? super Unit> p2) {
         return ((MenuModuleStarter.doInit$13)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "MenuModuleStarter.kt",
      l = 200,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.application.menu.MenuModuleStarter$doInit$14"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class doInit$14 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
      int label;
      boolean Z$0;
      final MenuModuleStarter this$0;

      doInit$14(MenuModuleStarter $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspendedResult = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               boolean it = this.Z$0;
               CoroutineContext javaFxContext = MenuModuleStarter.access$getJavaFx(this.this$0);
               Function2 block = new MenuModuleStarter.doInit$14.$1(this.this$0, it, null);
               Continuation continuation = this;
               this.label = 1;
               if (BuildersKt.withContext(javaFxContext, block, continuation) == suspendedResult) {
                  return suspendedResult;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         MenuModuleStarter.doInit$14 continuation = new MenuModuleStarter.doInit$14(this.this$0, $completion);
         continuation.Z$0 = (Boolean)value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable Boolean p1, @Nullable Continuation<? super Unit> p2) {
         return ((MenuModuleStarter.doInit$14)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "MenuModuleStarter.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.application.menu.MenuModuleStarter$doInit$14$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
         d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
      )
      static final class $1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
         int label;
         final MenuModuleStarter this$0;
         final boolean $it;

         $1(MenuModuleStarter $receiver, boolean $it, Continuation $completion) {
            super(2, $completion);
            this.this$0 = $receiver;
            this.$it = $it;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  MenuModuleStarter.access$getMayUseServiceInspection$p(this.this$0).setValue(Boxing.boxBoolean(this.$it));
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new MenuModuleStarter.doInit$14.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((MenuModuleStarter.doInit$14.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "MenuModuleStarter.kt",
      l = 204,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.application.menu.MenuModuleStarter$doInit$15"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class doInit$15 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
      int label;
      boolean Z$0;
      final MenuModuleStarter this$0;

      doInit$15(MenuModuleStarter $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspendedResult = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               boolean it = this.Z$0;
               CoroutineContext javaFxContext = MenuModuleStarter.access$getJavaFx(this.this$0);
               Function2 block = new MenuModuleStarter.doInit$15.$1(this.this$0, it, null);
               Continuation continuation = this;
               this.label = 1;
               if (BuildersKt.withContext(javaFxContext, block, continuation) == suspendedResult) {
                  return suspendedResult;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         MenuModuleStarter.doInit$15 continuation = new MenuModuleStarter.doInit$15(this.this$0, $completion);
         continuation.Z$0 = (Boolean)value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable Boolean p1, @Nullable Continuation<? super Unit> p2) {
         return ((MenuModuleStarter.doInit$15)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "MenuModuleStarter.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.application.menu.MenuModuleStarter$doInit$15$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
         d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
      )
      static final class $1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
         int label;
         final MenuModuleStarter this$0;
         final boolean $it;

         $1(MenuModuleStarter $receiver, boolean $it, Continuation $completion) {
            super(2, $completion);
            this.this$0 = $receiver;
            this.$it = $it;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  MenuModuleStarter.access$getMayUpdateServiceCase$p(this.this$0).setValue(Boxing.boxBoolean(this.$it));
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new MenuModuleStarter.doInit$15.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((MenuModuleStarter.doInit$15.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "MenuModuleStarter.kt",
      l = 207,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.application.menu.MenuModuleStarter$doInit$16"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class doInit$16 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
      int label;
      boolean Z$0;
      final MenuModuleStarter this$0;

      doInit$16(MenuModuleStarter $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspendedResult = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               boolean it = this.Z$0;
               CoroutineContext javaFxContext = MenuModuleStarter.access$getJavaFx(this.this$0);
               Function2 block = new MenuModuleStarter.doInit$16.$1(this.this$0, it, null);
               Continuation continuation = this;
               this.label = 1;
               if (BuildersKt.withContext(javaFxContext, block, continuation) == suspendedResult) {
                  return suspendedResult;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         MenuModuleStarter.doInit$16 continuation = new MenuModuleStarter.doInit$16(this.this$0, $completion);
         continuation.Z$0 = (Boolean)value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable Boolean p1, @Nullable Continuation<? super Unit> p2) {
         return ((MenuModuleStarter.doInit$16)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "MenuModuleStarter.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.application.menu.MenuModuleStarter$doInit$16$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
         d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
      )
      static final class $1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
         int label;
         final MenuModuleStarter this$0;
         final boolean $it;

         $1(MenuModuleStarter $receiver, boolean $it, Continuation $completion) {
            super(2, $completion);
            this.this$0 = $receiver;
            this.$it = $it;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  MenuModuleStarter.access$isLoggedIn$p(this.this$0).setValue(Boxing.boxBoolean(this.$it));
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new MenuModuleStarter.doInit$16.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((MenuModuleStarter.doInit$16.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "MenuModuleStarter.kt",
      l = 208,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.application.menu.MenuModuleStarter$doInit$17"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class doInit$17 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
      int label;
      boolean Z$0;
      final MenuModuleStarter this$0;

      doInit$17(MenuModuleStarter $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspendedResult = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               boolean it = this.Z$0;
               CoroutineContext javaFxContext = MenuModuleStarter.access$getJavaFx(this.this$0);
               Function2 block = new MenuModuleStarter.doInit$17.$1(this.this$0, it, null);
               Continuation continuation = this;
               this.label = 1;
               if (BuildersKt.withContext(javaFxContext, block, continuation) == suspendedResult) {
                  return suspendedResult;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         MenuModuleStarter.doInit$17 continuation = new MenuModuleStarter.doInit$17(this.this$0, $completion);
         continuation.Z$0 = (Boolean)value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable Boolean p1, @Nullable Continuation<? super Unit> p2) {
         return ((MenuModuleStarter.doInit$17)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "MenuModuleStarter.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.application.menu.MenuModuleStarter$doInit$17$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
         d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
      )
      static final class $1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
         int label;
         final MenuModuleStarter this$0;
         final boolean $it;

         $1(MenuModuleStarter $receiver, boolean $it, Continuation $completion) {
            super(2, $completion);
            this.this$0 = $receiver;
            this.$it = $it;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  MenuModuleStarter.access$isInWorkerMode$p(this.this$0).setValue(Boxing.boxBoolean(this.$it));
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new MenuModuleStarter.doInit$17.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((MenuModuleStarter.doInit$17.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "MenuModuleStarter.kt",
      l = 210,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.application.menu.MenuModuleStarter$doInit$18"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "context", "Lcom/bosch/ebike/diagnostic/domain/systemstate/context/Context;"}
   )
   static final class doInit$18 extends SuspendLambda implements Function2<Context, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final MenuModuleStarter this$0;

      doInit$18(MenuModuleStarter $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspendedResult = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               Context context = (Context)this.L$0;
               CoroutineContext javaFxContext = MenuModuleStarter.access$getJavaFx(this.this$0);
               Function2 block = new MenuModuleStarter.doInit$18.$1(this.this$0, context, null);
               Continuation continuation = this;
               this.label = 1;
               if (BuildersKt.withContext(javaFxContext, block, continuation) == suspendedResult) {
                  return suspendedResult;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         MenuModuleStarter.doInit$18 continuation = new MenuModuleStarter.doInit$18(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@NotNull Context p1, @Nullable Continuation<? super Unit> p2) {
         return ((MenuModuleStarter.doInit$18)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "MenuModuleStarter.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.application.menu.MenuModuleStarter$doInit$18$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
         d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
      )
      static final class $1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
         int label;
         final MenuModuleStarter this$0;
         final Context $context;

         $1(MenuModuleStarter $receiver, Context $context, Continuation $completion) {
            super(2, $completion);
            this.this$0 = $receiver;
            this.$context = $context;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  MenuModuleStarter.access$isIbd$p(this.this$0).set(this.$context == Context.IBD);
                  MenuModuleStarter.access$isOem$p(this.this$0).set(this.$context == Context.OEM);
                  MenuModuleStarter.access$isSp$p(this.this$0).set(this.$context == Context.SP);
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new MenuModuleStarter.doInit$18.$1(this.this$0, this.$context, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((MenuModuleStarter.doInit$18.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "MenuModuleStarter.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.application.menu.MenuModuleStarter$doInit$19"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class doInit$19 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      final MenuModuleStarter this$0;

      doInit$19(MenuModuleStarter $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               MenuModuleStarter.access$createHomeNavigationItemAndAddToMenu(this.this$0);
               MenuModuleStarter.access$createMinimizedNavigationItemAndSetToMenu(this.this$0);
               MenuModuleStarter.access$createProductionMenuAndAddToMenu(this.this$0);
               MenuModuleStarter.access$createConfigurationManagementMenuAndAddToMenu(this.this$0);
               MenuModuleStarter.access$createCloudServiceMenuAndAddToMenu(this.this$0);
               MenuModuleStarter.access$createDiagnosticMenuAndAddToMenu(this.this$0);
               MenuModuleStarter.access$createServiceMenuAndAddToMenu(this.this$0);
               MenuModuleStarter.access$createBctMenuAndAddToMenu(this.this$0);
               MenuModuleStarter.access$createTicketingMetaMenu(this.this$0);
               MenuModuleStarter.access$createSpTicketingMetaMenu(this.this$0);
               MenuModuleStarter.access$createHelpMetaMenu(this.this$0);
               MenuModuleStarter.access$createSettingsMetaMenu(this.this$0);
               MenuModuleStarter.access$createProfileMetaMenu(this.this$0);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return (Continuation<Unit>)(Object)new MenuModuleStarter.doInit$19(this.this$0, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((MenuModuleStarter.doInit$19)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "MenuModuleStarter.kt",
      l = 149,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.application.menu.MenuModuleStarter$doInit$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/common/common/data/BikeGeneration;"}
   )
   static final class doInit$2 extends SuspendLambda implements Function2<BikeGeneration, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final MenuModuleStarter this$0;

      doInit$2(MenuModuleStarter $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspendedResult = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               BikeGeneration it = (BikeGeneration)this.L$0;
               CoroutineContext javaFxContext = MenuModuleStarter.access$getJavaFx(this.this$0);
               Function2 block = new MenuModuleStarter.doInit$2.$1(this.this$0, it, null);
               Continuation continuation = this;
               this.label = 1;
               if (BuildersKt.withContext(javaFxContext, block, continuation) == suspendedResult) {
                  return suspendedResult;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         MenuModuleStarter.doInit$2 continuation = new MenuModuleStarter.doInit$2(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@NotNull BikeGeneration p1, @Nullable Continuation<? super Unit> p2) {
         return ((MenuModuleStarter.doInit$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "MenuModuleStarter.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.application.menu.MenuModuleStarter$doInit$2$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
         d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
      )
      static final class $1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
         int label;
         final MenuModuleStarter this$0;
         final BikeGeneration $it;

         $1(MenuModuleStarter $receiver, BikeGeneration $it, Continuation $completion) {
            super(2, $completion);
            this.this$0 = $receiver;
            this.$it = $it;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  MenuModuleStarter.access$isBes3BikeConnected$p(this.this$0).setValue(Boxing.boxBoolean(this.$it == BikeGeneration.BES3));
                  MenuModuleStarter.access$isAnyBikeConnected$p(this.this$0)
                     .setValue(Boxing.boxBoolean(this.$it == BikeGeneration.BES2 || this.$it == BikeGeneration.BES3));
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new MenuModuleStarter.doInit$2.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((MenuModuleStarter.doInit$2.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "MenuModuleStarter.kt",
      l = 156,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.application.menu.MenuModuleStarter$doInit$3"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class doInit$3 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final MenuModuleStarter this$0;

      doInit$3(MenuModuleStarter $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspendedResult = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               Boolean it = (Boolean)this.L$0;
               CoroutineContext javaFxContext = MenuModuleStarter.access$getJavaFx(this.this$0);
               Function2 block = new MenuModuleStarter.doInit$3.$1(this.this$0, it, null);
               Continuation continuation = this;
               this.label = 1;
               if (BuildersKt.withContext(javaFxContext, block, continuation) == suspendedResult) {
                  return suspendedResult;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         MenuModuleStarter.doInit$3 continuation = new MenuModuleStarter.doInit$3(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable Boolean p1, @Nullable Continuation<? super Unit> p2) {
         return ((MenuModuleStarter.doInit$3)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "MenuModuleStarter.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.application.menu.MenuModuleStarter$doInit$3$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
         d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
      )
      static final class $1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
         int label;
         final MenuModuleStarter this$0;
         final Boolean $it;

         $1(MenuModuleStarter $receiver, Boolean $it, Continuation $completion) {
            super(2, $completion);
            this.this$0 = $receiver;
            this.$it = $it;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  MenuModuleStarter.access$isIdConflictPresent$p(this.this$0)
                     .setValue(Boxing.boxBoolean(Intrinsics.areEqual(this.$it, Boxing.boxBoolean(true))));
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new MenuModuleStarter.doInit$3.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((MenuModuleStarter.doInit$3.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "MenuModuleStarter.kt",
      l = 160,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.application.menu.MenuModuleStarter$doInit$4"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class doInit$4 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
      int label;
      boolean Z$0;
      final MenuModuleStarter this$0;

      doInit$4(MenuModuleStarter $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspendedResult = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               boolean it = this.Z$0;
               CoroutineContext javaFxContext = MenuModuleStarter.access$getJavaFx(this.this$0);
               Function2 block = new MenuModuleStarter.doInit$4.$1(this.this$0, it, null);
               Continuation continuation = this;
               this.label = 1;
               if (BuildersKt.withContext(javaFxContext, block, continuation) == suspendedResult) {
                  return suspendedResult;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         MenuModuleStarter.doInit$4 continuation = new MenuModuleStarter.doInit$4(this.this$0, $completion);
         continuation.Z$0 = (Boolean)value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable Boolean p1, @Nullable Continuation<? super Unit> p2) {
         return ((MenuModuleStarter.doInit$4)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "MenuModuleStarter.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.application.menu.MenuModuleStarter$doInit$4$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
         d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
      )
      static final class $1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
         int label;
         final MenuModuleStarter this$0;
         final boolean $it;

         $1(MenuModuleStarter $receiver, boolean $it, Continuation $completion) {
            super(2, $completion);
            this.this$0 = $receiver;
            this.$it = $it;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  MenuModuleStarter.access$getMayUseSettings$p(this.this$0).setValue(Boxing.boxBoolean(this.$it));
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new MenuModuleStarter.doInit$4.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((MenuModuleStarter.doInit$4.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "MenuModuleStarter.kt",
      l = 164,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.application.menu.MenuModuleStarter$doInit$5"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class doInit$5 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
      int label;
      boolean Z$0;
      final MenuModuleStarter this$0;

      doInit$5(MenuModuleStarter $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspendedResult = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               boolean it = this.Z$0;
               CoroutineContext javaFxContext = MenuModuleStarter.access$getJavaFx(this.this$0);
               Function2 block = new MenuModuleStarter.doInit$5.$1(this.this$0, it, null);
               Continuation continuation = this;
               this.label = 1;
               if (BuildersKt.withContext(javaFxContext, block, continuation) == suspendedResult) {
                  return suspendedResult;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         MenuModuleStarter.doInit$5 continuation = new MenuModuleStarter.doInit$5(this.this$0, $completion);
         continuation.Z$0 = (Boolean)value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable Boolean p1, @Nullable Continuation<? super Unit> p2) {
         return ((MenuModuleStarter.doInit$5)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "MenuModuleStarter.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.application.menu.MenuModuleStarter$doInit$5$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
         d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
      )
      static final class $1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
         int label;
         final MenuModuleStarter this$0;
         final boolean $it;

         $1(MenuModuleStarter $receiver, boolean $it, Continuation $completion) {
            super(2, $completion);
            this.this$0 = $receiver;
            this.$it = $it;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  MenuModuleStarter.access$getMayViewServiceBook$p(this.this$0).setValue(Boxing.boxBoolean(this.$it));
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new MenuModuleStarter.doInit$5.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((MenuModuleStarter.doInit$5.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "MenuModuleStarter.kt",
      l = 168,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.application.menu.MenuModuleStarter$doInit$6"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class doInit$6 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
      int label;
      boolean Z$0;
      final MenuModuleStarter this$0;

      doInit$6(MenuModuleStarter $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspendedResult = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               boolean it = this.Z$0;
               CoroutineContext javaFxContext = MenuModuleStarter.access$getJavaFx(this.this$0);
               Function2 block = new MenuModuleStarter.doInit$6.$1(this.this$0, it, null);
               Continuation continuation = this;
               this.label = 1;
               if (BuildersKt.withContext(javaFxContext, block, continuation) == suspendedResult) {
                  return suspendedResult;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         MenuModuleStarter.doInit$6 continuation = new MenuModuleStarter.doInit$6(this.this$0, $completion);
         continuation.Z$0 = (Boolean)value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable Boolean p1, @Nullable Continuation<? super Unit> p2) {
         return ((MenuModuleStarter.doInit$6)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "MenuModuleStarter.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.application.menu.MenuModuleStarter$doInit$6$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
         d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
      )
      static final class $1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
         int label;
         final MenuModuleStarter this$0;
         final boolean $it;

         $1(MenuModuleStarter $receiver, boolean $it, Continuation $completion) {
            super(2, $completion);
            this.this$0 = $receiver;
            this.$it = $it;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  MenuModuleStarter.access$getMayViewComponentTests$p(this.this$0).setValue(Boxing.boxBoolean(this.$it));
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new MenuModuleStarter.doInit$6.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((MenuModuleStarter.doInit$6.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "MenuModuleStarter.kt",
      l = 172,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.application.menu.MenuModuleStarter$doInit$7"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class doInit$7 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
      int label;
      boolean Z$0;
      final MenuModuleStarter this$0;

      doInit$7(MenuModuleStarter $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspendedResult = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               boolean it = this.Z$0;
               CoroutineContext javaFxContext = MenuModuleStarter.access$getJavaFx(this.this$0);
               Function2 block = new MenuModuleStarter.doInit$7.$1(this.this$0, it, null);
               Continuation continuation = this;
               this.label = 1;
               if (BuildersKt.withContext(javaFxContext, block, continuation) == suspendedResult) {
                  return suspendedResult;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         MenuModuleStarter.doInit$7 continuation = new MenuModuleStarter.doInit$7(this.this$0, $completion);
         continuation.Z$0 = (Boolean)value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable Boolean p1, @Nullable Continuation<? super Unit> p2) {
         return ((MenuModuleStarter.doInit$7)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "MenuModuleStarter.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.application.menu.MenuModuleStarter$doInit$7$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
         d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
      )
      static final class $1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
         int label;
         final MenuModuleStarter this$0;
         final boolean $it;

         $1(MenuModuleStarter $receiver, boolean $it, Continuation $completion) {
            super(2, $completion);
            this.this$0 = $receiver;
            this.$it = $it;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  MenuModuleStarter.access$getMayViewSupportModes$p(this.this$0).setValue(Boxing.boxBoolean(this.$it));
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new MenuModuleStarter.doInit$7.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((MenuModuleStarter.doInit$7.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "MenuModuleStarter.kt",
      l = 176,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.application.menu.MenuModuleStarter$doInit$8"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class doInit$8 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
      int label;
      boolean Z$0;
      final MenuModuleStarter this$0;

      doInit$8(MenuModuleStarter $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspendedResult = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               boolean it = this.Z$0;
               CoroutineContext javaFxContext = MenuModuleStarter.access$getJavaFx(this.this$0);
               Function2 block = new MenuModuleStarter.doInit$8.$1(this.this$0, it, null);
               Continuation continuation = this;
               this.label = 1;
               if (BuildersKt.withContext(javaFxContext, block, continuation) == suspendedResult) {
                  return suspendedResult;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         MenuModuleStarter.doInit$8 continuation = new MenuModuleStarter.doInit$8(this.this$0, $completion);
         continuation.Z$0 = (Boolean)value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable Boolean p1, @Nullable Continuation<? super Unit> p2) {
         return ((MenuModuleStarter.doInit$8)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "MenuModuleStarter.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.application.menu.MenuModuleStarter$doInit$8$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
         d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
      )
      static final class $1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
         int label;
         final MenuModuleStarter this$0;
         final boolean $it;

         $1(MenuModuleStarter $receiver, boolean $it, Continuation $completion) {
            super(2, $completion);
            this.this$0 = $receiver;
            this.$it = $it;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  MenuModuleStarter.access$getMayUseProduction$p(this.this$0).setValue(Boxing.boxBoolean(this.$it));
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new MenuModuleStarter.doInit$8.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((MenuModuleStarter.doInit$8.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "MenuModuleStarter.kt",
      l = 180,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.application.menu.MenuModuleStarter$doInit$9"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class doInit$9 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
      int label;
      boolean Z$0;
      final MenuModuleStarter this$0;

      doInit$9(MenuModuleStarter $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspendedResult = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               boolean it = this.Z$0;
               CoroutineContext javaFxContext = MenuModuleStarter.access$getJavaFx(this.this$0);
               Function2 block = new MenuModuleStarter.doInit$9.$1(this.this$0, it, null);
               Continuation continuation = this;
               this.label = 1;
               if (BuildersKt.withContext(javaFxContext, block, continuation) == suspendedResult) {
                  return suspendedResult;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         MenuModuleStarter.doInit$9 continuation = new MenuModuleStarter.doInit$9(this.this$0, $completion);
         continuation.Z$0 = (Boolean)value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable Boolean p1, @Nullable Continuation<? super Unit> p2) {
         return ((MenuModuleStarter.doInit$9)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "MenuModuleStarter.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.application.menu.MenuModuleStarter$doInit$9$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
         d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
      )
      static final class $1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
         int label;
         final MenuModuleStarter this$0;
         final boolean $it;

         $1(MenuModuleStarter $receiver, boolean $it, Continuation $completion) {
            super(2, $completion);
            this.this$0 = $receiver;
            this.$it = $it;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  MenuModuleStarter.access$getMayUseConfigManagement$p(this.this$0).setValue(Boxing.boxBoolean(this.$it));
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new MenuModuleStarter.doInit$9.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((MenuModuleStarter.doInit$9.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }
}
