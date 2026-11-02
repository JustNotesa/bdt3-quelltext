package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.oem;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.AssistModeData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.AssistMode;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.AssistModeReference;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.Compatibility;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.ProductionContainerData;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationDetails;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.base.BaseController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.shared.AssistModeDetails;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.shared.BrcSupportModeController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.details.AssistModeDetailsI18n;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.ebikesupportmode.AssistModeCheckboxProperty;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.ebikesupportmode.DriveUnitSupportModeTileViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.remotesupportmode.RemoteSupportModeTileViewModel;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import javafx.beans.InvalidationListener;
import javafx.beans.WeakInvalidationListener;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.WeakChangeListener;
import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DriveUnitSupportModesController extends ConfigurationDetailsController {
   private static final Logger LOGGER = LoggerFactory.getLogger(DriveUnitSupportModesController.class);
   @Inject
   protected BdPropertiesFactory propertiesFactory;
   @Inject
   protected LanguageWrapper languageWrapper;
   private final DriveUnitSupportModeTileViewModel eBikeViewModel;
   protected final BrcSupportModeController<ConfigurationDetails, ConfigurationDetailsWrapper> brcSupportModeController;
   private final ObservableList<AssistModeDetails> allAssistModes = FXCollections.observableArrayList();
   private final ObservableList<AssistModeDetails> availableOnBikeAssistModes = FXCollections.observableArrayList();
   private final ObservableList<Pair<AssistModeDetails, Boolean>> compatibleAssistModes = FXCollections.observableArrayList();
   private final Map<AssistModeDetails, AssistModeCheckboxProperty> dbItemBikePropertyMap = new HashMap<>();

   @Inject
   protected DriveUnitSupportModesController(
      @Assisted DriveUnitSupportModeTileViewModel eBikeModel,
      @Assisted RemoteSupportModeTileViewModel remoteModel,
      BrcSupportModeController.Factory<ConfigurationDetails, ConfigurationDetailsWrapper> brcSupportModeControllerFactory
   ) {
      this.eBikeViewModel = eBikeModel;
      this.brcSupportModeController = brcSupportModeControllerFactory.get(remoteModel, this.compatibleAssistModes);
   }

   @Override
   protected List<BaseController<ConfigurationDetails, ConfigurationDetailsWrapper>> getChildren() {
      return List.of(this.brcSupportModeController);
   }

   @Override
   public void initBindings() {
      super.initBindings();
      this.registerCompatibleAssistModesListener(this.eBikeViewModel.assistModes());
      this.eBikeViewModel.getLockSupportModes().selectedProperty().bindBidirectional(this.getWrapper().assistModesNotConfigurableIbdProperty());
      this.addListenerForCompatibleAssistModes();
      this.recomputeCompatibleAssistModes();
      this.eBikeViewModel.limitedViewActiveProperty().bind(this.limitedViewActiveProperty());
   }

   private void addListenerForCompatibleAssistModes() {
      InvalidationListener normalListener = this.createNonBlockingListener(this::recomputeCompatibleAssistModes);
      ChangeListener<Object> clearingListener = (obs, ov, nv) -> {
         if (ov != null && nv != null) {
            this.allAssistModes.clear();
         }

         this.recomputeCompatibleAssistModes();
      };
      this.allAssistModes.addListener(normalListener);
      this.languageWrapper.selectedLanguageProperty().addListener(new WeakInvalidationListener(normalListener));
      this.productionContainerProperty().addListener(clearingListener);
      this.getWrapper().productApplicationIdProperty().addListener(clearingListener);
      this.getWrapper().bikeCategoryProperty().addListener(clearingListener);
      this.getWrapper().gearshiftTypeIdProperty().addListener(clearingListener);
      this.getWrapper().regioSpeedIdProperty().addListener(clearingListener);
      ChangeListener<Object> recalculateAllAssistModes = this.createNonBlockingListener((ov, nv) -> {
         ConfigurationDetails newValue = this.getWrapper().getModelWrapper().modelProperty().get();
         if (newValue != null && newValue.getAssistModes() != null) {
            this.allAssistModes.setAll(newValue.getAssistModes().stream().map(AssistModeDetails::new).collect(Collectors.toSet()));
         } else {
            this.allAssistModes.clear();
         }
      });
      this.getWrapper().getModelWrapper().modelProperty().addListener(recalculateAllAssistModes);
      recalculateAllAssistModes.changed(this.getWrapper().getModelWrapper().modelProperty(), null, this.getWrapper().getModelWrapper().get());
   }

   private void recomputeCompatibleAssistModes() {
      HashSet<Pair<AssistMode, AssistModeReference>> compatibleModesFromContainer = new HashSet<>(this.calculateCompatibleAssistModes());
      this.compatibleAssistModes.clear();
      if (this.getProductionContainer() == null) {
         this.compatibleAssistModes
            .setAll(this.allAssistModes.stream().sorted(AssistModeData.getComparer()).map(it -> new Pair<>(it, false)).collect(Collectors.toSet()));
      } else {
         this.compatibleAssistModes
            .setAll(compatibleModesFromContainer.stream().map(this::getOrCreateAssistMode).sorted(AssistModeDetails.getPairComparator()).toList());
      }
   }

   private Pair<AssistModeDetails, Boolean> getOrCreateAssistMode(Pair<AssistMode, AssistModeReference> assistModeAndReference) {
      return this.getOrCreateAssistMode(assistModeAndReference.getFirst(), assistModeAndReference.getSecond());
   }

   private Pair<AssistModeDetails, Boolean> getOrCreateAssistMode(AssistMode assistMode, AssistModeReference reference) {
      Optional<AssistModeDetails> existingAssistModeDetails = this.allAssistModes
         .stream()
         .filter(it -> Objects.equals(it.getIdInProductionContainer(), assistMode.getId()))
         .findAny()
         .map(it -> {
            it.nameProperty().bind(AssistModeDetailsI18n.getTranslation(this.languageWrapper.selectedLanguageProperty(), assistMode));
            it.modeStrengthProperty().set((int)assistMode.getModeStrength());
            it.setShortName(assistMode.getShortName());
            return (AssistModeDetails)it;
         });
      return new Pair<>(existingAssistModeDetails.orElseGet(() -> {
         LOGGER.debug("Configuration has not seen this assist mode yet, create it");
         AssistModeDetails newAssistModeDetails = new AssistModeDetails(this.languageWrapper.selectedLanguageProperty(), assistMode);
         this.allAssistModes.add(newAssistModeDetails);
         return newAssistModeDetails;
      }), Boolean.TRUE.equals(reference.getIsDefault()));
   }

   private Set<Pair<AssistMode, AssistModeReference>> calculateCompatibleAssistModes() {
      ProductionContainerData p = this.getProductionContainer();
      return p == null
         ? Set.of()
         : p.getMatchingCompatibility(this.getWrapper())
            .map(Compatibility::getAssistModes)
            .map(it -> it.stream().flatMap(ref -> getUpToOneAssistModeFromContainer(p, ref).map(a -> new Pair<>(a, ref))).collect(Collectors.toSet()))
            .orElseGet(Set::of);
   }

   @NotNull
   private static Stream<AssistMode> getUpToOneAssistModeFromContainer(ProductionContainerData container, AssistModeReference ref) {
      return container.getApplications().getAssistModes().stream().filter(a -> a.getId().equals(ref.getId())).limit(1L);
   }

   private void registerCompatibleAssistModesListener(ObservableList<AssistModeCheckboxProperty> checkboxProperties) {
      this.compatibleAssistModes.addListener((ListChangeListener<Pair<AssistModeDetails, Boolean>>)change -> {
         while (change.next()) {
            change.getRemoved().stream().forEach(this::onRemoved);
            change.getAddedSubList().stream().forEach(this::onAdded);
         }

         checkboxProperties.setAll(this.dbItemBikePropertyMap.values());
      });
   }

   private void onAdded(Pair<AssistModeDetails, Boolean> assistModeAndDefault) {
      AssistModeDetails assistMode = assistModeAndDefault.getFirst();
      Boolean isDefaultAssistMode = assistModeAndDefault.getSecond();
      Pair<AssistModeCheckboxProperty, AssistModeCheckboxProperty> checkBoxProperties = this.getOrCreateCheckBoxProperties(assistMode, isDefaultAssistMode);
      AssistModeCheckboxProperty onBrcProperty = checkBoxProperties.getSecond();
      this.brcSupportModeController.onAdded(onBrcProperty);
   }

   private void onRemoved(Pair<AssistModeDetails, Boolean> dbItem) {
      this.dbItemBikePropertyMap.remove(dbItem.getFirst());
      this.availableOnBikeAssistModes.removeAll(dbItem.getFirst());
      this.brcSupportModeController.onRemoved(dbItem);
   }

   private void addMakeDirtyListener(AssistModeCheckboxProperty property) {
      property.selectedProperty().addListener((observable, oldValue, newValue) -> this.getWrapper().makeDirty());
   }

   private Pair<AssistModeCheckboxProperty, AssistModeCheckboxProperty> getOrCreateCheckBoxProperties(AssistModeDetails assistMode, boolean isDefaultAssistMode) {
      AssistModeCheckboxProperty onBikeProperty = this.getOnBikeProperty(assistMode, isDefaultAssistMode);
      AssistModeCheckboxProperty onBrcProperty = this.brcSupportModeController.getOnBrcProperty(assistMode);
      this.addMakeDirtyListener(onBikeProperty);
      this.addMakeDirtyListener(onBrcProperty);
      if (Boolean.TRUE.equals(assistMode.isAvailableOnBike())) {
         this.availableOnBikeAssistModes.add(assistMode);
      }

      ChangeListener<Boolean> availableOnBikeListener = (observable, oldValue, newValue) -> {
         if (Boolean.FALSE.equals(newValue)) {
            onBrcProperty.selectedProperty().set(false);
            this.availableOnBikeAssistModes.remove(assistMode);
         } else {
            this.availableOnBikeAssistModes.add(assistMode);
         }
      };
      ChangeListener<Boolean> oldListener = assistMode.getAvailableOnBikeListenerGcRef();
      if (oldListener != null) {
         assistMode.availableOnBikeProperty().removeListener(oldListener);
      }

      assistMode.setAvailableOnBikeListenerGcRef(availableOnBikeListener);
      assistMode.availableOnBikeProperty().addListener(new WeakChangeListener<>(availableOnBikeListener));
      return new Pair<>(onBikeProperty, onBrcProperty);
   }

   @NotNull
   public AssistModeCheckboxProperty getOnBikeProperty(AssistModeDetails assistMode, boolean isDefaultAssistMode) {
      return this.dbItemBikePropertyMap
         .computeIfAbsent(
            assistMode,
            am -> {
               AssistModeCheckboxProperty property = new AssistModeCheckboxProperty();
               property.getLabelImpl()
                  .labelTextProperty()
                  .bind(
                     computeDisplayText(
                        this.spRoleProperty(), this.spApplicationRenderWithIdProperty(), am.getIdInProductionContainer(), am.getShortName(), am.getName()
                     )
                  );
               property.selectedProperty().bindBidirectional(am.availableOnBikeProperty());
               property.isDefaultProperty().set(isDefaultAssistMode);
               StringBinding tooltip = computeTooltipText(
                  this.spRoleProperty(), this.spApplicationRenderWithIdProperty(), am.getIdInProductionContainer(), am.getShortName(), am.getName()
               );
               if (isDefaultAssistMode) {
                  property.selectedProperty().set(true);
                  property.deactivationTextProperty().bind(tooltip);
               }

               if (this.isLimitedViewActive()) {
                  property.deactivationTextProperty().bind(tooltip);
               }

               property.infoTextProperty().bind(tooltip);
               return property;
            }
         );
   }

   public ObservableList<AssistModeDetails> getAllAssistModes() {
      return this.allAssistModes;
   }

   public ObservableList<AssistModeDetails> getAvailableOnBikeAssistModes() {
      return this.availableOnBikeAssistModes;
   }

   public Stream<AssistModeDetails> getCompatibleAssistModes() {
      return this.compatibleAssistModes.stream().map(Pair::getFirst);
   }

   public DriveUnitSupportModeTileViewModel getModel() {
      return this.eBikeViewModel;
   }

   public BrcSupportModeController<ConfigurationDetails, ConfigurationDetailsWrapper> getBrcSupportModeController() {
      return this.brcSupportModeController;
   }

   public static StringBinding computeDisplayText(
      BooleanProperty isServicePartner, BooleanProperty servicePartnerWantsToSeeId, String id, String shortName, String longName
   ) {
      return Bindings.createStringBinding(() -> {
         if (isServicePartner.get()) {
            return servicePartnerWantsToSeeId.get() ? id : longName;
         } else {
            return longName;
         }
      }, isServicePartner, servicePartnerWantsToSeeId);
   }

   public static StringBinding computeTooltipText(
      BooleanProperty isServicePartner, BooleanProperty servicePartnerWantsToSeeId, String id, String shortName, String longName
   ) {
      return Bindings.createStringBinding(() -> {
         if (isServicePartner.get()) {
            return servicePartnerWantsToSeeId.get() ? shortName : id;
         } else {
            return shortName;
         }
      }, isServicePartner, servicePartnerWantsToSeeId);
   }

   public interface Factory {
      DriveUnitSupportModesController get(DriveUnitSupportModeTileViewModel eBikeModel, RemoteSupportModeTileViewModel remoteModel);
   }
}
