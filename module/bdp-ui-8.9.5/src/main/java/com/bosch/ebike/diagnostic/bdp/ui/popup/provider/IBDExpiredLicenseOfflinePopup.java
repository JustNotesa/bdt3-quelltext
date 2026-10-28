package com.bosch.ebike.diagnostic.bdp.ui.popup.provider;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.Methods.ClearOfflineLicenseExpiredAndTrigger;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.list.BdList;
import com.bosch.ebike.diagnostic.base.ui.control.list.BdListProperty;
import com.bosch.ebike.diagnostic.base.ui.control.list.BdList.Size;
import com.bosch.ebike.diagnostic.base.ui.control.list.BdList.Type;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.style.BdColor;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.BdControlPropertyBinder;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.expiredlicenses.ExpiredLicensesViewTexts;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.google.inject.Inject;
import javafx.beans.binding.Bindings;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class IBDExpiredLicenseOfflinePopup {
   public static final String BTN_LOGIN = "btnLogin";
   public static final String IBD_EXPIRED_LICENSE_OFFLINE_POPUP_ID = "ibdExpiredLicenseOfflinePopup";
   private final ExpiredLicensesViewTexts texts;
   private final Bus bus;
   private final LanguageWrapper language;

   @Inject
   IBDExpiredLicenseOfflinePopup(BdPropertiesFactory propertiesFactory, Bus bus, LanguageWrapper language) {
      this.bus = bus;
      this.language = language;
      this.texts = propertiesFactory.create(ExpiredLicensesViewTexts.class);
   }

   void setUpSimplePopupForIBDExpiredLicenseOffline(BdSimplePopup popup) {
      BdSimplePopupViewModel viewModel = popup.getViewModel();
      viewModel.idProperty().set("ibdExpiredLicenseOfflinePopup");
      viewModel.getIcons().add(BdIcon.ALERT_ERROR_FILLED);
      viewModel.iconColorProperty().set(BdColor.ERROR);
      viewModel.titleTextProperty().bind(this.texts.titleExpiredLicense());
      viewModel.descriptionTextProperty().bind(this.texts.informationExpiredLicense());
      viewModel.subDescriptionTextProperty().bind(this.texts.informationCheckInternetConnection());
      viewModel.addPrimaryButton(this.texts.login(), () -> {
         this.bus.rpcSync(ClearOfflineLicenseExpiredAndTrigger.INSTANCE);
         popup.close(null);
      }, "btnLogin");
      popup.getView().contentRegionProperty().set(this.createContent());
   }

   private BdList createContent() {
      BdList list = new BdList();
      BdListProperty bdListProp = new BdListProperty();
      BdControlPropertyBinder.bind(list, bdListProp);
      bdListProp.typeProperty().set(Type.UNSORTED);
      bdListProp.textSizeProperty().set(Size.BIG);
      this.language.selectedLanguageProperty().addListener((observable, oldValue, newValue) -> this.expiredLicenseBdListTexts(this.texts, bdListProp));
      this.expiredLicenseBdListTexts(this.texts, bdListProp);
      list.prefHeightProperty().bind(Bindings.size(list.getItems()).multiply(42));
      return list;
   }

   private void expiredLicenseBdListTexts(ExpiredLicensesViewTexts texts, BdListProperty bdListProp) {
      ObservableList<String> listItems = FXCollections.observableArrayList();
      listItems.add(texts.licenseNotFound().get());
      listItems.add(texts.licenseExpired().get());
      listItems.add(texts.licenseCouldNotBeLoaded().get());
      bdListProp.itemsProperty().set(listItems);
   }
}
