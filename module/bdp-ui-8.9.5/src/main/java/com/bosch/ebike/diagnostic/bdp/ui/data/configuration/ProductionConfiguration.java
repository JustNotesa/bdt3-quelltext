package com.bosch.ebike.diagnostic.bdp.ui.data.configuration;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ProductionContainer.Methods.GetProductionContainerData;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationSetKt;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ItemNumber;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.ProductionContainerData;
import com.bosch.ebike.diagnostic.base.ui.control.table.BdTableRow.Cuttable;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.InvalidArgument;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import java.util.LinkedList;
import java.util.Objects;
import java.util.Set;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ProductionConfiguration implements Cuttable {
   private static final Logger LOGGER = LoggerFactory.getLogger(ProductionConfiguration.class);
   private FolderItem parent = null;
   private final ConfigurationDetails configurationDetails;
   private final BooleanProperty isCut = new SimpleBooleanProperty();
   private final BooleanProperty hasDuplicateItemNumber = new SimpleBooleanProperty(false);
   private final ObjectProperty<Boolean> excludedFromProduction = new SimpleObjectProperty<>();
   private final ObjectProperty<Boolean> visibleProperty = new SimpleObjectProperty<>();
   private final ObjectProperty<ProductionConfiguration.ContainerCompatibility> containerCompatibilityProperty = new SimpleObjectProperty<>();
   private final ObservableList<CompatibilityIssue> containerCompatibilityIssues = FXCollections.synchronizedObservableList(FXCollections.observableArrayList());

   public static Either<ErrorResult, ProductionContainerData> getProductionContainer(Bus bus, Long configurationSetId) {
      if (configurationSetId == null) {
         return Either.left(InvalidArgument.INSTANCE);
      } else {
         Long productionContainerId = bus.read(ConfigurationSetKt.GetConfigurationSet(configurationSetId).getDataPoints().getProductionContainer());
         if (productionContainerId == null) {
            LOGGER.error("Can't get container for configurationSet without container ID!");
            return Either.left(InvalidArgument.INSTANCE);
         } else {
            return bus.rpcSync(GetProductionContainerData.INSTANCE, productionContainerId);
         }
      }
   }

   public static Either<ErrorResult, ProductionContainerData> getProductionContainer(Bus bus, ConfigurationData curr) {
      Long parentId = curr.getParentId();
      if (parentId == null) {
         LOGGER.error("Can't get container for configuration without parent!");
         return Either.left(InvalidArgument.INSTANCE);
      } else {
         return getProductionContainer(bus, curr.getParentId());
      }
   }

   public static Either<ErrorResult, ProductionContainerData> getProductionContainer(Bus bus, ProductionConfiguration curr) {
      return getProductionContainer(bus, curr.getDetails());
   }

   public ProductionConfiguration(@NotNull ConfigurationDetails configurationDetails) {
      this.configurationDetails = configurationDetails;
   }

   public ProductionConfiguration(ProductionConfiguration other) {
      this.configurationDetails = other.configurationDetails;
   }

   public Set<ItemNumber> getAssignedItemNumbers() {
      return Objects.requireNonNullElseGet(this.configurationDetails.getItemNumbers(), Set::of);
   }

   public BooleanProperty hasDuplicateItemNumberProperty() {
      return this.hasDuplicateItemNumber;
   }

   public ObjectProperty<Boolean> excludedFromProduction() {
      return this.excludedFromProduction;
   }

   public Boolean isExcludedFromProduction() {
      return this.excludedFromProduction().get();
   }

   public void setExcludedFromProduction(Boolean value) {
      this.excludedFromProduction().set(value);
   }

   public ObjectProperty<Boolean> visibleProperty() {
      return this.visibleProperty;
   }

   public Boolean isVisible() {
      return this.visibleProperty().get();
   }

   public void setVisible(Boolean value) {
      this.visibleProperty().set(value);
   }

   public ObjectProperty<ProductionConfiguration.ContainerCompatibility> containerCompatibilityProperty() {
      return this.containerCompatibilityProperty;
   }

   public ProductionConfiguration.ContainerCompatibility getContainerCompatibility() {
      return this.containerCompatibilityProperty().get();
   }

   public void setContainerCompatibility(ProductionConfiguration.ContainerCompatibility value) {
      this.containerCompatibilityProperty().set(value);
   }

   public ObservableList<CompatibilityIssue> getContainerCompatibilityIssues() {
      return this.containerCompatibilityIssues;
   }

   public ConfigurationDetails getDetails() {
      return this.configurationDetails;
   }

   public FolderItem getParent() {
      return this.parent;
   }

   public void setParent(FolderItem parent) {
      this.parent = parent;
      this.getDetails().folderProperty().set(this.getPathFromRoot(ReleaseSetItem.class));
   }

   public String getPath() {
      return this.getPathFromRoot(ConfigurationTreeRootItem.class);
   }

   private String getPathFromRoot(Class<?> root) {
      LinkedList<String> pathList = new LinkedList<>();

      for (ConfigurationTreeItem item = this.getParent(); item != null && item.getClass() != root; item = item.getParent()) {
         pathList.add(0, item.getName());
      }

      return String.join("/", pathList);
   }

   @Override
   public BooleanProperty isCutProperty() {
      return this.isCut;
   }

   public enum ContainerCompatibility {
      COMPATIBLE,
      INVALID,
      INCOMPATIBLE,
      BIKE_NOT_CONNECTED,
      COMPATIBLE_WITH_WARNINGS,
      COMPATIBLE_WITH_INFOS;
   }
}
