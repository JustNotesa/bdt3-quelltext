package com.bosch.ebike.diagnostic.bdp.ui.view.componenttest.model;

import com.bosch.ebike.bes3.messagebus.SpeedSourceConfigurationEnumType.SpeedSourceConfigurationEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.CanDeviceIdentifier;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.DeviceIdentifier;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.AntiLockBrakeSystem;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ActuatorTest;
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ActuatorTestId;
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ComponentTestList;
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ComponentTestsServiceAddress.DataPoints.ComponentTests;
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ComponentTestsServiceAddress.Events.ComponentTestsHaveBeenReset;
import com.bosch.ebike.diagnostic.bdp.ui.control.templatetiles.TestTileProperty;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.controller.SpeedSensorTestController;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.controller.SpeedSensorTestControllerFactory;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.bus.ParticipantMixin;
import com.bosch.ebike.diagnostic.common.common.concurrent.support.ThreadDispatcher;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import com.google.inject.name.Named;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.stream.Collectors;
import javafx.beans.property.ListProperty;
import javafx.beans.property.ReadOnlyListProperty;
import javafx.beans.property.SimpleListProperty;
import javafx.collections.FXCollections;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
public class ComponentTestsModel {
   private static final Logger LOGGER = LoggerFactory.getLogger(ComponentTestsModel.class);
   private final ListProperty<ComponentTest> componentTestListProperty = new SimpleListProperty<>(
      FXCollections.synchronizedObservableList(FXCollections.observableArrayList())
   );
   @Inject
   @Named("singleThreadedExecutor")
   private ExecutorService executorService;
   private ThreadDispatcher<Unit> unitThreadDispatcher = null;
   @Inject
   private Bus bus;
   @Inject
   protected ParticipantMixin participantMixin;
   @Inject
   private SpeedSensorTestControllerFactory speedSensorTestControllerFactory;
   private SpeedSensorTestController reedSensorSpeedTestController = null;
   private SpeedSensorTestController rimSensorSpeedTestController = null;
   private SpeedSensorTestController absRearSensorSpeedTestController = null;
   @Inject
   private ActuatorTestModel.Provider actuatorTestModelProvider;
   private final List<Component> sortedComponents = List.of(
      RemoteControl.INSTANCE, DriveUnit.INSTANCE, Components.INSTANCE.Battery(0), Components.INSTANCE.Battery(1), AntiLockBrakeSystem.INSTANCE
   );
   private final Comparator<ComponentTest> componentTestComparator = (t1, t2) -> {
      if (this.sortedComponents.contains(t1.getComponent())) {
         int idx1 = this.sortedComponents.indexOf(t1.getComponent());
         if (this.sortedComponents.contains(t2.getComponent())) {
            int idx2 = this.sortedComponents.indexOf(t2.getComponent());
            return idx1 - idx2;
         } else {
            return -1000;
         }
      } else {
         return 1000;
      }
   };

   public ReadOnlyListProperty<ComponentTest> componentTestListProperty() {
      return this.componentTestListProperty;
   }

   public void recreateComponentTestList() {
      if (Objects.isNull(this.reedSensorSpeedTestController)) {
         this.reedSensorSpeedTestController = this.speedSensorTestControllerFactory.get(SpeedSourceConfigurationEnum.REED);
      }

      if (Objects.isNull(this.rimSensorSpeedTestController)) {
         this.rimSensorSpeedTestController = this.speedSensorTestControllerFactory.get(SpeedSourceConfigurationEnum.RIM_MAGNET);
      }

      if (Objects.isNull(this.unitThreadDispatcher)) {
         this.unitThreadDispatcher = new ThreadDispatcher<>(this.executorService::submit, this::initComponentTestList);
      }

      if (Objects.isNull(this.absRearSensorSpeedTestController)) {
         this.absRearSensorSpeedTestController = this.speedSensorTestControllerFactory.get(SpeedSourceConfigurationEnum.ABS_REAR);
      }

      this.unitThreadDispatcher.callOnThread(null);
   }

   private void initComponentTestList(Unit unit) {
      this.participantMixin.unsubscribeAllFromDataPoint(ComponentTests.INSTANCE);
      this.participantMixin.unsubscribeAll(ComponentTestsHaveBeenReset.INSTANCE);
      this.componentTestListProperty.setAll(Collections.emptyList());
      this.participantMixin.subscribeToDataPointAndRead(ComponentTests.INSTANCE, this::onComponentTestChanged);
      this.participantMixin.subscribe(ComponentTestsHaveBeenReset.INSTANCE, this::resetComponentTests);
   }

   private void onComponentTestChanged(ComponentTestList componentTestList) {
      if (!this.changeDetected(this.componentTestListProperty.get(), componentTestList)) {
         LOGGER.debug("No change in component test list detected -- skipping...");
      } else {
         ArrayList<ComponentTest> mergedComponentTests = new ArrayList<>();
         List<Component> componentsWithExistingTests = this.componentTestListProperty.stream().map(ComponentTest::getComponent).toList();

         for (Component component : componentTestList.getComponents().stream().filter(componentx -> !componentsWithExistingTests.contains(componentx)).toList()) {
            if (componentTestList.getTestForComponent(component) != null) {
               mergedComponentTests.add(this.createComponentTest(component, componentTestList));
            }
         }

         List<ActuatorTestModel> currentActuatorTestModels = this.componentTestListProperty
            .stream()
            .flatMap(test -> test.getActuatorTestModelList().stream())
            .toList();
         List<ActuatorTest> currentActuatorTests = currentActuatorTestModels.stream().map(ActuatorTestModel::getActuatorTest).toList();
         componentTestList.getAllComponentTests()
            .forEach(
               componentTest -> {
                  Optional<ComponentTest> matchingComponentTestOptional = this.componentTestListProperty
                     .stream()
                     .filter(test -> test.getComponent().equals(componentTest.getComponent()))
                     .findFirst();
                  if (matchingComponentTestOptional.isPresent()) {
                     ComponentTest matchingComponentTest = matchingComponentTestOptional.get();
                     componentTest.getActuatorTests().forEach(actuatorTest -> {
                        if (!currentActuatorTests.contains(actuatorTest)) {
                           TestTileProperty.TestTypeVariant testTypeVariant = this.getTestTypeVariantForActuatorTestId(actuatorTest.getId());
                           matchingComponentTest.getActuatorTestModelList().add(this.actuatorTestModelProvider.get(testTypeVariant, actuatorTest));
                        }
                     });
                     mergedComponentTests.add(matchingComponentTest);
                  }
               }
            );
         mergedComponentTests.sort(this.componentTestComparator);
         this.componentTestListProperty.setAll(mergedComponentTests);
      }
   }

   protected void resetComponentTests(Unit u) {
      List<ComponentTest> tempList = new ArrayList<>();
      ComponentTestList componentTestList = Objects.requireNonNull(this.participantMixin.getBus().read(ComponentTests.INSTANCE));

      for (Component component : componentTestList.getComponents()) {
         tempList.add(this.createComponentTest(component, componentTestList));
      }

      tempList.sort(this.componentTestComparator);
      this.componentTestListProperty.setAll(tempList);
   }

   boolean changeDetected(List<ComponentTest> testList, ComponentTestList otherTestList) {
      if (testList.size() != otherTestList.getAllComponentTests().size()) {
         return true;
      }

      Set<ActuatorTestId> actuatorTestIds = testList.stream()
         .flatMap(t -> t.getActuatorTestModelList().stream().map(ActuatorTestModel::getActuatorTestId))
         .collect(Collectors.toSet());
      Set<ActuatorTestId> otherActuatorTestIds = otherTestList.getAllComponentTests()
         .stream()
         .flatMap(t -> t.getActuatorTests().stream().map(ActuatorTest::getId))
         .collect(Collectors.toSet());
      Set<DeviceIdentifier> actuatorTestDeviceIds = testList.stream()
         .flatMap(t -> t.getActuatorTestModelList().stream().map(ActuatorTestModel::getDeviceId))
         .filter(Objects::nonNull)
         .map(this::clearProductCode)
         .collect(Collectors.toSet());
      Set<DeviceIdentifier> otherActuatorTestDeviceIds = otherTestList.getAllComponentTests()
         .stream()
         .flatMap(t -> t.getActuatorTests().stream().map(ActuatorTest::getDeviceId))
         .map(this::clearProductCode)
         .collect(Collectors.toSet());
      return !actuatorTestIds.equals(otherActuatorTestIds) || !actuatorTestDeviceIds.equals(otherActuatorTestDeviceIds);
   }

   private DeviceIdentifier clearProductCode(DeviceIdentifier it) {
      return it instanceof CanDeviceIdentifier canDeviceIdentifier ? canDeviceIdentifier.clearProductCode() : it;
   }

   private ComponentTest createComponentTest(Component component, ComponentTestList componentTestList) {
      List<ActuatorTestModel> actuatorTestModelList = new ArrayList<>();
      Optional.ofNullable(componentTestList.getTestForComponent(component))
         .ifPresent(componentTest -> componentTest.getActuatorTests().stream().sorted(Comparator.comparing(ActuatorTest::getId)).forEach(actuatorTest -> {
            TestTileProperty.TestTypeVariant testTypeVariant = this.getTestTypeVariantForActuatorTestId(actuatorTest.getId());
            actuatorTestModelList.add(this.actuatorTestModelProvider.get(testTypeVariant, actuatorTest));
         }));
      TYPE_VARIANT subtypeVariant = this.bus.read(component.getDataPoints().getTypeVariant());
      TYPE type = subtypeVariant == null ? null : subtypeVariant.getType();
      return new ComponentTest(component, type, subtypeVariant, actuatorTestModelList);
   }

   @NotNull
   private TestTileProperty.TestTypeVariant getTestTypeVariantForActuatorTestId(ActuatorTestId actuatorTestId) {
      return switch (actuatorTestId) {
         case BRC_BUTTON_TEST, BRC3300_BUTTON_TEST, BBP_BUTTON_TEST -> TestTileProperty.TestTypeVariant.KEYS;
         case BRC_LED_TEST, BBP_LED_TEST -> TestTileProperty.TestTypeVariant.LED;
         case BRC_LCD_TEST -> TestTileProperty.TestTypeVariant.LCD;
         case AMBIENT_LIGHT_SENSOR_TEST -> TestTileProperty.TestTypeVariant.AMBIENT_LIGHT_SENSOR;
         case REED_SPEED_SENSOR_TEST -> TestTileProperty.TestTypeVariant.REED_SENSOR;
         case RIM_SPEED_SENSOR_TEST -> TestTileProperty.TestTypeVariant.RIM_SENSOR;
         case LIGHT_POWER_PORT_TEST -> TestTileProperty.TestTypeVariant.LIGHT_POWER_PORT;
         case ABS_WSS_TEST -> TestTileProperty.TestTypeVariant.ABS_WSS;
         case ABS_REAR_SENSOR_TEST -> TestTileProperty.TestTypeVariant.ABS_REAR_SENSOR;
      };
   }
}
