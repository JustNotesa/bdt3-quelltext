package com.bosch.ebike.diagnostic.bdp.ui.service.productname;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Diagnosable;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ble.BleDevice;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ble.BoschBleDevice;
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewComponent;
import com.google.inject.Inject;
import kotlinx.coroutines.flow.Flow;
import org.jetbrains.annotations.Nullable;

public class DiagnosableProductNameProvider {
   @Inject
   private BleProductNameService.Provider bleProductNameServiceProvider;
   @Inject
   private BoschBleProductNameService.Provider boschBleProductNameServiceProvider;
   @Inject
   private ComponentProductNameService.Provider componentProductNameServiceProvider;
   @Inject
   private DriveUnitProductNameService.Provider driveUnitProductNameServiceProvider;
   @Inject
   private NoDiagnosableProductNameService.Provider noDiagnosableProductNameServiceProvider;
   @Inject
   private DiagnosticOverviewComponentProductNameService.Provider diagnosticOverviewComponentProductNameServiceProvider;

   public ProductNameService get(Diagnosable diagnosable) {
      return switch (diagnosable) {
         case null -> this.noDiagnosableProductNameServiceProvider.get();
         case DriveUnit bdu -> this.driveUnitProductNameServiceProvider.get(bdu);
         case Component c -> this.componentProductNameServiceProvider.get(c);
         case BoschBleDevice bosch -> this.boschBleProductNameServiceProvider.get(bosch);
         case BleDevice ble -> this.bleProductNameServiceProvider.get(ble);
         default -> throw new IllegalStateException("Unexpected value: " + diagnosable);
      };
   }

   public ProductNameService get(@Nullable Flow<DiagnosticOverviewComponent> comp) {
      return comp == null ? this.noDiagnosableProductNameServiceProvider.get() : this.diagnosticOverviewComponentProductNameServiceProvider.get(comp);
   }
}
