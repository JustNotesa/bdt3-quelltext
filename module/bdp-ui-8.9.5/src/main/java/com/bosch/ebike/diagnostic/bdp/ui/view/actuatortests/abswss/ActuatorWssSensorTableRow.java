package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.abswss;

import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.style.BdColor;
import com.bosch.ebike.diagnostic.base.ui.style.BdFontStyle;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.tablebasic.ActuatorBasicTableRow;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.tablebasic.ThreeColumnsIconTextCheckboxTableRowBase;
import java.util.List;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;

public class ActuatorWssSensorTableRow extends ThreeColumnsIconTextCheckboxTableRowBase {
   private static final StringBinding EMPTY_STRING_BINDING = Bindings.createStringBinding(() -> "");
   private final ObjectProperty<ActuatorWssSensorTableRow.InternalTestResult> internalTestResultProperty = new SimpleObjectProperty<>(
      ActuatorWssSensorTableRow.InternalTestResult.INITIAL
   );
   private final StringBinding resultTextInitial;
   private final StringBinding resultTextPending;
   private final StringBinding resultTextOk;
   private final StringBinding resultTextIncomplete;
   private final StringBinding resultTextError;
   private final StringBinding tooltipIncomplete;
   private final StringBinding tooltipError;
   private final StringBinding tooltipNoLongerInTestingMode;

   public ActuatorWssSensorTableRow(
      StringBinding resultTextInitial,
      StringBinding resultTextPending,
      StringBinding resultTextOk,
      StringBinding resultTextIncomplete,
      StringBinding tooltipIncomplete,
      StringBinding resultTextError,
      StringBinding tooltipError,
      StringBinding tooltipNoLongerInTestingMode,
      BdPopupProvider bdPopupProvider
   ) {
      super(resultTextInitial, resultTextOk, resultTextError, bdPopupProvider);
      this.resultTextInitial = resultTextInitial;
      this.resultTextPending = resultTextPending;
      this.resultTextOk = resultTextOk;
      this.resultTextIncomplete = resultTextIncomplete;
      this.resultTextError = resultTextError;
      this.tooltipIncomplete = tooltipIncomplete;
      this.tooltipError = tooltipError;
      this.tooltipNoLongerInTestingMode = tooltipNoLongerInTestingMode;
      this.testResultTextStyleProperty.unbind();
      this.testResultIconStyleProperty.unbind();
      ListenerHandle.createReadableFor(this.internalTestResultProperty, this::updateExternalTestResult).readAndSubscribe();
      ListenerHandle.createReadableFor(this.thirdColumnProperties().checkBox().selectedProperty(), this::updateExternalTestResult).subscribe();
   }

   public ObjectProperty<ActuatorWssSensorTableRow.InternalTestResult> internalTestResultProperty() {
      return this.internalTestResultProperty;
   }

   protected ActuatorBasicTableRow.TestResult updateExternalTestResult() {
      ActuatorWssSensorTableRow.InternalTestResult internalTestResult = this.internalTestResultProperty.get();
      if (internalTestResult == ActuatorWssSensorTableRow.InternalTestResult.INITIAL) {
         this.thirdColumnProperties.checkBox().selectedProperty().set(false);
      }

      if (internalTestResult == ActuatorWssSensorTableRow.InternalTestResult.ERROR) {
         this.thirdColumnProperties().checkBox().deactivationTextProperty().bind(this.tooltipNoLongerInTestingMode);
      } else {
         this.thirdColumnProperties().checkBox().deactivationTextProperty().unbind();
         this.thirdColumnProperties().checkBox().deactivationTextProperty().set(null);
      }

      boolean checkBoxIsSelected = this.thirdColumnProperties.checkBox().selectedProperty().get();
      ActuatorWssSensorTableRow.InternalTestResult communicatedInternalTestResult = checkBoxIsSelected
         ? ActuatorWssSensorTableRow.InternalTestResult.ERROR
         : internalTestResult;
      this.renderExternalTestResult(communicatedInternalTestResult);
      return communicatedInternalTestResult.getExternalTestResult();
   }

   protected void renderExternalTestResult(ActuatorWssSensorTableRow.InternalTestResult communicatedInternalTestResult) {
      StringBinding errorHintText = EMPTY_STRING_BINDING;
      StringBinding testResultText;
      switch (communicatedInternalTestResult) {
         case OK:
            testResultText = this.resultTextOk;
            break;
         case INITIAL:
            testResultText = this.resultTextInitial;
            break;
         case INCOMPLETE:
            testResultText = this.resultTextIncomplete;
            errorHintText = this.tooltipIncomplete;
            break;
         case PENDING:
            testResultText = this.resultTextPending;
            break;
         default:
            testResultText = this.resultTextError;
            errorHintText = this.tooltipError;
            this.thirdColumnProperties().checkBox().selectedProperty().set(true);
      }

      this.testResultProperty().set(communicatedInternalTestResult.getExternalTestResult());
      this.getTestResultTextProperty().bind(testResultText);
      this.errorHintTextProperty().bind(errorHintText);
      String iconStyleClass = communicatedInternalTestResult.getExternalTestResult().getIcon();
      String fillColorStyleClass = communicatedInternalTestResult.getFillColor().getFillStyleClass();
      boolean isItalicText = communicatedInternalTestResult.getExternalTestResult().shouldTextBeItalic();
      this.testResultTextStyleProperty
         .set(
            String.join(
               ",",
               isItalicText
                  ? List.of("bd-font-size--16", fillColorStyleClass)
                  : List.of("bd-font-size--16", fillColorStyleClass, BdFontStyle.ITALIC.getStyleClass())
            )
         );
      this.testResultIconStyleProperty.set(String.join(",", List.of("bd-font-size--26", fillColorStyleClass, iconStyleClass)));
   }

   @Override
   protected void updateUiToTestResult() {
   }

   public enum InternalTestResult {
      INITIAL(ActuatorBasicTableRow.TestResult.INITIAL, BdColor.BLACK),
      PENDING(ActuatorBasicTableRow.TestResult.INITIAL, BdColor.BLACK),
      OK(ActuatorBasicTableRow.TestResult.OK, BdColor.LIGHT_GREEN),
      INCOMPLETE(ActuatorBasicTableRow.TestResult.ERROR, BdColor.RED),
      ERROR(ActuatorBasicTableRow.TestResult.ERROR, BdColor.RED);

      private final ActuatorBasicTableRow.TestResult externalTestResult;
      private final BdColor fillColor;

      InternalTestResult(ActuatorBasicTableRow.TestResult externalTestResult, BdColor fillColor) {
         this.externalTestResult = externalTestResult;
         this.fillColor = fillColor;
      }

      public ActuatorBasicTableRow.TestResult getExternalTestResult() {
         return this.externalTestResult;
      }

      public BdColor getFillColor() {
         return this.fillColor;
      }
   }
}
