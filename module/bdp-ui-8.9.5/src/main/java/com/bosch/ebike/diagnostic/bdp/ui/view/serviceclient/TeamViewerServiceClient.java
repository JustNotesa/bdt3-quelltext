package com.bosch.ebike.diagnostic.bdp.ui.view.serviceclient;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.teamviewer.TeamViewerInteraction.Methods.IsToolInstalled;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.teamviewer.TeamViewerInteraction.Methods.StartTool;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.util.function.Consumer;
import kotlin.Unit;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
public class TeamViewerServiceClient {
   private static final Logger LOGGER = LoggerFactory.getLogger(TeamViewerServiceClient.class);
   private final Bus bus;
   private final BdPopupProvider popupProvider;
   @Inject
   private BdPropertiesFactory propertiesFactory;

   @Inject
   public TeamViewerServiceClient(Bus bus, BdPopupProvider popupProvider) {
      this.bus = bus;
      this.popupProvider = popupProvider;
   }

   public void runTeamViewer() {
      this.bus.rpcAsync(IsToolInstalled.INSTANCE, null, (Consumer<Either<ErrorResult, Boolean>>) either -> either.handle(this::onIsToolInstalledServiceFailure, this::onIsToolInstalledServiceSuccess));
   }

   private void onIsToolInstalledServiceFailure(ErrorResult error) {
      LOGGER.warn("Is TeamViewer installed service failed '{}'", error);
      this.showMissingTeamViewerInstallationPopup();
   }

   private void onIsToolInstalledServiceSuccess(Boolean isToolInstalled) {
      if (!isToolInstalled) {
         LOGGER.warn("TeamViewer is not installed!");
         this.showMissingTeamViewerInstallationPopup();
      } else {
         this.onTeamViewerInstalled();
      }
   }

   private void showMissingTeamViewerInstallationPopup() {
      BdPopupControl<Void> missingTeamViewerPopup = this.popupProvider.getMissingTeamViewer();
      missingTeamViewerPopup.show();
   }

   private void onTeamViewerInstalled() {
      this.bus.rpcAsync(StartTool.INSTANCE, null, (Consumer<Either<ErrorResult, Unit>>) either -> either.handle(this::onStartToolServiceFailure, unit -> this.onStartToolServiceSuccess()));
   }

   private void onStartToolServiceFailure(ErrorResult error) {
      EitherUtils.log(LOGGER, error, "TeamViewer starting failed");
   }

   private void onStartToolServiceSuccess() {
      LOGGER.info("Started TeamViewer");
   }
}
