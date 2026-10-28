package com.bosch.ebike.diagnostic.feature.util;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Diagnosable;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.AntiLockBrakeSystem;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.Battery;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.ConnectModule;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.HeadUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ble.BleDevice;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/util/Bes3FallbackTypeVariant;",
         "",
         "()V",
         "getFallbackTypeVariant",
         "Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;",
         "comp",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/Diagnosable;",
         "bdp-feature"
   }
)
public final class Bes3FallbackTypeVariant {
   @NotNull
   public static final Bes3FallbackTypeVariant INSTANCE = new Bes3FallbackTypeVariant();

   private Bes3FallbackTypeVariant() {
   }

   @NotNull
   public final TYPE_VARIANT getFallbackTypeVariant(@NotNull Diagnosable comp) {
      Intrinsics.checkNotNullParameter(comp, "comp");
      Diagnosable var2 = comp;
      TYPE_VARIANT var10000;
      if (Intrinsics.areEqual(var2, RemoteControl.INSTANCE)) {
         var10000 = TYPE_VARIANT.REMOTE_CONTROL_UNKNOWN;
      } else if (Intrinsics.areEqual(var2, HeadUnit.INSTANCE)) {
         var10000 = TYPE_VARIANT.DISPLAY_UNKNOWN;
      } else if (Intrinsics.areEqual(var2, DriveUnit.INSTANCE)) {
         var10000 = TYPE_VARIANT.DRIVE_UNIT_UNKNOWN;
      } else if (var2 instanceof Battery) {
         var10000 = TYPE_VARIANT.BATTERY_UNKNOWN;
      } else if (Intrinsics.areEqual(var2, AntiLockBrakeSystem.INSTANCE)) {
         var10000 = TYPE_VARIANT.ANTI_LOCK_BRAKE_SYSTEM_UNKNOWN;
      } else if (Intrinsics.areEqual(var2, ConnectModule.INSTANCE)) {
         var10000 = TYPE_VARIANT.CONNECT_MODULE_UNKNOWN;
      } else {
         if (!(var2 instanceof BleDevice)) {
            String var3 = "implement this component: " + comp;
            throw new NotImplementedError("An operation is not implemented: " + var3);
         }

         var10000 = TYPE_VARIANT.BOSCH_BLE_DEVICE_UNKNOWN;
      }

      return var10000;
   }
}
