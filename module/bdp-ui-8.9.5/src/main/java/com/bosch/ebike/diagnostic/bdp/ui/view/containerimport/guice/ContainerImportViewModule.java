package com.bosch.ebike.diagnostic.bdp.ui.view.containerimport.guice;

import com.bosch.ebike.diagnostic.bdp.ui.view.containerimport.ContainerImportManager;
import com.bosch.ebike.diagnostic.bdp.ui.view.containerimport.ContainerImportManagerImpl;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.name.Names;

public class ContainerImportViewModule extends AbstractModule {
   @Override
   protected void configure() {
      super.configure();
      this.bind(ContainerImportManager.class).annotatedWith(Names.named("ContainerImportManager")).to(ContainerImportManagerImpl.class).in(Singleton.class);
   }
}
