package com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdatedetails;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.IbdVersionInfo;
import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlLabel;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlValidation;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.dropdown.BdDropDown;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.base.ui.control.labeltext.BdLabelText;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.util.BindingUtils;
import de.saxsys.mvvmfx.FluentViewLoader;
import de.saxsys.mvvmfx.ViewTuple;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.binding.BooleanExpression;
import javafx.beans.binding.DoubleBinding;
import javafx.beans.binding.DoubleExpression;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.Property;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.css.PseudoClass;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.geometry.VPos;
import javafx.scene.Node;
import javafx.scene.image.ImageView;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.RowConstraints;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.TextFlow;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ComponentUpdateDetailsView extends BdView<ComponentUpdateDetailsViewModel> {
   private static final Logger LOGGER = LoggerFactory.getLogger(ComponentUpdateDetailsView.class);
   public static final String COMPONENT_UPDATE_DETAILS_VIEW = "componentUpdateDetailsView";
   public static final String DETAILS_ROW_MINIFIED = "detailsRowMinified";
   public static final String IMG_COMPONENT_IMAGE_MINIFIED = "imgComponentImageMinified";
   public static final String TXT_COMPONENT_TEXT_MINIFIED = "txtComponentTextMinified";
   public static final String DETAILS_ROW = "detailsRow";
   public static final String COMPONENT_IMAGE_AND_DETAILS_TOGGLE_BOX = "componentImageAndDetailsToggleBox";
   public static final String IMG_COMPONENT = "imgComponent";
   public static final String ICO_TOGGLE_DETAILS = "icoToggleDetails";
   public static final String COMPONENT_BOX = "componentBox";
   public static final String TXT_COMPONENT = "txtComponent";
   public static final String VERSION_BOX = "versionBox";
   public static final String TXT_VERSION = "txtVersion";
   public static final String INPUT_REQUIRED_NOTE_BOX = "inputRequiredNoteBox";
   public static final String ICO_INPUT_REQUIRED = "icoInputRequired";
   public static final String TXT_INPUT_REQUIRED_NOTE = "txtInputRequiredNote";
   public static final String DETAILS_ROW_EXPANDED = "detailsRowExpanded";
   public static final String RELEASE_NOTE_CONTENT_BOX = "releaseNoteContentBox";
   public static final String TXT_DETAILS_INPUT_REQUIRED_REASON = "txtDetailsInputRequiredReason";
   public static final String PARAM_SPACER = "paramSpacer";
   @FXML
   private GridPane detailsRowMinified;
   @FXML
   private ImageView imgComponentImageMinified;
   @FXML
   private BdLabel txtComponentTextMinified;
   @FXML
   private GridPane detailsRow;
   @FXML
   private HBox componentImageAndDetailsToggleBox;
   @FXML
   private ImageView imgComponent;
   @FXML
   private BdIconView icoToggleDetails;
   @FXML
   private HBox componentBox;
   @FXML
   private BdLabel txtComponent;
   @FXML
   private HBox versionBox;
   @FXML
   private BdText txtVersion;
   @FXML
   private HBox inputRequiredNoteBox;
   @FXML
   private BdIconView icoInputRequired;
   @FXML
   private BdText txtInputRequiredNote;
   @FXML
   private GridPane detailsRowExpanded;
   @FXML
   private VBox releaseNoteContentBox;
   @FXML
   private BdLabel txtDetailsInputRequiredReason;
   @FXML
   private StackPane paramSpacer;
   @FXML
   private VBox componentUpdateDetailsView;
   private DoubleExpression componentAndVersionBoxWidthExpression;
   private final Map<ComponentUpdateParameter, Runnable> parameterRemovers = new HashMap<>();

   @Override
   protected void doInitialize() {
      this.setId();
      this.bindUpdateReleaseNotes();
      this.bindLayout();
      this.bindVisibility();
      this.bindContent();
      this.bindButtons();
      this.bindParameters();
   }

   private void setId() {
      this.componentUpdateDetailsView.setId(this.viewModel.getComponentId());
   }

   private void bindUpdateReleaseNotes() {
      ListenerHandle.<ComponentUpdateDetails>createReadableFor(
            this.viewModel.getComponentUpdateDetailsProperty(),
            details -> {
               this.releaseNoteContentBox.getChildren().clear();
               if (details != null) {
                  for (IbdVersionInfo info : details.getIbdVersion()) {
                     ViewTuple<ReleaseNoteView, ReleaseNoteViewModel> tuple = FluentViewLoader.<ReleaseNoteView, ReleaseNoteViewModel>fxmlView(
                           ReleaseNoteView.class
                        )
                        .load();
                     tuple.getViewModel().setIbdVersionInfo(info);
                     this.releaseNoteContentBox.getChildren().add(tuple.getView());
                     tuple.getCodeBehind().releaseNoteVbox.prefWidthProperty().bind(this.releaseNoteContentBox.widthProperty());
                  }
               }
            }
         )
         .readAndSubscribe();
   }

   private void bindVisibility() {
      BiConsumer<Node, BooleanExpression> bindToMinified = (node, visibleCondition) -> {
         node.visibleProperty().bind(visibleCondition);
         BindingUtils.managedPropertyToVisibilityBinding(node);
      };
      bindToMinified.accept(this.detailsRowMinified, this.viewModel.minifiedProperty());
      bindToMinified.accept(this.detailsRow, this.viewModel.minifiedProperty().not());
      bindToMinified.accept(this.detailsRowExpanded, this.viewModel.expandedProperty().and(this.viewModel.minifiedProperty().not()));
      this.inputRequiredNoteBox.visibleProperty().bind(this.viewModel.inputRequiredProperty());
      this.txtDetailsInputRequiredReason.visibleProperty().bind(this.viewModel.inputRequiredProperty());
      this.txtDetailsInputRequiredReason.managedProperty().bind(this.txtDetailsInputRequiredReason.visibleProperty());
      this.paramSpacer.visibleProperty().bind(new BooleanBinding() {
         {
            this.bind(ComponentUpdateDetailsView.this.viewModel.getUpdateParameters());
         }

         @Override
         protected boolean computeValue() {
            return !ComponentUpdateDetailsView.this.viewModel.getUpdateParameters().isEmpty();
         }
      });
      this.paramSpacer.managedProperty().bind(this.paramSpacer.visibleProperty());
   }

   private void bindLayout() {
      BiConsumer<ColumnConstraints, DoubleExpression> alignColumnToNode = (columnConstraints, widthExpression) -> ListenerHandle.<Number>createReadableFor(
            widthExpression, width -> {
               if (width != null) {
                  columnConstraints.setMinWidth(width.doubleValue());
                  columnConstraints.setPrefWidth(width.doubleValue());
               }
            }
         )
         .readAndSubscribe();
      ObservableList<ColumnConstraints> detailsColumnConstraints = this.detailsRowExpanded.getColumnConstraints();
      alignColumnToNode.accept(detailsColumnConstraints.get(0), this.componentImageAndDetailsToggleBox.widthProperty());
      this.componentAndVersionBoxWidthExpression = new DoubleBinding() {
         {
            this.bind(
               ComponentUpdateDetailsView.this.detailsRow.hgapProperty(),
               ComponentUpdateDetailsView.this.componentBox.widthProperty(),
               ComponentUpdateDetailsView.this.versionBox.widthProperty()
            );
         }

         @Override
         protected double computeValue() {
            return ComponentUpdateDetailsView.this.componentBox.widthProperty().get()
               + ComponentUpdateDetailsView.this.detailsRow.hgapProperty().get()
               + ComponentUpdateDetailsView.this.versionBox.widthProperty().get();
         }
      };
      alignColumnToNode.accept(detailsColumnConstraints.get(1), this.componentAndVersionBoxWidthExpression);
      alignColumnToNode.accept(detailsColumnConstraints.get(2), this.inputRequiredNoteBox.widthProperty());
      ListenerHandle.<Boolean>createReadableFor(
            this.viewModel.inputRequiredProperty(),
            inputRequired -> GridPane.setColumnSpan(this.releaseNoteContentBox, Boolean.TRUE.equals(inputRequired) ? 1 : 2)
         )
         .readAndSubscribe();
      this.txtComponent.setPreferNoEllipsis(false);
      this.txtComponent.setMaxLines(1);
      this.txtComponent.setAlignment(Pos.CENTER_LEFT);
   }

   private void bindContent() {
      this.imgComponentImageMinified.imageProperty().bind(this.viewModel.componentThumbnailProperty());
      this.txtComponentTextMinified.textProperty().bind(this.viewModel.componentNameText());
      this.imgComponent.imageProperty().bind(this.viewModel.componentThumbnailProperty());
      this.txtComponent.textProperty().bind(this.viewModel.componentNameText());
      this.txtVersion.textProperty().bind(this.viewModel.availableUpdateText());
      this.icoInputRequired.pseudoClassStateChanged(PseudoClass.getPseudoClass("warning"), true);
      ListenerHandle.<Boolean>createReadableFor(
            this.viewModel.inputValidProperty(), valid -> this.icoInputRequired.pseudoClassStateChanged(PseudoClass.getPseudoClass("error"), !valid)
         )
         .readAndSubscribe();
      this.txtInputRequiredNote.textProperty().bind(this.viewModel.inputRequiredText());
      this.txtInputRequiredNote.pseudoClassStateChanged(PseudoClass.getPseudoClass("warning"), true);
      ListenerHandle.<Boolean>createReadableFor(
            this.viewModel.inputValidProperty(), valid -> this.txtInputRequiredNote.pseudoClassStateChanged(PseudoClass.getPseudoClass("error"), !valid)
         )
         .readAndSubscribe();
      this.txtDetailsInputRequiredReason.textProperty().bind(this.viewModel.inputRequiredWarningText());
   }

   private void bindButtons() {
      this.icoToggleDetails.setOnMouseClicked(ignore -> this.viewModel.toggleExpanded());
      ListenerHandle.<Boolean>createReadableFor(
            this.viewModel.expandedProperty(), expanded -> this.icoToggleDetails.setIcon(Boolean.TRUE.equals(expanded) ? BdIcon.DOWN : BdIcon.FORWARD_RIGHT)
         )
         .readAndSubscribe();
   }

   private void bindParameters() {
      ListenerHandle.<ComponentUpdateParameter>createReadableFor(
            this.viewModel.getUpdateParameters(), this::addParameter, removedParameter -> this.parameterRemovers.get(removedParameter).run()
         )
         .subscribe();
      this.viewModel.getUpdateParameters().forEach(this::addParameter);
   }

   private void addParameter(
      ComponentUpdateParameter parameter, Node controlNode, ControlLabel labelControl, ControlValidation validationControl, Property<String> valueProperty
   ) {
      int rowIdx = this.detailsRowExpanded.getRowCount();
      RowConstraints spacerRowConstraints = new RowConstraints();
      this.detailsRowExpanded.getRowConstraints().add(spacerRowConstraints);
      StackPane spacerPane = new StackPane();
      this.detailsRowExpanded.add(spacerPane, 1, rowIdx, 2, 1);
      spacerPane.getStyleClass().add("component-update-details--param-spacer");
      rowIdx++;
      RowConstraints parameterRowConstraints = new RowConstraints();
      this.detailsRowExpanded.getRowConstraints().add(parameterRowConstraints);
      parameterRowConstraints.setValignment(VPos.TOP);
      BdText parameterName = new BdText(parameter.getName() + ": ");
      parameterName.getStyleClass().add("bd-font-weight--bold");
      TextFlow parameterDescription = new TextFlow(parameterName, new BdText(parameter.getDescription()));
      parameterDescription.getStyleClass().add("component-update-details--text");
      HBox parameterDescriptionBox = new HBox(parameterDescription);
      this.detailsRowExpanded.add(parameterDescriptionBox, 1, rowIdx);
      parameterDescriptionBox.getStyleClass().add("component-update-details--cell-hbox");
      labelControl.labelTextProperty().set(parameter.getName());
      valueProperty.bindBidirectional(parameter.valueProperty());
      ListenerHandle disabledListener = ListenerHandle.<Boolean>createReadableFor(
            parameter.disableProperty(), disabled -> parameterDescription.pseudoClassStateChanged(PseudoClass.getPseudoClass("disabled"), disabled)
         )
         .readAndSubscribe();
      ((Node)validationControl).disableProperty().bind(parameter.disableProperty());
      validationControl.errorTextProperty().bind(parameter.invalidInputReason());
      this.detailsRowExpanded.add(controlNode, 2, rowIdx);
      this.parameterRemovers.put(parameter, () -> {
         valueProperty.unbindBidirectional(parameter.valueProperty());
         disabledListener.unsubscribe();
         this.detailsRowExpanded.getChildren().removeAll(spacerPane, parameterDescriptionBox, controlNode);
         this.detailsRowExpanded.getRowConstraints().removeAll(spacerRowConstraints, parameterRowConstraints);
         this.parameterRemovers.remove(parameter);
      });
   }

   private void addParameter(ComponentUpdateParameter parameter) {
      if (!parameter.getPossibleValues().isEmpty()) {
         BdDropDown<String> control = new BdDropDown<>();
         String value = parameter.valueProperty().get();
         if (value == null || !parameter.getPossibleValues().contains(value)) {
            LOGGER.warn("No default value set for parameter - take first one as default");
            parameter.valueProperty().set(parameter.getPossibleValues().get(0));
         }

         control.itemsProperty().set(FXCollections.observableList(parameter.getPossibleValues()));
         this.addParameter(parameter, control, control, control, control.valueProperty());
      } else {
         BdLabelText control = new BdLabelText();
         control.setMaxWidth(Double.MAX_VALUE);
         this.addParameter(parameter, control, control, control, control.textProperty());
      }
   }

   public BooleanProperty isDetailExpandedProperty() {
      return this.detailsRowExpanded.visibleProperty();
   }
}
