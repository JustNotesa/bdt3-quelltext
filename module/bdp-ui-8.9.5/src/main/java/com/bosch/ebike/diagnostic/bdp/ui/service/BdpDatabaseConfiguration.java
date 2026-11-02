package com.bosch.ebike.diagnostic.bdp.ui.service;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.ChildObject;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.DatabaseObject;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.AssistModeData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.BrandData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationFolderData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationSetData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ItemNumber;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.BrandData.BrandDeletion;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationData.ConfigurationDeletion;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationFolderData.ConfigurationFolderDeletion;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationSetData.ConfigurationSetDeletion;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.manufacturelog.LogEntry;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.manufacturelog.ManufactureComponent;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.manufacturelog.ManufactureConfiguration;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.manufacturelog.ManufactureData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.AssistMode;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.AssistModeReference;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.Bootloader;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.Compatibility;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.DescriptionI18n;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.Firmware;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.Gear;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.NameI18n;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.Product;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.ProductionContainerData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.ProductionContainerFile;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.SpeedRegion;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.AbsConfigData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.BrakeDiskFront;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.CalibrationType;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.Category;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.FrontBrakeDiskCaliper;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.FrontBrakeHoseLengthControlUnitWheelCaliper;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.FrontBrakeHoseLengthMasterCylinderControlUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.SystemType;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.WheelCircumferenceFrontRange;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.WheelCircumferenceRearRange;
import com.bosch.ebike.diagnostic.domain.persistence.database.DatabaseConfiguration;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/service/BdpDatabaseConfiguration;",
         "Lcom/bosch/ebike/diagnostic/domain/persistence/database/DatabaseConfiguration;",
         "()V",
         "bdp-ui"
   }
)
public final class BdpDatabaseConfiguration extends DatabaseConfiguration {
   @NotNull
   public static final BdpDatabaseConfiguration INSTANCE = new BdpDatabaseConfiguration();

   private BdpDatabaseConfiguration() {
      super(dbChildClasses(), dbNonChildClasses(), deletionTrackedClasses());
   }

   // Die drei Listen stehen in eigenen statischen Methoden, weil super() die erste Anweisung
   // des Konstruktors sein muss (Bytecode: drei CollectionsKt.listOf-Aufrufe vor dem super-Aufruf).
   private static List<Class<? extends ChildObject>> dbChildClasses() {
      Class[] childObjectClasses = new Class[]{ConfigurationSetData.class, ConfigurationData.class, ConfigurationFolderData.class};
      return (List<Class<? extends ChildObject>>)(List<?>)CollectionsKt.listOf(childObjectClasses);
   }

   private static List<Class<? extends DatabaseObject>> dbNonChildClasses() {
      Class[] databaseObjectClasses = new Class[]{
         BrandData.class,
         BrandDeletion.class,
         ConfigurationSetDeletion.class,
         ConfigurationDeletion.class,
         ConfigurationFolderDeletion.class,
         ProductionContainerData.class,
         AssistMode.class,
         AssistModeReference.class,
         Compatibility.class,
         Gear.class,
         Product.class,
         SpeedRegion.class,
         Bootloader.class,
         Firmware.class,
         DescriptionI18n.class,
         NameI18n.class,
         ProductionContainerFile.class,
         AbsConfigData.class,
         BrakeDiskFront.class,
         CalibrationType.class,
         Category.class,
         FrontBrakeDiskCaliper.class,
         SystemType.class,
         WheelCircumferenceFrontRange.class,
         WheelCircumferenceRearRange.class,
         ItemNumber.class,
         AssistModeData.class,
         FrontBrakeHoseLengthControlUnitWheelCaliper.class,
         FrontBrakeHoseLengthMasterCylinderControlUnit.class,
         LogEntry.class,
         ManufactureComponent.class,
         ManufactureData.class,
         ManufactureConfiguration.class
      };
      return (List<Class<? extends DatabaseObject>>)(List<?>)CollectionsKt.listOf(databaseObjectClasses);
   }

   private static List<Class<? extends DatabaseObject>> deletionTrackedClasses() {
      Class[] deletionTrackedObjectClasses = new Class[]{BrandData.class, ConfigurationSetData.class, ConfigurationData.class, ConfigurationFolderData.class};
      return (List<Class<? extends DatabaseObject>>)(List<?>)CollectionsKt.listOf(deletionTrackedObjectClasses);
   }
}
