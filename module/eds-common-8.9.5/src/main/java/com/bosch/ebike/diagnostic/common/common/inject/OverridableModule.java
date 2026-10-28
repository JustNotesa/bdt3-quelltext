package com.bosch.ebike.diagnostic.common.common.inject;

import com.google.inject.AbstractModule;

public abstract class OverridableModule extends AbstractModule {
   private final Class<?> bindingKey;

   protected OverridableModule(Class<?> bindingKey) {
      this.bindingKey = bindingKey;
   }

   public Class<?> getBindingKey() {
      return this.bindingKey;
   }
}
