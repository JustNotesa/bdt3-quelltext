package com.bosch.ebike.diagnostic.base.ui.control.list;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.base.ui.listener.UpdateStyleClassChangeListener;
import java.util.Arrays;
import java.util.List;
import javafx.beans.property.ObjectProperty;
import javafx.collections.ObservableList;
import javafx.css.PseudoClass;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.text.TextAlignment;

public class BdList extends ListView<String> {
   private static final String CLASS_NAME = "bd-list";
   private static final String CLASS_NAME_PREFIX = "bd-list--";
   private static final String CLASS_TEXT_FILL_BLACK = "bd-fill--black";
   private static final String CLASS_TEXT_FILL_GREY = "bd-fill--inactive";
   private static final String CLASS_FONT_WEIGHT_LIGHT = "bd-font-weight--light";
   private static final int SPACING = 14;
   private static final int SPACING_CHECKLIST_BIG = 18;
   private static final PseudoClass PSEUDO_CLASS_BIG = PseudoClass.getPseudoClass("big");
   private BdListProperty listProperty;

   public BdListProperty listProperty() {
      return this.listProperty;
   }

   public BdList() {
      this.initialize();
   }

   private void initialize() {
      this.initBindings();
      this.setBaseStyleClass();
      this.initList();
      this.addCellFactory();
   }

   private void initBindings() {
      this.listProperty = new BdListProperty();
      this.visibleProperty().bindBidirectional(this.listProperty.visibleProperty());
      this.managedProperty().bindBidirectional(this.listProperty.managedProperty());
      this.disableProperty().bindBidirectional(this.listProperty.disableProperty());
      this.itemsProperty().bind(this.listProperty.itemsProperty());
   }

   private void initList() {
      this.listProperty.typeProperty().addListener(UpdateStyleClassChangeListener.enumStyleClassChangeListener(this.getStyleClass(), "bd-list--"));
      this.listProperty.typeProperty().addListener((observable, oldValue, newValue) -> this.refresh());
      this.textSizeProperty().addListener((observable, oldValue, newValue) -> {
         if (newValue != null) {
            this.pseudoClassStateChanged(PSEUDO_CLASS_BIG, newValue.equals(BdList.Size.BIG));
         }
      });
   }

   private void addCellFactory() {
      this.setCellFactory(
         param -> new ListCell<String>() {
            public void updateItem(String name, boolean empty) {
               super.updateItem(name, empty);
               GridPane imageTextBox = new GridPane();
               imageTextBox.setMaxSize(-1.0, -1.0);
               if (!empty) {
                  BdLabel text = new BdLabel(name);
                  text.setId("txtName_" + this.getIndex());
                  text.getStyleClass().addAll("bd-font-weight--light", "bd-fill--black");
                  GridPane.setConstraints(text, 1, 0);
                  switch ((BdList.Type)BdList.this.typeProperty().get()) {
                     case CHECK:
                        BdIconView iconView = new BdIconView(BdIcon.CHECKMARK);
                        iconView.getStyleClass().addAll("bd-font-weight--light", "bd-fill--black");
                        iconView.setId("imgCheck_" + this.getIndex());
                        GridPane.setConstraints(iconView, 0, 0);
                        GridPane.setMargin(iconView, new Insets(0.0, BdList.this.textSizeProperty().get().equals(BdList.Size.BIG) ? 18 : 14, 0.0, 0.0));
                        imageTextBox.getChildren().addAll(iconView, text);
                        break;
                     case SORTED: {
                        int marginLeft = this.getIndex() + 1 < 10 ? -4 : 0;
                        BdText numberText = BdList.this.createText(
                           String.valueOf(this.getIndex()),
                           Arrays.asList("bd-font-weight--bold", "bd-fill--black"),
                           TextAlignment.LEFT,
                           new Insets(0.0, 14.0, 0.0, marginLeft),
                           String.valueOf(this.getIndex())
                        );
                        ColumnConstraints column1 = new ColumnConstraints(30.0);
                        column1.setHalignment(HPos.RIGHT);
                        imageTextBox.getColumnConstraints().addAll(column1);
                        imageTextBox.getChildren().addAll(numberText, text);
                        break;
                     }
                     case UNSORTED: {
                        BdText numberText = BdList.this.createText(
                           "\u25fe",
                           Arrays.asList("bd-font-weight--light", "bd-fill--black"),
                           TextAlignment.RIGHT,
                           new Insets(0.0, 14.0, 0.0, 0.0),
                           String.valueOf(this.getIndex())
                        );
                        imageTextBox.getChildren().addAll(numberText, text);
                        break;
                     }
                     case UNSORTED_GREY: {
                        BdText numberText = BdList.this.createText(
                           "\u25fe",
                           Arrays.asList("bd-font-weight--light", "bd-fill--inactive"),
                           TextAlignment.RIGHT,
                           new Insets(0.0, 14.0, 0.0, 0.0),
                           String.valueOf(this.getIndex())
                        );
                        text.getStyleClass().remove("bd-fill--black");
                        text.getStyleClass().add("bd-fill--inactive");
                        imageTextBox.getChildren().addAll(numberText, text);
                        break;
                     }
                     default:
                        BdText bdText = new BdText();
                        bdText.setId("BdText_" + this.getIndex());
                        imageTextBox.getChildren().addAll(bdText, text);
                  }
               }

               this.setGraphic(imageTextBox);
            }
         }
      );
   }

   private BdText createText(String text, List<String> styleClasses, TextAlignment alignment, Insets insets, String id) {
      BdText numberText = new BdText(text);
      numberText.setId("BdText_" + id);
      numberText.setTextAlignment(alignment);
      numberText.getStyleClass().addAll(styleClasses);
      GridPane.setConstraints(numberText, 0, 0);
      GridPane.setMargin(numberText, insets);
      return numberText;
   }

   public BdList.Type getType() {
      return this.listProperty.typeProperty().get();
   }

   public final ObjectProperty<BdList.Type> typeProperty() {
      return this.listProperty.typeProperty();
   }

   public final void setType(BdList.Type type) {
      this.typeProperty().set(type);
   }

   public BdList.Size getTextSize() {
      return this.listProperty.textSizeProperty().get();
   }

   public final ObjectProperty<BdList.Size> textSizeProperty() {
      return this.listProperty.textSizeProperty();
   }

   public final void setTextSize(BdList.Size size) {
      this.textSizeProperty().set(size);
   }

   public ObservableList<String> getListItems() {
      return this.getItems();
   }

   private void setBaseStyleClass() {
      this.getStyleClass().addAll("bd-list");
   }

   public enum Size {
      COMMON,
      BIG;
   }

   public enum Type {
      SORTED,
      UNSORTED,
      CHECK,
      UNSORTED_GREY;
   }
}
