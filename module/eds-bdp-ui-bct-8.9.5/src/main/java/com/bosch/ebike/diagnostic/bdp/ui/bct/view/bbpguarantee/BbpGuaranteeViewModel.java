package com.bosch.ebike.diagnostic.bdp.ui.bct.view.bbpguarantee;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.ExternalSystemUrl;
import com.bosch.ebike.diagnostic.base.domain.obc.service.urls.UrlProviderService;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutProperty;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutBase.CalloutType;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.property.BdRadioButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.bdp.services.bbpguaranteecheck.api.TestResultAssessment;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.BctOverviewTexts;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.details.BctComponentDetailsViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.browser.BrowserStarter;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.language.BdLanguage;
import com.bosch.ebike.diagnostic.domain.bct.api.communication.BctStatusInfo;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctHardwareDetails;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctDomainElement;
import com.bosch.ebike.diagnostic.domain.bct.api.mapper.BctDomainElementToHardwareDetailsFlowMapper;
import com.bosch.ebike.diagnostic.domain.common.bbpguaranteecheck.api.BatteryUsage;
import java.io.IOException;
import java.net.URISyntaxException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.value.ChangeListener;
import javafx.scene.control.ToggleGroup;
import javax.inject.Inject;
import kotlin.Pair;
import kotlinx.coroutines.flow.Flow;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BbpGuaranteeViewModel implements BdViewModel {
   private static final Logger LOGGER = LoggerFactory.getLogger(BbpGuaranteeViewModel.class);
   @Inject
   private BbpGuaranteeModel bbpGuaranteeModel;
   @Inject
   private BrowserStarter browserStarter;
   @Inject
   private UrlProviderService urlProviderService;
   @InjectTexts
   private BctOverviewTexts bctOverviewTexts;
   @Inject
   private LanguageWrapper languageWrapper;
   private final ObjectProperty<LocalDate> selectedDatePickerValue = new SimpleObjectProperty<>();
   private final BooleanProperty datePickerDisabled = new SimpleBooleanProperty();
   private final ToggleGroup bctUsageToggleGroup = new ToggleGroup();
   private final BdRadioButtonProperty bctPrivateUsageRadioButton = new BdRadioButtonProperty();
   private final BdRadioButtonProperty bctCommercialUsageRadioButton = new BdRadioButtonProperty();
   private final BdCalloutProperty bbpGuaranteeAssessmentCalloutProperty = new BdCalloutProperty();
   private final BdCalloutProperty bbpCapacityAssessmentCalloutProperty = new BdCalloutProperty();
   private final BooleanProperty batteryDataAvailable = new SimpleBooleanProperty(false);
   private final BooleanProperty datePickerValueValid = new SimpleBooleanProperty();
   private final List<BdViewModel> subModels = new ArrayList<>();
   private final BctComponentDetailsViewModel.Provider bctComponentDetailsViewModelFactory;
   private final BctDomainElementToHardwareDetailsFlowMapper bctDomainElementToHardwareDetailsFlowMapper;
   private final GuaranteeAssessmentResultToTextMapper guaranteeAssessmentResultToTextMapper;
   private final ObjectProperty<LocalDate> manufacturingDateProperty = new SimpleObjectProperty<>();

   @Inject
   public BbpGuaranteeViewModel(
      BctComponentDetailsViewModel.Provider bctComponentDetailsViewModelFactory,
      BctDomainElementToHardwareDetailsFlowMapper bctDomainElementToHardwareDetailsFlowMapper,
      GuaranteeAssessmentResultToTextMapper guaranteeAssessmentResultToTextMapper
   ) {
      this.bctComponentDetailsViewModelFactory = bctComponentDetailsViewModelFactory;
      this.bctDomainElementToHardwareDetailsFlowMapper = bctDomainElementToHardwareDetailsFlowMapper;
      this.guaranteeAssessmentResultToTextMapper = guaranteeAssessmentResultToTextMapper;
   }

   @Override
   public void init() {
      this.bbpGuaranteeAssessmentCalloutProperty.labelTextProperty().bind(this.bctOverviewTexts.noBatteryData());
      this.bbpGuaranteeAssessmentCalloutProperty.typeProperty().set(CalloutType.WARNING);
      this.bbpCapacityAssessmentCalloutProperty.labelTextProperty().bind(this.bctOverviewTexts.noBatteryData());
      this.bbpCapacityAssessmentCalloutProperty.typeProperty().set(CalloutType.WARNING);
      this.bctPrivateUsageRadioButton.labelTextProperty().bind(this.bctOverviewTexts.privateUsage());
      this.bctCommercialUsageRadioButton.labelTextProperty().bind(this.bctOverviewTexts.commercialUsage());
      this.bctPrivateUsageRadioButton.toggleGroupProperty().set(this.bctUsageToggleGroup);
      this.bctCommercialUsageRadioButton.toggleGroupProperty().set(this.bctUsageToggleGroup);
      ListenerHandle.<BctStatusInfo>createReadableFor(this.bbpGuaranteeModel.getBctStatus(), status -> {
         boolean bbpDataAvailable = BbpGuaranteeModel.Companion.getBatteryDataAvailable().contains(status.getOperationStatus());
         this.datePickerDisabled.set(!bbpDataAvailable);
         this.bctPrivateUsageRadioButton.disableProperty().set(!bbpDataAvailable);
         this.bctCommercialUsageRadioButton.disableProperty().set(!bbpDataAvailable);
         this.batteryDataAvailable.set(bbpDataAvailable);
      }).subscribe();
      this.bctPrivateUsageRadioButton.selectedProperty().addListener(this.getRadioButtonChangeListener());
      this.bctCommercialUsageRadioButton.selectedProperty().addListener(this.getRadioButtonChangeListener());
      ListenerHandle.createReadableFor(this.bbpGuaranteeModel.getTestResultAssessment(), this::updateCapacityAssessmentResult).subscribe();
      ListenerHandle.createReadableFor(this.bbpGuaranteeModel.isInGuarantee(), this::updateBbpGuaranteeAssessmentResult).subscribe();
      ListenerHandle.<BatteryUsage>createReadableFor(this.bbpGuaranteeModel.getBatteryUsage(), batteryUsage -> {
         this.updateBbpGuaranteeAssessmentResult(this.bbpGuaranteeModel.isInGuarantee().get());
         this.bctPrivateUsageRadioButton.selectedProperty().set(batteryUsage == BatteryUsage.PRIVATE);
         this.bctCommercialUsageRadioButton.selectedProperty().set(batteryUsage == BatteryUsage.COMMERCIAL);
      }).subscribe();
      ListenerHandle.createReadableFor(this.bbpGuaranteeModel.getManufacturingDate(), this.manufacturingDateProperty::set).subscribe();
      ListenerHandle.createReadableFor(this.bbpGuaranteeModel.getPurchaseDate(), this.selectedDatePickerValue::set).subscribe();
      ListenerHandle.<LocalDate>createReadableFor(this.selectedDatePickerValue, selectedDateValue -> this.bbpGuaranteeModel.setPurchaseDate(selectedDateValue))
         .subscribe();
      ListenerHandle.<Boolean>createReadableFor(this.datePickerValueValid, isValid -> this.bbpGuaranteeModel.forceInGuaranteeToNull(!isValid)).subscribe();
   }

   private void updateCapacityAssessmentResult(TestResultAssessment testResultAssessment) {
      Pair<StringBinding, CalloutType> testResultText = this.guaranteeAssessmentResultToTextMapper.getCapacityTestMapper().invoke(testResultAssessment);
      this.bbpCapacityAssessmentCalloutProperty.labelTextProperty().bind(testResultText.getFirst());
      this.bbpCapacityAssessmentCalloutProperty.typeProperty().set(testResultText.getSecond());
   }

   private void updateBbpGuaranteeAssessmentResult(Boolean guaranteeValid) {
      Pair<StringBinding, CalloutType> guaranteeTestResultText = this.guaranteeAssessmentResultToTextMapper.getGuaranteeResultMapper().invoke(guaranteeValid);
      this.bbpGuaranteeAssessmentCalloutProperty.labelTextProperty().bind(guaranteeTestResultText.getFirst());
      this.bbpGuaranteeAssessmentCalloutProperty.typeProperty().set(guaranteeTestResultText.getSecond());
   }

   @Override
   public void load() {
      BdViewModel.super.load();
      this.subModels.forEach(BdViewModel::load);
      this.bbpGuaranteeModel.startSubscriptions();
   }

   @Override
   public void unload() {
      BdViewModel.super.unload();
      this.subModels.forEach(BdViewModel::unload);
      this.bbpGuaranteeModel.stopSubscriptions();
   }

   public ObjectProperty<BdLanguage> selectedLanguageProperty() {
      return this.languageWrapper.selectedLanguageProperty();
   }

   public void addSubModel(BdViewModel viewModel) {
      this.subModels.add(viewModel);
   }

   public BctComponentDetailsViewModel createBbpDetailsViewModel() {
      Flow<BctHardwareDetails> bctHardwareDetailsFlow = this.bctDomainElementToHardwareDetailsFlowMapper.invoke(BctDomainElement.CAPACITY_TEST);
      return this.bctComponentDetailsViewModelFactory.get(BctDomainElement.CAPACITY_TEST, bctHardwareDetailsFlow);
   }

   public BdCalloutProperty getBbpGuaranteeAssessmentCalloutProperty() {
      return this.bbpGuaranteeAssessmentCalloutProperty;
   }

   public BdCalloutProperty getBbpCapacityAssessmentCalloutProperty() {
      return this.bbpCapacityAssessmentCalloutProperty;
   }

   private ChangeListener<Boolean> getRadioButtonChangeListener() {
      return (observable, oldValue, newValue) -> {
         if (this.bctPrivateUsageRadioButton.selectedProperty().get()) {
            this.bbpGuaranteeModel.setBatteryUsage(BatteryUsage.PRIVATE);
         } else if (this.bctCommercialUsageRadioButton.selectedProperty().get()) {
            this.bbpGuaranteeModel.setBatteryUsage(BatteryUsage.COMMERCIAL);
         }
      };
   }

   public void showBbpGuaranteeConditionsInPartnerPortal() {
      this.urlProviderService
         .getUrl(ExternalSystemUrl.PARTNER_PORTAL_BBP_GUARANTEE_CONDITIONS)
         .observeLeft(EitherUtils.log(LOGGER, "Couldn't resolve URL to show guarantee conditions in partner portal"))
         .handleRight(url -> {
            try {
               this.browserStarter.browseTo(url.toURI());
               LOGGER.info("Show guarantee conditions in HTML page '{}'", url);
            } catch (IOException | URISyntaxException e) {
               LOGGER.error("Showing of guarantee conditions failed!", e);
            }
         });
   }

   public BdRadioButtonProperty getBctPrivateUsageRadioButton() {
      return this.bctPrivateUsageRadioButton;
   }

   public BdRadioButtonProperty getBctCommercialUsageRadioButton() {
      return this.bctCommercialUsageRadioButton;
   }

   public BooleanProperty getBatteryDataAvailable() {
      return this.batteryDataAvailable;
   }

   public ObjectProperty<LocalDate> getManufacturingDateProperty() {
      return this.manufacturingDateProperty;
   }

   public ObjectProperty<LocalDate> getSelectedDatePickerValue() {
      return this.selectedDatePickerValue;
   }

   public BooleanProperty getDatePickerDisabled() {
      return this.datePickerDisabled;
   }

   public BooleanProperty getDatePickerValueValid() {
      return this.datePickerValueValid;
   }
}
