package com.bosch.ebike.diagnostic.bdp.ui.view.biketransfer.bes3;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.BikeProductionData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.InstallationMethod;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.domain.service.assistmode.AssistMode;
import com.bosch.ebike.diagnostic.bdp.domain.service.assistmode.AssistModeAddress.AssistModeTransferDetails;
import com.bosch.ebike.diagnostic.bdp.ui.view.biketransfer.data.BikeTransferDetail;
import com.bosch.ebike.diagnostic.bdp.ui.view.biketransfer.data.BikeTransferDetails;
import com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdate.updateview.ComponentUpdateStepViewModel;
import com.bosch.ebike.diagnostic.common.common.data.BikeGenerationStatic;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.common.settings.data.ProductionStepNecessity;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import com.bosch.ebike.diagnostic.data.softwareupdate.UpdatePlan;
import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateComponentId;
import com.bosch.ebike.diagnostic.service.bes3.IbdUpdateComponentIdBes3;
import java.util.Collection;
import java.util.Set;
import java.util.stream.Collectors;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javax.inject.Inject;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Bes3BikeTransferViewModel implements BdViewModel {
   private static final Logger LOGGER = LoggerFactory.getLogger(Bes3BikeTransferViewModel.class);
   private final StringProperty txtToolbarTitle = new SimpleStringProperty();
   private final ObjectProperty<SubscribableProgress> subscribableProgress = new SimpleObjectProperty<>();
   private final ObjectProperty<Integer> progressForView = new SimpleObjectProperty<>(0);
   private final BdButtonProperty closeButtonProperty = new BdButtonProperty();
   private final BdPropertiesFactory propertiesFactory;
   private final ObjectProperty<Runnable> onCloseHandlerProperty = new SimpleObjectProperty<>();
   private boolean isDetectedFlashInProgress = false;
   private Bes3BikeTransferViewTexts properties;
   @Inject
   private Settings settings;
   @Inject
   private ComponentUpdateStepViewModel componentUpdateStepViewModel;
   private final ObjectProperty<BikeTransferDetails> transferDetails = new SimpleObjectProperty<>();

   @Inject
   public Bes3BikeTransferViewModel(BdPropertiesFactory propertiesFactory) {
      this.propertiesFactory = propertiesFactory;
   }

   public SubscribableProgress getSubscribableProgress() {
      return this.subscribableProgress.get();
   }

   public ObjectProperty<SubscribableProgress> subscribableProgressProperty() {
      return this.subscribableProgress;
   }

   public void setSubscribableProgress(SubscribableProgress progress) {
      this.subscribableProgress.set(progress);
      this.txtToolbarTitleProperty().bind(this.getProperties().transferToBike());
   }

   public String getTxtToolbarTitle() {
      return this.txtToolbarTitle.get();
   }

   public StringProperty txtToolbarTitleProperty() {
      return this.txtToolbarTitle;
   }

   public ReadOnlyObjectProperty<Integer> progressPropertyForView() {
      return this.progressForView;
   }

   void closePopup() {
      Runnable onCloseHandler = this.onCloseHandlerProperty().get();
      if (null != onCloseHandler) {
         LOGGER.debug("Produced bike was removed, trying to close production transfer");
         onCloseHandler.run();
      }
   }

   public ObjectProperty<BikeTransferDetails> getTransferDetailsProperty() {
      return this.transferDetails;
   }

   public Bes3BikeTransferViewTexts getProperties() {
      return this.properties;
   }

   void composeProductionTransferDetails(BikeProductionData bikeProductionData) {
      ConfigurationData selectedConfiguration = bikeProductionData.getConfigurationData();
      String oemBikeModelId = bikeProductionData.getOemBikeModelId();
      String batteryKeyLockNumber = bikeProductionData.getBatteryKeyLockNumber();
      String bikeId = bikeProductionData.getBikeId();
      String note = bikeProductionData.getNote();
      BikeTransferDetails details = new BikeTransferDetails(this.properties.details());
      details.details().add(new BikeTransferDetail(this.properties.configuration(), selectedConfiguration.getName()));
      details.details().add(new BikeTransferDetail(this.properties.oemBikeModelId(), oemBikeModelId));
      details.details().add(new BikeTransferDetail(this.properties.bikeID(), bikeId));
      ProductionStepNecessity batteryLockNumberNecessity = this.settings.get(Setting.ProductionBatteryLockNumberElement);
      if (batteryKeyLockNumber != null && batteryLockNumberNecessity != ProductionStepNecessity.HIDDEN) {
         details.details().add(new BikeTransferDetail(this.properties.batteryLockKeyNumber(), batteryKeyLockNumber));
      }

      ProductionStepNecessity notesNecessity = this.settings.get(Setting.ProductionNotesElement);
      if (note != null && notesNecessity != ProductionStepNecessity.HIDDEN) {
         details.details().add(new BikeTransferDetail(this.properties.note(), note));
      }

      this.transferDetails.set(details);
   }

   void composeTransferAssistModeDetails(AssistModeTransferDetails transferDetails) {
      BikeTransferDetails total = new BikeTransferDetails(this.properties.txtSupportModi());
      BikeTransferDetail oneInstallDetail = this.buildOneDetailOfAssistMode(transferDetails.getToInstall(), this.properties.txtInstall());
      BikeTransferDetail oneRemoveDetail = this.buildOneDetailOfAssistMode(transferDetails.getToRemove(), this.properties.txtRemove());
      Set<IbdUpdateComponentId> involvedComponents = transferDetails.getInvolvedComponents()
         .stream()
         .map(IbdUpdateComponentIdBes3::new)
         .collect(Collectors.toSet());
      this.componentUpdateStepViewModel.showTilesForComponents(involvedComponents);
      total.details().addAll(oneInstallDetail, oneRemoveDetail);
      this.transferDetails.set(total);
   }

   private BikeTransferDetail buildOneDetailOfAssistMode(Collection<AssistMode> source, StringBinding detailDescription) {
      StringBuilder detailValue = new StringBuilder();
      source.forEach(oneAM -> detailValue.append(oneAM.getName()).append("\n"));
      return new BikeTransferDetail(detailDescription, detailValue.toString());
   }

   public ObjectProperty<Runnable> onCloseHandlerProperty() {
      return this.onCloseHandlerProperty;
   }

   @Override
   public void init() {
      this.properties = this.propertiesFactory.createTextProperties(Bes3BikeTransferViewTexts.class);
      this.initComponentUpdateStepViewModel();
      this.initCloseButtonProperty();
   }

   private void initComponentUpdateStepViewModel() {
      this.componentUpdateStepViewModel.init();
      this.componentUpdateStepViewModel.setOnCloseAction(this::closePopup);
      this.componentUpdateStepViewModel.statusProperty().set(ComponentUpdateStepViewModel.Status.FLASHING);
   }

   private void initCloseButtonProperty() {
      this.closeButtonProperty.visibleProperty().bind(this.componentUpdateStepViewModel.closeButtonProperty().visibleProperty());
      this.closeButtonProperty.setOnAction(e -> this.closePopup());
   }

   public boolean isDetectedFlashInProgress() {
      return this.isDetectedFlashInProgress;
   }

   public void setDetectedFlashInProgress(boolean detectedFlashInProgress) {
      this.isDetectedFlashInProgress = detectedFlashInProgress;
   }

   public ComponentUpdateStepViewModel getComponentUpdateStepViewModel() {
      return this.componentUpdateStepViewModel;
   }

   @Override
   public void load() {
      this.componentUpdateStepViewModel.load();
   }

   @Override
   public void unload() {
      this.componentUpdateStepViewModel.unload();
   }

   protected BdButtonProperty closeButtonProperty() {
      return this.closeButtonProperty;
   }

   public void setUpdatePlanAndInstallationMethod(@NotNull UpdatePlan updatePlan, InstallationMethod installationMethod) {
      this.componentUpdateStepViewModel.setShortenedFlashingProperty(installationMethod == InstallationMethod.SHORTEN);
      this.componentUpdateStepViewModel.handleBikeFlashProgress(BikeGenerationStatic.BES3, updatePlan);
   }
}
