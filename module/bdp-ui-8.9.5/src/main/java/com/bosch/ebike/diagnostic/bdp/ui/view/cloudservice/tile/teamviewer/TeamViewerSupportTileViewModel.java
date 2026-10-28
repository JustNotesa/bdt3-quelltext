package com.bosch.ebike.diagnostic.bdp.ui.view.cloudservice.tile.teamviewer;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.property.BdLinkProperty;
import com.bosch.ebike.diagnostic.bdp.ui.view.serviceclient.TeamViewerServiceClient;
import com.google.inject.Inject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TeamViewerSupportTileViewModel implements BdViewModel {
   private static final Logger LOGGER = LoggerFactory.getLogger(TeamViewerSupportTileViewModel.class);
   private final BdLinkProperty runTeamViewerLinkProperty = new BdLinkProperty();
   private final TeamViewerSupportTileViewTexts textProperties;
   private final TeamViewerServiceClient teamViewerServiceClient;

   @Inject
   public TeamViewerSupportTileViewModel(BdPropertiesFactory propertiesFactory, TeamViewerServiceClient teamViewerServiceClient) {
      this.textProperties = propertiesFactory.createTextProperties(TeamViewerSupportTileViewTexts.class);
      this.teamViewerServiceClient = teamViewerServiceClient;
      this.bindTexts();
   }

   private void bindTexts() {
      this.runTeamViewerLinkProperty.textProperty().bind(this.textProperties.runTeamViewer());
   }

   public BdLinkProperty runTeamViewerLinkProperty() {
      return this.runTeamViewerLinkProperty;
   }

   public TeamViewerSupportTileViewTexts textProperties() {
      return this.textProperties;
   }

   public void onRunTeamViewerButtonCLicked() {
      LOGGER.info("Start TeamViewer action triggered.");
      this.teamViewerServiceClient.runTeamViewer();
   }
}
