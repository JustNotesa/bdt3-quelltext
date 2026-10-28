package com.bosch.ebike.diagnostic.bdp.ui.view.checkupdate.request;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.remotebike.RemoteBikeConfiguration.ComponentId;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.remotebike.RemoteBikeConfiguration.IbdDownloadConfigurationResult;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.remotebike.RemoteBikeConfiguration.OemToIbdPayload;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.remotebike.RemoteBikeConfiguration.Errors.NotProcessedByOem;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.remotebike.RemoteBikeConfiguration.Errors.RequestRejected;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.remotebike.RemoteBikeConfiguration.Errors.TicketNotFound;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.remotebike.RemoteBikeConfiguration.Methods.IbdDownloadConfiguration;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.IdentificationData;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.configuration.RemoteBikeConfigurationService;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.control.labeltext.BdLabelTextProperty;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.contract.progress.ProgressSpinnerTexts;
import com.bosch.ebike.diagnostic.bdp.ui.data.errordialog.ErrorDialogType;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import com.bosch.ebike.diagnostic.service.bes3.Bes3BusBikeInformationService;
import com.bosch.ebike.diagnostic.service.bes3.bike.Bes3ComponentAdapter;
import de.saxsys.mvvmfx.utils.commands.Action;
import de.saxsys.mvvmfx.utils.commands.Command;
import de.saxsys.mvvmfx.utils.commands.DelegateCommand;
import java.text.MessageFormat;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.StringProperty;
import javax.inject.Inject;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CheckUpdateRequestViewModel implements BdViewModel {
   private static final Logger LOGGER = LoggerFactory.getLogger(CheckUpdateRequestViewModel.class);
   private final BdPropertiesFactory propertiesFactory;
   @Inject
   protected Bus bus;
   @Inject
   private BdPopupProvider popupProvider;
   @Inject
   private UIExecutor uiExecutor;
   @Inject
   private LanguageWrapper languageWrapper;
   @Inject
   private SharedProperties sharedProperties;
   @Inject
   private Bes3BusBikeInformationService bikeInformationService;
   private CheckUpdateRequestTexts textProperties;
   private final BdButtonProperty abortButtonProperty = new BdButtonProperty();
   private final BdButtonProperty submitButtonProperty = new BdButtonProperty();
   private final BdLabelTextProperty transactionId = new BdLabelTextProperty();
   private Optional<Consumer<IbdDownloadConfigurationResult>> switchToBikeTransferCommand = Optional.empty();
   private Optional<Command> closeCommand = Optional.empty();

   @Inject
   public CheckUpdateRequestViewModel(BdPropertiesFactory propertiesFactory) {
      this.propertiesFactory = propertiesFactory;
   }

   @Override
   public void init() {
      this.textProperties = this.propertiesFactory.createTextProperties(CheckUpdateRequestTexts.class);
      this.transactionId.labelTextProperty().bind(this.textProperties.processNumberTextFieldHeader());
      this.abortButtonProperty.labelTextProperty().bind(this.textProperties.abortButton());
      this.submitButtonProperty.labelTextProperty().bind(this.textProperties.submitButton());
      this.submitButtonProperty.disableProperty().bind(this.transactionId.textProperty().isEmpty());
   }

   public void onSubmitButtonClicked() {
      if (!StringUtils.isBlank(this.transactionId.textProperty().get())) {
         CompletableFuture<Either<ErrorResult, IbdDownloadConfigurationResult>> progressFuture = this.bus
            .rpcAsync(IbdDownloadConfiguration.INSTANCE, this.transactionId.textProperty().get());
         SubscribableProgress progress = SubscribableProgress.fromEitherFuture(progressFuture);
         BdPopupControl<Void> popup = this.popupProvider.getUpdateRequestProgressSpinner(new ProgressSpinnerTexts() {
            @Override
            public StringBinding header() {
               return CheckUpdateRequestViewModel.this.textProperties.downloadingHeader();
            }

            @Override
            public StringBinding progress() {
               return CheckUpdateRequestViewModel.this.textProperties.downloadingBody();
            }
         }, progress);
         popup.show();
         progressFuture.whenComplete((result, t) -> this.uiExecutor.execute(() -> result.handle(e -> {
            EitherUtils.log(LOGGER, e);
            boolean clickAbort = true;
            BdPopupControl<Void> errorDialog;
            if (e instanceof NotProcessedByOem notProcessed) {
               errorDialog = this.createTicketNotProcessedPopup(notProcessed);
            } else if (e == TicketNotFound.INSTANCE) {
               clickAbort = false;
               errorDialog = this.createTicketNotFoundPopup();
            } else if (e instanceof RequestRejected rejected) {
               errorDialog = this.createTicketRejected(rejected);
            } else {
               errorDialog = this.createUnknownErrorOccuredPopup();
            }

            errorDialog.show();
            if (clickAbort) {
               this.onAbortButtonClicked();
            }
         }, data -> this.handleSuccessfulDownload(data))));
      }
   }

   private void handleSuccessfulDownload(IbdDownloadConfigurationResult data) {
      List<StringBinding> mismatchComponents = this.identificationDataMatches(data.getPayload().getComponentIdentifications());
      if (mismatchComponents.isEmpty() && this.systemIdsMatch(data.getPayload())) {
         LOGGER.info("Valid eBike information found");
         this.uiExecutor.execute(() -> this.switchToBikeTransferCommand.ifPresent(it -> it.accept(data)));
      } else {
         LOGGER.error("Bike information missmatch");
         this.onAbortButtonClicked();
         BdPopupControl<Void> errorPopup = this.createNoValidEBikeInformationPopup(mismatchComponents);
         errorPopup.show();
      }
   }

   private BdPopupControl<Void> createTicketNotFoundPopup() {
      return this.popupProvider.getErrorDialog(new ErrorDialogType.TicketNotFoundIbd());
   }

   private BdPopupControl<Void> createTicketNotProcessedPopup(NotProcessedByOem response) {
      return this.popupProvider.getErrorDialog(new ErrorDialogType.TicketNotProcessed(response.getInternalReference()));
   }

   private BdPopupControl<Void> createTicketRejected(RequestRejected response) {
      return this.popupProvider.getErrorDialog(new ErrorDialogType.TicketRejected(response.getInternalReference(), response.getReason()));
   }

   private BdPopupControl<Void> createUnknownErrorOccuredPopup() {
      return this.popupProvider.getErrorDialog(new ErrorDialogType.CrUnknownError());
   }

   @Nullable
   public BdPopupControl<Void> createNoValidEBikeInformationPopupIfMissmatch(OemToIbdPayload payload) {
      List<StringBinding> missmatches = this.identificationDataMatches(payload.getComponentIdentifications());
      return missmatches.isEmpty() ? null : this.createNoValidEBikeInformationPopup(missmatches);
   }

   private BdPopupControl<Void> createNoValidEBikeInformationPopup(List<StringBinding> components) {
      return this.popupProvider.getErrorDialog(new ErrorDialogType.CrNoValidEbikeInfo(this.generateSubDescription(components)));
   }

   @NotNull
   private String generateSubDescription(List<StringBinding> components) {
      return Bindings.createStringBinding(
            () -> MessageFormat.format(
               this.textProperties.componentIsFailingOrMissing().get(), components.stream().map(StringBinding::get).collect(Collectors.joining(", "))
            ),
            this.languageWrapper.selectedLanguageProperty()
         )
         .get();
   }

   private boolean systemIdsMatch(OemToIbdPayload payload) {
      UUID brcId = this.bus.read(RemoteControl.INSTANCE.getDataPoints().getBikeId());
      UUID bduId = this.bus.read(DriveUnit.INSTANCE.getDataPoints().getBikeId());
      return Objects.equals(brcId, payload.getOldBrcSystemId()) && Objects.equals(bduId, payload.getOldBduSystemId());
   }

   private List<StringBinding> identificationDataMatches(Map<ComponentId, IdentificationData> idData) {
      return idData.entrySet()
         .stream()
         .map(
            entry -> {
               Component c = RemoteBikeConfigurationService.componentIdToBikeComponent(entry.getKey());
               Bes3ComponentAdapter adapter = this.bikeInformationService.getComponentAdapter(c);
               IdentificationData identificationDataFromBike = adapter.getIdentificationData()
                  .observeLeft(EitherUtils.log(LOGGER, "Error reading data from " + c))
                  .orElse(null);
               return !Objects.equals(entry.getValue(), identificationDataFromBike) ? entry.getValue().getProductCode() : null;
            }
         )
         .filter(Objects::nonNull)
         .map(this.sharedProperties::productCodeToComponentPseudoName)
         .collect(Collectors.toList());
   }

   public void onAbortButtonClicked() {
      this.closeCommand.ifPresent(Command::execute);
   }

   public void setSwitchToBikeTransferAction(Consumer<IbdDownloadConfigurationResult> switchToBikeTransferAction) {
      this.switchToBikeTransferCommand = Optional.of(switchToBikeTransferAction);
   }

   public void setCloseAction(Action closeAction) {
      this.closeCommand = Optional.of(new DelegateCommand(() -> closeAction));
   }

   public CheckUpdateRequestTexts getTextProperties() {
      return this.textProperties;
   }

   public StringProperty getServiceCaseId() {
      return this.transactionId.textProperty();
   }

   public BdLabelTextProperty transactionIdProperty() {
      return this.transactionId;
   }

   public BdButtonProperty abortButtonProperty() {
      return this.abortButtonProperty;
   }

   public BdButtonProperty submitButtonProperty() {
      return this.submitButtonProperty;
   }
}
