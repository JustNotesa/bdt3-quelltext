package com.bosch.ebike.diagnostic.bdp.ui.view.production.step.configuration;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ProductionContainer.Methods.GetProductionContainerData;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationKt;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationSetKt;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.ProductionContainerData;
import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.data.ConfigurationDetailsI18n;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationDetails;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ProductionConfiguration;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser.popup.ConfigurationBrowserPopupConfiguration;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.details.ConfigurationDetailsView;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.dropdowntextfield.ConfigurationDropdownTextField;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.dropdowntextfield.dropdown.ConfigurationItem;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.dropdowntextfield.dropdown.ConfigurationItemFactory;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.ProductionStepProperty;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.ProductionStepView;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.InvalidArgument;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.google.inject.Inject;
import java.util.Objects;
import javafx.beans.binding.Bindings;
import javafx.beans.property.ObjectProperty;
import javafx.css.PseudoClass;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ConfigurationStepView extends ProductionStepView<ConfigurationStepViewModel> {
   private static final Logger LOGGER = LoggerFactory.getLogger(ConfigurationStepView.class);
   @FXML
   private HBox boxConfigurationStep;
   @FXML
   private StackPane configurationStepState;
   @FXML
   private VBox boxConfigurationArea;
   @FXML
   private ConfigurationDropdownTextField drpConfiguration;
   @FXML
   private BdText txtConfigurationStepInstruction;
   @FXML
   private VBox boxConfigurationDetails;
   @FXML
   private BdText txtConfigurationDetailsName;
   @FXML
   private ConfigurationDetailsView configurationDetailsView;
   @Inject
   private ConfigurationDetailsI18n configurationDetailsI18n;
   @Inject
   private Bus bus;
   @Inject
   private BdPopupProvider popupProvider;
   @Inject
   private ConfigurationItemFactory configurationItemFactory;
   private BdPopupControl<ProductionConfiguration> configurationBrowserPopup;

   @Override
   protected void doInitialize() {
      this.configurationDetailsView.pseudoClassStateChanged(PseudoClass.getPseudoClass("MIN_RES"), this.viewModel.isProductionViewInSmallResolution());
      this.txtConfigurationDetailsName.pseudoClassStateChanged(PseudoClass.getPseudoClass("MIN_RES"), this.viewModel.isProductionViewInSmallResolution());
      this.configurationDetailsView.initInPlaceOfDI(this.configurationDetailsI18n);
      this.configurationDetailsView.setVariant(ConfigurationDetailsView.Variant.PRODUCTION_OVERVIEW);
      this.initConfigurationStep();
      this.initKeyAndFocusHandling(this.boxConfigurationStep, ProductionStepProperty.ProductionStep.CONFIGURATION);
   }

   @Override
   public void onFocussed() {
      (this.drpConfiguration.isVisible() ? this.drpConfiguration : this.boxConfigurationStep).requestFocus();
   }

   private void initConfigurationStep() {
      ProductionStepProperty productionStepProperty = this.viewModel.getStepProperty();
      ObjectProperty<ProductionStepProperty.ProductionStepState> stateProperty = productionStepProperty.stateProperty();
      this.bindProductionStepState(this.boxConfigurationStep, stateProperty);
      this.bindProductionStepState(this.configurationStepState, stateProperty);
      this.bindProductionStepState(this.txtConfigurationStepInstruction, stateProperty);
      this.setMouseFocusCatcher(this.boxConfigurationStep);
      this.configurationStepState.setAlignment(Pos.TOP_CENTER);
      this.boxConfigurationArea
         .prefHeightProperty()
         .bind(
            Bindings.createDoubleBinding(
               this::computeConfigurationAreaPrefHeight, this.boxConfigurationArea.widthProperty(), this.boxConfigurationDetails.visibleProperty()
            )
         );
      this.drpConfiguration.textProperty().bindBidirectional(this.getViewModel().configurationInputTextProperty());
      this.drpConfiguration.selectedConfigurationProperty().addListener((obs, prev, configItem) -> {
         if (configItem == null) {
            this.getViewModel().selectedConfigurationProperty().set(null);
         } else {
            this.getViewModel().selectedConfigurationProperty().set(Either.right(configItem));
         }
      });
      this.drpConfiguration.visibleProperty().bind(this.getViewModel().configurationBrowserVisibleProperty());
      this.drpConfiguration.managedProperty().bind(this.getViewModel().configurationBrowserVisibleProperty());
      this.getViewModel()
         .selectedConfigurationProperty()
         .addListener(
            (obs, prev, curr) -> {
               ConfigurationItem configurationItem = curr == null ? null : curr.orElse(null);
               if (!Objects.equals(this.drpConfiguration.selectedConfigurationProperty().get(), configurationItem)) {
                  this.drpConfiguration.selectConfiguration(configurationItem);
               }

               if (configurationItem != null && configurationItem.getId() != null) {
                  ConfigurationDetails configDetails = ConfigurationDetails.lift(
                     this.bus
                        .rpcSync(ConfigurationKt.GetConfiguration(configurationItem.getId()).getMethods().getGetBean())
                        .observeLeft(EitherUtils.log(LOGGER))
                        .orElse(null)
                  );
                  this.getProductionContainer(configDetails).handle(EitherUtils.log(LOGGER), this.configurationDetailsView::setProductionContainerData);
                  this.configurationDetailsView.setConfigurationDetails(configDetails);
               } else {
                  this.configurationDetailsView.setConfigurationDetails(null);
                  this.configurationDetailsView.setProductionContainerData(null);
               }
            }
         );
      this.drpConfiguration.onDetailedSearchSelectedProperty().set(this::onDetailSearchClicked);
      this.txtConfigurationStepInstruction.textProperty().bind(productionStepProperty.instructionProperty());
      this.drpConfiguration.availableConfigurationsProperty().set(this.getViewModel().availableConfigurationList());
      this.txtConfigurationDetailsName.textProperty().bind(this.getViewModel().configurationDetailsTitleProperty());
      this.boxConfigurationDetails
         .visibleProperty()
         .bind(this.getViewModel().selectedConfigurationProperty().isNotNull().and(this.drpConfiguration.visibleProperty()));
      this.boxConfigurationDetails.managedProperty().bind(this.boxConfigurationDetails.visibleProperty());
   }

   private Double computeConfigurationAreaPrefHeight() {
      synchronized (this) {
         return this.boxConfigurationArea.minHeight(this.boxConfigurationArea.getWidth()) + 30.0;
      }
   }

   private Either<ErrorResult, ProductionContainerData> getProductionContainer(ConfigurationData curr) {
      return this.getProductionContainer(curr.getParentId());
   }

   private Either<ErrorResult, ProductionContainerData> getProductionContainer(Long configurationSetId) {
      if (configurationSetId != null && configurationSetId >= 0L) {
         Long productionContainerId = this.bus.read(ConfigurationSetKt.GetConfigurationSet(configurationSetId).getDataPoints().getProductionContainer());
         return this.bus.rpcSync(GetProductionContainerData.INSTANCE, productionContainerId);
      } else {
         return Either.left(InvalidArgument.INSTANCE);
      }
   }

   public void onDetailSearchClicked() {
      if (this.configurationBrowserPopup == null) {
         this.configurationBrowserPopup = this.popupProvider
            .getConfigurationBrowser(
               this::onConfigurationBrowserPopupDone, new ConfigurationBrowserPopupConfiguration.Production(this.drpConfiguration.textProperty().get())
            );
      }

      this.configurationBrowserPopup.show();
   }

   void onConfigurationBrowserPopupDone(ProductionConfiguration productionConfiguration) {
      if (productionConfiguration != null) {
         ConfigurationItem configItem = this.configurationItemFactory.make(this.bus, productionConfiguration.getDetails().getBase());
         this.drpConfiguration.selectConfiguration(configItem);
         this.uiExecutor.execute(() -> this.viewModel.getOwner().stepDone(ProductionStepProperty.ProductionStep.CONFIGURATION));
      }
   }

   public ConfigurationDropdownTextField getDrpConfiguration() {
      return this.drpConfiguration;
   }

   public BdText getTxtConfigurationStepInstruction() {
      return this.txtConfigurationStepInstruction;
   }

   public StackPane getConfigurationStepState() {
      return this.configurationStepState;
   }
}
