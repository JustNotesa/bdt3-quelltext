package com.bosch.ebike.diagnostic.bdp.ui.common.view.serviceinterval;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.datepicker.BdDatePickerContentWrapped;
import com.bosch.ebike.diagnostic.base.ui.control.datepicker.ControlFactory;
import com.bosch.ebike.diagnostic.base.ui.control.datepicker.label.BdDatePickerLabelView;
import com.bosch.ebike.diagnostic.base.ui.control.datepicker.label.BdDatePickerLabelViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.serviceinterval.input.BdServiceIntervalLabelText;
import de.saxsys.mvvmfx.FluentViewLoader;
import de.saxsys.mvvmfx.ViewTuple;
import java.util.List;
import java.util.regex.Pattern;
import javafx.css.PseudoClass;
import javafx.fxml.FXML;
import javafx.scene.layout.HBox;
import javax.inject.Inject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ServiceIntervalPopupView extends BdView<ServiceIntervalPopupViewModel> {
   private static final Logger LOGGER = LoggerFactory.getLogger(ServiceIntervalPopupView.class);
   public static final Pattern EXPIRED_NUMBER_PATTERN_DAYS = Pattern.compile("^(?:(-[0-9]+)|(0+))$");
   private static final String ZERO_PATTERN = "(0+([\\.,]0{1,2})?)";
   public static final Pattern EXPIRED_NUMBER_PATTERN_KM = Pattern.compile("^(?:(-[0-9]+)([\\.,][0-9]{1,2})?|(0+([\\.,]0{1,2})?))$");
   public static final Pattern LESS_THEN_TEN_THOUSAND = Pattern.compile("^[0-9]{1,4}([\\.,][0-9]{1,2})?$");
   public static final Pattern AT_MOST_SIX_DIGITS = Pattern.compile("^[0-9]{1,6}$");
   public static final Pattern CATCH_ALL = Pattern.compile(".*");
   public static final String SERVICE_INTERVAL_POPUP_VIEW = "serviceIntervalPopupView";
   public static final String ICO_CLOSE = "icoClose";
   public static final String TXT_SERVICE_INTERVAL_HEADER = "txtServiceIntervalHeader";
   public static final String TXT_NEXT_SERVICE = "txtNextService";
   public static final String TXT_CURRENT_KM_LABEL = "txtCurrentKmLabel";
   public static final String TXT_CURRENT_KM_VALUE = "txtCurrentKmValue";
   public static final String TXT_SERVICE_AT_KM_LABEL = "txtServiceAtKmLabel";
   public static final String TXT_SERVICE_AT_KM_VALUE = "txtServiceAtKmValue";
   public static final String DATEPICKER_LABEL = "datePickerLabel";
   public static final String DATEPICKER_CONTENT = "datepickerContentHbox";
   public static final String BTN_SAVE = "btnSave";
   public static final String TXT_SERVICE_INTERVAL_DAYS = "txtServiceIntervalDays";
   public static final String TXT_SERVICE_INTERVAL_KM = "txtServiceIntervalKm";
   public static final String BTN_OK = "btnOk";
   @FXML
   private BdIconView icoClose;
   @FXML
   private BdLabel txtServiceIntervalHeader;
   @FXML
   private BdLabel txtNextService;
   @FXML
   private BdText txtCurrentKmLabel;
   @FXML
   private BdText txtCurrentKmValue;
   @FXML
   private BdText txtServiceAtKmLabel;
   @FXML
   private BdText txtServiceAtKmValue;
   @FXML
   private HBox datePickerLabel;
   @FXML
   private HBox datepickerContentHbox;
   @FXML
   private BdButton btnSave;
   @Inject
   private ControlFactory controlFactory;
   private static final PseudoClass PSEUDO_CLASS_INVALID = PseudoClass.getPseudoClass("INVALID");
   @FXML
   private BdServiceIntervalLabelText txtServiceIntervalDays;
   @FXML
   private BdServiceIntervalLabelText txtServiceIntervalKm;

   @FXML
   @Override
   protected void doInitialize() {
      this.txtServiceIntervalHeader.textProperty().bind(this.viewModel.getI18Texts().editServiceInterval());
      this.txtNextService.textProperty().bind(this.viewModel.getI18Texts().setNextService());
      this.txtNextService.setPreferNoWordSplit(false);
      this.txtCurrentKmLabel.textProperty().bind(this.viewModel.getI18Texts().currentKm());
      this.txtServiceAtKmLabel.textProperty().bind(this.viewModel.getI18Texts().serviceAtKmLabel());
      this.txtServiceAtKmLabel.visibleProperty().bind(this.viewModel.getServiceAtDistanceTxtVisibility());
      this.txtCurrentKmValue.textProperty().bind(this.viewModel.getCurrentKilometres());
      this.txtServiceAtKmValue.textProperty().bind(this.viewModel.getNextServiceKilometres());
      this.txtServiceAtKmValue.visibleProperty().bind(this.viewModel.getServiceAtDistanceTxtVisibility());
      this.viewModel.getServiceAtDistanceTxtInvalid().addListener((observable, oldValue, newValue) -> this.manageServiceAtKmTxtColor(newValue));
      this.manageServiceAtKmTxtColor(this.viewModel.getServiceAtDistanceTxtInvalid().get());
      BdDatePickerContentWrapped datepickerContent = this.controlFactory.createBdDatePickerContentWrapped();
      this.viewModel.getDatePickerFormattedValueOutput().bind(datepickerContent.datePickerFormattedValueOutput());
      datepickerContent.datePickerFormattedValueInput().bind(this.viewModel.getDatePickerFormattedValueInput());
      datepickerContent.invalidateOnProperty().bind(this.viewModel.invalidateOnProperty());
      datepickerContent.enabledFromProperty().bind(this.viewModel.enabledFromProperty());
      this.viewModel.selectedValueProperty().bindBidirectional(datepickerContent.selectedValueProperty());
      this.datepickerContentHbox.getChildren().add(datepickerContent);
      this.btnSave.labelTextProperty().bind(this.viewModel.getI18Texts().save());
      this.btnSave.disableProperty().bind(this.viewModel.saveButtonDisableProperty());
      ViewTuple<BdDatePickerLabelView, BdDatePickerLabelViewModel> vt = FluentViewLoader.<BdDatePickerLabelView, BdDatePickerLabelViewModel>fxmlView(
            BdDatePickerLabelView.class
         )
         .load();
      vt.getCodeBehind().getDateLabelText().textProperty().bind(vt.getViewModel().i18nText().date());
      this.datePickerLabel.getChildren().add(vt.getView());
      this.viewModel.setBdDatePickerLabelModel(vt.getViewModel());
      this.initDaysField();
      this.initKmField();
      this.viewModel.kmInputValidProperty().bind(this.txtServiceIntervalKm.inputValidProperty());
      this.viewModel.daysInputValidProperty().bind(this.txtServiceIntervalDays.inputValidProperty());
      this.txtServiceIntervalDays.textFieldTextProperty().bindBidirectional(this.viewModel.daysNextServiceDeltaProperty());
      this.txtServiceIntervalKm.textFieldTextProperty().bindBidirectional(this.viewModel.getDistanceNextServiceDeltaProperty());
      this.viewModel
         .focusRequestProperty()
         .addListener(
            (observable, oldValue, newValue) -> {
               // $VF: Couldn't be decompiled
               // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
               // java.lang.RuntimeException: invalid constant type: ? super Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/serviceinterval/FocusRequestField; with value 1
               //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ConstExprent.toJava(ConstExprent.java:364)
               //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:169)
               //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:860)
               //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SequenceStatement.toJava(SequenceStatement.java:107)
               //   at org.jetbrains.java.decompiler.modules.decompiler.stats.RootStatement.toJava(RootStatement.java:36)
               //   at org.jetbrains.java.decompiler.main.ClassWriter.methodLambdaToJava(ClassWriter.java:1017)
               //
               // Bytecode:
               // 00: aload 3
               // 01: astore 4
               // 03: aload 4
               // 05: ifnull 14
               // 08: getstatic com/bosch/ebike/diagnostic/bdp/ui/common/view/serviceinterval/ServiceIntervalPopupView$1.$SwitchMap$com$bosch$ebike$diagnostic$bdp$ui$common$data$serviceinterval$FocusRequestField [I
               // 0b: aload 4
               // 0d: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/common/data/serviceinterval/FocusRequestField.ordinal ()I
               // 10: iaload
               // 11: goto 15
               // 14: bipush -1
               // 15: tableswitch 75 -1 3 75 75 35 55 75
               // 38: aload 0
               // 39: getfield com/bosch/ebike/diagnostic/bdp/ui/common/view/serviceinterval/ServiceIntervalPopupView.txtServiceIntervalDays Lcom/bosch/ebike/diagnostic/bdp/ui/common/view/serviceinterval/input/BdServiceIntervalLabelText;
               // 3c: dup
               // 3d: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
               // 40: pop
               // 41: invokedynamic run (Lcom/bosch/ebike/diagnostic/bdp/ui/common/view/serviceinterval/input/BdServiceIntervalLabelText;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, com/bosch/ebike/diagnostic/bdp/ui/common/view/serviceinterval/input/BdServiceIntervalLabelText.requestFocus ()V, ()V ]
               // 46: invokestatic javafx/application/Platform.runLater (Ljava/lang/Runnable;)V
               // 49: goto 60
               // 4c: aload 0
               // 4d: getfield com/bosch/ebike/diagnostic/bdp/ui/common/view/serviceinterval/ServiceIntervalPopupView.txtServiceIntervalKm Lcom/bosch/ebike/diagnostic/bdp/ui/common/view/serviceinterval/input/BdServiceIntervalLabelText;
               // 50: dup
               // 51: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
               // 54: pop
               // 55: invokedynamic run (Lcom/bosch/ebike/diagnostic/bdp/ui/common/view/serviceinterval/input/BdServiceIntervalLabelText;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, com/bosch/ebike/diagnostic/bdp/ui/common/view/serviceinterval/input/BdServiceIntervalLabelText.requestFocus ()V, ()V ]
               // 5a: invokestatic javafx/application/Platform.runLater (Ljava/lang/Runnable;)V
               // 5d: goto 60
               // 60: return
            }
         );
      this.btnSave
         .setOnMouseClicked(
            event -> {
               LOGGER.info(
                  "Saving with values {} Km and {} Days", this.viewModel.getDistanceNextServiceDeltaProperty(), this.viewModel.daysNextServiceDeltaProperty()
               );
               this.viewModel.save();
            }
         );
      this.icoClose.setOnMouseClicked(event -> {
         LOGGER.info("Close Service interval popup");
         this.viewModel.cancel();
      });
   }

   private void initKmField() {
      List<ValidationControl> validationsKm = List.of(
         new ValidationControl(EXPIRED_NUMBER_PATTERN_KM, BdServiceIntervalLabelText.ValidationType.ERROR, this.viewModel.getI18Texts().expired()),
         new ValidationControl(LESS_THEN_TEN_THOUSAND, BdServiceIntervalLabelText.ValidationType.OK, null),
         new ValidationControl(CATCH_ALL, BdServiceIntervalLabelText.ValidationType.ERROR, this.viewModel.getI18Texts().invalid())
      );
      this.txtServiceIntervalKm.labelTextProperty().bind(this.viewModel.getInDistance());
      this.txtServiceIntervalKm.setValidationControls(validationsKm);
   }

   private void initDaysField() {
      List<ValidationControl> validationsDays = List.of(
         new ValidationControl(EXPIRED_NUMBER_PATTERN_DAYS, BdServiceIntervalLabelText.ValidationType.ERROR, this.viewModel.getI18Texts().expired()),
         new ValidationControl(AT_MOST_SIX_DIGITS, BdServiceIntervalLabelText.ValidationType.OK, null),
         new ValidationControl(CATCH_ALL, BdServiceIntervalLabelText.ValidationType.ERROR, this.viewModel.getI18Texts().invalid())
      );
      this.txtServiceIntervalDays.labelTextProperty().bind(this.viewModel.getI18Texts().days());
      this.txtServiceIntervalDays.setValidationControls(validationsDays);
   }

   private void manageServiceAtKmTxtColor(Boolean isInvalid) {
      this.txtServiceAtKmValue.pseudoClassStateChanged(PSEUDO_CLASS_INVALID, isInvalid);
   }
}
