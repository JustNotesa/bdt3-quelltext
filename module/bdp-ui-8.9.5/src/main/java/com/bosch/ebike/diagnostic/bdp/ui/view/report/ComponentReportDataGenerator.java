package com.bosch.ebike.diagnostic.bdp.ui.view.report;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Diagnosable;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ComponentRuntimeState;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ComponentStateWrapper;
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
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: invalid constant type: Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE; with value 12
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ConstExprent.toJava(ConstExprent.java:364)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:105)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1054)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.AssignmentExprent.toJava(AssignmentExprent.java:161)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:925)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:87)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:860)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SequenceStatement.toJava(SequenceStatement.java:107)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:860)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.IfStatement.toJava(IfStatement.java:238)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:860)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SequenceStatement.toJava(SequenceStatement.java:107)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.RootStatement.toJava(RootStatement.java:36)
      //   at org.jetbrains.java.decompiler.main.ClassWriter.writeMethod(ClassWriter.java:1351)
      //
      // Bytecode:
      // 000: aload 2
      // 001: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/common/report/reportdata/ComponentReportData.getComponentDataMap ()Ljava/util/Map;
      // 004: astore 6
      // 006: aload 3
      // 007: ifnull 102
      // 00a: aload 3
      // 00b: invokevirtual com/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT.getType ()Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE;
      // 00e: astore 7
      // 010: aload 7
      // 012: ifnull 021
      // 015: getstatic com/bosch/ebike/diagnostic/bdp/ui/view/report/ComponentReportDataGenerator$1.$SwitchMap$com$bosch$ebike$diagnostic$common$common$data$TypeVariant$TYPE [I
      // 018: aload 7
      // 01a: invokevirtual com/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE.ordinal ()I
      // 01d: iaload
      // 01e: goto 022
      // 021: bipush -1
      // 022: tableswitch 70 -1 12 221 70 78 94 129 149 165 181 197 217 221 221 221 221
      // 068: new java/lang/IncompatibleClassChangeError
      // 06b: dup
      // 06c: invokespecial java/lang/IncompatibleClassChangeError.<init> ()V
      // 06f: athrow
      // 070: aload 0
      // 071: getfield com/bosch/ebike/diagnostic/bdp/ui/view/report/ComponentReportDataGenerator.wrapper Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/BdComponentDataWrapper;
      // 074: iload 4
      // 076: aload 5
      // 078: aload 6
      // 07a: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/data/details/BdComponentDataWrapper.fillBrcInformationMap (ZLcom/bosch/ebike/diagnostic/common/common/data/RoleType;Ljava/util/Map;)Ljava/util/Map;
      // 07d: goto 100
      // 080: aload 0
      // 081: getfield com/bosch/ebike/diagnostic/bdp/ui/view/report/ComponentReportDataGenerator.wrapper Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/BdComponentDataWrapper;
      // 084: iload 4
      // 086: aload 5
      // 088: aload 0
      // 089: getfield com/bosch/ebike/diagnostic/bdp/ui/view/report/ComponentReportDataGenerator.bus Lcom/bosch/ebike/diagnostic/common/bus/Bus;
      // 08c: getstatic com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit.INSTANCE Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit;
      // 08f: invokevirtual com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit.getDataPoints ()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints;
      // 092: invokevirtual com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints.getProductCode ()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;
      // 095: invokevirtual com/bosch/ebike/diagnostic/common/bus/Bus.read (Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;)Ljava/lang/Object;
      // 098: checkcast java/lang/String
      // 09b: aload 6
      // 09d: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/data/details/BdComponentDataWrapper.fillBduInformationMap (ZLcom/bosch/ebike/diagnostic/common/common/data/RoleType;Ljava/lang/String;Ljava/util/Map;)Ljava/util/Map;
      // 0a0: goto 100
      // 0a3: aload 0
      // 0a4: getfield com/bosch/ebike/diagnostic/bdp/ui/view/report/ComponentReportDataGenerator.wrapper Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/BdComponentDataWrapper;
      // 0a7: aload 1
      // 0a8: checkcast com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$Battery
      // 0ab: iload 4
      // 0ad: aload 5
      // 0af: aload 6
      // 0b1: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/data/details/BdComponentDataWrapper.fillBbpInformationMap (Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$Battery;ZLcom/bosch/ebike/diagnostic/common/common/data/RoleType;Ljava/util/Map;)Ljava/util/Map;
      // 0b4: goto 100
      // 0b7: aload 0
      // 0b8: getfield com/bosch/ebike/diagnostic/bdp/ui/view/report/ComponentReportDataGenerator.wrapper Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/BdComponentDataWrapper;
      // 0bb: iload 4
      // 0bd: aload 5
      // 0bf: aload 6
      // 0c1: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/data/details/BdComponentDataWrapper.fillBhuInformationMap (ZLcom/bosch/ebike/diagnostic/common/common/data/RoleType;Ljava/util/Map;)Ljava/util/Map;
      // 0c4: goto 100
      // 0c7: aload 0
      // 0c8: getfield com/bosch/ebike/diagnostic/bdp/ui/view/report/ComponentReportDataGenerator.wrapper Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/BdComponentDataWrapper;
      // 0cb: iload 4
      // 0cd: aload 5
      // 0cf: aload 6
      // 0d1: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/data/details/BdComponentDataWrapper.fillBasInformationMap (ZLcom/bosch/ebike/diagnostic/common/common/data/RoleType;Ljava/util/Map;)Ljava/util/Map;
      // 0d4: goto 100
      // 0d7: aload 0
      // 0d8: getfield com/bosch/ebike/diagnostic/bdp/ui/view/report/ComponentReportDataGenerator.wrapper Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/BdComponentDataWrapper;
      // 0db: iload 4
      // 0dd: aload 5
      // 0df: aload 6
      // 0e1: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/data/details/BdComponentDataWrapper.fillBcmInformationMap (ZLcom/bosch/ebike/diagnostic/common/common/data/RoleType;Ljava/util/Map;)Ljava/util/Map;
      // 0e4: goto 100
      // 0e7: aload 0
      // 0e8: getfield com/bosch/ebike/diagnostic/bdp/ui/view/report/ComponentReportDataGenerator.wrapper Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/BdComponentDataWrapper;
      // 0eb: aload 1
      // 0ec: checkcast com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BleDevice
      // 0ef: iload 4
      // 0f1: aload 5
      // 0f3: aload 6
      // 0f5: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/data/details/BdComponentDataWrapper.fillBleInformationMap (Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BleDevice;ZLcom/bosch/ebike/diagnostic/common/common/data/RoleType;Ljava/util/Map;)Ljava/util/Map;
      // 0f8: goto 100
      // 0fb: aconst_null
      // 0fc: goto 100
      // 0ff: aconst_null
      // 100: astore 6
      // 102: aload 2
      // 103: aload 6
      // 105: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/common/report/reportdata/ComponentReportData.setComponentDataMap (Ljava/util/Map;)V
      // 108: return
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
