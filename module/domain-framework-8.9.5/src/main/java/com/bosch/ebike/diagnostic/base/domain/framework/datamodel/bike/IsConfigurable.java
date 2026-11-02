package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.Configuration;

public interface IsConfigurable {
   Configuration getConfiguration();

   void applyConfiguration(Configuration configuration);
}
