package com.bosch.ebike.diagnostic.bdp.ui.view.profile;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.bdp.ui.view.profile.details.ibd.DealerDetailsView;
import com.bosch.ebike.diagnostic.bdp.ui.view.profile.details.ibd.DealerDetailsViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.profile.details.oem.ManufacturerDetailsView;
import com.bosch.ebike.diagnostic.bdp.ui.view.profile.details.oem.ManufacturerDetailsViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.profile.dongle.DongleIdView;
import com.bosch.ebike.diagnostic.bdp.ui.view.profile.dongle.DongleIdViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.profile.login.LoginStateView;
import com.bosch.ebike.diagnostic.bdp.ui.view.profile.login.LoginStateViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.profile.partner.ServicePartnerView;
import com.bosch.ebike.diagnostic.bdp.ui.view.profile.partner.ServicePartnerViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.profile.site.SiteView;
import com.bosch.ebike.diagnostic.bdp.ui.view.profile.site.SiteViewModel;
import de.saxsys.mvvmfx.utils.commands.Command;
import java.util.EnumMap;
import java.util.Map;
import javafx.collections.ListChangeListener;
import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.control.Separator;
import javafx.scene.layout.VBox;
import javax.inject.Inject;

public class ProfileView extends BdView<ProfileViewModel> {
   public static final String PROFILE_VIEW = "panProfile";
   public static final String TXT_TITLE = "txtTitle";
   public static final String BTN_CLOSE = "btnClose";
   public static final String LST_EMBEDDED_VIEWS = "lstEmbeddedViews";
   @FXML
   private BdLabel txtTitle;
   @FXML
   private BdButton btnClose;
   @FXML
   private VBox lstEmbeddedViews;
   @Inject
   private BdFluentViewLoader viewLoader;
   private Map<ProfileViewModel.EmbeddedViews, Parent> viewMap;

   @Override
   protected void doInitialize() {
      this.bindControls();
      this.viewMap = this.loadEmbeddedViews();
      this.bindLstEmbeddedViewsToViewModel();
   }

   private void bindControls() {
      this.txtTitle.textProperty().bind(this.viewModel.textProperties().title());
      this.btnClose.setOnAction(event -> this.viewModel.closeAction().ifPresent(Command::execute));
   }

   private void bindLstEmbeddedViewsToViewModel() {
      this.onDisplayedViewsChange();
      this.viewModel.displayedViews().addListener((ListChangeListener<ProfileViewModel.EmbeddedViews>)c -> this.onDisplayedViewsChange());
   }

   private void onDisplayedViewsChange() {
      this.lstEmbeddedViews.getChildren().clear();
      this.viewModel.displayedViews().stream().map(key -> this.viewMap.get(key)).forEach(view -> {
         if (!this.lstEmbeddedViews.getChildren().isEmpty()) {
            this.lstEmbeddedViews.getChildren().add(new Separator());
         }

         this.lstEmbeddedViews.getChildren().add(view);
      });
   }

   private Map<ProfileViewModel.EmbeddedViews, Parent> loadEmbeddedViews() {
      Map<ProfileViewModel.EmbeddedViews, Parent> map = new EnumMap<>(ProfileViewModel.EmbeddedViews.class);
      map.put(ProfileViewModel.EmbeddedViews.LOGIN, this.viewLoader.<LoginStateView, LoginStateViewModel>load(LoginStateView.class).getView());
      map.put(ProfileViewModel.EmbeddedViews.IBD_DETAILS, this.viewLoader.<DealerDetailsView, DealerDetailsViewModel>load(DealerDetailsView.class).getView());
      map.put(ProfileViewModel.EmbeddedViews.SITE, this.viewLoader.<SiteView, SiteViewModel>load(SiteView.class).getView());
      map.put(ProfileViewModel.EmbeddedViews.DONGLE_ID, this.viewLoader.<DongleIdView, DongleIdViewModel>load(DongleIdView.class).getView());
      map.put(
         ProfileViewModel.EmbeddedViews.OEM_DETAILS,
         this.viewLoader.<ManufacturerDetailsView, ManufacturerDetailsViewModel>load(ManufacturerDetailsView.class).getView()
      );
      map.put(ProfileViewModel.EmbeddedViews.SP_DETAILS, this.viewLoader.<ServicePartnerView, ServicePartnerViewModel>load(ServicePartnerView.class).getView());
      return map;
   }
}
