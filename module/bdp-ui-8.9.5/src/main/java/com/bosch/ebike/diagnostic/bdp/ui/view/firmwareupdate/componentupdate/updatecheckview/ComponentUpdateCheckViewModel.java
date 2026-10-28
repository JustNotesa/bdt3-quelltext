package com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdate.updatecheckview;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ToolUpdate.DataPoints.AvailableUpdateInfo;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdUpdateReleaseSet;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.IbdVersionInfo;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.IbdVersionInfoBes3;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.IbdVersionInfo.Type;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2ComponentFirmware;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutProperty;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutBase.CalloutType;
import com.bosch.ebike.diagnostic.base.ui.control.checkbox.BdCheckboxProperty;
import com.bosch.ebike.diagnostic.base.ui.control.dropdown.BdDropDownProperty;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconViewProperty;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.style.BdColor;
import com.bosch.ebike.diagnostic.bdp.domain.service.releaseset.ComponentUpdateCheckStatus;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.progressspinner.ProgressSpinnerSingleIconProperty;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.PkiWarningProvider;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties;
import com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdate.ComponentUpdateStatusReport;
import com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdatedetails.ComponentUpdateDetails;
import com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdatedetails.ComponentUpdateDetailsViewModel;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.data.BikeGeneration;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.domain.service.pki.PkiAddress.Methods.IsContainerPkiInconsistent;
import com.bosch.ebike.diagnostic.feature.bikeupdate.IbdUpdateComponentIdBes2;
import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateComponentId;
import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateReleaseSetInfo;
import com.bosch.ebike.diagnostic.feature.releaseset.api.ReleaseSetServiceBes2;
import com.bosch.ebike.diagnostic.feature.releaseset.api.ReleaseSetServiceBes3;
import com.bosch.ebike.diagnostic.service.GenerationService;
import com.bosch.ebike.diagnostic.service.bes3.Bes3BaseBikeInformationService;
import com.bosch.ebike.diagnostic.service.bes3.IbdUpdateComponentIdBes3;
import com.google.inject.Inject;
import com.vdurmont.semver4j.Semver;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.Function;
import java.util.stream.Collectors;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.BooleanExpression;
import javafx.beans.binding.ObjectExpression;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.value.ObservableValue;
import javafx.beans.value.WritableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ComponentUpdateCheckViewModel implements BdViewModel {
   private static final Logger LOGGER = LoggerFactory.getLogger(ComponentUpdateCheckViewModel.class);
   @Inject
   UiParticipantMixin mixin;
   @Inject
   BdPropertiesFactory propertiesFactory;
   @Inject
   private PkiWarningProvider pkiWarningProvider;
   @Inject
   private SharedProperties sharedProperties;
   @Inject
   private ComponentUpdateCheckModel model;
   @Inject
   private GenerationService generationService;
   private ComponentUpdateCheckViewTexts textProperties;
   private final BdCalloutProperty bdpUpdateAvailableCalloutProperty = new BdCalloutProperty(CalloutType.INFO);
   private final BdCalloutProperty bdpUpdateRequiredCalloutProperty = new BdCalloutProperty(CalloutType.ERROR);
   private final BdCalloutProperty pkiWarningCalloutProperty = new BdCalloutProperty(CalloutType.WARNING);
   private final BdCalloutProperty noReleaseSetsCalloutProperty = new BdCalloutProperty(CalloutType.WARNING);
   private final BdCalloutProperty updateCheckFailedCalloutProperty = new BdCalloutProperty(CalloutType.WARNING);
   private final BdDropDownProperty<IbdUpdateReleaseSetInfo> updateSetsDropDownProperty = new BdDropDownProperty<>();
   private final BdCheckboxProperty allowSamegradeCheckboxProperty = new BdCheckboxProperty();
   private final BdButtonProperty continueButtonProperty = new BdButtonProperty();
   private final List<Runnable> onContinueActions = new ArrayList<>();
   private final List<Runnable> onUnloadActions = new ArrayList<>();
   protected final ObjectProperty<IbdUpdateReleaseSetInfo> selectedReleaseSetProperty = new SimpleObjectProperty<>();
   protected final ObjectProperty<IbdUpdateReleaseSetInfo> allVersionInfosOfSelectedReleaseSetProperty = new SimpleObjectProperty<>();
   protected final ObjectProperty<IbdUpdateReleaseSetInfo> filteredVersionInfosOfSelectedReleaseSetProperty = new SimpleObjectProperty<>();
   protected final BooleanExpression outdatedBikeProperty = Bindings.createBooleanBinding(
      this::doFilteredVersionInfosContainFirmware, this.filteredVersionInfosOfSelectedReleaseSetProperty
   );
   private final ObjectProperty<ComponentUpdateStatusReport> updateStatusReportProperty = new SimpleObjectProperty<>(
      ComponentUpdateStatusReport.UPDATE_CHECK_PENDING
   );
   protected final BooleanProperty samegradeAllowedProperty = new SimpleBooleanProperty();
   protected final BooleanProperty bdpUpdateAvailableProperty = new SimpleBooleanProperty();
   protected final BooleanProperty bdpUpdateRequiredProperty = new SimpleBooleanProperty();
   private final ProgressSpinnerSingleIconProperty progressSpinnerSingleIconProperty = new ProgressSpinnerSingleIconProperty();
   private final BdIconViewProperty icoStatusProperty = new BdIconViewProperty();
   private final StringProperty txtStatusProperty = new SimpleStringProperty();
   private final ObservableList<ComponentUpdateDetailsViewModel> componentUpdateDetailsViewModels = FXCollections.synchronizedObservableList(
      FXCollections.observableArrayList()
   );
   protected final BooleanProperty updateInputsValid = new SimpleBooleanProperty();
   private static final String NOW_SHOWING = "now showing";
   private static final String NOT_SHOWING_ANYMORE = "not showing anymore";

   @Override
   public void init() {
      this.textProperties = this.propertiesFactory.createTextProperties(ComponentUpdateCheckViewTexts.class);
      this.initBdpUpdateAvailableCalloutProperty();
      this.initBdpUpdateRequiredCalloutProperty();
      this.initPkiWarningCalloutProperty();
      this.initUpdateSetsDropDown();
      this.initAllowSamegradeCheckbox();
      this.initContinueButton();
   }

   @Override
   public void load() {
      this.model.startSubscriptions();
      this.manageBdpUpdateAvailability();
      this.manageSelectedVersionInfos();
      this.manageUpdateDetailsViewModels();
      this.manageUpdateStatusReport();
   }

   protected void addOnUnloadAction(Runnable action) {
      this.onUnloadActions.add(action);
   }

   @Override
   public void unload() {
      this.mixin.getAllOpenSubscriptions().forEach(this.mixin::unsubscribeAll);
      this.onUnloadActions.forEach(Runnable::run);
      this.model.stopSubscriptions();
   }

   private boolean doFilteredVersionInfosContainFirmware() {
      IbdUpdateReleaseSetInfo releaseSetInfo = this.filteredVersionInfosOfSelectedReleaseSetProperty.get();
      return releaseSetInfo != null
         && releaseSetInfo.getArtifacts()
            .stream()
            .anyMatch(
               versionInfo -> versionInfo instanceof IbdVersionInfoBes3
                  || versionInfo instanceof Bes2ComponentFirmware && versionInfo.getType() == Type.FIRMWARE
            );
   }

   <T> void logChange(ObservableValue<T> observable, String description, Function<T, String> translator) {
      ListenerHandle.<T>createReadableFor(observable, value -> LOGGER.info("{}: {}", description, translator.apply(value))).subscribe();
   }

   protected ComponentUpdateCheckViewTexts textProperties() {
      return this.textProperties;
   }

   private void initBdpUpdateAvailableCalloutProperty() {
      this.bdpUpdateAvailableCalloutProperty.customIconProperty().set(BdIcon.UPDATE);
      this.bdpUpdateAvailableCalloutProperty.labelTextProperty().bind(this.textProperties.toolUpdateAvailable());
      this.bdpUpdateAvailableCalloutProperty.visibleProperty().bind(this.bdpUpdateAvailableProperty);
      this.bdpUpdateAvailableCalloutProperty.managedProperty().bind(this.bdpUpdateAvailableCalloutProperty.visibleProperty());
      this.logChange(
         this.bdpUpdateAvailableCalloutProperty.visibleProperty(),
         "BDP update available callout",
         visible -> Boolean.TRUE.equals(visible) ? "now showing" : "not showing anymore"
      );
   }

   protected BdCalloutProperty bdpUpdateAvailableCalloutProperty() {
      return this.bdpUpdateAvailableCalloutProperty;
   }

   private void initBdpUpdateRequiredCalloutProperty() {
      this.bdpUpdateRequiredCalloutProperty.labelTextProperty().bind(this.textProperties.bdpUpdateRequiredInfo());
      this.bdpUpdateRequiredCalloutProperty.visibleProperty().bind(this.bdpUpdateRequiredProperty);
      this.bdpUpdateRequiredCalloutProperty.managedProperty().bind(this.bdpUpdateRequiredCalloutProperty.visibleProperty());
      ListenerHandle.<IbdUpdateReleaseSetInfo>createReadableFor(
            this.selectedReleaseSetProperty, releaseSet -> this.bdpUpdateRequiredProperty.set(this.computeIsBdpUpdateRequired(releaseSet))
         )
         .readAndSubscribe();
      this.logChange(
         this.bdpUpdateRequiredCalloutProperty.visibleProperty(),
         "BDP update required callout",
         visible -> Boolean.TRUE.equals(visible) ? "now showing" : "not showing anymore"
      );
   }

   private boolean computeIsBdpUpdateRequired(IbdUpdateReleaseSetInfo ibdUpdateReleaseSet) {
      if (ibdUpdateReleaseSet != null) {
         IbdUpdateReleaseSet releaseSet = ibdUpdateReleaseSet.getReleaseSet();
         Semver bdpVersion = this.model.getBdpVersion();
         Semver minBdpVersion = releaseSet.getMinimumBdpVersion();
         if (bdpVersion.isLowerThan(minBdpVersion.withClearedSuffixAndBuild())) {
            LOGGER.info("BDP update required: from {} to at least {}", bdpVersion, minBdpVersion);
            return true;
         }

         LOGGER.info("No BDP update required - current version {} matches minimum required version {} of the release set", bdpVersion, minBdpVersion);
      }

      return false;
   }

   protected BdCalloutProperty bdpUpdateRequiredCalloutProperty() {
      return this.bdpUpdateRequiredCalloutProperty;
   }

   private void initPkiWarningCalloutProperty() {
      this.pkiWarningCalloutProperty.visibleProperty().set(false);
      this.pkiWarningCalloutProperty.managedProperty().set(false);
      if (BikeGeneration.BES2 != this.generationService.getGeneration().getValue()) {
         ListenerHandle.<IbdUpdateReleaseSetInfo>createReadableFor(this.allVersionInfosOfSelectedReleaseSetProperty, versions -> {
            Set<String> releaseSetPkiStrings = versions != null ? versions.getPkiStrings() : Set.of();
            Boolean isPkiInconsistent = this.mixin.getBus().rpcSync(IsContainerPkiInconsistent.INSTANCE, releaseSetPkiStrings).orElse(false);
            this.pkiWarningProvider.showOrHideContainerPkiWarning(this.pkiWarningCalloutProperty, isPkiInconsistent, releaseSetPkiStrings);
         }).subscribe();
         this.logChange(
            this.pkiWarningCalloutProperty.visibleProperty(),
            "PKI warning callout",
            visible -> Boolean.TRUE.equals(visible) ? "now showing" : "not showing anymore"
         );
      }
   }

   protected BdCalloutProperty pkiWarningCalloutProperty() {
      return this.pkiWarningCalloutProperty;
   }

   void initUpdateSetsDropDown() {
      this.updateSetsDropDownProperty.itemsProperty().set(this.model.getAvailableReleaseSets());
      this.updateSetsDropDownProperty.valueProperty().bindBidirectional(this.selectedReleaseSetProperty);
      this.initAutoSelectionOfReleaseSet();
      this.updateSetsDropDownProperty
         .visibleProperty()
         .bind(
            Bindings.createBooleanBinding(
               () -> 1 < this.model.getAvailableReleaseSets().size()
                  || 1 == this.model.getAvailableReleaseSets().size() && this.model.getAvailableReleaseSets().get(0) != this.selectedReleaseSetProperty.get(),
               this.selectedReleaseSetProperty,
               this.model.getAvailableReleaseSets()
            )
         );
      this.updateSetsDropDownProperty.managedProperty().bind(this.updateSetsDropDownProperty.visibleProperty());
      this.updateSetsDropDownProperty.labelTextProperty().bind(this.sharedProperties.getTextProperty().updateSet());
      this.updateSetsDropDownProperty.placeholderTextProperty().bind(this.textProperties.categoryDefaultText());
      this.updateSetsDropDownProperty.setItemTranslator(it -> Bindings.createStringBinding(() -> it == null ? "" : it.getReleaseSet().getName()));
      this.logChange(
         this.updateSetsDropDownProperty.valueProperty(),
         "Selected release set",
         releaseSet -> releaseSet != null ? releaseSet.getReleaseSet().getName() + " (" + releaseSet.getReleaseSet().getId() + ")" : "null"
      );
   }

   void initAutoSelectionOfReleaseSet() {
      ListenerHandle.<IbdUpdateReleaseSetInfo>createReadableFor(
            this.model.getAvailableReleaseSets(),
            () -> {
               ArrayList<IbdUpdateReleaseSetInfo> releaseSets = new ArrayList<>(this.model.getAvailableReleaseSets());
               if (releaseSets.size() == 1) {
                  IbdUpdateReleaseSetInfo releaseSetToBeAutoSelected = releaseSets.get(0);
                  LOGGER.info(
                     "Auto select the only available release set {} ({})",
                     releaseSetToBeAutoSelected.getReleaseSet().getName(),
                     releaseSetToBeAutoSelected.getReleaseSet().getId()
                  );
                  this.selectedReleaseSetProperty.set(releaseSetToBeAutoSelected);
               } else if (this.selectedReleaseSetProperty.get() != null) {
                  LOGGER.info("Auto unselect the currently selected release set");
                  this.selectedReleaseSetProperty.set(null);
               }
            }
         )
         .readAndSubscribe();
   }

   protected BdDropDownProperty<IbdUpdateReleaseSetInfo> updateSetsDropDownProperty() {
      return this.updateSetsDropDownProperty;
   }

   void initAllowSamegradeCheckbox() {
      this.allowSamegradeCheckboxProperty.selectedProperty().bindBidirectional(this.samegradeAllowedProperty);
      this.allowSamegradeCheckboxProperty.labelTextProperty().bind(this.textProperties.forceUpdateText());
      this.allowSamegradeCheckboxProperty.visibleProperty().bind(this.selectedReleaseSetProperty.isNotNull());
      this.allowSamegradeCheckboxProperty.managedProperty().bind(this.allowSamegradeCheckboxProperty.visibleProperty());
      this.logChange(
         this.allowSamegradeCheckboxProperty.selectedProperty(),
         "Samegrade",
         samegradeAllowed -> Boolean.TRUE.equals(samegradeAllowed) ? "now allowed" : "not allowed anymore"
      );
   }

   protected BdCheckboxProperty allowSamegradeCheckboxProperty() {
      return this.allowSamegradeCheckboxProperty;
   }

   void initContinueButton() {
      this.continueButtonProperty.labelTextProperty().bind(this.textProperties.textContinueButtonText());
      this.continueButtonProperty.disableProperty().bind(this.bdpUpdateRequiredProperty.or(this.updateInputsValid.not()).or(this.outdatedBikeProperty.not()));
      this.continueButtonProperty.setOnAction(e -> this.onContinueButtonClicked());
   }

   protected BdButtonProperty continueButtonProperty() {
      return this.continueButtonProperty;
   }

   private void manageBdpUpdateAvailability() {
      this.mixin
         .subscribeToDataPointAndReadFromUi(
            AvailableUpdateInfo.INSTANCE, updateInfo -> this.bdpUpdateAvailableProperty.set(updateInfo != null && updateInfo.getUpdateAvailable())
         );
   }

   void manageUpdateStatusReport() {
      this.noReleaseSetsCalloutProperty.labelTextProperty().bind(this.textProperties().textOverviewStatusErrorText());
      this.updateCheckFailedCalloutProperty.labelTextProperty().bind(this.textProperties().textOverviewStatusRequestFailedText());
      this.updateStatusReport();
      ListenerHandle.createReadableFor(this.model.getUpdateCheckStatus(), this::updateStatusReport).subscribe();
      ListenerHandle.createReadableFor(this.model.getAvailableReleaseSets(), this::updateStatusReport).subscribe();
      ListenerHandle.createReadableFor(this.selectedReleaseSetProperty, this::updateStatusReport).subscribe();
      ListenerHandle.createReadableFor(this.outdatedBikeProperty, this::updateStatusReport).subscribe();
      ListenerHandle.createReadableFor(this.updateStatusReportProperty(), this::doUpdateStatusReport).readAndSubscribe();
   }

   private void updateStatusReport() {
      ComponentUpdateCheckStatus updateCheckStatus = this.model.getUpdateCheckStatus().get();
      switch (updateCheckStatus) {
         case PENDING:
            this.updateStatusReportProperty.set(ComponentUpdateStatusReport.UPDATE_CHECK_PENDING);
            break;
         case COLLECTING_BIKE_DATA:
            this.updateStatusReportProperty.set(ComponentUpdateStatusReport.COLLECTING_BIKE_DATA);
            break;
         case NO_BIKE_CONNECTED:
         case INCOMPATIBLE_BIKE:
            this.updateStatusReportProperty.set(ComponentUpdateStatusReport.NO_RELEASE_SETS_AVAILABLE);
            break;
         case NOT_IN_DIAGNOSIS_MODE:
            this.updateStatusReportProperty.set(ComponentUpdateStatusReport.NOT_IN_DIAGNOSIS_MODE);
            break;
         case NOT_LOGGED_IN:
            this.updateStatusReportProperty.set(ComponentUpdateStatusReport.NOT_LOGGED_IN);
            break;
         case CHECKING_FOR_UPDATES:
            this.updateStatusReportProperty.set(ComponentUpdateStatusReport.CHECKING_FOR_UPDATES);
            break;
         case UPDATE_CHECK_FAILED:
            this.updateStatusReportProperty.set(ComponentUpdateStatusReport.UPDATE_CHECK_FAILED);
            break;
         case UPDATE_CHECK_FINISHED:
            boolean noReleaseSetsAvailable = this.model.getAvailableReleaseSets().isEmpty();
            if (noReleaseSetsAvailable) {
               this.updateStatusReportProperty.set(ComponentUpdateStatusReport.NO_RELEASE_SETS_AVAILABLE);
            } else {
               boolean noReleaseSetSelected = this.selectedReleaseSetProperty.get() == null;
               if (noReleaseSetSelected) {
                  this.updateStatusReportProperty.set(ComponentUpdateStatusReport.NO_RELEASE_SET_SELECTED);
               } else {
                  this.updateStatusReportProperty
                     .set(this.outdatedBikeProperty.get() ? ComponentUpdateStatusReport.UPDATES_AVAILABLE : ComponentUpdateStatusReport.NO_UPDATES_AVAILABLE);
               }
            }
            break;
         default:
            LOGGER.error("No status report transition defined for update check status {}", updateCheckStatus.name());
            this.updateStatusReportProperty.set(ComponentUpdateStatusReport.UPDATE_CHECK_FAILED);
      }
   }

   protected ReadOnlyObjectProperty<ComponentUpdateStatusReport> updateStatusReportProperty() {
      return this.updateStatusReportProperty;
   }

   void manageSelectedVersionInfos() {
      ListenerHandle.createReadableFor(this.selectedReleaseSetProperty, this::updateFullVersionInfos).subscribe();
      ListenerHandle.createReadableFor(this.allVersionInfosOfSelectedReleaseSetProperty, this::updateFilteredVersionInfos).subscribe();
      ListenerHandle.createReadableFor(this.samegradeAllowedProperty, this::updateFilteredVersionInfos).subscribe();
      this.updateFullVersionInfos();
   }

   void updateFullVersionInfos() {
      IbdUpdateReleaseSetInfo versionInfos = null;
      IbdUpdateReleaseSetInfo selectedReleaseSet = this.selectedReleaseSetProperty.get();
      if (selectedReleaseSet != null) {
         Either<ErrorResult, ? extends IbdUpdateReleaseSetInfo> filteredVersionInfosResult = selectedReleaseSet.getWithoutUnknownApplications();
         if (filteredVersionInfosResult.isRight()) {
            versionInfos = filteredVersionInfosResult.getRight();
         } else {
            this.updateStatusReportProperty.set(ComponentUpdateStatusReport.NO_RELEASE_SETS_AVAILABLE);
         }
      }

      this.allVersionInfosOfSelectedReleaseSetProperty.set(versionInfos);
   }

   void updateFilteredVersionInfos() {
      IbdUpdateReleaseSetInfo versionInfos = null;
      IbdUpdateReleaseSetInfo fullVersionInfos = this.allVersionInfosOfSelectedReleaseSetProperty.get();
      if (fullVersionInfos != null) {
         if (this.samegradeAllowedProperty.get()) {
            versionInfos = fullVersionInfos;
         } else {
            Either<ErrorResult, ? extends IbdUpdateReleaseSetInfo> filteredVersionInfosResult = fullVersionInfos.getWithoutSamegradesExceptComponentInBootloaderMode();
            if (filteredVersionInfosResult.isRight()) {
               versionInfos = filteredVersionInfosResult.getRight();
            } else {
               this.updateStatusReportProperty.set(ComponentUpdateStatusReport.NO_RELEASE_SETS_AVAILABLE);
            }
         }
      }

      this.filteredVersionInfosOfSelectedReleaseSetProperty.set(versionInfos);
   }

   private void manageUpdateDetailsViewModels() {
      ListenerHandle.createReadableFor(this.filteredVersionInfosOfSelectedReleaseSetProperty, this::updateComponentUpdateDetails).readAndSubscribe();
      ListenerHandle.<ComponentUpdateDetailsViewModel>createReadableFor(
            this.componentUpdateDetailsViewModels,
            () -> {
               List<BooleanProperty> inputValidProperties = this.componentUpdateDetailsViewModels
                  .stream()
                  .map(ComponentUpdateDetailsViewModel::inputValidProperty)
                  .toList();
               this.updateInputsValid
                  .bind(
                     Bindings.createBooleanBinding(
                        () -> inputValidProperties.stream().allMatch(WritableValue::getValue), inputValidProperties.toArray(new BooleanProperty[0])
                     )
                  );
            }
         )
         .readAndSubscribe();
   }

   private void updateComponentUpdateDetails() {
      List<ComponentUpdateDetailsViewModel> viewModels = new ArrayList<>();
      IbdUpdateReleaseSetInfo versionInfos = this.filteredVersionInfosOfSelectedReleaseSetProperty.get();
      if (versionInfos != null) {
         Either<ErrorResult, ? extends Map<IbdUpdateComponentId, List<IbdVersionInfo>>> componentClassificationResult = versionInfos.getComponentClassification(
            this.samegradeAllowedProperty.get()
         );
         if (componentClassificationResult.isRight()) {
            Map<IbdUpdateComponentId, List<IbdVersionInfo>> componentClassification = (Map<IbdUpdateComponentId, List<IbdVersionInfo>>)componentClassificationResult.getRight();
            List<Entry<IbdUpdateComponentId, List<IbdVersionInfo>>> sortedList = componentClassification.entrySet()
               .stream()
               .sorted(Comparator.comparingInt(entry -> {
                  if (entry.getKey() instanceof IbdUpdateComponentIdBes3 c) {
                     return ReleaseSetServiceBes3.UPDATABLE_COMPONENTS.indexOf(Bes3BaseBikeInformationService.Companion.toComponent(c.getBase()));
                  } else {
                     return entry.getKey() instanceof IbdUpdateComponentIdBes2 c ? ReleaseSetServiceBes2.UPDATABLE_COMPONENTS.indexOf(c.getBase()) : -1;
                  }
               }))
               .toList();
            sortedList.forEach(
               entry -> {
                  List<IbdVersionInfo> componentVersionInfos = entry.getValue()
                     .stream()
                     .filter(ComponentUpdateCheckViewModel::isNotBes2Bootloader)
                     .collect(Collectors.toList());
                  if (!componentVersionInfos.isEmpty()) {
                     IbdUpdateComponentId component = entry.getKey();
                     TYPE_VARIANT componentTypeVariant = this.model.getTypeVariant(component);
                     ComponentUpdateDetailsViewModel viewModel = new ComponentUpdateDetailsViewModel(this.propertiesFactory, this.sharedProperties, this.mixin);
                     viewModel.init();
                     viewModel.setComponentUpdateDetails(new ComponentUpdateDetails(component, componentTypeVariant, componentVersionInfos));
                     viewModels.add(viewModel);
                  }
               }
            );
         } else {
            EitherUtils.log(LOGGER, componentClassificationResult.getLeft(), "Error classifying components");
         }
      }

      this.componentUpdateDetailsViewModels.setAll(viewModels);
   }

   private static boolean isNotBes2Bootloader(IbdVersionInfo versionInfo) {
      return Type.BOOTLOADER != versionInfo.getType() || !(versionInfo instanceof Bes2ComponentFirmware);
   }

   private void doUpdateStatusReport(ComponentUpdateStatusReport updateStatusReport) {
      // Rekonstruiert aus dem Bytecode (javap): der Null-Fall (Slot -1 der SwitchMap) landet im selben
      // Zweig wie UPDATE_CHECK_PENDING/UPDATES_AVAILABLE, der Default-Zweig (Slot 0) bleibt ohne Wirkung.
      ComponentUpdateStatusReport status = updateStatusReport != null ? updateStatusReport : ComponentUpdateStatusReport.UPDATE_CHECK_PENDING;
      switch (status) {
         case COLLECTING_BIKE_DATA: {
            this.noReleaseSetsCalloutProperty.setVisible(false);
            this.updateCheckFailedCalloutProperty.setVisible(false);
            this.progressSpinnerSingleIconProperty.setSpinning(true);
            this.icoStatusProperty.setVisible(false);
            this.txtStatusProperty.bind(this.textProperties().textOverviewStatusCollectingDataText());
            break;
         }
         case CHECKING_FOR_UPDATES: {
            this.noReleaseSetsCalloutProperty.setVisible(false);
            this.updateCheckFailedCalloutProperty.setVisible(false);
            this.progressSpinnerSingleIconProperty.setSpinning(true);
            this.icoStatusProperty.setVisible(false);
            this.txtStatusProperty.bind(this.textProperties().textOverviewStatusLoadingText());
            break;
         }
         case NO_RELEASE_SETS_AVAILABLE: {
            this.noReleaseSetsCalloutProperty.setVisible(true);
            this.updateCheckFailedCalloutProperty.setVisible(false);
            this.progressSpinnerSingleIconProperty.setSpinning(false);
            this.icoStatusProperty.setVisible(false);
            this.txtStatusProperty.unbind();
            this.txtStatusProperty.set(null);
            break;
         }
         case NOT_IN_DIAGNOSIS_MODE:
         case NOT_LOGGED_IN:
         case UPDATE_CHECK_FAILED: {
            this.noReleaseSetsCalloutProperty.setVisible(false);
            this.updateCheckFailedCalloutProperty.setVisible(true);
            this.progressSpinnerSingleIconProperty.setSpinning(false);
            this.icoStatusProperty.setVisible(false);
            this.txtStatusProperty.unbind();
            this.txtStatusProperty.set(null);
            break;
         }
         case NO_RELEASE_SET_SELECTED: {
            this.noReleaseSetsCalloutProperty.setVisible(false);
            this.updateCheckFailedCalloutProperty.setVisible(false);
            this.progressSpinnerSingleIconProperty.setSpinning(false);
            this.icoStatusProperty.setFill(BdColor.BLUE_50.get());
            this.icoStatusProperty.setIcon(BdIcon.TOUCH_PIT);
            this.icoStatusProperty.setVisible(true);
            this.txtStatusProperty.bind(this.textProperties().categoryDefaultText());
            break;
         }
         case NO_UPDATES_AVAILABLE: {
            this.noReleaseSetsCalloutProperty.setVisible(false);
            this.updateCheckFailedCalloutProperty.setVisible(false);
            this.progressSpinnerSingleIconProperty.setSpinning(false);
            this.icoStatusProperty.setFill(BdColor.OK.get());
            this.icoStatusProperty.setIcon(BdIcon.ALERT_SUCCESS_FILLED);
            this.icoStatusProperty.setVisible(true);
            this.txtStatusProperty.bind(this.textProperties().textOverviewStatusUpToDateText());
            break;
         }
         case UPDATE_CHECK_PENDING:
         case UPDATES_AVAILABLE: {
            this.noReleaseSetsCalloutProperty.setVisible(false);
            this.updateCheckFailedCalloutProperty.setVisible(false);
            this.progressSpinnerSingleIconProperty.setSpinning(false);
            this.icoStatusProperty.setFill(BdColor.BLACK.get());
            this.icoStatusProperty.setIcon(null);
            this.icoStatusProperty.setVisible(false);
            this.txtStatusProperty.unbind();
            this.txtStatusProperty.set(null);
            break;
         }
         default:
            break;
      }
   }

   public BdCalloutProperty getNoReleaseSetsCalloutProperty() {
      return this.noReleaseSetsCalloutProperty;
   }

   public BdCalloutProperty getUpdateCheckFailedCalloutProperty() {
      return this.updateCheckFailedCalloutProperty;
   }

   public void onContinueButtonClicked() {
      this.onContinueActions.forEach(Runnable::run);
      ListenerHandle.<ComponentUpdateDetailsViewModel>createReadableFor(this.componentUpdateDetailsViewModels, addedComponent -> {
         addedComponent.expandedProperty().setValue(false);
         addedComponent.minifiedProperty().setValue(true);
      }, componentUpdateDetailsViewModel -> {}).readAndSubscribe();
   }

   public void addOnContinueAction(Runnable action) {
      this.onContinueActions.add(action);
   }

   public BooleanExpression samegradeAllowedProperty() {
      return this.samegradeAllowedProperty;
   }

   public ObjectExpression<IbdUpdateReleaseSetInfo> selectedReleaseSetProperty() {
      return this.selectedReleaseSetProperty;
   }

   public ObjectExpression<IbdUpdateReleaseSetInfo> allVersionInfosOfSelectedReleaseSetProperty() {
      return this.allVersionInfosOfSelectedReleaseSetProperty;
   }

   public ObjectExpression<IbdUpdateReleaseSetInfo> filteredVersionInfosOfSelectedReleaseSetProperty() {
      return this.filteredVersionInfosOfSelectedReleaseSetProperty;
   }

   public ObservableList<ComponentUpdateDetailsViewModel> componentUpdateDetailsViewModels() {
      return this.componentUpdateDetailsViewModels;
   }

   public BooleanExpression bikeIsOutdated() {
      return this.outdatedBikeProperty;
   }

   public ProgressSpinnerSingleIconProperty getProgressSpinnerSingleIconProperty() {
      return this.progressSpinnerSingleIconProperty;
   }

   public BdIconViewProperty getIcoStatusProperty() {
      return this.icoStatusProperty;
   }

   public StringProperty getTxtStatusProperty() {
      return this.txtStatusProperty;
   }
}
