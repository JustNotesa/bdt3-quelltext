package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.oem;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.EConnectModuleReadiness;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.Firmware;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.ProductionContainerData;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.data.ConfigurationDetailsI18n;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationDetails;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.base.BaseController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.system.SystemTileViewModel;
import com.bosch.ebike.diagnostic.common.common.util.SemverUtils;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import com.vdurmont.semver4j.Semver;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.BooleanExpression;
import javafx.beans.property.ListProperty;
import javafx.beans.property.SimpleListProperty;
import javafx.collections.FXCollections;
import org.jetbrains.annotations.NotNull;

public class OemSystemController extends ConfigurationDetailsController {
   protected final SystemTileViewModel model;
   protected final ListProperty<EConnectModuleReadiness> allowedReadinessValues = new SimpleListProperty<>(
      FXCollections.observableArrayList(EConnectModuleReadiness.values())
   );
   @Inject
   protected ConfigurationDetailsI18n configurationDetailsI18n;

   @Inject
   protected OemSystemController(@Assisted SystemTileViewModel model) {
      this.model = model;
   }

   @Override
   protected void initBindings() {
      super.initBindings();
      this.initValidation();
      this.bindConnectModuleReadiness();
   }

   private void initValidation() {
      BooleanExpression connectModuleValidation = this.addInvalidInputListener(
         this.getModel().connectModuleReadinessDropDownProperty(),
         Map.of(
            this.getWrapper().connectModuleReadinessProperty().isNotNull(),
            this.getModel().getTextProperties().mustNotBeEmpty(),
            Bindings.createBooleanBinding(
               () -> this.isLimitedViewActive() || this.allowedReadinessValues.contains(this.getWrapper().connectModuleReadinessProperty().get()),
               this.allowedReadinessValues,
               this.getWrapper().connectModuleReadinessProperty(),
               this.limitedViewActiveProperty()
            ),
            this.getModel().getTextProperties().bcmConfigurationIncompatibleWithContainer()
         )
      );
      this.selfIsValid.bind(connectModuleValidation);
   }

   private void bindConnectModuleReadiness() {
      this.model.connectModuleReadinessDropDownProperty().itemsProperty().set(FXCollections.observableArrayList(EConnectModuleReadiness.values()));
      this.model.connectModuleReadinessDropDownProperty().setItemTranslator(this.configurationDetailsI18n::translate);
      this.model.connectModuleReadinessDropDownProperty().automaticallyAddUnknownValuesProperty().set(true);
      ListenerHandle.createReadableFor(this.model.isIbdModeProperty(), this::calculateBcmReadinessValuesAndDeactivation).subscribe();
      ListenerHandle.createReadableFor(this.productionContainerProperty(), this::calculateBcmReadinessValuesAndDeactivation).readAndSubscribe();
      this.model.connectModuleReadinessDropDownProperty().valueProperty().addListener((obs, ov, nv) -> {
         if (!this.allowedReadinessValues.contains(ov)) {
            this.model.connectModuleReadinessDropDownProperty().itemsProperty().get().remove(ov);
         }
      });
      this.model.connectModuleReadinessDropDownProperty().disableProperty().bind(this.limitedViewActiveProperty());
      this.model.connectModuleReadinessDropDownProperty().valueProperty().bindBidirectional(this.getWrapper().connectModuleReadinessProperty());
   }

   private void calculateBcmReadinessValuesAndDeactivation() {
      if (!this.model.isIbdModeProperty().get()) {
         ArrayList<EConnectModuleReadiness> newAllowedReadinessValues = this.calculateAllowedReadinessValues();
         this.allowedReadinessValues.setAll(newAllowedReadinessValues);
         EConnectModuleReadiness oldValue = this.model.connectModuleReadinessDropDownProperty().valueProperty().get();
         if (oldValue != null) {
            newAllowedReadinessValues.add(oldValue);
         }

         this.model.connectModuleReadinessDropDownProperty().itemsProperty().get().retainAll(newAllowedReadinessValues);
         newAllowedReadinessValues.removeAll(this.model.connectModuleReadinessDropDownProperty().itemsProperty().get());
         this.model.connectModuleReadinessDropDownProperty().itemsProperty().get().addAll(newAllowedReadinessValues);
      }
   }

   @NotNull
   protected ArrayList<EConnectModuleReadiness> calculateAllowedReadinessValues() {
      ProductionContainerData container = this.getProductionContainer();
      boolean bduSupportsBcmReadiness;
      boolean bcmFirmwareExists;
      if (container != null && container.getSoftware() != null && container.getSoftware().getFirmware() != null) {
         bcmFirmwareExists = container.getSoftware().getFirmware().stream().anyMatch(f -> f.getProductCode().startsWith("BCM"));
         bduSupportsBcmReadiness = container.getSoftware()
            .getFirmware()
            .stream()
            .anyMatch(
               f -> f.getProductCode().startsWith("BDU")
                  && SemverUtils.tryParseVersionSafe(f.getSoftwareVersion(), new Semver("0.0.0"))
                     .isGreaterThanOrEqualTo(Firmware.BDU_FIRST_MY23_VERSION_WITH_CONNECT_MODULE_READINESS)
            );
      } else {
         bcmFirmwareExists = false;
         bduSupportsBcmReadiness = false;
      }

      ArrayList<EConnectModuleReadiness> newAllowedReadinessValues = new ArrayList<>();
      newAllowedReadinessValues.add(EConnectModuleReadiness.NOT_READY_NOT_ASSEMBLED);
      if (bduSupportsBcmReadiness) {
         newAllowedReadinessValues.add(EConnectModuleReadiness.READY_NOT_ASSEMBLED);
         if (bcmFirmwareExists) {
            newAllowedReadinessValues.add(EConnectModuleReadiness.READY_ASSEMBLED);
         }
      }

      return newAllowedReadinessValues;
   }

   public SystemTileViewModel getModel() {
      return this.model;
   }

   @Override
   protected List<? extends BaseController<ConfigurationDetails, ConfigurationDetailsWrapper>> getChildren() {
      return List.of();
   }

   public interface Factory {
      OemSystemController get(SystemTileViewModel model);
   }
}
