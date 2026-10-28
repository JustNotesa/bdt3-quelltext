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
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: invalid constant type: Lcom/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/ComponentUpdateStatusReport; with value 1
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ConstExprent.toJava(ConstExprent.java:364)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:169)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:860)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SequenceStatement.toJava(SequenceStatement.java:107)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.RootStatement.toJava(RootStatement.java:36)
      //   at org.jetbrains.java.decompiler.main.ClassWriter.writeMethod(ClassWriter.java:1351)
      //
      // Bytecode:
      // 000: aload 1
      // 001: astore 2
      // 002: aload 2
      // 003: ifnull 011
      // 006: getstatic com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updatecheckview/ComponentUpdateCheckViewModel$1.$SwitchMap$com$bosch$ebike$diagnostic$bdp$ui$view$firmwareupdate$componentupdate$ComponentUpdateStatusReport [I
      // 009: aload 2
      // 00a: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/ComponentUpdateStatusReport.ordinal ()I
      // 00d: iaload
      // 00e: goto 012
      // 011: bipush -1
      // 012: tableswitch 480 -1 10 412 480 62 113 164 214 214 214 264 338 412 412
      // 050: aload 0
      // 051: getfield com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updatecheckview/ComponentUpdateCheckViewModel.noReleaseSetsCalloutProperty Lcom/bosch/ebike/diagnostic/base/ui/control/callout/BdCalloutProperty;
      // 054: bipush 0
      // 055: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/callout/BdCalloutProperty.setVisible (Z)V
      // 058: aload 0
      // 059: getfield com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updatecheckview/ComponentUpdateCheckViewModel.updateCheckFailedCalloutProperty Lcom/bosch/ebike/diagnostic/base/ui/control/callout/BdCalloutProperty;
      // 05c: bipush 0
      // 05d: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/callout/BdCalloutProperty.setVisible (Z)V
      // 060: aload 0
      // 061: getfield com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updatecheckview/ComponentUpdateCheckViewModel.progressSpinnerSingleIconProperty Lcom/bosch/ebike/diagnostic/bdp/ui/common/control/progressspinner/ProgressSpinnerSingleIconProperty;
      // 064: bipush 1
      // 065: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/common/control/progressspinner/ProgressSpinnerSingleIconProperty.setSpinning (Z)V
      // 068: aload 0
      // 069: getfield com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updatecheckview/ComponentUpdateCheckViewModel.icoStatusProperty Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIconViewProperty;
      // 06c: bipush 0
      // 06d: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/icon/BdIconViewProperty.setVisible (Z)V
      // 070: aload 0
      // 071: getfield com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updatecheckview/ComponentUpdateCheckViewModel.txtStatusProperty Ljavafx/beans/property/StringProperty;
      // 074: aload 0
      // 075: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updatecheckview/ComponentUpdateCheckViewModel.textProperties ()Lcom/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updatecheckview/ComponentUpdateCheckViewTexts;
      // 078: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updatecheckview/ComponentUpdateCheckViewTexts.textOverviewStatusCollectingDataText ()Ljavafx/beans/binding/StringBinding; 1
      // 07d: invokevirtual javafx/beans/property/StringProperty.bind (Ljavafx/beans/value/ObservableValue;)V
      // 080: goto 1f2
      // 083: aload 0
      // 084: getfield com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updatecheckview/ComponentUpdateCheckViewModel.noReleaseSetsCalloutProperty Lcom/bosch/ebike/diagnostic/base/ui/control/callout/BdCalloutProperty;
      // 087: bipush 0
      // 088: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/callout/BdCalloutProperty.setVisible (Z)V
      // 08b: aload 0
      // 08c: getfield com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updatecheckview/ComponentUpdateCheckViewModel.updateCheckFailedCalloutProperty Lcom/bosch/ebike/diagnostic/base/ui/control/callout/BdCalloutProperty;
      // 08f: bipush 0
      // 090: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/callout/BdCalloutProperty.setVisible (Z)V
      // 093: aload 0
      // 094: getfield com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updatecheckview/ComponentUpdateCheckViewModel.progressSpinnerSingleIconProperty Lcom/bosch/ebike/diagnostic/bdp/ui/common/control/progressspinner/ProgressSpinnerSingleIconProperty;
      // 097: bipush 1
      // 098: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/common/control/progressspinner/ProgressSpinnerSingleIconProperty.setSpinning (Z)V
      // 09b: aload 0
      // 09c: getfield com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updatecheckview/ComponentUpdateCheckViewModel.icoStatusProperty Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIconViewProperty;
      // 09f: bipush 0
      // 0a0: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/icon/BdIconViewProperty.setVisible (Z)V
      // 0a3: aload 0
      // 0a4: getfield com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updatecheckview/ComponentUpdateCheckViewModel.txtStatusProperty Ljavafx/beans/property/StringProperty;
      // 0a7: aload 0
      // 0a8: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updatecheckview/ComponentUpdateCheckViewModel.textProperties ()Lcom/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updatecheckview/ComponentUpdateCheckViewTexts;
      // 0ab: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updatecheckview/ComponentUpdateCheckViewTexts.textOverviewStatusLoadingText ()Ljavafx/beans/binding/StringBinding; 1
      // 0b0: invokevirtual javafx/beans/property/StringProperty.bind (Ljavafx/beans/value/ObservableValue;)V
      // 0b3: goto 1f2
      // 0b6: aload 0
      // 0b7: getfield com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updatecheckview/ComponentUpdateCheckViewModel.noReleaseSetsCalloutProperty Lcom/bosch/ebike/diagnostic/base/ui/control/callout/BdCalloutProperty;
      // 0ba: bipush 1
      // 0bb: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/callout/BdCalloutProperty.setVisible (Z)V
      // 0be: aload 0
      // 0bf: getfield com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updatecheckview/ComponentUpdateCheckViewModel.updateCheckFailedCalloutProperty Lcom/bosch/ebike/diagnostic/base/ui/control/callout/BdCalloutProperty;
      // 0c2: bipush 0
      // 0c3: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/callout/BdCalloutProperty.setVisible (Z)V
      // 0c6: aload 0
      // 0c7: getfield com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updatecheckview/ComponentUpdateCheckViewModel.progressSpinnerSingleIconProperty Lcom/bosch/ebike/diagnostic/bdp/ui/common/control/progressspinner/ProgressSpinnerSingleIconProperty;
      // 0ca: bipush 0
      // 0cb: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/common/control/progressspinner/ProgressSpinnerSingleIconProperty.setSpinning (Z)V
      // 0ce: aload 0
      // 0cf: getfield com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updatecheckview/ComponentUpdateCheckViewModel.icoStatusProperty Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIconViewProperty;
      // 0d2: bipush 0
      // 0d3: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/icon/BdIconViewProperty.setVisible (Z)V
      // 0d6: aload 0
      // 0d7: getfield com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updatecheckview/ComponentUpdateCheckViewModel.txtStatusProperty Ljavafx/beans/property/StringProperty;
      // 0da: invokevirtual javafx/beans/property/StringProperty.unbind ()V
      // 0dd: aload 0
      // 0de: getfield com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updatecheckview/ComponentUpdateCheckViewModel.txtStatusProperty Ljavafx/beans/property/StringProperty;
      // 0e1: aconst_null
      // 0e2: invokevirtual javafx/beans/property/StringProperty.set (Ljava/lang/Object;)V
      // 0e5: goto 1f2
      // 0e8: aload 0
      // 0e9: getfield com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updatecheckview/ComponentUpdateCheckViewModel.noReleaseSetsCalloutProperty Lcom/bosch/ebike/diagnostic/base/ui/control/callout/BdCalloutProperty;
      // 0ec: bipush 0
      // 0ed: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/callout/BdCalloutProperty.setVisible (Z)V
      // 0f0: aload 0
      // 0f1: getfield com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updatecheckview/ComponentUpdateCheckViewModel.updateCheckFailedCalloutProperty Lcom/bosch/ebike/diagnostic/base/ui/control/callout/BdCalloutProperty;
      // 0f4: bipush 1
      // 0f5: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/callout/BdCalloutProperty.setVisible (Z)V
      // 0f8: aload 0
      // 0f9: getfield com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updatecheckview/ComponentUpdateCheckViewModel.progressSpinnerSingleIconProperty Lcom/bosch/ebike/diagnostic/bdp/ui/common/control/progressspinner/ProgressSpinnerSingleIconProperty;
      // 0fc: bipush 0
      // 0fd: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/common/control/progressspinner/ProgressSpinnerSingleIconProperty.setSpinning (Z)V
      // 100: aload 0
      // 101: getfield com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updatecheckview/ComponentUpdateCheckViewModel.icoStatusProperty Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIconViewProperty;
      // 104: bipush 0
      // 105: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/icon/BdIconViewProperty.setVisible (Z)V
      // 108: aload 0
      // 109: getfield com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updatecheckview/ComponentUpdateCheckViewModel.txtStatusProperty Ljavafx/beans/property/StringProperty;
      // 10c: invokevirtual javafx/beans/property/StringProperty.unbind ()V
      // 10f: aload 0
      // 110: getfield com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updatecheckview/ComponentUpdateCheckViewModel.txtStatusProperty Ljavafx/beans/property/StringProperty;
      // 113: aconst_null
      // 114: invokevirtual javafx/beans/property/StringProperty.set (Ljava/lang/Object;)V
      // 117: goto 1f2
      // 11a: aload 0
      // 11b: getfield com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updatecheckview/ComponentUpdateCheckViewModel.noReleaseSetsCalloutProperty Lcom/bosch/ebike/diagnostic/base/ui/control/callout/BdCalloutProperty;
      // 11e: bipush 0
      // 11f: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/callout/BdCalloutProperty.setVisible (Z)V
      // 122: aload 0
      // 123: getfield com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updatecheckview/ComponentUpdateCheckViewModel.updateCheckFailedCalloutProperty Lcom/bosch/ebike/diagnostic/base/ui/control/callout/BdCalloutProperty;
      // 126: bipush 0
      // 127: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/callout/BdCalloutProperty.setVisible (Z)V
      // 12a: aload 0
      // 12b: getfield com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updatecheckview/ComponentUpdateCheckViewModel.progressSpinnerSingleIconProperty Lcom/bosch/ebike/diagnostic/bdp/ui/common/control/progressspinner/ProgressSpinnerSingleIconProperty;
      // 12e: bipush 0
      // 12f: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/common/control/progressspinner/ProgressSpinnerSingleIconProperty.setSpinning (Z)V
      // 132: aload 0
      // 133: getfield com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updatecheckview/ComponentUpdateCheckViewModel.icoStatusProperty Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIconViewProperty;
      // 136: getstatic com/bosch/ebike/diagnostic/base/ui/style/BdColor.BLUE_50 Lcom/bosch/ebike/diagnostic/base/ui/style/BdColor;
      // 139: invokevirtual com/bosch/ebike/diagnostic/base/ui/style/BdColor.get ()Ljavafx/scene/paint/Paint;
      // 13c: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/icon/BdIconViewProperty.setFill (Ljavafx/scene/paint/Paint;)V
      // 13f: aload 0
      // 140: getfield com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updatecheckview/ComponentUpdateCheckViewModel.icoStatusProperty Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIconViewProperty;
      // 143: getstatic com/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon.TOUCH_PIT Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon;
      // 146: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/icon/BdIconViewProperty.setIcon (Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon;)V
      // 149: aload 0
      // 14a: getfield com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updatecheckview/ComponentUpdateCheckViewModel.icoStatusProperty Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIconViewProperty;
      // 14d: bipush 1
      // 14e: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/icon/BdIconViewProperty.setVisible (Z)V
      // 151: aload 0
      // 152: getfield com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updatecheckview/ComponentUpdateCheckViewModel.txtStatusProperty Ljavafx/beans/property/StringProperty;
      // 155: aload 0
      // 156: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updatecheckview/ComponentUpdateCheckViewModel.textProperties ()Lcom/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updatecheckview/ComponentUpdateCheckViewTexts;
      // 159: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updatecheckview/ComponentUpdateCheckViewTexts.categoryDefaultText ()Ljavafx/beans/binding/StringBinding; 1
      // 15e: invokevirtual javafx/beans/property/StringProperty.bind (Ljavafx/beans/value/ObservableValue;)V
      // 161: goto 1f2
      // 164: aload 0
      // 165: getfield com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updatecheckview/ComponentUpdateCheckViewModel.noReleaseSetsCalloutProperty Lcom/bosch/ebike/diagnostic/base/ui/control/callout/BdCalloutProperty;
      // 168: bipush 0
      // 169: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/callout/BdCalloutProperty.setVisible (Z)V
      // 16c: aload 0
      // 16d: getfield com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updatecheckview/ComponentUpdateCheckViewModel.updateCheckFailedCalloutProperty Lcom/bosch/ebike/diagnostic/base/ui/control/callout/BdCalloutProperty;
      // 170: bipush 0
      // 171: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/callout/BdCalloutProperty.setVisible (Z)V
      // 174: aload 0
      // 175: getfield com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updatecheckview/ComponentUpdateCheckViewModel.progressSpinnerSingleIconProperty Lcom/bosch/ebike/diagnostic/bdp/ui/common/control/progressspinner/ProgressSpinnerSingleIconProperty;
      // 178: bipush 0
      // 179: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/common/control/progressspinner/ProgressSpinnerSingleIconProperty.setSpinning (Z)V
      // 17c: aload 0
      // 17d: getfield com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updatecheckview/ComponentUpdateCheckViewModel.icoStatusProperty Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIconViewProperty;
      // 180: getstatic com/bosch/ebike/diagnostic/base/ui/style/BdColor.OK Lcom/bosch/ebike/diagnostic/base/ui/style/BdColor;
      // 183: invokevirtual com/bosch/ebike/diagnostic/base/ui/style/BdColor.get ()Ljavafx/scene/paint/Paint;
      // 186: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/icon/BdIconViewProperty.setFill (Ljavafx/scene/paint/Paint;)V
      // 189: aload 0
      // 18a: getfield com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updatecheckview/ComponentUpdateCheckViewModel.icoStatusProperty Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIconViewProperty;
      // 18d: getstatic com/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon.ALERT_SUCCESS_FILLED Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon;
      // 190: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/icon/BdIconViewProperty.setIcon (Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon;)V
      // 193: aload 0
      // 194: getfield com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updatecheckview/ComponentUpdateCheckViewModel.icoStatusProperty Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIconViewProperty;
      // 197: bipush 1
      // 198: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/icon/BdIconViewProperty.setVisible (Z)V
      // 19b: aload 0
      // 19c: getfield com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updatecheckview/ComponentUpdateCheckViewModel.txtStatusProperty Ljavafx/beans/property/StringProperty;
      // 19f: aload 0
      // 1a0: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updatecheckview/ComponentUpdateCheckViewModel.textProperties ()Lcom/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updatecheckview/ComponentUpdateCheckViewTexts;
      // 1a3: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updatecheckview/ComponentUpdateCheckViewTexts.textOverviewStatusUpToDateText ()Ljavafx/beans/binding/StringBinding; 1
      // 1a8: invokevirtual javafx/beans/property/StringProperty.bind (Ljavafx/beans/value/ObservableValue;)V
      // 1ab: goto 1f2
      // 1ae: aload 0
      // 1af: getfield com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updatecheckview/ComponentUpdateCheckViewModel.noReleaseSetsCalloutProperty Lcom/bosch/ebike/diagnostic/base/ui/control/callout/BdCalloutProperty;
      // 1b2: bipush 0
      // 1b3: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/callout/BdCalloutProperty.setVisible (Z)V
      // 1b6: aload 0
      // 1b7: getfield com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updatecheckview/ComponentUpdateCheckViewModel.updateCheckFailedCalloutProperty Lcom/bosch/ebike/diagnostic/base/ui/control/callout/BdCalloutProperty;
      // 1ba: bipush 0
      // 1bb: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/callout/BdCalloutProperty.setVisible (Z)V
      // 1be: aload 0
      // 1bf: getfield com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updatecheckview/ComponentUpdateCheckViewModel.progressSpinnerSingleIconProperty Lcom/bosch/ebike/diagnostic/bdp/ui/common/control/progressspinner/ProgressSpinnerSingleIconProperty;
      // 1c2: bipush 0
      // 1c3: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/common/control/progressspinner/ProgressSpinnerSingleIconProperty.setSpinning (Z)V
      // 1c6: aload 0
      // 1c7: getfield com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updatecheckview/ComponentUpdateCheckViewModel.icoStatusProperty Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIconViewProperty;
      // 1ca: getstatic com/bosch/ebike/diagnostic/base/ui/style/BdColor.BLACK Lcom/bosch/ebike/diagnostic/base/ui/style/BdColor;
      // 1cd: invokevirtual com/bosch/ebike/diagnostic/base/ui/style/BdColor.get ()Ljavafx/scene/paint/Paint;
      // 1d0: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/icon/BdIconViewProperty.setFill (Ljavafx/scene/paint/Paint;)V
      // 1d3: aload 0
      // 1d4: getfield com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updatecheckview/ComponentUpdateCheckViewModel.icoStatusProperty Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIconViewProperty;
      // 1d7: aconst_null
      // 1d8: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/icon/BdIconViewProperty.setIcon (Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon;)V
      // 1db: aload 0
      // 1dc: getfield com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updatecheckview/ComponentUpdateCheckViewModel.icoStatusProperty Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIconViewProperty;
      // 1df: bipush 0
      // 1e0: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/icon/BdIconViewProperty.setVisible (Z)V
      // 1e3: aload 0
      // 1e4: getfield com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updatecheckview/ComponentUpdateCheckViewModel.txtStatusProperty Ljavafx/beans/property/StringProperty;
      // 1e7: invokevirtual javafx/beans/property/StringProperty.unbind ()V
      // 1ea: aload 0
      // 1eb: getfield com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updatecheckview/ComponentUpdateCheckViewModel.txtStatusProperty Ljavafx/beans/property/StringProperty;
      // 1ee: aconst_null
      // 1ef: invokevirtual javafx/beans/property/StringProperty.set (Ljava/lang/Object;)V
      // 1f2: return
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
