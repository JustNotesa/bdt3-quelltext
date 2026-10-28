package com.bosch.ebike.diagnostic.bdp.ui.view.profile.site;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.labeltext.BdLabelTextReadOnly;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.BdControlPropertyBinder;
import javafx.fxml.FXML;

public class SiteView extends BdView<SiteViewModel> {
   public static final String SITE_VIEW = "siteView";
   public static final String TXT_TITLE = "txtTitle";
   public static final String TXT_STREET = "txtStreet";
   public static final String TXT_POSTCODE = "txtPostcode";
   public static final String TXT_CITY = "txtCity";
   public static final String TXT_PHONENUMBER = "txtPhoneNumber";
   public static final String TXT_EMAIL = "txtEMail";
   public static final String TXT_WEBPAGE = "txtWebPage";
   @FXML
   private BdText txtTitle;
   @FXML
   private BdLabelTextReadOnly txtStreet;
   @FXML
   private BdLabelTextReadOnly txtPostcode;
   @FXML
   private BdLabelTextReadOnly txtCity;
   @FXML
   private BdLabelTextReadOnly txtPhoneNumber;
   @FXML
   private BdLabelTextReadOnly txtEMail;
   @FXML
   private BdLabelTextReadOnly txtWebPage;

   @Override
   protected void doInitialize() {
      this.txtTitle.textProperty().bind(this.viewModel.textProperties().title());
      BdControlPropertyBinder.bind(this.txtStreet, this.viewModel.streetProperty());
      BdControlPropertyBinder.bind(this.txtPostcode, this.viewModel.postcodeProperty());
      BdControlPropertyBinder.bind(this.txtCity, this.viewModel.cityProperty());
      BdControlPropertyBinder.bind(this.txtPhoneNumber, this.viewModel.phoneNumberProperty());
      BdControlPropertyBinder.bind(this.txtEMail, this.viewModel.eMailProperty());
      BdControlPropertyBinder.bind(this.txtWebPage, this.viewModel.webPageProperty());
   }
}
