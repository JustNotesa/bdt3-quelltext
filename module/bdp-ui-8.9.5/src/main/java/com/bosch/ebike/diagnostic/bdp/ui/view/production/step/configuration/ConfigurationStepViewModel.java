package com.bosch.ebike.diagnostic.bdp.ui.view.production.step.configuration;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.Brand;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.Configuration;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationKt;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationSet;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationDb.Events.BrandAdded;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationDb.Methods.GetAllBrands;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ItemNumber;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.CompatibilityIssue;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ProductionConfiguration;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.details.helper.ProductionConfigurationHelper;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.dropdowntextfield.dropdown.ConfigurationItem;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.ProductionViewTexts;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.InputValidationResult;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.ProductionStepOwner;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.ProductionStepProperty;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.ProductionStepViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.settings.productionsettings.ProductionArticleNumberToConfigurationMapping;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.bus.ParticipantMixin;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.common.settings.data.ConfigureSource;
import com.google.common.base.Strings;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Consumer;
import java.util.stream.Stream;
import javafx.beans.binding.StringExpression;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import kotlin.Unit;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ConfigurationStepViewModel extends ProductionStepViewModel {
   private static final Logger LOGGER = LoggerFactory.getLogger(ConfigurationStepViewModel.class);
   @Inject
   private ProductionConfigurationHelper productionConfigurationHelper;
   @Inject
   private Settings settings;
   @Inject
   private ProductionArticleNumberToConfigurationMapping productionArticleNumberToConfigurationMapping;
   @Inject
   private Bus bus;
   @Inject
   private ParticipantMixin participantMixin;
   private final ProductionViewTexts translation;
   protected boolean configureWithoutContainer = false;
   private final BooleanProperty shouldConfigurationWarningsSeenAsIssues = new SimpleBooleanProperty(true);
   private final StringProperty configurationInputText = new SimpleStringProperty();
   private final ObjectProperty<Either<ProductionConfiguration, ConfigurationItem>> selectedConfiguration = new SimpleObjectProperty<>();
   private final Map<Long, ParticipantMixin> seenConfigurations = new HashMap<>();
   private final ObservableList<ConfigurationItem> availableConfigurationList = FXCollections.observableList(new ArrayList<>());
   private final BooleanProperty configurationBrowserVisible = new SimpleBooleanProperty(true);
   private final StringProperty configurationDetailsTitle = new SimpleStringProperty();

   @Inject
   public ConfigurationStepViewModel(@Assisted ProductionViewTexts translation, @Assisted ProductionStepOwner owner) {
      super(
         new ProductionStepProperty(
            owner, ProductionStepProperty.ProductionStep.CONFIGURATION, translation.configurationLabel(), translation.configurationHint()
         ),
         owner
      );
      this.translation = translation;
      this.shouldConfigurationWarningsSeenAsIssues.bind(this.popupInConfigurationBrowserProperty().not());
   }

   @Override
   public void init() {
      super.init();
      this.configurationBrowserVisible.bind(this.popupInConfigurationBrowserProperty().not());
      ListenerHandle.<Either<ProductionConfiguration, ConfigurationItem>>createReadableFor(
            this.selectedConfiguration,
            configOrConfigItem -> {
               this.owner.inputChanged();
               if (null != configOrConfigItem) {
                  this.configurationDetailsTitle
                     .set(Either.fromEither(configOrConfigItem.<String>mapLeft(p -> p.getDetails().getName()).mapRight(this::createConfigurationDetailsTitle)));
               } else {
                  this.configurationDetailsTitle.set("");
               }
            }
         )
         .subscribe();
   }

   @Override
   public void load() {
      super.load();
      this.participantMixin.subscribe(BrandAdded.INSTANCE, this::addBrand);
      this.bus.rpcAsync(
         GetAllBrands.INSTANCE,
         Unit.INSTANCE,
         (Consumer<Either<ErrorResult, Stream<Brand>>>) it -> it.handle(EitherUtils.log(LOGGER), brands -> brands.forEach(this::addBrand))
      );
      if (this.selectedConfiguration.get() != null) {
         this.owner.stepDone(ProductionStepProperty.ProductionStep.CONFIGURATION);
      }
   }

   @Override
   public void unload() {
      super.unload();
      this.availableConfigurationList.clear();
      this.seenConfigurations.clear();
      this.participantMixin.getAllOpenSubscriptions().forEach(this.participantMixin::unsubscribeAll);
   }

   @Override
   public void reset(boolean forceReset) {
      Boolean keepConfiguration = this.settings.get(Setting.KeepConfigurationSelectionAfterTransfer);
      this.owner.requestEnterStep(null);
      if (!keepConfiguration || Boolean.TRUE.equals(forceReset)) {
         this.owner.requestEnterStep(ProductionStepProperty.ProductionStep.CONFIGURATION);
         this.selectedConfiguration.set(null);
         this.configurationInputText.set("");
      } else if (this.selectedConfiguration.get() != null) {
         this.owner.stepDone(ProductionStepProperty.ProductionStep.CONFIGURATION);
      } else {
         this.owner.requestEnterStep(ProductionStepProperty.ProductionStep.CONFIGURATION);
      }
   }

   @Nullable
   public ProductionConfiguration getSelectedConfiguration() {
      Either<ProductionConfiguration, ConfigurationItem> configOrItem = this.selectedConfiguration.get();
      if (configOrItem != null) {
         Either<ErrorResult, ProductionConfiguration> configOrError = Either.fromEither(
            configOrItem
               .<Either<ErrorResult, ProductionConfiguration>>mapLeft(Either::right)
               .<Either<ErrorResult, ProductionConfiguration>>mapRight(
                  configItem -> this.productionConfigurationHelper.fromConfiguration(ConfigurationKt.GetConfiguration(configItem.getId()))
               )
         );
         return configOrError.isLeft() ? null : configOrError.getRight();
      } else {
         return null;
      }
   }

   @Override
   public List<String> getInputs() {
      Either<ProductionConfiguration, ConfigurationItem> configOrItem = this.selectedConfiguration.get();
      ProductionConfiguration config = this.getSelectedConfiguration();
      return configOrItem != null && config != null
         ? this.getConfigNameAndPartNumbersForDuplicateCheck(config, configOrItem.isRight() ? configOrItem.getRight() : null)
         : List.of();
   }

   @Override
   public InputValidationResult onAnyInputChanged(List<String> allInputs, ProductionStepProperty.ProductionStep focussedProductionStep) {
      this.configurationIssues.clear();
      this.configurationWarnings.clear();
      Either<ProductionConfiguration, ConfigurationItem> configOrItem = this.selectedConfiguration.get();
      ProductionConfiguration config = this.getSelectedConfiguration();
      this.getStepProperty().setInputExists(null != configOrItem);
      if (configOrItem != null && config != null) {
         this.detectConfigurationValidityIssues(config, this.configurationIssues, this.configurationWarnings);
         if (!this.configureWithoutContainer) {
            this.productionConfigurationHelper.evaluateContainerCompatibility(config, false);
         }

         this.detectContainerCompatibilityIssues(config);
         this.getStepProperty().setInputInvalid(!this.configurationIssues.isEmpty());
      }

      return new InputValidationResult(new ArrayList<>(this.configurationIssues), new ArrayList<>(this.configurationWarnings));
   }

   void detectConfigurationValidityIssues(ProductionConfiguration configuration, List<StringExpression> issues, List<StringExpression> warnings) {
      if (!Boolean.TRUE.equals(configuration.getDetails().isValid())) {
         issues.add(this.translation.errorInvalidConfiguration());
      }
   }

   void detectContainerCompatibilityIssues(ProductionConfiguration configuration) {
      if (configuration != null) {
         ProductionConfiguration.ContainerCompatibility containerCompatibility = configuration.getContainerCompatibility();
         HashSet<ProductionConfiguration.ContainerCompatibility> allowedCompatibilities = new HashSet<>(
            Set.of(
               ProductionConfiguration.ContainerCompatibility.COMPATIBLE,
               ProductionConfiguration.ContainerCompatibility.BIKE_NOT_CONNECTED,
               ProductionConfiguration.ContainerCompatibility.COMPATIBLE_WITH_INFOS
            )
         );
         boolean warningsAreIssues = this.shouldConfigurationWarningsSeenAsIssues.get();
         if (!warningsAreIssues) {
            allowedCompatibilities.add(ProductionConfiguration.ContainerCompatibility.COMPATIBLE_WITH_WARNINGS);
         }

         boolean incompatible = !allowedCompatibilities.contains(containerCompatibility);
         if (incompatible) {
            this.configurationIssues
               .addAll(
                  configuration.getContainerCompatibilityIssues()
                     .stream()
                     .filter(
                        c -> c.getSeverity() == CompatibilityIssue.Severity.ERROR
                           || warningsAreIssues && c.getSeverity() == CompatibilityIssue.Severity.WARNING
                     )
                     .map(CompatibilityIssue::contentProperty)
                     .toList()
               );
         }

         this.configurationWarnings
            .addAll(
               configuration.getContainerCompatibilityIssues()
                  .stream()
                  .filter(
                     c -> c.getSeverity() == CompatibilityIssue.Severity.INFO || !warningsAreIssues && c.getSeverity() == CompatibilityIssue.Severity.WARNING
                  )
                  .map(CompatibilityIssue::contentProperty)
                  .toList()
            );
      }
   }

   private List<String> getConfigNameAndPartNumbersForDuplicateCheck(ProductionConfiguration configuration, ConfigurationItem item) {
      ArrayList<String> nameAndNumbers = new ArrayList<>();
      nameAndNumbers.add(this.configurationInputText.get());
      if (this.settings.get(Setting.ExpandConfigurationSearchByArticleNumber)) {
         nameAndNumbers.addAll(configuration.getDetails().getItemNumbers().stream().map(ItemNumber::getValue).toList());
         if (item != null) {
            List<String> articleNumbers = this.getCsvArticleNumbers(item);
            if (!articleNumbers.isEmpty()) {
               nameAndNumbers.addAll(articleNumbers);
            }
         }
      }

      return nameAndNumbers;
   }

   private List<String> getCsvArticleNumbers(ConfigurationItem configurationItem) {
      return this.productionArticleNumberToConfigurationMapping.isCsvValid() && configurationItem != null
         ? this.productionArticleNumberToConfigurationMapping
            .getArticleNumbersFor(configurationItem.getBrand(), configurationItem.getContainerName(), configurationItem.getName())
         : new ArrayList<>();
   }

   private String createConfigurationDetailsTitle(ConfigurationItem configurationItem) {
      if (configurationItem != null) {
         if (this.settings.get(Setting.ExpandConfigurationSearchByArticleNumber)) {
            String articleNumber = this.getOemBikeModelId();
            if (!Strings.isNullOrEmpty(articleNumber)) {
               return MessageFormat.format("{0} / {1}", articleNumber, configurationItem.getName());
            }
         }

         return configurationItem.getName();
      } else {
         return " ";
      }
   }

   public void addBrand(Brand brand) {
      this.participantMixin.subscribe(brand.getEvents().getConfigurationSets().getAdded(), this::addConfigurationSet);
      this.participantMixin.subscribe(brand.getEvents().getConfigurationSets().getRemoved(), this::removeConfigurationSet);
      this.bus
         .rpcSync(brand.getMethods().getConfigurationSets().getAll(), Unit.INSTANCE)
         .handle(EitherUtils.log(LOGGER), sets -> sets.forEach(this::addConfigurationSet));
   }

   public void removeBrand(Brand brand) {
      this.participantMixin.unsubscribeAll(brand.getEvents().getConfigurationSets().getAdded());
      this.participantMixin.unsubscribeAll(brand.getEvents().getConfigurationSets().getRemoved());
   }

   public void addConfigurationSet(ConfigurationSet configurationSet) {
      this.participantMixin.subscribe(configurationSet.getEvents().getConfigurations().getAdded(), this::addConfiguration);
      this.participantMixin.subscribe(configurationSet.getEvents().getConfigurations().getRemoved(), this::removeConfiguration);
      this.bus
         .rpcSync(configurationSet.getMethods().getConfigurations().getAll())
         .handle(EitherUtils.log(LOGGER), configurations -> configurations.forEach(this::addConfiguration));
   }

   public void removeConfigurationSet(ConfigurationSet configurationSet) {
      this.participantMixin.unsubscribeAll(configurationSet.getEvents().getConfigurations().getAdded());
      this.participantMixin.unsubscribeAll(configurationSet.getEvents().getConfigurations().getRemoved());
   }

   public void addConfiguration(Configuration configuration) {
      this.seenConfigurations.computeIfAbsent(configuration.getId(), configId -> {
         ParticipantMixin configMixin = new ParticipantMixin(this.bus);
         configMixin.subscribeToDataPoint(configuration.getDataPoints().getName(), newName -> {
            boolean removed = this.availableConfigurationList.removeIf(it -> Objects.equals(it.getId(), configId) && !Objects.equals(it.getName(), newName));
            if (removed) {
               ConfigurationItem item = ConfigurationItem.make(this.bus, configuration);
               this.availableConfigurationList.add(item);
            }
         });
         configMixin.subscribeToDataPointAndRead(configuration.getDataPoints().getExcludedFromProduction(), excludedFromProduction -> {
            if (Boolean.TRUE.equals(excludedFromProduction)) {
               this.availableConfigurationList.removeIf(it -> Objects.equals(it.getId(), configId));
            } else if (this.availableConfigurationList.stream().noneMatch(it -> Objects.equals(it.getId(), configId))) {
               ConfigurationItem item = ConfigurationItem.make(this.bus, configuration);
               this.availableConfigurationList.add(item);
            }
         });
         return configMixin;
      });
   }

   public void removeConfiguration(Configuration configuration) {
      this.removeConfigurationById(configuration.getId());
   }

   public void removeConfigurationById(Long configurationId) {
      ParticipantMixin mixin = this.seenConfigurations.remove(configurationId);
      if (mixin != null) {
         mixin.getAllOpenSubscriptions().forEach(mixin::unsubscribeAll);
         this.bus.removeParticipant(mixin);
      }

      this.availableConfigurationList.removeIf(configurationItem -> Objects.equals(configurationId, configurationItem.getId()));
   }

   public StringProperty configurationInputTextProperty() {
      return this.configurationInputText;
   }

   public ObjectProperty<Either<ProductionConfiguration, ConfigurationItem>> selectedConfigurationProperty() {
      return this.selectedConfiguration;
   }

   public ObservableList<ConfigurationItem> availableConfigurationList() {
      return this.availableConfigurationList;
   }

   public BooleanProperty configurationBrowserVisibleProperty() {
      return this.configurationBrowserVisible;
   }

   public String getConfigurationDetailsTitle() {
      return this.configurationDetailsTitle.get();
   }

   public StringProperty configurationDetailsTitleProperty() {
      return this.configurationDetailsTitle;
   }

   public boolean isConfigureWithoutContainer() {
      return this.configureWithoutContainer;
   }

   public void setConfigureWithoutContainer(boolean configureWithoutContainer) {
      this.configureWithoutContainer = configureWithoutContainer;
   }

   public String getOemBikeModelId() {
      if (!this.settings.get(Setting.ExpandConfigurationSearchByArticleNumber)) {
         return "";
      }

      return Strings.nullToEmpty(switch ((ConfigureSource)this.settings.get(Setting.ConfigureSource)) {
         case DATABASE -> this.getOemBikeModelIdForDatabase();
         case CSV -> this.getOemBikeModelIdForCsv();
      });
   }

   private String getOemBikeModelIdForDatabase() {
      ProductionConfiguration config = this.getSelectedConfiguration();
      if (config != null && config.getDetails() != null && !config.getDetails().itemNumberProperty().isEmpty()) {
         List<String> partNumbers = config.getDetails().itemNumberProperty().stream().map(ItemNumber::getValue).toList();
         String articleNumber = this.configurationInputText.getValueSafe();
         if (partNumbers.contains(articleNumber)) {
            return articleNumber;
         } else {
            return partNumbers.size() == 1 ? partNumbers.get(0) : "";
         }
      } else {
         return "";
      }
   }

   private String getOemBikeModelIdForCsv() {
      if (this.selectedConfiguration.get().isRight() && this.productionArticleNumberToConfigurationMapping.isCsvValid()) {
         List<String> partNumbers = this.getCsvArticleNumbers(this.selectedConfiguration.get().getRight());
         String articleNumber = this.configurationInputText.getValueSafe();
         if (partNumbers.contains(articleNumber)) {
            return articleNumber;
         }

         if (partNumbers.size() == 1) {
            return partNumbers.get(0);
         }
      }

      return "";
   }

   public List<String> getOemBikeModelIdsForProduction() {
      if (!this.settings.get(Setting.ExpandConfigurationSearchByArticleNumber)) {
         return List.of();
      }

      return switch ((ConfigureSource)this.settings.get(Setting.ConfigureSource)) {
         case DATABASE -> this.getOemBikeModelIdsForDatabase();
         case CSV -> this.getOemBikeModelIdsForCsv();
      };
   }

   private List<String> getOemBikeModelIdsForDatabase() {
      ProductionConfiguration config = this.getSelectedConfiguration();
      return config != null && config.getDetails() != null && !config.getDetails().itemNumberProperty().isEmpty()
         ? config.getDetails().itemNumberProperty().stream().map(ItemNumber::getValue).toList()
         : List.of();
   }

   private List<String> getOemBikeModelIdsForCsv() {
      return this.selectedConfiguration.get().isRight() && this.productionArticleNumberToConfigurationMapping.isCsvValid()
         ? this.getCsvArticleNumbers(this.selectedConfiguration.get().getRight())
         : List.of();
   }

   boolean isProductionViewInSmallResolution() {
      return this.settings.get(Setting.ProductionViewSmallResolution);
   }

   public interface Factory {
      ConfigurationStepViewModel get(ProductionViewTexts translation, ProductionStepOwner owner);
   }
}
