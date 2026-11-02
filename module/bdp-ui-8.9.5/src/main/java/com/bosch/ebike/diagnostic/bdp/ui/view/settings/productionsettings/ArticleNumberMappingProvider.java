package com.bosch.ebike.diagnostic.bdp.ui.view.settings.productionsettings;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Methods.GetWithCustomQueryNoChecksum;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ItemNumber;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.dropdowntextfield.dropdown.ConfigurationItem;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.common.settings.data.ConfigureSource;
import com.google.inject.Inject;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import jakarta.persistence.criteria.SetJoin;
import jakarta.persistence.metamodel.EntityType;
import jakarta.persistence.metamodel.SetAttribute;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ArticleNumberMappingProvider {
   @Inject
   protected Settings settings;
   @Inject
   private ProductionArticleNumberToConfigurationMapping productionArticleNumberToConfigurationMapping;
   private final ProductionArticleNumberToConfigurationColumnInterpreter productionArticleNumberToConfigurationColumnInterpreter = new ProductionArticleNumberToConfigurationColumnInterpreter();
   private static final Logger LOGGER = LoggerFactory.getLogger(ArticleNumberMappingProvider.class);

   public ArticleNumberMappingProvider.ArticleNumberToConfigurationIdMapper getArticleNumberToConfigurationIdMapper(
      Bus bus, List<ConfigurationItem> availableConfigurations
   ) {
      if (this.settings != null && this.settings.get(Setting.ExpandConfigurationSearchByArticleNumber)) {
         ConfigureSource articleNumberSource = this.settings.get(Setting.ConfigureSource);
         if (ConfigureSource.DATABASE == articleNumberSource) {
            return searchString -> this.getConfigIdsByArticleNumberFromDatabase(bus, searchString)
               .entrySet()
               .stream()
               .collect(Collectors.toMap(Entry::getKey, e -> String.join(", ", e.getValue())));
         } else {
            return ConfigureSource.CSV == articleNumberSource
               ? searchString -> this.getConfigIdsByArticleNumberFromCSV(
                  this.productionArticleNumberToConfigurationMapping,
                  this.productionArticleNumberToConfigurationColumnInterpreter,
                  availableConfigurations,
                  searchString
               )
               : articleNumber -> Map.of();
         }
      } else {
         return articleNumber -> Map.of();
      }
   }

   public Map<Long, String> getConfigIdsByArticleNumberFromCSV(
      ProductionArticleNumberToConfigurationMapping csvData,
      ProductionArticleNumberToConfigurationColumnInterpreter csvInterpreter,
      List<ConfigurationItem> configurations,
      String searchString
   ) {
      Map<String, String> csvColumnsWithArticleNumberMatch = csvData.getAllColumnsStartingWithArticleNumber(
         searchString, ProductionArticleNumberToConfigurationMapping.QueryKey.CONFIGURATION
      );
      return configurations.stream()
         .filter(
            configurationItem -> csvInterpreter.findAnyMatch(
               csvColumnsWithArticleNumberMatch, configurationItem.getBrand(), configurationItem.getContainerName(), configurationItem.getName()
            )
         )
         .collect(
            Collectors.toMap(
               ConfigurationItem::getId,
               configurationItem -> csvInterpreter.getArticleNumber(
                  csvColumnsWithArticleNumberMatch, configurationItem.getBrand(), configurationItem.getContainerName(), configurationItem.getName()
               )
            )
         );
   }

   public Either<ErrorResult, List<ItemNumber>> getMatchingArticleNumbersFromDatabase(Bus bus, String searchString) {
      return bus.rpcSync(
         new GetWithCustomQueryNoChecksum<>(ItemNumber.class),
         (criteriaBuilder, q, em) -> {
            Root<ConfigurationData> configurationDataRoot = q.from(ConfigurationData.class);
            EntityType<ConfigurationData> configurationDataEntityType = em.getMetamodel().entity(ConfigurationData.class);
            EntityType<ItemNumber> itemNumberEntityType = em.getMetamodel().entity(ItemNumber.class);
            SetAttribute<? super ConfigurationData, ItemNumber> itemNumbers = configurationDataEntityType.getSet(
               ConfigurationData._itemNumbers.getName(), ItemNumber.class
            );
            SetJoin<ConfigurationData, ItemNumber> join = configurationDataRoot.join(itemNumbers, JoinType.INNER);
            Predicate itemNumberLike = criteriaBuilder.like(join.get(ItemNumber._value.getName()), searchString + "%");
            return q.multiselect(
                  join.get(itemNumberEntityType.getSingularAttribute(ItemNumber._parentId.getName(), Long.class)),
                  join.get(itemNumberEntityType.getSingularAttribute(ItemNumber._value.getName(), String.class))
               )
               .where(itemNumberLike);
         }
      );
   }

   public Map<Long, List<String>> getConfigIdsByArticleNumberFromDatabase(Bus bus, String searchString) {
      Either<ErrorResult, List<ItemNumber>> queryResult = this.getMatchingArticleNumbersFromDatabase(bus, searchString);
      return queryResult.<Map<Long, List<String>>>mapRight(setOfItemNumbers -> {
         Map<Long, List<String>> resMap = new HashMap<>();

         for (ItemNumber itemNumber : setOfItemNumbers) {
            Long configId = itemNumber.getParentId();
            if (resMap.containsKey(configId)) {
               List<String> itemNumbersList = resMap.get(configId);
               itemNumbersList.add(itemNumber.getValue());
               resMap.put(configId, itemNumbersList);
            } else {
               ArrayList<String> itemNumbersList = new ArrayList<>();
               itemNumbersList.add(itemNumber.getValue());
               resMap.put(configId, itemNumbersList);
            }
         }

         return resMap;
      }).observeLeft(EitherUtils.log(LOGGER)).orElse(Map.of());
   }

   public interface ArticleNumberToConfigurationIdMapper {
      Map<Long, String> map(String articleNumber);
   }
}
