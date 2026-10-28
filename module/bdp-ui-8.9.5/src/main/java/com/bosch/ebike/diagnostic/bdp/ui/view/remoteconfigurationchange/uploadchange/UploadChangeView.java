package com.bosch.ebike.diagnostic.bdp.ui.view.remoteconfigurationchange.uploadchange;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.bdp.ui.view.bikeconfiguration.popups.biketransfer.BikeConfigurationTransferView;
import com.bosch.ebike.diagnostic.bdp.ui.view.bikeconfiguration.popups.biketransfer.BikeConfigurationTransferViewModel;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import de.saxsys.mvvmfx.FluentViewLoader;
import de.saxsys.mvvmfx.ViewTuple;
import java.text.MessageFormat;
import java.util.function.Supplier;
import javafx.beans.property.StringProperty;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;

public class UploadChangeView extends BdView<UploadChangeViewModel> {
   private ViewTuple<BikeConfigurationTransferView, BikeConfigurationTransferViewModel> viewTuple;
   @FXML
   private StackPane stackPaneRoot;
   private BikeConfigurationTransferView bikeTransferView;

   @Override
   protected void doInitialize() {
      this.getBikeTransferViewModel().obcUploadMode().set(true);
      this.viewTuple = FluentViewLoader.<BikeConfigurationTransferView, BikeConfigurationTransferViewModel>fxmlView(BikeConfigurationTransferView.class)
         .viewModel(this.getBikeTransferViewModel())
         .load();
      this.bikeTransferView = this.viewTuple.getCodeBehind();
      this.exchangeIcons();
      this.takeOverPrefSize();
      this.stackPaneRoot.getChildren().add(this.viewTuple.getView());
   }

   private void exchangeIcons() {
      this.exchangeIcon(this.viewTuple.getCodeBehind().getHeadingIcon().getStyleClass());
      this.exchangeIcon(this.viewTuple.getCodeBehind().getPassiveBicycleIcon().getStyleClass());
   }

   private void exchangeIcon(ObservableList<String> styleClassList) {
      styleClassList.remove(BdIcon.BICYCLE_E_ARROWS_TOWARDS.getStyleClass());
      styleClassList.add(BdIcon.CLOUD_UPLOAD.getStyleClass());
   }

   public void exchangeTexts(String serviceCaseId) {
      StringProperty textProperty = this.viewTuple.getCodeBehind().getHeadingText().textProperty();
      textProperty.unbind();
      textProperty.set(MessageFormat.format(this.viewModel.getHeadingText().get(), serviceCaseId));
   }

   private void takeOverPrefSize() {
      Region view = (Region)this.viewTuple.getView();
      this.stackPaneRoot.prefHeightProperty().bind(view.prefHeightProperty());
      this.stackPaneRoot.prefWidthProperty().bind(view.prefWidthProperty());
   }

   public void setStartCommand(Supplier<SubscribableProgress> uploadAction) {
      this.bikeTransferView.setStartCommand(uploadAction);
   }

   public BikeConfigurationTransferViewModel getBikeTransferViewModel() {
      return this.viewModel.getBikeConfigurationTransferViewModel();
   }
}
