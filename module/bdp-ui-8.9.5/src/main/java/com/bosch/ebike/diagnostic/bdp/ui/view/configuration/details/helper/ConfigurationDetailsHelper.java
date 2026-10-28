package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.details.helper;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.Configuration;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Bike;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.BikeConfigurationData;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationDetails;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ConfigurationDetailsHelper {
   private static final Logger LOGGER = LoggerFactory.getLogger(ConfigurationDetailsHelper.class);

   private ConfigurationDetailsHelper() {
      throw new IllegalStateException("Utility class");
   }

   public static Either<ErrorResult, ConfigurationDetails> fromConfiguration(Configuration configuration, Bus bus) {
      return bus.rpcSync(configuration.getMethods().getGetBean()).mapLeft(e -> {
         LOGGER.error(e.toString());
         return e;
      }).mapRight(ConfigurationDetails::lift);
   }

   public static BikeConfigurationData getBikeConfiguration(Bus bus) {
      return bus.rpcSync(Bike.INSTANCE.getMethods().getReadIbdConfiguration()).observeLeft(EitherUtils.log(LOGGER)).orElse(null);
   }
}
