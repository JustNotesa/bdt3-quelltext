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
      Pair[] var1 = new Pair[]{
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
      this.obcTestNameToActuatorTestId = MapsKt.mapOf(var1);
      var1 = new Pair[]{
         TuplesKt.to(TestResult.NOT_PERFORMED, ServiceBookOverallResult.nOTPERFORMED),
         TuplesKt.to(TestResult.SUCCESS_INCOMPLETE, ServiceBookOverallResult.sUCCESSINCOMPLETE),
         TuplesKt.to(TestResult.SUCCESS, ServiceBookOverallResult.sUCCESS),
         TuplesKt.to(TestResult.FAILURE, ServiceBookOverallResult.fAILURE)
      };
      this.testResultToOverallResult = MapsKt.mapOf(var1);
      var1 = new Pair[]{
         TuplesKt.to(StepResult.nOTTESTED, ActuatorTestStepResult.NOT_TESTED),
         TuplesKt.to(StepResult.sUCCESS, ActuatorTestStepResult.SUCCESS),
         TuplesKt.to(StepResult.fAILURE, ActuatorTestStepResult.FAILURE)
      };
      this.obcStepResultToBdpStepResult = MapsKt.mapOf(var1);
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
      int $i$f$forEach = 0;

      for (Object element$iv : $this$forEach$iv) {
         ComponentTestResult entry = (ComponentTestResult)element$iv;
         int $i$a$$forEach$ComponentTestDetailsConverter$toObcDetails$1 = 0;
         Object var10000 = entry.getActuatorTestResults()
            .stream()
            .map(it -> ComponentTestDetailsConverter.toObcDetails$lambda$1$lambda$0(this, it))
            .collect(Collectors.toList());
         Intrinsics.checkNotNullExpressionValue(var10000, "entry.actuatorTestResult\u2026lect(Collectors.toList())");
         List steps = CollectionsKt.filterNotNull((Iterable)var10000);
         Component var19 = entry.getComponent();
         if (var19 instanceof RemoteControl) {
            remoteControl = steps;
         } else if (var19 instanceof DriveUnit) {
            driveUnit = steps;
         } else if (Intrinsics.areEqual(var19, Components.INSTANCE.Battery(0))) {
            battery1 = steps;
         } else if (Intrinsics.areEqual(var19, Components.INSTANCE.Battery(1))) {
            battery2 = steps;
         } else if (var19 instanceof HeadUnit) {
            headUnit = steps;
         } else if (var19 instanceof AntiLockBrakeSystem) {
            abs = steps;
         } else if (var19 instanceof ConnectModule) {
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
      BikeInformation var21 = this.getBikeDetails(brandName, oemBikeId);
      return new EntryDetails(2, bdpVersion, var21, details, null, null, null, null, null, 496, null);
   }

   @NotNull
   protected ActuatorTestDetails toBdpDetailsFromVersionOne(@NotNull ServiceRecordResponseItem item) {
      Intrinsics.checkNotNullParameter(item, "item");
      ComponentTestResult bbp0Result = this.getBattery0TestResults(item);
      ComponentTestResult bbp1Result = this.getBattery1TestResults(item);
      ComponentTestResult brcResult = this.getRemoteControlTestResults(item);
      ComponentTestResult bduResult = this.getDriveUnitTestResults(item);
      ComponentTestResult absResult = this.getAbsTestResults(item);
      ComponentTestResult[] var8 = new ComponentTestResult[]{bbp0Result, bbp1Result, brcResult, bduResult, absResult};
      ComponentTestResultList actuatorTestResultList = new ComponentTestResultList(CollectionsKt.listOf(var8));
      return new ActuatorTestDetails(actuatorTestResultList);
   }

   private final ComponentTestResult getAbsTestResults(ServiceRecordResponseItem item) {
      List var22;
      Component var10000;
      label26: {
         var10000 = AntiLockBrakeSystem.INSTANCE;
         EntryDetailsActuatorTest var10001 = item.getAttributes().getDetails().getActuatorTest();
         if (var10001 != null) {
            var22 = var10001.getAntiLockBrakeSystem();
            if (var22 != null) {
               Iterable $this$mapNotNull$iv = var22;
               Component var17 = var10000;
               int $i$f$mapNotNull = 0;
               Iterable $this$mapNotNullTo$iv$iv = $this$mapNotNull$iv;
               var destination$iv$iv = new ArrayList();
               int $i$f$mapNotNullTo = 0;
               Iterable $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
               int $i$f$forEach = 0;

               for (Object element$iv$iv$iv : $this$forEach$iv$iv$iv) {
                  Object element$iv$iv = element$iv$iv$iv;
                  int $i$a$$forEach$CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv = 0;
                  EntryDetailsActuatorTestStep test = (EntryDetailsActuatorTestStep)element$iv$iv;
                  int $i$a$$mapNotNull$ComponentTestDetailsConverter$getAbsTestResults$1 = 0;
                  ActuatorTestResult var20 = this.createActuatorTestResult(test);
                  if (var20 != null) {
                     Object it$iv$iv = var20;
                     int $i$a$$let$CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv = 0;
                     destination$iv$iv.add(it$iv$iv);
                  }
               }

               var22 = (List)destination$iv$iv;
               var10000 = var17;
               break label26;
            }
         }

         var22 = CollectionsKt.emptyList();
      }

      List var18 = var22;
      Component var19 = var10000;
      return new ComponentTestResult(var19, var18);
   }

   private final ComponentTestResult getDriveUnitTestResults(ServiceRecordResponseItem item) {
      List var22;
      Component var10000;
      label26: {
         var10000 = DriveUnit.INSTANCE;
         EntryDetailsActuatorTest var10001 = item.getAttributes().getDetails().getActuatorTest();
         if (var10001 != null) {
            var22 = var10001.getDriveUnit();
            if (var22 != null) {
               Iterable $this$mapNotNull$iv = var22;
               Component var17 = var10000;
               int $i$f$mapNotNull = 0;
               Iterable $this$mapNotNullTo$iv$iv = $this$mapNotNull$iv;
               var destination$iv$iv = new ArrayList();
               int $i$f$mapNotNullTo = 0;
               Iterable $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
               int $i$f$forEach = 0;

               for (Object element$iv$iv$iv : $this$forEach$iv$iv$iv) {
                  Object element$iv$iv = element$iv$iv$iv;
                  int $i$a$$forEach$CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv = 0;
                  EntryDetailsActuatorTestStep test = (EntryDetailsActuatorTestStep)element$iv$iv;
                  int $i$a$$mapNotNull$ComponentTestDetailsConverter$getDriveUnitTestResults$1 = 0;
                  ActuatorTestResult var20 = this.createActuatorTestResult(test);
                  if (var20 != null) {
                     Object it$iv$iv = var20;
                     int $i$a$$let$CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv = 0;
                     destination$iv$iv.add(it$iv$iv);
                  }
               }

               var22 = (List)destination$iv$iv;
               var10000 = var17;
               break label26;
            }
         }

         var22 = CollectionsKt.emptyList();
      }

      List var18 = var22;
      Component var19 = var10000;
      return new ComponentTestResult(var19, var18);
   }

   private final ComponentTestResult getRemoteControlTestResults(ServiceRecordResponseItem item) {
      List var22;
      Component var10000;
      label26: {
         var10000 = RemoteControl.INSTANCE;
         EntryDetailsActuatorTest var10001 = item.getAttributes().getDetails().getActuatorTest();
         if (var10001 != null) {
            var22 = var10001.getRemoteControl();
            if (var22 != null) {
               Iterable $this$mapNotNull$iv = var22;
               Component var17 = var10000;
               int $i$f$mapNotNull = 0;
               Iterable $this$mapNotNullTo$iv$iv = $this$mapNotNull$iv;
               var destination$iv$iv = new ArrayList();
               int $i$f$mapNotNullTo = 0;
               Iterable $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
               int $i$f$forEach = 0;

               for (Object element$iv$iv$iv : $this$forEach$iv$iv$iv) {
                  Object element$iv$iv = element$iv$iv$iv;
                  int $i$a$$forEach$CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv = 0;
                  EntryDetailsActuatorTestStep test = (EntryDetailsActuatorTestStep)element$iv$iv;
                  int $i$a$$mapNotNull$ComponentTestDetailsConverter$getRemoteControlTestResults$1 = 0;
                  ActuatorTestResult var20 = this.createActuatorTestResult(test);
                  if (var20 != null) {
                     Object it$iv$iv = var20;
                     int $i$a$$let$CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv = 0;
                     destination$iv$iv.add(it$iv$iv);
                  }
               }

               var22 = (List)destination$iv$iv;
               var10000 = var17;
               break label26;
            }
         }

         var22 = CollectionsKt.emptyList();
      }

      List var18 = var22;
      Component var19 = var10000;
      return new ComponentTestResult(var19, var18);
   }

   private final ComponentTestResult getBattery0TestResults(ServiceRecordResponseItem item) {
      List var22;
      Component var10000;
      label26: {
         var10000 = Components.INSTANCE.Battery(0);
         EntryDetailsActuatorTest var10001 = item.getAttributes().getDetails().getActuatorTest();
         if (var10001 != null) {
            var22 = var10001.getBattery1();
            if (var22 != null) {
               Iterable $this$mapNotNull$iv = var22;
               Component var17 = var10000;
               int $i$f$mapNotNull = 0;
               Iterable $this$mapNotNullTo$iv$iv = $this$mapNotNull$iv;
               var destination$iv$iv = new ArrayList();
               int $i$f$mapNotNullTo = 0;
               Iterable $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
               int $i$f$forEach = 0;

               for (Object element$iv$iv$iv : $this$forEach$iv$iv$iv) {
                  Object element$iv$iv = element$iv$iv$iv;
                  int $i$a$$forEach$CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv = 0;
                  EntryDetailsActuatorTestStep test = (EntryDetailsActuatorTestStep)element$iv$iv;
                  int $i$a$$mapNotNull$ComponentTestDetailsConverter$getBattery0TestResults$1 = 0;
                  ActuatorTestResult var20 = this.createActuatorTestResult(test);
                  if (var20 != null) {
                     Object it$iv$iv = var20;
                     int $i$a$$let$CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv = 0;
                     destination$iv$iv.add(it$iv$iv);
                  }
               }

               var22 = (List)destination$iv$iv;
               var10000 = var17;
               break label26;
            }
         }

         var22 = CollectionsKt.emptyList();
      }

      List var18 = var22;
      Component var19 = var10000;
      return new ComponentTestResult(var19, var18);
   }

   private final ComponentTestResult getBattery1TestResults(ServiceRecordResponseItem item) {
      List var22;
      Component var10000;
      label26: {
         var10000 = Components.INSTANCE.Battery(1);
         EntryDetailsActuatorTest var10001 = item.getAttributes().getDetails().getActuatorTest();
         if (var10001 != null) {
            var22 = var10001.getBattery2();
            if (var22 != null) {
               Iterable $this$mapNotNull$iv = var22;
               Component var17 = var10000;
               int $i$f$mapNotNull = 0;
               Iterable $this$mapNotNullTo$iv$iv = $this$mapNotNull$iv;
               var destination$iv$iv = new ArrayList();
               int $i$f$mapNotNullTo = 0;
               Iterable $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
               int $i$f$forEach = 0;

               for (Object element$iv$iv$iv : $this$forEach$iv$iv$iv) {
                  Object element$iv$iv = element$iv$iv$iv;
                  int $i$a$$forEach$CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv = 0;
                  EntryDetailsActuatorTestStep test = (EntryDetailsActuatorTestStep)element$iv$iv;
                  int $i$a$$mapNotNull$ComponentTestDetailsConverter$getBattery1TestResults$1 = 0;
                  ActuatorTestResult var20 = this.createActuatorTestResult(test);
                  if (var20 != null) {
                     Object it$iv$iv = var20;
                     int $i$a$$let$CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv = 0;
                     destination$iv$iv.add(it$iv$iv);
                  }
               }

               var22 = (List)destination$iv$iv;
               var10000 = var17;
               break label26;
            }
         }

         var22 = CollectionsKt.emptyList();
      }

      List var18 = var22;
      Component var19 = var10000;
      return new ComponentTestResult(var19, var18);
   }

   private final ActuatorTest createActuatorTest(EntryDetailsActuatorTestStep test) {
      ActuatorTestId var10000 = this.getTestId(test.getTestName());
      if (var10000 == null) {
         return null;
      }

      ActuatorTestId id = var10000;
      List stepIdsAndResults = this.extractStepIdsAndResult(test.getStepResults());
      Iterable $this$map$iv = stepIdsAndResults;
      int $i$f$map = 0;
      Iterable $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
      int $i$f$mapTo = 0;

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         Pair it = (Pair)item$iv$iv;
         Collection var14 = destination$iv$iv;
         int $i$a$$map$ComponentTestDetailsConverter$createActuatorTest$stepIds$1 = 0;
         var14.add((ActuatorTestStepId)it.getFirst());
      }

      List stepIds = (List)destination$iv$iv;
      TYPE_VARIANT typeVariant = this.fromObcTypeVariant(test.getTypeVariant());
      return new ActuatorTest(id, stepIds, typeVariant, null, 8, null);
   }

   private final ActuatorTestResult createActuatorTestResult(EntryDetailsActuatorTestStep test) {
      ActuatorTest var10000 = this.createActuatorTest(test);
      if (var10000 == null) {
         return null;
      }

      ActuatorTest actuatorTest = var10000;
      List stepIdsAndResults = this.extractStepIdsAndResult(test.getStepResults());
      TYPE_VARIANT typeVariant = this.fromObcTypeVariant(test.getTypeVariant());
      ActuatorTestId var10002 = actuatorTest.getId();
      Collection $this$toTypedArray$iv = stepIdsAndResults;
      int $i$f$toTypedArray = 0;
      Collection thisCollection$iv = $this$toTypedArray$iv;
      Pair[] var5 = (Pair[])thisCollection$iv.toArray(new Pair[0]);
      return new ActuatorTestResult(var10002, MapsKt.mapOf(Arrays.copyOf(var5, var5.length)), test.getNote(), test.getProductName(), typeVariant, null);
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
      Object var10000 = this.obcStepResultToBdpStepResult.get(stepResult);
      Intrinsics.checkNotNull(var10000);
      return (ActuatorTestStepResult)var10000;
   }

   private final StepResult fromBdpStepResult(ActuatorTestStepResult stepResult) {
      Iterable $this$firstOrNull$iv = this.obcStepResultToBdpStepResult.entrySet();
      int $i$f$firstOrNull = 0;
      Iterator var4 = $this$firstOrNull$iv.iterator();

      Object var10000;
      while (true) {
         if (var4.hasNext()) {
            Object element$iv = var4.next();
            Entry it = (Entry)element$iv;
            int $i$a$$firstOrNull$ComponentTestDetailsConverter$fromBdpStepResult$1 = 0;
            if (it.getValue() != stepResult) {
               continue;
            }

            var10000 = element$iv;
            break;
         }

         var10000 = null;
         break;
      }

      StepResult var8 = (Entry)var10000 != null ? (StepResult)((Entry)var10000).getKey() : null;
      Intrinsics.checkNotNull(var8);
      return var8;
   }

   private final ActuatorTestId getTestId(ServiceBookTestName testName) {
      return this.obcTestNameToActuatorTestId.get(testName);
   }

   private final ServiceBookTestName getObcTestName(ActuatorTestId id) {
      Iterable $this$firstOrNull$iv = this.obcTestNameToActuatorTestId.entrySet();
      int $i$f$firstOrNull = 0;
      Iterator var4 = $this$firstOrNull$iv.iterator();

      Object var10000;
      while (true) {
         if (var4.hasNext()) {
            Object element$iv = var4.next();
            Entry it = (Entry)element$iv;
            int $i$a$$firstOrNull$ComponentTestDetailsConverter$getObcTestName$1 = 0;
            if (it.getValue() != id) {
               continue;
            }

            var10000 = element$iv;
            break;
         }

         var10000 = null;
         break;
      }

      return (Entry)var10000 != null ? (ServiceBookTestName)((Entry)var10000).getKey() : null;
   }

   private final ServiceBookOverallResult toOverallResult(TestResult testResult) {
      Object var10000 = this.testResultToOverallResult.get(testResult);
      Intrinsics.checkNotNull(var10000);
      return (ServiceBookOverallResult)var10000;
   }

   private final EntryDetailsActuatorTestStep toEntryDetailsActuatorTestStep(ActuatorTestResult test) {
      ServiceBookTestName var10000 = this.getObcTestName(test.getActuatorTestId());
      if (var10000 == null) {
         return null;
      }

      ServiceBookTestName testName = var10000;
      ServiceBookOverallResult overallResult = this.toOverallResult(test.getTestResult());
      EntryDetailsActuatorTestStepStepResults stepResults = this.createStepResults(test);
      ServiceBookTypeVariant typeVariant = this.toObcTypeVariant(test.getTypeVariant());
      String var6 = test.getNote();
      String var7 = test.getProductName();
      return new EntryDetailsActuatorTestStep(testName, overallResult, stepResults, var6, var7, typeVariant);
   }

   @NotNull
   public final EntryDetailsActuatorTestStepStepResults createStepResults(@NotNull ActuatorTestResult test) {
      Intrinsics.checkNotNullParameter(test, "test");
      StepResult var2 = this.createResultIfMatches(test, ActuatorTestStepId.ABS_REAR_SENSOR_STEP);
      StepResult var3 = this.createResultIfMatches(test, ActuatorTestStepId.ABS_WSS_FRONT_WHEEL);
      StepResult var4 = this.createResultIfMatches(test, ActuatorTestStepId.ABS_WSS_REAR_WHEEL);
      StepResult var5 = this.createResultIfMatches(test, ActuatorTestStepId.BBP_BUTTON_POWER);
      StepResult var6 = this.createResultIfMatches(test, ActuatorTestStepId.BBP_LED_BLUE);
      StepResult var7 = this.createResultIfMatches(test, ActuatorTestStepId.RIM_SENSOR);
      StepResult var8 = this.createResultIfMatches(test, ActuatorTestStepId.REED_SENSOR);
      StepResult var9 = this.createResultIfMatches(test, ActuatorTestStepId.LIGHT_POWER_PORT_STEP);
      StepResult var10 = this.createResultIfMatches(test, ActuatorTestStepId.ILLUMINATE_SENSOR);
      StepResult var11 = this.createResultIfMatches(test, ActuatorTestStepId.DARKEN_SENSOR);
      StepResult var12 = this.createResultIfMatches(test, ActuatorTestStepId.BRC_BUTTON_PLUS);
      StepResult var13 = this.createResultIfMatches(test, ActuatorTestStepId.BRC_BUTTON_MINUS);
      StepResult var14 = this.createResultIfMatches(test, ActuatorTestStepId.BRC_BUTTON_LEFT);
      StepResult var15 = this.createResultIfMatches(test, ActuatorTestStepId.BRC_BUTTON_RIGHT);
      StepResult var16 = this.createResultIfMatches(test, ActuatorTestStepId.BRC_BUTTON_CENTER);
      StepResult var17 = this.createResultIfMatches(test, ActuatorTestStepId.BRC_BUTTON_POWER);
      StepResult var18 = this.createResultIfMatches(test, ActuatorTestStepId.BRC_BUTTON_MODE);
      StepResult var19 = this.createResultIfMatches(test, ActuatorTestStepId.BRC_LED_RED);
      StepResult var20 = this.createResultIfMatches(test, ActuatorTestStepId.BRC_LED_GREEN);
      StepResult var21 = this.createResultIfMatches(test, ActuatorTestStepId.BRC_LED_BLUE);
      StepResult var22 = this.createResultIfMatches(test, ActuatorTestStepId.BRC_LED_ORANGE);
      StepResult var23 = this.createResultIfMatches(test, ActuatorTestStepId.BRC_LCD_RED);
      StepResult var24 = this.createResultIfMatches(test, ActuatorTestStepId.BRC_LCD_GREEN);
      StepResult var25 = this.createResultIfMatches(test, ActuatorTestStepId.BRC_LCD_BLUE);
      StepResult var26 = this.createResultIfMatches(test, ActuatorTestStepId.BRC_LCD_WHITE);
      return new EntryDetailsActuatorTestStepStepResults(
         var2,
         var3,
         var4,
         var5,
         var6,
         var7,
         var8,
         var9,
         var10,
         var11,
         var12,
         var18,
         var13,
         var14,
         var15,
         var16,
         var17,
         var19,
         var20,
         var21,
         var22,
         var23,
         var24,
         var25,
         var26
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
