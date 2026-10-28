package com.bosch.ebike.diagnostic.bdp.domain.service.manufacturelog;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.MultiPurposePortStatus;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.ManufacturingLog;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.ManufacturingLog.DataPoints.UnexportedCloudEntries;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.ManufacturingLog.DataPoints.UnexportedLocalEntries;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.ManufacturingLog.Errors.CloudExportFailed;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.ManufacturingLog.Errors.LocalExportFailed;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.ManufacturingLog.Errors.LogfileParseError;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.ManufacturingLog.Errors.LogfileUploadError;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.ManufacturingLog.Errors.NotLoggedIn;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.ManufacturingLog.Methods.AddLogEntry;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.ManufacturingLog.Methods.ProcessPendingExports;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.ManufacturingLog.Methods.UploadLogEntriesWithProgressConsumer;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.DatabaseObject;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Field;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Errors.DeletedBySomeoneElse;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Errors.UpdatedBySomeoneElse;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Methods.Delete;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Methods.GetStatisticWithCustomQuery;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Methods.GetWithCustomQuery;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Methods.Put;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Methods.Update;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.DatabaseObject.IgnoreChecksum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Filesystem.Methods.ProductionLogs;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.IsLoggedIn;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.ExternalSystemUrl;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.manufacturelog.LogEntry;
import com.bosch.ebike.diagnostic.base.domain.framework.util.FileFactory;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.api.ObcConfiguration;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.base.ApiConfiguration;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.base.HttpServiceLegacy;
import com.bosch.ebike.diagnostic.base.domain.service.systeminformation.SystemInformationCollector;
import com.bosch.ebike.diagnostic.bdp.domain.service.manufacturelog.logentry.serialize.CsvSchemaProvider;
import com.bosch.ebike.diagnostic.bdp.domain.service.manufacturelog.logentry.serialize.EnumMapSerializer;
import com.bosch.ebike.diagnostic.bdp.domain.service.manufacturelog.logentry.serialize.MultiPurposePortStatusSerializer;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ErrorMessage;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.communication.obc.client.apiPackage.ManufacturerLogsApi;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.InlineObject;
import com.bosch.ebike.diagnostic.domain.crypto.SecurityModuleDriverProvider;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.JsonGenerator.Feature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.module.SimpleModule;
import com.fasterxml.jackson.dataformat.csv.CsvMapper;
import com.fasterxml.jackson.dataformat.csv.CsvSchema;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Path;
import jakarta.persistence.criteria.Root;
import jakarta.persistence.metamodel.EntityType;
import jakarta.persistence.metamodel.SingularAttribute;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.StandardOpenOption;
import java.time.InstantSource;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Collection;
import java.util.EnumMap;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import org.apache.commons.codec.digest.DigestUtils;
import org.bouncycastle.util.encoders.Hex;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
public class ManufacturingLogParticipant extends HttpServiceLegacy {
   private static final Logger LOGGER = LoggerFactory.getLogger(ManufacturingLogParticipant.class);
   @Inject
   private Settings settings;
   private final CsvSchemaProvider csvSchemaProvider;
   private final MapperFactory mapperFactory;
   private final FileFactory fileFactory;
   @Inject
   private InstantSource clock;
   @Inject
   protected ObcConfiguration config;
   protected ManufacturerLogsApi manufacturerLogsApi;
   @Inject
   protected SecurityModuleDriverProvider smDriverProvider;
   @Inject
   SystemInformationCollector systemInformationCollector;
   private Long systemIdCache = null;

   @Inject
   public ManufacturingLogParticipant(CsvSchemaProvider csvSchemaProvider, MapperFactory mapperFactory, FileFactory fileFactory) {
      super(ManufacturingLog.INSTANCE, List.of(UnexportedLocalEntries.INSTANCE, UnexportedCloudEntries.INSTANCE), ExternalSystemUrl.OBC_BASEPATH);
      this.csvSchemaProvider = csvSchemaProvider;
      this.mapperFactory = mapperFactory;
      this.fileFactory = fileFactory;
      this.silentUpdate(UnexportedLocalEntries.INSTANCE, 0);
      this.silentUpdate(UnexportedCloudEntries.INSTANCE, 0);
   }

   @Override
   protected void doInit() {
      super.doInit();
      this.registerMethods();
      this.afterInitialization(Database.INSTANCE, this::checkForUnexportedEntries);
   }

   synchronized long getSystemId() {
      if (this.systemIdCache == null) {
         String systemId = this.systemInformationCollector.getSystemId();
         byte[] hash = DigestUtils.sha256(systemId);
         this.systemIdCache = ByteBuffer.wrap(hash).getLong();
      }

      return this.systemIdCache;
   }

   protected void checkForUnexportedEntries() {
      this.bus
         .rpcSync(
            GetStatisticWithCustomQuery.INSTANCE,
            (criteriaBuilder, entityManager) -> getCountForBooleanFieldFalse(criteriaBuilder, entityManager, LogEntry._locallyExported)
         )
         .handle(EitherUtils.log(LOGGER, "Error getting not locally exported entries"), it -> this.update(UnexportedLocalEntries.INSTANCE, it.intValue()));
      this.bus
         .rpcSync(
            GetStatisticWithCustomQuery.INSTANCE,
            (criteriaBuilder, entityManager) -> getCountForBooleanFieldFalse(criteriaBuilder, entityManager, LogEntry._cloudlyExported)
         )
         .handle(EitherUtils.log(LOGGER, "Error getting not cloudly exported entries"), it -> this.update(UnexportedCloudEntries.INSTANCE, it.intValue()));
   }

   protected static CriteriaQuery<Long> getCountForBooleanFieldFalse(
      CriteriaBuilder criteriaBuilder, EntityManager entityManager, Field<LogEntry, Boolean> booleanField
   ) {
      EntityType<LogEntry> logEntryMeta = entityManager.getMetamodel().entity(LogEntry.class);
      SingularAttribute<? super LogEntry, Boolean> fieldMeta = logEntryMeta.getSingularAttribute(booleanField.getName(), Boolean.class);
      CriteriaQuery<Long> query = criteriaBuilder.createQuery(Long.class);
      Root<LogEntry> logEntryRoot = query.from(logEntryMeta);
      Path<Boolean> locallyExported = logEntryRoot.get(fieldMeta);
      return query.select(criteriaBuilder.count(logEntryRoot)).where(criteriaBuilder.equal(locallyExported, false));
   }

   private void registerMethods() {
      this.registerMethod(UploadLogEntriesWithProgressConsumer.INSTANCE, this::uploadLogEntriesWithProgressConsumer);
      this.registerMethod(ProcessPendingExports.INSTANCE, u -> this.processPendingExports());
      this.registerMethod(AddLogEntry.INSTANCE, this::addLogEntry);
   }

   protected Either<ErrorResult, Unit> uploadLogEntriesWithProgressConsumer(Pair<? extends File, ? extends Consumer<Double>> pair) {
      return this.convertCsvFileToJsonStrings(pair.getFirst())
         .andThen(jsonStringList -> this.uploadToCloud(jsonStringList, (Consumer<Double>)pair.getSecond()));
   }

   private Either<ErrorResult, List<String>> convertCsvFileToJsonStrings(File csvFile) {
      return Either.left(new ErrorMessage("Not implemented"));
   }

   private Either<ErrorResult, List<String>> convertToJsonStringList(Collection<LogEntry> entryList) {
      ObjectMapper jsonMapper = this.mapperFactory.createObjectMapper();
      return entryList.stream().map(logEntry -> this.serializeToJson(jsonMapper, logEntry)).collect(EitherUtils.listCollectDirect());
   }

   private Either<ErrorResult, String> serializeToJson(ObjectMapper jsonMapper, LogEntry logEntry) {
      try {
         return Either.right(jsonMapper.writeValueAsString(logEntry));
      } catch (JsonProcessingException ex) {
         LOGGER.warn("Failed converting log entry to JSON: '{}'", logEntry, ex);
         return Either.left(LogfileParseError.INSTANCE);
      }
   }

   private Either<ErrorResult, byte[]> convertLogEntryToByteArray(LogEntry logEntry) {
      try {
         CsvMapper mapper = this.createCsvMapper();
         CsvSchema schema = this.csvSchemaProvider.getManufactureLogSchema(false);
         byte[] csvEntry = mapper.writerWithSchemaFor(LogEntry.class).with(schema).writeValueAsBytes(logEntry);
         return Either.right(csvEntry);
      } catch (JsonProcessingException e) {
         LOGGER.error("Error parsing log entry for checksum and signature creation", e);
         return Either.left(new ExceptionThrown(e));
      }
   }

   private String calculateSha256Checksum(byte[] value) {
      byte[] sha256 = DigestUtils.sha256(value);
      return Hex.toHexString(sha256);
   }

   private Either<ErrorResult, String> calculateSignature(byte[] value) {
      return this.smDriverProvider
         .get()
         .andThen(
            driver -> {
               try (driver) {
                  return driver.signEddsa(value)
                     .andThen(
                        signature -> signature.length == 64
                           ? Either.right(Hex.toHexString(signature))
                           : Either.left(new ErrorMessage("Signature has wrong length: " + signature.length))
                     );
               }
            }
         );
   }

   protected Either<ErrorResult, Unit> addChecksumAndSignature(LogEntry logEntry) {
      return this.convertLogEntryToByteArray(logEntry).andThen(bytes -> {
         String sha256 = this.calculateSha256Checksum(bytes);
         return this.calculateSignature(bytes).andThen(signature -> {
            logEntry.setSha256(sha256);
            logEntry.setSignature(signature);
            return Either.right(Unit.INSTANCE);
         });
      });
   }

   protected synchronized Either<ErrorResult, Unit> addLogEntry(LogEntry logEntry) {
      logEntry.setSystemId(this.getSystemId());
      logEntry.setLocallyExported(this.settings.get(Setting.ManufactureLogNoFileExport));
      logEntry.setCloudlyExported(!this.settings.get(Setting.AutoSaveProtocolsInCloud));
      if (!logEntry.isLocallyExported()) {
         this.modify(UnexportedLocalEntries.INSTANCE, it -> it + 1);
      }

      if (!logEntry.isCloudlyExported()) {
         this.modify(UnexportedCloudEntries.INSTANCE, it -> it + 1);
      }

      return this.addChecksumAndSignature(logEntry)
         .observeLeft(EitherUtils.log(LOGGER, "Error calculating signatures!"))
         .sequence(() -> this.bus.rpcSync(Put.INSTANCE, logEntry).sequence(this::processPendingExports));
   }

   protected synchronized Either<ErrorResult, Unit> processPendingExports() {
      return this.processLocalPendingExports()
         .<ErrorResult>mapLeft(LocalExportFailed::new)
         .andThen(u -> this.processCloudPendingExports().<ErrorResult>mapLeft(CloudExportFailed::new));
   }

   private Either<ErrorResult, Unit> processLocalPendingExports() {
      return this.bus
         .<Function3<? super CriteriaBuilder, ? super CriteriaQuery<LogEntry>, ? super EntityManager, ? extends CriteriaQuery<LogEntry>>, List<LogEntry>>rpcSync(
            new GetWithCustomQuery<>(LogEntry.class),
            (criteriaBuilder, logEntryCriteriaQuery, entityManager) -> {
               Root<LogEntry> root = logEntryCriteriaQuery.from(LogEntry.class);
               return logEntryCriteriaQuery.where(
                  criteriaBuilder.equal(root.get(LogEntry._locallyExported.getName()), false),
                  criteriaBuilder.equal(root.get(LogEntry._systemId.getName()), this.getSystemId())
               );
            }
         )
         .andThen(
            localLogEntries -> {
               if (!localLogEntries.isEmpty()) {
                  int numberOfEntriesToWrite = localLogEntries.size();
                  LOGGER.info("Store '{}' log entry in local CSV", numberOfEntriesToWrite);
                  Pair<Stream<ErrorResult>, Stream<LogEntry>> exportResults = this.storeLocalLogEntriesToCsvAction(localLogEntries);
                  Stream<ErrorResult> exportingFailures = exportResults.getFirst();
                  List<LogEntry> successfullyExported = exportResults.getSecond().collect(Collectors.toList());
                  Stream<ErrorResult> exportErrors = successfullyExported.stream()
                     .peek(it -> it.setLocallyExported(true))
                     .map(this::updateOrDeleteEntryInDb)
                     .flatMap(it -> it.leftToOptional().stream())
                     .filter(e -> !(e instanceof UpdatedBySomeoneElse) && e != DeletedBySomeoneElse.INSTANCE);
                  this.modify(UnexportedLocalEntries.INSTANCE, it -> it - successfullyExported.size());
                  List<ErrorResult> totalErrors = Stream.concat(exportingFailures, exportErrors).collect(Collectors.toList());
                  if (!totalErrors.isEmpty()) {
                     LOGGER.error("Couldn't export {} entries to CSV", totalErrors.size());
                     LOGGER.error("Detailed errors: {}", totalErrors);
                     return Either.left(LogfileParseError.INSTANCE);
                  }
               }

               return Either.right(Unit.INSTANCE);
            }
         );
   }

   private Either<ErrorResult, Unit> processCloudPendingExports() {
      return this.bus
         .<Function3<? super CriteriaBuilder, ? super CriteriaQuery<LogEntry>, ? super EntityManager, ? extends CriteriaQuery<LogEntry>>, List<LogEntry>>rpcSync(
            new GetWithCustomQuery<>(LogEntry.class),
            (criteriaBuilder, logEntryCriteriaQuery, entityManager) -> {
               Root<LogEntry> root = logEntryCriteriaQuery.from(LogEntry.class);
               return logEntryCriteriaQuery.where(
                  criteriaBuilder.equal(root.get(LogEntry._cloudlyExported.getName()), false),
                  criteriaBuilder.equal(root.get(LogEntry._systemId.getName()), this.getSystemId())
               );
            }
         )
         .also(logEntries -> this.convertToJsonStringList(logEntries).andThen(jsons -> this.uploadToCloud(jsons, null)))
         .observeLeft(EitherUtils.log(LOGGER, "Failed to upload log entries"))
         .observeRight(entries -> {
            this.settings.put(Setting.LatestLogStorageTimestamp, this.clock.millis());
            entries.stream().peek(it -> it.setCloudlyExported(true)).forEach(this::updateOrDeleteEntryInDb);
            this.modify(UnexportedCloudEntries.INSTANCE, it -> it - entries.size());
         })
         .discard();
   }

   protected Either<ErrorResult, Unit> uploadToCloud(List<String> jsonStringList, Consumer<Double> progressListener) {
      if (!this.settings.get(Setting.ShowProductionDataUploadFeature)) {
         return Either.right(Unit.INSTANCE);
      }

      if (!Boolean.TRUE.equals(this.bus.read(IsLoggedIn.INSTANCE))) {
         LOGGER.debug("user is not logged in, skipping upload to cloud of manufacture logs");
         return Either.left(NotLoggedIn.INSTANCE);
      }

      try {
         List<Object> objectList = jsonStringList.stream().map(Object.class::cast).collect(Collectors.toList());
         InlineObject body = new InlineObject(objectList);
         this.manufacturerLogsApi.oemManufacturerLogsPost(this.getUserAgent(), body);
         if (progressListener != null) {
            progressListener.accept(1.0);
         }

         return Either.right(Unit.INSTANCE);
      } catch (Exception e) {
         LOGGER.error("Error uploading logs", e);
         return Either.left(LogfileUploadError.INSTANCE);
      }
   }

   private Either<ErrorResult, Unit> updateOrDeleteEntryInDb(LogEntry logEntry) {
      boolean shouldDeleteIfExportDone = !this.settings.get(Setting.ManufactureLogKeepFullyExportedEntriesInDb)
         && !this.settings.get(Setting.ManufactureLogNoFileExport);
      Boolean isLog2CloudSettingEnabled = this.settings.get(Setting.AutoSaveProtocolsInCloud);
      boolean exportDone = logEntry.isLocallyExported() && (logEntry.isCloudlyExported() || !isLog2CloudSettingEnabled);
      return shouldDeleteIfExportDone && exportDone
         ? this.bus.rpcSync(Delete.INSTANCE, logEntry)
         : this.bus.rpcSync(new Update<>(LogEntry.class), logEntry).discard();
   }

   private Pair<Stream<ErrorResult>, Stream<LogEntry>> storeLocalLogEntriesToCsvAction(List<LogEntry> localLogEntries) {
      CsvMapper mapper = this.createCsvMapper();

      try (OutputStream outputStream = this.getManufactureLogOutputStream()) {
         return localLogEntries.stream().map(entry -> this.storeLogEntryToCsv(mapper, outputStream, entry)).collect(EitherUtils.streamCollectDirectAll());
      } catch (Exception e) {
         LOGGER.debug(e.getMessage(), e);
         return new Pair<>(Stream.<ErrorResult>generate(() -> new ExceptionThrown(e)).limit(localLogEntries.size()), Stream.of());
      }
   }

   private Either<ErrorResult, LogEntry> storeLogEntryToCsv(CsvMapper mapper, OutputStream fileOutputStream, LogEntry entry) {
      try {
         CsvSchema schema = this.csvSchemaProvider.getManufactureLogSchema(false);
         mapper.writerWithSchemaFor(LogEntry.class).with(schema).withoutFeatures(Feature.AUTO_CLOSE_TARGET).writeValue(fileOutputStream, entry);
         LOGGER.info("Successfully written log entry: '{}'", entry);
         return Either.right(entry);
      } catch (IOException ex) {
         LOGGER.warn("Writing log entry to CSV failed: '{}' ", entry, ex);
         return Either.left(new ExceptionThrown(ex));
      }
   }

   private CsvMapper createCsvMapper() {
      CsvMapper mapper = this.mapperFactory.createCsvMapper();
      SimpleModule module = new SimpleModule();
      mapper.addMixIn(DatabaseObject.class, IgnoreChecksum.class);
      module.addSerializer(EnumMap.class, new EnumMapSerializer());
      module.addSerializer(MultiPurposePortStatus.class, new MultiPurposePortStatusSerializer());
      mapper.registerModule(module);
      mapper.configure(com.fasterxml.jackson.dataformat.csv.CsvGenerator.Feature.STRICT_CHECK_FOR_QUOTING, true);
      mapper.configure(com.fasterxml.jackson.dataformat.csv.CsvGenerator.Feature.ESCAPE_CONTROL_CHARS_WITH_ESCAPE_CHAR, true);
      return mapper;
   }

   private OutputStream getManufactureLogOutputStream() throws ManufactureLogFileException {
      java.nio.file.Path path = this.getManufactureLogFile();
      if (!this.fileFactory.fileExists(path)) {
         try {
            this.fileFactory.writeString(path, this.csvSchemaProvider.getHeaderWithNewline(), StandardOpenOption.CREATE_NEW);
         } catch (FileAlreadyExistsException ex) {
            LOGGER.debug("Someone's messing with us, breaking on syscall and then adding files!");
         } catch (IOException ex) {
            LOGGER.error("Creating manufacture log failed", ex);
            throw new ManufactureLogFileException("Creating manufacturer log failed.", ex);
         }
      }

      try {
         return this.fileFactory.createFileOutputStream(path.toFile(), true);
      } catch (FileNotFoundException ex) {
         throw new ManufactureLogFileException("Casting file to output stream failed.", ex);
      }
   }

   private java.nio.file.Path getManufactureLogFile() throws ManufactureLogFileException {
      java.nio.file.Path logSaveLocation = this.settings.get(Setting.LogSaveLocation);
      if (logSaveLocation == null) {
         Either<ErrorResult, java.nio.file.Path> result = this.getBus().rpcSync(ProductionLogs.INSTANCE);
         if (!result.isRight()) {
            throw new ManufactureLogFileException("Log file location path is not available.");
         }

         logSaveLocation = result.getRight();
         LOGGER.info("Manufacturer Log path not set. Use default path: {}", logSaveLocation);
      }

      String productionLine = this.settings.get(Setting.ProductionLocation);
      DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
      LocalDate localDate = LocalDate.now();
      String date = dateFormatter.format(localDate);
      return logSaveLocation.resolve("manufacture_" + this.filenameSafeProductionLineOrEmptyString(productionLine) + date + ".csv");
   }

   String filenameSafeProductionLineOrEmptyString(String productionLine) {
      return productionLine != null && !productionLine.isBlank() ? productionLine.replaceAll("[\u0001-\u001f<>:\"/\\\\|?*\n\r]", "_") + "_" : "";
   }

   @Override
   public void setBasePath(String basePath) {
      this.manufacturerLogsApi = this.config.getManufactureLogApi(basePath);
   }

   @Override
   protected List<? extends ApiConfiguration> getConfigurations() {
      return List.of(this.config);
   }
}
