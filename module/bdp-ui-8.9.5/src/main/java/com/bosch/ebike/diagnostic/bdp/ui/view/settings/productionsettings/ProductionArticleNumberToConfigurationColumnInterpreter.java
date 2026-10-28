package com.bosch.ebike.diagnostic.bdp.ui.view.settings.productionsettings;

import java.util.Map;
import java.util.Map.Entry;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ProductionArticleNumberToConfigurationColumnInterpreter {
   private static final Pattern CONFIG_ENTRY_PATTERN = Pattern.compile("^([^\\\\]+)\\\\([^\\\\]+)\\\\([^\\\\]+)$");
   private static final Logger LOGGER = LoggerFactory.getLogger(ProductionArticleNumberToConfigurationColumnInterpreter.class);

   public CsvConfigIdentifier parseCsvConfigurationEntry(String configurationColumn) throws ArticleNumberToConfigurationMappingReadException {
      Matcher brandNameMatcher = CONFIG_ENTRY_PATTERN.matcher(configurationColumn);
      if (!brandNameMatcher.matches()) {
         throw new ArticleNumberToConfigurationMappingReadException(
            "Could not interpret config in csv: " + configurationColumn,
            ProductionArticleNumberToConfigurationMapping.ArticleNumberToConfigurationMappingStatus.FILE_STRUCTURE_INVALID
         );
      } else {
         return new CsvConfigIdentifier(brandNameMatcher.group(1), brandNameMatcher.group(2), brandNameMatcher.group(3));
      }
   }

   public boolean findAnyMatch(Map<String, String> csvConfigurationCandidatesColumns, String brandName, String containerName, String configurationName) {
      if (csvConfigurationCandidatesColumns != null) {
         for (Entry<String, String> entry : csvConfigurationCandidatesColumns.entrySet()) {
            if (this.matches(entry.getKey(), brandName, containerName, configurationName)) {
               return true;
            }
         }
      }

      return false;
   }

   public String getArticleNumber(Map<String, String> csvConfigurationCandidatesColumns, String brandName, String containerName, String configurationName) {
      if (csvConfigurationCandidatesColumns != null) {
         for (Entry<String, String> entry : csvConfigurationCandidatesColumns.entrySet()) {
            if (this.matches(entry.getKey(), brandName, containerName, configurationName)) {
               return entry.getValue();
            }
         }
      }

      return "";
   }

   public boolean matches(String csvConfigurationCandidateColumns, String brand, String containerName, String name) {
      if (!StringUtils.isAnyBlank(brand, containerName, name) && csvConfigurationCandidateColumns != null && !csvConfigurationCandidateColumns.isEmpty()) {
         try {
            CsvConfigIdentifier identifier = this.parseCsvConfigurationEntry(csvConfigurationCandidateColumns);
            return StringUtils.equalsIgnoreCase(brand, identifier.brandName())
               && StringUtils.equalsIgnoreCase(containerName, identifier.releaseSetName())
               && StringUtils.equalsIgnoreCase(name, identifier.configurationName());
         } catch (ArticleNumberToConfigurationMappingReadException e) {
            LOGGER.error(e.getMessage());
            return false;
         }
      } else {
         return false;
      }
   }
}
