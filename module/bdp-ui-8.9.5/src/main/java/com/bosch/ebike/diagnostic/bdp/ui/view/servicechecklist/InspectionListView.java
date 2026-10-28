package com.bosch.ebike.diagnostic.bdp.ui.view.servicechecklist;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.container.BdScrollPane;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.base.ui.control.textarea.BdTextArea;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.InspectionViewTexts;
import com.bosch.ebike.diagnostic.data.serviceinspection.InspectionCategoryType;
import com.bosch.ebike.diagnostic.data.serviceinspection.ServiceAction;
import java.util.ArrayList;
import java.util.Map;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.value.ChangeListener;
import javafx.css.PseudoClass;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.geometry.VPos;
import javafx.scene.Node;
import javafx.scene.control.ScrollBar;
import javafx.scene.control.ScrollPane.ScrollBarPolicy;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

public class InspectionListView extends Region {
   private BdPropertiesFactory propertiesFactory;
   private InspectionViewTexts textProperties;
   private Map<InspectionCategoryModel, Map<ServiceAction, InspectionAction>> list;
   private final SimpleBooleanProperty readOnlyMode = new SimpleBooleanProperty(false);
   private final SimpleBooleanProperty allFilled = new SimpleBooleanProperty(false);
   private final StringProperty noteProperty = new SimpleStringProperty("");
   private final VBox lstContainerGridPanes;
   private final BdScrollPane scrollPane;
   private final GridPane caption;
   private final ChangeListener<Boolean> changeListenerUpdateCompletion;
   private final ArrayList<InspectionListCategoryView> categoryViews = new ArrayList<>();
   private BdTextArea taNote;

   public InspectionListView() {
      this.addStyleSheets();
      this.getStyleClass().add("inspectionListView");
      this.changeListenerUpdateCompletion = (observable, oldValue, newValue) -> this.updateCompletionProperty();
      this.caption = InspectionListViewHelper.createGridPane("panCaption");
      this.lstContainerGridPanes = new VBox();
      this.lstContainerGridPanes.setId("lstChecks");
      this.scrollPane = new BdScrollPane(this.lstContainerGridPanes);
      this.scrollPane.setId("panScroll");
      this.scrollPane.setHbarPolicy(ScrollBarPolicy.NEVER);
      this.scrollPane.setPadding(new Insets(0.0, 0.0, 0.0, 0.0));
      this.scrollPane.setFitToWidth(true);
      ListenerHandle.<ScrollBar, Boolean>createReadableFor(
            this.scrollPane.scrollBarProperty(Orientation.VERTICAL),
            Node::visibleProperty,
            isVisible -> this.pseudoClassStateChanged(PseudoClass.getPseudoClass("verScroll"), Boolean.TRUE.equals(isVisible))
         )
         .readAndSubscribe();
      this.getChildren().addAll(this.caption, this.scrollPane);
   }

   public void init(BdPropertiesFactory bdPropertiesFactory) {
      this.propertiesFactory = bdPropertiesFactory;
      this.textProperties = bdPropertiesFactory.createTextProperties(InspectionViewTexts.class);
      this.initCaption();
   }

   public void setExpandAll(boolean expandAll) {
      this.categoryViews.forEach(inspectionListCategoryView -> inspectionListCategoryView.setExpand(expandAll));
   }

   private void addStyleSheets() {
      this.getStylesheets().add(InspectionListView.class.getResource("InspectionListView.css").toExternalForm());
   }

   public void setList(Map<InspectionCategoryModel, Map<ServiceAction, InspectionAction>> list) {
      this.list = list;
      this.lstContainerGridPanes.getChildren().clear();
      this.categoryViews.forEach(inspectionListCategoryView -> {
         inspectionListCategoryView.allServiceActionsFilledProperty().removeListener(this.changeListenerUpdateCompletion);
         inspectionListCategoryView.cleanUpForDelete();
      });
      this.categoryViews.clear();
      this.taNote = null;
      this.noteProperty.unbind();
      if (list != null) {
         this.createChildren();
         this.createNote();
      }
   }

   public String getNoteText() {
      return this.taNote != null ? this.taNote.textProperty().get() : "";
   }

   public void setNoteText(String noteText) {
      if (this.taNote != null) {
         this.taNote.textProperty().set(noteText);
      }
   }

   private void createNote() {
      this.taNote = InspectionListViewHelper.createNoteField("taNote", this.readOnlyMode, this.textProperties.note());
      this.taNote.textProperty().bindBidirectional(this.noteProperty);
      this.lstContainerGridPanes.getChildren().add(this.taNote);
   }

   public SimpleBooleanProperty readOnlyProperty() {
      return this.readOnlyMode;
   }

   public ReadOnlyBooleanProperty allFilledProperty() {
      return this.allFilled;
   }

   @Override
   protected void layoutChildren() {
      super.layoutChildren();
      Insets insets = this.getInsets();
      double x = this.snapSpaceX(insets.getLeft());
      double y = this.snapSpaceX(insets.getTop());
      this.layoutInArea(this.caption, x, y, this.getWidth(), this.caption.getHeight(), 5.0, this.caption.getInsets(), true, true, HPos.LEFT, VPos.TOP);
      y += this.caption.getHeight();
      this.layoutInArea(
         this.scrollPane, x, y, this.getWidth(), this.getHeight() - this.caption.getHeight(), 5.0, this.scrollPane.getInsets(), true, true, HPos.LEFT, VPos.TOP
      );
   }

   private void createChildren() {
      for (InspectionCategoryType category : InspectionCategoryType.values()) {
         this.list
            .keySet()
            .stream()
            .filter(inspectionCategory -> category.equals(inspectionCategory.getType()))
            .forEach(inspectionCategory -> this.createCategory(inspectionCategory, this.list.get(inspectionCategory)));
      }

      this.updateCompletionProperty();
   }

   private void createCategory(InspectionCategoryModel inspectionCategory, Map<ServiceAction, InspectionAction> serviceActionServiceEnumMap) {
      InspectionListCategoryView inspectionListCategoryView = new InspectionListCategoryView(
         this.readOnlyMode, inspectionCategory, serviceActionServiceEnumMap, this.propertiesFactory
      );
      inspectionListCategoryView.allServiceActionsFilledProperty().addListener(this.changeListenerUpdateCompletion);
      this.categoryViews.add(inspectionListCategoryView);
      this.lstContainerGridPanes.getChildren().addAll(inspectionListCategoryView.getPanTitle(), inspectionListCategoryView.getPanDetail());
   }

   private void updateCompletionProperty() {
      boolean complete = true;

      for (InspectionListCategoryView categoryView : this.categoryViews) {
         if (!categoryView.allServiceActionsFilledProperty().get()) {
            complete = false;
            break;
         }
      }

      this.allFilled.set(complete);
   }

   private void initCaption() {
      BdLabel txtTitleCategory = InspectionListViewHelper.createBdLabel("txtTitleCategory", this.textProperties.titleCategory());
      BdLabel txtTitleCheck = InspectionListViewHelper.createBdLabel("txtTitleCheck", this.textProperties.titleCheck());
      BdIconView icoTitleOk = InspectionListViewHelper.createBdIcon("icoTitleCheckDone", BdIcon.ALERT_SUCCESS);
      BdIconView icoTitleNok = InspectionListViewHelper.createBdIcon("icoTitleNotChecked", BdIcon.ABORT_FRAME);
      BdIconView icoTitleRepaired = InspectionListViewHelper.createBdIcon("icoTitleRepaired", BdIcon.CONFIGURATION);
      txtTitleCategory.getStyleClass().add("bd-font-weight--bold");
      txtTitleCheck.getStyleClass().add("bd-font-weight--bold");
      ArrayList<HBox> pnlList = InspectionListViewHelper.createCategoryRow(this.caption, 0, "cellBoldUnderline");
      pnlList.get(1).getStyleClass().add("categoryTxtCell");
      pnlList.get(1).getChildren().add(txtTitleCategory);
      pnlList.get(2).getStyleClass().add("descriptionTxtCell");
      pnlList.get(2).getChildren().add(txtTitleCheck);
      HBox checks = pnlList.get(4);
      checks.getStyleClass().addAll("checksCell", "checksIconsCell");
      checks.getChildren().addAll(icoTitleOk, icoTitleNok, icoTitleRepaired);
   }

   public StringProperty noteProperty() {
      return this.noteProperty;
   }
}
