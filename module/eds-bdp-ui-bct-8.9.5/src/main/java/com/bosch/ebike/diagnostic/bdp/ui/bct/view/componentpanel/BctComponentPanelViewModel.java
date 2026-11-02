package com.bosch.ebike.diagnostic.bdp.ui.bct.view.componentpanel;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.bct.control.problem.bct.ProblemViewModelLazyProvider;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.BctOverviewTexts;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.details.BctComponentDetailsViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.customer.CustomerCapacityReportView;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.customer.CustomerCapacityReportViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.extended.ExtendedCapacityReportView;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.extended.ExtendedCapacityReportViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.problem.common.AbstractProblemViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties.TxtProperties;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctHardwareDetails;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctDomainElement;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctDomainType;
import com.bosch.ebike.diagnostic.domain.bct.api.mapper.BctDomainElementToHardwareDetailsFlowMapper;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import de.saxsys.mvvmfx.ViewTuple;
import java.util.ArrayList;
import java.util.List;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.scene.Parent;
import kotlinx.coroutines.flow.Flow;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BctComponentPanelViewModel implements BdViewModel {
   protected static final Logger LOGGER = LoggerFactory.getLogger(BctComponentPanelViewModel.class);
   private final BctComponentDetailsViewModel.Provider bctComponentDetailsViewModelFactory;
   private final BctDomainElementToHardwareDetailsFlowMapper bctDomainElementToHardwareDetailsFlowMapper;
   private final BctComponentTileViewModel bctComponentTileViewModel;
   private final TxtProperties sharedTexts;
   private final BctOverviewTexts bctOverviewTexts;
   private final List<BdViewModel> subModels = new ArrayList<>();
   private final ProblemViewModelLazyProvider problemViewModelLazyProvider;
   private final BctDomainElement selectedDomainElement;
   private final BctCapacityTestOutcomeViewModel.Provider bctCapacityTestOutcomeViewModelFactory;
   private final ObjectProperty<BctComponentPanelViewModel.ReportType> reportTypeProperty = new SimpleObjectProperty<>();
   private final BdButtonProperty btnCustomerReportProperty = new BdButtonProperty();
   private final BdButtonProperty btnExtendedReportProperty = new BdButtonProperty();
   private final ObjectProperty<Parent> reportViewProperty = new SimpleObjectProperty<>();
   private final BdFluentViewLoader viewLoader;

   @Inject
   public BctComponentPanelViewModel(
      @Assisted BctDomainElement selectedDomainElement,
      BctComponentTileViewModel.Provider bctComponentTileViewModelProvider,
      BctComponentDetailsViewModel.Provider bctComponentDetailsViewModelFactory,
      BctDomainElementToHardwareDetailsFlowMapper bctDomainElementToHardwareDetailsFlowMapper,
      BdPropertiesFactory factory,
      ProblemViewModelLazyProvider problemViewModelLazyProvider,
      BctCapacityTestOutcomeViewModel.Provider bctCapacityTestOutcomeViewModelFactory,
      BdFluentViewLoader viewLoader
   ) {
      this.bctComponentDetailsViewModelFactory = bctComponentDetailsViewModelFactory;
      this.bctDomainElementToHardwareDetailsFlowMapper = bctDomainElementToHardwareDetailsFlowMapper;
      this.selectedDomainElement = selectedDomainElement;
      this.problemViewModelLazyProvider = problemViewModelLazyProvider;
      this.bctCapacityTestOutcomeViewModelFactory = bctCapacityTestOutcomeViewModelFactory;
      this.bctComponentTileViewModel = bctComponentTileViewModelProvider.get(selectedDomainElement);
      this.sharedTexts = factory.createTextProperties(TxtProperties.class);
      this.bctOverviewTexts = factory.createTextProperties(BctOverviewTexts.class);
      this.viewLoader = viewLoader;
   }

   @Override
   public void init() {
      BdViewModel.super.init();
      if (this.selectedDomainElement.equals(BctDomainElement.CAPACITY_TEST)) {
         this.reportTypeProperty.set(BctComponentPanelViewModel.ReportType.CUSTOMER);
      }

      this.btnCustomerReportProperty.labelTextProperty().bind(this.bctOverviewTexts.customerReport());
      this.btnCustomerReportProperty.setOnAction(event -> this.reportTypeProperty.set(BctComponentPanelViewModel.ReportType.CUSTOMER));
      this.btnExtendedReportProperty.labelTextProperty().bind(this.bctOverviewTexts.extendedReport());
      this.btnExtendedReportProperty.setOnAction(event -> this.reportTypeProperty.set(BctComponentPanelViewModel.ReportType.EXTENDED));
      ListenerHandle.<BctComponentPanelViewModel.ReportType>createReadableFor(this.reportTypeProperty, reportType -> {
         Parent reportView;
         if (reportType == null) {
            reportView = null;
         } else {
            switch (reportType) {
               case CUSTOMER:
                  reportView = this.loadCustomerCapacityReport();
                  break;
               case EXTENDED:
                  reportView = this.loadExtendedCapacityReport();
                  break;
               default:
                  throw new IncompatibleClassChangeError();
            }
         }

         this.reportViewProperty.set(reportView);
      }).readAndSubscribe();
   }

   private Parent loadCustomerCapacityReport() {
      ViewTuple<CustomerCapacityReportView, CustomerCapacityReportViewModel> customerCapacityReportViewTuple = this.viewLoader
         .load(CustomerCapacityReportView.class);
      customerCapacityReportViewTuple.getViewModel().load();
      return customerCapacityReportViewTuple.getView();
   }

   private Parent loadExtendedCapacityReport() {
      ViewTuple<ExtendedCapacityReportView, ExtendedCapacityReportViewModel> extendedCapacityReportViewTuple = this.viewLoader
         .load(ExtendedCapacityReportView.class);
      extendedCapacityReportViewTuple.getViewModel().load();
      return extendedCapacityReportViewTuple.getView();
   }

   public BctComponentTileViewModel loadBctComponentTileViewModel() {
      return this.bctComponentTileViewModel;
   }

   public BctComponentDetailsViewModel createBctComponentDetailsViewModel() {
      Flow<BctHardwareDetails> bctHardwareDetailsFlow = this.bctDomainElementToHardwareDetailsFlowMapper.invoke(this.selectedDomainElement);
      return this.bctComponentDetailsViewModelFactory.get(this.selectedDomainElement, bctHardwareDetailsFlow);
   }

   public BctCapacityTestOutcomeViewModel createBctCapacityTestOutcomeViewModel(BctDomainElement bctDomainElement) {
      return this.bctCapacityTestOutcomeViewModelFactory.get(bctDomainElement);
   }

   @Override
   public void load() {
      BdViewModel.super.load();
      this.subModels.forEach(BdViewModel::load);
   }

   @Override
   public void unload() {
      BdViewModel.super.unload();
      this.subModels.forEach(BdViewModel::unload);
   }

   public AbstractProblemViewModel getProblemViewModel() {
      return this.problemViewModelLazyProvider.invoke(this.selectedDomainElement);
   }

   boolean isProblemViewVisible() {
      return this.selectedDomainElement == BctDomainElement.BCT || this.selectedDomainElement.getBctDomainType() == BctDomainType.ACTION;
   }

   boolean isDetailsViewVisible() {
      return BctDomainType.COMPONENT == this.selectedDomainElement.getBctDomainType();
   }

   boolean isBattery() {
      return this.selectedDomainElement == BctDomainElement.BATTERY;
   }

   boolean isWinterStorage() {
      return this.selectedDomainElement == BctDomainElement.WINTER_STORAGE;
   }

   boolean isCapacityTest() {
      return this.selectedDomainElement == BctDomainElement.CAPACITY_TEST;
   }

   public void addSubModel(BdViewModel viewModel) {
      this.subModels.add(viewModel);
   }

   public StringBinding detailsTextProperty() {
      return this.sharedTexts.details();
   }

   public StringBinding lastMeasurementProperty() {
      return this.bctOverviewTexts.lastMeasurement();
   }

   public BdButtonProperty getBtnCustomerReportProperty() {
      return this.btnCustomerReportProperty;
   }

   public BdButtonProperty getBtnExtendedReportProperty() {
      return this.btnExtendedReportProperty;
   }

   public ReadOnlyObjectProperty<BctComponentPanelViewModel.ReportType> reportTypeProperty() {
      return this.reportTypeProperty;
   }

   public ReadOnlyObjectProperty<Parent> reportViewProperty() {
      return this.reportViewProperty;
   }

   public interface Provider {
      BctComponentPanelViewModel get(BctDomainElement selectedDomainElement);
   }

   enum ReportType {
      CUSTOMER,
      EXTENDED;
   }
}
