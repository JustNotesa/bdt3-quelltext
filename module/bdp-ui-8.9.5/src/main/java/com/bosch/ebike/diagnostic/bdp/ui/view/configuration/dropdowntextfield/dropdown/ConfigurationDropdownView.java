package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.dropdowntextfield.dropdown;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import java.util.Collection;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import javafx.beans.binding.Bindings;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.ObservableList;
import javafx.collections.ObservableMap;
import javafx.css.PseudoClass;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.text.TextFlow;
import org.jetbrains.annotations.NotNull;

public class ConfigurationDropdownView extends BdView<ConfigurationDropdownViewModel> {
   public static final PseudoClass PSEUDO_FOCUSED = PseudoClass.getPseudoClass("PSEUDO_FOCUSED");
   public static final PseudoClass SEPARATOR_LINE = PseudoClass.getPseudoClass("SEPARATOR_LINE");
   public static final String CONFIGURATION_DROP_DOWN_VIEW = "configurationDropDownView";
   public static final String TOP_MATCHES_HEAD_PANE = "topMatchesHeadPane";
   public static final String TXT_TOP_MATCHES_HEAD = "txtTopMatchesHead";
   public static final String TOP_MATCHES_BODY = "topMatchesBody";
   public static final String LAST_USED_HEAD_PANE = "lastUsedHeadPane";
   public static final String TXT_LAST_USED_HEAD = "txtLastUsedHead";
   public static final String LAST_USED_BODY = "lastUsedBody";
   public static final String DETAILED_SEARCH_ITEM = "detailedSearchItem";
   public static final String TXT_DETAILED_SEARCH = "txtDetailedSearch";
   @FXML
   protected Pane topMatchesHeadPane;
   @FXML
   protected BdText txtTopMatchesHead;
   @FXML
   protected VBox topMatchesBody;
   @FXML
   protected Pane lastUsedHeadPane;
   @FXML
   protected BdText txtLastUsedHead;
   @FXML
   protected VBox lastUsedBody;
   @FXML
   protected Pane detailedSearchItem;
   @FXML
   protected BdText txtDetailedSearch;
   protected final ObjectProperty<Node> focusedNodeProperty = new SimpleObjectProperty<>();

   @Override
   protected void doInitialize() {
      this.topMatchesHeadPane.visibleProperty().bind(this.txtTopMatchesHead.textProperty().isNotEmpty());
      this.topMatchesHeadPane.managedProperty().bind(this.topMatchesHeadPane.visibleProperty());
      this.txtTopMatchesHead.textProperty().bind(this.viewModel.getTopSearchHeaderTextBinding());
      this.viewModel
         .setTopMatchNodeHandler(
            (itemContentMap, substringToBeHighlighted) -> this.updateDropDownItemNodes(
               this.topMatchesBody.getChildren(), "topMatches", itemContentMap, substringToBeHighlighted
            )
         );
      this.lastUsedHeadPane.visibleProperty().bind(Bindings.isNotEmpty(this.lastUsedBody.getChildren()));
      this.lastUsedHeadPane.managedProperty().bind(this.lastUsedHeadPane.visibleProperty());
      this.txtLastUsedHead.textProperty().bind(this.viewModel.getLastUsedHeaderTextBinding());
      this.viewModel
         .setLastUsedNodeHandler(
            (itemContentMap, substringToBeHighlighted) -> this.updateDropDownItemNodes(
               this.lastUsedBody.getChildren(), "lastUsed", itemContentMap, substringToBeHighlighted
            )
         );
      Runnable evaluateSeparator = () -> this.topMatchesHeadPane
         .pseudoClassStateChanged(
            SEPARATOR_LINE, this.topMatchesHeadPane.isVisible() && this.topMatchesBody.getChildren().isEmpty() && this.lastUsedHeadPane.isVisible()
         );
      ListenerHandle.createReadableFor(this.lastUsedHeadPane.visibleProperty(), evaluateSeparator).subscribe();
      ListenerHandle.createReadableFor(this.topMatchesHeadPane.visibleProperty(), evaluateSeparator).subscribe();
      ListenerHandle.<Node>createFor(this.topMatchesBody.getChildren(), change -> evaluateSeparator.run()).subscribe();
      this.txtDetailedSearch.textProperty().bind(this.viewModel.getDetailedSearchTextBinding());
      this.detailedSearchItem.setOnMousePressed(Event::consume);
      this.detailedSearchItem.setOnMouseClicked(event -> {
         this.focusedNodeProperty.set(this.detailedSearchItem);
         Runnable onDetailedSearchSelected = this.viewModel.onDetailedSearchSelectedProperty().get();
         if (onDetailedSearchSelected != null) {
            onDetailedSearchSelected.run();
         }
      });
      ListenerHandle.<Node>createFor(this.focusedNodeProperty, (prevNode, currNode) -> {
         if (prevNode != null) {
            prevNode.pseudoClassStateChanged(PSEUDO_FOCUSED, false);
         }

         if (currNode != null) {
            currNode.pseudoClassStateChanged(PSEUDO_FOCUSED, true);
         }
      }).subscribe();
      this.viewModel.setOnFocusReset(() -> this.focusedNodeProperty.set(null));
   }

   public ConfigurationItem getConfigurationFromNode(Node node) {
      return node != null ? (ConfigurationItem)node.getUserData() : null;
   }

   public TextFlow createTextNodeWithHighlightedSubstring(@NotNull String text, String highlightedSubstring) {
      TextFlow textFlow = new TextFlow();
      BiConsumer<String, Boolean> addTextNode = (textPartx, bold) -> {
         BdText textNode = new BdText(textPartx);
         textFlow.getChildren().add(textNode);
         if (Boolean.TRUE.equals(bold)) {
            textNode.getStyleClass().add("bd-font-weight--bold");
         }
      };
      String[] textParts = highlightedSubstring != null && !highlightedSubstring.isEmpty()
         ? text.split(String.format("((?<=%1$s)|(?=%1$s))", highlightedSubstring))
         : new String[]{text};
      boolean isBold = false;

      for (String textPart : textParts) {
         isBold = textPart.equals(highlightedSubstring);
         addTextNode.accept(textPart, isBold);
      }

      return textFlow;
   }

   protected void updateDropDownItemNodes(
      ObservableList<Node> itemNodes, String idPrefix, ObservableMap<ConfigurationItem, String> itemContentMap, String substringToBeHighlighted
   ) {
      itemNodes.clear();
      itemContentMap.forEach((configuration, itemString) -> {
         TextFlow itemNode = this.createTextNodeWithHighlightedSubstring(itemString, substringToBeHighlighted);
         String configName = configuration.getName();
         itemNode.setId(idPrefix + "_" + configName.replace(" ", "_"));
         itemNode.getStyleClass().addAll("dropDownItem");
         itemNode.setOnMousePressed(Event::consume);
         itemNode.setOnMouseClicked(event -> {
            this.focusedNodeProperty.set(itemNode);
            this.viewModel.selectConfigurationAndNotifyListeners(this.getConfigurationFromNode(itemNode));
         });
         itemNode.setUserData(configuration);
         itemNodes.add(itemNode);
      });
   }

   public boolean onKeyPressed(KeyCode code) {
      switch (code) {
         case DOWN:
            this.focusNext();
            return true;
         case UP:
            this.focusPrevious();
            return true;
         case ENTER:
         case TAB:
            Node focusedNode = this.focusedNodeProperty.get();
            if (focusedNode != null) {
               if (focusedNode == this.detailedSearchItem) {
                  Runnable onDetailedSearchSelected = this.viewModel.onDetailedSearchSelectedProperty().get();
                  if (onDetailedSearchSelected != null) {
                     onDetailedSearchSelected.run();
                  }
               } else {
                  this.viewModel.selectConfigurationAndNotifyListeners(this.getConfigurationFromNode(focusedNode));
               }
            } else {
               List<ConfigurationDropdownViewModel.SearchMatch> perfectMatches = this.viewModel.getPerfectSearchMatches();
               ConfigurationItem perfectMatch = 1 == perfectMatches.size() ? perfectMatches.get(0).getConfiguration() : null;
               this.viewModel.selectConfigurationAndNotifyListeners(perfectMatch);
            }
         default:
            return false;
      }
   }

   protected List<Node> createListWithAllEntries() {
      return Stream.of(this.topMatchesBody.getChildren(), this.lastUsedBody.getChildren(), List.of(this.detailedSearchItem))
         .flatMap(Collection::stream)
         .collect(Collectors.toList());
   }

   protected void focusNext() {
      List<Node> allEntries = this.createListWithAllEntries();
      if (!allEntries.isEmpty()) {
         int nextIdx = 0;
         Node focusedNode = this.focusedNodeProperty.get();
         if (focusedNode != null) {
            int lastIdx = allEntries.size() - 1;
            int currIdx = allEntries.indexOf(focusedNode);
            if (currIdx == lastIdx) {
               this.focusedNodeProperty.set(null);
               return;
            }

            if (currIdx < lastIdx) {
               nextIdx = currIdx + 1;
            }
         }

         this.focusedNodeProperty.set(allEntries.get(nextIdx));
      }
   }

   protected void focusPrevious() {
      List<Node> allEntries = this.createListWithAllEntries();
      if (!allEntries.isEmpty()) {
         int prevIdx = allEntries.size() - 1;
         Node focusedNode = this.focusedNodeProperty.get();
         if (this.focusedNodeProperty.get() != null) {
            int currIdx = allEntries.indexOf(focusedNode);
            if (0 == currIdx) {
               this.focusedNodeProperty.set(null);
               return;
            }

            if (0 < currIdx) {
               prevIdx = currIdx - 1;
            }
         }

         this.focusedNodeProperty.set(allEntries.get(prevIdx));
      }
   }
}
