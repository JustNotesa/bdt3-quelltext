package com.bosch.ebike.diagnostic.base.ui.control.labellist;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.container.BdScrollPane;
import de.saxsys.mvvmfx.utils.commands.Action;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.layout.VBox;
import javafx.scene.text.TextFlow;
import org.apache.commons.lang3.StringUtils;

public class BdLabelList extends VBox {
   private static final double SCROLL_PANE_HEIGHT = 110.0;
   private ObservableList<ListItem> itemList = FXCollections.observableArrayList();
   private Action removeAction = this.createRemoveAction();
   private BdText headerTextControl;
   private VBox uiItemsVBox = new VBox();

   public BdLabelList(StringBinding headerText, String... items) {
      this(headerText);
      Arrays.stream(items).forEach(this::addItem);
   }

   public BdLabelList(StringBinding headerTextBinding) {
      this.initUi(headerTextBinding);
      this.setLayout();
      this.registerListChanges();
   }

   public BdLabelList() {
      this(null);
   }

   private void initUi(StringBinding headerTextBinding) {
      this.headerTextControl = new BdText();
      if (Objects.nonNull(headerTextBinding)) {
         this.headerTextControl.textProperty().bind(headerTextBinding);
      }

      this.getChildren().add(new TextFlow(this.headerTextControl));
      BdScrollPane scrollPane = new BdScrollPane(this.uiItemsVBox);
      scrollPane.maxHeightProperty().set(110.0);
      scrollPane.minHeightProperty().set(110.0);
      this.getChildren().add(scrollPane);
   }

   private void setLayout() {
      this.setSpacing(7.0);
   }

   private void registerListChanges() {
      this.itemList.addListener((javafx.collections.ListChangeListener<ListItem>) change -> {
         while (change.next()) {
            change.getAddedSubList().forEach(item -> this.uiItemsVBox.getChildren().add(item));
            change.getRemoved().forEach(item -> this.uiItemsVBox.getChildren().remove(item));
         }
      });
   }

   public void addItem(String item) {
      this.addItem(item, false);
   }

   public void addItem(String item, boolean showWarning) {
      if (StringUtils.isNotBlank(item)) {
         this.itemList.add(new ListItem(item, this.removeAction, showWarning));
      }
   }

   public StringProperty getHeaderTextProperty() {
      return this.headerTextControl.textProperty();
   }

   public ObservableList<ListItem> getItemList() {
      return this.itemList;
   }

   private Action createRemoveAction() {
      return new Action() {
         @Override
         protected void action() {
            BdLabelList.this.removeSelectedItem();
         }
      };
   }

   private void removeSelectedItem() {
      List<ListItem> toBeRemovedItems = this.itemList.stream().filter(ListItem::hasRemoveIconBeenClicked).collect(Collectors.toList());
      this.itemList.removeAll(toBeRemovedItems);
   }
}
