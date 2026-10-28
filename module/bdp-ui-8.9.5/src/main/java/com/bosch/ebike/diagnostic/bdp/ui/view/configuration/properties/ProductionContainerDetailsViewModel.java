package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.properties;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.Bootloader;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.Firmware;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.FirmwareLike;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.ProductionContainerData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.AbsConfigData;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.details.BdDetail;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.details.BdDetailsViewProperty;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.details.BdDetailsView.DetailBundle;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties.TxtProperties;
import com.google.common.base.Strings;
import com.vdurmont.semver4j.Semver;
import java.sql.Timestamp;
import java.util.Comparator;
import java.util.Map;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.ObservableList;
import javax.annotation.Nullable;
import javax.inject.Inject;

public class ProductionContainerDetailsViewModel implements BdViewModel {
   @Inject
   private BdPropertiesFactory propertiesFactory;
   private ProductionContainerDetailsViewTexts textProperties;
   private TxtProperties sharedProperties;
   private final StringProperty brandNameProperty = new SimpleStringProperty();
   private final StringProperty releaseSetNameProperty = new SimpleStringProperty();
   private final BdDetail<Long> releaseSetIdDetail = new BdDetail<>();
   private final BdDetail<Semver> minimumBdpVersionDetail = new BdDetail<>();
   private final BdDetail<Timestamp> releaseSetCreatedAtDetail = new BdDetail<>();
   private final BdDetail<String> absConfigVersionDetail = new BdDetail<>();
   private final BdDetailsViewProperty headerDetailsViewProperty = new BdDetailsViewProperty();
   private final BdDetailsViewProperty detailsViewProperty = new BdDetailsViewProperty();
   private final ObjectProperty<Runnable> closeActionProperty = new SimpleObjectProperty<>();
   protected Map<String, StringBinding> prefixToName;

   public StringProperty brandNameProperty() {
      return this.brandNameProperty;
   }

   public StringProperty releaseSetNameProperty() {
      return this.releaseSetNameProperty;
   }

   public BdDetailsViewProperty getHeaderDetailsViewProperty() {
      return this.headerDetailsViewProperty;
   }

   public BdDetailsViewProperty detailsViewProperty() {
      return this.detailsViewProperty;
   }

   public ObjectProperty<Runnable> closeActionProperty() {
      return this.closeActionProperty;
   }

   @Override
   public void init() {
      this.textProperties = this.propertiesFactory.createTextProperties(ProductionContainerDetailsViewTexts.class);
      this.sharedProperties = this.propertiesFactory.createTextProperties(TxtProperties.class);
      this.prefixToName = Map.of(
         "BRC",
         this.sharedProperties.remoteControl(),
         "BDU",
         this.sharedProperties.driveUnit(),
         "BBP",
         this.sharedProperties.battery(),
         "BHU",
         this.sharedProperties.display(),
         "BAS",
         this.sharedProperties.antiLockBrakeSystem(),
         "BCM",
         this.sharedProperties.connectModule()
      );
      this.initDetailsView();
   }

   protected void initDetailsView() {
      DetailBundle headerBundle = new DetailBundle();
      this.releaseSetIdDetail.keyProperty().bind(this.textProperties.releaseSetId());
      this.releaseSetIdDetail.setDisplayValue("-");
      headerBundle.getDetailList().add(this.releaseSetIdDetail);
      this.minimumBdpVersionDetail.keyProperty().bind(this.textProperties.minimumBdpVersion());
      this.minimumBdpVersionDetail.setDisplayValue("-");
      headerBundle.getDetailList().add(this.minimumBdpVersionDetail);
      this.releaseSetCreatedAtDetail.keyProperty().bind(this.textProperties.releaseSetCreatedAt());
      this.releaseSetCreatedAtDetail.setDisplayValue("-");
      headerBundle.getDetailList().add(this.releaseSetCreatedAtDetail);
      this.absConfigVersionDetail.keyProperty().bind(this.textProperties.absVersion());
      this.absConfigVersionDetail.setDisplayValue("-");
      headerBundle.getDetailList().add(this.absConfigVersionDetail);
      this.headerDetailsViewProperty.detailBundles().add(headerBundle);
   }

   public void setDetails(ProductionContainerData data, @Nullable AbsConfigData absConfig) {
      this.brandNameProperty.set(data.getContainerBrandName());
      this.releaseSetNameProperty.set(data.getReleaseSetName());
      this.releaseSetIdDetail.setDisplayValue(data.getReleaseSetId());
      this.minimumBdpVersionDetail.setDisplayValue(data.getMinimumBdpVersion());
      this.releaseSetCreatedAtDetail.setDisplayValue(data.getReleaseSetCreatedAt());
      data.getSoftware()
         .getFirmware()
         .stream()
         .sorted(Comparator.comparing(Firmware::getProductCode, String.CASE_INSENSITIVE_ORDER))
         .map(it -> this.addComponentDetails(ProductionContainerDetailsViewModel.FirmwareType.APPLICATION, it))
         .forEach(this.detailsViewProperty.detailBundles()::add);
      data.getSoftware()
         .getBootloader()
         .stream()
         .sorted(Comparator.comparing(Bootloader::getProductCode, String.CASE_INSENSITIVE_ORDER))
         .map(it -> this.addComponentDetails(ProductionContainerDetailsViewModel.FirmwareType.BOOTLOADER, it))
         .forEach(this.detailsViewProperty.detailBundles()::add);
      String absConfigVersion = absConfig == null ? null : absConfig.getVersion();
      if (Strings.isNullOrEmpty(absConfigVersion)) {
         this.absConfigVersionDetail.displayValueProperty().bind(this.sharedProperties.notAvailable());
      } else {
         this.absConfigVersionDetail.setDisplayValue(absConfigVersion);
      }
   }

   protected StringBinding getName(String productCode) {
      return productCode != null && productCode.length() >= 3
         ? this.prefixToName.getOrDefault(productCode.substring(0, 3), this.sharedProperties.unknown())
         : this.sharedProperties.unknown();
   }

   protected DetailBundle addComponentDetails(ProductionContainerDetailsViewModel.FirmwareType type, FirmwareLike firmware) {
      DetailBundle componentBundle = new DetailBundle();
      componentBundle.headingProperty().bind(this.getName(firmware.getProductCode()));
      ObservableList<BdDetail<?>> details = componentBundle.getDetailList();
      details.add(new BdDetail<>(this.textProperties.productCode(), firmware.getProductCode(), firmware.getProductCode()));
      details.add(
         new BdDetail<>(
            type == ProductionContainerDetailsViewModel.FirmwareType.APPLICATION
               ? this.textProperties.softwareVersion()
               : this.textProperties.bootloaderVersion(),
            firmware.getSoftwareVersion(),
            firmware.getSoftwareVersion()
         )
      );
      details.add(new BdDetail<>(this.textProperties.hardwareSoftwareVersion(), firmware.getHardwareSoftwareVersion(), firmware.getHardwareSoftwareVersion()));
      details.add(
         new BdDetail<>(
            this.textProperties.isSample(),
            firmware.getIsSample(),
            Boolean.TRUE.equals(firmware.getIsSample()) ? this.sharedProperties.yes() : this.sharedProperties.no()
         )
      );
      details.add(
         new BdDetail<>(
            type == ProductionContainerDetailsViewModel.FirmwareType.APPLICATION
               ? this.textProperties.minimumRequiredOemSoftwareVersion()
               : this.textProperties.minimumRequiredOemBootloaderVersion(),
            firmware.getMinimumRequiredOemSoftwareVersion(),
            firmware.getMinimumRequiredOemSoftwareVersion()
         )
      );
      if (!"prod".equalsIgnoreCase(firmware.getPki())) {
         details.add(new BdDetail<>(this.textProperties.pki(), firmware.getPki(), firmware.getPki()));
      }

      return componentBundle;
   }

   enum FirmwareType {
      APPLICATION,
      BOOTLOADER;
   }
}
