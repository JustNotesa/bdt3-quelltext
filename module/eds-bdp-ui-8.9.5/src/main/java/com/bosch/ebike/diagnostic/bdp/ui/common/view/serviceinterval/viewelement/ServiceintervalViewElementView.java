package com.bosch.ebike.diagnostic.bdp.ui.common.view.serviceinterval.viewelement;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.BdTooltip;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.listener.WeakReadableListenerConsumer;
import com.bosch.ebike.diagnostic.bdp.ui.common.data.serviceinterval.FocusRequestField;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.serviceinterval.ServiceIntervalPopupView;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.serviceinterval.ValidationControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.serviceinterval.input.BdServiceIntervalLabelText;
import java.util.List;
import java.util.function.Consumer;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.WeakChangeListener;
import javafx.css.PseudoClass;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.input.ContextMenuEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class ServiceintervalViewElementView extends BdView<ServiceintervalViewElementViewModel> {
   public static final String PAN_SERVICE_INTERVAL = "panServiceInterval";
   public static final String TXT_HEADER = "txtHeader";
   public static final String IMG_CALENDAR = "imgCalendar";
   public static final String TXT_INTERVAL_NOT_SET = "txtIntervalNotSet";
   public static final String TXT_DAYS_LABEL = "txtDaysLabel";
   public static final String TXT_KILOMETRES_LABEL = "txtKilometresLabel";
   public static final String BTN_EDIT_SERVICE_INTERVAL = "btnEditServiceInterval";
   public static final String SERVICE_DUE_SET_ERROR = "serviceDueSetError";
   @FXML
   BdLabel txtHeader;
   @FXML
   BdIconView bdIconView;
   @FXML
   HBox calendarAndDateBox;
   @FXML
   TextField date;
   @FXML
   HBox serviceIntervalLabelTextBox;
   @FXML
   BdLabel txtIntervalNotSet;
   @FXML
   VBox headerDateLabelBox;
   @FXML
   HBox layer;
   @FXML
   BdServiceIntervalLabelText txtDaysLabel;
   @FXML
   BdServiceIntervalLabelText txtKilometresLabel;
   @FXML
   StackPane panServiceInterval;
   @FXML
   VBox lstServiceInterval;
   @FXML
   BdButton btnEditServiceInterval;
   protected static final PseudoClass NOTVALID_PSEUDO_CLASS = PseudoClass.getPseudoClass("NOTVALID");
   private static final String STYLE_CLASS_TOOLTIP_TEXT = "tooltip-text";
   private final ChangeListener<Boolean> serviceIntervalSetListener = (o, ov, nv) -> this.setLayerVisibility(!nv);
   private final ChangeListener<String> datePickerFormattedOutputListener = (o, ov, nv) -> this.date.textProperty().setValue(nv);
   private final Consumer<Boolean> onCollapseChangedListener = this::onCollapseChanged;
   private BdTooltip tooltipServiceInterval = null;

   @Override
   protected void doInitialize() {
      this.viewModel.managedProperty().bind(this.panServiceInterval.managedProperty());
      this.bindLabels();
      this.createBdServiceIntervalLabelAndAdd();
      WeakChangeListener<String> stringWeakChangeListener = new WeakChangeListener<>(this.datePickerFormattedOutputListener);
      this.viewModel.datePickerFormattedValueOutput().addListener(stringWeakChangeListener);
      stringWeakChangeListener.changed(
         this.viewModel.datePickerFormattedValueOutput(), this.date.getText(), this.viewModel.datePickerFormattedValueOutput().getValue()
      );
      this.setLayerVisibility(!this.viewModel.isServiceIntervalSet().get());
      this.viewModel.isServiceIntervalSet().addListener(new WeakChangeListener<>(this.serviceIntervalSetListener));
      this.btnEditServiceInterval.setOnAction(event -> this.createServiceIntervalPopupAndShowWithFocusOn(FocusRequestField.DATE_INPUT_FIELD));
      this.txtDaysLabel.setOnMouseClicked(event -> this.createServiceIntervalPopupAndShowWithFocusOn(FocusRequestField.DAYS_INPUT_FIELD));
      this.txtKilometresLabel.setOnMouseClicked(event -> this.createServiceIntervalPopupAndShowWithFocusOn(FocusRequestField.KM_INPUT_FIELD));
      this.btnEditServiceInterval.disableProperty().bind(this.viewModel.disabledProperty());
      this.txtDaysLabel.disableProperty().bind(this.viewModel.disabledProperty());
      this.txtKilometresLabel.disableProperty().bind(this.viewModel.disabledProperty());
      this.bindCollapseProperty();
      this.date.addEventFilter(ContextMenuEvent.CONTEXT_MENU_REQUESTED, Event::consume);
   }

   private void createServiceIntervalPopupAndShowWithFocusOn(FocusRequestField dateInputField) {
      this.viewModel.getFocusRequestFieldProperty().set(dateInputField);
      this.viewModel.createServiceIntervalPopupAndShow();
   }

   private void setLayerVisibility(boolean visible) {
      this.layer.visibleProperty().set(visible);
      this.layer.managedProperty().set(visible);
      this.txtIntervalNotSet.visibleProperty().set(visible);
   }

   private void createBdServiceIntervalLabelAndAdd() {
      this.createBdServiceIntervalLabelTexts();
      this.bindServiceIntervalLabel();
   }

   private void createBdServiceIntervalLabelTexts() {
      this.configureServiceIntervalLabelDays();
      this.configureServiceIntervalLabelKilometres();
      this.date.pseudoClassStateChanged(NOTVALID_PSEUDO_CLASS, !this.txtDaysLabel.inputValidProperty().get());
      this.bdIconView.pseudoClassStateChanged(NOTVALID_PSEUDO_CLASS, !this.txtDaysLabel.inputValidProperty().get());
      this.txtDaysLabel.inputValidProperty().addListener((observable, oldValue, newValue) -> {
         this.date.pseudoClassStateChanged(NOTVALID_PSEUDO_CLASS, !newValue);
         this.bdIconView.pseudoClassStateChanged(NOTVALID_PSEUDO_CLASS, !newValue);
      });
   }

   private void configureServiceIntervalLabelDays() {
      this.configureServiceIntervalLabel(
         this.txtDaysLabel,
         this.viewModel.getI18Texts().days(),
         List.of(
            new ValidationControl(
               ServiceIntervalPopupView.EXPIRED_NUMBER_PATTERN_DAYS, BdServiceIntervalLabelText.ValidationType.ERROR, this.viewModel.getI18Texts().expired()
            ),
            new ValidationControl(ServiceIntervalPopupView.AT_MOST_SIX_DIGITS, BdServiceIntervalLabelText.ValidationType.OK, null),
            new ValidationControl(ServiceIntervalPopupView.CATCH_ALL, BdServiceIntervalLabelText.ValidationType.ERROR, this.viewModel.getI18Texts().invalid())
         )
      );
   }

   private void configureServiceIntervalLabelKilometres() {
      this.configureServiceIntervalLabel(
         this.txtKilometresLabel,
         this.viewModel.inDistance(),
         List.of(
            new ValidationControl(
               ServiceIntervalPopupView.EXPIRED_NUMBER_PATTERN_KM, BdServiceIntervalLabelText.ValidationType.ERROR, this.viewModel.getI18Texts().expired()
            ),
            new ValidationControl(ServiceIntervalPopupView.LESS_THEN_TEN_THOUSAND, BdServiceIntervalLabelText.ValidationType.OK, null),
            new ValidationControl(ServiceIntervalPopupView.CATCH_ALL, BdServiceIntervalLabelText.ValidationType.ERROR, this.viewModel.getI18Texts().invalid())
         )
      );
   }

   private void configureServiceIntervalLabel(BdServiceIntervalLabelText label, StringBinding labelText, List<ValidationControl> validations) {
      label.setEditable(false);
      label.setValidationControls(validations);
      label.labelTextProperty().bind(labelText);
   }

   private void bindServiceIntervalLabel() {
      this.txtDaysLabel.textFieldTextProperty().bind(this.createDaysBinding());
      this.txtKilometresLabel.textFieldTextProperty().bind(this.viewModel.visualDistanceNextServiceDeltaWithoutUnitBinding());
   }

   private void bindLabels() {
      this.txtHeader.textProperty().bind(this.viewModel.getI18Texts().serviceInterval());
      this.btnEditServiceInterval.labelTextProperty().bind(this.viewModel.getI18Texts().editInterval());
      this.txtIntervalNotSet.textProperty().bind(this.viewModel.getI18Texts().intervalNotSet());
   }

   private void bindCollapseProperty() {
      ListenerHandle.createReadableFor(this.viewModel.collapseProperty(), new WeakReadableListenerConsumer<>(this.onCollapseChangedListener))
         .readAndSubscribe();
   }

   private void onCollapseChanged(Boolean collapse) {
      this.headerDateLabelBox.setVisible(!collapse);
      this.headerDateLabelBox.setPrefWidth(collapse ? 0.0 : -1.0);
      this.btnEditServiceInterval.setCollapse(collapse);
      if (collapse) {
         this.tooltipServiceInterval().install(this.panServiceInterval);
      } else {
         this.tooltipServiceInterval().uninstall(this.panServiceInterval);
      }
   }

   protected BdTooltip tooltipServiceInterval() {
      if (this.tooltipServiceInterval == null) {
         VBox toolTipBox = new VBox();
         BdText datePickerValue = this.createBdText("tooltip-text");
         datePickerValue.textProperty().bind(this.viewModel.datePickerFormattedValueOutput());
         BdIconView dateIcon = new BdIconView(BdIcon.CALENDAR);
         dateIcon.setId("dateIcon");
         dateIcon.getStyleClass().add("imgCalendar");
         dateIcon.getStyleClass().add("bd-font-size--22");
         HBox dateBox = new HBox(dateIcon, datePickerValue);
         dateBox.getStyleClass().add("tooltip-datebox");
         BdText headerText = this.createBdText("tooltip-text-header");
         headerText.textProperty().bind(this.txtHeader.textProperty());
         BdText kmLabel = this.createBdText("tooltip-text");
         kmLabel.textProperty().bind(this.txtKilometresLabel.labelTextProperty());
         BdText daysLabel = this.createBdText("tooltip-text");
         daysLabel.textProperty().bind(this.txtDaysLabel.labelTextProperty());
         BdText kmText = this.createBdText("tooltip-text");
         kmText.textProperty().bind(this.viewModel.visualDistanceNextServiceDeltaWithoutUnitBinding());
         HBox kmBox = new HBox(kmLabel, kmText);
         kmBox.setSpacing(5.0);
         BdText daysText = this.createBdText("tooltip-text");
         daysText.textProperty().bind(this.createDaysBinding());
         HBox daysBox = new HBox(daysLabel, daysText);
         daysBox.setSpacing(5.0);
         toolTipBox.getChildren().addAll(headerText, dateBox, daysBox, kmBox);
         toolTipBox.setSpacing(2.0);
         this.tooltipServiceInterval = new BdTooltip();
         this.tooltipServiceInterval.graphicProperty().setValue(toolTipBox);
      }

      return this.tooltipServiceInterval;
   }

   private StringBinding createDaysBinding() {
      return Bindings.createStringBinding(
         () -> this.viewModel.daysNextServiceDeltaProperty().get() == null ? "" : this.viewModel.daysNextServiceDeltaProperty().get().toString(),
         this.viewModel.daysNextServiceDeltaProperty()
      );
   }

   private BdText createBdText(String styleClass) {
      BdText bdText = new BdText();
      bdText.getStyleClass().add(styleClass);
      return bdText;
   }
}
