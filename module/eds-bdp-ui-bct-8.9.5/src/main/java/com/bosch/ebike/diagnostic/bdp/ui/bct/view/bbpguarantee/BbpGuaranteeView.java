package com.bosch.ebike.diagnostic.bdp.ui.bct.view.bbpguarantee;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.BdTooltip;
import com.bosch.ebike.diagnostic.base.ui.control.base.BdStackPane;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCallout;
import com.bosch.ebike.diagnostic.base.ui.control.datepicker.internal.BdJavaFxDatePicker;
import com.bosch.ebike.diagnostic.base.ui.control.datepicker.internal.LocalDateStringConverter;
import com.bosch.ebike.diagnostic.base.ui.control.link.BdLink;
import com.bosch.ebike.diagnostic.base.ui.control.radiobutton.BdRadioButton;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.BctOverviewTexts;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.details.BctComponentDetailsView;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.details.BctComponentDetailsViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts;
import de.saxsys.mvvmfx.ViewTuple;
import java.time.LocalDate;
import javafx.fxml.FXML;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javax.inject.Inject;

public class BbpGuaranteeView extends BdView<BbpGuaranteeViewModel> {
   @FXML
   private BdText bbpGuaranteeHeading;
   @FXML
   private VBox bbpGuaranteeDataColumn;
   @FXML
   private BdLabel bbpGuaranteeBbpDataTitle;
   @FXML
   private BdLabel bbpGuaranteeBbpDescription;
   @FXML
   private BdJavaFxDatePicker bbpGuaranteeDatePickerInternal;
   @FXML
   private HBox bbpGuaranteeDatePickerInternalHbox;
   @FXML
   private VBox bbpUsageSelection;
   @FXML
   private BdRadioButton privateUsageRadioButton;
   @FXML
   private BdRadioButton commercialUsageRadioButton;
   @FXML
   private BdStackPane bctGuaranteeComponentDetailsViewPane;
   @FXML
   private BdLabel bbpGuaranteeAssessmentTitle;
   @FXML
   private BdCallout bbpGuaranteeAssessmentCallout;
   @FXML
   private BdLink bbpGuaranteeConditionsLnk;
   @FXML
   private BdLabel bbpCapacityAssessmentTitle;
   @FXML
   private BdCallout bbpCapacityAssessmentCallout;
   private final BdTooltip bbpDataUnknownTooltip = new BdTooltip();
   private final BdTooltip purchaseDateTooltip = new BdTooltip();
   @InjectTexts
   private BctOverviewTexts bctOverviewTexts;
   @Inject
   private BdFluentViewLoader viewLoader;
   @Inject
   private LocalDateStringConverter localDateStringConverter;
   public static final String BBP_GUARANTEE_DATA_COLUMN = "bbpGuaranteeDataColumn";
   public static final String BBP_GUARANTEE_DATE_PICKER = "bbpGuaranteeDatePickerInternal";
   public static final String BBP_GUARANTEE_RADIO_BUTTON_PRIVATE = "privateUsageRadioButton";
   public static final String BBP_GUARANTEE_RADIO_BUTTON_COMMERCIAL = "commercialUsageRadioButton";
   public static final String BBP_GUARANTEE_DETAILS_VIEW = "bctGuaranteeComponentDetailsViewPane";
   public static final String BBP_GUARANTEE_ASSESSMENT_CALLOUT = "bbpGuaranteeAssessmentCallout";
   public static final String BBP_CAPACITY_ASSESSMENT_CALLOUT = "bbpCapacityAssessmentCallout";

   @Override
   protected void doInitialize() {
      this.bbpGuaranteeHeading.textProperty().bind(this.bctOverviewTexts.guaranteeCheck());
      this.bbpGuaranteeDataColumn.idProperty().set("bbpGuaranteeDataColumn");
      this.bbpGuaranteeBbpDataTitle.textProperty().bind(this.bctOverviewTexts.guaranteeBbpData());
      this.bbpGuaranteeBbpDescription.textProperty().bind(this.bctOverviewTexts.guaranteeBbpText());
      this.bbpGuaranteeDatePickerInternal.getTextFieldLabel().textProperty().bind(this.bctOverviewTexts.bbpPurchaseDate());
      this.bbpGuaranteeDatePickerInternal.setConverter(this.localDateStringConverter);
      this.bbpGuaranteeDatePickerInternal.selectedLanguageProperty().bind(this.viewModel.selectedLanguageProperty());
      this.bbpGuaranteeDatePickerInternal.enabledUntilDateProperty().set(LocalDate.now());
      this.bbpGuaranteeDatePickerInternal.valueProperty().bindBidirectional(this.viewModel.getSelectedDatePickerValue());
      this.bbpGuaranteeDatePickerInternal.disableProperty().bind(this.viewModel.getDatePickerDisabled());
      this.bbpGuaranteeDatePickerInternal.fallbackDateProperty().bind(this.viewModel.getManufacturingDateProperty());
      this.viewModel.getDatePickerValueValid().bind(this.bbpGuaranteeDatePickerInternal.validProperty());
      this.viewModel.getBctPrivateUsageRadioButton().assign(this.privateUsageRadioButton);
      this.viewModel.getBctCommercialUsageRadioButton().assign(this.commercialUsageRadioButton);
      ViewTuple<BctComponentDetailsView, BctComponentDetailsViewModel> bbpDetailsViewTuple = this.viewLoader
         .load(BctComponentDetailsView.class, this.viewModel.createBbpDetailsViewModel());
      this.bctGuaranteeComponentDetailsViewPane.getChildren().add(bbpDetailsViewTuple.getView());
      this.viewModel.addSubModel(bbpDetailsViewTuple.getViewModel());
      this.bbpGuaranteeAssessmentTitle.textProperty().bind(this.bctOverviewTexts.guaranteeAssessment());
      this.viewModel.getBbpGuaranteeAssessmentCalloutProperty().assign(this.bbpGuaranteeAssessmentCallout);
      this.bbpGuaranteeConditionsLnk.textProperty().bind(this.bctOverviewTexts.guaranteeConditions());
      this.bbpGuaranteeConditionsLnk.setOnAction(event -> this.viewModel.showBbpGuaranteeConditionsInPartnerPortal());
      this.bbpCapacityAssessmentTitle.textProperty().bind(this.bctOverviewTexts.assessmentResult());
      this.viewModel.getBbpCapacityAssessmentCalloutProperty().assign(this.bbpCapacityAssessmentCallout);
      this.bbpDataUnknownTooltip.textProperty().bind(this.bctOverviewTexts.guaranteeBbpDataTooltip());
      this.purchaseDateTooltip.textProperty().bind(this.bctOverviewTexts.guaranteeBbpPurchaseDateTooltip());
      ListenerHandle.<Boolean>createReadableFor(this.viewModel.getBatteryDataAvailable(), batteryDataAvailable -> {
         if (Boolean.TRUE.equals(batteryDataAvailable)) {
            this.bbpDataUnknownTooltip.uninstall(this.bbpUsageSelection);
            this.bbpDataUnknownTooltip.uninstall(this.bbpGuaranteeDatePickerInternalHbox);
            this.purchaseDateTooltip.install(this.bbpGuaranteeDatePickerInternal);
         } else {
            this.bbpDataUnknownTooltip.install(this.bbpUsageSelection);
            this.bbpDataUnknownTooltip.install(this.bbpGuaranteeDatePickerInternalHbox);
            this.purchaseDateTooltip.uninstall(this.bbpGuaranteeDatePickerInternal);
         }
      }).readAndSubscribe();
   }
}
