package com.bosch.ebike.diagnostic.bdp.communication.adapter.servicebook;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.AntiLockBrakeSystem;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.ConnectModule;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.HeadUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ActuatorTest;
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ActuatorTestId;
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ActuatorTestResult;
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ActuatorTestStepId;
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ActuatorTestStepResult;
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ComponentTestResult;
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ComponentTestResultList;
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ActuatorTestResult.TestResult;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.EntryDetail.ActuatorTestDetails;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.BikeInformation;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.EntryDetails;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.EntryDetailsActuatorTest;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.EntryDetailsActuatorTestStep;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.EntryDetailsActuatorTestStepStepResults;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.ServiceBookOverallResult;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.ServiceBookTestName;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.ServiceBookTypeVariant;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.ServiceRecordResponseItem;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.StepResult;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0003J4\u0010\u0010\u001a\u00020\u00112\u0018\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00070\u00140\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0017\u001a\u00020\u0015H\u0002J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u001a\u0010\u001e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001a\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u0015H\u0002J\u000e\u0010 \u001a\u00020!2\u0006\u0010\u001a\u001a\u00020\u001dJ\"\u0010\"\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00070\u00140#2\u0006\u0010$\u001a\u00020!H\u0002J\u0010\u0010%\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u0007H\u0002J\u0010\u0010'\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u0006H\u0002J\u0010\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+H\u0002J\u0010\u0010,\u001a\u00020)2\u0006\u0010*\u001a\u00020+H\u0002J\u0010\u0010-\u001a\u00020)2\u0006\u0010*\u001a\u00020+H\u0002J\u0010\u0010.\u001a\u00020)2\u0006\u0010*\u001a\u00020+H\u0002J\u0012\u0010/\u001a\u0004\u0018\u00010\t2\u0006\u00100\u001a\u00020\nH\u0002J\u0010\u00101\u001a\u00020)2\u0006\u0010*\u001a\u00020+H\u0002J\u0012\u00102\u001a\u0004\u0018\u00010\n2\u0006\u00103\u001a\u00020\tH\u0002J\u0010\u00104\u001a\u00020\u00022\u0006\u0010*\u001a\u00020+H\u0014J\u0012\u00105\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001a\u001a\u00020\u001dH\u0002J.\u00106\u001a\u0002072\u0006\u00108\u001a\u00020\u00022\b\u00109\u001a\u0004\u0018\u00010:2\b\u0010;\u001a\u0004\u0018\u00010:2\b\u0010<\u001a\u0004\u0018\u00010:H\u0016J\u0010\u0010=\u001a\u00020\u000f2\u0006\u0010>\u001a\u00020\u000eH\u0002R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0005X\u0080\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006?",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/communication/adapter/servicebook/ComponentTestDetailsConverter;",
         "Lcom/bosch/ebike/diagnostic/bdp/communication/adapter/servicebook/DetailsConverter;",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/EntryDetail$ActuatorTestDetails;",
         "()V",
         "obcStepResultToBdpStepResult",
         "",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/StepResult;",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ActuatorTestStepResult;",
         "obcTestNameToActuatorTestId",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookTestName;",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ActuatorTestId;",
         "getObcTestNameToActuatorTestId$bdp_communication_adapter",
         "()Ljava/util/Map;",
         "testResultToOverallResult",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ActuatorTestResult$TestResult;",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookOverallResult;",
         "addToListIfPresent",
         "",
         "list",
         "",
         "Lkotlin/Pair;",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ActuatorTestStepId;",
         "result",
         "stepId",
         "createActuatorTest",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ActuatorTest;",
         "test",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/EntryDetailsActuatorTestStep;",
         "createActuatorTestResult",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ActuatorTestResult;",
         "createResultIfMatches",
         "desiredStepId",
         "createStepResults",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/EntryDetailsActuatorTestStepStepResults;",
         "extractStepIdsAndResult",
         "",
         "stepResults",
         "fromBdpStepResult",
         "stepResult",
         "fromObcStepResult",
         "getAbsTestResults",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ComponentTestResult;",
         "item",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceRecordResponseItem;",
         "getBattery0TestResults",
         "getBattery1TestResults",
         "getDriveUnitTestResults",
         "getObcTestName",
         "id",
         "getRemoteControlTestResults",
         "getTestId",
         "testName",
         "toBdpDetailsFromVersionOne",
         "toEntryDetailsActuatorTestStep",
         "toObcDetails",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/EntryDetails;",
         "entryDetails",
         "bdpVersion",
         "",
         "brandName",
         "oemBikeId",
         "toOverallResult",
         "testResult",
         "bdp-communication-adapter"
   }
)
@ExperimentalUnsignedTypes
public final class ComponentTestDetailsConverter extends DetailsConverter<ActuatorTestDetails> {
   @NotNull
   private final Map<ServiceBookTestName, ActuatorTestId> obcTestNameToActuatorTestId;
   @NotNull
   private final Map<TestResult, ServiceBookOverallResult> testResultToOverallResult;
   @NotNull
   private final Map<StepResult, ActuatorTestStepResult> obcStepResultToBdpStepResult;

   public ComponentTestDetailsConverter() {
      Pair[] pairs = new Pair[]{
         TuplesKt.to(ServiceBookTestName.aBSREARSENSORTEST, ActuatorTestId.ABS_REAR_SENSOR_TEST),
         TuplesKt.to(ServiceBookTestName.aBSWSSTEST, ActuatorTestId.ABS_WSS_TEST),
         TuplesKt.to(ServiceBookTestName.bBPBUTTONTEST, ActuatorTestId.BBP_BUTTON_TEST),
         TuplesKt.to(ServiceBookTestName.bBPLEDTEST, ActuatorTestId.BBP_LED_TEST),
         TuplesKt.to(ServiceBookTestName.bDULIGHTPOWERPORTTEST, ActuatorTestId.LIGHT_POWER_PORT_TEST),
         TuplesKt.to(ServiceBookTestName.bDUREEDSPEEDSENSORTEST, ActuatorTestId.REED_SPEED_SENSOR_TEST),
         TuplesKt.to(ServiceBookTestName.bDURIMSPEEDSENSORTEST, ActuatorTestId.RIM_SPEED_SENSOR_TEST),
         TuplesKt.to(ServiceBookTestName.bRCBUTTONTEST, ActuatorTestId.BRC_BUTTON_TEST),
         TuplesKt.to(ServiceBookTestName.bRCLEDTEST, ActuatorTestId.BRC_LED_TEST),
         TuplesKt.to(ServiceBookTestName.bRCLCDTEST, ActuatorTestId.BRC_LCD_TEST),
         TuplesKt.to(ServiceBookTestName.bRC3300BUTTONTEST, ActuatorTestId.BRC3300_BUTTON_TEST),
         TuplesKt.to(ServiceBookTestName.bRCAMBIENTLIGHTSENSORTEST, ActuatorTestId.AMBIENT_LIGHT_SENSOR_TEST)
      };
      this.obcTestNameToActuatorTestId = MapsKt.mapOf(pairs);
      pairs = new Pair[]{
         TuplesKt.to(TestResult.NOT_PERFORMED, ServiceBookOverallResult.nOTPERFORMED),
         TuplesKt.to(TestResult.SUCCESS_INCOMPLETE, ServiceBookOverallResult.sUCCESSINCOMPLETE),
         TuplesKt.to(TestResult.SUCCESS, ServiceBookOverallResult.sUCCESS),
         TuplesKt.to(TestResult.FAILURE, ServiceBookOverallResult.fAILURE)
      };
      this.testResultToOverallResult = MapsKt.mapOf(pairs);
      pairs = new Pair[]{
         TuplesKt.to(StepResult.nOTTESTED, ActuatorTestStepResult.NOT_TESTED),
         TuplesKt.to(StepResult.sUCCESS, ActuatorTestStepResult.SUCCESS),
         TuplesKt.to(StepResult.fAILURE, ActuatorTestStepResult.FAILURE)
      };
      this.obcStepResultToBdpStepResult = MapsKt.mapOf(pairs);
   }

   @NotNull
   public final Map<ServiceBookTestName, ActuatorTestId> getObcTestNameToActuatorTestId$bdp_communication_adapter() {
      return this.obcTestNameToActuatorTestId;
   }

   @NotNull
   public EntryDetails toObcDetails(
      @NotNull ActuatorTestDetails entryDetails, @Nullable String bdpVersion, @Nullable String brandName, @Nullable String oemBikeId
   ) {
      Intrinsics.checkNotNullParameter(entryDetails, "entryDetails");
      Object remoteControl = null;
      Object driveUnit = null;
      Object battery1 = null;
      Object battery2 = null;
      Object headUnit = null;
      Object abs = null;
      Object connectModule = null;
      Iterable $this$forEach$iv = entryDetails.getComponentTestResultList().getAllResults();

      for (Object element$iv : $this$forEach$iv) {
         ComponentTestResult entry = (ComponentTestResult)element$iv;
         Object collectedStepsRaw = entry.getActuatorTestResults()
            .stream()
            .map(it -> ComponentTestDetailsConverter.toObcDetails$lambda$1$lambda$0(this, it))
            .collect(Collectors.toList());
         Intrinsics.checkNotNullExpressionValue(collectedStepsRaw, "entry.actuatorTestResult\u2026lect(Collectors.toList())");
         List steps = CollectionsKt.filterNotNull((Iterable)collectedStepsRaw);
         Component component = entry.getComponent();
         if (component instanceof RemoteControl) {
            remoteControl = steps;
         } else if (component instanceof DriveUnit) {
            driveUnit = steps;
         } else if (Intrinsics.areEqual(component, Components.INSTANCE.Battery(0))) {
            battery1 = steps;
         } else if (Intrinsics.areEqual(component, Components.INSTANCE.Battery(1))) {
            battery2 = steps;
         } else if (component instanceof HeadUnit) {
            headUnit = steps;
         } else if (component instanceof AntiLockBrakeSystem) {
            abs = steps;
         } else if (component instanceof ConnectModule) {
            connectModule = steps;
         }
      }

      EntryDetailsActuatorTest details = new EntryDetailsActuatorTest(
         (List<EntryDetailsActuatorTestStep>)remoteControl,
         (List<EntryDetailsActuatorTestStep>)driveUnit,
         (List<EntryDetailsActuatorTestStep>)battery1,
         (List<EntryDetailsActuatorTestStep>)battery2,
         (List<EntryDetailsActuatorTestStep>)headUnit,
         (List<EntryDetailsActuatorTestStep>)abs,
         (List<EntryDetailsActuatorTestStep>)connectModule
      );
      BikeInformation bikeInformation = this.getBikeDetails(brandName, oemBikeId);
      return new EntryDetails(2, bdpVersion, bikeInformation, details, null, null, null, null, null, 496, null);
   }

   @NotNull
   protected ActuatorTestDetails toBdpDetailsFromVersionOne(@NotNull ServiceRecordResponseItem item) {
      Intrinsics.checkNotNullParameter(item, "item");
      ComponentTestResult bbp0Result = this.getBattery0TestResults(item);
      ComponentTestResult bbp1Result = this.getBattery1TestResults(item);
      ComponentTestResult brcResult = this.getRemoteControlTestResults(item);
      ComponentTestResult bduResult = this.getDriveUnitTestResults(item);
      ComponentTestResult absResult = this.getAbsTestResults(item);
      ComponentTestResult[] componentTestResults = new ComponentTestResult[]{bbp0Result, bbp1Result, brcResult, bduResult, absResult};
      ComponentTestResultList actuatorTestResultList = new ComponentTestResultList(CollectionsKt.listOf(componentTestResults));
      return new ActuatorTestDetails(actuatorTestResultList);
   }

   private final ComponentTestResult getAbsTestResults(ServiceRecordResponseItem item) {
      List steps;
      Component component;
      label26: {
         component = AntiLockBrakeSystem.INSTANCE;
         EntryDetailsActuatorTest actuatorTest = item.getAttributes().getDetails().getActuatorTest();
         if (actuatorTest != null) {
            steps = actuatorTest.getAntiLockBrakeSystem();
            if (steps != null) {
               Iterable $this$mapNotNull$iv = steps;
               Component componentCopy = component;
               Iterable $this$mapNotNullTo$iv$iv = $this$mapNotNull$iv;
               var destination$iv$iv = new ArrayList();
               Iterable $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;

               for (Object element$iv$iv$iv : $this$forEach$iv$iv$iv) {
                  Object element$iv$iv = element$iv$iv$iv;
                  EntryDetailsActuatorTestStep test = (EntryDetailsActuatorTestStep)element$iv$iv;
                  ActuatorTestResult actuatorTestResult = this.createActuatorTestResult(test);
                  if (actuatorTestResult != null) {
                     Object it$iv$iv = actuatorTestResult;
                     destination$iv$iv.add(it$iv$iv);
                  }
               }

               steps = (List)destination$iv$iv;
               component = componentCopy;
               break label26;
            }
         }

         steps = CollectionsKt.emptyList();
      }

      List resultSteps = steps;
      Component resultComponent = component;
      return new ComponentTestResult(resultComponent, resultSteps);
   }

   private final ComponentTestResult getDriveUnitTestResults(ServiceRecordResponseItem item) {
      List steps;
      Component component;
      label26: {
         component = DriveUnit.INSTANCE;
         EntryDetailsActuatorTest actuatorTest = item.getAttributes().getDetails().getActuatorTest();
         if (actuatorTest != null) {
            steps = actuatorTest.getDriveUnit();
            if (steps != null) {
               Iterable $this$mapNotNull$iv = steps;
               Component componentCopy = component;
               Iterable $this$mapNotNullTo$iv$iv = $this$mapNotNull$iv;
               var destination$iv$iv = new ArrayList();
               Iterable $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;

               for (Object element$iv$iv$iv : $this$forEach$iv$iv$iv) {
                  Object element$iv$iv = element$iv$iv$iv;
                  EntryDetailsActuatorTestStep test = (EntryDetailsActuatorTestStep)element$iv$iv;
                  ActuatorTestResult actuatorTestResult = this.createActuatorTestResult(test);
                  if (actuatorTestResult != null) {
                     Object it$iv$iv = actuatorTestResult;
                     destination$iv$iv.add(it$iv$iv);
                  }
               }

               steps = (List)destination$iv$iv;
               component = componentCopy;
               break label26;
            }
         }

         steps = CollectionsKt.emptyList();
      }

      List resultSteps = steps;
      Component resultComponent = component;
      return new ComponentTestResult(resultComponent, resultSteps);
   }

   private final ComponentTestResult getRemoteControlTestResults(ServiceRecordResponseItem item) {
      List steps;
      Component component;
      label26: {
         component = RemoteControl.INSTANCE;
         EntryDetailsActuatorTest actuatorTest = item.getAttributes().getDetails().getActuatorTest();
         if (actuatorTest != null) {
            steps = actuatorTest.getRemoteControl();
            if (steps != null) {
               Iterable $this$mapNotNull$iv = steps;
               Component componentCopy = component;
               Iterable $this$mapNotNullTo$iv$iv = $this$mapNotNull$iv;
               var destination$iv$iv = new ArrayList();
               Iterable $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;

               for (Object element$iv$iv$iv : $this$forEach$iv$iv$iv) {
                  Object element$iv$iv = element$iv$iv$iv;
                  EntryDetailsActuatorTestStep test = (EntryDetailsActuatorTestStep)element$iv$iv;
                  ActuatorTestResult actuatorTestResult = this.createActuatorTestResult(test);
                  if (actuatorTestResult != null) {
                     Object it$iv$iv = actuatorTestResult;
                     destination$iv$iv.add(it$iv$iv);
                  }
               }

               steps = (List)destination$iv$iv;
               component = componentCopy;
               break label26;
            }
         }

         steps = CollectionsKt.emptyList();
      }

      List resultSteps = steps;
      Component resultComponent = component;
      return new ComponentTestResult(resultComponent, resultSteps);
   }

   private final ComponentTestResult getBattery0TestResults(ServiceRecordResponseItem item) {
      List steps;
      Component component;
      label26: {
         component = Components.INSTANCE.Battery(0);
         EntryDetailsActuatorTest actuatorTest = item.getAttributes().getDetails().getActuatorTest();
         if (actuatorTest != null) {
            steps = actuatorTest.getBattery1();
            if (steps != null) {
               Iterable $this$mapNotNull$iv = steps;
               Component componentCopy = component;
               Iterable $this$mapNotNullTo$iv$iv = $this$mapNotNull$iv;
               var destination$iv$iv = new ArrayList();
               Iterable $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;

               for (Object element$iv$iv$iv : $this$forEach$iv$iv$iv) {
                  Object element$iv$iv = element$iv$iv$iv;
                  EntryDetailsActuatorTestStep test = (EntryDetailsActuatorTestStep)element$iv$iv;
                  ActuatorTestResult actuatorTestResult = this.createActuatorTestResult(test);
                  if (actuatorTestResult != null) {
                     Object it$iv$iv = actuatorTestResult;
                     destination$iv$iv.add(it$iv$iv);
                  }
               }

               steps = (List)destination$iv$iv;
               component = componentCopy;
               break label26;
            }
         }

         steps = CollectionsKt.emptyList();
      }

      List resultSteps = steps;
      Component resultComponent = component;
      return new ComponentTestResult(resultComponent, resultSteps);
   }

   private final ComponentTestResult getBattery1TestResults(ServiceRecordResponseItem item) {
      List steps;
      Component component;
      label26: {
         component = Components.INSTANCE.Battery(1);
         EntryDetailsActuatorTest actuatorTest = item.getAttributes().getDetails().getActuatorTest();
         if (actuatorTest != null) {
            steps = actuatorTest.getBattery2();
            if (steps != null) {
               Iterable $this$mapNotNull$iv = steps;
               Component componentCopy = component;
               Iterable $this$mapNotNullTo$iv$iv = $this$mapNotNull$iv;
               var destination$iv$iv = new ArrayList();
               Iterable $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;

               for (Object element$iv$iv$iv : $this$forEach$iv$iv$iv) {
                  Object element$iv$iv = element$iv$iv$iv;
                  EntryDetailsActuatorTestStep test = (EntryDetailsActuatorTestStep)element$iv$iv;
                  ActuatorTestResult actuatorTestResult = this.createActuatorTestResult(test);
                  if (actuatorTestResult != null) {
                     Object it$iv$iv = actuatorTestResult;
                     destination$iv$iv.add(it$iv$iv);
                  }
               }

               steps = (List)destination$iv$iv;
               component = componentCopy;
               break label26;
            }
         }

         steps = CollectionsKt.emptyList();
      }

      List resultSteps = steps;
      Component resultComponent = component;
      return new ComponentTestResult(resultComponent, resultSteps);
   }

   private final ActuatorTest createActuatorTest(EntryDetailsActuatorTestStep test) {
      ActuatorTestId testIdRaw = this.getTestId(test.getTestName());
      if (testIdRaw == null) {
         return null;
      }

      ActuatorTestId id = testIdRaw;
      List stepIdsAndResults = this.extractStepIdsAndResult(test.getStepResults());
      Iterable $this$map$iv = stepIdsAndResults;
      Iterable $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         Pair it = (Pair)item$iv$iv;
         Collection destination = destination$iv$iv;
         destination.add((ActuatorTestStepId)it.getFirst());
      }

      List stepIds = (List)destination$iv$iv;
      TYPE_VARIANT typeVariant = this.fromObcTypeVariant(test.getTypeVariant());
      return new ActuatorTest(id, stepIds, typeVariant, null, 8, null);
   }

   private final ActuatorTestResult createActuatorTestResult(EntryDetailsActuatorTestStep test) {
      ActuatorTest actuatorTestRaw = this.createActuatorTest(test);
      if (actuatorTestRaw == null) {
         return null;
      }

      ActuatorTest actuatorTest = actuatorTestRaw;
      List stepIdsAndResults = this.extractStepIdsAndResult(test.getStepResults());
      TYPE_VARIANT typeVariant = this.fromObcTypeVariant(test.getTypeVariant());
      ActuatorTestId actuatorTestId = actuatorTest.getId();
      Collection $this$toTypedArray$iv = stepIdsAndResults;
      Collection thisCollection$iv = $this$toTypedArray$iv;
      Pair[] stepResultPairs = (Pair[])thisCollection$iv.toArray(new Pair[0]);
      return new ActuatorTestResult(actuatorTestId, MapsKt.mapOf(Arrays.copyOf(stepResultPairs, stepResultPairs.length)), test.getNote(), test.getProductName(), typeVariant, null);
   }

   private final List<Pair<ActuatorTestStepId, ActuatorTestStepResult>> extractStepIdsAndResult(EntryDetailsActuatorTestStepStepResults stepResults) {
      List result = new ArrayList();
      this.addToListIfPresent(result, stepResults.getABS_REAR_SENSOR_STEP(), ActuatorTestStepId.ABS_REAR_SENSOR_STEP);
      this.addToListIfPresent(result, stepResults.getABS_WSS_FRONT_WHEEL(), ActuatorTestStepId.ABS_WSS_FRONT_WHEEL);
      this.addToListIfPresent(result, stepResults.getABS_WSS_REAR_WHEEL(), ActuatorTestStepId.ABS_WSS_REAR_WHEEL);
      this.addToListIfPresent(result, stepResults.getBBP_BATTERY_BUTTON_POWER(), ActuatorTestStepId.BBP_BUTTON_POWER);
      this.addToListIfPresent(result, stepResults.getBBP_LED_BLUE(), ActuatorTestStepId.BBP_LED_BLUE);
      this.addToListIfPresent(result, stepResults.getBDU_RIM_SENSOR(), ActuatorTestStepId.RIM_SENSOR);
      this.addToListIfPresent(result, stepResults.getBDU_REED_SENSOR(), ActuatorTestStepId.REED_SENSOR);
      this.addToListIfPresent(result, stepResults.getBDU_LIGHT_POWER_PORT_STEP(), ActuatorTestStepId.LIGHT_POWER_PORT_STEP);
      this.addToListIfPresent(result, stepResults.getBRC_ILLUMINATE_SENSOR(), ActuatorTestStepId.ILLUMINATE_SENSOR);
      this.addToListIfPresent(result, stepResults.getBRC_DARKEN_SENSOR(), ActuatorTestStepId.DARKEN_SENSOR);
      this.addToListIfPresent(result, stepResults.getBRC_BUTTON_PLUS(), ActuatorTestStepId.BRC_BUTTON_PLUS);
      this.addToListIfPresent(result, stepResults.getBRC_BUTTON_MINUS(), ActuatorTestStepId.BRC_BUTTON_MINUS);
      this.addToListIfPresent(result, stepResults.getBRC_BUTTON_LEFT(), ActuatorTestStepId.BRC_BUTTON_LEFT);
      this.addToListIfPresent(result, stepResults.getBRC_BUTTON_RIGHT(), ActuatorTestStepId.BRC_BUTTON_RIGHT);
      this.addToListIfPresent(result, stepResults.getBRC_BUTTON_CENTER(), ActuatorTestStepId.BRC_BUTTON_CENTER);
      this.addToListIfPresent(result, stepResults.getBRC_BUTTON_POWER(), ActuatorTestStepId.BRC_BUTTON_POWER);
      this.addToListIfPresent(result, stepResults.getBRC_BUTTON_MODE(), ActuatorTestStepId.BRC_BUTTON_MODE);
      this.addToListIfPresent(result, stepResults.getBRC_LED_RED(), ActuatorTestStepId.BRC_LED_RED);
      this.addToListIfPresent(result, stepResults.getBRC_LED_GREEN(), ActuatorTestStepId.BRC_LED_GREEN);
      this.addToListIfPresent(result, stepResults.getBRC_LED_BLUE(), ActuatorTestStepId.BRC_LED_BLUE);
      this.addToListIfPresent(result, stepResults.getBRC_LED_ORANGE(), ActuatorTestStepId.BRC_LED_ORANGE);
      this.addToListIfPresent(result, stepResults.getBRC_LCD_RED(), ActuatorTestStepId.BRC_LCD_RED);
      this.addToListIfPresent(result, stepResults.getBRC_LCD_GREEN(), ActuatorTestStepId.BRC_LCD_GREEN);
      this.addToListIfPresent(result, stepResults.getBRC_LCD_BLUE(), ActuatorTestStepId.BRC_LCD_BLUE);
      this.addToListIfPresent(result, stepResults.getBRC_LCD_WHITE(), ActuatorTestStepId.BRC_LCD_WHITE);
      return result;
   }

   private final void addToListIfPresent(List<Pair<ActuatorTestStepId, ActuatorTestStepResult>> list, StepResult result, ActuatorTestStepId stepId) {
      if (result != null) {
         list.add(new Pair<>(stepId, this.fromObcStepResult(result)));
      }
   }

   private final ActuatorTestStepResult fromObcStepResult(StepResult stepResult) {
      Object bdpStepResult = this.obcStepResultToBdpStepResult.get(stepResult);
      Intrinsics.checkNotNull(bdpStepResult);
      return (ActuatorTestStepResult)bdpStepResult;
   }

   private final StepResult fromBdpStepResult(ActuatorTestStepResult stepResult) {
      Iterable $this$firstOrNull$iv = this.obcStepResultToBdpStepResult.entrySet();
      Iterator iterator = $this$firstOrNull$iv.iterator();

      Object matchingEntry;
      while (true) {
         if (iterator.hasNext()) {
            Object element$iv = iterator.next();
            Entry it = (Entry)element$iv;
            if (it.getValue() != stepResult) {
               continue;
            }

            matchingEntry = element$iv;
            break;
         }

         matchingEntry = null;
         break;
      }

      StepResult obcStepResult = (Entry)matchingEntry != null ? (StepResult)((Entry)matchingEntry).getKey() : null;
      Intrinsics.checkNotNull(obcStepResult);
      return obcStepResult;
   }

   private final ActuatorTestId getTestId(ServiceBookTestName testName) {
      return this.obcTestNameToActuatorTestId.get(testName);
   }

   private final ServiceBookTestName getObcTestName(ActuatorTestId id) {
      Iterable $this$firstOrNull$iv = this.obcTestNameToActuatorTestId.entrySet();
      Iterator iterator = $this$firstOrNull$iv.iterator();

      Object matchingEntry;
      while (true) {
         if (iterator.hasNext()) {
            Object element$iv = iterator.next();
            Entry it = (Entry)element$iv;
            if (it.getValue() != id) {
               continue;
            }

            matchingEntry = element$iv;
            break;
         }

         matchingEntry = null;
         break;
      }

      return (Entry)matchingEntry != null ? (ServiceBookTestName)((Entry)matchingEntry).getKey() : null;
   }

   private final ServiceBookOverallResult toOverallResult(TestResult testResult) {
      Object overallResult = this.testResultToOverallResult.get(testResult);
      Intrinsics.checkNotNull(overallResult);
      return (ServiceBookOverallResult)overallResult;
   }

   private final EntryDetailsActuatorTestStep toEntryDetailsActuatorTestStep(ActuatorTestResult test) {
      ServiceBookTestName testNameRaw = this.getObcTestName(test.getActuatorTestId());
      if (testNameRaw == null) {
         return null;
      }

      ServiceBookTestName testName = testNameRaw;
      ServiceBookOverallResult overallResult = this.toOverallResult(test.getTestResult());
      EntryDetailsActuatorTestStepStepResults stepResults = this.createStepResults(test);
      ServiceBookTypeVariant typeVariant = this.toObcTypeVariant(test.getTypeVariant());
      String note = test.getNote();
      String productName = test.getProductName();
      return new EntryDetailsActuatorTestStep(testName, overallResult, stepResults, note, productName, typeVariant);
   }

   @NotNull
   public final EntryDetailsActuatorTestStepStepResults createStepResults(@NotNull ActuatorTestResult test) {
      Intrinsics.checkNotNullParameter(test, "test");
      StepResult absRearSensorStepResult = this.createResultIfMatches(test, ActuatorTestStepId.ABS_REAR_SENSOR_STEP);
      StepResult absWssFrontWheelStepResult = this.createResultIfMatches(test, ActuatorTestStepId.ABS_WSS_FRONT_WHEEL);
      StepResult absWssRearWheelStepResult = this.createResultIfMatches(test, ActuatorTestStepId.ABS_WSS_REAR_WHEEL);
      StepResult bbpButtonPowerStepResult = this.createResultIfMatches(test, ActuatorTestStepId.BBP_BUTTON_POWER);
      StepResult bbpLedBlueStepResult = this.createResultIfMatches(test, ActuatorTestStepId.BBP_LED_BLUE);
      StepResult rimSensorStepResult = this.createResultIfMatches(test, ActuatorTestStepId.RIM_SENSOR);
      StepResult reedSensorStepResult = this.createResultIfMatches(test, ActuatorTestStepId.REED_SENSOR);
      StepResult lightPowerPortStepResult = this.createResultIfMatches(test, ActuatorTestStepId.LIGHT_POWER_PORT_STEP);
      StepResult illuminateSensorStepResult = this.createResultIfMatches(test, ActuatorTestStepId.ILLUMINATE_SENSOR);
      StepResult darkenSensorStepResult = this.createResultIfMatches(test, ActuatorTestStepId.DARKEN_SENSOR);
      StepResult brcButtonPlusStepResult = this.createResultIfMatches(test, ActuatorTestStepId.BRC_BUTTON_PLUS);
      StepResult brcButtonMinusStepResult = this.createResultIfMatches(test, ActuatorTestStepId.BRC_BUTTON_MINUS);
      StepResult brcButtonLeftStepResult = this.createResultIfMatches(test, ActuatorTestStepId.BRC_BUTTON_LEFT);
      StepResult brcButtonRightStepResult = this.createResultIfMatches(test, ActuatorTestStepId.BRC_BUTTON_RIGHT);
      StepResult brcButtonCenterStepResult = this.createResultIfMatches(test, ActuatorTestStepId.BRC_BUTTON_CENTER);
      StepResult brcButtonPowerStepResult = this.createResultIfMatches(test, ActuatorTestStepId.BRC_BUTTON_POWER);
      StepResult brcButtonModeStepResult = this.createResultIfMatches(test, ActuatorTestStepId.BRC_BUTTON_MODE);
      StepResult brcLedRedStepResult = this.createResultIfMatches(test, ActuatorTestStepId.BRC_LED_RED);
      StepResult brcLedGreenStepResult = this.createResultIfMatches(test, ActuatorTestStepId.BRC_LED_GREEN);
      StepResult brcLedBlueStepResult = this.createResultIfMatches(test, ActuatorTestStepId.BRC_LED_BLUE);
      StepResult brcLedOrangeStepResult = this.createResultIfMatches(test, ActuatorTestStepId.BRC_LED_ORANGE);
      StepResult brcLcdRedStepResult = this.createResultIfMatches(test, ActuatorTestStepId.BRC_LCD_RED);
      StepResult brcLcdGreenStepResult = this.createResultIfMatches(test, ActuatorTestStepId.BRC_LCD_GREEN);
      StepResult brcLcdBlueStepResult = this.createResultIfMatches(test, ActuatorTestStepId.BRC_LCD_BLUE);
      StepResult brcLcdWhiteStepResult = this.createResultIfMatches(test, ActuatorTestStepId.BRC_LCD_WHITE);
      return new EntryDetailsActuatorTestStepStepResults(
         absRearSensorStepResult,
         absWssFrontWheelStepResult,
         absWssRearWheelStepResult,
         bbpButtonPowerStepResult,
         bbpLedBlueStepResult,
         rimSensorStepResult,
         reedSensorStepResult,
         lightPowerPortStepResult,
         illuminateSensorStepResult,
         darkenSensorStepResult,
         brcButtonPlusStepResult,
         brcButtonModeStepResult,
         brcButtonMinusStepResult,
         brcButtonLeftStepResult,
         brcButtonRightStepResult,
         brcButtonCenterStepResult,
         brcButtonPowerStepResult,
         brcLedRedStepResult,
         brcLedGreenStepResult,
         brcLedBlueStepResult,
         brcLedOrangeStepResult,
         brcLcdRedStepResult,
         brcLcdGreenStepResult,
         brcLcdBlueStepResult,
         brcLcdWhiteStepResult
      );
   }

   private final StepResult createResultIfMatches(ActuatorTestResult test, ActuatorTestStepId desiredStepId) {
      ActuatorTestStepResult stepResult = test.getStepResults().getOrDefault(desiredStepId, null);
      return stepResult == null ? null : this.fromBdpStepResult(stepResult);
   }

   private static final EntryDetailsActuatorTestStep toObcDetails$lambda$1$lambda$0(ComponentTestDetailsConverter this$0, ActuatorTestResult it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullExpressionValue(it, "it");
      return this$0.toEntryDetailsActuatorTestStep(it);
   }
}
