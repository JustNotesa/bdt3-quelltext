package com.bosch.ebike.diagnostic.bdp.ui.view.idconflict;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.base.BdStackPane;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.view.idconflict.downloadbikeconfiguration.DownloadBikeConfigurationView;
import com.bosch.ebike.diagnostic.bdp.ui.view.idconflict.downloadbikeconfiguration.DownloadBikeConfigurationViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.idconflict.resolveidconflict.ResolveIdConflictView;
import com.bosch.ebike.diagnostic.bdp.ui.view.idconflict.resolveidconflict.ResolveIdConflictViewModel;
import de.saxsys.mvvmfx.ViewTuple;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.binding.BooleanExpression;
import javafx.fxml.FXML;
import javafx.scene.control.Separator;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javax.inject.Inject;

public class ResolveIdConflictPopupView extends BdView<ResolveIdConflictPopupViewModel> {
   public static final String RESOLVE_CONFLICT_POPUP_VIEW = "resolveIdConflictPopupView";
   public static final String BTN_CLOSE = "btnClose";
   public static final String PAN_CONTENT = "panContent";
   public static final String PAN_SIDE_BAR = "panSideBar";
   public static final String IMG_COMPONENT_BRC = "imgComponentBrc";
   public static final String TXT_COMPONENT_BRC = "txtComponentBrc";
   public static final String TXT_OLD_ID_VALUE = "txtOldIdValue";
   public static final String TXT_NEW_ID_VALUE = "txtNewIdValue";
   public static final String NOT_AVAILABLE_PLACEHOLDER = "-";
   @FXML
   BdLabel txtHeader;
   @FXML
   BdButton btnClose;
   @FXML
   BdStackPane panContent;
   @FXML
   Separator panSideBarSeparator;
   @FXML
   VBox panSideBar;
   @FXML
   BdLabel txtUpdate;
   @FXML
   BdLabel txtComponents;
   @FXML
   ImageView imgComponentBrc;
   @FXML
   BdLabel txtComponentBrc;
   @FXML
   BdLabel txtChanges;
   @FXML
   BdLabel txtBoschComponentId;
   @FXML
   BdLabel txtOldIdHeader;
   @FXML
   BdLabel txtOldIdValue;
   @FXML
   BdLabel txtNewIdHeader;
   @FXML
   BdLabel txtNewIdValue;
   @Inject
   private BdFluentViewLoader viewLoader;

   @Override
   protected void doInitialize() {
      ResolveIdConflictText textProperties = this.viewModel.getTextProperties();
      this.txtHeader.textProperty().bind(textProperties.headerText());
      this.viewModel.closeButtonProperty().assign(this.btnClose);
      this.txtUpdate.textProperty().bind(textProperties.idConflictActualisationHeader());
      this.txtComponents.textProperty().bind(textProperties.idConflictComponentsHeader());
      this.txtOldIdHeader.textProperty().bind(textProperties.oldFromBrc());
      this.txtNewIdHeader.textProperty().bind(textProperties.newFromBdu());
      ListenerHandle.<ComponentWithIdConflict>createReadableFor(this.viewModel.componentDetailsBrc(), componentDetailsBrc -> {
         this.imgComponentBrc.setImage(componentDetailsBrc.getComponentImage());
         this.txtComponentBrc.setText(componentDetailsBrc.getComponentName());
         this.txtOldIdValue.setText(componentDetailsBrc.getOldBikeId() != null ? componentDetailsBrc.getOldBikeId().toString() : "-");
         this.txtNewIdValue.setText(componentDetailsBrc.getNewBikeId() != null ? componentDetailsBrc.getNewBikeId().toString() : "-");
      }).readAndSubscribe();
      this.txtChanges.textProperty().bind(textProperties.idConflictChangesHeader());
      this.txtBoschComponentId.textProperty().bind(textProperties.idConflictBoschSystemIdHeader());
      BooleanBinding showDownloadBikeConfigurationView = this.viewModel.stateProperty().isEqualTo(ResolveIdConflictPopupViewModel.State.IDLE);
      this.initDownloadBikeConfigurationView(showDownloadBikeConfigurationView);
      this.panSideBar.visibleProperty().bind(showDownloadBikeConfigurationView);
      this.panSideBar.managedProperty().bind(this.panSideBar.visibleProperty());
      this.panSideBarSeparator.visibleProperty().bind(this.panSideBar.visibleProperty());
      this.panSideBarSeparator.managedProperty().bind(this.panSideBarSeparator.visibleProperty());
      BooleanBinding showResolveIdConflictView = this.viewModel.stateProperty().isNotEqualTo(ResolveIdConflictPopupViewModel.State.IDLE);
      this.initResolveIdConflictView(showResolveIdConflictView);
   }

   private void initDownloadBikeConfigurationView(BooleanExpression visible) {
      ViewTuple<DownloadBikeConfigurationView, DownloadBikeConfigurationViewModel> tuple = this.viewLoader
         .load(DownloadBikeConfigurationView.class, this.viewModel.getDownloadBikeConfigurationViewModel());
      this.panContent.getChildren().add(tuple.getView());
      if (this.viewModel.unsavedServiceBookEntriesWillBeDeleted().get()) {
         tuple.getCodeBehind().additionalWarningTextProperty().bind(this.viewModel.getTextProperties().warningUnsavedServiceBookEntriesWillBeDeleted());
      }

      tuple.getView().visibleProperty().bind(visible);
   }

   private void initResolveIdConflictView(BooleanExpression visibleAndManaged) {
      ViewTuple<ResolveIdConflictView, ResolveIdConflictViewModel> tuple = this.viewLoader
         .load(ResolveIdConflictView.class, this.viewModel.getResolveConflictViewModel());
      this.panContent.getChildren().add(tuple.getView());
      tuple.getView().visibleProperty().bind(visibleAndManaged);
      tuple.getView().managedProperty().bind(visibleAndManaged);
   }
}
