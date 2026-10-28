package com.bosch.ebike.diagnostic.bdp.ui.view.cloudservice.tile.changerequest;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.remotebike.RemoteBikeConfiguration.OemDownloadConfigurationResult;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.remotebike.RemoteBikeConfiguration.Errors.RequestRejected;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.remotebike.RemoteBikeConfiguration.Errors.SchemaVersionMismatch;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.remotebike.RemoteBikeConfiguration.Errors.TicketNotFound;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.remotebike.RemoteBikeConfiguration.Methods.OemDownloadConfiguration;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.control.labeltext.BdLabelTextProperty;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.ui.application.BdCustomFileChooser;
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModuleViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.ModuleId;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.contract.progress.ProgressSpinnerTexts;
import com.bosch.ebike.diagnostic.bdp.ui.data.errordialog.ErrorDialogType;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import java.util.concurrent.CompletableFuture;
import javafx.beans.binding.StringBinding;
import javax.inject.Inject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ChangeRequestTileViewModel extends BdModuleViewModel {
   private static final Logger LOGGER = LoggerFactory.getLogger(ChangeRequestTileViewModel.class);
   private final BdPopupProvider popupProvider;
   private final ChangeRequestTileViewTexts textProperties;
   private final BdLabelTextProperty caseNumberLabelTextProperty = new BdLabelTextProperty();
   private final BdButtonProperty downloadButtonProperty = new BdButtonProperty();
   @Inject
   private BdCustomFileChooser fileChooser;

   @Inject
   public ChangeRequestTileViewModel(BdPropertiesFactory propertiesFactory, BdPopupProvider popupProvider, Bus bus, UIExecutor uiExecutor) {
      super(bus, uiExecutor, ModuleId.CHANGE_REQUEST);
      this.textProperties = propertiesFactory.createTextProperties(ChangeRequestTileViewTexts.class);
      this.popupProvider = popupProvider;
   }

   @Override
   public void init() {
      super.init();
      this.bindTexts();
      this.bindProperties();
   }

   private void bindProperties() {
      this.downloadButtonProperty.disableProperty().bind(this.caseNumberLabelTextProperty().textProperty().isEmpty());
   }

   private void bindTexts() {
      this.caseNumberLabelTextProperty.labelTextProperty().bind(this.textProperties.operationNumber());
      this.downloadButtonProperty.labelTextProperty().bind(this.textProperties().loadRequest());
   }

   public BdLabelTextProperty caseNumberLabelTextProperty() {
      return this.caseNumberLabelTextProperty;
   }

   public ChangeRequestTileViewTexts textProperties() {
      return this.textProperties;
   }

   public BdButtonProperty downloadButtonProperty() {
      return this.downloadButtonProperty;
   }

   public void onLoadRequestButtonClicked() {
      CompletableFuture<Either<ErrorResult, OemDownloadConfigurationResult>> progressFuture = this.getBus()
         .rpcAsync(OemDownloadConfiguration.INSTANCE, this.caseNumberLabelTextProperty.textProperty().get());
      SubscribableProgress progress = SubscribableProgress.fromEitherFuture(progressFuture);
      BdPopupControl<Void> popup = this.popupProvider.getChangeRequestProgressSpinner(new ProgressSpinnerTexts() {
         @Override
         public StringBinding header() {
            return ChangeRequestTileViewModel.this.textProperties.downloadingHeader();
         }

         @Override
         public StringBinding progress() {
            return ChangeRequestTileViewModel.this.textProperties.downloadingBody();
         }
      }, progress);
      popup.show();
      progressFuture.whenComplete(
         (result, t) -> result.handle(
            error -> {
               EitherUtils.log(LOGGER, error, "Error loading IBD configuration data.");
               if (error == TicketNotFound.INSTANCE) {
                  this.popupProvider.getErrorDialog(new ErrorDialogType.TicketNotFoundOem()).show();
               } else {
                  String errorDescription;
                  if (error == SchemaVersionMismatch.INSTANCE) {
                     errorDescription = this.textProperties.errorLoadingIbdConfigDescriptionOutdatedBdp().get();
                  } else if (error instanceof RequestRejected) {
                     errorDescription = this.textProperties.requestAlreadyRejected().get();
                  } else {
                     errorDescription = this.textProperties.errorLoadingIbdConfigDescription().get();
                  }

                  this.getUIExecutor().execute(() -> this.popupProvider.getErrorDialog(new ErrorDialogType.CrIbdLoadingError(errorDescription)).show());
               }
            },
            dataFromCloud -> {
               BdPopupControl<Boolean> tilePopup = this.popupProvider
                  .getTicketDetailsIntegration(this.caseNumberLabelTextProperty.textProperty().get(), dataFromCloud);
               tilePopup.show();
            }
         )
      );
   }
}
