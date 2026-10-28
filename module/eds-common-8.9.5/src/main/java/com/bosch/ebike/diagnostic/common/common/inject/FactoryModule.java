package com.bosch.ebike.diagnostic.common.common.inject;

import com.google.inject.AbstractModule;
import com.google.inject.TypeLiteral;
import com.google.inject.assistedinject.FactoryModuleBuilder;

public abstract class FactoryModule extends AbstractModule {
   protected <T> void installFactory(Class<T> base, Class<?> factory) {
      this.install(new FactoryModuleBuilder().implement(base, base).build(factory));
   }

   protected <T> void installFactory(TypeLiteral<T> base, TypeLiteral<?> factory) {
      this.install(new FactoryModuleBuilder().implement(base, base).build(factory));
   }
}
