package com.bosch.ebike.diagnostic.bdp.ui.popup.provider;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.style.BdColor;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdJavaViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupView;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties.TxtProperties;
import com.bosch.ebike.diagnostic.bdp.ui.view.missingsoftware.teamviewer.MissingTeamViewerInstallationViewTexts;
import com.google.inject.Inject;

public class TeamViewerMissingPopup extends BdJavaViewPopup<BdSimplePopupView, BdSimplePopupViewModel, Void> {
   private static final PopupPriority popupPriority = PopupPriority.MISSING_TEAMVIEWER;
   public static final String BTN_OK = "btnOk";
   public static final String MISSING_TEAM_VIEWER_INSTALLATION_VIEW = "missingTeamViewerInstallationView";

   @Inject
   public TeamViewerMissingPopup(BdFluentViewLoader viewLoader, BdPropertiesFactory propertiesFactory) {
      super(nul -> {}, popupPriority.getContext(), popupPriority.getPriority(), viewLoader);
      TxtProperties sharedTexts = propertiesFactory.createTextProperties(TxtProperties.class);
      MissingTeamViewerInstallationViewTexts texts = propertiesFactory.createTextProperties(MissingTeamViewerInstallationViewTexts.class);
      BdSimplePopupViewModel viewModel = this.getViewModel();
      viewModel.idProperty().set("missingTeamViewerInstallationView");
      viewModel.getIcons().add(BdIcon.DENIED);
      viewModel.iconColorProperty().set(BdColor.ERROR);
      viewModel.titleTextProperty().bind(texts.title());
      viewModel.descriptionTextProperty().bind(texts.description());
      viewModel.addPrimaryButton(sharedTexts.ok(), null, "btnOk", () -> this.close(null));
   }

   public interface Provider {
      TeamViewerMissingPopup get();
   }
}
