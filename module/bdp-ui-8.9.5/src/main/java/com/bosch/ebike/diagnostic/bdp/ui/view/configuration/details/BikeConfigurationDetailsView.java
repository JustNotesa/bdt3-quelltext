package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.details;

import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.style.BdFormatter;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.details.BdDetailsView;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.details.BdDetailsView.DetailBundle;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.KmhMphUnitSystemWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.BikeCategory;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.GearshiftType;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.HighPowerPortConfigurableIbd;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.LightConfigurableIbd;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.LowPowerPortConfigurableIbd;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.MaxGearRatio;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.MaxSpeed;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.MultiPurposePortConfigurableIbd;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.OemBikeId;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.ProductLine;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.RearWheelCircumferenceOem;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.SecondSpeedSource;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.SpeedSource;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.StartupAssistModeConfigurableIbd;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.WalkAssistanceConfigurableIbd;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.value.ChangeListener;
import javafx.collections.FXCollections;

public class BikeConfigurationDetailsView extends BdDetailsView {
   private final ObjectProperty<BikeConfigurationDetailsView.Variant> variantProperty = new SimpleObjectProperty<>();
   private BikeConfigurationDetailsI18n configurationDetailsWrapper;

   public ObjectProperty<BikeConfigurationDetailsView.Variant> variantPropertyProperty() {
      return this.variantProperty;
   }

   public void setVariant(BikeConfigurationDetailsView.Variant variant) {
      this.variantProperty.set(variant);
   }

   public BikeConfigurationDetailsView.Variant getVariant() {
      return this.variantProperty.get();
   }

   public BikeConfigurationDetailsView() {
      this.variantProperty.addListener(this.createVariantListener());
   }

   public void initInPlaceOfDI(LanguageWrapper language, BdPropertiesFactory propertiesFactory, KmhMphUnitSystemWrapper kmUnitSystem, BdFormatter formatter) {
      this.configurationDetailsWrapper = new BikeConfigurationDetailsI18n(language, propertiesFactory, kmUnitSystem, formatter);
   }

   public void setConfigurationDetails(BikeConfigurationDetails configurationDetails) {
      this.configurationDetailsWrapper.setData(configurationDetails);
   }

   protected BikeConfigurationDetails getConfigurationDetails() {
      return this.configurationDetailsWrapper.getData();
   }

   private void addDetail(DetailBundle detailBundle, Detail<?> detail) {
      detailBundle.getDetailList().add(this.configurationDetailsWrapper.getDetail(detail));
   }

   public void setSecondSpeedSourceVisible(boolean show) {
      this.configurationDetailsWrapper.getDetail(SecondSpeedSource.INSTANCE).setVisible(show);
      this.configurationDetailsWrapper.getDetail(SecondSpeedSource.INSTANCE).setManaged(show);
   }

   private ChangeListener<BikeConfigurationDetailsView.Variant> createVariantListener() {
      return (obs, prev, variant) -> {
         DetailBundle detailBundle = new DetailBundle();
         switch (variant) {
            case MANUFACTURER_CONFIGURATION:
               this.addDetail(detailBundle, OemBikeId.INSTANCE);
               this.addDetail(detailBundle, ProductLine.INSTANCE);
               this.addDetail(detailBundle, BikeCategory.INSTANCE);
               this.addDetail(detailBundle, GearshiftType.INSTANCE);
               this.addDetail(detailBundle, MaxSpeed.INSTANCE);
               this.addDetail(detailBundle, RearWheelCircumferenceOem.INSTANCE);
               this.addDetail(detailBundle, MaxGearRatio.INSTANCE);
               this.addDetail(detailBundle, SpeedSource.INSTANCE);
               this.addDetail(detailBundle, SecondSpeedSource.INSTANCE);
               this.addDetail(detailBundle, LowPowerPortConfigurableIbd.INSTANCE);
               this.addDetail(detailBundle, HighPowerPortConfigurableIbd.INSTANCE);
               this.addDetail(detailBundle, MultiPurposePortConfigurableIbd.INSTANCE);
               this.addDetail(detailBundle, LightConfigurableIbd.INSTANCE);
               this.addDetail(detailBundle, WalkAssistanceConfigurableIbd.INSTANCE);
               this.addDetail(detailBundle, StartupAssistModeConfigurableIbd.INSTANCE);
            default:
               super.detailBundlesProperty().set(FXCollections.observableArrayList(detailBundle));
         }
      };
   }

   public enum Variant {
      MANUFACTURER_CONFIGURATION;
   }
}
