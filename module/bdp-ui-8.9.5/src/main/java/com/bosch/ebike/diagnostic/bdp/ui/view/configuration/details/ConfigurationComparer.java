package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.details;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ProductionContainer.Methods.GetProductionContainerData;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationSetKt;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.AssistModeData;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.EnumProperties;
import com.bosch.ebike.diagnostic.bdp.domain.service.application.configuration.AssistModeDataUtil;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.details.BdDetail;
import com.bosch.ebike.diagnostic.bdp.ui.data.ConfigurationDetailsI18n;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationDetails;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.DataComparer;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.google.common.collect.Streams;
import com.google.inject.Inject;
import com.google.inject.Provider;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import javafx.beans.binding.StringBinding;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class ConfigurationComparer extends DataComparer<ConfigurationDetails, ConfigurationDetailsI18n> {
   @Inject
   protected Bus bus;
   @Inject
   protected BdPropertiesFactory propertiesFactory;
   protected ConfigurationComparer.AssistModeAvailabilityEnum assistModeStateTranslator;

   @Inject
   public ConfigurationComparer(Provider<ConfigurationDetailsI18n> delegateProvider) {
      super(delegateProvider);
   }

   protected ConfigurationDetailsI18n get18nInstance(ConfigurationDetails c) {
      ConfigurationDetailsI18n result = (ConfigurationDetailsI18n)super.get18nInstance(c);
      Long configSetId = c.getParentId();
      if (configSetId != null) {
         Long productionContainerId = this.bus.read(ConfigurationSetKt.GetConfigurationSet(configSetId).getDataPoints().getProductionContainer());
         if (productionContainerId != null) {
            result.setProductionContainerData(this.bus.rpcSync(GetProductionContainerData.INSTANCE, productionContainerId).orElse(null));
         }
      }

      return result;
   }

   protected ConfigurationComparer.AssistModeAvailabilityEnum getAssistModeStateTranslator() {
      if (this.assistModeStateTranslator == null) {
         this.assistModeStateTranslator = this.propertiesFactory.create(ConfigurationComparer.AssistModeAvailabilityEnum.class);
      }

      return this.assistModeStateTranslator;
   }

   @NotNull
   protected ConfigurationComparer.AssistModeState getAssistModeAvailabilityState(@Nullable AssistModeData assistMode) {
      if (assistMode == null) {
         return ConfigurationComparer.AssistModeState.NOT_ACTIVE;
      } else if (Boolean.TRUE.equals(assistMode.isAvailableOnBike())) {
         return Boolean.TRUE.equals(assistMode.isAvailableOnBrc())
            ? ConfigurationComparer.AssistModeState.ACTIVE
            : ConfigurationComparer.AssistModeState.INSTALLED;
      } else {
         return ConfigurationComparer.AssistModeState.NOT_ACTIVE;
      }
   }

   protected StringBinding translateAvailability(@NotNull ConfigurationComparer.AssistModeState availability) {
      return this.getAssistModeStateTranslator().translate(availability);
   }

   protected BdDetail<ConfigurationComparer.AssistModeState> fromAssistMode(String name, AssistModeData assistMode) {
      ConfigurationComparer.AssistModeState state = this.getAssistModeAvailabilityState(assistMode);
      return new BdDetail<>(name, state, this.translateAvailability(state));
   }

   protected Stream<? extends DataComparer.BdDetailChanged<?>> doCompare(
      Predicate<Detail<?>> detailFilter, ConfigurationDetails cOld, ConfigurationDetails cNew
   ) {
      Stream<? extends DataComparer.BdDetailChanged<?>> baseDiff = super.doCompare(detailFilter, cOld, cNew);
      Map<String, AssistModeData> oldAssistModes = cOld.getAssistModes()
         .stream()
         .collect(Collectors.toMap(AssistModeData::getIdInProductionContainer, Function.identity()));
      Map<String, AssistModeData> newAssistModes = cNew.getAssistModes()
         .stream()
         .collect(Collectors.toMap(AssistModeData::getIdInProductionContainer, Function.identity()));
      Stream<String> allAssistModeIds = Stream.concat(oldAssistModes.keySet().stream(), newAssistModes.keySet().stream()).distinct();
      Stream<DataComparer.BdDetailChanged<ConfigurationComparer.AssistModeState>> assistModeDiff = allAssistModeIds.<DataComparer.BdDetailChanged<ConfigurationComparer.AssistModeState>>map(
            id -> {
               AssistModeData oldAssistModeData = oldAssistModes.get(id);
               AssistModeData newAssistModeData = newAssistModes.get(id);
               ConfigurationComparer.AssistModeState oldAvailability = this.getAssistModeAvailabilityState(oldAssistModeData);
               ConfigurationComparer.AssistModeState newAvailability = this.getAssistModeAvailabilityState(newAssistModeData);
               if (!Objects.equals(oldAvailability, newAvailability)) {
                  String assistModeName = AssistModeDataUtil.getFirstNonNullName(Stream.of(oldAssistModeData, newAssistModeData).collect(Collectors.toList()));
                  return new DataComparer.BdDetailChanged<>(
                     this.fromAssistMode(assistModeName, oldAssistModeData), this.fromAssistMode(assistModeName, newAssistModeData)
                  );
               } else {
                  return null;
               }
            }
         )
         .filter(Objects::nonNull);
      return Streams.concat(baseDiff, assistModeDiff);
   }

   @Bundle(tag = "enum", prefix = "ConfigurationDetailsI18n")
   protected interface AssistModeAvailabilityEnum extends EnumProperties<ConfigurationComparer.AssistModeState> {
   }

   protected enum AssistModeState {
      NOT_ACTIVE,
      INSTALLED,
      ACTIVE;
   }
}
