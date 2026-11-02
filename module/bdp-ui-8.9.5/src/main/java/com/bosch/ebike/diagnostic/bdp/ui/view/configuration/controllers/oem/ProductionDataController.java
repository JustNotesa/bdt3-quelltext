package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.oem;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.BikeProductionData;
import com.bosch.ebike.diagnostic.base.ui.control.labeltext.BdLabelTextProperty;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.util.BindingUtils;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.ibd.common.CommonTileViewTexts;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.production.data.ProductionDataTileViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.system.SystemTileViewTexts;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.google.common.base.Strings;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.BooleanExpression;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import org.jetbrains.annotations.Nullable;

public class ProductionDataController extends ConfigurationDetailsController {
   protected final SystemTileViewTexts systemTileViewTexts;
   protected final CommonTileViewTexts commonTileViewTexts;
   protected final ProductionDataTileViewModel model;
   protected final ObjectProperty<BikeProductionData> productionData = new SimpleObjectProperty<>();
   private String articleNumberFromBike = "";
   private final Bus bus;

   @Inject
   public ProductionDataController(@Assisted ProductionDataTileViewModel model, BdPropertiesFactory propertiesFactory, Bus bus) {
      this.model = model;
      this.systemTileViewTexts = propertiesFactory.createTextProperties(SystemTileViewTexts.class);
      this.commonTileViewTexts = propertiesFactory.createTextProperties(CommonTileViewTexts.class);
      this.bus = bus;
   }

   @Override
   protected List<ConfigurationDetailsController> getChildren() {
      return List.of();
   }

   @Override
   protected void initBindings() {
      super.initBindings();
      this.bindIsValid();
      this.productionData.addListener((observable, oldValue, newValue) -> this.loadProductionData(newValue));
      this.loadProductionData(this.productionData.get());
   }

   private void bindIsValid() {
      BooleanExpression bikeIdValidation = this.addInvalidInputListener(
         this.model.eBikeIdLabelTextProperty(),
         Map.of(
            this.isBikeIdValidLength(),
            BindingUtils.format(this.systemTileViewTexts.invalidLengthBikeId(), 1, 30),
            this.isOnlyOneByteChars(this.model.eBikeIdLabelTextProperty()),
            this.systemTileViewTexts.invalidCharacter()
         )
      );
      StringBinding valueTooLongText = BindingUtils.format(this.systemTileViewTexts.valueTooLong(), 30);
      BooleanExpression batteryLockValidation = this.addInvalidInputListener(
         this.model.batteryKeyLockNumberLabelTextProperty(),
         Map.of(
            this.isBatteryKeyLockNumberValidLength(),
            valueTooLongText,
            this.isOnlyOneByteChars(this.model.batteryKeyLockNumberLabelTextProperty()),
            this.systemTileViewTexts.invalidCharacter()
         )
      );
      BooleanExpression oemNoteValidation = this.addInvalidInputListener(
         this.model.oemNoteLabelTextProperty(),
         Map.of(
            this.isOemNoteValidLength(),
            valueTooLongText,
            this.isOnlyOneByteChars(this.model.oemNoteLabelTextProperty()),
            this.systemTileViewTexts.invalidCharacter()
         )
      );
      int articleNumberLengthLimit = 100;
      BooleanExpression articleNumberValidation = this.addInvalidInputListener(
         this.model.getArticleNumberValueProperty(),
         this.isArticleNumberLengthValid(articleNumberLengthLimit),
         BindingUtils.format(this.commonTileViewTexts.mustBeShorterThanOrEqual(), articleNumberLengthLimit)
      );
      this.selfIsValid.bind(BindingUtils.createAndBinding(List.of(bikeIdValidation, batteryLockValidation, oemNoteValidation, articleNumberValidation)));
   }

   private BooleanExpression isOnlyOneByteChars(BdLabelTextProperty bdLabelTextProperty) {
      return Bindings.createBooleanBinding(() -> {
         if (bdLabelTextProperty != null && bdLabelTextProperty.textProperty() != null && bdLabelTextProperty.textProperty().get() != null) {
            String value = bdLabelTextProperty.textProperty().get();
            return value.length() == value.getBytes(StandardCharsets.UTF_8).length;
         } else {
            return true;
         }
      }, bdLabelTextProperty.textProperty());
   }

   private BooleanExpression isBikeIdValidLength() {
      return Bindings.createBooleanBinding(() -> {
         String bikeId = this.model.eBikeIdLabelTextProperty().textProperty().get();
         return !Strings.isNullOrEmpty(bikeId) && this.bus.getConstraints(DriveUnit.INSTANCE.getDataPoints().getOemBikeId()).validate(bikeId);
      }, this.model.eBikeIdLabelTextProperty().textProperty());
   }

   private BooleanExpression isBatteryKeyLockNumberValidLength() {
      return Bindings.createBooleanBinding(() -> {
         String batteryKeyLockNumber = this.model.batteryKeyLockNumberLabelTextProperty().textProperty().get();
         return this.bus.getConstraints(DriveUnit.INSTANCE.getDataPoints().getBatteryKeyLockNumber()).validate(Strings.nullToEmpty(batteryKeyLockNumber));
      }, this.model.batteryKeyLockNumberLabelTextProperty().textProperty());
   }

   private BooleanExpression isOemNoteValidLength() {
      return Bindings.createBooleanBinding(() -> {
         String oemNote = this.model.oemNoteLabelTextProperty().textProperty().get();
         return this.bus.getConstraints(DriveUnit.INSTANCE.getDataPoints().getOemFreeTextField()).validate(Strings.nullToEmpty(oemNote));
      }, this.model.oemNoteLabelTextProperty().textProperty());
   }

   private BooleanExpression isArticleNumberLengthValid(int articleNumberLengthLimit) {
      return Bindings.createBooleanBinding(
         () -> Strings.nullToEmpty(this.model.getArticleNumberValueProperty().textProperty().get()).length() < articleNumberLengthLimit,
         this.model.getArticleNumberValueProperty().textProperty()
      );
   }

   private void loadProductionData(@Nullable BikeProductionData data) {
      if (data != null) {
         this.model.eBikeIdLabelTextProperty().textProperty().set(data.getBikeId());
         this.model.oemNoteLabelTextProperty().textProperty().set(data.getNote());
         this.model.batteryKeyLockNumberLabelTextProperty().textProperty().set(data.getBatteryKeyLockNumber());
         this.articleNumberFromBike = Strings.nullToEmpty(data.getOemBikeModelId());
         this.updateArticleNumberList(Collections.emptyList());
      } else {
         this.model.eBikeIdLabelTextProperty().textProperty().set("");
         this.model.oemNoteLabelTextProperty().textProperty().set("");
         this.model.batteryKeyLockNumberLabelTextProperty().textProperty().set("");
         this.model.getArticleNumberValueProperty().textProperty().set("");
      }
   }

   public ProductionDataTileViewModel getModel() {
      return this.model;
   }

   public BikeProductionData getProductionData() {
      return this.productionData.get();
   }

   public ObjectProperty<BikeProductionData> productionDataProperty() {
      return this.productionData;
   }

   public void setProductionData(BikeProductionData productionData) {
      this.productionData.set(productionData);
   }

   public void updateArticleNumberList(Collection<String> newArticleNumbers) {
      this.model.getArticleNumberItems().clear();
      ArrayList<String> result = new ArrayList<>();
      Optional.ofNullable(this.addArticleNumberFromBike()).ifPresent(result::add);
      result.addAll(this.addArticleNumbersFromConfiguration(newArticleNumbers));
      this.model.getArticleNumberItems().addAll(result);
   }

   private Collection<String> addArticleNumbersFromConfiguration(Collection<String> newArticleNumbers) {
      return newArticleNumbers.stream().filter(value -> !value.equals(this.articleNumberFromBike)).toList();
   }

   @Nullable
   private String addArticleNumberFromBike() {
      if (!Strings.isNullOrEmpty(this.articleNumberFromBike)) {
         this.model.getArticleNumberValueProperty().textProperty().set(this.articleNumberFromBike);
         return this.articleNumberFromBike;
      } else {
         return null;
      }
   }

   public interface Factory {
      ProductionDataController get(ProductionDataTileViewModel model);
   }
}
