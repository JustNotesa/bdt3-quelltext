package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.oem;

import com.bosch.ebike.bes3.messagebus.BikeCategoryEnumType.BikeCategoryEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ProductionContainer.Methods.GetProductionContainerData;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.Brand;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationSet;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationDb.Methods.GetAllBrands;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.FieldAndValue;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Methods.GetWhereEquals;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Methods.GetWithCustomQueryNoChecksum;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationSetData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ItemNumber;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.Compatibility;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.Gear;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.Product;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.ProductionContainerData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.SpeedRegion;
import com.bosch.ebike.diagnostic.base.ui.control.dropdown.BdDropDownProperty;
import com.bosch.ebike.diagnostic.base.ui.control.labeltext.BdLabelTextProperty;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.util.BindingUtils;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.spinner.BdSpinnerValueFactory;
import com.bosch.ebike.diagnostic.bdp.ui.data.ConfigurationDetailsI18n;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationDetails;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.base.BaseController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.general.oem.GeneralOemTileViewModel;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.bus.ParticipantMixin;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.google.common.base.Strings;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Root;
import jakarta.persistence.criteria.SetJoin;
import jakarta.persistence.metamodel.EntityType;
import jakarta.persistence.metamodel.SetAttribute;
import jakarta.persistence.metamodel.SingularAttribute;
import java.nio.charset.StandardCharsets;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import javafx.beans.InvalidationListener;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.binding.BooleanExpression;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import kotlin.jvm.functions.Function3;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class GeneralOemController extends ConfigurationDetailsController {
   private static final Logger LOGGER = LoggerFactory.getLogger(GeneralOemController.class);
   @Inject
   protected ConfigurationDetailsI18n configurationDetailsI18n;
   @Inject
   protected Bus bus;
   @Inject
   protected ParticipantMixin mixin;
   @Inject
   private Settings settings;
   protected final GeneralOemTileViewModel model;
   private final ObservableList<Brand> brands = FXCollections.observableArrayList();
   private final ObservableList<ConfigurationSet> configurationSets = FXCollections.observableArrayList();
   protected final ObservableList<ItemNumber> itemNumbers = FXCollections.observableArrayList();
   protected final Set<ItemNumber> addedItemNumbers = new HashSet<>();
   protected final Set<ItemNumber> removedItemNumbers = new HashSet<>();
   private final ObservableList<Compatibility> compatibilitiesFilteredForCategories = FXCollections.observableArrayList();
   private final ObservableList<Compatibility> compatibilitiesFilteredForGears = FXCollections.observableArrayList();
   private final ObservableList<Compatibility> compatibilitiesFilteredForSpeedRegions = FXCollections.observableArrayList();
   protected final ObservableList<BikeCategoryEnum> availableCategories = FXCollections.observableArrayList();
   protected final ObservableList<Product> availableProducts = FXCollections.observableArrayList();
   protected final ObservableList<Gear> availableGears = FXCollections.observableArrayList();
   protected final ObservableList<SpeedRegion> availableSpeedRegions = FXCollections.observableArrayList();
   private final BooleanProperty hasWarning = new SimpleBooleanProperty();
   private final BooleanProperty hasError = new SimpleBooleanProperty();
   private final BooleanProperty errorLoadingProductionContainer = new SimpleBooleanProperty(false);
   private boolean updatingItemNumbers = false;

   @Inject
   protected GeneralOemController(@Assisted GeneralOemTileViewModel model) {
      this.model = model;
   }

   @Override
   public void initBindings() {
      super.initBindings();
      this.bindGeneralOemTile();
      this.bindLimitedViewDisables();
      this.bindRemoteConfigurationDependencies();
      this.bindProductCode();
   }

   @Override
   protected List<BaseController<ConfigurationDetails, ConfigurationDetailsWrapper>> getChildren() {
      return List.of();
   }

   private void bindGeneralOemTile() {
      this.model.productLineDropDownProperty().automaticallyAddUnknownValuesProperty().set(true);
      this.model.modelDropDownProperty().automaticallyAddUnknownValuesProperty().set(true);
      this.model.gearsDropDownProperty().automaticallyAddUnknownValuesProperty().set(true);
      this.model.speedDropDownProperty().automaticallyAddUnknownValuesProperty().set(true);
      this.bindProductionContainerDropDowns();
      this.bindName();
      this.bindProductionLocation();
      this.bindIsValid();
      this.bindItemNumbers();
      this.bindProductLine();
      this.bindBikeCategory();
      this.bindGearing();
      this.bindSpeed();
      this.bindRearWheelCircumference();
      this.initFilteringDependencies();
      this.bindSpToggle();
   }

   private void bindSpToggle() {
      this.model.spApplicationRenderWithIdSwitchProperty().labelTextProperty().bind(this.model.textProperties().spRenderIds());
      this.spApplicationRenderWithIdProperty().bindBidirectional(this.model.spApplicationRenderWithIdSwitchProperty().selectedProperty());
   }

   private void bindLimitedViewDisables() {
      this.getModel().getBrandDropDownProperty().disableProperty().bind(this.limitedViewActive);
      this.getModel().getConfigurationSetDropDownProperty().disableProperty().bind(this.limitedViewActive);
      this.getModel().configNameLabelTextProperty().disableProperty().bind(this.limitedViewActive);
      this.getModel().getItemNumberInputProperty().disableProperty().bind(this.limitedViewActive);
      this.getModel().itemNumberListDisabledProperty().bind(this.limitedViewActive);
      this.getModel().rearWheelCircumferenceProperty().disableProperty().bind(this.limitedViewActive.and(this.getWrapper().absBuiltInProperty()));
   }

   private void bindRemoteConfigurationDependencies() {
      this.getModel().configNameLabelTextProperty().visibleProperty().bind(this.remoteConfigChangeVariant.not());
   }

   private void bindProductCode() {
      Runnable productCodeSetter = () -> {
         String newProductCode = ConfigurationData.getProduct(this.getProductionContainer(), this.getWrapper().getProductApplicationId())
            .map(Product::getProductCode)
            .orElse(null);
         this.setContainerProductCode(newProductCode);
      };
      ListenerHandle.createReadableFor(this.productionContainerProperty(), productCodeSetter).subscribe();
      ListenerHandle.createReadableFor(this.getWrapper().productApplicationIdProperty(), productCodeSetter).readAndSubscribe();
   }

   private void bindIsValid() {
      BooleanExpression brandNotEmpty = this.addInvalidInputListener(
         this.getModel().getBrandDropDownProperty(),
         this.getModel().getBrandDropDownProperty().valueProperty().isNotNull(),
         this.getModel().textProperties().mustNotBeEmpty()
      );
      BooleanExpression productionContainerValidation = this.addInvalidInputListener(
         this.getModel().getConfigurationSetDropDownProperty(),
         Map.of(
            this.productionContainerProperty().isNotNull().or(this.errorLoadingProductionContainerProperty()),
            this.getModel().textProperties().mustNotBeEmpty(),
            this.errorLoadingProductionContainerProperty().not(),
            this.getModel().textProperties().dbConnectionError()
         )
      );
      BooleanExpression productionSiteValidation = this.addInvalidInputListener(
         this.getModel().productionLocationLabelTextProperty(),
         Map.of(
            this.productionLocationLengthIsValid(),
            this.getModel().textProperties().productionSiteRangeInvalid(),
            this.inputStartAndEndIsValid(this.getModel().productionLocationLabelTextProperty()),
            this.getModel().textProperties().productionSiteInputInvalidTooltip(),
            this.isOnlyOneByteChars(this.getModel().productionLocationLabelTextProperty()),
            this.getModel().textProperties().productionSiteInputInvalidTooltip()
         )
      );
      BooleanExpression nameValidation = this.addInvalidInputListener(
         this.getModel().configNameLabelTextProperty(),
         Map.of(
            this.nameIsUnique(),
            this.getModel().textProperties().duplicateName(),
            this.configNameLengthIsValid(),
            this.getModel().textProperties().configNameRangeInvalid(),
            this.configNameContainsOnlyValidChars(),
            this.getModel().textProperties().configNameCharsInvalid(),
            this.inputStartAndEndIsValid(this.getModel().configNameLabelTextProperty()),
            this.getModel().textProperties().configNameInputInvalidTooltip()
         )
      );
      BooleanExpression productLineValidation = this.addInvalidInputListener(
         this.getModel().productLineDropDownProperty(), this.productLineIsValid(), this.getModel().textProperties().productLineInvalidTooltip()
      );
      BooleanExpression bikeCategoryValidation = this.addInvalidInputListener(
         this.getModel().modelDropDownProperty(), this.bikeCategoryIsValid(), this.getModel().textProperties().bikeCategoryInvalidTooltip()
      );
      BooleanExpression gearsIdValidation = this.addInvalidInputListener(
         this.getModel().gearsDropDownProperty(), this.gearsIdIsValid(), this.getModel().textProperties().gearshiftInvalidTooltip()
      );
      BooleanExpression speedIdValidation = this.addInvalidInputListener(
         this.getModel().speedDropDownProperty(), this.speedIdIsValid(), this.getModel().textProperties().speedRegionInvalidTooltip()
      );
      BooleanExpression itemNumberValidation = this.addInputWarningListener(
         this.getModel().getItemNumberInputProperty(), this.itemNumberIsNotADuplicate(), this.getModel().textProperties().oemBikeModelIdDuplicate()
      );
      BooleanExpression itemNumberErrorValidation = this.addInvalidInputListener(
         this.getModel().getItemNumberInputProperty(),
         Map.of(
            this.partNumberLengthIsValid(),
            BindingUtils.format(this.getModel().textProperties().oemBikeModelIdNameRangeInvalidTooltip(), this.getArticleNumberLength()),
            this.partNumberNameIsValid(),
            this.getModel().textProperties().oemBikeModelIdNameInvalidTooltip(),
            this.inputStartAndEndIsValid(this.getModel().getItemNumberInputProperty()),
            this.getModel().textProperties().oemBikeModelIdNameInvalidTooltip()
         )
      );
      this.hasWarning.bind(itemNumberValidation);
      this.hasError.bind(itemNumberErrorValidation);
      BooleanBinding noValidationInLimitedView = BindingUtils.createAndBinding(
         List.of(brandNotEmpty, productionContainerValidation, productLineValidation, bikeCategoryValidation, gearsIdValidation, speedIdValidation)
      );
      BooleanBinding alwaysValidated = BindingUtils.createAndBinding(
         List.of(productionSiteValidation, this.getModel().rearWheelCircumferenceProperty().validValueProperty())
      );
      this.selfIsValid
         .bind(
            BindingUtils.createWhenThenBinding(this.limitedViewActive.or(this.remoteConfigChangeVariant).not(), nameValidation)
               .and(BindingUtils.createWhenThenBinding(this.limitedViewActive.not(), noValidationInLimitedView))
               .and(alwaysValidated)
         );
   }

   protected BooleanExpression inputStartAndEndIsValid(BdLabelTextProperty property) {
      return Bindings.createBooleanBinding(
         () -> StringUtils.equals(StringUtils.trim(property.textProperty().get()), property.textProperty().get()), property.textProperty()
      );
   }

   protected BooleanExpression partNumberNameIsValid() {
      return Bindings.createBooleanBinding(() -> {
         String partNumber = this.getModel().getItemNumberInputProperty().textProperty().get();
         if (StringUtils.isEmpty(partNumber)) {
            return true;
         }

         for (char myChar : partNumber.toCharArray()) {
            if (myChar < ' ' || myChar == 295) {
               return false;
            }
         }

         return true;
      }, this.getModel().getItemNumberInputProperty().textProperty());
   }

   protected BooleanExpression productionLocationLengthIsValid() {
      return this.createLengthValidation(this.getWrapper().productionSiteProperty(), 1, 30);
   }

   protected BooleanExpression configNameLengthIsValid() {
      return this.createLengthValidation(this.getWrapper().nameProperty(), 3, 50);
   }

   protected BooleanExpression partNumberLengthIsValid() {
      return this.createLengthValidation(this.getModel().getItemNumberInputProperty().textProperty(), 0, this.getArticleNumberLength());
   }

   private Integer getArticleNumberLength() {
      Integer length = this.settings.get(Setting.ArticleNumberLength);
      return length > 100 ? 100 : length;
   }

   private BooleanExpression createLengthValidation(StringProperty property, int lowerLimitInclusive, int upperLimitInclusive) {
      return Bindings.createBooleanBinding(() -> {
         String value = property.get();
         if (lowerLimitInclusive <= 0) {
            return StringUtils.isEmpty(value) ? true : value.length() <= upperLimitInclusive;
         } else {
            return !Strings.isNullOrEmpty(value) && value.length() >= lowerLimitInclusive && value.length() <= upperLimitInclusive;
         }
      }, property);
   }

   protected BooleanExpression configNameContainsOnlyValidChars() {
      return Bindings.createBooleanBinding(() -> {
         String name = this.getWrapper().nameProperty().get();
         return Strings.isNullOrEmpty(name) ? true : !name.contains("\\");
      }, this.getWrapper().nameProperty());
   }

   private BooleanExpression nameIsUnique() {
      ObjectProperty<ConfigurationSet> configSetProperty = this.model.getConfigurationSetDropDownProperty().valueProperty();
      return Bindings.createBooleanBinding(this::computeIsNameUnique, configSetProperty, this.getWrapper().nameProperty());
   }

   public boolean computeIsNameUnique() {
      ObjectProperty<ConfigurationSet> configSetProperty = this.model.getConfigurationSetDropDownProperty().valueProperty();
      ConfigurationSet configSet = configSetProperty.get();
      String name = this.getWrapper().nameProperty().get();
      return configSet == null
         ? true
         : this.bus
            .rpcSync(configSet.getMethods().getConfigurations().getGetAllByField(), new FieldAndValue<>(ConfigurationData._name, name))
            .mapRight(it -> it.stream().allMatch(c -> Objects.equals(c.getDbId(), this.getWrapper().getModelWrapper().get().getDbId())))
            .observeLeft(EitherUtils.log(LOGGER))
            .orElse(true);
   }

   protected BooleanExpression isOnlyOneByteChars(BdLabelTextProperty bdLabelTextProperty) {
      return Bindings.createBooleanBinding(() -> {
         if (bdLabelTextProperty != null && bdLabelTextProperty.textProperty() != null && bdLabelTextProperty.textProperty().get() != null) {
            String value = bdLabelTextProperty.textProperty().get();
            return value.length() == value.getBytes(StandardCharsets.UTF_8).length;
         } else {
            return true;
         }
      }, bdLabelTextProperty.textProperty());
   }

   private BooleanExpression productLineIsValid() {
      return Bindings.createBooleanBinding(() -> {
         ProductionContainerData container = this.productionContainerProperty().get();
         boolean valid;
         if (container == null) {
            valid = true;
         } else {
            String productLineId = this.getWrapper().productApplicationIdProperty().get();
            valid = this.availableProducts.stream().anyMatch(it -> Objects.equals(it.getId(), productLineId));
         }

         return valid;
      }, this.productionContainerProperty(), this.availableProducts, this.getWrapper().productApplicationIdProperty());
   }

   private BooleanExpression bikeCategoryIsValid() {
      return Bindings.createBooleanBinding(() -> {
         ProductionContainerData container = this.productionContainerProperty().get();
         boolean valid;
         if (container == null) {
            valid = true;
         } else {
            BikeCategoryEnum bikeCategory = this.getWrapper().getBikeCategory();
            valid = this.availableCategories.contains(bikeCategory);
         }

         return valid;
      }, this.productionContainerProperty(), this.availableCategories, this.getWrapper().bikeCategoryProperty());
   }

   private BooleanExpression gearsIdIsValid() {
      return Bindings.createBooleanBinding(() -> {
         ProductionContainerData container = this.productionContainerProperty().get();
         if (container == null) {
            return true;
         }

         String gearsId = this.getWrapper().getGearshiftTypeId();
         boolean valid = this.availableGears.stream().anyMatch(it -> Objects.equals(it.getId(), gearsId));
         return valid;
      }, this.productionContainerProperty(), this.availableGears, this.getWrapper().gearshiftTypeIdProperty());
   }

   private BooleanExpression speedIdIsValid() {
      return Bindings.createBooleanBinding(() -> {
         ProductionContainerData container = this.productionContainerProperty().get();
         boolean valid;
         if (container == null) {
            valid = true;
         } else {
            String speedId = this.getWrapper().getRegioSpeedId();
            valid = this.availableSpeedRegions.stream().anyMatch(it -> Objects.equals(it.getId(), speedId));
         }

         return valid;
      }, this.productionContainerProperty(), this.availableSpeedRegions, this.getWrapper().regioSpeedIdProperty());
   }

   private BooleanBinding itemNumberIsNotADuplicate() {
      return Bindings.createBooleanBinding(
         () -> {
            String itemNumber = this.getModel().getItemNumberInputProperty().textProperty().get();
            if (Strings.isNullOrEmpty(itemNumber)) {
               return true;
            } else {
               return this.getModel().getItemNumbers().stream().anyMatch(n -> n.getValue().equals(itemNumber))
                  ? false
                  : this.isNoDuplicateWithinReleaseSet(itemNumber);
            }
         },
         this.getModel().getItemNumberInputProperty().textProperty()
      );
   }

   public boolean isNoDuplicateWithinReleaseSet(String itemNumber) {
      Long parentId = this.getWrapper().parentIdProperty().get();
      return this.isNoDuplicateWithinReleaseSet(itemNumber, parentId, List::isEmpty);
   }

   protected boolean isNoDuplicateWithinReleaseSet(String itemNumber, long parentId, Predicate<List<ItemNumber>> criterionOnFoundItemNumbers) {
      return this.bus
         .<Function3<? super CriteriaBuilder, ? super CriteriaQuery<ItemNumber>, ? super EntityManager, ? extends CriteriaQuery<ItemNumber>>, List<ItemNumber>>rpcSync(
            new GetWithCustomQueryNoChecksum<>(ItemNumber.class),
            (criteriaBuilder, q, em) -> {
               Root<ConfigurationData> configurationDataRoot = q.from(ConfigurationData.class);
               EntityType<ConfigurationData> configurationDataEntityType = em.getMetamodel().entity(ConfigurationData.class);
               EntityType<ItemNumber> itemNumberEntityType = em.getMetamodel().entity(ItemNumber.class);
               SetAttribute<? super ConfigurationData, ItemNumber> itemNumbersSet = configurationDataEntityType.getSet(
                  ConfigurationData._itemNumbers.getName(), ItemNumber.class
               );
               SetJoin<ConfigurationData, ItemNumber> join = configurationDataRoot.join(itemNumbersSet, JoinType.INNER);
               SingularAttribute<? super ConfigurationData, Long> configDataParentId = configurationDataEntityType.getSingularAttribute(
                  ConfigurationData._parentId.getName(), Long.class
               );
               jakarta.persistence.criteria.Predicate isInSameReleaseSet = criteriaBuilder.equal(configurationDataRoot.get(configDataParentId), parentId);
               jakarta.persistence.criteria.Predicate itemNumberMatches = criteriaBuilder.equal(join.get(ItemNumber._value.getName()), itemNumber);
               return q.multiselect(
                     join.get(itemNumberEntityType.getSingularAttribute(ItemNumber._parentId.getName(), Long.class)),
                     join.get(itemNumberEntityType.getSingularAttribute(ItemNumber._value.getName(), String.class))
                  )
                  .where(criteriaBuilder.and(isInSameReleaseSet, itemNumberMatches));
            }
         )
         .mapRight(criterionOnFoundItemNumbers::test)
         .observeLeft(EitherUtils.log(LOGGER))
         .orElse(true);
   }

   private void recomputeAvailableProducts() {
      if (this.getProductionContainer() != null) {
         this.availableProducts.setAll(this.getProductionContainer().getApplications().getProduct());
      }
   }

   private void recomputeAvailableCategories() {
      String productLineId = this.getWrapper().productApplicationIdProperty().get();
      if (this.getProductionContainer() != null) {
         if (productLineId == null) {
            this.availableCategories.clear();
            this.compatibilitiesFilteredForCategories.clear();
         } else {
            this.compatibilitiesFilteredForCategories
               .setAll(
                  this.getProductionContainer()
                     .getApplications()
                     .getCompatibility()
                     .stream()
                     .filter(it -> Objects.equals(it.getProductId(), productLineId))
                     .toList()
               );
            this.availableCategories.setAll(this.compatibilitiesFilteredForCategories.stream().map(Compatibility::getCategory).toList());
         }
      }
   }

   private void recomputeAvailableGearIds() {
      BikeCategoryEnum bikeCategory = this.getWrapper().bikeCategoryProperty().get();
      if (this.getProductionContainer() != null) {
         if (bikeCategory == null) {
            this.availableGears.clear();
            this.compatibilitiesFilteredForGears.clear();
         } else {
            this.compatibilitiesFilteredForGears
               .setAll(this.compatibilitiesFilteredForCategories.stream().filter(it -> Objects.equals(it.getCategory(), bikeCategory)).toList());
            Set<String> gearIds = this.compatibilitiesFilteredForGears.stream().flatMap(it -> it.getGearIds().stream()).collect(Collectors.toSet());
            this.availableGears.setAll(this.getProductionContainer().getApplications().getGear().stream().filter(it -> gearIds.contains(it.getId())).toList());
         }
      }
   }

   private void recomputeAvailableSpeedRegions() {
      String gearId = this.getWrapper().gearshiftTypeIdProperty().get();
      if (this.getProductionContainer() != null) {
         if (gearId == null) {
            this.availableSpeedRegions.clear();
         } else {
            this.compatibilitiesFilteredForSpeedRegions
               .setAll(this.compatibilitiesFilteredForGears.stream().filter(it -> it.getGearIds().contains(gearId)).toList());
            Set<String> speedRegions = this.compatibilitiesFilteredForSpeedRegions.stream().map(Compatibility::getSpeedRegionId).collect(Collectors.toSet());
            this.availableSpeedRegions
               .setAll(this.getProductionContainer().getApplications().getSpeedRegion().stream().filter(it -> speedRegions.contains(it.getId())).toList());
         }
      }
   }

   private void bindProductionContainerDropDowns() {
      this.model
         .getBrandDropDownProperty()
         .setItemTranslator(b -> Bindings.createStringBinding(() -> b != null ? this.bus.read(b.getDataPoints().getName()) : ""));
      this.model
         .getConfigurationSetDropDownProperty()
         .setItemTranslator(c -> Bindings.createStringBinding(() -> c != null ? this.bus.read(c.getDataPoints().getName()) : ""));
      Bindings.bindContentBidirectional(this.model.getConfigurationSetDropDownProperty().itemsProperty().get(), this.configurationSets);
      Bindings.bindContentBidirectional(this.model.getBrandDropDownProperty().itemsProperty().get(), this.brands);
      this.model
         .getBrandDropDownProperty()
         .valueProperty()
         .addListener(
            (observable, oldValue, newValue) -> {
               if (newValue == null) {
                  this.configurationSets.clear();
               } else {
                  this.bus
                     .rpcSync(newValue.getMethods().getConfigurationSets().getAll())
                     .mapRight(
                        bs -> bs.sorted(
                           Comparator.comparing(b -> Strings.nullToEmpty(this.bus.read(b.getDataPoints().getName())), String.CASE_INSENSITIVE_ORDER)
                        )
                     )
                     .handle(EitherUtils.log(LOGGER), cs -> this.configurationSets.setAll(cs.collect(Collectors.toList())));
               }
            }
         );
      this.model.getConfigurationSetDropDownProperty().valueProperty().addListener((observable, oldValue, newValue) -> {
         if (newValue == null) {
            this.productionContainerProperty().set(null);
            this.getWrapper().parentIdProperty().setValue(null);
            this.errorLoadingProductionContainerProperty().set(false);
         } else {
            this.getWrapper().parentIdProperty().setValue(newValue.getId());
            Long productionContainerId = this.bus.read(newValue.getDataPoints().getProductionContainer());
            this.bus.rpcSync(GetProductionContainerData.INSTANCE, productionContainerId).handle(e -> {
               EitherUtils.log(LOGGER, e);
               this.errorLoadingProductionContainerProperty().set(true);
            }, v -> {
               this.productionContainerProperty().setValue(v);
               this.errorLoadingProductionContainerProperty().set(false);
            });
         }
      });
      this.productionContainerProperty().addListener((observable, oldValue, newValue) -> this.onProductionContainerChanged(newValue));
      this.bus
         .rpcSync(GetAllBrands.INSTANCE)
         .mapRight(
            css -> css.sorted(Comparator.comparing(cs -> Strings.nullToEmpty(this.bus.read(cs.getDataPoints().getName())), String.CASE_INSENSITIVE_ORDER))
         )
         .handle(EitherUtils.log(LOGGER), bs -> this.brands.setAll(bs.collect(Collectors.toList())));
      this.onProductionContainerChanged(this.productionContainerProperty().get());
      this.bindDisable(this.model.productLineDropDownProperty());
      this.bindDisable(this.model.modelDropDownProperty());
      this.bindDisable(this.model.gearsDropDownProperty());
      this.bindDisable(this.model.speedDropDownProperty());
   }

   private void bindDisable(BdDropDownProperty<?> dropDown) {
      dropDown.disableProperty()
         .bind(
            this.productionContainerProperty()
               .isNull()
               .or(Bindings.createBooleanBinding(() -> dropDown.itemsProperty().get().isEmpty(), dropDown.itemsProperty().get()))
               .or(this.limitedViewActive)
         );
   }

   private void onProductionContainerChanged(ProductionContainerData productionContainer) {
      if (productionContainer == null) {
         this.model.getConfigurationSetDropDownProperty().valueProperty().set(null);
      } else {
         this.bus
            .rpcSync(
               new GetWhereEquals<>(ConfigurationSetData.class), new FieldAndValue<>(ConfigurationSetData._productionContainer, productionContainer.getDbId())
            )
            .handle(EitherUtils.log(LOGGER), cs -> cs.stream().findAny().ifPresentOrElse(c -> {
               this.model.getBrandDropDownProperty().valueProperty().set(c.getParent());
               this.model.getConfigurationSetDropDownProperty().valueProperty().set(c.getBase());
            }, () -> {
               LOGGER.error("No configurationSet found for {}", productionContainer);
               this.model.getBrandDropDownProperty().valueProperty().set(null);
               this.model.getConfigurationSetDropDownProperty().valueProperty().set(null);
            }));
      }
   }

   private void bindName() {
      this.model.configNameLabelTextProperty().textProperty().bindBidirectional(this.getWrapper().nameProperty());
   }

   private void bindProductionLocation() {
      this.model.productionLocationLabelTextProperty().textProperty().bindBidirectional(this.getWrapper().productionSiteProperty());
   }

   private void bindItemNumbers() {
      this.model.getItemNumbers().addListener((ListChangeListener<ItemNumber>)(c) -> {
         if (!this.updatingItemNumbers) {
            this.updatingItemNumbers = true;

            while (c.next()) {
               this.addedItemNumbers.addAll(c.getAddedSubList());
               this.addedItemNumbers.removeAll(c.getRemoved());
               this.removedItemNumbers.addAll(c.getRemoved());
               this.getWrapper().makeDirty();
            }

            this.updatingItemNumbers = false;
         }
      });
      this.itemNumbers.addListener((InvalidationListener)(observable) -> {
         if (!this.updatingItemNumbers) {
            this.updatingItemNumbers = true;
            this.updateItemNumbersInModel();
            this.updatingItemNumbers = false;
         }
      });
      this.updatingItemNumbers = true;
      this.updateItemNumbersInModel();
      this.updatingItemNumbers = false;
   }

   private void updateItemNumbersInModel() {
      List<ItemNumber> duplicateItemNumbers = this.itemNumbers
         .stream()
         .filter(n -> !this.isNoDuplicateWithinReleaseSet(n.getValue(), this.getWrapper().getParentId(), set -> set.size() <= 1))
         .toList();
      this.model.getDuplicateItemNumbers().setAll(duplicateItemNumbers);
      this.model.getItemNumbers().setAll(this.itemNumbers);
   }

   void initFilteringDependencies() {
      this.productionContainerProperty().addListener(this.createNonBlockingListener(this::recomputeAvailableProducts));
      InvalidationListener recomputeCategoriesListener = this.createNonBlockingListener(this::recomputeAvailableCategories);
      this.getWrapper().productApplicationIdProperty().addListener(recomputeCategoriesListener);
      this.productionContainerProperty().addListener(recomputeCategoriesListener);
      InvalidationListener recomputeGearsListener = this.createNonBlockingListener(this::recomputeAvailableGearIds);
      this.compatibilitiesFilteredForCategories.addListener(recomputeGearsListener);
      this.getWrapper().bikeCategoryProperty().addListener(recomputeGearsListener);
      InvalidationListener recomputeSpeedRegionsListener = this.createNonBlockingListener(this::recomputeAvailableSpeedRegions);
      this.compatibilitiesFilteredForGears.addListener(recomputeSpeedRegionsListener);
      this.getWrapper().gearshiftTypeIdProperty().addListener(recomputeSpeedRegionsListener);
      this.recomputeAvailableProducts();
      this.recomputeAvailableCategories();
   }

   private void bindProductLine() {
      this.model
         .productLineDropDownProperty()
         .setItemTranslator(
            productId -> Bindings.createStringBinding(
               () -> this.translateProductApplicationId(productId, this.spApplicationRenderWithIdProperty().get()),
               this.productionContainerProperty(),
               this.spApplicationRenderWithIdProperty()
            )
         );
      this.model
         .productLineDropDownProperty()
         .hoverItemTranslatorProperty()
         .set(
            productId -> Bindings.createStringBinding(
               () -> this.translateProductApplicationId(productId, !this.spApplicationRenderWithIdProperty().get()),
               this.productionContainerProperty(),
               this.spApplicationRenderWithIdProperty()
            )
         );
      this.model.productLineDropDownProperty().valueProperty().bindBidirectional(this.getWrapper().productApplicationIdProperty());
      this.addListenerForFilteredItems(this.availableProducts, this.model.productLineDropDownProperty(), Product::getId, true);
      this.model.productLineDropDownProperty().valueProperty().addListener((observable, oldValue, newValue) -> {
         if (this.availableProducts.stream().noneMatch(it -> it.getId().equals(oldValue))) {
            this.model.productLineDropDownProperty().itemsProperty().get().remove(oldValue);
         }
      });
   }

   private String translateProductApplicationId(String productId, boolean showById) {
      if (showById) {
         return productId;
      } else if (productId != null && this.getProductionContainer() != null) {
         return this.getProductionContainer()
            .getApplications()
            .getProduct()
            .stream()
            .filter(it -> Objects.equals(it.getId(), productId))
            .map(Product::getName)
            .findAny()
            .orElse(productId);
      } else {
         return productId != null ? productId : "";
      }
   }

   private void bindBikeCategory() {
      this.model.modelDropDownProperty().setItemTranslator(this.configurationDetailsI18n::translate);
      this.model.modelDropDownProperty().valueProperty().bindBidirectional(this.getWrapper().bikeCategoryProperty());
      this.addListenerForFilteredItems(this.availableCategories, this.model.modelDropDownProperty(), Function.identity(), true);
   }

   private void bindGearing() {
      this.model
         .gearsDropDownProperty()
         .setItemTranslator(
            gearId -> Bindings.createStringBinding(
               () -> this.translateGearId(gearId, this.spApplicationRenderWithIdProperty().get()),
               this.productionContainerProperty(),
               this.spApplicationRenderWithIdProperty()
            )
         );
      this.model
         .gearsDropDownProperty()
         .hoverItemTranslatorProperty()
         .set(
            gearId -> Bindings.createStringBinding(
               () -> this.translateGearId(gearId, !this.spApplicationRenderWithIdProperty().get()),
               this.productionContainerProperty(),
               this.spApplicationRenderWithIdProperty()
            )
         );
      this.model.gearsDropDownProperty().valueProperty().bindBidirectional(this.getWrapper().gearshiftTypeIdProperty());
      this.addListenerForFilteredItems(this.availableGears, this.model.gearsDropDownProperty(), Gear::getId, true);
   }

   private String translateGearId(String gearId, boolean showById) {
      if (showById) {
         return gearId;
      } else if (gearId != null && this.getProductionContainer() != null) {
         return this.getProductionContainer()
            .getApplications()
            .getGear()
            .stream()
            .filter(it -> Objects.equals(it.getId(), gearId))
            .map(Gear::getName)
            .findAny()
            .orElse(gearId);
      } else {
         return gearId != null ? gearId : "";
      }
   }

   private void bindSpeed() {
      this.model
         .speedDropDownProperty()
         .setItemTranslator(
            speedRegionId -> Bindings.createStringBinding(
               () -> this.translateSpeedRegionId(speedRegionId, this.spApplicationRenderWithIdProperty().get()),
               this.productionContainerProperty(),
               this.spApplicationRenderWithIdProperty()
            )
         );
      this.model
         .speedDropDownProperty()
         .hoverItemTranslatorProperty()
         .set(
            speedRegionId -> Bindings.createStringBinding(
               () -> this.translateSpeedRegionId(speedRegionId, !this.spApplicationRenderWithIdProperty().get()),
               this.productionContainerProperty(),
               this.spApplicationRenderWithIdProperty()
            )
         );
      this.model.speedDropDownProperty().valueProperty().bindBidirectional(this.getWrapper().regioSpeedIdProperty());
      this.addListenerForFilteredItems(this.availableSpeedRegions, this.model.speedDropDownProperty(), SpeedRegion::getId, true);
   }

   private String translateSpeedRegionId(String speedRegionId, boolean showById) {
      if (showById) {
         return speedRegionId;
      } else if (speedRegionId != null && this.getProductionContainer() != null) {
         return this.getProductionContainer()
            .getApplications()
            .getSpeedRegion()
            .stream()
            .filter(it -> Objects.equals(it.getId(), speedRegionId))
            .map(SpeedRegion::getName)
            .findAny()
            .orElse(speedRegionId);
      } else {
         return speedRegionId != null ? speedRegionId : "";
      }
   }

   private void bindRearWheelCircumference() {
      ListenerHandle.createReadableFor(this.model.rearWheelCircumferenceProperty().valueProperty(), this.getWrapper()::setRearWheelCircumferenceOem)
         .subscribe();
      ListenerHandle.<Double>createReadableFor(
            this.getWrapper().rearWheelCircumferenceOemProperty(),
            value -> {
               BdSpinnerValueFactory<Double> valueFactory = (BdSpinnerValueFactory<Double>)this.model
                  .rearWheelCircumferenceProperty()
                  .spinnerValueFactoryProperty()
                  .get();
               if (value != null && valueFactory != null && (value < valueFactory.getMin() || valueFactory.getMax() < value)) {
                  value = null;
               }

               this.model.rearWheelCircumferenceProperty().valueProperty().setValue(value);
            }
         )
         .readAndSubscribe();
   }

   public Set<ItemNumber> getAddedItemNumbers() {
      return this.addedItemNumbers;
   }

   public Set<ItemNumber> getRemovedItemNumbers() {
      return this.removedItemNumbers;
   }

   public GeneralOemTileViewModel getModel() {
      return this.model;
   }

   public ObservableList<ItemNumber> getItemNumbers() {
      return this.itemNumbers;
   }

   public BooleanProperty errorLoadingProductionContainerProperty() {
      return this.errorLoadingProductionContainer;
   }

   public interface Factory {
      GeneralOemController get(GeneralOemTileViewModel model);
   }
}
