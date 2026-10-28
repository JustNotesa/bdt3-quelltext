package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.system;

import com.bosch.ebike.bes3.messagebus.TimeFormatEnumType.TimeFormatEnum;
import com.bosch.ebike.bes3.messagebus.UnitEnumType.UnitEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.EConnectModuleReadiness;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.dropdown.BdDropDownProperty;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.property.BdLabelProperty;
import com.bosch.ebike.diagnostic.base.ui.style.BdBackgroundType;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SystemLanguage;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.overview.tileoverview.TileOverviewViewTexts;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.MultiUserGroupConfigurationTileViewModel;
import com.google.inject.Inject;
import javafx.beans.binding.Bindings;

public class SystemTileViewModel extends MultiUserGroupConfigurationTileViewModel implements BdViewModel {
   private final SystemTileViewTexts textProperties;
   private final TileOverviewViewTexts tileOverviewViewTexts;
   private final BdDropDownProperty<SystemLanguage> languageDropDownProperty = new BdDropDownProperty<>();
   private final BdDropDownProperty<TimeFormatEnum> timeFormatDropDownProperty = new BdDropDownProperty<>();
   private final BdDropDownProperty<UnitEnum> unitOfMeasureDropDownProperty = new BdDropDownProperty<>();
   private final BdDropDownProperty<EConnectModuleReadiness> connectModuleReadinessDropDownProperty = new BdDropDownProperty<>();
   private final BdDropDownProperty<Boolean> rangeExtenderReadinessDropDownProperty = new BdDropDownProperty<>();
   private final BdLabelProperty mandatoryFieldLabelProperty = new BdLabelProperty();

   @Inject
   public SystemTileViewModel(BdPropertiesFactory propertiesFactory) {
      this.textProperties = propertiesFactory.createTextProperties(SystemTileViewTexts.class);
      this.tileOverviewViewTexts = propertiesFactory.createTextProperties(TileOverviewViewTexts.class);
      this.bindTexts();
      this.initialize();
   }

   private void initialize() {
      this.languageDropDownProperty.backgroundTypeProperty().set(BdBackgroundType.SECONDARY);
      this.timeFormatDropDownProperty.backgroundTypeProperty().set(BdBackgroundType.SECONDARY);
      this.unitOfMeasureDropDownProperty.backgroundTypeProperty().set(BdBackgroundType.SECONDARY);
      this.connectModuleReadinessDropDownProperty.backgroundTypeProperty().set(BdBackgroundType.SECONDARY);
      this.rangeExtenderReadinessDropDownProperty.backgroundTypeProperty().set(BdBackgroundType.SECONDARY);
   }

   private void bindTexts() {
      this.languageDropDownProperty
         .labelTextProperty()
         .bind(
            Bindings.createStringBinding(
               () -> this.isIbdModeProperty().get() ? this.textProperties.systemLanguage().get() : this.textProperties.languageSelectionHeading().get(),
               this.isIbdModeProperty()
            )
         );
      this.timeFormatDropDownProperty
         .labelTextProperty()
         .bind(
            Bindings.createStringBinding(
               () -> this.isIbdModeProperty().get() ? this.textProperties.timeFormat().get() : this.textProperties.timeFormatSelectionHeading().get(),
               this.isIbdModeProperty()
            )
         );
      this.unitOfMeasureDropDownProperty
         .labelTextProperty()
         .bind(
            Bindings.createStringBinding(
               () -> this.isIbdModeProperty().get()
                  ? this.textProperties.unitOfMeasurementForLength().get()
                  : this.textProperties.unitOfMeasureSelectionHeading().get(),
               this.isIbdModeProperty()
            )
         );
      this.connectModuleReadinessDropDownProperty.labelTextProperty().bind(this.textProperties.connectModuleHeading());
      this.rangeExtenderReadinessDropDownProperty.labelTextProperty().bind(this.textProperties.rangeExtenderHeading());
      this.mandatoryFieldLabelProperty.textProperty().bind(this.tileOverviewViewTexts.mandatoryFieldsMessage());
      this.mandatoryFieldLabelProperty.visibleProperty().bind(this.isIbdModeProperty().not());
   }

   public BdDropDownProperty<SystemLanguage> languageDropDownProperty() {
      return this.languageDropDownProperty;
   }

   public BdDropDownProperty<TimeFormatEnum> timeFormatDropDownProperty() {
      return this.timeFormatDropDownProperty;
   }

   public BdDropDownProperty<UnitEnum> unitOfMeasureDropDownProperty() {
      return this.unitOfMeasureDropDownProperty;
   }

   public BdDropDownProperty<EConnectModuleReadiness> connectModuleReadinessDropDownProperty() {
      return this.connectModuleReadinessDropDownProperty;
   }

   public BdDropDownProperty<Boolean> rangeExtenderReadinessDropDownProperty() {
      return this.rangeExtenderReadinessDropDownProperty;
   }

   public BdLabelProperty mandatoryFieldLabelProperty() {
      return this.mandatoryFieldLabelProperty;
   }

   public SystemTileViewTexts getTextProperties() {
      return this.textProperties;
   }
}
