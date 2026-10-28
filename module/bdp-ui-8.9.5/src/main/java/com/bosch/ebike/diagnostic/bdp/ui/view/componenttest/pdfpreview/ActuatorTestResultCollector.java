package com.bosch.ebike.diagnostic.bdp.ui.view.componenttest.pdfpreview;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ActuatorTestId;
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ActuatorTestResult;
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ActuatorTestStepId;
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ActuatorTestStepResult;
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ComponentTestResult;
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ComponentTestResultList;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.BdSwingFXUtils;
import com.bosch.ebike.diagnostic.bdp.ui.control.templatetiles.TestTileProperty;
import com.bosch.ebike.diagnostic.bdp.ui.control.templatetiles.TestTilePropertyImageProvider;
import com.bosch.ebike.diagnostic.bdp.ui.reports.componenttest.ActuatorTestResultsReportData;
import com.bosch.ebike.diagnostic.bdp.ui.reports.componenttest.ActuatorTestsTextMapping;
import com.bosch.ebike.diagnostic.bdp.ui.reports.componenttest.ComponentTestReportData;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.ActuatorTestTexts;
import com.bosch.ebike.diagnostic.bdp.ui.view.componenttest.overview.ComponentTestTexts;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.PngChartConverter;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.google.inject.Inject;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import javafx.beans.binding.StringBinding;
import javafx.scene.image.Image;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;

public class ActuatorTestResultCollector {
   @Inject
   private TestTilePropertyImageProvider testTilePropertyImageProvider;
   @Inject
   private BdSwingFXUtils bdSwingFXUtils;
   @Inject
   private PngChartConverter converter;
   @Inject
   private ActuatorTestsTextMapping actuatorTestsTextMapping;
   private final ComponentTestTexts componentTestTexts;
   private final ActuatorTestTexts actuatorTestTexts;

   @Inject
   public ActuatorTestResultCollector(BdPropertiesFactory propertiesFactory) {
      this.componentTestTexts = propertiesFactory.createTextProperties(ComponentTestTexts.class);
      this.actuatorTestTexts = propertiesFactory.createTextProperties(ActuatorTestTexts.class);
   }

   public void addActuatorTestResults(ComponentTestReportData reportData, ComponentTestResultList testResults) {
      if (testResults != null) {
         testResults.getAllResults()
            .stream()
            .sorted(this.getComponentTestResultComparator())
            .forEach(
               entry -> {
                  Component component = entry.getComponent();
                  List<ActuatorTestResult> results = entry.getActuatorTestResults();
                  String componentDisplayName = this.actuatorTestsTextMapping.typeToName(component).get();
                  results.forEach(
                     result -> {
                        ActuatorTestId actuatorTestId = result.getActuatorTestId();
                        Map<ActuatorTestsTextMapping.TestDetailKeys, StringBinding> testResultLabels = this.actuatorTestsTextMapping
                           .createTestDetails(actuatorTestId);
                        TestTileProperty.TestTypeVariant testTypeVariant = this.actuatorTestsTextMapping.createTestTypeVariant(actuatorTestId);
                        TYPE_VARIANT typeVariant = result.getTypeVariant();
                        String productName = result.getProductName();
                        String note = result.getNote();
                        String encodedImageString = this.getEncodedImageString(testTypeVariant, typeVariant);
                        ActuatorTestResultsReportData testResultsReportData = this.createTestResultsReportData(
                           componentDisplayName, testResultLabels, encodedImageString, productName, note
                        );
                        result.getStepResults()
                           .forEach(
                              (testStepId, testResult) -> this.addActuatorTestStepResults(
                                 testResultsReportData, componentDisplayName, actuatorTestId, testStepId, testResult
                              )
                           );
                        if (!testResultsReportData.getTestResults().isEmpty()) {
                           reportData.getActuatorTestResultsReportData().add(testResultsReportData);
                        }
                     }
                  );
               }
            );
      }
   }

   @NotNull
   private ActuatorTestResultsReportData createTestResultsReportData(
      String componentDisplayName,
      Map<ActuatorTestsTextMapping.TestDetailKeys, StringBinding> testResultLabels,
      String encodedImage,
      String productName,
      String note
   ) {
      ActuatorTestResultsReportData actuatorTestResultsReportData = new ActuatorTestResultsReportData();
      actuatorTestResultsReportData.setComponentName(componentDisplayName);
      actuatorTestResultsReportData.setProductName(this.getProductNameOrDefault(productName));
      actuatorTestResultsReportData.setOverallTestName(testResultLabels.get(ActuatorTestsTextMapping.TestDetailKeys.OVERALL_TEST_NAME).get());
      actuatorTestResultsReportData.setLabelFirstColumn(testResultLabels.get(ActuatorTestsTextMapping.TestDetailKeys.FIRST_COLUMN_NAME).get());
      actuatorTestResultsReportData.setDescription(testResultLabels.get(ActuatorTestsTextMapping.TestDetailKeys.TEST_DESCRIPTION).get());
      actuatorTestResultsReportData.setNoteTitle(this.actuatorTestTexts.note().get());
      actuatorTestResultsReportData.setEnocdedComponentImage(encodedImage);
      actuatorTestResultsReportData.setNote(note);
      return actuatorTestResultsReportData;
   }

   private String getEncodedImageString(TestTileProperty.TestTypeVariant testTypeVariant, TYPE_VARIANT typeVariant) {
      Image image = this.testTilePropertyImageProvider.getActuatorTestImage(testTypeVariant, typeVariant, false);
      return this.converter.createBase64String(this.bdSwingFXUtils.fromFXImage(image, null));
   }

   private String getProductNameOrDefault(String productName) {
      return productName != null && !productName.isBlank() ? productName : "";
   }

   private void addActuatorTestStepResults(
      ActuatorTestResultsReportData actuatorTestResultsReportData,
      String componentDisplayName,
      ActuatorTestId actuatorTestId,
      ActuatorTestStepId actuatorTestStepId,
      ActuatorTestStepResult testResult
   ) {
      Map<ActuatorTestsTextMapping.TestStatusKeys, StringBinding> testStatus = this.actuatorTestsTextMapping
         .createTestStatusText(actuatorTestStepId, testResult);
      if (ActuatorTestStepResult.SUCCESS.equals(testResult) || ActuatorTestStepResult.FAILURE.equals(testResult)) {
         ActuatorTestResultsReportData.TestResultType testStatusIcon = testResult.equals(ActuatorTestStepResult.SUCCESS)
            ? ActuatorTestResultsReportData.TestResultType.SUCCESS
            : ActuatorTestResultsReportData.TestResultType.FAILURE;
         String testStatusText = testStatus.get(ActuatorTestsTextMapping.TestStatusKeys.TEST_RESULT_TEXT).get();
         String testName = testStatus.get(ActuatorTestsTextMapping.TestStatusKeys.TEST_NAME).get();
         if (!componentDisplayName.equals(this.componentTestTexts.txtHeaderDriveUnit().get()) && ActuatorTestId.ABS_REAR_SENSOR_TEST != actuatorTestId) {
            actuatorTestResultsReportData.getTestResults().put(testName, new Pair<>(testStatusText, testStatusIcon));
         } else {
            actuatorTestResultsReportData.getTestResults().put("", new Pair<>(testStatusText, testStatusIcon));
         }
      }
   }

   @NotNull
   private Comparator<ComponentTestResult> getComponentTestResultComparator() {
      return (entry1, entry2) -> {
         TYPE type1 = this.actuatorTestsTextMapping.componentToType(entry1.getComponent());
         TYPE type2 = this.actuatorTestsTextMapping.componentToType(entry2.getComponent());
         return TypeVariant.getTypesPriorityOrdered().indexOf(type1) - TypeVariant.getTypesPriorityOrdered().indexOf(type2);
      };
   }
}
