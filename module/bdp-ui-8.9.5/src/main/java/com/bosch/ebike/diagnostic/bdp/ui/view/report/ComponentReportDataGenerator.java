package com.bosch.ebike.diagnostic.bdp.ui.view.report;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Diagnosable;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ComponentRuntimeState;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ComponentStateWrapper;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ble.BleDevice;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ble.BoschBleDevice;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.CurrentRole;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.BikeComponentIssue;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.Issue;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.VersionInfo;
import com.bosch.ebike.diagnostic.base.domain.framework.util.SpecialStateUtils;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.style.BdFormatter;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.componenttile.ComponentTileTexts;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.ReportsViewTexts;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.ComponentReportData;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.ErrorCodeData;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.ErrorCodeReportData;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.BdSwingFXUtils;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties.TxtProperties;
import com.bosch.ebike.diagnostic.bdp.ui.control.templatetiles.ComponentStateTextWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.data.details.BdComponentDataWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.service.productname.DiagnosableProductNameProvider;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.google.inject.Inject;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.FormatStyle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import javafx.beans.binding.StringBinding;
import javafx.scene.image.Image;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class ComponentReportDataGenerator {
   public static final Instant YEAR_2000 = Instant.ofEpochSecond(946684800L);
   public static final String ISSUE_TIMESTAMP_TOO_OLD_TEXT = "-";
   private final SharedProperties sharedProperties;
   private final TxtProperties sharedTextProperties;
   private final ComponentTileTexts componentTileTexts;
   private final ComponentStateTextWrapper stateWrapper;
   private final Bus bus;
   @Inject
   private BdSwingFXUtils bdSwingFXUtils;
   @Inject
   private PngChartConverter converter;
   @Inject
   private BdFormatter bdFormatter;
   @Inject
   private BdComponentDataWrapper wrapper;
   @Inject
   private DiagnosableProductNameProvider diagnosableProductNameProvider;
   @InjectTexts
   private ReportsViewTexts reportsViewTexts;

   @Inject
   public ComponentReportDataGenerator(Bus bus, SharedProperties sharedProperties, BdPropertiesFactory propertiesFactory) {
      this.bus = bus;
      this.sharedProperties = sharedProperties;
      this.sharedTextProperties = sharedProperties.getTextProperty();
      this.componentTileTexts = propertiesFactory.createTextProperties(ComponentTileTexts.class);
      this.stateWrapper = new ComponentStateTextWrapper(this.componentTileTexts);
   }

   public ComponentReportData getComponentReportData(@NotNull Diagnosable diagnosable, boolean isDealerReport) {
      Set<ComponentRuntimeState> states = this.bus.read(diagnosable.getDataPoints().getRuntimeStates());
      return states != null && states.contains(ComponentRuntimeState.MISSING)
         ? this.createComponentDataMissingComponent(diagnosable)
         : this.createComponentData(diagnosable, isDealerReport);
   }

   private ComponentReportData createComponentData(@NotNull Diagnosable diagnosable, boolean isDealerReport) {
      TYPE_VARIANT typeVariant = this.bus.read(diagnosable.getDataPoints().getTypeVariant());
      String componentType = this.getComponentName(typeVariant);
      String productName = this.diagnosableProductNameProvider.get(diagnosable).getProductNameForReport();
      String componentName = this.createComponentNameForReport(componentType, productName);
      ComponentReportData componentReportData = new ComponentReportData(componentName);
      componentReportData.setEncodedComponentImage(this.createImage(diagnosable));
      componentReportData.setSpecialState(this.getSpecialStateString(diagnosable));
      this.fillComponentSpecificInformation(diagnosable, componentReportData, typeVariant, isDealerReport, this.getCurrentRole());
      if (diagnosable instanceof Component component) {
         this.fillUpdateAvailableInformation(componentReportData, component, isDealerReport);
         this.createErrorCodeData(component, componentReportData, isDealerReport);
      }

      return componentReportData;
   }

   private void fillUpdateAvailableInformation(ComponentReportData componentReportData, Component component, boolean isDealerReport) {
      VersionInfo updateAvailable = this.bus.read(component.getDataPoints().getSoftwareUpdateAvailable());
      if (isDealerReport) {
         String updateAvailableString = "";
         if (this.getCurrentRole().isIbd() && !VersionInfo.isUpToDate(updateAvailable)) {
            updateAvailableString = this.componentTileTexts.updates().get();
         }

         componentReportData.setUpdateAvailable(updateAvailableString);
      }
   }

   private void fillComponentSpecificInformation(
      Diagnosable diagnosable, ComponentReportData componentReportData, TYPE_VARIANT typeVariant, boolean isDealerReport, RoleType currentRole
   ) {
      // Rekonstruiert aus dem Bytecode (javap): je Komponententyp wird die passende Fill-Methode des
      // Wrappers aufgerufen. Nicht unterstuetzte Typen (THIRD_PARTY_DEVICE, BES2_*) setzen die Datenkarte
      // auf null, ein null-Typ ebenfalls. Der Default-Zweig entspricht dem Original (IncompatibleClassChangeError).
      Map<String, String> componentDataMap = componentReportData.getComponentDataMap();
      if (typeVariant != null) {
         TYPE type = typeVariant.getType();
         if (type != null) {
            switch (type) {
               case REMOTE_CONTROL: {
                  componentDataMap = this.wrapper.fillBrcInformationMap(isDealerReport, currentRole, componentDataMap);
                  break;
               }
               case DRIVE_UNIT: {
                  componentDataMap = this.wrapper.fillBduInformationMap(
                     isDealerReport, currentRole, this.bus.read(Components.DriveUnit.INSTANCE.getDataPoints().getProductCode()), componentDataMap
                  );
                  break;
               }
               case BATTERY: {
                  componentDataMap = this.wrapper.fillBbpInformationMap((Components.Battery) diagnosable, isDealerReport, currentRole, componentDataMap);
                  break;
               }
               case DISPLAY: {
                  componentDataMap = this.wrapper.fillBhuInformationMap(isDealerReport, currentRole, componentDataMap);
                  break;
               }
               case ANTI_LOCK_BRAKE_SYSTEM: {
                  componentDataMap = this.wrapper.fillBasInformationMap(isDealerReport, currentRole, componentDataMap);
                  break;
               }
               case CONNECT_MODULE: {
                  componentDataMap = this.wrapper.fillBcmInformationMap(isDealerReport, currentRole, componentDataMap);
                  break;
               }
               case BOSCH_BLE_DEVICE: {
                  componentDataMap = this.wrapper.fillBleInformationMap((BleDevice) diagnosable, isDealerReport, currentRole, componentDataMap);
                  break;
               }
               case THIRD_PARTY_DEVICE:
               case BES2_DISPLAY:
               case BES2_MOTOR:
               case BES2_BATTERY:
               case BES2_ANTI_LOCK_BRAKE_SYSTEM: {
                  componentDataMap = null;
                  break;
               }
               default:
                  throw new IncompatibleClassChangeError();
            }
         } else {
            componentDataMap = null;
         }
      }

      componentReportData.setComponentDataMap(componentDataMap);
   }

   private RoleType getCurrentRole() {
      return this.bus.read(CurrentRole.INSTANCE);
   }

   private ComponentReportData createComponentDataMissingComponent(Diagnosable diagnosable) {
      TYPE_VARIANT typeVariant = this.bus.read(diagnosable.getDataPoints().getTypeVariant());
      String componentType = this.getComponentName(typeVariant);
      String productName = this.determineProductNameForMissingComponent(diagnosable);
      String componentName = this.createComponentNameForReport(componentType, productName);
      ComponentReportData componentReportData = new ComponentReportData(componentName);
      componentReportData.setEncodedComponentImage(this.createImage(diagnosable));
      componentReportData.setSpecialState(this.getSpecialStateString(diagnosable));
      return componentReportData;
   }

   @Nullable
   private String determineProductNameForMissingComponent(Diagnosable diagnosable) {
      return diagnosable instanceof BoschBleDevice bleDevice ? this.bus.read(bleDevice.getDataPoints().getProductName()) : null;
   }

   private String getComponentName(TYPE_VARIANT typeVariant) {
      String componentName = null;
      if (typeVariant != null) {
         componentName = this.sharedProperties.typeToProperty(typeVariant).get();
      }

      if (StringUtils.isEmpty(componentName)) {
         componentName = this.sharedTextProperties.notAvailable().get();
      }

      return componentName;
   }

   private String createComponentNameForReport(String componentName, String productName) {
      return StringUtils.isNotEmpty(productName) ? componentName + " " + productName : componentName;
   }

   String getSpecialStateString(Diagnosable diagnosable) {
      ComponentStateWrapper worstState = SpecialStateUtils.getWorstComponentState(this.bus, diagnosable);
      String result = " ";
      if (worstState != null) {
         StringBinding stateToTextBinding = this.stateWrapper.stateToTextBinding(worstState);
         if (stateToTextBinding != null) {
            result = stateToTextBinding.get();
         }
      }

      return result;
   }

   private String createImage(Diagnosable diagnosable) {
      TYPE_VARIANT typeVariant = this.bus.read(diagnosable.getDataPoints().getTypeVariant());
      Image image = this.sharedProperties.typeVariantToIcon(typeVariant);
      return this.converter.createBase64String(this.bdSwingFXUtils.fromFXImage(image, null));
   }

   private void createErrorCodeData(Component component, ComponentReportData componentData, boolean isDealerReport) {
      ErrorCodeReportData errorCodeReportData = new ErrorCodeReportData();
      List<ErrorCodeData> errorCodeDataList = new ArrayList<>();
      if (component != null) {
         ArrayList<BikeComponentIssue> issues = new ArrayList<>(
            Objects.requireNonNullElse(this.bus.read(component.getDataPoints().getIssues()), Collections.emptyList())
         );
         issues.sort(Comparator.comparing(Issue::getSeverity));
         issues.forEach(
            issue -> {
               String name = issue.getName();
               if (isDealerReport) {
                  name = name
                     + "\n"
                     + this.formatLastOccurrence(issue.getLastOccurrence())
                     + "\n"
                     + this.reportsViewTexts.dealerComponentErrorTableOccurenceCounter().get()
                     + " "
                     + issue.getNoOccurrences();
               }

               errorCodeDataList.add(new ErrorCodeData(issue.getIssueId(), name, issue.getDescription(), null));
            }
         );
         errorCodeReportData.setErrorCodeDataList(errorCodeDataList);
         errorCodeReportData.setHeader(this.sharedTextProperties.diagnostic().get());
         errorCodeReportData.setErrorCodeHeader(this.sharedTextProperties.code().get());
         errorCodeReportData.setErrorCodeDescriptionHeader(this.sharedTextProperties.description().get());
         errorCodeReportData.setErrorCodeTitleHeader(this.reportsViewTexts.title().get());
         componentData.setErrorCodeReportData(errorCodeReportData);
      }
   }

   private String formatLastOccurrence(Instant lastOccurrence) {
      return lastOccurrence != null && !lastOccurrence.isBefore(YEAR_2000)
         ? this.sharedTextProperties.lastOccurrenceLabel().get()
            + " "
            + this.bdFormatter.localizeDateAndTime(ZonedDateTime.ofInstant(lastOccurrence, ZoneId.systemDefault()), FormatStyle.SHORT).get()
         : "-";
   }
}
