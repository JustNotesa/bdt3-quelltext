package com.bosch.ebike.diagnostic.bdp.ui.view.componenttest.model;

import com.bosch.ebike.bes3.messagebus.BleConnectionStateEnumType.BleConnectionStateEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Diagnosable;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.BleDeviceIdentifier;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.CanDeviceIdentifier;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.DeviceIdentifier;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.Battery;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ble.BleDevice;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ActuatorTest;
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ActuatorTestId;
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.DeviceIdentifierFactory;
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.SetProductNameParams;
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ComponentTestsServiceAddress.Methods.SetProductName;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties.TxtProperties;
import com.bosch.ebike.diagnostic.bdp.ui.control.templatetiles.TestTileProperty;
import com.bosch.ebike.diagnostic.bdp.ui.service.productname.DiagnosableProductNameProvider;
import com.bosch.ebike.diagnostic.bdp.ui.service.productname.ProductNameService;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.bus.Event;
import com.bosch.ebike.diagnostic.common.bus.ParticipantMixin;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import javafx.beans.binding.Bindings;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.value.ObservableStringValue;
import javafx.beans.value.ObservableValue;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u00b0\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 P2\u00020\u0001:\u0003PQRB;\b\u0003\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u00a2\u0006\u0002\u0010\u000eJ\u0013\u0010<\u001a\u00020!2\b\u0010=\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010>\u001a\u0004\u0018\u00010?J\b\u0010@\u001a\u00020AH\u0016J\u0006\u0010B\u001a\u00020!J\u0006\u0010&\u001a\u00020CJ\u0012\u0010D\u001a\u00020E2\b\u0010F\u001a\u0004\u0018\u000105H\u0002J\b\u0010G\u001a\u00020EH\u0002J\u0006\u0010H\u001a\u00020EJ\u0010\u0010I\u001a\u00020E2\u0006\u0010J\u001a\u00020KH\u0002J\u0010\u0010L\u001a\u00020E2\u0006\u0010M\u001a\u00020NH\u0002J\u0006\u0010O\u001a\u00020'R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u00128F\u00a2\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00168BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u001a8F\u00a2\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u001d\u001a\u00020\u001e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001fR\u0011\u0010 \u001a\u00020!8F\u00a2\u0006\u0006\u001a\u0004\b \u0010\"R\u0011\u0010#\u001a\u00020!8F\u00a2\u0006\u0006\u001a\u0004\b#\u0010\"R\u0011\u0010$\u001a\u00020!8F\u00a2\u0006\u0006\u001a\u0004\b$\u0010\"R\u0011\u0010%\u001a\u00020!8F\u00a2\u0006\u0006\u001a\u0004\b%\u0010\"R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u0004\u0018\u00010)X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020.0-\u00a2\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u000e\u00101\u001a\u00020'X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0011\u00104\u001a\u0002058F\u00a2\u0006\u0006\u001a\u0004\b6\u00107R\u0013\u00108\u001a\u0004\u0018\u0001098F\u00a2\u0006\u0006\u001a\u0004\b:\u0010;\u00a8\u0006S",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/componenttest/model/ActuatorTestModel;",
         "",
         "testTypeVariant",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/control/templatetiles/TestTileProperty$TestTypeVariant;",
         "actuatorTest",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ActuatorTest;",
         "mixin",
         "Lcom/bosch/ebike/diagnostic/common/bus/ParticipantMixin;",
         "deviceIdentifierFactory",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/DeviceIdentifierFactory;",
         "diagnosableProductNameProvider",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/service/productname/DiagnosableProductNameProvider;",
         "propertiesFactory",
         "Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/control/templatetiles/TestTileProperty$TestTypeVariant;Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ActuatorTest;Lcom/bosch/ebike/diagnostic/common/bus/ParticipantMixin;Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/DeviceIdentifierFactory;Lcom/bosch/ebike/diagnostic/bdp/ui/service/productname/DiagnosableProductNameProvider;Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;)V",
         "getActuatorTest",
         "()Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ActuatorTest;",
         "actuatorTestId",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ActuatorTestId;",
         "getActuatorTestId",
         "()Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ActuatorTestId;",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "getBus",
         "()Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "deviceId",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/DeviceIdentifier;",
         "getDeviceId",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/DeviceIdentifier;",
         "isComponentConnectedProperty",
         "Ljavafx/beans/property/BooleanProperty;",
         "()Ljavafx/beans/property/BooleanProperty;",
         "isNotYetTested",
         "",
         "()Z",
         "isTestFailed",
         "isTestRunning",
         "isTestSuccessful",
         "productNameObservable",
         "Ljavafx/beans/property/StringProperty;",
         "productNameService",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/service/productname/ProductNameService;",
         "sharedPropertiesTexts",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$TxtProperties;",
         "testStatusProperty",
         "Ljavafx/beans/property/ObjectProperty;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/componenttest/model/ActuatorTestModel$ComponentTestState;",
         "getTestStatusProperty",
         "()Ljavafx/beans/property/ObjectProperty;",
         "testStatusText",
         "getTestTypeVariant",
         "()Lcom/bosch/ebike/diagnostic/bdp/ui/control/templatetiles/TestTileProperty$TestTypeVariant;",
         "testTypeVariantName",
         "",
         "getTestTypeVariantName",
         "()Ljava/lang/String;",
         "typeVariant",
         "Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;",
         "getTypeVariant",
         "()Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;",
         "equals",
         "other",
         "getDiagnosableDevice",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/Diagnosable;",
         "hashCode",
         "",
         "isComponentConnected",
         "Ljavafx/beans/value/ObservableStringValue;",
         "propagateProductNameToDomain",
         "",
         "productName",
         "startSubscriptions",
         "stopSubscriptions",
         "subscribeConnectionStateForBleDevice",
         "boschBleDevice",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BleDevice;",
         "subscribeConnectionStateForComponent",
         "component",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
         "testStatusTextProperty",
         "Companion",
         "ComponentTestState",
         "Provider",
         "bdp-ui"
   }
)
public final class ActuatorTestModel {
   @NotNull
   public static final ActuatorTestModel.Companion Companion = new ActuatorTestModel.Companion(null);
   @NotNull
   private final TestTileProperty.TestTypeVariant testTypeVariant;
   @NotNull
   private final ActuatorTest actuatorTest;
   @NotNull
   private final ParticipantMixin mixin;
   @NotNull
   private final DeviceIdentifierFactory deviceIdentifierFactory;
   @NotNull
   private final ObjectProperty<ActuatorTestModel.ComponentTestState> testStatusProperty;
   @NotNull
   private final StringProperty testStatusText;
   @NotNull
   private final BooleanProperty isComponentConnectedProperty;
   @NotNull
   private final StringProperty productNameObservable;
   @Nullable
   private final ProductNameService productNameService;
   @NotNull
   private final TxtProperties sharedPropertiesTexts;
   private static final Logger LOGGER = LoggerFactory.getLogger(ActuatorTestModel.class);

   @Inject
   private ActuatorTestModel(
      @Assisted TestTileProperty.TestTypeVariant testTypeVariant,
      @Assisted ActuatorTest actuatorTest,
      ParticipantMixin mixin,
      DeviceIdentifierFactory deviceIdentifierFactory,
      DiagnosableProductNameProvider diagnosableProductNameProvider,
      BdPropertiesFactory propertiesFactory
   ) {
      this.testTypeVariant = testTypeVariant;
      this.actuatorTest = actuatorTest;
      this.mixin = mixin;
      this.deviceIdentifierFactory = deviceIdentifierFactory;
      this.testStatusProperty = new SimpleObjectProperty<>(ActuatorTestModel.ComponentTestState.NOT_YET_TESTED);
      this.testStatusText = new SimpleStringProperty();
      this.isComponentConnectedProperty = new SimpleBooleanProperty();
      this.productNameObservable = new SimpleStringProperty("");
      TextProperties var10001 = propertiesFactory.createTextProperties(TxtProperties.class);
      Intrinsics.checkNotNullExpressionValue(var10001, "propertiesFactory.create\u2026xtProperties::class.java)");
      this.sharedPropertiesTexts = (TxtProperties)var10001;
      this.productNameService = diagnosableProductNameProvider.get(this.getDiagnosableDevice());
      this.startSubscriptions();
   }

   @NotNull
   public final TestTileProperty.TestTypeVariant getTestTypeVariant() {
      return this.testTypeVariant;
   }

   @NotNull
   public final ActuatorTest getActuatorTest() {
      return this.actuatorTest;
   }

   @NotNull
   public final ObjectProperty<ActuatorTestModel.ComponentTestState> getTestStatusProperty() {
      return this.testStatusProperty;
   }

   @NotNull
   public final BooleanProperty isComponentConnectedProperty() {
      return this.isComponentConnectedProperty;
   }

   @NotNull
   public final String getTestTypeVariantName() {
      return this.testTypeVariant.name();
   }

   @Nullable
   public final TYPE_VARIANT getTypeVariant() {
      return this.actuatorTest.getTypeVariant();
   }

   @NotNull
   public final ActuatorTestId getActuatorTestId() {
      return this.actuatorTest.getId();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (other != null && Intrinsics.areEqual(this.getClass(), other.getClass())) {
         ActuatorTestModel actuatorTestModel = (ActuatorTestModel)other;
         return this.testTypeVariant == actuatorTestModel.testTypeVariant && this.testStatusProperty.get() == actuatorTestModel.testStatusProperty.get();
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      Object[] var1 = new Object[]{this.testTypeVariant, this.testStatusProperty.get()};
      return Objects.hash(var1);
   }

   public final boolean isTestFailed() {
      return this.testStatusProperty.get() == ActuatorTestModel.ComponentTestState.TEST_FAILED;
   }

   public final boolean isTestSuccessful() {
      return this.testStatusProperty.get() == ActuatorTestModel.ComponentTestState.TEST_SUCCESSFUL;
   }

   public final boolean isTestRunning() {
      return this.testStatusProperty.get() == ActuatorTestModel.ComponentTestState.TEST_RUNNING;
   }

   public final boolean isNotYetTested() {
      return this.testStatusProperty.get() == ActuatorTestModel.ComponentTestState.NOT_YET_TESTED;
   }

   @NotNull
   public final StringProperty testStatusTextProperty() {
      return this.testStatusText;
   }

   @Nullable
   public final DeviceIdentifier getDeviceId() {
      return this.actuatorTest.getDeviceId();
   }

   private final Bus getBus() {
      return this.mixin.getBus();
   }

   @Nullable
   public final Diagnosable getDiagnosableDevice() {
      DeviceIdentifier deviceId = this.getDeviceId();
      DeviceIdentifier var2 = deviceId;
      Diagnosable var23;
      if (var2 instanceof CanDeviceIdentifier) {
         Diagnosable diagnosable = ((CanDeviceIdentifier)deviceId).getDiagnosable();
         if (diagnosable instanceof Battery) {
            Battery[] $i$f$filter = new Battery[]{
               Components.INSTANCE.Battery(((Battery)diagnosable).getId()), Components.INSTANCE.Battery(1 - ((Battery)diagnosable).getId())
            };
            List batteries = CollectionsKt.listOf($i$f$filter);
            Iterable destination$iv$iv = batteries;
            Iterator $i$f$filterTo = destination$iv$iv.iterator();
            Battery result = null;

            while (true) {
               if (!$i$f$filterTo.hasNext()) {
                  break;
               }

               Object var10 = $i$f$filterTo.next();
               Battery it = (Battery)var10;
               int $i$a$$find$ActuatorTestModel$getDiagnosableDevice$result$1 = 0;
               if (Intrinsics.areEqual(this.deviceIdentifierFactory.createDeviceIdentifier(it), deviceId)) {
                  result = (Battery)var10;
                  break;
               }
            }

            if (result == null) {
               LOGGER.error("No battery matches device {}", deviceId);
            }

            var23 = result;
         } else {
            var23 = diagnosable;
         }
      } else {
         if (var2 instanceof BleDeviceIdentifier) {
            List var24 = this.getBus().read(RemoteControl.INSTANCE.getDataPoints().getBleDevices());
            if (var24 == null) {
               var24 = CollectionsKt.emptyList();
            }

            List bleDevices = var24;
            Iterable $this$filter$iv = bleDevices;
            int $i$f$filter = 0;
            Iterable $this$filterTo$iv$iv = $this$filter$iv;
            var destination$iv$iv = new ArrayList();
            int $i$f$filterTo = 0;

            for (Object element$iv$iv : $this$filterTo$iv$iv) {
               BleDevice bleDevice = (BleDevice)element$iv$iv;
               int $i$a$$filter$ActuatorTestModel$getDiagnosableDevice$matchingDevices$1 = 0;
               if (Intrinsics.areEqual(this.deviceIdentifierFactory.createDeviceIdentifier(bleDevice), deviceId)) {
                  destination$iv$iv.add(element$iv$iv);
               }
            }

            List matchingDevices = (List)destination$iv$iv;
            if (matchingDevices.isEmpty()) {
               LOGGER.warn("No matching bleDevice found for {}", deviceId);
            } else {
               if (matchingDevices.size() <= 1) {
                  return (Diagnosable)matchingDevices.get(0);
               }

               LOGGER.warn("Ambiguous bleDevices found for {}", deviceId);
            }

            return null;
         }

         var23 = (Diagnosable)null;
      }

      return var23;
   }

   public final boolean isComponentConnected() {
      return this.isComponentConnectedProperty.get();
   }

   @NotNull
   public final ObservableStringValue productNameObservable() {
      return this.productNameObservable;
   }

   private final void startSubscriptions() {
      Diagnosable diagnosableDevice = this.getDiagnosableDevice();
      if (diagnosableDevice instanceof Component) {
         this.subscribeConnectionStateForComponent((Component)diagnosableDevice);
      } else if (diagnosableDevice instanceof BleDevice) {
         this.subscribeConnectionStateForBleDevice((BleDevice)diagnosableDevice);
      } else if (diagnosableDevice == null) {
         LOGGER.error("Diagnosable is null");
         this.isComponentConnectedProperty.set(false);
      } else {
         LOGGER.error("Unexpected diagnosable {}", diagnosableDevice);
         this.isComponentConnectedProperty.set(false);
      }

      this.productNameObservable.addListener((observable, oldValue, newValue) -> startSubscriptions$lambda$2(this, observable, oldValue, newValue));
      if (this.productNameService != null) {
         this.productNameService.startSubscriptions();
         this.productNameObservable
            .bind(
               Bindings.when(this.isComponentConnectedProperty).then(this.productNameService.productName()).otherwise(this.sharedPropertiesTexts.unknownName())
            );
      }
   }

   private final void subscribeConnectionStateForBleDevice(BleDevice boschBleDevice) {
      this.mixin
         .subscribeToDataPointAndRead(boschBleDevice.getDataPoints().getConnectionState(), new ActuatorTestModel.subscribeConnectionStateForBleDevice$1(this));
   }

   private final void subscribeConnectionStateForComponent(Component component) {
      this.mixin
         .subscribeToDataPointAndRead(
            component.getDataPoints().getComponentConnectedAndFullyReadOut(), new ActuatorTestModel.subscribeConnectionStateForComponent$1(this, component)
         );
   }

   public final void stopSubscriptions() {
      Iterable $this$forEach$iv = this.mixin.getAllOpenSubscriptions();
      int $i$f$forEach = 0;

      for (Object element$iv : $this$forEach$iv) {
         Event it = (Event)element$iv;
         int $i$a$$forEach$ActuatorTestModel$stopSubscriptions$1 = 0;
         this.mixin.unsubscribeAll(it);
      }

      if (this.productNameService != null) {
         this.productNameService.stopSubscriptions();
      }
   }

   private final void propagateProductNameToDomain(String productName) {
      if (StringUtils.isNotBlank(productName)) {
         ActuatorTestId testId = this.getActuatorTestId();
         DeviceIdentifier deviceId = this.getDeviceId();
         SetProductNameParams params = new SetProductNameParams(testId, productName, deviceId);
         this.getBus().rpcSync(SetProductName.INSTANCE, params).observeLeft(EitherUtils.log(LOGGER));
      }
   }

   private static final void startSubscriptions$lambda$2(ActuatorTestModel this$0, ObservableValue var1, String var2, String nv) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      this$0.propagateProductNameToDomain(nv);
   }

   public static final Bus access$getBus(ActuatorTestModel $this) {
      return $this.getBus();
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/view/componenttest/model/ActuatorTestModel$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "bdp-ui"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006\u00a8\u0006\u0007",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/view/componenttest/model/ActuatorTestModel$ComponentTestState;",
            "",
            "(Ljava/lang/String;I)V",
            "NOT_YET_TESTED",
            "TEST_SUCCESSFUL",
            "TEST_FAILED",
            "TEST_RUNNING",
            "bdp-ui"
      }
   )
   public enum ComponentTestState {
      NOT_YET_TESTED,
      TEST_SUCCESSFUL,
      TEST_FAILED,
      TEST_RUNNING;

      private static final ActuatorTestModel.ComponentTestState[] $VALUES = $values();

      private static final ActuatorTestModel.ComponentTestState[] $values() {
         return new ActuatorTestModel.ComponentTestState[]{NOT_YET_TESTED, TEST_SUCCESSFUL, TEST_FAILED, TEST_RUNNING};
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u00a6\u0002\u00a8\u0006\b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/view/componenttest/model/ActuatorTestModel$Provider;",
            "",
            "get",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/view/componenttest/model/ActuatorTestModel;",
            "testTypeVariant",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/control/templatetiles/TestTileProperty$TestTypeVariant;",
            "actuatorTest",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ActuatorTest;",
            "bdp-ui"
      }
   )
   public interface Provider {
      @NotNull
      ActuatorTestModel get(@Nullable TestTileProperty.TestTypeVariant var1, @NotNull ActuatorTest var2);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {"<anonymous>", "", "bleConnectedState", "Lcom/bosch/ebike/bes3/messagebus/BleConnectionStateEnumType$BleConnectionStateEnum;", "invoke"}
   )
   static final class subscribeConnectionStateForBleDevice$1 extends Lambda<Unit> implements Function1<BleConnectionStateEnum, Unit> {
      final ActuatorTestModel this$0;

      subscribeConnectionStateForBleDevice$1(ActuatorTestModel $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      // Kotlin: void invoke() + Bruecke Object invoke(); in Java zusammengefasst
      public final Unit invoke(@Nullable BleConnectionStateEnum bleConnectedState) {
         this.this$0.isComponentConnectedProperty().set(BleConnectionStateEnum.BLE_CONNECTED == bleConnectedState);
         return Unit.INSTANCE;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
      d2 = {"<anonymous>", "", "connectedAndReadOut", "", "invoke", "(Ljava/lang/Boolean;)V"}
   )
   static final class subscribeConnectionStateForComponent$1 extends Lambda<Unit> implements Function1<Boolean, Unit> {
      final ActuatorTestModel this$0;
      final Component $component;

      subscribeConnectionStateForComponent$1(ActuatorTestModel $receiver, Component $component) {
         super(1);
         this.this$0 = $receiver;
         this.$component = $component;
      }

      // Kotlin: void invoke() + Bruecke Object invoke(); in Java zusammengefasst
      public final Unit invoke(@Nullable Boolean connectedAndReadOut) {
         if (!Intrinsics.areEqual(connectedAndReadOut, true)) {
            this.this$0.isComponentConnectedProperty().set(false);
         } else {
            DeviceIdentifier deviceId = this.this$0.getDeviceId();
            if (deviceId instanceof CanDeviceIdentifier) {
               String serialNumber = ActuatorTestModel.access$getBus(this.this$0).read(this.$component.getDataPoints().getSerialNumber());
               if (Intrinsics.areEqual(((CanDeviceIdentifier)deviceId).getSerialNumber(), serialNumber)) {
                  this.this$0.isComponentConnectedProperty().set(true);
               }
            } else {
               this.this$0.isComponentConnectedProperty().set(true);
            }
         }

         return Unit.INSTANCE;
      }
   }
}
