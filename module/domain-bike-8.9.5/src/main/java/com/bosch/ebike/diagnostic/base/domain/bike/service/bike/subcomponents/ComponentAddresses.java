package com.bosch.ebike.diagnostic.base.domain.bike.service.bike.subcomponents;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Product;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.AntiLockBrakeSystem;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.ConnectModule;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.HeadUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.PrimaryBattery;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.domain.framework.util.PredicateUtils;
import com.bosch.ebike.messagebus.constants.AntiLockBrakeSystemAddresses;
import com.bosch.ebike.messagebus.constants.Battery2Addresses;
import com.bosch.ebike.messagebus.constants.BatteryAddresses;
import com.bosch.ebike.messagebus.constants.ConnectModuleAddresses;
import com.bosch.ebike.messagebus.constants.DriveUnitAddresses;
import com.bosch.ebike.messagebus.constants.HeadUnitAddresses;
import com.bosch.ebike.messagebus.constants.RemoteControlAddresses;
import com.bosch.ebike.messagebus.internal.Address;
import com.bosch.ebike.messagebus.internal.Addressable;
import com.google.common.base.CaseFormat;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import java.util.function.Predicate;
import java.util.stream.Stream;

@Singleton
public class ComponentAddresses {
   private final Map<Product, Addressable[]> backingMap = Map.ofEntries(
      Map.entry(PrimaryBattery.INSTANCE, BatteryAddresses.values()),
      Map.entry(Components.INSTANCE.Battery(1), Battery2Addresses.values()),
      Map.entry(DriveUnit.INSTANCE, DriveUnitAddresses.values()),
      Map.entry(HeadUnit.INSTANCE, HeadUnitAddresses.values()),
      Map.entry(RemoteControl.INSTANCE, RemoteControlAddresses.values()),
      Map.entry(AntiLockBrakeSystem.INSTANCE, AntiLockBrakeSystemAddresses.values()),
      Map.entry(ConnectModule.INSTANCE, ConnectModuleAddresses.values())
   );

   public String getCamelCaseName(Product c, Address address) {
      return Stream.ofNullable(this.backingMap.get(c))
         .filter(Objects::nonNull)
         .flatMap(Arrays::stream)
         .filter(PredicateUtils.compose(Addressable::getAddress, Predicate.isEqual(address)))
         .map(obj -> (Enum)obj)
         .map(Enum::name)
         .map(name -> CaseFormat.UPPER_UNDERSCORE.to(CaseFormat.LOWER_CAMEL, name))
         .findAny()
         .orElse(null);
   }
}
