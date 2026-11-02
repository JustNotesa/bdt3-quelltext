package com.bosch.ebike.diagnostic.bdp.ui.view.ticketing;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.BdpVersion.Methods.GetCurrentBdpVersion;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.crm.ServiceCaseServiceAddress.CaseParameters;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.crm.ServiceCaseServiceAddress.Methods;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Authentication.Methods.UpdateTokens;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.AccessToken;
import com.bosch.ebike.diagnostic.bdp.ui.browser.BrowserStarter;
import com.bosch.ebike.diagnostic.bdp.ui.browser.embedded.EmbeddedBrowserParams;
import com.bosch.ebike.diagnostic.bdp.ui.browser.popup.BrowserPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ErrorMessage;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import com.google.inject.Inject;
import com.vdurmont.semver4j.Semver;
import de.saxsys.mvvmfx.utils.commands.Action;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.util.Map;
import java.util.function.Consumer;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b'\u0018\u0000 I2\u00020\u0001:\u0001IB?\b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\u0002\u0010\u0010J\u0016\u0010(\u001a\u00020)2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00140+H\u0002J\b\u0010,\u001a\u00020)H&J\r\u0010-\u001a\u00020)H\u0000\u00a2\u0006\u0002\b.J\u0012\u0010/\u001a\u00020)2\b\u00100\u001a\u0004\u0018\u00010\u001eH\u0002J\u000e\u00101\u001a\b\u0012\u0004\u0012\u00020\u00140+H\u0004J\n\u00102\u001a\u0004\u0018\u000103H\u0004J\n\u00104\u001a\u0004\u0018\u000105H\u0002J\b\u00106\u001a\u000203H\u0002J\u0018\u00107\u001a\b\u0012\u0004\u0012\u000209082\b\u00100\u001a\u0004\u0018\u00010\u001eH\u0002J\u001a\u0010:\u001a\u00020)2\u0012\u0010;\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u0002030\u001cJ\u0017\u0010<\u001a\u00020)2\b\u0010;\u001a\u0004\u0018\u00010\u0014H\u0002\u00a2\u0006\u0002\u0010=J8\u0010>\u001a\u00020)2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00140+2 \u0010?\u001a\u001c\u0012\u0004\u0012\u00020A\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001c0@H\u0004J\u0010\u0010B\u001a\u00020)2\u0006\u0010C\u001a\u00020\u001eH\u0002J \u0010D\u001a\u00020)2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00140+2\b\u0010E\u001a\u0004\u0018\u000103H\u0002J \u0010F\u001a\u00020)2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00140+2\b\u00100\u001a\u0004\u0018\u00010\u001eH\u0002J\u0017\u0010G\u001a\u00020)2\b\u0010H\u001a\u0004\u0018\u00010\u0014H\u0002\u00a2\u0006\u0002\u0010=R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0002\u001a\u00020\u0003X\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\u00020\u0005X\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\b\u001a\u00020\tX\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R.\u0010\u0019\u001a\u001e\u0012\u0004\u0012\u00020\u001b\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001c\u0018\u00010\u001aX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\u001dX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\"\u001a\u00020#X\u0084\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'\u00a8\u0006J",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/ticketing/BaseServiceCaseAction;",
         "Lde/saxsys/mvvmfx/utils/commands/Action;",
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
         "getBus",
         "()Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "cancellingUpload",
         "",
         "getPopupProvider",
         "()Lcom/bosch/ebike/diagnostic/bdp/ui/contract/popup/BdPopupProvider;",
         "getServiceCaseDataCollector",
         "()Lcom/bosch/ebike/diagnostic/bdp/ui/view/ticketing/ServiceCaseDataCollector;",
         "serviceCaseMethod",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/crm/ServiceCaseServiceAddress$Methods;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/crm/ServiceCaseServiceAddress$CaseParameters;",
         "Lkotlin/Pair;",
         "Lcom/bosch/ebike/diagnostic/common/common/util/SubscribableProgress;",
         "Ljava/net/URI;",
         "getServiceCaseMethod",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/crm/ServiceCaseServiceAddress$Methods;",
         "subscribableProgress",
         "zipFileNameProperty",
         "Ljavafx/beans/property/StringProperty;",
         "getZipFileNameProperty",
         "()Ljavafx/beans/property/StringProperty;",
         "setZipFileNameProperty",
         "(Ljavafx/beans/property/StringProperty;)V",
         "abortedCase",
         "",
         "submittingPopup",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/contract/popup/BdPopupControl;",
         "action",
         "createAndShowSubmitAttachmentFailedPopup",
         "createAndShowSubmitAttachmentFailedPopup$bdp_ui",
         "createAndShowSubmitAttachmentSuccessfulPopup",
         "uriForBrowser",
         "createAndShowSubmittingAttachmentPopup",
         "generateDealerReportJson",
         "",
         "getAccessToken",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/AccessToken;",
         "getBdpVersion",
         "getLinkActionProperty",
         "Ljavafx/beans/property/ObjectProperty;",
         "Ljava/lang/Runnable;",
         "handleCreateServiceCasePopupResult",
         "result",
         "handleFailurePopupResult",
         "(Ljava/lang/Boolean;)V",
         "handleInitiateServiceCaseResult",
         "either",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "handleServiceCaseUri",
         "uri",
         "initiateServiceCase",
         "dealerReportJson",
         "manageSubscribableProgress",
         "onSubmittingPopupDone",
         "abort",
         "Companion",
         "bdp-ui"
   }
)
@ExperimentalUnsignedTypes
public abstract class BaseServiceCaseAction extends Action {
   @NotNull
   public static final BaseServiceCaseAction.Companion Companion = new BaseServiceCaseAction.Companion(null);
   @NotNull
   private final Bus bus;
   @NotNull
   private final BdPopupProvider popupProvider;
   @NotNull
   private final BrowserStarter browserStarter;
   @NotNull
   private final ServiceCaseDataCollector serviceCaseDataCollector;
   @NotNull
   private final UIExecutor uiExecutor;
   @NotNull
   private final BrowserPopupProvider browserPopupProvider;
   @NotNull
   private final Settings settings;
   @NotNull
   private StringProperty zipFileNameProperty;
   @Nullable
   private SubscribableProgress subscribableProgress;
   private boolean cancellingUpload;
   private static final Logger LOGGER = LoggerFactory.getLogger(BaseServiceCaseAction.class);
   @NotNull
   public static final String ZIPFILE_NAME = "eBike_report.zip";

   @Inject
   public BaseServiceCaseAction(
      @NotNull Bus bus,
      @NotNull BdPopupProvider popupProvider,
      @NotNull BrowserStarter browserStarter,
      @NotNull ServiceCaseDataCollector serviceCaseDataCollector,
      @NotNull UIExecutor uiExecutor,
      @NotNull BrowserPopupProvider browserPopupProvider,
      @NotNull Settings settings
   ) {
      super();
      Intrinsics.checkNotNullParameter(bus, "bus");
      Intrinsics.checkNotNullParameter(popupProvider, "popupProvider");
      Intrinsics.checkNotNullParameter(browserStarter, "browserStarter");
      Intrinsics.checkNotNullParameter(serviceCaseDataCollector, "serviceCaseDataCollector");
      Intrinsics.checkNotNullParameter(uiExecutor, "uiExecutor");
      Intrinsics.checkNotNullParameter(browserPopupProvider, "browserPopupProvider");
      Intrinsics.checkNotNullParameter(settings, "settings");
      this.bus = bus;
      this.popupProvider = popupProvider;
      this.browserStarter = browserStarter;
      this.serviceCaseDataCollector = serviceCaseDataCollector;
      this.uiExecutor = uiExecutor;
      this.browserPopupProvider = browserPopupProvider;
      this.settings = settings;
      this.zipFileNameProperty = new SimpleStringProperty();
      this.serviceCaseDataCollector.startSubscriptions();
      this.zipFileNameProperty.set("eBike_report.zip");
   }

   @NotNull
   protected final Bus getBus() {
      return this.bus;
   }

   @NotNull
   protected final BdPopupProvider getPopupProvider() {
      return this.popupProvider;
   }

   @NotNull
   protected final ServiceCaseDataCollector getServiceCaseDataCollector() {
      return this.serviceCaseDataCollector;
   }

   @NotNull
   protected final StringProperty getZipFileNameProperty() {
      return this.zipFileNameProperty;
   }

   protected final void setZipFileNameProperty(@NotNull StringProperty $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.zipFileNameProperty = $set$$$;
   }

   @Nullable
   public abstract Methods<CaseParameters, Pair<SubscribableProgress, URI>> getServiceCaseMethod();

   @Override
   public abstract void action();

   public final void handleCreateServiceCasePopupResult(@NotNull Pair<Boolean, String> result) {
      Intrinsics.checkNotNullParameter(result, "result");
      if (Intrinsics.areEqual(Boolean.TRUE, result.getFirst())) {
         this.uiExecutor.execute(() -> handleCreateServiceCasePopupResult$lambda$0(this));
      }
   }

   @NotNull
   protected final BdPopupControl<Boolean> createAndShowSubmittingAttachmentPopup() {
      LOGGER.debug("Continue action for service case triggered");
      this.cancellingUpload = false;
      BdPopupControl popup = this.popupProvider
         .getSubmittingAttachment(
            this.zipFileNameProperty.getValue(), (Consumer<Boolean>)(it) -> createAndShowSubmittingAttachmentPopup$lambda$1(this, it)
         );
      popup.show();
      Intrinsics.checkNotNullExpressionValue(popup, "popup");
      return popup;
   }

   private final void onSubmittingPopupDone(Boolean abort) {
      if (Intrinsics.areEqual(Boolean.TRUE, abort)) {
         LOGGER.info("Cancel button clicked!");
         this.cancellingUpload = true;
         if (this.subscribableProgress != null) {
            SubscribableProgress progressValue = this.subscribableProgress;
            Intrinsics.checkNotNull(this.subscribableProgress);
            progressValue.abort();
         }
      }
   }

   private final void initiateServiceCase(BdPopupControl<Boolean> submittingPopup, String dealerReportJson) {
      if (this.getServiceCaseMethod() != null) {
         Map bctBbpData = this.serviceCaseDataCollector.getBctBbpDataProperty().get();
         Map metaData = this.serviceCaseDataCollector.getMetaDataProperty().get();
         Bus busValue = this.bus;
         Methods serviceCaseMethod = this.getServiceCaseMethod();
         Intrinsics.checkNotNull(serviceCaseMethod);
         busValue.rpcAsync(
            serviceCaseMethod,
            new CaseParameters(dealerReportJson, bctBbpData, metaData, this::handleServiceCaseUri),
            new BaseServiceCaseAction.initiateServiceCase$2(this, submittingPopup)
         );
      } else {
         LOGGER.warn("Service case method was null.");
         Either errorResult = Either.left(new ErrorMessage("Service case method was null."));
         Intrinsics.checkNotNullExpressionValue(errorResult, "left(ErrorResult.ErrorMe\u2026 case method was null.\"))");
         this.handleInitiateServiceCaseResult(submittingPopup, errorResult);
      }
   }

   private final void handleServiceCaseUri(URI uri) {
      if (this.settings.get(Setting.EnableEmbeddedBrowser)) {
         String bdpVersion = this.getBdpVersion();
         AccessToken token = this.getAccessToken();
         EmbeddedBrowserParams browserParams = new EmbeddedBrowserParams(
            uriToUrl(uri), "bdp/" + bdpVersion, token != null ? token.encodedForm() : null, BaseServiceCaseAction::handleServiceCaseUri$lambda$2
         );
         this.uiExecutor.execute(() -> handleServiceCaseUri$lambda$3(this, browserParams));
      } else {
         browseToUri(uri);
      }
   }

   // Kotlin: URI.toURL() wirft MalformedURLException ungeprueft weiter; handleServiceCaseUri hat im Bytecode
   // keine Exception-Tabelle -> Ausnahme hier unveraendert weiterreichen.
   private static URL uriToUrl(URI uri) {
      try {
         return uri.toURL();
      } catch (MalformedURLException e) {
         throw BaseServiceCaseAction.<RuntimeException>sneakyThrow(e);
      }
   }

   // Kotlin: BrowserStarter.browseTo wirft IOException ungeprueft weiter (keine Exception-Tabelle im Bytecode).
   private void browseToUri(URI uri) {
      try {
         this.browserStarter.browseTo(uri);
      } catch (IOException e) {
         throw BaseServiceCaseAction.<RuntimeException>sneakyThrow(e);
      }
   }

   @SuppressWarnings("unchecked")
   private static <E extends Throwable> E sneakyThrow(Throwable e) throws E {
      throw (E)e;
   }

   private final String getBdpVersion() {
      String bdpVersion = this.bus.rpcSync(GetCurrentBdpVersion.INSTANCE).orElse(new Semver("0.0.0")).toString();
      Intrinsics.checkNotNullExpressionValue(bdpVersion, "bus.rpcSync(BdpVersion.M\u2026mver(\"0.0.0\")).toString()");
      return bdpVersion;
   }

   private final AccessToken getAccessToken() {
      AccessToken token = this.bus.read(com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Authentication.DataPoints.AccessToken.INSTANCE);
      if (token != null && token.hasExpired()) {
         LOGGER.debug("Token expired, refreshing...");
         this.bus.rpcSync(UpdateTokens.INSTANCE, Unit.INSTANCE);
         token = this.bus.read(com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Authentication.DataPoints.AccessToken.INSTANCE);
      }

      if ((token != null ? token.encodedForm() : null) == null) {
         LOGGER.error("Access token (JWT) is null");
      }

      return token;
   }

   protected final void handleInitiateServiceCaseResult(
      @NotNull BdPopupControl<Boolean> submittingPopup, @NotNull Either<ErrorResult, Pair<SubscribableProgress, URI>> either
   ) {
      Intrinsics.checkNotNullParameter(submittingPopup, "submittingPopup");
      Intrinsics.checkNotNullParameter(either, "either");
      if (either.isLeft()) {
         ErrorResult e = (ErrorResult)either.getLeft();
         LOGGER.warn("Error in ticket: {}", e);
         this.abortedCase(submittingPopup);
      } else {
         Pair progressAndUri = (Pair)either.getRight();
         SubscribableProgress first = (SubscribableProgress)progressAndUri.component1();
         URI uriForBrowser = (URI)progressAndUri.component2();
         this.subscribableProgress = first;
         this.manageSubscribableProgress(submittingPopup, uriForBrowser);
      }
   }

   private final void manageSubscribableProgress(BdPopupControl<Boolean> submittingPopup, URI uriForBrowser) {
      if (this.cancellingUpload) {
         SubscribableProgress progressValue = this.subscribableProgress;
         Intrinsics.checkNotNull(this.subscribableProgress);
         progressValue.abort();
      }

      SubscribableProgress progressValue = this.subscribableProgress;
      Intrinsics.checkNotNull(this.subscribableProgress);
      progressValue.subscribeAndReadProgress(BaseServiceCaseAction::manageSubscribableProgress$lambda$4);
      progressValue = this.subscribableProgress;
      Intrinsics.checkNotNull(this.subscribableProgress);
      progressValue.subscribeAndReadCompleted(
         (Consumer<Boolean>)(isCompleted) -> manageSubscribableProgress$lambda$5(this, submittingPopup, uriForBrowser, isCompleted)
      );
      progressValue = this.subscribableProgress;
      Intrinsics.checkNotNull(this.subscribableProgress);
      progressValue.subscribeAndReadAborted((Consumer<ErrorResult>)(aborted) -> manageSubscribableProgress$lambda$6(this, submittingPopup, aborted));
   }

   private final void abortedCase(BdPopupControl<Boolean> submittingPopup) {
      if (!this.cancellingUpload) {
         submittingPopup.close(false);
         this.createAndShowSubmitAttachmentFailedPopup$bdp_ui();
      }
   }

   private final void createAndShowSubmitAttachmentSuccessfulPopup(URI uriForBrowser) {
      this.popupProvider
         .getSubmitAttachmentSuccessful(
            this.zipFileNameProperty.getValue(),
            this.getLinkActionProperty(uriForBrowser),
            BaseServiceCaseAction::createAndShowSubmitAttachmentSuccessfulPopup$lambda$7
         )
         .show();
   }

   private final ObjectProperty<Runnable> getLinkActionProperty(URI uriForBrowser) {
      return new SimpleObjectProperty<Runnable>((Runnable)() -> getLinkActionProperty$lambda$8(uriForBrowser, this));
   }

   public final void createAndShowSubmitAttachmentFailedPopup$bdp_ui() {
      this.popupProvider
         .getSubmitAttachmentFailed(
            this.zipFileNameProperty.getValue(), (Consumer<Boolean>)(it) -> createAndShowSubmitAttachmentFailedPopup$lambda$9(this, it)
         )
         .show();
   }

   private final void handleFailurePopupResult(Boolean result) {
      LOGGER.debug("Failed to create the attachment for a service case");
      if (Intrinsics.areEqual(Boolean.TRUE, result)) {
         this.action();
      }
   }

   @Nullable
   protected final String generateDealerReportJson() {
      return this.serviceCaseDataCollector.getDealerReportJsonString();
   }

   private static final void handleCreateServiceCasePopupResult$lambda$0(BaseServiceCaseAction this$0) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      BdPopupControl submittingPopup = this$0.createAndShowSubmittingAttachmentPopup();
      this$0.initiateServiceCase(submittingPopup, this$0.generateDealerReportJson());
   }

   private static final void createAndShowSubmittingAttachmentPopup$lambda$1(BaseServiceCaseAction this$0, Boolean it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      this$0.onSubmittingPopupDone(it);
   }

   private static final void handleServiceCaseUri$lambda$2(Boolean wasSuccessful) {
      Intrinsics.checkNotNullParameter(wasSuccessful, "wasSuccessful");
      LOGGER.info("Create/edit case: success=" + wasSuccessful);
   }

   private static final void handleServiceCaseUri$lambda$3(BaseServiceCaseAction this$0, EmbeddedBrowserParams $browserParams) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($browserParams, "$browserParams");
      BdPopupControl popup = this$0.browserPopupProvider.getEmbeddedBrowserPopup($browserParams);
      popup.show();
   }

   private static final void manageSubscribableProgress$lambda$4(double p) {
      LOGGER.debug("Upload progress: {}", p);
   }

   private static final void manageSubscribableProgress$lambda$5(
      BaseServiceCaseAction this$0, BdPopupControl $submittingPopup, URI $uriForBrowser, boolean isCompleted
   ) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($submittingPopup, "$submittingPopup");
      if (Intrinsics.areEqual(Boolean.TRUE, isCompleted)) {
         SubscribableProgress progressValue = this$0.subscribableProgress;
         Intrinsics.checkNotNull(this$0.subscribableProgress);
         if (!progressValue.isAborted()) {
            $submittingPopup.close(false);
            if (!this$0.settings.get(Setting.EnableEmbeddedBrowser)) {
               this$0.createAndShowSubmitAttachmentSuccessfulPopup($uriForBrowser);
            }

            LOGGER.info("upload completed: {}", true);
            this$0.subscribableProgress = null;
         }
      }
   }

   private static final void manageSubscribableProgress$lambda$6(BaseServiceCaseAction this$0, BdPopupControl $submittingPopup, ErrorResult aborted) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($submittingPopup, "$submittingPopup");
      if (aborted != null) {
         this$0.abortedCase($submittingPopup);
         this$0.subscribableProgress = null;
      }
   }

   private static final void createAndShowSubmitAttachmentSuccessfulPopup$lambda$7(Void it) {
      LOGGER.debug("Progress completed");
   }

   private static final void getLinkActionProperty$lambda$8(URI $uriForBrowser, BaseServiceCaseAction this$0) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      if ($uriForBrowser != null) {
         try {
            this$0.browserStarter.browseTo($uriForBrowser);
         } catch (IOException e) {
            LOGGER.error("Could not open browser at {}", $uriForBrowser);
         }
      }
   }

   private static final void createAndShowSubmitAttachmentFailedPopup$lambda$9(BaseServiceCaseAction this$0, Boolean it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      this$0.handleFailurePopupResult(it);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/view/ticketing/BaseServiceCaseAction$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "ZIPFILE_NAME",
            "",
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
   static final class initiateServiceCase$2
      extends Lambda<Unit>
      implements Function1<Either<ErrorResult, Pair<? extends SubscribableProgress, ? extends URI>>, Unit> {
      final BaseServiceCaseAction this$0;
      final BdPopupControl<Boolean> $submittingPopup;

      initiateServiceCase$2(BaseServiceCaseAction $receiver, BdPopupControl $submittingPopup) {
         super(1);
         this.this$0 = $receiver;
         this.$submittingPopup = $submittingPopup;
      }

      // Kotlin: void invoke(Either) + Bruecke Object invoke(Object); in Java zusammengefasst
      @NotNull
      @Override
      public final Unit invoke(@NotNull Either<ErrorResult, Pair<? extends SubscribableProgress, ? extends URI>> either) {
         Intrinsics.checkNotNullParameter(either, "either");
         this.this$0.handleInitiateServiceCaseResult(this.$submittingPopup, (Either)either);
         return Unit.INSTANCE;
      }
   }
}
