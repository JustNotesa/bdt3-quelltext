package com.bosch.ebike.diagnostic.bdp.ui.view.profile.details.ibd;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.labeltext.BdLabelTextReadOnly;
import com.bosch.ebike.diagnostic.base.ui.control.link.BdLink;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.BdControlPropertyBinder;
import javafx.fxml.FXML;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;

public class DealerDetailsView extends BdView<DealerDetailsViewModel> {
   public static final String DEALER_DETAILS_VIEW = "dealerDetailsView";
   public static final String TXT_TITLE = "txtTitle";
   public static final String TXT_CUSTOMER_NUMBER = "txtCustomerNumber";
   public static final String TXT_DEALER_NAME = "txtDealerName";
   public static final String PAN_COMPANY_LOGO_PLACEHOLDER = "panCompanyLogoPlaceholder";
   public static final String PAN_COMPANY_LOGO = "panCompanyLogo";
   public static final String IMG_COMPANY_LOGO = "imgCompanyLogo";
   public static final String PAN_ADD_COMPANY_LOGO = "panAddCompanyLogo";
   public static final String BTN_ADD_COMPANY_LOGO = "btnAddCompanyLogo";
   public static final String PAN_REMOVE_COMPANY_LOGO = "panRemoveCompanyLogo";
   public static final String BTN_REMOVE_COMPANY_LOGO = "btnRemoveCompanyLogo";
   @FXML
   private BdText txtTitle;
   @FXML
   private BdLabelTextReadOnly txtCustomerNumber;
   @FXML
   private BdLabelTextReadOnly txtDealerName;
   @FXML
   private StackPane panCompanyLogoPlaceholder;
   @FXML
   private HBox panCompanyLogo;
   @FXML
   private ImageView imgCompanyLogo;
   @FXML
   private HBox panAddCompanyLogo;
   @FXML
   private BdLink btnAddCompanyLogo;
   @FXML
   private HBox panRemoveCompanyLogo;
   @FXML
   private BdLink btnRemoveCompanyLogo;

   @Override
   protected void doInitialize() {
      this.bindControls();
      this.initActions();
   }

   private void bindControls() {
      this.txtTitle.textProperty().bind(this.viewModel.textProperties().title());
      BdControlPropertyBinder.bind(this.txtCustomerNumber, this.viewModel.customerNumberProperty());
      BdControlPropertyBinder.bind(this.txtDealerName, this.viewModel.dealerNameProperty());
      this.panCompanyLogoPlaceholder.visibleProperty().bind(this.viewModel.isCompanyLogoPlaceholderVisibleManagedProperty());
      this.panCompanyLogoPlaceholder.managedProperty().bind(this.viewModel.isCompanyLogoPlaceholderVisibleManagedProperty());
      this.panCompanyLogo.visibleProperty().bind(this.viewModel.isCompanyLogoVisibleManagedProperty());
      this.panCompanyLogo.managedProperty().bind(this.viewModel.isCompanyLogoVisibleManagedProperty());
      this.imgCompanyLogo.imageProperty().bind(this.viewModel.companyLogoProperty());
      this.panAddCompanyLogo.visibleProperty().bind(this.viewModel.addCompanyLogoProperty().visibleProperty());
      this.panAddCompanyLogo.managedProperty().bind(this.viewModel.addCompanyLogoProperty().managedProperty());
      BdControlPropertyBinder.bind(this.btnAddCompanyLogo, this.viewModel.addCompanyLogoProperty());
      this.panRemoveCompanyLogo.visibleProperty().bind(this.viewModel.removeCompanyLogoProperty().visibleProperty());
      this.panRemoveCompanyLogo.managedProperty().bind(this.viewModel.removeCompanyLogoProperty().managedProperty());
      BdControlPropertyBinder.bind(this.btnRemoveCompanyLogo, this.viewModel.removeCompanyLogoProperty());
   }

   private void initActions() {
      this.btnAddCompanyLogo.setOnAction(event -> this.viewModel.addCompanyLogoAction().execute());
      this.btnRemoveCompanyLogo.setOnAction(event -> this.viewModel.removeCompanyLogoAction().execute());
   }
}
