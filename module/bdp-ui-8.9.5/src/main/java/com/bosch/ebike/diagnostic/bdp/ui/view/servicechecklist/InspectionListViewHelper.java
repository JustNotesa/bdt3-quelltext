package com.bosch.ebike.diagnostic.bdp.ui.view.servicechecklist;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonBase.ButtonType;
import com.bosch.ebike.diagnostic.base.ui.control.checkbox.BdCheckbox;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.base.ui.control.radiobutton.BdRadioButton;
import com.bosch.ebike.diagnostic.base.ui.control.textarea.BdTextArea;
import com.bosch.ebike.diagnostic.data.serviceinspection.ServiceAction;
import com.bosch.ebike.diagnostic.data.serviceinspection.ServiceActionResult;
import java.util.ArrayList;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableStringValue;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import org.jetbrains.annotations.NotNull;

class InspectionListViewHelper {
   private static final Insets NOTE_PADDING = new Insets(50.0, 0.0, 0.0, 0.0);
   static final String CELL_STYLE_BOLD_UNDERLINE = "cellBoldUnderline";
   static final String CELL_STYLE_UNDERLINE = "cellUnderline";
   static final String CELL_STYLE_BOLD_TOPLINE = "cellBoldTopline";
   static final String CELL_STYLE_TOPLINE = "cellTopline";
   static final String CELL_STYLE_EXPAND_BUTTON = "expandBtnCell";
   static final String CELL_STYLE_CATEGORY_TEXT = "categoryTxtCell";
   static final String CELL_STYLE_CATEGORY_IMAGE = "categoryImgCell";
   static final String CELL_STYLE_DESCRIPTION_TEXT = "descriptionTxtCell";
   static final String CELL_STYLE_CATEGORY_COMPLETE = "categoryCompleteCell";
   static final String CELL_STYLE_CHECK_ICONS = "checksIconsCell";
   static final String CELL_STYLE_CHECKS = "checksCell";
   static final int COLUMN_EXPAND = 0;
   static final int COLUMN_CATEGORY = 1;
   static final int COLUMN_CHECK_DESCRIPTION = 2;
   static final int COLUMN_CHECK_COMPLETE = 3;
   static final int COLUMN_CHECKS = 4;

   private InspectionListViewHelper() {
   }

   @NotNull
   static BdTextArea createNoteField(String id, ReadOnlyBooleanProperty readOnly, StringBinding labelText) {
      BdTextArea note = new BdTextArea();
      note.setId(id);
      note.paddingProperty().set(NOTE_PADDING);
      note.setMaxAllowedCharacters(500);
      note.disableProperty().bind(readOnly);
      note.labelTextProperty().bind(labelText);
      note.setMinHeight(Double.NEGATIVE_INFINITY);
      note.setMaxHeight(Double.NEGATIVE_INFINITY);
      note.setPrefHeight(245.0);
      return note;
   }

   @NotNull
   static BdRadioButton createServiceRadioButton(ServiceAction serviceAction, String idPrefix, ToggleGroup toggleGroup, ReadOnlyBooleanProperty disabled) {
      BdRadioButton rbtnService = new BdRadioButton();
      rbtnService.setId(idPrefix + serviceAction.name());
      rbtnService.setToggleGroup(toggleGroup);
      rbtnService.disableProperty().bind(disabled);
      return rbtnService;
   }

   @NotNull
   static BdCheckbox createServiceCheckBox(ServiceAction serviceAction, String idPrefix, InspectionAction inspectionAction) {
      BdCheckbox chbRepaired = new BdCheckbox();
      chbRepaired.setId(idPrefix + serviceAction.name());
      chbRepaired.selectedProperty().setValue(inspectionAction.getResult() != null && inspectionAction.getResult() == ServiceActionResult.CHECKED_AND_REPAIRED);
      return chbRepaired;
   }

   static BdButton createExpandButton(InspectionCategoryModel inspectionCategory, GridPane expandedContent, SimpleBooleanProperty expanded) {
      BdButton btnExpand = new BdButton();
      btnExpand.setId("btnExpand" + inspectionCategory.name());
      btnExpand.setType(ButtonType.TERTIARY);
      if (inspectionCategory.isCollapsible()) {
         expandedContent.visibleProperty().bind(expanded);
         expandedContent.managedProperty().bind(expanded);
         ChangeListener<Boolean> changeListener = (observable, oldValue, newValue) -> btnExpand.setIcon(
            Boolean.TRUE.equals(newValue) ? BdIcon.DOWN : BdIcon.FORWARD_RIGHT
         );
         changeListener.changed(expanded, expanded.getValue(), expanded.getValue());
         expanded.addListener(changeListener);
         btnExpand.setOnAction(event -> expanded.set(!expanded.get()));
      }

      return btnExpand;
   }

   private static HBox createCell(String id, String styleClass) {
      HBox hBox = new HBox();
      hBox.setId(id);
      hBox.setAlignment(Pos.CENTER_LEFT);
      hBox.getStyleClass().add(styleClass);
      return hBox;
   }

   static ArrayList<HBox> createCategoryRow(GridPane gridPane, int rowIndex, String cellStyleClass) {
      ArrayList<HBox> list = new ArrayList<>();
      HBox hBoxOne = createCell(gridPane.getId() + "-0x" + rowIndex, cellStyleClass);
      list.add(hBoxOne);
      HBox hBoxTwo = createCell(gridPane.getId() + "-1x" + rowIndex, cellStyleClass);
      list.add(hBoxTwo);
      HBox hBoxThree = createCell(gridPane.getId() + "-2x" + rowIndex, cellStyleClass);
      list.add(hBoxThree);
      HBox hBoxComplete = createCell(gridPane.getId() + "-3x" + rowIndex, cellStyleClass);
      list.add(hBoxComplete);
      HBox hBoxFour = createCell(gridPane.getId() + "-4x" + rowIndex, cellStyleClass);
      list.add(hBoxFour);
      gridPane.add(hBoxOne, 0, rowIndex);
      gridPane.add(hBoxTwo, 1, rowIndex);
      gridPane.add(hBoxThree, 2, rowIndex);
      gridPane.add(hBoxComplete, 3, rowIndex);
      gridPane.add(hBoxFour, 4, rowIndex);
      return list;
   }

   static ArrayList<HBox> createActionRow(GridPane gridPane, int rowIndex, int rowSpan, String cellStyleClass) {
      ArrayList<HBox> list = new ArrayList<>();
      if (rowIndex == 0) {
         HBox hBoxOne = createCell(gridPane.getId() + "-0x" + rowIndex, cellStyleClass);
         hBoxOne.setAlignment(Pos.TOP_CENTER);
         list.add(hBoxOne);
         gridPane.add(hBoxOne, 0, rowIndex, 2, rowSpan);
      }

      HBox hBoxThree = createCell(gridPane.getId() + "-2x" + rowIndex, cellStyleClass);
      list.add(hBoxThree);
      HBox hBoxComplete = createCell(gridPane.getId() + "-3x" + rowIndex, cellStyleClass);
      list.add(hBoxComplete);
      HBox hBoxFour = createCell(gridPane.getId() + "-4x" + rowIndex, cellStyleClass);
      list.add(hBoxFour);
      gridPane.add(hBoxThree, 2, rowIndex);
      gridPane.add(hBoxComplete, 3, rowIndex);
      gridPane.add(hBoxFour, 4, rowIndex);
      return list;
   }

   static BdIconView createBdIcon(String id, BdIcon icon) {
      BdIconView icoBdIconView = new BdIconView(icon, "bd-fill--black", "bd-font-size--24");
      icoBdIconView.setPadding(new Insets(12.0, 0.0, 12.0, 0.0));
      icoBdIconView.setId(id);
      return icoBdIconView;
   }

   static BdLabel createBdLabel(String id, ObservableStringValue text) {
      BdLabel txtBdLabel = new BdLabel();
      txtBdLabel.setPadding(new Insets(12.0, 0.0, 12.0, 0.0));
      txtBdLabel.textProperty().bind(text);
      txtBdLabel.setId(id);
      return txtBdLabel;
   }

   static GridPane createGridPane(String id) {
      GridPane gridPane = new GridPane();
      gridPane.setId(id);
      ColumnConstraints columnExpand = new ColumnConstraints();
      columnExpand.setHgrow(Priority.NEVER);
      columnExpand.setHalignment(HPos.CENTER);
      columnExpand.setMaxWidth(50.0);
      columnExpand.setMinWidth(50.0);
      columnExpand.setPrefWidth(50.0);
      gridPane.getColumnConstraints().add(0, columnExpand);
      ColumnConstraints columnCategory = new ColumnConstraints();
      columnCategory.setHgrow(Priority.NEVER);
      columnCategory.setHalignment(HPos.LEFT);
      columnCategory.setMaxWidth(150.0);
      columnCategory.setMinWidth(150.0);
      columnCategory.setPrefWidth(150.0);
      gridPane.getColumnConstraints().add(1, columnCategory);
      ColumnConstraints columnService = new ColumnConstraints();
      columnService.setHgrow(Priority.ALWAYS);
      columnService.setHalignment(HPos.LEFT);
      gridPane.getColumnConstraints().add(2, columnService);
      ColumnConstraints columnChecks = new ColumnConstraints();
      columnChecks.setHgrow(Priority.NEVER);
      columnChecks.setHalignment(HPos.LEFT);
      gridPane.getColumnConstraints().add(3, columnChecks);
      return gridPane;
   }
}
