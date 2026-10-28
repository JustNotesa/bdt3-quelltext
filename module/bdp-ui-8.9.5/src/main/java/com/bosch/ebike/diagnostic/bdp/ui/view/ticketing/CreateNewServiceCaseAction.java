package com.bosch.ebike.diagnostic.bdp.ui.view.ticketing;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.crm.ServiceCaseServiceAddress.CaseParameters;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.crm.ServiceCaseServiceAddress.Methods;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.crm.ServiceCaseServiceAddress.Methods.CreateCase;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicecase.ServiceCaseService.UseCase;
import com.bosch.ebike.diagnostic.bdp.ui.browser.BrowserStarter;
import com.bosch.ebike.diagnostic.bdp.ui.browser.popup.BrowserPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import com.google.inject.Inject;
import java.net.URI;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B?\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\u0002\u0010\u0010J\b\u0010\u0019\u001a\u00020\u001aH\u0016R0\u0010\u0011\u001a\u001e\u0012\u0004\u0012\u00020\u0013\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0014\u0018\u00010\u0012X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018\u00a8\u0006\u001b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/ticketing/CreateNewServiceCaseAction;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/ticketing/BaseServiceCaseAction;",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "popupProvider",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/contract/popup/BdPopupProvider;",
         "browserStarter",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/browser/BrowserStarter;",
         "serviceCaseDataCollector",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/ticketing/ServiceCaseDataCollector;",
         "uiExecutor",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/concurrent/UIExecutor;",
         "browserPopupProvider",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/browser/popup/BrowserPopupProvider;",
         "settings",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "(Lcom/bosch/ebike/diagnostic/common/bus/Bus;Lcom/bosch/ebike/diagnostic/bdp/ui/contract/popup/BdPopupProvider;Lcom/bosch/ebike/diagnostic/bdp/ui/browser/BrowserStarter;Lcom/bosch/ebike/diagnostic/bdp/ui/view/ticketing/ServiceCaseDataCollector;Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/concurrent/UIExecutor;Lcom/bosch/ebike/diagnostic/bdp/ui/browser/popup/BrowserPopupProvider;Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;)V",
         "serviceCaseMethod",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/crm/ServiceCaseServiceAddress$Methods;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/crm/ServiceCaseServiceAddress$CaseParameters;",
         "Lkotlin/Pair;",
         "Lcom/bosch/ebike/diagnostic/common/common/util/SubscribableProgress;",
         "Ljava/net/URI;",
         "getServiceCaseMethod",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/crm/ServiceCaseServiceAddress$Methods;",
         "action",
         "",
         "bdp-ui"
   }
)
public final class CreateNewServiceCaseAction extends BaseServiceCaseAction {
   @Nullable
   private final Methods<CaseParameters, Pair<SubscribableProgress, URI>> serviceCaseMethod;

   @Inject
   public CreateNewServiceCaseAction(
      @NotNull Bus bus,
      @NotNull BdPopupProvider popupProvider,
      @NotNull BrowserStarter browserStarter,
      @NotNull ServiceCaseDataCollector serviceCaseDataCollector,
      @NotNull UIExecutor uiExecutor,
      @NotNull BrowserPopupProvider browserPopupProvider,
      @NotNull Settings settings
   ) {
      super(bus, popupProvider, browserStarter, serviceCaseDataCollector, uiExecutor, browserPopupProvider, settings);
      Intrinsics.checkNotNullParameter(bus, "bus");
      Intrinsics.checkNotNullParameter(popupProvider, "popupProvider");
      Intrinsics.checkNotNullParameter(browserStarter, "browserStarter");
      Intrinsics.checkNotNullParameter(serviceCaseDataCollector, "serviceCaseDataCollector");
      Intrinsics.checkNotNullParameter(uiExecutor, "uiExecutor");
      Intrinsics.checkNotNullParameter(browserPopupProvider, "browserPopupProvider");
      Intrinsics.checkNotNullParameter(settings, "settings");
      this.serviceCaseMethod = (Methods<CaseParameters, Pair<SubscribableProgress, URI>>)(Object)CreateCase.INSTANCE;
   }

   @Override
   public void action() {
      BdPopupControl popup = this.getPopupProvider()
         .getServiceCaseCreate(this.getZipFileNameProperty().getValue(), UseCase.IBD_CREATE, it -> CreateNewServiceCaseAction.action$lambda$0(this, it));
      popup.show();
   }

   @Nullable
   @Override
   public Methods<CaseParameters, Pair<SubscribableProgress, URI>> getServiceCaseMethod() {
      return this.serviceCaseMethod;
   }

   private static final void action$lambda$0(CreateNewServiceCaseAction this$0, Pair it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullExpressionValue(it, "it");
      this$0.handleCreateServiceCasePopupResult(it);
   }
}
