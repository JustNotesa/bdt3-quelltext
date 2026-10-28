package com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Bike;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.DeviceIdentifier;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl.MiniRemote;
import com.bosch.ebike.diagnostic.common.bus.AbstractParticipant;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.concurrent.Task;
import com.bosch.ebike.diagnostic.common.common.concurrent.TaskFactory;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.service.bes3.bikesession.BikeSessionService;
import com.bosch.ebike.diagnostic.service.bes3.bikesession.BikeSession.State;
import com.google.inject.Inject;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.stream.Collectors;
import kotlin.Unit;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ComponentTestsService extends AbstractParticipant {
   private static final Logger LOGGER = LoggerFactory.getLogger(ComponentTestsService.class);
   private Task<Void> updateResultTask = null;
   @Inject
   private TaskFactory taskFactory;
   @Inject
   private ComponentTestsFactory testsFactory;
   @Inject
   private BikeSessionService bikeSessionService;
   private ComponentTestList componentTestList = new ComponentTestList(Map.of());
   private ComponentTestResultList componentTestResultList = new ComponentTestResultList(List.of());
   private final BiConsumer<ActuatorTestStepId, ActuatorTestStepResult> actuatorTestStepResultChangeListener = (stepId, stepResult) -> this.publishTestResultChangedEvent();
   boolean testResultResetOngoing = false;

   public ComponentTestsService() {
      super(ComponentTestsServiceAddress.INSTANCE, List.of());
   }

   @Override
   protected void doInit() {
      this.registerMethods();
      this.registerDataPoints();
      this.createSubscriptions();
   }

   private void registerMethods() {
      this.registerMethodWrapped(ComponentTestsServiceAddress.Methods.SetStepTestResult.INSTANCE, this::setStepTestResult);
      this.registerMethodWrapped(ComponentTestsServiceAddress.Methods.SetTestNote.INSTANCE, this::setTestNote);
      this.registerMethodWrapped(ComponentTestsServiceAddress.Methods.SetProductName.INSTANCE, this::setProductName);
      this.registerMethodWrapped(ComponentTestsServiceAddress.Methods.ResetTestsAndResults.INSTANCE, u -> {
         this.resetTestsAndResults();
         return Unit.INSTANCE;
      });
   }

   private void registerDataPoints() {
      this.registerDataPoint(ComponentTestsServiceAddress.DataPoints.ComponentTests.INSTANCE, this.componentTestList);
      this.registerDataPoint(ComponentTestsServiceAddress.DataPoints.ComponentTestResults.INSTANCE, this.componentTestResultList);
   }

   private void createSubscriptions() {
      this.subscribeToDataPointAndRead(Bike.INSTANCE.getDataPoints().getBikeConnectedAndReadOut(), this::onBikeConnectedAndReadOut);
      this.subscribeToDataPoint(RemoteControl.INSTANCE.getDataPoints().getConfiguredMiniRemotes(), this::onConfiguredMiniRemotesChange);
      this.bikeSessionService.registerForBikeSessionChanges(bikeSession -> {
         if (bikeSession.getState() == State.CLOSED) {
            this.clearTestsAndResults();
         }
      });
   }

   private void onConfiguredMiniRemotesChange(List<MiniRemote> miniRemoteList) {
      if (!miniRemoteList.isEmpty()) {
         this.updateComponentTestList();
      }
   }

   private void onBikeConnectedAndReadOut(Boolean isReadOut) {
      if (Boolean.TRUE.equals(isReadOut)) {
         this.updateComponentTestList();
      }
   }

   private void updateComponentTestList() {
      Either<ErrorResult, List<Component>> connectedComponentsResult = this.bus
         .rpcSync(Bike.INSTANCE.getMethods().getGetConnectedBikeComponentsInApplication());
      connectedComponentsResult.mapRight(
            currentComponents -> currentComponents.stream()
               .filter(component -> this.bus.read(component.getDataPoints().getComponentConnectedAndFullyReadOut()))
               .toList()
         )
         .handleRight(
            currentComponents -> {
               List<ComponentTest> addedComponentTests = this.testsFactory.getComponentTests(currentComponents);
               List<ComponentTest> newComponentTests = ComponentTestHelper.getNewComponentTests(this.componentTestList, addedComponentTests);
               if (!newComponentTests.isEmpty()) {
                  this.componentTestList = ComponentTestHelper.mergeAddedTestsToCurrentList(this.componentTestList, newComponentTests);
                  List<ComponentTestResult> testResultsToAdd = newComponentTests.stream()
                     .map(ComponentTestResultHelper::createComponentTestResult)
                     .collect(Collectors.toList());
                  this.componentTestResultList = ComponentTestResultHelper.addResultsToList(this.componentTestResultList, testResultsToAdd);
                  this.setupChangeEvents();
                  this.update(ComponentTestsServiceAddress.DataPoints.ComponentTests.INSTANCE, this.componentTestList);
                  this.publishTestResultChangedEvent();
               }
            }
         );
   }

   private void clearTestsAndResults() {
      this.clearComponentTestList();
      this.clearComponentTestResultList();
   }

   private void clearComponentTestList() {
      this.componentTestList = new ComponentTestList(Map.of());
      this.update(ComponentTestsServiceAddress.DataPoints.ComponentTests.INSTANCE, this.componentTestList);
      LOGGER.debug("Reset of component test list");
   }

   private void clearComponentTestResultList() {
      this.componentTestResultList = new ComponentTestResultList(List.of());
      this.publishTestResultChangedEvent();
      LOGGER.debug("Reset of component test result list");
   }

   protected List<ActuatorTestResult> getTestsResultsForComponent(Component component) {
      ComponentTestResult componentTest = this.componentTestResultList.getTestResult(component);
      return componentTest == null ? List.of() : componentTest.getActuatorTestResults();
   }

   protected Unit setTestNote(SetTestNoteParams params) {
      ActuatorTestId testId = params.getTestId();
      String note = params.getNote();
      DeviceIdentifier deviceId = params.getDeviceId();
      this.componentTestResultList.getAllResults().forEach(t -> {
         ActuatorTestResult actuatorTest = t.getTestResult(testId, deviceId);
         if (actuatorTest != null) {
            actuatorTest.setNote(note);
            if (this.testPerformed(actuatorTest)) {
               this.delayedTestResultChangedUpdate();
            }
         }
      });
      return Unit.INSTANCE;
   }

   protected void delayedTestResultChangedUpdate() {
      if (this.updateResultTask != null && !this.updateResultTask.isDone()) {
         this.updateResultTask.cancel();
      }

      this.updateResultTask = this.taskFactory
         .create("delayedResultUpdate")
         .background(this::publishTestResultChangedEvent)
         .onCancel(() -> LOGGER.debug("DelayedResultUpdate_Cancelled"))
         .executeWithDelay(1000L);
   }

   protected Unit setProductName(SetProductNameParams params) {
      ActuatorTestId testId = params.getTestId();
      String productName = params.getComponentName();
      DeviceIdentifier deviceId = params.getDeviceId();
      this.componentTestResultList.getAllResults().forEach(t -> {
         ActuatorTestResult actuatorTest = t.getTestResult(testId, deviceId);
         if (actuatorTest != null) {
            actuatorTest.setProductName(productName);
         }
      });
      return Unit.INSTANCE;
   }

   private boolean testPerformed(ActuatorTestResult testResult) {
      return testResult.getTestResult() != ActuatorTestResult.TestResult.NOT_PERFORMED;
   }

   protected Unit setStepTestResult(SetStepTestResultParams params) {
      ActuatorTestStepId stepId = params.getStepId();
      ActuatorTestStepResult stepResult = params.getStepResult();
      DeviceIdentifier deviceId = params.getDeviceId();
      this.componentTestResultList
         .getAllResults()
         .forEach(
            componentTestResult -> {
               ActuatorTestResult testResult = componentTestResult.getTestResult(stepId, deviceId);
               if (testResult != null) {
                  testResult.setStepResult(stepId, stepResult);
                  ActuatorTestId testId = testResult.getActuatorTestId();
                  Component component = componentTestResult.getComponent();
                  LOGGER.info(
                     "Updated result of step {} in actuator test {} for component {} to {}", stepId, testId, component.getClass().getSimpleName(), stepResult
                  );
               }
            }
         );
      return Unit.INSTANCE;
   }

   protected void resetTestsAndResults() {
      this.testResultResetOngoing = true;
      this.componentTestList = new ComponentTestList(Map.of());
      this.updateComponentTestList();
      this.componentTestResultList = ComponentTestResultHelper.createComponentTestResultList(this.componentTestList);
      this.setupChangeEvents();
      this.silentUpdate(ComponentTestsServiceAddress.DataPoints.ComponentTestResults.INSTANCE, this.componentTestResultList);
      this.bus.publish(ComponentTestsServiceAddress.Events.ComponentTestsHaveBeenReset.INSTANCE);
      this.testResultResetOngoing = false;
   }

   private void setupChangeEvents() {
      this.componentTestResultList
         .getAllResults()
         .forEach(
            componentTestResult -> componentTestResult.getActuatorTestResults()
               .forEach(actuatorTestResult -> actuatorTestResult.addStepResultChangeListener(this.actuatorTestStepResultChangeListener))
         );
   }

   private void publishTestResultChangedEvent() {
      if (!this.testResultResetOngoing) {
         this.update(ComponentTestsServiceAddress.DataPoints.ComponentTestResults.INSTANCE, this.componentTestResultList);
      }
   }
}
