package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.oem;

import com.bosch.ebike.bes3.messagebus.BikeCategoryEnumType.BikeCategoryEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ProductionContainer.Methods.GetAbsConfigData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.ProductionContainerData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.AbsConfigData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.BrakeDiskFront;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.CalibrationType;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.FrontBrakeDiskCaliper;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.FrontBrakeHoseLengthControlUnitWheelCaliper;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.FrontBrakeHoseLengthMasterCylinderControlUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.WheelCircumferenceFrontRange;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.listener.WeakReadableListenerRunnable;
import com.bosch.ebike.diagnostic.base.ui.util.BindingUtils;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.spinner.BdSpinnerValueFactory.IntegerSpinnerValueFactory;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.MilliMeterInchUnitSystemWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.data.ConfigurationDetailsI18n;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationDetails;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.base.BaseController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.abs.AbsTileViewModel;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.google.common.primitives.Ints;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.text.MessageFormat;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.OptionalDouble;
import java.util.stream.Collectors;
import javafx.beans.InvalidationListener;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.binding.BooleanExpression;
import javafx.beans.binding.StringBinding;
import javafx.beans.binding.StringExpression;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AbsController extends ConfigurationDetailsController {
   private static final Logger LOGGER = LoggerFactory.getLogger(AbsController.class);
   public static final int MAXIMUM_BRAKE_HOSE_TOTAL_LENGTH_CARGO_LJ = 3100;
   public static final int MAXIMUM_BRAKE_HOSE_TOTAL_LENGTH_CARGO_LT = 1050;
   @Inject
   protected BdPropertiesFactory propertiesFactory;
   @Inject
   protected ConfigurationDetailsI18n configurationDetailsI18n;
   @Inject
   protected MilliMeterInchUnitSystemWrapper unitSystem;
   @Inject
   protected Bus bus;
   protected final AbsTileViewModel model;
   protected final ObjectProperty<AbsConfigData> absConfigData = new SimpleObjectProperty<>();
   protected ObservableList<WheelCircumferenceFrontRange> availableFrontWheelSizes = FXCollections.observableArrayList();
   protected ObservableList<CalibrationType> availableCalibrations = FXCollections.observableArrayList();
   protected ObservableList<FrontBrakeDiskCaliper> availableFrontBrakeDiskCalipers = FXCollections.observableArrayList();
   protected ObservableList<BrakeDiskFront> availableBrakeDiskSizes = FXCollections.observableArrayList();
   private final IntegerProperty maximumBrakeHoseTotalLength = new SimpleIntegerProperty(3100);
   private final Runnable brakeHoseLengthClearer = () -> {
      String absCalibrationType = this.getWrapper().absCalibrationProperty().get();
      if (absCalibrationType != null && !CalibrationType.hasBrakeHoses(absCalibrationType)) {
         this.getWrapper().brakeHoseLengthFromCaliperProperty().set(null);
         this.getWrapper().brakeHoseLengthFromMasterCylinderProperty().set(null);
      }
   };

   @Inject
   public AbsController(@Assisted AbsTileViewModel model) {
      this.model = model;
   }

   @Override
   protected List<BaseController<ConfigurationDetails, ConfigurationDetailsWrapper>> getChildren() {
      return List.of();
   }

   @Override
   public void initBindings() {
      super.initBindings();
      this.model.absCalibrationDropDownProperty().automaticallyAddUnknownValuesProperty().set(true);
      this.model.absBreakDiscSizeFrontDropDownProperty().automaticallyAddUnknownValuesProperty().set(true);
      this.model.absBreakBaseFrontDropDownProperty().automaticallyAddUnknownValuesProperty().set(true);
      this.bindAbsConfigData();
      this.bindAbsBuiltIn();
      this.bindAbsCalibration();
      this.bindAbsDiscSizeFront();
      this.bindAbsBrakeBaseFront();
      this.bindFrontWheelCircumference();
      this.bindBrakeHoseLengths();
      this.recomputeAvailableFrontWheelSizes();
      this.recomputeAvailableCalibrations();
      this.recomputeAvailableBrakeDiskSizes();
      this.recomputeAvailableFrontBrakeDiskCalipers();
      this.evaluateAbsMayBeBuiltIn();
      this.bindIsValid();
   }

   private void bindIsValid() {
      BooleanExpression v1 = this.addInvalidInputListener(
         this.model.wheelSizeFrontProperty(),
         BindingUtils.createWhenThenBinding(this.getWrapper().absBuiltInProperty(), this.frontWheelCircumferenceIsValid()),
         this.getInvalidFrontWheelCircumferenceMessage()
      );
      BooleanExpression v21 = this.addInvalidInputListener(
         this.model.absCalibrationDropDownProperty(),
         BindingUtils.createWhenThenBinding(this.getWrapper().absBuiltInProperty(), this.getWrapper().absCalibrationProperty().isNotEmpty()),
         this.model.getTextProperties().mustNotBeEmpty()
      );
      BooleanExpression v22 = this.addInvalidInputListener(
         this.model.absCalibrationDropDownProperty(),
         BindingUtils.createWhenThenBinding(this.getWrapper().absBuiltInProperty(), this.calibrationValueIsValid()),
         this.model.getTextProperties().mustNotBeEmpty()
      );
      BooleanExpression v31 = this.addInvalidInputListener(
         this.model.absBreakBaseFrontDropDownProperty(),
         BindingUtils.createWhenThenBinding(this.getWrapper().absBuiltInProperty(), this.getWrapper().frontBrakeDiscCalliperProperty().isNotEmpty()),
         this.model.getTextProperties().mustNotBeEmpty()
      );
      BooleanExpression v32 = this.addInvalidInputListener(
         this.model.absBreakBaseFrontDropDownProperty(),
         BindingUtils.createWhenThenBinding(this.getWrapper().absBuiltInProperty(), this.breakBaseFrontIsValid()),
         this.model.getTextProperties().mustNotBeEmpty()
      );
      BooleanExpression v41 = this.addInvalidInputListener(
         this.model.absBreakDiscSizeFrontDropDownProperty(),
         BindingUtils.createWhenThenBinding(this.getWrapper().absBuiltInProperty(), this.getWrapper().frontBrakeDiscDiameterProperty().isNotNull()),
         this.model.getTextProperties().mustNotBeEmpty()
      );
      BooleanExpression v42 = this.addInvalidInputListener(
         this.model.absBreakDiscSizeFrontDropDownProperty(),
         BindingUtils.createWhenThenBinding(this.getWrapper().absBuiltInProperty(), this.breakDiscSizeFrontIsValid()),
         this.model.getTextProperties().mustNotBeEmpty()
      );
      BooleanBinding brakeHoseValuesShouldBeSet = this.getWrapper()
         .absCalibrationProperty()
         .isEqualToIgnoreCase("CARGOLJ")
         .or(this.getWrapper().absCalibrationProperty().isEqualToIgnoreCase("CARGOLT"));
      BooleanBinding sumShouldNotExceedMaximum = BindingUtils.createWhenThenBinding(
         brakeHoseValuesShouldBeSet,
         Bindings.createBooleanBinding(
            () -> {
               Integer i1 = this.getWrapper().brakeHoseLengthFromCaliperProperty().get();
               Integer i2 = this.getWrapper().brakeHoseLengthFromMasterCylinderProperty().get();
               return i1 != null && i2 != null ? i1 + i2 <= this.maximumBrakeHoseTotalLength.get() : false;
            },
            this.getWrapper().brakeHoseLengthFromCaliperProperty(),
            this.getWrapper().brakeHoseLengthFromMasterCylinderProperty(),
            this.maximumBrakeHoseTotalLength
         )
      );
      BooleanExpression v5 = this.addInvalidInputListener(
         this.model.getBrakeHoseLengthFromCaliperProperty(),
         Map.of(
            BindingUtils.createWhenThenBinding(brakeHoseValuesShouldBeSet, this.model.getBrakeHoseLengthFromCaliperProperty().validValueProperty()),
            this.getInvalidBrakeHoseLengthFromCaliperMessage(),
            sumShouldNotExceedMaximum,
            this.getSumExceededMessage()
         )
      );
      BooleanExpression v6 = this.addInvalidInputListener(
         this.model.getBrakeHoseLengthFromMasterCylinderProperty(),
         Map.of(
            BindingUtils.createWhenThenBinding(brakeHoseValuesShouldBeSet, this.model.getBrakeHoseLengthFromMasterCylinderProperty().validValueProperty()),
            this.getInvalidBrakeHoseLengthFromMasterCylinderMessage(),
            sumShouldNotExceedMaximum,
            this.getSumExceededMessage()
         )
      );
      this.selfIsValid.bind(this.limitedViewActiveProperty().or(BindingUtils.createAndBinding(List.of(v1, v21, v22, v31, v32, v41, v42, v5, v6))));
   }

   private BooleanExpression frontWheelCircumferenceIsValid() {
      return Bindings.createBooleanBinding(() -> this.availableFrontWheelSizes.stream().anyMatch(s -> {
         Double selectedValue = this.getWrapper().frontWheelCircumferenceProperty().get();
         return selectedValue != null && s.getMin() <= selectedValue && selectedValue <= s.getMax();
      }), this.getWrapper().frontWheelCircumferenceProperty(), this.availableFrontWheelSizes);
   }

   private StringExpression getInvalidFrontWheelCircumferenceMessage() {
      return Bindings.createStringBinding(
         () -> {
            String availableSizesText = this.availableFrontWheelSizes
               .stream()
               .map(s -> this.unitSystem.toMillimeterUserString(s.getMin()) + " - " + this.unitSystem.toMillimeterUserString(s.getMax()))
               .collect(Collectors.joining("\n"));
            return this.model.getTextProperties().frontWheelRangeError2().get() + "\n" + availableSizesText;
         },
         this.getWrapper().frontWheelCircumferenceProperty(),
         this.availableFrontWheelSizes
      );
   }

   private StringExpression getInvalidBrakeHoseLengthFromMasterCylinderMessage() {
      StringBinding formatString = this.model.getTextProperties().brakeHoseLengthFromMasterCylinderRangeError2();
      ReadOnlyObjectProperty<Integer> min = this.model.getBrakeHoseLengthFromMasterCylinderValueFactory().minProperty();
      ReadOnlyObjectProperty<Integer> max = this.model.getBrakeHoseLengthFromMasterCylinderValueFactory().maxProperty();
      return Bindings.createStringBinding(
         () -> MessageFormat.format(formatString.get(), Integer.toString(min.get()), Integer.toString(max.get())), formatString, min, max
      );
   }

   private StringExpression getInvalidBrakeHoseLengthFromCaliperMessage() {
      StringBinding formatString = this.model.getTextProperties().brakeHoseLengthFromCaliperRangeError2();
      ReadOnlyObjectProperty<Integer> min = this.model.getBrakeHoseLengthFromCaliperValueFactory().minProperty();
      ReadOnlyObjectProperty<Integer> max = this.model.getBrakeHoseLengthFromCaliperValueFactory().maxProperty();
      return Bindings.createStringBinding(
         () -> MessageFormat.format(formatString.get(), Integer.toString(min.get()), Integer.toString(max.get())), formatString, min, max
      );
   }

   private StringExpression getSumExceededMessage() {
      StringBinding formatString = this.model.getTextProperties().brakeHoseTotalLengthRangeError2();
      return Bindings.createStringBinding(
         () -> MessageFormat.format(formatString.get(), Integer.toString(this.maximumBrakeHoseTotalLength.get())),
         formatString,
         this.maximumBrakeHoseTotalLength
      );
   }

   private BooleanExpression calibrationValueIsValid() {
      return Bindings.createBooleanBinding(() -> this.availableCalibrations.stream().anyMatch(c -> {
         String selectedValue = this.getWrapper().absCalibrationProperty().get();
         return Objects.equals(c.getValue(), selectedValue);
      }), this.getWrapper().absCalibrationProperty(), this.availableCalibrations);
   }

   private BooleanExpression breakBaseFrontIsValid() {
      return Bindings.createBooleanBinding(() -> this.availableFrontBrakeDiskCalipers.stream().anyMatch(c -> {
         String selectedValue = this.getWrapper().frontBrakeDiscCalliperProperty().get();
         return Objects.equals(c.getValue(), selectedValue);
      }), this.getWrapper().frontBrakeDiscCalliperProperty(), this.availableFrontBrakeDiskCalipers);
   }

   private BooleanExpression breakDiscSizeFrontIsValid() {
      return Bindings.createBooleanBinding(() -> this.availableBrakeDiskSizes.stream().anyMatch(c -> {
         Integer selectedValue = this.getWrapper().frontBrakeDiscDiameterProperty().get();
         return Objects.equals(c.getValue(), Objects.toString(selectedValue));
      }), this.getWrapper().frontBrakeDiscDiameterProperty(), this.availableBrakeDiskSizes);
   }

   private void bindAbsConfigData() {
      this.productionContainerProperty().addListener((observable, oldValue, newValue) -> this.updateAbsConfigData(newValue));
      this.updateAbsConfigData(this.getProductionContainer());
   }

   private void updateAbsConfigData(ProductionContainerData productionContainer) {
      if (productionContainer == null) {
         this.absConfigDataProperty().set(null);
         this.getModel().absBuiltInSwitchProperty().disableProperty().set(true);
      } else {
         this.bus.rpcSync(GetAbsConfigData.INSTANCE, productionContainer.getAbsConfigId()).handle(e -> {
            EitherUtils.log(LOGGER, e);
            this.absConfigDataProperty().set(null);
         }, v -> this.absConfigDataProperty().set(v));
      }
   }

   private void recomputeAvailableFrontWheelSizes() {
      BikeCategoryEnum actualCategory = this.getWrapper().bikeCategoryProperty().get();
      if (this.getProductionContainer() != null && actualCategory != null) {
         Double actualSizeRear = this.getWrapper().rearWheelCircumferenceOemProperty().get();
         if (this.getAbsConfigData() != null && actualSizeRear != null) {
            List<WheelCircumferenceFrontRange> availableFrontWheelSizesList = this.getAbsConfigData()
               .getCategories()
               .stream()
               .filter(it -> it.geteBikeCategory() == actualCategory)
               .flatMap(
                  it -> it.getWheelCircumferenceRearRanges().stream().filter(range -> range.getMin() <= actualSizeRear && range.getMax() >= actualSizeRear)
               )
               .flatMap(it -> it.getWheelCircumferenceFrontRanges().stream())
               .collect(Collectors.toList());
            this.availableFrontWheelSizes.setAll(availableFrontWheelSizesList);
            this.updateAbsFrontWheelSizeSpinnerBoundaries(availableFrontWheelSizesList);
         } else {
            this.availableFrontWheelSizes.clear();
         }
      }
   }

   private void updateAbsFrontWheelSizeSpinnerBoundaries(List<WheelCircumferenceFrontRange> availableFrontWheelSizesList) {
      if (null == availableFrontWheelSizesList) {
         LOGGER.error("Unable to update front wheel size spinner borders. Abs front wheel sizes list is null.");
      } else if (availableFrontWheelSizesList.isEmpty()) {
         LOGGER.debug("Empty list of front wheel sizes for spinner boundary");
      } else {
         OptionalDouble minimumSpinnerBorder = availableFrontWheelSizesList.stream().mapToDouble(WheelCircumferenceFrontRange::getMin).min();
         OptionalDouble maximumSpinnerBorder = availableFrontWheelSizesList.stream().mapToDouble(WheelCircumferenceFrontRange::getMax).max();
         if (minimumSpinnerBorder.isPresent() && maximumSpinnerBorder.isPresent()) {
            this.model.wheelSizeFrontProperty().getSpinnerValueFactory().setMin(minimumSpinnerBorder.getAsDouble());
            this.model.wheelSizeFrontProperty().getSpinnerValueFactory().setMax(maximumSpinnerBorder.getAsDouble());
         }
      }
   }

   private void recomputeAvailableCalibrations() {
      BikeCategoryEnum actualCategory = this.getWrapper().bikeCategoryProperty().get();
      if (this.getProductionContainer() != null && actualCategory != null) {
         Double actualSizeFront = this.getWrapper().frontWheelCircumferenceProperty().getValue();
         Double actualSizeRear = this.getWrapper().rearWheelCircumferenceOemProperty().get();
         if (this.getAbsConfigData() != null && actualSizeFront != null && actualSizeRear != null) {
            this.availableCalibrations
               .setAll(
                  this.availableFrontWheelSizes
                     .stream()
                     .filter(range -> range.getMin() <= actualSizeFront && range.getMax() >= actualSizeFront)
                     .flatMap(it -> it.getCalibrationTypes().stream())
                     .collect(Collectors.toList())
               );
         } else {
            this.availableCalibrations.clear();
         }
      }
   }

   private void recomputeAvailableFrontBrakeDiskCalipers() {
      BikeCategoryEnum actualCategory = this.getWrapper().bikeCategoryProperty().get();
      if (this.getProductionContainer() != null && actualCategory != null) {
         this.availableFrontBrakeDiskCalipers
            .setAll(
               this.availableCalibrations
                  .stream()
                  .filter(it -> Objects.equals(it.getValue(), this.model.absCalibrationDropDownProperty().valueProperty().get()))
                  .flatMap(it -> it.getSystemTypes().stream())
                  .flatMap(it -> it.getFrontBrakeDiskCalipers().stream())
                  .collect(Collectors.toList())
            );
      }
   }

   private void recomputeAvailableBrakeDiskSizes() {
      BikeCategoryEnum actualCategory = this.getWrapper().bikeCategoryProperty().get();
      if (this.getProductionContainer() != null && actualCategory != null) {
         this.availableBrakeDiskSizes
            .setAll(
               this.availableFrontBrakeDiskCalipers
                  .stream()
                  .filter(it -> Objects.equals(it.getValue(), this.model.absBreakBaseFrontDropDownProperty().valueProperty().get()))
                  .flatMap(it -> it.getBrakeDisksFront().stream())
                  .collect(Collectors.toList())
            );
      }
   }

   private void bindFrontWheelCircumference() {
      this.model.wheelSizeFrontProperty().valueProperty().bindBidirectional(this.getWrapper().frontWheelCircumferenceProperty());
   }

   private void evaluateAbsMayBeBuiltIn() {
      BikeCategoryEnum actualCategory = this.getWrapper().bikeCategoryProperty().get();
      if (this.getProductionContainer() != null && actualCategory != null) {
         if (this.limitedViewActive.get()) {
            this.getModel().absBuiltInSwitchProperty().disableProperty().set(true);
         } else if (this.availableFrontWheelSizes.isEmpty()) {
            this.getModel().absBuiltInSwitchProperty().selectedProperty().set(false);
            boolean switchIsOn = this.getWrapper().absBuiltInProperty().get();
            this.getModel().absBuiltInSwitchProperty().disableProperty().set(!switchIsOn);
         } else {
            this.getModel().absBuiltInSwitchProperty().disableProperty().set(false);
         }
      } else {
         this.getModel().absBuiltInSwitchProperty().disableProperty().set(true);
      }
   }

   private void bindAbsBuiltIn() {
      this.getModel().absBuiltInSwitchProperty().selectedProperty().bindBidirectional(this.getWrapper().absBuiltInProperty());
      this.getModel().absBuiltInSwitchProperty().selectedProperty().addListener((observable, oldValue, newValue) -> {
         if (!Boolean.TRUE.equals(newValue)) {
            this.clearValues();
         }
      });
      BooleanBinding absSettingsDisabled = this.getWrapper()
         .absBuiltInProperty()
         .not()
         .or(this.productionContainerProperty().isNull())
         .or(this.limitedViewActive);
      this.model.wheelSizeFrontProperty().disableProperty().bind(absSettingsDisabled);
      this.model.absCalibrationDropDownProperty().disableProperty().bind(absSettingsDisabled);
      this.model.absBreakDiscSizeFrontDropDownProperty().disableProperty().bind(absSettingsDisabled);
      this.model.absBreakBaseFrontDropDownProperty().disableProperty().bind(absSettingsDisabled);
   }

   private void clearValues() {
      this.getWrapper().frontWheelCircumferenceProperty().setValue(0.0);
      this.getWrapper().frontBrakeDiscCalliperProperty().setValue((String)null);
      this.getWrapper().frontBrakeDiscDiameterProperty().setValue(0);
      this.getWrapper().absCalibrationProperty().setValue((String)null);
      this.getWrapper().brakeHoseLengthFromCaliperProperty().setValue(null);
      this.getWrapper().brakeHoseLengthFromMasterCylinderProperty().setValue(null);
   }

   private void bindAbsCalibration() {
      this.getWrapper().rearWheelCircumferenceOemProperty().addListener((observable, oldValue, newValue) -> this.recomputeAvailableFrontWheelSizes());
      this.absConfigDataProperty().addListener((observable, oldValue, newValue) -> this.recomputeAvailableFrontWheelSizes());
      this.getWrapper().bikeCategoryProperty().addListener((observable, oldValue, newValue) -> this.recomputeAvailableFrontWheelSizes());
      this.availableFrontWheelSizes.addListener((InvalidationListener)c -> this.recomputeAvailableCalibrations());
      this.availableFrontWheelSizes.addListener((ListChangeListener<WheelCircumferenceFrontRange>)c -> this.evaluateAbsMayBeBuiltIn());
      this.productionContainerProperty().addListener((obs, ov, nv) -> this.evaluateAbsMayBeBuiltIn());
      this.getWrapper().bikeCategoryProperty().addListener((obs, ov, nv) -> this.evaluateAbsMayBeBuiltIn());
      this.getWrapper().absBuiltInProperty().addListener((obs, ov, nv) -> this.evaluateAbsMayBeBuiltIn());
      this.limitedViewActive.addListener((obs, ov, nv) -> this.evaluateAbsMayBeBuiltIn());
      this.getWrapper().frontWheelCircumferenceProperty().addListener((observable, oldValue, newValue) -> this.recomputeAvailableCalibrations());
      this.model.absCalibrationDropDownProperty().setItemTranslator(this.configurationDetailsI18n::translateAbsCalibrationType);
      this.model.absCalibrationDropDownProperty().valueProperty().bindBidirectional(this.getWrapper().absCalibrationProperty());
      ListenerHandle.<String>createReadableFor(
            this.model.absCalibrationDropDownProperty().valueProperty(), calibrationTypeName -> this.recomputeMaximumBrakeHoseTotalLength()
         )
         .readAndSubscribe();
      ListenerHandle.<String>createReadableFor(
            this.model.absCalibrationDropDownProperty().valueProperty(), calibrationTypeName -> this.recomputeBrakeHoseLengthRanges()
         )
         .readAndSubscribe();
      this.availableCalibrations.addListener((ListChangeListener<CalibrationType>)c -> this.recomputeBrakeHoseLengthRanges());
      this.addListenerForFilteredItems(this.availableCalibrations, this.model.absCalibrationDropDownProperty(), CalibrationType::getValue);
   }

   private void recomputeMaximumBrakeHoseTotalLength() {
      String calibrationType = this.model.absCalibrationDropDownProperty().valueProperty().getValue();
      if ("CARGOLT".equalsIgnoreCase(calibrationType)) {
         this.maximumBrakeHoseTotalLength.set(1050);
      } else {
         this.maximumBrakeHoseTotalLength.set(3100);
      }
   }

   private void recomputeBrakeHoseLengthRanges() {
      CalibrationType calibrationType = this.getCalibrationType(this.model.absCalibrationDropDownProperty().valueProperty().getValue());
      IntegerSpinnerValueFactory brakeHoseLengthFromCaliperValueFactory = this.model.getBrakeHoseLengthFromCaliperValueFactory();
      IntegerSpinnerValueFactory brakeHoseLengthFromMasterCylinderValueFactory = this.model.getBrakeHoseLengthFromMasterCylinderValueFactory();
      if (calibrationType != null && !this.calibrationTypeLimitsInvalid(calibrationType)) {
         brakeHoseLengthFromCaliperValueFactory.setMin(calibrationType.getFrontBrakeHoseLengthControlUnitWheelCaliper().getMin());
         brakeHoseLengthFromCaliperValueFactory.setMax(calibrationType.getFrontBrakeHoseLengthControlUnitWheelCaliper().getMax());
         brakeHoseLengthFromMasterCylinderValueFactory.setMin(calibrationType.getFrontBrakeHoseLengthMasterCylinderControlUnit().getMin());
         brakeHoseLengthFromMasterCylinderValueFactory.setMax(calibrationType.getFrontBrakeHoseLengthMasterCylinderControlUnit().getMax());
      } else {
         brakeHoseLengthFromCaliperValueFactory.setMin(100);
         brakeHoseLengthFromCaliperValueFactory.setMax(700);
         brakeHoseLengthFromMasterCylinderValueFactory.setMin(1500);
         brakeHoseLengthFromMasterCylinderValueFactory.setMax(3000);
      }
   }

   private boolean calibrationTypeLimitsInvalid(CalibrationType calibrationType) {
      FrontBrakeHoseLengthControlUnitWheelCaliper frontBrakeHoseLengthControlUnitWheelCaliper = calibrationType.getFrontBrakeHoseLengthControlUnitWheelCaliper();
      FrontBrakeHoseLengthMasterCylinderControlUnit frontBrakeHoseLengthMasterCylinderControlUnit = calibrationType.getFrontBrakeHoseLengthMasterCylinderControlUnit();
      return frontBrakeHoseLengthControlUnitWheelCaliper == null
         || frontBrakeHoseLengthMasterCylinderControlUnit == null
         || frontBrakeHoseLengthControlUnitWheelCaliper.getMin() <= 0
         || frontBrakeHoseLengthControlUnitWheelCaliper.getMax() <= 0
         || frontBrakeHoseLengthMasterCylinderControlUnit.getMin() <= 0
         || frontBrakeHoseLengthMasterCylinderControlUnit.getMax() <= 0;
   }

   @Nullable
   private CalibrationType getCalibrationType(@Nullable String calibrationTypeName) {
      CalibrationType selectedCalibration;
      if (calibrationTypeName == null) {
         selectedCalibration = null;
      } else {
         selectedCalibration = this.availableCalibrations
            .stream()
            .filter(calibrationType -> calibrationTypeName.equals(calibrationType.getValue()))
            .findAny()
            .orElse(null);
      }

      return selectedCalibration;
   }

   public void bindAbsBrakeBaseFront() {
      this.availableCalibrations.addListener((InvalidationListener)observable -> this.recomputeAvailableFrontBrakeDiskCalipers());
      this.model
         .absCalibrationDropDownProperty()
         .valueProperty()
         .addListener((observable, oldValue, newValue) -> this.recomputeAvailableFrontBrakeDiskCalipers());
      this.model.absBreakBaseFrontDropDownProperty().valueProperty().bindBidirectional(this.getWrapper().frontBrakeDiscCalliperProperty());
      this.model.absBreakBaseFrontDropDownProperty().setItemTranslator(this.configurationDetailsI18n::translateAbsFrontBrakeDiscCaliper);
      this.addListenerForFilteredItems(this.availableFrontBrakeDiskCalipers, this.model.absBreakBaseFrontDropDownProperty(), FrontBrakeDiskCaliper::getValue);
   }

   public void bindAbsDiscSizeFront() {
      this.availableFrontBrakeDiskCalipers.addListener((InvalidationListener)observable -> this.recomputeAvailableBrakeDiskSizes());
      this.model.absBreakBaseFrontDropDownProperty().valueProperty().addListener((observable, oldValue, newValue) -> this.recomputeAvailableBrakeDiskSizes());
      Bindings.bindBidirectional(this.getModel().absBreakDiscSizeFrontDropDownProperty().valueProperty(), this.getWrapper().frontBrakeDiscDiameterProperty());
      this.addListenerForFilteredItems(
         this.availableBrakeDiskSizes, this.model.absBreakDiscSizeFrontDropDownProperty(), diskSize -> Ints.tryParse(diskSize.getValue())
      );
      this.model
         .absBreakDiscSizeFrontDropDownProperty()
         .setItemTranslator(
            value -> Bindings.createStringBinding(
               () -> value != null && value != 0 ? value + " " + this.unitSystem.getUnitTranslations().millimeter().get() : "",
               this.unitSystem.getUnitTranslations().millimeter()
            )
         );
   }

   public void bindBrakeHoseLengths() {
      this.model.getBrakeHoseLengthFromCaliperProperty().valueProperty().bindBidirectional(this.getWrapper().brakeHoseLengthFromCaliperProperty());
      this.model
         .getBrakeHoseLengthFromMasterCylinderProperty()
         .valueProperty()
         .bindBidirectional(this.getWrapper().brakeHoseLengthFromMasterCylinderProperty());
      BooleanBinding brakeHoseLengthsShouldBeSet = this.getWrapper()
         .absCalibrationProperty()
         .isEqualToIgnoreCase("CARGOLJ")
         .or(this.getWrapper().absCalibrationProperty().isEqualToIgnoreCase("CARGOLT"));
      BooleanBinding absSettingsDisabled = this.getWrapper().absBuiltInProperty().not().or(this.absConfigDataProperty().isNull()).or(this.limitedViewActive);
      BooleanBinding brakeHoseLengthsDisabled = brakeHoseLengthsShouldBeSet.not().or(absSettingsDisabled);
      this.model.getBrakeHoseLengthFromCaliperProperty().disableProperty().bind(brakeHoseLengthsDisabled);
      this.model.getBrakeHoseLengthFromMasterCylinderProperty().disableProperty().bind(brakeHoseLengthsDisabled);
      this.getWrapper().absCalibrationProperty().addListener(new WeakReadableListenerRunnable<>(this.brakeHoseLengthClearer));
      this.getWrapper().absBuiltInProperty().addListener(new WeakReadableListenerRunnable<>(this.brakeHoseLengthClearer));
      this.getWrapper().brakeHoseLengthFromCaliperProperty().addListener(new WeakReadableListenerRunnable<>(this.brakeHoseLengthClearer));
      this.getWrapper().brakeHoseLengthFromMasterCylinderProperty().addListener(new WeakReadableListenerRunnable<>(this.brakeHoseLengthClearer));
   }

   public AbsConfigData getAbsConfigData() {
      return this.absConfigDataProperty().get();
   }

   public ObjectProperty<AbsConfigData> absConfigDataProperty() {
      return this.absConfigData;
   }

   public void setAbsConfigData(AbsConfigData absConfigData) {
      this.absConfigDataProperty().set(absConfigData);
   }

   public AbsTileViewModel getModel() {
      return this.model;
   }

   public interface Factory {
      AbsController get(AbsTileViewModel model);
   }
}
