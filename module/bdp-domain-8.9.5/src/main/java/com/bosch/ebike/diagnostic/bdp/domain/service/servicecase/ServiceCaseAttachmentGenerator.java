package com.bosch.ebike.diagnostic.bdp.domain.service.servicecase;

import com.bosch.ebike.bes3.messagebus.ConfigurationBackupRecordNullable;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.BdpVersion.Methods.GetCurrentBdpVersion;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Bike;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.BikeRawDataMapper.Methods.GetBikeRawDataMap;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.logexport.LogFileExport.Methods.ExportLogsFiles;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.CurrentRole;
import com.bosch.ebike.diagnostic.base.domain.framework.util.DefaultBrowserInformation;
import com.bosch.ebike.diagnostic.base.domain.framework.util.RunRegQueryProcess;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.servicecase.BctServiceCaseData;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.servicecase.BikeServiceCaseData;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.servicecase.MessageBusObjectMapperProvider;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.servicecase.ServiceCaseData;
import com.bosch.ebike.diagnostic.base.domain.service.systeminformation.SystemInformation;
import com.bosch.ebike.diagnostic.base.domain.service.systeminformation.SystemInformationCollector;
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ActuatorTestResult;
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ActuatorTestStepId;
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ActuatorTestStepResult;
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ComponentTestResult;
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ComponentTestResultList;
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ComponentTestsServiceAddress;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ErrorMessage;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.file.ZipFileHelper;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.common.primitives.Bytes;
import com.google.inject.Inject;
import com.google.protobuf.ByteString;
import com.vdurmont.semver4j.Semver;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Map.Entry;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ServiceCaseAttachmentGenerator {
   protected static final Logger LOGGER = LoggerFactory.getLogger(ServiceCaseAttachmentGenerator.class);
   public static final String DEALER_REPORT_JSON_FILENAME = "report_dealer";
   public static final String REPORT_JSON_FILENAME = "report";
   public static final String REPORT_JSON_FILENAME_SUFFIX = ".json";
   public static final String REPORT_CCF_BDU_FILENAME = "configBackup.bdu";
   public static final String REPORT_CCF_BAS_FILENAME = "configBackup.bas";
   public static final String REPORT_CCF_SUFFIX = ".ccf";
   public static final String ATTACHMENT_FILE_NAME = "eBike_report";
   public static final String ATTACHMENT_FILE_NAME_SUFFIX = ".zip";
   public static final String LOGS_ZIP_FILE_NAME = "bdpLogs";
   public static final String LOGS_ZIP_FILE_SUFFIX = ".zip";
   public static final String SLASH = "/";
   public static final String META_DATA_USER_MAIL = "userMail";
   public static final String META_DATA_USER_NAME = "userName";
   public static final String META_DATA_USER_LANGUAGE = "userLanguage";
   public static final String META_DATA_CREATION_DATE = "creationDate";
   private final Bus bus;
   private final ZipFileHelper zipFileHelper;
   private final ObjectMapper objectMapper;
   protected final Settings settings;
   protected SystemInformationCollector systemInformationCollector;

   @Inject
   public ServiceCaseAttachmentGenerator(
      Bus bus,
      ZipFileHelper zipFileHelper,
      MessageBusObjectMapperProvider objectMapperProvider,
      Settings settings,
      SystemInformationCollector systemInformationCollector
   ) {
      this.bus = bus;
      this.zipFileHelper = zipFileHelper;
      this.objectMapper = objectMapperProvider.getObjectMapper();
      this.settings = settings;
      this.systemInformationCollector = systemInformationCollector;
   }

   protected File createBikeDataAndLogsZip(String dealerReportJson, Map<String, Object> bctBbpData, Map<String, Object> metaData) {
      LOGGER.debug("Creating zip file for service case attachment");

      File outputZip;
      try {
         Path tempDirectory = Files.createTempDirectory(null);
         List<File> filesToZip = new ArrayList<>();
         if (!bctBbpData.isEmpty()) {
            File bctReportJsonFile = this.createReportJsonInTempDirectory(this.getBctReportJson(bctBbpData, metaData), tempDirectory.toAbsolutePath(), "report");
            filesToZip.add(bctReportJsonFile);
         } else {
            File bikeReportJsonFile = this.createReportJsonInTempDirectory(this.getBikeReportJson(metaData), tempDirectory.toAbsolutePath(), "report");
            filesToZip.add(bikeReportJsonFile);
            List<File> configBackups = this.createConfigBackupsInTempDir(tempDirectory.toAbsolutePath());
            filesToZip.addAll(configBackups);
            if (dealerReportJson != null) {
               File dealerReportJsonFile = this.createReportJsonInTempDirectory(dealerReportJson, tempDirectory.toAbsolutePath(), "report_dealer");
               filesToZip.add(dealerReportJsonFile);
            }
         }

         File zippedLogs = tempDirectory.resolve("bdpLogs.zip").toFile();
         Either<ErrorResult, Unit> result = this.bus.rpcSync(ExportLogsFiles.INSTANCE, zippedLogs);
         if (result.isLeft()) {
            LOGGER.error("Could not create zip for BDP log files: {}", result.getLeft());
         } else {
            filesToZip.add(zippedLogs);
         }

         outputZip = new File(tempDirectory.toAbsolutePath() + "/eBike_report.zip");
         this.zipFileHelper.createZip(filesToZip, outputZip);
         LOGGER.info("Successfully created zip for service case: {}", outputZip.getAbsolutePath());
      } catch (IOException e) {
         LOGGER.error("Error creating zip file for service case: {}", e.getMessage());
         outputZip = null;
      }

      return outputZip;
   }

   protected List<File> createConfigBackupsInTempDir(Path parentDirectoryPath) throws IOException {
      Short noOfBackupSlots = Objects.requireNonNullElse(this.bus.read(RemoteControl.INSTANCE.getDataPoints().getAvailableConfigurationBackupSlots()), (short)4);
      Either<ErrorResult, List<File>> configurationBackups = IntStream.range(0, noOfBackupSlots)
         .mapToObj(i -> this.bus.rpcSync(RemoteControl.INSTANCE.getMethods().getLoadConfigurationBackupRecord(), (short)i))
         .collect(EitherUtils.streamCollectDirect())
         .andThen(recordsStream -> this.recordsToCcf(parentDirectoryPath, recordsStream));
      if (configurationBackups.isLeft()) {
         LOGGER.error("Could not load at least one record of config backup");
         return List.of();
      } else {
         List<File> configurationBackupFiles = configurationBackups.getRight();
         LOGGER.info("Configuration backup of BDU: {}", configurationBackupFiles);
         return configurationBackupFiles;
      }
   }

   private Either<ErrorResult, List<File>> recordsToCcf(Path parentDirectoryPath, Stream<ConfigurationBackupRecordNullable> recordsStream) {
      List<ByteString> byteStrings = recordsStream.map(a -> a.getValue().getValue()).toList();
      int sizeOfBackup = byteStrings.stream().mapToInt(ByteString::size).sum();
      byte[] backup = new byte[sizeOfBackup];
      int offset = 0;

      for (ByteString bytes : byteStrings) {
         bytes.copyTo(backup, offset);
         offset += bytes.size();
      }

      return this.getConfigurationsFromRecord(backup).andThen(ccfs -> {
         List<File> files = new ArrayList<>();

         try {
            if (!ccfs.isEmpty()) {
               File ccfBdu = new File(parentDirectoryPath + "/configBackup.bdu.ccf");
               Files.write(ccfBdu.toPath(), ccfs.get(0));
               files.add(ccfBdu);
            }

            if (ccfs.size() > 1) {
               File ccfBas = new File(parentDirectoryPath + "/configBackup.bas.ccf");
               Files.write(ccfBas.toPath(), ccfs.get(1));
               files.add(ccfBas);
            }
         } catch (IOException e) {
            LOGGER.error("Could not write to file", e);
            return Either.left(new ExceptionThrown(e));
         }

         return Either.right(files);
      });
   }

   private Either<ErrorResult, List<byte[]>> getConfigurationsFromRecord(byte[] backupRecord) {
      byte[] ccfType = "BES3CONFIG".getBytes(StandardCharsets.UTF_8);
      byte[] bytes = Arrays.copyOf(backupRecord, backupRecord.length);
      List<byte[]> ccfs = new ArrayList<>();
      int index = Bytes.indexOf(bytes, ccfType);
      if (index == 0 && bytes.length >= 15) {
         while (index == 0) {
            short size = ByteBuffer.wrap(Arrays.copyOfRange(bytes, 11, 13)).order(ByteOrder.LITTLE_ENDIAN).asShortBuffer().get();
            byte[] ccf = Arrays.copyOfRange(bytes, 0, size);
            ccfs.add(ccf);
            bytes = Arrays.copyOfRange(bytes, size, bytes.length);
            index = Bytes.indexOf(bytes, ccfType);
         }

         return Either.right(ccfs);
      } else {
         LOGGER.error("Backup data is not a valid configuration container");
         return Either.left(new ErrorMessage("Backup data is not a valid configuration container"));
      }
   }

   private File createReportJsonInTempDirectory(String reportJson, Path parentDirectoryPath, String fileName) throws IOException {
      File file = new File(parentDirectoryPath + "/" + fileName + ".json");
      Iterable<String> lines = () -> reportJson.lines().iterator();
      Files.write(file.toPath(), lines);
      return file;
   }

   protected String getBikeReportJson(Map<String, Object> metaData) {
      Map<String, ?> bikeData = this.bus.rpcSync(GetBikeRawDataMap.INSTANCE).orElse(Map.of());
      Map<String, ?> componentTestData = this.getComponentTestData();
      Map<String, Object> bdpData = this.getBdpData();
      BikeServiceCaseData serviceCaseData = new BikeServiceCaseData(
         metaData, bdpData, (Map<String, ? extends Object>)bikeData, (Map<String, ? extends Object>)componentTestData
      );
      return this.mapToJson(serviceCaseData);
   }

   protected String getBctReportJson(Map<String, Object> bctDetails, Map<String, Object> metaData) {
      Map<String, Object> bdpData = this.getBdpData();
      BctServiceCaseData serviceCaseData = new BctServiceCaseData(metaData, bdpData, bctDetails);
      return this.mapToJson(serviceCaseData);
   }

   private String mapToJson(ServiceCaseData serviceCaseData) {
      try {
         String json = this.objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(serviceCaseData);
         LOGGER.info("Service case data as json: {}", json);
         return json;
      } catch (JsonProcessingException e) {
         LOGGER.error("Could not create json for service case: ", e);
         return "{}";
      }
   }

   protected Map<String, ?> getComponentTestData() {
      Either<ErrorResult, List<Component>> connectedComponentsResult = this.bus
         .rpcSync(Bike.INSTANCE.getMethods().getGetConnectedBikeComponentsInApplication());
      return connectedComponentsResult.isLeft()
         ? Map.of()
         : connectedComponentsResult.getRight()
            .stream()
            .map(this::getTestResultsForComponent)
            .flatMap(m -> m.entrySet().stream())
            .collect(Collectors.toMap(Entry::getKey, Entry::getValue));
   }

   private Map<String, Object> getTestResultsForComponent(Component component) {
      HashMap<String, Object> componentTestResultsMap = new HashMap<>();
      List<Map<String, Object>> actuatorTestResults = this.getActuatorTestResultsForComponent(component).stream().map(testResult -> {
         Map<String, Object> actuatorTestResult = new LinkedHashMap<>();
         LinkedHashMap<String, ActuatorTestStepResult> stepResults = new LinkedHashMap<>();
         Map<ActuatorTestStepId, ActuatorTestStepResult> steps = testResult.getStepResults();
         steps.forEach((testStepId, testStepResult) -> stepResults.put(testStepId.toString(), testStepResult));
         actuatorTestResult.put("testName", testResult.getActuatorTestId().toString());
         actuatorTestResult.put("overallResult", testResult.getTestResult());
         actuatorTestResult.put("stepResults", stepResults);
         return actuatorTestResult;
      }).collect(Collectors.toList());
      componentTestResultsMap.put(component.getIdentifier(), actuatorTestResults);
      return componentTestResultsMap;
   }

   @NotNull
   private List<? extends ActuatorTestResult> getActuatorTestResultsForComponent(@NotNull Component component) {
      ComponentTestResultList testResults = this.bus.read(ComponentTestsServiceAddress.DataPoints.ComponentTestResults.INSTANCE);
      if (testResults != null) {
         ComponentTestResult testResult = testResults.getTestResult(component);
         if (testResult != null) {
            return testResult.getActuatorTestResults();
         }
      }

      return List.of();
   }

   private Map<SystemInformation, String> getSystemInfos() {
      List<SystemInformation> infos = new ArrayList<>();
      infos.add(SystemInformation.OPERATION_SYSTEM_MANUFACTURER);
      infos.add(SystemInformation.OPERATION_SYSTEM_FAMILY);
      infos.add(SystemInformation.OPERATION_SYSTEM_VERSION);
      infos.add(SystemInformation.OPERATION_SYSTEM_BUILDNUMBER);
      infos.add(SystemInformation.OPERATION_SYSTEM_BITNESS);
      infos.add(SystemInformation.PROCESSOR_NAME);
      infos.add(SystemInformation.GLOBAL_MEMORY_TOTAL);
      infos.add(SystemInformation.GLOBAL_MEMORY_AVAILABLE);
      infos.add(SystemInformation.DISPLAY_0);
      infos.add(SystemInformation.DISPLAY_1);
      return this.systemInformationCollector.getInfos(infos);
   }

   private String getBdpVersion() {
      Semver bdpVersion = this.bus.rpcSync(GetCurrentBdpVersion.INSTANCE).observeLeft(EitherUtils.log(LOGGER, "Error getting BDP version")).orElse(null);
      return Objects.toString(bdpVersion, "?");
   }

   private String getUserRole() {
      RoleType currentUserRole = this.bus.read(CurrentRole.INSTANCE);
      return currentUserRole == null ? "?" : currentUserRole.toString();
   }

   private String getDisplayResolution(Map<SystemInformation, String> sysInfos, SystemInformation display) {
      String[] result = Arrays.stream(sysInfos.getOrDefault(display, "").split("\n"))
         .filter(line -> line.contains("Active Pixels"))
         .collect(Collectors.joining())
         .split("Active Pixels");
      return result.length == 0 ? "" : result[result.length - 1].trim();
   }

   Map<String, Object> getBdpData() {
      Map<SystemInformation, String> sysInfos = this.getSystemInfos();
      File diskPartition = new File(System.getProperty("user.dir").split("\\\\")[0]);
      String defaultBrowser = new DefaultBrowserInformation(new RunRegQueryProcess()).getDefaultBrowser();
      String displays = this.getDisplayResolution(sysInfos, SystemInformation.DISPLAY_0);
      String display1 = this.getDisplayResolution(sysInfos, SystemInformation.DISPLAY_1);
      if (!display1.isEmpty()) {
         displays = displays + "," + display1;
      }

      return Map.of(
         "operatingSystem",
         String.format(
            "%s %s %s build %s %sbit",
            sysInfos.get(SystemInformation.OPERATION_SYSTEM_MANUFACTURER),
            sysInfos.get(SystemInformation.OPERATION_SYSTEM_FAMILY),
            sysInfos.get(SystemInformation.OPERATION_SYSTEM_VERSION),
            sysInfos.get(SystemInformation.OPERATION_SYSTEM_BUILDNUMBER),
            sysInfos.get(SystemInformation.OPERATION_SYSTEM_BITNESS)
         ),
         "processorName",
         sysInfos.get(SystemInformation.PROCESSOR_NAME),
         "ramTotal",
         sysInfos.get(SystemInformation.GLOBAL_MEMORY_TOTAL),
         "ramFree",
         sysInfos.get(SystemInformation.GLOBAL_MEMORY_AVAILABLE),
         "diskSize",
         diskPartition.getTotalSpace(),
         "diskFree",
         diskPartition.getUsableSpace(),
         "displayResolution",
         displays,
         "bdpVersion",
         this.getBdpVersion(),
         "userRole",
         this.getUserRole(),
         "browser",
         defaultBrowser
      );
   }
}
