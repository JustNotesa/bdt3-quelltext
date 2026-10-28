package com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.BleDeviceIdentifier;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.DeviceIdentifier;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.IdentityDeviceIdentifier;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl.MiniRemote;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.google.inject.Inject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u0004\u0018\u00010\bJ \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0002J\u0018\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0002J\u0018\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0002J\u0018\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0002J\u000e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/RemoteControlTestFactory;",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/DiagnosableTestFactory;",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "deviceIdentifierFactory",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/DeviceIdentifierFactory;",
         "(Lcom/bosch/ebike/diagnostic/common/bus/Bus;Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/DeviceIdentifierFactory;)V",
         "createComponentTest",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ComponentTest;",
         "createTestList",
         "",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ActuatorTest;",
         "typeVariant",
         "Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;",
         "deviceId",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/DeviceIdentifier;",
         "getBRC3100Tests",
         "getBRC3600Tests",
         "getBRC3800Tests",
         "getMiniRemoteTests",
         "bdp-domain"
   }
)
@ExperimentalUnsignedTypes
public final class RemoteControlTestFactory extends DiagnosableTestFactory {
   // REKONSTRUIERT aus Bytecode (Kotlin-WhenMappings, von Vineflower ausgelassen)
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT.values().length];
         var0[com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT.REMOTE_CONTROL_BRC3600.ordinal()] = 1;
         var0[com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT.REMOTE_CONTROL_BRC3100.ordinal()] = 2;
         var0[com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT.REMOTE_CONTROL_BRC3800.ordinal()] = 3;
         var0[com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT.REMOTE_CONTROL_UNKNOWN.ordinal()] = 4;
         var0[com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT.BOSCH_BLE_DEVICE_BRC3300.ordinal()] = 5;
         var0[com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT.BOSCH_BLE_DEVICE_BRC3310.ordinal()] = 6;
         $EnumSwitchMapping$0 = var0;
      }
   }

   @NotNull
   private final Bus bus;

   @Inject
   public RemoteControlTestFactory(@NotNull Bus bus, @NotNull DeviceIdentifierFactory deviceIdentifierFactory) {
      super(deviceIdentifierFactory);
      Intrinsics.checkNotNullParameter(bus, "bus");
      Intrinsics.checkNotNullParameter(deviceIdentifierFactory, "deviceIdentifierFactory");
      this.bus = bus;
   }

   @Nullable
   public final ComponentTest createComponentTest() {
      TYPE_VARIANT typeVariant = this.bus.read(RemoteControl.INSTANCE.getDataPoints().getTypeVariant());
      DeviceIdentifier deviceId = this.createDeviceIdentifier(RemoteControl.INSTANCE);

      List actuatorTests = switch (typeVariant == null ? -1 : RemoteControlTestFactory.WhenMappings.$EnumSwitchMapping$0[typeVariant.ordinal()]) {
         case 1 -> this.getBRC3600Tests(deviceId);
         case 2 -> this.getBRC3100Tests(deviceId);
         case 3 -> this.getBRC3800Tests(deviceId);
         case 4 -> CollectionsKt.emptyList();
         default -> CollectionsKt.emptyList();
      };
      return !actuatorTests.isEmpty() ? new ComponentTest(RemoteControl.INSTANCE, actuatorTests) : (ComponentTest)null;
   }

   private final List<ActuatorTest> getBRC3600Tests(DeviceIdentifier deviceId) {
      List baseList = this.createTestList(TYPE_VARIANT.REMOTE_CONTROL_BRC3600, deviceId);
      List miniRemoteTests = this.getMiniRemoteTests();
      List var4 = CollectionsKt.toMutableList(baseList);
      List $this$getBRC3600Tests_u24lambda_u2d0 = var4;
      int $i$a$$apply$RemoteControlTestFactory$getBRC3600Tests$1 = 0;
      $this$getBRC3600Tests_u24lambda_u2d0.addAll(miniRemoteTests);
      return var4;
   }

   private final List<ActuatorTest> getBRC3100Tests(DeviceIdentifier deviceId) {
      List baseList = this.createTestList(TYPE_VARIANT.REMOTE_CONTROL_BRC3100, deviceId);
      List miniRemoteTests = this.getMiniRemoteTests();
      List var4 = CollectionsKt.toMutableList(baseList);
      List $this$getBRC3100Tests_u24lambda_u2d1 = var4;
      int $i$a$$apply$RemoteControlTestFactory$getBRC3100Tests$1 = 0;
      $this$getBRC3100Tests_u24lambda_u2d1.addAll(miniRemoteTests);
      return var4;
   }

   private final List<ActuatorTest> getBRC3800Tests(DeviceIdentifier deviceId) {
      List baseList = this.createTestList(TYPE_VARIANT.REMOTE_CONTROL_BRC3800, deviceId);
      List miniRemoteTests = this.getMiniRemoteTests();
      List var4 = CollectionsKt.toMutableList(baseList);
      List $this$getBRC3800Tests_u24lambda_u2d2 = var4;
      int $i$a$$apply$RemoteControlTestFactory$getBRC3800Tests$1 = 0;
      $this$getBRC3800Tests_u24lambda_u2d2.addAll(miniRemoteTests);
      return var4;
   }

   private final List<ActuatorTest> getMiniRemoteTests() {
      List var10000 = this.bus.read(RemoteControl.INSTANCE.getDataPoints().getConfiguredMiniRemotes());
      if (var10000 == null) {
         var10000 = CollectionsKt.emptyList();
      }

      List miniRemotes = var10000;
      Iterable $this$flatMap$iv = miniRemotes;
      int $i$f$filter = 0;
      Iterable $this$flatMapTo$iv$iv = $this$flatMap$iv;
      var destination$iv$iv = new ArrayList();
      int $i$f$filterTo = 0;

      for (Object element$iv$iv : $this$flatMapTo$iv$iv) {
         MiniRemote miniRemote = (MiniRemote)element$iv$iv;
         int $i$a$$filter$RemoteControlTestFactory$getMiniRemoteTests$1 = 0;
         if (miniRemote.isConnected()) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      $this$flatMap$iv = (Iterable & List)destination$iv$iv;
      $i$f$filter = 0;
      $this$flatMapTo$iv$iv = $this$flatMap$iv;
      destination$iv$iv = new ArrayList();
      $i$f$filterTo = 0;

      for (Object element$iv$iv : $this$flatMapTo$iv$iv) {
         MiniRemote it = (MiniRemote)element$iv$iv;
         int $i$a$$flatMap$RemoteControlTestFactory$getMiniRemoteTests$2 = 0;
         Iterable list$iv$iv = this.createTestList(TYPE_VARIANT.BOSCH_BLE_DEVICE_BRC3300, new BleDeviceIdentifier(it.getMacAddress()));
         CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
      }

      return (List<ActuatorTest>)destination$iv$iv;
   }

   private final List<ActuatorTest> createTestList(TYPE_VARIANT typeVariant, DeviceIdentifier deviceId) {
      DeviceIdentifier var10000 = deviceId;
      if (deviceId == null) {
         var10000 = new IdentityDeviceIdentifier();
      }

      DeviceIdentifier deviceIdNotNull = var10000;

      return switch (RemoteControlTestFactory.WhenMappings.$EnumSwitchMapping$0[typeVariant.ordinal()]) {
         case 1 -> {
            ActuatorTest[] var8 = new ActuatorTest[3];
            ActuatorTestId var23 = ActuatorTestId.BRC_BUTTON_TEST;
            ActuatorTestStepId[] var14 = new ActuatorTestStepId[]{
               ActuatorTestStepId.BRC_BUTTON_PLUS,
               ActuatorTestStepId.BRC_BUTTON_MINUS,
               ActuatorTestStepId.BRC_BUTTON_LEFT,
               ActuatorTestStepId.BRC_BUTTON_RIGHT,
               ActuatorTestStepId.BRC_BUTTON_CENTER,
               ActuatorTestStepId.BRC_BUTTON_POWER
            };
            var8[0] = new ActuatorTest(var23, CollectionsKt.listOf(var14), typeVariant, deviceIdNotNull);
            var23 = ActuatorTestId.BRC_LED_TEST;
            var14 = new ActuatorTestStepId[]{
               ActuatorTestStepId.BRC_LED_RED, ActuatorTestStepId.BRC_LED_GREEN, ActuatorTestStepId.BRC_LED_BLUE, ActuatorTestStepId.BRC_LED_ORANGE
            };
            var8[1] = new ActuatorTest(var23, CollectionsKt.listOf(var14), typeVariant, deviceIdNotNull);
            var23 = ActuatorTestId.AMBIENT_LIGHT_SENSOR_TEST;
            var14 = new ActuatorTestStepId[]{ActuatorTestStepId.ILLUMINATE_SENSOR, ActuatorTestStepId.DARKEN_SENSOR};
            var8[2] = new ActuatorTest(var23, CollectionsKt.listOf(var14), typeVariant, deviceIdNotNull);
            yield CollectionsKt.listOf(var8);
         }
         case 2 -> {
            ActuatorTest[] var7 = new ActuatorTest[3];
            ActuatorTestId var20 = ActuatorTestId.BRC_BUTTON_TEST;
            ActuatorTestStepId[] var11 = new ActuatorTestStepId[]{ActuatorTestStepId.BRC_BUTTON_MODE, ActuatorTestStepId.BRC_BUTTON_POWER};
            var7[0] = new ActuatorTest(var20, CollectionsKt.listOf(var11), typeVariant, deviceIdNotNull);
            var20 = ActuatorTestId.BRC_LED_TEST;
            var11 = new ActuatorTestStepId[]{
               ActuatorTestStepId.BRC_LED_RED, ActuatorTestStepId.BRC_LED_GREEN, ActuatorTestStepId.BRC_LED_BLUE, ActuatorTestStepId.BRC_LED_ORANGE
            };
            var7[1] = new ActuatorTest(var20, CollectionsKt.listOf(var11), typeVariant, deviceIdNotNull);
            var20 = ActuatorTestId.AMBIENT_LIGHT_SENSOR_TEST;
            var11 = new ActuatorTestStepId[]{ActuatorTestStepId.DARKEN_SENSOR, ActuatorTestStepId.ILLUMINATE_SENSOR};
            var7[2] = new ActuatorTest(var20, CollectionsKt.listOf(var11), typeVariant, deviceIdNotNull);
            yield CollectionsKt.listOf(var7);
         }
         case 3 -> {
            ActuatorTest[] var6 = new ActuatorTest[3];
            ActuatorTestId var10004 = ActuatorTestId.BRC_BUTTON_TEST;
            ActuatorTestStepId[] var5 = new ActuatorTestStepId[]{
               ActuatorTestStepId.BRC_BUTTON_PLUS,
               ActuatorTestStepId.BRC_BUTTON_MINUS,
               ActuatorTestStepId.BRC_BUTTON_LEFT,
               ActuatorTestStepId.BRC_BUTTON_RIGHT,
               ActuatorTestStepId.BRC_BUTTON_CENTER,
               ActuatorTestStepId.BRC_BUTTON_POWER
            };
            var6[0] = new ActuatorTest(var10004, CollectionsKt.listOf(var5), typeVariant, deviceIdNotNull);
            var10004 = ActuatorTestId.AMBIENT_LIGHT_SENSOR_TEST;
            var5 = new ActuatorTestStepId[]{ActuatorTestStepId.ILLUMINATE_SENSOR, ActuatorTestStepId.DARKEN_SENSOR};
            var6[1] = new ActuatorTest(var10004, CollectionsKt.listOf(var5), typeVariant, deviceIdNotNull);
            var10004 = ActuatorTestId.BRC_LCD_TEST;
            var5 = new ActuatorTestStepId[]{
               ActuatorTestStepId.BRC_LCD_RED, ActuatorTestStepId.BRC_LCD_GREEN, ActuatorTestStepId.BRC_LCD_BLUE, ActuatorTestStepId.BRC_LCD_WHITE
            };
            var6[2] = new ActuatorTest(var10004, CollectionsKt.listOf(var5), typeVariant, deviceIdNotNull);
            yield CollectionsKt.listOf(var6);
         }
         default -> CollectionsKt.emptyList();
         case 5, 6 -> {
            ActuatorTestId var10002 = ActuatorTestId.BRC3300_BUTTON_TEST;
            ActuatorTestStepId[] var4 = new ActuatorTestStepId[]{
               ActuatorTestStepId.BRC_BUTTON_PLUS, ActuatorTestStepId.BRC_BUTTON_MINUS, ActuatorTestStepId.BRC_BUTTON_CENTER
            };
            yield CollectionsKt.listOf(new ActuatorTest(var10002, CollectionsKt.listOf(var4), typeVariant, deviceIdNotNull));
         }
      };
   }
}
