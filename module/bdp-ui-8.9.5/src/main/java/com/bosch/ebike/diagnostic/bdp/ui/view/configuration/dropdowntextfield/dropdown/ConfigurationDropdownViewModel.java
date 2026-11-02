package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.dropdowntextfield.dropdown;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiThreadDispatcher;
import com.bosch.ebike.diagnostic.bdp.ui.view.settings.productionsettings.ArticleNumberMappingProvider;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Stream;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringExpression;
import javafx.beans.property.ListProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.beans.property.SimpleListProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.ObservableMap;
import javax.inject.Inject;
import org.apache.commons.lang3.StringUtils;

public class ConfigurationDropdownViewModel implements BdViewModel {
   private static final int MAX_TOP_SEARCH_MATCHES = 5;
   private static final int MAX_LAST_USED_CONFIGURATIONS = 3;
   private final Bus bus;
   private final BdPropertiesFactory propertiesFactory;
   private final ArticleNumberMappingProvider articleNumberMappingProvider;
   private final UiThreadDispatcher<List<ConfigurationDropdownViewModel.SearchMatch>> setSearchMatches;
   private ConfigurationDropdownViewTexts translation;
   private StringExpression topSearchHeaderTextBinding;
   private ConfigurationDropdownViewModel.ItemNodeHandler topMatchNodeHandler = null;
   private ConfigurationDropdownViewModel.ItemNodeHandler lastUsedNodeHandler = null;
   private final ListProperty<ConfigurationItem> availableConfigurations = new SimpleListProperty<>();
   private final ObservableList<ConfigurationDropdownViewModel.SearchMatch> searchMatches = FXCollections.observableList(new ArrayList<>());
   private final ObservableMap<ConfigurationItem, String> topSearchMatches = FXCollections.observableMap(new LinkedHashMap<>());
   private final ObservableMap<ConfigurationItem, String> lastUsedConfigurations = FXCollections.observableMap(new LinkedHashMap<>());
   private final ObjectProperty<ConfigurationItem> selectedConfigurationProperty = new SimpleObjectProperty<>();
   private final ObjectProperty<Runnable> onDetailedSearchSelectedProperty = new SimpleObjectProperty<>();
   private final ObjectProperty<Runnable> onFocusResetProperty = new SimpleObjectProperty<>();
   private final StringProperty searchTextProperty = new SimpleStringProperty();

   public StringExpression getTopSearchHeaderTextBinding() {
      return this.topSearchHeaderTextBinding;
   }

   public StringExpression getLastUsedHeaderTextBinding() {
      return this.translation.lastUsedHead();
   }

   public StringExpression getDetailedSearchTextBinding() {
      return this.translation.detailSearch();
   }

   public void setTopMatchNodeHandler(ConfigurationDropdownViewModel.ItemNodeHandler topMatchNodeHandler) {
      this.topMatchNodeHandler = topMatchNodeHandler;
   }

   public void setLastUsedNodeHandler(ConfigurationDropdownViewModel.ItemNodeHandler lastUsedNodeHandler) {
      this.lastUsedNodeHandler = lastUsedNodeHandler;
   }

   public ListProperty<ConfigurationItem> availableConfigurationsProperty() {
      return this.availableConfigurations;
   }

   public ObservableList<ConfigurationDropdownViewModel.SearchMatch> searchMatches() {
      return this.searchMatches;
   }

   public ObservableMap<ConfigurationItem, String> getTopSearchMatches() {
      return this.topSearchMatches;
   }

   public ObservableMap<ConfigurationItem, String> getLastUsedConfigurations() {
      return this.lastUsedConfigurations;
   }

   public ReadOnlyObjectProperty<ConfigurationItem> selectedConfigurationProperty() {
      return this.selectedConfigurationProperty;
   }

   public void selectConfiguration(ConfigurationItem selectedConfiguration) {
      this.selectedConfigurationProperty.set(selectedConfiguration);
   }

   public void selectConfigurationAndNotifyListeners(ConfigurationItem selectedConfiguration) {
      if (Objects.equals(selectedConfiguration, this.selectedConfigurationProperty.get())) {
         this.selectedConfigurationProperty.set(null);
      }

      this.selectedConfigurationProperty.set(selectedConfiguration);
   }

   public ObjectProperty<Runnable> onDetailedSearchSelectedProperty() {
      return this.onDetailedSearchSelectedProperty;
   }

   protected void setOnFocusReset(Runnable viewAction) {
      this.onFocusResetProperty.set(viewAction);
   }

   public void resetFocus() {
      Runnable viewAction = this.onFocusResetProperty.get();
      if (viewAction != null) {
         viewAction.run();
      }
   }

   public StringProperty searchTextProperty() {
      return this.searchTextProperty;
   }

   @Inject
   public ConfigurationDropdownViewModel(
      Bus bus,
      BdPropertiesFactory propertiesFactory,
      ArticleNumberMappingProvider articleNumberMappingProvider,
      UiThreadDispatcher<List<ConfigurationDropdownViewModel.SearchMatch>> setSearchMatches
   ) {
      this.bus = bus;
      this.propertiesFactory = propertiesFactory;
      this.articleNumberMappingProvider = articleNumberMappingProvider;
      this.setSearchMatches = setSearchMatches;
      this.setSearchMatches.setCallback(this.searchMatches::setAll);
   }

   @Override
   public void init() {
      this.translation = this.propertiesFactory.createTextProperties(ConfigurationDropdownViewTexts.class);
      this.initTopSearchHeader();
      this.initManageSearchMatches();
      this.initManageTopSearchMatches();
      this.initManageTopMatchItemNodes();
      this.initLastUsedItemNodes();
      this.initReactionOnSelectedConfigurationChanges();
      this.initReactionOnConfigurationRemoved();
      ListenerHandle.createReadableFor(this.searchTextProperty, this::resetFocus).subscribe();
   }

   private void initReactionOnConfigurationRemoved() {
      ListenerHandle.<ConfigurationItem>createReadableFor(this.availableConfigurations, addedConfiguration -> {}, removedConfiguration -> {
         if (this.selectedConfigurationProperty.get() == removedConfiguration) {
            this.selectedConfigurationProperty.set(null);
         }

         this.lastUsedConfigurations.remove(removedConfiguration);
      }).subscribe();
   }

   private void initReactionOnSelectedConfigurationChanges() {
      ListenerHandle.<ConfigurationItem>createReadableFor(this.selectedConfigurationProperty, selectedConfiguration -> {
         if (selectedConfiguration != null) {
            String lastUsedConfigurationString = this.lastUsedConfigurations.get(selectedConfiguration);
            if (lastUsedConfigurationString != null) {
               this.lastUsedConfigurations.remove(selectedConfiguration);
               this.lastUsedConfigurations.put(selectedConfiguration, lastUsedConfigurationString);
            } else {
               while (3 <= this.lastUsedConfigurations.size()) {
                  ConfigurationItem firstEntry = this.lastUsedConfigurations.keySet().iterator().next();
                  this.lastUsedConfigurations.remove(firstEntry);
               }

               this.lastUsedConfigurations.put(selectedConfiguration, createSearchResultString(selectedConfiguration, null));
            }
         }
      }).subscribe();
   }

   private void initLastUsedItemNodes() {
      Runnable updateLastUsedItemNodes = () -> {
         if (null != this.lastUsedNodeHandler) {
            this.lastUsedNodeHandler.update(this.lastUsedConfigurations, this.searchTextProperty.get());
         }
      };
      ListenerHandle.createReadableFor(this.searchTextProperty, updateLastUsedItemNodes).subscribe();
      ListenerHandle.createReadableFor(this.lastUsedConfigurations, updateLastUsedItemNodes).subscribe();
   }

   private void initManageTopMatchItemNodes() {
      Runnable updateTopMatchItemNodes = () -> {
         if (null != this.topMatchNodeHandler) {
            this.topMatchNodeHandler.update(this.topSearchMatches, this.searchTextProperty.get());
         }
      };
      ListenerHandle.createReadableFor(this.topSearchMatches, updateTopMatchItemNodes).subscribe();
      ListenerHandle.createReadableFor(this.searchTextProperty, updateTopMatchItemNodes).subscribe();
   }

   private void initManageTopSearchMatches() {
      Runnable updateTopSearchMatches = () -> {
         this.topSearchMatches.clear();
         List<ConfigurationDropdownViewModel.SearchMatch> copyOfSearchMatches = List.copyOf(this.searchMatches);
         copyOfSearchMatches.stream().limit(5L).forEach(searchMatch -> this.topSearchMatches.put(searchMatch.getConfiguration(), searchMatch.getItemText()));
      };
      ListenerHandle.<ConfigurationDropdownViewModel.SearchMatch>createFor(this.searchMatches, change -> updateTopSearchMatches.run()).subscribe();
   }

   private void initManageSearchMatches() {
      Runnable updateSearchMatches = () -> {
         List<ConfigurationDropdownViewModel.SearchMatch> sortedMatches = createSortedMatchesList(
            this.availableConfigurations,
            this.articleNumberMappingProvider.getArticleNumberToConfigurationIdMapper(this.bus, this.availableConfigurations),
            this.searchTextProperty.get()
         );
         this.setSearchMatches.callOnThread(sortedMatches);
      };
      ListenerHandle.createReadableFor(this.searchTextProperty, updateSearchMatches).subscribe();
      // availableConfigurations (ListProperty) ist zugleich ObservableValue und ObservableList ->
      // Bytecode nutzt die ObservableValue-Überladung
      ObservableValue<ObservableList<ConfigurationItem>> availableConfigurationsValue = this.availableConfigurations;
      ListenerHandle.createReadableFor(availableConfigurationsValue, updateSearchMatches).subscribe();
   }

   private void initTopSearchHeader() {
      this.topSearchHeaderTextBinding = Bindings.createStringBinding(() -> {
         String searchText = this.searchTextProperty.get();
         if (null != searchText && !searchText.isEmpty()) {
            return this.topSearchMatches.isEmpty() ? this.translation.noMatchesHead().get() : this.translation.topMatchesHead().get();
         } else {
            return null;
         }
      }, this.searchTextProperty, this.topSearchMatches, this.translation.noMatchesHead(), this.translation.topMatchesHead());
   }

   protected List<ConfigurationDropdownViewModel.SearchMatch> getPerfectSearchMatches() {
      if (this.searchTextProperty.get() == null) {
         return List.of();
      }

      String searchText = this.searchTextProperty.get();
      return this.searchMatches
         .stream()
         .filter(searchMatch -> searchText.equals(searchMatch.getArticleNumber()) || searchText.equalsIgnoreCase(searchMatch.getConfiguration().getName()))
         .toList();
   }

   private static String createSearchResultString(ConfigurationItem configuration, String articleNumber) {
      String topMatchString = configuration.getName();
      if (configuration.getBrand() != null) {
         topMatchString = topMatchString + " (" + configuration.getBrand();
         if (configuration.getContainerName() != null) {
            topMatchString = topMatchString + "/" + configuration.getContainerName();
         }

         topMatchString = topMatchString + ")";
      }

      if (articleNumber != null) {
         topMatchString = topMatchString + System.lineSeparator() + "(" + articleNumber + ")";
      }

      return topMatchString;
   }

   public static List<ConfigurationDropdownViewModel.SearchMatch> createSortedMatchesList(
      List<ConfigurationItem> configurations,
      ArticleNumberMappingProvider.ArticleNumberToConfigurationIdMapper articleNumberToConfigurationIdMapper,
      String searchString
   ) {
      if (StringUtils.isBlank(searchString)) {
         return List.of();
      }

      Map<Long, String> configIdsMappedToArticleNumber = articleNumberToConfigurationIdMapper.map(searchString);
      String lowerCaseSearchString = searchString.toLowerCase();
      List<ConfigurationDropdownViewModel.SearchMatch> matchesPriority1 = new ArrayList<>();
      List<ConfigurationDropdownViewModel.SearchMatch> matchesPriority2 = new ArrayList<>();
      List<ConfigurationDropdownViewModel.SearchMatch> matchesPriority3 = new ArrayList<>();

      for (ConfigurationItem configuration : configurations) {
         String configNameLowerCase = configuration.getName().toLowerCase();
         if (configIdsMappedToArticleNumber.containsKey(configuration.getId())) {
            matchesPriority1.add(new ConfigurationDropdownViewModel.SearchMatch(configuration, configIdsMappedToArticleNumber.get(configuration.getId())));
         } else if (configNameLowerCase.startsWith(lowerCaseSearchString)) {
            matchesPriority2.add(new ConfigurationDropdownViewModel.SearchMatch(configuration, null));
         } else if (configNameLowerCase.contains(lowerCaseSearchString)) {
            matchesPriority3.add(new ConfigurationDropdownViewModel.SearchMatch(configuration, null));
         }
      }

      return Stream.of(matchesPriority1.stream().sorted(), matchesPriority2.stream().sorted(), matchesPriority3.stream().sorted())
         .flatMap(s -> s)
         .toList();
   }

   interface ItemNodeHandler {
      void update(ObservableMap<ConfigurationItem, String> configurationItems, String searchText);
   }

   public static class SearchMatch implements Comparable<ConfigurationDropdownViewModel.SearchMatch> {
      private final ConfigurationItem configurationItem;
      private final String articleNumber;
      private final String itemText;

      public SearchMatch(ConfigurationItem configurationItem, String articleNumber) {
         this.configurationItem = configurationItem;
         this.articleNumber = articleNumber;
         this.itemText = ConfigurationDropdownViewModel.createSearchResultString(configurationItem, articleNumber);
      }

      public ConfigurationItem getConfiguration() {
         return this.configurationItem;
      }

      public String getArticleNumber() {
         return this.articleNumber;
      }

      public String getItemText() {
         return this.itemText;
      }

      public int compareTo(ConfigurationDropdownViewModel.SearchMatch other) {
         return this.itemText.compareTo(other.itemText);
      }
   }
}
