package com.bosch.ebike.diagnostic.bdp.ui.view.containerimport.choose;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.BrandInfo;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.dropdown.BdDropDownProperty;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.view.containerimport.ContainerImportManager;
import com.bosch.ebike.diagnostic.bdp.ui.view.containerimport.exception.ContainerParsingException;
import com.bosch.ebike.diagnostic.bdp.ui.view.containerimport.integration.ContainerImportViewModelFacade;
import com.bosch.ebike.diagnostic.bdp.ui.view.containerimport.model.ImportContainer;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.ReleaseSetOemResponse;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.ReleaseSetOemResponseAttributes;
import com.google.common.base.Strings;
import com.google.inject.Inject;
import java.io.File;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.value.ChangeListener;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javax.inject.Named;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ContainerSourceChooseViewModel implements BdViewModel {
   private static final Logger LOGGER = LoggerFactory.getLogger(ContainerSourceChooseViewModel.class);
   private final ContainerImportManager containerImportManager;
   private final BdPropertiesFactory propertiesFactory;
   private ContainerSourceChooseViewTexts textProperties;
   private final BdDropDownProperty<BrandInfo> brandDropdownProperty = new BdDropDownProperty<>();
   private final BdDropDownProperty<ReleaseSetOemResponse> releaseSetsDropdownProperty = new BdDropDownProperty<>();
   private final BooleanProperty isFetchingBrands = new SimpleBooleanProperty(false);
   private final BooleanProperty isFetchingReleaseSets = new SimpleBooleanProperty(false);
   protected BooleanProperty remoteButtonSelectedProperty = new SimpleBooleanProperty(false);
   private final BooleanProperty localButtonSelectedProperty = new SimpleBooleanProperty(true);
   private final BooleanProperty remoteButtonEnabledProperty = new SimpleBooleanProperty();
   private final BooleanProperty loggedIn = new SimpleBooleanProperty(false);
   private final BooleanProperty mayDownloadProductionContainer = new SimpleBooleanProperty(false);
   private final BooleanProperty localImportSubPanelVisibilityProperty = new SimpleBooleanProperty();
   private final BooleanProperty remoteImportSubPanelVisibilityProperty = new SimpleBooleanProperty();
   private final BooleanProperty dragDropErrorStateProperty = new SimpleBooleanProperty(false);
   private final BooleanProperty dragDropClearProperty = new SimpleBooleanProperty(false);
   private final BooleanProperty brandsEnabledProperty = new SimpleBooleanProperty(false);
   private final BooleanProperty releaseSetEnabledProperty = new SimpleBooleanProperty(false);
   private final BooleanProperty downloadButtonEnabledProperty = new SimpleBooleanProperty(false);
   private ContainerImportViewModelFacade containerImportViewModel;
   final ContainerSourceChooseModel model;

   @Inject
   public ContainerSourceChooseViewModel(
      @Named("ContainerImportManager") ContainerImportManager containerImportManager, BdPropertiesFactory propertiesFactory, ContainerSourceChooseModel model
   ) {
      this.containerImportManager = containerImportManager;
      this.propertiesFactory = propertiesFactory;
      this.model = model;
   }

   @Override
   public void init() {
      this.textProperties = this.propertiesFactory.createTextProperties(ContainerSourceChooseViewTexts.class);
      this.model.init();
      this.model.startSubscriptions();
      this.setupDropdowns();
      this.initButtonGroupLogic();
      this.bindSubPanelVisibilityProperties();
      this.registerRoleChangeListeners();
      this.initRemoteSubPanelLogic();
      this.registerListenOnRemoteButtonProperty();
      this.bindToContainerImportManager();
      this.setupModelSubscriptions();
   }

   @Override
   public void load() {
      BdViewModel.super.load();
      this.model.startSubscriptions();
   }

   @Override
   public void unload() {
      this.model.stopSubscriptions();
      BdViewModel.super.unload();
   }

   private void setupDropdowns() {
      this.brandDropdownProperty.labelTextProperty().bind(this.getTextProperties().brandNameDropdownTitle());
      this.brandDropdownProperty.placeholderTextProperty().bind(this.getTextProperties().brandNameDropdownDefaultText());
      this.brandDropdownProperty.disableProperty().bind(this.brandsEnabledProperty().not());
      this.brandDropdownProperty.itemsProperty().set(FXCollections.observableArrayList());
      this.brandDropdownProperty.itemTranslatorProperty().set(brandInfo -> Bindings.createStringBinding(() -> brandInfo == null ? "" : brandInfo.getName()));
      this.releaseSetsDropdownProperty.labelTextProperty().bind(this.getTextProperties().releaseSetDropdownTitle());
      this.releaseSetsDropdownProperty.placeholderTextProperty().bind(this.getTextProperties().releaseSetDropdownDefaultText());
      this.releaseSetsDropdownProperty.disableProperty().bind(this.releaseSetEnabledProperty().not());
      this.releaseSetsDropdownProperty.infoTextProperty().bind(this.selectedReleaseSetDescription());
      this.releaseSetsDropdownProperty.itemsProperty().set(FXCollections.observableArrayList());
      this.releaseSetsDropdownProperty.itemTranslatorProperty().set(releaseSet -> {
         ReleaseSetOemResponseAttributes attributes = releaseSet == null ? null : releaseSet.getAttributes();
         return Bindings.createStringBinding(() -> attributes == null ? "" : attributes.getName());
      });
   }

   private void setupModelSubscriptions() {
      ListenerHandle.<FetchState<BrandInfo>>createReadableFor(
            this.model.getBrandsFetchState(),
            brandsState -> {
               java.util.Objects.requireNonNull(brandsState);
               if (brandsState instanceof FetchState.FetchError<BrandInfo> fetchError) {
                     this.isFetchingBrands.set(false);
                     EitherUtils.log(LOGGER, fetchError.error(), "Error getting brands");
                     this.brandDropdownProperty.errorTextProperty().bind(this.getTextProperties().errorLoadingBrandsFromCloudTooltip());
                     this.brandDropdownProperty.itemsProperty().get().clear();
               } else if (brandsState instanceof FetchState.FetchResult<BrandInfo> fetchResult) {
                     this.isFetchingBrands.set(false);
                     this.brandDropdownProperty.errorTextProperty().unbind();
                     this.brandDropdownProperty.errorTextProperty().set(null);
                     this.brandDropdownProperty
                        .itemsProperty()
                        .get()
                        .setAll(fetchResult.result().stream().sorted(Comparator.comparing(BrandInfo::getName, String.CASE_INSENSITIVE_ORDER)).toList());
                     this.autoSelectIfOneNonNullElement(this.brandDropdownProperty);
               } else if (brandsState instanceof FetchState.Fetching<BrandInfo> ignored) {
                     this.isFetchingBrands.set(true);
               } else {
                     throw new IncompatibleClassChangeError();
               }
            }
         )
         .readAndSubscribe();
      ListenerHandle.<FetchState<ReleaseSetOemResponse>>createReadableFor(this.model.getReleaseSetsFetchState(), releaseSetsState -> {
         java.util.Objects.requireNonNull(releaseSetsState);
         if (releaseSetsState instanceof FetchState.FetchError<ReleaseSetOemResponse> fetchError) {
               EitherUtils.log(LOGGER, fetchError.error(), "Error getting release sets for brand");
               this.releaseSetsDropdownProperty.errorTextProperty().bind(this.getTextProperties().errorLoadingReleaseSetsFromCloudTooltip());
               this.releaseSetsDropdownProperty.itemsProperty().get().clear();
               this.isFetchingReleaseSets.set(false);
         } else if (releaseSetsState instanceof FetchState.FetchResult<ReleaseSetOemResponse> fetchResult) {
               List<ReleaseSetOemResponse> releaseSets = fetchResult.result();
               this.releaseSetsDropdownProperty.itemsProperty().get().setAll(releaseSets.stream().sorted(Comparator.comparing(it -> {
                  ReleaseSetOemResponseAttributes attributes = it.getAttributes();
                  return attributes == null ? "" : Strings.nullToEmpty(attributes.getName());
               }, String.CASE_INSENSITIVE_ORDER)).toList());
               this.autoSelectIfOneNonNullElement(this.releaseSetsDropdownProperty);
               this.releaseSetsDropdownProperty.errorTextProperty().unbind();
               this.releaseSetsDropdownProperty.errorTextProperty().set(null);
               this.isFetchingReleaseSets.set(false);
         } else if (releaseSetsState instanceof FetchState.Fetching<ReleaseSetOemResponse> ignored) {
               this.isFetchingReleaseSets.set(true);
         } else {
               throw new IncompatibleClassChangeError();
         }
      }).readAndSubscribe();
   }

   public ContainerSourceChooseViewTexts getTextProperties() {
      return this.textProperties;
   }

   private void initButtonGroupLogic() {
      this.localButtonSelectedProperty.addListener((observable, oldValue, newValue) -> this.remoteButtonSelectedProperty.set(!newValue));
      this.remoteButtonSelectedProperty.addListener((observable, oldValue, newValue) -> this.localButtonSelectedProperty.set(!newValue));
      this.remoteButtonEnabledProperty.bind(this.loggedIn.and(this.mayDownloadProductionContainer));
   }

   private void bindSubPanelVisibilityProperties() {
      this.localImportSubPanelVisibilityProperty.bind(this.localButtonSelectedProperty);
      this.remoteImportSubPanelVisibilityProperty.bind(this.remoteButtonSelectedProperty);
   }

   private void registerRoleChangeListeners() {
      this.loggedIn.addListener(this.getRoleChangeListener("loggedInProperty"));
      this.mayDownloadProductionContainer.addListener(this.getRoleChangeListener("mayDownloadProductionContainer"));
   }

   @NotNull
   private ChangeListener<Boolean> getRoleChangeListener(String variableName) {
      return (observable, oldValue, newValue) -> {
         LOGGER.debug("Value changed: {}={}", variableName, newValue);
         if (!Boolean.TRUE.equals(newValue) && this.remoteButtonSelectedProperty.get()) {
            this.localButtonSelectedProperty.set(true);
         }
      };
   }

   private void registerListenOnRemoteButtonProperty() {
      this.remoteButtonSelectedProperty.addListener((observer, oldValue, newValue) -> {
         LOGGER.debug("remoteButtonSelectedProperty: '{}'", newValue);
         this.loadBrandsFromCloud();
      });
   }

   private void initRemoteSubPanelLogic() {
      this.brandsEnabledProperty.bind(this.isFetchingBrands.not());
      this.releaseSetEnabledProperty.bind(this.brandDropdownProperty.valueProperty().isNotNull().and(this.isFetchingReleaseSets.not()));
      this.downloadButtonEnabledProperty.bind(this.releaseSetsDropdownProperty.valueProperty().isNotNull());
      ListenerHandle.<BrandInfo>createReadableFor(this.brandDropdownProperty.valueProperty(), brandInfo -> {
         if (brandInfo != null) {
            this.loadReleaseSetsFromCloud(brandInfo.getId());
         } else {
            LOGGER.info("Brand dropdown value is null.");
         }
      }).subscribe();
   }

   private <B> void autoSelectIfOneNonNullElement(BdDropDownProperty<B> dropDown) {
      ObservableList<B> entries = dropDown.itemsProperty().get();
      if (entries.size() == 1 && entries.get(0) != null) {
         dropDown.valueProperty().set(entries.get(0));
      }
   }

   private void bindToContainerImportManager() {
      this.loggedIn.bind(this.containerImportManager.isLoggedInProperty());
      this.mayDownloadProductionContainer.bind(this.model.getMayDownloadProductionContainer());
   }

   public BooleanProperty localButtonSelectedProperty() {
      return this.localButtonSelectedProperty;
   }

   public BooleanProperty remoteButtonSelectedProperty() {
      return this.remoteButtonSelectedProperty;
   }

   public BooleanProperty remoteButtonEnabledProperty() {
      return this.remoteButtonEnabledProperty;
   }

   public BooleanProperty localImportSubPanelVisibilityProperty() {
      return this.localImportSubPanelVisibilityProperty;
   }

   public BooleanProperty remoteImportSubPanelVisibilityProperty() {
      return this.remoteImportSubPanelVisibilityProperty;
   }

   public StringBinding selectedReleaseSetDescription() {
      return Bindings.createStringBinding(() -> {
         ReleaseSetOemResponse selectedReleaseSet = this.releaseSetsDropdownProperty.valueProperty().get();
         return selectedReleaseSet != null && selectedReleaseSet.getAttributes() != null ? selectedReleaseSet.getAttributes().getLocalizedDescription() : "";
      }, this.releaseSetsDropdownProperty.valueProperty());
   }

   public BooleanProperty brandsEnabledProperty() {
      return this.brandsEnabledProperty;
   }

   public BooleanProperty releaseSetEnabledProperty() {
      return this.releaseSetEnabledProperty;
   }

   public BooleanProperty downloadButtonEnabledProperty() {
      return this.downloadButtonEnabledProperty;
   }

   public BdDropDownProperty<BrandInfo> brandsDropdownProperty() {
      return this.brandDropdownProperty;
   }

   public BdDropDownProperty<ReleaseSetOemResponse> releaseSetsDropdownProperty() {
      return this.releaseSetsDropdownProperty;
   }

   public void onFilesAddedViaDragDrop(List<File> containers) {
      try {
         this.dragDropErrorStateProperty.set(false);
         List<ImportContainer> importContainers = this.containerImportManager.parseLocalContainers(containers);
         if (!importContainers.isEmpty()) {
            this.containerImportViewModel.switchToImportActiveMode(importContainers);
         }
      } catch (ContainerParsingException ex) {
         LOGGER.warn("Container files '{}' could not be parsed successfully", containers, ex);
         this.dragDropErrorStateProperty.set(true);
      }
   }

   public void onDownloadButtonClicked() {
      BrandInfo brandInfo = this.brandDropdownProperty.valueProperty().get();
      String brandId = brandInfo.getId();
      ReleaseSetOemResponse releaseSet = this.releaseSetsDropdownProperty.valueProperty().get();
      UUID releaseSetId = releaseSet.getId();
      ImportContainer container = new ImportContainer(releaseSet.getAttributes().getName(), brandId, brandInfo.getName(), releaseSetId);
      this.proceedToActiveImportStep(List.of(container));
   }

   private void proceedToActiveImportStep(List<ImportContainer> importContainers) {
      this.containerImportViewModel.switchToImportActiveMode(importContainers);
      this.containerImportManager.downloadContainers(importContainers);
   }

   public BooleanProperty dragDropErrorStateProperty() {
      return this.dragDropErrorStateProperty;
   }

   public BooleanProperty dragDropClearProperty() {
      return this.dragDropClearProperty;
   }

   public void injectContainerImportViewModel(ContainerImportViewModelFacade containerImportViewModel) {
      this.containerImportViewModel = containerImportViewModel;
   }

   public void loadBrandsFromCloud() {
      LOGGER.debug("Getting brands from cloud");
      this.model.triggerGetBrands();
   }

   public void loadReleaseSetsFromCloud(String brandId) {
      this.model.triggerGetReleaseSets(brandId);
   }
}
