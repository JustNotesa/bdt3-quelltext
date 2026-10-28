package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.details;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.ProductionContainerData;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.details.BdDetailsView;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.details.BdDetailsView.DetailBundle;
import com.bosch.ebike.diagnostic.bdp.ui.data.ConfigurationDetailsI18n;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationDetails;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.AbsBuiltIn;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.AbsCalibration;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.ArticleNumber;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.BikeCategory;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.Brand;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.ConnectModuleReadiness;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.DisplayLanguage;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.FrontBrakeDiscCalliper;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.FrontBrakeDiscDiameter;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.FrontWheelCircumference;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.GearshiftType;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.HighPowerPortStatus;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.LengthUnit;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.LightPower;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.LightStatus;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.LowPowerPortStatus;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.MaxGearRatio;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.MaxSpeed;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.MultiPurposePortStatus;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.NumberOfBleDevices;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.ProductLine;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.ProductionSite;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.RangeExtenderReadiness;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.RearWheelCircumferenceOem;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.ReleaseSet;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.SecondSpeedSource;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.SpeedSource;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.TimeFormat;
import java.net.URL;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.value.ChangeListener;
import javafx.collections.FXCollections;

public class ConfigurationDetailsView extends BdDetailsView {
   private final ObjectProperty<ConfigurationDetailsView.Variant> variantProperty = new SimpleObjectProperty<>();
   private ConfigurationDetailsI18n configurationDetailsWrapper;

   public ObjectProperty<ConfigurationDetailsView.Variant> variantPropertyProperty() {
      return this.variantProperty;
   }

   public void setVariant(ConfigurationDetailsView.Variant variant) {
      this.variantProperty.set(variant);
   }

   public ConfigurationDetailsView.Variant getVariant() {
      return this.variantProperty.get();
   }

   public void setConfigurationDetails(ConfigurationDetails configurationDetails) {
      this.configurationDetailsWrapper.setData(configurationDetails);
   }

   protected ConfigurationDetails getConfigurationDetails() {
      return this.configurationDetailsWrapper.getData();
   }

   public void initInPlaceOfDI(ConfigurationDetailsI18n configurationDetailsI18n) {
      this.configurationDetailsWrapper = configurationDetailsI18n;
   }

   public void setProductionContainerData(ProductionContainerData productionContainerData) {
      this.configurationDetailsWrapper.setProductionContainerData(productionContainerData);
   }

   protected ProductionContainerData getProductionContainerData() {
      return this.configurationDetailsWrapper.getProductionContainerData();
   }

   public ConfigurationDetailsView() {
      URL stylesheetURL = this.getClass()
         .getResource("/" + this.getClass().getPackageName().replace('.', '/') + "/" + this.getClass().getSimpleName() + ".css");
      String stylesheet = stylesheetURL.toExternalForm();
      this.getStylesheets().add(stylesheet);
      this.variantProperty.addListener(this.createVariantListener());
   }

   private void addDetail(DetailBundle detailBundle, Detail<?> detail) {
      detailBundle.getDetailList().add(this.configurationDetailsWrapper.getDetail(detail));
   }

   private ChangeListener<ConfigurationDetailsView.Variant> createVariantListener() {
      return (obs, prev, variant) -> {
         DetailBundle detailBundle = new DetailBundle();
         switch (variant) {
            case PRODUCTION_OVERVIEW:
               this.addDetail(detailBundle, Brand.INSTANCE);
               this.addDetail(detailBundle, ReleaseSet.INSTANCE);
               this.addDetail(detailBundle, ArticleNumber.INSTANCE);
               this.addDetail(detailBundle, ProductLine.INSTANCE);
               this.addDetail(detailBundle, BikeCategory.INSTANCE);
               this.addDetail(detailBundle, GearshiftType.INSTANCE);
               this.addDetail(detailBundle, MaxSpeed.INSTANCE);
               this.addDetail(detailBundle, RearWheelCircumferenceOem.INSTANCE);
               this.addDetail(detailBundle, MaxGearRatio.INSTANCE);
               this.addDetail(detailBundle, ProductionSite.INSTANCE);
               this.addDetail(detailBundle, LightStatus.INSTANCE);
               this.addDetail(detailBundle, SpeedSource.INSTANCE);
               break;
            case CONFIGURATION_BROWSER:
               this.addDetail(detailBundle, MaxGearRatio.INSTANCE);
               this.addDetail(detailBundle, SpeedSource.INSTANCE);
               this.addDetail(detailBundle, LowPowerPortStatus.INSTANCE);
               this.addDetail(detailBundle, HighPowerPortStatus.INSTANCE);
               this.addDetail(detailBundle, MultiPurposePortStatus.INSTANCE);
               this.addDetail(detailBundle, ArticleNumber.INSTANCE);
               this.addDetail(detailBundle, ProductionSite.INSTANCE);
               this.addDetail(detailBundle, FrontWheelCircumference.INSTANCE);
               this.addDetail(detailBundle, RearWheelCircumferenceOem.INSTANCE);
               this.addDetail(detailBundle, FrontBrakeDiscDiameter.INSTANCE);
               this.addDetail(detailBundle, FrontBrakeDiscCalliper.INSTANCE);
               this.addDetail(detailBundle, LightStatus.INSTANCE);
               this.addDetail(detailBundle, LightPower.INSTANCE);
               this.addDetail(detailBundle, DisplayLanguage.INSTANCE);
               this.addDetail(detailBundle, TimeFormat.INSTANCE);
               this.addDetail(detailBundle, LengthUnit.INSTANCE);
               this.addDetail(detailBundle, AbsCalibration.INSTANCE);
               this.addDetail(detailBundle, SecondSpeedSource.INSTANCE);
               this.addDetail(detailBundle, AbsBuiltIn.INSTANCE);
               this.addDetail(detailBundle, ConnectModuleReadiness.INSTANCE);
               this.addDetail(detailBundle, RangeExtenderReadiness.INSTANCE);
               this.addDetail(detailBundle, NumberOfBleDevices.INSTANCE);
         }

         super.detailBundlesProperty().set(FXCollections.observableArrayList(detailBundle));
      };
   }

   public enum Variant {
      PRODUCTION_OVERVIEW,
      CONFIGURATION_BROWSER;
   }
}
