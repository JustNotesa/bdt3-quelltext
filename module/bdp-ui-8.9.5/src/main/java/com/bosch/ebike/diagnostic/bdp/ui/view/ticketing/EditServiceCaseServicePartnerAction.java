package com.bosch.ebike.diagnostic.bdp.ui.view.ticketing;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.crm.ServiceCaseServiceAddress.CaseParameters;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.crm.ServiceCaseServiceAddress.Methods;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.crm.ServiceCaseServiceAddress.UpdateCaseSpParameters;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.crm.ServiceCaseServiceAddress.Methods.UpdateCaseServicePartner;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicecase.ServiceCaseService.UseCase;
import com.bosch.ebike.diagnostic.bdp.ui.browser.BrowserStarter;
import com.bosch.ebike.diagnostic.bdp.ui.browser.popup.BrowserPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import com.google.inject.Inject;
import java.net.URI;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B?\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\u0002\u0010\u0010J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\u001c\u0010\u001b\u001a\u00020\u001a2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e0\u0014H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R0\u0010\u0011\u001a\u001e\u0012\u0004\u0012\u00020\u0013\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0014\u0018\u00010\u0012X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018\u00a8\u0006\u001f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/ticketing/EditServiceCaseServicePartnerAction;",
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
         "handleEditServiceCasePopupResult",
         "result",
         "",
         "",
         "bdp-ui"
   }
)
public final class EditServiceCaseServicePartnerAction extends BaseServiceCaseAction {
   @NotNull
   private final BrowserStarter browserStarter;
   // Kotlin: "override val serviceCaseMethod: ... = null" - der Compiler schreibt das null nicht ins Feld
   // (Feld bleibt auf dem Default null); in Java muss der Final-Wert deshalb explizit gesetzt werden.
   @Nullable
   private final Methods<CaseParameters, Pair<SubscribableProgress, URI>> serviceCaseMethod = null;

   @Inject
   public EditServiceCaseServicePartnerAction(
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
      this.browserStarter = browserStarter;
   }

   @Override
   public void action() {
      BdPopupControl popup = this.getPopupProvider()
         .getServiceCaseCreate(this.getZipFileNameProperty().getValue(), UseCase.SP_UPDATE, it -> EditServiceCaseServicePartnerAction.action$lambda$0(this, it));
      popup.show();
   }

   private final void handleEditServiceCasePopupResult(Pair<Boolean, String> result) {
      if (Intrinsics.areEqual(Boolean.TRUE, result.getFirst())) {
         BdPopupControl submittingAttachmentPopup = this.createAndShowSubmittingAttachmentPopup();
         String salesforceId = (String)result.getSecond();
         Map bctBbpData = this.getServiceCaseDataCollector().getBctBbpDataProperty().getValue();
         Map metaData = this.getServiceCaseDataCollector().getMetaDataProperty().getValue();
         this.getBus()
            .rpcAsync(
               UpdateCaseServicePartner.INSTANCE,
               new UpdateCaseSpParameters(salesforceId, this.generateDealerReportJson(), bctBbpData, metaData, this.browserStarter::browseTo),
               new EditServiceCaseServicePartnerAction.handleEditServiceCasePopupResult$2(this, submittingAttachmentPopup)
            );
      }
   }

   @Nullable
   @Override
   public Methods<CaseParameters, Pair<SubscribableProgress, URI>> getServiceCaseMethod() {
      return this.serviceCaseMethod;
   }

   private static final void action$lambda$0(EditServiceCaseServicePartnerAction this$0, Pair it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullExpressionValue(it, "it");
      this$0.handleEditServiceCasePopupResult(it);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012 \u0010\u0002\u001a\u001c\u0012\u0004\u0012\u00020\u0004\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00050\u0003H\n\u00a2\u0006\u0002\b\b",
      d2 = {
            "<anonymous>",
            "",
            "either",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "Lkotlin/Pair;",
            "Lcom/bosch/ebike/diagnostic/common/common/util/SubscribableProgress;",
            "Ljava/net/URI;",
            "invoke"
      }
   )
   static final class handleEditServiceCasePopupResult$2
      extends Lambda<Unit>
      implements Function1<Either<ErrorResult, Pair<? extends SubscribableProgress, ? extends URI>>, Unit> {
      final EditServiceCaseServicePartnerAction this$0;
      final BdPopupControl<Boolean> $submittingAttachmentPopup;

      handleEditServiceCasePopupResult$2(EditServiceCaseServicePartnerAction $receiver, BdPopupControl $submittingAttachmentPopup) {
         super(1);
         this.this$0 = $receiver;
         this.$submittingAttachmentPopup = $submittingAttachmentPopup;
      }

      // Kotlin: void invoke(Either) + Bruecke Object invoke(Object); in Java zusammengefasst
      @NotNull
      @Override
      public final Unit invoke(@NotNull Either<ErrorResult, Pair<? extends SubscribableProgress, ? extends URI>> either) {
         Intrinsics.checkNotNullParameter(either, "either");
         this.this$0.handleInitiateServiceCaseResult(this.$submittingAttachmentPopup, (Either)either);
         return Unit.INSTANCE;
      }
   }
}
