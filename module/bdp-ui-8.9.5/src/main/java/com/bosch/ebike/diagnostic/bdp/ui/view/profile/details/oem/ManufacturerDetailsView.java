package com.bosch.ebike.diagnostic.bdp.ui.view.profile.details.oem;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.bdp.ui.view.profile.details.oem.oemdetails.OemDetailsView;
import com.bosch.ebike.diagnostic.bdp.ui.view.profile.details.oem.oemdetails.OemDetailsViewModel;
import de.saxsys.mvvmfx.ViewTuple;
import javafx.collections.ListChangeListener;
import javafx.fxml.FXML;
import javafx.scene.layout.VBox;
import javax.inject.Inject;

public class ManufacturerDetailsView extends BdView<ManufacturerDetailsViewModel> {
   public static final String MANUFACTURER_DETAILS_VIEW = "manufacturerDetailsView";
   public static final String TXT_TITLE = "txtTitle";
   public static final String LST_MANUFACTURER_OEMS = "lstEmbeddedOems";
   public static final String VIEW_LOADER = "viewLoader";
   @FXML
   private BdText txtTitle;
   @FXML
   private VBox lstEmbeddedOems;
   @Inject
   private BdFluentViewLoader viewLoader;

   @Override
   protected void doInitialize() {
      this.bindControls();
      this.loadOemViews();
   }

   private void bindControls() {
      this.txtTitle.textProperty().bind(this.viewModel.textProperties().manufacturerDetails());
   }

   private void loadOemViews() {
      this.onDisplayedViewsChange();
      this.viewModel.displayedOemsList().addListener((ListChangeListener<OemDetailsViewModel>)c -> this.onDisplayedViewsChange());
   }

   private void onDisplayedViewsChange() {
      this.lstEmbeddedOems.getChildren().clear();
      int i = 0;

      for (OemDetailsViewModel oem : this.viewModel.displayedOemsList()) {
         ViewTuple<OemDetailsView, OemDetailsViewModel> tuple = this.viewLoader.load(OemDetailsView.class, oem);
         tuple.getView().setId(String.format("%s_%d", tuple.getView().getId(), i));
         this.lstEmbeddedOems.getChildren().add(tuple.getView());
         i++;
      }
   }
}
