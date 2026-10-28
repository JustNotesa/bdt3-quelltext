package com.bosch.ebike.diagnostic.bdp.ui.view.login;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.list.BdList;
import com.bosch.ebike.diagnostic.base.ui.control.list.BdListProperty;
import com.bosch.ebike.diagnostic.base.ui.control.list.BdList.Size;
import com.bosch.ebike.diagnostic.base.ui.control.list.BdList.Type;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.style.BdColor;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.BdControlPropertyBinder;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupViewModel;
import com.google.inject.Inject;
import javafx.beans.binding.Bindings;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.layout.VBox;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LoginErrorOccurredPopup {
   private static final Logger LOGGER = LoggerFactory.getLogger(LoginErrorOccurredPopup.class);
   public static final String LOGIN_ERROR_OCCURED_POPUP_ID = "loginErrorOccuredPopup";
   private final LoginTexts loginTexts;

   @Inject
   public LoginErrorOccurredPopup(BdPropertiesFactory bdPropertiesFactory) {
      this.loginTexts = bdPropertiesFactory.createTextProperties(LoginTexts.class);
   }

   public void configurePopup(BdSimplePopup popup) {
      BdSimplePopupViewModel popupViewModel = popup.getViewModel();
      popupViewModel.idProperty().set("loginErrorOccuredPopup");
      popupViewModel.titleTextProperty().bind(this.loginTexts.txtLoginFailedPopupTitle());
      popupViewModel.descriptionTextProperty().bind(this.loginTexts.txtLoginFailedPopupDescription());
      popupViewModel.getIcons().add(BdIcon.ALERT_ERROR_FILLED);
      popupViewModel.iconColorProperty().set(BdColor.ERROR);
      popupViewModel.addPrimaryButton(this.loginTexts.btnLoginFailedPopupClose(), () -> {
         LOGGER.debug("Progress completed");
         popup.close(null);
      }, "btnOk");
      popup.getView().contentRegionProperty().set(this.createContent());
   }

   private VBox createContent() {
      BdList bdList = new BdList();
      BdListProperty bdListProp = new BdListProperty();
      BdControlPropertyBinder.bind(bdList, bdListProp);
      bdListProp.typeProperty().set(Type.UNSORTED);
      bdListProp.textSizeProperty().set(Size.BIG);
      this.createFurtherStepsTexts(this.loginTexts, bdListProp);
      bdList.prefHeightProperty().bind(Bindings.size(bdList.getItems()).multiply(43));
      BdLabel bdLabel = new BdLabel(this.loginTexts.txtLoginFailedPopupFurtherSteps());
      bdLabel.getStyleClass().addAll("popup-description-text", "bd-font-weight--light");
      bdLabel.setStyle("-fx-padding: 0 0 18 0;");
      return new VBox(bdLabel, bdList);
   }

   private void createFurtherStepsTexts(LoginTexts textProperties, BdListProperty bdListProp) {
      ObservableList<String> listItems = FXCollections.observableArrayList();
      listItems.add(textProperties.txtLoginFailedPopupFurtherStepConnection().get());
      listItems.add(textProperties.txtLoginFailedPopupFurtherStepDate().get());
      bdListProp.itemsProperty().set(listItems);
   }
}
