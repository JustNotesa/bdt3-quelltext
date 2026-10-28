package com.bosch.ebike.diagnostic.bdp.ui.view.servicechecklist;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.checkbox.BdCheckbox;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.base.ui.control.radiobutton.BdRadioButton;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.InspectionViewTexts;
import com.bosch.ebike.diagnostic.data.serviceinspection.ServiceAction;
import com.bosch.ebike.diagnostic.data.serviceinspection.ServiceActionResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Optional;
import java.util.Map.Entry;
import java.util.concurrent.atomic.AtomicInteger;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.value.ChangeListener;
import javafx.scene.control.ToggleGroup;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;

public class InspectionListCategoryView {
   public static final String TXT_TITLE_CATEGORY = "txtTitleCategory";
   public static final String TXT_TITLE_CHECK = "txtTitleCheck";
   public static final String ICO_TITLE_CHECK_DONE = "icoTitleCheckDone";
   public static final String ICO_TITLE_NOT_CHECKED = "icoTitleNotChecked";
   public static final String ICO_TITLE_REPAIRED = "icoTitleRepaired";
   public static final String RBTN_TITLE_OK = "rbtnTitleOk";
   public static final String RBTN_OK = "rbtnOk";
   public static final String RBTN_TITLE_NOK = "rbtnTitleNok";
   public static final String RBTN_NOK = "rbtnNok";
   public static final String CHB_TITLE_REPAIRED = "chbTitleRepaired";
   public static final String CHB_REPAIRED = "chbRepaired";
   public static final String TXT_CATEGORY = "txtCategory";
   public static final String ICO_CHECKMARK = "icoCheckmark";
   public static final String IMG_CATEGORY = "imgCategory";
   public static final String TXT_COMPLETE = "txtComplete";
   public static final String TXT_ACTION = "txtAction";
   public static final String PAN_EXPAND = "panExpand";
   public static final String PAN_CONTENT = "panContent";
   private final InspectionViewTexts textProperties;
   private final GridPane panTitle;
   private final GridPane panDetail;
   private final InspectionCategoryModel inspectionCategory;
   private final Map<ServiceAction, InspectionAction> serviceActionServiceEnumMap;
   private final ArrayList<ChangeListener<Boolean>> changeListenersForReadOnlyMode;
   private ArrayList<HBox> titleRow;
   private final SimpleBooleanProperty expanded;
   private final SimpleBooleanProperty allServiceActionsFilled;
   private final SimpleBooleanProperty atLeastOneServiceActionNok;
   private final SimpleBooleanProperty allNokServiceActionsAreRepaired;
   private final BooleanBinding titleOkBinding;
   private final BooleanBinding titleNokBinding;
   private final BooleanBinding titleRepairedBinding;
   private final ReadOnlyBooleanProperty readOnlyMode;
   private final BooleanBinding invertedReadOnlyMode;

   InspectionListCategoryView(
      ReadOnlyBooleanProperty readOnlyMode,
      InspectionCategoryModel inspectionCategory,
      Map<ServiceAction, InspectionAction> serviceActionServiceEnumMap,
      BdPropertiesFactory propertiesFactory
   ) {
      this.readOnlyMode = readOnlyMode;
      this.inspectionCategory = inspectionCategory;
      this.serviceActionServiceEnumMap = serviceActionServiceEnumMap;
      this.textProperties = propertiesFactory.createTextProperties(InspectionViewTexts.class);
      this.changeListenersForReadOnlyMode = new ArrayList<>();
      this.expanded = new SimpleBooleanProperty(false);
      this.allServiceActionsFilled = new SimpleBooleanProperty(false);
      this.atLeastOneServiceActionNok = new SimpleBooleanProperty(false);
      this.allNokServiceActionsAreRepaired = new SimpleBooleanProperty(false);
      this.invertedReadOnlyMode = readOnlyMode.not();
      this.titleOkBinding = this.allServiceActionsFilled.and(this.atLeastOneServiceActionNok.not().and(this.allNokServiceActionsAreRepaired.not()));
      this.titleNokBinding = this.allServiceActionsFilled.and(this.atLeastOneServiceActionNok);
      this.titleRepairedBinding = this.allServiceActionsFilled.and(this.allNokServiceActionsAreRepaired);
      this.panTitle = InspectionListViewHelper.createGridPane("panExpand" + inspectionCategory.name());
      this.panDetail = InspectionListViewHelper.createGridPane("panContent" + inspectionCategory.name());
      this.createTitle();
      this.createDetail();
      this.updateCategoryCompletion();
   }

   GridPane getPanTitle() {
      return this.panTitle;
   }

   GridPane getPanDetail() {
      return this.panDetail;
   }

   void setExpand(boolean expand) {
      this.expanded.set(expand);
   }

   ReadOnlyBooleanProperty allServiceActionsFilledProperty() {
      return this.allServiceActionsFilled;
   }

   void cleanUpForDelete() {
      this.changeListenersForReadOnlyMode.forEach(this.readOnlyMode::removeListener);
   }

   private void createTitle() {
      this.titleRow = InspectionListViewHelper.createCategoryRow(
         this.panTitle, 0, this.inspectionCategory.isCollapsible() ? "cellUnderline" : "cellBoldTopline"
      );
      this.addCategoryText(this.titleRow.get(1));
      if (this.inspectionCategory.isCollapsible()) {
         this.fillTitleCollapsible();
      } else {
         this.fillTitleAlwaysExpanded();
      }
   }

   private void fillTitleCollapsible() {
      this.addExpandBtn(this.titleRow.get(0));
      this.addCategoryComplete(this.titleRow.get(3));
      this.addCategoryChecks(this.titleRow.get(4));
   }

   private void fillTitleAlwaysExpanded() {
      Entry<ServiceAction, InspectionAction> firstEntry = this.serviceActionServiceEnumMap.entrySet().iterator().next();
      this.addActionDescription(this.titleRow.get(2), firstEntry.getKey(), firstEntry.getValue());
      this.addRadioBtnAndCheckBoxes(this.titleRow.get(4), firstEntry.getKey(), firstEntry.getValue());
   }

   private void createDetail() {
      AtomicInteger row = new AtomicInteger(0);
      Iterator<Entry<ServiceAction, InspectionAction>> iterator = this.serviceActionServiceEnumMap.entrySet().iterator();
      if (!this.inspectionCategory.isCollapsible()) {
         iterator.next();
      }

      int numberOfRows = this.inspectionCategory.isCollapsible() ? this.serviceActionServiceEnumMap.size() : this.serviceActionServiceEnumMap.size() - 1;
      iterator.forEachRemaining(
         serviceActionInspectionActionEntry -> {
            ServiceAction serviceAction = serviceActionInspectionActionEntry.getKey();
            InspectionAction inspectionAction = serviceActionInspectionActionEntry.getValue();
            int indexOffset = 1;
            if (row.get() > 0) {
               indexOffset = 2;
            }

            ArrayList<HBox> actionRow = InspectionListViewHelper.createActionRow(
               this.panDetail, row.get(), numberOfRows, this.inspectionCategory.isCollapsible() ? "cellUnderline" : "cellTopline"
            );
            if (row.get() == 0 && !this.inspectionCategory.isCollapsible()) {
               actionRow.get(0).getStyleClass().remove("cellTopline");
            }

            if (row.get() == 0 && this.inspectionCategory.getDisplayImage().isPresent()) {
               this.addCategoryImage(actionRow.get(0));
            }

            this.addActionDescription(actionRow.get(2 - indexOffset), serviceAction, inspectionAction);
            this.addRadioBtnAndCheckBoxes(actionRow.get(4 - indexOffset), serviceAction, inspectionAction);
            row.addAndGet(1);
         }
      );
   }

   private void addCategoryText(HBox hBox) {
      BdLabel txtCategory = InspectionListViewHelper.createBdLabel("txtCategory" + this.inspectionCategory.name(), this.inspectionCategory.getDisplayText());
      txtCategory.setMinWidth(Double.NEGATIVE_INFINITY);
      hBox.getChildren().add(txtCategory);
      hBox.getStyleClass().add("categoryTxtCell");
   }

   private void addCategoryComplete(HBox hBox) {
      BdIconView icoCheck = InspectionListViewHelper.createBdIcon("icoCheckmark" + this.inspectionCategory.name(), BdIcon.CHECKMARK);
      icoCheck.visibleProperty().bind(this.invertedReadOnlyMode.and(this.allServiceActionsFilledProperty()));
      icoCheck.getStyleClass().add("bd-fill--ok");
      BdLabel txtComplete = InspectionListViewHelper.createBdLabel("txtComplete" + this.inspectionCategory.name(), this.textProperties.complete());
      txtComplete.visibleProperty().bind(this.invertedReadOnlyMode.and(this.allServiceActionsFilledProperty()));
      txtComplete.getStyleClass().add("bd-fill--ok");
      hBox.getChildren().addAll(icoCheck, txtComplete);
      hBox.getStyleClass().add("categoryCompleteCell");
   }

   private void addCategoryChecks(HBox hBox) {
      BdRadioButton rbtnTitleOk = new BdRadioButton();
      rbtnTitleOk.setId("rbtnTitleOk" + this.inspectionCategory.name());
      rbtnTitleOk.setDisable(true);
      rbtnTitleOk.visibleProperty().bind(this.titleOkBinding);
      rbtnTitleOk.selectedProperty().bind(this.titleOkBinding);
      BdRadioButton rbtnTitleNok = new BdRadioButton();
      rbtnTitleNok.setId("rbtnTitleNok" + this.inspectionCategory.name());
      rbtnTitleNok.setDisable(true);
      rbtnTitleNok.visibleProperty().bind(this.titleNokBinding);
      rbtnTitleNok.selectedProperty().bind(this.titleNokBinding);
      BdCheckbox chbTitleRepaired = new BdCheckbox();
      chbTitleRepaired.setId("chbTitleRepaired" + this.inspectionCategory.name());
      chbTitleRepaired.setDisable(true);
      chbTitleRepaired.visibleProperty().bind(this.titleRepairedBinding);
      chbTitleRepaired.selectedProperty().bind(this.titleRepairedBinding);
      hBox.getChildren().addAll(rbtnTitleOk, rbtnTitleNok, chbTitleRepaired);
      hBox.getStyleClass().add("checksCell");
   }

   private void addExpandBtn(HBox hBox) {
      BdButton btnExpand = InspectionListViewHelper.createExpandButton(this.inspectionCategory, this.panDetail, this.expanded);
      btnExpand.visibleProperty().bind(this.invertedReadOnlyMode);
      hBox.getChildren().add(btnExpand);
      hBox.getStyleClass().add("expandBtnCell");
   }

   private void addCategoryImage(HBox hBox) {
      Optional<Image> displayImage = this.inspectionCategory.getDisplayImage();
      if (displayImage.isPresent()) {
         ImageView imgCategory = new ImageView(displayImage.get());
         imgCategory.setId("imgCategory" + this.inspectionCategory.name());
         hBox.getChildren().add(new StackPane(imgCategory));
         hBox.getStyleClass().add("categoryImgCell");
      }
   }

   private void addActionDescription(HBox hBox, ServiceAction serviceAction, InspectionAction inspectionService) {
      BdLabel txtAction = InspectionListViewHelper.createBdLabel("txtAction" + serviceAction.name(), inspectionService.getDisplayTextBinding());
      hBox.getChildren().add(txtAction);
      hBox.getStyleClass().add("descriptionTxtCell");
   }

   private void addRadioBtnAndCheckBoxes(HBox hBox, ServiceAction serviceAction, InspectionAction inspectionAction) {
      ToggleGroup toggleGroup = new ToggleGroup();
      BdRadioButton rbtnOk = InspectionListViewHelper.createServiceRadioButton(serviceAction, "rbtnOk", toggleGroup, this.readOnlyMode);
      BdRadioButton rbtnNok = InspectionListViewHelper.createServiceRadioButton(serviceAction, "rbtnNok", toggleGroup, this.readOnlyMode);
      BdCheckbox chbRepaired = InspectionListViewHelper.createServiceCheckBox(serviceAction, "chbRepaired", inspectionAction);
      rbtnOk.setSelected(inspectionAction.getResult() != null && inspectionAction.getResult() == ServiceActionResult.CHECKED_AND_OK);
      rbtnOk.setOnAction(event -> this.updateResult(inspectionAction, rbtnOk, rbtnNok, chbRepaired));
      rbtnNok.setSelected(
         inspectionAction.getResult() != null
            && (
               inspectionAction.getResult() == ServiceActionResult.CHECKED_AND_NOT_OK
                  || inspectionAction.getResult() == ServiceActionResult.CHECKED_AND_REPAIRED
            )
      );
      rbtnNok.setOnAction(event -> this.updateResult(inspectionAction, rbtnOk, rbtnNok, chbRepaired));
      chbRepaired.selectedProperty().addListener((observable, oldValue, newValue) -> this.updateResult(inspectionAction, rbtnOk, rbtnNok, chbRepaired));
      ChangeListener<Boolean> changeListener = (observable, oldValue, newValue) -> this.updateDisabledStateCheckBoxService(rbtnNok, chbRepaired);
      this.readOnlyMode.addListener(changeListener);
      this.changeListenersForReadOnlyMode.add(changeListener);
      changeListener.changed(this.readOnlyMode, !this.readOnlyMode.getValue(), this.readOnlyMode.getValue());
      hBox.getChildren().addAll(rbtnOk, rbtnNok, chbRepaired);
      hBox.getStyleClass().add("checksCell");
   }

   private void updateDisabledStateCheckBoxService(BdRadioButton rbtnNok, BdCheckbox chbRepaired) {
      chbRepaired.setDisable(this.readOnlyMode.get() || !rbtnNok.isSelected());
   }

   private void updateResult(InspectionAction inspectionAction, BdRadioButton rbtnOk, BdRadioButton rbtnNok, BdCheckbox chbRepaired) {
      ServiceActionResult result = ServiceActionResult.NOT_CHECKED;
      if (rbtnOk.isSelected()) {
         result = ServiceActionResult.CHECKED_AND_OK;
         chbRepaired.selectedProperty().set(false);
      } else if (rbtnNok.isSelected()) {
         if (chbRepaired.selectedProperty().get()) {
            result = ServiceActionResult.CHECKED_AND_REPAIRED;
         } else {
            result = ServiceActionResult.CHECKED_AND_NOT_OK;
         }
      }

      if (inspectionAction.getResult() != result) {
         inspectionAction.setResult(result);
         this.updateDisabledStateCheckBoxService(rbtnNok, chbRepaired);
         this.updateCategoryCompletion();
      }
   }

   private void updateCategoryCompletion() {
      long numberOfNotChecked = this.serviceActionServiceEnumMap
         .values()
         .stream()
         .filter(inspectionAction -> inspectionAction.getResult() == null || inspectionAction.getResult() == ServiceActionResult.NOT_CHECKED)
         .count();
      long numberOfCheckedAndNotOk = this.serviceActionServiceEnumMap
         .values()
         .stream()
         .filter(inspectionAction -> inspectionAction.getResult() == ServiceActionResult.CHECKED_AND_NOT_OK)
         .count();
      long numberOfCheckedAndRepaired = this.serviceActionServiceEnumMap
         .values()
         .stream()
         .filter(inspectionAction -> inspectionAction.getResult() == ServiceActionResult.CHECKED_AND_REPAIRED)
         .count();
      this.allServiceActionsFilled.set(numberOfNotChecked <= 0L);
      this.atLeastOneServiceActionNok.set(numberOfCheckedAndNotOk > 0L || numberOfCheckedAndRepaired > 0L);
      this.allNokServiceActionsAreRepaired.set(numberOfCheckedAndRepaired > 0L && numberOfCheckedAndNotOk <= 0L);
   }
}
