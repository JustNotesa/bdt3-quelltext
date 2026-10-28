package com.bosch.ebike.diagnostic.bdp.ui.view.settings.productionsettings;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.CurrentRole;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.common.settings.data.ConfigureSource;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.InvalidPathException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import java.util.function.Consumer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javax.inject.Inject;
import javax.inject.Singleton;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
public class ProductionArticleNumberToConfigurationMapping {
   public static final String CONFIG_PATTERN_PART = "[^\\\\]+";
   private static final String TITLE_ARTICLENO = "OEMArticleNo";
   private static final String TITLE_CONFIGURATIONNAME = "OEMConfigurationName";
   private static final String TITLE_DESCRIPTION = "Beschreibung";
   private static final Pattern VALID_ARTICLE_PATTERN = Pattern.compile("^.+$");
   private static final Pattern VALID_CONFIGURATION_PATTERN = Pattern.compile("^[^\\\\]+\\\\[^\\\\]+\\\\[^\\\\]+$");
   private static final Logger LOGGER = LoggerFactory.getLogger(ProductionArticleNumberToConfigurationMapping.class);
   private final Settings settings;
   private final ObjectProperty<ProductionArticleNumberToConfigurationMapping.ArticleNumberToConfigurationMappingStatus> articleNumberToConfigurationMappingStatusProperty = new SimpleObjectProperty<>(
      ProductionArticleNumberToConfigurationMapping.ArticleNumberToConfigurationMappingStatus.UNDEFINED
   );
   private final StringProperty lastValidOEMArticleNo = new SimpleStringProperty();
   private final ProductionArticleNumberToConfigurationColumnInterpreter productionArticleNumberToConfigurationColumnInterpreter = new ProductionArticleNumberToConfigurationColumnInterpreter();
   private final UiParticipantMixin participantMixin;
   private List<CSVRecord> records;

   @Inject
   public ProductionArticleNumberToConfigurationMapping(Settings settings, UiParticipantMixin participantMixin) {
      this.settings = settings;
      this.participantMixin = participantMixin;
      settings.subscribe(Setting.ConfigureSource, it -> this.readCsvIfConditionsMet());
      settings.subscribe(Setting.ConfigurationDbExcelFile, it -> this.readCsvIfConditionsMet());
      settings.subscribe(Setting.ExpandConfigurationSearchByArticleNumber, it -> this.readCsvIfConditionsMet());
      participantMixin.subscribeToDataPointAndRead(CurrentRole.INSTANCE, (Consumer<RoleType>) roleType -> this.readCsvIfConditionsMet());
      participantMixin.subscribeToDataPointAndRead(CurrentRole.INSTANCE, role -> {
         if (Objects.nonNull(role) && role.isIbd()) {
            this.clearParsingState();
         }
      });
      this.readCsvIfConditionsMet();
      this.clearParsingState();
   }

   String getColumnForArticleNumber(String queryArticleNumber, ProductionArticleNumberToConfigurationMapping.QueryKey queryKey) {
      if (this.articleNumberToConfigurationMappingStatusProperty.get()
         == ProductionArticleNumberToConfigurationMapping.ArticleNumberToConfigurationMappingStatus.VALID) {
         Iterator<CSVRecord> recordsIterator = this.records.iterator();
         CSVRecord csvHeader = recordsIterator.next();
         int queryHeaderIndex = this.getIndexForText(queryKey.getCsvHeaderName(), csvHeader);
         int articleNumberIndex = this.getIndexForText("OEMArticleNo", csvHeader);

         while (recordsIterator.hasNext()) {
            CSVRecord csvEntry = recordsIterator.next();
            String articleNumber = csvEntry.size() > articleNumberIndex ? csvEntry.get(articleNumberIndex) : "";
            if (StringUtils.equals(articleNumber, queryArticleNumber)) {
               return csvEntry.get(queryHeaderIndex);
            }
         }
      }

      return "";
   }

   public String getArticleNumberFor(String brandName, String containerName, String configName) {
      List<String> articleNumbersFor = this.getArticleNumbersFor(brandName, containerName, configName);
      return articleNumbersFor.isEmpty() ? "" : articleNumbersFor.get(0);
   }

   public List<String> getArticleNumbersFor(String brandName, String containerName, String configName) {
      ArrayList<String> result = new ArrayList<>();
      if (StringUtils.isAnyEmpty(brandName, containerName, configName)) {
         return result;
      }

      try {
         if (this.articleNumberToConfigurationMappingStatusProperty.get()
            == ProductionArticleNumberToConfigurationMapping.ArticleNumberToConfigurationMappingStatus.VALID) {
            Iterator<CSVRecord> recordsIterator = this.records.iterator();
            CSVRecord csvHeader = recordsIterator.next();
            int queryHeaderIndex = this.getIndexForText("OEMConfigurationName", csvHeader);
            int articleNumberIndex = this.getIndexForText("OEMArticleNo", csvHeader);

            while (recordsIterator.hasNext()) {
               CSVRecord csvEntry = recordsIterator.next();
               String configCandidate = csvEntry.get(queryHeaderIndex);
               CsvConfigIdentifier parsedConfig = this.productionArticleNumberToConfigurationColumnInterpreter.parseCsvConfigurationEntry(configCandidate);
               if (brandName.equalsIgnoreCase(parsedConfig.brandName())
                  && containerName.equalsIgnoreCase(parsedConfig.releaseSetName())
                  && configName.equalsIgnoreCase(parsedConfig.configurationName())) {
                  result.add(csvEntry.get(articleNumberIndex));
               }
            }
         }
      } catch (ArticleNumberToConfigurationMappingReadException ex) {
         LOGGER.error("Error retrieving article number for brand {}, container {}, configname {}", brandName, containerName, configName, ex);
      }

      return result;
   }

   public Map<String, String> getAllColumnsStartingWithArticleNumber(String queryArticleNumber, ProductionArticleNumberToConfigurationMapping.QueryKey queryKey) {
      TreeMap<String, String> resultingCsvColumnsWithArticleNumber = new TreeMap<>();
      if (this.articleNumberToConfigurationMappingStatusProperty.get()
         == ProductionArticleNumberToConfigurationMapping.ArticleNumberToConfigurationMappingStatus.VALID) {
         Iterator<CSVRecord> recordsIterator = this.records.iterator();
         CSVRecord csvHeader = recordsIterator.next();
         int queryHeaderIndex = this.getIndexForText(queryKey.getCsvHeaderName(), csvHeader);
         int articleNumberIndex = this.getIndexForText("OEMArticleNo", csvHeader);

         while (recordsIterator.hasNext()) {
            CSVRecord csvEntry = recordsIterator.next();
            String articleNumber = csvEntry.size() > articleNumberIndex ? csvEntry.get(articleNumberIndex) : "";
            if (StringUtils.startsWith(articleNumber, queryArticleNumber)) {
               resultingCsvColumnsWithArticleNumber.put(csvEntry.get(queryHeaderIndex), articleNumber);
            }
         }
      }

      return resultingCsvColumnsWithArticleNumber;
   }

   public ProductionArticleNumberToConfigurationMapping.ArticleNumberToConfigurationMappingStatus getArticleNumberToConfigurationMappingStatus() {
      return this.articleNumberToConfigurationMappingStatusProperty.get();
   }

   public StringProperty lastValidOEMArticleNoProperty() {
      return this.lastValidOEMArticleNo;
   }

   public void parseFileFromPathIfConditionsAreMet(String path) {
      if (this.isConfigSourceCsvAndSearchByArticleNumberEnabledInSettings()) {
         try {
            this.parseFile(path);
         } catch (ArticleNumberToConfigurationMappingReadException ex) {
            this.participantMixin
               .getUiExecutor()
               .execute(() -> this.articleNumberToConfigurationMappingStatusProperty.set(ex.getArticleNumberToConfigurationMappingStatus()));
            LOGGER.info(ex.getMessage(), ex);
         }
      }
   }

   public void parseFileFromPath(String path) {
      try {
         this.parseFile(path);
      } catch (ArticleNumberToConfigurationMappingReadException ex) {
         this.participantMixin
            .getUiExecutor()
            .execute(() -> this.articleNumberToConfigurationMappingStatusProperty.set(ex.getArticleNumberToConfigurationMappingStatus()));
         LOGGER.info(ex.getMessage(), ex);
      }
   }

   private void parseFile(String path) throws ArticleNumberToConfigurationMappingReadException {
      this.clearParsingState();
      this.verifyPathAndFilename(path);
      this.records = this.parseRecords(path);
      Iterator<CSVRecord> recordsIterator = this.records.iterator();
      this.verifyFileNotEmpty(recordsIterator);
      CSVRecord headerRecord = recordsIterator.next();
      this.verifyHeader(headerRecord);
      this.verifyFileRecordsAvailable(this.records);
      this.verifyFileContents(headerRecord, recordsIterator);
      this.participantMixin
         .getUiExecutor()
         .execute(
            () -> this.articleNumberToConfigurationMappingStatusProperty
               .set(ProductionArticleNumberToConfigurationMapping.ArticleNumberToConfigurationMappingStatus.VALID)
         );
   }

   private void clearParsingState() {
      this.participantMixin
         .getUiExecutor()
         .execute(
            () -> {
               this.lastValidOEMArticleNo.set("");
               this.articleNumberToConfigurationMappingStatusProperty
                  .set(ProductionArticleNumberToConfigurationMapping.ArticleNumberToConfigurationMappingStatus.UNDEFINED);
            }
         );
   }

   void verifyFileContents(CSVRecord headerRecord, Iterator<CSVRecord> records) throws ArticleNumberToConfigurationMappingReadException {
      int headerColumnSize = headerRecord.size();
      int articleNumberIndex = this.getIndexForText("OEMArticleNo", headerRecord);
      int configNameIndex = this.getIndexForText("OEMConfigurationName", headerRecord);
      Set<String> uniqueArticleNumber = new HashSet<>();

      while (records.hasNext()) {
         CSVRecord csvRecord = records.next();
         this.verifyColumnCount(headerColumnSize, csvRecord);
         String articleNumber = csvRecord.size() > articleNumberIndex ? csvRecord.get(articleNumberIndex) : "";
         this.verifyFormatting(configNameIndex, csvRecord, articleNumber);
         this.verifyUniqueArticleNumber(uniqueArticleNumber, articleNumber);
         this.participantMixin.getUiExecutor().execute(() -> this.lastValidOEMArticleNo.set(articleNumber.trim()));
      }
   }

   private void verifyFileRecordsAvailable(List<CSVRecord> records) throws ArticleNumberToConfigurationMappingReadException {
      if (records.size() <= 1) {
         throw new ArticleNumberToConfigurationMappingReadException(
            "File has no records", ProductionArticleNumberToConfigurationMapping.ArticleNumberToConfigurationMappingStatus.FILE_STRUCTURE_INVALID
         );
      }
   }

   private void verifyUniqueArticleNumber(Set<String> uniqueArticleNumber, String articleNumber) throws ArticleNumberToConfigurationMappingReadException {
      if (uniqueArticleNumber.contains(articleNumber)) {
         throw new ArticleNumberToConfigurationMappingReadException(
            "Article Number " + articleNumber + " is not unique",
            ProductionArticleNumberToConfigurationMapping.ArticleNumberToConfigurationMappingStatus.FILE_STRUCTURE_INVALID
         );
      }

      uniqueArticleNumber.add(articleNumber);
   }

   private void verifyFormatting(int configNameIndex, CSVRecord recordElement, String articleNumber) throws ArticleNumberToConfigurationMappingReadException {
      String configName = recordElement.size() > configNameIndex ? recordElement.get(configNameIndex) : "";
      Matcher articleNumberMatcher = VALID_ARTICLE_PATTERN.matcher(articleNumber);
      Matcher configNameMatcher = VALID_CONFIGURATION_PATTERN.matcher(configName);
      if (!articleNumberMatcher.matches() || !configNameMatcher.matches()) {
         throw new ArticleNumberToConfigurationMappingReadException(
            "Article Number Format or ConfigurationName Format not valid",
            ProductionArticleNumberToConfigurationMapping.ArticleNumberToConfigurationMappingStatus.FILE_STRUCTURE_INVALID
         );
      }
   }

   private void verifyColumnCount(int headerColumnSize, CSVRecord recordElement) throws ArticleNumberToConfigurationMappingReadException {
      if (recordElement.size() != headerColumnSize) {
         throw new ArticleNumberToConfigurationMappingReadException(
            "Wrong number of columns", ProductionArticleNumberToConfigurationMapping.ArticleNumberToConfigurationMappingStatus.FILE_STRUCTURE_INVALID
         );
      }
   }

   private void verifyFileNotEmpty(Iterator<CSVRecord> recordsIterator) throws ArticleNumberToConfigurationMappingReadException {
      if (!recordsIterator.hasNext()) {
         throw new ArticleNumberToConfigurationMappingReadException(
            "file is empty", ProductionArticleNumberToConfigurationMapping.ArticleNumberToConfigurationMappingStatus.FILE_STRUCTURE_INVALID
         );
      }
   }

   private List<CSVRecord> parseRecords(String path) throws ArticleNumberToConfigurationMappingReadException {
      try {
         File file = new File(path);
         CSVFormat format = CSVFormat.EXCEL.builder().setDelimiter(';').setTrim(true).build();

         try (CSVParser parser = CSVParser.parse(file, StandardCharsets.UTF_8, format)) {
            return parser.getRecords();
         }
      } catch (IOException | InvalidPathException e) {
         throw new ArticleNumberToConfigurationMappingReadException(
            "Error loading file", e, ProductionArticleNumberToConfigurationMapping.ArticleNumberToConfigurationMappingStatus.FILE_NOT_READABLE
         );
      }
   }

   private void verifyPathAndFilename(String path) throws ArticleNumberToConfigurationMappingReadException {
      if (StringUtils.isBlank(path)) {
         throw new ArticleNumberToConfigurationMappingReadException(
            "path to csv file does not exist: " + path,
            ProductionArticleNumberToConfigurationMapping.ArticleNumberToConfigurationMappingStatus.FILE_NOT_READABLE
         );
      }
   }

   private void verifyHeader(CSVRecord headerRecord) throws ArticleNumberToConfigurationMappingReadException {
      this.verifyHeaderColumn(headerRecord, "OEMArticleNo");
      this.verifyHeaderColumn(headerRecord, "OEMConfigurationName");
   }

   private void verifyHeaderColumn(CSVRecord headerRecord, String headerName) throws ArticleNumberToConfigurationMappingReadException {
      int columnArticleNo = this.getIndexForText(headerName, headerRecord);
      if (columnArticleNo < 0) {
         throw new ArticleNumberToConfigurationMappingReadException(
            "csv file misses header column: " + headerName,
            ProductionArticleNumberToConfigurationMapping.ArticleNumberToConfigurationMappingStatus.FILE_STRUCTURE_INVALID
         );
      }
   }

   private void parseFileFromSettings() {
      this.parseFileFromPathIfConditionsAreMet(this.settings.get(Setting.ConfigurationDbExcelFile));
   }

   private int getIndexForText(String searchText, CSVRecord csvRecord) {
      for (int i = 0; i < csvRecord.size(); i++) {
         if (StringUtils.equals(searchText, csvRecord.get(i))) {
            return i;
         }
      }

      return -1;
   }

   public void readCsvIfConditionsMet() {
      if (this.isConfigSourceCsvAndSearchByArticleNumberEnabledInSettings()) {
         this.parseFileFromSettings();
      } else {
         this.clearParsingState();
      }
   }

   public boolean isConfigSourceCsvAndSearchByArticleNumberEnabledInSettings() {
      boolean csvSourceConfigured = this.settings.get(Setting.ConfigureSource) == ConfigureSource.CSV;
      boolean searchByArticleNumberEnabled = this.settings.get(Setting.ExpandConfigurationSearchByArticleNumber);
      return csvSourceConfigured && searchByArticleNumberEnabled;
   }

   public ReadOnlyObjectProperty<ProductionArticleNumberToConfigurationMapping.ArticleNumberToConfigurationMappingStatus> getArticleNumberToConfigurationMappingStatusProperty() {
      return this.articleNumberToConfigurationMappingStatusProperty;
   }

   public boolean isCsvValid() {
      return this.articleNumberToConfigurationMappingStatusProperty.get()
         == ProductionArticleNumberToConfigurationMapping.ArticleNumberToConfigurationMappingStatus.VALID;
   }

   public enum ArticleNumberToConfigurationMappingStatus {
      VALID,
      FILE_NOT_READABLE,
      FILE_STRUCTURE_INVALID,
      UNDEFINED;
   }

   public enum QueryKey {
      CONFIGURATION("OEMConfigurationName"),
      DESCRIPTION("Beschreibung");

      private final String csvHeaderName;

      QueryKey(String csvHeaderName) {
         this.csvHeaderName = csvHeaderName;
      }

      public String getCsvHeaderName() {
         return this.csvHeaderName;
      }
   }
}
