package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.details.helper;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.Configuration;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.BikeConfigurationData;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationDetails;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;

public class TestableConfigurationDetailsHelper {
   public Either<ErrorResult, ConfigurationDetails> fromConfiguration(Configuration configuration, Bus bus) {
      return ConfigurationDetailsHelper.fromConfiguration(configuration, bus);
   }

   public BikeConfigurationData getBikeConfiguration(Bus bus) {
      return ConfigurationDetailsHelper.getBikeConfiguration(bus);
   }
}
